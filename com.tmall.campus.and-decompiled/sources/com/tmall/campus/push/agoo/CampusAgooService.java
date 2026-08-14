package com.tmall.campus.push.agoo;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.alibaba.fastjson.JSON;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.accs.common.Constants;
import com.taobao.agoo.TaobaoBaseIntentService;
import com.taobao.agoo.TaobaoRegister;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.push.NotificationDispatchActivity;
import com.tmall.campus.push.R$drawable;
import com.tmall.campus.push.protocol.MessageInfo;
import com.tmall.campus.push.protocol.ProtocolMessageReceiver;
import com.tmall.campus.utils.AppInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.android.agoo.common.AgooConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: CampusAgooService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00182\u00020\u0001:\u0002\u0018\u0019B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\u001c\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0014J\u001c\u0010\u0010\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014J\u001c\u0010\u0013\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000fH\u0014J\u001c\u0010\u0015\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000fH\u0014J\u0010\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u000fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/push/agoo/CampusAgooService;", "Lcom/taobao/agoo/TaobaoBaseIntentService;", "()V", "requestCode", "", "isProtocolMessage", "", "message", "Lorg/json/JSONObject;", "onCreate", "", MessageID.onError, AtomString.ATOM_EXT_context, "Landroid/content/Context;", "errorId", "", "onMessage", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", "onRegistered", "registrationId", "onUnregistered", "sendProtocolMessage", "messageBody", "Companion", "NotificationClickReceiver", "campus_push_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nCampusAgooService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CampusAgooService.kt\ncom/tmall/campus/push/agoo/CampusAgooService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,168:1\n1#2:169\n*E\n"})
public final class CampusAgooService extends TaobaoBaseIntentService {
    public int requestCode;

    @Override // com.taobao.agoo.TaobaoBaseIntentService, org.android.agoo.control.BaseIntentService
    public void onError(@Nullable Context context, @Nullable String errorId) {
    }

    @Override // com.taobao.agoo.TaobaoBaseIntentService, org.android.agoo.control.BaseIntentService
    public void onRegistered(@Nullable Context context, @Nullable String registrationId) {
    }

    @Override // com.taobao.agoo.TaobaoBaseIntentService
    public void onUnregistered(@Nullable Context context, @Nullable String registrationId) {
    }

    @Override // org.android.agoo.control.BaseIntentService, android.app.Service
    public void onCreate() {
        super.onCreate();
        this.requestCode = 0;
    }

    @Override // com.taobao.agoo.TaobaoBaseIntentService, org.android.agoo.control.BaseIntentService
    public void onMessage(@Nullable Context context, @Nullable Intent intent) {
        String str = null;
        String stringExtra = intent != null ? intent.getStringExtra("id") : null;
        String stringExtra2 = intent != null ? intent.getStringExtra(AgooConstants.MESSAGE_BODY) : null;
        AgooTracker.INSTANCE.reportMessage("messageId: " + stringExtra, "message: " + stringExtra2);
        Logger.d$default(Logger.INSTANCE, "CampusAgooService", "messageId: " + stringExtra + ", message: " + stringExtra2, null, 4, null);
        try {
            JSONObject jSONObject = new JSONObject(stringExtra2);
            if (isProtocolMessage(jSONObject)) {
                String string = jSONObject.getString(Constants.KEY_EXTS);
                Intrinsics.checkNotNull(string);
                sendProtocolMessage(string);
                return;
            }
            String string2 = jSONObject.has("title") ? jSONObject.getString("title") : null;
            String string3 = jSONObject.has("text") ? jSONObject.getString("text") : null;
            String string4 = jSONObject.has("url") ? jSONObject.getString("url") : null;
            int i = this.requestCode;
            this.requestCode = i + 1;
            Intent intent2 = new Intent(context, (Class<?>) NotificationDispatchActivity.class);
            intent2.setAction("notification_clicked");
            intent2.putExtra("message_id", stringExtra);
            intent2.putExtra("message_title", string2);
            intent2.putExtra(AgooConstants.MESSAGE_SOURCE, "agoo");
            if (string4 != null) {
                intent2.putExtra("message_url", string4);
            }
            PendingIntent activity = PendingIntent.getActivity(this, i, intent2, 201326592);
            Intent intent3 = new Intent(context, (Class<?>) NotificationClickReceiver.class);
            intent3.setAction("notification_dismiss");
            intent3.putExtra("message_id", stringExtra);
            PendingIntent broadcast = PendingIntent.getBroadcast(this, i, intent3, 1140850688);
            Object systemService = getSystemService(RemoteMessageConst.NOTIFICATION);
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            NotificationManager notificationManager = (NotificationManager) systemService;
            int iHashCode = stringExtra != null ? stringExtra.hashCode() : (int) System.currentTimeMillis();
            if (string4 != null) {
                str = "url_" + string4.hashCode();
            }
            notificationManager.createNotificationChannel(new NotificationChannel(AppInfo.getAppContext().getPackageName(), AppInfo.INSTANCE.getAppName(), 3));
            Notification.Builder builder = new Notification.Builder(this, AppInfo.getAppContext().getPackageName());
            builder.setSmallIcon(R$drawable.ic_launcher).setContentTitle(string2).setContentText(string3).setContentIntent(activity).setDeleteIntent(broadcast).setAutoCancel(true);
            notificationManager.notify(str, iHashCode, builder.build());
        } catch (Exception e) {
            e.printStackTrace();
            String message = e.getMessage();
            if (message != null) {
                AgooTracker.INSTANCE.reportError(message);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean isProtocolMessage(JSONObject message) {
        boolean z;
        try {
            String string = message.getJSONObject(Constants.KEY_EXTS).getString("type");
            if (string != null) {
                z = string.length() == 0;
            }
            return !z;
        } catch (Exception unused) {
            return false;
        }
    }

    public final void sendProtocolMessage(String messageBody) {
        Intent intent = new Intent("com.tmall.campus.intent.action.RECEIVE");
        intent.setComponent(new ComponentName(getPackageName(), ProtocolMessageReceiver.class.getName()));
        intent.putExtra("message", (MessageInfo) JSON.parseObject(messageBody, MessageInfo.class));
        AppInfo.getAppContext().sendBroadcast(intent);
    }

    /* JADX INFO: compiled from: CampusAgooService.kt */
    @Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/push/agoo/CampusAgooService$NotificationClickReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "onReceive", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", "Companion", "campus_push_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nCampusAgooService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CampusAgooService.kt\ncom/tmall/campus/push/agoo/CampusAgooService$NotificationClickReceiver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,168:1\n1#2:169\n*E\n"})
    public static final class NotificationClickReceiver extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(@NotNull Context context, @NotNull Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            String action = intent.getAction();
            String stringExtra = intent.getStringExtra("message_id");
            String stringExtra2 = intent.getStringExtra("message_url");
            String stringExtra3 = intent.getStringExtra("message_title");
            if (Intrinsics.areEqual(action, "notification_clicked")) {
                if (stringExtra != null && stringExtra2 != null) {
                    AgooTracker.INSTANCE.reportClick("onReceive", stringExtra, stringExtra2);
                }
                TaobaoRegister.clickMessage(AppInfo.getAppContext(), stringExtra, null);
                Intent intent2 = new Intent(context, (Class<?>) NotificationDispatchActivity.class);
                intent2.addFlags(268435456);
                if (stringExtra2 != null) {
                    intent2.putExtra("message_url", stringExtra2);
                }
                if (stringExtra3 != null) {
                    intent2.putExtra("message_title", stringExtra3);
                }
                intent2.putExtra(AgooConstants.MESSAGE_SOURCE, "agoo");
                context.startActivity(intent2);
                return;
            }
            if (Intrinsics.areEqual(action, "notification_dismiss")) {
                if (stringExtra != null) {
                    AgooTracker.INSTANCE.reportDismiss("onReceive", stringExtra);
                }
                TaobaoRegister.dismissMessage(AppInfo.getAppContext(), stringExtra, null);
            }
        }
    }
}
