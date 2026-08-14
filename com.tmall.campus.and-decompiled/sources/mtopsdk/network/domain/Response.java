package mtopsdk.network.domain;

import com.alibaba.fastjson.JSONObject;
import com.alipay.sdk.p048m.p087u.C3781i;
import java.util.List;
import java.util.Map;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.network.StreamModeData;

/* JADX INFO: loaded from: classes8.dex */
public final class Response {
    public final BaseOutDo baseOutDo;
    public final ResponseBody body;
    public final byte[] byteData;
    public final int code;
    public final Map<String, List<String>> headers;
    public final String message;
    public final JSONObject originFastJsonObject;
    public final Request request;
    public final NetworkStats stat;
    public final StreamModeData streamModeData;

    private Response(Builder builder) {
        this.request = builder.request;
        this.code = builder.code;
        this.message = builder.message;
        this.headers = builder.headers;
        this.body = builder.body;
        this.stat = builder.stat;
        this.byteData = builder.byteData;
        this.streamModeData = builder.streamModeData;
        this.originFastJsonObject = builder.originJsonObject;
        this.baseOutDo = builder.baseOutDo;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append("Response{ code=");
        sb.append(this.code);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(", headers");
        sb.append(this.headers);
        sb.append(", body");
        sb.append(this.body);
        sb.append(", request");
        sb.append(this.request);
        sb.append(", stat");
        sb.append(this.stat);
        sb.append(C3781i.f5608d);
        return sb.toString();
    }

    public static class Builder {
        private BaseOutDo baseOutDo;
        ResponseBody body;
        byte[] byteData;
        int code = -1;
        Map<String, List<String>> headers;
        String message;
        private JSONObject originJsonObject;
        Request request;
        NetworkStats stat;
        private StreamModeData streamModeData;

        public Builder request(Request request) {
            this.request = request;
            return this;
        }

        public Builder code(int i) {
            this.code = i;
            return this;
        }

        public Builder message(String str) {
            this.message = str;
            return this;
        }

        public Builder headers(Map<String, List<String>> map) {
            this.headers = map;
            return this;
        }

        public Builder body(ResponseBody responseBody) {
            this.body = responseBody;
            return this;
        }

        public Builder byteData(byte[] bArr) {
            this.byteData = bArr;
            return this;
        }

        public Builder stat(NetworkStats networkStats) {
            this.stat = networkStats;
            return this;
        }

        public Builder streamModeData(StreamModeData streamModeData) {
            this.streamModeData = streamModeData;
            return this;
        }

        public Builder originFastJsonObject(JSONObject jSONObject) {
            this.originJsonObject = jSONObject;
            return this;
        }

        public Builder outputDO(BaseOutDo baseOutDo) {
            this.baseOutDo = baseOutDo;
            return this;
        }

        public Response build() {
            if (this.request == null) {
                throw new IllegalStateException("request == null");
            }
            return new Response(this);
        }
    }
}
