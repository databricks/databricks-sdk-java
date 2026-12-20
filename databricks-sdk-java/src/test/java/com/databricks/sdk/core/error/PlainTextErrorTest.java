package com.databricks.sdk.core.error;

import static org.junit.jupiter.api.Assertions.*;

import com.databricks.sdk.core.DatabricksError;
import com.databricks.sdk.core.error.platform.InvalidParameterValue;
import com.databricks.sdk.core.error.platform.InvalidState;
import com.databricks.sdk.core.error.platform.NotFound;
import com.databricks.sdk.core.error.platform.PermissionDenied;
import com.databricks.sdk.core.error.platform.ResourceDoesNotExist;
import com.databricks.sdk.core.error.platform.Unauthenticated;
import com.databricks.sdk.core.http.Request;
import com.databricks.sdk.core.http.Response;
import java.util.Collections;
import org.junit.jupiter.api.Test;

class PlainTextErrorTest {

  @Test
  void plainTextForbiddenReturnsPermissionDenied() {
    DatabricksError error = getError(403, "Forbidden", "Invalid Token");
    assertInstanceOf(PermissionDenied.class, error);
    assertEquals("Invalid Token", error.getMessage());
  }

  @Test
  void plainTextUnauthorizedReturnsUnauthenticated() {
    DatabricksError error = getError(401, "Unauthorized", "Bad credentials");
    assertInstanceOf(Unauthenticated.class, error);
    assertEquals("Bad credentials", error.getMessage());
  }

  @Test
  void plainTextNotFoundReturnsNotFound() {
    DatabricksError error = getError(404, "Not Found", "no such endpoint");
    assertInstanceOf(NotFound.class, error);
    assertEquals("no such endpoint", error.getMessage());
  }

  @Test
  void htmlErrorExtractsPreContent() {
    String html = "<html><body><pre>some error message</pre></body></html>";
    DatabricksError error = getError(403, "Forbidden", html);
    assertInstanceOf(PermissionDenied.class, error);
    assertEquals("some error message", error.getMessage());
  }

  @Test
  void plainTextErrorCodeAndMessageAreExtracted() {
    DatabricksError error = getError(403, "Forbidden", "PERMISSION_DENIED: Access is denied");
    assertInstanceOf(PermissionDenied.class, error);
    assertEquals("PERMISSION_DENIED", error.getErrorCode());
    assertEquals("Access is denied", error.getMessage());
  }

  @Test
  void plainTextErrorCodeMapsToErrorCodeSpecificException() {
    DatabricksError error = getError(400, "Bad Request", "INVALID_PARAMETER_VALUE: Invalid size");
    assertInstanceOf(InvalidParameterValue.class, error);
    assertEquals("INVALID_PARAMETER_VALUE", error.getErrorCode());
    assertEquals("Invalid size", error.getMessage());
  }

  @Test
  void plainTextInvalidStateMapsToInvalidState() {
    DatabricksError error =
        getError(400, "Bad Request", "INVALID_STATE: Cluster is in unexpected state Pending");
    assertInstanceOf(InvalidState.class, error);
    assertEquals("INVALID_STATE", error.getErrorCode());
    assertEquals("Cluster is in unexpected state Pending", error.getMessage());
  }

  @Test
  void plainTextErrorCodeIsMatchedByErrorOverrides() {
    DatabricksError error =
        getError(400, "Bad Request", "INVALID_PARAMETER_VALUE: Cluster abc does not exist");
    assertInstanceOf(ResourceDoesNotExist.class, error);
    assertEquals("Cluster abc does not exist", error.getMessage());
  }

  @Test
  void htmlErrorExtractsErrorCodeFromPreContent() {
    String html =
        "<html><body><pre>INVALID_PARAMETER_VALUE: Invalid cluster size</pre></body></html>";
    DatabricksError error = getError(400, "Bad Request", html);
    assertInstanceOf(InvalidParameterValue.class, error);
    assertEquals("INVALID_PARAMETER_VALUE", error.getErrorCode());
    assertEquals("Invalid cluster size", error.getMessage());
  }

  @Test
  void plainTextErrorCodeWithTrailingWhitespaceAndDigitsIsExtracted() {
    DatabricksError error = getError(400, "Bad Request", "  SCIM_400: Invalid request\n");
    assertEquals("SCIM_400", error.getErrorCode());
    assertEquals("Invalid request", error.getMessage());
  }

  @Test
  void plainTextWithoutErrorCodePrefixIsUnchanged() {
    DatabricksError error = getError(403, "Forbidden", "Error: Access is denied");
    assertInstanceOf(PermissionDenied.class, error);
    assertEquals("", error.getErrorCode());
    assertEquals("Error: Access is denied", error.getMessage());

    DatabricksError numeric = getError(404, "Not Found", "404: no such endpoint");
    assertInstanceOf(NotFound.class, numeric);
    assertEquals("", numeric.getErrorCode());
    assertEquals("404: no such endpoint", numeric.getMessage());

    DatabricksError noMessage = getError(400, "Bad Request", "INVALID_STATE:");
    assertEquals("", noMessage.getErrorCode());
    assertEquals("INVALID_STATE:", noMessage.getMessage());
  }

  @Test
  void emptyBodyFallsBackToStatusCode() {
    Request request = new Request("GET", "https://example.com/api/2.0/clusters/get");
    Response response = new Response(request, 403, "Forbidden", Collections.emptyMap(), "");
    DatabricksError error = ApiErrors.getDatabricksError(response);
    assertInstanceOf(PermissionDenied.class, error);
  }

  @Test
  void nullBodyFallsBackToStatusCode() {
    Request request = new Request("GET", "https://example.com/api/2.0/clusters/get");
    Response response =
        new Response(request, 403, "Forbidden", Collections.emptyMap(), (String) null);
    DatabricksError error = ApiErrors.getDatabricksError(response);
    assertInstanceOf(PermissionDenied.class, error);
  }

  private static DatabricksError getError(int statusCode, String status, String body) {
    Request request = new Request("GET", "https://example.com/api/2.0/clusters/get");
    Response response = new Response(request, statusCode, status, Collections.emptyMap(), body);
    return ApiErrors.getDatabricksError(response);
  }
}
