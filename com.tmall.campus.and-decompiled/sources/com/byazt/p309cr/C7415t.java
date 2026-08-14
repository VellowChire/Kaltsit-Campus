package com.byazt.p309cr;

import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.p271az.C7088k;
import com.byazt.p289bu.C7279dt;
import com.byazt.p399gv.C8075y;
import com.byazt.p427hz.C8196w;
import com.byazt.p451iy.C8472vf;
import com.byazt.p481ki.AbstractC8627y;
import com.byazt.p481ki.C8618fo;
import com.byazt.p481ki.C8619g;
import com.byazt.p481ki.C8621ju;
import com.byazt.p481ki.InterfaceC8624t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p562oh.C9288a;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9406n;
import com.byazt.p610qo.C9619dt;
import com.byazt.p611qp.InterfaceC9635fo;
import com.byazt.p611qp.InterfaceC9639ju;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11136po;
import com.byazt.p818zo.C11151a;
import com.byazt.p818zo.C11154fo;
import com.byazt.p818zo.C11158ju;
import com.byazt.p818zo.C11159l;
import com.byazt.p818zo.C11167z;
import com.byazt.wuj.C10554vf;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.cr.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1223, 15})
public class C7415t {

    /* JADX INFO: renamed from: a */
    public static volatile InterfaceC9635fo f31184a;

    /* JADX INFO: renamed from: vf */
    public static volatile InterfaceC9635fo f31185vf;

    /* JADX INFO: renamed from: a */
    private static boolean m31211a(int i) {
        return i == 8 || i == 7;
    }

    /* JADX INFO: renamed from: t */
    private static boolean m31215t(C8196w c8196w) {
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m31225vf(int i) {
        return i == 3 || i == 4;
    }

    /* JADX INFO: renamed from: a */
    private static InterfaceC9635fo m31206a(C8196w c8196w) {
        if (c8196w.getPlayerType() == 1) {
            if (f31184a == null) {
                synchronized (C7415t.class) {
                    try {
                        if (f31184a == null) {
                            f31184a = C7414a.m31205vf().createVideoPreload();
                        }
                    } finally {
                    }
                }
            }
            return f31184a;
        }
        if (f31185vf == null) {
            synchronized (C7415t.class) {
                try {
                    if (f31185vf == null) {
                        f31185vf = new C8472vf();
                    }
                } finally {
                }
            }
        }
        return f31185vf;
    }

    /* JADX INFO: renamed from: a */
    private static void m31210a(C8196w c8196w, InterfaceC9635fo.vf vfVar, C7088k c7088k) {
        if (vfVar != null) {
            vfVar.onVideoPreloadSuccess(c8196w, -100);
        }
        if (c7088k != null) {
            if (m31211a(C11136po.m54586z(c7088k)) || m31225vf(C11136po.m54586z(c7088k))) {
                m31220vf(c8196w, c7088k, 0L);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m31222vf(final C8196w c8196w, final InterfaceC9635fo.vf vfVar) {
        if (c8196w == null) {
            m31210a(null, vfVar, null);
            return;
        }
        c8196w.getPreloadSize();
        c8196w.isPreloadAll();
        final C7088k c7088kM31216vf = m31216vf(c8196w);
        if (c8196w.getPreloadSize() <= 0 && !c8196w.isPreloadAll()) {
            m31210a(c8196w, vfVar, c7088kM31216vf);
        } else if (C8075y.m36208vf()) {
            C8075y.m36204vf(new AbstractRunnableC10183mj("csj_vPreload") { // from class: com.byazt.cr.t.1
                @Override // java.lang.Runnable
                public void run() {
                    C7415t.m31214t(c8196w, vfVar, c7088kM31216vf);
                }
            });
        } else {
            m31214t(c8196w, vfVar, c7088kM31216vf);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static void m31214t(final C8196w c8196w, final InterfaceC9635fo.vf vfVar, final C7088k c7088k) {
        try {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            int iM54586z = c7088k != null ? C11136po.m54586z(c7088k) : 0;
            boolean zM39943vf = C8618fo.m39943vf();
            if (m31211a(iM54586z) && zM39943vf) {
                if (C9390c.m44359vf(10003) == null) {
                    m31224vf(c8196w, vfVar, c7088k, jCurrentTimeMillis, zM39943vf);
                    return;
                }
                InterfaceC8624t interfaceC8624t = (InterfaceC8624t) C9619dt.getService("pitaya");
                if (interfaceC8624t != null && interfaceC8624t.isPitayaInitSuccess()) {
                    final JSONObject jSONObjectM39961vf = new C8621ju().m39961vf(c8196w);
                    interfaceC8624t.runTask("video_cache", jSONObjectM39961vf, new AbstractC8627y() { // from class: com.byazt.cr.t.2
                        @Override // com.byazt.p481ki.AbstractC8627y
                        /* JADX INFO: renamed from: vf */
                        public PluginValueSet mo31226vf(int i, C8619g c8619g) {
                            C10944h.m53426vf();
                            C10944h.m53428vf(c8619g == null ? null : c8619g.m39944dt(), jSONObjectM39961vf);
                            return C7415t.m31207a(i, c8619g, c8196w, vfVar, jCurrentTimeMillis, c7088k);
                        }
                    });
                    return;
                } else {
                    m31218vf(c8196w, -1000, -8, "not init", (JSONObject) null, System.currentTimeMillis() - jCurrentTimeMillis);
                    m31212dt(c8196w, vfVar, c7088k);
                    return;
                }
            }
            m31224vf(c8196w, vfVar, c7088k, jCurrentTimeMillis, zM39943vf);
        } catch (Exception e) {
            C8826qa.m41126t("pit predict error:" + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m31224vf(C8196w c8196w, InterfaceC9635fo.vf vfVar, C7088k c7088k, long j, boolean z) {
        m31218vf(c8196w, -1000, z ? -6 : -9, "bridge is null", (JSONObject) null, System.currentTimeMillis() - j);
        m31212dt(c8196w, vfVar, c7088k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static PluginValueSet m31207a(int i, C8619g c8619g, C8196w c8196w, InterfaceC9635fo.vf vfVar, long j, C7088k c7088k) {
        int i2;
        int i3;
        String string;
        try {
        } catch (Exception e) {
            e.getMessage();
        }
        if (c8619g == null) {
            m31218vf(c8196w, -1000, -2, "resultModel is null", (JSONObject) null, System.currentTimeMillis() - j);
            m31212dt(c8196w, vfVar, c7088k);
            return null;
        }
        C9288a c9288aM39945t = c8619g.m39945t();
        if (c9288aM39945t == null) {
            m31218vf(c8196w, -1000, -3, "result is null", (JSONObject) null, System.currentTimeMillis() - j);
            m31212dt(c8196w, vfVar, c7088k);
            return null;
        }
        PluginValueSet pluginValueSetM43882dt = c9288aM39945t.m43882dt();
        if (pluginValueSetM43882dt == null) {
            m31218vf(c8196w, -1000, -4, "value is null", (JSONObject) null, System.currentTimeMillis() - j);
            m31212dt(c8196w, vfVar, c7088k);
            return null;
        }
        JSONObject jSONObjectM39941vf = C8618fo.m39941vf(pluginValueSetM43882dt, 2);
        pluginValueSetM43882dt.stringValue(5);
        JSONObject jSONObjectM39941vf2 = C8618fo.m39941vf(pluginValueSetM43882dt, 3);
        JSONObject jSONObjectM39941vf3 = C8618fo.m39941vf(pluginValueSetM43882dt, 4);
        if (!c9288aM39945t.m43884vf() || jSONObjectM39941vf == null) {
            i2 = -1000;
            i3 = -5;
            string = null;
        } else {
            int iOptInt = jSONObjectM39941vf.optInt("pitaya_cache_size", -1);
            int iOptInt2 = jSONObjectM39941vf.optInt("pitaya_code", 200);
            string = "success";
            C8621ju.m39960vf(c8196w, jSONObjectM39941vf, iOptInt, iOptInt2);
            i2 = iOptInt;
            i3 = iOptInt2;
        }
        if (!c9288aM39945t.m43884vf() && jSONObjectM39941vf3 != null) {
            string = jSONObjectM39941vf3.toString();
        }
        m31218vf(c8196w, i2, i3, string, jSONObjectM39941vf2, System.currentTimeMillis() - j);
        m31212dt(c8196w, vfVar, c7088k);
        return null;
    }

    /* JADX INFO: renamed from: vf */
    private static void m31218vf(C8196w c8196w, int i, int i2, String str, JSONObject jSONObject, long j) {
        JSONObject passThroughJson = c8196w.getPassThroughJson();
        try {
            passThroughJson.put("pitaya_cache_size", i);
            passThroughJson.put("pitaya_code", i2);
            passThroughJson.put("pitaya_msg", str);
            passThroughJson.put("ext_plugin_code", C9406n.m44682a());
            passThroughJson.put("package", jSONObject);
            passThroughJson.put("run_task_mills", j);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C7088k m31216vf(C8196w c8196w) {
        if (c8196w == null) {
            return null;
        }
        Object extra = c8196w.getExtra("material_meta");
        if (extra instanceof C7088k) {
            return (C7088k) extra;
        }
        return null;
    }

    /* JADX INFO: renamed from: dt */
    private static void m31212dt(final C8196w c8196w, final InterfaceC9635fo.vf vfVar, final C7088k c7088k) {
        c8196w.setConnectTimeOutMills(6000);
        c8196w.setReadTimeOutMills(6000);
        c8196w.setWriteTimeOutMills(6000);
        if (c7088k != null) {
            if (C10554vf.m51549vf(c7088k)) {
                return;
            }
            if (c8196w.getPitayaCode() == 400) {
                m31213t(c8196w, c7088k);
                return;
            }
            m31208a(c8196w, c7088k);
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        InterfaceC9635fo.vf vfVar2 = new InterfaceC9635fo.vf() { // from class: com.byazt.cr.t.3
            @Override // com.byazt.p611qp.InterfaceC9635fo.vf
            public void onVideoPreloadSuccess(InterfaceC9639ju interfaceC9639ju, int i) {
                InterfaceC9635fo.vf vfVar3 = vfVar;
                if (vfVar3 != null) {
                    vfVar3.onVideoPreloadSuccess(interfaceC9639ju, i);
                }
                if (c7088k != null) {
                    C7415t.m31220vf(c8196w, c7088k, SystemClock.elapsedRealtime() - jElapsedRealtime);
                }
                C8826qa.m41138vf("VideoPreloadUtils", "pit onVideoPreloadSuccess: ", c8196w.getFileNameKey());
            }

            @Override // com.byazt.p611qp.InterfaceC9635fo.vf
            public void onVideoPreloadFail(InterfaceC9639ju interfaceC9639ju, int i, String str) {
                InterfaceC9635fo.vf vfVar3 = vfVar;
                if (vfVar3 != null) {
                    vfVar3.onVideoPreloadFail(interfaceC9639ju, i, str);
                }
                if (c7088k != null) {
                    C7415t.m31209a(c8196w, c7088k, SystemClock.elapsedRealtime() - jElapsedRealtime, i, str);
                }
                C8826qa.m41138vf("VideoPreloadUtils", "pit onVideoPreloadFail: ", c8196w.getFileNameKey());
            }

            @Override // com.byazt.p611qp.InterfaceC9635fo.vf
            public void cancel(InterfaceC9639ju interfaceC9639ju, int i) {
                InterfaceC9635fo.vf vfVar3 = vfVar;
                if (vfVar3 != null) {
                    vfVar3.onVideoPreloadSuccess(interfaceC9639ju, i);
                }
                C7088k c7088k2 = c7088k;
                if (c7088k2 != null) {
                    C7415t.m31213t(c8196w, c7088k2);
                }
                C8826qa.m41138vf("VideoPreloadUtils", "pit cancel: ", c8196w.getFileNameKey());
            }
        };
        try {
            c8196w.getPlayerType();
            m31206a(c8196w).execVideoPreload(C9390c.getContext(), c8196w, vfVar2);
        } catch (Exception e) {
            if (vfVar != null) {
                C8826qa.m41138vf("VideoPreloadUtils", "pit exception onVideoPreloadFail: ", c8196w.getFileNameKey());
                vfVar.onVideoPreloadFail(c8196w, -1, e.getMessage());
            }
            if (c7088k != null) {
                m31209a(c8196w, c7088k, SystemClock.elapsedRealtime() - jElapsedRealtime, -1, e.getMessage());
            }
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m31208a(C8196w c8196w, C7088k c7088k) {
        if (m31215t(c8196w)) {
            long videoSize = c8196w.isPreloadAll() ? c8196w.getVideoSize() : c8196w.getPreloadSize();
            String strM54473a = C11136po.m54473a(c7088k);
            JSONObject jSONObjectM30245vf = C7279dt.m30245vf(c8196w, null, -1, c8196w.getPlayerType(), c7088k, -1L);
            C11159l c11159l = new C11159l(c8196w.getUrl(), videoSize);
            c11159l.m54806vf(c8196w);
            C7279dt.m30252vf((C11151a<C11159l>) new C11151a(c7088k, strM54473a, jSONObjectM30245vf, c11159l));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m31209a(C8196w c8196w, C7088k c7088k, long j, int i, String str) {
        if (m31215t(c8196w)) {
            String strM54473a = C11136po.m54473a(c7088k);
            JSONObject jSONObjectM30245vf = C7279dt.m30245vf(c8196w, null, -1, c8196w.getPlayerType(), c7088k, -1L);
            C11167z c11167z = new C11167z();
            c11167z.m54819vf(c8196w.getUrl());
            c11167z.m54818vf(c8196w.getPreloadSize());
            c11167z.m54814a(j);
            c11167z.m54817vf(i);
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            c11167z.m54815a(str);
            c11167z.m54816t("");
            c11167z.m54806vf(c8196w);
            C7279dt.m30239t((C11151a<C11167z>) new C11151a(c7088k, strM54473a, jSONObjectM30245vf, c11167z));
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m31220vf(C8196w c8196w, C7088k c7088k, long j) {
        if (m31215t(c8196w)) {
            String strM54473a = C11136po.m54473a(c7088k);
            JSONObject jSONObjectM30245vf = C7279dt.m30245vf(c8196w, null, -1, c8196w.getPlayerType(), c7088k, -1L);
            C11158ju c11158ju = new C11158ju();
            c11158ju.m54781vf(c8196w.getUrl());
            c11158ju.m54780vf(c8196w.getPreloadSize());
            c11158ju.m54778a(j);
            c11158ju.m54806vf(c8196w);
            if (c8196w.getSourceType() == 1) {
                c11158ju.m54779t(1L);
            } else {
                c11158ju.m54779t(0L);
            }
            C7279dt.m30229a((C11151a<C11158ju>) new C11151a(c7088k, strM54473a, jSONObjectM30245vf, c11158ju));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static void m31213t(C8196w c8196w, C7088k c7088k) {
        if (m31215t(c8196w)) {
            String strM54473a = C11136po.m54473a(c7088k);
            JSONObject jSONObjectM30245vf = C7279dt.m30245vf(c8196w, null, -1, c8196w.getPlayerType(), c7088k, -1L);
            C11154fo c11154fo = new C11154fo(c8196w.getUrl(), c8196w.getPreloadSize());
            c11154fo.m54806vf(c8196w);
            C7279dt.m30234dt((C11151a<C11154fo>) new C11151a(c7088k, strM54473a, jSONObjectM30245vf, c11154fo));
        }
    }
}
