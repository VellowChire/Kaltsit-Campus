package com.tmall.campus.launcher;

import android.app.Activity;
import android.app.Application;
import android.os.SystemClock;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.base.IPageTracker;
import com.tmall.campus.utils.ActivityLifecycleCallbacks;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ActivityPageLogger.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/launcher/ActivityPageLogger;", "", "Landroid/app/Application;", "application", "", "reportPageConstTime", "(Landroid/app/Application;)V", "", "startTime", "J", "<init>", "()V", "campus_launcher_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class ActivityPageLogger {

    @NotNull
    public static final ActivityPageLogger INSTANCE = new ActivityPageLogger();
    public static long startTime;

    public final void reportPageConstTime(@NotNull Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        application.registerActivityLifecycleCallbacks(new ActivityLifecycleCallbacks() { // from class: com.tmall.campus.launcher.ActivityPageLogger.reportPageConstTime.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.tmall.campus.utils.ActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(@NotNull Activity activity) {
                String trackPageName;
                Intrinsics.checkNotNullParameter(activity, "activity");
                ActivityPageLogger activityPageLogger = ActivityPageLogger.INSTANCE;
                ActivityPageLogger.startTime = SystemClock.uptimeMillis();
                IPageTracker iPageTracker = activity instanceof IPageTracker ? (IPageTracker) activity : null;
                if (iPageTracker == null || (trackPageName = iPageTracker.getTrackPageName()) == null || trackPageName.length() == 0) {
                    return;
                }
                String[] strArr = new String[2];
                strArr[0] = trackPageName;
                String trackPageExtParams = iPageTracker.getTrackPageExtParams();
                if (trackPageExtParams == null) {
                    trackPageExtParams = "";
                }
                strArr[1] = trackPageExtParams;
                Logger.info(UTDataCollectorNodeColumn.PAGE, "enter", strArr);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.tmall.campus.utils.ActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(@NotNull Activity activity) {
                String trackPageName;
                Intrinsics.checkNotNullParameter(activity, "activity");
                long jUptimeMillis = SystemClock.uptimeMillis() - ActivityPageLogger.startTime;
                IPageTracker iPageTracker = activity instanceof IPageTracker ? (IPageTracker) activity : null;
                if (iPageTracker == null || (trackPageName = iPageTracker.getTrackPageName()) == null || trackPageName.length() == 0) {
                    return;
                }
                Logger.info(UTDataCollectorNodeColumn.PAGE, "leave", trackPageName, String.valueOf(jUptimeMillis));
            }
        });
    }
}
