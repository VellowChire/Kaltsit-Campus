package com.vivo.push.p1583c;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import com.vivo.push.AbstractC24057o;
import com.vivo.push.AbstractRunnableC24052l;
import com.vivo.push.C24045e;
import com.vivo.push.cache.ClientConfigManagerImpl;
import com.vivo.push.model.C24055b;
import com.vivo.push.p1581a.C23975a;
import com.vivo.push.p1582b.C23979c;
import com.vivo.push.p1582b.C23981e;
import com.vivo.push.p1582b.C23999w;
import com.vivo.push.util.C24064b;
import com.vivo.push.util.C24077o;
import com.vivo.push.util.C24080r;
import com.vivo.push.util.C24081s;
import java.util.List;

/* JADX INFO: renamed from: com.vivo.push.c.ag */
/* JADX INFO: compiled from: SendCommandTask.java */
/* JADX INFO: loaded from: classes8.dex */
final class C24011ag extends AbstractRunnableC24052l {
    public C24011ag(AbstractC24057o abstractC24057o) {
        super(abstractC24057o);
    }

    @Override // com.vivo.push.AbstractRunnableC24052l
    /* JADX INFO: renamed from: a */
    public final void mo83440a(AbstractC24057o abstractC24057o) {
        Context context = this.f75759a;
        if (context == null) {
            C24077o.m83645d("SendCommandTask", "SendCommandTask " + abstractC24057o + " ; mContext is Null");
            return;
        }
        if (abstractC24057o == null) {
            C24077o.m83645d("SendCommandTask", "SendCommandTask pushCommand is Null");
            return;
        }
        C24055b c24055bM83652a = C24081s.m83652a(context);
        int iM83566b = abstractC24057o.m83566b();
        if (iM83566b != 0) {
            if (iM83566b != 2009) {
                if (iM83566b == 2011) {
                    C24077o.m83637a(ClientConfigManagerImpl.getInstance(this.f75759a).isDebug(((C23999w) abstractC24057o).m83437d()));
                } else {
                    switch (iM83566b) {
                        case 2002:
                        case 2003:
                        case 2004:
                        case 2005:
                            if (c24055bM83652a == null || c24055bM83652a.m83559c()) {
                                C24045e.m83498a().m83517a(((C23979c) abstractC24057o).m83406h(), 1005);
                            } else {
                                C23979c c23979c = (C23979c) abstractC24057o;
                                int iM83651a = C24080r.m83651a(c23979c);
                                if (iM83651a != 0) {
                                    C24045e.m83498a().m83517a(c23979c.m83406h(), iM83651a);
                                    return;
                                }
                            }
                            break;
                    }
                }
            } else {
                C24077o.m83637a(ClientConfigManagerImpl.getInstance(this.f75759a).isDebug());
                if (C24077o.m83638a()) {
                    C24045e.m83498a().m83536i();
                    C24064b c24064b = new C24064b();
                    c24064b.m83592a(this.f75759a, "com.vivo.push_preferences.hybridapptoken_v1");
                    c24064b.m83591a();
                    C24064b c24064b2 = new C24064b();
                    c24064b2.m83592a(this.f75759a, "com.vivo.push_preferences.appconfig_v1");
                    c24064b2.m83591a();
                    if (!C24045e.m83498a().m83532e()) {
                        ClientConfigManagerImpl.getInstance(this.f75759a).clearPush();
                    }
                }
            }
        } else if (C24045e.m83498a().m83532e()) {
            Context context2 = this.f75759a;
            Intent intent = new Intent();
            intent.setPackage(context2.getPackageName());
            intent.setClassName(context2.getPackageName(), "com.vivo.push.sdk.service.CommandService");
            List<ResolveInfo> listQueryIntentServices = context2.getPackageManager().queryIntentServices(intent, 128);
            if (listQueryIntentServices == null || listQueryIntentServices.size() <= 0) {
                C24077o.m83645d("ModuleUtil", "disableDeprecatedService is null");
            } else {
                PackageManager packageManager = context2.getPackageManager();
                ComponentName componentName = new ComponentName(context2, listQueryIntentServices.get(0).serviceInfo.name);
                if (packageManager.getComponentEnabledSetting(componentName) != 2) {
                    packageManager.setComponentEnabledSetting(componentName, 2, 1);
                }
            }
            Context context3 = this.f75759a;
            Intent intent2 = new Intent();
            intent2.setPackage(context3.getPackageName());
            intent2.setClassName(context3.getPackageName(), "com.vivo.push.sdk.service.LinkProxyActivity");
            List<ResolveInfo> listQueryIntentActivities = context3.getPackageManager().queryIntentActivities(intent2, 128);
            if (listQueryIntentActivities == null || listQueryIntentActivities.size() <= 0) {
                C24077o.m83645d("ModuleUtil", "disableDeprecatedActivity is null");
            } else {
                PackageManager packageManager2 = context3.getPackageManager();
                ComponentName componentName2 = new ComponentName(context3, listQueryIntentActivities.get(0).activityInfo.name);
                if (packageManager2.getComponentEnabledSetting(componentName2) != 2) {
                    packageManager2.setComponentEnabledSetting(componentName2, 2, 1);
                }
            }
        }
        if (c24055bM83652a == null) {
            C24077o.m83645d("SendCommandTask", "SendCommandTask " + abstractC24057o + " ; pushPkgInfo is Null");
            return;
        }
        String strM83552a = c24055bM83652a.m83552a();
        if (c24055bM83652a.m83559c()) {
            C24045e.m83498a().m83517a(((C23979c) abstractC24057o).m83406h(), 1004);
            abstractC24057o = new C23981e();
            C24077o.m83645d("SendCommandTask", "SendCommandTask " + abstractC24057o + " ; pkgName is InBlackList ");
        }
        C23975a.m83383a(this.f75759a, strM83552a, abstractC24057o);
    }
}
