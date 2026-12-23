// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.pipelines;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/** Wrapper message for source-specific options to support multiple connector types */
@Generated
public class ConnectorOptions {
  /** */
  @JsonProperty("adobe_analytics_options")
  private AdobeAnalyticsOptions adobeAnalyticsOptions;

  /** Connector-specific options for API Source connectors. */
  @JsonProperty("api_source_connector_options")
  private ApiSourceConnectorOptions apiSourceConnectorOptions;

  /** */
  @JsonProperty("confluence_options")
  private ConfluenceConnectorOptions confluenceOptions;

  /** */
  @JsonProperty("gdrive_options")
  private GoogleDriveOptions gdriveOptions;

  /**
   * Google Ads options for this object, such as the lookback window, sync start date and custom
   * report definition.
   */
  @JsonProperty("google_ads_options")
  private GoogleAdsOptions googleAdsOptions;

  /** */
  @JsonProperty("jira_options")
  private JiraConnectorOptions jiraOptions;

  /** */
  @JsonProperty("kafka_options")
  private KafkaOptions kafkaOptions;

  /** */
  @JsonProperty("linkedin_ads_options")
  private LinkedInAdsOptions linkedinAdsOptions;

  /** */
  @JsonProperty("marketo_options")
  private MarketoOptions marketoOptions;

  /** */
  @JsonProperty("meta_ads_options")
  private MetaMarketingOptions metaAdsOptions;

  /** */
  @JsonProperty("onedrive_options")
  private OneDriveOptions onedriveOptions;

  /** */
  @JsonProperty("outlook_options")
  private OutlookOptions outlookOptions;

  /** */
  @JsonProperty("rabbitmq_options")
  private RabbitmqOptions rabbitmqOptions;

  /** */
  @JsonProperty("reddit_ads_options")
  private RedditAdsOptions redditAdsOptions;

  /** */
  @JsonProperty("sharepoint_options")
  private SharepointOptions sharepointOptions;

  /** */
  @JsonProperty("smartsheet_options")
  private SmartsheetOptions smartsheetOptions;

  /**
   * TikTok Ads options for this object, such as the lookback window, sync start date and custom
   * report definition.
   */
  @JsonProperty("tiktok_ads_options")
  private TikTokAdsOptions tiktokAdsOptions;

  /** */
  @JsonProperty("zendesk_support_options")
  private ZendeskSupportOptions zendeskSupportOptions;

  public ConnectorOptions setAdobeAnalyticsOptions(AdobeAnalyticsOptions adobeAnalyticsOptions) {
    this.adobeAnalyticsOptions = adobeAnalyticsOptions;
    return this;
  }

  public AdobeAnalyticsOptions getAdobeAnalyticsOptions() {
    return adobeAnalyticsOptions;
  }

  public ConnectorOptions setApiSourceConnectorOptions(
      ApiSourceConnectorOptions apiSourceConnectorOptions) {
    this.apiSourceConnectorOptions = apiSourceConnectorOptions;
    return this;
  }

  public ApiSourceConnectorOptions getApiSourceConnectorOptions() {
    return apiSourceConnectorOptions;
  }

  public ConnectorOptions setConfluenceOptions(ConfluenceConnectorOptions confluenceOptions) {
    this.confluenceOptions = confluenceOptions;
    return this;
  }

  public ConfluenceConnectorOptions getConfluenceOptions() {
    return confluenceOptions;
  }

  public ConnectorOptions setGdriveOptions(GoogleDriveOptions gdriveOptions) {
    this.gdriveOptions = gdriveOptions;
    return this;
  }

  public GoogleDriveOptions getGdriveOptions() {
    return gdriveOptions;
  }

  public ConnectorOptions setGoogleAdsOptions(GoogleAdsOptions googleAdsOptions) {
    this.googleAdsOptions = googleAdsOptions;
    return this;
  }

  public GoogleAdsOptions getGoogleAdsOptions() {
    return googleAdsOptions;
  }

  public ConnectorOptions setJiraOptions(JiraConnectorOptions jiraOptions) {
    this.jiraOptions = jiraOptions;
    return this;
  }

  public JiraConnectorOptions getJiraOptions() {
    return jiraOptions;
  }

  public ConnectorOptions setKafkaOptions(KafkaOptions kafkaOptions) {
    this.kafkaOptions = kafkaOptions;
    return this;
  }

  public KafkaOptions getKafkaOptions() {
    return kafkaOptions;
  }

  public ConnectorOptions setLinkedinAdsOptions(LinkedInAdsOptions linkedinAdsOptions) {
    this.linkedinAdsOptions = linkedinAdsOptions;
    return this;
  }

  public LinkedInAdsOptions getLinkedinAdsOptions() {
    return linkedinAdsOptions;
  }

  public ConnectorOptions setMarketoOptions(MarketoOptions marketoOptions) {
    this.marketoOptions = marketoOptions;
    return this;
  }

  public MarketoOptions getMarketoOptions() {
    return marketoOptions;
  }

  public ConnectorOptions setMetaAdsOptions(MetaMarketingOptions metaAdsOptions) {
    this.metaAdsOptions = metaAdsOptions;
    return this;
  }

  public MetaMarketingOptions getMetaAdsOptions() {
    return metaAdsOptions;
  }

  public ConnectorOptions setOnedriveOptions(OneDriveOptions onedriveOptions) {
    this.onedriveOptions = onedriveOptions;
    return this;
  }

  public OneDriveOptions getOnedriveOptions() {
    return onedriveOptions;
  }

  public ConnectorOptions setOutlookOptions(OutlookOptions outlookOptions) {
    this.outlookOptions = outlookOptions;
    return this;
  }

  public OutlookOptions getOutlookOptions() {
    return outlookOptions;
  }

  public ConnectorOptions setRabbitmqOptions(RabbitmqOptions rabbitmqOptions) {
    this.rabbitmqOptions = rabbitmqOptions;
    return this;
  }

  public RabbitmqOptions getRabbitmqOptions() {
    return rabbitmqOptions;
  }

  public ConnectorOptions setRedditAdsOptions(RedditAdsOptions redditAdsOptions) {
    this.redditAdsOptions = redditAdsOptions;
    return this;
  }

  public RedditAdsOptions getRedditAdsOptions() {
    return redditAdsOptions;
  }

  public ConnectorOptions setSharepointOptions(SharepointOptions sharepointOptions) {
    this.sharepointOptions = sharepointOptions;
    return this;
  }

  public SharepointOptions getSharepointOptions() {
    return sharepointOptions;
  }

  public ConnectorOptions setSmartsheetOptions(SmartsheetOptions smartsheetOptions) {
    this.smartsheetOptions = smartsheetOptions;
    return this;
  }

  public SmartsheetOptions getSmartsheetOptions() {
    return smartsheetOptions;
  }

  public ConnectorOptions setTiktokAdsOptions(TikTokAdsOptions tiktokAdsOptions) {
    this.tiktokAdsOptions = tiktokAdsOptions;
    return this;
  }

  public TikTokAdsOptions getTiktokAdsOptions() {
    return tiktokAdsOptions;
  }

  public ConnectorOptions setZendeskSupportOptions(ZendeskSupportOptions zendeskSupportOptions) {
    this.zendeskSupportOptions = zendeskSupportOptions;
    return this;
  }

  public ZendeskSupportOptions getZendeskSupportOptions() {
    return zendeskSupportOptions;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ConnectorOptions that = (ConnectorOptions) o;
    return Objects.equals(adobeAnalyticsOptions, that.adobeAnalyticsOptions)
        && Objects.equals(apiSourceConnectorOptions, that.apiSourceConnectorOptions)
        && Objects.equals(confluenceOptions, that.confluenceOptions)
        && Objects.equals(gdriveOptions, that.gdriveOptions)
        && Objects.equals(googleAdsOptions, that.googleAdsOptions)
        && Objects.equals(jiraOptions, that.jiraOptions)
        && Objects.equals(kafkaOptions, that.kafkaOptions)
        && Objects.equals(linkedinAdsOptions, that.linkedinAdsOptions)
        && Objects.equals(marketoOptions, that.marketoOptions)
        && Objects.equals(metaAdsOptions, that.metaAdsOptions)
        && Objects.equals(onedriveOptions, that.onedriveOptions)
        && Objects.equals(outlookOptions, that.outlookOptions)
        && Objects.equals(rabbitmqOptions, that.rabbitmqOptions)
        && Objects.equals(redditAdsOptions, that.redditAdsOptions)
        && Objects.equals(sharepointOptions, that.sharepointOptions)
        && Objects.equals(smartsheetOptions, that.smartsheetOptions)
        && Objects.equals(tiktokAdsOptions, that.tiktokAdsOptions)
        && Objects.equals(zendeskSupportOptions, that.zendeskSupportOptions);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        adobeAnalyticsOptions,
        apiSourceConnectorOptions,
        confluenceOptions,
        gdriveOptions,
        googleAdsOptions,
        jiraOptions,
        kafkaOptions,
        linkedinAdsOptions,
        marketoOptions,
        metaAdsOptions,
        onedriveOptions,
        outlookOptions,
        rabbitmqOptions,
        redditAdsOptions,
        sharepointOptions,
        smartsheetOptions,
        tiktokAdsOptions,
        zendeskSupportOptions);
  }

  @Override
  public String toString() {
    return new ToStringer(ConnectorOptions.class)
        .add("adobeAnalyticsOptions", adobeAnalyticsOptions)
        .add("apiSourceConnectorOptions", apiSourceConnectorOptions)
        .add("confluenceOptions", confluenceOptions)
        .add("gdriveOptions", gdriveOptions)
        .add("googleAdsOptions", googleAdsOptions)
        .add("jiraOptions", jiraOptions)
        .add("kafkaOptions", kafkaOptions)
        .add("linkedinAdsOptions", linkedinAdsOptions)
        .add("marketoOptions", marketoOptions)
        .add("metaAdsOptions", metaAdsOptions)
        .add("onedriveOptions", onedriveOptions)
        .add("outlookOptions", outlookOptions)
        .add("rabbitmqOptions", rabbitmqOptions)
        .add("redditAdsOptions", redditAdsOptions)
        .add("sharepointOptions", sharepointOptions)
        .add("smartsheetOptions", smartsheetOptions)
        .add("tiktokAdsOptions", tiktokAdsOptions)
        .add("zendeskSupportOptions", zendeskSupportOptions)
        .toString();
  }
}
