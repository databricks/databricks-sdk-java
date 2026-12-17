// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.
package com.databricks.sdk.service.vectorsearch;

import com.databricks.sdk.core.ApiClient;
import com.databricks.sdk.core.logging.Logger;
import com.databricks.sdk.core.logging.LoggerFactory;
import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.Paginator;

/**
 * **Index**: An efficient representation of your data that supports real-time vector (approximate
 * nearest neighbor, ANN), full-text keyword, and hybrid search queries.
 *
 * <p>There are 2 types of AI Search indexes: - **Delta Sync Index**: An index that automatically
 * syncs with a source Delta Table, automatically and incrementally updating the index as the
 * underlying data in the Delta Table changes. - **Direct Vector Access Index**: An index that
 * supports direct read and write of vectors and metadata through our REST and SDK APIs. With this
 * model, the user manages index updates.
 */
@Generated
public class VectorSearchIndexesAPI {
  private static final Logger LOG = LoggerFactory.getLogger(VectorSearchIndexesAPI.class);

  private final VectorSearchIndexesService impl;

  /** Regular-use constructor */
  public VectorSearchIndexesAPI(ApiClient apiClient) {
    impl = new VectorSearchIndexesImpl(apiClient);
  }

  /** Constructor for mocks */
  public VectorSearchIndexesAPI(VectorSearchIndexesService mock) {
    impl = mock;
  }

  /**
   * Create a new index on an endpoint. Creating a Delta Sync index also creates the pipeline that
   * populates it from the source table; a Direct Vector Access index starts empty and is populated
   * through Upsert data into an index.
   */
  public VectorIndex createIndex(CreateVectorIndexRequest request) {
    return impl.createIndex(request);
  }

  public DeleteDataVectorIndexResponse deleteDataVectorIndex(String indexName) {
    return deleteDataVectorIndex(new DeleteDataVectorIndexRequest().setIndexName(indexName));
  }

  /**
   * Delete rows from a Direct Vector Access index by primary key. The response reports how many
   * rows were deleted and the primary keys of the rows that failed.
   */
  public DeleteDataVectorIndexResponse deleteDataVectorIndex(DeleteDataVectorIndexRequest request) {
    return impl.deleteDataVectorIndex(request);
  }

  public void deleteIndex(String indexName) {
    deleteIndex(new DeleteIndexRequest().setIndexName(indexName));
  }

  /**
   * Delete an index and the data it holds. The source table of a Delta Sync index is not affected.
   */
  public void deleteIndex(DeleteIndexRequest request) {
    impl.deleteIndex(request);
  }

  public VectorIndex getIndex(String indexName) {
    return getIndex(new GetIndexRequest().setIndexName(indexName));
  }

  /** Get an index. */
  public VectorIndex getIndex(GetIndexRequest request) {
    return impl.getIndex(request);
  }

  public Iterable<MiniVectorIndex> listIndexes(String endpointName) {
    return listIndexes(new ListIndexesRequest().setEndpointName(endpointName));
  }

  /** List all indexes in the given endpoint. */
  public Iterable<MiniVectorIndex> listIndexes(ListIndexesRequest request) {
    return Paginator.newTokenPagination(
        request,
        impl::listIndexes,
        ListVectorIndexesResponse::getVectorIndexes,
        response -> {
          String token = response.getNextPageToken();
          if (token == null || token.isEmpty()) {
            return null;
          }
          return request.setPageToken(token);
        });
  }

  /**
   * Query an index with a vector, text, or both, and return the requested columns of the
   * best-matching rows.
   */
  public QueryVectorIndexResponse queryIndex(QueryVectorIndexRequest request) {
    return impl.queryIndex(request);
  }

  /**
   * Use `next_page_token` returned from previous `QueryVectorIndex` or `QueryVectorIndexNextPage`
   * request to fetch next page of results.
   */
  public QueryVectorIndexResponse queryNextPage(QueryVectorIndexNextPageRequest request) {
    return impl.queryNextPage(request);
  }

  /**
   * Scan an index and return the first `num_results` rows after the exclusive `last_primary_key`.
   * Repeat the call with the returned `last_primary_key` to read the whole index.
   */
  public ScanVectorIndexResponse scanIndex(ScanVectorIndexRequest request) {
    return impl.scanIndex(request);
  }

  /**
   * Start a sync of a Delta Sync index with a `TRIGGERED` pipeline from its source table. An index
   * with a `CONTINUOUS` pipeline syncs automatically and rejects manual syncs.
   */
  public void syncIndex(SyncIndexRequest request) {
    impl.syncIndex(request);
  }

  /**
   * Insert rows into a Direct Vector Access index, replacing existing rows that have the same
   * primary key. The response reports how many rows succeeded and the primary keys of the rows that
   * failed.
   */
  public UpsertDataVectorIndexResponse upsertDataVectorIndex(UpsertDataVectorIndexRequest request) {
    return impl.upsertDataVectorIndex(request);
  }

  public VectorSearchIndexesService impl() {
    return impl;
  }
}
