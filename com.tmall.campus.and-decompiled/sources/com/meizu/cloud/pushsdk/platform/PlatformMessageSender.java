package com.meizu.cloud.pushsdk.platform;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.C16557a;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.handler.MessageV3;
import com.meizu.cloud.pushsdk.handler.p1204a.p1207c.C16666d;
import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;
import com.meizu.cloud.pushsdk.platform.message.PushSwitchStatus;
import com.meizu.cloud.pushsdk.platform.message.RegisterStatus;
import com.meizu.cloud.pushsdk.platform.message.SubAliasStatus;
import com.meizu.cloud.pushsdk.platform.message.SubTagsStatus;
import com.meizu.cloud.pushsdk.platform.message.UnRegisterStatus;
import com.meizu.cloud.pushsdk.util.C16737d;
import com.meizu.cloud.pushsdk.util.MzSystemUtils;

/* JADX INFO: loaded from: classes5.dex */
public class PlatformMessageSender {

    /* JADX INFO: renamed from: com.meizu.cloud.pushsdk.platform.PlatformMessageSender$a */
    public interface InterfaceC16722a {
        /* JADX INFO: renamed from: a */
        String mo73209a();

        /* JADX INFO: renamed from: b */
        BasicPushStatus mo73210b();

        /* JADX INFO: renamed from: c */
        String mo73211c();
    }

    /* JADX INFO: renamed from: a */
    public static void m73202a(Context context, int i, boolean z, String str) {
        String appVersionName = MzSystemUtils.getAppVersionName(context, PushConstants.PUSH_PACKAGE_NAME);
        DebugLogger.m72307i("PlatformMessageSender", context.getPackageName() + " switchPushMessageSetting cloudVersion_name " + appVersionName);
        if (TextUtils.isEmpty(appVersionName) || Integer.parseInt(appVersionName.substring(0, 1)) < 6) {
            return;
        }
        Intent intent = new Intent(PushConstants.MZ_PUSH_ON_MESSAGE_SWITCH_SETTING);
        intent.putExtra(PushConstants.EXTRA_APP_PUSH_SWITCH_SETTING_TYPE, i);
        intent.putExtra(PushConstants.EXTRA_APP_PUSH_SWITCH_SETTING_STATUS, z);
        intent.putExtra(PushConstants.EXTRA_APP_PUSH_SWITCH_SETTING_PACKAGE_NAME, str);
        intent.setClassName(PushConstants.PUSH_PACKAGE_NAME, PushConstants.MZ_PUSH_SERVICE_NAME);
        try {
            context.startService(intent);
        } catch (Exception e) {
            DebugLogger.m72305e("PlatformMessageSender", "start switch push message setting service error " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m73203a(Context context, String str, InterfaceC16722a interfaceC16722a) {
        Intent intent = new Intent();
        intent.addCategory(str);
        intent.setPackage(str);
        intent.putExtra("method", interfaceC16722a.mo73209a());
        intent.putExtra(interfaceC16722a.mo73211c(), interfaceC16722a.mo73210b());
        MzSystemUtils.sendMessageFromBroadcast(context, intent, PushConstants.MZ_PUSH_ON_MESSAGE_ACTION, str);
        C16557a.m72326a(context);
    }

    /* JADX INFO: renamed from: a */
    public static void m73204a(Context context, String str, final PushSwitchStatus pushSwitchStatus) {
        m73203a(context, str, new InterfaceC16722a() { // from class: com.meizu.cloud.pushsdk.platform.PlatformMessageSender.1
            @Override // com.meizu.cloud.pushsdk.platform.PlatformMessageSender.InterfaceC16722a
            /* JADX INFO: renamed from: a */
            public String mo73209a() {
                return PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_PUSH_STATUS;
            }

            @Override // com.meizu.cloud.pushsdk.platform.PlatformMessageSender.InterfaceC16722a
            /* JADX INFO: renamed from: b */
            public BasicPushStatus mo73210b() {
                return pushSwitchStatus;
            }

            @Override // com.meizu.cloud.pushsdk.platform.PlatformMessageSender.InterfaceC16722a
            /* JADX INFO: renamed from: c */
            public String mo73211c() {
                return PushConstants.EXTRA_APP_PUSH_SWITCH_STATUS;
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m73205a(Context context, String str, final RegisterStatus registerStatus) {
        m73203a(context, str, new InterfaceC16722a() { // from class: com.meizu.cloud.pushsdk.platform.PlatformMessageSender.2
            @Override // com.meizu.cloud.pushsdk.platform.PlatformMessageSender.InterfaceC16722a
            /* JADX INFO: renamed from: a */
            public String mo73209a() {
                return PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_REGISTER_STATUS;
            }

            @Override // com.meizu.cloud.pushsdk.platform.PlatformMessageSender.InterfaceC16722a
            /* JADX INFO: renamed from: b */
            public BasicPushStatus mo73210b() {
                return registerStatus;
            }

            @Override // com.meizu.cloud.pushsdk.platform.PlatformMessageSender.InterfaceC16722a
            /* JADX INFO: renamed from: c */
            public String mo73211c() {
                return PushConstants.EXTRA_APP_PUSH_REGISTER_STATUS;
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m73206a(Context context, String str, final SubAliasStatus subAliasStatus) {
        m73203a(context, str, new InterfaceC16722a() { // from class: com.meizu.cloud.pushsdk.platform.PlatformMessageSender.5
            @Override // com.meizu.cloud.pushsdk.platform.PlatformMessageSender.InterfaceC16722a
            /* JADX INFO: renamed from: a */
            public String mo73209a() {
                return PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_SUBALIAS_STATUS;
            }

            @Override // com.meizu.cloud.pushsdk.platform.PlatformMessageSender.InterfaceC16722a
            /* JADX INFO: renamed from: b */
            public BasicPushStatus mo73210b() {
                return subAliasStatus;
            }

            @Override // com.meizu.cloud.pushsdk.platform.PlatformMessageSender.InterfaceC16722a
            /* JADX INFO: renamed from: c */
            public String mo73211c() {
                return PushConstants.EXTRA_APP_PUSH_SUBALIAS_STATUS;
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m73207a(Context context, String str, final SubTagsStatus subTagsStatus) {
        m73203a(context, str, new InterfaceC16722a() { // from class: com.meizu.cloud.pushsdk.platform.PlatformMessageSender.4
            @Override // com.meizu.cloud.pushsdk.platform.PlatformMessageSender.InterfaceC16722a
            /* JADX INFO: renamed from: a */
            public String mo73209a() {
                return PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_SUBTAGS_STATUS;
            }

            @Override // com.meizu.cloud.pushsdk.platform.PlatformMessageSender.InterfaceC16722a
            /* JADX INFO: renamed from: b */
            public BasicPushStatus mo73210b() {
                return subTagsStatus;
            }

            @Override // com.meizu.cloud.pushsdk.platform.PlatformMessageSender.InterfaceC16722a
            /* JADX INFO: renamed from: c */
            public String mo73211c() {
                return PushConstants.EXTRA_APP_PUSH_SUBTAGS_STATUS;
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m73208a(Context context, String str, final UnRegisterStatus unRegisterStatus) {
        m73203a(context, str, new InterfaceC16722a() { // from class: com.meizu.cloud.pushsdk.platform.PlatformMessageSender.3
            @Override // com.meizu.cloud.pushsdk.platform.PlatformMessageSender.InterfaceC16722a
            /* JADX INFO: renamed from: a */
            public String mo73209a() {
                return PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_UNREGISTER_STATUS;
            }

            @Override // com.meizu.cloud.pushsdk.platform.PlatformMessageSender.InterfaceC16722a
            /* JADX INFO: renamed from: b */
            public BasicPushStatus mo73210b() {
                return unRegisterStatus;
            }

            @Override // com.meizu.cloud.pushsdk.platform.PlatformMessageSender.InterfaceC16722a
            /* JADX INFO: renamed from: c */
            public String mo73211c() {
                return PushConstants.EXTRA_APP_PUSH_UNREGISTER_STATUS;
            }
        });
    }

    public static void launchStartActivity(Context context, String str, String str2, String str3) {
        C16666d c16666dM73366a = C16737d.m73366a(str3);
        MessageV3 messageV3 = MessageV3.parse(str, str, c16666dM73366a.m73025e(), c16666dM73366a.m73026f(), c16666dM73366a.m73023c(), c16666dM73366a.m73024d(), str2);
        Intent intent = new Intent();
        intent.setData(Uri.parse("custom://" + System.currentTimeMillis()));
        intent.putExtra(PushConstants.MZ_PUSH_PRIVATE_MESSAGE, messageV3);
        intent.putExtra("method", "private");
        intent.setAction(PushConstants.MZ_PUSH_ON_MESSAGE_ACTION);
        if (!TextUtils.isEmpty(str)) {
            intent.setPackage(str);
            intent.setClassName(str, "com.meizu.cloud.pushsdk.NotificationService");
        }
        intent.putExtra("command_type", "reflect_receiver");
        DebugLogger.m72307i("PlatformMessageSender", "start notification service " + messageV3);
        try {
            context.startService(intent);
        } catch (Exception e) {
            DebugLogger.m72305e("PlatformMessageSender", "launchStartActivity error " + e.getMessage());
        }
    }

    public static void showQuickNotification(Context context, String str, String str2) {
        C16666d c16666dM73366a = C16737d.m73366a(str2);
        Intent intent = new Intent();
        intent.putExtra(PushConstants.EXTRA_APP_PUSH_SEQ_ID, c16666dM73366a.m73024d());
        intent.putExtra(PushConstants.EXTRA_APP_PUSH_TASK_ID, c16666dM73366a.m73023c());
        intent.putExtra(PushConstants.EXTRA_APP_PUSH_TASK_TIMES_TAMP, c16666dM73366a.m73025e());
        intent.putExtra(PushConstants.EXTRA_APP_PUSH_SERVICE_DEFAULT_PACKAGE_NAME, context.getPackageName());
        intent.putExtra(PushConstants.MZ_PUSH_PRIVATE_MESSAGE, str);
        intent.putExtra(PushConstants.MZ_PUSH_MESSAGE_STATISTICS_IMEI_KEY, c16666dM73366a.m73026f());
        intent.putExtra("method", PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_NOTIFICATION_SHOW_V3);
        intent.setAction(PushConstants.MZ_PUSH_ON_MESSAGE_ACTION);
        intent.setClassName(context.getPackageName(), "com.meizu.cloud.pushsdk.NotificationService");
        intent.putExtra("command_type", "reflect_receiver");
        try {
            DebugLogger.m72305e("PlatformMessageSender", "start notification service to show notification");
            context.startService(intent);
        } catch (Exception e) {
            DebugLogger.m72305e("PlatformMessageSender", "showNotification error " + e.getMessage());
        }
    }
}
