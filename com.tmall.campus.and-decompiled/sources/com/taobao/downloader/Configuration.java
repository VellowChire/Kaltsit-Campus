package com.taobao.downloader;

import android.content.Context;
import com.taobao.downloader.adpater.DownloadFactory;
import com.taobao.downloader.adpater.FileCacheManager;
import com.taobao.downloader.adpater.TaskManager;
import com.taobao.downloader.download.protocol.DLConnection;

/* JADX INFO: loaded from: classes6.dex */
public class Configuration {
    public static Class<? extends DLConnection> dlConnectionClazz = null;
    public static DownloadFactory downloadFactory = null;
    public static FileCacheManager fileCacheManager = null;
    public static boolean logDebugEnabled = false;
    public static Context sContext;
    public static TaskManager taskManager;
}
