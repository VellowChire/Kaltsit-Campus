package com.alibaba.analytics.core;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alibaba.analytics.core.config.AudidConfigListener;
import com.alibaba.analytics.core.config.DebugPluginSwitch;
import com.alibaba.analytics.core.config.DisableUtDebugConfigListener;
import com.alibaba.analytics.core.config.SpdyCloseCallbackConfigListener;
import com.alibaba.analytics.core.config.SystemConfigMgr;
import com.alibaba.analytics.core.config.UTBaseConfMgr;
import com.alibaba.analytics.core.config.UTBussinessConfBiz;
import com.alibaba.analytics.core.config.UTConfigMgr;
import com.alibaba.analytics.core.config.UTDefaultConfMgr;
import com.alibaba.analytics.core.config.UTGlobalPropConfigListener;
import com.alibaba.analytics.core.config.UTOrangeConfMgr;
import com.alibaba.analytics.core.config.UTRealtimeConfBiz;
import com.alibaba.analytics.core.config.UTSampleConfBiz;
import com.alibaba.analytics.core.config.XmoduleConfigListener;
import com.alibaba.analytics.core.ipv6.TnetIpv6Manager;
import com.alibaba.analytics.core.logbuilder.GoogleAdvertisingIdClient;
import com.alibaba.analytics.core.logbuilder.TimeStampAdjustMgr;
import com.alibaba.analytics.core.model.LogField;
import com.alibaba.analytics.core.network.NetworkUtil;
import com.alibaba.analytics.core.p032db.DBMgr;
import com.alibaba.analytics.core.p032db.SQLiteCheckHelper;
import com.alibaba.analytics.core.selfmonitor.CrashDispatcher;
import com.alibaba.analytics.core.selfmonitor.SelfMonitorHandle;
import com.alibaba.analytics.core.sip.TnetSipManager;
import com.alibaba.analytics.core.sync.UnifiedSecuritySDK2;
import com.alibaba.analytics.core.sync.UploadMgr;
import com.alibaba.analytics.core.sync.UploadMode;
import com.alibaba.analytics.utils.AppInfoUtil;
import com.alibaba.analytics.utils.Base64;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.SpSetting;
import com.alibaba.analytics.utils.StringUtils;
import com.alibaba.analytics.utils.TaskExecutor;
import com.alibaba.analytics.utils.UTMCDevice;
import com.alibaba.appmonitor.delegate.AppMonitorDelegate;
import com.alibaba.appmonitor.sample.AMSamplingMgr;
import com.alibaba.openid.OpenDeviceId;
import com.anythink.core.common.p157m.C4902f;
import com.beizi.fusion.BeiZiBiddingConstant;
import com.p1580ut.mini.UTAnalyticsDelegate;
import com.p1580ut.mini.core.sign.IUTRequestAuthentication;
import com.taobao.orange.OrangeConfig;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class Variables {
    public static final Variables s_instance = new Variables();
    public String mOpenid;
    public Context mContext = null;
    public String mAppkey = null;
    public String mSecret = null;
    public volatile IUTRequestAuthentication mRequestAuthenticationInstance = null;
    public String mChannel = null;
    public String mAppVersion = null;
    public String mUsernick = null;
    public String mLUsernick = null;
    public String mUserid = null;
    public String mLUserid = null;
    public String mUserSite = null;
    public String mLUserSite = null;
    public boolean mIsRealTimeDebugging = false;
    public String mDebuggingKey = null;
    public Map<String, String> mSessionProperties = null;
    public boolean mDebugSamplingOption = false;
    public String mTransferUrl = null;
    public volatile boolean bInit = false;
    public DBMgr mDbMgr = null;
    public UTBaseConfMgr mConfMgr = null;
    public volatile boolean mIsTurnOffDebugPlugin = false;
    public volatile String mTPKString = null;
    public volatile boolean bApIsRealTimeDebugging = false;
    public String mOaid = "";
    public long mMainProcessTimestamp = 0;
    public boolean isAllServiceClosed = false;
    public boolean isHttpService = false;
    public boolean isRealtimeServiceClosed = false;
    public boolean isGzipUpload = false;
    public boolean mIsSelfMonitorTurnOn = true;
    public boolean mIsOldDevice = false;
    public boolean bPackageDebugSwitch = false;
    public boolean hasReadPackageDebugSwitch = false;
    public String mPackageBuildId = null;
    public boolean hasReadPackageBuildId = false;

    public static boolean isNotDisAM() {
        return true;
    }

    public static Variables getInstance() {
        return s_instance;
    }

    @Deprecated
    public void turnOffDebugPlugin() {
        this.mIsTurnOffDebugPlugin = true;
    }

    public void turnOnSelfMonitor() {
        this.mIsSelfMonitorTurnOn = true;
    }

    public synchronized void setHttpService(boolean z) {
        this.isHttpService = z;
    }

    public synchronized boolean isHttpService() {
        return this.isHttpService;
    }

    public synchronized void setAllServiceClosed(boolean z) {
        this.isAllServiceClosed = z;
    }

    public synchronized boolean isAllServiceClosed() {
        return this.isAllServiceClosed;
    }

    public synchronized void setRealtimeServiceClosed(boolean z) {
        this.isRealtimeServiceClosed = z;
    }

    public synchronized boolean isRealtimeServiceClosed() {
        return this.isRealtimeServiceClosed;
    }

    public boolean isGzipUpload() {
        return this.isGzipUpload;
    }

    public void setGzipUpload(boolean z) {
        this.isGzipUpload = z;
    }

    public String getTpkMD5() {
        if (this.mTPKString == null) {
            return null;
        }
        return "" + this.mTPKString.hashCode();
    }

    public String getTPKString() {
        return this.mTPKString;
    }

    public void setTPKString(String str) {
        this.mTPKString = str;
    }

    public synchronized void init(Application application) {
        Context applicationContext = application.getApplicationContext();
        this.mContext = applicationContext;
        if (applicationContext == null) {
            Logger.m1873w("Variables", "AnalyticsImp init failed, context is null");
            return;
        }
        Logger.m1869i("Variables", "init", Boolean.valueOf(this.bInit));
        if (!this.bInit) {
            new Thread("UtOaid") { // from class: com.alibaba.analytics.core.Variables.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        String oaid = OpenDeviceId.getOAID(Variables.this.mContext);
                        if (!TextUtils.isEmpty(oaid) && TextUtils.isEmpty(Variables.this.mOaid)) {
                            Variables.this.mOaid = oaid;
                        }
                        Logger.m1865d("Variables", "getOAID", Variables.this.mOaid);
                    } catch (Throwable unused) {
                    }
                }
            }.start();
            new Thread("UtGaid") { // from class: com.alibaba.analytics.core.Variables.2
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        GoogleAdvertisingIdClient.initAdvertisingIdInfo(Variables.this.mContext);
                        Logger.m1865d("Variables", "initAdvertisingIdInfo");
                    } catch (Throwable unused) {
                    }
                }
            }.start();
            try {
                UnifiedSecuritySDK2.getInstance().initSecurity(this.mContext);
            } catch (Throwable th) {
                Logger.m1867e(null, th, new Object[0]);
            }
            try {
                CrashDispatcher.getInstance().init();
            } catch (Throwable th2) {
                Logger.m1867e(null, th2, new Object[0]);
            }
            try {
                SelfMonitorHandle.getInstance().init();
            } catch (Throwable th3) {
                Logger.m1867e(null, th3, new Object[0]);
            }
            getLocalInfo();
            new SQLiteCheckHelper(this.mContext, "ut.db").checkIntegrity();
            this.mDbMgr = new DBMgr(this.mContext, "ut.db");
            NetworkUtil.register(this.mContext);
            if (OrangeConfig.class != 0) {
                this.mConfMgr = new UTOrangeConfMgr();
            } else {
                this.mConfMgr = new UTDefaultConfMgr();
            }
            this.mConfMgr.addConfBiz(UTSampleConfBiz.getInstance());
            this.mConfMgr.addConfBiz(new UTBussinessConfBiz());
            this.mConfMgr.addConfBiz(AMSamplingMgr.getInstance());
            this.mConfMgr.addConfBiz(UTRealtimeConfBiz.getInstance());
            try {
                this.mConfMgr.addConfBiz(SystemConfigMgr.getInstance());
                TnetIpv6Manager.getInstance().registerConfigListener();
                SystemConfigMgr.getInstance().register("sw_plugin", new DebugPluginSwitch());
                SystemConfigMgr.getInstance().register("audid", new AudidConfigListener());
                SystemConfigMgr.getInstance().register("xmodule", new XmoduleConfigListener());
                SystemConfigMgr.getInstance().register("disable_ut_debug", new DisableUtDebugConfigListener());
                SystemConfigMgr.getInstance().register("spdy_close_callback", new SpdyCloseCallbackConfigListener());
                SystemConfigMgr.getInstance().register("gProp", UTGlobalPropConfigListener.getInstance());
                TnetSipManager.getInstance().init();
            } catch (Throwable unused) {
            }
            this.mConfMgr.requestOnlineConfig();
            TimeStampAdjustMgr.getInstance().startSync();
            AppMonitorDelegate.init(application);
            UTAnalyticsDelegate.getInstance().initUT(application);
            initRealTimeDebug();
            UploadMgr.getInstance().init(this.mContext);
            TaskExecutor.getInstance().submit(new Runnable() { // from class: com.alibaba.analytics.core.Variables.3
                @Override // java.lang.Runnable
                public void run() {
                    Variables.this.trackInfoForPreLoad();
                }
            });
            this.bInit = true;
            Logger.m1869i("Variables", "init", Boolean.valueOf(this.bInit));
        } else {
            UTConfigMgr.postAllServerConfig();
        }
    }

    public final void trackInfoForPreLoad() {
        try {
            Map<String, String> infoForPreApk = AppInfoUtil.getInfoForPreApk(this.mContext);
            if (infoForPreApk == null || infoForPreApk.size() <= 0) {
                return;
            }
            HashMap map = new HashMap();
            map.put(LogField.EVENTID.toString(), BeiZiBiddingConstant.Adn.ADN_JD);
            map.putAll(infoForPreApk);
            UTAnalyticsDelegate.getInstance().transferLog(map);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public UTBaseConfMgr getConfMgr() {
        return this.mConfMgr;
    }

    public final void getLocalInfo() {
        SharedPreferences sharedPreferences = this.mContext.getSharedPreferences("UTCommon", 0);
        String string = sharedPreferences.getString("_lun", "");
        if (!StringUtils.isEmpty(string)) {
            try {
                this.mLUsernick = new String(Base64.decode(string.getBytes(), 2), "UTF-8");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
        String string2 = sharedPreferences.getString("_luid", "");
        if (!StringUtils.isEmpty(string2)) {
            try {
                this.mLUserid = new String(Base64.decode(string2.getBytes(), 2), "UTF-8");
            } catch (UnsupportedEncodingException e2) {
                e2.printStackTrace();
            }
        }
        String string3 = sharedPreferences.getString("_openid", "");
        if (!StringUtils.isEmpty(string3)) {
            try {
                this.mOpenid = new String(Base64.decode(string3.getBytes(), 2), "UTF-8");
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        String string4 = sharedPreferences.getString("_usersite", "");
        if (StringUtils.isEmpty(string4)) {
            return;
        }
        try {
            this.mLUserSite = new String(Base64.decode(string4.getBytes(), 2), "UTF-8");
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public Context getContext() {
        return this.mContext;
    }

    public String getAppkey() {
        return this.mAppkey;
    }

    public void setAppVersion(String str) {
        this.mAppVersion = str;
    }

    public String getAppVersion() {
        Map<String, String> deviceInfo;
        if (TextUtils.isEmpty(this.mAppVersion) && (deviceInfo = UTMCDevice.getDeviceInfo(getContext())) != null) {
            this.mAppVersion = deviceInfo.get(LogField.APPVERSION);
        }
        return this.mAppVersion;
    }

    public void setRequestAuthenticationInstance(IUTRequestAuthentication iUTRequestAuthentication) {
        this.mRequestAuthenticationInstance = iUTRequestAuthentication;
        if (iUTRequestAuthentication != null) {
            this.mAppkey = iUTRequestAuthentication.getAppkey();
        }
    }

    public IUTRequestAuthentication getRequestAuthenticationInstance() {
        return this.mRequestAuthenticationInstance;
    }

    public void turnOnDebug() {
        setDebug(true);
    }

    public void setChannel(String str) {
        Logger.m1865d((String) null, str, str);
        this.mChannel = str;
    }

    public String getLongLoginUsernick() {
        return this.mLUsernick;
    }

    public String getLongLoingUserid() {
        return this.mLUserid;
    }

    public String getLongLoginUsersite() {
        return this.mLUserSite;
    }

    public String getChannel() {
        if (TextUtils.isEmpty(this.mChannel)) {
            String str = SpSetting.get(getContext(), "channel");
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return this.mChannel;
    }

    public String getUsernick() {
        return this.mUsernick;
    }

    public String getUserid() {
        return this.mUserid;
    }

    public String getUserSite() {
        return this.mUserSite;
    }

    public String getOpenid() {
        return this.mOpenid;
    }

    @Deprecated
    public void updateUserAccount(String str, String str2, String str3) {
        setUsernick(str);
        updateUserIdAndOpenId(str2, str3);
        storeUsernick(str);
    }

    public void updateUserAccount(String str, String str2, String str3, String str4) {
        setUsernick(str);
        setUserSite(str4);
        updateUserIdAndOpenId(str2, str3);
        storeUsernick(str);
        storeUserSite(str4);
    }

    public final void updateUserIdAndOpenId(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            setUserid(null);
            setOpenid(null);
        } else {
            if (TextUtils.isEmpty(str2) && str.equals(this.mUserid)) {
                return;
            }
            setUserid(str);
            setOpenid(str2);
            storeUserId(str);
            storeOpenId(str2);
        }
    }

    public synchronized void setDebugSamplingOption() {
        this.mDebugSamplingOption = true;
        AppMonitorDelegate.mIsDebug = true;
    }

    public synchronized boolean getDebugSamplingOption() {
        if (DisableUtDebugConfigListener.isDisable()) {
            return false;
        }
        return this.mDebugSamplingOption;
    }

    public synchronized void setSessionProperties(Map<String, String> map) {
        this.mSessionProperties = map;
    }

    public synchronized Map<String, String> getSessionProperties() {
        return this.mSessionProperties;
    }

    public synchronized void setDebugKey(String str) {
        this.mDebuggingKey = str;
    }

    public synchronized String getDebugKey() {
        return this.mDebuggingKey;
    }

    public synchronized boolean isRealTimeDebug() {
        return this.mIsRealTimeDebugging;
    }

    public synchronized void setRealTimeDebugFlag() {
        this.mIsRealTimeDebugging = true;
    }

    public synchronized void resetRealTimeDebugFlag() {
        this.mIsRealTimeDebugging = false;
    }

    public boolean isApRealTimeDebugging() {
        return this.bApIsRealTimeDebugging;
    }

    public void turnOffRealTimeDebug() {
        resetRealTimeDebugFlag();
        setDebugKey(null);
        UploadMgr.getInstance().setMode(UploadMode.INTERVAL);
        storeRealTimeDebugSharePreference(null);
        this.bApIsRealTimeDebugging = false;
    }

    public void turnOnRealTimeDebug(Map<String, String> map) {
        _turnOnRealTimeDebug(map);
        storeRealTimeDebugSharePreference(map);
    }

    public final void _turnOnRealTimeDebug(Map<String, String> map) {
        Logger.m1863d();
        if ("0".equalsIgnoreCase(SystemConfigMgr.getInstance().get("real_time_debug"))) {
            Logger.m1873w("Variables", "Server Config turn off RealTimeDebug Mode!");
            return;
        }
        if (DisableUtDebugConfigListener.isDisable()) {
            Logger.m1873w("Variables", "Server Config(disable_ut_debug) turn off RealTimeDebug Mode!");
            return;
        }
        if (map != null) {
            if (!(getInstance().isRealTimeDebug() && map.containsKey("debug_normal")) && map.containsKey("debug_api_url") && map.containsKey(C4902f.f15219bp)) {
                String str = map.get("debug_api_url");
                String str2 = map.get(C4902f.f15219bp);
                if (!StringUtils.isEmpty(str) && !StringUtils.isEmpty(str2)) {
                    setRealTimeDebugFlag();
                    setDebugKey(str2);
                }
                if (map.containsKey("debug_sampling_option")) {
                    setDebugSamplingOption();
                }
                if (map.containsKey("debug_normal")) {
                    return;
                }
                setDebug(true);
                UploadMgr.getInstance().setMode(UploadMode.REALTIME);
            }
        }
    }

    public final void storeRealTimeDebugSharePreference(Map<String, String> map) {
        if (this.mContext == null) {
            return;
        }
        Logger.m1864d("", map);
        SharedPreferences.Editor editorEdit = this.mContext.getSharedPreferences("UTRealTimeDebug", 0).edit();
        if (map != null && map.containsKey("debug_store")) {
            editorEdit.putString("debug_api_url", map.get("debug_api_url"));
            editorEdit.putString(C4902f.f15219bp, map.get(C4902f.f15219bp));
            editorEdit.putLong("debug_date", System.currentTimeMillis());
        } else {
            editorEdit.putLong("debug_date", 0L);
        }
        editorEdit.commit();
    }

    public final void initRealTimeDebug() {
        Context context = this.mContext;
        if (context == null) {
            return;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("UTRealTimeDebug", 0);
        long j = sharedPreferences.getLong("debug_date", 0L);
        Logger.m1865d("", "debugDate", Long.valueOf(j));
        if (System.currentTimeMillis() - j <= 14400000) {
            HashMap map = new HashMap();
            map.put("debug_api_url", sharedPreferences.getString("debug_api_url", ""));
            map.put(C4902f.f15219bp, sharedPreferences.getString(C4902f.f15219bp, ""));
            _turnOnRealTimeDebug(map);
        }
    }

    public void setDebug(boolean z) {
        Logger.setDebug(z);
    }

    public DBMgr getDbMgr() {
        return this.mDbMgr;
    }

    public boolean isInit() {
        return this.bInit;
    }

    public boolean isDebugPackage() {
        if (this.hasReadPackageDebugSwitch) {
            return this.bPackageDebugSwitch;
        }
        Context context = getContext();
        if (context == null) {
            return false;
        }
        if ("1".equalsIgnoreCase(AppInfoUtil.getString(context, "package_type"))) {
            this.bPackageDebugSwitch = true;
            this.hasReadPackageDebugSwitch = true;
        }
        return this.bPackageDebugSwitch;
    }

    public String getPackageBuildId() {
        if (this.hasReadPackageBuildId) {
            return this.mPackageBuildId;
        }
        Context context = getContext();
        if (context == null) {
            return null;
        }
        String string = AppInfoUtil.getString(context, "build_id");
        this.mPackageBuildId = string;
        this.hasReadPackageBuildId = true;
        return string;
    }

    public final void setUsernick(String str) {
        this.mUsernick = str;
        if (StringUtils.isEmpty(str)) {
            return;
        }
        this.mLUsernick = str;
    }

    public final void storeUsernick(String str) {
        Context context;
        if (StringUtils.isEmpty(str) || (context = this.mContext) == null) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("UTCommon", 0).edit();
            editorEdit.putString("_lun", new String(Base64.encode(str.getBytes("UTF-8"), 2)));
            editorEdit.commit();
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
    }

    public final void setUserid(String str) {
        this.mUserid = str;
        if (StringUtils.isEmpty(str)) {
            return;
        }
        this.mLUserid = str;
    }

    public final void storeUserId(String str) {
        Context context;
        if (StringUtils.isEmpty(str) || (context = this.mContext) == null) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("UTCommon", 0).edit();
            editorEdit.putString("_luid", new String(Base64.encode(str.getBytes("UTF-8"), 2)));
            editorEdit.commit();
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
    }

    public final void setUserSite(String str) {
        this.mUserSite = str;
        if (StringUtils.isEmpty(str)) {
            return;
        }
        this.mLUserSite = str;
    }

    public final void storeUserSite(String str) {
        Context context = this.mContext;
        if (context != null) {
            try {
                SharedPreferences.Editor editorEdit = context.getSharedPreferences("UTCommon", 0).edit();
                if (TextUtils.isEmpty(str)) {
                    editorEdit.putString("_usersite", null);
                } else {
                    editorEdit.putString("_usersite", new String(Base64.encode(str.getBytes("UTF-8"), 2)));
                }
                editorEdit.commit();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public final void setOpenid(String str) {
        this.mOpenid = str;
    }

    public final void storeOpenId(String str) {
        Context context = this.mContext;
        if (context != null) {
            try {
                SharedPreferences.Editor editorEdit = context.getSharedPreferences("UTCommon", 0).edit();
                if (TextUtils.isEmpty(str)) {
                    editorEdit.putString("_openid", null);
                } else {
                    editorEdit.putString("_openid", new String(Base64.encode(str.getBytes("UTF-8"), 2)));
                }
                editorEdit.commit();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public String getOaid() {
        return this.mOaid;
    }

    public void setMainProcessTimestamp(long j) {
        this.mMainProcessTimestamp = j;
    }

    public long getMainProcessTimestamp() {
        return this.mMainProcessTimestamp;
    }
}
