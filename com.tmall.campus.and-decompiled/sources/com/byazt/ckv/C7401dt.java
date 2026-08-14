package com.byazt.ckv;

import android.view.View;
import com.byazt.p271az.C7088k;
import com.byazt.p339dz.C7587a;
import com.byazt.p339dz.C7589i;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.tpb.AbstractC10135fo;

/* JADX INFO: renamed from: com.byazt.ckv.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 690, 71})
public class C7401dt extends AbstractC7403t {
    public C7401dt(TTBaseVideoActivity tTBaseVideoActivity, C7088k c7088k, C7587a c7587a, C7589i c7589i, boolean z) {
        super(tTBaseVideoActivity, c7088k, c7587a, c7589i, z);
    }

    @Override // com.byazt.ckv.AbstractC7403t, com.byazt.ckv.InterfaceC7400a
    /* JADX INFO: renamed from: t */
    public void mo31177t(View view) {
        super.mo31177t(view);
        this.f31165w.m35926t(this.f31160dt.m32488po());
    }

    @Override // com.byazt.ckv.AbstractC7403t, com.byazt.ckv.InterfaceC7400a
    /* JADX INFO: renamed from: a */
    public void mo31173a(View view) {
        super.mo31173a(view);
        this.f31165w.m35885fj();
    }

    @Override // com.byazt.ckv.AbstractC7403t, com.byazt.ckv.InterfaceC7400a
    /* JADX INFO: renamed from: vf */
    public void mo31178vf(View view) {
        super.mo31178vf(view);
        if (m31184vf()) {
            return;
        }
        this.f31165w.m35898jr().m32563a();
        if (this.f31160dt.m32484mp()) {
            this.f31165w.mo35861a();
        } else if (this.f31165w.m35871b().mo30317b()) {
            m31180a();
        } else {
            m31181t();
        }
    }

    @Override // com.byazt.ckv.AbstractC7403t, com.byazt.ckv.InterfaceC7400a
    /* JADX INFO: renamed from: w */
    public void mo31179w(View view) {
        super.mo31179w(view);
        mo31178vf(view);
    }

    /* JADX INFO: renamed from: a */
    private void m31180a() {
        AbstractC10135fo abstractC10135fo = new AbstractC10135fo() { // from class: com.byazt.ckv.dt.1
            @Override // com.byazt.tpb.AbstractC10135fo
            /* JADX INFO: renamed from: a */
            public void mo30359a() {
                C7401dt.this.f31165w.mo35861a();
            }
        };
        if (m31185vf(abstractC10135fo)) {
            this.f31162mj--;
        } else {
            abstractC10135fo.mo30359a();
        }
    }

    /* JADX INFO: renamed from: t */
    private void m31181t() {
        this.f31165w.mo35861a();
    }
}
