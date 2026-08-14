package com.byazt.p527mr;

import android.graphics.Path;
import android.graphics.PointF;
import com.byazt.p320dd.AbstractC7487t;
import com.byazt.p433if.C8318y;
import com.byazt.p448iu.C8432fo;
import com.byazt.p448iu.C8443tn;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p764xe.AbstractC10688vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.mr.h */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AVPTS_DIFF_LIST, 417})
public class C8969h implements AbstractC10688vf.vf, InterfaceC8972ju, InterfaceC8983z {

    /* JADX INFO: renamed from: a */
    public final String f39836a;

    /* JADX INFO: renamed from: dt */
    public final C8432fo.vf f39837dt;

    /* JADX INFO: renamed from: fo */
    public final AbstractC10688vf<?, Float> f39838fo;

    /* JADX INFO: renamed from: g */
    public final AbstractC10688vf<?, Float> f39839g;

    /* JADX INFO: renamed from: i */
    public final boolean f39841i;

    /* JADX INFO: renamed from: ju */
    public final AbstractC10688vf<?, Float> f39842ju;

    /* JADX INFO: renamed from: l */
    public final AbstractC10688vf<?, Float> f39843l;

    /* JADX INFO: renamed from: lg */
    public boolean f39844lg;

    /* JADX INFO: renamed from: mj */
    public final AbstractC10688vf<?, Float> f39845mj;

    /* JADX INFO: renamed from: t */
    public final C8318y f39846t;

    /* JADX INFO: renamed from: w */
    public final boolean f39848w;

    /* JADX INFO: renamed from: y */
    public final AbstractC10688vf<?, PointF> f39849y;

    /* JADX INFO: renamed from: z */
    public final AbstractC10688vf<?, Float> f39850z;

    /* JADX INFO: renamed from: vf */
    public final Path f39847vf = new Path();

    /* JADX INFO: renamed from: h */
    public final C8963a f39840h = new C8963a();

    public C8969h(C8318y c8318y, AbstractC7487t abstractC7487t, C8432fo c8432fo) {
        this.f39846t = c8318y;
        this.f39836a = c8432fo.m38537vf();
        C8432fo.vf type = c8432fo.getType();
        this.f39837dt = type;
        this.f39841i = c8432fo.m38533g();
        this.f39848w = c8432fo.m38532fo();
        AbstractC10688vf<Float, Float> abstractC10688vfMo31024vf = c8432fo.m38530a().mo31024vf();
        this.f39845mj = abstractC10688vfMo31024vf;
        AbstractC10688vf<PointF, PointF> abstractC10688vfMo31024vf2 = c8432fo.m38536t().mo31024vf();
        this.f39849y = abstractC10688vfMo31024vf2;
        AbstractC10688vf<Float, Float> abstractC10688vfMo31024vf3 = c8432fo.m38531dt().mo31024vf();
        this.f39839g = abstractC10688vfMo31024vf3;
        AbstractC10688vf<Float, Float> abstractC10688vfMo31024vf4 = c8432fo.m38538w().mo31024vf();
        this.f39850z = abstractC10688vfMo31024vf4;
        AbstractC10688vf<Float, Float> abstractC10688vfMo31024vf5 = c8432fo.m38539y().mo31024vf();
        this.f39842ju = abstractC10688vfMo31024vf5;
        C8432fo.vf vfVar = C8432fo.vf.STAR;
        if (type == vfVar) {
            this.f39838fo = c8432fo.m38534i().mo31024vf();
            this.f39843l = c8432fo.m38535mj().mo31024vf();
        } else {
            this.f39838fo = null;
            this.f39843l = null;
        }
        abstractC7487t.m31974vf(abstractC10688vfMo31024vf);
        abstractC7487t.m31974vf(abstractC10688vfMo31024vf2);
        abstractC7487t.m31974vf(abstractC10688vfMo31024vf3);
        abstractC7487t.m31974vf(abstractC10688vfMo31024vf4);
        abstractC7487t.m31974vf(abstractC10688vfMo31024vf5);
        if (type == vfVar) {
            abstractC7487t.m31974vf(this.f39838fo);
            abstractC7487t.m31974vf(this.f39843l);
        }
        abstractC10688vfMo31024vf.m52482vf(this);
        abstractC10688vfMo31024vf2.m52482vf(this);
        abstractC10688vfMo31024vf3.m52482vf(this);
        abstractC10688vfMo31024vf4.m52482vf(this);
        abstractC10688vfMo31024vf5.m52482vf(this);
        if (type == vfVar) {
            this.f39838fo.m52482vf(this);
            this.f39843l.m52482vf(this);
        }
    }

    @Override // com.byazt.p764xe.AbstractC10688vf.vf
    /* JADX INFO: renamed from: vf */
    public void mo31970vf() {
        m42004a();
    }

    /* JADX INFO: renamed from: a */
    private void m42004a() {
        this.f39844lg = false;
        this.f39846t.invalidateSelf();
    }

    @Override // com.byazt.p527mr.InterfaceC8978t
    /* JADX INFO: renamed from: vf */
    public void mo31976vf(List<InterfaceC8978t> list, List<InterfaceC8978t> list2) {
        for (int i = 0; i < list.size(); i++) {
            InterfaceC8978t interfaceC8978t = list.get(i);
            if (interfaceC8978t instanceof C8976ot) {
                C8976ot c8976ot = (C8976ot) interfaceC8978t;
                if (c8976ot.getType() == C8443tn.vf.SIMULTANEOUSLY) {
                    this.f39840h.m41987vf(c8976ot);
                    c8976ot.m42015vf(this);
                }
            }
        }
    }

    @Override // com.byazt.p527mr.InterfaceC8972ju
    /* JADX INFO: renamed from: dt */
    public Path mo41997dt() {
        if (this.f39844lg) {
            return this.f39847vf;
        }
        this.f39847vf.reset();
        if (this.f39841i) {
            this.f39844lg = true;
            return this.f39847vf;
        }
        int i = AnonymousClass1.f39851vf[this.f39837dt.ordinal()];
        if (i == 1) {
            m42006t();
        } else if (i == 2) {
            m42005i();
        }
        this.f39847vf.close();
        this.f39840h.m41986vf(this.f39847vf);
        this.f39844lg = true;
        return this.f39847vf;
    }

    /* JADX INFO: renamed from: com.byazt.mr.h$1, reason: invalid class name */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AVPTS_DIFF_LIST, 442})
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: vf */
        public static final /* synthetic */ int[] f39851vf;

        static {
            int[] iArr = new int[C8432fo.vf.values().length];
            f39851vf = iArr;
            try {
                iArr[C8432fo.vf.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f39851vf[C8432fo.vf.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private void m42006t() {
        int i;
        float f;
        float f2;
        double d;
        float fSin;
        float f3;
        float f4;
        float f5;
        double d2;
        float f6;
        float f7;
        float f8;
        double d3;
        float fFloatValue = this.f39845mj.mo52449mj().floatValue();
        double radians = Math.toRadians((this.f39839g == null ? 0.0d : r2.mo52449mj().floatValue()) - 90.0d);
        double d4 = fFloatValue;
        float f9 = (float) (6.283185307179586d / d4);
        if (this.f39848w) {
            f9 *= -1.0f;
        }
        float f10 = f9 / 2.0f;
        float f11 = fFloatValue - ((int) fFloatValue);
        int i2 = (f11 > 0.0f ? 1 : (f11 == 0.0f ? 0 : -1));
        if (i2 != 0) {
            radians += (double) ((1.0f - f11) * f10);
        }
        float fFloatValue2 = this.f39850z.mo52449mj().floatValue();
        float fFloatValue3 = this.f39838fo.mo52449mj().floatValue();
        AbstractC10688vf<?, Float> abstractC10688vf = this.f39843l;
        float fFloatValue4 = abstractC10688vf != null ? abstractC10688vf.mo52449mj().floatValue() / 100.0f : 0.0f;
        AbstractC10688vf<?, Float> abstractC10688vf2 = this.f39842ju;
        float fFloatValue5 = abstractC10688vf2 != null ? abstractC10688vf2.mo52449mj().floatValue() / 100.0f : 0.0f;
        if (i2 != 0) {
            f3 = ((fFloatValue2 - fFloatValue3) * f11) + fFloatValue3;
            i = i2;
            double d5 = f3;
            float fCos = (float) (d5 * Math.cos(radians));
            fSin = (float) (d5 * Math.sin(radians));
            this.f39847vf.moveTo(fCos, fSin);
            d = radians + ((double) ((f9 * f11) / 2.0f));
            f = fCos;
            f2 = f10;
        } else {
            i = i2;
            double d6 = fFloatValue2;
            float fCos2 = (float) (Math.cos(radians) * d6);
            float fSin2 = (float) (d6 * Math.sin(radians));
            this.f39847vf.moveTo(fCos2, fSin2);
            f = fCos2;
            f2 = f10;
            d = radians + ((double) f2);
            fSin = fSin2;
            f3 = 0.0f;
        }
        double dCeil = Math.ceil(d4) * 2.0d;
        int i3 = 0;
        float f12 = f2;
        float f13 = f;
        boolean z = false;
        while (true) {
            double d7 = i3;
            if (d7 < dCeil) {
                float f14 = z ? fFloatValue2 : fFloatValue3;
                if (f3 == 0.0f || d7 != dCeil - 2.0d) {
                    f4 = f9;
                    f5 = f12;
                } else {
                    f4 = f9;
                    f5 = (f9 * f11) / 2.0f;
                }
                if (f3 == 0.0f || d7 != dCeil - 1.0d) {
                    d2 = d7;
                    f6 = f3;
                    f3 = f14;
                } else {
                    d2 = d7;
                    f6 = f3;
                }
                double d8 = f3;
                double d9 = dCeil;
                float fCos3 = (float) (d8 * Math.cos(d));
                float fSin3 = (float) (d8 * Math.sin(d));
                if (fFloatValue4 == 0.0f && fFloatValue5 == 0.0f) {
                    this.f39847vf.lineTo(fCos3, fSin3);
                    d3 = d;
                    f7 = fFloatValue4;
                    f8 = fFloatValue5;
                } else {
                    f7 = fFloatValue4;
                    double dAtan2 = (float) (Math.atan2(fSin, f13) - 1.5707963267948966d);
                    float fCos4 = (float) Math.cos(dAtan2);
                    float fSin4 = (float) Math.sin(dAtan2);
                    f8 = fFloatValue5;
                    d3 = d;
                    double dAtan22 = (float) (Math.atan2(fSin3, fCos3) - 1.5707963267948966d);
                    float fCos5 = (float) Math.cos(dAtan22);
                    float fSin5 = (float) Math.sin(dAtan22);
                    float f15 = z ? f7 : f8;
                    float f16 = z ? f8 : f7;
                    float f17 = (z ? fFloatValue3 : fFloatValue2) * f15 * 0.47829f;
                    float f18 = fCos4 * f17;
                    float f19 = f17 * fSin4;
                    float f20 = (z ? fFloatValue2 : fFloatValue3) * f16 * 0.47829f;
                    float f21 = fCos5 * f20;
                    float f22 = f20 * fSin5;
                    if (i != 0) {
                        if (i3 == 0) {
                            f18 *= f11;
                            f19 *= f11;
                        } else if (d2 == d9 - 1.0d) {
                            f21 *= f11;
                            f22 *= f11;
                        }
                    }
                    this.f39847vf.cubicTo(f13 - f18, fSin - f19, fCos3 + f21, fSin3 + f22, fCos3, fSin3);
                }
                d = d3 + ((double) f5);
                z = !z;
                i3++;
                f13 = fCos3;
                fSin = fSin3;
                fFloatValue5 = f8;
                fFloatValue4 = f7;
                f3 = f6;
                f9 = f4;
                dCeil = d9;
            } else {
                PointF pointFMo52449mj = this.f39849y.mo52449mj();
                this.f39847vf.offset(pointFMo52449mj.x, pointFMo52449mj.y);
                this.f39847vf.close();
                return;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private void m42005i() {
        int i;
        double d;
        double d2;
        double d3;
        int iFloor = (int) Math.floor(this.f39845mj.mo52449mj().floatValue());
        double radians = Math.toRadians((this.f39839g == null ? 0.0d : r2.mo52449mj().floatValue()) - 90.0d);
        double d4 = iFloor;
        float fFloatValue = this.f39842ju.mo52449mj().floatValue() / 100.0f;
        float fFloatValue2 = this.f39850z.mo52449mj().floatValue();
        double d5 = fFloatValue2;
        float fCos = (float) (Math.cos(radians) * d5);
        float fSin = (float) (Math.sin(radians) * d5);
        this.f39847vf.moveTo(fCos, fSin);
        double d6 = (float) (6.283185307179586d / d4);
        double d7 = radians + d6;
        double dCeil = Math.ceil(d4);
        int i2 = 0;
        while (i2 < dCeil) {
            float fCos2 = (float) (Math.cos(d7) * d5);
            double d8 = dCeil;
            float fSin2 = (float) (d5 * Math.sin(d7));
            if (fFloatValue != 0.0f) {
                d2 = d5;
                i = i2;
                d = d7;
                double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                float fCos3 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                d3 = d6;
                double dAtan22 = (float) (Math.atan2(fSin2, fCos2) - 1.5707963267948966d);
                float f = fFloatValue2 * fFloatValue * 0.25f;
                this.f39847vf.cubicTo(fCos - (fCos3 * f), fSin - (fSin3 * f), fCos2 + (((float) Math.cos(dAtan22)) * f), fSin2 + (f * ((float) Math.sin(dAtan22))), fCos2, fSin2);
            } else {
                i = i2;
                d = d7;
                d2 = d5;
                d3 = d6;
                this.f39847vf.lineTo(fCos2, fSin2);
            }
            d7 = d + d3;
            i2 = i + 1;
            fSin = fSin2;
            fCos = fCos2;
            dCeil = d8;
            d5 = d2;
            d6 = d3;
        }
        PointF pointFMo52449mj = this.f39849y.mo52449mj();
        this.f39847vf.offset(pointFMo52449mj.x, pointFMo52449mj.y);
        this.f39847vf.close();
    }
}
