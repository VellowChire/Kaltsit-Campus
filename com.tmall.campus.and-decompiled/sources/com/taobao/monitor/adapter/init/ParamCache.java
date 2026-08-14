package com.taobao.monitor.adapter.init;

import android.app.Application;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.kuaishou.weapon.p887p0.C13009t;
import com.taobao.android.ab.api.ABGlobal;
import com.taobao.android.speed.TBSpeed;
import com.taobao.android.weex_ability.modules.WXAPMModule;
import com.taobao.application.common.impl.AppPreferencesImpl;
import com.taobao.monitor.ProcedureGlobal;
import com.taobao.monitor.adapter.common.TBAPMConstants;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.impl.common.config.SamplingConfig;
import com.taobao.monitor.logger.DataLoggerUtils;
import io.noties.markwon.image.file.FileSchemeHandler;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Map;
import java.util.Random;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class ParamCache {
    public static void load(Application application) {
        initApmAb(application);
        SharedPreferences sp = Global.instance().getSp();
        initSwitch(sp);
        initRealtimeTraceId(sp);
    }

    public static void initApmAb(Application application) {
        if (TBAPMConstants.needApmSpeed) {
            AppPreferencesImpl.instance().putBoolean("isApmSpeed", TBSpeed.isSpeedEdition(application, WXAPMModule.NAME));
        }
    }

    public static void initSwitch(SharedPreferences sharedPreferences) {
        DynamicConstants.needUpdateData = sharedPreferences.getBoolean("network_sample", DynamicConstants.needUpdateData);
        DynamicConstants.needNextLaunchUpload = sharedPreferences.getBoolean("next_launch_upload_sample", DynamicConstants.needNextLaunchUpload);
        DynamicConstants.needWxEndRuntimeInfo = sharedPreferences.getBoolean("need_wx_runtime_info", DynamicConstants.needWxEndRuntimeInfo);
        DynamicConstants.needBatteryCanary = sharedPreferences.getBoolean("battery_canary_sample", DynamicConstants.needBatteryCanary);
        DynamicConstants.needFilteredPageTag = sharedPreferences.getBoolean("filtered_page_tag_sample", DynamicConstants.needFilteredPageTag);
        DynamicConstants.closeSampleOnGrey = sharedPreferences.getBoolean("close_sample_on_grey", DynamicConstants.closeSampleOnGrey);
        DynamicConstants.needWindVaneH5 = sharedPreferences.getBoolean("windvane_h5_sample", DynamicConstants.needWindVaneH5);
        DynamicConstants.needWindVaneUCT2 = sharedPreferences.getBoolean("windvane_uc_t2_sample", DynamicConstants.needWindVaneUCT2);
        DynamicConstants.needLooperObserver = sharedPreferences.getBoolean("looper_observer_sample", DynamicConstants.needLooperObserver);
        DynamicConstants.needPagePss = sharedPreferences.getBoolean("need_page_pss", DynamicConstants.needPagePss);
        DynamicConstants.useNewStandard = ABGlobal.isFeatureOpened(Global.instance().context(), "APMUseNewStandard");
        DynamicConstants.needWeex = new Random().nextInt(10) == 0 || new File("/data/local/tmp/.apm/.needWeex").exists();
        DynamicConstants.needLauncher = sharedPreferences.getBoolean("launcher_sample", DynamicConstants.needLauncher);
        DynamicConstants.needNetwork = sharedPreferences.getBoolean("network_processor_sample", DynamicConstants.needNetwork);
        DynamicConstants.needImage = sharedPreferences.getBoolean("image_processor_sample", DynamicConstants.needImage);
        DynamicConstants.runtimeFlag = sharedPreferences.getBoolean("need_runtime_info", DynamicConstants.runtimeFlag);
        SamplingConfig.initSpecialSamplePage(sharedPreferences.getString("special_page_sample", ""));
        ProcedureGlobal.instance().setSubTaskSample(sharedPreferences.getString("subtask_sample", ""));
        logApmConfig(sharedPreferences.getAll());
    }

    public static void logApmConfig(Map<String, ?> map) {
        String string;
        try {
            string = new JSONObject((Map<?, ?>) map).toString();
        } catch (Exception unused) {
            string = "";
        }
        DataLoggerUtils.log("ParamCache", "apmConfig", string);
    }

    public static void initRealtimeTraceId(SharedPreferences sharedPreferences) {
        TBAPMConstants.sRealtimeTraceId = sharedPreferences.getString("realtime_display_trace_id", "");
        long j = sharedPreferences.getLong("realtime_trace_valid_time", -1L);
        TBAPMConstants.sRealtimeTraceIdSource = "scan";
        if (j > 0 && System.currentTimeMillis() >= j) {
            TBAPMConstants.sRealtimeTraceId = "";
            TBAPMConstants.sRealtimeTraceIdSource = "";
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.remove("realtime_display_trace_id");
            editorEdit.remove("realtime_trace_valid_time");
            editorEdit.apply();
        }
        if (TextUtils.isEmpty(TBAPMConstants.sRealtimeTraceId) && new File("/data/local/tmp/.apm/.traceId").exists()) {
            TBAPMConstants.sRealtimeTraceId = getStrFromFile("/data/local/tmp/.apm/.traceId");
            TBAPMConstants.sRealtimeTraceIdSource = FileSchemeHandler.SCHEME;
        }
        if (TextUtils.isEmpty(TBAPMConstants.sRealtimeTraceId)) {
            return;
        }
        TBAPMConstants.needOrange = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0035 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String getStrFromFile(String str) throws Throwable {
        RandomAccessFile randomAccessFile;
        File file = new File(str);
        ?? Exists = file.exists();
        RandomAccessFile randomAccessFile2 = 0;
        try {
            if (Exists == 0) {
                return null;
            }
            try {
                randomAccessFile = new RandomAccessFile(file, C13009t.f54750k);
                try {
                    String line = randomAccessFile.readLine();
                    try {
                        randomAccessFile.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    return line;
                } catch (IOException e2) {
                    e = e2;
                    e.printStackTrace();
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                    }
                    return null;
                } catch (NumberFormatException e4) {
                    e = e4;
                    e.printStackTrace();
                    if (randomAccessFile != null) {
                    }
                    return null;
                }
            } catch (IOException e5) {
                e = e5;
                randomAccessFile = null;
                e.printStackTrace();
                if (randomAccessFile != null) {
                }
                return null;
            } catch (NumberFormatException e6) {
                e = e6;
                randomAccessFile = null;
                e.printStackTrace();
                if (randomAccessFile != null) {
                }
                return null;
            } catch (Throwable th) {
                th = th;
                if (randomAccessFile2 != 0) {
                    try {
                        randomAccessFile2.close();
                    } catch (IOException e7) {
                        e7.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile2 = Exists;
        }
    }
}
