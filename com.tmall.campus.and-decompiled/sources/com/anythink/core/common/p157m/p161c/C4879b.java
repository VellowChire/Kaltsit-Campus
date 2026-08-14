package com.anythink.core.common.p157m.p161c;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p157m.p160b.C4872d;
import com.anythink.core.common.p157m.p160b.C4874f;
import com.anythink.core.common.p157m.p160b.C4875g;
import com.anythink.core.common.p186s.InterfaceC5100a;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5173ad;
import com.anythink.core.common.p202v.C5202p;
import com.anythink.core.p215e.C5263b;
import com.anythink.core.p215e.C5265d;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.core.common.m.c.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4879b extends AbstractC4881d {

    /* JADX INFO: renamed from: e */
    private static final String f15002e = "AppReqCapInterceptor";

    /* JADX INFO: renamed from: f */
    private static final long f15003f = 24;

    /* JADX INFO: renamed from: g */
    private static final long f15004g = 86400000;

    /* JADX INFO: renamed from: h */
    private volatile boolean f15005h;

    /* JADX INFO: renamed from: i */
    private volatile long f15006i;

    /* JADX INFO: renamed from: j */
    private volatile long f15007j;

    public C4879b(Context context) {
        super(context);
        this.f15005h = false;
        this.f15006i = 0L;
        this.f15007j = 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00a8 A[Catch: all -> 0x006e, TryCatch #2 {all -> 0x006e, blocks: (B:11:0x0035, B:13:0x0057, B:15:0x005f, B:18:0x0071, B:20:0x007c, B:22:0x0084, B:25:0x00a0, B:27:0x00a8, B:29:0x00af, B:30:0x00b6, B:34:0x00c1, B:41:0x010d, B:35:0x00d0, B:24:0x0097, B:36:0x00db, B:38:0x00df, B:40:0x0101), top: B:52:0x0035, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d0 A[Catch: all -> 0x006e, TryCatch #2 {all -> 0x006e, blocks: (B:11:0x0035, B:13:0x0057, B:15:0x005f, B:18:0x0071, B:20:0x007c, B:22:0x0084, B:25:0x00a0, B:27:0x00a8, B:29:0x00af, B:30:0x00b6, B:34:0x00c1, B:41:0x010d, B:35:0x00d0, B:24:0x0097, B:36:0x00db, B:38:0x00df, B:40:0x0101), top: B:52:0x0035, outer: #0 }] */
    @Override // com.anythink.core.common.p157m.p161c.AbstractC4881d, com.anythink.core.common.p157m.p161c.InterfaceC4886i
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C4874f mo11705a(C4872d c4872d) {
        C4874f c4874f = null;
        if (!mo11707b(c4872d)) {
            return null;
        }
        String strM11686a = c4872d.m11686a();
        String strMo11715c = mo11715c(c4872d);
        String strM11710b = m11710b(strM11686a);
        String strM11711c = m11711c(strM11686a);
        String str = strM11686a + "_req_first_timestamp";
        try {
            C4874f c4874fMo11705a = super.mo11705a(c4872d);
            if (c4874fMo11705a == null) {
                return null;
            }
            try {
                synchronized (this.f15014d) {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        InterfaceC5100a interfaceC5100aM14316c = C5173ad.m14316c(this.f15012b, "anythink_app_pl_cl_retry");
                        long jLongValue = ((Long) interfaceC5100aM14316c.mo13608b(strM11711c, Long.valueOf(f15003f))).longValue();
                        if (c4874fMo11705a.m11698e()) {
                            if (!this.f15005h) {
                                this.f15005h = true;
                                String str2 = strM11686a + "_agent_event";
                                if (!((Boolean) interfaceC5100aM14316c.mo13608b(str2, Boolean.FALSE)).booleanValue()) {
                                    C5160f.m14067a(this.f15006i, this.f15007j, jLongValue);
                                    interfaceC5100aM14316c.mo13603a(str2, Boolean.TRUE);
                                }
                            }
                        } else {
                            long jLongValue2 = this.f15006i;
                            long jLongValue3 = 0;
                            if (jLongValue2 <= 0) {
                                jLongValue2 = ((Long) interfaceC5100aM14316c.mo13608b(str, 0L)).longValue();
                            }
                            this.f15006i = jLongValue2;
                            if (this.f15006i <= 0) {
                                this.f15006i = jCurrentTimeMillis;
                                interfaceC5100aM14316c.mo13603a(str, Long.valueOf(jCurrentTimeMillis));
                                long j = 1;
                                if (jLongValue3 >= jLongValue - 1) {
                                    long j2 = this.f15006i + 86400000;
                                    Map<String, Long> map = this.f15013c;
                                    if (map != null) {
                                        map.put(strMo11715c, Long.valueOf(j2));
                                    }
                                    long j3 = jLongValue / 4;
                                    if (j3 > 1) {
                                        j = j3;
                                    }
                                    interfaceC5100aM14316c.mo13603a(strM11711c, Long.valueOf(j));
                                    interfaceC5100aM14316c.mo13603a(strMo11715c, Long.valueOf(j2));
                                } else {
                                    long j4 = jLongValue3 + 1;
                                    this.f15007j = j4;
                                    interfaceC5100aM14316c.mo13603a(strM11710b, Long.valueOf(j4));
                                }
                            } else if (jCurrentTimeMillis - this.f15006i < 86400000) {
                                jLongValue3 = ((Long) interfaceC5100aM14316c.mo13608b(strM11710b, 0L)).longValue();
                                long j5 = 1;
                                if (jLongValue3 >= jLongValue - 1) {
                                }
                            } else {
                                jLongValue3 = 0;
                                this.f15006i = jCurrentTimeMillis;
                                interfaceC5100aM14316c.mo13603a(str, Long.valueOf(jCurrentTimeMillis));
                                long j52 = 1;
                                if (jLongValue3 >= jLongValue - 1) {
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return c4874fMo11705a;
            } catch (Throwable unused) {
                c4874f = c4874fMo11705a;
                return c4874f;
            }
        } catch (Throwable unused2) {
        }
    }

    @Override // com.anythink.core.common.p157m.p161c.InterfaceC4886i
    /* JADX INFO: renamed from: a */
    public final void mo11706a(C4874f c4874f, C4872d c4872d) {
        if (!mo11707b(c4872d) || c4874f == null) {
            return;
        }
        synchronized (this.f15014d) {
            try {
                InterfaceC5100a interfaceC5100aM14316c = C5173ad.m14316c(this.f15012b, "anythink_app_pl_cl_retry");
                String strM11686a = c4872d.m11686a();
                String strMo11715c = mo11715c(c4872d);
                String strM11711c = m11711c(strM11686a);
                String strM11710b = m11710b(strM11686a);
                this.f15013c.put(strMo11715c, 0L);
                interfaceC5100aM14316c.mo13603a(strMo11715c, 0L);
                interfaceC5100aM14316c.mo13603a(strM11711c, Long.valueOf(f15003f));
                interfaceC5100aM14316c.mo13603a(strM11710b, 0L);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private void m11713d(C4872d c4872d) {
        try {
            InterfaceC5100a interfaceC5100aM14316c = C5173ad.m14316c(this.f15012b, "anythink_app_pl_cl_retry");
            String strM11686a = c4872d.m11686a();
            String strMo11715c = mo11715c(c4872d);
            String strM11711c = m11711c(strM11686a);
            String strM11710b = m11710b(strM11686a);
            this.f15013c.put(strMo11715c, 0L);
            interfaceC5100aM14316c.mo13603a(strMo11715c, 0L);
            interfaceC5100aM14316c.mo13603a(strM11711c, Long.valueOf(f15003f));
            interfaceC5100aM14316c.mo13603a(strM11710b, 0L);
        } catch (Throwable unused) {
        }
    }

    @Override // com.anythink.core.common.p157m.p161c.AbstractC4881d
    /* JADX INFO: renamed from: b */
    public final boolean mo11707b(C4872d c4872d) {
        return this.f15012b != null && c4872d != null && C4875g.f14987b.equals(c4872d.m11687b()) && m11709a(c4872d.m11686a());
    }

    /* JADX INFO: renamed from: a */
    private boolean m11709a(String str) {
        C5263b c5263bM15374b = C5265d.m15352a(this.f15012b).m15374b(C4569s.m8182b().m8334p());
        if (this.f15012b == null || TextUtils.isEmpty(str)) {
            return false;
        }
        return (c5263bM15374b == null || !c5263bM15374b.m15271j()) && C5202p.m14652a(this.f15012b);
    }

    @Override // com.anythink.core.common.p157m.p161c.AbstractC4881d
    /* JADX INFO: renamed from: c */
    public final String mo11715c(C4872d c4872d) {
        if (c4872d == null) {
            return "";
        }
        return c4872d.m11686a() + "_req_next_time";
    }

    /* JADX INFO: renamed from: b */
    private static String m11710b(String str) {
        return str + "_req_count";
    }

    /* JADX INFO: renamed from: c */
    private static String m11711c(String str) {
        return str + "_req_count_limit";
    }

    /* JADX INFO: renamed from: d */
    private static String m11712d(String str) {
        return str + "_req_first_timestamp";
    }

    /* JADX INFO: renamed from: e */
    private static String m11714e(String str) {
        return str + "_agent_event";
    }

    /* JADX INFO: renamed from: a */
    private long m11708a(InterfaceC5100a interfaceC5100a, String str) {
        long j = this.f15006i;
        return j <= 0 ? ((Long) interfaceC5100a.mo13608b(str, 0L)).longValue() : j;
    }
}
