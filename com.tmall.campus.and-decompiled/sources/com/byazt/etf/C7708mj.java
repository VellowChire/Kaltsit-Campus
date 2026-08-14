package com.byazt.etf;

import com.byazt.gpz.C8043w;
import com.byazt.p358ex.C7718a;
import com.byazt.p358ex.C7719dt;
import com.byazt.p358ex.C7720t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p544nj.InterfaceC9149w;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.rfk.C9747y;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.etf.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 476, 120})
public class C7708mj implements InterfaceC9149w {

    /* JADX INFO: renamed from: a */
    public List<C7718a> f32871a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: vf */
    public boolean f32872vf = false;

    /* JADX INFO: renamed from: vf */
    private boolean m33616vf() {
        return C9390c.m44357a().m52313kx();
    }

    @Override // com.byazt.p544nj.InterfaceC9149w
    /* JADX INFO: renamed from: vf */
    public void mo33620vf(C8043w c8043w, C9747y c9747y) {
        C8826qa.m41136vf("Tme_node_line", "TTAppNodeLineObserver onStarted " + c8043w.m46979vf() + " source:" + C7719dt.m33701vf(c9747y));
        C7718a c7718a = new C7718a("app", "started", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis(), C7719dt.m33701vf(c9747y));
        this.f32871a.add(c7718a);
        C7720t.m33713vf(c7718a, c8043w.f43822g, c8043w);
    }

    @Override // com.byazt.p544nj.InterfaceC9149w
    /* JADX INFO: renamed from: a */
    public void mo33617a(C8043w c8043w, C9747y c9747y) {
        C8826qa.m41136vf("Tme_node_line", "TTAppNodeLineObserver onForegrounded " + c8043w.m46979vf() + " source:" + C7719dt.m33701vf(c9747y));
        C7718a c7718a = new C7718a("app", "foregrounded", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis(), C7719dt.m33701vf(c9747y));
        this.f32871a.add(c7718a);
        C7720t.m33713vf(c7718a, c8043w.f43822g, c8043w);
    }

    @Override // com.byazt.p544nj.InterfaceC9149w
    /* JADX INFO: renamed from: t */
    public void mo33619t(C8043w c8043w, C9747y c9747y) {
        C8826qa.m41136vf("Tme_node_line", "TTAppNodeLineObserver onBackgrounded " + c8043w.m46979vf() + " source:" + C7719dt.m33701vf(c9747y));
        C7718a c7718a = new C7718a("app", "backgrounded", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis());
        this.f32871a.add(c7718a);
        C7720t.m33713vf(c7718a, c8043w.f43822g, c8043w);
        if (this.f32872vf) {
            return;
        }
        m33615vf(c8043w);
    }

    @Override // com.byazt.p544nj.InterfaceC9149w
    /* JADX INFO: renamed from: dt */
    public void mo33618dt(C8043w c8043w, C9747y c9747y) {
        C8826qa.m41136vf("Tme_node_line", "TTAppNodeLineObserver onEnd " + c8043w.m46979vf() + " source:" + C7719dt.m33701vf(c9747y));
        if (this.f32872vf) {
            return;
        }
        this.f32872vf = true;
        C7718a c7718a = new C7718a("app", "end", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis(), C7719dt.m33701vf(c9747y));
        this.f32871a.add(c7718a);
        C7720t.m33713vf(c7718a, c8043w.f43822g, c8043w);
        m33615vf(c8043w);
    }

    /* JADX INFO: renamed from: vf */
    private void m33615vf(C8043w c8043w) {
        if (c8043w == null) {
            return;
        }
        C8826qa.m41136vf("Tme_node_line", "app_observer_send  l_id:" + c8043w.m46979vf() + "  n_l:" + C7719dt.m33703vf(this.f32871a));
        for (C7718a c7718a : this.f32871a) {
            C8826qa.m41136vf("Tme_node_line", "lifecycleType:" + c7718a.m33685a() + "  eventType:" + c7718a.m33689vf() + "  ts:" + c7718a.m33688t() + "  source:" + c7718a.m33686dt());
        }
        if (m33616vf()) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("lifecycle_id", c8043w.m46979vf());
                jSONObject.putOpt("node_line_name", "app_node_line");
                C7719dt.m33708vf(jSONObject, c8043w, this.f32871a, "app");
            } catch (Throwable unused) {
            }
        }
    }
}
