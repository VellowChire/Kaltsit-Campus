package com.taobao.downloader.adpater.impl;

import com.taobao.downloader.Configuration;
import com.taobao.downloader.adpater.FileCacheManager;
import com.taobao.downloader.util.FileUtil;

/* JADX INFO: loaded from: classes6.dex */
public class SimpleFileCacheManager implements FileCacheManager {
    @Override // com.taobao.downloader.adpater.FileCacheManager
    public String getTmpCache() {
        return FileUtil.getStorePath(Configuration.sContext, "download-sdk/tmp");
    }
}
