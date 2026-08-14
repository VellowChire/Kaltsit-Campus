package com.alibaba.motu.crashreporter;

import android.content.Context;
import com.alibaba.motu.crashreporter.CatcherManager;
import com.alibaba.motu.crashreporter.Propertys;
import com.alibaba.motu.tbrest.utils.AppUtils;
import com.alibaba.motu.tbrest.utils.StringUtils;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.login4android.session.SessionManager;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class CrashReporter {
    public static final CrashReporter INSTANCE = new CrashReporter();
    public CatcherManager mCatcherManager;
    public Configuration mConfiguration;
    public Context mContext;
    public LabFeatureManager mLabFeatureManager;
    public String mProcessName;
    public ReportBuilder mReportBuilder;
    public ReporterContext mReporterContext;
    public RunningStateMonitor mRunningStateMonitor;
    public SendManager mSendManager;
    public StorageManager mStorageManager;
    public AtomicBoolean initing = new AtomicBoolean(false);
    public volatile boolean initSuccess = false;
    public AtomicBoolean changing = new AtomicBoolean(false);
    public volatile boolean enabled = false;
    public AtomicBoolean scaning = new AtomicBoolean(false);
    public AtomicBoolean sending = new AtomicBoolean(false);

    public static CrashReporter getInstance() {
        return INSTANCE;
    }

    public void initialize(Context context, String str, String str2, String str3, String str4, Configuration configuration) {
        long jCurrentTimeMillis;
        if (this.initing.compareAndSet(false, true)) {
            try {
                jCurrentTimeMillis = System.currentTimeMillis();
            } catch (Exception e) {
                LogUtil.m1941e("initialize", e);
            }
            if (context == null) {
                throw new NullPointerException(AtomString.ATOM_EXT_context);
            }
            if (StringUtils.isBlank(str)) {
                throw new IllegalArgumentException("appId can't empty");
            }
            if (StringUtils.isBlank(str2)) {
                throw new IllegalArgumentException("appKey");
            }
            Context applicationContext = context.getApplicationContext();
            this.mContext = applicationContext;
            if (applicationContext == null) {
                this.mContext = context;
            }
            if (configuration == null) {
                this.mConfiguration = Configuration.getInstance();
            } else {
                this.mConfiguration = configuration;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            ReporterContext reporterContext = new ReporterContext(this.mContext);
            this.mReporterContext = reporterContext;
            reporterContext.setProperty(new Propertys.Property("STARTUP_TIME", String.valueOf(jCurrentTimeMillis)));
            this.mReporterContext.setProperty(new Propertys.Property("APP_ID", str, true));
            this.mReporterContext.setProperty(new Propertys.Property("APP_KEY", str2, true));
            this.mReporterContext.setProperty(new Propertys.Property("APP_VERSION", StringUtils.defaultString(str3, "DEFAULT")));
            this.mReporterContext.setProperty(new Propertys.Property("CHANNEL", str4, true));
            String myProcessNameByCmdline = AppUtils.getMyProcessNameByCmdline();
            this.mProcessName = myProcessNameByCmdline;
            if (StringUtils.isBlank(myProcessNameByCmdline)) {
                this.mProcessName = AppUtils.getMyProcessNameByAppProcessInfo(context);
            }
            String strDefaultString = StringUtils.defaultString(this.mProcessName, "DEFAULT");
            this.mProcessName = strDefaultString;
            this.mReporterContext.setProperty(new Propertys.Property(SessionManager.CURRENT_PROCESS, strDefaultString, true));
            LogUtil.m1939d("CrashSDK ReporterContext initialize complete elapsed time:" + (System.currentTimeMillis() - jCurrentTimeMillis2) + "ms.");
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            this.mStorageManager = new StorageManager(context, this.mProcessName);
            LogUtil.m1939d("CrashSDK StorageManager initialize complete elapsed time:" + (System.currentTimeMillis() - jCurrentTimeMillis3) + "ms.");
            long jCurrentTimeMillis4 = System.currentTimeMillis();
            this.mReportBuilder = new ReportBuilder(this.mContext, this.mReporterContext, this.mConfiguration, this.mStorageManager);
            LogUtil.m1939d("CrashSDK ReportBuilder initialize complete elapsed time:" + (System.currentTimeMillis() - jCurrentTimeMillis4) + "ms.");
            long jCurrentTimeMillis5 = System.currentTimeMillis();
            this.mSendManager = new SendManager(this.mContext, this.mReporterContext, this.mConfiguration, this.mReportBuilder);
            LogUtil.m1939d("CrashSDK SendManager initialize complete elapsed time:" + (System.currentTimeMillis() - jCurrentTimeMillis5) + "ms.");
            long jCurrentTimeMillis6 = System.currentTimeMillis();
            this.mRunningStateMonitor = new RunningStateMonitor(context, str, str2, str3, this.mProcessName, jCurrentTimeMillis, this.mStorageManager, new DefaultStartupStateAnalyzeCallback());
            MotuCrashReporter.getInstance().asyncTaskThread.start(this.mRunningStateMonitor);
            LogUtil.m1939d("CrashSDK RunningStateMonitor initialize complete elapsed time:" + (System.currentTimeMillis() - jCurrentTimeMillis6) + "ms.");
            long jCurrentTimeMillis7 = System.currentTimeMillis();
            this.mCatcherManager = new CatcherManager(context, this.mProcessName, this.mReporterContext, this.mConfiguration, this.mStorageManager, this.mReportBuilder, this.mSendManager);
            LogUtil.m1939d("CrashSDK CatcherManager initialize complete elapsed time:" + (System.currentTimeMillis() - jCurrentTimeMillis7) + "ms.");
            long jCurrentTimeMillis8 = System.currentTimeMillis();
            this.mLabFeatureManager = new LabFeatureManager(this.mContext, this.mConfiguration, this.mCatcherManager);
            LogUtil.m1939d("CrashSDK LabFeatureManager initialize complete elapsed time:" + (System.currentTimeMillis() - jCurrentTimeMillis8) + "ms.");
            LogUtil.m1939d("CrashSDK initialize complete elapsed time:" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms.");
            this.initSuccess = true;
            long jCurrentTimeMillis9 = System.currentTimeMillis();
            scanAll();
            sendAll();
            LogUtil.m1939d("CrashSDK doBefore complete elapsed time:" + (System.currentTimeMillis() - jCurrentTimeMillis9) + "ms.");
        }
    }

    public class DefaultStartupStateAnalyzeCallback {
        public DefaultStartupStateAnalyzeCallback() {
        }

        public void onComplete(int i) {
            int i2 = i & 1;
            int i3 = i & 16;
            if (i2 == 1 && i3 == 16) {
                if (Utils.isServiceProcess(CrashReporter.this.mProcessName).booleanValue()) {
                    throw new RuntimeException("service process name:" + CrashReporter.this.mProcessName + " launching too fast and too many");
                }
                CrashReporter crashReporter = CrashReporter.this;
                if (Utils.isUIProcess(crashReporter.mContext, crashReporter.mProcessName).booleanValue()) {
                    if (AppUtils.isBackgroundRunning(CrashReporter.this.mContext).booleanValue() || CrashReporter.this.mConfiguration.getBoolean("Configuration.enableUIProcessSafeGuard", false)) {
                        throw new RuntimeException("ui process name:" + CrashReporter.this.mProcessName + " launching too fast and too many");
                    }
                    Utils.stopService(CrashReporter.this.mContext);
                }
            }
        }
    }

    public void enable() {
        if (!this.initSuccess || this.enabled) {
            return;
        }
        if (this.changing.compareAndSet(false, true)) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.mCatcherManager.enable();
                this.mLabFeatureManager.enable();
                this.enabled = true;
                LogUtil.m1939d("CrashSDK enable complete elapsed time:" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms.");
            } finally {
                this.changing.set(false);
            }
        }
    }

    public void scanAll() {
        if (this.initSuccess) {
            if (this.scaning.compareAndSet(false, true)) {
                try {
                    try {
                        this.mCatcherManager.doScan();
                    } catch (Exception e) {
                        LogUtil.m1941e("scan all", e);
                    }
                } finally {
                    this.scaning.set(false);
                }
            }
        }
    }

    public void sendAll() {
        if (this.initSuccess) {
            if (this.sending.compareAndSet(false, true)) {
                try {
                    try {
                        this.mSendManager.sendAllReport();
                    } catch (Exception e) {
                        LogUtil.m1941e("send all", e);
                    }
                } finally {
                    this.sending.set(false);
                }
            }
        }
    }

    public void setProperty(Propertys.Property property) {
        if (this.initSuccess) {
            this.mReporterContext.setProperty(property);
        }
    }

    public String getProperty(String str) {
        if (this.initSuccess) {
            return this.mReporterContext.getProperty(str);
        }
        return null;
    }

    public void refreshAppVersion(String str) {
        if (this.initSuccess && StringUtils.isNotBlank(str)) {
            setProperty(new Propertys.Property("APP_VERSION", str));
            this.mCatcherManager.refreshNativeInfo();
        }
    }

    public void registerLifeCallbacks(Context context) {
        this.mCatcherManager.registerLifeCallbacks(context);
    }

    public void addNativeHeaderInfo(String str, String str2) {
        if (this.initSuccess && StringUtils.isNotBlank(str) && StringUtils.isNotBlank(str2)) {
            this.mCatcherManager.addNativeHeaderInfo(str, str2);
        }
    }

    public void closeNativeSignalTerm() {
        if (this.initSuccess) {
            this.mCatcherManager.closeNativeSignalTerm();
        }
    }

    public void addUncaughtExceptionLinster(CatcherManager.UncaughtExceptionLinster uncaughtExceptionLinster) {
        if (this.initSuccess) {
            this.mCatcherManager.addUncaughtExceptionLinster(uncaughtExceptionLinster);
        }
    }

    public List<CatcherManager.UncaughtExceptionLinster> getAllUncaughtExceptionLinster() {
        if (this.initSuccess) {
            return this.mCatcherManager.getAllUncaughtExceptionLinster();
        }
        return null;
    }

    public void addSendLinster(ICrashReportSendListener iCrashReportSendListener) {
        if (this.initSuccess) {
            this.mSendManager.addListener(iCrashReportSendListener);
        }
    }

    public void removeSendLinster(ICrashReportSendListener iCrashReportSendListener) {
        if (this.initSuccess) {
            this.mSendManager.removeListener(iCrashReportSendListener);
        }
    }
}
