package com.taobao.tao.log;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.taobao.android.tlog.protocol.TLogSecret;
import com.taobao.tao.log.interceptor.ITLogRealTimeUploader;
import com.taobao.tao.log.interceptor.RealTimeLogManager;
import com.taobao.tao.log.interceptor.RealTimeLogMessageManager;
import com.taobao.tao.log.interceptor.RealTimeLogMtopUploader;
import com.taobao.tao.log.message.MessageInfo;
import com.taobao.tao.log.message.MessageSender;
import com.taobao.tao.log.monitor.DefaultTLogMonitorImpl;
import com.taobao.tao.log.monitor.TLogMonitor;
import com.taobao.tao.log.statistics.DefaultTLogStatistics;
import com.taobao.tao.log.statistics.ITLogStatistics;
import com.taobao.tao.log.statistics.TLogStatisticsManager;
import com.taobao.tao.log.task.CommandManager;
import com.taobao.tao.log.task.PullTask;
import com.taobao.tao.log.task.StartUpRequestTask;
import com.taobao.tao.log.upload.FileUploadManager;
import com.taobao.tao.log.upload.LogUploader;
import com.taobao.tao.log.uploader.service.CommonUDFUploader;
import com.taobao.tao.log.uploader.service.TLogFileUploader;
import com.taobao.tao.log.utils.TLogFileManager;
import com.taobao.tao.log.utils.TLogMultiProcessTool;
import com.taobao.tao.log.utils.TLogThreadPool;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class TLogInitializer {
    public static final int INIT_END = 2;
    public static final int INIT_ING = 1;
    public static final int INIT_NO = 0;
    private static final String TAG = "TLOG";
    public String accsServiceId;
    public String accsTag;
    private Application application;
    private Context context;
    public Map<String, TLogFileUploader> fileUploaderMap;
    private ITLogStatistics iTLogStatistics;
    private LogUploader logUploader;
    private volatile int mInitState;
    public String messageHostName;
    private MessageSender messageSender;
    public String ossBucketName;
    private ITLogRealTimeUploader realTimeUploader;
    public String realtimeAccsServiceId;
    private TLogMonitor tLogMonitor;

    @Deprecated
    public TLogInitializer setInitSync(boolean sync) {
        return this;
    }

    private TLogInitializer() {
        this.mInitState = 0;
        this.ossBucketName = "motu-debug-log";
        this.messageHostName = "adash.emas-ha.cn";
        this.accsServiceId = "ha-remote-debug";
        this.realtimeAccsServiceId = "real_time_log";
        this.accsTag = null;
        this.fileUploaderMap = new ConcurrentHashMap();
        this.logUploader = null;
        this.messageSender = null;
        this.tLogMonitor = null;
    }

    public static class SingletonHolder {
        private static final TLogInitializer INSTANCE = new TLogInitializer();

        private SingletonHolder() {
        }
    }

    public static TLogInitializer getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public TLogInitializer init() {
        if (this.mInitState != 0) {
            return this;
        }
        this.mInitState = 1;
        TLogMultiProcessTool.registerMultiProcessReceiver(this.context);
        TLogConfig.load(this.context);
        TLogFileManager.init(this.context);
        TLogStatisticsManager.init(this.context, TLogConfig.utConfigRate, TLogConfig.fileSizeRate);
        RealTimeLogManager.init(this.context);
        TLogNative.appenderOpen(TLogConfig.logLevel.getIndex(), TLogFileManager.getLogCacheDir().getAbsolutePath(), TLogFileManager.getLogFileDir().getAbsolutePath(), TLogConfig.namePrefix, TLogFileManager.getLogSuffix(), TLogConfig.appkey, TLogConfig.logMaxSize, TLogConfig.logCacheSize, TLogConfig.useZstd, TLogConfig.zstdLevel, TLogConfig.maxLogDays, TLogConfig.useSlice, TLogConfig.sliceSize, TLogConfig.sliceTotalSize);
        if (TLogNative.isSoOpen()) {
            try {
                TLogNative.setConsoleLogOpen(false);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        TLogController.getInstance().updateLogLevel(TLogConfig.logLevel);
        TLogController.getInstance().updateAsyncConfig();
        CommandManager.getInstance().init();
        CommonUDFUploader commonUDFUploader = new CommonUDFUploader();
        setTLogUserDefineUploader(commonUDFUploader.getBizCode(), commonUDFUploader);
        this.mInitState = 2;
        String str = String.format("tlog init end! Config: %s", TLogConfig.dumpConfig());
        TLog.loge("TLOG", "init", str);
        Log.e("TLOG", str);
        return this;
    }

    public TLogInitializer builder(Context context, LogLevel logLevel, String logDir, String nameprefix, String appkey, String appVersion) {
        if (this.mInitState != 0) {
            return this;
        }
        this.context = context;
        TLogConfig.isAppDebug = TLogUtils.isAPKDebug(context);
        TLogConfig.logLevel = logLevel;
        TLogConfig.appkey = appkey;
        TLogConfig.appVersion = appVersion;
        if (!TextUtils.isEmpty(nameprefix)) {
            TLogConfig.namePrefix = nameprefix.replaceAll("[:*?<>|\"\\\\/]", "-");
        }
        return this;
    }

    public TLogInitializer setAppId(String appId) {
        TLogConfig.appId = appId;
        return this;
    }

    public TLogInitializer setProcessName(String processName) {
        TLogConfig.processName = processName;
        return this;
    }

    public TLogInitializer setPackageName(String packageName) {
        TLogConfig.packageName = packageName;
        return this;
    }

    public TLogInitializer setApplication(Application application) {
        this.application = application;
        return this;
    }

    public TLogInitializer setAppVersion(String appVersion) {
        TLogConfig.appVersion = appVersion;
        return this;
    }

    public TLogInitializer setUtdid(String utdid) {
        TLogConfig.utdid = utdid;
        return this;
    }

    public TLogInitializer setSecurityKey(String key) {
        TLogConfig.mRandomSecret = key;
        return this;
    }

    public TLogInitializer changeRsaPublishKey(String rsaPublishKey) {
        if (rsaPublishKey != null) {
            TLogSecret.getInstance().setRsapublickey(rsaPublishKey);
        }
        return this;
    }

    public TLogInitializer setMessageSender(MessageSender sender) {
        this.messageSender = sender;
        if (sender != null) {
            MessageInfo messageInfo = new MessageInfo();
            messageInfo.context = this.context;
            messageInfo.appKey = getInstance().getAppkey();
            messageInfo.accsServiceId = this.accsServiceId;
            this.messageSender.init(messageInfo);
            StartUpRequestTask.execute();
            PullTask.getInstance().start();
        }
        return this;
    }

    public TLogInitializer setTaoBaoMessageSender(MessageSender sender) {
        this.messageSender = sender;
        if (sender != null) {
            MessageInfo messageInfo = new MessageInfo();
            messageInfo.context = this.context;
            messageInfo.appKey = getInstance().getAppkey();
            messageInfo.accsServiceId = this.accsServiceId;
            this.messageSender.init(messageInfo);
        }
        return this;
    }

    public TLogInitializer startUpAndPull() {
        try {
            if (this.context == null) {
                return this;
            }
            if (this.messageSender != null) {
                StartUpRequestTask.execute();
                PullTask.getInstance().start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        TLogThreadPool.getInstance().executeUpload(new Runnable() { // from class: com.taobao.tao.log.TLogInitializer$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$startUpAndPull$0();
            }
        });
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startUpAndPull$0() {
        try {
            if (TLogConfig.isMainProcess()) {
                RealTimeLogManager.checkOnceConfig(this.context);
                TLogStatisticsManager.statisticsFile(this.context);
                FileUploadManager.checkFailedUpload();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public TLogInitializer setTLogUserDefineUploader(String bizCode, TLogFileUploader uploader) {
        try {
            this.fileUploaderMap.put(bizCode, uploader);
        } catch (Exception e) {
            Log.e("TLOG", "regist tlog user define uploader error", e);
        }
        return this;
    }

    public TLogInitializer setLogUploader(LogUploader uploader) {
        this.logUploader = uploader;
        return this;
    }

    public TLogInitializer setTTid(String ttid) {
        TLogConfig.ttid = ttid;
        return this;
    }

    public TLogInitializer useDataStoreLog(boolean yes) {
        TLogConfig.storeLogOnInternal = yes;
        return this;
    }

    public TLogInitializer setDebugMode(boolean debug) {
        TLogConfig.isDebug = debug;
        return this;
    }

    public TLogInitializer disableToLogcat() {
        TLogConfig.isAppDebug = false;
        return this;
    }

    public TLogInitializer settLogMonitor(TLogMonitor tLogMonitor) {
        this.tLogMonitor = tLogMonitor;
        return this;
    }

    public TLogInitializer setLogMaxSize(long maxSize) {
        TLogConfig.logMaxSize = maxSize;
        return this;
    }

    public TLogInitializer setDefaultUTRate(int utRate) {
        TLogConfig.utConfigRate = utRate;
        return this;
    }

    public TLogInitializer setDefaultFileRate(int fileRate) {
        TLogConfig.fileSizeRate = fileRate;
        return this;
    }

    public TLogInitializer setBufferSize(int size) {
        TLogConfig.logCacheSize = size;
        TLogConfig.isUserSetBuffer = true;
        return this;
    }

    public TLogInitializer enableZstd(boolean enable) {
        TLogConfig.useZstd = enable;
        return this;
    }

    public TLogInitializer setZstdLevel(int zstdLevel) {
        TLogConfig.zstdLevel = zstdLevel;
        return this;
    }

    public TLogInitializer enableSlice(boolean enable) {
        TLogConfig.useSlice = enable;
        return this;
    }

    public TLogInitializer setSliceSize(long size) {
        TLogConfig.sliceSize = size;
        return this;
    }

    public TLogInitializer setSliceTotalSize(long size) {
        TLogConfig.sliceTotalSize = size;
        return this;
    }

    public TLogInitializer setMaxLogDays(int days) {
        TLogConfig.maxLogDays = days;
        return this;
    }

    public TLogInitializer setCurrentLogUploadScope(int hours) {
        TLogConfig.uploadSliceScope = hours;
        return this;
    }

    public void updateLogLevel(String level) {
        try {
            TLogConfig.logLevel = TLogUtils.convertLogLevel(level);
            TLogController.getInstance().setLogLevel(TLogConfig.logLevel);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int getInitState() {
        return this.mInitState;
    }

    public void startUpSampling(Integer sampling) {
        StartUpRequestTask.updateSample(sampling);
    }

    public static ITLogController getTLogControler() {
        return TLogController.getInstance();
    }

    public TLogInitializer setUserNick(String userNick) {
        TLogConfig.userNick = userNick;
        return this;
    }

    public String getNameprefix() {
        return TLogConfig.namePrefix;
    }

    public LogUploader getLogUploader() {
        return this.logUploader;
    }

    public MessageSender getMessageSender() {
        return this.messageSender;
    }

    public TLogMonitor gettLogMonitor() {
        if (this.tLogMonitor == null) {
            this.tLogMonitor = new DefaultTLogMonitorImpl();
        }
        return this.tLogMonitor;
    }

    public String getTtid() {
        return TLogConfig.ttid;
    }

    public Context getContext() {
        return this.context;
    }

    public Application getApplication() {
        return this.application;
    }

    public String getAppId() {
        if (TLogConfig.appId == null) {
            TLogConfig.appId = TLogConfig.appkey + "@android";
        }
        return TLogConfig.appId;
    }

    public String getAppkey() {
        return TLogConfig.appkey;
    }

    public String getAppVersion() {
        return TLogConfig.appVersion;
    }

    public String getProcessName() {
        return TLogConfig.processName;
    }

    public String getPackageName() {
        return TLogConfig.packageName;
    }

    public static String getUTDID() {
        return TLogConfig.utdid;
    }

    public String getUserNick() {
        return TLogConfig.userNick;
    }

    public boolean isDebugable() {
        return TLogConfig.isDebug || TLogConfig.isAppDebug;
    }

    public boolean isScanUploadEnable() {
        return TLogConfig.tlogScanUpload;
    }

    public TLogInitializer setTLogStatistics(ITLogStatistics statistics) {
        this.iTLogStatistics = statistics;
        return this;
    }

    public ITLogStatistics getTLogStatistics() {
        if (this.iTLogStatistics == null) {
            this.iTLogStatistics = new DefaultTLogStatistics();
        }
        return this.iTLogStatistics;
    }

    public TLogInitializer setRealTimeUploader(ITLogRealTimeUploader uploader) {
        if (this.realTimeUploader == null) {
            this.realTimeUploader = uploader;
        }
        return this;
    }

    public ITLogRealTimeUploader getRealTimeUploader() {
        if (this.realTimeUploader == null) {
            this.realTimeUploader = new RealTimeLogMtopUploader();
        }
        return this.realTimeUploader;
    }

    public TLogInitializer setRealTimeMessageSender(MessageSender sender) {
        RealTimeLogMessageManager.setMessageSender(sender);
        return this;
    }

    public TLogInitializer setZstdLibPath(String libPath) {
        TLogConfig.zstdLibPath = libPath;
        return this;
    }

    public TLogInitializer enableLogIntercept(boolean intercept, boolean realTime) {
        TLogConfig.isInterceptEnable = intercept;
        TLogConfig.isRealTimeLogEnable = realTime;
        return this;
    }

    public TLogInitializer setPthreadStackSize(int size) {
        if (size <= 2048) {
            TLogConfig.pthreadStackSize = size * 1024;
        }
        return this;
    }
}
