package com.byazt.etf;

import com.byazt.gpz.C8039i;
import com.byazt.p358ex.C7718a;
import com.byazt.p358ex.C7719dt;
import com.byazt.p358ex.C7720t;
import com.byazt.p358ex.C7721vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p544nj.InterfaceC9145i;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11144vf;
import com.byazt.rfk.C9747y;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.etf.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 476, 80})
public class C7711w implements InterfaceC9145i {

    /* JADX INFO: renamed from: dt */
    public boolean f32879dt;

    /* JADX INFO: renamed from: i */
    public C8039i f32880i;

    /* JADX INFO: renamed from: t */
    public List<C7718a> f32881t = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: vf */
    public boolean f32882vf = false;

    /* JADX INFO: renamed from: a */
    public C11144vf.a f32878a = new C11144vf.a() { // from class: com.byazt.etf.w.1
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
            C7711w c7711w = C7711w.this;
            if (c7711w.f32882vf || c7711w.f32880i == null || C7711w.this.f32880i.f43822g == null) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("lifecycle_id", C7711w.this.f32880i.m46979vf());
                jSONObject.putOpt("container_rect", C7711w.this.f32880i.f34749vf);
                jSONObject.putOpt("image_rect", C7711w.this.f32880i.f34746a);
                jSONObject.putOpt("video_rect", C7711w.this.f32880i.f34748t);
                if (C7711w.this.f32880i.f34747dt > 0) {
                    jSONObject.putOpt("image_mode", Integer.valueOf(C7711w.this.f32880i.f34747dt));
                }
                jSONObject.putOpt("node_line_name", "view_node_line");
                C7719dt.m33708vf(jSONObject, C7711w.this.f32880i, (List<C7718a>) C7711w.this.f32881t, "view");
            } catch (Throwable unused) {
            }
        }
    };

    /* JADX INFO: renamed from: vf */
    private boolean m33631vf() {
        return C9390c.m44357a().m52313kx();
    }

    /* JADX INFO: renamed from: vf */
    private void m33630vf(C8039i c8039i) {
        if (this.f32880i == null) {
            this.f32880i = c8039i;
        }
        if (!m33631vf() || this.f32882vf) {
            return;
        }
        this.f32880i = c8039i;
        C9420y.m44864qa().m44932t().m54668vf(this.f32878a);
    }

    @Override // com.byazt.p544nj.InterfaceC9145i
    /* JADX INFO: renamed from: vf */
    public void mo33637vf(C8039i c8039i, C9747y c9747y) {
        C8826qa.m41136vf("Tme_node_line", "TTAdViewNodeLineObserver onCreated " + c8039i.m46979vf() + " rit:" + c8039i.f43825y + "  adType:" + c8039i.f43823mj + " source:" + C7719dt.m33701vf(c9747y));
        C7718a c7718a = new C7718a("view", "created", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis());
        this.f32881t.add(c7718a);
        C7720t.m33713vf(c7718a, c8039i.f43822g, c8039i);
    }

    @Override // com.byazt.p544nj.InterfaceC9145i
    /* JADX INFO: renamed from: a */
    public void mo33632a(C8039i c8039i, C9747y c9747y) {
        C8826qa.m41136vf("Tme_node_line", "TTAdViewNodeLineObserver onAttached " + c8039i.m46979vf() + " rit:" + c8039i.f43825y + "  adType:" + c8039i.f43823mj + " source:" + C7719dt.m33701vf(c9747y));
        m33630vf(c8039i);
        this.f32879dt = true;
        C7718a c7718a = new C7718a("view", "attached", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis());
        this.f32881t.add(c7718a);
        C7720t.m33713vf(c7718a, c8039i.f43822g, c8039i);
    }

    @Override // com.byazt.p544nj.InterfaceC9145i
    /* JADX INFO: renamed from: t */
    public void mo33636t(C8039i c8039i, C9747y c9747y) {
        C8826qa.m41136vf("Tme_node_line", "TTAdViewNodeLineObserver onFocused " + c8039i.m46979vf() + " rit:" + c8039i.f43825y + "  adType:" + c8039i.f43823mj + " source:" + C7719dt.m33701vf(c9747y));
        m33630vf(c8039i);
        this.f32879dt = true;
        C7718a c7718a = new C7718a("view", "focused", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis(), C7719dt.m33701vf(c9747y));
        this.f32881t.add(c7718a);
        C7720t.m33713vf(c7718a, c8039i.f43822g, c8039i);
    }

    @Override // com.byazt.p544nj.InterfaceC9145i
    /* JADX INFO: renamed from: dt */
    public void mo33633dt(C8039i c8039i, C9747y c9747y) {
        C8826qa.m41136vf("Tme_node_line", "TTAdViewNodeLineObserver onVisibled " + c8039i.m46979vf() + " rit:" + c8039i.f43825y + "  adType:" + c8039i.f43823mj + " source:" + C7719dt.m33701vf(c9747y));
        m33630vf(c8039i);
        this.f32879dt = true;
        C7718a c7718a = new C7718a("view", "visibled", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis());
        this.f32881t.add(c7718a);
        C7720t.m33713vf(c7718a, c8039i.f43822g, c8039i);
    }

    @Override // com.byazt.p544nj.InterfaceC9145i
    /* JADX INFO: renamed from: i */
    public void mo33634i(C8039i c8039i, C9747y c9747y) {
        C8826qa.m41136vf("Tme_node_line", "TTAdViewNodeLineObserver onInvisibled " + c8039i.m46979vf() + " rit:" + c8039i.f43825y + "  adType:" + c8039i.f43823mj + " source:" + C7719dt.m33701vf(c9747y));
        m33630vf(c8039i);
        this.f32879dt = true;
        C7718a c7718a = new C7718a("view", "invisibled", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis());
        this.f32881t.add(c7718a);
        C7720t.m33713vf(c7718a, c8039i.f43822g, c8039i);
    }

    @Override // com.byazt.p544nj.InterfaceC9145i
    /* JADX INFO: renamed from: w */
    public void mo33638w(C8039i c8039i, C9747y c9747y) {
        C8826qa.m41136vf("Tme_node_line", "TTAdViewNodeLineObserver onDetached " + c8039i.m46979vf() + " rit:" + c8039i.f43825y + "  adType:" + c8039i.f43823mj + " source:" + C7719dt.m33701vf(c9747y));
        m33630vf(c8039i);
        this.f32879dt = true;
        C7718a c7718a = new C7718a("view", "detached", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis());
        this.f32881t.add(c7718a);
        C7720t.m33713vf(c7718a, c8039i.f43822g, c8039i);
    }

    @Override // com.byazt.p544nj.InterfaceC9145i
    /* JADX INFO: renamed from: mj */
    public void mo33635mj(C8039i c8039i, C9747y c9747y) {
        C8826qa.m41136vf("Tme_node_line", "TTAdViewNodeLineObserver onEnd " + c8039i.m46979vf() + " rit:" + c8039i.f43825y + "  adType:" + c8039i.f43823mj + " source:" + C7719dt.m33701vf(c9747y));
        if (this.f32882vf) {
            return;
        }
        this.f32882vf = true;
        C9420y.m44864qa().m44932t().m54658a(this.f32878a);
        C7718a c7718a = new C7718a("view", "end", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis(), C7719dt.m33701vf(c9747y));
        this.f32881t.add(c7718a);
        C7720t.m33713vf(c7718a, c8039i.f43822g, c8039i);
        if (this.f32879dt) {
            m33628a(c8039i);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m33628a(C8039i c8039i) {
        if (c8039i == null || c8039i.f43822g == null) {
            return;
        }
        C8826qa.m41136vf("Tme_node_line", "view_observer_send  l_id:" + c8039i.m46979vf() + "  n_l:" + C7719dt.m33703vf(this.f32881t));
        for (C7718a c7718a : this.f32881t) {
            C8826qa.m41136vf("Tme_node_line", "lifecycleType:" + c7718a.m33685a() + "  eventType:" + c7718a.m33689vf() + "  ts:" + c7718a.m33688t() + "  source:" + c7718a.m33686dt());
        }
        if (m33631vf()) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("lifecycle_id", this.f32880i.m46979vf());
                jSONObject.putOpt("container_rect", this.f32880i.f34749vf);
                jSONObject.putOpt("image_rect", this.f32880i.f34746a);
                jSONObject.putOpt("video_rect", this.f32880i.f34748t);
                int i = this.f32880i.f34747dt;
                if (i > 0) {
                    jSONObject.putOpt("image_mode", Integer.valueOf(i));
                }
                C7719dt.m33707vf(this.f32881t, c8039i, "view_node_line", jSONObject);
                C7719dt.m33705vf(C7721vf.m33714vf("view") + c8039i.m46979vf(), c8039i.f43826z);
            } catch (Throwable unused) {
            }
        }
    }
}
