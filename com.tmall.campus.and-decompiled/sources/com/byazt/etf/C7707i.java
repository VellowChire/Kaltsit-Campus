package com.byazt.etf;

import com.byazt.gpz.C8038dt;
import com.byazt.p358ex.C7718a;
import com.byazt.p358ex.C7719dt;
import com.byazt.p358ex.C7720t;
import com.byazt.p358ex.C7721vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p544nj.InterfaceC9144dt;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11144vf;
import com.byazt.rfk.C9747y;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.etf.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 476, 73})
public class C7707i implements InterfaceC9144dt {

    /* JADX INFO: renamed from: dt */
    public C8038dt f32867dt;

    /* JADX INFO: renamed from: t */
    public List<C7718a> f32868t = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: vf */
    public boolean f32869vf = false;

    /* JADX INFO: renamed from: a */
    public C11144vf.a f32866a = new C11144vf.a() { // from class: com.byazt.etf.i.1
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
            C7707i c7707i = C7707i.this;
            if (c7707i.f32869vf || c7707i.f32867dt == null || C7707i.this.f32867dt.f43822g == null) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("lifecycle_id", C7707i.this.f32867dt.m46979vf());
                jSONObject.putOpt("video_type", Integer.valueOf(C7707i.this.f32867dt.f34745vf));
                jSONObject.putOpt("node_line_name", "video_node_line");
                C7719dt.m33708vf(jSONObject, C7707i.this.f32867dt, (List<C7718a>) C7707i.this.f32868t, "video");
            } catch (Throwable unused) {
            }
        }
    };

    /* JADX INFO: renamed from: vf */
    private boolean m33604vf() {
        return C9390c.m44357a().m52313kx();
    }

    /* JADX INFO: renamed from: vf */
    private void m33603vf(C8038dt c8038dt) {
        if (this.f32867dt == null) {
            this.f32867dt = c8038dt;
        }
        if (!m33604vf() || this.f32869vf) {
            return;
        }
        this.f32867dt = c8038dt;
        C9420y.m44864qa().m44932t().m54668vf(this.f32866a);
    }

    @Override // com.byazt.p544nj.InterfaceC9144dt
    /* JADX INFO: renamed from: vf */
    public void mo33612vf(C8038dt c8038dt, C9747y c9747y) {
        m33603vf(c8038dt);
        C8826qa.m41136vf("Tme_node_line", "TTAdVideoNodeLineObserver onCreated " + c8038dt.m46979vf() + " rit:" + c8038dt.f43825y + "  adType:" + c8038dt.f43823mj + " source:" + C7719dt.m33701vf(c9747y));
        C7718a c7718a = new C7718a("video", "created", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis());
        this.f32868t.add(c7718a);
        C7720t.m33713vf(c7718a, c8038dt.f43822g, c8038dt);
    }

    @Override // com.byazt.p544nj.InterfaceC9144dt
    /* JADX INFO: renamed from: a */
    public void mo33605a(C8038dt c8038dt, C9747y c9747y) {
        m33603vf(c8038dt);
        C8826qa.m41136vf("Tme_node_line", "TTAdVideoNodeLineObserver onInitialized " + c8038dt.m46979vf() + " rit:" + c8038dt.f43825y + "  adType:" + c8038dt.f43823mj + " source:" + C7719dt.m33701vf(c9747y));
        C7718a c7718a = new C7718a("video", "initialized", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis());
        this.f32868t.add(c7718a);
        C7720t.m33713vf(c7718a, c8038dt.f43822g, c8038dt);
    }

    @Override // com.byazt.p544nj.InterfaceC9144dt
    /* JADX INFO: renamed from: t */
    public void mo33611t(C8038dt c8038dt, C9747y c9747y) {
        m33603vf(c8038dt);
        C8826qa.m41136vf("Tme_node_line", "TTAdVideoNodeLineObserver onStarted " + c8038dt.m46979vf() + " rit:" + c8038dt.f43825y + "  adType:" + c8038dt.f43823mj + " source:" + C7719dt.m33701vf(c9747y));
        C7718a c7718a = new C7718a("video", "started", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis(), C7719dt.m33701vf(c9747y));
        this.f32868t.add(c7718a);
        C7720t.m33713vf(c7718a, c8038dt.f43822g, c8038dt);
    }

    @Override // com.byazt.p544nj.InterfaceC9144dt
    /* JADX INFO: renamed from: dt */
    public void mo33606dt(C8038dt c8038dt, C9747y c9747y) {
        m33603vf(c8038dt);
        C8826qa.m41136vf("Tme_node_line", "TTAdVideoNodeLineObserver onPrepared " + c8038dt.m46979vf() + " rit:" + c8038dt.f43825y + "  adType:" + c8038dt.f43823mj + " source:" + C7719dt.m33701vf(c9747y));
        C7718a c7718a = new C7718a("video", "prepared", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis());
        this.f32868t.add(c7718a);
        C7720t.m33713vf(c7718a, c8038dt.f43822g, c8038dt);
    }

    @Override // com.byazt.p544nj.InterfaceC9144dt
    /* JADX INFO: renamed from: i */
    public void mo33609i(C8038dt c8038dt, C9747y c9747y) {
        m33603vf(c8038dt);
        C8826qa.m41136vf("Tme_node_line", "TTAdVideoNodeLineObserver onPlayed " + c8038dt.m46979vf() + " rit:" + c8038dt.f43825y + "  adType:" + c8038dt.f43823mj + " source:" + C7719dt.m33701vf(c9747y));
        C7718a c7718a = new C7718a("video", "played", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis(), C7719dt.m33701vf(c9747y));
        this.f32868t.add(c7718a);
        C7720t.m33713vf(c7718a, c8038dt.f43822g, c8038dt);
    }

    @Override // com.byazt.p544nj.InterfaceC9144dt
    /* JADX INFO: renamed from: w */
    public void mo33613w(C8038dt c8038dt, C9747y c9747y) {
        m33603vf(c8038dt);
        C8826qa.m41136vf("Tme_node_line", "TTAdVideoNodeLineObserver onBuffered " + c8038dt.m46979vf() + " rit:" + c8038dt.f43825y + "  adType:" + c8038dt.f43823mj + " source:" + C7719dt.m33701vf(c9747y));
        C7718a c7718a = new C7718a("video", "buffered", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis());
        this.f32868t.add(c7718a);
        C7720t.m33713vf(c7718a, c8038dt.f43822g, c8038dt);
    }

    @Override // com.byazt.p544nj.InterfaceC9144dt
    /* JADX INFO: renamed from: mj */
    public void mo33610mj(C8038dt c8038dt, C9747y c9747y) {
        m33603vf(c8038dt);
        C8826qa.m41136vf("Tme_node_line", "TTAdVideoNodeLineObserver onPaused " + c8038dt.m46979vf() + " rit:" + c8038dt.f43825y + "  adType:" + c8038dt.f43823mj + " source:" + C7719dt.m33701vf(c9747y));
        C7718a c7718a = new C7718a("video", "paused", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis());
        this.f32868t.add(c7718a);
        C7720t.m33713vf(c7718a, c8038dt.f43822g, c8038dt);
    }

    @Override // com.byazt.p544nj.InterfaceC9144dt
    /* JADX INFO: renamed from: y */
    public void mo33614y(C8038dt c8038dt, C9747y c9747y) {
        m33603vf(c8038dt);
        C8826qa.m41136vf("Tme_node_line", "TTAdVideoNodeLineObserver onStopped " + c8038dt.m46979vf() + " rit:" + c8038dt.f43825y + "  adType:" + c8038dt.f43823mj + " source:" + C7719dt.m33701vf(c9747y));
        C7718a c7718a = new C7718a("video", DXRecyclerLayout.LOAD_MORE_STOPED, c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis());
        this.f32868t.add(c7718a);
        C7720t.m33713vf(c7718a, c8038dt.f43822g, c8038dt);
    }

    @Override // com.byazt.p544nj.InterfaceC9144dt
    /* JADX INFO: renamed from: g */
    public void mo33608g(C8038dt c8038dt, C9747y c9747y) {
        m33603vf(c8038dt);
        C8826qa.m41136vf("Tme_node_line", "TTAdVideoNodeLineObserver onCompleted " + c8038dt.m46979vf() + " rit:" + c8038dt.f43825y + "  adType:" + c8038dt.f43823mj + " source:" + C7719dt.m33701vf(c9747y));
        C7718a c7718a = new C7718a("video", "completed", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis());
        this.f32868t.add(c7718a);
        C7720t.m33713vf(c7718a, c8038dt.f43822g, c8038dt);
    }

    @Override // com.byazt.p544nj.InterfaceC9144dt
    /* JADX INFO: renamed from: fo */
    public void mo33607fo(C8038dt c8038dt, C9747y c9747y) {
        C8826qa.m41136vf("Tme_node_line", "TTAdVideoNodeLineObserver onEnd " + c8038dt.m46979vf() + " rit:" + c8038dt.f43825y + "  adType:" + c8038dt.f43823mj + " source:" + C7719dt.m33701vf(c9747y));
        if (this.f32869vf) {
            return;
        }
        this.f32869vf = true;
        C9420y.m44864qa().m44932t().m54658a(this.f32866a);
        C7718a c7718a = new C7718a("video", "end", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis(), C7719dt.m33701vf(c9747y));
        this.f32868t.add(c7718a);
        C7720t.m33713vf(c7718a, c8038dt.f43822g, c8038dt);
        m33601a(c8038dt);
    }

    /* JADX INFO: renamed from: a */
    private void m33601a(C8038dt c8038dt) {
        if (c8038dt == null || c8038dt.f43822g == null) {
            return;
        }
        C8826qa.m41136vf("Tme_node_line", "video_observer_send  l_id:" + c8038dt.m46979vf() + "  n_l:" + C7719dt.m33703vf(this.f32868t));
        for (C7718a c7718a : this.f32868t) {
            C8826qa.m41136vf("Tme_node_line", "lifecycleType:" + c7718a.m33685a() + "  eventType:" + c7718a.m33689vf() + "  ts:" + c7718a.m33688t() + "  source:" + c7718a.m33686dt());
        }
        if (m33604vf()) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("lifecycle_id", this.f32867dt.m46979vf());
                jSONObject.putOpt("video_type", Integer.valueOf(this.f32867dt.f34745vf));
                C7719dt.m33707vf(this.f32868t, c8038dt, "video_node_line", jSONObject);
                C7719dt.m33705vf(C7721vf.m33714vf("video") + c8038dt.m46979vf(), c8038dt.m46978a());
            } catch (Throwable unused) {
            }
        }
    }
}
