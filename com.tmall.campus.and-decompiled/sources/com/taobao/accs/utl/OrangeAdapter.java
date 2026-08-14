package com.taobao.accs.utl;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.ChannelService;
import com.taobao.accs.asp.APreferencesManager;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.client.GlobalConfig;
import com.taobao.accs.common.Constants;
import com.taobao.accs.net.SmartHeartbeatImpl;
import com.taobao.accs.utl.syncps.SyncChannelSwitch;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.aranger.ARanger;
import com.taobao.orange.OrangeConfig;
import com.taobao.orange.OrangeConfigListenerV1;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes6.dex */
public class OrangeAdapter {
    private static final String ACCS_ENABLE_KEY = "main_function_enable";
    private static final String ALIAS_ALARM_SWITCH = "alias_alarm_switch";
    private static final String ASP_KEY = "asp_enable";
    private static final String BACKGROUND_INTERVAL_KEY = "back_interval";
    private static final String CHANNEL_INIT_OPTIMIZE_ENABLE = "channel_init_optimize_enable";
    private static final String CHANNEL_REGISTER_RECEIVER_KEY = "channel_register_receiver_enable";
    private static final String CONNECT_TIMEOUT = "connect_timeout";
    private static final String CONN_AUTO_SWITCH = "conn_auto_switch_channel";
    private static final String CONN_FB_STATE_IN_MESSAGE_SWITCH = "fb_message_state_switch";
    private static final String CONN_SERVICE_TYPE = "connection_service_type";
    private static final int CONN_TIMEOUT_DEFAULT = 10000;
    private static final String FOREGROUND_INTERVAL_KEY = "fore_interval";
    private static final String GLOBAL_CHANNEL_KEY = "global_channel_enable";
    private static final String HEARTBEAT_KEY = "heartbeat_smart_enable";
    private static final String KEEP_ALIVE_INIT_KEY = "keep_alive_init_enable";
    private static final String MODE = "mode";
    private static final int MODE_DEFAULT = 0;
    public static final String NAMESPACE = "accs";
    private static final String NATIVE_ACCS_SWITCH = "native_accs_switch";
    private static final String NORMAL_SWITCH = "accs_normal_switch";
    private static final String REGID_KEY = "regid_enable";
    private static final String SEND_FORE_STATE_HB_SWITCH = "send_fore_state_in_hb";
    private static final String SET_MAX_THREADS_KEY = "set_max_threads_enable";
    private static final String SPDY_CONNECTION_SLEEP_KEY = "spdy_connect_sleep_enable";
    private static final String TAG = "OrangeAdapter";
    private static final String TNET_ELECTION_KEY = "election_enable";
    private static final String UP_RETRY_IDS_KEY = "up_retry_ids";
    public static boolean mOrangeValid = true;
    private static Boolean eventCollectEnabled = null;
    private static volatile Boolean isTriggerEnable = null;
    private static volatile Long lastActiveTime = null;
    private static volatile Integer ConnectTimeout = null;
    private static List<String> upRetryServiceIdList = null;
    private static volatile String eventCollectStrategy = null;
    private static volatile String strategy = null;
    private static String regId = null;
    private static Boolean regIdSwitchEnable = null;
    private static Boolean resultOfGlobalChannel = null;

    public static boolean isConnectStateListenerEnable(Context context) {
        return true;
    }

    public static void registerListener(String[] strArr, OrangeConfigListenerV1 orangeConfigListenerV1) {
        if (mOrangeValid) {
            OrangeConfig.getInstance().registerListener(strArr, orangeConfigListenerV1);
        } else {
            ALog.m78460w(TAG, "no orange sdk", new Object[0]);
        }
    }

    public static String getConfig(String str, String str2, String str3) {
        if (mOrangeValid) {
            return OrangeConfig.getInstance().getConfig(str, str2, str3);
        }
        ALog.m78460w(TAG, "no orange sdk", new Object[0]);
        return str3;
    }

    public static boolean isAccsEnabled() {
        boolean z;
        try {
            z = Boolean.parseBoolean(getConfig("accs", ACCS_ENABLE_KEY, "true"));
        } catch (Throwable th) {
            ALog.m78455e(TAG, "isAccsEnabled", th, new Object[0]);
            z = true;
        }
        ALog.m78457i(TAG, "isAccsEnabled", "enable", Boolean.valueOf(z));
        return z;
    }

    public static boolean isSmartHb() {
        boolean configFromSP = true;
        try {
            configFromSP = getConfigFromSP(GlobalClientInfo.getContext(), Constants.SP_KEY_HB_SMART_ENABLE, true);
        } catch (Throwable th) {
            ALog.m78455e(TAG, "isSmartHb", th, new Object[0]);
        }
        ALog.m78454d(TAG, "isSmartHb", "result", Boolean.valueOf(configFromSP));
        return configFromSP;
    }

    public static boolean isSetMaxThreadsEnable() {
        boolean configFromSP = false;
        try {
            configFromSP = getConfigFromSP(GlobalClientInfo.getContext(), "set_max_threads_enable", false);
        } catch (Throwable th) {
            ALog.m78455e(TAG, "isSetMaxThreadEnable", th, new Object[0]);
        }
        ALog.m78454d(TAG, "isSetMaxThreadEnable", "result", Boolean.valueOf(configFromSP));
        return configFromSP;
    }

    public static boolean isKeepAliveInit() {
        boolean configFromSP;
        try {
            configFromSP = getConfigFromSP(GlobalClientInfo.getContext(), "keep_alive_init_enable", true);
        } catch (Throwable th) {
            ALog.m78455e(TAG, "isKeepAliveInit", th, new Object[0]);
            configFromSP = false;
        }
        ALog.m78454d(TAG, "isKeepAliveInit", "result", Boolean.valueOf(configFromSP));
        return configFromSP;
    }

    public static boolean isEventCollectEnable(Context context) {
        boolean configFromSP = false;
        try {
            configFromSP = getConfigFromSP(context, "switch", false);
        } catch (Throwable th) {
            ALog.m78455e(TAG, "isEventCollectEnable", th, new Object[0]);
        }
        Boolean bool = eventCollectEnabled;
        if (bool == null || bool.booleanValue() != configFromSP) {
            ALog.m78456e(TAG, "isEventCollectEnable", "result", Boolean.valueOf(configFromSP));
            eventCollectEnabled = Boolean.valueOf(configFromSP);
        }
        return configFromSP;
    }

    public static boolean isTriggerEnable(Context context) {
        if (isTriggerEnable == null) {
            try {
                isTriggerEnable = Boolean.valueOf(getConfigFromSP(context, Constants.KEY_CONTROL, false));
            } catch (Throwable th) {
                ALog.m78455e(TAG, "isTriggerEnable", th, new Object[0]);
                isTriggerEnable = Boolean.FALSE;
            }
        }
        ALog.m78456e(TAG, "isTriggerEnable", "result", isTriggerEnable);
        return isTriggerEnable.booleanValue();
    }

    public static boolean isAspEnable(Context context) {
        boolean z = false;
        if (!GlobalConfig.isSysRestart()) {
            return false;
        }
        try {
            z = context.getSharedPreferences(Constants.SP_FILE_NAME, 4).getBoolean("asp_enable", true);
        } catch (Throwable th) {
            ALog.m78455e(TAG, "isAspEnable", th, new Object[0]);
        }
        ALog.m78454d(TAG, "isAspEnable", "result", Boolean.valueOf(z));
        return z;
    }

    public static boolean isRegisterReceiverEnable(Context context) {
        boolean z = true;
        try {
            z = context.getSharedPreferences(Constants.SP_FILE_NAME, 4).getBoolean(Constants.SP_CHANNEL_REGISTER_RECEIVER, true);
        } catch (Throwable th) {
            ALog.m78455e(TAG, "isRegisterReceiverEnable", th, new Object[0]);
        }
        ALog.m78454d(TAG, "isRegisterReceiverEnable", "result", Boolean.valueOf(z));
        return z;
    }

    public static boolean isChannelInitOptimizeEnable(Context context) {
        boolean z;
        try {
            z = context.getSharedPreferences(Constants.SP_FILE_NAME, 4).getBoolean("channel_init_optimize_enable", true);
        } catch (Throwable th) {
            ALog.m78455e(TAG, "isChannelInitOptimizeEnable", th, new Object[0]);
            z = false;
        }
        ALog.m78454d(TAG, "isChannelInitOptimizeEnable", "result", Boolean.valueOf(z));
        return z;
    }

    public static int getADaemonTriggerType(Context context) {
        int i = 0;
        try {
            i = APreferencesManager.getSharedPreferences(context, "adaemon", 4).getInt("triggerType", 0);
        } catch (Throwable th) {
            ALog.m78455e(TAG, "getADaemonTriggerType", th, new Object[0]);
        }
        ALog.m78454d(TAG, "getADaemonTriggerType", "result", Integer.valueOf(i));
        return i;
    }

    public static void setADaemonTriggerType(Context context) {
        try {
            SharedPreferences.Editor editorEdit = APreferencesManager.getSharedPreferences(context, "adaemon", 4).edit();
            editorEdit.putInt("triggerType", 0);
            editorEdit.apply();
        } catch (Throwable th) {
            ALog.m78455e(TAG, "setADaemonTriggerType", th, new Object[0]);
        }
    }

    public static void setDefaultVersion(Context context) {
        try {
            SharedPreferences.Editor editorEdit = APreferencesManager.getSharedPreferences(context, Constants.SP_FILE_NAME, 0).edit();
            editorEdit.putInt("version", isChannelModeEnable() ? 302 : 221);
            editorEdit.apply();
        } catch (Throwable th) {
            ALog.m78455e(TAG, "setDefaultVersion fail:", th, new Object[0]);
        }
    }

    public static int getCurrentVersion(Context context) {
        int configFromSP = 221;
        try {
            configFromSP = getConfigFromSP(context, "version", isChannelModeEnable() ? 302 : 221);
        } catch (Throwable th) {
            ALog.m78455e(TAG, "getCurrentVersion", th, new Object[0]);
        }
        ALog.m78454d(TAG, "getCurrentVersion", "result", Integer.valueOf(configFromSP));
        return configFromSP;
    }

    public static long getLastActiveTime(Context context) {
        if (lastActiveTime == null) {
            try {
                lastActiveTime = Long.valueOf(APreferencesManager.getSharedPreferences(context, Constants.SP_FILE_NAME, 0).getLong(Constants.SP_KEY_LAST_LAUNCH_TIME, 0L));
            } catch (Throwable th) {
                ALog.m78455e(TAG, "getLastActiveTime", th, new Object[0]);
            }
            ALog.m78454d(TAG, "getLastActiveTime", "result", lastActiveTime);
        }
        return lastActiveTime.longValue();
    }

    public static long getConnectTimeout(Context context) {
        if (ConnectTimeout == null) {
            try {
                ConnectTimeout = Integer.valueOf(APreferencesManager.getSharedPreferences(context, Constants.SP_FILE_NAME, 0).getInt("connect_timeout", 10000));
            } catch (Throwable th) {
                ALog.m78455e(TAG, "getConnectTimeout", th, new Object[0]);
            }
            ALog.m78454d(TAG, "getConnectTimeout", "result", ConnectTimeout);
        }
        return ConnectTimeout.intValue();
    }

    public static long getForeInterval(Context context) {
        long j;
        try {
            j = APreferencesManager.getSharedPreferences(context, Constants.SP_FILE_NAME, 0).getInt("fore_interval", SmartHeartbeatImpl.FOREGROUND_INTERVAL);
        } catch (Throwable th) {
            ALog.m78455e(TAG, "getForeInterval", th, new Object[0]);
            j = 45000;
        }
        ALog.m78454d(TAG, "getForeInterval", "result", Long.valueOf(j));
        return j;
    }

    public static String getConnectionServiceType(Context context) {
        String string = "0";
        try {
            string = APreferencesManager.getSharedPreferences(context, Constants.SP_FILE_NAME, 0).getString("connection_service_type", "0");
        } catch (Throwable th) {
            ALog.m78455e(TAG, "getConnectionServiceType", th, new Object[0]);
        }
        ALog.m78454d(TAG, "getConnectionServiceType", "type", string);
        return string;
    }

    public static List<String> getUpRetryServiceIds(Context context) {
        List<String> list = upRetryServiceIdList;
        if (list != null && list.size() > 0) {
            return upRetryServiceIdList;
        }
        String string = "";
        try {
            string = APreferencesManager.getSharedPreferences(context, Constants.SP_FILE_NAME, 0).getString("up_retry_ids", "");
            if (TextUtils.isEmpty(string) && ABAdapter.isFeatureOpened(Constants.C19354AB.KEY_UP_RETRY_IMPAAS)) {
                string = Constants.IMPAAS;
            }
            if (!TextUtils.isEmpty(string)) {
                List<String> listAsList = Arrays.asList(string.split(SymbolExpUtil.SYMBOL_COMMA));
                upRetryServiceIdList = listAsList;
                return listAsList;
            }
        } catch (Throwable th) {
            ALog.m78455e(TAG, "getUpRetryServiceIds", th, new Object[0]);
        }
        ALog.m78454d(TAG, "getUpRetryServiceIds", "ids", string);
        return null;
    }

    public static long getBackInterval(Context context) {
        long j;
        try {
            j = APreferencesManager.getSharedPreferences(context, Constants.SP_FILE_NAME, 0).getInt("back_interval", SmartHeartbeatImpl.BACKGROUND_INTERVAL);
        } catch (Throwable th) {
            ALog.m78455e(TAG, "getBackInterval", th, new Object[0]);
            j = 270000;
        }
        ALog.m78454d(TAG, "getBackInterval", "result", Long.valueOf(j));
        return j;
    }

    public static void saveEventCollectStrategy(Context context, String str) {
        try {
            eventCollectStrategy = str;
            SharedPreferences.Editor editorEdit = APreferencesManager.getSharedPreferences(context, Constants.SP_FILE_NAME, 0).edit();
            editorEdit.putString(Constants.KEY_EVENT_COLLECT_STRATEGY, str);
            editorEdit.apply();
        } catch (Throwable th) {
            ALog.m78455e(TAG, "saveEventCollectStrategy fail:", th, "strategy", str);
        }
    }

    public static String getEventCollectStrategy(Context context) {
        if (eventCollectStrategy == null) {
            try {
                eventCollectStrategy = APreferencesManager.getSharedPreferences(context, Constants.SP_FILE_NAME, 0).getString(Constants.KEY_EVENT_COLLECT_STRATEGY, "");
            } catch (Throwable th) {
                ALog.m78455e(TAG, "getEventCollectStrategy", th, new Object[0]);
                eventCollectStrategy = "";
            }
        }
        ALog.m78454d(TAG, "getEventCollectStrategy", "result", eventCollectStrategy);
        return eventCollectStrategy;
    }

    public static void saveStrategy(Context context, String str) {
        try {
            strategy = str;
            SharedPreferences.Editor editorEdit = APreferencesManager.getSharedPreferences(context, Constants.SP_FILE_NAME, 0).edit();
            editorEdit.putString("strategy", str);
            editorEdit.apply();
        } catch (Throwable th) {
            ALog.m78455e(TAG, "saveStrategy fail:", th, "strategy", str);
        }
    }

    public static String getStrategy(Context context) {
        if (strategy == null) {
            try {
                strategy = APreferencesManager.getSharedPreferences(context, Constants.SP_FILE_NAME, 0).getString("strategy", "[]");
            } catch (Throwable th) {
                ALog.m78455e(TAG, "getStrategy", th, new Object[0]);
                strategy = "[]";
            }
        }
        ALog.m78454d(TAG, "getStrategy", "result", strategy);
        return strategy;
    }

    public static void saveRegId(Context context, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            regId = str;
            SharedPreferences.Editor editorEdit = APreferencesManager.getSharedPreferences(context, Constants.SP_FILE_NAME, 4).edit();
            editorEdit.putString(Constants.SP_KEY_REG_ID, str);
            editorEdit.commit();
        } catch (Throwable th) {
            ALog.m78455e(TAG, "saveRegId fail:", th, "regId", str);
        }
    }

    public static void clearRegId(Context context) {
        try {
            SharedPreferences.Editor editorEdit = APreferencesManager.getSharedPreferences(context, Constants.SP_FILE_NAME, 0).edit();
            editorEdit.remove(Constants.SP_KEY_REG_ID);
            editorEdit.apply();
        } catch (Throwable th) {
            ALog.m78455e(TAG, "clearRegId fail:", th, "regId", regId);
        }
    }

    public static void resetRegIdByMain(String str) {
        regId = str;
    }

    public static String getRegId(Context context) {
        if (context == null) {
            context = ARanger.getContext();
        }
        if (TextUtils.isEmpty(regId)) {
            try {
                regId = APreferencesManager.getSharedPreferences(context, Constants.SP_FILE_NAME, 4).getString(Constants.SP_KEY_REG_ID, "");
            } catch (Throwable th) {
                ALog.m78455e(TAG, "getRegId", th, new Object[0]);
            }
            ALog.m78454d(TAG, "getRegId", "result", regId);
        }
        return regId;
    }

    public static boolean isRegIdNotExists(Context context) {
        return TextUtils.isEmpty(getRegId(context));
    }

    public static void saveLastActiveTime(Context context, long j) {
        try {
            lastActiveTime = Long.valueOf(j);
            SharedPreferences.Editor editorEdit = APreferencesManager.getSharedPreferences(context, Constants.SP_FILE_NAME, 0).edit();
            editorEdit.putLong(Constants.SP_KEY_LAST_LAUNCH_TIME, j);
            editorEdit.apply();
        } catch (Throwable th) {
            ALog.m78455e(TAG, "saveLastActiveTime fail:", th, "lastLaunchTime", Long.valueOf(j));
        }
    }

    public static boolean isRegIdSwitchEnableAndValid(Context context) {
        if (isRegIdSwitchEnable(context)) {
            return !isRegIdNotExists(context);
        }
        return false;
    }

    public static boolean isRegIdSwitchEnable(Context context) {
        if (context == null) {
            context = ARanger.getContext();
        }
        if (regIdSwitchEnable == null) {
            try {
                regIdSwitchEnable = Boolean.valueOf(getConfigFromSP(context, "regid_enable", AdapterUtilityImpl.isTaobao(context)));
            } catch (Throwable th) {
                ALog.m78455e(TAG, "isRegIdSwitchEnable", th, new Object[0]);
            }
            ALog.m78454d(TAG, "isRegIdSwitchEnable", "result", regIdSwitchEnable);
        }
        Boolean bool = regIdSwitchEnable;
        return bool != null && bool.booleanValue();
    }

    public static void resetChannelModeEnable() {
        ALog.m78456e(TAG, "resetChannelModeEnable", new Object[0]);
        resultOfGlobalChannel = Boolean.FALSE;
        saveConfigToSP(GlobalClientInfo.getContext(), "global_channel_enable", false);
        AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_CHANNEL_ENABLED, DXBindingXConstant.RESET, 0.0d);
    }

    public static boolean isChannelModeEnable() {
        if (UtilityImpl.isDualApp(GlobalClientInfo.getContext())) {
            return false;
        }
        if (resultOfGlobalChannel == null) {
            try {
                Boolean boolValueOf = Boolean.valueOf(getChannelEnabledImpl(GlobalClientInfo.getContext()));
                resultOfGlobalChannel = boolValueOf;
                ALog.m78456e(TAG, "isGlobalChannelEnable", "result", boolValueOf);
                AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_CHANNEL_ENABLED, "ch_" + resultOfGlobalChannel, 0.0d);
            } catch (Throwable th) {
                ALog.m78455e(TAG, "isGlobalChannelEnable", th, new Object[0]);
            }
        }
        Boolean bool = resultOfGlobalChannel;
        return bool != null && bool.booleanValue();
    }

    private static boolean getChannelEnabledImpl(Context context) {
        return Boolean.parseBoolean(SyncChannelSwitch.getOrSetValueInProcessLock(context, SyncChannelSwitch.FILE_SCS, String.valueOf(getConfigFromSP(context, "global_channel_enable", AdapterUtilityImpl.isTaobao(context)))));
    }

    public static boolean isForeBgStateInMessage() {
        boolean configFromSP = false;
        try {
            configFromSP = getConfigFromSP(GlobalClientInfo.getContext(), "fb_message_state_switch", false);
        } catch (Throwable th) {
            ALog.m78455e(TAG, "isForeBgStateInMessage", th, new Object[0]);
        }
        ALog.m78457i(TAG, "isForeBgStateInMessage", AtomString.ATOM_EXT_fixed, Boolean.valueOf(configFromSP));
        return configFromSP;
    }

    public static boolean normalChangesEnabled() {
        boolean configFromSP = true;
        try {
            configFromSP = getConfigFromSP(GlobalClientInfo.getContext(), "accs_normal_switch", true);
        } catch (Throwable th) {
            ALog.m78455e(TAG, "normalChangesEnabled", th, new Object[0]);
        }
        ALog.m78457i(TAG, "normalChangesEnabled", AgooConstants.MESSAGE_FLAG, Boolean.valueOf(configFromSP));
        return configFromSP;
    }

    public static boolean isConnAutoSwitch2Channel() {
        boolean configFromSP = false;
        try {
            configFromSP = getConfigFromSP(GlobalClientInfo.getContext(), "conn_auto_switch_channel", false);
        } catch (Throwable th) {
            ALog.m78455e(TAG, "isConnAutoSwitch2Channel", th, new Object[0]);
        }
        ALog.m78456e(TAG, "isConnAutoSwitch2Channel", "enabled", Boolean.valueOf(configFromSP));
        return configFromSP;
    }

    public static boolean isSendForeStateInHeartbeat() {
        boolean configFromSP = false;
        try {
            configFromSP = getConfigFromSP(GlobalClientInfo.getContext(), "send_fore_state_in_hb", false);
        } catch (Throwable th) {
            ALog.m78455e(TAG, "isSendForeStateInHeartbeat", th, new Object[0]);
        }
        ALog.m78456e(TAG, "isSendForeStateInHeartbeat", "enabled", Boolean.valueOf(configFromSP));
        return configFromSP;
    }

    public static boolean isAliasAlarmEnabled() {
        try {
            return getConfigFromSP(GlobalClientInfo.getContext(), "alias_alarm_switch", true);
        } catch (Throwable th) {
            ALog.m78455e(TAG, "isAliasAlarmEnabled", th, new Object[0]);
            return true;
        }
    }

    public static boolean isNativeAccsEnabledForWindvane() {
        boolean configFromSP = false;
        try {
            configFromSP = getConfigFromSP(GlobalClientInfo.getContext(), "native_accs_switch", false);
        } catch (Throwable th) {
            ALog.m78455e(TAG, "isNativeAccsEnabledForWindvane", th, new Object[0]);
        }
        ALog.m78456e(TAG, "isNativeAccsEnabledForWindvane", "enabled", Boolean.valueOf(configFromSP));
        return configFromSP;
    }

    public static boolean isSpdyConnectSleepEnable() {
        boolean configFromSP = false;
        try {
            configFromSP = getConfigFromSP(GlobalClientInfo.getContext(), "spdy_connect_sleep_enable", false);
        } catch (Throwable th) {
            ALog.m78455e(TAG, "isSpdyConnectSleepEnable", th, new Object[0]);
        }
        ALog.m78457i(TAG, "isSpdyConnectSleepEnable", "enable", Boolean.valueOf(configFromSP));
        return configFromSP;
    }

    private static boolean getConfigFromSP(Context context, String str, boolean z) {
        try {
            return APreferencesManager.getSharedPreferences(context, Constants.SP_FILE_NAME, 4).getBoolean(str, z);
        } catch (Exception e) {
            ALog.m78455e(TAG, "getConfigFromSP fail:", e, "key", str);
            return z;
        }
    }

    private static int getConfigFromSP(Context context, String str, int i) {
        try {
            return APreferencesManager.getSharedPreferences(context, Constants.SP_FILE_NAME, 4).getInt(str, i);
        } catch (Exception e) {
            ALog.m78455e(TAG, "getConfigFromSP fail:", e, "key", str);
            return i;
        }
    }

    private static String getConfigFromSP(Context context, String str, String str2) {
        try {
            return APreferencesManager.getSharedPreferences(context, Constants.SP_FILE_NAME, 4).getString(str, str2);
        } catch (Exception e) {
            ALog.m78455e(TAG, "getConfigFromSP fail:", e, "key", str);
            return str2;
        }
    }

    public static void saveConfigToSP(Context context, String str, boolean z) {
        try {
        } catch (Exception e) {
            ALog.m78455e(TAG, "saveConfigToSP fail:", e, "key", str, "value", Boolean.valueOf(z));
        }
        if (context == null) {
            ALog.m78456e(TAG, "saveTLogOffToSP context null", new Object[0]);
            return;
        }
        SharedPreferences.Editor editorEdit = APreferencesManager.getSharedPreferences(context, Constants.SP_FILE_NAME, 4).edit();
        editorEdit.putBoolean(str, z);
        editorEdit.apply();
        ALog.m78457i(TAG, "saveConfigToSP", "key", str, "value", Boolean.valueOf(z));
    }

    public static void saveConfigToSP(Context context, String str, int i) {
        try {
        } catch (Exception e) {
            ALog.m78455e(TAG, "saveConfigToSP fail:", e, "key", str, "value", Integer.valueOf(i));
        }
        if (context == null) {
            ALog.m78456e(TAG, "saveTLogOffToSP context null", new Object[0]);
            return;
        }
        SharedPreferences.Editor editorEdit = APreferencesManager.getSharedPreferences(context, Constants.SP_FILE_NAME, 4).edit();
        editorEdit.putInt(str, i);
        editorEdit.apply();
        ALog.m78457i(TAG, "saveConfigToSP", "key", str, "value", Integer.valueOf(i));
    }

    public static void saveConfigToSP(Context context, String str, String str2) {
        try {
        } catch (Exception e) {
            ALog.m78455e(TAG, "saveConfigToSP fail:", e, "key", str, "value", str2);
        }
        if (context == null) {
            ALog.m78456e(TAG, "saveTLogOffToSP context null", new Object[0]);
            return;
        }
        SharedPreferences.Editor editorEdit = APreferencesManager.getSharedPreferences(context, Constants.SP_FILE_NAME, 4).edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
        ALog.m78457i(TAG, "saveConfigToSP", "key", str, "value", str2);
    }

    private static void saveConfigsToSP(Context context, Map<String, Boolean> map) {
        SharedPreferences sharedPreferences;
        if (map != null) {
            try {
                if (map.size() == 0) {
                    return;
                }
                Boolean bool = map.get("asp_enable");
                if (bool != null && bool.booleanValue()) {
                    sharedPreferences = APreferencesManager.getSharedPreferences(context, Constants.SP_FILE_NAME, 4);
                } else {
                    sharedPreferences = context.getSharedPreferences(Constants.SP_FILE_NAME, 4);
                }
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                for (Map.Entry<String, Boolean> entry : map.entrySet()) {
                    editorEdit.putBoolean(entry.getKey(), entry.getValue().booleanValue());
                }
                editorEdit.apply();
            } catch (Exception e) {
                ALog.m78455e(TAG, "saveConfigsToSP fail:", e, "configs", map.toString());
            }
            ALog.m78457i(TAG, "saveConfigsToSP-accs", "configs", map.toString());
        }
    }

    public static void getConfigForAccs() {
        HashMap map = new HashMap();
        map.put("election_enable", Boolean.valueOf(getConfig("accs", "election_enable", String.valueOf(GlobalClientInfo.mSupprotElection))));
        map.put(Constants.SP_KEY_HB_SMART_ENABLE, Boolean.valueOf(getConfig("accs", HEARTBEAT_KEY, "true")));
        map.put("global_channel_enable", Boolean.valueOf(getConfig("accs", "global_channel_enable", AdapterUtilityImpl.isTaobao(GlobalClientInfo.getContext()) ? "true" : "false")));
        map.put("keep_alive_init_enable", Boolean.valueOf(getConfig("accs", "keep_alive_init_enable", "true")));
        map.put("spdy_connect_sleep_enable", Boolean.valueOf(getConfig("accs", "spdy_connect_sleep_enable", "false")));
        map.put(Constants.SP_CHANNEL_REGISTER_RECEIVER, Boolean.valueOf(getConfig("accs", CHANNEL_REGISTER_RECEIVER_KEY, "true")));
        map.put("channel_init_optimize_enable", Boolean.valueOf(getConfig("accs", "channel_init_optimize_enable", "true")));
        map.put("regid_enable", Boolean.valueOf(getConfig("accs", "regid_enable", AdapterUtilityImpl.isTaobao(GlobalClientInfo.getContext()) ? "true" : "false")));
        map.put("fb_message_state_switch", Boolean.valueOf(getConfig("accs", "fb_message_state_switch", "false")));
        map.put("accs_normal_switch", Boolean.valueOf(getConfig("accs", "accs_normal_switch", "true")));
        map.put("native_accs_switch", Boolean.valueOf(getConfig("accs", "native_accs_switch", "false")));
        map.put("alias_alarm_switch", Boolean.valueOf(getConfig("accs", "alias_alarm_switch", "true")));
        map.put("conn_auto_switch_channel", Boolean.valueOf(getConfig("accs", "conn_auto_switch_channel", "false")));
        map.put("send_fore_state_in_hb", Boolean.valueOf(getConfig("accs", "send_fore_state_in_hb", "false")));
        String config = getConfig("accs", "set_max_threads_enable", "false");
        map.put("set_max_threads_enable", Boolean.valueOf(config));
        if (!isRegIdSwitchEnable(GlobalClientInfo.getContext()) && Boolean.parseBoolean(config)) {
            clearRegId(GlobalClientInfo.getContext());
        }
        map.put("asp_enable", Boolean.valueOf(getConfig("accs", "asp_enable", "true")));
        saveConfigToSP(GlobalClientInfo.getContext(), "connection_service_type", getConfig("accs", "connection_service_type", "0"));
        saveConfigToSP(GlobalClientInfo.getContext(), "up_retry_ids", getConfig("accs", "up_retry_ids", ""));
        try {
            saveConfigToSP(GlobalClientInfo.getContext(), "connect_timeout", Integer.parseInt(getConfig("accs", "connect_timeout", String.valueOf(10000))));
        } catch (NumberFormatException unused) {
            saveConfigToSP(GlobalClientInfo.getContext(), "connect_timeout", 10000);
        }
        try {
            saveConfigToSP(GlobalClientInfo.getContext(), "fore_interval", Integer.parseInt(getConfig("accs", "fore_interval", String.valueOf(SmartHeartbeatImpl.FOREGROUND_INTERVAL))));
        } catch (NumberFormatException unused2) {
            saveConfigToSP(GlobalClientInfo.getContext(), "fore_interval", SmartHeartbeatImpl.FOREGROUND_INTERVAL);
        }
        try {
            saveConfigToSP(GlobalClientInfo.getContext(), "back_interval", Integer.parseInt(getConfig("accs", "back_interval", String.valueOf(SmartHeartbeatImpl.BACKGROUND_INTERVAL))));
        } catch (NumberFormatException unused3) {
            saveConfigToSP(GlobalClientInfo.getContext(), "back_interval", SmartHeartbeatImpl.BACKGROUND_INTERVAL);
        }
        saveConfigsToSP(GlobalClientInfo.getContext(), map);
        saveConfigToSP(GlobalClientInfo.getContext(), ChannelService.SUPPORT_FOREGROUND_VERSION_KEY, UtilityImpl.String2Int(getConfig("accs", ChannelService.SUPPORT_FOREGROUND_VERSION_KEY, String.valueOf(21))));
    }

    public static class OrangeListener implements OrangeConfigListenerV1 {
        @Override // com.taobao.orange.OrangeConfigListenerV1
        public void onConfigUpdate(String str, boolean z) {
            if (GlobalClientInfo.getContext() != null) {
                try {
                    ALog.m78457i(OrangeAdapter.TAG, "onConfigUpdate", "namespace", str);
                    if ("accs".equals(str)) {
                        OrangeAdapter.checkAccsEnabled();
                        OrangeAdapter.getConfigForAccs();
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    ALog.m78455e(OrangeAdapter.TAG, "onConfigUpdate", th, new Object[0]);
                    return;
                }
            }
            ALog.m78456e(OrangeAdapter.TAG, "onConfigUpdate context null", new Object[0]);
        }
    }

    public static void checkAccsEnabled() {
        if (isAccsEnabled()) {
            if (UtilityImpl.getFocusDisableStatus(GlobalClientInfo.getContext())) {
                ALog.m78457i(TAG, "force enable service", new Object[0]);
                ACCSManager.forceEnableService(GlobalClientInfo.getContext());
                return;
            }
            return;
        }
        ALog.m78456e(TAG, "force disable service", new Object[0]);
        ACCSManager.forceDisableService(GlobalClientInfo.getContext());
    }
}
