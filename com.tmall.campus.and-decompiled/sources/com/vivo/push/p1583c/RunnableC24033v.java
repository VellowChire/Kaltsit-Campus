package com.vivo.push.p1583c;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.vivo.push.util.C24077o;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.vivo.push.c.v */
/* JADX INFO: compiled from: OnNotificationClickTask.java */
/* JADX INFO: loaded from: classes8.dex */
final class RunnableC24033v implements Runnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ Context f75705a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Map f75706b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ C24032u f75707c;

    public RunnableC24033v(C24032u c24032u, Context context, Map map) {
        this.f75707c = c24032u;
        this.f75705a = context;
        this.f75706b = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String packageName = this.f75705a.getPackageName();
        try {
            List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) this.f75705a.getSystemService("activity")).getRunningTasks(100);
            if (runningTasks != null) {
                Iterator<ActivityManager.RunningTaskInfo> it = runningTasks.iterator();
                while (it.hasNext()) {
                    ComponentName componentName = it.next().topActivity;
                    if (componentName.getPackageName().equals(packageName)) {
                        C24077o.m83645d("OnNotificationClickTask", "topClassName=" + componentName.getClassName());
                        Intent intent = new Intent();
                        intent.setComponent(componentName);
                        intent.setFlags(335544320);
                        C24032u.m83471b(intent, this.f75706b);
                        this.f75705a.startActivity(intent);
                        return;
                    }
                }
            }
        } catch (Exception e) {
            C24077o.m83633a("OnNotificationClickTask", "start recentIntent is error", e);
        }
        Intent launchIntentForPackage = this.f75705a.getPackageManager().getLaunchIntentForPackage(this.f75705a.getPackageName());
        if (launchIntentForPackage == null) {
            C24077o.m83632a("OnNotificationClickTask", "LaunchIntent is null");
            return;
        }
        launchIntentForPackage.setFlags(268435456);
        C24032u.m83471b(launchIntentForPackage, this.f75706b);
        this.f75705a.startActivity(launchIntentForPackage);
    }
}
