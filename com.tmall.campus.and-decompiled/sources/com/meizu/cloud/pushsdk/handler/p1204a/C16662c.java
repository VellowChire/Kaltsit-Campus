package com.meizu.cloud.pushsdk.handler.p1204a;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.C16563b;
import com.meizu.cloud.pushsdk.NotificationService;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.handler.AbstractC16656a;
import com.meizu.cloud.pushsdk.handler.MessageV3;
import com.meizu.cloud.pushsdk.handler.MzPushMessage;
import com.meizu.cloud.pushsdk.handler.p1204a.p1210f.C16686a;
import com.meizu.cloud.pushsdk.notification.C16696b;
import com.meizu.cloud.pushsdk.notification.C16706d;
import com.meizu.cloud.pushsdk.notification.InterfaceC16700c;
import com.meizu.cloud.pushsdk.notification.PushNotificationBuilder;
import com.meizu.cloud.pushsdk.notification.model.styleenum.BaseStyleModel;
import com.meizu.cloud.pushsdk.notification.model.styleenum.InnerStyleLayout;
import com.meizu.cloud.pushsdk.notification.p1211a.C16692a;
import com.meizu.cloud.pushsdk.notification.p1211a.C16693b;
import com.meizu.cloud.pushsdk.notification.p1211a.C16694c;
import com.meizu.cloud.pushsdk.notification.p1211a.C16695d;
import com.meizu.cloud.pushsdk.notification.p1212b.C16697a;
import com.meizu.cloud.pushsdk.notification.p1212b.C16698b;
import com.meizu.cloud.pushsdk.notification.p1212b.C16699c;
import com.meizu.cloud.pushsdk.util.C16735b;
import com.meizu.cloud.pushsdk.util.C16737d;
import com.meizu.cloud.pushsdk.util.MinSdkChecker;
import com.meizu.cloud.pushsdk.util.MzSystemUtils;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.handler.a.c */
/* JADX INFO: loaded from: classes5.dex */
public class C16662c extends AbstractC16657a<MessageV3> {
    public C16662c(Context context, AbstractC16656a abstractC16656a) {
        super(context, abstractC16656a);
    }

    @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16690c
    /* JADX INFO: renamed from: a */
    public int mo72983a() {
        return 4;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo72946a(MessageV3 messageV3, InterfaceC16700c interfaceC16700c) {
        if (interfaceC16700c != null) {
            interfaceC16700c.mo73128b(messageV3);
            m72945a(messageV3);
        }
    }

    @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16690c
    /* JADX INFO: renamed from: a */
    public boolean mo72985a(Intent intent) {
        DebugLogger.m72307i("AbstractMessageHandler", "start MessageV3Handler match");
        if (!m72947a(0, m72970g(intent))) {
            return false;
        }
        if (PushConstants.MZ_PUSH_ON_MESSAGE_ACTION.equals(intent.getAction()) && PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_NOTIFICATION_SHOW_V3.equals(m72975k(intent))) {
            return true;
        }
        if (TextUtils.isEmpty(m72975k(intent))) {
            String stringExtra = intent.getStringExtra("message");
            if (!TextUtils.isEmpty(stringExtra) && m72950a(stringExtra)) {
                DebugLogger.m72305e("AbstractMessageHandler", "old cloud notification message");
                return true;
            }
        }
        return false;
    }

    @Override // com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean mo72949a(MessageV3 messageV3, String str) {
        return m72948a(messageV3, str);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void mo72955b(MessageV3 messageV3) {
        C16737d.m73380b(m72963d(), messageV3.getUploadDataPackageName(), messageV3.getDeviceId(), messageV3.getTaskId(), messageV3.getSeqId(), messageV3.getPushTimestamp(), messageV3.getDelayedReportMillis());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void mo72961c(MessageV3 messageV3) {
        C16737d.m73373a(m72963d(), messageV3.getUploadDataPackageName(), messageV3.getDeviceId(), messageV3.getTaskId(), messageV3.getSeqId(), messageV3.getPushTimestamp(), messageV3.getDelayedReportMillis());
    }

    @Override // com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a
    /* JADX INFO: renamed from: f, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public InterfaceC16700c mo72942a(MessageV3 messageV3) {
        PushNotificationBuilder pushNotificationBuilder = new PushNotificationBuilder(m72963d());
        pushNotificationBuilder.setClickPackageName(m72998k(messageV3));
        m72958c().mo72319a(pushNotificationBuilder);
        InterfaceC16700c c16695d = null;
        if (messageV3.getNotificationStyle() != null) {
            int baseStyle = messageV3.getNotificationStyle().getBaseStyle();
            if (BaseStyleModel.FLYME.getCode() == baseStyle) {
                int innerStyle = messageV3.getNotificationStyle().getInnerStyle();
                if (InnerStyleLayout.EXPANDABLE_STANDARD.getCode() == innerStyle) {
                    DebugLogger.m72307i("AbstractMessageHandler", "show Standard Notification with Expandable disable");
                    c16695d = new C16699c(m72963d(), pushNotificationBuilder);
                } else if (InnerStyleLayout.EXPANDABLE_TEXT.getCode() == innerStyle) {
                    DebugLogger.m72307i("AbstractMessageHandler", "show Standard Notification with Expandable Text");
                    c16695d = new C16698b(m72963d(), pushNotificationBuilder);
                } else if (InnerStyleLayout.EXPANDABLE_PIC.getCode() == innerStyle) {
                    DebugLogger.m72307i("AbstractMessageHandler", "show Standard Notification with Expandable Picture");
                    c16695d = new C16697a(m72963d(), pushNotificationBuilder);
                } else if (InnerStyleLayout.EXPANDABLE_VIDEO.getCode() == innerStyle) {
                    DebugLogger.m72307i("AbstractMessageHandler", "show Flyme Video notification");
                    c16695d = new C16695d(m72963d(), pushNotificationBuilder);
                }
            } else if (BaseStyleModel.PURE_PICTURE.getCode() == baseStyle) {
                c16695d = new C16696b(m72963d(), pushNotificationBuilder);
                DebugLogger.m72307i("AbstractMessageHandler", "show Pure Picture Notification");
            } else if (BaseStyleModel.ANDROID.getCode() == baseStyle) {
                int innerStyle2 = messageV3.getNotificationStyle().getInnerStyle();
                if (InnerStyleLayout.EXPANDABLE_STANDARD.getCode() == innerStyle2) {
                    DebugLogger.m72307i("AbstractMessageHandler", "show Android  Notification with Expandable disable");
                    c16695d = new C16694c(m72963d(), pushNotificationBuilder);
                } else if (InnerStyleLayout.EXPANDABLE_TEXT.getCode() == innerStyle2) {
                    DebugLogger.m72307i("AbstractMessageHandler", "show Android  Notification with Expandable Text");
                    c16695d = new C16693b(m72963d(), pushNotificationBuilder);
                } else if (InnerStyleLayout.EXPANDABLE_PIC.getCode() == innerStyle2) {
                    DebugLogger.m72307i("AbstractMessageHandler", "show Android  Notification with Expandable Picture");
                    c16695d = new C16692a(m72963d(), pushNotificationBuilder);
                } else if (InnerStyleLayout.EXPANDABLE_VIDEO.getCode() == innerStyle2) {
                    DebugLogger.m72307i("AbstractMessageHandler", "show Flyme Video notification");
                    c16695d = new C16695d(m72963d(), pushNotificationBuilder);
                }
            }
        }
        if (c16695d != null) {
            return c16695d;
        }
        DebugLogger.m72305e("AbstractMessageHandler", "use standard v2 notification");
        return new C16706d(m72963d(), pushNotificationBuilder);
    }

    @Override // com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a
    /* JADX INFO: renamed from: g, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo72971g(MessageV3 messageV3) {
        String uriPackageName = messageV3.getUriPackageName();
        if (TextUtils.isEmpty(uriPackageName)) {
            return true;
        }
        return MzSystemUtils.isPackageInstalled(m72963d(), uriPackageName);
    }

    @Override // com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public int mo72962d(MessageV3 messageV3) {
        if (messageV3.getBrightRemindSetting() != null && messageV3.getBrightRemindSetting().getIsBrightRemind() && !MzSystemUtils.isInteractive(m72963d())) {
            return 4;
        }
        if (messageV3.getAdvertisementOption() != null && !TextUtils.isEmpty(messageV3.getAdvertisementOption().getAdInstallPackage())) {
            long jM73358m = C16735b.m73358m(m72963d(), messageV3.getAdvertisementOption().getAdPackage());
            DebugLogger.m72307i("AbstractMessageHandler", "ad message last click time is: " + jM73358m);
            if (jM73358m != 0 && jM73358m + 1209600000 > System.currentTimeMillis()) {
                C16737d.m73386f(m72963d(), messageV3.getAdvertisementOption().getAdInstallPackage(), messageV3.getDeviceId(), messageV3.getTaskId(), messageV3.getSeqId(), messageV3.getPushTimestamp());
                return 5;
            }
        } else if (messageV3.getTimeDisplaySetting() != null && messageV3.getTimeDisplaySetting().isTimeDisplay()) {
            if (System.currentTimeMillis() > Long.valueOf(messageV3.getTimeDisplaySetting().getEndShowTime()).longValue()) {
                C16737d.m73370a(m72963d(), "schedule notification expire", 2200, messageV3.getTaskId(), messageV3.getDeviceId());
                return 1;
            }
            if (System.currentTimeMillis() > Long.valueOf(messageV3.getTimeDisplaySetting().getStartShowTime()).longValue()) {
                C16737d.m73370a(m72963d(), "schedule notification on time", 2201, messageV3.getTaskId(), messageV3.getDeviceId());
                return 2;
            }
            C16737d.m73370a(m72963d(), "schedule notification delay", 2202, messageV3.getTaskId(), messageV3.getDeviceId());
            return 3;
        }
        return 0;
    }

    @Override // com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void mo72967e(MessageV3 messageV3) {
        AlarmManager alarmManager = (AlarmManager) m72963d().getSystemService(NotificationCompat.CATEGORY_ALARM);
        Intent intent = new Intent(m72963d(), (Class<?>) NotificationService.class);
        intent.setPackage(messageV3.getPackageName());
        intent.addCategory(messageV3.getPackageName());
        intent.setData(Uri.parse("custom://" + System.currentTimeMillis()));
        intent.putExtra("command_type", "reflect_receiver");
        intent.setAction(PushConstants.MZ_PUSH_ON_MESSAGE_ACTION);
        intent.putExtra(PushConstants.EXTRA_APP_PUSH_SCHEDULE_NOTIFICATION_MESSAGE, messageV3);
        intent.putExtra("method", PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_SCHEDULE_NOTIFICATION);
        PendingIntent service = PendingIntent.getService(m72963d(), 0, intent, MinSdkChecker.isSupportSetDrawableSmallIcon() ? TTAdConstant.KEY_CLICK_AREA : 1073741824);
        String startShowTime = messageV3.getTimeDisplaySetting().getStartShowTime();
        String str = !TextUtils.isEmpty(startShowTime) ? new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(Long.valueOf(startShowTime).longValue())) : null;
        long jLongValue = Long.valueOf(startShowTime).longValue() - System.currentTimeMillis();
        DebugLogger.m72307i("AbstractMessageHandler", "after " + (jLongValue / 1000) + " seconds Notification AlarmManager execute At " + str);
        if (alarmManager != null) {
            DebugLogger.m72307i("AbstractMessageHandler", "setAlarmManager setExact ELAPSED_REALTIME_WAKEUP");
            alarmManager.setExact(2, SystemClock.elapsedRealtime() + jLongValue, service);
        } else if (alarmManager != null) {
            DebugLogger.m72307i("AbstractMessageHandler", "setAlarmManager set ELAPSED_REALTIME_WAKEUP");
            alarmManager.set(2, SystemClock.elapsedRealtime() + jLongValue, service);
        }
    }

    @Override // com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void mo72969f(MessageV3 messageV3) {
        Intent intent = new Intent(m72963d(), (Class<?>) NotificationService.class);
        intent.setPackage(messageV3.getPackageName());
        intent.addCategory(messageV3.getPackageName());
        intent.setData(Uri.parse("custom://" + System.currentTimeMillis()));
        intent.putExtra("command_type", "reflect_receiver");
        intent.setAction(PushConstants.MZ_PUSH_ON_MESSAGE_ACTION);
        intent.putExtra(PushConstants.EXTRA_APP_PUSH_BRIGHT_NOTIFICATION_MESSAGE, messageV3);
        intent.putExtra("method", PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_BRIGHT_NOTIFICATION_MESSAGE);
        C16686a c16686aM72380b = C16563b.m72373a(m72963d()).m72380b();
        if (c16686aM72380b != null) {
            c16686aM72380b.m73111a(intent, messageV3.getUploadDataPackageName());
        }
    }

    /* JADX INFO: renamed from: k */
    public final String m72998k(MessageV3 messageV3) {
        String selfDefineContentString = MzPushMessage.fromMessageV3(messageV3).getSelfDefineContentString();
        if (!TextUtils.isEmpty(selfDefineContentString)) {
            try {
                return new JSONObject(selfDefineContentString).getString("package_name");
            } catch (JSONException unused) {
                DebugLogger.m72305e("AbstractMessageHandler", "no quick json message");
            }
        }
        return null;
    }

    @Override // com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public MessageV3 mo72959c(Intent intent) {
        return MessageV3.parse(m72963d().getPackageName(), m72970g(intent), m72972h(intent), m72964d(intent), m72966e(intent), m72968f(intent), intent.getStringExtra(PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_NOTIFICATION_SHOW_V3.equals(m72975k(intent)) ? PushConstants.MZ_PUSH_PRIVATE_MESSAGE : "message"), m72973i(intent), m72974j(intent));
    }
}
