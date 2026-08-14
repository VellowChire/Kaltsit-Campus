package com.taobao.downloader.wrapper;

import com.taobao.downloader.request.DownloadListener;
import com.taobao.downloader.request.DownloadRequest;
import com.taobao.downloader.request.Item;
import com.taobao.downloader.request.task.SingleTask;
import com.taobao.downloader.request.task.TaskListener;
import com.taobao.downloader.util.ThreadUtil;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class ListenerWrapper implements TaskListener {
    public String bizId;
    public CallbackWrapper callbackWrapper;
    public DownloadListener downloadListener;
    public long mFinishSize;
    public long mTotalSize;
    public DownloadRequest request;

    public ListenerWrapper(DownloadRequest downloadRequest, DownloadListener downloadListener) {
        this.request = downloadRequest;
        this.downloadListener = downloadListener;
        String str = downloadRequest.downloadParam.bizId;
        this.bizId = str;
        this.callbackWrapper = new CallbackWrapper(str, downloadRequest, downloadListener);
    }

    @Override // com.taobao.downloader.download.IListener
    public void onProgress(long j) {
        DownloadListener downloadListener;
        geDLTotalSize();
        long j2 = this.mTotalSize;
        if (0 == j2 || (downloadListener = this.downloadListener) == null) {
            return;
        }
        int i = (int) (((this.mFinishSize + j) * 100) / j2);
        if (i > 100) {
            i = 100;
        }
        downloadListener.onDownloadProgress(i);
    }

    public final long geDLTotalSize() {
        long j = this.mTotalSize;
        if (0 != j) {
            return j;
        }
        Iterator<Item> it = this.request.downloadList.iterator();
        long j2 = 0;
        while (it.hasNext()) {
            long j3 = it.next().size;
            if (j3 <= 0) {
                return 0L;
            }
            j2 += j3;
        }
        this.mTotalSize = j2;
        return j2;
    }

    @Override // com.taobao.downloader.download.IListener
    public void onResult(SingleTask singleTask) {
        this.mFinishSize += singleTask.item.size;
        if (this.downloadListener == null) {
            return;
        }
        this.callbackWrapper.setTask(singleTask);
        ThreadUtil.execute(this.callbackWrapper, true);
    }
}
