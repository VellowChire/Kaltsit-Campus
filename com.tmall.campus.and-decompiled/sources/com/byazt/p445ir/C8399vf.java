package com.byazt.p445ir;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.ir.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ALWAYS_DO_AV_SYNC, 16})
public final class C8399vf {
    /* JADX INFO: renamed from: vf */
    public static long m38461vf(long j, long j2, long j3) {
        if (j3 > 0 && j > j3) {
            j = j3;
        }
        return j < j2 ? j2 : j;
    }

    /* JADX INFO: renamed from: vf */
    public static long m38462vf(List<Long> list, int i) {
        if (list == null || list.isEmpty()) {
            return 0L;
        }
        int iMax = Math.max(0, Math.min(100, i));
        return list.get(Math.max(0, Math.min(list.size() - 1, ((int) Math.ceil((((double) iMax) / 100.0d) * ((double) r1))) - 1))).longValue();
    }
}
