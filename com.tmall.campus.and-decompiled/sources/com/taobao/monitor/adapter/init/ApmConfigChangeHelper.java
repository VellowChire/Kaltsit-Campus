package com.taobao.monitor.adapter.init;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.logger.DataLoggerUtils;
import com.taobao.monitor.performance.common.ParseUtil;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes6.dex */
public class ApmConfigChangeHelper {
    public static void updateConfig(Map<String, String> map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        try {
            float fNextFloat = new Random(System.currentTimeMillis()).nextFloat();
            SharedPreferences.Editor editorEdit = Global.instance().getSp().edit();
            setOrangeSampleSwitcher(map, fNextFloat, editorEdit, "network_sample", DynamicConstants.needUpdateData);
            setOrangeSampleSwitcher(map, fNextFloat, editorEdit, "next_launch_upload_sample", DynamicConstants.needNextLaunchUpload);
            setOrangeSampleSwitcher(map, fNextFloat, editorEdit, "battery_canary_sample", DynamicConstants.needBatteryCanary);
            setOrangeSampleSwitcher(map, fNextFloat, editorEdit, "filtered_page_tag_sample", DynamicConstants.needFilteredPageTag);
            setOrangeSampleSwitcher(map, fNextFloat, editorEdit, "windvane_h5_sample", DynamicConstants.needWindVaneH5);
            setOrangeSampleSwitcher(map, fNextFloat, editorEdit, "windvane_uc_t2_sample", DynamicConstants.needWindVaneUCT2);
            setOrangeSampleSwitcher(map, fNextFloat, editorEdit, "looper_observer_sample", DynamicConstants.needLooperObserver);
            setOrangeSampleSwitcher(map, fNextFloat, editorEdit, "launcher_sample", DynamicConstants.needLauncher);
            setOrangeSampleSwitcher(map, fNextFloat, editorEdit, "network_processor_sample", DynamicConstants.needNetwork);
            setOrangeSampleSwitcher(map, fNextFloat, editorEdit, "image_processor_sample", DynamicConstants.needImage);
            setOrangeSampleSwitcher(map, fNextFloat, editorEdit, "need_runtime_info", DynamicConstants.runtimeFlag);
            setOrangeSwitcher(map, editorEdit, "need_wx_runtime_info", DynamicConstants.needWxEndRuntimeInfo);
            setOrangeSwitcher(map, editorEdit, "close_sample_on_grey", DynamicConstants.closeSampleOnGrey);
            setOrangeSwitcher(map, editorEdit, "need_page_pss", DynamicConstants.needPagePss);
            setOrangeString(map, editorEdit, "special_page_sample");
            setOrangeString(map, editorEdit, "subtask_sample");
            editorEdit.apply();
        } catch (Throwable th) {
            DataLoggerUtils.log("ApmConfigChaneHelper", th);
        }
    }

    public static void setOrangeString(Map<String, String> map, SharedPreferences.Editor editor, String str) {
        editor.putString(str, map.get(str));
    }

    public static void setOrangeSampleSwitcher(Map<String, String> map, float f, SharedPreferences.Editor editor, String str, boolean z) {
        editor.putBoolean(str, f < ParseUtil.parseFloat(map.get(str), z ? 1.0f : 0.0f));
    }

    public static void setOrangeSwitcher(Map<String, String> map, SharedPreferences.Editor editor, String str, boolean z) {
        String str2 = map.get(str);
        if (!TextUtils.isEmpty(str2)) {
            z = "true".equals(str2);
        }
        editor.putBoolean(str, z);
    }
}
