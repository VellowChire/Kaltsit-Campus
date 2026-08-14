package com.meizu.cloud.pushsdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushinternal.R$drawable;
import com.meizu.cloud.pushsdk.handler.AbstractC16656a;
import com.meizu.cloud.pushsdk.handler.MzPushMessage;
import com.meizu.cloud.pushsdk.notification.PushNotificationBuilder;
import com.meizu.cloud.pushsdk.p1182b.p1185c.ExecutorC16573b;
import com.meizu.cloud.pushsdk.platform.message.PushSwitchStatus;
import com.meizu.cloud.pushsdk.platform.message.RegisterStatus;
import com.meizu.cloud.pushsdk.platform.message.SubAliasStatus;
import com.meizu.cloud.pushsdk.platform.message.SubTagsStatus;
import com.meizu.cloud.pushsdk.platform.message.UnRegisterStatus;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MzPushMessageReceiver extends BroadcastReceiver {
    private static final String TAG = "MzPushMessageReceiver";
    private static boolean bInitLog = false;

    private AbstractC16656a getAbstractAppLogicListener() {
        return new AbstractC16656a() { // from class: com.meizu.cloud.pushsdk.MzPushMessageReceiver.2
            @Override // com.meizu.cloud.pushsdk.handler.AbstractC16656a
            /* JADX INFO: renamed from: a */
            public void mo72309a(Context context, Intent intent) {
                DebugLogger.m72307i(MzPushMessageReceiver.TAG, "onMessage Flyme3 " + intent);
                MzPushMessageReceiver.this.onMessage(context, intent);
            }

            @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16689b
            /* JADX INFO: renamed from: a */
            public void mo72310a(Context context, MzPushMessage mzPushMessage) {
                DebugLogger.m72307i(MzPushMessageReceiver.TAG, "onNotificationClicked title " + mzPushMessage.getTitle() + "content " + mzPushMessage.getContent() + " selfDefineContentString " + mzPushMessage.getSelfDefineContentString());
                MzPushMessageReceiver.this.onNotificationClicked(context, mzPushMessage);
            }

            @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16689b
            /* JADX INFO: renamed from: a */
            public void mo72311a(Context context, PushSwitchStatus pushSwitchStatus) {
                DebugLogger.m72307i(MzPushMessageReceiver.TAG, "onPushStatus " + pushSwitchStatus);
                MzPushMessageReceiver.this.onPushStatus(context, pushSwitchStatus);
            }

            @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16689b
            /* JADX INFO: renamed from: a */
            public void mo72312a(Context context, RegisterStatus registerStatus) {
                DebugLogger.m72307i(MzPushMessageReceiver.TAG, "onRegisterStatus " + registerStatus);
                MzPushMessageReceiver.this.onRegisterStatus(context, registerStatus);
            }

            @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16689b
            /* JADX INFO: renamed from: a */
            public void mo72313a(Context context, SubAliasStatus subAliasStatus) {
                DebugLogger.m72307i(MzPushMessageReceiver.TAG, "onSubAliasStatus " + subAliasStatus);
                MzPushMessageReceiver.this.onSubAliasStatus(context, subAliasStatus);
            }

            @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16689b
            /* JADX INFO: renamed from: a */
            public void mo72314a(Context context, SubTagsStatus subTagsStatus) {
                DebugLogger.m72307i(MzPushMessageReceiver.TAG, "onSubTagsStatus " + subTagsStatus);
                MzPushMessageReceiver.this.onSubTagsStatus(context, subTagsStatus);
            }

            @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16689b
            /* JADX INFO: renamed from: a */
            public void mo72315a(Context context, UnRegisterStatus unRegisterStatus) {
                DebugLogger.m72307i(MzPushMessageReceiver.TAG, "onUnRegisterStatus " + unRegisterStatus);
                MzPushMessageReceiver.this.onUnRegisterStatus(context, unRegisterStatus);
            }

            @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16689b
            /* JADX INFO: renamed from: a */
            public void mo72316a(Context context, String str) {
                DebugLogger.m72307i(MzPushMessageReceiver.TAG, "onRegister " + str);
                MzPushMessageReceiver.this.onRegister(context, str);
            }

            @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16689b
            /* JADX INFO: renamed from: a */
            public void mo72317a(Context context, String str, String str2) {
                MzPushMessageReceiver.this.onMessage(context, str, str2);
                DebugLogger.m72307i(MzPushMessageReceiver.TAG, "receive message " + str + " platformExtra " + str2);
            }

            @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16689b
            /* JADX INFO: renamed from: a */
            public void mo72318a(Context context, boolean z) {
                DebugLogger.m72307i(MzPushMessageReceiver.TAG, "onUnRegister " + z);
                MzPushMessageReceiver.this.onUnRegister(context, z);
            }

            @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16689b
            /* JADX INFO: renamed from: a */
            public void mo72319a(PushNotificationBuilder pushNotificationBuilder) {
                MzPushMessageReceiver.this.onUpdateNotificationBuilder(pushNotificationBuilder);
            }

            @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16689b
            /* JADX INFO: renamed from: b */
            public void mo72320b(Context context, MzPushMessage mzPushMessage) {
                DebugLogger.m72307i(MzPushMessageReceiver.TAG, "onNotificationArrived title " + mzPushMessage.getTitle() + "content " + mzPushMessage.getContent() + " selfDefineContentString " + mzPushMessage.getSelfDefineContentString());
                MzPushMessageReceiver.this.onNotificationArrived(context, mzPushMessage);
            }

            @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16689b
            /* JADX INFO: renamed from: b */
            public void mo72321b(Context context, String str) {
                MzPushMessageReceiver.this.onMessage(context, str);
                DebugLogger.m72307i(MzPushMessageReceiver.TAG, "receive message " + str);
            }

            @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16689b
            /* JADX INFO: renamed from: c */
            public void mo72322c(Context context, MzPushMessage mzPushMessage) {
                DebugLogger.m72307i(MzPushMessageReceiver.TAG, "onNotificationDeleted title " + mzPushMessage.getTitle() + "content " + mzPushMessage.getContent() + " selfDefineContentString " + mzPushMessage.getSelfDefineContentString());
                MzPushMessageReceiver.this.onNotificationDeleted(context, mzPushMessage);
            }

            @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16689b
            /* JADX INFO: renamed from: c */
            public void mo72323c(Context context, String str) {
                DebugLogger.m72307i(MzPushMessageReceiver.TAG, "onNotifyMessageArrived " + str);
                MzPushMessageReceiver.this.onNotifyMessageArrived(context, str);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onHandleIntent(Context context, Intent intent) {
        C16563b.m72373a(context).m72376a(TAG, getAbstractAppLogicListener()).m72378a(intent);
    }

    public void onMessage(Context context, Intent intent) {
    }

    public void onMessage(Context context, String str) {
    }

    public void onMessage(Context context, String str, String str2) {
    }

    public void onNotificationArrived(Context context, MzPushMessage mzPushMessage) {
    }

    public void onNotificationClicked(Context context, MzPushMessage mzPushMessage) {
    }

    public void onNotificationDeleted(Context context, MzPushMessage mzPushMessage) {
    }

    public void onNotifyMessageArrived(Context context, String str) {
    }

    public abstract void onPushStatus(Context context, PushSwitchStatus pushSwitchStatus);

    @Override // android.content.BroadcastReceiver
    public void onReceive(final Context context, final Intent intent) {
        ExecutorC16573b.m72428a().execute(new Runnable() { // from class: com.meizu.cloud.pushsdk.MzPushMessageReceiver.1
            @Override // java.lang.Runnable
            public void run() {
                if (!MzPushMessageReceiver.bInitLog) {
                    boolean unused = MzPushMessageReceiver.bInitLog = true;
                    DebugLogger.init(context);
                }
                MzPushMessageReceiver.this.onHandleIntent(context, intent);
            }
        });
    }

    @Deprecated
    public void onRegister(Context context, String str) {
    }

    public abstract void onRegisterStatus(Context context, RegisterStatus registerStatus);

    public abstract void onSubAliasStatus(Context context, SubAliasStatus subAliasStatus);

    public abstract void onSubTagsStatus(Context context, SubTagsStatus subTagsStatus);

    @Deprecated
    public void onUnRegister(Context context, boolean z) {
    }

    public abstract void onUnRegisterStatus(Context context, UnRegisterStatus unRegisterStatus);

    public void onUpdateNotificationBuilder(PushNotificationBuilder pushNotificationBuilder) {
        pushNotificationBuilder.setStatusBarIcon(R$drawable.stat_sys_third_app_notify);
    }
}
