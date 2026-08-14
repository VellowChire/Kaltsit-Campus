package com.taobao.android.alimuise;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.util.Pair;
import com.kwad.sdk.api.core.RequestParamsUtils;
import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;
import com.taobao.android.alimuise.page.SafeZCacheRequestCallback;
import com.taobao.android.weex.WeexAdapterFactory;
import com.taobao.android.weex.WeexEngineImpl;
import com.taobao.android.weex.WeexFactory;
import com.taobao.android.weex.WeexInstanceMode;
import com.taobao.android.weex.inspector.WeexInspector;
import com.taobao.android.weex.util.WeexUtils;
import com.taobao.android.weex_framework.MUSAppMonitor;
import com.taobao.android.weex_framework.MUSEnvironment;
import com.taobao.android.weex_framework.MUSMonitorInfo;
import com.taobao.android.weex_framework.adapter.IMUSHttpAdapter;
import com.taobao.android.weex_framework.common.MUSConstants;
import com.taobao.android.weex_framework.common.MUSRequest;
import com.taobao.android.weex_framework.common.MUSResponse;
import com.taobao.android.weex_framework.common.expection.WXExceptionConfig;
import com.taobao.android.weex_framework.devtool.NetworkResourceType;
import com.taobao.android.weex_framework.downloader.IMUSTemplateManager;
import com.taobao.android.weex_framework.util.MUSLog;
import com.taobao.android.weex_framework.util.MUSUtils;
import com.taobao.android.weex_framework.util.WeexBinaryUtil;
import com.taobao.zcache.Error;
import com.taobao.zcache.RequestType;
import com.taobao.zcache.ResourceRequest;
import com.taobao.zcache.ResourceResponse;
import com.taobao.zcache.ZCache;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class MUSTemplateManager implements IMUSTemplateManager {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final String LOG_TAG = "[Template]";
    private static final String REQUEST_TAG = "[Request]";
    private static final int TYPE_BUNDLE = 1;
    private static final int TYPE_CDN = 0;
    private static final boolean VERBOSE = false;
    private volatile boolean mSkipMd5Check = MUSEnvironment.isDebuggable();

    @GuardedBy("this")
    private final Map<String, List<HttpTask>> mTasks = new HashMap();

    @Override // com.taobao.android.weex_framework.downloader.IMUSTemplateManager
    public void clearAllCache() {
    }

    @Override // com.taobao.android.weex_framework.downloader.IMUSTemplateManager
    public void clearLocalReplace() {
    }

    @Override // com.taobao.android.weex_framework.downloader.IMUSTemplateManager
    public Map<String, String> getLocalReplaceSnapshot() {
        return null;
    }

    @Override // com.taobao.android.weex_framework.downloader.IMUSTemplateManager
    public boolean hasPreBuild(String str) {
        return false;
    }

    @Override // com.taobao.android.weex_framework.downloader.IMUSTemplateManager
    public boolean isForcePreBuild() {
        return false;
    }

    @Override // com.taobao.android.weex_framework.downloader.IMUSTemplateManager
    public boolean isLocalReplace(MUSMonitorInfo mUSMonitorInfo) {
        return false;
    }

    @Override // com.taobao.android.weex_framework.downloader.IMUSTemplateManager
    @Nullable
    public IMUSTemplateManager.TemplateFile loadTemplatePreBuild(String str) {
        return null;
    }

    @Override // com.taobao.android.weex_framework.downloader.IMUSTemplateManager
    public void removeCache(String str) {
    }

    @Override // com.taobao.android.weex_framework.downloader.IMUSTemplateManager
    public void setForceDownload(boolean z) {
    }

    @Override // com.taobao.android.weex_framework.downloader.IMUSTemplateManager
    public void setForceUsePreBuild(boolean z) {
    }

    @Override // com.taobao.android.weex_framework.downloader.IMUSTemplateManager
    public void setLocalReplace(String str, @Nullable String str2) {
    }

    public static final class Holder {
        private static final MUSTemplateManager INS;

        private Holder() {
        }

        static {
            try {
                WeexEngineImpl.tryMakeSureInit(WeexInstanceMode.SCRIPT);
            } catch (Throwable th) {
                MUSLog.m78527e(MUSTemplateManager.LOG_TAG, th);
            }
            INS = new MUSTemplateManager();
        }
    }

    public static IMUSTemplateManager getInstance() {
        return Holder.INS;
    }

    @Override // com.taobao.android.weex_framework.downloader.IMUSTemplateManager
    public boolean hasCache(String str) {
        return loadTemplateNewCacheInternal(parseAndCheck(str)) != null;
    }

    @Override // com.taobao.android.weex_framework.downloader.IMUSTemplateManager
    public void setPreBuildAssets(String str, String str2) {
        WeexUtils.ASSERT(false);
    }

    @Override // com.taobao.android.weex_framework.downloader.IMUSTemplateManager
    public void setSkipCheckMd5(boolean z) {
        this.mSkipMd5Check = z;
    }

    @Override // com.taobao.android.weex_framework.downloader.IMUSTemplateManager
    public boolean isSkipMd5Check() {
        return this.mSkipMd5Check;
    }

    @Override // com.taobao.android.weex_framework.downloader.IMUSTemplateManager
    public boolean isForceDownload() {
        return WeexInspector.cacheDisabled();
    }

    @Override // com.taobao.android.weex_framework.downloader.IMUSTemplateManager
    @Nullable
    public IMUSTemplateManager.TemplateFile loadTemplateCache(String str) {
        return loadTemplateNewCacheInternal(parseAndCheck(str));
    }

    private IMUSTemplateManager.TemplateFile loadTemplateNewCacheInternal(@Nullable Pair<Uri, Integer> pair) {
        ResourceResponse resource;
        byte[] data;
        if (pair == null || WeexInspector.cacheDisabled()) {
            return null;
        }
        String strMakeFileName = makeFileName(pair.first);
        if (pair.second.intValue() != 0 || (resource = ZCache.getResource(makeZCacheRequest(pair.first.toString(), pair))) == null || resource.getError() != null || (data = resource.getData()) == null || data.length == 0) {
            return null;
        }
        return IMUSTemplateManager.TemplateFile.cache(data, strMakeFileName, "zcache");
    }

    @Override // com.taobao.android.weex_framework.downloader.IMUSTemplateManager
    @Nullable
    public IMUSTemplateManager.TemplateFile loadTemplateCacheWithPreBuild(String str, String str2) {
        return loadTemplateCache(str2);
    }

    @Override // com.taobao.android.weex_framework.downloader.IMUSTemplateManager
    public String dumpTemplateRecordInfo() {
        return "NOT_SUPPORT";
    }

    @Override // com.taobao.android.weex_framework.downloader.IMUSTemplateManager
    public void downloadOrLoadCache(String str, @Nullable String str2, @Nullable String str3, @Nullable MUSMonitorInfo mUSMonitorInfo, @NonNull IMUSTemplateManager.DownloadCallback downloadCallback) {
        downloadOrLoadCacheInternal(str, str2, str3, false, true, mUSMonitorInfo, downloadCallback, new Reporter(), true);
    }

    @Override // com.taobao.android.weex_framework.downloader.IMUSTemplateManager
    public void downloadOrLoadCache(String str, @Nullable String str2, @Nullable String str3, boolean z, @Nullable MUSMonitorInfo mUSMonitorInfo, @NonNull IMUSTemplateManager.DownloadCallback downloadCallback) {
        downloadOrLoadCacheInternal(str, str2, str3, z, true, mUSMonitorInfo, downloadCallback, new Reporter(), true);
    }

    @Override // com.taobao.android.weex_framework.downloader.IMUSTemplateManager
    public void downloadOrLoadCacheNoZCache(String str, @Nullable String str2, @Nullable String str3, boolean z, @Nullable MUSMonitorInfo mUSMonitorInfo, @NonNull IMUSTemplateManager.DownloadCallback downloadCallback) {
        downloadOrLoadCacheInternal(str, str2, str3, z, false, mUSMonitorInfo, downloadCallback, new Reporter(), false);
    }

    @Override // com.taobao.android.weex_framework.downloader.IMUSTemplateManager
    public IMUSTemplateManager.TemplateTasksResult syncDownloadOrLoadCache(List<IMUSTemplateManager.DownloadTask> list, long j, @Nullable MUSMonitorInfo mUSMonitorInfo) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        IMUSTemplateManager.TemplateTasksResult templateTasksResultDownloadTasksWithPreBuild = downloadTasksWithPreBuild(list, j, mUSMonitorInfo, true);
        templateTasksResultDownloadTasksWithPreBuild.allTime = System.currentTimeMillis() - jCurrentTimeMillis;
        return templateTasksResultDownloadTasksWithPreBuild;
    }

    @Override // com.taobao.android.weex_framework.downloader.IMUSTemplateManager
    public IMUSTemplateManager.TemplateTasksResult lazyDownloadOrLoadCache(List<IMUSTemplateManager.DownloadTask> list, long j, @Nullable MUSMonitorInfo mUSMonitorInfo) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        IMUSTemplateManager.TemplateTasksResult templateTasksResultDownloadTasksWithPreBuild = downloadTasksWithPreBuild(list, j, mUSMonitorInfo, false);
        templateTasksResultDownloadTasksWithPreBuild.allTime = System.currentTimeMillis() - jCurrentTimeMillis;
        return templateTasksResultDownloadTasksWithPreBuild;
    }

    private IMUSTemplateManager.TemplateTasksResult downloadTasksWithPreBuild(List<IMUSTemplateManager.DownloadTask> list, long j, @Nullable MUSMonitorInfo mUSMonitorInfo, boolean z) {
        if (list == null) {
            return new IMUSTemplateManager.TemplateTasksResult();
        }
        Reporter reporter = new Reporter();
        final ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        final CountDownLatch countDownLatch = new CountDownLatch(list.size());
        AtomicInteger atomicInteger = new AtomicInteger();
        int i = 0;
        for (final IMUSTemplateManager.DownloadTask downloadTask : list) {
            String str = downloadTask.url;
            String str2 = downloadTask.tItemType;
            final AtomicInteger atomicInteger2 = atomicInteger;
            i += downloadOrLoadCacheInternal(str, str2, downloadTask.md5, false, true, new MUSMonitorInfo(mUSMonitorInfo, str, str2), new IMUSTemplateManager.DownloadCallback() { // from class: com.taobao.android.alimuise.MUSTemplateManager.1
                @Override // com.taobao.android.weex_framework.downloader.IMUSTemplateManager.DownloadCallback
                public void onSuccess(IMUSTemplateManager.TemplateFile templateFile) {
                    concurrentHashMap.put(downloadTask.url, templateFile);
                    if (!templateFile.isCache()) {
                        atomicInteger2.incrementAndGet();
                    }
                    countDownLatch.countDown();
                }

                @Override // com.taobao.android.weex_framework.downloader.IMUSTemplateManager.DownloadCallback
                public void onFailed(String str3, String str4) {
                    countDownLatch.countDown();
                }
            }, reporter, true) ? 1 : 0;
            atomicInteger = atomicInteger;
        }
        AtomicInteger atomicInteger3 = atomicInteger;
        int i2 = i;
        if (z) {
            try {
                if (!countDownLatch.await(j, TimeUnit.MILLISECONDS)) {
                    MUSLog.m78525e(LOG_TAG, "[Download]: timeout in " + j + "ms");
                    reporter.onTimeout(j);
                }
            } catch (InterruptedException e) {
                MUSLog.m78535w(LOG_TAG, "syncDownloadOrLoadCache: template download interrupted", e);
            }
        }
        IMUSTemplateManager.TemplateTasksResult templateTasksResult = new IMUSTemplateManager.TemplateTasksResult();
        templateTasksResult.result.putAll(concurrentHashMap);
        templateTasksResult.downloadSuccessCount = atomicInteger3.get();
        templateTasksResult.downloadCount = i2;
        if (MUSLog.isOpen()) {
            for (IMUSTemplateManager.DownloadTask downloadTask2 : list) {
                if (!TextUtils.isEmpty(downloadTask2.url) && templateTasksResult.result.containsKey(downloadTask2.url)) {
                    if (templateTasksResult.result.get(downloadTask2.url).isCache()) {
                        MUSLog.m78531i(LOG_TAG, "Template load cache success, tItemType: " + downloadTask2.tItemType + ", url: " + downloadTask2.url);
                    } else {
                        MUSLog.m78531i(LOG_TAG, "Template download success, tItemType: " + downloadTask2.tItemType + ", url: " + downloadTask2.url);
                    }
                }
            }
        }
        return templateTasksResult;
    }

    private boolean downloadOrLoadCacheInternal(String str, @Nullable String str2, @Nullable String str3, boolean z, boolean z2, @Nullable MUSMonitorInfo mUSMonitorInfo, @NonNull IMUSTemplateManager.DownloadCallback downloadCallback, Reporter reporter, boolean z3) {
        Pair<Uri, Integer> andCheck = parseAndCheck(str);
        if (andCheck == null) {
            String str4 = "Url invalid: " + str;
            MUSLog.m78525e(LOG_TAG, "Template request start error, url: " + str);
            reporter.onDownloadError(str2, str, mUSMonitorInfo, str4);
            downloadCallback.onFailed(WXExceptionConfig.KEY_PARSE_WLM_URL, str4);
            return false;
        }
        String strMakeFileName = makeFileName(andCheck.first);
        IMUSTemplateManager.TemplateFile templateFileLoadTemplateNewCacheInternal = !z ? loadTemplateNewCacheInternal(andCheck) : null;
        if (templateFileLoadTemplateNewCacheInternal != null) {
            if (MUSLog.isOpen()) {
                MUSLog.m78531i(LOG_TAG, "Template request skip, has cache, url: " + str);
            }
            reporter.onCacheHit(str2, strMakeFileName, mUSMonitorInfo, "filecache");
            downloadCallback.onSuccess(templateFileLoadTemplateNewCacheInternal);
            return false;
        }
        if (MUSLog.isOpen()) {
            MUSLog.m78531i(LOG_TAG, "Template request start, url: " + str);
        }
        mergedDownload(str, str2, str3, mUSMonitorInfo, strMakeFileName, andCheck, downloadCallback, reporter, !z2 || z, z, !z2 ? false : z ? false : z3);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void mergedDownload(final String str, @Nullable String str2, @Nullable final String str3, final MUSMonitorInfo mUSMonitorInfo, String str4, Pair<Uri, Integer> pair, @NonNull IMUSTemplateManager.DownloadCallback downloadCallback, Reporter reporter, boolean z, boolean z2, boolean z3) {
        Uri uri;
        synchronized (this) {
            try {
                List<HttpTask> list = this.mTasks.get(str);
                HttpTask httpTask = new HttpTask(str2, mUSMonitorInfo, reporter, downloadCallback);
                if (list != null) {
                    if (MUSLog.isOpen()) {
                        MUSLog.m78531i("[Request]", "Http request, task merged: " + str);
                    }
                    list.add(httpTask);
                    return;
                }
                LinkedList linkedList = new LinkedList();
                linkedList.add(httpTask);
                this.mTasks.put(str, linkedList);
                final long jCurrentTimeMillis = System.currentTimeMillis();
                if (z3 && !WeexInspector.cacheDisabled()) {
                    if (MUSLog.isOpen()) {
                        MUSLog.m78531i("[Request]", "Http request by zcache: " + str);
                    }
                    ZCache.getResource(makeZCacheRequest(str, pair), new SafeZCacheRequestCallback() { // from class: com.taobao.android.alimuise.MUSTemplateManager.2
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
                            if (!zIsAllFromCache) {
                                MUSAppMonitor.reportDownloadTime(mUSMonitorInfo, System.currentTimeMillis() - jCurrentTimeMillis);
                            }
                            if (!TextUtils.isEmpty(str3) && !MUSTemplateManager.this.mSkipMd5Check && !TextUtils.equals(str3, MD5Util.getMd5Hex(data))) {
                                String str5 = "Http request finished success, but data md5 check failed, expect: " + str3 + ", url: " + str;
                                MUSLog.m78525e("[Request]", str5);
                                for (HttpTask httpTask2 : getHttpTasks()) {
                                    httpTask2.getReporter().onMd5Error(httpTask2.getTItemType(), str, httpTask2.getInfo(), "md5 error, expect " + str3);
                                    try {
                                        httpTask2.getCallback().onFailed(WXExceptionConfig.KEY_PARSE_MD5_ERROR, str5);
                                    } catch (Throwable th) {
                                        MUSLog.m78528e(th);
                                    }
                                }
                                return;
                            }
                            String str6 = resourceResponse.getHeader().get(ResourceResponse.ZCacheInfoHeader);
                            if (MUSLog.isOpen()) {
                                MUSLog.m78531i("[Request]", "Http request by zcache success: " + str + ", isCache: " + zIsAllFromCache + ", zcacheInfo: " + str6);
                            }
                            List<HttpTask> httpTasks = getHttpTasks();
                            if (zIsAllFromCache) {
                                templateFileDownload = IMUSTemplateManager.TemplateFile.cache(data, str, "zcache", str6);
                            } else {
                                templateFileDownload = IMUSTemplateManager.TemplateFile.download(data, str, MUSUtils.getNetWorkType(), str6);
                            }
                            for (HttpTask httpTask3 : httpTasks) {
                                if (zIsAllFromCache) {
                                    httpTask3.getReporter().onCacheHit(httpTask3.getTItemType(), str, httpTask3.getInfo(), "zcache");
                                } else {
                                    httpTask3.getReporter().onSuccessDownload(httpTask3.getTItemType(), str, httpTask3.getInfo());
                                }
                                try {
                                    httpTask3.getCallback().onSuccess(templateFileDownload);
                                } catch (Throwable th2) {
                                    MUSLog.m78528e(th2);
                                }
                            }
                        }

                        public void onError(String str5, String str6) {
                            MUSLog.m78525e("[Request]", "Http request failed, code: " + str5 + ", msg: " + str6);
                            for (HttpTask httpTask2 : getHttpTasks()) {
                                httpTask2.getReporter().onDownloadError(httpTask2.getTItemType(), str, httpTask2.getInfo(), str6);
                                try {
                                    httpTask2.getCallback().onFailed(str5, str6);
                                } catch (Throwable th) {
                                    MUSLog.m78528e(th);
                                }
                            }
                        }

                        private List<HttpTask> getHttpTasks() {
                            List<HttpTask> arrayList;
                            synchronized (MUSTemplateManager.this) {
                                try {
                                    arrayList = (List) MUSTemplateManager.this.mTasks.remove(str);
                                    if (arrayList == null || arrayList.size() == 0) {
                                        MUSLog.m78525e("[Request]", "WTF, httpTasks is null or empty");
                                        arrayList = new ArrayList<>();
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            return arrayList;
                        }
                    });
                    return;
                }
                IMUSHttpAdapter httpAdapter = getHttpAdapter();
                MUSRequest mUSRequest = new MUSRequest();
                mUSRequest.url = str;
                mUSRequest.disableZCache = z;
                boolean z4 = true;
                final boolean z5 = false;
                if (pair.second.intValue() == 1) {
                    try {
                        uri = Uri.parse(str);
                    } catch (Throwable unused) {
                    }
                    if (uri != null) {
                        if (isMoUrl(uri)) {
                            z4 = false;
                        } else {
                            try {
                                mUSRequest.params.put("Accept", WeexBinaryUtil.getHttpAcceptHeader());
                            } catch (Throwable unused2) {
                            }
                        }
                        z5 = z4;
                    }
                }
                mUSRequest.params.put("user-agent", MUSEnvironment.getConfig("system", "userAgent"));
                mUSRequest.params.put("x-muise-bin-support", "true");
                mUSRequest.requestContext = new MUSRequest.RequestContext(NetworkResourceType.Document, mUSMonitorInfo != null ? mUSMonitorInfo.getInstanceId() : -1);
                if (MUSEnvironment.isDebuggable()) {
                    mUSRequest.params.put("x-air-grey", "true");
                }
                httpAdapter.sendRequest(mUSRequest, new IMUSHttpAdapter.HttpRequestListener() { // from class: com.taobao.android.alimuise.MUSTemplateManager.3
                    @Override // com.taobao.android.weex_framework.adapter.IMUSHttpAdapter.HttpRequestListener
                    public void onHeadersReceived(int i, Map<String, List<String>> map) {
                    }

                    @Override // com.taobao.android.weex_framework.adapter.IMUSHttpAdapter.HttpRequestListener
                    public void onHttpResponseProgress(int i) {
                    }

                    @Override // com.taobao.android.weex_framework.adapter.IMUSHttpAdapter.HttpRequestListener
                    public void onHttpStart() {
                    }

                    @Override // com.taobao.android.weex_framework.adapter.IMUSHttpAdapter.HttpRequestListener
                    public void onHttpUploadProgress(int i) {
                    }

                    @Override // com.taobao.android.weex_framework.adapter.IMUSHttpAdapter.HttpRequestListener
                    public void onHttpFinish(MUSResponse mUSResponse) {
                        List contentType;
                        try {
                            if (BasicPushStatus.SUCCESS_CODE.equals(mUSResponse.statusCode)) {
                                MUSAppMonitor.reportDownloadTime(mUSMonitorInfo, System.currentTimeMillis() - jCurrentTimeMillis);
                                if (z5 && ((contentType = MUSTemplateManager.this.getContentType(mUSResponse.headers)) == null || contentType.size() == 0 || !WeexBinaryUtil.isAcceptedContentType((String) contentType.get(0)))) {
                                    MUSLog.m78525e("[Request]", "Http request finished 200, but content type error, url: " + str);
                                    for (HttpTask httpTask2 : getHttpTasks()) {
                                        httpTask2.getReporter().onDownloadError(httpTask2.getTItemType(), str, httpTask2.getInfo(), MUSConstants.WEEX_DOWNLOAD_ERROR_MSG);
                                        try {
                                            httpTask2.getCallback().onFailed(WXExceptionConfig.KEY_PARSE_CONTENT_ERROR, MUSConstants.WEEX_DOWNLOAD_ERROR_MSG);
                                        } catch (Throwable th) {
                                            MUSLog.m78528e(th);
                                        }
                                    }
                                    return;
                                }
                                byte[] bArr = mUSResponse.originalData;
                                if (bArr == null || bArr.length == 0) {
                                    MUSLog.m78525e("[Request]", "Http request finished 200, but data lost, url: " + str);
                                    for (HttpTask httpTask3 : getHttpTasks()) {
                                        httpTask3.getReporter().onDownloadError(httpTask3.getTItemType(), str, httpTask3.getInfo(), "Http request finished 200, but data lost");
                                        try {
                                            httpTask3.getCallback().onFailed(WXExceptionConfig.KEY_PARSE_CONTENT_ERROR, "Http code: 304, error msg: 304 but cache lost");
                                        } catch (Throwable th2) {
                                            MUSLog.m78528e(th2);
                                        }
                                    }
                                    return;
                                }
                                if (!TextUtils.isEmpty(str3) && !MUSTemplateManager.this.mSkipMd5Check && !TextUtils.equals(str3, MD5Util.getMd5Hex(bArr))) {
                                    String str5 = "Http request finished 200, but data md5 check failed, expect: " + str3 + ", url: " + str;
                                    MUSLog.m78525e("[Request]", str5);
                                    for (HttpTask httpTask4 : getHttpTasks()) {
                                        httpTask4.getReporter().onMd5Error(httpTask4.getTItemType(), str, httpTask4.getInfo(), "md5 error, expect " + str3);
                                        try {
                                            httpTask4.getCallback().onFailed(WXExceptionConfig.KEY_PARSE_MD5_ERROR, str5);
                                        } catch (Throwable th3) {
                                            MUSLog.m78528e(th3);
                                        }
                                    }
                                    return;
                                }
                                List<HttpTask> httpTasks = getHttpTasks();
                                IMUSTemplateManager.TemplateFile templateFileDownload = IMUSTemplateManager.TemplateFile.download(bArr, str, MUSUtils.getNetWorkType(), "");
                                for (HttpTask httpTask5 : httpTasks) {
                                    httpTask5.getReporter().onSuccessDownload(httpTask5.getTItemType(), str, httpTask5.getInfo());
                                    try {
                                        httpTask5.getCallback().onSuccess(templateFileDownload);
                                    } catch (Throwable th4) {
                                        MUSLog.m78528e(th4);
                                    }
                                }
                                return;
                            }
                            String str6 = "Http code: " + mUSResponse.statusCode + ", error msg: " + mUSResponse.errorMsg;
                            for (HttpTask httpTask6 : getHttpTasks()) {
                                httpTask6.getReporter().onDownloadError(httpTask6.getTItemType(), str, httpTask6.getInfo(), str6);
                                try {
                                    httpTask6.getCallback().onFailed("HTTP_" + mUSResponse.statusCode, str6);
                                } catch (Throwable th5) {
                                    MUSLog.m78528e(th5);
                                }
                            }
                            return;
                        } catch (Throwable th6) {
                            MUSLog.m78526e(MUSTemplateManager.LOG_TAG, "download finish exception", th6);
                        }
                        MUSLog.m78526e(MUSTemplateManager.LOG_TAG, "download finish exception", th6);
                    }

                    private List<HttpTask> getHttpTasks() {
                        List<HttpTask> arrayList;
                        synchronized (MUSTemplateManager.this) {
                            try {
                                arrayList = (List) MUSTemplateManager.this.mTasks.remove(str);
                                if (arrayList == null || arrayList.size() == 0) {
                                    MUSLog.m78525e("[Request]", "WTF, httpTasks is null or empty");
                                    arrayList = new ArrayList<>();
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return arrayList;
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static ResourceRequest makeZCacheRequest(String str, Pair<Uri, Integer> pair) {
        ResourceRequest resourceRequest = new ResourceRequest(str, new HashMap());
        resourceRequest.setRequestType(RequestType.Weex);
        if (pair.second.intValue() == 1) {
            resourceRequest.getHeader().put("Accept", "application/vnd.weex.v21,application/vnd.weex.v20");
        }
        resourceRequest.getHeader().put(RequestParamsUtils.USER_AGENT_KEY, WeexFactory.engine().getUserAgent());
        return resourceRequest;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<String> getContentType(Map<String, List<String>> map) {
        if (map == null) {
            return null;
        }
        return map.get(map.containsKey("Content-Type") ? "Content-Type" : "Content-Type".toLowerCase());
    }

    private IMUSHttpAdapter getHttpAdapter() {
        return WeexAdapterFactory.getHttpAdapter();
    }

    @Nullable
    public static Pair<Uri, Integer> parseAndCheck(String str) {
        try {
            Uri uri = Uri.parse(str);
            if (TextUtils.isEmpty(uri.getPath())) {
                MUSLog.m78525e(LOG_TAG, "url parse error, path == null, url:" + str);
                return null;
            }
            if (TextUtils.isEmpty(uri.getScheme())) {
                MUSLog.m78525e(LOG_TAG, "url parse error, scheme == null, url:" + str);
                return null;
            }
            if (TextUtils.isEmpty(uri.getHost())) {
                MUSLog.m78525e(LOG_TAG, "url parse error, host == null, url:" + str);
                return null;
            }
            if (isCdnUrl(uri)) {
                return Pair.create(uri.buildUpon().clearQuery().build(), 0);
            }
            return Pair.create(uri.buildUpon().clearQuery().build(), 1);
        } catch (Exception e) {
            MUSLog.m78526e(LOG_TAG, "url parse error, url: " + str, e);
            return null;
        }
    }

    public static boolean isCdnUrl(Uri uri) {
        String path = uri.getPath();
        return path.endsWith(".wlm") || path.endsWith(".wlasm") || path.endsWith(".js");
    }

    public static boolean isBundledUrl(Uri uri) {
        uri.getHost();
        return "true".equals(uri.getQueryParameter("wh_muise")) || "true".equals(uri.getQueryParameter("wh_weex"));
    }

    private boolean isMoUrl(Uri uri) {
        String host = uri.getHost();
        return host.startsWith("mo.m.taobao.com") || host.startsWith("pre-mo.m.taobao.com");
    }

    public String makeFileName(Uri uri) {
        return uri.toString();
    }

    public String makeETagName(Uri uri) {
        return "etag://" + uri.toString();
    }

    public String makePreBuildName(String str) {
        return "prebuild://" + str;
    }

    public static class MD5Util {
        private static final char[] HEX_CHARS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

        public static String toHexString(byte[] bArr) {
            StringBuilder sb = new StringBuilder(bArr.length * 2);
            for (byte b : bArr) {
                char[] cArr = HEX_CHARS;
                sb.append(cArr[(b & 240) >>> 4]);
                sb.append(cArr[b & 15]);
            }
            return sb.toString();
        }

        public static String getMd5Hex(byte[] bArr) {
            byte[] md5 = getMd5(bArr);
            return md5 != null ? toHexString(md5) : "0000000000000000";
        }

        public static byte[] getMd5(byte[] bArr) {
            if (bArr == null) {
                return null;
            }
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                messageDigest.update(bArr);
                return messageDigest.digest();
            } catch (NoSuchAlgorithmException e) {
                e.printStackTrace();
                return null;
            }
        }
    }

    public static class Reporter {
        private boolean mTimeout;
        private long mWaitTimeout;

        private Reporter() {
            this.mWaitTimeout = 0L;
        }

        public synchronized void onTimeout(long j) {
            this.mTimeout = true;
            this.mWaitTimeout = j;
        }

        public void onSuccessDownload(@Nullable String str, String str2, @Nullable MUSMonitorInfo mUSMonitorInfo) {
            boolean z;
            synchronized (this) {
                z = this.mTimeout;
            }
            if (z) {
                reportTimeout(str, str2, mUSMonitorInfo);
            } else {
                MUSAppMonitor.reportDownloadSuccess(mUSMonitorInfo);
            }
        }

        public void onDownloadError(@Nullable String str, String str2, @Nullable MUSMonitorInfo mUSMonitorInfo, String str3) {
            boolean z;
            synchronized (this) {
                z = this.mTimeout;
            }
            if (z) {
                reportTimeout(str, str2, mUSMonitorInfo);
            } else {
                MUSAppMonitor.reportDownloadFailed(mUSMonitorInfo, MUSAppMonitor.DownloadErrorCode.DOWNLOAD_ERROR, str3);
            }
        }

        public void onMd5Error(@Nullable String str, String str2, @Nullable MUSMonitorInfo mUSMonitorInfo, String str3) {
            boolean z;
            synchronized (this) {
                z = this.mTimeout;
            }
            if (z) {
                reportTimeout(str, str2, mUSMonitorInfo);
            } else {
                MUSAppMonitor.reportDownloadFailed(mUSMonitorInfo, MUSAppMonitor.DownloadErrorCode.DOWNLOAD_ERROR, str3);
            }
        }

        public void onCacheHit(@Nullable String str, String str2, @Nullable MUSMonitorInfo mUSMonitorInfo, String str3) {
            boolean z;
            synchronized (this) {
                z = this.mTimeout;
            }
            if (z) {
                reportTimeout(str, str2, mUSMonitorInfo);
            } else {
                MUSAppMonitor.reportDownloadFailed(mUSMonitorInfo, "2001", str3);
            }
        }

        private void reportTimeout(@Nullable String str, String str2, @Nullable MUSMonitorInfo mUSMonitorInfo) {
            MUSAppMonitor.reportDownloadFailed(mUSMonitorInfo, MUSAppMonitor.DownloadErrorCode.DOWNLOAD_ERROR, "timeout in " + (this.mWaitTimeout / 1000) + " seconds");
        }
    }

    public static class HttpTask {
        private final IMUSTemplateManager.DownloadCallback mCallback;
        private final MUSMonitorInfo mInfo;
        private final Reporter mReporter;

        @Nullable
        private final String mTItemType;

        public HttpTask(@Nullable String str, MUSMonitorInfo mUSMonitorInfo, Reporter reporter, IMUSTemplateManager.DownloadCallback downloadCallback) {
            this.mTItemType = str;
            this.mInfo = mUSMonitorInfo;
            this.mReporter = reporter;
            this.mCallback = downloadCallback;
        }

        @Nullable
        public String getTItemType() {
            return this.mTItemType;
        }

        public MUSMonitorInfo getInfo() {
            return this.mInfo;
        }

        public Reporter getReporter() {
            return this.mReporter;
        }

        public IMUSTemplateManager.DownloadCallback getCallback() {
            return this.mCallback;
        }
    }
}
