package com.byazt.p278bf;

import android.content.Context;
import com.byazt.p256af.C6969vf;
import com.byazt.p271az.C7088k;
import com.byazt.p521mh.InterfaceC8941t;
import com.byazt.p575oy.C9407ot;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p759wz.AbstractC10633vf;
import com.byazt.p759wz.C10630i;
import com.byazt.p759wz.C10631mj;
import com.byazt.p759wz.C10632t;
import com.byazt.p759wz.C10634w;
import com.byazt.p763xd.C10665fo;
import com.byazt.p817zn.C11136po;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.bf.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 583, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C7178y {
    /* JADX INFO: renamed from: vf */
    public static AbstractC10633vf m29416vf(Context context, C7088k c7088k, String str) {
        C10634w c10634w = new C10634w(context, c7088k, str, "");
        if (c7088k != null) {
            C6969vf.m26638vf(c7088k, String.valueOf(C11136po.m54514l(c7088k)), C11136po.m54586z(c7088k), 1, c7088k.m28347pw());
            C9407ot.m44696a(c7088k.m28480vp(), c10634w, InterfaceC8941t.class);
            c7088k.m28480vp();
        }
        return c10634w;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC8941t m29414a(Context context, C7088k c7088k, String str) {
        if (c7088k != null) {
            C6969vf.m26638vf(c7088k, String.valueOf(C11136po.m54514l(c7088k)), C11136po.m54586z(c7088k), 2, c7088k.m28347pw());
        }
        if (C10665fo.m52107mj()) {
            return new C10634w(context, c7088k, str, "");
        }
        if (C11136po.m54579ww()) {
            return new C10630i(context, c7088k, str);
        }
        return new C10632t(context, c7088k, str);
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC8941t m29415vf(Context context, String str, C7088k c7088k, String str2) {
        if (c7088k != null) {
            C6969vf.m26638vf(c7088k, String.valueOf(C11136po.m54514l(c7088k)), C11136po.m54586z(c7088k), 3, c7088k.m28347pw());
        }
        if (C10665fo.m52107mj()) {
            C10634w c10634w = new C10634w(context, c7088k, str2, str);
            c10634w.m51834y(true);
            return c10634w;
        }
        return new C10631mj(context, str, c7088k, str2);
    }
}
