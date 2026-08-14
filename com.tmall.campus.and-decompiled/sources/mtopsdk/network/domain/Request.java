package mtopsdk.network.domain;

import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3781i;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.network.util.NetworkUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class Request {
    public final String api;
    public final String appKey;
    public final String authCode;

    @Deprecated
    public final int bizId;
    public final String bizIdStr;
    public final String bizTopic;
    public final RequestBody body;
    public Class<?> clazz;
    public final int connectTimeoutMills;
    public boolean cookieDisable;
    public final int env;
    public boolean followRedirects;
    public boolean forceCellular;
    public String fullTraceId;
    public final Map<String, String> headers;
    public final String method;
    public Map<String, String> openTraceContext;
    public final String pTraceId;
    public final int readTimeoutMills;
    public final Object reqContext;
    public final int retryTimes;
    public final String seqNo;
    public final int streamFirstStageReadTimeMills;
    public boolean streamMode;
    public final int streamSubStageReadTimeMills;
    public boolean supportStreamJson;
    public boolean supportZstd;
    public boolean supportZstdDictionary;
    public boolean upstreamCompress;
    public final String url;

    public interface Environment {
        public static final int DAILY = 2;
        public static final int ONLINE = 0;
        public static final int PRE = 1;

        @Retention(RetentionPolicy.SOURCE)
        public @interface Definition {
        }
    }

    private Request(Builder builder) {
        this.url = builder.url;
        this.method = builder.method;
        this.headers = builder.headers;
        this.body = builder.body;
        this.seqNo = builder.seqNo;
        this.connectTimeoutMills = builder.connectTimeoutMills;
        this.readTimeoutMills = builder.readTimeoutMills;
        this.retryTimes = builder.retryTimes;
        this.bizId = builder.bizId;
        this.bizIdStr = builder.bizIdStr;
        this.bizTopic = builder.bizTopic;
        this.pTraceId = builder.pTraceId;
        this.appKey = builder.appKey;
        this.authCode = builder.authCode;
        this.env = builder.env;
        this.reqContext = builder.reqContext;
        this.api = builder.api;
        this.followRedirects = builder.followRedirects;
        this.supportZstd = builder.supportZstd;
        this.supportZstdDictionary = builder.supportZstdDictionary;
        this.streamMode = builder.streamMode;
        this.supportStreamJson = builder.supportStreamJson;
        this.clazz = builder.clazz;
        this.streamFirstStageReadTimeMills = builder.streamFirstStageReadTimeMills;
        this.streamSubStageReadTimeMills = builder.streamSubStageReadTimeMills;
        this.upstreamCompress = builder.upstreamCompress;
        this.cookieDisable = builder.cookieDisable;
        this.forceCellular = builder.forceCellular;
    }

    public Builder newBuilder() {
        return new Builder();
    }

    public String header(String str) {
        return this.headers.get(str);
    }

    public void setHeader(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.headers.put(str, str2);
    }

    public boolean isHttps() {
        String str = this.url;
        if (str != null) {
            return str.startsWith("https");
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("Request{ url=");
        sb.append(this.url);
        sb.append(", method=");
        sb.append(this.method);
        sb.append(", appKey=");
        sb.append(this.appKey);
        sb.append(", authCode=");
        sb.append(this.authCode);
        sb.append(", headers=");
        sb.append(this.headers);
        sb.append(", body=");
        sb.append(this.body);
        sb.append(", seqNo=");
        sb.append(this.seqNo);
        sb.append(", connectTimeoutMills=");
        sb.append(this.connectTimeoutMills);
        sb.append(", readTimeoutMills=");
        sb.append(this.readTimeoutMills);
        sb.append(", retryTimes=");
        sb.append(this.retryTimes);
        sb.append(", bizId=");
        sb.append(!TextUtils.isEmpty(this.bizIdStr) ? this.bizIdStr : String.valueOf(this.bizId));
        sb.append(", bizTopic=");
        sb.append(this.bizTopic);
        sb.append(", pTraceId=");
        sb.append(this.pTraceId);
        sb.append(", env=");
        sb.append(this.env);
        sb.append(", reqContext=");
        sb.append(this.reqContext);
        sb.append(", api=");
        sb.append(this.api);
        sb.append(C3781i.f5608d);
        return sb.toString();
    }

    public static class Builder {
        String api;
        String appKey;
        String authCode;

        @Deprecated
        int bizId;
        String bizIdStr;
        String bizTopic;
        RequestBody body;
        Class<?> clazz;
        int connectTimeoutMills;
        boolean cookieDisable;
        int env;
        boolean followRedirects;
        boolean forceCellular;
        Map<String, String> headers;
        String method;
        String pTraceId;
        int readTimeoutMills;
        Object reqContext;
        int retryTimes;
        String seqNo;
        int streamFirstStageReadTimeMills;
        boolean streamMode;
        int streamSubStageReadTimeMills;
        boolean supportStreamJson;
        boolean supportZstd;
        boolean supportZstdDictionary;
        boolean upstreamCompress;
        String url;

        public Builder() {
            this.connectTimeoutMills = 0;
            this.readTimeoutMills = 0;
            this.streamFirstStageReadTimeMills = 0;
            this.streamSubStageReadTimeMills = 0;
            this.followRedirects = true;
            this.supportZstd = false;
            this.supportZstdDictionary = false;
            this.method = "GET";
            this.headers = new HashMap();
        }

        private Builder(Request request) {
            this.connectTimeoutMills = 0;
            this.readTimeoutMills = 0;
            this.streamFirstStageReadTimeMills = 0;
            this.streamSubStageReadTimeMills = 0;
            this.followRedirects = true;
            this.supportZstd = false;
            this.supportZstdDictionary = false;
            this.url = request.url;
            this.method = request.method;
            this.body = request.body;
            this.headers = new HashMap(request.headers);
            this.seqNo = request.seqNo;
            this.connectTimeoutMills = request.connectTimeoutMills;
            this.readTimeoutMills = request.readTimeoutMills;
            this.retryTimes = request.retryTimes;
            this.bizId = request.bizId;
            this.bizIdStr = request.bizIdStr;
            this.bizTopic = request.bizTopic;
            this.pTraceId = request.pTraceId;
            this.appKey = request.appKey;
            this.authCode = request.authCode;
            this.reqContext = request.reqContext;
            this.api = request.api;
            this.followRedirects = request.followRedirects;
            this.supportZstd = request.supportZstd;
            this.streamMode = request.streamMode;
            this.supportStreamJson = request.supportStreamJson;
            this.clazz = request.clazz;
            this.streamFirstStageReadTimeMills = request.streamFirstStageReadTimeMills;
            this.streamSubStageReadTimeMills = request.streamSubStageReadTimeMills;
            this.upstreamCompress = request.upstreamCompress;
            this.cookieDisable = request.cookieDisable;
        }

        public Builder url(String str) {
            if (str == null) {
                throw new IllegalArgumentException("url == null");
            }
            this.url = str;
            return this;
        }

        public Builder setHeader(String str, String str2) {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                this.headers.put(str, str2);
            }
            return this;
        }

        public Builder removeHeader(String str) {
            this.headers.remove(str);
            return this;
        }

        public Builder headers(Map<String, String> map) {
            if (map != null) {
                this.headers = map;
            }
            return this;
        }

        public Builder seqNo(String str) {
            this.seqNo = str;
            return this;
        }

        public Builder connectTimeout(int i) {
            if (i > 0) {
                this.connectTimeoutMills = i;
            }
            return this;
        }

        public Builder readTimeout(int i) {
            if (i > 0) {
                this.readTimeoutMills = i;
            }
            return this;
        }

        public Builder retryTimes(int i) {
            this.retryTimes = i;
            return this;
        }

        @Deprecated
        public Builder bizId(int i) {
            this.bizId = i;
            return this;
        }

        public Builder bizId(String str) {
            this.bizIdStr = str;
            return this;
        }

        public Builder bizTopic(String str) {
            this.bizTopic = str;
            return this;
        }

        public Builder pTraceId(String str) {
            this.pTraceId = str;
            return this;
        }

        public Builder appKey(String str) {
            this.appKey = str;
            return this;
        }

        public Builder authCode(String str) {
            this.authCode = str;
            return this;
        }

        public Builder env(int i) {
            this.env = i;
            return this;
        }

        public Builder reqContext(Object obj) {
            this.reqContext = obj;
            return this;
        }

        public Builder api(String str) {
            this.api = str;
            return this;
        }

        public Builder setFollowRedirects(boolean z) {
            this.followRedirects = z;
            return this;
        }

        public Builder post(RequestBody requestBody) {
            return method("POST", requestBody);
        }

        public Builder method(String str, RequestBody requestBody) {
            if (str == null || str.length() == 0) {
                throw new IllegalArgumentException("method == null || method.length() == 0");
            }
            if (requestBody == null && NetworkUtils.requiresRequestBody(str)) {
                throw new IllegalArgumentException("method " + str + " must have a request body.");
            }
            this.method = str;
            this.body = requestBody;
            return this;
        }

        public Builder supportZstd(boolean z) {
            this.supportZstd = z;
            return this;
        }

        public Builder supportZstdDictionary(boolean z) {
            this.supportZstdDictionary = z;
            return this;
        }

        public Builder streamMode(boolean z) {
            this.streamMode = z;
            return this;
        }

        public Builder streamTimeout(int i, int i2) {
            if (i2 > 0) {
                this.streamFirstStageReadTimeMills = i;
            }
            if (i2 > 0) {
                this.streamSubStageReadTimeMills = i2;
            }
            return this;
        }

        public Builder supportStreamJson(boolean z) {
            this.supportStreamJson = z;
            return this;
        }

        public Builder upstreamCompress(boolean z) {
            this.upstreamCompress = z;
            return this;
        }

        public Builder cookieDisable(boolean z) {
            this.cookieDisable = z;
            return this;
        }

        public Builder forceCellular(boolean z) {
            this.forceCellular = z;
            return this;
        }

        public Builder clazz(Class<?> cls) {
            this.clazz = cls;
            return this;
        }

        public Request build() {
            if (this.url == null) {
                throw new IllegalStateException("url == null");
            }
            return new Request(this);
        }
    }
}
