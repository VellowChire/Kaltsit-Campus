package com.byazt.etf;

import android.text.TextUtils;
import com.byazt.gpz.C8041t;
import com.byazt.p256af.C6965a;
import com.byazt.p358ex.C7718a;
import com.byazt.p358ex.C7719dt;
import com.byazt.p358ex.C7720t;
import com.byazt.p358ex.C7721vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p544nj.InterfaceC9147t;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11144vf;
import com.byazt.rfk.C9747y;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.etf.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 476, 71})
public class C7706dt implements InterfaceC9147t {

    /* JADX INFO: renamed from: w */
    public C8041t f32864w;

    /* JADX INFO: renamed from: vf */
    public int f32863vf = 0;

    /* JADX INFO: renamed from: a */
    public int f32859a = 0;

    /* JADX INFO: renamed from: t */
    public int f32862t = 0;

    /* JADX INFO: renamed from: dt */
    public boolean f32860dt = false;

    /* JADX INFO: renamed from: i */
    public C11144vf.a f32861i = new C11144vf.a() { // from class: com.byazt.etf.dt.1
        @Override // com.byazt.p817zn.C11144vf.a
        public void onAppExit() {
        }

        @Override // com.byazt.p817zn.C11144vf.a
        public void onAppForeground() {
        }

        @Override // com.byazt.p817zn.C11144vf.a
        public void onAppStart() {
        }

        @Override // com.byazt.p817zn.C11144vf.a
        public void onAppBackground() {
            if (C9420y.m44864qa().m44899gn()) {
                return;
            }
            C7706dt c7706dt = C7706dt.this;
            if (c7706dt.f32860dt || c7706dt.f32864w == null || C7706dt.this.f32864w.f43822g == null) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("ad_load_id", C7706dt.this.f32864w.f34763vf);
                jSONObject.putOpt("ad_show_id", C7706dt.this.f32864w.m46979vf());
                jSONObject.putOpt("node_line_name", "ad_node_line");
                C7706dt c7706dt2 = C7706dt.this;
                c7706dt2.m33591vf(c7706dt2.f32864w.m46979vf(), jSONObject);
                C7719dt.m33708vf(jSONObject, C7706dt.this.f32864w, C7706dt.this.f32864w.f34764w, "ad_show");
            } catch (Throwable unused) {
            }
        }
    };

    @Override // com.byazt.p544nj.InterfaceC9147t
    /* JADX INFO: renamed from: vf */
    public void mo33598vf(C8041t c8041t, C9747y c9747y) {
        C8826qa.m41136vf("Tme_node_line", "TTAdShowNodeLineObserver onCreated : " + c8041t.m46979vf() + " rit:" + c8041t.f43825y + "  adType:" + c8041t.f43823mj + " source:" + C7719dt.m33701vf(c9747y));
        C7718a c7718a = new C7718a("ad_show", "created", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis());
        c8041t.f34764w.add(c7718a);
        C7720t.m33713vf(c7718a, c8041t.f43822g, c8041t);
    }

    @Override // com.byazt.p544nj.InterfaceC9147t
    /* JADX INFO: renamed from: a */
    public void mo33593a(C8041t c8041t, C9747y c9747y) {
        C8826qa.m41136vf("Tme_node_line", "TTAdShowNodeLineObserver onStarted : " + c8041t.m46979vf() + " rit:" + c8041t.f43825y + "  adType:" + c8041t.f43823mj + " source:" + C7719dt.m33701vf(c9747y));
        if (m33592vf() && !this.f32860dt) {
            this.f32864w = c8041t;
            C9420y.m44864qa().m44932t().m54668vf(this.f32861i);
        }
        this.f32863vf++;
        C7718a c7718a = new C7718a("ad_show", "started", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis());
        c8041t.f34764w.add(c7718a);
        C7720t.m33713vf(c7718a, c8041t.f43822g, c8041t);
    }

    @Override // com.byazt.p544nj.InterfaceC9147t
    /* JADX INFO: renamed from: dt */
    public void mo33594dt(C8041t c8041t, C9747y c9747y) {
        C8826qa.m41136vf("Tme_node_line", "TTAdShowNodeLineObserver onVisibled : " + c8041t.m46979vf() + " rit:" + c8041t.f43825y + "  adType:" + c8041t.f43823mj + " source:" + c8041t.f34762t);
        C7718a c7718a = new C7718a("ad_show", "visibled", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis(), c8041t.f34762t);
        c8041t.f34764w.add(c7718a);
        C7720t.m33713vf(c7718a, c8041t.f43822g, c8041t);
    }

    @Override // com.byazt.p544nj.InterfaceC9147t
    /* JADX INFO: renamed from: i */
    public void mo33595i(C8041t c8041t, C9747y c9747y) {
        C8826qa.m41136vf("Tme_node_line", "TTAdShowNodeLineObserver onInvisibled : " + c8041t.m46979vf() + " rit:" + c8041t.f43825y + "  adType:" + c8041t.f43823mj + " source:" + c8041t.f34762t);
        C7718a c7718a = new C7718a("ad_show", "invisibled", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis(), c8041t.f34762t);
        c8041t.f34764w.add(c7718a);
        C7720t.m33713vf(c7718a, c8041t.f43822g, c8041t);
    }

    @Override // com.byazt.p544nj.InterfaceC9147t
    /* JADX INFO: renamed from: t */
    public void mo33597t(C8041t c8041t, C9747y c9747y) {
        C8826qa.m41136vf("Tme_node_line", "TTAdShowNodeLineObserver onShowed : " + c8041t.m46979vf() + " rit:" + c8041t.f43825y + "  adType:" + c8041t.f43823mj + " source:" + C7719dt.m33701vf(c9747y));
        if (m33592vf() && !this.f32860dt) {
            this.f32864w = c8041t;
            C9420y.m44864qa().m44932t().m54668vf(this.f32861i);
        }
        boolean zM52298j = C9390c.m44357a().m52298j();
        if (!c8041t.f34760dt || zM52298j) {
            C7718a c7718a = new C7718a("ad_show", "showed", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis());
            c7718a.m33690vf(c8041t.f34761i);
            this.f32859a++;
            c8041t.f34764w.add(c7718a);
            C7720t.m33713vf(c7718a, c8041t.f43822g, c8041t);
            if (this.f32859a > 1) {
                c8041t.f43821fo = 1;
            }
        }
    }

    @Override // com.byazt.p544nj.InterfaceC9147t
    /* JADX INFO: renamed from: w */
    public void mo33599w(C8041t c8041t, C9747y c9747y) {
        C8826qa.m41136vf("Tme_node_line", "TTAdShowNodeLineObserver onClicked : " + c8041t.m46979vf() + " rit:" + c8041t.f43825y + "  adType:" + c8041t.f43823mj + " source:" + C7719dt.m33701vf(c9747y));
        if (m33592vf() && !this.f32860dt) {
            this.f32864w = c8041t;
            C9420y.m44864qa().m44932t().m54668vf(this.f32861i);
        }
        C7718a c7718a = new C7718a("ad_show", "clicked", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis());
        c8041t.f34764w.add(c7718a);
        C7720t.m33713vf(c7718a, c8041t.f43822g, c8041t);
        this.f32862t++;
        if (this.f32859a == 0) {
            c8041t.f43821fo = 2;
        }
    }

    @Override // com.byazt.p544nj.InterfaceC9147t
    /* JADX INFO: renamed from: mj */
    public void mo33596mj(C8041t c8041t, C9747y c9747y) {
        C8826qa.m41136vf("Tme_node_line", "TTAdShowNodeLineObserver onEnd : " + c8041t.m46979vf() + " rit:" + c8041t.f43825y + "  adType:" + c8041t.f43823mj + " source:" + c8041t.f34759a);
        if (this.f32860dt) {
            return;
        }
        this.f32860dt = true;
        C9420y.m44864qa().m44932t().m54658a(this.f32861i);
        C7718a c7718a = new C7718a("ad_show", "end", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis(), c8041t.f34759a);
        c8041t.f34764w.add(c7718a);
        C7720t.m33713vf(c7718a, c8041t.f43822g, c8041t);
        m33590vf(c8041t);
    }

    /* JADX INFO: renamed from: vf */
    private void m33590vf(C8041t c8041t) {
        if (c8041t == null || c8041t.f43822g == null) {
            return;
        }
        C8826qa.m41136vf("Tme_node_line", "show_observer_send  l_id:" + c8041t.m46979vf() + "  load_l_id:" + c8041t.f34763vf + "  n_l:" + C7719dt.m33703vf(c8041t.f34764w));
        for (C7718a c7718a : c8041t.f34764w) {
            C8826qa.m41136vf("Tme_node_line", "lifecycleType:" + c7718a.m33685a() + "  eventType:" + c7718a.m33689vf() + "  ts:" + c7718a.m33688t() + "  source:" + c7718a.m33686dt());
        }
        if (!(this.f32859a == 0 && this.f32862t == 0 && this.f32863vf == 0) && m33592vf()) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("ad_load_id", c8041t.f34763vf);
                jSONObject.putOpt("ad_show_id", c8041t.m46979vf());
                m33591vf(c8041t.m46979vf(), jSONObject);
                C7719dt.m33707vf(c8041t.f34764w, c8041t, "ad_node_line", jSONObject);
                C7719dt.m33705vf(C7721vf.m33714vf("ad_show") + c8041t.m46979vf(), c8041t.f43826z);
                C6965a.m26586dt(c8041t.m46979vf());
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private boolean m33592vf() {
        return C9390c.m44357a().m52313kx();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m33591vf(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str) || jSONObject == null) {
            return;
        }
        Object objM26585dt = C6965a.m26585dt(str, 0);
        Object objM26585dt2 = C6965a.m26585dt(str, 1);
        Object objM26585dt3 = C6965a.m26585dt(str, 2);
        try {
            if (objM26585dt instanceof JSONObject) {
                jSONObject.putOpt("key_element_info", objM26585dt);
            }
            if (objM26585dt2 instanceof JSONArray) {
                jSONObject.putOpt("no_action_array", objM26585dt2);
            }
            if (objM26585dt3 instanceof JSONObject) {
                jSONObject.putOpt("motion_info", objM26585dt3);
            }
        } catch (JSONException unused) {
        }
    }
}
