package com.taobao.update.activitymanager;

import android.app.Activity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class ActivityStackManager {
    public static ActivityStackManager sInstance;
    public List<WeakReference<Activity>> activityList = new ArrayList();

    public static synchronized ActivityStackManager getInstance() {
        try {
            if (sInstance == null) {
                sInstance = new ActivityStackManager();
            }
        } catch (Throwable th) {
            throw th;
        }
        return sInstance;
    }

    public Activity peekTopActivity() {
        List<WeakReference<Activity>> list = this.activityList;
        if (list == null || list.size() <= 0) {
            return null;
        }
        WeakReference<Activity> weakReference = this.activityList.get(r0.size() - 1);
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return weakReference.get();
    }

    public void pushToActivityStack(Activity activity) {
        this.activityList.add(new WeakReference<>(activity));
    }

    public void popFromActivityStack(Activity activity) {
        for (int i = 0; i < this.activityList.size(); i++) {
            WeakReference<Activity> weakReference = this.activityList.get(i);
            if (weakReference != null && weakReference.get() != null && weakReference.get() == activity) {
                this.activityList.remove(weakReference);
            }
        }
    }
}
