package com.taobao.tao.log.interceptor;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.fastjson.JSON;
import com.taobao.tao.log.TLogConfig;
import com.taobao.tao.log.TLogConstant;
import com.taobao.tao.log.TLogInitializer;

/* JADX INFO: loaded from: classes6.dex */
public class RealTimeLogManager {
    private static final String REAL_TIME_SP = "real_time_log";
    static final int RET_CONFIG_DISABLE = 2;
    static final int RET_CONFIG_EMPTY = 4;
    static final int RET_CONFIG_ENABLE = 1;
    static final int RET_CONFIG_INVALID = 5;
    static final int RET_FORBIDDEN = 3;
    static final int RET_INTERNAL_ERROR = 8;
    static final int RET_NET_LIMIT = 10;
    static final int RET_REBOOT_EXPIRE = 7;
    static final int RET_SERVER = 9;
    static final int RET_TIME_EXPIRE = 6;
    private static final String SP_CONFIG_KEY = "config";
    private static final String TAG = "RealTimeLogManager";
    private static boolean delayNotifyStatus = false;
    private static boolean isRunning = false;
    static int lastStatus;
    private static RealTimeLogWriteListener writeListener;

    public static void init(Context context) {
        if (!TLogConfig.isMainProcess()) {
            Log.w(TAG, "Only work in main process");
            return;
        }
        Log.d(TAG, "Init RealTimeLogManager");
        if (!RealTimeLogMessageManager.init(context)) {
            Log.e(TAG, "RealTimeMessageManager init failed!");
            return;
        }
        if (!isRealtimeEnable(context)) {
            Log.e(TAG, "Init, RealTimeLog is forbidden!");
            lastStatus = 3;
            deleteConfig(context);
            return;
        }
        String config = readConfig(context);
        Log.e(TAG, "Read RealTime Config from local: " + config);
        int config2 = setConfig(context, config, true);
        lastStatus = config2;
        if (config2 != 1) {
            if (config2 == 7) {
                delayNotifyStatus = true;
            }
            deleteConfig(context);
        }
    }

    public static synchronized int handleConfig(Context context, String configData) {
        if (!isRealtimeEnable(context)) {
            Log.e(TAG, "handleConfig, RealTimeLog is forbidden");
            stop(context, 3);
            return 3;
        }
        Log.e(TAG, "Receive RealTime Config from server: " + configData);
        int config = setConfig(context, configData, false);
        lastStatus = config;
        if (config != 1) {
            stop(context, config);
        }
        return config;
    }

    private static synchronized int setConfig(Context context, String configData, boolean isInit) {
        RealTimeLogConfig realTimeLogConfig;
        if (TextUtils.isEmpty(configData)) {
            Log.e(TAG, "The config is empty!");
            return 4;
        }
        try {
            realTimeLogConfig = (RealTimeLogConfig) JSON.parseObject(configData, RealTimeLogConfig.class);
        } catch (Exception e) {
            Log.e(TAG, "parse config exception!", e);
            realTimeLogConfig = null;
        }
        if (realTimeLogConfig == null) {
            return 5;
        }
        if (!realTimeLogConfig.enable) {
            Log.e(TAG, "The config is disable!");
            return 2;
        }
        if (TextUtils.isEmpty(realTimeLogConfig.token)) {
            Log.e(TAG, "The config token is empty!");
            return 5;
        }
        if (isInit && realTimeLogConfig.expireTime == -1) {
            Log.e(TAG, "The config only use once!");
            return 7;
        }
        if (realTimeLogConfig.expireTime != -1 && System.currentTimeMillis() > realTimeLogConfig.expireTime) {
            Log.e(TAG, "The config is expire!");
            return 6;
        }
        if (!start(context, realTimeLogConfig)) {
            Log.e(TAG, "start real time log failed!");
            return 8;
        }
        if (!isInit) {
            saveConfig(context, JSON.toJSONString(realTimeLogConfig));
        }
        return 1;
    }

    private static synchronized boolean start(Context context, RealTimeLogConfig config) {
        Log.d(TAG, "Start RealTimeLog with config: " + config.toString());
        ITLogRealTimeUploader realTimeUploader = TLogInitializer.getInstance().getRealTimeUploader();
        if (realTimeUploader == null) {
            Log.e(TAG, "logUploader is null");
            return false;
        }
        RealTimeLogWriteListener realTimeLogWriteListener = writeListener;
        if (realTimeLogWriteListener == null) {
            RealTimeLogWriteListener realTimeLogWriteListener2 = new RealTimeLogWriteListener(context.getApplicationContext(), config, realTimeUploader);
            writeListener = realTimeLogWriteListener2;
            realTimeLogWriteListener2.start();
        } else {
            realTimeLogWriteListener.updateConfig(config);
        }
        isRunning = true;
        return true;
    }

    public static synchronized void stop(Context context, int reason) {
        try {
            Log.d(TAG, "Stop RealTimeLog: " + reason);
            RealTimeLogWriteListener realTimeLogWriteListener = writeListener;
            if (realTimeLogWriteListener != null) {
                realTimeLogWriteListener.stop();
                writeListener = null;
            }
            lastStatus = reason;
            deleteConfig(context);
            if (isRunning) {
                isRunning = false;
                RealTimeLogMessageManager.sendRealTimeStop(reason);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private static void saveConfig(Context context, String configData) {
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences(REAL_TIME_SP, 0).edit();
            editorEdit.putString("config", configData);
            editorEdit.apply();
            Log.d(TAG, "Save RealTime Config to local.");
        } catch (Exception e) {
            Log.e(TAG, "SaveConfig exception", e);
        }
    }

    private static void deleteConfig(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(REAL_TIME_SP, 0);
            if (sharedPreferences.contains("config")) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.remove("config");
                editorEdit.apply();
                Log.d(TAG, "Delete RealTime Config from local.");
            }
        } catch (Exception e) {
            Log.e(TAG, "deleteConfig exception", e);
        }
    }

    private static String readConfig(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(REAL_TIME_SP, 0);
            if (sharedPreferences.contains("config")) {
                return sharedPreferences.getString("config", "");
            }
        } catch (Exception e) {
            Log.e(TAG, "readConfig exception", e);
        }
        return "";
    }

    private static boolean isRealtimeEnable(Context context) {
        return PreferenceManager.getDefaultSharedPreferences(context).getBoolean(TLogConstant.TLOG_REAL_TIME_ENABLE, TLogConfig.isRealTimeLogEnable());
    }

    public static void checkOnceConfig(Context context) {
        if (delayNotifyStatus) {
            Log.d(TAG, "checkOnceConfig");
            RealTimeLogMessageManager.sendStatus();
            delayNotifyStatus = false;
        }
    }
}
