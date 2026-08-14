package com.amap.api.col.p094s;

import com.amap.api.maps.AMapException;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.amap.api.col.s.bq */
/* JADX INFO: compiled from: AMapCoreException.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4160bq extends Exception {

    /* JADX INFO: renamed from: a */
    private String f8313a;

    /* JADX INFO: renamed from: b */
    private String f8314b;

    /* JADX INFO: renamed from: c */
    private String f8315c;

    /* JADX INFO: renamed from: d */
    private String f8316d;

    /* JADX INFO: renamed from: e */
    private String f8317e;

    /* JADX INFO: renamed from: f */
    private int f8318f;

    /* JADX INFO: renamed from: g */
    private int f8319g;

    /* JADX INFO: renamed from: h */
    private volatile boolean f8320h;

    /* JADX INFO: renamed from: i */
    private String f8321i;

    /* JADX INFO: renamed from: j */
    private Map<String, List<String>> f8322j;

    public C4160bq(String str) {
        super(str);
        this.f8313a = AMapException.ERROR_UNKNOWN;
        this.f8314b = "";
        this.f8315c = "";
        this.f8316d = "1900";
        this.f8317e = "UnknownError";
        this.f8318f = -1;
        this.f8319g = -1;
        this.f8320h = false;
        this.f8313a = str;
        if ("IO 操作异常 - IOException".equals(str)) {
            this.f8318f = 21;
            this.f8316d = "1902";
            this.f8317e = "IOException";
        } else if (AMapException.ERROR_SOCKET.equals(str)) {
            this.f8318f = 22;
        } else if ("socket 连接超时 - SocketTimeoutException".equals(str)) {
            this.f8318f = 23;
            this.f8316d = "1802";
            this.f8317e = "SocketTimeoutException";
        } else if ("无效的参数 - IllegalArgumentException".equals(str)) {
            this.f8318f = 24;
            this.f8316d = "1901";
            this.f8317e = "IllegalArgumentException";
        } else if ("空指针异常 - NullPointException".equals(str)) {
            this.f8318f = 25;
            this.f8316d = "1903";
            this.f8317e = "NullPointException";
        } else if ("url异常 - MalformedURLException".equals(str)) {
            this.f8318f = 26;
            this.f8316d = "1803";
            this.f8317e = "MalformedURLException";
        } else if ("未知主机 - UnKnowHostException".equals(str)) {
            this.f8318f = 27;
            this.f8316d = "1804";
            this.f8317e = "UnknownHostException";
        } else if (AMapException.ERROR_UNKNOW_SERVICE.equals(str)) {
            this.f8318f = 28;
            this.f8316d = "1805";
            this.f8317e = "CannotConnectToHostException";
        } else if ("协议解析错误 - ProtocolException".equals(str)) {
            this.f8318f = 29;
            this.f8316d = "1801";
            this.f8317e = "ProtocolException";
        } else if (AMapException.ERROR_CONNECTION.equals(str)) {
            this.f8318f = 30;
            this.f8316d = "1806";
            this.f8317e = "ConnectionException";
        } else if ("服务QPS超限".equalsIgnoreCase(str)) {
            this.f8318f = 30;
            this.f8316d = "2001";
            this.f8317e = "ConnectionException";
        } else if (AMapException.ERROR_UNKNOWN.equals(str)) {
            this.f8318f = 31;
        } else if (AMapException.ERROR_FAILURE_AUTH.equals(str)) {
            this.f8318f = 32;
        } else if ("requeust is null".equals(str)) {
            this.f8318f = 1;
        } else if ("request url is empty".equals(str)) {
            this.f8318f = 2;
        } else if ("response is null".equals(str)) {
            this.f8318f = 3;
        } else if ("thread pool has exception".equals(str)) {
            this.f8318f = 4;
        } else if ("sdk name is invalid".equals(str)) {
            this.f8318f = 5;
        } else if ("sdk info is null".equals(str)) {
            this.f8318f = 6;
        } else if ("sdk packages is null".equals(str)) {
            this.f8318f = 7;
        } else if ("线程池为空".equals(str)) {
            this.f8318f = 8;
        } else if ("获取对象错误".equals(str)) {
            this.f8318f = 101;
        } else if ("DNS解析失败".equals(str)) {
            this.f8318f = 3;
        } else {
            this.f8318f = -1;
        }
        if ("IO 操作异常 - IOException".equals(str)) {
            this.f8319g = 7;
            return;
        }
        if (AMapException.ERROR_SOCKET.equals(str)) {
            this.f8319g = 6;
            return;
        }
        if ("socket 连接超时 - SocketTimeoutException".equals(str)) {
            this.f8319g = 2;
            return;
        }
        if (!"未知主机 - UnKnowHostException".equals(str)) {
            if (AMapException.ERROR_CONNECTION.equals(str)) {
                this.f8319g = 6;
                return;
            } else if (!AMapException.ERROR_UNKNOWN.equals(str) && "DNS解析失败".equals(str)) {
                this.f8319g = 3;
                return;
            }
        }
        this.f8319g = 9;
    }

    public C4160bq(String str, String str2, String str3) {
        this(str);
        this.f8314b = str2;
        this.f8315c = str3;
    }

    /* JADX INFO: renamed from: a */
    public final String m5905a() {
        return this.f8313a;
    }

    /* JADX INFO: renamed from: b */
    public final String m5908b() {
        return this.f8316d;
    }

    /* JADX INFO: renamed from: c */
    public final String m5909c() {
        return this.f8317e;
    }

    /* JADX INFO: renamed from: d */
    public final String m5910d() {
        return this.f8314b;
    }

    /* JADX INFO: renamed from: e */
    public final String m5911e() {
        return this.f8315c;
    }

    /* JADX INFO: renamed from: f */
    public final int m5912f() {
        return this.f8318f;
    }

    /* JADX INFO: renamed from: g */
    public final int m5913g() {
        return this.f8319g;
    }

    /* JADX INFO: renamed from: h */
    public final int m5914h() {
        this.f8319g = 10;
        return 10;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m5915i() {
        return this.f8320h;
    }

    /* JADX INFO: renamed from: j */
    public final void m5916j() {
        this.f8320h = true;
    }

    /* JADX INFO: renamed from: a */
    public final void m5906a(String str) {
        this.f8321i = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m5907a(Map<String, List<String>> map) {
        this.f8322j = map;
    }
}
