package com.taobao.downloader.wrapper;

import com.taobao.downloader.request.DownloadListener;
import com.taobao.downloader.request.DownloadRequest;
import com.taobao.downloader.request.task.SingleTask;
import com.taobao.downloader.util.LogUtil;
import com.taobao.downloader.util.MonitorUtil;

/* JADX INFO: loaded from: classes6.dex */
public class CallbackWrapper implements Runnable {
    public String bizId;
    public DownloadListener downloadListener;
    public String errorCode;
    public String errorMsg;
    public boolean hasError;
    public int onResultCount;
    public DownloadRequest request;
    public SingleTask task;

    public CallbackWrapper(String str, DownloadRequest downloadRequest, DownloadListener downloadListener) {
        this.bizId = str;
        this.request = downloadRequest;
        this.downloadListener = downloadListener;
    }

    public void setTask(SingleTask singleTask) {
        this.task = singleTask;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            SingleTask singleTask = this.task;
            if (singleTask == null) {
                return;
            }
            if (singleTask.success) {
                LogUtil.debug("listener.onDownloadFinish", "task on result {}", singleTask);
                DownloadListener downloadListener = this.downloadListener;
                SingleTask singleTask2 = this.task;
                downloadListener.onDownloadFinish(singleTask2.item.url, singleTask2.storeFilePath);
            } else {
                LogUtil.debug("listener.onDownloadError", "task on result {}", singleTask);
                DownloadListener downloadListener2 = this.downloadListener;
                SingleTask singleTask3 = this.task;
                downloadListener2.onDownloadError(singleTask3.item.url, singleTask3.errorCode, singleTask3.errorMsg);
                this.hasError = true;
                this.errorCode = String.valueOf(this.task.errorCode);
                this.errorMsg = this.task.item.url;
            }
            int i = this.onResultCount + 1;
            this.onResultCount = i;
            if (i == this.request.downloadList.size()) {
                LogUtil.debug("listener.onFinish", "task on result {},", this.task);
                if (this.hasError) {
                    MonitorUtil.monitorFail("allcallback", this.task.param.from + this.bizId, this.errorCode, this.errorMsg);
                } else {
                    MonitorUtil.monitorSuccess("allcallback", this.task.param.from + this.bizId);
                }
                this.downloadListener.onFinish(!this.hasError);
            }
        } catch (Throwable th) {
            LogUtil.error("callbak", "on callback ", th);
        }
    }
}
