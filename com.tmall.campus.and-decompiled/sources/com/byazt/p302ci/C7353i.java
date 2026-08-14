package com.byazt.p302ci;

import android.graphics.PointF;
import com.byazt.p297cd.C7333vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p764xe.AbstractC10688vf;
import com.byazt.p764xe.C10678fo;
import com.byazt.p764xe.C10691z;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.ci.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1097, 73})
public class C7353i implements InterfaceC7354ju<PointF, PointF> {

    /* JADX INFO: renamed from: vf */
    public final List<C7333vf<PointF>> f31038vf;

    public C7353i(List<C7333vf<PointF>> list) {
        this.f31038vf = list;
    }

    @Override // com.byazt.p302ci.InterfaceC7354ju
    /* JADX INFO: renamed from: t */
    public List<C7333vf<PointF>> mo31023t() {
        return this.f31038vf;
    }

    @Override // com.byazt.p302ci.InterfaceC7354ju
    /* JADX INFO: renamed from: a */
    public boolean mo31022a() {
        return this.f31038vf.size() == 1 && this.f31038vf.get(0).m30954i();
    }

    @Override // com.byazt.p302ci.InterfaceC7354ju
    /* JADX INFO: renamed from: vf */
    public AbstractC10688vf<PointF, PointF> mo31024vf() {
        if (this.f31038vf.get(0).m30954i()) {
            return new C10691z(this.f31038vf);
        }
        return new C10678fo(this.f31038vf);
    }
}
