package android.taobao.windvane.util;

import com.ali.alihadeviceevaluator.AliHardware;

/* JADX INFO: loaded from: classes.dex */
public class DeviceUtils {
    public static final Object LOCK = new Object();
    public static volatile Integer sDeviceScore;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public static int getDeviceScore() {
        Integer num;
        if (sDeviceScore == null) {
            synchronized (LOCK) {
                Integer num2 = sDeviceScore;
                ?? r1 = num2;
                if (num2 == null) {
                    r1 = -1;
                    r1 = -1;
                    r1 = -1;
                    try {
                        try {
                            sDeviceScore = Integer.valueOf((int) AliHardware.getDeviceScore());
                        } catch (Throwable th) {
                            if (sDeviceScore == null) {
                                sDeviceScore = Integer.valueOf((int) r1);
                            }
                            throw th;
                        }
                    } catch (Exception e) {
                        TaoLog.m19e("DeviceUtils", "getDeviceScore error: " + e.getMessage());
                        if (sDeviceScore == null) {
                            num = -1;
                        }
                        return sDeviceScore.intValue();
                    }
                    if (sDeviceScore == null) {
                        num = -1;
                        sDeviceScore = num;
                        r1 = num;
                    }
                }
            }
        }
        return sDeviceScore.intValue();
    }
}
