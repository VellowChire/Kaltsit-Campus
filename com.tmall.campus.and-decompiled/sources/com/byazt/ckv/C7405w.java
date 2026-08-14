package com.byazt.ckv;

import android.view.View;
import com.byazt.bvr.C7297y;
import com.byazt.p271az.C7088k;
import com.byazt.p339dz.C7587a;
import com.byazt.p339dz.C7589i;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.tpb.AbstractC10135fo;

/* JADX INFO: renamed from: com.byazt.ckv.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 690, 80})
public class C7405w extends AbstractC7403t {
    public C7405w(TTBaseVideoActivity tTBaseVideoActivity, C7088k c7088k, C7587a c7587a, C7589i c7589i, boolean z) {
        super(tTBaseVideoActivity, c7088k, c7587a, c7589i, z);
    }

    @Override // com.byazt.ckv.AbstractC7403t, com.byazt.ckv.InterfaceC7400a
    /* JADX INFO: renamed from: t */
    public void mo31177t(View view) {
        super.mo31177t(view);
        this.f31165w.m35926t("video_player");
    }

    @Override // com.byazt.ckv.AbstractC7403t, com.byazt.ckv.InterfaceC7400a
    /* JADX INFO: renamed from: a */
    public void mo31173a(View view) {
        super.mo31173a(view);
        if (this.f31165w.m35871b() instanceof C7297y) {
            this.f31165w.m35885fj();
        }
        this.f31165w.m35953xj();
    }

    @Override // com.byazt.ckv.AbstractC7403t, com.byazt.ckv.InterfaceC7400a
    /* JADX INFO: renamed from: vf */
    public void mo31178vf(View view) {
        super.mo31178vf(view);
        if (m31184vf()) {
            return;
        }
        this.f31165w.m35898jr().m32568vf();
        if (this.f31165w.m35871b().mo30317b()) {
            m31186a();
        } else {
            m31187t();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m31186a() {
        AbstractC10135fo abstractC10135fo = new AbstractC10135fo() { // from class: com.byazt.ckv.w.1
            @Override // com.byazt.tpb.AbstractC10135fo
            /* JADX INFO: renamed from: a */
            public void mo30359a() {
                C7405w.this.f31165w.m35891h();
                C7405w.this.f31165w.m35917po().postDelayed(new Runnable() { // from class: com.byazt.ckv.w.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C7405w.this.f31165w.mo35861a();
                    }
                }, 100L);
            }
        };
        int iM35893i = this.f31165w.m35893i(2);
        if (this.f31159a.m28169dl() != 7 ? iM35893i == 1 : !(!this.f31159a.m28511xq() || this.f31165w.m35913o())) {
            if (m31185vf(abstractC10135fo)) {
                return;
            }
            abstractC10135fo.mo30359a();
            return;
        }
        this.f31165w.m35924t();
    }

    /* JADX INFO: renamed from: t */
    private void m31187t() {
        AbstractC10135fo abstractC10135fo = new AbstractC10135fo() { // from class: com.byazt.ckv.w.2
            @Override // com.byazt.tpb.AbstractC10135fo
            /* JADX INFO: renamed from: a */
            public void mo30359a() {
                C7405w.this.f31165w.m35924t();
            }
        };
        if (m31185vf(abstractC10135fo)) {
            return;
        }
        abstractC10135fo.mo30359a();
    }

    @Override // com.byazt.ckv.AbstractC7403t, com.byazt.ckv.InterfaceC7400a
    /* JADX INFO: renamed from: w */
    public void mo31179w(View view) {
        super.mo31179w(view);
        mo31178vf(view);
    }

    @Override // com.byazt.ckv.AbstractC7403t, com.byazt.ckv.InterfaceC7400a
    /* JADX INFO: renamed from: mj */
    public void mo31176mj(View view) {
        super.mo31176mj(view);
        this.f31165w.m35878dg();
    }
}
