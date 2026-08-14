package com.byazt.p389gj;

import android.text.TextUtils;
import com.byazt.p378fv.AbstractC7891dt;
import com.byazt.p378fv.AbstractC7894h;
import com.byazt.p378fv.C7898l;
import com.byazt.p378fv.InterfaceC7889a;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.gj.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 57, 15})
public final class C7981t extends C7898l {

    /* JADX INFO: renamed from: l */
    public C7978dt f34488l;

    public C7981t(C7898l.vf vfVar) {
        super(vfVar);
        this.f34488l = new C7978dt();
    }

    @Override // com.byazt.p378fv.C7898l
    /* JADX INFO: renamed from: vf */
    public AbstractC7891dt mo34935vf() {
        return this.f34488l;
    }

    @Override // com.byazt.p378fv.C7898l
    /* JADX INFO: renamed from: vf */
    public InterfaceC7889a mo34934vf(AbstractC7894h abstractC7894h) {
        abstractC7894h.m34917vf(this);
        if (abstractC7894h.mo34911a() == null || abstractC7894h.mo34911a().m34968vf() == null || TextUtils.isEmpty(abstractC7894h.mo34911a().m34968vf().toString())) {
            return null;
        }
        return new C7982vf(abstractC7894h, this.f34488l);
    }
}
