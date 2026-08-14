package com.taobao.downloader.download.impl;

import android.app.DownloadManager;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.anythink.core.common.p119f.C4594s;
import com.taobao.android.sopatch.common.Constants;
import com.taobao.downloader.Configuration;
import com.taobao.downloader.download.IDownloader;
import com.taobao.downloader.download.IListener;
import com.taobao.downloader.request.task.SingleTask;
import com.taobao.downloader.util.LogUtil;
import java.io.File;

/* JADX INFO: loaded from: classes6.dex */
public class DMDownloader implements IDownloader {
    public ContentObserver downloadChangeObserver;
    public long mDownloadId;
    public IListener mListener;
    public SingleTask mTask;
    public static DownloadManager downloadManager = (DownloadManager) Configuration.sContext.getSystemService(Constants.Stage.DOWNLOAD);
    public static final Uri CONTENT_URI = Uri.parse("content://downloads/my_downloads");

    @Override // com.taobao.downloader.download.IDownloader
    public void download(SingleTask singleTask, IListener iListener) {
        this.mListener = iListener;
        this.mTask = singleTask;
        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(singleTask.item.url));
        int i = singleTask.param.network;
        int i2 = (i & 2) == 2 ? 1 : 0;
        if ((i & 1) == 1 || (i & 4) == 4) {
            i2 |= 2;
        }
        request.setAllowedNetworkTypes(i2);
        if ((singleTask.param.network & 4) != 4) {
            request.setAllowedOverMetered(false);
        }
        if (!TextUtils.isEmpty(singleTask.param.title)) {
            request.setTitle(singleTask.param.title);
            request.setDescription(singleTask.param.description);
        }
        String fileName = singleTask.getFileName();
        request.setDestinationUri(Uri.fromFile(new File(singleTask.storeDir + "/" + fileName)));
        this.mTask.storeFilePath = singleTask.storeDir + "/" + fileName;
        if (!singleTask.param.notificationUI) {
            request.setVisibleInDownloadsUi(false);
            if (hasPermission()) {
                request.setNotificationVisibility(2);
            }
        } else {
            request.setNotificationVisibility(this.mTask.param.notificationVisibility);
        }
        this.mDownloadId = downloadManager.enqueue(request);
        this.downloadChangeObserver = new ContentObserver(null) { // from class: com.taobao.downloader.download.impl.DMDownloader.1
            @Override // android.database.ContentObserver
            public void onChange(boolean z) {
                DMDownloader.this.queryDownloadStatus();
            }
        };
        Configuration.sContext.getContentResolver().registerContentObserver(CONTENT_URI, true, this.downloadChangeObserver);
    }

    public final boolean hasPermission() {
        return Configuration.sContext.checkCallingOrSelfPermission("android.permission.DOWNLOAD_WITHOUT_NOTIFICATION") == 0;
    }

    public final void queryDownloadStatus() {
        if (this.mDownloadId <= 0) {
            return;
        }
        DownloadManager.Query query = new DownloadManager.Query();
        query.setFilterById(this.mDownloadId);
        Cursor cursorQuery = downloadManager.query(query);
        if (cursorQuery == null || !cursorQuery.moveToFirst()) {
            return;
        }
        int i = cursorQuery.getInt(cursorQuery.getColumnIndex("status"));
        int columnIndex = cursorQuery.getColumnIndex("reason");
        int columnIndex2 = cursorQuery.getColumnIndex("title");
        int columnIndex3 = cursorQuery.getColumnIndex(C4594s.a.f12189f);
        int columnIndex4 = cursorQuery.getColumnIndex("bytes_so_far");
        String string = cursorQuery.getString(columnIndex2);
        int i2 = cursorQuery.getInt(columnIndex3);
        int i3 = cursorQuery.getInt(columnIndex4);
        cursorQuery.getInt(columnIndex);
        this.mListener.onProgress(i3);
        LogUtil.debug("tag", string + "\nDownloaded " + i3 + " / " + i2, new Object[0]);
        if (i == 1) {
            LogUtil.debug("tag", "STATUS_PENDING", new Object[0]);
        } else if (i != 2) {
            if (i != 4) {
                if (i != 8) {
                    if (i != 16) {
                        return;
                    }
                    LogUtil.debug("tag", "STATUS_FAILED", new Object[0]);
                    return;
                }
                String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("local_filename"));
                if (!TextUtils.isEmpty(string2)) {
                    this.mTask.storeFilePath = string2;
                }
                SingleTask singleTask = this.mTask;
                singleTask.success = true;
                this.mListener.onResult(singleTask);
                destroy();
                return;
            }
            LogUtil.debug("tag", "STATUS_PAUSED", new Object[0]);
            LogUtil.debug("tag", "STATUS_PENDING", new Object[0]);
        }
        LogUtil.debug("tag", "STATUS_RUNNING", new Object[0]);
    }

    public final void destroy() {
        if (this.downloadChangeObserver != null) {
            Configuration.sContext.getContentResolver().unregisterContentObserver(this.downloadChangeObserver);
        }
    }
}
