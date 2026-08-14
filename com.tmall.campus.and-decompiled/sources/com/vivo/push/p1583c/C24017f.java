package com.vivo.push.p1583c;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import com.vivo.push.AbstractC24057o;
import com.vivo.push.AbstractRunnableC24052l;
import com.vivo.push.p1582b.C23986j;
import com.vivo.push.sdk.C24061a;
import com.vivo.push.util.C24077o;
import com.vivo.push.util.C24081s;
import java.util.List;

/* JADX INFO: renamed from: com.vivo.push.c.f */
/* JADX INFO: compiled from: OnChangePushStatusReceiveTask.java */
/* JADX INFO: loaded from: classes8.dex */
final class C24017f extends AbstractRunnableC24052l {
    public C24017f(AbstractC24057o abstractC24057o) {
        super(abstractC24057o);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m83446a(Context context) {
        Intent intent = new Intent("com.vivo.pushservice.action.PUSH_SERVICE");
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 576);
        if (listQueryIntentServices == null || listQueryIntentServices.size() <= 0) {
            C24077o.m83632a("OnChangePushStatusTask", "enableService error: can not find push service.");
            return false;
        }
        PackageManager packageManager = context.getPackageManager();
        ComponentName componentName = new ComponentName(context, listQueryIntentServices.get(0).serviceInfo.name);
        if (packageManager.getComponentEnabledSetting(componentName) == 1) {
            C24077o.m83645d("OnChangePushStatusTask", "push service has enabled");
            return false;
        }
        packageManager.setComponentEnabledSetting(componentName, 1, 1);
        C24077o.m83645d("OnChangePushStatusTask", "enableService push service.");
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m83447b(Context context) {
        Intent intent = new Intent("com.vivo.pushservice.action.PUSH_SERVICE");
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 576);
        if (listQueryIntentServices == null || listQueryIntentServices.size() <= 0) {
            C24077o.m83632a("OnChangePushStatusTask", "disableService error: can not find push service.");
            return false;
        }
        PackageManager packageManager = context.getPackageManager();
        ComponentName componentName = new ComponentName(context, listQueryIntentServices.get(0).serviceInfo.name);
        if (packageManager.getComponentEnabledSetting(componentName) == 2) {
            C24077o.m83645d("OnChangePushStatusTask", "push service has disabled");
            return false;
        }
        packageManager.setComponentEnabledSetting(componentName, 2, 1);
        C24077o.m83645d("OnChangePushStatusTask", "disableService push service.");
        return true;
    }

    /* JADX INFO: renamed from: c */
    private static List<ResolveInfo> m83448c(Context context) {
        List<ResolveInfo> listQueryBroadcastReceivers;
        Intent intent = new Intent("com.vivo.pushservice.action.RECEIVE");
        intent.setPackage(context.getPackageName());
        try {
            listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 576);
        } catch (Exception unused) {
            listQueryBroadcastReceivers = null;
        }
        if (listQueryBroadcastReceivers != null && listQueryBroadcastReceivers.size() > 0) {
            return listQueryBroadcastReceivers;
        }
        Intent intent2 = new Intent("com.vivo.pushclient.action.RECEIVE");
        intent2.setPackage(context.getPackageName());
        try {
            return context.getPackageManager().queryBroadcastReceivers(intent2, 576);
        } catch (Exception unused2) {
            return listQueryBroadcastReceivers;
        }
    }

    @Override // com.vivo.push.AbstractRunnableC24052l
    /* JADX INFO: renamed from: a */
    public final void mo83440a(AbstractC24057o abstractC24057o) {
        if (this.f75759a.getPackageName().equals(C24081s.m83657b(this.f75759a))) {
            return;
        }
        C23986j c23986j = (C23986j) abstractC24057o;
        int iM83410d = c23986j.m83410d();
        int iM83411e = c23986j.m83411e();
        C24077o.m83645d("OnChangePushStatusTask", "OnChangePushStatusTask serviceStatus is " + iM83410d + " ; receiverStatus is " + iM83411e);
        if (iM83410d == 2) {
            m83447b(this.f75759a);
        } else if (iM83410d == 1) {
            m83446a(this.f75759a);
        } else if (iM83410d == 0) {
            Context context = this.f75759a;
            Intent intent = new Intent("com.vivo.pushservice.action.PUSH_SERVICE");
            intent.setPackage(context.getPackageName());
            List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 576);
            if (listQueryIntentServices == null || listQueryIntentServices.size() <= 0) {
                C24077o.m83632a("OnChangePushStatusTask", "defaultService error: can not find push service.");
            } else {
                PackageManager packageManager = context.getPackageManager();
                ComponentName componentName = new ComponentName(context, listQueryIntentServices.get(0).serviceInfo.name);
                if (packageManager.getComponentEnabledSetting(componentName) != 0) {
                    packageManager.setComponentEnabledSetting(componentName, 0, 1);
                    C24077o.m83645d("OnChangePushStatusTask", "defaultService push service.");
                } else {
                    C24077o.m83645d("OnChangePushStatusTask", "push service has defaulted");
                }
            }
        }
        if (iM83411e == 2) {
            Context context2 = this.f75759a;
            List<ResolveInfo> listM83448c = m83448c(context2);
            if (listM83448c == null || listM83448c.size() <= 0) {
                C24077o.m83632a("OnChangePushStatusTask", "disableReceiver error: can not find push service.");
            } else {
                String str = listM83448c.get(0).activityInfo.name;
                if (TextUtils.isEmpty(str)) {
                    C24077o.m83645d("OnChangePushStatusTask", "disableReceiver error: className is null. ");
                } else {
                    PackageManager packageManager2 = context2.getPackageManager();
                    ComponentName componentName2 = new ComponentName(context2, str);
                    if (packageManager2.getComponentEnabledSetting(componentName2) != 2) {
                        packageManager2.setComponentEnabledSetting(componentName2, 2, 1);
                        C24077o.m83645d("OnChangePushStatusTask", "push service disableReceiver ");
                    } else {
                        C24077o.m83645d("OnChangePushStatusTask", "push service has disableReceiver ");
                    }
                }
            }
            C24061a.m83574a().m83579b();
            return;
        }
        if (iM83411e == 1) {
            Context context3 = this.f75759a;
            List<ResolveInfo> listM83448c2 = m83448c(context3);
            if (listM83448c2 == null || listM83448c2.size() <= 0) {
                C24077o.m83632a("OnChangePushStatusTask", "enableReceiver error: can not find push service.");
                return;
            }
            String str2 = listM83448c2.get(0).activityInfo.name;
            if (TextUtils.isEmpty(str2)) {
                C24077o.m83645d("OnChangePushStatusTask", "enableReceiver error: className is null. ");
                return;
            }
            PackageManager packageManager3 = context3.getPackageManager();
            ComponentName componentName3 = new ComponentName(context3, str2);
            if (packageManager3.getComponentEnabledSetting(componentName3) != 1) {
                packageManager3.setComponentEnabledSetting(componentName3, 1, 1);
                C24077o.m83645d("OnChangePushStatusTask", "push service enableReceiver ");
                return;
            } else {
                C24077o.m83645d("OnChangePushStatusTask", "push service has enableReceiver ");
                return;
            }
        }
        if (iM83411e == 0) {
            Context context4 = this.f75759a;
            List<ResolveInfo> listM83448c3 = m83448c(context4);
            if (listM83448c3 == null || listM83448c3.size() <= 0) {
                C24077o.m83632a("OnChangePushStatusTask", "defaultReceiver error: can not find push service.");
                return;
            }
            String str3 = listM83448c3.get(0).activityInfo.name;
            if (TextUtils.isEmpty(str3)) {
                C24077o.m83645d("OnChangePushStatusTask", "defaultReceiver error: className is null. ");
                return;
            }
            PackageManager packageManager4 = context4.getPackageManager();
            ComponentName componentName4 = new ComponentName(context4, str3);
            if (packageManager4.getComponentEnabledSetting(componentName4) != 0) {
                packageManager4.setComponentEnabledSetting(componentName4, 0, 1);
                C24077o.m83645d("OnChangePushStatusTask", "push service defaultReceiver ");
            } else {
                C24077o.m83645d("OnChangePushStatusTask", "push service has defaulted");
            }
        }
    }
}
