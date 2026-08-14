package com.byazt.p764xe;

import android.graphics.PointF;
import com.amap.api.services.core.AMapException;
import com.byazt.p297cd.C7332t;
import com.byazt.p297cd.C7333vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Collections;

/* JADX INFO: renamed from: com.byazt.xe.h */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, AMapException.CODE_AMAP_SERVICE_MISSING_REQUIRED_PARAMS, 417})
public class C10680h extends AbstractC10688vf<PointF, PointF> {

    /* JADX INFO: renamed from: dt */
    public C7332t<Float> f48941dt;

    /* JADX INFO: renamed from: g */
    public final AbstractC10688vf<Float, Float> f48942g;

    /* JADX INFO: renamed from: i */
    public C7332t<Float> f48943i;

    /* JADX INFO: renamed from: mj */
    public final PointF f48944mj;

    /* JADX INFO: renamed from: w */
    public final PointF f48945w;

    /* JADX INFO: renamed from: y */
    public final AbstractC10688vf<Float, Float> f48946y;

    public C10680h(AbstractC10688vf<Float, Float> abstractC10688vf, AbstractC10688vf<Float, Float> abstractC10688vf2) {
        super(Collections.emptyList());
        this.f48945w = new PointF();
        this.f48944mj = new PointF();
        this.f48946y = abstractC10688vf;
        this.f48942g = abstractC10688vf2;
        mo52450vf(m52483y());
    }

    @Override // com.byazt.p764xe.AbstractC10688vf
    /* JADX INFO: renamed from: vf */
    public void mo52450vf(float f) {
        this.f48946y.mo52450vf(f);
        this.f48942g.mo52450vf(f);
        this.f48945w.set(this.f48946y.mo52449mj().floatValue(), this.f48942g.mo52449mj().floatValue());
        for (int i = 0; i < this.f48978vf.size(); i++) {
            this.f48978vf.get(i).mo31970vf();
        }
    }

    @Override // com.byazt.p764xe.AbstractC10688vf
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public PointF mo52449mj() {
        return mo52447vf(null, 0.0f);
    }

    @Override // com.byazt.p764xe.AbstractC10688vf
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public PointF mo52447vf(C7333vf<PointF> c7333vf, float f) {
        Float fM30950vf;
        C7333vf<Float> c7333vfM52479t;
        C7333vf<Float> c7333vfM52479t2;
        Float fM30950vf2 = null;
        if (this.f48941dt == null || (c7333vfM52479t2 = this.f48946y.m52479t()) == null) {
            fM30950vf = null;
        } else {
            float fM52478i = this.f48946y.m52478i();
            Float f2 = c7333vfM52479t2.f30999mj;
            C7332t<Float> c7332t = this.f48941dt;
            float f3 = c7333vfM52479t2.f31003w;
            fM30950vf = c7332t.m30950vf(f3, f2 == null ? f3 : f2.floatValue(), c7333vfM52479t2.f31002vf, c7333vfM52479t2.f30990a, f, f, fM52478i);
        }
        if (this.f48943i != null && (c7333vfM52479t = this.f48942g.m52479t()) != null) {
            float fM52478i2 = this.f48942g.m52478i();
            Float f4 = c7333vfM52479t.f30999mj;
            C7332t<Float> c7332t2 = this.f48943i;
            float f5 = c7333vfM52479t.f31003w;
            fM30950vf2 = c7332t2.m30950vf(f5, f4 == null ? f5 : f4.floatValue(), c7333vfM52479t.f31002vf, c7333vfM52479t.f30990a, f, f, fM52478i2);
        }
        if (fM30950vf == null) {
            this.f48944mj.set(this.f48945w.x, 0.0f);
        } else {
            this.f48944mj.set(fM30950vf.floatValue(), 0.0f);
        }
        if (fM30950vf2 == null) {
            PointF pointF = this.f48944mj;
            pointF.set(pointF.x, this.f48945w.y);
        } else {
            PointF pointF2 = this.f48944mj;
            pointF2.set(pointF2.x, fM30950vf2.floatValue());
        }
        return this.f48944mj;
    }
}
