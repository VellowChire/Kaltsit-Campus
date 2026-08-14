package com.byazt.p557nz;

import android.content.Context;
import android.view.ViewGroup;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.p271az.C7088k;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p787ye.C10900a;

/* JADX INFO: renamed from: com.byazt.nz.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_ATLAS_ENC_UNKNOWN_ERROR, 71})
public class C9263dt extends C10900a {

    /* JADX INFO: renamed from: fj */
    public boolean f41115fj;

    @Override // com.byazt.p787ye.C10900a, com.byazt.fal.AbstractC7748vf
    /* JADX INFO: renamed from: p */
    public int mo34024p() {
        return 4;
    }

    public C9263dt(Context context, ViewGroup viewGroup, C7088k c7088k) {
        super(context, viewGroup, c7088k, null);
        mo33214vf(false);
    }

    @Override // com.byazt.fal.AbstractC7748vf
    /* JADX INFO: renamed from: w */
    public void mo34046w(boolean z) {
        super.mo34046w(z);
    }

    /* JADX INFO: renamed from: e */
    public boolean m43713e() {
        return mo33183cz() != null && mo33183cz().isPaused();
    }

    /* JADX INFO: renamed from: pw */
    public boolean m43715pw() {
        return this.f41115fj;
    }

    /* JADX INFO: renamed from: mj */
    public void m43714mj(boolean z) {
        this.f41115fj = z;
    }

    @Override // com.byazt.p787ye.C10900a, com.byazt.fal.AbstractC7748vf, com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: y */
    public void mo34047y() {
        if (this.f41115fj) {
            return;
        }
        super.mo34047y();
    }

    @Override // com.byazt.fal.AbstractC7748vf, com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: fo */
    public void mo34011fo() {
        this.f41115fj = false;
        super.mo34011fo();
    }
}
