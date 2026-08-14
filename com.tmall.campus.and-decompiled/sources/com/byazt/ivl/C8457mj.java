package com.byazt.ivl;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ProgressBar;
import com.autonavi.amap.mapcore.AMapEngineUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

/* JADX INFO: renamed from: com.byazt.ivl.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FLV_ABR, 120})
public class C8457mj {
    /* JADX INFO: renamed from: vf */
    public static void m38677vf(ProgressBar progressBar, Drawable drawable) {
        m38678vf(progressBar, "mIndeterminateOnly", Boolean.FALSE);
        progressBar.setIndeterminate(false);
        progressBar.setProgressDrawable(drawable);
        progressBar.setIndeterminateDrawable(null);
    }

    /* JADX INFO: renamed from: vf */
    private static void m38678vf(Object obj, String str, Object obj2) {
        try {
            Field fieldM38674vf = m38674vf(obj, str);
            if (fieldM38674vf == null) {
                throw new IllegalArgumentException("Could not find field [" + str + "] on target [" + obj + "]");
            }
            m38679vf(fieldM38674vf);
            fieldM38674vf.set(obj, obj2);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    private static Field m38674vf(Object obj, String str) {
        return m38673vf((Class) obj.getClass(), str);
    }

    /* JADX INFO: renamed from: vf */
    private static Field m38673vf(Class cls, String str) {
        while (cls != Object.class) {
            try {
                return cls.getDeclaredField(str);
            } catch (NoSuchFieldException unused) {
                cls = cls.getSuperclass();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    private static void m38679vf(Field field) {
        if (Modifier.isPublic(field.getModifiers()) && Modifier.isPublic(field.getDeclaringClass().getModifiers())) {
            return;
        }
        field.setAccessible(true);
    }

    /* JADX INFO: renamed from: vf */
    public static void m38676vf(AlertDialog alertDialog) {
        Window window;
        if (alertDialog == null || (window = alertDialog.getWindow()) == null) {
            return;
        }
        window.setBackgroundDrawable(new ColorDrawable(0));
        alertDialog.requestWindowFeature(1);
        window.setDimAmount(0.5f);
    }

    /* JADX INFO: renamed from: a */
    public static void m38672a(AlertDialog alertDialog) {
        Window window;
        if (alertDialog == null || (window = alertDialog.getWindow()) == null) {
            return;
        }
        window.setFlags(1024, 1024);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setLayout(-1, -1);
        window.clearFlags(2);
        alertDialog.setCanceledOnTouchOutside(true);
    }

    /* JADX INFO: renamed from: vf */
    public static void m38675vf(Activity activity) {
        Window window;
        if (activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        activity.requestWindowFeature(1);
        window.clearFlags(TTAdConstant.KEY_CLICK_AREA);
        window.clearFlags(AMapEngineUtils.HALF_MAX_P20_WIDTH);
        window.setBackgroundDrawable(new ColorDrawable(-1));
        window.setStatusBarColor(-16777216);
        window.clearFlags(TTAdConstant.KEY_CLICK_AREA);
    }

    /* JADX INFO: renamed from: a */
    public static void m38671a(Activity activity) {
        Window window;
        if (activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        activity.requestWindowFeature(1);
        window.clearFlags(TTAdConstant.KEY_CLICK_AREA);
        window.clearFlags(AMapEngineUtils.HALF_MAX_P20_WIDTH);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.type = 2;
        window.setAttributes(attributes);
        window.setStatusBarColor(Color.parseColor("#000000"));
        window.clearFlags(TTAdConstant.KEY_CLICK_AREA);
        window.setWindowAnimations(0);
        window.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#88000000")));
    }
}
