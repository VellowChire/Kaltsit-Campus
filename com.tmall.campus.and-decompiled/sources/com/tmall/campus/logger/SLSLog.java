package com.tmall.campus.logger;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Process;
import android.util.Log;
import com.ali.user.mobile.ability.excutor.BaseExecutor;
import com.ali.user.mobile.app.constant.UTConstant;
import com.ali.user.mobile.rpc.ApiConstants;
import com.aliyun.sls.android.producer.LogProducerCallback;
import com.aliyun.sls.android.producer.LogProducerClient;
import com.aliyun.sls.android.producer.LogProducerConfig;
import com.aliyun.sls.android.producer.LogProducerException;
import com.aliyun.sls.android.producer.LogProducerResult;
import com.nirvana.tools.logger.cache.p1216db.DBHelpTool;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.taobao.android.weex_framework.common.MUSConstants;
import com.taobao.android.weex_framework.module.builtin.WXStorageModule;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.AppLifecycle;
import com.tmall.campus.utils.NetworkReceiver;
import com.tmall.campus.utils.SourceTTID;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: SLSLog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b*\u0010\u0013JC\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\t\"\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJC\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\t\"\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\rJC\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\t\"\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\rJC\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\t\"\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\rJC\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\t\"\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\rJ\u000f\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0013JO\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00022\u0016\u0010\n\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00020\t\"\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\u0018JI\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00022\u0010\u0010\n\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00020\tH\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006+"}, m86443d2 = {"Lcom/tmall/campus/logger/SLSLog;", "Lcom/tmall/campus/logger/ILog;", "", "module", "point", "", "eventId", "", "isSuccess", "", "args", "", "debug", "(Ljava/lang/String;Ljava/lang/String;IZ[Ljava/lang/String;)V", "error", "warn", "verbose", ApiConstants.ApiField.INFO, "ensureEnvPrepared", "()V", "createLogClient", "success", DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL, "addLog", "(Ljava/lang/String;Ljava/lang/String;IZLjava/lang/String;[Ljava/lang/String;)V", "upload", "", "timestamp", "formatTime", "(J)Ljava/lang/String;", "Lcom/aliyun/sls/android/producer/LogProducerClient;", "logClient", "Lcom/aliyun/sls/android/producer/LogProducerClient;", "Ljava/text/SimpleDateFormat;", "formatter", "Ljava/text/SimpleDateFormat;", "Ljava/util/concurrent/Executor;", BaseExecutor.EXECUTOR_SUFFIX, "Ljava/util/concurrent/Executor;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isPrepared", "Ljava/util/concurrent/atomic/AtomicBoolean;", "<init>", "campus_logger_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSLSLog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SLSLog.kt\ncom/tmall/campus/logger/SLSLog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,221:1\n1#2:222\n*E\n"})
public final class SLSLog implements ILog {

    @NotNull
    public static final Executor executor;

    @NotNull
    public static final AtomicBoolean isPrepared;
    public static LogProducerClient logClient;

    @NotNull
    public static final SLSLog INSTANCE = new SLSLog();

    @NotNull
    public static final SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.CHINA);

    static {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        executor = executorServiceNewSingleThreadExecutor;
        isPrepared = new AtomicBoolean(false);
    }

    @Override // com.tmall.campus.logger.ILog
    public void debug(@NotNull String module, @NotNull String point, int eventId, boolean isSuccess, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(point, "point");
        Intrinsics.checkNotNullParameter(args, "args");
        addLog(module, point, eventId, isSuccess, "debug", (String[]) Arrays.copyOf(args, args.length));
    }

    @Override // com.tmall.campus.logger.ILog
    public void error(@NotNull String module, @NotNull String point, int eventId, boolean isSuccess, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(point, "point");
        Intrinsics.checkNotNullParameter(args, "args");
        addLog(module, point, eventId, isSuccess, "error", (String[]) Arrays.copyOf(args, args.length));
    }

    @Override // com.tmall.campus.logger.ILog
    public void warn(@NotNull String module, @NotNull String point, int eventId, boolean isSuccess, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(point, "point");
        Intrinsics.checkNotNullParameter(args, "args");
        addLog(module, point, eventId, isSuccess, "warn", (String[]) Arrays.copyOf(args, args.length));
    }

    @Override // com.tmall.campus.logger.ILog
    public void verbose(@NotNull String module, @NotNull String point, int eventId, boolean isSuccess, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(point, "point");
        Intrinsics.checkNotNullParameter(args, "args");
        addLog(module, point, eventId, isSuccess, "verbose", (String[]) Arrays.copyOf(args, args.length));
    }

    @Override // com.tmall.campus.logger.ILog
    public void info(@NotNull String module, @NotNull String point, int eventId, boolean isSuccess, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(point, "point");
        Intrinsics.checkNotNullParameter(args, "args");
        addLog(module, point, eventId, isSuccess, ApiConstants.ApiField.INFO, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void ensureEnvPrepared() {
        if (isPrepared.compareAndSet(false, true)) {
            createLogClient();
        }
    }

    public final void createLogClient() {
        try {
            AppInfo appInfo = AppInfo.INSTANCE;
            String extraData = appInfo.getExtraData("sls_endpoint");
            String extraData2 = appInfo.getExtraData("sls_project");
            String extraData3 = appInfo.getExtraData("sls_logstore");
            String extraData4 = appInfo.getExtraData("sls_ak");
            String extraData5 = appInfo.getExtraData("sls_sk");
            Context appContext = AppInfo.getAppContext();
            LogProducerConfig logProducerConfig = new LogProducerConfig(appContext, extraData, extraData2, extraData3, extraData4, extraData5);
            logProducerConfig.setPersistent(1);
            logProducerConfig.setPersistentFilePath(appContext.getFilesDir().toString() + "/log.dat");
            logProducerConfig.setPersistentForceFlush(1);
            logProducerConfig.setPersistentMaxFileCount(10);
            logProducerConfig.setPersistentMaxFileSize(1048576);
            logProducerConfig.setPersistentMaxLogCount(65536);
            logClient = new LogProducerClient(logProducerConfig, new LogProducerCallback() { // from class: com.tmall.campus.logger.SLSLog$$ExternalSyntheticLambda1
                @Override // com.aliyun.sls.android.producer.LogProducerCallback
                public final void onCall(int i, String str, String str2, int i2, int i3) {
                    SLSLog.createLogClient$lambda$0(i, str, str2, i2, i3);
                }
            });
        } catch (LogProducerException e) {
            e.printStackTrace();
            Log.e("SLSLog", "init sls log store failed: " + e.getMessage());
        }
    }

    public static final void createLogClient$lambda$0(int i, String str, String str2, int i2, int i3) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str3 = String.format("%s %s %s %s %s", Arrays.copyOf(new Object[]{LogProducerResult.fromInt(i), str, str2, Integer.valueOf(i2), Integer.valueOf(i3)}, 5));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        Log.d("SLSLog", str3);
    }

    public static final void addLog$lambda$1(String module, String point, int i, boolean z, String level, String[] args) {
        Intrinsics.checkNotNullParameter(module, "$module");
        Intrinsics.checkNotNullParameter(point, "$point");
        Intrinsics.checkNotNullParameter(level, "$level");
        Intrinsics.checkNotNullParameter(args, "$args");
        INSTANCE.upload(module, point, i, z, level, args);
    }

    public final void addLog(final String module, final String point, final int eventId, final boolean success, final String level, final String... args) {
        executor.execute(new Runnable() { // from class: com.tmall.campus.logger.SLSLog$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                SLSLog.addLog$lambda$1(module, point, eventId, success, level, args);
            }
        });
    }

    @SuppressLint({"MissingPermission"})
    public final void upload(String module, String point, int eventId, boolean success, String level, String[] args) {
        ensureEnvPrepared();
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.aliyun.sls.android.producer.Log log = new com.aliyun.sls.android.producer.Log();
        LogGlobalData logGlobalData = LogGlobalData.INSTANCE;
        log.putContent("appname", logGlobalData.getAppName());
        log.putContent("timestamp", String.valueOf(jCurrentTimeMillis));
        log.putContent("pid", String.valueOf(Process.myPid()));
        log.putContent("tid", String.valueOf(Process.myTid()));
        log.putContent("devicemodel", logGlobalData.getDeviceModel());
        log.putContent("utdid", logGlobalData.getUtdid());
        log.putContent("os", MUSConfig.ANDROID);
        log.putContent("osversion", logGlobalData.getOsVersion());
        log.putContent("romversion", logGlobalData.getRomVersion());
        log.putContent("appname", logGlobalData.getAppName());
        log.putContent("appversion", logGlobalData.getAppVersion());
        log.putContent("buildTime", logGlobalData.getApkBuildTime());
        log.putContent("ttid", logGlobalData.getTtid());
        String str = UTConstant.Args.UT_SUCCESS_F;
        log.putContent("result", success ? "T" : UTConstant.Args.UT_SUCCESS_F);
        log.putContent(MUSConstants.DATE, INSTANCE.formatTime(jCurrentTimeMillis));
        log.putContent(DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL, level);
        log.putContent("traceid", Constants.INSTANCE.getTRACE_ID());
        AppLifecycle appLifecycle = AppLifecycle.INSTANCE;
        log.putContent("foreground", String.valueOf(appLifecycle.isForeground()));
        log.putContent("switchtimes", String.valueOf(appLifecycle.switchTimes()));
        log.putContent("brand", logGlobalData.getDeviceBrand());
        if (AppInfo.INSTANCE.isDebug()) {
            str = "T";
        }
        log.putContent("debug", str);
        log.putContent("sourcettid", SourceTTID.INSTANCE.getSourceTTID());
        log.putContent("ram", logGlobalData.getRam());
        log.putContent(WXStorageModule.NAME, logGlobalData.getStorage());
        log.putContent("freestorage", logGlobalData.getFreeStorage());
        log.putContent("network", NetworkReceiver.INSTANCE.getNetworkType());
        long jMaxMemory = Runtime.getRuntime().maxMemory();
        long j = Runtime.getRuntime().totalMemory();
        long jFreeMemory = Runtime.getRuntime().freeMemory();
        StringBuilder sb = new StringBuilder();
        long j2 = j - jFreeMemory;
        long j3 = 1024;
        sb.append((j2 / j3) / j3);
        sb.append("MB");
        String string = sb.toString();
        String strValueOf = String.valueOf((j2 * 1.0f) / jMaxMemory);
        log.putContent("usedmem", string);
        log.putContent("memratio", strValueOf);
        log.putContent("maxmem", ((jMaxMemory / j3) / j3) + "MB");
        String nickname = logGlobalData.getNickname();
        if (nickname != null) {
            log.putContent("nickname", nickname);
        }
        String userid = logGlobalData.getUserid();
        if (userid != null) {
            log.putContent("userid", userid);
        }
        String phone = logGlobalData.getPhone();
        if (phone != null) {
            log.putContent("phone", phone);
        }
        log.putContent("module", module);
        log.putContent("subpoint", point);
        log.putContent("eventid", String.valueOf(eventId));
        int length = args.length;
        int i = 0;
        while (i < length) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("arg");
            int i2 = i + 1;
            sb2.append(i2);
            log.putContent(sb2.toString(), args[i]);
            i = i2;
        }
        LogProducerClient logProducerClient = logClient;
        if (logProducerClient == null) {
            Intrinsics.throwUninitializedPropertyAccessException("logClient");
            logProducerClient = null;
        }
        logProducerClient.addLog(log);
    }

    public final String formatTime(long timestamp) {
        try {
            return formatter.format(new Date(timestamp));
        } catch (Exception unused) {
            return null;
        }
    }
}
