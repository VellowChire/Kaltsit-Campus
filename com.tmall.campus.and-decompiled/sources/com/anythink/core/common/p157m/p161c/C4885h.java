package com.anythink.core.common.p157m.p161c;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.common.p157m.p160b.C4872d;
import com.anythink.core.common.p157m.p160b.C4874f;
import com.anythink.core.common.p186s.InterfaceC5100a;
import com.anythink.core.common.p202v.C5173ad;
import com.kuaishou.weapon.p887p0.C12930bg;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.m.c.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C4885h {

    /* JADX INFO: renamed from: a */
    private static final String f15024a = "HttpReqLimitInterceptor";

    /* JADX INFO: renamed from: b */
    private final Object f15025b = new Object();

    /* JADX INFO: renamed from: c */
    private final Context f15026c;

    /* JADX INFO: renamed from: d */
    private final Map<String, Long> f15027d;

    /* JADX INFO: renamed from: e */
    private final a f15028e;

    /* JADX INFO: renamed from: f */
    private long f15029f;

    public C4885h(Context context, Map<String, Long> map, a aVar) {
        this.f15026c = context;
        this.f15027d = map;
        this.f15028e = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e5 A[Catch: all -> 0x0045, TryCatch #1 {all -> 0x0045, blocks: (B:12:0x0031, B:14:0x0040, B:31:0x0093, B:33:0x0099, B:35:0x009f, B:36:0x00ad, B:38:0x00b3, B:40:0x00bd, B:44:0x00e1, B:46:0x00e5, B:48:0x00e9, B:50:0x00ef, B:52:0x00f5, B:53:0x00f7, B:55:0x0102, B:56:0x0109, B:57:0x0111, B:42:0x00c8, B:43:0x00d7, B:58:0x011b, B:19:0x0048, B:21:0x006a, B:25:0x007a), top: B:68:0x0031, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ef A[Catch: all -> 0x0045, TryCatch #1 {all -> 0x0045, blocks: (B:12:0x0031, B:14:0x0040, B:31:0x0093, B:33:0x0099, B:35:0x009f, B:36:0x00ad, B:38:0x00b3, B:40:0x00bd, B:44:0x00e1, B:46:0x00e5, B:48:0x00e9, B:50:0x00ef, B:52:0x00f5, B:53:0x00f7, B:55:0x0102, B:56:0x0109, B:57:0x0111, B:42:0x00c8, B:43:0x00d7, B:58:0x011b, B:19:0x0048, B:21:0x006a, B:25:0x007a), top: B:68:0x0031, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0111 A[Catch: all -> 0x0045, TryCatch #1 {all -> 0x0045, blocks: (B:12:0x0031, B:14:0x0040, B:31:0x0093, B:33:0x0099, B:35:0x009f, B:36:0x00ad, B:38:0x00b3, B:40:0x00bd, B:44:0x00e1, B:46:0x00e5, B:48:0x00e9, B:50:0x00ef, B:52:0x00f5, B:53:0x00f7, B:55:0x0102, B:56:0x0109, B:57:0x0111, B:42:0x00c8, B:43:0x00d7, B:58:0x011b, B:19:0x0048, B:21:0x006a, B:25:0x007a), top: B:68:0x0031, outer: #3 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C4874f m11728a(C4872d c4872d, C4874f c4874f) {
        String str;
        long jLongValue;
        if (c4874f == null) {
            return null;
        }
        try {
            String strM11720a = m11720a(c4872d);
            if (c4872d != null) {
                str = c4872d.m11687b() + "_req_frist_timestamp";
            } else {
                str = "";
            }
            String strM11725d = m11725d(c4872d);
            long jCurrentTimeMillis = System.currentTimeMillis();
            synchronized (this.f15025b) {
                try {
                    InterfaceC5100a interfaceC5100aM14316c = C5173ad.m14316c(this.f15026c, "anythink_app_pl_cl_retry");
                    a aVar = this.f15028e;
                    if (aVar == null || aVar.f15032c) {
                        long jLongValue2 = ((Long) interfaceC5100aM14316c.mo13608b(m11727f(c4872d), 0L)).longValue();
                        String jSONObject = (String) interfaceC5100aM14316c.mo13608b(m11726e(c4872d), "");
                        boolean z = jLongValue2 > 0 && System.currentTimeMillis() - jLongValue2 <= m11718a();
                        if (!TextUtils.isEmpty(jSONObject) && z) {
                            try {
                                jSONObject = new JSONObject(jSONObject);
                            } catch (Throwable unused) {
                            }
                            try {
                                c4874f.m11691a(jSONObject);
                                c4874f.m11695b(200);
                                c4874f.m11693a(true);
                            } catch (Throwable unused2) {
                            }
                        }
                    }
                    if (!c4874f.m11698e()) {
                        long jLongValue3 = this.f15029f;
                        if (jLongValue3 <= 0) {
                            jLongValue3 = ((Long) interfaceC5100aM14316c.mo13608b(str, 0L)).longValue();
                        }
                        this.f15029f = jLongValue3;
                        if (jLongValue3 <= 0 || jCurrentTimeMillis - jLongValue3 >= m11718a()) {
                            this.f15029f = jCurrentTimeMillis;
                            interfaceC5100aM14316c.mo13603a(str, Long.valueOf(jCurrentTimeMillis));
                            jLongValue = 0;
                            if (jLongValue != (this.f15028e == null ? r3.f15030a : 5) - 1) {
                                if (this.f15029f == 0) {
                                    this.f15029f = jCurrentTimeMillis;
                                }
                                long jM11718a = this.f15029f + m11718a();
                                Map<String, Long> map = this.f15027d;
                                if (map != null) {
                                    map.put(strM11720a, Long.valueOf(jM11718a));
                                }
                                interfaceC5100aM14316c.mo13603a(strM11720a, Long.valueOf(jM11718a));
                            } else {
                                interfaceC5100aM14316c.mo13603a(strM11725d, Long.valueOf(jLongValue + 1));
                            }
                        } else {
                            jLongValue = ((Long) interfaceC5100aM14316c.mo13608b(strM11725d, 0L)).longValue();
                            if (jLongValue != (this.f15028e == null ? r3.f15030a : 5) - 1) {
                            }
                        }
                    }
                } finally {
                }
            }
        } catch (Throwable unused3) {
        }
        return c4874f;
    }

    /* JADX INFO: renamed from: a */
    public final void m11729a(C4874f c4874f, C4872d c4872d) {
        Object objM11700g = c4874f.m11700g();
        try {
            synchronized (this.f15025b) {
                try {
                    a aVar = this.f15028e;
                    if (aVar != null && aVar.f15032c && objM11700g != null) {
                        C5173ad.m14315b(this.f15026c, "anythink_app_pl_cl_retry", m11726e(c4872d), objM11700g.toString());
                        C5173ad.m14308a(this.f15026c, "anythink_app_pl_cl_retry", m11727f(c4872d), System.currentTimeMillis());
                    }
                    String strM11720a = m11720a(c4872d);
                    String strM11725d = m11725d(c4872d);
                    this.f15027d.put(strM11720a, 0L);
                    InterfaceC5100a interfaceC5100aM14316c = C5173ad.m14316c(this.f15026c, "anythink_app_pl_cl_retry");
                    interfaceC5100aM14316c.mo13603a(strM11720a, 0L);
                    interfaceC5100aM14316c.mo13603a(strM11725d, 0L);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m11720a(C4872d c4872d) {
        if (c4872d == null) {
            return "";
        }
        return c4872d.m11687b() + "_req_next_timestamp";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    private void m11721a(C4874f c4874f, C4872d c4872d, InterfaceC5100a interfaceC5100a) {
        a aVar = this.f15028e;
        if (aVar == null || aVar.f15032c) {
            long jLongValue = ((Long) interfaceC5100a.mo13608b(m11727f(c4872d), 0L)).longValue();
            String jSONObject = (String) interfaceC5100a.mo13608b(m11726e(c4872d), "");
            boolean z = jLongValue > 0 && System.currentTimeMillis() - jLongValue <= m11718a();
            if (TextUtils.isEmpty(jSONObject) || !z) {
                return;
            }
            try {
                jSONObject = new JSONObject(jSONObject);
            } catch (Throwable unused) {
            }
            try {
                c4874f.m11691a(jSONObject);
                c4874f.m11695b(200);
                c4874f.m11693a(true);
            } catch (Throwable unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m11723b(C4872d c4872d) {
        String strM11720a = m11720a(c4872d);
        String strM11725d = m11725d(c4872d);
        this.f15027d.put(strM11720a, 0L);
        InterfaceC5100a interfaceC5100aM14316c = C5173ad.m14316c(this.f15026c, "anythink_app_pl_cl_retry");
        interfaceC5100aM14316c.mo13603a(strM11720a, 0L);
        interfaceC5100aM14316c.mo13603a(strM11725d, 0L);
    }

    /* JADX INFO: renamed from: c */
    private static String m11724c(C4872d c4872d) {
        if (c4872d == null) {
            return "";
        }
        return c4872d.m11687b() + "_req_frist_timestamp";
    }

    /* JADX INFO: renamed from: d */
    private static String m11725d(C4872d c4872d) {
        if (c4872d == null) {
            return "";
        }
        return c4872d.m11687b() + "_req_count";
    }

    /* JADX INFO: renamed from: e */
    private static String m11726e(C4872d c4872d) {
        if (c4872d == null) {
            return "";
        }
        return c4872d.m11687b() + "_data";
    }

    /* JADX INFO: renamed from: f */
    private static String m11727f(C4872d c4872d) {
        if (c4872d == null) {
            return "";
        }
        return c4872d.m11687b() + "_data_timestamp";
    }

    /* JADX INFO: renamed from: a */
    private long m11719a(InterfaceC5100a interfaceC5100a, String str) {
        long j = this.f15029f;
        return j <= 0 ? ((Long) interfaceC5100a.mo13608b(str, 0L)).longValue() : j;
    }

    /* JADX INFO: renamed from: a */
    private long m11718a() {
        a aVar = this.f15028e;
        return aVar != null ? aVar.f15031b : C12930bg.f54279s;
    }

    /* JADX INFO: renamed from: b */
    private int m11722b() {
        a aVar = this.f15028e;
        if (aVar != null) {
            return aVar.f15030a;
        }
        return 5;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.m.c.h$a */
    public static class a {

        /* JADX INFO: renamed from: b */
        public long f15031b;

        /* JADX INFO: renamed from: c */
        public boolean f15032c = true;

        /* JADX INFO: renamed from: a */
        public int f15030a = 5;

        public a(long j) {
            this.f15031b = j;
        }
    }
}
