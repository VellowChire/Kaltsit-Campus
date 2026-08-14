package com.byazt.p441in;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.in.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_GET_CACHE_TIMESTAMP, 73})
public class C8382i {

    /* JADX INFO: renamed from: vf */
    public static volatile boolean f36888vf = false;

    /* JADX INFO: renamed from: vf */
    public static void m38367vf(Context context) {
        if (f36888vf || context == null) {
            return;
        }
        m38363a(context);
        m38366t(context);
        m38364dt(context);
        m38365i(context);
        f36888vf = true;
    }

    /* JADX INFO: renamed from: a */
    private static void m38363a(Context context) {
        boolean booleanExtra = true;
        double intExtra = -0.1d;
        try {
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver != null) {
                booleanExtra = intentRegisterReceiver.getBooleanExtra("present", false);
                intExtra = ((double) intentRegisterReceiver.getIntExtra("temperature", -1)) / 10.0d;
            }
        } catch (Throwable unused) {
        }
        C8386w.m38399vf(1006, new Object[]{Boolean.valueOf(booleanExtra), Double.valueOf(intExtra)});
    }

    /* JADX INFO: renamed from: t */
    private static void m38366t(Context context) {
        int i;
        int i2;
        CameraManager cameraManager = (CameraManager) context.getSystemService("camera");
        if (cameraManager != null) {
            try {
                i = 0;
                i2 = 0;
                for (String str : cameraManager.getCameraIdList()) {
                    int iIntValue = ((Integer) cameraManager.getCameraCharacteristics(str).get(CameraCharacteristics.LENS_FACING)).intValue();
                    if (iIntValue == 0) {
                        i++;
                    } else if (iIntValue == 1) {
                        i2++;
                    }
                }
            } catch (Throwable unused) {
                i = -1;
                i2 = i;
            }
            C8386w.m38399vf(1007, new Object[]{Integer.valueOf(Build.VERSION.SDK_INT), Integer.valueOf(i), Integer.valueOf(i2)});
        }
        i = -2;
        i2 = i;
        C8386w.m38399vf(1007, new Object[]{Integer.valueOf(Build.VERSION.SDK_INT), Integer.valueOf(i), Integer.valueOf(i2)});
    }

    /* JADX INFO: renamed from: dt */
    private static void m38364dt(Context context) {
        int i;
        Configuration configuration = context.getResources().getConfiguration();
        boolean z = true;
        if (configuration != null && ((i = configuration.touchscreen) == 1 || i == 0)) {
            z = false;
        }
        C8386w.m38399vf(1008, new Object[]{Boolean.valueOf(z)});
    }

    /* JADX INFO: renamed from: i */
    private static void m38365i(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        C8386w.m38399vf(1009, new Object[]{Integer.valueOf(telephonyManager != null ? telephonyManager.getSimState() : -1)});
    }
}
