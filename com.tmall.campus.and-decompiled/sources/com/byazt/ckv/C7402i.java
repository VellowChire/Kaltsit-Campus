package com.byazt.ckv;

import android.view.View;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7115tn;
import com.byazt.p339dz.C7587a;
import com.byazt.p339dz.C7589i;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p587pl.C9488fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.tpb.AbstractC10135fo;

/* JADX INFO: renamed from: com.byazt.ckv.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 690, 73})
public class C7402i extends AbstractC7403t {
    public C7402i(TTBaseVideoActivity tTBaseVideoActivity, C7088k c7088k, C7587a c7587a, C7589i c7589i, boolean z) {
        super(tTBaseVideoActivity, c7088k, c7587a, c7589i, z);
    }

    @Override // com.byazt.ckv.AbstractC7403t, com.byazt.ckv.InterfaceC7400a
    /* JADX INFO: renamed from: t */
    public void mo31177t(View view) {
        super.mo31177t(view);
        this.f31165w.m35926t("playable");
    }

    @Override // com.byazt.ckv.AbstractC7403t, com.byazt.ckv.InterfaceC7400a
    /* JADX INFO: renamed from: a */
    public void mo31173a(View view) {
        super.mo31173a(view);
        if (C7115tn.m28849dt(this.f31159a)) {
            this.f31165w.m35953xj();
        } else {
            this.f31165w.m35885fj();
        }
    }

    @Override // com.byazt.ckv.AbstractC7403t, com.byazt.ckv.InterfaceC7400a
    /* JADX INFO: renamed from: vf */
    public void mo31178vf(View view) {
        super.mo31178vf(view);
        if (m31184vf()) {
            return;
        }
        this.f31165w.m35898jr().m32568vf();
        if (C7115tn.m28855ju(this.f31159a) || C9488fo.m45368i(this.f31159a) || C9488fo.m45366dt(this.f31159a)) {
            this.f31165w.m35886fo();
            return;
        }
        AbstractC10135fo abstractC10135fo = new AbstractC10135fo() { // from class: com.byazt.ckv.i.1
            @Override // com.byazt.tpb.AbstractC10135fo
            /* JADX INFO: renamed from: a */
            public void mo30359a() {
                C7402i.this.f31165w.m35891h();
                C7402i.this.f31165w.mo35861a();
            }
        };
        if (m31185vf(abstractC10135fo)) {
            this.f31162mj--;
        } else {
            abstractC10135fo.mo30359a();
        }
    }

    @Override // com.byazt.ckv.AbstractC7403t, com.byazt.ckv.InterfaceC7400a
    /* JADX INFO: renamed from: w */
    public void mo31179w(View view) {
        super.mo31179w(view);
        if (C9488fo.m45368i(this.f31159a) || C9488fo.m45366dt(this.f31159a)) {
            this.f31165w.m35886fo();
        } else {
            m31184vf();
        }
    }
}
