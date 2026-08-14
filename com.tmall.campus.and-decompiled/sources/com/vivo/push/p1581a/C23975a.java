package com.vivo.push.p1581a;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.text.TextUtils;
import com.vivo.push.AbstractC24057o;
import com.vivo.push.C23974a;
import com.vivo.push.ServiceConnectionC23976b;
import com.vivo.push.util.C24063a;
import com.vivo.push.util.C24077o;
import com.vivo.push.util.C24081s;
import java.util.List;

/* JADX INFO: renamed from: com.vivo.push.a.a */
/* JADX INFO: compiled from: CommandBridge.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C23975a {
    /* JADX INFO: renamed from: a */
    public static void m83383a(Context context, String str, AbstractC24057o abstractC24057o) {
        boolean zMo83436c = abstractC24057o.mo83436c();
        ServiceConnectionC23976b serviceConnectionC23976bM83385a = ServiceConnectionC23976b.m83385a(context, zMo83436c ? "com.vivo.vms.upstageservice" : "com.vivo.vms.aidlservice");
        boolean zM83395a = serviceConnectionC23976bM83385a.m83395a();
        if (TextUtils.isEmpty(abstractC24057o.m83562a())) {
            abstractC24057o.m83565a(context.getPackageName());
        }
        if (zM83395a && !"com.vivo.pushservice".equals(context.getPackageName())) {
            C23974a c23974a = new C23974a(abstractC24057o.m83562a(), str, new Bundle());
            abstractC24057o.m83564a(c23974a);
            if (serviceConnectionC23976bM83385a.m83396a(c23974a.m83376b())) {
                return;
            }
            C24077o.m83639b("CommandBridge", "send command error by aidl");
            C24077o.m83644c(context, "send command error by aidl");
        }
        Intent intent = new Intent("com.vivo.pushservice.action.METHOD");
        intent.setPackage(str);
        intent.setClassName(str, zMo83436c ? "com.vivo.push.sdk.service.UpstageService" : "com.vivo.push.sdk.service.PushService");
        abstractC24057o.m83563a(intent);
        try {
            m83381a(context, intent);
        } catch (Exception e) {
            C24077o.m83633a("CommandBridge", "CommandBridge startService exception: ", e);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m83381a(Context context, Intent intent) throws Exception {
        if (context == null) {
            C24077o.m83645d("CommandBridge", "enter startService context is null");
            throw new Exception("context is null");
        }
        try {
            context.startService(intent);
        } catch (Exception e) {
            C24077o.m83633a("CommandBridge", "start service error", e);
            intent.setComponent(null);
            context.sendBroadcast(intent);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m83382a(Context context, AbstractC24057o abstractC24057o, String str) {
        try {
            boolean zM83661d = C24081s.m83661d(context, str);
            String str2 = zM83661d ? "com.vivo.pushservice.action.RECEIVE" : "com.vivo.pushclient.action.RECEIVE";
            if (TextUtils.isEmpty(str)) {
                C24077o.m83644c(context, "消息接受者包名为空！");
                throw new Exception("消息接受者包名为空！");
            }
            if (zM83661d || m83384a(context, str2, str)) {
                if (TextUtils.isEmpty(abstractC24057o.m83562a())) {
                    abstractC24057o.m83565a(context.getPackageName());
                }
                Intent intent = new Intent();
                intent.setFlags(1048576);
                if (!TextUtils.isEmpty(str2)) {
                    intent.setAction(str2);
                }
                intent.setPackage(str);
                intent.setClassName(str, zM83661d ? "com.vivo.push.sdk.service.CommandService" : "com.vivo.push.sdk.service.CommandClientService");
                intent.putExtra("security_avoid_pull", C24063a.m83582a(context).m83585a("com.vivo.pushservice"));
                abstractC24057o.m83567b(intent);
                intent.putExtra("command_type", "reflect_receiver");
                m83381a(context, intent);
            }
        } catch (Exception e) {
            C24077o.m83633a("CommandBridge", "CommandBridge sendCommandToClient exception", e);
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m83384a(Context context, String str, String str2) {
        Intent intent = new Intent(str);
        intent.setPackage(str2);
        try {
            List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 576);
            if (listQueryBroadcastReceivers != null && listQueryBroadcastReceivers.size() > 0) {
                return true;
            }
            C24077o.m83639b("CommandBridge", "action check error：action>>" + str + ";pkgname>>" + str2);
            return false;
        } catch (Exception unused) {
            C24077o.m83639b("CommandBridge", "queryBroadcastReceivers error");
            return false;
        }
    }
}
