package com.byazt.p573ou;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.ou.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_STREAM_SESSION_ID, 15})
public final class C9370t {

    /* JADX INFO: renamed from: a */
    public a f41545a;

    /* JADX INFO: renamed from: vf */
    public vf f41546vf;

    /* JADX INFO: renamed from: com.byazt.ou.t$a */
    public interface a {
        /* JADX INFO: renamed from: vf */
        void mo44273vf(String str, String str2);
    }

    /* JADX INFO: renamed from: com.byazt.ou.t$vf */
    public enum vf {
        DEBUG,
        INFO,
        ERROR,
        OFF
    }

    private C9370t() {
        this.f41546vf = vf.OFF;
        this.f41545a = new C9367a();
    }

    /* JADX INFO: renamed from: com.byazt.ou.t$t */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_STREAM_SESSION_ID, 300})
    public static class t {

        /* JADX INFO: renamed from: vf */
        public static final C9370t f41547vf = new C9370t();
    }

    /* JADX INFO: renamed from: vf */
    public static void m44280vf(vf vfVar) {
        synchronized (C9370t.class) {
            t.f41547vf.f41546vf = vfVar;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m44281vf(String str, String str2) {
        if (t.f41547vf.f41546vf.compareTo(vf.ERROR) <= 0) {
            t.f41547vf.f41545a.mo44273vf(str, str2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m44279a(String str, String str2) {
        if (t.f41547vf.f41546vf.compareTo(vf.DEBUG) <= 0) {
            C9370t unused = t.f41547vf;
        }
    }
}
