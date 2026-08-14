package com.byazt.p659sp;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.byazt.p403ha.C8099t;
import com.byazt.p600qa.C9549fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.huawei.hms.common.PackageConstants;

/* JADX INFO: renamed from: com.byazt.sp.y */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 4, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public final class C9983y {
    /* JADX INFO: renamed from: vf */
    public static boolean m48166vf(Context context, String str) {
        return context.getPackageManager().getPackageInfo(str, 128) != null;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m48165vf(Context context) {
        PackageManager packageManager = context.getPackageManager();
        try {
            if (packageManager.getPackageInfo("com.huawei.hwid", 0) == null && packageManager.getPackageInfo("com.huawei.hwid.tv", 0) == null) {
                if (packageManager.getPackageInfo(PackageConstants.SERVICES_PACKAGE_ALL_SCENE, 0) == null) {
                    return false;
                }
            }
            return true;
        } catch (PackageManager.NameNotFoundException | Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m48164vf(@Nullable String str, Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = "TrackerDr";
        }
        new C8099t(new vf(runnable, str), str).start();
    }

    /* JADX INFO: renamed from: com.byazt.sp.y$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 4, MediaPlayer.MEDIA_PLAYER_OPTION_TT_HLS_DRM_TOKEN})
    public static class vf implements Runnable {

        /* JADX INFO: renamed from: a */
        public final String f44904a;

        /* JADX INFO: renamed from: t */
        public final String f44905t = Log.getStackTraceString(new RuntimeException("origin stacktrace"));

        /* JADX INFO: renamed from: vf */
        public final Runnable f44906vf;

        public vf(Runnable runnable, String str) {
            this.f44906vf = runnable;
            this.f44904a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f44906vf.run();
            } catch (Exception e) {
                C9549fo.m45785t("Thread:" + this.f44904a + " exception\n" + this.f44905t, e);
            }
        }
    }
}
