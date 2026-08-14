package com.byazt.p527mr;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.byazt.p266as.C7048vf;
import com.byazt.p320dd.AbstractC7487t;
import com.byazt.p401gx.C8085g;
import com.byazt.p433if.C8306i;
import com.byazt.p433if.C8318y;
import com.byazt.p448iu.C8439lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p764xe.AbstractC10688vf;
import com.byazt.p764xe.C10675a;
import com.byazt.p764xe.C10687t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.mr.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AVPTS_DIFF_LIST, 120})
public class C8975mj implements AbstractC10688vf.vf, InterfaceC8970i, InterfaceC8983z {

    /* JADX INFO: renamed from: a */
    public final Path f39877a;

    /* JADX INFO: renamed from: dt */
    public final AbstractC7487t f39878dt;

    /* JADX INFO: renamed from: fo */
    public AbstractC10688vf<ColorFilter, ColorFilter> f39879fo;

    /* JADX INFO: renamed from: g */
    public final AbstractC10688vf<Integer, Integer> f39880g;

    /* JADX INFO: renamed from: i */
    public final String f39881i;

    /* JADX INFO: renamed from: ju */
    public C10687t f39882ju;

    /* JADX INFO: renamed from: l */
    public AbstractC10688vf<Float, Float> f39883l;

    /* JADX INFO: renamed from: mj */
    public final List<InterfaceC8972ju> f39884mj;

    /* JADX INFO: renamed from: t */
    public final Paint f39885t;

    /* JADX INFO: renamed from: vf */
    public float f39886vf;

    /* JADX INFO: renamed from: w */
    public final boolean f39887w;

    /* JADX INFO: renamed from: y */
    public final AbstractC10688vf<Integer, Integer> f39888y;

    /* JADX INFO: renamed from: z */
    public final C8318y f39889z;

    public C8975mj(C8318y c8318y, AbstractC7487t abstractC7487t, C8439lg c8439lg) {
        Path path = new Path();
        this.f39877a = path;
        this.f39885t = new C7048vf(1);
        this.f39884mj = new ArrayList();
        this.f39878dt = abstractC7487t;
        this.f39881i = c8439lg.m38582vf();
        this.f39887w = c8439lg.m38580i();
        this.f39889z = c8318y;
        if (abstractC7487t.mo31899l() != null) {
            AbstractC10688vf<Float, Float> abstractC10688vfMo31024vf = abstractC7487t.mo31899l().m38592vf().mo31024vf();
            this.f39883l = abstractC10688vfMo31024vf;
            abstractC10688vfMo31024vf.m52482vf(this);
            abstractC7487t.m31974vf(this.f39883l);
        }
        if (abstractC7487t.mo31898ju() != null) {
            this.f39882ju = new C10687t(this, abstractC7487t, abstractC7487t.mo31898ju());
        }
        if (c8439lg.m38578a() == null || c8439lg.m38581t() == null) {
            this.f39888y = null;
            this.f39880g = null;
            return;
        }
        path.setFillType(c8439lg.m38579dt());
        AbstractC10688vf<Integer, Integer> abstractC10688vfMo31024vf2 = c8439lg.m38578a().mo31024vf();
        this.f39888y = abstractC10688vfMo31024vf2;
        abstractC10688vfMo31024vf2.m52482vf(this);
        abstractC7487t.m31974vf(abstractC10688vfMo31024vf2);
        AbstractC10688vf<Integer, Integer> abstractC10688vfMo31024vf3 = c8439lg.m38581t().mo31024vf();
        this.f39880g = abstractC10688vfMo31024vf3;
        abstractC10688vfMo31024vf3.m52482vf(this);
        abstractC7487t.m31974vf(abstractC10688vfMo31024vf3);
    }

    @Override // com.byazt.p764xe.AbstractC10688vf.vf
    /* JADX INFO: renamed from: vf */
    public void mo31970vf() {
        this.f39889z.invalidateSelf();
    }

    @Override // com.byazt.p527mr.InterfaceC8978t
    /* JADX INFO: renamed from: vf */
    public void mo31976vf(List<InterfaceC8978t> list, List<InterfaceC8978t> list2) {
        for (int i = 0; i < list2.size(); i++) {
            InterfaceC8978t interfaceC8978t = list2.get(i);
            if (interfaceC8978t instanceof InterfaceC8972ju) {
                this.f39884mj.add((InterfaceC8972ju) interfaceC8978t);
            }
        }
    }

    @Override // com.byazt.p527mr.InterfaceC8970i
    /* JADX INFO: renamed from: vf */
    public void mo31972vf(Canvas canvas, Matrix matrix, int i) {
        if (this.f39887w) {
            return;
        }
        C8306i.m37978vf("FillContent#draw");
        this.f39885t.setColor((C8085g.m36290vf((int) ((((i / 255.0f) * this.f39880g.mo52449mj().intValue()) / 100.0f) * 255.0f), 0, 255) << 24) | (((C10675a) this.f39888y).m52445g() & 16777215));
        AbstractC10688vf<ColorFilter, ColorFilter> abstractC10688vf = this.f39879fo;
        if (abstractC10688vf != null) {
            this.f39885t.setColorFilter(abstractC10688vf.mo52449mj());
        }
        AbstractC10688vf<Float, Float> abstractC10688vf2 = this.f39883l;
        if (abstractC10688vf2 != null) {
            float fFloatValue = abstractC10688vf2.mo52449mj().floatValue();
            if (fFloatValue == 0.0f) {
                this.f39885t.setMaskFilter(null);
            } else if (fFloatValue != this.f39886vf) {
                this.f39885t.setMaskFilter(this.f39878dt.m31961a(fFloatValue));
            }
            this.f39886vf = fFloatValue;
        }
        C10687t c10687t = this.f39882ju;
        if (c10687t != null) {
            c10687t.m52474vf(this.f39885t);
        }
        this.f39877a.reset();
        for (int i2 = 0; i2 < this.f39884mj.size(); i2++) {
            this.f39877a.addPath(this.f39884mj.get(i2).mo41997dt(), matrix);
        }
        canvas.drawPath(this.f39877a, this.f39885t);
        C8306i.m37975a("FillContent#draw");
    }

    @Override // com.byazt.p527mr.InterfaceC8970i
    /* JADX INFO: renamed from: vf */
    public void mo31896vf(RectF rectF, Matrix matrix, boolean z) {
        this.f39877a.reset();
        for (int i = 0; i < this.f39884mj.size(); i++) {
            this.f39877a.addPath(this.f39884mj.get(i).mo41997dt(), matrix);
        }
        this.f39877a.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }
}
