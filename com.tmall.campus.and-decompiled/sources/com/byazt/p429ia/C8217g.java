package com.byazt.p429ia;

import android.util.Log;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.ia.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 888, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public final class C8217g {

    /* JADX INFO: renamed from: vf */
    public static boolean f35900vf;

    /* JADX INFO: renamed from: vf */
    public static void m37312vf(boolean z) {
        f35900vf = z;
    }

    /* JADX INFO: renamed from: vf */
    public static void m37310vf(String str) {
        if (f35900vf) {
            C8826qa.m41136vf("JsBridge2", str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m37307a(String str) {
        if (f35900vf) {
            C8826qa.m41121a("JsBridge2", str);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m37311vf(String str, Throwable th) {
        if (f35900vf) {
            C8826qa.m41122a("JsBridge2", str, th);
            C8826qa.m41121a("JsBridge2", "Stacktrace: " + Log.getStackTraceString(th));
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m37308a(String str, Throwable th) {
        if (f35900vf) {
            C8826qa.m41128t("JsBridge2", str, th);
            C8826qa.m41125dt("JsBridge2", "Stacktrace: " + Log.getStackTraceString(th));
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m37309vf(RuntimeException runtimeException) {
        if (f35900vf) {
            throw runtimeException;
        }
    }
}
