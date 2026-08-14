package com.huawei.hms.support.api.push.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import com.huawei.hms.push.C12701c;
import com.huawei.hms.push.C12707i;
import com.huawei.hms.push.C12718t;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.PackageManagerHelper;
import com.huawei.hms.utils.ResourceLoaderUtil;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class HmsMsgService extends Service {

    /* JADX INFO: renamed from: com.huawei.hms.support.api.push.service.HmsMsgService$a */
    public static class HandlerC12742a extends Handler {

        /* JADX INFO: renamed from: a */
        public Context f53649a;

        public HandlerC12742a(Context context) {
            this.f53649a = context;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Bundle data = message.getData();
            if (Objects.equals(this.f53649a.getApplicationContext().getPackageManager().getNameForUid(message.sendingUid), HMSPackageManager.getInstance(this.f53649a).getHMSPackageName()) && data != null) {
                if (HMSPackageManager.getInstance(this.f53649a).getHMSPackageStates() != PackageManagerHelper.PackageStates.ENABLED) {
                    HMSLog.m57339i("HmsMsgService", "service not start by hms");
                } else {
                    HMSLog.m57339i("HmsMsgService", "chose push type");
                    if (Objects.equals(C12701c.m57180b(data, "push_action"), "com.huawei.push.msg.NOTIFY_MSG")) {
                        if (ResourceLoaderUtil.getmContext() == null) {
                            ResourceLoaderUtil.setmContext(this.f53649a.getApplicationContext());
                        }
                        HMSLog.m57339i("HmsMsgService", "invokeSelfShow");
                        HmsMsgService.m57325c(this.f53649a, data);
                    } else if (Objects.equals(C12701c.m57180b(data, "push_action"), "com.huawei.push.msg.PASSBY_MSG")) {
                        HMSLog.m57339i("HmsMsgService", "sendBroadcastToHms");
                        HmsMsgService.m57326d(this.f53649a, data);
                    }
                }
            }
            super.handleMessage(message);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m57325c(Context context, Bundle bundle) {
        if (!C12718t.m57286a(context)) {
            HMSLog.m57339i("HmsMsgService", context.getPackageName() + " disable display notification.");
        }
        Intent intent = new Intent();
        intent.setAction("com.huawei.push.msg.NOTIFY_MSG");
        intent.putExtra("selfshow_info", C12701c.m57179a(bundle, "selfshow_info"));
        intent.putExtra("selfshow_token", C12701c.m57179a(bundle, "selfshow_token"));
        intent.setPackage(C12701c.m57181c(bundle, "push_package"));
        C12707i.m57189a(context, intent);
        HMSLog.m57339i("HmsMsgService", "invokeSelfShow done");
    }

    /* JADX INFO: renamed from: d */
    public static void m57326d(Context context, Bundle bundle) {
        try {
            Intent intent = new Intent();
            intent.setAction("com.huawei.android.push.intent.RECEIVE");
            intent.putExtra("msg_data", C12701c.m57179a(bundle, "msg_data"));
            intent.putExtra(RemoteMessageConst.DEVICE_TOKEN, C12701c.m57179a(bundle, RemoteMessageConst.DEVICE_TOKEN));
            intent.putExtra("msgIdStr", C12701c.m57181c(bundle, "msgIdStr"));
            intent.setFlags(32);
            intent.setPackage(C12701c.m57181c(bundle, "push_package"));
            StringBuilder sb = new StringBuilder();
            sb.append(context.getPackageName());
            sb.append(".permission.PROCESS_PUSH_MSG");
            context.sendBroadcast(intent, sb.toString());
            HMSLog.m57339i("HmsMsgService", "send broadcast passby done");
        } catch (SecurityException unused) {
            HMSLog.m57339i("HmsMsgService", "send broadcast SecurityException");
        } catch (Exception unused2) {
            HMSLog.m57339i("HmsMsgService", "send broadcast Exception");
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        HMSLog.m57339i("HmsMsgService", "onBind");
        Messenger messenger = new Messenger(new HandlerC12742a(this));
        stopService(intent);
        return messenger.getBinder();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        stopForeground(true);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        HMSLog.m57339i("HmsMsgService", "Enter onStartCommand.");
        NotificationChannel notificationChannel = new NotificationChannel("HwPushChannelID", "pushKit", 3);
        notificationChannel.enableVibration(false);
        NotificationManager notificationManager = (NotificationManager) getSystemService(RemoteMessageConst.NOTIFICATION);
        if (notificationManager != null) {
            notificationManager.createNotificationChannel(notificationChannel);
        }
        Notification.Builder builder = new Notification.Builder(this, "HwPushChannelID");
        builder.setAutoCancel(true);
        startForeground(1, builder.build());
        return 2;
    }
}
