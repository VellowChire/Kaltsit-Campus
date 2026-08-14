package com.taobao.update.instantpatch.flow;

import android.text.TextUtils;
import com.taobao.downloader.Downloader;
import com.taobao.downloader.request.DownloadListener;
import com.taobao.downloader.request.DownloadRequest;
import com.taobao.downloader.request.Item;
import com.taobao.downloader.request.Param;
import com.taobao.update.instantpatch.InstantUpdateContext;
import com.taobao.update.instantpatch.model.InstantUpdateInfo;
import com.taobao.update.utils.Md5Util;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes7.dex */
public class PatchDownloader {
    public InstantUpdateContext context;

    public PatchDownloader(InstantUpdateContext instantUpdateContext) {
        this.context = instantUpdateContext;
    }

    public void download(InstantUpdateInfo instantUpdateInfo) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        DownloadRequest downloadRequest = new DownloadRequest();
        Item item = new Item(instantUpdateInfo.patchUrl);
        item.md5 = instantUpdateInfo.md5;
        item.size = Long.valueOf(instantUpdateInfo.size).longValue();
        Param param = new Param();
        param.fileStorePath = this.context.getPatchPath();
        param.bizId = "instantpatch";
        param.priority = 10;
        downloadRequest.downloadParam = param;
        ArrayList arrayList = new ArrayList();
        downloadRequest.downloadList = arrayList;
        arrayList.add(item);
        Downloader.getInstance().download(downloadRequest, new InstantPatchDownloaderListener(countDownLatch));
        try {
            countDownLatch.await();
            InstantUpdateContext instantUpdateContext = this.context;
            if (instantUpdateContext.success && !Md5Util.isMd5Same(instantUpdateInfo.md5, instantUpdateContext.path)) {
                InstantUpdateContext instantUpdateContext2 = this.context;
                instantUpdateContext2.success = false;
                instantUpdateContext2.errorMsg = "download fail: md5 mismatch";
            }
        } catch (Throwable th) {
            th.printStackTrace();
            InstantUpdateContext instantUpdateContext3 = this.context;
            instantUpdateContext3.success = false;
            instantUpdateContext3.errorMsg = th.getMessage();
        }
        if (TextUtils.isEmpty(this.context.path) || !new File(this.context.path).exists()) {
            InstantUpdateContext instantUpdateContext4 = this.context;
            instantUpdateContext4.success = false;
            instantUpdateContext4.errorMsg = "download fail";
        }
    }

    public class InstantPatchDownloaderListener implements DownloadListener {
        public CountDownLatch latch;

        @Override // com.taobao.downloader.request.DownloadListener
        public void onDownloadProgress(int i) {
        }

        public InstantPatchDownloaderListener(CountDownLatch countDownLatch) {
            this.latch = countDownLatch;
        }

        @Override // com.taobao.downloader.request.DownloadListener
        public void onDownloadError(String str, int i, String str2) {
            PatchDownloader.this.context.success = false;
            PatchDownloader.this.context.errorMsg = str2;
            PatchDownloader.this.context.errorCode = i;
            CountDownLatch countDownLatch = this.latch;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }

        @Override // com.taobao.downloader.request.DownloadListener
        public void onDownloadFinish(String str, String str2) {
            PatchDownloader.this.context.path = str2;
        }

        @Override // com.taobao.downloader.request.DownloadListener
        public void onFinish(boolean z) {
            CountDownLatch countDownLatch = this.latch;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
            PatchDownloader.this.context.success = z;
        }
    }
}
