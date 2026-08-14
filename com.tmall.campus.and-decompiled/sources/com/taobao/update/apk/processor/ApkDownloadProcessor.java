package com.taobao.update.apk.processor;

import android.text.TextUtils;
import android.util.Log;
import com.taobao.downloader.Downloader;
import com.taobao.downloader.request.DownloadListener;
import com.taobao.downloader.request.DownloadRequest;
import com.taobao.downloader.request.Item;
import com.taobao.downloader.request.Param;
import com.taobao.update.adapter.UINotify;
import com.taobao.update.apk.ApkUpdateContext;
import com.taobao.update.apk.MainUpdateData;
import com.taobao.update.framework.BeanFactory;
import com.taobao.update.framework.Processor;
import com.taobao.update.utils.MainThreadExecutor;
import com.taobao.update.utils.UpdateUtils;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes7.dex */
public class ApkDownloadProcessor implements Processor<ApkUpdateContext> {

    /* JADX INFO: renamed from: id */
    public int f71333id = 0;
    public UINotify notify;

    @Override // com.taobao.update.framework.Processor
    public void execute(ApkUpdateContext apkUpdateContext) {
        if (TextUtils.isEmpty(apkUpdateContext.apkPath)) {
            MainUpdateData mainUpdateData = apkUpdateContext.mainUpdate;
            String str = UpdateUtils.getStorePath(apkUpdateContext.context) + "/apkupdate/";
            String str2 = str + mainUpdateData.version;
            try {
                Runtime.getRuntime().exec("chmod 775 " + str);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            try {
                Runtime.getRuntime().exec("chmod 775 " + str2);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            ArrayList arrayList = new ArrayList(1);
            Item item = new Item();
            arrayList.add(item);
            item.url = mainUpdateData.getDownloadUrl();
            item.size = mainUpdateData.size;
            item.md5 = mainUpdateData.md5;
            Param param = new Param();
            DownloadRequest downloadRequest = new DownloadRequest();
            downloadRequest.downloadList = arrayList;
            downloadRequest.downloadParam = param;
            param.network = 7;
            param.fileStorePath = str2;
            param.callbackCondition = 0;
            param.bizId = "apkupdate";
            param.priority = 20;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            this.f71333id = Downloader.getInstance().download(downloadRequest, getListener(countDownLatch, apkUpdateContext, apkUpdateContext.hasNotified));
            try {
                countDownLatch.await();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public DownloadListener getListener(final CountDownLatch countDownLatch, final ApkUpdateContext apkUpdateContext, final boolean z) {
        return new DownloadListener() { // from class: com.taobao.update.apk.processor.ApkDownloadProcessor.1
            public int lastProgress = -1;

            @Override // com.taobao.downloader.request.DownloadListener
            public void onDownloadProgress(int i) {
                Log.d("ApkDownloadProcessor", "on process " + i);
                if (!z || this.lastProgress == i) {
                    return;
                }
                this.lastProgress = i;
                ApkDownloadProcessor.this.doUIUpdateProgress(i, apkUpdateContext.isForceUpdate());
            }

            @Override // com.taobao.downloader.request.DownloadListener
            public void onDownloadError(String str, int i, String str2) {
                if (z) {
                    ApkDownloadProcessor.this.doUIError(str2, apkUpdateContext.isForceUpdate());
                }
                Log.d("ApkDownloadProcessor", "onDownloadError " + i + ">" + str2);
            }

            @Override // com.taobao.downloader.request.DownloadListener
            public void onDownloadFinish(String str, String str2) {
                if (z) {
                    ApkDownloadProcessor.this.doUISuccess(str2, apkUpdateContext.isForceUpdate());
                }
                apkUpdateContext.apkPath = str2;
                Log.d("ApkDownloadProcessor", "onDownloadFinish " + str2);
            }

            @Override // com.taobao.downloader.request.DownloadListener
            public void onFinish(boolean z2) {
                Log.d("ApkDownloadProcessor", "onFinish " + z2);
                apkUpdateContext.success = z2;
                countDownLatch.countDown();
            }
        };
    }

    public final void doUIUpdateProgress(final int i, boolean z) {
        if (isNotSystemNofity(z)) {
            MainThreadExecutor.execute(new Runnable() { // from class: com.taobao.update.apk.processor.ApkDownloadProcessor.2
                @Override // java.lang.Runnable
                public void run() {
                    ApkDownloadProcessor.this.getNotify(true).notifyDownloadProgress(i);
                }
            });
        } else {
            getNotify(false).notifyDownloadProgress(i);
        }
    }

    public final void doUIError(final String str, final boolean z) {
        MainThreadExecutor.execute(new Runnable() { // from class: com.taobao.update.apk.processor.ApkDownloadProcessor.3
            @Override // java.lang.Runnable
            public void run() {
                ApkDownloadProcessor.this.getNotify(z).notifyDownloadError(TextUtils.isEmpty(str) ? "下载失败" : str);
            }
        });
    }

    public final void doUISuccess(final String str, final boolean z) {
        MainThreadExecutor.execute(new Runnable() { // from class: com.taobao.update.apk.processor.ApkDownloadProcessor.4
            @Override // java.lang.Runnable
            public void run() {
                ApkDownloadProcessor.this.getNotify(z).notifyDownloadFinish(str);
            }
        });
    }

    public final UINotify getNotify(boolean z) {
        UINotify uINotify = this.notify;
        if (uINotify != null) {
            return uINotify;
        }
        if (z) {
            this.notify = (UINotify) BeanFactory.getInstance(AgooConstants.MESSAGE_NOTIFICATION, UINotify.class);
        } else {
            this.notify = (UINotify) BeanFactory.getInstance("sysnotify", UINotify.class);
        }
        return this.notify;
    }

    public final boolean isNotSystemNofity(boolean z) {
        return !UpdateUtils.isNotificationPermissioned() || z;
    }
}
