package com.byazt.p527mr;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import com.byazt.p266as.C7048vf;
import com.byazt.p302ci.C7348a;
import com.byazt.p302ci.C7349dt;
import com.byazt.p320dd.AbstractC7487t;
import com.byazt.p401gx.C8084fo;
import com.byazt.p401gx.C8085g;
import com.byazt.p433if.C8306i;
import com.byazt.p433if.C8318y;
import com.byazt.p448iu.C8443tn;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p764xe.AbstractC10688vf;
import com.byazt.p764xe.C10677dt;
import com.byazt.p764xe.C10687t;
import com.byazt.p764xe.C10689w;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.mr.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AVPTS_DIFF_LIST, 16})
public abstract class AbstractC8980vf implements AbstractC10688vf.vf, InterfaceC8970i, InterfaceC8983z {

    /* JADX INFO: renamed from: a */
    public final Paint f39907a;

    /* JADX INFO: renamed from: cz */
    public C10687t f39908cz;

    /* JADX INFO: renamed from: fo */
    public final float[] f39910fo;

    /* JADX INFO: renamed from: h */
    public final AbstractC10688vf<?, Float> f39912h;

    /* JADX INFO: renamed from: ju */
    public final List<AbstractC10688vf<?, Float>> f39914ju;

    /* JADX INFO: renamed from: l */
    public final AbstractC10688vf<?, Integer> f39915l;

    /* JADX INFO: renamed from: lg */
    public AbstractC10688vf<ColorFilter, ColorFilter> f39916lg;

    /* JADX INFO: renamed from: qa */
    public AbstractC10688vf<Float, Float> f39918qa;

    /* JADX INFO: renamed from: t */
    public float f39919t;

    /* JADX INFO: renamed from: vf */
    public final AbstractC7487t f39920vf;

    /* JADX INFO: renamed from: y */
    public final C8318y f39922y;

    /* JADX INFO: renamed from: z */
    public final AbstractC10688vf<?, Float> f39923z;

    /* JADX INFO: renamed from: dt */
    public final PathMeasure f39909dt = new PathMeasure();

    /* JADX INFO: renamed from: i */
    public final Path f39913i = new Path();

    /* JADX INFO: renamed from: w */
    public final Path f39921w = new Path();

    /* JADX INFO: renamed from: mj */
    public final RectF f39917mj = new RectF();

    /* JADX INFO: renamed from: g */
    public final List<vf> f39911g = new ArrayList();

    public AbstractC8980vf(C8318y c8318y, AbstractC7487t abstractC7487t, Paint.Cap cap, Paint.Join join, float f, C7349dt c7349dt, C7348a c7348a, List<C7348a> list, C7348a c7348a2) {
        C7048vf c7048vf = new C7048vf(1);
        this.f39907a = c7048vf;
        this.f39919t = 0.0f;
        this.f39922y = c8318y;
        this.f39920vf = abstractC7487t;
        c7048vf.setStyle(Paint.Style.STROKE);
        c7048vf.setStrokeCap(cap);
        c7048vf.setStrokeJoin(join);
        c7048vf.setStrokeMiter(f);
        this.f39915l = c7349dt.mo31024vf();
        this.f39923z = c7348a.mo31024vf();
        if (c7348a2 == null) {
            this.f39912h = null;
        } else {
            this.f39912h = c7348a2.mo31024vf();
        }
        this.f39914ju = new ArrayList(list.size());
        this.f39910fo = new float[list.size()];
        for (int i = 0; i < list.size(); i++) {
            this.f39914ju.add(list.get(i).mo31024vf());
        }
        abstractC7487t.m31974vf(this.f39915l);
        abstractC7487t.m31974vf(this.f39923z);
        for (int i2 = 0; i2 < this.f39914ju.size(); i2++) {
            abstractC7487t.m31974vf(this.f39914ju.get(i2));
        }
        AbstractC10688vf<?, Float> abstractC10688vf = this.f39912h;
        if (abstractC10688vf != null) {
            abstractC7487t.m31974vf(abstractC10688vf);
        }
        this.f39915l.m52482vf(this);
        this.f39923z.m52482vf(this);
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.f39914ju.get(i3).m52482vf(this);
        }
        AbstractC10688vf<?, Float> abstractC10688vf2 = this.f39912h;
        if (abstractC10688vf2 != null) {
            abstractC10688vf2.m52482vf(this);
        }
        if (abstractC7487t.mo31899l() != null) {
            AbstractC10688vf<Float, Float> abstractC10688vfMo31024vf = abstractC7487t.mo31899l().m38592vf().mo31024vf();
            this.f39918qa = abstractC10688vfMo31024vf;
            abstractC10688vfMo31024vf.m52482vf(this);
            abstractC7487t.m31974vf(this.f39918qa);
        }
        if (abstractC7487t.mo31898ju() != null) {
            this.f39908cz = new C10687t(this, abstractC7487t, abstractC7487t.mo31898ju());
        }
    }

    @Override // com.byazt.p764xe.AbstractC10688vf.vf
    /* JADX INFO: renamed from: vf */
    public void mo31970vf() {
        this.f39922y.invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
    @Override // com.byazt.p527mr.InterfaceC8978t
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo31976vf(List<InterfaceC8978t> list, List<InterfaceC8978t> list2) {
        C8976ot c8976ot = null;
        for (int size = list.size() - 1; size >= 0; size--) {
            InterfaceC8978t interfaceC8978t = list.get(size);
            if (interfaceC8978t instanceof C8976ot) {
                C8976ot c8976ot2 = (C8976ot) interfaceC8978t;
                if (c8976ot2.getType() == C8443tn.vf.INDIVIDUALLY) {
                    c8976ot = c8976ot2;
                }
            }
        }
        if (c8976ot != null) {
            c8976ot.m42015vf(this);
        }
        vf vfVar = null;
        for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
            InterfaceC8978t interfaceC8978t2 = list2.get(size2);
            if (interfaceC8978t2 instanceof C8976ot) {
                C8976ot c8976ot3 = (C8976ot) interfaceC8978t2;
                if (c8976ot3.getType() == C8443tn.vf.INDIVIDUALLY) {
                    if (vfVar != null) {
                        this.f39911g.add(vfVar);
                    }
                    vfVar = new vf(c8976ot3);
                    c8976ot3.m42015vf(this);
                } else if (interfaceC8978t2 instanceof InterfaceC8972ju) {
                    if (vfVar == null) {
                        vfVar = new vf(c8976ot);
                    }
                    vfVar.f39925vf.add((InterfaceC8972ju) interfaceC8978t2);
                }
            }
        }
        if (vfVar != null) {
            this.f39911g.add(vfVar);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void mo31972vf(Canvas canvas, Matrix matrix, int i) {
        C8306i.m37978vf("StrokeContent#draw");
        if (C8084fo.m36264a(matrix)) {
            C8306i.m37975a("StrokeContent#draw");
            return;
        }
        this.f39907a.setAlpha(C8085g.m36290vf((int) ((((i / 255.0f) * ((C10689w) this.f39915l).m52492g()) / 100.0f) * 255.0f), 0, 255));
        this.f39907a.setStrokeWidth(((C10677dt) this.f39923z).m52453g() * C8084fo.m36267vf(matrix));
        if (this.f39907a.getStrokeWidth() <= 0.0f) {
            C8306i.m37975a("StrokeContent#draw");
            return;
        }
        m42017vf(matrix);
        AbstractC10688vf<ColorFilter, ColorFilter> abstractC10688vf = this.f39916lg;
        if (abstractC10688vf != null) {
            this.f39907a.setColorFilter(abstractC10688vf.mo52449mj());
        }
        AbstractC10688vf<Float, Float> abstractC10688vf2 = this.f39918qa;
        if (abstractC10688vf2 != null) {
            float fFloatValue = abstractC10688vf2.mo52449mj().floatValue();
            if (fFloatValue == 0.0f) {
                this.f39907a.setMaskFilter(null);
            } else if (fFloatValue != this.f39919t) {
                this.f39907a.setMaskFilter(this.f39920vf.m31961a(fFloatValue));
            }
            this.f39919t = fFloatValue;
        }
        C10687t c10687t = this.f39908cz;
        if (c10687t != null) {
            c10687t.m52474vf(this.f39907a);
        }
        for (int i2 = 0; i2 < this.f39911g.size(); i2++) {
            vf vfVar = this.f39911g.get(i2);
            if (vfVar.f39924a != null) {
                m42016vf(canvas, vfVar, matrix);
            } else {
                C8306i.m37978vf("StrokeContent#buildPath");
                this.f39913i.reset();
                for (int size = vfVar.f39925vf.size() - 1; size >= 0; size--) {
                    this.f39913i.addPath(((InterfaceC8972ju) vfVar.f39925vf.get(size)).mo41997dt(), matrix);
                }
                C8306i.m37975a("StrokeContent#buildPath");
                C8306i.m37978vf("StrokeContent#drawPath");
                canvas.drawPath(this.f39913i, this.f39907a);
                C8306i.m37975a("StrokeContent#drawPath");
            }
        }
        C8306i.m37975a("StrokeContent#draw");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0110  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m42016vf(Canvas canvas, vf vfVar, Matrix matrix) {
        float f;
        float fMin;
        C8306i.m37978vf("StrokeContent#applyTrimPath");
        if (vfVar.f39924a == null) {
            C8306i.m37975a("StrokeContent#applyTrimPath");
            return;
        }
        this.f39913i.reset();
        for (int size = vfVar.f39925vf.size() - 1; size >= 0; size--) {
            this.f39913i.addPath(((InterfaceC8972ju) vfVar.f39925vf.get(size)).mo41997dt(), matrix);
        }
        float fFloatValue = vfVar.f39924a.m42011a().mo52449mj().floatValue() / 100.0f;
        float fFloatValue2 = vfVar.f39924a.m42014t().mo52449mj().floatValue() / 100.0f;
        float fFloatValue3 = vfVar.f39924a.m42012dt().mo52449mj().floatValue() / 360.0f;
        if (fFloatValue < 0.01f && fFloatValue2 > 0.99f) {
            canvas.drawPath(this.f39913i, this.f39907a);
            C8306i.m37975a("StrokeContent#applyTrimPath");
            return;
        }
        this.f39909dt.setPath(this.f39913i, false);
        float length = this.f39909dt.getLength();
        while (this.f39909dt.nextContour()) {
            length += this.f39909dt.getLength();
        }
        float f2 = fFloatValue3 * length;
        float f3 = (fFloatValue * length) + f2;
        float fMin2 = Math.min((fFloatValue2 * length) + f2, (f3 + length) - 1.0f);
        float f4 = 0.0f;
        for (int size2 = vfVar.f39925vf.size() - 1; size2 >= 0; size2--) {
            this.f39921w.set(((InterfaceC8972ju) vfVar.f39925vf.get(size2)).mo41997dt());
            this.f39921w.transform(matrix);
            this.f39909dt.setPath(this.f39921w, false);
            float length2 = this.f39909dt.getLength();
            if (fMin2 > length) {
                float f5 = fMin2 - length;
                if (f5 >= f4 + length2 || f4 >= f5) {
                    float f6 = f4 + length2;
                    if (f6 >= f3 && f4 <= fMin2) {
                        if (f6 > fMin2 || f3 >= f4) {
                            f = f3 < f4 ? 0.0f : (f3 - f4) / length2;
                            fMin = fMin2 > f6 ? 1.0f : (fMin2 - f4) / length2;
                        } else {
                            canvas.drawPath(this.f39921w, this.f39907a);
                        }
                    }
                } else {
                    f = f3 > length ? (f3 - length) / length2 : 0.0f;
                    fMin = Math.min(f5 / length2, 1.0f);
                }
                C8084fo.m36274vf(this.f39921w, f, fMin, 0.0f);
                canvas.drawPath(this.f39921w, this.f39907a);
            }
            f4 += length2;
        }
        C8306i.m37975a("StrokeContent#applyTrimPath");
    }

    @Override // com.byazt.p527mr.InterfaceC8970i
    /* JADX INFO: renamed from: vf */
    public void mo31896vf(RectF rectF, Matrix matrix, boolean z) {
        C8306i.m37978vf("StrokeContent#getBounds");
        this.f39913i.reset();
        for (int i = 0; i < this.f39911g.size(); i++) {
            vf vfVar = this.f39911g.get(i);
            for (int i2 = 0; i2 < vfVar.f39925vf.size(); i2++) {
                this.f39913i.addPath(((InterfaceC8972ju) vfVar.f39925vf.get(i2)).mo41997dt(), matrix);
            }
        }
        this.f39913i.computeBounds(this.f39917mj, false);
        float fM52453g = ((C10677dt) this.f39923z).m52453g();
        RectF rectF2 = this.f39917mj;
        float f = fM52453g / 2.0f;
        rectF2.set(rectF2.left - f, rectF2.top - f, rectF2.right + f, rectF2.bottom + f);
        rectF.set(this.f39917mj);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        C8306i.m37975a("StrokeContent#getBounds");
    }

    /* JADX INFO: renamed from: vf */
    private void m42017vf(Matrix matrix) {
        C8306i.m37978vf("StrokeContent#applyDashPattern");
        if (this.f39914ju.isEmpty()) {
            C8306i.m37975a("StrokeContent#applyDashPattern");
            return;
        }
        float fM36267vf = C8084fo.m36267vf(matrix);
        for (int i = 0; i < this.f39914ju.size(); i++) {
            this.f39910fo[i] = this.f39914ju.get(i).mo52449mj().floatValue();
            if (i % 2 == 0) {
                float[] fArr = this.f39910fo;
                if (fArr[i] < 1.0f) {
                    fArr[i] = 1.0f;
                }
            } else {
                float[] fArr2 = this.f39910fo;
                if (fArr2[i] < 0.1f) {
                    fArr2[i] = 0.1f;
                }
            }
            float[] fArr3 = this.f39910fo;
            fArr3[i] = fArr3[i] * fM36267vf;
        }
        AbstractC10688vf<?, Float> abstractC10688vf = this.f39912h;
        this.f39907a.setPathEffect(new DashPathEffect(this.f39910fo, abstractC10688vf == null ? 0.0f : fM36267vf * abstractC10688vf.mo52449mj().floatValue()));
        C8306i.m37975a("StrokeContent#applyDashPattern");
    }

    /* JADX INFO: renamed from: com.byazt.mr.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AVPTS_DIFF_LIST, 303})
    public static final class vf {

        /* JADX INFO: renamed from: a */
        public final C8976ot f39924a;

        /* JADX INFO: renamed from: vf */
        public final List<InterfaceC8972ju> f39925vf;

        private vf(C8976ot c8976ot) {
            this.f39925vf = new ArrayList();
            this.f39924a = c8976ot;
        }
    }
}
