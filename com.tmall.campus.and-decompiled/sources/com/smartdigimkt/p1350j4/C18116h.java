package com.smartdigimkt.p1350j4;

import android.content.Context;
import android.text.TextUtils;
import com.kuaishou.weapon.p887p0.C12930bg;
import com.smartdigimkt.p1300c.AbstractC17571i;
import com.smartdigimkt.p1344i4.C18085c;
import com.smartdigimkt.p1344i4.C18086d;
import com.smartdigimkt.p1399r4.C18806c;
import com.smartdigimkt.p1399r4.InterfaceC18804a;
import com.smartdigimkt.p1442y4.AbstractC19261y;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.j4.h */
/* JADX INFO: loaded from: classes6.dex */
public final class C18116h {

    /* JADX INFO: renamed from: a */
    public final Object f67150a = new Object();

    /* JADX INFO: renamed from: b */
    public final Context f67151b;

    /* JADX INFO: renamed from: c */
    public final Map f67152c;

    /* JADX INFO: renamed from: d */
    public final C18115g f67153d;

    /* JADX INFO: renamed from: e */
    public long f67154e;

    public C18116h(Context context, ConcurrentHashMap concurrentHashMap, C18115g c18115g) {
        this.f67151b = context;
        this.f67152c = concurrentHashMap;
        this.f67153d = c18115g;
    }

    /* JADX INFO: renamed from: a */
    public final void m77206a(C18085c c18085c, C18086d c18086d) {
        String str;
        String str2;
        String str3;
        Object obj = c18086d.f67101f;
        try {
            synchronized (this.f67150a) {
                try {
                    if (this.f67153d != null && obj != null) {
                        Context context = this.f67151b;
                        if (c18085c != null) {
                            str2 = c18085c.f67094a + "_data";
                        } else {
                            str2 = "";
                        }
                        AbstractC19261y.m78365a(context, "sdm_adx_rp_app_pl_cl_retry", str2, obj.toString());
                        Context context2 = this.f67151b;
                        if (c18085c != null) {
                            str3 = c18085c.f67094a + "_data_timestamp";
                        } else {
                            str3 = "";
                        }
                        AbstractC19261y.m78364a(context2, "sdm_adx_rp_app_pl_cl_retry", str3, System.currentTimeMillis());
                    }
                    String strM77205a = m77205a(c18085c);
                    if (c18085c != null) {
                        str = c18085c.f67094a + "_req_count";
                    } else {
                        str = "";
                    }
                    this.f67152c.put(strM77205a, 0L);
                    InterfaceC18804a interfaceC18804aM77582a = C18806c.m77581a().m77582a(this.f67151b, "sdm_adx_rp_app_pl_cl_retry");
                    interfaceC18804aM77582a.mo77577a(0L, strM77205a);
                    interfaceC18804aM77582a.mo77577a(0L, str);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th2.getMessage();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00ae A[Catch: all -> 0x0073, TryCatch #0 {all -> 0x0073, blocks: (B:17:0x0048, B:19:0x005c, B:21:0x0064, B:24:0x0075, B:26:0x007e, B:28:0x0084, B:32:0x00a8, B:34:0x00ae, B:36:0x00b4, B:37:0x00b6, B:39:0x00c0, B:40:0x00c7, B:41:0x00cf, B:30:0x008f, B:31:0x009e, B:42:0x00d9), top: B:48:0x0048, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00cf A[Catch: all -> 0x0073, TryCatch #0 {all -> 0x0073, blocks: (B:17:0x0048, B:19:0x005c, B:21:0x0064, B:24:0x0075, B:26:0x007e, B:28:0x0084, B:32:0x00a8, B:34:0x00ae, B:36:0x00b4, B:37:0x00b6, B:39:0x00c0, B:40:0x00c7, B:41:0x00cf, B:30:0x008f, B:31:0x009e, B:42:0x00d9), top: B:48:0x0048, outer: #1 }] */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C18086d m77208b(C18085c c18085c, C18086d c18086d) {
        String str;
        String str2;
        long jLongValue;
        if (c18086d == null) {
            return null;
        }
        try {
            String strM77205a = m77205a(c18085c);
            if (c18085c != null) {
                str = c18085c.f67094a + "_req_frist_timestamp";
            } else {
                str = "";
            }
            if (c18085c != null) {
                str2 = c18085c.f67094a + "_req_count";
            } else {
                str2 = "";
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            synchronized (this.f67150a) {
                try {
                    InterfaceC18804a interfaceC18804aM77582a = C18806c.m77581a().m77582a(this.f67151b, "sdm_adx_rp_app_pl_cl_retry");
                    m77207a(c18086d, c18085c, interfaceC18804aM77582a);
                    if (!c18086d.f67099d) {
                        long jLongValue2 = this.f67154e;
                        if (jLongValue2 <= 0) {
                            jLongValue2 = ((Long) interfaceC18804aM77582a.mo77580b(0L, str)).longValue();
                        }
                        this.f67154e = jLongValue2;
                        if (jLongValue2 <= 0 || jCurrentTimeMillis - jLongValue2 >= C12930bg.f54279s) {
                            this.f67154e = jCurrentTimeMillis;
                            interfaceC18804aM77582a.mo77577a(Long.valueOf(jCurrentTimeMillis), str);
                            jLongValue = 0;
                            if (jLongValue != 4) {
                                if (this.f67154e == 0) {
                                    this.f67154e = jCurrentTimeMillis;
                                }
                                long j = this.f67154e + C12930bg.f54279s;
                                Map map = this.f67152c;
                                if (map != null) {
                                    map.put(strM77205a, Long.valueOf(j));
                                }
                                interfaceC18804aM77582a.mo77577a(Long.valueOf(j), strM77205a);
                            } else {
                                interfaceC18804aM77582a.mo77577a(Long.valueOf(jLongValue + 1), str2);
                            }
                        } else {
                            jLongValue = ((Long) interfaceC18804aM77582a.mo77580b(0L, str2)).longValue();
                            if (jLongValue != 4) {
                            }
                        }
                    }
                } finally {
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
        return c18086d;
    }

    /* JADX INFO: renamed from: a */
    public static String m77205a(C18085c c18085c) {
        if (c18085c != null) {
            return AbstractC17571i.m76523a(new StringBuilder(), c18085c.f67094a, "_req_next_timestamp");
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final void m77207a(C18086d c18086d, C18085c c18085c, InterfaceC18804a interfaceC18804a) {
        long jLongValue = ((Long) interfaceC18804a.mo77580b(0L, c18085c != null ? AbstractC17571i.m76523a(new StringBuilder(), c18085c.f67094a, "_data_timestamp") : "")).longValue();
        String jSONObject = (String) interfaceC18804a.mo77580b("", c18085c != null ? AbstractC17571i.m76523a(new StringBuilder(), c18085c.f67094a, "_data") : "");
        boolean z = jLongValue > 0 && System.currentTimeMillis() - jLongValue <= C12930bg.f54279s;
        if (TextUtils.isEmpty(jSONObject) || !z) {
            return;
        }
        try {
            jSONObject = new JSONObject(jSONObject);
        } catch (Throwable unused) {
        }
        try {
            c18086d.f67101f = jSONObject;
            c18086d.f67100e = 200;
            c18086d.f67099d = true;
        } catch (Throwable unused2) {
        }
    }
}
