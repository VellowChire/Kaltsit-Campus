package com.taobao.tlog.adapter;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import com.taobao.orange.OrangeConfig;
import com.taobao.orange.OrangeConfigListener;
import com.taobao.tao.log.LogLevel;
import com.taobao.tao.log.TLogConstant;
import com.taobao.tao.log.TLogController;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.TLogUtils;
import com.taobao.tao.log.utils.TLogFileManager;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class TLogConfigSwitchReceiver {
    public static final String REMOTE_DEBUGER_ANDROID = "remote_debug";
    public static final String REMOTE_TLOG_CONFIG = "tlog_switch";
    private static final String TAG = "TLogConfigReceiver";

    public static void init(final Context context) {
        OrangeConfig.getInstance().registerListener(new String[]{REMOTE_DEBUGER_ANDROID, "tlog_switch"}, new OrangeConfigListener() { // from class: com.taobao.tlog.adapter.TLogConfigSwitchReceiver.1
            @Override // com.taobao.orange.OrangeConfigListener
            public void onConfigUpdate(String str) {
                String str2;
                Log.i(TLogConfigSwitchReceiver.TAG, "TLogConfigSwitchReceiver onConfigUpdate " + str);
                Map<String, String> configs = OrangeConfig.getInstance().getConfigs(str);
                if (configs != null) {
                    SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(context).edit();
                    if (TLogConfigSwitchReceiver.REMOTE_DEBUGER_ANDROID.equals(str)) {
                        String str3 = configs.get(TLogConstant.REMOTE_DEBUGER_LOG_DESTROY);
                        String str4 = configs.get("tlog_switch");
                        String str5 = configs.get(TLogConstant.REMOTE_DEBUGER_LOG_LEVEL);
                        String str6 = configs.get(TLogConstant.REMOTE_DEBUGER_LOG_MODULE);
                        String str7 = configs.get("tlog_start_up_sampling");
                        if (TLogController.getInstance() == null) {
                            return;
                        }
                        Log.e(TLogConfigSwitchReceiver.TAG, "tlogDestroy is: " + str3 + "tlogSwitch is : " + str4 + "  tlogLevel is : " + str5 + "  tlogModule is : " + str6);
                        if (!TextUtils.isEmpty(str3) && "true".equals(str3)) {
                            Log.e(TLogConfigSwitchReceiver.TAG, "destroy tlog");
                            TLogController.getInstance().closeLog();
                            TLogUtils.cleanDir(TLogFileManager.getLogFileDir());
                            editorEdit.putBoolean(TLogConstant.REMOTE_DEBUGER_LOG_DESTROY, true).apply();
                            return;
                        }
                        editorEdit.putBoolean(TLogConstant.REMOTE_DEBUGER_LOG_DESTROY, false);
                        if (!TextUtils.isEmpty(str4) && "false".equals(str4)) {
                            Log.e(TLogConfigSwitchReceiver.TAG, "switch tlog function");
                            TLogController.getInstance().closeLog();
                            editorEdit.putBoolean("tlog_switch", false);
                        } else {
                            editorEdit.putBoolean("tlog_switch", true);
                        }
                        if (!TextUtils.isEmpty(str5)) {
                            Log.e(TLogConfigSwitchReceiver.TAG, "change tlog level : " + str5);
                            LogLevel logLevelConvertLogLevel = TLogUtils.convertLogLevel(str5);
                            editorEdit.putString(TLogConstant.REMOTE_DEBUGER_LOG_LEVEL, str5);
                            TLogController.getInstance().setLogLevel(logLevelConvertLogLevel);
                        }
                        if (!TextUtils.isEmpty(str6)) {
                            Log.e(TLogConfigSwitchReceiver.TAG, "tlog model : " + str6);
                            if (TLogConstant.TLOG_MODULE_OFF.equals(str6)) {
                                TLogController.getInstance().cleanModuleFilter();
                                editorEdit.remove(TLogConstant.REMOTE_DEBUGER_LOG_MODULE);
                            } else {
                                Map<String, LogLevel> mapMakeModule = TLogUtils.makeModule(str6);
                                if (mapMakeModule != null && mapMakeModule.size() > 0) {
                                    TLogController.getInstance().addModuleFilter(mapMakeModule);
                                    editorEdit.putString(TLogConstant.REMOTE_DEBUGER_LOG_MODULE, str6);
                                }
                            }
                        }
                        if (!TextUtils.isEmpty(str7)) {
                            Log.e(TLogConfigSwitchReceiver.TAG, "change tlog start up sampling : " + str7);
                            try {
                                TLogInitializer.getInstance().startUpSampling(Integer.valueOf(Integer.parseInt(str7)));
                            } catch (NumberFormatException e) {
                                e.printStackTrace();
                            } catch (Throwable th) {
                                th.printStackTrace();
                            }
                        }
                        editorEdit.apply();
                        return;
                    }
                    if ("tlog_switch".equals(str)) {
                        String str8 = configs.get(TLogConstant.TLOG_CONFIG_LOG_FILE_SIZE);
                        if (!TextUtils.isEmpty(str8)) {
                            try {
                                editorEdit.putLong(TLogConstant.TLOG_CONFIG_LOG_FILE_SIZE, Long.parseLong(str8));
                            } catch (Throwable th2) {
                                th2.printStackTrace();
                            }
                        }
                        String str9 = configs.get(TLogConstant.TLOG_FILE_VERSION);
                        if (!TextUtils.isEmpty(str9)) {
                            try {
                                editorEdit.putInt(TLogConstant.TLOG_FILE_VERSION, Integer.parseInt(str9));
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                        String str10 = configs.get(TLogConstant.TLOG_STATISTICS_SAMPLE);
                        if (!TextUtils.isEmpty(str10)) {
                            try {
                                editorEdit.putInt(TLogConstant.TLOG_STATISTICS_SAMPLE, Integer.parseInt(str10));
                            } catch (Throwable th3) {
                                th3.printStackTrace();
                            }
                        }
                        String str11 = configs.get("tlog_file_statistics_day");
                        if (!TextUtils.isEmpty(str11)) {
                            try {
                                editorEdit.putInt("tlog_file_statistics_day", Integer.parseInt(str11));
                            } catch (Throwable th4) {
                                th4.printStackTrace();
                            }
                        }
                        String str12 = configs.get(TLogConstant.TLOG_FILE_STATISTICS_SAMPLE);
                        if (!TextUtils.isEmpty(str12)) {
                            try {
                                editorEdit.putInt(TLogConstant.TLOG_FILE_STATISTICS_SAMPLE, Integer.parseInt(str12));
                            } catch (Throwable th5) {
                                th5.printStackTrace();
                            }
                        }
                        String str13 = configs.get(TLogConstant.TLOG_BUFFER_SIZE);
                        if (!TextUtils.isEmpty(str13)) {
                            try {
                                editorEdit.putLong(TLogConstant.TLOG_BUFFER_SIZE, Long.parseLong(str13));
                            } catch (Throwable th6) {
                                th6.printStackTrace();
                            }
                        }
                        String str14 = configs.get(TLogConstant.TLOG_SCAN_UPLOAD);
                        if (!TextUtils.isEmpty(str14)) {
                            editorEdit.putBoolean(TLogConstant.TLOG_SCAN_UPLOAD, "true".equals(str14));
                        }
                        String str15 = configs.get(TLogConstant.TLOG_MULTI_PROCESS_NOTIFY);
                        if (!TextUtils.isEmpty(str15)) {
                            editorEdit.putBoolean(TLogConstant.TLOG_MULTI_PROCESS_NOTIFY, "true".equals(str15));
                        }
                        String str16 = configs.get(TLogUdfUploaderManager.TLOG_UDF_SWITCH);
                        if (!TextUtils.isEmpty(str16)) {
                            editorEdit.putBoolean(TLogUdfUploaderManager.TLOG_UDF_SWITCH, "true".equals(str16));
                        }
                        String str17 = configs.get(TLogConstant.TLOG_USE_ZSTD);
                        if (!TextUtils.isEmpty(str17)) {
                            editorEdit.putBoolean(TLogConstant.TLOG_USE_ZSTD, "true".equals(str17));
                        }
                        String str18 = configs.get(TLogConstant.TLOG_INTERCEPT_ENABLE);
                        if (!TextUtils.isEmpty(str18)) {
                            str2 = TLogConfigSwitchReceiver.TAG;
                            editorEdit.putBoolean(TLogConstant.TLOG_INTERCEPT_ENABLE, "true".equals(str18));
                        } else {
                            str2 = TLogConfigSwitchReceiver.TAG;
                            editorEdit.remove(TLogConstant.TLOG_INTERCEPT_ENABLE);
                        }
                        String str19 = configs.get(TLogConstant.TLOG_REAL_TIME_ENABLE);
                        if (!TextUtils.isEmpty(str19)) {
                            editorEdit.putBoolean(TLogConstant.TLOG_REAL_TIME_ENABLE, "true".equals(str19));
                        } else {
                            editorEdit.remove(TLogConstant.TLOG_REAL_TIME_ENABLE);
                        }
                        String str20 = configs.get(TLogConstant.TLOG_SLICE_CONFIG);
                        if (!TextUtils.isEmpty(str20)) {
                            editorEdit.putString(TLogConstant.TLOG_SLICE_CONFIG, str20);
                        } else {
                            editorEdit.remove(TLogConstant.TLOG_SLICE_CONFIG);
                        }
                        editorEdit.apply();
                        Log.e(str2, String.format("[orange]tlog_switch: fileVersion=%s, tlogMaxSize=%s, utSampleRate=%s, fileStatisticsDays=%s, fileStatisticsRate=%s, bufferSize=%s, scanUpload=%s, multiProcessNotify=%s, udfSwitch=%s, useZstd=%s, realtimeEnable=%s, interceptEnable=%s, sliceConfig=%s", str9, str8, str10, str11, str12, str13, str14, str15, str16, str17, str19, str18, str20));
                        return;
                    }
                    return;
                }
                Log.i(TLogConfigSwitchReceiver.TAG, "TLogConfigSwitchReceiver --> the config is null!");
            }
        });
    }
}
