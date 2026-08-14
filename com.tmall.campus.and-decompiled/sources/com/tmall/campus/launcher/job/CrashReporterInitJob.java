package com.tmall.campus.launcher.job;

import android.util.Log;
import com.alibaba.motu.crashreporter.MotuCrashReporter;
import com.alibaba.motu.crashreporter.ReporterConfigure;
import com.alibaba.motu.watch.MotuWatch;
import com.bykv.p828vk.component.ttvideo.utils.AVErrorInfo;
import com.tmall.campus.utils.AppInfo;
import com.tmall.ighw.wireless.task.annotations.Task;
import kotlin.Metadata;

/* JADX INFO: compiled from: CrashReporterInitJob.kt */
/* JADX INFO: loaded from: classes7.dex */
@Task(keyJob = true, name = AVErrorInfo.CRASH, priority = 2, procNamePattern = "[a-zA-Z.]+")
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/launcher/job/CrashReporterInitJob;", "Ljava/lang/Runnable;", "()V", "run", "", "campus_launcher_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CrashReporterInitJob implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        ReporterConfigure reporterConfigure = new ReporterConfigure();
        reporterConfigure.setEnableDebug(true);
        reporterConfigure.setEnableDumpSysLog(true);
        reporterConfigure.setEnableDumpRadioLog(true);
        reporterConfigure.setEnableDumpEventsLog(true);
        reporterConfigure.setEnableCatchANRException(true);
        reporterConfigure.setEnableANRMainThreadOnly(true);
        reporterConfigure.setEnableDumpAllThread(true);
        reporterConfigure.enableDeduplication = false;
        reporterConfigure.isCloseMainLooperSampling = true;
        MotuWatch.getInstance().closeMainLooperSampling();
        AppInfo appInfo = AppInfo.INSTANCE;
        String appKey = appInfo.getAppKey();
        Log.d("CrashReporterInitJob", "run: " + appKey);
        MotuCrashReporter.getInstance().enable(AppInfo.getAppContext(), appKey + "@android", appKey, appInfo.getAppVersionName(), AppInfo.getTTID(), null, reporterConfigure);
    }
}
