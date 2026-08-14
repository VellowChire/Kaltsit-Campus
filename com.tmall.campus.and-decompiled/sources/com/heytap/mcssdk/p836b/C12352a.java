package com.heytap.mcssdk.p836b;

import android.annotation.TargetApi;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.text.TextUtils;
import com.heytap.mcssdk.R$string;
import com.heytap.mcssdk.p840f.C12366d;
import com.heytap.mcssdk.p840f.C12368f;
import com.huawei.hms.push.constant.RemoteMessageConst;

/* JADX INFO: renamed from: com.heytap.mcssdk.b.a */
/* JADX INFO: loaded from: classes4.dex */
public class C12352a {
    /* JADX INFO: renamed from: a */
    public void m55930a(final Context context) {
        C12368f.m56009a(new Runnable() { // from class: com.heytap.mcssdk.b.a.1
            @Override // java.lang.Runnable
            public void run() {
                if (C12366d.m56004a(context)) {
                    return;
                }
                String string = context.getString(R$string.system_default_channel);
                if (TextUtils.isEmpty(string)) {
                    string = "System Default Channel";
                }
                C12366d.m56003a(context, C12352a.this.m55931a(context, "Heytap PUSH", string, 3));
            }
        });
    }

    @TargetApi(26)
    /* JADX INFO: renamed from: a */
    public final boolean m55931a(Context context, String str, String str2, int i) {
        NotificationManager notificationManager;
        if (context == null || (notificationManager = (NotificationManager) context.getSystemService(RemoteMessageConst.NOTIFICATION)) == null) {
            return false;
        }
        notificationManager.createNotificationChannel(new NotificationChannel(str, str2, i));
        return true;
    }
}
