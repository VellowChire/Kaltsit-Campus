package com.byazt.p363fd;

import android.app.Activity;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7117vc;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.tpb.AbstractC10133a;
import com.byazt.tpb.AbstractC10135fo;

/* JADX INFO: renamed from: com.byazt.fd.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1723, 16})
public abstract class AbstractC7758vf extends AbstractC10133a {

    /* JADX INFO: renamed from: vf */
    public String f33145vf;

    /* JADX INFO: renamed from: vf */
    public void m34079vf(String str) {
        this.f33145vf = str;
    }

    public AbstractC7758vf(Activity activity, C7088k c7088k) {
        super(activity, c7088k);
    }

    public AbstractC7758vf(Activity activity, C7088k c7088k, C7117vc c7117vc) {
        super(activity, c7088k, c7117vc);
    }

    @Override // com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: vf */
    public AbstractC10133a.vf mo34072vf(AbstractC10135fo abstractC10135fo) {
        C7756dt c7756dt = new C7756dt(this.f45824y, this.f45822mj);
        c7756dt.m49468dt(this.f45825z);
        c7756dt.m49470t(this.f45820l);
        c7756dt.mo34076a(this.f45821lg);
        c7756dt.m34079vf(this.f33145vf);
        return c7756dt.mo34072vf(abstractC10135fo);
    }
}
