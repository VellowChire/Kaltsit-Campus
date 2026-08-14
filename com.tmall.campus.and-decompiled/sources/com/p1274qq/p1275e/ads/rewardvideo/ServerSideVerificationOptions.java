package com.p1274qq.p1275e.ads.rewardvideo;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class ServerSideVerificationOptions {
    public static final String ACTION = "rewardAction";
    public static final String TRANS_ID = "transId";

    /* JADX INFO: renamed from: a */
    private String f64747a;

    /* JADX INFO: renamed from: b */
    private String f64748b;

    /* JADX INFO: renamed from: c */
    private final JSONObject f64749c;

    public static class Builder {

        /* JADX INFO: renamed from: a */
        private String f64750a;

        /* JADX INFO: renamed from: b */
        private String f64751b;

        public ServerSideVerificationOptions build() {
            return new ServerSideVerificationOptions(this);
        }

        public Builder setCustomData(String str) {
            this.f64750a = str;
            return this;
        }

        public Builder setUserId(String str) {
            this.f64751b = str;
            return this;
        }
    }

    private ServerSideVerificationOptions(Builder builder) {
        this.f64749c = new JSONObject();
        this.f64747a = builder.f64750a;
        this.f64748b = builder.f64751b;
    }

    public String getCustomData() {
        return this.f64747a;
    }

    public JSONObject getOptions() {
        return this.f64749c;
    }

    public String getUserId() {
        return this.f64748b;
    }
}
