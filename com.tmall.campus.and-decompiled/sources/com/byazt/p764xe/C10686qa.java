package com.byazt.p764xe;

import android.graphics.Matrix;
import android.graphics.PointF;
import com.amap.api.services.core.AMapException;
import com.byazt.p297cd.C7331dt;
import com.byazt.p302ci.C7355l;
import com.byazt.p320dd.AbstractC7487t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p764xe.AbstractC10688vf;

/* JADX INFO: renamed from: com.byazt.xe.qa */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, AMapException.CODE_AMAP_SERVICE_MISSING_REQUIRED_PARAMS, 50})
public class C10686qa {

    /* JADX INFO: renamed from: a */
    public final Matrix f48952a;

    /* JADX INFO: renamed from: dt */
    public final Matrix f48953dt;

    /* JADX INFO: renamed from: fo */
    public AbstractC10688vf<Integer, Integer> f48954fo;

    /* JADX INFO: renamed from: g */
    public AbstractC10688vf<Float, Float> f48955g;

    /* JADX INFO: renamed from: h */
    public AbstractC10688vf<?, Float> f48956h;

    /* JADX INFO: renamed from: i */
    public final float[] f48957i;

    /* JADX INFO: renamed from: ju */
    public AbstractC10688vf<?, Float> f48958ju;

    /* JADX INFO: renamed from: l */
    public C10677dt f48959l;

    /* JADX INFO: renamed from: mj */
    public AbstractC10688vf<?, PointF> f48960mj;

    /* JADX INFO: renamed from: t */
    public final Matrix f48961t;

    /* JADX INFO: renamed from: vf */
    public final Matrix f48962vf = new Matrix();

    /* JADX INFO: renamed from: w */
    public AbstractC10688vf<PointF, PointF> f48963w;

    /* JADX INFO: renamed from: y */
    public AbstractC10688vf<C7331dt, C7331dt> f48964y;

    /* JADX INFO: renamed from: z */
    public C10677dt f48965z;

    public C10686qa(C7355l c7355l) {
        this.f48963w = c7355l.m31033vf() == null ? null : c7355l.m31033vf().mo31024vf();
        this.f48960mj = c7355l.m31026a() == null ? null : c7355l.m31026a().mo31024vf();
        this.f48964y = c7355l.m31032t() == null ? null : c7355l.m31032t().mo31024vf();
        this.f48955g = c7355l.m31027dt() == null ? null : c7355l.m31027dt().mo31024vf();
        C10677dt c10677dt = c7355l.m31036y() == null ? null : (C10677dt) c7355l.m31036y().mo31024vf();
        this.f48965z = c10677dt;
        if (c10677dt != null) {
            this.f48952a = new Matrix();
            this.f48961t = new Matrix();
            this.f48953dt = new Matrix();
            this.f48957i = new float[9];
        } else {
            this.f48952a = null;
            this.f48961t = null;
            this.f48953dt = null;
            this.f48957i = null;
        }
        this.f48959l = c7355l.m31029g() == null ? null : (C10677dt) c7355l.m31029g().mo31024vf();
        if (c7355l.m31030i() != null) {
            this.f48954fo = c7355l.m31030i().mo31024vf();
        }
        if (c7355l.m31035w() != null) {
            this.f48958ju = c7355l.m31035w().mo31024vf();
        } else {
            this.f48958ju = null;
        }
        if (c7355l.m31031mj() != null) {
            this.f48956h = c7355l.m31031mj().mo31024vf();
        } else {
            this.f48956h = null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m52472vf(AbstractC7487t abstractC7487t) {
        abstractC7487t.m31974vf(this.f48954fo);
        abstractC7487t.m31974vf(this.f48958ju);
        abstractC7487t.m31974vf(this.f48956h);
        abstractC7487t.m31974vf(this.f48963w);
        abstractC7487t.m31974vf(this.f48960mj);
        abstractC7487t.m31974vf(this.f48964y);
        abstractC7487t.m31974vf(this.f48955g);
        abstractC7487t.m31974vf(this.f48965z);
        abstractC7487t.m31974vf(this.f48959l);
    }

    /* JADX INFO: renamed from: vf */
    public void m52473vf(AbstractC10688vf.vf vfVar) {
        AbstractC10688vf<Integer, Integer> abstractC10688vf = this.f48954fo;
        if (abstractC10688vf != null) {
            abstractC10688vf.m52482vf(vfVar);
        }
        AbstractC10688vf<?, Float> abstractC10688vf2 = this.f48958ju;
        if (abstractC10688vf2 != null) {
            abstractC10688vf2.m52482vf(vfVar);
        }
        AbstractC10688vf<?, Float> abstractC10688vf3 = this.f48956h;
        if (abstractC10688vf3 != null) {
            abstractC10688vf3.m52482vf(vfVar);
        }
        AbstractC10688vf<PointF, PointF> abstractC10688vf4 = this.f48963w;
        if (abstractC10688vf4 != null) {
            abstractC10688vf4.m52482vf(vfVar);
        }
        AbstractC10688vf<?, PointF> abstractC10688vf5 = this.f48960mj;
        if (abstractC10688vf5 != null) {
            abstractC10688vf5.m52482vf(vfVar);
        }
        AbstractC10688vf<C7331dt, C7331dt> abstractC10688vf6 = this.f48964y;
        if (abstractC10688vf6 != null) {
            abstractC10688vf6.m52482vf(vfVar);
        }
        AbstractC10688vf<Float, Float> abstractC10688vf7 = this.f48955g;
        if (abstractC10688vf7 != null) {
            abstractC10688vf7.m52482vf(vfVar);
        }
        C10677dt c10677dt = this.f48965z;
        if (c10677dt != null) {
            c10677dt.m52482vf(vfVar);
        }
        C10677dt c10677dt2 = this.f48959l;
        if (c10677dt2 != null) {
            c10677dt2.m52482vf(vfVar);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m52471vf(float f) {
        AbstractC10688vf<Integer, Integer> abstractC10688vf = this.f48954fo;
        if (abstractC10688vf != null) {
            abstractC10688vf.mo52450vf(f);
        }
        AbstractC10688vf<?, Float> abstractC10688vf2 = this.f48958ju;
        if (abstractC10688vf2 != null) {
            abstractC10688vf2.mo52450vf(f);
        }
        AbstractC10688vf<?, Float> abstractC10688vf3 = this.f48956h;
        if (abstractC10688vf3 != null) {
            abstractC10688vf3.mo52450vf(f);
        }
        AbstractC10688vf<PointF, PointF> abstractC10688vf4 = this.f48963w;
        if (abstractC10688vf4 != null) {
            abstractC10688vf4.mo52450vf(f);
        }
        AbstractC10688vf<?, PointF> abstractC10688vf5 = this.f48960mj;
        if (abstractC10688vf5 != null) {
            abstractC10688vf5.mo52450vf(f);
        }
        AbstractC10688vf<C7331dt, C7331dt> abstractC10688vf6 = this.f48964y;
        if (abstractC10688vf6 != null) {
            abstractC10688vf6.mo52450vf(f);
        }
        AbstractC10688vf<Float, Float> abstractC10688vf7 = this.f48955g;
        if (abstractC10688vf7 != null) {
            abstractC10688vf7.mo52450vf(f);
        }
        C10677dt c10677dt = this.f48965z;
        if (c10677dt != null) {
            c10677dt.mo52450vf(f);
        }
        C10677dt c10677dt2 = this.f48959l;
        if (c10677dt2 != null) {
            c10677dt2.mo52450vf(f);
        }
    }

    /* JADX INFO: renamed from: vf */
    public AbstractC10688vf<?, Integer> m52470vf() {
        return this.f48954fo;
    }

    /* JADX INFO: renamed from: a */
    public AbstractC10688vf<?, Float> m52467a() {
        return this.f48958ju;
    }

    /* JADX INFO: renamed from: t */
    public AbstractC10688vf<?, Float> m52469t() {
        return this.f48956h;
    }

    /* JADX INFO: renamed from: dt */
    public Matrix m52468dt() {
        PointF pointFMo52449mj;
        float fM52453g;
        PointF pointFMo52449mj2;
        this.f48962vf.reset();
        AbstractC10688vf<?, PointF> abstractC10688vf = this.f48960mj;
        if (abstractC10688vf != null && (pointFMo52449mj2 = abstractC10688vf.mo52449mj()) != null) {
            float f = pointFMo52449mj2.x;
            if (f != 0.0f || pointFMo52449mj2.y != 0.0f) {
                this.f48962vf.preTranslate(f, pointFMo52449mj2.y);
            }
        }
        AbstractC10688vf<Float, Float> abstractC10688vf2 = this.f48955g;
        if (abstractC10688vf2 != null) {
            if (abstractC10688vf2 instanceof C10676cz) {
                fM52453g = abstractC10688vf2.mo52449mj().floatValue();
            } else {
                fM52453g = ((C10677dt) abstractC10688vf2).m52453g();
            }
            if (fM52453g != 0.0f) {
                this.f48962vf.preRotate(fM52453g);
            }
        }
        if (this.f48965z != null) {
            float fCos = this.f48959l == null ? 0.0f : (float) Math.cos(Math.toRadians((-r3.m52453g()) + 90.0f));
            float fSin = this.f48959l == null ? 1.0f : (float) Math.sin(Math.toRadians((-r5.m52453g()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(r0.m52453g()));
            m52465i();
            float[] fArr = this.f48957i;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f2 = -fSin;
            fArr[3] = f2;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            this.f48952a.setValues(fArr);
            m52465i();
            float[] fArr2 = this.f48957i;
            fArr2[0] = 1.0f;
            fArr2[3] = fTan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.f48961t.setValues(fArr2);
            m52465i();
            float[] fArr3 = this.f48957i;
            fArr3[0] = fCos;
            fArr3[1] = f2;
            fArr3[3] = fSin;
            fArr3[4] = fCos;
            fArr3[8] = 1.0f;
            this.f48953dt.setValues(fArr3);
            this.f48961t.preConcat(this.f48952a);
            this.f48953dt.preConcat(this.f48961t);
            this.f48962vf.preConcat(this.f48953dt);
        }
        AbstractC10688vf<C7331dt, C7331dt> abstractC10688vf3 = this.f48964y;
        if (abstractC10688vf3 != null) {
            C7331dt c7331dtMo52449mj = abstractC10688vf3.mo52449mj();
            if (c7331dtMo52449mj.m30948vf() != 1.0f || c7331dtMo52449mj.m30946a() != 1.0f) {
                this.f48962vf.preScale(c7331dtMo52449mj.m30948vf(), c7331dtMo52449mj.m30946a());
            }
        }
        AbstractC10688vf<PointF, PointF> abstractC10688vf4 = this.f48963w;
        if (abstractC10688vf4 != null && (((pointFMo52449mj = abstractC10688vf4.mo52449mj()) != null && pointFMo52449mj.x != 0.0f) || pointFMo52449mj.y != 0.0f)) {
            this.f48962vf.preTranslate(-pointFMo52449mj.x, -pointFMo52449mj.y);
        }
        return this.f48962vf;
    }

    /* JADX INFO: renamed from: i */
    private void m52465i() {
        for (int i = 0; i < 9; i++) {
            this.f48957i[i] = 0.0f;
        }
    }

    /* JADX INFO: renamed from: a */
    public Matrix m52466a(float f) {
        AbstractC10688vf<?, PointF> abstractC10688vf = this.f48960mj;
        PointF pointFMo52449mj = abstractC10688vf == null ? null : abstractC10688vf.mo52449mj();
        AbstractC10688vf<C7331dt, C7331dt> abstractC10688vf2 = this.f48964y;
        C7331dt c7331dtMo52449mj = abstractC10688vf2 == null ? null : abstractC10688vf2.mo52449mj();
        this.f48962vf.reset();
        if (pointFMo52449mj != null) {
            this.f48962vf.preTranslate(pointFMo52449mj.x * f, pointFMo52449mj.y * f);
        }
        if (c7331dtMo52449mj != null) {
            double d = f;
            this.f48962vf.preScale((float) Math.pow(c7331dtMo52449mj.m30948vf(), d), (float) Math.pow(c7331dtMo52449mj.m30946a(), d));
        }
        AbstractC10688vf<Float, Float> abstractC10688vf3 = this.f48955g;
        if (abstractC10688vf3 != null) {
            float fFloatValue = abstractC10688vf3.mo52449mj().floatValue();
            AbstractC10688vf<PointF, PointF> abstractC10688vf4 = this.f48963w;
            PointF pointFMo52449mj2 = abstractC10688vf4 != null ? abstractC10688vf4.mo52449mj() : null;
            this.f48962vf.preRotate(fFloatValue * f, pointFMo52449mj2 == null ? 0.0f : pointFMo52449mj2.x, pointFMo52449mj2 != null ? pointFMo52449mj2.y : 0.0f);
        }
        return this.f48962vf;
    }
}
