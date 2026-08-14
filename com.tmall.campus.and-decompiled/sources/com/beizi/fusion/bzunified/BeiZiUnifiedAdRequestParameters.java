package com.beizi.fusion.bzunified;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class BeiZiUnifiedAdRequestParameters {
    private String extraData;
    private String spaceId;
    private int timeout;

    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class Builder {
        private String extraData;
        private String spaceId;
        private int timeout;

        public BeiZiUnifiedAdRequestParameters build() {
            BeiZiUnifiedAdRequestParameters beiZiUnifiedAdRequestParameters = new BeiZiUnifiedAdRequestParameters();
            beiZiUnifiedAdRequestParameters.setSpaceId(this.spaceId);
            beiZiUnifiedAdRequestParameters.setTimeout(this.timeout);
            beiZiUnifiedAdRequestParameters.setExtraData(this.extraData);
            return beiZiUnifiedAdRequestParameters;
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

    public String getExtraData() {
        return this.extraData;
    }

    public String getSpaceId() {
        return this.spaceId;
    }

    public int getTimeout() {
        return this.timeout;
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
