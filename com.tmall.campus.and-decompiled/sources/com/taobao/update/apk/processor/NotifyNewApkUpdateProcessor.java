package com.taobao.update.apk.processor;

import android.text.TextUtils;
import android.util.Log;
import com.taobao.downloader.Downloader;
import com.taobao.downloader.request.Item;
import com.taobao.update.adapter.UserAction;
import com.taobao.update.apk.ApkUpdateContext;
import com.taobao.update.apk.MainUpdateData;
import com.taobao.update.apk.datalab.ApkEmasMonitor;
import com.taobao.update.framework.Processor;
import com.taobao.update.framework.UpdateRuntime;
import com.taobao.update.main.R$string;
import com.taobao.update.utils.UpdateUtils;
import com.varbto.utils.api.UtilConst;
import java.text.DecimalFormat;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes7.dex */
public class NotifyNewApkUpdateProcessor implements Processor<ApkUpdateContext> {
    public ApkEmasMonitor apkEmasMonitor = new ApkEmasMonitor();

    @Override // com.taobao.update.framework.Processor
    public void execute(final ApkUpdateContext apkUpdateContext) {
        MainUpdateData mainUpdateData = apkUpdateContext.mainUpdate;
        if (mainUpdateData == null || TextUtils.isEmpty(mainUpdateData.getDownloadUrl())) {
            apkUpdateContext.success = false;
            apkUpdateContext.errorCode = 31;
            Log.d("Updater", "no update");
            return;
        }
        String str = UpdateUtils.getStorePath(apkUpdateContext.context) + "/apkupdate/" + mainUpdateData.version;
        Item item = new Item();
        item.url = mainUpdateData.getDownloadUrl();
        item.size = mainUpdateData.size;
        item.md5 = mainUpdateData.md5;
        String localFile = Downloader.getInstance().getLocalFile(str, item);
        if (!TextUtils.isEmpty(localFile)) {
            Log.d("Updater", "apk has downloaded");
            apkUpdateContext.apkPath = localFile;
            return;
        }
        if (needDoNotify(apkUpdateContext)) {
            apkUpdateContext.hasNotified = true;
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            UserAction userAction = new UserAction() { // from class: com.taobao.update.apk.processor.NotifyNewApkUpdateProcessor.1
                @Override // com.taobao.update.adapter.UserAction
                public String getTitleText() {
                    return null;
                }

                @Override // com.taobao.update.adapter.UserAction
                public void onConfirm() {
                    NotifyNewApkUpdateProcessor.this.apkEmasMonitor.commitNotify(apkUpdateContext, "clickConfirm", Boolean.TRUE, null);
                    countDownLatch.countDown();
                }

                @Override // com.taobao.update.adapter.UserAction
                public void onCancel() {
                    if (apkUpdateContext.isForceUpdate()) {
                        NotifyNewApkUpdateProcessor.this.apkEmasMonitor.commitNotify(apkUpdateContext, "clickCancel", Boolean.TRUE, "ForceUpdate");
                        UpdateRuntime.doUIAlertForConfirm(UpdateUtils.getAppNameString(R$string.confirm_forceupdate_cancel, UpdateRuntime.sAppName), new UserAction() { // from class: com.taobao.update.apk.processor.NotifyNewApkUpdateProcessor.1.1
                            @Override // com.taobao.update.adapter.UserAction
                            public String getTitleText() {
                                return null;
                            }

                            @Override // com.taobao.update.adapter.UserAction
                            public void onConfirm() {
                                NotifyNewApkUpdateProcessor.this.apkEmasMonitor.commitNotify(apkUpdateContext, "ForceUpdateClickConfirm", Boolean.TRUE, null);
                                countDownLatch.countDown();
                            }

                            @Override // com.taobao.update.adapter.UserAction
                            public void onCancel() {
                                NotifyNewApkUpdateProcessor.this.apkEmasMonitor.commitNotify(apkUpdateContext, "ForceUpdateClickCancel", Boolean.TRUE, null);
                                C210151 c210151 = C210151.this;
                                ApkUpdateContext apkUpdateContext2 = apkUpdateContext;
                                apkUpdateContext2.success = false;
                                apkUpdateContext2.errorCode = -51;
                                countDownLatch.countDown();
                            }

                            @Override // com.taobao.update.adapter.UserAction
                            public String getConfirmText() {
                                return "立即下载";
                            }

                            @Override // com.taobao.update.adapter.UserAction
                            public String getCancelText() {
                                return "退出";
                            }
                        });
                    } else {
                        NotifyNewApkUpdateProcessor.this.apkEmasMonitor.commitNotify(apkUpdateContext, "clickCancel", Boolean.TRUE, null);
                        ApkUpdateContext apkUpdateContext2 = apkUpdateContext;
                        apkUpdateContext2.success = false;
                        apkUpdateContext2.errorCode = -51;
                        countDownLatch.countDown();
                    }
                }

                @Override // com.taobao.update.adapter.UserAction
                public String getConfirmText() {
                    return "立即下载";
                }

                @Override // com.taobao.update.adapter.UserAction
                public String getCancelText() {
                    return "取消";
                }
            };
            String str2 = mainUpdateData.info + "\n\n更新包大小：" + getSizeH(mainUpdateData.size);
            Log.d("Updater", "start to doUIAlertForConfirm");
            UpdateRuntime.doUIAlertForConfirm(str2, userAction);
            this.apkEmasMonitor.commitNotify(apkUpdateContext, "popUpdate", Boolean.TRUE, null);
            try {
                countDownLatch.await();
            } catch (InterruptedException e) {
                e.printStackTrace();
                this.apkEmasMonitor.commitNotify(apkUpdateContext, "popUpdate", Boolean.FALSE, "popUpdate failure");
            }
        }
    }

    public final boolean needDoNotify(ApkUpdateContext apkUpdateContext) {
        return !apkUpdateContext.isSilentUpdate();
    }

    public final String getSizeH(long j) {
        if (j / 1048576 > 0) {
            return "" + new DecimalFormat("#.##").format(j / 1048576.0f) + "MB";
        }
        long j2 = j / 1024;
        if (j2 > 0) {
            return "" + j2 + "KB";
        }
        return "" + j + UtilConst.CRASH_CAT_B;
    }
}
