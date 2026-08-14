package com.byazt.p256af;

import android.text.TextUtils;
import com.byazt.etf.C7708mj;
import com.byazt.nrl.C9216w;
import com.byazt.p358ex.C7721vf;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9818p;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p767xh.C10726dt;
import com.byazt.p817zn.C11144vf;
import com.byazt.rfk.C9742i;
import com.byazt.rfk.C9747y;
import com.byazt.rzg.EnumC9868w;
import com.byazt.xjb.C10735vf;
import com.byazt.xlh.InterfaceC10751t;
import com.byazt.yvs.C11009t;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.af.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 802, 73})
public class C6967i {

    /* JADX INFO: renamed from: vf */
    public static String f28156vf;

    /* JADX INFO: renamed from: a */
    public static AtomicBoolean f28152a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i */
    public static String f28154i = "tt_csj_node_line_app_exit";

    /* JADX INFO: renamed from: t */
    public static AtomicBoolean f28155t = new AtomicBoolean(false);

    /* JADX INFO: renamed from: dt */
    public static C11144vf.a f28153dt = new C11144vf.a() { // from class: com.byazt.af.i.1
        @Override // com.byazt.p817zn.C11144vf.a
        public void onAppBackground() {
            if (C9420y.m44864qa().m44899gn()) {
                return;
            }
            C6967i.m26615vf(C6967i.f28156vf);
        }

        @Override // com.byazt.p817zn.C11144vf.a
        public void onAppForeground() {
            int i;
            if (C9420y.m44864qa().m44899gn()) {
                return;
            }
            if (C6967i.f28155t.get()) {
                C6967i.f28155t.set(false);
                i = 1;
            } else {
                i = 2;
            }
            C6967i.m26616vf(C6967i.f28156vf, i);
        }

        @Override // com.byazt.p817zn.C11144vf.a
        public void onAppStart() {
            if (C9420y.m44864qa().m44899gn()) {
                return;
            }
            C6967i.m26614vf(2);
        }

        @Override // com.byazt.p817zn.C11144vf.a
        public void onAppExit() {
            if (C9420y.m44864qa().m44899gn()) {
                return;
            }
            C6967i.m26610a(C6967i.f28156vf, 1);
        }
    };

    /* JADX INFO: renamed from: vf */
    public static void m26614vf(int i) {
        if (f28152a.get()) {
            return;
        }
        if (TextUtils.isEmpty(f28156vf)) {
            f28156vf = m26611t();
        }
        C9216w c9216wM26613vf = m26613vf();
        c9216wM26613vf.m43470a(f28156vf, C10735vf.m52726dt());
        c9216wM26613vf.m46972vf(f28156vf, new C7708mj());
        m26617vf(f28156vf, i == 1 ? C11009t.m53743t().m53757vf() : System.currentTimeMillis(), i);
        if (i == 1) {
            if (C9420y.m44864qa().m44932t().m54660a()) {
                m26615vf(f28156vf);
            } else {
                m26616vf(f28156vf, 1);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m26617vf(String str, long j, int i) {
        f28152a.set(true);
        if (i == 2) {
            f28155t.set(true);
        }
        C9216w c9216wM26613vf = m26613vf();
        if (c9216wM26613vf != null) {
            C9747y c9747y = new C9747y(j);
            c9747y.m46982vf("source", Integer.valueOf(i));
            c9216wM26613vf.m43472vf(str, EnumC9868w.STARTED, c9747y);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m26616vf(String str, int i) {
        C9216w c9216wM26613vf = m26613vf();
        if (c9216wM26613vf != null) {
            C9747y c9747y = new C9747y(System.currentTimeMillis());
            c9747y.m46982vf("source", Integer.valueOf(i));
            c9216wM26613vf.m43472vf(str, EnumC9868w.FOREGROUNDED, c9747y);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m26615vf(String str) {
        C9216w c9216wM26613vf = m26613vf();
        if (c9216wM26613vf != null) {
            c9216wM26613vf.m43471vf(str, EnumC9868w.BACKGROUNDED);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m26610a(String str, int i) {
        C9216w c9216wM26613vf = m26613vf();
        if (c9216wM26613vf != null) {
            C9747y c9747y = new C9747y(System.currentTimeMillis());
            c9747y.m46982vf("source", Integer.valueOf(i));
            c9216wM26613vf.m43472vf(str, EnumC9868w.END, c9747y);
        }
        f28152a.set(false);
        String string = UUID.randomUUID().toString();
        f28156vf = string;
        m26612t(string);
    }

    /* JADX INFO: renamed from: vf */
    public static C9216w m26613vf() {
        return (C9216w) C9742i.m46974vf(4);
    }

    /* JADX INFO: renamed from: a */
    public static void m26609a() {
        if (C9390c.m44357a().m52313kx()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("l_type", "app");
                jSONObject.putOpt("type", "end");
                jSONObject.putOpt(TimeDisplaySetting.TIME_DISPLAY_SETTING, Long.valueOf(System.currentTimeMillis()));
                jSONObject.putOpt("source", 2);
                m26608a(C10735vf.m52726dt()).put(C7721vf.m33714vf("app") + f28156vf, jSONObject.toString());
            } catch (Throwable unused) {
            }
        }
        m26610a(f28156vf, 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /* JADX INFO: renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String m26611t() {
        String string;
        InterfaceC9818p interfaceC9818p = (InterfaceC9818p) C9619dt.getService("m_d_s");
        if (interfaceC9818p != null) {
            Object data = interfaceC9818p.getData(2);
            if (data instanceof String) {
                string = (String) data;
                if (TextUtils.isEmpty(string)) {
                    string = UUID.randomUUID().toString();
                    interfaceC9818p.setData(2, string);
                }
            }
        } else {
            string = null;
        }
        return TextUtils.isEmpty(string) ? UUID.randomUUID().toString() : string;
    }

    /* JADX INFO: renamed from: t */
    private static void m26612t(String str) {
        InterfaceC9818p interfaceC9818p = (InterfaceC9818p) C9619dt.getService("m_d_s");
        if (interfaceC9818p != null) {
            interfaceC9818p.setData(2, str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC10751t m26608a(String str) {
        return C10726dt.m52709vf(str, f28154i);
    }
}
