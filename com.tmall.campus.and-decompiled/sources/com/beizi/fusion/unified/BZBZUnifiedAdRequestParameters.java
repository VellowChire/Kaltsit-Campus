package com.beizi.fusion.unified;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class BZBZUnifiedAdRequestParameters {
    private int adType;
    private String extraData;
    private String spaceId;
    private int timeout;

    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class Builder {
        private int adType;
        private String extraData;
        private String spaceId;
        private int timeout;

        public BZBZUnifiedAdRequestParameters build() {
            BZBZUnifiedAdRequestParameters bZBZUnifiedAdRequestParameters = new BZBZUnifiedAdRequestParameters();
            bZBZUnifiedAdRequestParameters.setSpaceId(this.spaceId);
            bZBZUnifiedAdRequestParameters.setTimeout(this.timeout);
            bZBZUnifiedAdRequestParameters.setAdType(this.adType);
            bZBZUnifiedAdRequestParameters.setExtraData(this.extraData);
            return bZBZUnifiedAdRequestParameters;
        }

        public Builder setAdType(int i) {
            this.adType = i;
            return this;
        }

        public Builder setExtraData(String str) {
            this.extraData = str;
            return this;
        }

        public Builder setSpaceId(String str) {
            this.spaceId = str;
            return this;
        }

        public Builder setTimeout(int i) {
            this.timeout = i;
            return this;
        }
    }

    public int getAdType() {
        return this.adType;
    }

    public String getExtraData() {
        return this.extraData;
    }

    public String getSpaceId() {
        return this.spaceId;
    }

    public int getTimeout() {
        return this.timeout;
    }

    public void setAdType(int i) {
        this.adType = i;
    }

    public void setExtraData(String str) {
        this.extraData = str;
    }

    public void setSpaceId(String str) {
        this.spaceId = str;
    }

    public void setTimeout(int i) {
        this.timeout = i;
    }
}
