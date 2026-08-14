package com.amap.api.col.p0933l;

import com.amap.api.maps.AMapException;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.amap.api.col.3l.ff */
/* JADX INFO: compiled from: AMapCoreException.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3944ff extends Exception {

    /* JADX INFO: renamed from: a */
    private String f6671a;

    /* JADX INFO: renamed from: b */
    private String f6672b;

    /* JADX INFO: renamed from: c */
    private String f6673c;

    /* JADX INFO: renamed from: d */
    private String f6674d;

    /* JADX INFO: renamed from: e */
    private String f6675e;

    /* JADX INFO: renamed from: f */
    private int f6676f;

    /* JADX INFO: renamed from: g */
    private int f6677g;

    /* JADX INFO: renamed from: h */
    private volatile boolean f6678h;

    /* JADX INFO: renamed from: i */
    private String f6679i;

    /* JADX INFO: renamed from: j */
    private Map<String, List<String>> f6680j;

    public C3944ff(String str) {
        super(str);
        this.f6671a = AMapException.ERROR_UNKNOWN;
        this.f6672b = "";
        this.f6673c = "";
        this.f6674d = "1900";
        this.f6675e = "UnknownError";
        this.f6676f = -1;
        this.f6677g = -1;
        this.f6678h = false;
        this.f6671a = str;
        if ("IO 操作异常 - IOException".equals(str)) {
            this.f6676f = 21;
            this.f6674d = "1902";
            this.f6675e = "IOException";
        } else if (AMapException.ERROR_SOCKET.equals(str)) {
            this.f6676f = 22;
        } else if ("socket 连接超时 - SocketTimeoutException".equals(str)) {
            this.f6676f = 23;
            this.f6674d = "1802";
            this.f6675e = "SocketTimeoutException";
        } else if ("无效的参数 - IllegalArgumentException".equals(str)) {
            this.f6676f = 24;
            this.f6674d = "1901";
            this.f6675e = "IllegalArgumentException";
        } else if ("空指针异常 - NullPointException".equals(str)) {
            this.f6676f = 25;
            this.f6674d = "1903";
            this.f6675e = "NullPointException";
        } else if ("url异常 - MalformedURLException".equals(str)) {
            this.f6676f = 26;
            this.f6674d = "1803";
            this.f6675e = "MalformedURLException";
        } else if ("未知主机 - UnKnowHostException".equals(str)) {
            this.f6676f = 27;
            this.f6674d = "1804";
            this.f6675e = "UnknownHostException";
        } else if (AMapException.ERROR_UNKNOW_SERVICE.equals(str)) {
            this.f6676f = 28;
            this.f6674d = "1805";
            this.f6675e = "CannotConnectToHostException";
        } else if ("协议解析错误 - ProtocolException".equals(str)) {
            this.f6676f = 29;
            this.f6674d = "1801";
            this.f6675e = "ProtocolException";
        } else if (AMapException.ERROR_CONNECTION.equals(str)) {
            this.f6676f = 30;
            this.f6674d = "1806";
            this.f6675e = "ConnectionException";
        } else if ("服务QPS超限".equalsIgnoreCase(str)) {
            this.f6676f = 30;
            this.f6674d = "2001";
            this.f6675e = "ConnectionException";
        } else if (AMapException.ERROR_UNKNOWN.equals(str)) {
            this.f6676f = 31;
        } else if (AMapException.ERROR_FAILURE_AUTH.equals(str)) {
            this.f6676f = 32;
        } else if ("requeust is null".equals(str)) {
            this.f6676f = 1;
        } else if ("request url is empty".equals(str)) {
            this.f6676f = 2;
        } else if ("response is null".equals(str)) {
            this.f6676f = 3;
        } else if ("thread pool has exception".equals(str)) {
            this.f6676f = 4;
        } else if ("sdk name is invalid".equals(str)) {
            this.f6676f = 5;
        } else if ("sdk info is null".equals(str)) {
            this.f6676f = 6;
        } else if ("sdk packages is null".equals(str)) {
            this.f6676f = 7;
        } else if ("线程池为空".equals(str)) {
            this.f6676f = 8;
        } else if ("获取对象错误".equals(str)) {
            this.f6676f = 101;
        } else if ("DNS解析失败".equals(str)) {
            this.f6676f = 3;
        } else {
            this.f6676f = -1;
        }
        if ("IO 操作异常 - IOException".equals(str)) {
            this.f6677g = 7;
            return;
        }
        if (AMapException.ERROR_SOCKET.equals(str)) {
            this.f6677g = 6;
            return;
        }
        if ("socket 连接超时 - SocketTimeoutException".equals(str)) {
            this.f6677g = 2;
            return;
        }
        if (!"未知主机 - UnKnowHostException".equals(str)) {
            if (AMapException.ERROR_CONNECTION.equals(str)) {
                this.f6677g = 6;
                return;
            } else if (!AMapException.ERROR_UNKNOWN.equals(str) && "DNS解析失败".equals(str)) {
                this.f6677g = 3;
                return;
            }
        }
        this.f6677g = 9;
    }

    public C3944ff(String str, String str2, String str3) {
        this(str);
        this.f6672b = str2;
        this.f6673c = str3;
    }

    /* JADX INFO: renamed from: a */
    public final String m4271a() {
        return this.f6671a;
    }

    /* JADX INFO: renamed from: b */
    public final String m4275b() {
        return this.f6674d;
    }

    /* JADX INFO: renamed from: c */
    public final String m4276c() {
        return this.f6675e;
    }

    /* JADX INFO: renamed from: d */
    public final String m4277d() {
        return this.f6672b;
    }

    /* JADX INFO: renamed from: e */
    public final String m4278e() {
        return this.f6673c;
    }

    /* JADX INFO: renamed from: a */
    public final void m4272a(int i) {
        this.f6676f = i;
    }

    /* JADX INFO: renamed from: f */
    public final int m4279f() {
        return this.f6676f;
    }

    /* JADX INFO: renamed from: g */
    public final int m4280g() {
        return this.f6677g;
    }

    /* JADX INFO: renamed from: h */
    public final int m4281h() {
        this.f6677g = 10;
        return 10;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m4282i() {
        return this.f6678h;
    }

    /* JADX INFO: renamed from: j */
    public final void m4283j() {
        this.f6678h = true;
    }

    /* JADX INFO: renamed from: a */
    public final void m4273a(String str) {
        this.f6679i = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m4274a(Map<String, List<String>> map) {
        this.f6680j = map;
    }
}
