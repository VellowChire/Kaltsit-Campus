package com.alibaba.motu.crashreporter;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Debug;
import android.os.Looper;
import android.os.SystemClock;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.ArrayMap;
import android.util.Log;
import android.util.Printer;
import android.webkit.ValueCallback;
import com.alibaba.motu.crashreporter.Utils;
import com.alibaba.motu.crashreporter.async.AsyncThreadPool;
import com.alibaba.motu.crashreporter.ignores.NonSystemThreadIgnore;
import com.alibaba.motu.crashreporter.ignores.UncaughtExceptionIgnore;
import com.alibaba.motu.crashreporter.memory.MemoryTracker;
import com.alibaba.motu.tbrest.SendService;
import com.alibaba.motu.tbrest.utils.AppUtils;
import com.alibaba.motu.tbrest.utils.StringUtils;
import com.baidu.mobads.sdk.internal.C5735bn;
import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import com.p1574uc.crashsdk.export.CrashApi;
import com.p1574uc.crashsdk.export.LogType;
import com.p1574uc.crashsdk.export.VersionInfo;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.aranger.constant.Constants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.Thread;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.network.impl.ResponseProtocolType;

/* JADX INFO: loaded from: classes2.dex */
public final class CatcherManager {
    public ANRCatcher mANRCatcher;
    public final String mAppVersion;
    public Configuration mConfiguration;
    public Context mContext;
    public String mCurrentViewName;
    public String mProcessName;
    public ReportBuilder mReportBuilder;
    public ReporterContext mReporterContext;
    public SendManager mSendManager;
    public StorageManager mStorageManager;
    public UCNativeExceptionCatcher mUCNativeExceptionCatcher;
    public UncaughtExceptionCatcher mUncaughtExceptionCatcher;
    public boolean mIsForeground = false;
    public CrashApi mCrashApi = null;
    public String[] activityInfoList = new String[100];
    public String lastUrl = null;
    public Application.ActivityLifecycleCallbacks mLifecycleCallbacks = new C34111();

    public interface UncaughtExceptionLinster {
        Map<String, Object> onUncaughtException(Thread thread, Throwable th);

        boolean originalEquals(Object obj);
    }

    public CatcherManager(Context context, String str, ReporterContext reporterContext, Configuration configuration, StorageManager storageManager, ReportBuilder reportBuilder, SendManager sendManager) {
        this.mReporterContext = reporterContext;
        this.mContext = context;
        this.mProcessName = str;
        this.mConfiguration = configuration;
        this.mStorageManager = storageManager;
        this.mReportBuilder = reportBuilder;
        this.mSendManager = sendManager;
        if (reporterContext != null) {
            this.mAppVersion = reporterContext.getProperty("APP_VERSION");
        } else {
            this.mAppVersion = "DEFAULT";
        }
        if (configuration.getBoolean("Configuration.enableUncaughtExceptionCatch", true)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            UncaughtExceptionCatcher uncaughtExceptionCatcher = new UncaughtExceptionCatcher();
            this.mUncaughtExceptionCatcher = uncaughtExceptionCatcher;
            uncaughtExceptionCatcher.addIgnore(new NonSystemThreadIgnore());
            LogUtil.m1939d("CrashSDK UncaughtExceptionCatcher initialize complete elapsed time:" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms.");
        }
        if (configuration.getBoolean("Configuration.enableNativeExceptionCatch", true)) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            this.mUCNativeExceptionCatcher = new UCNativeExceptionCatcher(context);
            LogUtil.m1939d("CrashSDK UCNativeExceptionCatcher initialize complete elapsed time:" + (System.currentTimeMillis() - jCurrentTimeMillis2) + "ms.");
        }
        if (configuration.getBoolean("Configuration.enableANRCatch", true)) {
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            new AnrOrangeLauncher().init(context, null);
            this.mANRCatcher = new ANRCatcher();
            MotuCrashReporter.getInstance().asyncTaskThread.start(this.mANRCatcher);
            LogUtil.m1939d("CrashSDK ANRCatcher initialize complete elapsed time:" + (System.currentTimeMillis() - jCurrentTimeMillis3) + "ms.");
        }
        if (configuration.getBoolean("Configuration.enableMainLoopBlockCatch", true)) {
            LogUtil.m1939d("CrashSDK MainLoopCatcher initialize failure，please use MotuWatch SDK ");
        }
    }

    public void enable() {
        UncaughtExceptionCatcher uncaughtExceptionCatcher = this.mUncaughtExceptionCatcher;
        if (uncaughtExceptionCatcher != null) {
            uncaughtExceptionCatcher.enable(this.mContext);
        }
        UCNativeExceptionCatcher uCNativeExceptionCatcher = this.mUCNativeExceptionCatcher;
        if (uCNativeExceptionCatcher != null) {
            uCNativeExceptionCatcher.enable();
        }
    }

    public void addUncaughtExceptionIgnore(UncaughtExceptionIgnore uncaughtExceptionIgnore) {
        UncaughtExceptionCatcher uncaughtExceptionCatcher = this.mUncaughtExceptionCatcher;
        if (uncaughtExceptionCatcher != null) {
            uncaughtExceptionCatcher.addIgnore(uncaughtExceptionIgnore);
        }
    }

    public void addUncaughtExceptionLinster(UncaughtExceptionLinster uncaughtExceptionLinster) {
        UncaughtExceptionCatcher uncaughtExceptionCatcher = this.mUncaughtExceptionCatcher;
        if (uncaughtExceptionCatcher != null) {
            uncaughtExceptionCatcher.addLinster(uncaughtExceptionLinster);
        }
    }

    public List<UncaughtExceptionLinster> getAllUncaughtExceptionLinster() {
        UncaughtExceptionCatcher uncaughtExceptionCatcher = this.mUncaughtExceptionCatcher;
        if (uncaughtExceptionCatcher != null) {
            return uncaughtExceptionCatcher.getAllLinster();
        }
        return null;
    }

    public void doScan() {
        this.mUCNativeExceptionCatcher.doScan();
        this.mANRCatcher.doScan();
    }

    public void refreshNativeInfo() {
        this.mUCNativeExceptionCatcher.refreshNativeInfo();
    }

    public void addNativeHeaderInfo(String str, String str2) {
        this.mUCNativeExceptionCatcher.addNativeHeaderInfo(str, str2);
    }

    public void closeNativeSignalTerm() {
        this.mUCNativeExceptionCatcher.closeNativeSignalTerm();
    }

    @TargetApi(14)
    public void registerLifeCallbacks(Context context) {
        Application application;
        if ((this.mConfiguration.getBoolean("Configuration.enableUncaughtExceptionCatch", true) || this.mConfiguration.getBoolean("Configuration.enableNativeExceptionCatch", true)) && context != null) {
            if (context instanceof Application) {
                application = (Application) context;
            } else {
                application = (Application) context.getApplicationContext();
            }
            if (application != null) {
                LogUtil.m1939d("register lifecycle callbacks");
                application.registerActivityLifecycleCallbacks(this.mLifecycleCallbacks);
            }
        }
    }

    /* JADX INFO: renamed from: com.alibaba.motu.crashreporter.CatcherManager$1 */
    public class C34111 implements Application.ActivityLifecycleCallbacks {
        public int mStartCount;
        public AtomicInteger index = new AtomicInteger(0);
        public int count = 0;
        public Date date = new Date();
        public SimpleDateFormat dateFormat = new SimpleDateFormat("hh:mm:ss");

        public C34111() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            CatcherManager.this.mCurrentViewName = activity.getClass().getName();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            LogUtil.m1939d("onActivityStarted：" + activity.getClass().getName());
            this.mStartCount = this.mStartCount + 1;
            Intent intent = activity.getIntent();
            String dataString = intent != null ? intent.getDataString() : null;
            if (dataString == null) {
                dataString = "null";
            }
            CatcherManager catcherManager = CatcherManager.this;
            if (!catcherManager.mIsForeground) {
                catcherManager.mIsForeground = true;
                catcherManager.mCrashApi.setForeground(true);
                LogUtil.m1939d("nativeSetForeground foreground");
                appendActivityInfo(activity, "onForeground", dataString);
            } else {
                appendActivityInfo(activity, "onStart", dataString);
            }
            CatcherManager.this.mCurrentViewName = activity.getClass().getName();
            CatcherManager.this.addNativeHeaderInfo("_controller", CatcherManager.this.mCurrentViewName + "_" + this.count);
            CatcherManager catcherManager2 = CatcherManager.this;
            catcherManager2.addNativeHeaderInfo("_foreground", String.valueOf(catcherManager2.mIsForeground));
            CatcherManager.this.lastUrl = dataString;
            CatcherManager.this.mCrashApi.addHeaderInfo("last_page_url", dataString);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            LogUtil.m1939d("onActivityResumed：" + activity.getClass().getName());
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            LogUtil.m1939d("onActivityPaused：" + activity.getClass().getName());
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            LogUtil.m1939d("onActivityStopped：" + activity.getClass().getName());
            this.mStartCount = this.mStartCount + (-1);
            Intent intent = activity.getIntent();
            String dataString = intent != null ? intent.getDataString() : null;
            if (dataString == null) {
                dataString = "null";
            }
            if (this.mStartCount <= 0) {
                CatcherManager catcherManager = CatcherManager.this;
                if (catcherManager.mIsForeground) {
                    this.mStartCount = 0;
                    catcherManager.mIsForeground = false;
                    catcherManager.mCurrentViewName = AtomString.ATOM_EXT_background;
                    catcherManager.mCrashApi.setForeground(false);
                    LogUtil.m1939d("nativeSetForeground background");
                    CatcherManager catcherManager2 = CatcherManager.this;
                    catcherManager2.addNativeHeaderInfo("_foreground", String.valueOf(catcherManager2.mIsForeground));
                    appendActivityInfo(activity, "onBackground", dataString);
                    return;
                }
            }
            appendActivityInfo(activity, MessageID.onStop, dataString);
        }

        @TargetApi(14)
        public final void appendActivityInfo(final Activity activity, final String str, final String str2) {
            final int i = this.count;
            this.count = i + 1;
            final String simpleName = activity.getClass().getSimpleName();
            AsyncThreadPool.threadPoolExecutor.submit(new Runnable() { // from class: com.alibaba.motu.crashreporter.CatcherManager.1.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        C34111.this.date.setTime(System.currentTimeMillis());
                        StringBuilder sb = new StringBuilder();
                        sb.append(simpleName);
                        sb.append("_");
                        sb.append(str);
                        sb.append(" ,data:");
                        sb.append(str2);
                        sb.append(" ,");
                        C34111 c34111 = C34111.this;
                        sb.append(c34111.dateFormat.format(c34111.date));
                        Debug.MemoryInfo realTimeStatus = MemoryTracker.getRealTimeStatus(activity);
                        if (realTimeStatus != null) {
                            sb.append(" ,totalPss:");
                            sb.append(realTimeStatus.getTotalPss() >> 10);
                            sb.append(" ,dalvikPss:");
                            sb.append(realTimeStatus.dalvikPss >> 10);
                            sb.append(" ,nativePss:");
                            sb.append(realTimeStatus.nativePss >> 10);
                            try {
                                int iIntValue = Integer.valueOf(realTimeStatus.getMemoryStat("summary.graphics")).intValue() >> 10;
                                sb.append(" ,graphics:");
                                sb.append(iIntValue);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                        sb.append(MemReader.readMemContent());
                        String string = sb.toString();
                        int andIncrement = C34111.this.index.getAndIncrement() % 100;
                        CatcherManager.this.activityInfoList[andIncrement] = "track_" + andIncrement + ResponseProtocolType.COMMENT + i + SymbolExpUtil.SYMBOL_COLON + string;
                        CrashApi crashApi = CatcherManager.this.mCrashApi;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("track_");
                        sb2.append(andIncrement);
                        crashApi.addHeaderInfo(sb2.toString(), i + SymbolExpUtil.SYMBOL_COLON + string);
                    } catch (Throwable unused) {
                    }
                }
            });
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            LogUtil.m1939d("onActivitySaveInstanceState：" + activity.getClass().getName());
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            LogUtil.m1939d("onActivityDestroyed：" + activity.getClass().getName());
        }
    }

    public class UncaughtExceptionLinsterAdapterCopyOnWriteArrayList extends CopyOnWriteArrayList<UncaughtExceptionLinster> {
        private static final long serialVersionUID = 4393313111950638180L;

        public UncaughtExceptionLinsterAdapterCopyOnWriteArrayList() {
        }

        @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
        public boolean remove(Object obj) {
            Iterator it = iterator();
            while (it.hasNext()) {
                UncaughtExceptionLinster uncaughtExceptionLinster = (UncaughtExceptionLinster) it.next();
                if (uncaughtExceptionLinster.originalEquals(obj)) {
                    return super.remove(uncaughtExceptionLinster);
                }
            }
            return false;
        }
    }

    public class UncaughtExceptionCatcher implements Thread.UncaughtExceptionHandler {
        public Context context;
        public volatile boolean enable;
        public Thread.UncaughtExceptionHandler mDefaultUncaughtExceptionHandler;
        public UncaughtExceptionLinsterAdapterCopyOnWriteArrayList mLinsterList;
        public CopyOnWriteArrayList<UncaughtExceptionIgnore> mIgnoreList = new CopyOnWriteArrayList<>();
        public AtomicInteger count = new AtomicInteger(0);

        public UncaughtExceptionCatcher() {
            this.mLinsterList = CatcherManager.this.new UncaughtExceptionLinsterAdapterCopyOnWriteArrayList();
        }

        public void enable(Context context) {
            if (context != null) {
                this.context = context;
            }
            if (this.enable) {
                return;
            }
            Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            this.mDefaultUncaughtExceptionHandler = defaultUncaughtExceptionHandler;
            "com.android.internal.osRuntimeInit$UncaughtHandler".equals(defaultUncaughtExceptionHandler.getClass().getName());
            Thread.setDefaultUncaughtExceptionHandler(this);
            this.enable = true;
        }

        public boolean addIgnore(UncaughtExceptionIgnore uncaughtExceptionIgnore) {
            if (uncaughtExceptionIgnore == null || !StringUtils.isNotBlank(uncaughtExceptionIgnore.getName())) {
                return false;
            }
            return this.mIgnoreList.add(uncaughtExceptionIgnore);
        }

        public boolean addLinster(UncaughtExceptionLinster uncaughtExceptionLinster) {
            if (uncaughtExceptionLinster != null) {
                return this.mLinsterList.add(uncaughtExceptionLinster);
            }
            return false;
        }

        public List<UncaughtExceptionLinster> getAllLinster() {
            return this.mLinsterList;
        }

        public final void onUncaughtException(Thread thread, Throwable th, boolean z) {
            HashMap map = new HashMap();
            if (z) {
                map.put("REPORT_IGNORE", "true");
            }
            try {
                map.put("aliab", SendService.getInstance().aliab != null ? SendService.getInstance().aliab : "null");
                map.put("aliabTest", SendService.getInstance().aliabTest != null ? SendService.getInstance().aliabTest : "null");
            } catch (Throwable unused) {
            }
            try {
                if (CatcherManager.this.mConfiguration.getBoolean("Configuration.enableExternalLinster", true)) {
                    Iterator<UncaughtExceptionLinster> it = this.mLinsterList.iterator();
                    while (it.hasNext()) {
                        try {
                            Map<String, Object> mapOnUncaughtException = it.next().onUncaughtException(thread, th);
                            if (mapOnUncaughtException != null) {
                                map.putAll(mapOnUncaughtException);
                            }
                        } catch (Throwable th2) {
                            LogUtil.m1943w("call linster onUncaughtException", th2);
                        }
                    }
                }
                try {
                    Throwable causedThrowable = getCausedThrowable(th);
                    try {
                        if (causedThrowable instanceof OutOfMemoryError) {
                            map.put("threads list", ThreadHelper.getThreads2String());
                        }
                    } catch (Throwable unused2) {
                    }
                    if (causedThrowable instanceof AndroidRuntimeException) {
                        if ("can't deliver broadcast".equals(causedThrowable.getMessage())) {
                            map.put("receivers&services", getLoadedApkInfo());
                        }
                    }
                } catch (Throwable unused3) {
                }
                try {
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < CatcherManager.this.activityInfoList.length && i < 100; i++) {
                        String str = CatcherManager.this.activityInfoList[i];
                        if (TextUtils.isEmpty(str)) {
                            break;
                        }
                        sb.append(str);
                        sb.append("\n");
                    }
                    map.put("last_page_url", CatcherManager.this.lastUrl);
                    map.put("track list:", sb.toString());
                } catch (Throwable unused4) {
                }
                Long contextFirstInstallTime = Utils.getContextFirstInstallTime(this.context);
                if (contextFirstInstallTime != null) {
                    map.put("FIRST_INSTALL_TIME", contextFirstInstallTime);
                }
                Long contextLastUpdateTime = Utils.getContextLastUpdateTime(this.context);
                if (contextLastUpdateTime != null) {
                    map.put("LAST_UPDATE_TIME", contextLastUpdateTime);
                }
                if (TextUtils.isEmpty(CatcherManager.this.mCurrentViewName)) {
                    if (CatcherManager.this.mIsForeground) {
                        map.put("_controller", "noActivity:foreground");
                    } else {
                        map.put("_controller", "noActivity:background");
                    }
                } else {
                    map.put("_controller", CatcherManager.this.mCurrentViewName);
                }
                map.put("_foreground", Boolean.valueOf(CatcherManager.this.mIsForeground));
            } catch (Throwable th3) {
                LogUtil.m1941e("externalData", th3);
            }
            CatcherManager.this.mSendManager.sendReport(CatcherManager.this.mReportBuilder.buildUncaughtExceptionReport(th, thread, map));
        }

        @TargetApi(26)
        public final String getLoadedApkInfo() {
            ArrayMap arrayMap;
            ArrayMap arrayMap2;
            StringBuilder sb = new StringBuilder();
            Context context = CatcherManager.this.mContext;
            ObjectInvoker objectInvoker = ObjectInvoker.wrap(context instanceof Application ? (Application) context : (Application) context.getApplicationContext()).get("mLoadedApk");
            ArrayMap arrayMap3 = (ArrayMap) objectInvoker.get("mReceivers").toObject();
            ArrayMap arrayMap4 = new ArrayMap();
            synchronized (arrayMap3) {
                arrayMap4.putAll(arrayMap3);
            }
            HashMap map = new HashMap();
            for (int i = 0; i < arrayMap4.size(); i++) {
                synchronized (arrayMap3) {
                    arrayMap2 = new ArrayMap((ArrayMap) arrayMap4.valueAt(i));
                }
                for (int i2 = 0; i2 < arrayMap2.size(); i2++) {
                    String name = ((BroadcastReceiver) arrayMap2.keyAt(i2)).getClass().getName();
                    Integer num = (Integer) map.get(name);
                    if (num != null) {
                        map.put(name, Integer.valueOf(num.intValue() + 1));
                    } else {
                        map.put(name, 1);
                    }
                }
            }
            sb.append("receivers:");
            sb.append(map.toString());
            sb.append("\n");
            ArrayMap arrayMap5 = (ArrayMap) objectInvoker.get("mServices").toObject();
            ArrayMap arrayMap6 = new ArrayMap();
            synchronized (arrayMap5) {
                arrayMap6.putAll(arrayMap5);
            }
            HashMap map2 = new HashMap();
            for (int i3 = 0; i3 < arrayMap6.size(); i3++) {
                synchronized (arrayMap5) {
                    arrayMap = new ArrayMap((ArrayMap) arrayMap6.valueAt(i3));
                }
                for (int i4 = 0; i4 < arrayMap.size(); i4++) {
                    String name2 = ((ServiceConnection) arrayMap.keyAt(i4)).getClass().getName();
                    Integer num2 = (Integer) map2.get(name2);
                    if (num2 != null) {
                        map2.put(name2, Integer.valueOf(num2.intValue() + 1));
                    } else {
                        map2.put(name2, 1);
                    }
                }
            }
            sb.append("services:");
            sb.append(map2.toString());
            sb.append("\n");
            return sb.toString();
        }

        public final Throwable getCausedThrowable(Throwable th) {
            Throwable th2;
            Throwable cause = th.getCause();
            while (true) {
                Throwable th3 = cause;
                th2 = th;
                th = th3;
                if (th == null || th2 == th) {
                    break;
                }
                cause = th.getCause();
            }
            return th2;
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                StringBuilder sb = new StringBuilder();
                for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                    sb.append("\tat " + stackTraceElement);
                }
                TLogAdapter.log("CatcherManager", thread.getName(), sb.toString());
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            try {
                try {
                    LogUtil.m1939d(String.format("catch uncaught exception:%s on thread:%s.", thread.getName(), th.toString()));
                    boolean zBooleanValue = Utils.isMainThread(thread).booleanValue();
                    if (CatcherManager.this.mConfiguration.getBoolean("Configuration.enableUncaughtExceptionIgnore", true) && !zBooleanValue) {
                        Iterator<UncaughtExceptionIgnore> it = this.mIgnoreList.iterator();
                        while (it.hasNext()) {
                            if (it.next().uncaughtExceptionIgnore(thread, th)) {
                                onUncaughtException(thread, th, true);
                                return;
                            }
                        }
                    }
                } catch (Exception e) {
                    LogUtil.m1941e("ignore uncaught exception.", e);
                }
                if (1 == this.count.addAndGet(1)) {
                    onUncaughtException(thread, th, false);
                } else {
                    LogUtil.m1942i("uncaught exception count: " + this.count.get());
                }
            } catch (Throwable th3) {
                LogUtil.m1941e("uncaught exception.", th3);
            }
            LogUtil.m1939d("catch uncaught exception complete elapsed time:" + (System.currentTimeMillis() - jCurrentTimeMillis) + ".ms");
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.mDefaultUncaughtExceptionHandler;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            }
        }
    }

    public class UCNativeExceptionCatcher {
        public Context mContext;
        public File mUCCrashsdkBackupDir;
        public String mUCCrashsdkBackupDirPath;
        public File mUCCrashsdkLogsDir;
        public String mUCCrashsdkLogsDirPath;
        public File mUCCrashsdkTagsDir;
        public String mUCCrashsdkTagsDirPath;
        public File mUCCrashsdkTombstonesDir;
        public String mUCCrashsdkTombstonesDirPath;
        public volatile boolean initCrashsdkSuccess = false;
        public volatile boolean enable = false;

        public void closeNativeSignalTerm() {
        }

        public UCNativeExceptionCatcher(Context context) {
            this.mContext = context;
            StringBuilder sb = new StringBuilder();
            sb.append(CatcherManager.this.mStorageManager.mProcessTombstoneDirPath);
            String str = File.separator;
            sb.append(str);
            sb.append("crashsdk");
            this.mUCCrashsdkTombstonesDirPath = sb.toString();
            this.mUCCrashsdkTagsDirPath = this.mUCCrashsdkTombstonesDirPath + str + C5735bn.f21301l;
            this.mUCCrashsdkLogsDirPath = this.mUCCrashsdkTombstonesDirPath + str + "logs";
            this.mUCCrashsdkBackupDirPath = this.mUCCrashsdkTombstonesDirPath + str + LiveConfigKey.BACKUP;
            this.mUCCrashsdkTombstonesDir = new File(this.mUCCrashsdkTombstonesDirPath);
            this.mUCCrashsdkTagsDir = new File(this.mUCCrashsdkTagsDirPath);
            this.mUCCrashsdkLogsDir = new File(this.mUCCrashsdkLogsDirPath);
            this.mUCCrashsdkBackupDir = new File(this.mUCCrashsdkBackupDirPath);
            if (!this.mUCCrashsdkTombstonesDir.exists()) {
                this.mUCCrashsdkTombstonesDir.mkdirs();
            }
            if (!this.mUCCrashsdkTagsDir.exists()) {
                this.mUCCrashsdkTagsDir.mkdirs();
            }
            if (!this.mUCCrashsdkLogsDir.exists()) {
                this.mUCCrashsdkLogsDir.mkdirs();
            }
            if (!this.mUCCrashsdkBackupDir.exists()) {
                this.mUCCrashsdkBackupDir.mkdirs();
            }
            Bundle bundle = new Bundle();
            String name = CatcherManager.this.mStorageManager.mTombstoneDir.getName();
            bundle.putBoolean("mBackupLogs", false);
            bundle.putString("mLogsBackupPathName", this.mUCCrashsdkBackupDirPath);
            bundle.putString("mTagFilesFolderName", name + "/" + CatcherManager.this.mStorageManager.mProcessName + "/crashsdk/tags");
            bundle.putString("mCrashLogsFolderName", name + "/" + CatcherManager.this.mStorageManager.mProcessName + "/crashsdk/logs");
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
            if ("true".equals(defaultSharedPreferences.getString("useNewAnr", "true"))) {
                bundle.putInt("mAnrTraceStrategy", 2);
                bundle.putInt("mMaxAnrLogcatLineCount", 0);
            } else {
                bundle.putInt("mAnrTraceStrategy", 1);
                bundle.putInt("mMaxAnrLogcatLineCount", 0);
            }
            bundle.putBoolean("mEncryptLog", false);
            bundle.putString("mJavaCrashLogFileName", "java_" + System.currentTimeMillis() + "_java.log");
            bundle.putString("mNativeCrashLogFileName", "native_" + System.currentTimeMillis() + "_jni.log");
            bundle.putBoolean("enableJavaLog", false);
            bundle.putBoolean("enableUnexpLog", true);
            bundle.putBoolean("mCallJavaDefaultHandler", false);
            bundle.putBoolean("mCallNativeDefaultHandler", true);
            bundle.putBoolean("mZipLog", false);
            bundle.putBoolean("mEnableStatReport", false);
            bundle.putBoolean("useApplicationContext", false);
            bundle.putBoolean("mSyncUploadSetupCrashLogs", false);
            bundle.putBoolean("mSyncUploadLogs", false);
            bundle.putLong("mDisableSignals", 16386L);
            bundle.putLong("mDisableBackgroundSignals", 16384L);
            bundle.putInt("uploadLogDelaySeconds", -1);
            bundle.putString("mBuildId", CatcherManager.this.mAppVersion);
            CrashApi crashApiCreateInstanceEx = CrashApi.createInstanceEx(context, "native", false, bundle);
            CatcherManager.this.mCrashApi = crashApiCreateInstanceEx;
            crashApiCreateInstanceEx.registerCallback(1, new ValueCallback<Bundle>() { // from class: com.alibaba.motu.crashreporter.CatcherManager.UCNativeExceptionCatcher.1
                @Override // android.webkit.ValueCallback
                public void onReceiveValue(Bundle bundle2) {
                    try {
                        if (LogType.ANR_TYPE.equals(bundle2.getString("logType"))) {
                            String string = bundle2.getString("filePathName");
                            if (new File(string).exists()) {
                                CatcherManager.this.new ANRCatcher(string, true).doScan();
                            }
                        } else {
                            TLogAdapter.log("CatcherManager", "native", "crash happened");
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            });
            CatcherManager.this.mCrashApi.registerInfoCallback("CatcherManager", 1, new Callable<String>() { // from class: com.alibaba.motu.crashreporter.CatcherManager.UCNativeExceptionCatcher.2
                @Override // java.util.concurrent.Callable
                public String call() throws Exception {
                    try {
                        return "aliab=" + SendService.getInstance().aliab + ";aliabTest=" + SendService.getInstance().aliabTest;
                    } catch (Throwable unused) {
                        return "";
                    }
                }
            });
            CatcherManager.this.mCrashApi.registerCallback(4, new ValueCallback<Bundle>() { // from class: com.alibaba.motu.crashreporter.CatcherManager.UCNativeExceptionCatcher.3
                @Override // android.webkit.ValueCallback
                public void onReceiveValue(Bundle bundle2) {
                    String string = bundle2.getString("filePathName");
                    String string2 = bundle2.getString(Constants.PARAM_PROCESS_NAME);
                    if (TextUtils.isEmpty(string)) {
                        return;
                    }
                    File file = new File(string);
                    if (file.exists()) {
                        HashMap map = new HashMap();
                        map.put(Constants.PARAM_PROCESS_NAME, string2);
                        if (LogType.ANR_TYPE.equals(bundle2.getString("logType"))) {
                            try {
                                String str2 = SendService.getInstance().aliab;
                                String str3 = SendService.getInstance().aliabTest;
                            } catch (Throwable unused) {
                            }
                            CatcherManager.this.new ANRCatcher(string, true).doScan();
                        } else {
                            CatcherManager.this.mSendManager.sendReport(CatcherManager.this.mReportBuilder.buildNativeExceptionReport(file, map));
                        }
                    }
                }
            });
            initCrashsdkSo(null);
            LogUtil.m1939d("nativeSetForeground set background after startup");
            defaultSharedPreferences.getString("needMessageHistories", "true");
            Looper.getMainLooper().setMessageLogging(new Printer() { // from class: com.alibaba.motu.crashreporter.CatcherManager.UCNativeExceptionCatcher.4
                public int index = 0;

                @Override // android.util.Printer
                public void println(String str2) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("anr_");
                    int i = this.index;
                    this.index = i + 1;
                    sb2.append(i % 50);
                    String string = sb2.toString();
                    UCNativeExceptionCatcher.this.addNativeHeaderInfo(string, System.currentTimeMillis() + SymbolExpUtil.SYMBOL_COLON + str2);
                }
            });
        }

        public void initCrashsdkSo(String str) {
            try {
                File file = new File(str, "libcrashsdk.so");
                if (file.exists()) {
                    System.load(file.getPath());
                } else {
                    System.loadLibrary("crashsdk");
                }
                CatcherManager.this.mCrashApi.crashSoLoaded();
                CatcherManager.this.mCrashApi.setForeground(true);
                VersionInfo versionInfo = new VersionInfo();
                CatcherManager catcherManager = CatcherManager.this;
                String str2 = catcherManager.mAppVersion;
                versionInfo.mVersion = str2;
                versionInfo.mBuildId = str2;
                catcherManager.mCrashApi.updateVersionInfo(versionInfo);
                this.initCrashsdkSuccess = true;
            } catch (Throwable th) {
                LogUtil.m1941e("init uc crashsdk", th);
            }
        }

        public void refreshNativeInfo() {
            if (this.initCrashsdkSuccess) {
                try {
                    VersionInfo versionInfo = new VersionInfo();
                    CatcherManager catcherManager = CatcherManager.this;
                    String str = catcherManager.mAppVersion;
                    versionInfo.mBuildId = str;
                    versionInfo.mVersion = str;
                    catcherManager.mCrashApi.updateVersionInfo(versionInfo);
                } catch (Throwable th) {
                    LogUtil.m1941e("refresh native version info", th);
                }
            }
        }

        public void addNativeHeaderInfo(String str, String str2) {
            if (this.initCrashsdkSuccess) {
                try {
                    CatcherManager.this.mCrashApi.addHeaderInfo(str, str2);
                } catch (Exception e) {
                    LogUtil.m1941e("refresh native header info", e);
                } catch (UnsatisfiedLinkError unused) {
                    LogUtil.m1942i("not impl this method  nativeAddHeaderInfo");
                }
            }
        }

        public void enable() {
            if (!this.initCrashsdkSuccess || this.enable) {
                return;
            }
            this.enable = true;
        }

        public final void doScan() {
            File[] fileArrListFiles;
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                File file = this.mUCCrashsdkLogsDir;
                if (file != null && file.exists() && (fileArrListFiles = this.mUCCrashsdkLogsDir.listFiles(new FileFilter() { // from class: com.alibaba.motu.crashreporter.CatcherManager.UCNativeExceptionCatcher.5
                    @Override // java.io.FileFilter
                    public boolean accept(File file2) {
                        if (file2.getName().endsWith("jni.log") && file2.canRead()) {
                            return true;
                        }
                        file2.delete();
                        return false;
                    }
                })) != null && fileArrListFiles.length > 0) {
                    for (File file2 : fileArrListFiles) {
                        CatcherManager.this.mSendManager.sendReport(CatcherManager.this.mReportBuilder.buildNativeExceptionReport(file2, new HashMap()));
                    }
                }
            } catch (Exception e) {
                LogUtil.m1941e("find uc native log.", e);
            }
            LogUtil.m1939d("find uc native log complete elapsed time:" + (System.currentTimeMillis() - jCurrentTimeMillis) + ".ms");
        }
    }

    public class ANRCatcher implements Runnable {
        public volatile boolean canScan;
        public volatile boolean enable;
        public final boolean isSigQuitAnr;
        public File mProcessANRFlagFile;
        public File mSystemTraceFile;
        public String mSystemTraceFilePath;
        public AtomicBoolean scaning;

        public ANRCatcher() {
            this.enable = false;
            this.canScan = false;
            this.scaning = new AtomicBoolean(false);
            this.mSystemTraceFilePath = "/data/anr/traces.txt";
            this.isSigQuitAnr = false;
        }

        public ANRCatcher(String str, boolean z) {
            this.enable = false;
            this.canScan = false;
            this.scaning = new AtomicBoolean(false);
            this.mSystemTraceFilePath = str;
            this.isSigQuitAnr = z;
            run();
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.mSystemTraceFile = new File(this.mSystemTraceFilePath);
                Log.e("CatcherManager", this.mSystemTraceFilePath);
                if (!this.mSystemTraceFile.exists()) {
                    String str = Utils.SystemPropertiesUtils.get("dalvik.vm.stack-trace-file");
                    if (!this.mSystemTraceFile.equals(str)) {
                        try {
                            this.mSystemTraceFile = new File(str);
                            this.mSystemTraceFilePath = str;
                        } catch (Exception e) {
                            LogUtil.m1941e("system traces file error", e);
                        }
                    }
                }
                if (this.mSystemTraceFile != null) {
                    File processTombstoneFile = CatcherManager.this.mStorageManager.getProcessTombstoneFile("ANR_MONITOR");
                    this.mProcessANRFlagFile = processTombstoneFile;
                    if (processTombstoneFile.exists() || AppUtils.writeFile(this.mProcessANRFlagFile, new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(System.currentTimeMillis())))) {
                        this.canScan = true;
                    }
                }
            } catch (Exception e2) {
                LogUtil.m1941e("anr catcher error ", e2);
            }
        }

        public class TracesFinder {
            public File mSystemTraceFile;
            public String strStartFlag = "";
            public String strEndFlag = "";
            public String strPid = "";
            public String strTriggerTime = "";
            public String strProcessName = "";
            public boolean found = false;

            public TracesFinder(File file) {
                this.mSystemTraceFile = file;
            }

            /* JADX WARN: Removed duplicated region for block: B:69:0x0104 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x00e3 -> B:75:0x0101). Please report as a decompilation issue!!! */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void find() throws Throwable {
                BufferedReader bufferedReader;
                Throwable th;
                IOException e;
                File file;
                String line;
                try {
                    try {
                        file = this.mSystemTraceFile;
                    } catch (IOException e2) {
                        LogUtil.m1941e("close traces file", e2);
                    }
                } catch (IOException e3) {
                    bufferedReader = null;
                    e = e3;
                } catch (Throwable th2) {
                    bufferedReader = null;
                    th = th2;
                    if (bufferedReader != null) {
                    }
                    throw th;
                }
                if (file != null && file.exists()) {
                    bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(this.mSystemTraceFile)));
                    do {
                        try {
                            try {
                                line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                            } catch (IOException e4) {
                                e = e4;
                                LogUtil.m1941e("do scan traces file", e);
                                if (bufferedReader == null) {
                                    return;
                                } else {
                                    bufferedReader.close();
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e5) {
                                    LogUtil.m1941e("close traces file", e5);
                                }
                            }
                            throw th;
                        }
                    } while (!StringUtils.isNotBlank(line));
                    if (line == null) {
                        try {
                            bufferedReader.close();
                            return;
                        } catch (IOException e6) {
                            LogUtil.m1941e("close traces file", e6);
                            return;
                        }
                    }
                    String line2 = bufferedReader.readLine();
                    if (line2 == null) {
                        try {
                            bufferedReader.close();
                            return;
                        } catch (IOException e7) {
                            LogUtil.m1941e("close traces file", e7);
                            return;
                        }
                    }
                    Matcher matcher = Pattern.compile("-----\\spid\\s(\\d+?)\\sat\\s(.+?)\\s-----").matcher(line);
                    if (matcher.find()) {
                        this.strPid = matcher.group(1);
                        this.strTriggerTime = matcher.group(2);
                        Matcher matcher2 = Pattern.compile("Cmd\\sline:\\s(.+)").matcher(line2);
                        if (matcher2.find()) {
                            String strGroup = matcher2.group(1);
                            this.strProcessName = strGroup;
                            if (strGroup.equals(CatcherManager.this.mProcessName)) {
                                String line3 = AppUtils.readLine(ANRCatcher.this.mProcessANRFlagFile);
                                if (StringUtils.isNotBlank(line3)) {
                                    try {
                                        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                                        if (simpleDateFormat.parse(this.strTriggerTime).getTime() > simpleDateFormat.parse(line3).getTime() && AppUtils.writeFile(ANRCatcher.this.mProcessANRFlagFile, this.strTriggerTime)) {
                                            this.strStartFlag = line;
                                            this.strEndFlag = String.format("----- end %s -----", this.strPid);
                                            this.found = true;
                                        }
                                    } catch (Exception e8) {
                                        LogUtil.m1941e("compare triggerTime", e8);
                                    }
                                }
                            }
                        }
                    }
                    bufferedReader.close();
                    return;
                }
                LogUtil.m1940e("try to find system trace file, but file not exist. ");
            }
        }

        public void doScan() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (this.canScan && this.scaning.compareAndSet(false, true)) {
                try {
                    MotuCrashReporter.getInstance().asyncTaskThread.start(new Runnable() { // from class: com.alibaba.motu.crashreporter.CatcherManager.ANRCatcher.1
                        @Override // java.lang.Runnable
                        public void run() throws Throwable {
                            boolean zContains;
                            CrashReport crashReportBuildANRReport;
                            try {
                                long jUptimeMillis = SystemClock.uptimeMillis();
                                ANRCatcher aNRCatcher = ANRCatcher.this;
                                TracesFinder tracesFinder = aNRCatcher.new TracesFinder(aNRCatcher.mSystemTraceFile);
                                tracesFinder.find();
                                LogUtil.m1939d("CatcherManager scan anr time:" + (SystemClock.uptimeMillis() - jUptimeMillis));
                                try {
                                    zContains = ANRCatcher.this.mSystemTraceFilePath.contains("anr.log");
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    zContains = false;
                                }
                                if (tracesFinder.found || zContains) {
                                    HashMap map = new HashMap();
                                    ANRCatcher aNRCatcher2 = ANRCatcher.this;
                                    if (aNRCatcher2.isSigQuitAnr) {
                                        crashReportBuildANRReport = CatcherManager.this.mReportBuilder.buildSigQuitANRReport(tracesFinder);
                                    } else {
                                        crashReportBuildANRReport = CatcherManager.this.mReportBuilder.buildANRReport(tracesFinder, map);
                                    }
                                    CatcherManager.this.mSendManager.sendReport(crashReportBuildANRReport);
                                    Log.e("CatcherManager", ANRCatcher.this.mSystemTraceFilePath);
                                    TLogAdapter.log("CatcherManager", ANRCatcher.this.mSystemTraceFilePath);
                                }
                            } catch (Exception e2) {
                                LogUtil.m1941e("send anr report", e2);
                            }
                        }
                    });
                } catch (Exception e) {
                    LogUtil.m1941e("do scan traces file", e);
                }
            }
            LogUtil.m1939d("scaning anr complete elapsed time:" + (System.currentTimeMillis() - jCurrentTimeMillis) + ".ms");
        }
    }
}
