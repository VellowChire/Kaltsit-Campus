package com.tmall.campus.launcher.lifecycle;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.didi.drouter.api.DRouter;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.launcher.HotSplashActivity;
import com.tmall.campus.launcher.SplashActivity;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1481ad.ubixad.splashad.manager.SplashAdManager;
import com.tmall.campus.p1481ad.ubixad.splashad.track.SplashTracker;
import com.tmall.campus.utils.ActivityStack;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AdHotLaunchLifecycleCallback.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\b\u0010\f\u001a\u00020\u000bH\u0007J\b\u0010\r\u001a\u00020\u000bH\u0007J\b\u0010\u000e\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/launcher/lifecycle/AdHotLaunchLifecycleCallback;", "Landroidx/lifecycle/LifecycleObserver;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "enterBackgroundTime", "", "isReturningFromBackground", "", "isExternalAppRunning", "loadHotStartAd", "", "onAppBackground", "onAppForeground", "showHotStartAd", "campus_launcher_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AdHotLaunchLifecycleCallback implements LifecycleObserver {

    @NotNull
    public final Context context;
    public long enterBackgroundTime;
    public boolean isReturningFromBackground;

    public AdHotLaunchLifecycleCallback(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onAppForeground() {
        showHotStartAd();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onAppBackground() {
        if (isExternalAppRunning()) {
            Log.d("AdManager", "Package name inconsistent with current app, not truly background");
            return;
        }
        Logger.e$default(Logger.INSTANCE, "AdManager", "enter Background", null, 4, null);
        Activity top2 = ActivityStack.INSTANCE.getTop();
        if (top2 == null || !(top2 instanceof LifecycleOwner) || (top2 instanceof SplashActivity) || (top2 instanceof HotSplashActivity) || top2.isDestroyed() || top2.isFinishing()) {
            return;
        }
        CoroutineExtensionsKt.launch$default(top2, Dispatchers.getMain(), (CoroutineStart) null, new AdHotLaunchLifecycleCallback$onAppBackground$1$1(top2, this, null), 2, (Object) null);
    }

    public final boolean isExternalAppRunning() {
        List<ActivityManager.RunningTaskInfo> runningTasks;
        ActivityManager.RunningTaskInfo runningTaskInfo;
        ComponentName componentName;
        try {
            Object systemService = this.context.getSystemService("activity");
            String packageName = null;
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            if (activityManager != null && (runningTasks = activityManager.getRunningTasks(1)) != null && (runningTaskInfo = (ActivityManager.RunningTaskInfo) CollectionsKt___CollectionsKt.firstOrNull((List) runningTasks)) != null && (componentName = runningTaskInfo.topActivity) != null) {
                packageName = componentName.getPackageName();
            }
            return !Intrinsics.areEqual(packageName, this.context.getPackageName());
        } catch (Exception unused) {
            return false;
        }
    }

    public final void loadHotStartAd(Context context) {
        this.enterBackgroundTime = SystemClock.uptimeMillis();
        SplashAdManager.INSTANCE.loadHotSplashAd(context);
        this.isReturningFromBackground = true;
    }

    public final void showHotStartAd() {
        if (this.isReturningFromBackground) {
            SplashAdManager splashAdManager = SplashAdManager.INSTANCE;
            boolean zAdIsValid = splashAdManager.adIsValid();
            Log.e("AdManager", "adIsValid() :" + zAdIsValid + "，timeGap：" + (SystemClock.uptimeMillis() - this.enterBackgroundTime) + "，intervel：" + splashAdManager.getHotLaunchIntervel());
            Activity top2 = ActivityStack.INSTANCE.getTop();
            if (top2 != null) {
                SplashTracker splashTracker = SplashTracker.INSTANCE;
                String[] strArr = new String[1];
                String simpleName = Reflection.getOrCreateKotlinClass(top2.getClass()).getSimpleName();
                if (simpleName == null) {
                    simpleName = "";
                }
                strArr[0] = simpleName;
                splashTracker.reportStackTopName(strArr);
                if ((top2 instanceof LifecycleOwner) && !(top2 instanceof SplashActivity) && !(top2 instanceof HotSplashActivity) && !top2.isDestroyed() && !top2.isFinishing() && zAdIsValid && SystemClock.uptimeMillis() - this.enterBackgroundTime > splashAdManager.getHotLaunchIntervel() * 1000) {
                    DRouter.build("/main/hotSplash").start(top2);
                }
            }
            this.isReturningFromBackground = false;
        }
    }
}
