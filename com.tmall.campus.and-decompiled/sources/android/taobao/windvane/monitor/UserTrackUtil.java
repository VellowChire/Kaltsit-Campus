package android.taobao.windvane.monitor;

import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.util.TaoLog;
import android.text.TextUtils;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class UserTrackUtil {
    public static Method utCommitEvent;
    public static Method utCommitEventWithArgs;

    public static void commitEvent(int i, String str, String str2, String str3) {
        if (utCommitEvent == null || WVCommonConfig.commonConfig.monitorStatus == 0) {
            return;
        }
        try {
            if (TaoLog.getLogStatus()) {
                TaoLog.m17d("UserTrackUtil", "commitEvent: " + i + "||" + str + "||" + str2 + "||" + str3);
            }
            utCommitEvent.invoke(null, Integer.valueOf(i), str, str2, str3);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void commitEvent(int i, String str, String str2, String str3, String[] strArr) {
        if (utCommitEventWithArgs == null || WVCommonConfig.commonConfig.monitorStatus == 0) {
            return;
        }
        try {
            if (TaoLog.getLogStatus()) {
                TaoLog.m17d("UserTrackUtil", "commitEvent: " + i + "||" + str + "||" + str2 + "||" + str3 + ((Object) TextUtils.concat(strArr)));
            }
            utCommitEventWithArgs.invoke(null, Integer.valueOf(i), str, str2, str3, strArr);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
