package com.meizu.cloud.pushsdk.handler;

import android.content.Context;
import com.meizu.cloud.pushsdk.notification.PushNotificationBuilder;
import com.meizu.cloud.pushsdk.platform.message.PushSwitchStatus;
import com.meizu.cloud.pushsdk.platform.message.RegisterStatus;
import com.meizu.cloud.pushsdk.platform.message.SubAliasStatus;
import com.meizu.cloud.pushsdk.platform.message.SubTagsStatus;
import com.meizu.cloud.pushsdk.platform.message.UnRegisterStatus;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.handler.b */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC16689b {
    /* JADX INFO: renamed from: a */
    void mo72310a(Context context, MzPushMessage mzPushMessage);

    /* JADX INFO: renamed from: a */
    void mo72311a(Context context, PushSwitchStatus pushSwitchStatus);

    /* JADX INFO: renamed from: a */
    void mo72312a(Context context, RegisterStatus registerStatus);

    /* JADX INFO: renamed from: a */
    void mo72313a(Context context, SubAliasStatus subAliasStatus);

    /* JADX INFO: renamed from: a */
    void mo72314a(Context context, SubTagsStatus subTagsStatus);

    /* JADX INFO: renamed from: a */
    void mo72315a(Context context, UnRegisterStatus unRegisterStatus);

    /* JADX INFO: renamed from: a */
    void mo72316a(Context context, String str);

    /* JADX INFO: renamed from: a */
    void mo72317a(Context context, String str, String str2);

    /* JADX INFO: renamed from: a */
    void mo72318a(Context context, boolean z);

    /* JADX INFO: renamed from: a */
    void mo72319a(PushNotificationBuilder pushNotificationBuilder);

    /* JADX INFO: renamed from: b */
    void mo72320b(Context context, MzPushMessage mzPushMessage);

    /* JADX INFO: renamed from: b */
    void mo72321b(Context context, String str);

    /* JADX INFO: renamed from: c */
    void mo72322c(Context context, MzPushMessage mzPushMessage);

    /* JADX INFO: renamed from: c */
    void mo72323c(Context context, String str);
}
