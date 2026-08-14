package android.taobao.windvane.config;

import android.app.Application;
import android.taobao.windvane.config.UCHASettings;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class GlobalConfig {
    public static GlobalConfig config;
    public static Application context;
    public String appKey;
    public String appSecret;
    public String appTag;
    public String appVersion;
    public String deviceId;
    public String imei;
    public String imsi;
    public String ttid;
    public static EnvEnum env = EnvEnum.ONLINE;
    public static boolean isBackground = false;
    public static String zType = "3";
    public static int closeUCByRom = 0;
    public static boolean newFireEvent = true;
    public String ucLibDir = null;
    public boolean ucSdkInternationalEnv = false;
    public String[] ucsdkappkeySec = null;
    public boolean needSpeed = false;
    public UCHASettings ucHASettings = new UCHASettings();
    public UCHASettings.ConfigRate configRates = new UCHASettings.ConfigRate();
    public boolean zcacheOldConfig = true;
    public boolean zcacheType3 = true;
    public boolean open4GDownload = false;
    public int ucCoreWaitMills = 4000;
    public int deleteCorePolicy = 0;
    public boolean disableMultiUnknownCrash = false;
    public boolean useGlobalUrlConfig = false;
    public boolean open5GDownload = false;
    public int injected = -1;

    public static synchronized GlobalConfig getInstance() {
        try {
            if (config == null) {
                config = new GlobalConfig();
            }
        } catch (Throwable th) {
            throw th;
        }
        return config;
    }

    public boolean initParams(WVAppParams wVAppParams) {
        if (wVAppParams == null) {
            return false;
        }
        if (TextUtils.isEmpty(wVAppParams.appKey)) {
            throw new NullPointerException("initParams error, appKey is empty");
        }
        if (TextUtils.isEmpty(wVAppParams.ttid)) {
            this.ttid = "hybrid@windvane_android_8.5.0";
        } else {
            this.ttid = wVAppParams.ttid;
        }
        this.imei = wVAppParams.imei;
        this.imsi = wVAppParams.imsi;
        this.deviceId = wVAppParams.deviceId;
        this.appKey = wVAppParams.appKey;
        this.appSecret = wVAppParams.appSecret;
        this.appTag = wVAppParams.appTag;
        this.appVersion = wVAppParams.appVersion;
        setUcsdkappkeySec(wVAppParams.ucsdkappkeySec);
        if (!TextUtils.isEmpty(wVAppParams.ucLibDir)) {
            this.ucLibDir = wVAppParams.ucLibDir;
        }
        this.ucSdkInternationalEnv = wVAppParams.ucSdkInternationalEnv;
        this.needSpeed = wVAppParams.needSpeed;
        UCHASettings uCHASettings = wVAppParams.ucHASettings;
        if (uCHASettings != null) {
            this.ucHASettings = uCHASettings;
        }
        UCHASettings.ConfigRate configRate = wVAppParams.configRates;
        if (configRate != null) {
            this.configRates = configRate;
        }
        this.zcacheOldConfig = wVAppParams.zcacheOldConfig;
        this.zcacheType3 = wVAppParams.zcacheType3;
        this.open4GDownload = wVAppParams.open4GDownload;
        this.open5GDownload = wVAppParams.open5GDownload;
        this.ucCoreWaitMills = wVAppParams.ucCoreWaitMills;
        this.deleteCorePolicy = wVAppParams.deleteCorePolicy;
        this.disableMultiUnknownCrash = wVAppParams.disableMultiUnknownCrash;
        this.useGlobalUrlConfig = wVAppParams.useGlobalUrlConfig;
        return true;
    }

    public String getTtid() {
        return this.ttid;
    }

    public String getAppTag() {
        return this.appTag;
    }

    public String getAppVersion() {
        return this.appVersion;
    }

    public String[] getUcsdkappkeySec() {
        return this.ucsdkappkeySec;
    }

    public String getUcLibDir() {
        return this.ucLibDir;
    }

    public boolean isUcSdkInternationalEnv() {
        return this.ucSdkInternationalEnv;
    }

    public void setUcsdkappkeySec(String[] strArr) {
        if (strArr != null) {
            this.ucsdkappkeySec = strArr;
        }
    }

    public boolean needSpeed() {
        return this.needSpeed;
    }

    public UCHASettings getUcHASettings() {
        return this.ucHASettings;
    }

    public UCHASettings.ConfigRate getConfigRates() {
        return this.configRates;
    }

    public boolean isOpen4GDownload() {
        return this.open4GDownload;
    }

    public boolean isUseGlobalUrlConfig() {
        return this.useGlobalUrlConfig;
    }

    public boolean isOpen5GDownload() {
        return this.open5GDownload;
    }
}
