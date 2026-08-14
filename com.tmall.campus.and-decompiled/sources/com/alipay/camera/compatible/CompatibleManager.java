package com.alipay.camera.compatible;

import android.hardware.Camera;
import android.os.Build;
import android.text.TextUtils;
import com.alipay.camera.compatible.oppo.OppoCompatibleSupplements;
import com.alipay.camera.compatible.p045mi.MiCompatibleSupplements;
import com.alipay.camera.compatible.vivo.VivoCompatibleSupplements;

/* JADX INFO: loaded from: classes2.dex */
public class CompatibleManager {
    public static final String TAG = "CompatibleManager";
    private static boolean sEnable;
    public static boolean sOpenZsl;

    public static void setEnable(boolean z) {
        sEnable = z;
    }

    public static void composeCompatibleParameters(Camera.Parameters parameters) {
        BaseCompatibleSupplements oppoCompatibleSupplements;
        if (!sEnable) {
            sOpenZsl = false;
            return;
        }
        String str = Build.MANUFACTURER;
        if (TextUtils.equals(str, "Xiaomi")) {
            oppoCompatibleSupplements = new MiCompatibleSupplements(parameters);
        } else if (TextUtils.equals(str, "vivo")) {
            oppoCompatibleSupplements = new VivoCompatibleSupplements(parameters);
        } else {
            oppoCompatibleSupplements = TextUtils.equals(str, "OPPO") ? new OppoCompatibleSupplements(parameters) : null;
        }
        if (oppoCompatibleSupplements != null) {
            oppoCompatibleSupplements.adjustZsl();
            sOpenZsl = oppoCompatibleSupplements.getWhetherOpenZsl();
        } else {
            sOpenZsl = false;
        }
    }
}
