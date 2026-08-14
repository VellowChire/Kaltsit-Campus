package com.byazt.p764xe;

import android.graphics.Path;
import android.graphics.PointF;
import com.amap.api.services.core.AMapException;
import com.byazt.p297cd.C7333vf;
import com.byazt.p401gx.C8084fo;
import com.byazt.p433if.C8317w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.xe.g */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, AMapException.CODE_AMAP_SERVICE_MISSING_REQUIRED_PARAMS, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C10679g extends C7333vf<PointF> {

    /* JADX INFO: renamed from: fo */
    public Path f48939fo;

    /* JADX INFO: renamed from: z */
    public final C7333vf<PointF> f48940z;

    public C10679g(C8317w c8317w, C7333vf<PointF> c7333vf) {
        super(c8317w, c7333vf.f31002vf, c7333vf.f30990a, c7333vf.f31001t, c7333vf.f30991dt, c7333vf.f30995i, c7333vf.f31003w, c7333vf.f30999mj);
        this.f48940z = c7333vf;
        m52457vf();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: vf */
    public void m52457vf() {
        T t;
        T t2;
        T t3 = this.f30990a;
        boolean z = (t3 == 0 || (t2 = this.f31002vf) == 0 || !((PointF) t2).equals(((PointF) t3).x, ((PointF) t3).y)) ? false : true;
        T t4 = this.f31002vf;
        if (t4 == 0 || (t = this.f30990a) == 0 || z) {
            return;
        }
        C7333vf<PointF> c7333vf = this.f48940z;
        this.f48939fo = C8084fo.m36271vf((PointF) t4, (PointF) t, c7333vf.f31004y, c7333vf.f30993g);
    }

    /* JADX INFO: renamed from: a */
    public Path m52456a() {
        return this.f48939fo;
    }
}
