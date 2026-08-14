package com.byazt.etf;

import android.text.TextUtils;
import com.byazt.gpz.C8044y;
import com.byazt.p358ex.C7718a;
import com.byazt.p358ex.C7719dt;
import com.byazt.p358ex.C7720t;
import com.byazt.p358ex.C7721vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p544nj.InterfaceC9146mj;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11144vf;
import com.byazt.rfk.C9747y;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.etf.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 476, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C7712y implements InterfaceC9146mj {

    /* JADX INFO: renamed from: dt */
    public boolean f32885dt;

    /* JADX INFO: renamed from: i */
    public C8044y f32886i;

    /* JADX INFO: renamed from: t */
    public List<C7718a> f32887t = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: vf */
    public boolean f32888vf = false;

    /* JADX INFO: renamed from: a */
    public C11144vf.a f32884a = new C11144vf.a() { // from class: com.byazt.etf.y.1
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
            C7712y c7712y = C7712y.this;
            if (c7712y.f32888vf || c7712y.f32886i == null || C7712y.this.f32886i.f43822g == null) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("lifecycle_id", C7712y.this.f32886i.m46979vf());
                if (!TextUtils.isEmpty(C7712y.this.f32886i.f34766a)) {
                    jSONObject.putOpt("style_id", C7712y.this.f32886i.f34766a);
                }
                jSONObject.putOpt("style_category", Integer.valueOf(C7712y.this.f32886i.f34769t));
                jSONObject.putOpt("component_type", Integer.valueOf(C7712y.this.f32886i.f34770vf));
                jSONObject.putOpt("render_sequence", Integer.valueOf(C7712y.this.f32886i.f34767dt));
                jSONObject.putOpt("display_area", Integer.valueOf(C7712y.this.f32886i.f34768i));
                jSONObject.putOpt("node_line_name", "easy_play_node_line");
                C7719dt.m33708vf(jSONObject, C7712y.this.f32886i, (List<C7718a>) C7712y.this.f32887t, "easy_play");
            } catch (Throwable unused) {
            }
        }
    };

    /* JADX INFO: renamed from: vf */
    private boolean m33643vf() {
        return C9390c.m44357a().m52313kx();
    }

    /* JADX INFO: renamed from: vf */
    private void m33642vf(C8044y c8044y) {
        if (this.f32886i == null) {
            this.f32886i = c8044y;
        }
        if (!m33643vf() || this.f32888vf) {
            return;
        }
        this.f32886i = c8044y;
        C9420y.m44864qa().m44932t().m54668vf(this.f32884a);
    }

    @Override // com.byazt.p544nj.InterfaceC9146mj
    /* JADX INFO: renamed from: vf */
    public void mo33649vf(C8044y c8044y, C9747y c9747y) {
        C8826qa.m41136vf("Tme_node_line", "TTEasyPlayNodeLineObserver onCreated " + c8044y.m46979vf() + " rit:" + c8044y.f43825y + "  adType:" + c8044y.f43823mj + " source:" + C7719dt.m33701vf(c9747y));
        C7718a c7718a = new C7718a("easy_play", "created", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis());
        this.f32887t.add(c7718a);
        C7720t.m33713vf(c7718a, c8044y.f43822g, c8044y);
    }

    @Override // com.byazt.p544nj.InterfaceC9146mj
    /* JADX INFO: renamed from: a */
    public void mo33644a(C8044y c8044y, C9747y c9747y) {
        m33642vf(c8044y);
        this.f32885dt = true;
        C8826qa.m41136vf("Tme_node_line", "TTEasyPlayNodeLineObserver onStarted " + c8044y.m46979vf() + " rit:" + c8044y.f43825y + "  adType:" + c8044y.f43823mj + " source:" + C7719dt.m33701vf(c9747y));
        C7718a c7718a = new C7718a("easy_play", "started", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis());
        this.f32887t.add(c7718a);
        C7720t.m33713vf(c7718a, c8044y.f43822g, c8044y);
    }

    @Override // com.byazt.p544nj.InterfaceC9146mj
    /* JADX INFO: renamed from: t */
    public void mo33648t(C8044y c8044y, C9747y c9747y) {
        m33642vf(c8044y);
        this.f32885dt = true;
        C8826qa.m41136vf("Tme_node_line", "TTEasyPlayNodeLineObserver onLoaded " + c8044y.m46979vf() + " rit:" + c8044y.f43825y + "  adType:" + c8044y.f43823mj + " source:" + C7719dt.m33701vf(c9747y));
        C7718a c7718a = new C7718a("easy_play", "loaded", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis(), C7719dt.m33701vf(c9747y));
        this.f32887t.add(c7718a);
        C7720t.m33713vf(c7718a, c8044y.f43822g, c8044y);
    }

    @Override // com.byazt.p544nj.InterfaceC9146mj
    /* JADX INFO: renamed from: dt */
    public void mo33645dt(C8044y c8044y, C9747y c9747y) {
        m33642vf(c8044y);
        this.f32885dt = true;
        C8826qa.m41136vf("Tme_node_line", "TTEasyPlayNodeLineObserver onRenderStarted " + c8044y.m46979vf() + " rit:" + c8044y.f43825y + "  adType:" + c8044y.f43823mj + " source:" + C7719dt.m33701vf(c9747y));
        C7718a c7718a = new C7718a("easy_play", "render_started", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis());
        this.f32887t.add(c7718a);
        C7720t.m33713vf(c7718a, c8044y.f43822g, c8044y);
    }

    @Override // com.byazt.p544nj.InterfaceC9146mj
    /* JADX INFO: renamed from: i */
    public void mo33646i(C8044y c8044y, C9747y c9747y) {
        m33642vf(c8044y);
        this.f32885dt = true;
        C8826qa.m41136vf("Tme_node_line", "TTEasyPlayNodeLineObserver onRendered " + c8044y.m46979vf() + " rit:" + c8044y.f43825y + "  adType:" + c8044y.f43823mj + " source:" + C7719dt.m33701vf(c9747y));
        C7718a c7718a = new C7718a("easy_play", "rendered", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis(), C7719dt.m33701vf(c9747y));
        this.f32887t.add(c7718a);
        C7720t.m33713vf(c7718a, c8044y.f43822g, c8044y);
    }

    @Override // com.byazt.p544nj.InterfaceC9146mj
    /* JADX INFO: renamed from: w */
    public void mo33650w(C8044y c8044y, C9747y c9747y) {
        m33642vf(c8044y);
        this.f32885dt = true;
        C8826qa.m41136vf("Tme_node_line", "TTEasyPlayNodeLineObserver onShowed " + c8044y.m46979vf() + " rit:" + c8044y.f43825y + "  adType:" + c8044y.f43823mj + " source:" + C7719dt.m33701vf(c9747y));
        C7718a c7718a = new C7718a("easy_play", "showed", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis(), C7719dt.m33701vf(c9747y));
        this.f32887t.add(c7718a);
        C7720t.m33713vf(c7718a, c8044y.f43822g, c8044y);
    }

    @Override // com.byazt.p544nj.InterfaceC9146mj
    /* JADX INFO: renamed from: mj */
    public void mo33647mj(C8044y c8044y, C9747y c9747y) {
        m33642vf(c8044y);
        this.f32885dt = true;
        C8826qa.m41136vf("Tme_node_line", "TTEasyPlayNodeLineObserver onClicked " + c8044y.m46979vf() + " rit:" + c8044y.f43825y + "  adType:" + c8044y.f43823mj + " source:" + C7719dt.m33701vf(c9747y));
        C7718a c7718a = new C7718a("easy_play", "clicked", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis());
        this.f32887t.add(c7718a);
        C7720t.m33713vf(c7718a, c8044y.f43822g, c8044y);
    }

    @Override // com.byazt.p544nj.InterfaceC9146mj
    /* JADX INFO: renamed from: y */
    public void mo33651y(C8044y c8044y, C9747y c9747y) {
        C8826qa.m41136vf("Tme_node_line", "TTEasyPlayNodeLineObserver onEnd " + c8044y.m46979vf() + " rit:" + c8044y.f43825y + "  adType:" + c8044y.f43823mj + " source:" + C7719dt.m33701vf(c9747y));
        if (this.f32888vf) {
            return;
        }
        this.f32888vf = true;
        C9420y.m44864qa().m44932t().m54658a(this.f32884a);
        C7718a c7718a = new C7718a("easy_play", "end", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis(), C7719dt.m33701vf(c9747y));
        this.f32887t.add(c7718a);
        C7720t.m33713vf(c7718a, c8044y.f43822g, c8044y);
        if (this.f32885dt) {
            m33640a(c8044y);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m33640a(C8044y c8044y) {
        if (c8044y == null || c8044y.f43822g == null) {
            return;
        }
        C8826qa.m41136vf("Tme_node_line", "easy_play_observer_send  l_id:" + c8044y.m46979vf() + "  n_l:" + C7719dt.m33703vf(this.f32887t));
        for (C7718a c7718a : this.f32887t) {
            C8826qa.m41136vf("Tme_node_line", "lifecycleType:" + c7718a.m33685a() + "  eventType:" + c7718a.m33689vf() + "  ts:" + c7718a.m33688t() + "  source:" + c7718a.m33686dt());
        }
        if (m33643vf()) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("lifecycle_id", this.f32886i.m46979vf());
                if (!TextUtils.isEmpty(this.f32886i.f34766a)) {
                    jSONObject.putOpt("style_id", this.f32886i.f34766a);
                }
                jSONObject.putOpt("style_category", Integer.valueOf(this.f32886i.f34769t));
                jSONObject.putOpt("component_type", Integer.valueOf(this.f32886i.f34770vf));
                jSONObject.putOpt("render_sequence", Integer.valueOf(this.f32886i.f34767dt));
                jSONObject.putOpt("display_area", Integer.valueOf(this.f32886i.f34768i));
                C7719dt.m33707vf(this.f32887t, c8044y, "easy_play_node_line", jSONObject);
                C7719dt.m33705vf(C7721vf.m33714vf("easy_play") + c8044y.m46979vf(), c8044y.f43826z);
            } catch (Throwable unused) {
            }
        }
    }
}
