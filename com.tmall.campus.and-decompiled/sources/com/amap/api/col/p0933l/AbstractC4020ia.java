package com.amap.api.col.p0933l;

import android.text.TextUtils;
import com.amap.api.col.p0933l.C4012ht;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import java.net.Proxy;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.amap.api.col.3l.ia */
/* JADX INFO: compiled from: Request.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4020ia {
    public static final int DEFAULT_RETRY_TIMEOUT = 5000;

    /* JADX INFO: renamed from: d */
    private String f7352d;

    /* JADX INFO: renamed from: e */
    private boolean f7353e;

    /* JADX INFO: renamed from: f */
    private boolean f7354f;

    /* JADX INFO: renamed from: o */
    C4012ht.a f7360o;

    /* JADX INFO: renamed from: l */
    int f7357l = 20000;

    /* JADX INFO: renamed from: m */
    int f7358m = 20000;

    /* JADX INFO: renamed from: n */
    Proxy f7359n = null;

    /* JADX INFO: renamed from: a */
    private boolean f7349a = false;

    /* JADX INFO: renamed from: b */
    private int f7350b = 20000;

    /* JADX INFO: renamed from: c */
    private boolean f7351c = true;

    /* JADX INFO: renamed from: g */
    private a f7355g = a.NORMAL;

    /* JADX INFO: renamed from: h */
    private b f7356h = b.FIRST_NONDEGRADE;

    public byte[] getEntityBytes() {
        return null;
    }

    public abstract Map<String, String> getParams();

    public abstract Map<String, String> getRequestHead();

    public abstract String getURL();

    public C4012ht.a getUrlConnectionImpl() {
        return null;
    }

    public boolean isIgnoreGZip() {
        return false;
    }

    public boolean isSupportIPV6() {
        return false;
    }

    public void setUrlConnectionImpl(C4012ht.a aVar) {
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.ia$a */
    /* JADX INFO: compiled from: Request.java */
    public enum a {
        NORMAL(0),
        INTERRUPT_IO(1),
        NEVER(2),
        FIX(3),
        SINGLE(4);


        /* JADX INFO: renamed from: f */
        private int f7367f;

        a(int i) {
            this.f7367f = i;
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.ia$b */
    /* JADX INFO: compiled from: Request.java */
    public enum b {
        FIRST_NONDEGRADE(0),
        NEVER_GRADE(1),
        DEGRADE_BYERROR(2),
        DEGRADE_ONLY(3),
        FIX_NONDEGRADE(4),
        FIX_DEGRADE_BYERROR(5),
        FIX_DEGRADE_ONLY(6);


        /* JADX INFO: renamed from: h */
        private int f7376h;

        b(int i) {
            this.f7376h = i;
        }

        /* JADX INFO: renamed from: a */
        public final int m5067a() {
            return this.f7376h;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m5068b() {
            int i = this.f7376h;
            return i == FIRST_NONDEGRADE.f7376h || i == NEVER_GRADE.f7376h || i == FIX_NONDEGRADE.f7376h;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m5069c() {
            int i = this.f7376h;
            return i == DEGRADE_BYERROR.f7376h || i == DEGRADE_ONLY.f7376h || i == FIX_DEGRADE_BYERROR.f7376h || i == FIX_DEGRADE_ONLY.f7376h;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m5070d() {
            int i = this.f7376h;
            return i == DEGRADE_BYERROR.f7376h || i == FIX_DEGRADE_BYERROR.f7376h;
        }

        /* JADX INFO: renamed from: e */
        public final boolean m5071e() {
            return this.f7376h == NEVER_GRADE.f7376h;
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.ia$c */
    /* JADX INFO: compiled from: Request.java */
    public enum c {
        HTTP(0),
        HTTPS(1);


        /* JADX INFO: renamed from: c */
        private int f7380c;

        c(int i) {
            this.f7380c = i;
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m5065a() {
        return m5064a(getURL());
    }

    /* JADX INFO: renamed from: a */
    private String m5064a(String str) {
        byte[] entityBytes = getEntityBytes();
        if (entityBytes == null || entityBytes.length == 0) {
            return str;
        }
        Map<String, String> params = getParams();
        HashMap<String, String> map = C4012ht.f7253e;
        if (map != null) {
            if (params != null) {
                params.putAll(map);
            } else {
                params = map;
            }
        }
        if (params == null) {
            return str;
        }
        String strM5007a = C4016hx.m5007a(params);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append("?");
        stringBuffer.append(strM5007a);
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: b */
    public final String m5066b() {
        return m5064a(getIPV6URL());
    }

    public String getIPDNSName() {
        return "";
    }

    public boolean isIPRequest() {
        return !TextUtils.isEmpty(getIPDNSName());
    }

    public String getIPV6URL() {
        return getURL();
    }

    public final void setConnectionTimeout(int i) {
        this.f7357l = i;
    }

    public final void setSoTimeout(int i) {
        this.f7358m = i;
    }

    public int getConntectionTimeout() {
        return this.f7357l;
    }

    public int getSoTimeout() {
        return this.f7358m;
    }

    public final void setProxy(Proxy proxy) {
        this.f7359n = proxy;
    }

    public Proxy getProxy() {
        return this.f7359n;
    }

    public String getSDKName() {
        return "";
    }

    public void setDegradeAbility(a aVar) {
        this.f7355g = aVar;
    }

    public a getDegradeAbility() {
        return this.f7355g;
    }

    public boolean isBinary() {
        return this.f7349a;
    }

    public void setBinary(boolean z) {
        this.f7349a = z;
    }

    public boolean isHttps() {
        return this.f7354f;
    }

    public void setHttpProtocol(c cVar) {
        this.f7354f = cVar == c.HTTPS;
    }

    public b getDegradeType() {
        return this.f7356h;
    }

    public void setDegradeType(b bVar) {
        this.f7356h = bVar;
    }

    public int getReal_max_timeout() {
        return this.f7350b;
    }

    public void setReal_max_timeout(int i) {
        this.f7350b = i;
    }

    public boolean isHostToIP() {
        return this.f7351c;
    }

    public void setHostToIP(boolean z) {
        this.f7351c = z;
    }

    public String getNon_degrade_final_Host() {
        return this.f7352d;
    }

    public void setNon_degrade_final_Host(String str) {
        this.f7352d = str;
    }

    public boolean isIPV6Request() {
        return this.f7353e;
    }

    public void setIPV6Request(boolean z) {
        this.f7353e = z;
    }

    public String parseSdkNameFromRequest() {
        String sDKName;
        try {
            sDKName = getSDKName();
        } catch (Throwable th) {
            th = th;
            sDKName = "";
        }
        try {
            if (TextUtils.isEmpty(sDKName)) {
                if (this.f7349a) {
                    sDKName = parseSDKNameFromPlatInfo(((AbstractC4013hu) this).mo4980g());
                } else {
                    sDKName = parseSdkNameFromHeader(getRequestHead());
                }
            }
        } catch (Throwable th2) {
            th = th2;
            C3984gs.m4765a(th, "ht", "pnfr");
        }
        return sDKName;
    }

    public String parseSdkNameFromHeader(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        try {
            if (map.containsKey("platinfo")) {
                return parseSDKNameFromPlatInfo(map.get("platinfo"));
            }
            return null;
        } catch (Throwable th) {
            C3984gs.m4765a(th, "ht", "pnfh");
            return null;
        }
    }

    public String parseSDKNameFromPlatInfo(String str) {
        String str2;
        String strTrim = "";
        try {
            if (!TextUtils.isEmpty(str)) {
                String[] strArrSplit = str.split("&");
                if (strArrSplit.length > 1) {
                    int length = strArrSplit.length;
                    int i = 0;
                    String str3 = "";
                    while (true) {
                        if (i >= length) {
                            str2 = "";
                            break;
                        }
                        str2 = strArrSplit[i];
                        if (str2.contains("sdkversion")) {
                            str3 = str2;
                        }
                        if (str2.contains(InnoMain.INNO_KEY_PRODUCT)) {
                            break;
                        }
                        i++;
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        String[] strArrSplit2 = str2.split("=");
                        if (strArrSplit2.length > 1) {
                            strTrim = strArrSplit2[1].trim();
                            if (!TextUtils.isEmpty(str3) && TextUtils.isEmpty(C3972gg.m4701a(strTrim))) {
                                String[] strArrSplit3 = str3.split("=");
                                if (strArrSplit3.length > 1) {
                                    C3972gg.m4702a(strTrim, strArrSplit3[1].trim());
                                }
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            C3984gs.m4765a(th, "ht", "pnfp");
        }
        return strTrim;
    }
}
