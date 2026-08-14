package com.byazt.p823zt;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.byazt.p505ln.C8824p;
import com.byazt.p650sf.C9914vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Locale;

/* JADX INFO: renamed from: com.byazt.zt.y */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_IS_AUDIO_EFFECT_ENABLED, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C11201y {

    /* JADX INFO: renamed from: vf */
    public static boolean f51320vf;

    /* JADX INFO: renamed from: vf */
    public static int m54957vf(float f, float f2, float f3, float f4) {
        return (((int) ((f * 255.0f) + 0.5f)) << 24) | (((int) ((f2 * 255.0f) + 0.5f)) << 16) | (((int) ((f3 * 255.0f) + 0.5f)) << 8) | ((int) ((f4 * 255.0f) + 0.5f));
    }

    /* JADX INFO: renamed from: vf */
    public static float m54956vf(Context context, float f) {
        if (context == null) {
            context = C9914vf.m47892vf().m47896t().getContext();
        }
        return (f * m54953i(context)) + 0.5f;
    }

    /* JADX INFO: renamed from: a */
    public static int m54951a(Context context, float f) {
        if (context == null) {
            context = C9914vf.m47892vf().m47896t().getContext();
        }
        float fM54953i = m54953i(context);
        if (fM54953i <= 0.0f) {
            fM54953i = 1.0f;
        }
        return (int) ((f / fM54953i) + 0.5f);
    }

    /* JADX INFO: renamed from: t */
    public static float m54954t(Context context, float f) {
        if (context == null) {
            context = C9914vf.m47892vf().m47896t().getContext();
        }
        return f * m54953i(context);
    }

    /* JADX INFO: renamed from: i */
    private static float m54953i(Context context) {
        try {
            if (f51320vf) {
                context.getClassLoader().loadClass("android.util.DisplayMetrics").getDeclaredMethod("getDeviceDensity", new Class[0]).setAccessible(true);
                return ((Integer) r1.invoke(r0, new Object[0])).intValue() / 160.0f;
            }
        } catch (Exception unused) {
        }
        return context.getResources().getDisplayMetrics().density;
    }

    /* JADX INFO: renamed from: vf */
    public static int m54958vf(Context context) {
        if (context == null) {
            context = C9914vf.m47892vf().m47896t().getContext();
        }
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    /* JADX INFO: renamed from: a */
    public static int m54950a(Context context) {
        if (context == null) {
            context = C9914vf.m47892vf().m47896t().getContext();
        }
        return context.getResources().getDisplayMetrics().heightPixels;
    }

    /* JADX INFO: renamed from: t */
    public static int m54955t(Context context) {
        if (context == null) {
            context = C9914vf.m47892vf().m47896t().getContext();
        }
        Display defaultDisplay = ((WindowManager) context.getSystemService(AtomString.ATOM_EXT_window)).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    /* JADX INFO: renamed from: dt */
    public static String m54952dt(Context context) {
        String language;
        try {
            Locale locale = C8824p.m41062vf(context).getConfiguration().getLocales().get(0);
            language = locale.getLanguage();
            try {
                if (locale.getCountry().equals("TW")) {
                    language = "zhHant";
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            language = "";
        }
        return m54959vf(language);
    }

    /* JADX INFO: renamed from: vf */
    private static String m54959vf(String str) {
        str.hashCode();
        switch (str) {
            case "ar":
                return "aa";
            case "ja":
                return "japan";
            case "ko":
                return "korea";
            case "ms":
                return "my";
            case "zh":
                return AdvanceSetting.CLEAR_NOTIFICATION;
            default:
                return str;
        }
    }
}
