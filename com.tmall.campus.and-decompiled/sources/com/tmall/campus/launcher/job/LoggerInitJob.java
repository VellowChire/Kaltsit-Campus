package com.tmall.campus.launcher.job;

import com.baidu.mobads.sdk.internal.C5743bv;
import com.p1580ut.device.UTDevice;
import com.taobao.android.tlog.message.TLogRealtimeMessenger;
import com.taobao.android.tlog.uploader.TLogUploader;
import com.taobao.tao.log.LogLevel;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tlog.adapter.TLogDataStatistics;
import com.taobao.tlog.adapter.TLogDiagnose;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.NetworkReceiver;
import com.tmall.campus.utils.SourceTTID;
import com.tmall.ighw.wireless.task.annotations.Task;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: compiled from: LoggerInitJob.kt */
/* JADX INFO: loaded from: classes7.dex */
@Task(keyJob = true, name = C5743bv.f21345a, priority = 0, procNamePattern = "[a-zA-Z.]+(:channel)?")
@Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/launcher/job/LoggerInitJob;", "Ljava/lang/Runnable;", "", "run", "()V", "initTLog", "", "getRandomSecret", "()Ljava/lang/String;", "<init>", "campus_launcher_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class LoggerInitJob implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        SourceTTID.INSTANCE.updateSourceTTID();
        NetworkReceiver.INSTANCE.register(AppInfo.getAppContext());
        Logger.INSTANCE.init(AppInfo.getAppContext());
        initTLog();
    }

    public final void initTLog() {
        AppInfo appInfo = AppInfo.INSTANCE;
        TLogInitializer.getInstance().builder(AppInfo.getAppContext(), LogLevel.E, "logs", appInfo.getApplication().getPackageName(), appInfo.getAppKey(), appInfo.getAppVersionName()).setApplication(appInfo.getApplication()).setSecurityKey(getRandomSecret()).setUtdid(UTDevice.getUtdid(AppInfo.getAppContext())).setTLogStatistics(new TLogDataStatistics(AppInfo.getAppContext())).setRealTimeMessageSender(new TLogRealtimeMessenger()).setLogUploader(new TLogUploader()).setAppId(appInfo.getAppKey() + "@android").init();
        TLogDiagnose.init();
    }

    public final String getRandomSecret() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt__StringsJVMKt.replace$default(string, "-", "", false, 4, (Object) null);
    }
}
