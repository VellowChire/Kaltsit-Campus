package com.meizu.cloud.pushsdk;

import android.app.IntentService;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Process;
import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.handler.p1204a.p1207c.C16664b;
import com.meizu.cloud.pushsdk.p1182b.p1184b.C16567a;
import com.meizu.cloud.pushsdk.p1182b.p1184b.C16570d;
import com.meizu.cloud.pushsdk.p1195d.C16625a;
import com.meizu.cloud.pushsdk.util.C16737d;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class NotificationService extends IntentService {
    public NotificationService() {
        super("NotificationService");
    }

    /* JADX INFO: renamed from: a */
    public String m72324a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        Intent intent = new Intent(str2);
        intent.setPackage(str);
        List<ResolveInfo> listQueryBroadcastReceivers = getPackageManager().queryBroadcastReceivers(intent, 0);
        if (listQueryBroadcastReceivers == null || listQueryBroadcastReceivers.size() <= 0) {
            return null;
        }
        return listQueryBroadcastReceivers.get(0).activityInfo.name;
    }

    /* JADX INFO: renamed from: a */
    public void m72325a(Intent intent) {
        String strM72324a = m72324a(getPackageName(), intent.getAction());
        if (TextUtils.isEmpty(strM72324a)) {
            C16737d.m73368a(this, intent, "reflectReceiver sendbroadcast", 2005);
            DebugLogger.m72307i("NotificationService", " reflectReceiver error: receiver for: " + intent.getAction() + " not found, package: " + getPackageName());
            intent.setPackage(getPackageName());
            sendBroadcast(intent);
            return;
        }
        try {
            C16737d.m73368a(this, intent, "reflectReceiver startservice", 2003);
            intent.setClassName(getPackageName(), strM72324a);
            C16570d c16570dM72414a = C16567a.m72410a(strM72324a).m72411a((Class<?>[]) null).m72414a(null);
            if (!c16570dM72414a.f61565a || c16570dM72414a.f61566b == 0) {
                return;
            }
            DebugLogger.m72307i("NotificationService", "Reflect MzPushReceiver true");
            C16567a.m72409a(c16570dM72414a.f61566b).m72412a("onReceive", Context.class, Intent.class).m72415a(c16570dM72414a.f61566b, getApplicationContext(), intent);
        } catch (Exception e) {
            DebugLogger.m72307i("NotificationService", "reflect e: " + e);
            C16737d.m73368a(this, intent, e.getMessage(), 2004);
        }
    }

    @Override // android.app.IntentService, android.app.Service
    public void onDestroy() {
        DebugLogger.m72307i("NotificationService", "NotificationService destroy");
        super.onDestroy();
    }

    @Override // android.app.IntentService
    public void onHandleIntent(Intent intent) {
        Process.setThreadPriority(10);
        if (intent == null) {
            return;
        }
        try {
            DebugLogger.m72307i("NotificationService", "onHandleIntent action " + intent.getAction());
            intent.getStringExtra("method");
            String stringExtra = intent.getStringExtra("command_type");
            boolean z = PushConstants.MZ_PUSH_ON_MESSAGE_ACTION.equals(intent.getAction()) || PushConstants.MZ_PUSH_ON_REGISTER_ACTION.equals(intent.getAction()) || PushConstants.MZ_PUSH_ON_UNREGISTER_ACTION.equals(intent.getAction());
            DebugLogger.m72304d("NotificationService", "-- command_type -- " + stringExtra + " legalAction " + z);
            if (!TextUtils.isEmpty(stringExtra) && "reflect_receiver".equals(stringExtra) && z) {
                String stringExtra2 = intent.getStringExtra(PushConstants.MZ_PUSH_CONTROL_MESSAGE);
                DebugLogger.m72307i("NotificationService", "control message is " + stringExtra2);
                if (!TextUtils.isEmpty(stringExtra2)) {
                    C16625a.m72784a(this, new C16664b(stringExtra2, null, null).m73010b().m73062c());
                }
                m72325a(intent);
            }
        } catch (Exception e) {
            DebugLogger.m72305e("NotificationService", "onHandleIntent error " + e.getMessage());
        }
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        return super.onUnbind(intent);
    }
}
