package com.bykv.p828vk.component.ttvideo;

import com.bykv.p828vk.component.ttvideo.player.Keep;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public interface INetworkClient {
    Result doPost(String str, String str2);

    Result doRequest(String str, String str2);

    @Keep
    public static class Result {
        public final String body;
        public final int code;

        /* JADX INFO: renamed from: e */
        public final Exception f51753e;
        public final String header;
        public final JSONObject response;

        private Result(Builder builder) {
            this.response = builder.response;
            this.body = builder.body;
            this.header = builder.header;
            this.f51753e = builder.f51754e;
            this.code = builder.code;
        }

        public static Builder newBuilder() {
            return new Builder();
        }

        @Keep
        public static class Builder {
            String body;
            int code;

            /* JADX INFO: renamed from: e */
            Exception f51754e;
            String header;
            JSONObject response;

            private Builder() {
            }

            public Builder setResponse(JSONObject jSONObject) {
                this.response = jSONObject;
                return this;
            }

            public Builder setBody(String str) {
                this.body = str;
                return this;
            }

            public Builder setHeader(String str) {
                this.header = str;
                return this;
            }

            public Builder setException(Exception exc) {
                this.f51754e = exc;
                return this;
            }

            public Builder setCode(int i) {
                this.code = i;
                return this;
            }

            public Result build() {
                return new Result(this);
            }
        }
    }
}
