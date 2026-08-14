package com.byazt.p401gx;

import android.graphics.Path;
import android.graphics.PointF;
import com.byazt.p448iu.C8434h;
import com.byazt.p626rg.C9753vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.gx.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1318, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C8085g {

    /* JADX INFO: renamed from: vf */
    public static final PointF f34937vf = new PointF();

    /* JADX INFO: renamed from: t */
    public static boolean m36285t(float f, float f2, float f3) {
        return f >= f2 && f <= f3;
    }

    /* JADX INFO: renamed from: vf */
    public static float m36286vf(float f, float f2, float f3) {
        return f + (f3 * (f2 - f));
    }

    /* JADX INFO: renamed from: vf */
    public static int m36289vf(int i, int i2, float f) {
        return (int) (i + (f * (i2 - i)));
    }

    /* JADX INFO: renamed from: vf */
    public static PointF m36291vf(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    /* JADX INFO: renamed from: vf */
    public static void m36292vf(C8434h c8434h, Path path) {
        path.reset();
        PointF pointFM38547vf = c8434h.m38547vf();
        path.moveTo(pointFM38547vf.x, pointFM38547vf.y);
        f34937vf.set(pointFM38547vf.x, pointFM38547vf.y);
        for (int i = 0; i < c8434h.m38546t().size(); i++) {
            C9753vf c9753vf = c8434h.m38546t().get(i);
            PointF pointFM46997vf = c9753vf.m46997vf();
            PointF pointFM46993a = c9753vf.m46993a();
            PointF pointFM46995t = c9753vf.m46995t();
            PointF pointF = f34937vf;
            if (pointFM46997vf.equals(pointF) && pointFM46993a.equals(pointFM46995t)) {
                path.lineTo(pointFM46995t.x, pointFM46995t.y);
            } else {
                path.cubicTo(pointFM46997vf.x, pointFM46997vf.y, pointFM46993a.x, pointFM46993a.y, pointFM46995t.x, pointFM46995t.y);
            }
            pointF.set(pointFM46995t.x, pointFM46995t.y);
        }
        if (c8434h.m38545a()) {
            path.close();
        }
    }

    /* JADX INFO: renamed from: vf */
    public static int m36287vf(float f, float f2) {
        return m36288vf((int) f, (int) f2);
    }

    /* JADX INFO: renamed from: vf */
    private static int m36288vf(int i, int i2) {
        return i - (i2 * m36284a(i, i2));
    }

    /* JADX INFO: renamed from: a */
    private static int m36284a(int i, int i2) {
        int i3 = i / i2;
        return (((i ^ i2) >= 0) || i % i2 == 0) ? i3 : i3 - 1;
    }

    /* JADX INFO: renamed from: vf */
    public static int m36290vf(int i, int i2, int i3) {
        return Math.max(i2, Math.min(i3, i));
    }

    /* JADX INFO: renamed from: a */
    public static float m36283a(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f3, f));
    }
}
