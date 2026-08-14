package com.byazt.p527mr;

import android.graphics.Path;
import android.graphics.PointF;
import com.byazt.p320dd.AbstractC7487t;
import com.byazt.p433if.C8318y;
import com.byazt.p448iu.C8429a;
import com.byazt.p448iu.C8443tn;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p764xe.AbstractC10688vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.mr.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AVPTS_DIFF_LIST, 80})
public class C8981w implements AbstractC10688vf.vf, InterfaceC8972ju, InterfaceC8983z {

    /* JADX INFO: renamed from: a */
    public final String f39926a;

    /* JADX INFO: renamed from: dt */
    public final AbstractC10688vf<?, PointF> f39927dt;

    /* JADX INFO: renamed from: i */
    public final AbstractC10688vf<?, PointF> f39928i;

    /* JADX INFO: renamed from: t */
    public final C8318y f39930t;

    /* JADX INFO: renamed from: w */
    public final C8429a f39932w;

    /* JADX INFO: renamed from: y */
    public boolean f39933y;

    /* JADX INFO: renamed from: vf */
    public final Path f39931vf = new Path();

    /* JADX INFO: renamed from: mj */
    public final C8963a f39929mj = new C8963a();

    public C8981w(C8318y c8318y, AbstractC7487t abstractC7487t, C8429a c8429a) {
        this.f39926a = c8429a.m38520vf();
        this.f39930t = c8318y;
        AbstractC10688vf<PointF, PointF> abstractC10688vfMo31024vf = c8429a.m38519t().mo31024vf();
        this.f39927dt = abstractC10688vfMo31024vf;
        AbstractC10688vf<PointF, PointF> abstractC10688vfMo31024vf2 = c8429a.m38516a().mo31024vf();
        this.f39928i = abstractC10688vfMo31024vf2;
        this.f39932w = c8429a;
        abstractC7487t.m31974vf(abstractC10688vfMo31024vf);
        abstractC7487t.m31974vf(abstractC10688vfMo31024vf2);
        abstractC10688vfMo31024vf.m52482vf(this);
        abstractC10688vfMo31024vf2.m52482vf(this);
    }

    @Override // com.byazt.p764xe.AbstractC10688vf.vf
    /* JADX INFO: renamed from: vf */
    public void mo31970vf() {
        m42020a();
    }

    /* JADX INFO: renamed from: a */
    private void m42020a() {
        this.f39933y = false;
        this.f39930t.invalidateSelf();
    }

    @Override // com.byazt.p527mr.InterfaceC8978t
    /* JADX INFO: renamed from: vf */
    public void mo31976vf(List<InterfaceC8978t> list, List<InterfaceC8978t> list2) {
        for (int i = 0; i < list.size(); i++) {
            InterfaceC8978t interfaceC8978t = list.get(i);
            if (interfaceC8978t instanceof C8976ot) {
                C8976ot c8976ot = (C8976ot) interfaceC8978t;
                if (c8976ot.getType() == C8443tn.vf.SIMULTANEOUSLY) {
                    this.f39929mj.m41987vf(c8976ot);
                    c8976ot.m42015vf(this);
                }
            }
        }
    }

    @Override // com.byazt.p527mr.InterfaceC8972ju
    /* JADX INFO: renamed from: dt */
    public Path mo41997dt() {
        if (this.f39933y) {
            return this.f39931vf;
        }
        this.f39931vf.reset();
        if (this.f39932w.m38518i()) {
            this.f39933y = true;
            return this.f39931vf;
        }
        PointF pointFMo52449mj = this.f39927dt.mo52449mj();
        float f = pointFMo52449mj.x / 2.0f;
        float f2 = pointFMo52449mj.y / 2.0f;
        float f3 = f * 0.55228f;
        float f4 = 0.55228f * f2;
        this.f39931vf.reset();
        if (this.f39932w.m38517dt()) {
            float f5 = -f2;
            this.f39931vf.moveTo(0.0f, f5);
            float f6 = 0.0f - f3;
            float f7 = -f;
            float f8 = 0.0f - f4;
            this.f39931vf.cubicTo(f6, f5, f7, f8, f7, 0.0f);
            float f9 = f4 + 0.0f;
            this.f39931vf.cubicTo(f7, f9, f6, f2, 0.0f, f2);
            float f10 = f3 + 0.0f;
            this.f39931vf.cubicTo(f10, f2, f, f9, f, 0.0f);
            this.f39931vf.cubicTo(f, f8, f10, f5, 0.0f, f5);
        } else {
            float f11 = -f2;
            this.f39931vf.moveTo(0.0f, f11);
            float f12 = f3 + 0.0f;
            float f13 = 0.0f - f4;
            this.f39931vf.cubicTo(f12, f11, f, f13, f, 0.0f);
            float f14 = f4 + 0.0f;
            this.f39931vf.cubicTo(f, f14, f12, f2, 0.0f, f2);
            float f15 = 0.0f - f3;
            float f16 = -f;
            this.f39931vf.cubicTo(f15, f2, f16, f14, f16, 0.0f);
            this.f39931vf.cubicTo(f16, f13, f15, f11, 0.0f, f11);
        }
        PointF pointFMo52449mj2 = this.f39928i.mo52449mj();
        this.f39931vf.offset(pointFMo52449mj2.x, pointFMo52449mj2.y);
        this.f39931vf.close();
        this.f39929mj.m41986vf(this.f39931vf);
        this.f39933y = true;
        return this.f39931vf;
    }
}
