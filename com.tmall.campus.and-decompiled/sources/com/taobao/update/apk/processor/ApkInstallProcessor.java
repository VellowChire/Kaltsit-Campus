package com.taobao.update.apk.processor;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.util.Log;
import com.byazt.p439il.AdBaseConstants;
import com.taobao.update.adapter.UserAction;
import com.taobao.update.apk.ApkUpdateContext;
import com.taobao.update.apk.datalab.ApkEmasMonitor;
import com.taobao.update.apk.history.ApkUpdateHistory;
import com.taobao.update.framework.Processor;
import com.taobao.update.framework.UpdateRuntime;
import com.taobao.update.main.R$string;
import com.taobao.update.provider.UpdateProvider;
import com.taobao.update.utils.UpdateUtils;
import java.io.File;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes7.dex */
public class ApkInstallProcessor implements Processor<ApkUpdateContext> {
    public ApkEmasMonitor apkEmasMonitor = new ApkEmasMonitor();

    @Override // com.taobao.update.framework.Processor
    public void execute(final ApkUpdateContext apkUpdateContext) {
        if (UpdateRuntime.forceInstallAfaterDownload) {
            this.apkEmasMonitor.commitNotify(apkUpdateContext, "install", Boolean.TRUE, "forceInstall");
            doInstall(apkUpdateContext);
            return;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        UpdateRuntime.doUIAlertForConfirm(apkUpdateContext.hasNotified ? UpdateUtils.getAppNameString(R$string.update_notification_finish, UpdateRuntime.sAppName) : UpdateUtils.getAppNameString(R$string.confirm_install_hint1, UpdateRuntime.sAppName), new UserAction() { // from class: com.taobao.update.apk.processor.ApkInstallProcessor.1
            @Override // com.taobao.update.adapter.UserAction
            public void onConfirm() {
                ApkInstallProcessor.this.apkEmasMonitor.commitNotify(apkUpdateContext, "installConfirm", Boolean.TRUE, null);
                ApkInstallProcessor.this.doInstall(apkUpdateContext);
                countDownLatch.countDown();
            }

            @Override // com.taobao.update.adapter.UserAction
            public void onCancel() {
                if (apkUpdateContext.isForceUpdate()) {
                    ApkInstallProcessor.this.apkEmasMonitor.commitNotify(apkUpdateContext, "installCancel", Boolean.TRUE, "ForceInstall");
                    UpdateRuntime.doUIAlertForConfirm(UpdateUtils.getAppNameString(R$string.confirm_forceupdate_install, UpdateRuntime.sAppName), new UserAction() { // from class: com.taobao.update.apk.processor.ApkInstallProcessor.1.1
                        @Override // com.taobao.update.adapter.UserAction
                        public void onConfirm() {
                            ApkInstallProcessor.this.apkEmasMonitor.commitNotify(apkUpdateContext, "ForceInstallClickConfirm", Boolean.TRUE, null);
                            C210131 c210131 = C210131.this;
                            ApkInstallProcessor.this.doInstall(apkUpdateContext);
                            countDownLatch.countDown();
                        }

                        @Override // com.taobao.update.adapter.UserAction
                        public void onCancel() {
                            ApkInstallProcessor.this.apkEmasMonitor.commitNotify(apkUpdateContext, "ForceInstallClickCancel", Boolean.TRUE, null);
                            C210131 c210131 = C210131.this;
                            ApkUpdateContext apkUpdateContext2 = apkUpdateContext;
                            apkUpdateContext2.errorCode = -51;
                            ApkInstallProcessor.this.doCancel(apkUpdateContext2);
                            countDownLatch.countDown();
                        }

                        @Override // com.taobao.update.adapter.UserAction
                        public String getConfirmText() {
                            return "立即安装";
                        }

                        @Override // com.taobao.update.adapter.UserAction
                        public String getCancelText() {
                            return "退出";
                        }

                        @Override // com.taobao.update.adapter.UserAction
                        public String getTitleText() {
                            return "提醒";
                        }
                    });
                } else {
                    ApkInstallProcessor.this.apkEmasMonitor.commitNotify(apkUpdateContext, "installCancel", Boolean.TRUE, null);
                    ApkUpdateContext apkUpdateContext2 = apkUpdateContext;
                    apkUpdateContext2.success = false;
                    apkUpdateContext2.errorCode = -51;
                    countDownLatch.countDown();
                }
            }

            @Override // com.taobao.update.adapter.UserAction
            public String getConfirmText() {
                return "立即安装";
            }

            @Override // com.taobao.update.adapter.UserAction
            public String getCancelText() {
                return "取消";
            }

            @Override // com.taobao.update.adapter.UserAction
            public String getTitleText() {
                return "安装";
            }
        });
        this.apkEmasMonitor.commitNotify(apkUpdateContext, "popInstall", Boolean.TRUE, null);
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            this.apkEmasMonitor.commitNotify(apkUpdateContext, "popInstall", Boolean.FALSE, "popInstall failure");
            e.printStackTrace();
        }
    }

    public final void doInstall(ApkUpdateContext apkUpdateContext) {
        ApkUpdateHistory.Data data = new ApkUpdateHistory.Data();
        data.fromVersion = UpdateUtils.getVersionName();
        data.toVersion = apkUpdateContext.mainUpdate.version;
        data.ext = apkUpdateContext.apkPath;
        ApkUpdateHistory.update(data);
        File file = new File(apkUpdateContext.apkPath);
        if (file.exists()) {
            String path = file.getPath();
            int iIndexOf = path.indexOf("apkupdate");
            if (iIndexOf > -1) {
                path = path.substring(0, iIndexOf + 9);
            }
            try {
                Runtime.getRuntime().exec("chmod -R 775 " + path);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        } else {
            Log.i("ApkInstallProcess", "no exists doInstall apkPath=" + apkUpdateContext.apkPath);
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setFlags(268435456);
        Uri uriForFile = UpdateProvider.getUriForFile(apkUpdateContext.context, new File(apkUpdateContext.apkPath));
        intent.addFlags(1);
        Iterator<ResolveInfo> it = apkUpdateContext.context.getPackageManager().queryIntentActivities(intent, 65536).iterator();
        while (it.hasNext()) {
            apkUpdateContext.context.grantUriPermission(it.next().activityInfo.packageName, uriForFile, 1);
        }
        intent.setDataAndType(uriForFile, AdBaseConstants.MIME_APK);
        if (!apkUpdateContext.context.getPackageManager().canRequestPackageInstalls()) {
            try {
                startInstallPermissionSettingActivity(apkUpdateContext.context);
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                return;
            }
        }
        apkUpdateContext.context.startActivity(intent);
    }

    public final void doCancel(ApkUpdateContext apkUpdateContext) {
        apkUpdateContext.success = false;
        apkUpdateContext.errorCode = -51;
    }

    public final void startInstallPermissionSettingActivity(Context context) {
        Intent intent = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + context.getPackageName()));
        intent.addFlags(268435456);
        context.startActivity(intent);
    }
}
