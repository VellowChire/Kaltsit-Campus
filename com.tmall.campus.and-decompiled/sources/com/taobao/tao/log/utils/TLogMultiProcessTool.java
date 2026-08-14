package com.taobao.tao.log.utils;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Process;
import android.preference.PreferenceManager;
import android.util.Log;
import com.taobao.tao.log.LogLevel;
import com.taobao.tao.log.TLogConstant;
import com.taobao.tao.log.TLogInitializer;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public class TLogMultiProcessTool {
    public static final String ACTION_CHANGE_LOG_LEVEL = "com.taobao.tao.log.change.loglevel";
    public static final String ACTION_CHANGE_MODULE_LEVEL = "com.taobao.tao.log.change.modulelevel";
    public static final String ACTION_FLUSH = "com.taobao.tao.log.flush";
    public static final String PARAM_LOG_LEVEL = "tlog_log_level";
    public static final String PARAM_MODULE_LEVEL = "tlog_module_level";
    public static final String PARAM_PID = "tlog_pid";
    private static final String TAG = "TLogProcessTool";
    private static TLogMultiProcessReceiver tlogReceiver = new TLogMultiProcessReceiver();
    private static AtomicBoolean isRegister = new AtomicBoolean(false);

    public static void registerMultiProcessReceiver(Context context) {
        if (!isEnable(context) || isRegister.get()) {
            return;
        }
        Log.d(TAG, "Register Multi Process Receiver");
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(ACTION_FLUSH);
        intentFilter.addAction(ACTION_CHANGE_LOG_LEVEL);
        intentFilter.addAction(ACTION_CHANGE_MODULE_LEVEL);
        if (Build.VERSION.SDK_INT > 33) {
            context.registerReceiver(tlogReceiver, intentFilter, 4);
        } else {
            context.registerReceiver(tlogReceiver, intentFilter);
        }
        isRegister.set(true);
    }

    public static void unregisterMultiProcessReceiver(Context context) {
        if (isRegister.get()) {
            context.unregisterReceiver(tlogReceiver);
            isRegister.set(false);
        }
    }

    public static void notifyProcessFlushLog() {
        Log.d(TAG, "TLog MultiProcess Notify FlushLog");
        sendNotify(new Intent(ACTION_FLUSH));
    }

    public static void notifyProcessChangeLogLevel(LogLevel logLevel) {
        Log.d(TAG, "TLog MultiProcess Notify ChangeLogLevel");
        Intent intent = new Intent(ACTION_CHANGE_LOG_LEVEL);
        intent.putExtra(PARAM_LOG_LEVEL, logLevel);
        sendNotify(intent);
    }

    public static void notifyProcessChangeModuleLevel(String module) {
        Log.d(TAG, "TLog MultiProcess Notify ChangeModuleLevel");
        Intent intent = new Intent(ACTION_CHANGE_MODULE_LEVEL);
        intent.putExtra(PARAM_MODULE_LEVEL, module);
        sendNotify(intent);
    }

    private static void sendNotify(Intent intent) {
        Context context = TLogInitializer.getInstance().getContext();
        if (context == null || intent == null || !isEnable(context)) {
            return;
        }
        intent.putExtra(PARAM_PID, Process.myPid());
        intent.setPackage(context.getPackageName());
        context.sendBroadcast(intent);
    }

    public static boolean isEnable(Context context) {
        boolean z;
        try {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
            z = true;
            if (defaultSharedPreferences.contains(TLogConstant.TLOG_MULTI_PROCESS_NOTIFY)) {
                z = defaultSharedPreferences.getBoolean(TLogConstant.TLOG_MULTI_PROCESS_NOTIFY, true);
            }
        } catch (Exception e) {
            e.printStackTrace();
            z = false;
        }
        if (!z) {
            Log.d(TAG, "TLog MultiProcess Notify is disable");
        }
        return z;
    }
}
