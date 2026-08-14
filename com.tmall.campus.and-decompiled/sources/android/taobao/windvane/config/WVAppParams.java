package android.taobao.windvane.config;

import android.taobao.windvane.config.UCHASettings;

/* JADX INFO: loaded from: classes.dex */
public class WVAppParams {
    public String appKey;
    public String appSecret;
    public String appTag;
    public String appVersion;
    public UCHASettings.ConfigRate configRates;
    public String deviceId;
    public String imei;
    public String imsi;
    public String ttid;
    public UCHASettings ucHASettings;
    public String[] ucsdkappkeySec = null;
    public String ucLibDir = null;
    public boolean ucSdkInternationalEnv = false;
    public boolean needSpeed = true;
    public boolean zcacheSpeed = false;
    public boolean openUCDebug = true;
    public boolean zcacheOldConfig = false;
    public boolean zcacheType3 = true;
    public boolean open4GDownload = false;
    public boolean open5GDownload = false;
    public boolean usePerformanceSystem = false;
    public int ucCoreWaitMills = 4000;
    public int deleteCorePolicy = 0;
    public boolean disableMultiUnknownCrash = false;
    public boolean useGlobalUrlConfig = false;
}
