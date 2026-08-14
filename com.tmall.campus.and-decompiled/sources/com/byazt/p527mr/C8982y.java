package com.byazt.p527mr;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.LongSparseArray;
import com.byazt.p266as.C7048vf;
import com.byazt.p320dd.AbstractC7487t;
import com.byazt.p401gx.C8085g;
import com.byazt.p433if.C8306i;
import com.byazt.p433if.C8317w;
import com.byazt.p433if.C8318y;
import com.byazt.p448iu.C8431dt;
import com.byazt.p448iu.C8435i;
import com.byazt.p448iu.EnumC8440mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p764xe.AbstractC10688vf;
import com.byazt.p764xe.C10676cz;
import com.byazt.p764xe.C10687t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.mr.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AVPTS_DIFF_LIST, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C8982y implements AbstractC10688vf.vf, InterfaceC8970i, InterfaceC8983z {

    /* JADX INFO: renamed from: a */
    public final String f39934a;

    /* JADX INFO: renamed from: c */
    public AbstractC10688vf<Float, Float> f39935c;

    /* JADX INFO: renamed from: cz */
    public C10676cz f39936cz;

    /* JADX INFO: renamed from: dt */
    public final AbstractC7487t f39937dt;

    /* JADX INFO: renamed from: fo */
    public final List<InterfaceC8972ju> f39938fo;

    /* JADX INFO: renamed from: g */
    public final RectF f39939g;

    /* JADX INFO: renamed from: h */
    public final AbstractC10688vf<PointF, PointF> f39940h;

    /* JADX INFO: renamed from: jq */
    public final C8318y f39942jq;

    /* JADX INFO: renamed from: ju */
    public final AbstractC10688vf<Integer, Integer> f39943ju;

    /* JADX INFO: renamed from: l */
    public final AbstractC10688vf<C8431dt, C8431dt> f39944l;

    /* JADX INFO: renamed from: lg */
    public final AbstractC10688vf<PointF, PointF> f39945lg;

    /* JADX INFO: renamed from: mj */
    public final Path f39946mj;

    /* JADX INFO: renamed from: ot */
    public C10687t f39947ot;

    /* JADX INFO: renamed from: qa */
    public AbstractC10688vf<ColorFilter, ColorFilter> f39948qa;

    /* JADX INFO: renamed from: t */
    public final boolean f39949t;

    /* JADX INFO: renamed from: tn */
    public final int f39950tn;

    /* JADX INFO: renamed from: vf */
    public float f39951vf;

    /* JADX INFO: renamed from: y */
    public final Paint f39953y;

    /* JADX INFO: renamed from: z */
    public final EnumC8440mj f39954z;

    /* JADX INFO: renamed from: i */
    public final LongSparseArray<LinearGradient> f39941i = new LongSparseArray<>();

    /* JADX INFO: renamed from: w */
    public final LongSparseArray<RadialGradient> f39952w = new LongSparseArray<>();

    public C8982y(C8318y c8318y, C8317w c8317w, AbstractC7487t abstractC7487t, C8435i c8435i) {
        Path path = new Path();
        this.f39946mj = path;
        this.f39953y = new C7048vf(1);
        this.f39939g = new RectF();
        this.f39938fo = new ArrayList();
        this.f39951vf = 0.0f;
        this.f39937dt = abstractC7487t;
        this.f39934a = c8435i.m38556vf();
        this.f39949t = c8435i.m38558y();
        this.f39942jq = c8318y;
        this.f39954z = c8435i.m38551a();
        path.setFillType(c8435i.m38555t());
        this.f39950tn = (int) (c8317w.m38058i() / 32.0f);
        AbstractC10688vf<C8431dt, C8431dt> abstractC10688vfMo31024vf = c8435i.m38552dt().mo31024vf();
        this.f39944l = abstractC10688vfMo31024vf;
        abstractC10688vfMo31024vf.m52482vf(this);
        abstractC7487t.m31974vf(abstractC10688vfMo31024vf);
        AbstractC10688vf<Integer, Integer> abstractC10688vfMo31024vf2 = c8435i.m38553i().mo31024vf();
        this.f39943ju = abstractC10688vfMo31024vf2;
        abstractC10688vfMo31024vf2.m52482vf(this);
        abstractC7487t.m31974vf(abstractC10688vfMo31024vf2);
        AbstractC10688vf<PointF, PointF> abstractC10688vfMo31024vf3 = c8435i.m38557w().mo31024vf();
        this.f39940h = abstractC10688vfMo31024vf3;
        abstractC10688vfMo31024vf3.m52482vf(this);
        abstractC7487t.m31974vf(abstractC10688vfMo31024vf3);
        AbstractC10688vf<PointF, PointF> abstractC10688vfMo31024vf4 = c8435i.m38554mj().mo31024vf();
        this.f39945lg = abstractC10688vfMo31024vf4;
        abstractC10688vfMo31024vf4.m52482vf(this);
        abstractC7487t.m31974vf(abstractC10688vfMo31024vf4);
        if (abstractC7487t.mo31899l() != null) {
            AbstractC10688vf<Float, Float> abstractC10688vfMo31024vf5 = abstractC7487t.mo31899l().m38592vf().mo31024vf();
            this.f39935c = abstractC10688vfMo31024vf5;
            abstractC10688vfMo31024vf5.m52482vf(this);
            abstractC7487t.m31974vf(this.f39935c);
        }
        if (abstractC7487t.mo31898ju() != null) {
            this.f39947ot = new C10687t(this, abstractC7487t, abstractC7487t.mo31898ju());
        }
    }

    @Override // com.byazt.p764xe.AbstractC10688vf.vf
    /* JADX INFO: renamed from: vf */
    public void mo31970vf() {
        this.f39942jq.invalidateSelf();
    }

    @Override // com.byazt.p527mr.InterfaceC8978t
    /* JADX INFO: renamed from: vf */
    public void mo31976vf(List<InterfaceC8978t> list, List<InterfaceC8978t> list2) {
        for (int i = 0; i < list2.size(); i++) {
            InterfaceC8978t interfaceC8978t = list2.get(i);
            if (interfaceC8978t instanceof InterfaceC8972ju) {
                this.f39938fo.add((InterfaceC8972ju) interfaceC8978t);
            }
        }
    }

    @Override // com.byazt.p527mr.InterfaceC8970i
    /* JADX INFO: renamed from: vf */
    public void mo31972vf(Canvas canvas, Matrix matrix, int i) {
        Shader shaderM42023t;
        if (this.f39949t) {
            return;
        }
        C8306i.m37978vf("GradientFillContent#draw");
        this.f39946mj.reset();
        for (int i2 = 0; i2 < this.f39938fo.size(); i2++) {
            this.f39946mj.addPath(this.f39938fo.get(i2).mo41997dt(), matrix);
        }
        this.f39946mj.computeBounds(this.f39939g, false);
        if (this.f39954z == EnumC8440mj.LINEAR) {
            shaderM42023t = m42021a();
        } else {
            shaderM42023t = m42023t();
        }
        shaderM42023t.setLocalMatrix(matrix);
        this.f39953y.setShader(shaderM42023t);
        AbstractC10688vf<ColorFilter, ColorFilter> abstractC10688vf = this.f39948qa;
        if (abstractC10688vf != null) {
            this.f39953y.setColorFilter(abstractC10688vf.mo52449mj());
        }
        AbstractC10688vf<Float, Float> abstractC10688vf2 = this.f39935c;
        if (abstractC10688vf2 != null) {
            float fFloatValue = abstractC10688vf2.mo52449mj().floatValue();
            if (fFloatValue == 0.0f) {
                this.f39953y.setMaskFilter(null);
            } else if (fFloatValue != this.f39951vf) {
                this.f39953y.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.f39951vf = fFloatValue;
        }
        C10687t c10687t = this.f39947ot;
        if (c10687t != null) {
            c10687t.m52474vf(this.f39953y);
        }
        this.f39953y.setAlpha(C8085g.m36290vf((int) ((((i / 255.0f) * this.f39943ju.mo52449mj().intValue()) / 100.0f) * 255.0f), 0, 255));
        canvas.drawPath(this.f39946mj, this.f39953y);
        C8306i.m37975a("GradientFillContent#draw");
    }

    @Override // com.byazt.p527mr.InterfaceC8970i
    /* JADX INFO: renamed from: vf */
    public void mo31896vf(RectF rectF, Matrix matrix, boolean z) {
        this.f39946mj.reset();
        for (int i = 0; i < this.f39938fo.size(); i++) {
            this.f39946mj.addPath(this.f39938fo.get(i).mo41997dt(), matrix);
        }
        this.f39946mj.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    /* JADX INFO: renamed from: a */
    private LinearGradient m42021a() {
        long jM42022dt = m42022dt();
        LinearGradient linearGradient = this.f39941i.get(jM42022dt);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointFMo52449mj = this.f39940h.mo52449mj();
        PointF pointFMo52449mj2 = this.f39945lg.mo52449mj();
        C8431dt c8431dtMo52449mj = this.f39944l.mo52449mj();
        LinearGradient linearGradient2 = new LinearGradient(pointFMo52449mj.x, pointFMo52449mj.y, pointFMo52449mj2.x, pointFMo52449mj2.y, m42024vf(c8431dtMo52449mj.m38525a()), c8431dtMo52449mj.m38529vf(), Shader.TileMode.CLAMP);
        this.f39941i.put(jM42022dt, linearGradient2);
        return linearGradient2;
    }

    /* JADX INFO: renamed from: t */
    private RadialGradient m42023t() {
        long jM42022dt = m42022dt();
        RadialGradient radialGradient = this.f39952w.get(jM42022dt);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointFMo52449mj = this.f39940h.mo52449mj();
        PointF pointFMo52449mj2 = this.f39945lg.mo52449mj();
        C8431dt c8431dtMo52449mj = this.f39944l.mo52449mj();
        int[] iArrM42024vf = m42024vf(c8431dtMo52449mj.m38525a());
        float[] fArrM38529vf = c8431dtMo52449mj.m38529vf();
        float f = pointFMo52449mj.x;
        float f2 = pointFMo52449mj.y;
        float fHypot = (float) Math.hypot(pointFMo52449mj2.x - f, pointFMo52449mj2.y - f2);
        if (fHypot <= 0.0f) {
            fHypot = 0.001f;
        }
        RadialGradient radialGradient2 = new RadialGradient(f, f2, fHypot, iArrM42024vf, fArrM38529vf, Shader.TileMode.CLAMP);
        this.f39952w.put(jM42022dt, radialGradient2);
        return radialGradient2;
    }

    /* JADX INFO: renamed from: dt */
    private int m42022dt() {
        int iRound = Math.round(this.f39940h.m52483y() * this.f39950tn);
        int iRound2 = Math.round(this.f39945lg.m52483y() * this.f39950tn);
        int iRound3 = Math.round(this.f39944l.m52483y() * this.f39950tn);
        int i = iRound != 0 ? iRound * 527 : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }

    /* JADX INFO: renamed from: vf */
    private int[] m42024vf(int[] iArr) {
        C10676cz c10676cz = this.f39936cz;
        if (c10676cz != null) {
            Integer[] numArr = (Integer[]) c10676cz.mo52449mj();
            int i = 0;
            if (iArr.length == numArr.length) {
                while (i < iArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i < numArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            }
        }
        return iArr;
    }
}
