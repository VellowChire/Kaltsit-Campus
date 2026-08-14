package p007cj.mobile.utils;

import android.util.Log;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;

/* JADX INFO: loaded from: classes.dex */
public class LogUtils {
    public static void logI(String str, String str2) {
        if (Common.isLogService) {
            Log.i("ly_ad", str + InternalFrame.f52494ID + str2);
        }
    }

    public static void logV(String str, String str2) {
        if (Common.isLogService && Common.isDebug) {
            Log.v("ly_ad", str + InternalFrame.f52494ID + str2);
        }
    }
}
