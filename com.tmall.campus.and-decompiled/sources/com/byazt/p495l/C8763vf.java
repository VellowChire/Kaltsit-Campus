package com.byazt.p495l;

import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.l.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT, 16})
public class C8763vf {

    /* JADX INFO: renamed from: a */
    public static vf f38883a = null;

    /* JADX INFO: renamed from: vf */
    public static int f38884vf = 4;

    /* JADX INFO: renamed from: com.byazt.l.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT, 303})
    public static abstract class vf {
    }

    /* JADX INFO: renamed from: vf */
    public static void m40740vf(int i) {
        f38884vf = i;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m40744vf() {
        return f38884vf <= 3;
    }

    /* JADX INFO: renamed from: vf */
    public static void m40742vf(String str, String str2) {
        if (str2 == null || f38883a == null) {
            return;
        }
        m40733a(str);
    }

    /* JADX INFO: renamed from: vf */
    public static void m40741vf(String str) {
        m40734a("DownloaderLogger", str);
    }

    /* JADX INFO: renamed from: a */
    public static String m40733a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return "Downloader-" + str;
        }
        return "DownloaderLogger";
    }

    /* JADX INFO: renamed from: a */
    public static void m40734a(String str, String str2) {
        if (str2 == null) {
            return;
        }
        if (f38884vf <= 3) {
            m40733a(str);
        }
        if (f38883a != null) {
            m40733a(str);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m40743vf(String str, String str2, Throwable th) {
        if (str2 == null && th == null) {
            return;
        }
        if (f38884vf <= 3) {
            m40733a(str);
        }
        if (f38883a != null) {
            m40733a(str);
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m40739t(String str, String str2) {
        if (str2 == null) {
            return;
        }
        if (f38884vf <= 4) {
            C8826qa.m41136vf(m40733a(str), str2);
        }
        if (f38883a != null) {
            m40733a(str);
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m40738t(String str) {
        m40736dt("DownloaderLogger", str);
    }

    /* JADX INFO: renamed from: dt */
    public static void m40736dt(String str, String str2) {
        if (str2 == null) {
            return;
        }
        if (f38884vf <= 5) {
            C8826qa.m41121a(m40733a(str), str2);
        }
        if (f38883a != null) {
            m40733a(str);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m40737i(String str, String str2) {
        if (str2 == null) {
            return;
        }
        if (f38884vf <= 6) {
            C8826qa.m41125dt(m40733a(str), str2);
        }
        if (f38883a != null) {
            m40733a(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m40735a(String str, String str2, Throwable th) {
        if (str2 == null && th == null) {
            return;
        }
        if (f38884vf <= 6) {
            C8826qa.m41128t(m40733a(str), str2, th);
        }
        if (f38883a != null) {
            m40733a(str);
        }
    }
}
