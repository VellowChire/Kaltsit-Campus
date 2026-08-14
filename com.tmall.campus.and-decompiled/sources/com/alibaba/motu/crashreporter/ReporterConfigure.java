package com.alibaba.motu.crashreporter;

/* JADX INFO: loaded from: classes2.dex */
public class ReporterConfigure {
    public boolean enableUncaughtExceptionIgnore = true;
    public boolean enableExternalLinster = true;
    public boolean enableFinalizeFake = true;
    public boolean enableCatchUncaughtException = true;
    public boolean enableCatchNativeException = true;
    public boolean enableCatchANRException = true;
    public long enabeMainLooperTimeoutInterval = 5000;
    public boolean isCloseMainLooperSampling = false;
    public boolean enableANRMainThreadOnly = false;
    public boolean closeMainLooperMonitor = false;
    public boolean enableStartCount = true;
    public int sendOnLaunchDelay = 0;
    public boolean enableActivityMonitor = true;
    public boolean enableDumpSysLog = false;
    public boolean enableDumpEventsLog = false;
    public boolean enableDumpRadioLog = false;
    public boolean enableDumpAppLog = false;
    public boolean enableDumpAllThread = false;
    public boolean enableDebug = false;
    public int enabeANRTimeoutInterval = 5000;
    public boolean enableDeduplication = false;
    public boolean enableAbortCount = false;
    public boolean enableUIProcessSafeGuard = false;
    public String adashxServerHost = "h-adashx.ut.taobao.com";
    public boolean enableSecuritySDK = true;
    public int enableMaxThreadNumber = 200;
    public int enableMaxThreadStackTraceNumber = 64;
    public int enableSysLogcatMaxCount = 100;
    public int enableSysLogcatLinkMaxCount = 100;
    public boolean enableBreakPadDump = false;

    public void setEnableCatchANRException(boolean z) {
        this.enableCatchANRException = z;
    }

    public void setEnableDumpSysLog(boolean z) {
        this.enableDumpSysLog = z;
    }

    public void setEnableDumpEventsLog(boolean z) {
        this.enableDumpEventsLog = z;
    }

    public void setEnableDumpRadioLog(boolean z) {
        this.enableDumpRadioLog = z;
    }

    public void setEnableDumpAppLog(boolean z) {
        this.enableDumpAppLog = z;
    }

    public void setEnableDumpAllThread(boolean z) {
        this.enableDumpAllThread = z;
    }

    public void setEnableDebug(boolean z) {
        this.enableDebug = z;
    }

    public void setEnableANRMainThreadOnly(boolean z) {
        this.enableANRMainThreadOnly = z;
    }
}
