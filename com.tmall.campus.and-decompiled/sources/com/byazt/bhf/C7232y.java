package com.byazt.bhf;

import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.hey.AbstractC8121vf;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7092ls;
import com.byazt.p271az.C7104ox;
import com.byazt.p271az.C7118vf;
import com.byazt.p309cr.C7415t;
import com.byazt.p427hz.C8192dt;
import com.byazt.p427hz.C8196w;
import com.byazt.p468js.C8567dt;
import com.byazt.p505ln.C8816jq;
import com.byazt.p505ln.C8832w;
import com.byazt.p575oy.C9390c;
import com.byazt.p611qp.InterfaceC9639ju;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p800yx.C11023vf;
import com.byazt.p817zn.C11136po;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.bhf.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SAVED_HOST_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C7232y {
    /* JADX INFO: renamed from: vf */
    public static void m29835vf(long j, boolean z, boolean z2, C7088k c7088k, long j2, String str) {
        String str2;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        if (z) {
            str2 = z2 ? "load_video_success" : "load_video_error";
        } else {
            str2 = z2 ? "download_video_image_success" : "download_video_image_fail";
        }
        String str3 = str2;
        if (z) {
            Map<String, Object> mapM54563vf = C11136po.m54563vf(z2, c7088k, jElapsedRealtime, j2, str);
            mapM54563vf.put("splash_show_type", 1);
            C8567dt.m39463i(c7088k, "splash_ad", str3, mapM54563vf);
        } else {
            Map<String, Object> mapM54475a = C11136po.m54475a(z2, c7088k, jElapsedRealtime, j2, str);
            mapM54475a.put("splash_show_type", 2);
            C8567dt.m39460dt(c7088k, "splash_ad", str3, mapM54475a);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m29836vf(C7118vf c7118vf) {
        C8196w c8196wM28724vf;
        if (m29831a(c7118vf)) {
            C7088k c7088k = c7118vf.m28914a().get(0);
            int iM54514l = C11136po.m54514l(c7088k);
            C8192dt c8192dtM28719lg = C7104ox.m28719lg(c7088k);
            if (c8192dtM28719lg != null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                String video_url = c8192dtM28719lg.getVideo_url();
                if (TextUtils.isEmpty(video_url)) {
                    m29835vf(jElapsedRealtime, true, false, c7088k, -1L, "preLoadVideo videoUrl is null");
                    return;
                }
                if (TextUtils.isEmpty(c8192dtM28719lg.getFileHash())) {
                    C8832w.m41168a(video_url);
                }
                if (c7088k.m28254ja()) {
                    c8196wM28724vf = C7104ox.m28724vf(2, c7088k);
                } else {
                    c8196wM28724vf = C7104ox.m28724vf(3, c7088k);
                }
                c8196wM28724vf.putExtra("material_meta", c7088k);
                if (!C9390c.m44357a().m52327mj(String.valueOf(iM54514l)) || C8816jq.m41017dt(C9390c.getContext())) {
                    c8192dtM28719lg.setRewardVideoCachedType(0);
                    C11023vf.m53813vf();
                    C7415t.m31222vf(c8196wM28724vf, new AbstractC8121vf() { // from class: com.byazt.bhf.y.1
                        @Override // com.byazt.p611qp.InterfaceC9635fo.vf
                        public void onVideoPreloadFail(InterfaceC9639ju interfaceC9639ju, int i, String str) {
                        }

                        @Override // com.byazt.p611qp.InterfaceC9635fo.vf
                        public void onVideoPreloadSuccess(InterfaceC9639ju interfaceC9639ju, int i) {
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m29831a(C7118vf c7118vf) {
        return (c7118vf == null || c7118vf.m28914a() == null || c7118vf.m28914a().isEmpty() || c7118vf.m28914a().get(0) == null) ? false : true;
    }

    /* JADX INFO: renamed from: vf */
    public static int m29834vf(C7092ls c7092ls) {
        if (c7092ls == null) {
            return 0;
        }
        int iM29832t = m29832t(c7092ls.m28563a());
        return iM29832t <= 0 ? m29833vf(c7092ls.m28564vf()) : iM29832t;
    }

    /* JADX INFO: renamed from: vf */
    public static int m29833vf(C7088k c7088k) {
        if (c7088k != null) {
            return C11136po.m54514l(c7088k);
        }
        return 0;
    }

    /* JADX INFO: renamed from: t */
    public static int m29832t(C7118vf c7118vf) {
        if (c7118vf != null) {
            return c7118vf.m28917vf();
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m29830a(C7088k c7088k) {
        if (c7088k == null || c7088k.m28479vi() == 1 || C7104ox.m28719lg(c7088k) == null || TextUtils.isEmpty(C7104ox.m28725vf(c7088k))) {
            return true;
        }
        c7088k.m28282l(true);
        return false;
    }
}
