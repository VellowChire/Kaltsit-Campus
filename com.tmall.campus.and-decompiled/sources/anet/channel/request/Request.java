package anet.channel.request;

import android.text.TextUtils;
import android.util.Pair;
import anet.channel.AwcnConfig;
import anet.channel.encode.EncodingHelper;
import anet.channel.statist.RequestStatistic;
import anet.channel.strategy.utils.Utils;
import anet.channel.util.ALog;
import anet.channel.util.HttpUrl;
import com.android.taobao.zstd.ZstdStreamDeflater;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import kotlin.text.Typography;
import mtopsdk.network.util.Constants;

/* JADX INFO: loaded from: classes.dex */
public class Request {
    public boolean allowRequestInBg;
    public String bizId;
    public BodyEntry body;
    public String charset;
    public int connectTimeout;
    public HttpUrl formattedUrl;
    public Map<String, String> headers;
    public HostnameVerifier hostnameVerifier;
    public boolean isGold;
    public boolean isRedirectEnable;
    public String method;
    public HttpUrl originUrl;
    public Map<String, String> params;
    public int readTimeout;
    public int recvRateBpsLimit;
    public int redirectTimes;

    /* JADX INFO: renamed from: rs */
    public final RequestStatistic f126rs;
    public HttpUrl sendUrl;
    public String seq;
    public SSLSocketFactory sslSocketFactory;
    public URL url;

    public static final class Method {
        public static boolean requiresRequestBody(String str) {
            return str.equals("POST") || str.equals("PUT");
        }

        public static boolean permitsRequestBody(String str) {
            return requiresRequestBody(str) || str.equals("DELETE") || str.equals("OPTIONS");
        }
    }

    public Request(Builder builder) {
        this.method = "GET";
        this.isRedirectEnable = true;
        this.redirectTimes = 0;
        this.connectTimeout = 10000;
        this.readTimeout = 10000;
        this.isGold = false;
        this.recvRateBpsLimit = 0;
        this.method = builder.method;
        this.headers = builder.headers;
        this.params = builder.params;
        this.body = builder.body;
        this.charset = builder.charset;
        this.isRedirectEnable = builder.isRedirectEnable;
        this.redirectTimes = builder.redirectTimes;
        this.hostnameVerifier = builder.hostnameVerifier;
        this.sslSocketFactory = builder.sslSocketFactory;
        this.bizId = builder.bizId;
        this.seq = builder.seq;
        this.connectTimeout = builder.connectTimeout;
        this.readTimeout = builder.readTimeout;
        this.originUrl = builder.originUrl;
        HttpUrl httpUrl = builder.formattedUrl;
        this.formattedUrl = httpUrl;
        if (httpUrl == null) {
            formatUrl();
        }
        this.f126rs = builder.f127rs != null ? builder.f127rs : new RequestStatistic(getHost(), this.bizId);
        this.allowRequestInBg = builder.allowRequestInBg;
    }

    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.method = this.method;
        builder.headers = makeHeaders();
        builder.params = this.params;
        builder.body = this.body;
        builder.charset = this.charset;
        builder.isRedirectEnable = this.isRedirectEnable;
        builder.redirectTimes = this.redirectTimes;
        builder.hostnameVerifier = this.hostnameVerifier;
        builder.sslSocketFactory = this.sslSocketFactory;
        builder.originUrl = this.originUrl;
        builder.formattedUrl = this.formattedUrl;
        builder.bizId = this.bizId;
        builder.seq = this.seq;
        builder.connectTimeout = this.connectTimeout;
        builder.readTimeout = this.readTimeout;
        builder.f127rs = this.f126rs;
        builder.allowRequestInBg = this.allowRequestInBg;
        return builder;
    }

    public final Map<String, String> makeHeaders() {
        if (AwcnConfig.isCookieHeaderRedundantFix()) {
            return new HashMap(this.headers);
        }
        return this.headers;
    }

    public HttpUrl getHttpUrl() {
        return this.formattedUrl;
    }

    public String getUrlString() {
        return this.formattedUrl.urlString();
    }

    public URL getUrl() {
        if (this.url == null) {
            HttpUrl httpUrl = this.sendUrl;
            if (httpUrl == null) {
                httpUrl = this.formattedUrl;
            }
            this.url = httpUrl.toURL();
        }
        return this.url;
    }

    public void setDnsOptimize(String str, int i) {
        if (str != null) {
            if (this.sendUrl == null) {
                this.sendUrl = new HttpUrl(this.formattedUrl);
            }
            this.sendUrl.replaceIpAndPort(str, i);
        } else {
            this.sendUrl = null;
        }
        this.url = null;
        this.f126rs.setIPAndPort(str, i);
    }

    public void setUrlScheme(boolean z) {
        if (this.sendUrl == null) {
            this.sendUrl = new HttpUrl(this.formattedUrl);
        }
        this.sendUrl.setScheme(z ? "https" : "http");
        this.url = null;
    }

    public int getRedirectTimes() {
        return this.redirectTimes;
    }

    public String getHost() {
        return this.formattedUrl.host();
    }

    public String getMethod() {
        return this.method;
    }

    public Map<String, String> getHeaders() {
        return Collections.unmodifiableMap(this.headers);
    }

    public String getContentEncoding() {
        String str = this.charset;
        return str != null ? str : "UTF-8";
    }

    public boolean isRedirectEnable() {
        return this.isRedirectEnable;
    }

    public HostnameVerifier getHostnameVerifier() {
        return this.hostnameVerifier;
    }

    public SSLSocketFactory getSslSocketFactory() {
        return this.sslSocketFactory;
    }

    public int postBody(OutputStream outputStream) throws IOException {
        BodyEntry bodyEntry = this.body;
        if (bodyEntry != null) {
            return bodyEntry.writeTo(outputStream);
        }
        return 0;
    }

    public byte[] getBodyBytes() {
        if (this.body == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(128);
        try {
            postBody(byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int requestBodyCompress(Builder builder, String str, RequestStatistic requestStatistic) {
        ?? r13;
        String str2;
        int i;
        OutputStream outputStream;
        ZstdStreamDeflater zstdStreamDeflater;
        byte[] byteArray;
        String str3;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.body == null || str == null || str.isEmpty() || requestStatistic == null) {
            return -1;
        }
        Object obj = null;
        try {
            requestStatistic.requestBodyCompressType = str;
            r13 = 2;
            try {
                if (AwcnConfig.isUplinkEncodeUpdateOpened()) {
                    requestStatistic.isUplinkEncodeUpdateOpened = true;
                    byte[] bodyBytes = getBodyBytes();
                    requestStatistic.requestBodyByteTime = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (bodyBytes != null && bodyBytes.length != 0) {
                        requestStatistic.reqBodyDeflateSize = bodyBytes.length;
                        byteArray = EncodingHelper.compress(str, bodyBytes);
                        requestStatistic.reqBodyInflateSize = byteArray == null ? 0L : byteArray.length;
                    }
                    ALog.m356e("anet.Request", "[uplink encode] not need compressBody, src is null, encodeType=" + str, this.seq, "uplinkEncodeUpdateOpened", Boolean.valueOf(requestStatistic.isUplinkEncodeUpdateOpened));
                    requestStatistic.requestBodyCompressCostTime = requestStatistic.requestBodyByteTime;
                    return -1;
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Pair<OutputStream, ZstdStreamDeflater> outputStream2 = EncodingHelper.getOutputStream(str, byteArrayOutputStream);
                if (outputStream2 != null) {
                    outputStream = (OutputStream) outputStream2.first;
                    zstdStreamDeflater = (ZstdStreamDeflater) outputStream2.second;
                } else {
                    outputStream = null;
                    zstdStreamDeflater = null;
                }
                BodyEntry bodyEntry = this.body;
                int iWriteTo = (bodyEntry == null || outputStream == null) ? -1 : bodyEntry.writeTo(outputStream);
                if (outputStream == null) {
                    ALog.m356e("anet.Request", "[uplink encode] compressBody fail, outputStream null, encodeType=" + str, this.seq, "uplinkEncodeUpdateOpened", Boolean.valueOf(requestStatistic.isUplinkEncodeUpdateOpened));
                    requestStatistic.requestBodyCompressCostTime = System.currentTimeMillis() - jCurrentTimeMillis;
                    return -1;
                }
                outputStream.close();
                if (zstdStreamDeflater != null) {
                    zstdStreamDeflater.close();
                }
                byteArray = byteArrayOutputStream.toByteArray();
                requestStatistic.reqBodyDeflateSize = iWriteTo;
                try {
                    if (byteArray == null || byteArray.length <= 0) {
                        obj = "uplinkEncodeUpdateOpened";
                        str3 = "anet.Request";
                    } else {
                        obj = "uplinkEncodeUpdateOpened";
                        try {
                            if (byteArray.length < requestStatistic.reqBodyDeflateSize) {
                                builder.setBody(new ByteArrayEntry(byteArray));
                                builder.addHeader(Constants.Protocol.CONTENT_LENGTH, String.valueOf(byteArray.length));
                                builder.addHeader(Constants.Protocol.CONTENT_ENCODING, str);
                                requestStatistic.requestBodyCompressCostTime = System.currentTimeMillis() - jCurrentTimeMillis;
                                requestStatistic.requestBodyCompressRet = 1;
                                ALog.m356e("anet.Request", "[uplink encode] compressBody success, srcLen=" + requestStatistic.reqBodyDeflateSize + " ,compressBody len=" + byteArray.length + " cost time=" + requestStatistic.requestBodyCompressCostTime + " ,get bodyByteTime=" + requestStatistic.requestBodyByteTime + " ,encodeType=" + str, this.seq, obj, Boolean.valueOf(requestStatistic.isUplinkEncodeUpdateOpened));
                                return 1;
                            }
                            str3 = "anet.Request";
                        } catch (Throwable th) {
                            th = th;
                            r13 = "anet.Request";
                            i = 0;
                            str2 = r13;
                            requestStatistic.requestBodyCompressRet = i;
                            ALog.m356e(str2, "[uplink encode] compressBody fail, encodeType=" + str + " ,e=" + th.toString(), this.seq, obj, Boolean.valueOf(requestStatistic.isUplinkEncodeUpdateOpened));
                            if (requestStatistic.requestBodyCompressCostTime <= 0) {
                                return 0;
                            }
                            requestStatistic.requestBodyCompressCostTime = System.currentTimeMillis() - jCurrentTimeMillis;
                            return 0;
                        }
                    }
                    requestStatistic.requestBodyCompressCostTime = System.currentTimeMillis() - jCurrentTimeMillis;
                    ALog.m356e(str3, "[uplink encode] not need compressBody, srcLen=" + requestStatistic.reqBodyDeflateSize + " ,compressBody len=" + byteArray.length + " cost time=" + requestStatistic.requestBodyCompressCostTime + " ,get bodyByteTime=" + requestStatistic.requestBodyByteTime + " ,encodeType=" + str, this.seq, obj, Boolean.valueOf(requestStatistic.isUplinkEncodeUpdateOpened));
                    return -1;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                str2 = "anet.Request";
                obj = "uplinkEncodeUpdateOpened";
                i = 0;
                requestStatistic.requestBodyCompressRet = i;
                ALog.m356e(str2, "[uplink encode] compressBody fail, encodeType=" + str + " ,e=" + th.toString(), this.seq, obj, Boolean.valueOf(requestStatistic.isUplinkEncodeUpdateOpened));
                if (requestStatistic.requestBodyCompressCostTime <= 0) {
                }
            }
        } catch (Throwable th4) {
            th = th4;
            obj = "uplinkEncodeUpdateOpened";
            r13 = "anet.Request";
        }
    }

    public boolean containsBody() {
        return this.body != null;
    }

    public String getBizId() {
        return this.bizId;
    }

    public String getSeq() {
        return this.seq;
    }

    public int getReadTimeout() {
        return this.readTimeout;
    }

    public int getConnectTimeout() {
        return this.connectTimeout;
    }

    public boolean isAllowRequestInBg() {
        return this.allowRequestInBg;
    }

    public final void formatUrl() {
        String strEncodeQueryParams = Utils.encodeQueryParams(this.params, getContentEncoding());
        if (!TextUtils.isEmpty(strEncodeQueryParams)) {
            if (!Method.requiresRequestBody(this.method) || this.body != null) {
                String strUrlString = this.originUrl.urlString();
                StringBuilder sb = new StringBuilder(strUrlString);
                if (sb.indexOf("?") == -1) {
                    sb.append('?');
                } else if (strUrlString.charAt(strUrlString.length() - 1) != '&') {
                    sb.append(Typography.amp);
                }
                sb.append(strEncodeQueryParams);
                HttpUrl httpUrl = HttpUrl.parse(sb.toString());
                if (httpUrl != null) {
                    this.formattedUrl = httpUrl;
                }
            } else {
                try {
                    this.body = new ByteArrayEntry(strEncodeQueryParams.getBytes(getContentEncoding()));
                    this.headers.put("Content-Type", "application/x-www-form-urlencoded; charset=" + getContentEncoding());
                } catch (UnsupportedEncodingException unused) {
                }
            }
        }
        if (this.formattedUrl == null) {
            this.formattedUrl = this.originUrl;
        }
    }

    public static class Builder {
        public boolean allowRequestInBg;
        public String bizId;
        public BodyEntry body;
        public String charset;
        public HttpUrl formattedUrl;
        public HostnameVerifier hostnameVerifier;
        public HttpUrl originUrl;
        public Map<String, String> params;
        public String seq;
        public SSLSocketFactory sslSocketFactory;
        public String method = "GET";
        public Map<String, String> headers = new HashMap();
        public boolean isRedirectEnable = true;
        public int redirectTimes = 0;
        public int connectTimeout = 10000;
        public int readTimeout = 10000;

        /* JADX INFO: renamed from: rs */
        public RequestStatistic f127rs = null;

        public Builder setUrl(HttpUrl httpUrl) {
            this.originUrl = httpUrl;
            this.formattedUrl = null;
            return this;
        }

        public Builder setUrl(String str) {
            HttpUrl httpUrl = HttpUrl.parse(str);
            this.originUrl = httpUrl;
            this.formattedUrl = null;
            if (httpUrl != null) {
                return this;
            }
            throw new IllegalArgumentException("toURL is invalid! toURL = " + str);
        }

        public Builder setMethod(String str) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("method is null or empty");
            }
            if ("GET".equalsIgnoreCase(str)) {
                this.method = "GET";
            } else if ("POST".equalsIgnoreCase(str)) {
                this.method = "POST";
            } else if ("OPTIONS".equalsIgnoreCase(str)) {
                this.method = "OPTIONS";
            } else if ("HEAD".equalsIgnoreCase(str)) {
                this.method = "HEAD";
            } else if ("PUT".equalsIgnoreCase(str)) {
                this.method = "PUT";
            } else if ("DELETE".equalsIgnoreCase(str)) {
                this.method = "DELETE";
            } else {
                this.method = "GET";
            }
            return this;
        }

        public Builder setHeaders(Map<String, String> map) {
            this.headers.clear();
            if (map != null) {
                this.headers.putAll(map);
            }
            return this;
        }

        public Builder addHeader(String str, String str2) {
            this.headers.put(str, str2);
            return this;
        }

        public Builder setParams(Map<String, String> map) {
            this.params = map;
            this.formattedUrl = null;
            return this;
        }

        public Builder addParam(String str, String str2) {
            if (this.params == null) {
                this.params = new HashMap();
            }
            this.params.put(str, str2);
            this.formattedUrl = null;
            return this;
        }

        public Builder setCharset(String str) {
            this.charset = str;
            this.formattedUrl = null;
            return this;
        }

        public Builder setBody(BodyEntry bodyEntry) {
            this.body = bodyEntry;
            return this;
        }

        public Builder setRedirectEnable(boolean z) {
            this.isRedirectEnable = z;
            return this;
        }

        public Builder setRedirectTimes(int i) {
            this.redirectTimes = i;
            return this;
        }

        public Builder setHostnameVerifier(HostnameVerifier hostnameVerifier) {
            this.hostnameVerifier = hostnameVerifier;
            return this;
        }

        public Builder setSslSocketFactory(SSLSocketFactory sSLSocketFactory) {
            this.sslSocketFactory = sSLSocketFactory;
            return this;
        }

        public Builder setBizId(String str) {
            this.bizId = str;
            return this;
        }

        public Builder setSeq(String str) {
            this.seq = str;
            return this;
        }

        public Builder setReadTimeout(int i) {
            if (i > 0) {
                this.readTimeout = i;
            }
            return this;
        }

        public Builder setConnectTimeout(int i) {
            if (i > 0) {
                this.connectTimeout = i;
            }
            return this;
        }

        public Builder setRequestStatistic(RequestStatistic requestStatistic) {
            this.f127rs = requestStatistic;
            return this;
        }

        public Builder setAllowRequestInBg(boolean z) {
            this.allowRequestInBg = z;
            return this;
        }

        public Request build() {
            if (this.body == null && this.params == null && Method.requiresRequestBody(this.method)) {
                ALog.m356e("anet.Request", "method " + this.method + " must have a request body", null, new Object[0]);
            }
            if (this.body != null && !Method.permitsRequestBody(this.method)) {
                ALog.m356e("anet.Request", "method " + this.method + " should not have a request body", null, new Object[0]);
                this.body = null;
            }
            BodyEntry bodyEntry = this.body;
            if (bodyEntry != null && bodyEntry.getContentType() != null) {
                addHeader("Content-Type", this.body.getContentType());
            }
            return new Request(this);
        }
    }
}
