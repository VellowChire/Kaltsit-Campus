package com.taobao.android.dinamicx.template.loader;

import android.content.Context;
import android.text.TextUtils;
import android.util.LruCache;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.template.download.DXIOUtils;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DXFileManager {
    private static File filePath;
    private final LruCache<String, byte[]> fileCache = new LruCache<>(100);

    public static class SingletonHolder {
        private static final DXFileManager INSTANCE = new DXFileManager();
        private static DXFileManager DEV_INSTANCE = null;

        private SingletonHolder() {
        }
    }

    public static DXFileManager getInstance() {
        return (!DinamicXEngine.isDebug() || SingletonHolder.DEV_INSTANCE == null) ? SingletonHolder.INSTANCE : SingletonHolder.DEV_INSTANCE;
    }

    public void initFilePath(@NonNull Context context) {
        if (context == null) {
            DXRemoteLog.remoteLoge("DinamicX_File", "DXFileManager", "context is null");
        }
        File file = filePath;
        if (file == null || !file.exists()) {
            File file2 = new File(context.getFilesDir(), DXTemplateNamePathUtil.DEFAULT_ROOT_DIR);
            filePath = file2;
            if (file2.exists() || filePath.mkdirs()) {
                return;
            }
            filePath.mkdirs();
        }
    }

    public String getFilePath() {
        File file = filePath;
        if (file == null) {
            return "";
        }
        return file.getAbsolutePath();
    }

    public String getAssetsPath() {
        return DXTemplateNamePathUtil.ASSET_DIR;
    }

    public byte[] load(String str, DXRuntimeContext dXRuntimeContext) {
        List<DXError.DXErrorInfo> list;
        byte[] allBytes;
        long jNanoTime = System.nanoTime();
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            synchronized (this.fileCache) {
                try {
                    allBytes = this.fileCache.get(str);
                    if (allBytes == null || allBytes.length == 0) {
                        allBytes = DXIOUtils.readAllBytes(str);
                        if (allBytes != null && allBytes.length > 0) {
                            this.fileCache.put(str, allBytes);
                        }
                    }
                    trackerPerform(DXMonitorConstant.DX_MONITOR_TEMPLATE_READ, System.nanoTime() - jNanoTime);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return allBytes;
        } catch (IOException e) {
            if (dXRuntimeContext == null || dXRuntimeContext.getDxError() == null || (list = dXRuntimeContext.getDxError().dxErrorInfoList) == null) {
                return null;
            }
            DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_TEMPLATE, DXMonitorConstant.DX_MONITOR_TEMPLATE_READ, DXError.DX_TEMPLATE_IO_READ_ERROR);
            if (e instanceof FileNotFoundException) {
                dXErrorInfo.reason = "fileNotFound " + str;
            } else {
                dXErrorInfo.reason = str + TextNode.PADDING_TEXT + DXExceptionUtil.getStackTrace(e);
            }
            DXRemoteLog.remoteLoge(dXErrorInfo.reason);
            list.add(dXErrorInfo);
            return null;
        }
    }

    public boolean save(String str, byte[] bArr) {
        return save(str, bArr, true);
    }

    public boolean save(String str, byte[] bArr, boolean z) throws Throwable {
        long jNanoTime = System.nanoTime();
        boolean zWriteTemplateToFile = DXIOUtils.writeTemplateToFile(str, bArr, z);
        if (zWriteTemplateToFile) {
            trackerPerform(DXMonitorConstant.DX_MONITOR_TEMPLATE_WRITE, System.nanoTime() - jNanoTime);
        }
        if (!zWriteTemplateToFile) {
            DXRemoteLog.remoteLoge("文件写入失败 " + str);
        }
        return zWriteTemplateToFile;
    }

    public void putFileCache(String str, byte[] bArr) {
        if (TextUtils.isEmpty(str) || bArr == null) {
            return;
        }
        synchronized (this.fileCache) {
            try {
                if (this.fileCache.get(str) != null) {
                    return;
                }
                this.fileCache.put(str, bArr);
            } finally {
            }
        }
    }

    public boolean isFileCacheExist(String str) {
        return this.fileCache.snapshot().containsKey(str);
    }

    public void clearFileCache(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.fileCache) {
            this.fileCache.remove(str);
        }
    }

    public void clearFileCache() {
        synchronized (this.fileCache) {
            this.fileCache.evictAll();
        }
    }

    private void trackerPerform(String str, long j) {
        DXAppMonitor.trackerPerform(2, "DinamicX_File", DXMonitorConstant.DX_MONITOR_TEMPLATE, str, null, null, j, true);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static void setDevInstance(DXFileManager dXFileManager) {
        if (SingletonHolder.DEV_INSTANCE == null) {
            DXFileManager unused = SingletonHolder.DEV_INSTANCE = dXFileManager;
        }
    }

    public JSONObject readJSONFile(String str, DXRuntimeContext dXRuntimeContext) {
        byte[] bArrLoad = load(str, dXRuntimeContext);
        if (bArrLoad == null || bArrLoad.length == 0) {
            return null;
        }
        return JSON.parseObject(new String(bArrLoad));
    }
}
