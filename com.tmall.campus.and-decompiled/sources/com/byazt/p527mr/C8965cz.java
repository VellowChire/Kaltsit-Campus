package com.byazt.p527mr;

import android.graphics.PointF;
import com.byazt.p320dd.AbstractC7487t;
import com.byazt.p433if.C8318y;
import com.byazt.p448iu.C8434h;
import com.byazt.p448iu.C8437ju;
import com.byazt.p626rg.C9753vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p764xe.AbstractC10688vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.mr.cz */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AVPTS_DIFF_LIST, MediaPlayer.MEDIA_PLAYER_OPTION_PREPARE_CACHE_MS})
public class C8965cz implements AbstractC10688vf.vf, InterfaceC8979tn {

    /* JADX INFO: renamed from: a */
    public final String f39810a;

    /* JADX INFO: renamed from: dt */
    public C8434h f39811dt;

    /* JADX INFO: renamed from: t */
    public final AbstractC10688vf<Float, Float> f39812t;

    /* JADX INFO: renamed from: vf */
    public final C8318y f39813vf;

    @Override // com.byazt.p527mr.InterfaceC8978t
    /* JADX INFO: renamed from: vf */
    public void mo31976vf(List<InterfaceC8978t> list, List<InterfaceC8978t> list2) {
    }

    public C8965cz(C8318y c8318y, AbstractC7487t abstractC7487t, C8437ju c8437ju) {
        this.f39813vf = c8318y;
        this.f39810a = c8437ju.m38572vf();
        AbstractC10688vf<Float, Float> abstractC10688vfMo31024vf = c8437ju.m38571a().mo31024vf();
        this.f39812t = abstractC10688vfMo31024vf;
        abstractC7487t.m31974vf(abstractC10688vfMo31024vf);
        abstractC10688vfMo31024vf.m52482vf(this);
    }

    @Override // com.byazt.p764xe.AbstractC10688vf.vf
    /* JADX INFO: renamed from: vf */
    public void mo31970vf() {
        this.f39813vf.invalidateSelf();
    }

    /* JADX INFO: renamed from: a */
    public AbstractC10688vf<Float, Float> m41991a() {
        return this.f39812t;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x009f  */
    @Override // com.byazt.p527mr.InterfaceC8979tn
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C8434h mo41992vf(C8434h c8434h) {
        boolean z;
        List<C9753vf> list;
        List<C9753vf> listM38546t = c8434h.m38546t();
        if (listM38546t.size() <= 2) {
            return c8434h;
        }
        float fFloatValue = this.f39812t.mo52449mj().floatValue();
        if (fFloatValue == 0.0f) {
            return c8434h;
        }
        C8434h c8434hM41989a = m41989a(c8434h);
        c8434hM41989a.m38548vf(c8434h.m38547vf().x, c8434h.m38547vf().y);
        List<C9753vf> listM38546t2 = c8434hM41989a.m38546t();
        boolean zM38545a = c8434h.m38545a();
        int i = 0;
        int i2 = 0;
        while (i < listM38546t.size()) {
            C9753vf c9753vf = listM38546t.get(i);
            C9753vf c9753vf2 = listM38546t.get(m41990vf(i - 1, listM38546t.size()));
            C9753vf c9753vf3 = listM38546t.get(m41990vf(i - 2, listM38546t.size()));
            PointF pointFM46995t = (i != 0 || zM38545a) ? c9753vf2.m46995t() : c8434h.m38547vf();
            PointF pointFM46993a = (i != 0 || zM38545a) ? c9753vf2.m46993a() : pointFM46995t;
            PointF pointFM46997vf = c9753vf.m46997vf();
            PointF pointFM46995t2 = c9753vf3.m46995t();
            PointF pointFM46995t3 = c9753vf.m46995t();
            if (c8434h.m38545a() || i != 0) {
                z = false;
            } else {
                z = true;
                if (i != listM38546t.size() - 1) {
                }
            }
            if (pointFM46993a.equals(pointFM46995t) && pointFM46997vf.equals(pointFM46995t) && !z) {
                float f = pointFM46995t.x;
                float f2 = f - pointFM46995t2.x;
                float f3 = pointFM46995t.y;
                float f4 = f3 - pointFM46995t2.y;
                float f5 = pointFM46995t3.x - f;
                float f6 = pointFM46995t3.y - f3;
                list = listM38546t;
                float fHypot = (float) Math.hypot(f2, f4);
                float fHypot2 = (float) Math.hypot(f5, f6);
                float fMin = Math.min(fFloatValue / fHypot, 0.5f);
                float fMin2 = Math.min(fFloatValue / fHypot2, 0.5f);
                float f7 = pointFM46995t.x;
                float f8 = ((pointFM46995t2.x - f7) * fMin) + f7;
                float f9 = pointFM46995t.y;
                float f10 = ((pointFM46995t2.y - f9) * fMin) + f9;
                float f11 = ((pointFM46995t3.x - f7) * fMin2) + f7;
                float f12 = ((pointFM46995t3.y - f9) * fMin2) + f9;
                float f13 = f8 - ((f8 - f7) * 0.5519f);
                float f14 = f10 - ((f10 - f9) * 0.5519f);
                float f15 = f11 - ((f11 - f7) * 0.5519f);
                float f16 = f12 - ((f12 - f9) * 0.5519f);
                C9753vf c9753vf4 = listM38546t2.get(m41990vf(i2 - 1, listM38546t2.size()));
                C9753vf c9753vf5 = listM38546t2.get(i2);
                c9753vf4.m46994a(f8, f10);
                c9753vf4.m46996t(f8, f10);
                if (i == 0) {
                    c8434hM41989a.m38548vf(f8, f10);
                }
                c9753vf5.m46998vf(f13, f14);
                C9753vf c9753vf6 = listM38546t2.get(i2 + 1);
                c9753vf5.m46994a(f15, f16);
                c9753vf5.m46996t(f11, f12);
                c9753vf6.m46998vf(f11, f12);
                i2 += 2;
            } else {
                list = listM38546t;
                C9753vf c9753vf7 = listM38546t2.get(m41990vf(i2 - 1, listM38546t2.size()));
                C9753vf c9753vf8 = listM38546t2.get(i2);
                c9753vf7.m46994a(c9753vf2.m46993a().x, c9753vf2.m46993a().y);
                c9753vf7.m46996t(c9753vf2.m46995t().x, c9753vf2.m46995t().y);
                c9753vf8.m46998vf(c9753vf.m46997vf().x, c9753vf.m46997vf().y);
                i2++;
            }
            i++;
            listM38546t = list;
        }
        return c8434hM41989a;
    }

    /* JADX INFO: renamed from: a */
    private C8434h m41989a(C8434h c8434h) {
        List<C9753vf> listM38546t = c8434h.m38546t();
        boolean zM38545a = c8434h.m38545a();
        int size = listM38546t.size() - 1;
        int i = 0;
        while (size >= 0) {
            C9753vf c9753vf = listM38546t.get(size);
            C9753vf c9753vf2 = listM38546t.get(m41990vf(size - 1, listM38546t.size()));
            PointF pointFM46995t = (size != 0 || zM38545a) ? c9753vf2.m46995t() : c8434h.m38547vf();
            i = (((size != 0 || zM38545a) ? c9753vf2.m46993a() : pointFM46995t).equals(pointFM46995t) && c9753vf.m46997vf().equals(pointFM46995t) && !(!c8434h.m38545a() && size == 0 && size == listM38546t.size() - 1)) ? i + 2 : i + 1;
            size--;
        }
        C8434h c8434h2 = this.f39811dt;
        if (c8434h2 == null || c8434h2.m38546t().size() != i) {
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 < i; i2++) {
                arrayList.add(new C9753vf());
            }
            this.f39811dt = new C8434h(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.f39811dt.m38550vf(zM38545a);
        return this.f39811dt;
    }

    /* JADX INFO: renamed from: vf */
    private static int m41990vf(int i, int i2) {
        return i - (m41988a(i, i2) * i2);
    }

    /* JADX INFO: renamed from: a */
    private static int m41988a(int i, int i2) {
        int i3 = i / i2;
        return ((i ^ i2) >= 0 || i2 * i3 == i) ? i3 : i3 - 1;
    }
}
