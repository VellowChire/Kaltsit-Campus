package com.byazt.etf;

import com.anythink.core.common.p119f.C4582g;
import com.byazt.gpz.C8042vf;
import com.byazt.p358ex.C7718a;
import com.byazt.p358ex.C7719dt;
import com.byazt.p358ex.C7720t;
import com.byazt.p358ex.C7721vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p544nj.InterfaceC9148vf;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11144vf;
import com.byazt.rfk.C9747y;
import com.taobao.android.sopatch.common.Constants;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.etf.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 476, 63})
public class C7705a implements InterfaceC9148vf {

    /* JADX INFO: renamed from: dt */
    public C8042vf f32854dt;

    /* JADX INFO: renamed from: i */
    public boolean f32855i;

    /* JADX INFO: renamed from: t */
    public List<C7718a> f32856t = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: vf */
    public boolean f32857vf = false;

    /* JADX INFO: renamed from: a */
    public C11144vf.a f32853a = new C11144vf.a() { // from class: com.byazt.etf.a.1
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
            if (!C9420y.m44864qa().m44899gn() && C7705a.this.f32855i) {
                C7705a c7705a = C7705a.this;
                if (c7705a.f32857vf || c7705a.f32854dt == null || C7705a.this.f32854dt.f43822g == null) {
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.putOpt("lifecycle_id", C7705a.this.f32854dt.m46979vf());
                    jSONObject.putOpt(C4582g.a.f12060l, Integer.valueOf(C7705a.this.f32854dt.f34765vf));
                    jSONObject.putOpt("node_line_name", "download_node_line");
                    C7719dt.m33708vf(jSONObject, C7705a.this.f32854dt, (List<C7718a>) C7705a.this.f32856t, Constants.Stage.DOWNLOAD);
                } catch (Throwable unused) {
                }
            }
        }
    };

    /* JADX INFO: renamed from: vf */
    private boolean m33576vf() {
        return C9390c.m44357a().m52313kx();
    }

    /* JADX INFO: renamed from: vf */
    private void m33575vf(C8042vf c8042vf) {
        if (this.f32854dt == null) {
            this.f32854dt = c8042vf;
        }
        if (!m33576vf() || this.f32857vf) {
            return;
        }
        C9420y.m44864qa().m44932t().m54668vf(this.f32853a);
    }

    @Override // com.byazt.p544nj.InterfaceC9148vf
    /* JADX INFO: renamed from: vf */
    public void mo33585vf(C8042vf c8042vf, C9747y c9747y) {
        C8826qa.m41136vf("Tme_node_line", "TTAdDownloadNodeLineObserver onCreated " + c8042vf.m46979vf() + " rit:" + c8042vf.f43825y + "  adType:" + c8042vf.f43823mj + " source:" + C7719dt.m33701vf(c9747y));
        C7718a c7718a = new C7718a(Constants.Stage.DOWNLOAD, "created", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis());
        this.f32856t.add(c7718a);
        C7720t.m33713vf(c7718a, c8042vf.f43822g, c8042vf);
    }

    @Override // com.byazt.p544nj.InterfaceC9148vf
    /* JADX INFO: renamed from: a */
    public void mo33578a(C8042vf c8042vf, C9747y c9747y) {
        m33575vf(c8042vf);
        this.f32855i = true;
        C8826qa.m41136vf("Tme_node_line", "TTAdDownloadNodeLineObserver onStarted " + c8042vf.m46979vf() + " rit:" + c8042vf.f43825y + "  adType:" + c8042vf.f43823mj + " source:" + C7719dt.m33701vf(c9747y));
        C7718a c7718a = new C7718a(Constants.Stage.DOWNLOAD, "started", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis(), C7719dt.m33701vf(c9747y));
        this.f32856t.add(c7718a);
        C7720t.m33713vf(c7718a, c8042vf.f43822g, c8042vf);
    }

    @Override // com.byazt.p544nj.InterfaceC9148vf
    /* JADX INFO: renamed from: t */
    public void mo33584t(C8042vf c8042vf, C9747y c9747y) {
        m33575vf(c8042vf);
        this.f32855i = true;
        C8826qa.m41136vf("Tme_node_line", "TTAdDownloadNodeLineObserver onMarketOpened " + c8042vf.m46979vf() + " rit:" + c8042vf.f43825y + "  adType:" + c8042vf.f43823mj + " source:" + C7719dt.m33701vf(c9747y));
        C7718a c7718a = new C7718a(Constants.Stage.DOWNLOAD, "market_opened", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis(), C7719dt.m33701vf(c9747y));
        this.f32856t.add(c7718a);
        C7720t.m33713vf(c7718a, c8042vf.f43822g, c8042vf);
    }

    @Override // com.byazt.p544nj.InterfaceC9148vf
    /* JADX INFO: renamed from: dt */
    public void mo33579dt(C8042vf c8042vf, C9747y c9747y) {
        m33575vf(c8042vf);
        this.f32855i = true;
        C8826qa.m41136vf("Tme_node_line", "TTAdDownloadNodeLineObserver onMarketClosed " + c8042vf.m46979vf() + " rit:" + c8042vf.f43825y + "  adType:" + c8042vf.f43823mj + " source:" + C7719dt.m33701vf(c9747y));
        C7718a c7718a = new C7718a(Constants.Stage.DOWNLOAD, "market_closed", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis(), 1);
        this.f32856t.add(c7718a);
        C7720t.m33713vf(c7718a, c8042vf.f43822g, c8042vf);
    }

    @Override // com.byazt.p544nj.InterfaceC9148vf
    /* JADX INFO: renamed from: i */
    public void mo33582i(C8042vf c8042vf, C9747y c9747y) {
        m33575vf(c8042vf);
        this.f32855i = true;
        C8826qa.m41136vf("Tme_node_line", "TTAdDownloadNodeLineObserver onDownloadStarted " + c8042vf.m46979vf() + " rit:" + c8042vf.f43825y + "  adType:" + c8042vf.f43823mj + " source:" + C7719dt.m33701vf(c9747y));
        C7718a c7718a = new C7718a(Constants.Stage.DOWNLOAD, "download_started", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis(), C7719dt.m33701vf(c9747y));
        this.f32856t.add(c7718a);
        C7720t.m33713vf(c7718a, c8042vf.f43822g, c8042vf);
    }

    @Override // com.byazt.p544nj.InterfaceC9148vf
    /* JADX INFO: renamed from: w */
    public void mo33586w(C8042vf c8042vf, C9747y c9747y) {
        m33575vf(c8042vf);
        this.f32855i = true;
        C8826qa.m41136vf("Tme_node_line", "TTAdDownloadNodeLineObserver onDownloadPaused " + c8042vf.m46979vf() + " rit:" + c8042vf.f43825y + "  adType:" + c8042vf.f43823mj + " source:" + C7719dt.m33701vf(c9747y));
        C7718a c7718a = new C7718a(Constants.Stage.DOWNLOAD, "download_paused", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis());
        this.f32856t.add(c7718a);
        C7720t.m33713vf(c7718a, c8042vf.f43822g, c8042vf);
    }

    @Override // com.byazt.p544nj.InterfaceC9148vf
    /* JADX INFO: renamed from: mj */
    public void mo33583mj(C8042vf c8042vf, C9747y c9747y) {
        m33575vf(c8042vf);
        this.f32855i = true;
        C8826qa.m41136vf("Tme_node_line", "TTAdDownloadNodeLineObserver onDownloadFailed " + c8042vf.m46979vf() + " rit:" + c8042vf.f43825y + "  adType:" + c8042vf.f43823mj + " source:" + C7719dt.m33701vf(c9747y));
        C7718a c7718a = new C7718a(Constants.Stage.DOWNLOAD, "download_failed", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis(), C7719dt.m33701vf(c9747y));
        this.f32856t.add(c7718a);
        C7720t.m33713vf(c7718a, c8042vf.f43822g, c8042vf);
    }

    @Override // com.byazt.p544nj.InterfaceC9148vf
    /* JADX INFO: renamed from: y */
    public void mo33587y(C8042vf c8042vf, C9747y c9747y) {
        m33575vf(c8042vf);
        this.f32855i = true;
        C8826qa.m41136vf("Tme_node_line", "TTAdDownloadNodeLineObserver onDownloadCanceled " + c8042vf.m46979vf() + " rit:" + c8042vf.f43825y + "  adType:" + c8042vf.f43823mj + " source:" + C7719dt.m33701vf(c9747y));
        C7718a c7718a = new C7718a(Constants.Stage.DOWNLOAD, "download_canceled", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis());
        this.f32856t.add(c7718a);
        C7720t.m33713vf(c7718a, c8042vf.f43822g, c8042vf);
    }

    @Override // com.byazt.p544nj.InterfaceC9148vf
    /* JADX INFO: renamed from: g */
    public void mo33581g(C8042vf c8042vf, C9747y c9747y) {
        m33575vf(c8042vf);
        this.f32855i = true;
        C8826qa.m41136vf("Tme_node_line", "TTAdDownloadNodeLineObserver onDownloadFinished " + c8042vf.m46979vf() + " rit:" + c8042vf.f43825y + "  adType:" + c8042vf.f43823mj + " source:" + C7719dt.m33701vf(c9747y));
        C7718a c7718a = new C7718a(Constants.Stage.DOWNLOAD, "download_finished", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis());
        this.f32856t.add(c7718a);
        C7720t.m33713vf(c7718a, c8042vf.f43822g, c8042vf);
    }

    @Override // com.byazt.p544nj.InterfaceC9148vf
    /* JADX INFO: renamed from: fo */
    public void mo33580fo(C8042vf c8042vf, C9747y c9747y) {
        C8826qa.m41136vf("Tme_node_line", "TTAdDownloadNodeLineObserver onEnd " + c8042vf.m46979vf() + " rit:" + c8042vf.f43825y + "  adType:" + c8042vf.f43823mj + " source:" + C7719dt.m33701vf(c9747y));
        if (this.f32857vf) {
            return;
        }
        this.f32857vf = true;
        C9420y.m44864qa().m44932t().m54658a(this.f32853a);
        C7718a c7718a = new C7718a(Constants.Stage.DOWNLOAD, "end", c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis(), C7719dt.m33701vf(c9747y));
        this.f32856t.add(c7718a);
        C7720t.m33713vf(c7718a, c8042vf.f43822g, c8042vf);
        if (this.f32855i) {
            m33573a(c8042vf);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m33573a(C8042vf c8042vf) {
        if (c8042vf == null || c8042vf.f43822g == null) {
            return;
        }
        C8826qa.m41136vf("Tme_node_line", "download_observer_send  l_id:" + c8042vf.m46979vf() + "  n_l:" + C7719dt.m33703vf(this.f32856t));
        for (C7718a c7718a : this.f32856t) {
            C8826qa.m41136vf("Tme_node_line", "lifecycleType:" + c7718a.m33685a() + "  eventType:" + c7718a.m33689vf() + "  ts:" + c7718a.m33688t() + "  source:" + c7718a.m33686dt());
        }
        if (m33576vf()) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("lifecycle_id", c8042vf.m46979vf());
                jSONObject.putOpt(C4582g.a.f12060l, Integer.valueOf(this.f32854dt.f34765vf));
                C7719dt.m33707vf(this.f32856t, c8042vf, "download_node_line", jSONObject);
                C7719dt.m33705vf(C7721vf.m33714vf(Constants.Stage.DOWNLOAD) + c8042vf.m46979vf(), c8042vf.m46978a());
            } catch (Throwable unused) {
            }
        }
    }
}
