package p007cj.mobile.p013jt.common.utils;

import android.app.ActivityManager;
import android.content.Context;
import java.util.List;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.j1 */
/* JADX INFO: loaded from: classes.dex */
public final class C2325j1 {
    /* JADX INFO: renamed from: a */
    public static int m1518a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m1519a(Context context) {
        String str = context.getApplicationInfo().packageName;
        try {
            List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) context.getSystemService("activity")).getRunningTasks(1);
            if (runningTasks != null && runningTasks.size() > 0 && str.equals(runningTasks.get(0).topActivity.getPackageName())) {
                if (runningTasks.get(0).numActivities > 1) {
                    return true;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
