package com.byazt.p527mr;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.LongSparseArray;
import com.byazt.p320dd.AbstractC7487t;
import com.byazt.p433if.C8318y;
import com.byazt.p448iu.C8431dt;
import com.byazt.p448iu.C8445w;
import com.byazt.p448iu.EnumC8440mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p764xe.AbstractC10688vf;
import com.byazt.p764xe.C10676cz;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.mr.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AVPTS_DIFF_LIST, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C8968g extends AbstractC8980vf {

    /* JADX INFO: renamed from: dt */
    public final String f39825dt;

    /* JADX INFO: renamed from: fo */
    public final int f39826fo;

    /* JADX INFO: renamed from: g */
    public final EnumC8440mj f39827g;

    /* JADX INFO: renamed from: h */
    public C10676cz f39828h;

    /* JADX INFO: renamed from: i */
    public final boolean f39829i;

    /* JADX INFO: renamed from: ju */
    public final AbstractC10688vf<PointF, PointF> f39830ju;

    /* JADX INFO: renamed from: l */
    public final AbstractC10688vf<PointF, PointF> f39831l;

    /* JADX INFO: renamed from: mj */
    public final LongSparseArray<RadialGradient> f39832mj;

    /* JADX INFO: renamed from: w */
    public final LongSparseArray<LinearGradient> f39833w;

    /* JADX INFO: renamed from: y */
    public final RectF f39834y;

    /* JADX INFO: renamed from: z */
    public final AbstractC10688vf<C8431dt, C8431dt> f39835z;

    public C8968g(C8318y c8318y, AbstractC7487t abstractC7487t, C8445w c8445w) {
        super(c8318y, abstractC7487t, c8445w.m38604y().m38570vf(), c8445w.m38596g().m38569vf(), c8445w.m38599l(), c8445w.m38594dt(), c8445w.m38600mj(), c8445w.m38595fo(), c8445w.m38605z());
        this.f39833w = new LongSparseArray<>();
        this.f39832mj = new LongSparseArray<>();
        this.f39834y = new RectF();
        this.f39825dt = c8445w.m38602vf();
        this.f39827g = c8445w.m38593a();
        this.f39829i = c8445w.m38598ju();
        this.f39826fo = (int) (c8318y.m38135td().m38058i() / 32.0f);
        AbstractC10688vf<C8431dt, C8431dt> abstractC10688vfMo31024vf = c8445w.m38601t().mo31024vf();
        this.f39835z = abstractC10688vfMo31024vf;
        abstractC10688vfMo31024vf.m52482vf(this);
        abstractC7487t.m31974vf(abstractC10688vfMo31024vf);
        AbstractC10688vf<PointF, PointF> abstractC10688vfMo31024vf2 = c8445w.m38597i().mo31024vf();
        this.f39831l = abstractC10688vfMo31024vf2;
        abstractC10688vfMo31024vf2.m52482vf(this);
        abstractC7487t.m31974vf(abstractC10688vfMo31024vf2);
        AbstractC10688vf<PointF, PointF> abstractC10688vfMo31024vf3 = c8445w.m38603w().mo31024vf();
        this.f39830ju = abstractC10688vfMo31024vf3;
        abstractC10688vfMo31024vf3.m52482vf(this);
        abstractC7487t.m31974vf(abstractC10688vfMo31024vf3);
    }

    @Override // com.byazt.p527mr.AbstractC8980vf, com.byazt.p527mr.InterfaceC8970i
    /* JADX INFO: renamed from: vf */
    public void mo31972vf(Canvas canvas, Matrix matrix, int i) {
        Shader shaderM42002t;
        if (this.f39829i) {
            return;
        }
        mo31896vf(this.f39834y, matrix, false);
        if (this.f39827g == EnumC8440mj.LINEAR) {
            shaderM42002t = m42000a();
        } else {
            shaderM42002t = m42002t();
        }
        shaderM42002t.setLocalMatrix(matrix);
        this.f39907a.setShader(shaderM42002t);
        super.mo31972vf(canvas, matrix, i);
    }

    /* JADX INFO: renamed from: a */
    private LinearGradient m42000a() {
        long jM42001dt = m42001dt();
        LinearGradient linearGradient = this.f39833w.get(jM42001dt);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointFMo52449mj = this.f39831l.mo52449mj();
        PointF pointFMo52449mj2 = this.f39830ju.mo52449mj();
        C8431dt c8431dtMo52449mj = this.f39835z.mo52449mj();
        LinearGradient linearGradient2 = new LinearGradient(pointFMo52449mj.x, pointFMo52449mj.y, pointFMo52449mj2.x, pointFMo52449mj2.y, m42003vf(c8431dtMo52449mj.m38525a()), c8431dtMo52449mj.m38529vf(), Shader.TileMode.CLAMP);
        this.f39833w.put(jM42001dt, linearGradient2);
        return linearGradient2;
    }

    /* JADX INFO: renamed from: t */
    private RadialGradient m42002t() {
        long jM42001dt = m42001dt();
        RadialGradient radialGradient = this.f39832mj.get(jM42001dt);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointFMo52449mj = this.f39831l.mo52449mj();
        PointF pointFMo52449mj2 = this.f39830ju.mo52449mj();
        C8431dt c8431dtMo52449mj = this.f39835z.mo52449mj();
        int[] iArrM42003vf = m42003vf(c8431dtMo52449mj.m38525a());
        float[] fArrM38529vf = c8431dtMo52449mj.m38529vf();
        RadialGradient radialGradient2 = new RadialGradient(pointFMo52449mj.x, pointFMo52449mj.y, (float) Math.hypot(pointFMo52449mj2.x - r7, pointFMo52449mj2.y - r8), iArrM42003vf, fArrM38529vf, Shader.TileMode.CLAMP);
        this.f39832mj.put(jM42001dt, radialGradient2);
        return radialGradient2;
    }

    /* JADX INFO: renamed from: dt */
    private int m42001dt() {
        int iRound = Math.round(this.f39831l.m52483y() * this.f39826fo);
        int iRound2 = Math.round(this.f39830ju.m52483y() * this.f39826fo);
        int iRound3 = Math.round(this.f39835z.m52483y() * this.f39826fo);
        int i = iRound != 0 ? iRound * 527 : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }

    /* JADX INFO: renamed from: vf */
    private int[] m42003vf(int[] iArr) {
        C10676cz c10676cz = this.f39828h;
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
