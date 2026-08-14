package com.taobao.update.adapter.impl;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.autonavi.amap.mapcore.AMapEngineUtils;
import com.byazt.p439il.AdBaseConstants;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.tao.update.common.R$string;
import com.taobao.update.adapter.UINotify;
import com.taobao.update.framework.UpdateRuntime;
import com.taobao.update.provider.UpdateProvider;
import com.taobao.update.utils.UpdateUtils;
import java.io.File;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class UISysNotifyImpl implements UINotify {
    public UpdateNotification progressNotification;

    @Override // com.taobao.update.adapter.UINotify
    public void notifyDownloadError(String str) {
        reset();
        new UpdateNotification(UpdateRuntime.getContext()).error(str);
    }

    @Override // com.taobao.update.adapter.UINotify
    public void notifyDownloadFinish(String str) {
        reset();
        new UpdateNotification(UpdateRuntime.getContext()).finish(str);
    }

    @Override // com.taobao.update.adapter.UINotify
    public void notifyDownloadProgress(int i) {
        if (this.progressNotification == null) {
            this.progressNotification = new UpdateNotification(UpdateRuntime.getContext());
        }
        this.progressNotification.updateProgress(i);
    }

    private void reset() {
        this.progressNotification = null;
    }

    public static class UpdateNotification {
        public Notification.Builder mBuilder;
        public Context mContext;
        public NotificationManager mNotificationManager;
        public int mNotificationId = 34858;
        public String mChannelId = "update_channel_" + this.mNotificationId;

        public UpdateNotification(Context context) {
            this.mContext = context;
            this.mNotificationManager = (NotificationManager) context.getSystemService(RemoteMessageConst.NOTIFICATION);
            this.mNotificationManager.createNotificationChannel(new NotificationChannel(this.mChannelId, "更新部署", 2));
            this.mBuilder = new Notification.Builder(UpdateRuntime.getContext());
        }

        public void updateProgress(int i) {
            if (UpdateUtils.isNotificationPermissioned()) {
                this.mBuilder.setContentTitle("更新包下载中...").setContentText(UpdateUtils.getAppNameString(R$string.update_notification_downloading, UpdateRuntime.sAppName) + i + "%").setSmallIcon(UpdateRuntime.sLogoResourceId);
                this.mBuilder.setChannelId(this.mChannelId);
                this.mBuilder.setProgress(100, i, false);
                this.mNotificationManager.notify(this.mNotificationId, this.mBuilder.build());
                if (i == 100) {
                    this.mNotificationManager.cancel(this.mNotificationId);
                    this.mBuilder.setContentTitle("更新包校验中...").setContentText(UpdateUtils.getAppNameString(R$string.update_notification_finish, UpdateRuntime.sAppName)).setSmallIcon(UpdateRuntime.sLogoResourceId);
                    this.mBuilder.setChannelId(this.mChannelId);
                    this.mBuilder.setProgress(0, 0, false);
                    this.mNotificationManager.notify(this.mNotificationId, this.mBuilder.build());
                }
            }
        }

        public void finish(String str) {
            if (UpdateUtils.isNotificationPermissioned()) {
                this.mBuilder.setContentTitle("点击安装").setContentText(UpdateUtils.getAppNameString(R$string.update_notification_finish, UpdateRuntime.sAppName)).setSmallIcon(UpdateRuntime.sLogoResourceId);
                this.mBuilder.setProgress(0, 0, false);
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setFlags(268435456);
                try {
                    Uri uriForFile = UpdateProvider.getUriForFile(this.mContext, new File(str));
                    intent.addFlags(1);
                    Iterator<ResolveInfo> it = this.mContext.getPackageManager().queryIntentActivities(intent, 65536).iterator();
                    while (it.hasNext()) {
                        this.mContext.grantUriPermission(it.next().activityInfo.packageName, uriForFile, 1);
                    }
                    intent.setDataAndType(uriForFile, AdBaseConstants.MIME_APK);
                    this.mBuilder.setContentIntent(PendingIntent.getActivity(this.mContext, 0, intent, AMapEngineUtils.HALF_MAX_P20_WIDTH));
                    this.mBuilder.setChannelId(this.mChannelId);
                    this.mNotificationManager.notify(this.mNotificationId, this.mBuilder.build());
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }

        public void error(String str) {
            if (UpdateUtils.isNotificationPermissioned()) {
                this.mBuilder.setContentText(UpdateUtils.getAppNameString(R$string.update_notification_fail, UpdateRuntime.sAppName)).setProgress(0, 0, false).setSmallIcon(UpdateRuntime.sLogoResourceId);
                this.mBuilder.setChannelId(this.mChannelId);
                this.mNotificationManager.notify(this.mNotificationId, this.mBuilder.build());
            }
        }
    }
}
