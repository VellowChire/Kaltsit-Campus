package com.taobao.downloader;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.downloader.adpater.FileCacheManager;
import com.taobao.downloader.adpater.impl.SimpleDownloadFactory;
import com.taobao.downloader.adpater.impl.SimpleFileCacheManager;
import com.taobao.downloader.adpater.impl.SimpleTaskManager;
import com.taobao.downloader.request.DownloadListener;
import com.taobao.downloader.request.DownloadRequest;
import com.taobao.downloader.request.Item;
import com.taobao.downloader.request.Param;
import com.taobao.downloader.request.task.SingleTask;
import com.taobao.downloader.request.task.TaskParam;
import com.taobao.downloader.util.FileUtil;
import com.taobao.downloader.util.IdGenerator;
import com.taobao.downloader.util.LogUtil;
import com.taobao.downloader.util.MonitorUtil;
import com.taobao.downloader.wrapper.ListenerWrapper;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class Downloader {
    public static Downloader downloader;

    public static Downloader getInstance() {
        if (downloader == null) {
            downloader = new Downloader();
            if (Configuration.downloadFactory == null) {
                Configuration.downloadFactory = new SimpleDownloadFactory();
            }
            if (Configuration.taskManager == null) {
                Configuration.taskManager = new SimpleTaskManager();
            }
            if (Configuration.fileCacheManager == null) {
                Configuration.fileCacheManager = new SimpleFileCacheManager();
            }
        }
        return downloader;
    }

    public int download(DownloadRequest downloadRequest, DownloadListener downloadListener) {
        FileCacheManager fileCacheManager;
        LogUtil.debug("api", " invoke download api  {}", downloadRequest);
        if (downloadRequest != null && TextUtils.isEmpty(downloadRequest.downloadParam.fileStorePath) && (fileCacheManager = Configuration.fileCacheManager) != null) {
            downloadRequest.downloadParam.fileStorePath = fileCacheManager.getTmpCache();
        }
        if (downloadRequest == null || !downloadRequest.validate()) {
            if (downloadListener != null) {
                downloadListener.onFinish(false);
            }
            MonitorUtil.monitorFail(AtomString.ATOM_add, "paramerror", null, null);
            return -100;
        }
        Context context = Configuration.sContext;
        TaskParam taskParam = new TaskParam();
        taskParam.taskId = IdGenerator.nextId();
        taskParam.userParam = downloadRequest.downloadParam;
        taskParam.inputItems = downloadRequest.downloadList;
        taskParam.listener = new ListenerWrapper(downloadRequest, downloadListener);
        ArrayList arrayList = new ArrayList();
        for (Item item : downloadRequest.downloadList) {
            SingleTask singleTask = new SingleTask();
            singleTask.item = item;
            Param param = downloadRequest.downloadParam;
            singleTask.param = param;
            singleTask.storeDir = param.fileStorePath;
            arrayList.add(singleTask);
        }
        Configuration.taskManager.addTask(arrayList, taskParam);
        return taskParam.taskId;
    }

    public String getLocalFile(String str, Item item) {
        return FileUtil.getLocalFile(str, item);
    }
}
