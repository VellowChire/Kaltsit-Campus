package org.android.spdy;

import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import org.android.adapter.SwitchConfig;

/* JADX INFO: loaded from: classes8.dex */
public final class SpdyRequest {
    public static final String GET_METHOD = "GET";
    public static final String POST_METHOD = "POST";
    private static final String TAG = "tnetsdk.SpdyRequest";
    private int bodyRdTimeoutMs;
    private int connectionTimeoutMs;
    private String domain;
    private Map<String, String> extHead;
    private String host;
    private String method;
    private int port;
    private RequestPriority priority;
    private String proxyIp;
    private int proxyPort;
    private int requestFecDownSize;
    private int requestFecUpSize;
    private int requestRdTimeoutMs;
    private int requestRecvRateBps;
    private int requestTimeoutMs;
    private int retryTimes;
    private URL url;

    public SpdyRequest(URL url, String str, String str2, int i, String str3, int i2, String str4, RequestPriority requestPriority, int i3, int i4, int i5) {
        this.domain = "";
        this.proxyIp = "0.0.0.0";
        this.proxyPort = 0;
        this.extHead = new HashMap(5);
        this.priority = RequestPriority.DEFAULT_PRIORITY;
        this.requestTimeoutMs = 20000;
        this.requestRdTimeoutMs = 0;
        this.bodyRdTimeoutMs = 0;
        this.connectionTimeoutMs = 0;
        this.retryTimes = 0;
        this.requestRecvRateBps = 0;
        this.requestFecDownSize = 0;
        this.requestFecUpSize = 0;
        this.url = url;
        if (str != null) {
            this.domain = str;
        }
        this.host = str2;
        this.port = i;
        if (str3 != null && i2 != 0) {
            this.proxyIp = str3;
            this.proxyPort = i2;
        }
        this.method = str4;
        if (requestPriority != null) {
            this.priority = requestPriority;
        }
        this.requestTimeoutMs = i3;
        this.connectionTimeoutMs = i4;
        this.retryTimes = i5;
    }

    public SpdyRequest(URL url, String str, int i, String str2, int i2, String str3, RequestPriority requestPriority, int i3, int i4, int i5) {
        this(url, null, str, i, str2, i2, str3, requestPriority, i3, i4, i5);
    }

    public SpdyRequest(URL url, String str, String str2, int i, String str3, RequestPriority requestPriority) {
        this(url, str, str2, i, null, 0, str3, requestPriority, 0, 0, 0);
    }

    public SpdyRequest(URL url, String str, int i, String str2, RequestPriority requestPriority) {
        this(url, str, i, null, 0, str2, requestPriority, 0, 0, 0);
    }

    public SpdyRequest(URL url, String str, String str2, RequestPriority requestPriority, int i, int i2) {
        this.domain = "";
        this.proxyIp = "0.0.0.0";
        this.proxyPort = 0;
        this.extHead = new HashMap(5);
        this.priority = RequestPriority.DEFAULT_PRIORITY;
        this.requestTimeoutMs = 20000;
        this.requestRdTimeoutMs = 0;
        this.bodyRdTimeoutMs = 0;
        this.connectionTimeoutMs = 0;
        this.retryTimes = 0;
        this.requestRecvRateBps = 0;
        this.requestFecDownSize = 0;
        this.requestFecUpSize = 0;
        this.url = url;
        if (str != null) {
            this.domain = str;
        }
        this.host = url.getHost();
        int port = url.getPort();
        this.port = port;
        if (port < 0) {
            this.port = url.getDefaultPort();
        }
        this.method = str2;
        if (requestPriority != null) {
            this.priority = requestPriority;
        }
        this.requestTimeoutMs = i;
        this.connectionTimeoutMs = i2;
    }

    public SpdyRequest(URL url, String str, RequestPriority requestPriority, int i, int i2) {
        this(url, (String) null, str, requestPriority, i, i2);
    }

    public SpdyRequest(URL url, String str, String str2, RequestPriority requestPriority) {
        this(url, str, str2, requestPriority, 0, 0);
    }

    public SpdyRequest(URL url, String str, RequestPriority requestPriority) {
        this(url, str, requestPriority, 0, 0);
    }

    public SpdyRequest(URL url, String str, String str2) {
        this(url, str, str2, (RequestPriority) null, 0, 0);
    }

    public SpdyRequest(URL url, String str) {
        this(url, str, (RequestPriority) null, 0, 0);
    }

    public void setRequestRdTimeoutMs(int i) {
        if (i >= 0) {
            this.requestRdTimeoutMs = i;
        }
    }

    public void setRequestTimeoutMs(int i) {
        if (i >= 0) {
            this.requestTimeoutMs = i;
        }
    }

    public void setRequestRecvRateBps(int i) {
        if (i > 0) {
            this.requestRecvRateBps = i;
        }
    }

    public int getRequestRecvRateBps() {
        return this.requestRecvRateBps;
    }

    public void setRequestFecSize(int i) {
        if (i > 0) {
            this.requestFecDownSize = i;
        }
    }

    public int getRequestFecSize() {
        return this.requestFecDownSize;
    }

    public void setRequestFecUpSize(int i) {
        if (i > 0) {
            this.requestFecUpSize = i;
        }
    }

    public int getRequestFecUpSize() {
        return this.requestFecUpSize;
    }

    public void addHeader(String str, String str2) {
        this.extHead.put(str, str2);
    }

    public void addHeaders(Map<String, String> map) {
        this.extHead.putAll(map);
    }

    public URL getUrl() {
        return this.url;
    }

    public String getMethod() {
        return this.method;
    }

    public void setRequestPriority(RequestPriority requestPriority) {
        if (requestPriority != null) {
            this.priority = requestPriority;
        }
    }

    public int getPriority() {
        return this.priority.getPriorityInt();
    }

    private String getPath() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.url.getPath());
        if (this.url.getQuery() != null) {
            sb.append("?");
            sb.append(this.url.getQuery());
        }
        if (this.url.getRef() != null) {
            sb.append("#");
            sb.append(this.url.getRef());
        }
        if (sb.length() == 0) {
            sb.append(DXTemplateNamePathUtil.DIR);
        }
        return sb.toString();
    }

    public Map<String, String> getHeaders() {
        HashMap map = new HashMap(5);
        map.put(":path", getPath());
        map.put(":method", this.method);
        map.put(":version", "HTTP/1.1");
        map.put(":host", this.url.getAuthority());
        map.put(":scheme", this.url.getProtocol());
        Map<String, String> map2 = this.extHead;
        if (map2 != null && map2.size() > 0) {
            map.putAll(this.extHead);
        }
        return map;
    }

    public String getUrlPath() {
        return this.url.getProtocol() + "://" + this.url.getAuthority() + getPath();
    }

    public String getHost() {
        return this.host;
    }

    public int getPort() {
        int i = this.port;
        if (i < 0) {
            return 80;
        }
        return i;
    }

    public String getProxyIp() {
        return this.proxyIp;
    }

    public int getProxyPort() {
        return this.proxyPort;
    }

    public void setDomain(String str) {
        this.domain = str;
    }

    public String getDomain() {
        return this.domain;
    }

    public String getAuthority() {
        return this.host + SymbolExpUtil.SYMBOL_COLON + Integer.toString(this.port) + "/" + this.proxyIp + SymbolExpUtil.SYMBOL_COLON + this.proxyPort;
    }

    public int getRequestTimeoutMs() {
        return this.requestTimeoutMs;
    }

    public int getConnectionTimeoutMs() {
        return this.connectionTimeoutMs;
    }

    public int getRequestRdTimeoutMs() {
        return this.requestRdTimeoutMs;
    }

    public int getBodyRdTimeoutMs() {
        return this.bodyRdTimeoutMs;
    }

    public int getRetryTimes() {
        return this.retryTimes;
    }

    public void optimizeRequestTimeout() {
        int requestReadIdleTimeoutMsNormal;
        long bodyReadIdleTimeoutMsNormal;
        int i;
        try {
            if (SwitchConfig.isRequestReadIdleTimeoutEnable() && SwitchConfig.isRequestReadIdleTimeoutABEnable() && !SwitchConfig.isInRequestTimeoutURLBlockList(this.url)) {
                if (SwitchConfig.isInRequestFastTimeoutWhiteURL(this.url, "fast")) {
                    requestReadIdleTimeoutMsNormal = (int) SwitchConfig.getRequestReadIdleTimeoutMsFast();
                    bodyReadIdleTimeoutMsNormal = SwitchConfig.getBodyReadIdleTimeoutMsFast();
                } else {
                    if (!SwitchConfig.isInRequestFastTimeoutWhiteURL(this.url, "normal")) {
                        return;
                    }
                    requestReadIdleTimeoutMsNormal = (int) SwitchConfig.getRequestReadIdleTimeoutMsNormal();
                    bodyReadIdleTimeoutMsNormal = SwitchConfig.getBodyReadIdleTimeoutMsNormal();
                }
                int i2 = (int) bodyReadIdleTimeoutMsNormal;
                if (requestReadIdleTimeoutMsNormal > 0 && ((i = this.requestRdTimeoutMs) <= 0 || i > requestReadIdleTimeoutMsNormal)) {
                    this.requestRdTimeoutMs = requestReadIdleTimeoutMsNormal;
                }
                if (SwitchConfig.isBodyReadIdleTimeoutABEnable()) {
                    this.bodyRdTimeoutMs = i2;
                }
            }
        } catch (Throwable unused) {
        }
    }
}
