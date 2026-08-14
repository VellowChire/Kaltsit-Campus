package com.byazt.p645s;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.byazt.p384gb.C7954dt;
import com.byazt.p495l.C8763vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p513m.BaseException;
import com.byazt.p532mx.C9006dt;
import com.byazt.p532mx.C9018t;
import com.byazt.p532mx.InterfaceC9015mj;
import com.byazt.p532mx.InterfaceC9017qa;
import com.byazt.p532mx.InterfaceC9019tn;
import com.byazt.p532mx.InterfaceC9022y;
import com.byazt.p535n.IDownloadFileUriProvider;
import com.byazt.p535n.IDownloadInterceptor;
import com.byazt.p535n.IDownloadListener;
import com.byazt.p535n.InterfaceC9048e;
import com.byazt.p535n.InterfaceC9053h;
import com.byazt.p535n.InterfaceC9055jq;
import com.byazt.p535n.InterfaceC9056ju;
import com.byazt.p535n.InterfaceC9061n;
import com.byazt.p535n.InterfaceC9063p;
import com.byazt.p535n.InterfaceC9074ww;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p782y.C10873vf;
import com.byazt.p803z.EnqueueType;
import com.byazt.p803z.EnumC11046w;
import com.p1574uc.crashsdk.export.LogType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, LogType.UNEXP_OTHER, 1571})
public class DownloadTask {
    public boolean autoSetHashCodeForSameTask;
    public InterfaceC9015mj chunkAdjustCalculator;
    public InterfaceC9022y chunkStrategy;
    public InterfaceC9053h depend;
    public InterfaceC9055jq diskSpaceHandler;
    public final List<InterfaceC9056ju> downloadCompleteHandlers;
    public DownloadInfo downloadInfo;
    public DownloadInfo.C9873vf downloadInfoBuilder;
    public IDownloadFileUriProvider fileUriProvider;
    public InterfaceC9063p forbiddenHandler;
    public int hashCodeForSameTask;
    public IDownloadInterceptor interceptor;
    public final SparseArray<IDownloadListener> mainThreadListeners;
    public InterfaceC9048e monitorDepend;
    public boolean needDelayForCacheSync;
    public InterfaceC9061n notificationClickCallback;
    public InterfaceC9074ww notificationEventListener;
    public final SparseArray<IDownloadListener> notificationListeners;
    public InterfaceC9019tn retryDelayTimeCalculator;
    public final SparseArray<EnumC11046w> singleListenerHashCodeMap;
    public final Map<EnumC11046w, IDownloadListener> singleListenerMap;
    public final SparseArray<IDownloadListener> subThreadListeners;

    @Deprecated
    public DownloadTask newSaveTempFileEnable(boolean z) {
        return this;
    }

    public DownloadInfo getDownloadInfo() {
        return this.downloadInfo;
    }

    public DownloadTask() {
        this.singleListenerMap = new ConcurrentHashMap();
        this.singleListenerHashCodeMap = new SparseArray<>();
        this.needDelayForCacheSync = false;
        this.downloadCompleteHandlers = new ArrayList();
        this.autoSetHashCodeForSameTask = true;
        this.downloadInfoBuilder = new DownloadInfo.C9873vf();
        this.mainThreadListeners = new SparseArray<>();
        this.subThreadListeners = new SparseArray<>();
        this.notificationListeners = new SparseArray<>();
    }

    public DownloadTask(DownloadInfo downloadInfo) {
        this();
        this.downloadInfo = downloadInfo;
    }

    public boolean isNeedDelayForCacheSync() {
        return this.needDelayForCacheSync;
    }

    public void setNeedDelayForCacheSync(boolean z) {
        this.needDelayForCacheSync = z;
    }

    public IDownloadInterceptor getInterceptor() {
        return this.interceptor;
    }

    public InterfaceC9053h getDepend() {
        return this.depend;
    }

    public InterfaceC9048e getMonitorDepend() {
        return this.monitorDepend;
    }

    public InterfaceC9022y getChunkStrategy() {
        return this.chunkStrategy;
    }

    public InterfaceC9019tn getRetryDelayTimeCalculator() {
        return this.retryDelayTimeCalculator;
    }

    public InterfaceC9063p getForbiddenHandler() {
        return this.forbiddenHandler;
    }

    public InterfaceC9055jq getDiskSpaceHandler() {
        return this.diskSpaceHandler;
    }

    public InterfaceC9074ww getNotificationEventListener() {
        return this.notificationEventListener;
    }

    public InterfaceC9061n getNotificationClickCallback() {
        return this.notificationClickCallback;
    }

    public int getHashCodeForSameTask() {
        return this.hashCodeForSameTask;
    }

    public boolean isAutoSetHashCodeForSameTask() {
        return this.autoSetHashCodeForSameTask;
    }

    public IDownloadFileUriProvider getFileUriProvider() {
        return this.fileUriProvider;
    }

    public boolean canShowNotification() {
        DownloadInfo downloadInfo = this.downloadInfo;
        if (downloadInfo != null) {
            return downloadInfo.canShowNotification();
        }
        return false;
    }

    public DownloadTask chunkStategy(InterfaceC9022y interfaceC9022y) {
        this.chunkStrategy = interfaceC9022y;
        return this;
    }

    public DownloadTask chunkAdjustCalculator(InterfaceC9015mj interfaceC9015mj) {
        this.chunkAdjustCalculator = interfaceC9015mj;
        return this;
    }

    public DownloadTask retryDelayTimeCalculator(InterfaceC9019tn interfaceC9019tn) {
        this.retryDelayTimeCalculator = interfaceC9019tn;
        return this;
    }

    public DownloadTask mainThreadListener(IDownloadListener iDownloadListener) {
        return iDownloadListener == null ? this : mainThreadListenerWithHashCode(iDownloadListener.hashCode(), iDownloadListener);
    }

    public DownloadTask mainThreadListenerWithHashCode(int i, IDownloadListener iDownloadListener) {
        if (iDownloadListener != null) {
            synchronized (this.mainThreadListeners) {
                this.mainThreadListeners.put(i, iDownloadListener);
            }
            Map<EnumC11046w, IDownloadListener> map = this.singleListenerMap;
            EnumC11046w enumC11046w = EnumC11046w.MAIN;
            map.put(enumC11046w, iDownloadListener);
            synchronized (this.singleListenerHashCodeMap) {
                this.singleListenerHashCodeMap.put(i, enumC11046w);
            }
        }
        return this;
    }

    public DownloadTask subThreadListener(IDownloadListener iDownloadListener) {
        return iDownloadListener == null ? this : subThreadListenerWithHashCode(iDownloadListener.hashCode(), iDownloadListener);
    }

    public DownloadTask subThreadListenerWithHashCode(int i, IDownloadListener iDownloadListener) {
        if (iDownloadListener != null) {
            synchronized (this.subThreadListeners) {
                this.subThreadListeners.put(i, iDownloadListener);
            }
            Map<EnumC11046w, IDownloadListener> map = this.singleListenerMap;
            EnumC11046w enumC11046w = EnumC11046w.SUB;
            map.put(enumC11046w, iDownloadListener);
            synchronized (this.singleListenerHashCodeMap) {
                this.singleListenerHashCodeMap.put(i, enumC11046w);
            }
        }
        return this;
    }

    public DownloadTask notificationListener(IDownloadListener iDownloadListener) {
        return iDownloadListener == null ? this : notificationListenerWithHashCode(iDownloadListener.hashCode(), iDownloadListener);
    }

    public DownloadTask notificationListenerWithHashCode(int i, IDownloadListener iDownloadListener) {
        if (iDownloadListener != null) {
            synchronized (this.notificationListeners) {
                this.notificationListeners.put(i, iDownloadListener);
            }
            Map<EnumC11046w, IDownloadListener> map = this.singleListenerMap;
            EnumC11046w enumC11046w = EnumC11046w.NOTIFICATION;
            map.put(enumC11046w, iDownloadListener);
            synchronized (this.singleListenerHashCodeMap) {
                this.singleListenerHashCodeMap.put(i, enumC11046w);
            }
        }
        return this;
    }

    public DownloadTask notificationEventListener(InterfaceC9074ww interfaceC9074ww) {
        this.notificationEventListener = interfaceC9074ww;
        return this;
    }

    public DownloadTask interceptor(IDownloadInterceptor iDownloadInterceptor) {
        this.interceptor = iDownloadInterceptor;
        return this;
    }

    public DownloadTask depend(InterfaceC9053h interfaceC9053h) {
        this.depend = interfaceC9053h;
        return this;
    }

    public DownloadTask monitorDepend(InterfaceC9048e interfaceC9048e) {
        this.monitorDepend = interfaceC9048e;
        return this;
    }

    public DownloadTask notificationClickCallback(InterfaceC9061n interfaceC9061n) {
        this.notificationClickCallback = interfaceC9061n;
        return this;
    }

    public DownloadTask forbiddenHandler(InterfaceC9063p interfaceC9063p) {
        this.forbiddenHandler = interfaceC9063p;
        return this;
    }

    public DownloadTask diskSpaceHandler(InterfaceC9055jq interfaceC9055jq) {
        this.diskSpaceHandler = interfaceC9055jq;
        return this;
    }

    public DownloadTask name(String str) {
        this.downloadInfoBuilder.m47554vf(str);
        return this;
    }

    public DownloadTask title(String str) {
        this.downloadInfoBuilder.m47518a(str);
        return this;
    }

    public DownloadTask url(String str) {
        this.downloadInfoBuilder.m47548t(str);
        return this;
    }

    public DownloadTask savePath(String str) {
        this.downloadInfoBuilder.m47534i(str);
        return this;
    }

    public DownloadTask tempPath(String str) {
        this.downloadInfoBuilder.m47562w(str);
        return this;
    }

    public DownloadTask extra(String str) {
        this.downloadInfoBuilder.m47542mj(str);
        return this;
    }

    public DownloadTask onlyWifi(boolean z) {
        this.downloadInfoBuilder.m47557vf(z);
        return this;
    }

    public DownloadTask extraHeaders(List<C9879t> list) {
        this.downloadInfoBuilder.m47555vf(list);
        return this;
    }

    public DownloadTask maxBytes(int i) {
        this.downloadInfoBuilder.m47551vf(i);
        return this;
    }

    public DownloadTask outIp(String[] strArr) {
        this.downloadInfoBuilder.m47559vf(strArr);
        return this;
    }

    public DownloadTask outSize(int[] iArr) {
        this.downloadInfoBuilder.m47558vf(iArr);
        return this;
    }

    public DownloadTask retryCount(int i) {
        this.downloadInfoBuilder.m47516a(i);
        return this;
    }

    public DownloadTask backUpUrlRetryCount(int i) {
        this.downloadInfoBuilder.m47546t(i);
        return this;
    }

    public DownloadTask force(boolean z) {
        this.downloadInfoBuilder.m47520a(z);
        return this;
    }

    public DownloadTask needPostProgress(boolean z) {
        this.downloadInfoBuilder.m47549t(z);
        return this;
    }

    public DownloadTask maxProgressCount(int i) {
        this.downloadInfoBuilder.m47525dt(i);
        return this;
    }

    public DownloadTask minProgressTimeMsInterval(int i) {
        this.downloadInfoBuilder.m47533i(i);
        return this;
    }

    public DownloadTask backUpUrls(List<String> list) {
        this.downloadInfoBuilder.m47519a(list);
        return this;
    }

    public DownloadTask mimeType(String str) {
        this.downloadInfoBuilder.m47564y(str);
        return this;
    }

    public DownloadTask showNotification(boolean z) {
        this.downloadInfoBuilder.m47535i(z);
        return this;
    }

    public DownloadTask needHttpsToHttpRetry(boolean z) {
        this.downloadInfoBuilder.m47527dt(z);
        return this;
    }

    public DownloadTask autoResumed(boolean z) {
        this.downloadInfoBuilder.m47563w(z);
        return this;
    }

    public DownloadTask showNotificationForAutoResumed(boolean z) {
        this.downloadInfoBuilder.m47543mj(z);
        return this;
    }

    public DownloadTask packageName(String str) {
        this.downloadInfoBuilder.m47530g(str);
        return this;
    }

    public DownloadTask md5(String str) {
        this.downloadInfoBuilder.m47528fo(str);
        return this;
    }

    public DownloadTask expectFileLength(long j) {
        this.downloadInfoBuilder.m47552vf(j);
        return this;
    }

    public DownloadTask needRetryDelay(boolean z) {
        this.downloadInfoBuilder.m47529fo(z);
        return this;
    }

    public DownloadTask retryDelayTimeArray(String str) {
        this.downloadInfoBuilder.m47566z(str);
        return this;
    }

    public DownloadTask needDefaultHttpServiceBackUp(boolean z) {
        this.downloadInfoBuilder.m47565y(z);
        return this;
    }

    public DownloadTask needReuseFirstConnection(boolean z) {
        this.downloadInfoBuilder.m47567z(z);
        return this;
    }

    public DownloadTask needChunkDowngradeRetry(boolean z) {
        this.downloadInfoBuilder.m47541lg(z);
        return this;
    }

    public DownloadTask needReuseChunkRunnable(boolean z) {
        this.downloadInfoBuilder.m47531g(z);
        return this;
    }

    public DownloadTask needIndependentProcess(boolean z) {
        this.downloadInfoBuilder.m47540l(z);
        return this;
    }

    public DownloadTask enqueueType(EnqueueType enqueueType) {
        this.downloadInfoBuilder.m47553vf(enqueueType);
        return this;
    }

    public DownloadTask headConnectionAvailable(boolean z) {
        this.downloadInfoBuilder.m47538ju(z);
        return this;
    }

    public DownloadTask ignoreDataVerify(boolean z) {
        this.downloadInfoBuilder.m47532h(z);
        return this;
    }

    public DownloadTask fileUriProvider(IDownloadFileUriProvider iDownloadFileUriProvider) {
        this.fileUriProvider = iDownloadFileUriProvider;
        return this;
    }

    public DownloadTask addListenerToSameTask(boolean z) {
        this.downloadInfoBuilder.m47545qa(z);
        return this;
    }

    public DownloadTask hashCodeForSameTask(int i) {
        this.hashCodeForSameTask = i;
        return this;
    }

    public DownloadTask autoSetHashCodeForSameTask(boolean z) {
        this.autoSetHashCodeForSameTask = z;
        return this;
    }

    public DownloadTask downloadSetting(JSONObject jSONObject) {
        this.downloadInfoBuilder.m47556vf(jSONObject);
        return this;
    }

    public DownloadTask iconUrl(String str) {
        this.downloadInfoBuilder.m47537ju(str);
        return this;
    }

    public DownloadTask taskKey(String str) {
        this.downloadInfoBuilder.m47526dt(str);
        return this;
    }

    public DownloadTask executorGroup(int i) {
        this.downloadInfoBuilder.m47561w(i);
        return this;
    }

    public DownloadTask throttleNetSpeed(long j) {
        this.downloadInfoBuilder.m47517a(j);
        return this;
    }

    public DownloadTask isOpenLimitSpeed(boolean z) {
        this.downloadInfoBuilder.m47536jq(z);
        return this;
    }

    public DownloadTask needSDKMonitor(boolean z) {
        this.downloadInfoBuilder.m47524cz(z);
        return this;
    }

    public DownloadTask monitorScene(String str) {
        this.downloadInfoBuilder.m47539l(str);
        return this;
    }

    public DownloadTask extraMonitorStatus(int[] iArr) {
        this.downloadInfoBuilder.m47521a(iArr);
        return this;
    }

    public DownloadTask expiredRedownload(boolean z) {
        this.downloadInfoBuilder.m47550tn(z);
        return this;
    }

    public DownloadTask deleteCacheIfCheckFailed(boolean z) {
        this.downloadInfoBuilder.m47522c(z);
        return this;
    }

    public DownloadTask ttnetProtectTimeout(long j) {
        this.downloadInfoBuilder.m47547t(j);
        return this;
    }

    public DownloadTask distinctDirectory(boolean z) {
        this.downloadInfoBuilder.m47544ot(z);
        return this;
    }

    public DownloadTask setAutoInstall(boolean z) {
        this.downloadInfoBuilder.m47523cp(z);
        return this;
    }

    public int download() {
        this.downloadInfo = this.downloadInfoBuilder.m47560vf();
        DownloadInfo downloadInfoMo32683a = C9018t.m42251pw().mo32683a(this.downloadInfo.getId());
        if (downloadInfoMo32683a == null) {
            this.downloadInfo.generateTaskId();
            C10873vf.m53042vf(this, (BaseException) null, 0);
        } else {
            this.downloadInfo.copyTaskIdFromCacheData(downloadInfoMo32683a);
        }
        setChunkCalculator();
        C9006dt.m42128vf().m42170vf(this);
        DownloadInfo downloadInfo = this.downloadInfo;
        if (downloadInfo == null) {
            return 0;
        }
        return downloadInfo.getId();
    }

    public void asyncDownload(final InterfaceC9017qa interfaceC9017qa) {
        C7954dt.m35411vf(new Runnable() { // from class: com.byazt.s.DownloadTask.1
            @Override // java.lang.Runnable
            public void run() {
                DownloadTask.this.download();
            }
        });
    }

    public int getDownloadId() {
        DownloadInfo downloadInfo = this.downloadInfo;
        if (downloadInfo == null) {
            return 0;
        }
        return downloadInfo.getId();
    }

    public void addListenerToDownloadingSameTask() {
        C8763vf.m40734a(p007cj.mobile.p015wm.okserver.download.DownloadTask.TAG, "same task just tryDownloading, so add listener in last task instead of tryDownload");
        DownloadInfo downloadInfo = this.downloadInfo;
        if (downloadInfo != null && !downloadInfo.isAddListenerToSameTask()) {
            this.downloadInfo.setAddListenerToSameTask(true);
        }
        addListenerToDownloadingSameTask(EnumC11046w.MAIN);
        addListenerToDownloadingSameTask(EnumC11046w.SUB);
        C10873vf.m53040vf(this.monitorDepend, this.downloadInfo, new BaseException(1003, "has another same task, add Listener to old task"), 0);
    }

    private void addListenerToDownloadingSameTask(EnumC11046w enumC11046w) {
        SparseArray<IDownloadListener> downloadListeners = getDownloadListeners(enumC11046w);
        synchronized (downloadListeners) {
            for (int i = 0; i < downloadListeners.size(); i++) {
                try {
                    IDownloadListener iDownloadListener = downloadListeners.get(downloadListeners.keyAt(i));
                    if (iDownloadListener != null) {
                        C9006dt.m42128vf().m42134a(getDownloadId(), iDownloadListener, enumC11046w, false);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public SparseArray<IDownloadListener> getDownloadListeners(EnumC11046w enumC11046w) {
        if (enumC11046w == EnumC11046w.MAIN) {
            return this.mainThreadListeners;
        }
        if (enumC11046w == EnumC11046w.SUB) {
            return this.subThreadListeners;
        }
        if (enumC11046w == EnumC11046w.NOTIFICATION) {
            return this.notificationListeners;
        }
        return null;
    }

    public int getDownloadListenerSize(EnumC11046w enumC11046w) {
        int size;
        SparseArray<IDownloadListener> downloadListeners = getDownloadListeners(enumC11046w);
        if (downloadListeners == null) {
            return 0;
        }
        synchronized (downloadListeners) {
            size = downloadListeners.size();
        }
        return size;
    }

    public IDownloadListener getDownloadListenerByIndex(EnumC11046w enumC11046w, int i) {
        SparseArray<IDownloadListener> downloadListeners = getDownloadListeners(enumC11046w);
        if (downloadListeners == null || i < 0) {
            return null;
        }
        synchronized (downloadListeners) {
            try {
                if (i >= downloadListeners.size()) {
                    return null;
                }
                return downloadListeners.get(downloadListeners.keyAt(i));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized int autoCalAndGetHashCodeForSameTask() {
        try {
            IDownloadListener singleDownloadListener = getSingleDownloadListener(EnumC11046w.MAIN);
            if (singleDownloadListener == null) {
                singleDownloadListener = getSingleDownloadListener(EnumC11046w.SUB);
            }
            if (singleDownloadListener != null) {
                this.hashCodeForSameTask = singleDownloadListener.hashCode();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.hashCodeForSameTask;
    }

    public IDownloadListener getSingleDownloadListener(EnumC11046w enumC11046w) {
        return this.singleListenerMap.get(enumC11046w);
    }

    public void removeDownloadListener(int i, IDownloadListener iDownloadListener, EnumC11046w enumC11046w, boolean z) {
        int iIndexOfValue;
        SparseArray<IDownloadListener> downloadListeners = getDownloadListeners(enumC11046w);
        if (downloadListeners == null) {
            if (z && this.singleListenerMap.containsKey(enumC11046w)) {
                this.singleListenerMap.remove(enumC11046w);
                return;
            }
            return;
        }
        synchronized (downloadListeners) {
            try {
                if (z) {
                    if (this.singleListenerMap.containsKey(enumC11046w)) {
                        iDownloadListener = this.singleListenerMap.get(enumC11046w);
                        this.singleListenerMap.remove(enumC11046w);
                    }
                    if (iDownloadListener != null && (iIndexOfValue = downloadListeners.indexOfValue(iDownloadListener)) >= 0 && iIndexOfValue < downloadListeners.size()) {
                        downloadListeners.removeAt(iIndexOfValue);
                    }
                } else {
                    downloadListeners.remove(i);
                    synchronized (this.singleListenerHashCodeMap) {
                        try {
                            EnumC11046w enumC11046w2 = this.singleListenerHashCodeMap.get(i);
                            if (enumC11046w2 != null && this.singleListenerMap.containsKey(enumC11046w2)) {
                                this.singleListenerMap.remove(enumC11046w2);
                                this.singleListenerHashCodeMap.remove(i);
                            }
                        } finally {
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void addDownloadListener(int i, IDownloadListener iDownloadListener, EnumC11046w enumC11046w, boolean z) {
        Map<EnumC11046w, IDownloadListener> map;
        if (iDownloadListener == null) {
            return;
        }
        if (z && (map = this.singleListenerMap) != null) {
            map.put(enumC11046w, iDownloadListener);
            synchronized (this.singleListenerHashCodeMap) {
                this.singleListenerHashCodeMap.put(i, enumC11046w);
            }
        }
        SparseArray<IDownloadListener> downloadListeners = getDownloadListeners(enumC11046w);
        if (downloadListeners == null) {
            return;
        }
        synchronized (downloadListeners) {
            downloadListeners.put(i, iDownloadListener);
        }
    }

    private void copyListeners(SparseArray<IDownloadListener> sparseArray, SparseArray<IDownloadListener> sparseArray2) {
        sparseArray.clear();
        for (int i = 0; i < sparseArray2.size(); i++) {
            int iKeyAt = sparseArray2.keyAt(i);
            IDownloadListener iDownloadListener = sparseArray2.get(iKeyAt);
            if (iDownloadListener != null) {
                sparseArray.put(iKeyAt, iDownloadListener);
            }
        }
    }

    public void setDownloadListeners(SparseArray<IDownloadListener> sparseArray, EnumC11046w enumC11046w) {
        if (sparseArray == null) {
            return;
        }
        try {
            if (enumC11046w == EnumC11046w.MAIN) {
                synchronized (this.mainThreadListeners) {
                    copyListeners(this.mainThreadListeners, sparseArray);
                }
                return;
            } else if (enumC11046w == EnumC11046w.SUB) {
                synchronized (this.subThreadListeners) {
                    copyListeners(this.subThreadListeners, sparseArray);
                }
                return;
            } else {
                if (enumC11046w == EnumC11046w.NOTIFICATION) {
                    synchronized (this.notificationListeners) {
                        copyListeners(this.notificationListeners, sparseArray);
                    }
                    return;
                }
                return;
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        C8826qa.m41139vf(th);
    }

    public void setNotificationEventListener(InterfaceC9074ww interfaceC9074ww) {
        this.notificationEventListener = interfaceC9074ww;
    }

    public InterfaceC9015mj getChunkAdjustCalculator() {
        return this.chunkAdjustCalculator;
    }

    public void copyInterfaceFromNewTask(DownloadTask downloadTask) {
        this.chunkAdjustCalculator = downloadTask.chunkAdjustCalculator;
        this.chunkStrategy = downloadTask.chunkStrategy;
        this.singleListenerMap.clear();
        this.singleListenerMap.putAll(downloadTask.singleListenerMap);
        synchronized (this.mainThreadListeners) {
            this.mainThreadListeners.clear();
            addAll(downloadTask.mainThreadListeners, this.mainThreadListeners);
        }
        synchronized (this.subThreadListeners) {
            this.subThreadListeners.clear();
            addAll(downloadTask.subThreadListeners, this.subThreadListeners);
        }
        synchronized (this.notificationListeners) {
            this.notificationListeners.clear();
            addAll(downloadTask.notificationListeners, this.notificationListeners);
        }
        this.notificationEventListener = downloadTask.notificationEventListener;
        this.interceptor = downloadTask.interceptor;
        this.depend = downloadTask.depend;
        this.monitorDepend = downloadTask.monitorDepend;
        this.forbiddenHandler = downloadTask.forbiddenHandler;
        this.diskSpaceHandler = downloadTask.diskSpaceHandler;
        this.retryDelayTimeCalculator = downloadTask.retryDelayTimeCalculator;
        this.notificationClickCallback = downloadTask.notificationClickCallback;
        this.fileUriProvider = downloadTask.fileUriProvider;
        synchronized (this.downloadCompleteHandlers) {
            this.downloadCompleteHandlers.clear();
            this.downloadCompleteHandlers.addAll(downloadTask.downloadCompleteHandlers);
        }
    }

    public void copyListenerFromPendingTask(DownloadTask downloadTask) {
        for (Map.Entry<EnumC11046w, IDownloadListener> entry : downloadTask.singleListenerMap.entrySet()) {
            if (entry != null && !this.singleListenerMap.containsKey(entry.getKey())) {
                this.singleListenerMap.put(entry.getKey(), entry.getValue());
            }
        }
        try {
            if (downloadTask.mainThreadListeners.size() != 0) {
                synchronized (this.mainThreadListeners) {
                    removeAll(this.mainThreadListeners, downloadTask.mainThreadListeners);
                    addAll(downloadTask.mainThreadListeners, this.mainThreadListeners);
                }
            }
            if (downloadTask.subThreadListeners.size() != 0) {
                synchronized (this.subThreadListeners) {
                    removeAll(this.subThreadListeners, downloadTask.subThreadListeners);
                    addAll(downloadTask.subThreadListeners, this.subThreadListeners);
                }
            }
            if (downloadTask.notificationListeners.size() != 0) {
                synchronized (this.notificationListeners) {
                    removeAll(this.notificationListeners, downloadTask.notificationListeners);
                    addAll(downloadTask.notificationListeners, this.notificationListeners);
                }
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    private void addAll(SparseArray sparseArray, SparseArray sparseArray2) {
        if (sparseArray == null || sparseArray2 == null) {
            return;
        }
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = sparseArray.keyAt(i);
            sparseArray2.put(iKeyAt, sparseArray.get(iKeyAt));
        }
    }

    private void removeAll(SparseArray sparseArray, SparseArray sparseArray2) {
        if (sparseArray == null || sparseArray2 == null) {
            return;
        }
        int size = sparseArray2.size();
        for (int i = 0; i < size; i++) {
            sparseArray.remove(sparseArray2.keyAt(i));
        }
    }

    @NonNull
    public List<InterfaceC9056ju> getDownloadCompleteHandlers() {
        return this.downloadCompleteHandlers;
    }

    public InterfaceC9056ju getDownloadCompleteHandlerByIndex(int i) {
        synchronized (this.downloadCompleteHandlers) {
            try {
                if (i >= this.downloadCompleteHandlers.size()) {
                    return null;
                }
                return this.downloadCompleteHandlers.get(i);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public DownloadTask addDownloadCompleteHandler(InterfaceC9056ju interfaceC9056ju) {
        synchronized (this.downloadCompleteHandlers) {
            if (interfaceC9056ju != null) {
                try {
                    if (!this.downloadCompleteHandlers.contains(interfaceC9056ju)) {
                        this.downloadCompleteHandlers.add(interfaceC9056ju);
                        return this;
                    }
                } finally {
                }
            }
            return this;
        }
    }

    public DownloadTask setDownloadCompleteHandlers(List<InterfaceC9056ju> list) {
        if (list != null && !list.isEmpty()) {
            Iterator<InterfaceC9056ju> it = list.iterator();
            while (it.hasNext()) {
                addDownloadCompleteHandler(it.next());
            }
        }
        return this;
    }

    private void setChunkCalculator() {
        if (this.downloadInfo.getThrottleNetSpeed() > 0) {
            chunkStategy(new InterfaceC9022y() { // from class: com.byazt.s.DownloadTask.2
                @Override // com.byazt.p532mx.InterfaceC9022y
                /* JADX INFO: renamed from: vf */
                public int mo32909vf(long j) {
                    return 1;
                }
            });
        }
    }
}
