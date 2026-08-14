package com.byazt.aze;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.aze.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 431, 120})
public class C7139mj {

    /* JADX INFO: renamed from: vf */
    public static final vf f29801vf = new a();

    /* JADX INFO: renamed from: com.byazt.aze.mj$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 431, MediaPlayer.MEDIA_PLAYER_OPTION_SECURE_BUFFER_THRESHOLD})
    public static class vf {
        private vf() {
        }

        /* JADX INFO: renamed from: vf */
        public long mo29194vf(ActivityManager.MemoryInfo memoryInfo) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: com.byazt.aze.mj$a */
    @TargetApi(16)
    @InterfaceC10114vf(m49241vf = {0, 1, 431, 1158})
    public static class a extends vf {
        private a() {
            super();
        }

        @Override // com.byazt.aze.C7139mj.vf
        /* JADX INFO: renamed from: vf */
        public long mo29194vf(ActivityManager.MemoryInfo memoryInfo) {
            return memoryInfo.totalMem;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static long m29193vf(ActivityManager.MemoryInfo memoryInfo) {
        return f29801vf.mo29194vf(memoryInfo);
    }
}
