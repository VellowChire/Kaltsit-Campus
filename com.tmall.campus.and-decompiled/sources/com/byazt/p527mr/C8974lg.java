package com.byazt.p527mr;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.byazt.p320dd.AbstractC7487t;
import com.byazt.p433if.C8318y;
import com.byazt.p448iu.C8443tn;
import com.byazt.p448iu.C8447z;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p764xe.AbstractC10688vf;
import com.byazt.p764xe.C10677dt;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.mr.lg */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AVPTS_DIFF_LIST, 68})
public class C8974lg implements AbstractC10688vf.vf, InterfaceC8972ju, InterfaceC8983z {

    /* JADX INFO: renamed from: dt */
    public final boolean f39867dt;

    /* JADX INFO: renamed from: i */
    public final C8318y f39870i;

    /* JADX INFO: renamed from: mj */
    public final AbstractC10688vf<?, PointF> f39871mj;

    /* JADX INFO: renamed from: t */
    public final String f39872t;

    /* JADX INFO: renamed from: w */
    public final AbstractC10688vf<?, PointF> f39874w;

    /* JADX INFO: renamed from: y */
    public final AbstractC10688vf<?, Float> f39875y;

    /* JADX INFO: renamed from: z */
    public boolean f39876z;

    /* JADX INFO: renamed from: vf */
    public final Path f39873vf = new Path();

    /* JADX INFO: renamed from: a */
    public final RectF f39866a = new RectF();

    /* JADX INFO: renamed from: g */
    public final C8963a f39869g = new C8963a();

    /* JADX INFO: renamed from: fo */
    public AbstractC10688vf<Float, Float> f39868fo = null;

    public C8974lg(C8318y c8318y, AbstractC7487t abstractC7487t, C8447z c8447z) {
        this.f39872t = c8447z.m38614vf();
        this.f39867dt = c8447z.m38612i();
        this.f39870i = c8318y;
        AbstractC10688vf<PointF, PointF> abstractC10688vfMo31024vf = c8447z.m38611dt().mo31024vf();
        this.f39874w = abstractC10688vfMo31024vf;
        AbstractC10688vf<PointF, PointF> abstractC10688vfMo31024vf2 = c8447z.m38613t().mo31024vf();
        this.f39871mj = abstractC10688vfMo31024vf2;
        AbstractC10688vf<Float, Float> abstractC10688vfMo31024vf3 = c8447z.m38610a().mo31024vf();
        this.f39875y = abstractC10688vfMo31024vf3;
        abstractC7487t.m31974vf(abstractC10688vfMo31024vf);
        abstractC7487t.m31974vf(abstractC10688vfMo31024vf2);
        abstractC7487t.m31974vf(abstractC10688vfMo31024vf3);
        abstractC10688vfMo31024vf.m52482vf(this);
        abstractC10688vfMo31024vf2.m52482vf(this);
        abstractC10688vfMo31024vf3.m52482vf(this);
    }

    @Override // com.byazt.p764xe.AbstractC10688vf.vf
    /* JADX INFO: renamed from: vf */
    public void mo31970vf() {
        m42010a();
    }

    /* JADX INFO: renamed from: a */
    private void m42010a() {
        this.f39876z = false;
        this.f39870i.invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    @Override // com.byazt.p527mr.InterfaceC8978t
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo31976vf(List<InterfaceC8978t> list, List<InterfaceC8978t> list2) {
        for (int i = 0; i < list.size(); i++) {
            InterfaceC8978t interfaceC8978t = list.get(i);
            if (interfaceC8978t instanceof C8976ot) {
                C8976ot c8976ot = (C8976ot) interfaceC8978t;
                if (c8976ot.getType() == C8443tn.vf.SIMULTANEOUSLY) {
                    this.f39869g.m41987vf(c8976ot);
                    c8976ot.m42015vf(this);
                } else if (interfaceC8978t instanceof C8965cz) {
                    this.f39868fo = ((C8965cz) interfaceC8978t).m41991a();
                }
            }
        }
    }

    @Override // com.byazt.p527mr.InterfaceC8972ju
    /* JADX INFO: renamed from: dt */
    public Path mo41997dt() {
        AbstractC10688vf<Float, Float> abstractC10688vf;
        if (this.f39876z) {
            return this.f39873vf;
        }
        this.f39873vf.reset();
        if (this.f39867dt) {
            this.f39876z = true;
            return this.f39873vf;
        }
        PointF pointFMo52449mj = this.f39871mj.mo52449mj();
        float f = pointFMo52449mj.x / 2.0f;
        float f2 = pointFMo52449mj.y / 2.0f;
        AbstractC10688vf<?, Float> abstractC10688vf2 = this.f39875y;
        float fM52453g = abstractC10688vf2 == null ? 0.0f : ((C10677dt) abstractC10688vf2).m52453g();
        if (fM52453g == 0.0f && (abstractC10688vf = this.f39868fo) != null) {
            fM52453g = Math.min(abstractC10688vf.mo52449mj().floatValue(), Math.min(f, f2));
        }
        float fMin = Math.min(f, f2);
        if (fM52453g > fMin) {
            fM52453g = fMin;
        }
        PointF pointFMo52449mj2 = this.f39874w.mo52449mj();
        this.f39873vf.moveTo(pointFMo52449mj2.x + f, (pointFMo52449mj2.y - f2) + fM52453g);
        this.f39873vf.lineTo(pointFMo52449mj2.x + f, (pointFMo52449mj2.y + f2) - fM52453g);
        if (fM52453g > 0.0f) {
            RectF rectF = this.f39866a;
            float f3 = pointFMo52449mj2.x;
            float f4 = fM52453g * 2.0f;
            float f5 = pointFMo52449mj2.y;
            rectF.set((f3 + f) - f4, (f5 + f2) - f4, f3 + f, f5 + f2);
            this.f39873vf.arcTo(this.f39866a, 0.0f, 90.0f, false);
        }
        this.f39873vf.lineTo((pointFMo52449mj2.x - f) + fM52453g, pointFMo52449mj2.y + f2);
        if (fM52453g > 0.0f) {
            RectF rectF2 = this.f39866a;
            float f6 = pointFMo52449mj2.x;
            float f7 = pointFMo52449mj2.y;
            float f8 = fM52453g * 2.0f;
            rectF2.set(f6 - f, (f7 + f2) - f8, (f6 - f) + f8, f7 + f2);
            this.f39873vf.arcTo(this.f39866a, 90.0f, 90.0f, false);
        }
        this.f39873vf.lineTo(pointFMo52449mj2.x - f, (pointFMo52449mj2.y - f2) + fM52453g);
        if (fM52453g > 0.0f) {
            RectF rectF3 = this.f39866a;
            float f9 = pointFMo52449mj2.x;
            float f10 = pointFMo52449mj2.y;
            float f11 = fM52453g * 2.0f;
            rectF3.set(f9 - f, f10 - f2, (f9 - f) + f11, (f10 - f2) + f11);
            this.f39873vf.arcTo(this.f39866a, 180.0f, 90.0f, false);
        }
        this.f39873vf.lineTo((pointFMo52449mj2.x + f) - fM52453g, pointFMo52449mj2.y - f2);
        if (fM52453g > 0.0f) {
            RectF rectF4 = this.f39866a;
            float f12 = pointFMo52449mj2.x;
            float f13 = fM52453g * 2.0f;
            float f14 = pointFMo52449mj2.y;
            rectF4.set((f12 + f) - f13, f14 - f2, f12 + f, (f14 - f2) + f13);
            this.f39873vf.arcTo(this.f39866a, 270.0f, 90.0f, false);
        }
        this.f39873vf.close();
        this.f39869g.m41986vf(this.f39873vf);
        this.f39876z = true;
        return this.f39873vf;
    }
}
