package com.byazt.p764xe;

import android.graphics.Color;
import android.graphics.Paint;
import com.amap.api.services.core.AMapException;
import com.byazt.p320dd.AbstractC7487t;
import com.byazt.p436ii.C8335fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p764xe.AbstractC10688vf;

/* JADX INFO: renamed from: com.byazt.xe.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, AMapException.CODE_AMAP_SERVICE_MISSING_REQUIRED_PARAMS, 15})
public class C10687t implements AbstractC10688vf.vf {

    /* JADX INFO: renamed from: a */
    public final AbstractC10688vf<Integer, Integer> f48966a;

    /* JADX INFO: renamed from: dt */
    public final AbstractC10688vf<Float, Float> f48967dt;

    /* JADX INFO: renamed from: i */
    public final AbstractC10688vf<Float, Float> f48968i;

    /* JADX INFO: renamed from: mj */
    public boolean f48969mj = true;

    /* JADX INFO: renamed from: t */
    public final AbstractC10688vf<Float, Float> f48970t;

    /* JADX INFO: renamed from: vf */
    public final AbstractC10688vf.vf f48971vf;

    /* JADX INFO: renamed from: w */
    public final AbstractC10688vf<Float, Float> f48972w;

    public C10687t(AbstractC10688vf.vf vfVar, AbstractC7487t abstractC7487t, C8335fo c8335fo) {
        this.f48971vf = vfVar;
        AbstractC10688vf<Integer, Integer> abstractC10688vfMo31024vf = c8335fo.m38243vf().mo31024vf();
        this.f48966a = abstractC10688vfMo31024vf;
        abstractC10688vfMo31024vf.m52482vf(this);
        abstractC7487t.m31974vf(abstractC10688vfMo31024vf);
        AbstractC10688vf<Float, Float> abstractC10688vfMo31024vf2 = c8335fo.m38239a().mo31024vf();
        this.f48970t = abstractC10688vfMo31024vf2;
        abstractC10688vfMo31024vf2.m52482vf(this);
        abstractC7487t.m31974vf(abstractC10688vfMo31024vf2);
        AbstractC10688vf<Float, Float> abstractC10688vfMo31024vf3 = c8335fo.m38242t().mo31024vf();
        this.f48967dt = abstractC10688vfMo31024vf3;
        abstractC10688vfMo31024vf3.m52482vf(this);
        abstractC7487t.m31974vf(abstractC10688vfMo31024vf3);
        AbstractC10688vf<Float, Float> abstractC10688vfMo31024vf4 = c8335fo.m38240dt().mo31024vf();
        this.f48968i = abstractC10688vfMo31024vf4;
        abstractC10688vfMo31024vf4.m52482vf(this);
        abstractC7487t.m31974vf(abstractC10688vfMo31024vf4);
        AbstractC10688vf<Float, Float> abstractC10688vfMo31024vf5 = c8335fo.m38241i().mo31024vf();
        this.f48972w = abstractC10688vfMo31024vf5;
        abstractC10688vfMo31024vf5.m52482vf(this);
        abstractC7487t.m31974vf(abstractC10688vfMo31024vf5);
    }

    @Override // com.byazt.p764xe.AbstractC10688vf.vf
    /* JADX INFO: renamed from: vf */
    public void mo31970vf() {
        this.f48969mj = true;
        this.f48971vf.mo31970vf();
    }

    /* JADX INFO: renamed from: vf */
    public void m52474vf(Paint paint) {
        if (this.f48969mj) {
            this.f48969mj = false;
            double dFloatValue = ((double) this.f48967dt.mo52449mj().floatValue()) * 0.017453292519943295d;
            float fFloatValue = this.f48968i.mo52449mj().floatValue();
            float fSin = ((float) Math.sin(dFloatValue)) * fFloatValue;
            float fCos = ((float) Math.cos(dFloatValue + 3.141592653589793d)) * fFloatValue;
            int iIntValue = this.f48966a.mo52449mj().intValue();
            paint.setShadowLayer(this.f48972w.mo52449mj().floatValue(), fSin, fCos, Color.argb(Math.round(this.f48970t.mo52449mj().floatValue()), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue)));
        }
    }
}
