package com.byazt.p766xg;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.xg.z */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 317, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C10724z {

    /* JADX INFO: renamed from: a */
    public static volatile int f49127a = -1;

    /* JADX INFO: renamed from: dt */
    public static volatile int f49128dt = -1;

    /* JADX INFO: renamed from: i */
    public static volatile int f49129i = -1;

    /* JADX INFO: renamed from: t */
    public static volatile float f49130t = -1.0f;

    /* JADX INFO: renamed from: vf */
    public static volatile float f49131vf = -1.0f;

    /* JADX INFO: renamed from: vf */
    public static void m52703vf(Context context) {
        Resources resources;
        if (context == null || (resources = context.getResources()) == null) {
            return;
        }
        if (m52704vf()) {
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            f49131vf = displayMetrics.density;
            f49127a = displayMetrics.densityDpi;
            f49130t = displayMetrics.scaledDensity;
            f49128dt = displayMetrics.widthPixels;
            f49129i = displayMetrics.heightPixels;
        }
        if (resources.getConfiguration() != null) {
            if (resources.getConfiguration().orientation == 1) {
                if (f49128dt > f49129i) {
                    int i = f49128dt;
                    f49128dt = f49129i;
                    f49129i = i;
                    return;
                }
                return;
            }
            if (f49128dt < f49129i) {
                int i2 = f49128dt;
                f49128dt = f49129i;
                f49129i = i2;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m52704vf() {
        return f49131vf < 0.0f || f49127a < 0 || f49130t < 0.0f || f49128dt < 0 || f49129i < 0;
    }

    /* JADX INFO: renamed from: a */
    public static int m52700a(Context context) {
        m52703vf(context);
        return f49127a;
    }

    /* JADX INFO: renamed from: t */
    public static int m52702t(Context context) {
        m52703vf(context);
        return f49128dt;
    }

    /* JADX INFO: renamed from: dt */
    public static int m52701dt(Context context) {
        m52703vf(context);
        return f49129i;
    }
}
