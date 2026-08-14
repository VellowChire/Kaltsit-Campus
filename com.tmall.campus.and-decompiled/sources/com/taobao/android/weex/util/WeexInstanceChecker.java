package com.taobao.android.weex.util;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex.WeexInstanceInternalMode;
import com.taobao.android.weex_framework.MUSEnvironment;
import com.taobao.android.weex_framework.util.MUSLog;
import com.taobao.android.weex_framework.util.MUSThreadUtil;
import com.taobao.android.weex_framework.util.RunnableEx;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexInstanceChecker {
    private static final String TAG = "CHECKER";
    private final boolean mEnabled;
    private final List<InstanceRecord> mInstanceRecords;
    private final WeakHashMap<Activity, ActivityRecord> mMaps;

    public static class ActivityRecord {
        public LifecycleStatus mActivityStatus = LifecycleStatus.RESUMED;
        public final Map<WeexInstanceImpl, LifecycleStatus> mInstances = new HashMap();
    }

    public static class Holder {
        public static final WeexInstanceChecker INST = new WeexInstanceChecker();
    }

    public enum LifecycleStatus {
        STARTED,
        RESUMED,
        PAUSED,
        STOPPED
    }

    public static class InstanceRecord {
        public int mCount;
        public final Set<WeexInstanceImpl> mInstances = new HashSet();
        WeexInstanceInternalMode mMode;

        public InstanceRecord(WeexInstanceInternalMode weexInstanceInternalMode) {
            this.mMode = weexInstanceInternalMode;
        }
    }

    private WeexInstanceChecker() {
        this.mMaps = new WeakHashMap<>();
        this.mInstanceRecords = new ArrayList();
        if (MUSEnvironment.isDebuggable()) {
            this.mEnabled = true;
            init(MUSEnvironment.getApplication());
        } else {
            this.mEnabled = false;
        }
    }

    public static WeexInstanceChecker getInstance() {
        return Holder.INST;
    }

    private void init(Application application) {
        for (WeexInstanceInternalMode weexInstanceInternalMode : WeexInstanceInternalMode.values()) {
            this.mInstanceRecords.add(new InstanceRecord(weexInstanceInternalMode));
        }
        application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.taobao.android.weex.util.WeexInstanceChecker.1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
                WeexInstanceChecker.this.ensureActivity(activity).mActivityStatus = LifecycleStatus.STARTED;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                WeexInstanceChecker.this.ensureActivity(activity).mActivityStatus = LifecycleStatus.RESUMED;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
                WeexInstanceChecker.this.ensureActivity(activity).mActivityStatus = LifecycleStatus.PAUSED;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(final Activity activity) {
                WeexInstanceChecker.this.ensureActivity(activity).mActivityStatus = LifecycleStatus.STOPPED;
                MUSThreadUtil.postMainThread(new RunnableEx() { // from class: com.taobao.android.weex.util.WeexInstanceChecker.1.1
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WeexInstanceChecker.this.onActivityStopped(activity);
                    }
                });
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(final Activity activity) {
                MUSThreadUtil.postMainThreadDelay(new RunnableEx() { // from class: com.taobao.android.weex.util.WeexInstanceChecker.1.2
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WeexInstanceChecker.this.onActivityDestroyed(activity);
                        WeexInstanceChecker.this.mMaps.remove(activity);
                    }
                }, 2000);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ActivityRecord ensureActivity(Activity activity) {
        ActivityRecord activityRecord = this.mMaps.get(activity);
        if (activityRecord != null) {
            return activityRecord;
        }
        ActivityRecord activityRecord2 = new ActivityRecord();
        this.mMaps.put(activity, activityRecord2);
        return activityRecord2;
    }

    @Nullable
    @MainThread
    public Activity anyActivityWithWindow() {
        if (!this.mEnabled) {
            return null;
        }
        if (!MUSThreadUtil.isMainThread()) {
            WeexUtils.ASSERT(false, "WeexDebug包检测, anyActivity必须在主线程");
        }
        for (Activity activity : this.mMaps.keySet()) {
            if (activity != null && activity.hasWindowFocus() && !activity.isFinishing() && activity.getWindow() != null) {
                return activity;
            }
        }
        return null;
    }

    public void onInstanceCreated(WeexInstanceImpl weexInstanceImpl, boolean z) {
        if (this.mEnabled) {
            synchronized (this) {
                if (!z) {
                    try {
                        if (!MUSThreadUtil.isMainThread()) {
                            WeexUtils.ASSERT(false, "WeexDebug包检测, Instance创建必须在主线程");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                InstanceRecord instanceRecord = this.mInstanceRecords.get(weexInstanceImpl.getMode().ordinal());
                instanceRecord.mCount++;
                instanceRecord.mInstances.add(weexInstanceImpl);
                checkInstanceRecord();
                Context context = weexInstanceImpl.getContext();
                if (context instanceof Activity) {
                    ensureActivity((Activity) context).mInstances.put(weexInstanceImpl, LifecycleStatus.RESUMED);
                }
            }
        }
    }

    private void checkInstanceRecord() {
        boolean z = false;
        for (InstanceRecord instanceRecord : this.mInstanceRecords) {
            if (instanceRecord.mMode == WeexInstanceInternalMode.MUS) {
                if (instanceRecord.mCount >= 100) {
                    z = true;
                }
            } else if (instanceRecord.mCount >= 20) {
                z = true;
            }
        }
        if (z) {
            MUSLog.makeToast("Weex存活实例数量过多, 检查log查看数量");
            MUSLog.m78525e(TAG, "All Weex Instance:");
            for (InstanceRecord instanceRecord2 : this.mInstanceRecords) {
                MUSLog.m78525e(TAG, "  Type " + instanceRecord2.mMode + " count: " + instanceRecord2.mCount);
                Iterator<WeexInstanceImpl> it = instanceRecord2.mInstances.iterator();
                while (it.hasNext()) {
                    MUSLog.m78525e(TAG, "    " + it.next());
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onInstanceResetContext(Context context, Context context2, WeexInstanceImpl weexInstanceImpl) {
        LifecycleStatus lifecycleStatusRemove;
        if (this.mEnabled) {
            synchronized (this) {
                try {
                    LifecycleStatus lifecycleStatus = LifecycleStatus.RESUMED;
                    if (context instanceof Activity) {
                        ActivityRecord activityRecord = this.mMaps.get((Activity) context);
                        lifecycleStatusRemove = activityRecord != null ? activityRecord.mInstances.remove(weexInstanceImpl) : lifecycleStatus;
                    }
                    if (lifecycleStatusRemove != null) {
                        lifecycleStatus = lifecycleStatusRemove;
                    }
                    if (context2 instanceof Activity) {
                        ensureActivity((Activity) context2).mInstances.put(weexInstanceImpl, lifecycleStatus);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void onInstanceDestroy(WeexInstanceImpl weexInstanceImpl) {
        if (this.mEnabled) {
            if (!MUSThreadUtil.isMainThread()) {
                WeexUtils.ASSERT(false, "WeexDebug包检测, Instance.Destroy必须在主线程");
            }
            synchronized (this) {
                try {
                    r0.mCount--;
                    this.mInstanceRecords.get(weexInstanceImpl.getMode().ordinal()).mInstances.remove(weexInstanceImpl);
                    Context context = weexInstanceImpl.getContext();
                    if (context instanceof Activity) {
                        ActivityRecord activityRecord = this.mMaps.get((Activity) context);
                        if (activityRecord == null) {
                            return;
                        }
                        activityRecord.mInstances.remove(weexInstanceImpl);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private void instanceToLifecycle(WeexInstanceImpl weexInstanceImpl, LifecycleStatus lifecycleStatus) {
        if (this.mEnabled) {
            synchronized (this) {
                try {
                    Context context = weexInstanceImpl.getContext();
                    if (context instanceof Activity) {
                        ActivityRecord activityRecord = this.mMaps.get((Activity) context);
                        if (activityRecord == null) {
                            return;
                        }
                        activityRecord.mInstances.put(weexInstanceImpl, lifecycleStatus);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void onInstanceActivityStart(WeexInstanceImpl weexInstanceImpl) {
        instanceToLifecycle(weexInstanceImpl, LifecycleStatus.STARTED);
    }

    public void onInstanceActivityResume(WeexInstanceImpl weexInstanceImpl) {
        instanceToLifecycle(weexInstanceImpl, LifecycleStatus.RESUMED);
    }

    public void onInstanceActivityPause(WeexInstanceImpl weexInstanceImpl) {
        instanceToLifecycle(weexInstanceImpl, LifecycleStatus.PAUSED);
    }

    public void onInstanceActivityStop(WeexInstanceImpl weexInstanceImpl) {
        instanceToLifecycle(weexInstanceImpl, LifecycleStatus.STOPPED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void onActivityStopped(Activity activity) {
        try {
            ActivityRecord activityRecord = this.mMaps.get(activity);
            if (activityRecord != null && !activityRecord.mInstances.isEmpty()) {
                if (activityRecord.mActivityStatus != LifecycleStatus.STOPPED) {
                    return;
                }
                boolean z = false;
                for (Map.Entry<WeexInstanceImpl, LifecycleStatus> entry : activityRecord.mInstances.entrySet()) {
                    if (entry.getValue() == LifecycleStatus.STOPPED || entry.getValue() == LifecycleStatus.PAUSED) {
                        break;
                    }
                    WeexInstanceImpl key = entry.getKey();
                    if (!key.getRootView().isAttachedToWindow()) {
                        break;
                    }
                    if (!z) {
                        MUSLog.makeToast("Weex实例没有调用ActivityPause/Stop, vsync未停止");
                        z = true;
                    }
                    key.reportTaskLog("Weex实例没有调用ActivityPause/Stop, vsync未停止");
                    MUSLog.m78525e(TAG, "Weex实例没有调用ActivityPause/Stop, Activity: " + activity.toString() + ", 实例: " + key);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void onActivityDestroyed(Activity activity) {
        ActivityRecord activityRecord = this.mMaps.get(activity);
        if (activityRecord != null && !activityRecord.mInstances.isEmpty()) {
            MUSLog.makeToast("Leak: Weex实例泄露, Activity销毁后没有析构实例, 看log详细信息");
            Iterator<WeexInstanceImpl> it = activityRecord.mInstances.keySet().iterator();
            while (it.hasNext()) {
                MUSLog.m78525e(TAG, "Instance leak内存泄露, Activity Destroy以后Instance没有Destroy, Activity: " + activity.toString() + ", 实例: " + it.next());
            }
        }
    }
}
