package com.taobao.android.weex.downloader;

import android.app.Application;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.util.Pair;
import com.alipay.sdk.p048m.p058e0.C3687a;
import com.taobao.android.alimuise.MUSTemplateManager;
import com.taobao.android.alimuise.page.SafeZCacheRequestCallback;
import com.taobao.android.weex_framework.common.expection.WXExceptionConfig;
import com.taobao.android.weex_framework.downloader.IMUSTemplateManager;
import com.taobao.android.weex_framework.util.MUSLog;
import com.taobao.android.weex_framework.util.MUSThreadUtil;
import com.taobao.android.weex_framework.util.MUSUtils;
import com.taobao.android.weex_framework.util.RunnableEx;
import com.taobao.zcache.Error;
import com.taobao.zcache.ResourceResponse;
import com.taobao.zcache.ZCache;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexPreDownloader {
    private static final String LOG_TAG = "[Template]";
    private static Map<String, Task> sMap = new HashMap();

    public static class Task {
        private final List<DownloadCallback> mCallbacks = new LinkedList();
        private boolean mDone;
        private String mErrorCode;
        private String mErrorMsg;
        private IMUSTemplateManager.TemplateFile mFile;
        private final String mUrl;

        public void addCallback(DownloadCallback downloadCallback) {
            synchronized (this) {
                try {
                    if (!this.mDone) {
                        this.mCallbacks.add(downloadCallback);
                        return;
                    }
                    if (this.mFile != null) {
                        MUSLog.m78531i("[Template]", "Http pre-request hit cache: " + this.mUrl);
                        downloadCallback.onSuccess(this.mFile);
                        return;
                    }
                    MUSLog.m78525e("[Template]", "Http pre-request hit cached error: " + this.mUrl);
                    downloadCallback.onFailed(this.mErrorCode, this.mErrorMsg);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void finishCallbacksSuccess(IMUSTemplateManager.TemplateFile templateFile) {
            synchronized (this) {
                try {
                    if (this.mDone) {
                        return;
                    }
                    this.mDone = true;
                    this.mFile = templateFile;
                    MUSLog.m78531i("[Template]", "Http pre-request success: " + this.mUrl);
                    Iterator<DownloadCallback> it = this.mCallbacks.iterator();
                    while (it.hasNext()) {
                        it.next().onSuccess(this.mFile);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void finishCallbacksFail(String str, String str2) {
            synchronized (this) {
                try {
                    if (this.mDone) {
                        return;
                    }
                    this.mDone = true;
                    this.mErrorCode = str;
                    this.mErrorMsg = str2;
                    MUSLog.m78531i("[Template]", "Http pre-request failed: " + this.mUrl);
                    Iterator<DownloadCallback> it = this.mCallbacks.iterator();
                    while (it.hasNext()) {
                        it.next().onFailed(this.mErrorCode, this.mErrorMsg);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public Task(String str) {
            this.mUrl = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void removeTask(String str) {
        sMap.remove(str);
    }

    private static synchronized Task getTask(String str) {
        return sMap.get(str);
    }

    @NonNull
    private static synchronized Task startTask(final String str, final String str2, Pair<Uri, Integer> pair) {
        Task task = sMap.get(str2);
        if (task != null) {
            MUSLog.m78531i("[Template]", "Template pre-request start skip, already has one, url: " + str2);
            return task;
        }
        final Task task2 = new Task(str);
        sMap.put(str2, task2);
        MUSLog.m78531i("[Template]", "Http pre-request by zcache: " + str);
        ZCache.getResource(MUSTemplateManager.makeZCacheRequest(str, pair), new SafeZCacheRequestCallback() { // from class: com.taobao.android.weex.downloader.WeexPreDownloader.1
            @Override // com.taobao.android.alimuise.page.SafeZCacheRequestCallback
            public void onFinish(ResourceResponse resourceResponse) {
                IMUSTemplateManager.TemplateFile templateFileDownload;
                if (resourceResponse == null) {
                    onError(WXExceptionConfig.KEY_PARSE_CONTENT_ERROR, "ZCache response null");
                    return;
                }
                Error error = resourceResponse.getError();
                if (error != null) {
                    onError(WXExceptionConfig.KEY_PARSE_CONTENT_ERROR, "ZCacheError(" + error.getCode() + "): " + error.getMessage());
                    return;
                }
                byte[] data = resourceResponse.getData();
                if (data == null || data.length == 0) {
                    onError(WXExceptionConfig.KEY_PARSE_CONTENT_ERROR, "ZCache response bytes empty");
                    return;
                }
                boolean zIsAllFromCache = resourceResponse.isAllFromCache();
                String str3 = resourceResponse.getHeader().get(ResourceResponse.ZCacheInfoHeader);
                MUSLog.m78531i("[Template]", "Http pre-request by zcache success: " + str + ", isCache: " + zIsAllFromCache + ", zcacheInfo: " + str3);
                if (zIsAllFromCache) {
                    templateFileDownload = IMUSTemplateManager.TemplateFile.cache(data, str, "zcache", str3);
                } else {
                    templateFileDownload = IMUSTemplateManager.TemplateFile.download(data, str, MUSUtils.getNetWorkType(), str3);
                }
                task2.finishCallbacksSuccess(templateFileDownload);
                scheduleTimeout();
            }

            private void scheduleTimeout() {
                MUSThreadUtil.postMainThreadDelay(new RunnableEx() { // from class: com.taobao.android.weex.downloader.WeexPreDownloader.1.1
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WeexPreDownloader.removeTask(str2);
                    }
                }, C3687a.f4972a);
            }

            public void onError(String str3, String str4) {
                MUSLog.m78525e("[Template]", "Http pre-request failed, code: " + str3 + ", msg: " + str4);
                WeexPreDownloader.removeTask(str2);
                task2.finishCallbacksFail(str3, str4);
            }
        });
        return task2;
    }

    public static void startPreDownload(Application application, String str) {
        Pair<Uri, Integer> andCheck = MUSTemplateManager.parseAndCheck(str);
        if (andCheck == null) {
            MUSLog.m78525e("[Template]", "Template pre-request start error, url: " + str);
            return;
        }
        startTask(str, andCheck.first.toString(), andCheck);
    }

    public static boolean tryPreDownload(String str, @NonNull DownloadCallback downloadCallback) {
        Task task;
        Pair<Uri, Integer> andCheck = MUSTemplateManager.parseAndCheck(str);
        if (andCheck == null || (task = getTask(andCheck.first.toString())) == null) {
            return false;
        }
        task.addCallback(downloadCallback);
        return true;
    }
}
