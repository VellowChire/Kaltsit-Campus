package com.byazt.aze;

import android.annotation.TargetApi;
import android.os.Debug;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.aze.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 431, 63})
public class C7130a {

    /* JADX INFO: renamed from: vf */
    public static final vf f29793vf = new a();

    /* JADX INFO: renamed from: com.byazt.aze.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 431, 108})
    public static class vf {
        private vf() {
        }

        /* JADX INFO: renamed from: a */
        public int mo29131a(Debug.MemoryInfo memoryInfo) {
            return -1;
        }

        /* JADX INFO: renamed from: t */
        public int mo29132t(Debug.MemoryInfo memoryInfo) {
            return -1;
        }

        /* JADX INFO: renamed from: vf */
        public int mo29133vf(Debug.MemoryInfo memoryInfo) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: com.byazt.aze.a$a */
    @TargetApi(19)
    @InterfaceC10114vf(m49241vf = {0, 1, 431, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DECODER_OPENED_TIME})
    public static class a extends vf {
        private a() {
            super();
        }

        @Override // com.byazt.aze.C7130a.vf
        /* JADX INFO: renamed from: vf */
        public int mo29133vf(Debug.MemoryInfo memoryInfo) {
            return memoryInfo.getTotalPrivateClean();
        }

        @Override // com.byazt.aze.C7130a.vf
        /* JADX INFO: renamed from: a */
        public int mo29131a(Debug.MemoryInfo memoryInfo) {
            return memoryInfo.getTotalSharedClean();
        }

        @Override // com.byazt.aze.C7130a.vf
        /* JADX INFO: renamed from: t */
        public int mo29132t(Debug.MemoryInfo memoryInfo) {
            return memoryInfo.getTotalSwappablePss();
        }
    }

    /* JADX INFO: renamed from: vf */
    public static int m29130vf(Debug.MemoryInfo memoryInfo) {
        return f29793vf.mo29133vf(memoryInfo);
    }

    /* JADX INFO: renamed from: a */
    public static int m29128a(Debug.MemoryInfo memoryInfo) {
        return f29793vf.mo29131a(memoryInfo);
    }

    /* JADX INFO: renamed from: t */
    public static int m29129t(Debug.MemoryInfo memoryInfo) {
        return f29793vf.mo29132t(memoryInfo);
    }
}
