package com.tmall.campus.p1499ui.util;

import android.os.VibrationEffect;
import android.os.Vibrator;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.utils.AppInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: VibratorUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006J\u0006\u0010\u0007\u001a\u00020\u0004¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/ui/util/VibratorUtil;", "", "()V", "performVibration", "", "duration", "", "thumbUpVibration", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class VibratorUtil {

    @NotNull
    public static final VibratorUtil INSTANCE = new VibratorUtil();

    public static /* synthetic */ void performVibration$default(VibratorUtil vibratorUtil, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 100;
        }
        vibratorUtil.performVibration(j);
    }

    public final void performVibration(long duration) {
        Object systemService = AppInfo.getAppContext().getSystemService("vibrator");
        Vibrator vibrator = systemService instanceof Vibrator ? (Vibrator) systemService : null;
        VibrationEffect vibrationEffectCreateOneShot = VibrationEffect.createOneShot(duration, -1);
        if (vibrator != null) {
            vibrator.vibrate(vibrationEffectCreateOneShot);
        }
    }

    public final void thumbUpVibration() {
        if (ConfigUtils.readBoolConfig("enable_praise_vibration", true)) {
            performVibration(100L);
        }
    }
}
