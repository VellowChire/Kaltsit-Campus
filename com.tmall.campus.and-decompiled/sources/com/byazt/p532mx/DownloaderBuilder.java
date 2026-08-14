package com.byazt.p532mx;

import android.content.Context;
import com.byazt.p428i.IDownloadHttpService;
import com.byazt.p428i.InterfaceC8207w;
import com.byazt.p428i.InterfaceC8208y;
import com.byazt.p535n.InterfaceC9056ju;
import com.byazt.p535n.InterfaceC9061n;
import com.byazt.p535n.InterfaceC9070td;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p782y.InterfaceC10871a;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 69, 1595})
public class DownloaderBuilder {
    public InterfaceC9015mj chunkAdjustCalculator;
    public InterfaceC9022y chunkCntCalculator;
    public ExecutorService chunkDownloadExecutor;
    public final Context context;
    public ExecutorService cpuThreadExecutor;
    public ExecutorService dbThreadExecutor;
    public InterfaceC9007fo downloadCache;
    public InterfaceC8207w downloadDns;
    public boolean downloadInMultiProcess;
    public InterfaceC9013l downloadLaunchHandler;
    public InterfaceC10871a downloadMonitorListener;
    public InterfaceC9070td downloadSetting;
    public InterfaceC8208y headHttpService;
    public IDownloadHttpService httpService;
    public InterfaceC9023z idGenerator;
    public ExecutorService ioThreadExecutor;
    public int maxDownloadPoolSize;
    public ExecutorService mixApkDownloadExecutor;
    public ExecutorService mixDefaultDownloadExecutor;
    public ExecutorService mixFrequentDownloadExecutor;
    public InterfaceC9005cz monitorConfig;
    public InterfaceC9061n notificationClickCallback;
    public ExecutorService okHttpDispatcherExecutor;
    public InterfaceC9016ot ttNetHandler;
    public int writeBufferSize;
    public List<InterfaceC9056ju> downloadCompleteHandlers = new ArrayList();
    public boolean needAutoRefreshUnSuccessTask = true;
    public int downloadExpSwitch = 1056964607;

    public DownloaderBuilder(Context context) {
        this.context = context;
    }

    public DownloaderBuilder writeBufferSize(int i) {
        this.writeBufferSize = i;
        return this;
    }

    public DownloaderBuilder chunkAdjustCalculator(InterfaceC9015mj interfaceC9015mj) {
        this.chunkAdjustCalculator = interfaceC9015mj;
        return this;
    }

    public DownloaderBuilder idGenerator(InterfaceC9023z interfaceC9023z) {
        this.idGenerator = interfaceC9023z;
        return this;
    }

    public DownloaderBuilder downloadCache(InterfaceC9007fo interfaceC9007fo) {
        this.downloadCache = interfaceC9007fo;
        return this;
    }

    public DownloaderBuilder maxDownloadPoolSize(int i) {
        this.maxDownloadPoolSize = i;
        return this;
    }

    public DownloaderBuilder chunkCntCalculator(InterfaceC9022y interfaceC9022y) {
        this.chunkCntCalculator = interfaceC9022y;
        return this;
    }

    public DownloaderBuilder httpService(IDownloadHttpService iDownloadHttpService) {
        this.httpService = iDownloadHttpService;
        return this;
    }

    public DownloaderBuilder headHttpService(InterfaceC8208y interfaceC8208y) {
        this.headHttpService = interfaceC8208y;
        return this;
    }

    public DownloaderBuilder downloadLaunchHandler(InterfaceC9013l interfaceC9013l) {
        this.downloadLaunchHandler = interfaceC9013l;
        return this;
    }

    public DownloaderBuilder cpuThreadExecutor(ExecutorService executorService) {
        this.cpuThreadExecutor = executorService;
        return this;
    }

    public DownloaderBuilder ioThreadExecutor(ExecutorService executorService) {
        this.ioThreadExecutor = executorService;
        return this;
    }

    public DownloaderBuilder mixDefaultDownloadExecutor(ExecutorService executorService) {
        this.mixDefaultDownloadExecutor = executorService;
        return this;
    }

    public DownloaderBuilder mixFrequentDownloadExecutor(ExecutorService executorService) {
        this.mixFrequentDownloadExecutor = executorService;
        return this;
    }

    public DownloaderBuilder mixApkDownloadExecutor(ExecutorService executorService) {
        this.mixApkDownloadExecutor = executorService;
        return this;
    }

    public DownloaderBuilder dbThreadExecutor(ExecutorService executorService) {
        this.dbThreadExecutor = executorService;
        return this;
    }

    public DownloaderBuilder chunkThreadExecutor(ExecutorService executorService) {
        this.chunkDownloadExecutor = executorService;
        return this;
    }

    public DownloaderBuilder okHttpDispatcherExecutor(ExecutorService executorService) {
        this.okHttpDispatcherExecutor = executorService;
        return this;
    }

    public DownloaderBuilder downloadInMultiProcess(boolean z) {
        this.downloadInMultiProcess = z;
        return this;
    }

    public DownloaderBuilder monitorConfig(InterfaceC9005cz interfaceC9005cz) {
        this.monitorConfig = interfaceC9005cz;
        return this;
    }

    public DownloaderBuilder downloadExpSwitch(int i) {
        this.downloadExpSwitch = i;
        return this;
    }

    public DownloaderBuilder ttNetHandler(InterfaceC9016ot interfaceC9016ot) {
        this.ttNetHandler = interfaceC9016ot;
        return this;
    }

    public DownloaderBuilder addDownloadCompleteHandler(InterfaceC9056ju interfaceC9056ju) {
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

    public DownloaderBuilder needAutoRefreshUnSuccessTask(boolean z) {
        this.needAutoRefreshUnSuccessTask = z;
        return this;
    }

    public DownloaderBuilder notificationClickCallback(InterfaceC9061n interfaceC9061n) {
        this.notificationClickCallback = interfaceC9061n;
        return this;
    }

    public DownloaderBuilder downloadSetting(InterfaceC9070td interfaceC9070td) {
        this.downloadSetting = interfaceC9070td;
        return this;
    }

    public DownloaderBuilder downloadMonitorListener(InterfaceC10871a interfaceC10871a) {
        this.downloadMonitorListener = interfaceC10871a;
        return this;
    }

    public DownloaderBuilder downloadDns(InterfaceC8207w interfaceC8207w) {
        this.downloadDns = interfaceC8207w;
        return this;
    }

    public Context getContext() {
        return this.context;
    }

    public InterfaceC9007fo getDownloadCache() {
        return this.downloadCache;
    }

    public InterfaceC9023z getIdGenerator() {
        return this.idGenerator;
    }

    public IDownloadHttpService getHttpService() {
        return this.httpService;
    }

    public InterfaceC8208y getHeadHttpService() {
        return this.headHttpService;
    }

    public InterfaceC9013l getDownloadLaunchHandler() {
        return this.downloadLaunchHandler;
    }

    public ExecutorService getCPUThreadExecutor() {
        return this.cpuThreadExecutor;
    }

    public ExecutorService getIOThreadExecutor() {
        return this.ioThreadExecutor;
    }

    public ExecutorService getMixDefaultDownloadExecutor() {
        return this.mixDefaultDownloadExecutor;
    }

    public ExecutorService getMixFrequentDownloadExecutor() {
        return this.mixFrequentDownloadExecutor;
    }

    public ExecutorService getMixApkDownloadExecutor() {
        return this.mixApkDownloadExecutor;
    }

    public ExecutorService getDBThreadExecutor() {
        return this.dbThreadExecutor;
    }

    public ExecutorService getChunkThreadExecutor() {
        return this.chunkDownloadExecutor;
    }

    public ExecutorService getOkHttpDispatcherExecutor() {
        return this.okHttpDispatcherExecutor;
    }

    public List<InterfaceC9056ju> getDownloadCompleteHandlers() {
        return this.downloadCompleteHandlers;
    }

    public int getMaxDownloadPoolSize() {
        return this.maxDownloadPoolSize;
    }

    public InterfaceC9022y getChunkCntCalculator() {
        return this.chunkCntCalculator;
    }

    public InterfaceC9015mj getChunkAdjustCalculator() {
        return this.chunkAdjustCalculator;
    }

    public int getWriteBufferSize() {
        return this.writeBufferSize;
    }

    public boolean isDownloadInMultiProcess() {
        return this.downloadInMultiProcess;
    }

    public InterfaceC9005cz getMonitorConfig() {
        return this.monitorConfig;
    }

    public int getDownloadExpSwitch() {
        return this.downloadExpSwitch;
    }

    public InterfaceC9016ot getTTNetHandler() {
        return this.ttNetHandler;
    }

    public boolean needAutoRefreshUnSuccessTask() {
        return this.needAutoRefreshUnSuccessTask;
    }

    public InterfaceC9061n getNotificationClickCallback() {
        return this.notificationClickCallback;
    }

    public InterfaceC9070td getDownloadSetting() {
        return this.downloadSetting;
    }

    public InterfaceC10871a getDownloadMonitorListener() {
        return this.downloadMonitorListener;
    }

    public InterfaceC8207w getDownloadDns() {
        return this.downloadDns;
    }

    public Downloader build() {
        return new Downloader(this);
    }
}
