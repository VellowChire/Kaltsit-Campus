package com.meizu.cloud.pushsdk.notification.p1211a;

import android.app.Notification;
import android.content.Context;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.handler.MessageV3;
import com.meizu.cloud.pushsdk.handler.MessageV4;
import com.meizu.cloud.pushsdk.notification.PushNotificationBuilder;
import com.meizu.cloud.pushsdk.notification.p1213c.C16701a;
import com.meizu.cloud.pushsdk.notification.p1213c.C16705e;
import com.meizu.cloud.pushsdk.p1186c.C16582a;
import com.meizu.cloud.pushsdk.p1195d.p1197b.p1198a.C16631b;
import com.meizu.cloud.pushsdk.util.C16734a;
import com.meizu.cloud.pushsdk.util.MinSdkChecker;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.File;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.notification.a.d */
/* JADX INFO: loaded from: classes5.dex */
public class C16695d extends C16694c {
    public C16695d(Context context, PushNotificationBuilder pushNotificationBuilder) {
        super(context, pushNotificationBuilder);
    }

    @Override // com.meizu.cloud.pushsdk.notification.AbstractC16691a
    /* JADX INFO: renamed from: a */
    public void mo73119a(Notification.Builder builder, MessageV3 messageV3) {
        if (MinSdkChecker.isSupportNotificationBuild()) {
            Notification.BigTextStyle bigTextStyle = new Notification.BigTextStyle();
            bigTextStyle.setBigContentTitle(messageV3.getTitle());
            bigTextStyle.bigText(messageV3.getNotificationStyle().getExpandableText());
            builder.setStyle(bigTextStyle);
        }
    }

    @Override // com.meizu.cloud.pushsdk.notification.AbstractC16691a
    /* JADX INFO: renamed from: a */
    public void mo73121a(Notification notification, MessageV3 messageV3) {
        super.mo73121a(notification, messageV3);
        MessageV4 messageV4 = MessageV4.parse(messageV3);
        if (messageV4.getActVideoSetting() == null) {
            DebugLogger.m72305e("AbstractPushNotification", "only wifi can download act");
            return;
        }
        if (messageV4.getActVideoSetting().isWifiDisplay() && !C16734a.m73321b(this.f62084a)) {
            DebugLogger.m72305e("AbstractPushNotification", "only wifi can download act");
            return;
        }
        final String str = Environment.getExternalStorageDirectory().getAbsolutePath() + "/Android/data/pushSdkAct/" + messageV3.getUploadDataPackageName();
        String strValueOf = String.valueOf(System.currentTimeMillis());
        String actUrl = messageV4.getActVideoSetting().getActUrl();
        if (!TextUtils.isEmpty(actUrl) && C16582a.m72449a(actUrl, str, strValueOf).m72491a().m72466c().m72545b()) {
            DebugLogger.m72307i("AbstractPushNotification", "down load " + actUrl + " success");
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            String str2 = File.separator;
            sb.append(str2);
            sb.append("ACT-");
            sb.append(strValueOf);
            String string = sb.toString();
            boolean zM73170a = new C16705e(str + str2 + strValueOf, string).m73170a();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("zip file ");
            sb2.append(zM73170a);
            DebugLogger.m72307i("AbstractPushNotification", sb2.toString());
            if (zM73170a) {
                Bundle bundle = new Bundle();
                bundle.putString(FileProvider.ATTR_PATH, string);
                Bundle bundle2 = new Bundle();
                bundle2.putBundle(AtomString.ATOM_EXT_big, bundle);
                if (MinSdkChecker.isSupportVideoNotification()) {
                    notification.extras.putBundle("flyme.active", bundle2);
                }
            }
        }
        C16631b.m72828a(new Runnable() { // from class: com.meizu.cloud.pushsdk.notification.a.d.1
            @Override // java.lang.Runnable
            public void run() {
                for (File file : C16701a.m73142b(str, String.valueOf(System.currentTimeMillis() - 86400000))) {
                    C16701a.m73141b(file.getPath());
                    DebugLogger.m72307i("AbstractPushNotification", "Delete file directory " + file.getName() + "\n");
                }
            }
        });
    }
}
