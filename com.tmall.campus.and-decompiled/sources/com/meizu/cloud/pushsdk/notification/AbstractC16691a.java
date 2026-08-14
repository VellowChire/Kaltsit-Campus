package com.meizu.cloud.pushsdk.notification;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.C16563b;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.handler.MessageV3;
import com.meizu.cloud.pushsdk.handler.p1204a.p1205a.C16658a;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSettingEx;
import com.meizu.cloud.pushsdk.notification.model.C16716a;
import com.meizu.cloud.pushsdk.notification.p1213c.C16702b;
import com.meizu.cloud.pushsdk.notification.p1213c.C16703c;
import com.meizu.cloud.pushsdk.p1186c.C16582a;
import com.meizu.cloud.pushsdk.p1186c.p1187a.C16585c;
import com.meizu.cloud.pushsdk.util.C16735b;
import com.meizu.cloud.pushsdk.util.MinSdkChecker;
import com.meizu.cloud.pushsdk.util.MzSystemUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.notification.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC16691a implements InterfaceC16700c {

    /* JADX INFO: renamed from: a */
    public final Context f62084a;

    /* JADX INFO: renamed from: b */
    public final PushNotificationBuilder f62085b;

    /* JADX INFO: renamed from: c */
    public final NotificationManager f62086c;

    /* JADX INFO: renamed from: d */
    public final Handler f62087d;

    public AbstractC16691a(Context context, PushNotificationBuilder pushNotificationBuilder) {
        this.f62085b = pushNotificationBuilder;
        this.f62084a = context;
        this.f62087d = new Handler(context.getMainLooper());
        this.f62086c = (NotificationManager) context.getSystemService(RemoteMessageConst.NOTIFICATION);
    }

    /* JADX INFO: renamed from: a */
    public final Notification m73113a(MessageV3 messageV3, PendingIntent pendingIntent, PendingIntent pendingIntent2, PendingIntent pendingIntent3) {
        Notification.Builder builder = new Notification.Builder(this.f62084a);
        m73120a(builder, messageV3, pendingIntent, pendingIntent2);
        m73130c(builder, messageV3);
        mo73126b(builder, messageV3);
        mo73119a(builder, messageV3);
        m73131d(builder, messageV3);
        Notification notificationBuild = MinSdkChecker.isSupportNotificationBuild() ? builder.build() : builder.getNotification();
        m73127b(notificationBuild, messageV3);
        mo73121a(notificationBuild, messageV3);
        mo73122a(notificationBuild, messageV3, pendingIntent3);
        return notificationBuild;
    }

    /* JADX INFO: renamed from: a */
    public final PendingIntent m73114a(MessageV3 messageV3, String str) {
        Intent intent = new Intent();
        intent.setData(Uri.parse("custom://" + System.currentTimeMillis()));
        intent.putExtra(PushConstants.MZ_PUSH_PRIVATE_MESSAGE, messageV3);
        intent.putExtra("method", "private");
        intent.setClassName(str, MzSystemUtils.findReceiver(this.f62084a, PushConstants.MZ_PUSH_ON_MESSAGE_ACTION, str));
        intent.setAction(PushConstants.MZ_PUSH_ON_MESSAGE_ACTION);
        intent.setFlags(32);
        return PendingIntent.getBroadcast(this.f62084a, 0, intent, 1073741824);
    }

    /* JADX INFO: renamed from: a */
    public Bitmap m73115a(Context context, String str) {
        BitmapDrawable bitmapDrawable;
        try {
            Drawable applicationIcon = context.getPackageManager().getApplicationIcon(str);
            Bitmap bitmap = null;
            if (applicationIcon instanceof BitmapDrawable) {
                bitmapDrawable = (BitmapDrawable) applicationIcon;
            } else if (applicationIcon instanceof AdaptiveIconDrawable) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(applicationIcon.getIntrinsicWidth(), applicationIcon.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                applicationIcon.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                applicationIcon.draw(canvas);
                bitmapDrawable = null;
                bitmap = bitmapCreateBitmap;
            } else {
                bitmapDrawable = null;
            }
            return bitmap == null ? bitmapDrawable.getBitmap() : bitmap;
        } catch (Exception e) {
            DebugLogger.m72307i("AbstractPushNotification", "get app icon error " + e.getMessage());
            return ((BitmapDrawable) context.getApplicationInfo().loadIcon(context.getPackageManager())).getBitmap();
        }
    }

    /* JADX INFO: renamed from: a */
    public Bitmap m73116a(String str) {
        C16585c c16585cM72465b = C16582a.m72450a(str).m72506a().m72465b();
        if (!c16585cM72465b.m72545b() || c16585cM72465b.m72543a() == null) {
            DebugLogger.m72307i("AbstractPushNotification", "ANRequest On other Thread down load largeIcon " + str + "image fail");
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("ANRequest On other Thread down load largeIcon ");
        sb.append(str);
        sb.append("image ");
        sb.append(c16585cM72465b.m72543a() != null ? "success" : "fail");
        DebugLogger.m72307i("AbstractPushNotification", sb.toString());
        return (Bitmap) c16585cM72465b.m72543a();
    }

    /* JADX INFO: renamed from: a */
    public String m73117a(MessageV3 messageV3) {
        String string = null;
        try {
            if (!TextUtils.isEmpty(messageV3.getNotificationMessage())) {
                string = new JSONObject(messageV3.getNotificationMessage()).getJSONObject("data").getJSONObject("extra").getString("fns");
            }
        } catch (Exception e) {
            DebugLogger.m72305e("AbstractPushNotification", "parse flyme notification setting error " + e.getMessage());
        }
        DebugLogger.m72307i("AbstractPushNotification", "current FlymeGreen notification setting is " + string);
        return string;
    }

    /* JADX INFO: renamed from: a */
    public final void m73118a(int i, String str, MessageV3 messageV3) {
        if (messageV3 == null || messageV3.getAdvertisementOption() == null || TextUtils.isEmpty(messageV3.getAdvertisementOption().getAdPackage())) {
            return;
        }
        DebugLogger.m72305e("AbstractPushNotification", "save ad and recovery package, uploadDataPackageName:" + str);
        C16658a c16658aM72381c = C16563b.m72373a(this.f62084a).m72381c();
        if (c16658aM72381c != null) {
            int priorityValidTime = messageV3.getAdvertisementOption().getPriorityValidTime();
            c16658aM72381c.m72980a(messageV3);
            c16658aM72381c.m72979a(i, m73113a(messageV3, m73129c(messageV3), m73133e(messageV3), m73134f(messageV3)), priorityValidTime);
        }
        messageV3.setUploadDataPackageName(str);
    }

    /* JADX INFO: renamed from: a */
    public void mo73119a(Notification.Builder builder, MessageV3 messageV3) {
    }

    /* JADX INFO: renamed from: a */
    public final void m73120a(Notification.Builder builder, MessageV3 messageV3, PendingIntent pendingIntent, PendingIntent pendingIntent2) {
        int statusBarIcon;
        builder.setContentTitle(messageV3.getTitle());
        builder.setContentText(messageV3.getContent());
        builder.setTicker(messageV3.getTitle());
        builder.setAutoCancel(true);
        if (MinSdkChecker.isSupportSendNotification()) {
            builder.setVisibility(1);
        }
        if (!MinSdkChecker.isSupportSetDrawableSmallIcon()) {
            PushNotificationBuilder pushNotificationBuilder = this.f62085b;
            if (pushNotificationBuilder != null && pushNotificationBuilder.getStatusBarIcon() != 0) {
                statusBarIcon = this.f62085b.getStatusBarIcon();
            }
            builder.setSmallIcon(statusBarIcon);
            builder.setContentIntent(pendingIntent);
            builder.setDeleteIntent(pendingIntent2);
        }
        Icon iconM73124b = m73124b(messageV3.getUploadDataPackageName());
        if (iconM73124b != null) {
            builder.setSmallIcon(iconM73124b);
            builder.setContentIntent(pendingIntent);
            builder.setDeleteIntent(pendingIntent2);
        } else {
            DebugLogger.m72305e("AbstractPushNotification", "cannot get " + messageV3.getUploadDataPackageName() + " smallIcon");
        }
        statusBarIcon = C16703c.m73164l(this.f62084a);
        builder.setSmallIcon(statusBarIcon);
        builder.setContentIntent(pendingIntent);
        builder.setDeleteIntent(pendingIntent2);
    }

    /* JADX INFO: renamed from: a */
    public void mo73121a(Notification notification, MessageV3 messageV3) {
    }

    /* JADX INFO: renamed from: a */
    public void mo73122a(Notification notification, MessageV3 messageV3, PendingIntent pendingIntent) {
    }

    /* JADX INFO: renamed from: a */
    public boolean m73123a() {
        return Thread.currentThread() == this.f62084a.getMainLooper().getThread();
    }

    @TargetApi(23)
    /* JADX INFO: renamed from: b */
    public final Icon m73124b(String str) {
        try {
            int identifier = this.f62084a.getPackageManager().getResourcesForApplication(str).getIdentifier(PushConstants.MZ_PUSH_NOTIFICATION_SMALL_ICON, "drawable", str);
            if (identifier == 0) {
                return null;
            }
            DebugLogger.m72307i("AbstractPushNotification", "get " + str + " smallIcon success resId " + identifier);
            return Icon.createWithResource(str, identifier);
        } catch (Exception e) {
            DebugLogger.m72305e("AbstractPushNotification", "cannot load smallIcon form package " + str + " Error message " + e.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m73125b(Context context, String str) {
        CharSequence applicationLabel;
        try {
            PackageManager packageManager = context.getPackageManager();
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 0);
            if (applicationInfo == null || (applicationLabel = packageManager.getApplicationLabel(applicationInfo)) == null) {
                return null;
            }
            return (String) applicationLabel;
        } catch (PackageManager.NameNotFoundException unused) {
            DebugLogger.m72305e("AbstractPushNotification", "can not find " + str + " application info");
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo73126b(Notification.Builder builder, MessageV3 messageV3) {
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: b */
    public final void m73127b(Notification notification, MessageV3 messageV3) {
        C16702b.m73144a(notification, true);
        C16702b.m73143a(notification, m73135g(messageV3));
        notification.extras.putString(PushConstants.EXTRA_ORIGINAL_NOTIFICATION_PACKAGE_NAME, messageV3.getUploadDataPackageName());
        notification.extras.putString(PushConstants.EXTRA_FLYME_GREEN_NOTIFICATION_SETTING, m73117a(messageV3));
        notification.extras.putString(PushConstants.NOTIFICATION_EXTRA_TASK_ID, messageV3.getTaskId());
        notification.extras.putString(PushConstants.NOTIFICATION_EXTRA_SEQ_ID, messageV3.getSeqId());
        notification.extras.putString(PushConstants.NOTIFICATION_EXTRA_DEVICE_ID, messageV3.getDeviceId());
        notification.extras.putString(PushConstants.NOTIFICATION_EXTRA_PUSH_TIMESTAMP, messageV3.getPushTimestamp());
        if (!TextUtils.isEmpty(this.f62085b.getAppLabel())) {
            DebugLogger.m72305e("AbstractPushNotification", "set app label " + this.f62085b.getAppLabel());
            notification.extras.putString(PushConstants.EXTRA_SUBSTITUTE_APP_NAME, this.f62085b.getAppLabel());
            return;
        }
        String strM73125b = m73125b(this.f62084a, messageV3.getUploadDataPackageName());
        DebugLogger.m72305e("AbstractPushNotification", "current package " + messageV3.getUploadDataPackageName() + " label is " + strM73125b);
        if (TextUtils.isEmpty(strM73125b)) {
            return;
        }
        notification.extras.putString(PushConstants.EXTRA_SUBSTITUTE_APP_NAME, strM73125b);
    }

    @Override // com.meizu.cloud.pushsdk.notification.InterfaceC16700c
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: b */
    public void mo73128b(MessageV3 messageV3) {
        String strM73136h = (messageV3.getAdvertisementOption() == null || TextUtils.isEmpty(messageV3.getAdvertisementOption().getAdPackage())) ? null : m73136h(messageV3);
        Notification notificationM73113a = m73113a(messageV3, m73129c(messageV3), m73133e(messageV3), m73134f(messageV3));
        int iAbs = Math.abs((int) System.currentTimeMillis());
        C16716a c16716aM73191a = C16716a.m73191a(messageV3);
        if (c16716aM73191a != null && c16716aM73191a.m73196a() != 0) {
            iAbs = c16716aM73191a.m73196a();
            DebugLogger.m72305e("AbstractPushNotification", "server notify id " + iAbs);
            if (!TextUtils.isEmpty(c16716aM73191a.m73199b())) {
                int iM73351i = C16735b.m73351i(this.f62084a, messageV3.getUploadDataPackageName(), c16716aM73191a.m73199b());
                DebugLogger.m72305e("AbstractPushNotification", "notifyKey " + c16716aM73191a.m73199b() + " preference notifyId is " + iM73351i);
                if (iM73351i != 0) {
                    DebugLogger.m72305e("AbstractPushNotification", "use preference notifyId " + iM73351i + " and cancel it");
                    this.f62086c.cancel(iM73351i);
                }
                DebugLogger.m72305e("AbstractPushNotification", "store new notifyId " + iAbs + " by notifyKey " + c16716aM73191a.m73199b());
                C16735b.m73335b(this.f62084a, messageV3.getUploadDataPackageName(), c16716aM73191a.m73199b(), iAbs);
            }
        }
        DebugLogger.m72305e("AbstractPushNotification", "current notify id " + iAbs);
        if (messageV3.isDiscard()) {
            if (C16735b.m73337c(this.f62084a, messageV3.getPackageName()) == 0) {
                C16735b.m73325a(this.f62084a, messageV3.getPackageName(), iAbs);
                DebugLogger.m72307i("AbstractPushNotification", "no notification show so put notification id " + iAbs);
            }
            if (!TextUtils.isEmpty(messageV3.getTaskId())) {
                if (C16735b.m73341d(this.f62084a, messageV3.getPackageName()) == 0) {
                    C16735b.m73334b(this.f62084a, messageV3.getPackageName(), Integer.valueOf(messageV3.getTaskId()).intValue());
                } else {
                    if (Integer.valueOf(messageV3.getTaskId()).intValue() < C16735b.m73341d(this.f62084a, messageV3.getPackageName())) {
                        DebugLogger.m72307i("AbstractPushNotification", "current package " + messageV3.getPackageName() + " task id " + messageV3.getTaskId() + " don't show notification");
                        return;
                    }
                    C16735b.m73334b(this.f62084a, messageV3.getPackageName(), Integer.valueOf(messageV3.getTaskId()).intValue());
                    iAbs = C16735b.m73337c(this.f62084a, messageV3.getPackageName());
                }
            }
            DebugLogger.m72307i("AbstractPushNotification", "current package " + messageV3.getPackageName() + " notificationId=" + iAbs + " taskId=" + messageV3.getTaskId());
        }
        if (messageV3.getAdvertisementOption() != null && !TextUtils.isEmpty(messageV3.getAdvertisementOption().getAdPackage())) {
            m73118a(iAbs, strM73136h, messageV3);
        }
        this.f62086c.notify(iAbs, notificationM73113a);
    }

    /* JADX INFO: renamed from: c */
    public final PendingIntent m73129c(MessageV3 messageV3) {
        return m73114a(messageV3, m73132d(messageV3) ? messageV3.getPackageName() : messageV3.getUploadDataPackageName());
    }

    /* JADX INFO: renamed from: c */
    public final void m73130c(Notification.Builder builder, MessageV3 messageV3) {
        boolean zIsSound;
        AdvanceSetting advanceSetting = messageV3.getAdvanceSetting();
        AdvanceSettingEx advanceSettingEx = messageV3.getAdvanceSettingEx();
        if (advanceSetting == null) {
            return;
        }
        if (advanceSettingEx == null || TextUtils.isEmpty(advanceSettingEx.getSoundTitle())) {
            zIsSound = advanceSetting.getNotifyType().isSound();
        } else {
            Uri uriM73149b = C16702b.m73149b(this.f62084a, advanceSettingEx.getSoundTitle());
            if (uriM73149b != null) {
                DebugLogger.m72305e("AbstractPushNotification", "advance setting builder, sound:" + uriM73149b);
                builder.setSound(uriM73149b);
                zIsSound = false;
            } else {
                zIsSound = true;
            }
        }
        if (advanceSetting.getNotifyType() != null) {
            boolean zIsVibrate = advanceSetting.getNotifyType().isVibrate();
            boolean zIsLights = advanceSetting.getNotifyType().isLights();
            if (zIsVibrate || zIsLights || zIsSound) {
                int i = zIsVibrate ? 2 : 0;
                if (zIsLights) {
                    i |= 4;
                }
                if (zIsSound) {
                    i |= 1;
                }
                DebugLogger.m72305e("AbstractPushNotification", "advance setting builder, defaults:" + i);
                builder.setDefaults(i);
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("advance setting builder, ongoing:");
        sb.append(!advanceSetting.isClearNotification());
        DebugLogger.m72305e("AbstractPushNotification", sb.toString());
        builder.setOngoing(!advanceSetting.isClearNotification());
        if (advanceSettingEx == null || !MinSdkChecker.isSupportNotificationBuild()) {
            return;
        }
        DebugLogger.m72305e("AbstractPushNotification", "advance setting builder, priority:" + advanceSettingEx.getPriorityDisplay());
        builder.setPriority(advanceSettingEx.getPriorityDisplay());
    }

    /* JADX INFO: renamed from: d */
    public final void m73131d(Notification.Builder builder, MessageV3 messageV3) {
        String str;
        String str2;
        int i;
        if (MinSdkChecker.isSupportNotificationChannel()) {
            AdvanceSetting advanceSetting = messageV3.getAdvanceSetting();
            AdvanceSettingEx advanceSettingEx = messageV3.getAdvanceSettingEx();
            int priorityDisplay = advanceSettingEx != null ? advanceSettingEx.getPriorityDisplay() : 0;
            if (Build.VERSION.SDK_INT >= 29 && advanceSetting.isHeadUpNotification() && advanceSettingEx.getPriorityDisplay() < 1) {
                priorityDisplay = 1;
            }
            if (priorityDisplay != -2) {
                i = 2;
                if (priorityDisplay == -1) {
                    str = "mz_push_notification_channel_low";
                    str2 = "MEIZUPUSHLOW";
                } else if (priorityDisplay == 1) {
                    str = "mz_push_notification_channel_high";
                    str2 = "MEIZUPUSHHIGH";
                    i = 4;
                } else if (priorityDisplay != 2) {
                    str = "mz_push_notification_channel";
                    str2 = "MEIZUPUSH";
                    i = 3;
                } else {
                    str = "mz_push_notification_channel_max";
                    str2 = "MEIZUPUSHMAX";
                    i = 5;
                }
            } else {
                str = "mz_push_notification_channel_min";
                str2 = "MEIZUPUSHMIN";
                i = 1;
            }
            Uri uriM73149b = advanceSettingEx.getSoundTitle() != null ? C16702b.m73149b(this.f62084a, advanceSettingEx.getSoundTitle()) : null;
            if (!advanceSetting.getNotifyType().isSound() && advanceSettingEx.getSoundTitle() == null) {
                str = str + "_mute";
                str2 = str2 + "_MUTE";
            } else if (uriM73149b != null) {
                String str3 = str + "_" + advanceSettingEx.getSoundTitle().toLowerCase();
                str2 = str2 + "_" + advanceSettingEx.getSoundTitle().toUpperCase();
                str = str3;
            }
            DebugLogger.m72305e("AbstractPushNotification", "notification channel builder, channelId: " + str + ", channelName: " + str2 + ", importance:" + i + ", sound: " + uriM73149b);
            NotificationChannel notificationChannel = new NotificationChannel(str, str2, i);
            notificationChannel.enableLights(true);
            notificationChannel.setLightColor(-16711936);
            notificationChannel.setShowBadge(true);
            if (!advanceSetting.getNotifyType().isSound() && advanceSettingEx.getSoundTitle() == null) {
                notificationChannel.setSound(null, Notification.AUDIO_ATTRIBUTES_DEFAULT);
            } else if (uriM73149b != null) {
                notificationChannel.setSound(uriM73149b, Notification.AUDIO_ATTRIBUTES_DEFAULT);
            }
            this.f62086c.createNotificationChannel(notificationChannel);
            builder.setChannelId(str);
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m73132d(MessageV3 messageV3) {
        if (messageV3.getAdvertisementOption() == null || TextUtils.isEmpty(messageV3.getAdvertisementOption().getAdPackage())) {
            return messageV3.getWhiteList() && !MzSystemUtils.isExistReceiver(this.f62084a, messageV3.getUploadDataPackageName(), PushConstants.MZ_PUSH_ON_MESSAGE_ACTION);
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final PendingIntent m73133e(MessageV3 messageV3) {
        Intent intent = new Intent();
        intent.setData(Uri.parse("custom://" + System.currentTimeMillis()));
        intent.putExtra(PushConstants.MZ_PUSH_PRIVATE_MESSAGE, messageV3);
        intent.putExtra("method", PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_NOTIFICATION_DELETE);
        intent.setClassName(messageV3.getPackageName(), MzSystemUtils.findReceiver(this.f62084a, PushConstants.MZ_PUSH_ON_MESSAGE_ACTION, messageV3.getPackageName()));
        intent.setAction(PushConstants.MZ_PUSH_ON_MESSAGE_ACTION);
        return PendingIntent.getBroadcast(this.f62084a, 0, intent, 1073741824);
    }

    /* JADX INFO: renamed from: f */
    public final PendingIntent m73134f(MessageV3 messageV3) {
        Intent intent = new Intent();
        intent.setData(Uri.parse("custom://" + System.currentTimeMillis()));
        intent.putExtra(PushConstants.MZ_PUSH_PRIVATE_MESSAGE, messageV3);
        intent.putExtra("method", PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_NOTIFICATION_CLOSE);
        intent.setClassName(messageV3.getPackageName(), MzSystemUtils.findReceiver(this.f62084a, PushConstants.MZ_PUSH_ON_MESSAGE_ACTION, messageV3.getPackageName()));
        intent.setAction(PushConstants.MZ_PUSH_ON_MESSAGE_ACTION);
        return PendingIntent.getBroadcast(this.f62084a, 0, intent, 1073741824);
    }

    /* JADX INFO: renamed from: g */
    public final PendingIntent m73135g(MessageV3 messageV3) {
        Intent intent = new Intent();
        intent.setData(Uri.parse("custom://" + System.currentTimeMillis()));
        intent.putExtra(PushConstants.MZ_PUSH_NOTIFICATION_STATE_MESSAGE, messageV3.getNotificationMessage());
        intent.putExtra(PushConstants.NOTIFICATION_EXTRA_TASK_ID, messageV3.getTaskId());
        intent.putExtra(PushConstants.NOTIFICATION_EXTRA_SEQ_ID, messageV3.getSeqId());
        intent.putExtra(PushConstants.NOTIFICATION_EXTRA_DEVICE_ID, messageV3.getDeviceId());
        intent.putExtra(PushConstants.NOTIFICATION_EXTRA_PUSH_TIMESTAMP, messageV3.getPushTimestamp());
        intent.putExtra(PushConstants.NOTIFICATION_EXTRA_SHOW_PACKAGE_NAME, messageV3.getUploadDataPackageName());
        intent.putExtra(PushConstants.MZ_PUSH_WHITE_LIST, messageV3.getWhiteList());
        intent.putExtra(PushConstants.MZ_PUSH_DELAYED_REPORT_MILLIS, messageV3.getDelayedReportMillis());
        intent.putExtra("method", "notification_state");
        intent.setClassName(messageV3.getPackageName(), MzSystemUtils.findReceiver(this.f62084a, PushConstants.MZ_PUSH_ON_MESSAGE_ACTION, messageV3.getPackageName()));
        intent.setAction(PushConstants.MZ_PUSH_ON_MESSAGE_ACTION);
        return PendingIntent.getBroadcast(this.f62084a, 0, intent, 1073741824);
    }

    /* JADX INFO: renamed from: h */
    public final String m73136h(MessageV3 messageV3) {
        if (messageV3 == null || messageV3.getAdvertisementOption() == null || TextUtils.isEmpty(messageV3.getAdvertisementOption().getAdPackage())) {
            return null;
        }
        String uploadDataPackageName = messageV3.getUploadDataPackageName();
        String adPackage = messageV3.getAdvertisementOption().getAdPackage();
        DebugLogger.m72305e("AbstractPushNotification", "again show old ad and replace package, uploadDataPackageName:" + uploadDataPackageName + ", adPackageName:" + adPackage);
        C16658a c16658aM72381c = C16563b.m72373a(this.f62084a).m72381c();
        if (c16658aM72381c != null) {
            c16658aM72381c.m72976a();
        }
        messageV3.setUploadDataPackageName(adPackage);
        return uploadDataPackageName;
    }
}
