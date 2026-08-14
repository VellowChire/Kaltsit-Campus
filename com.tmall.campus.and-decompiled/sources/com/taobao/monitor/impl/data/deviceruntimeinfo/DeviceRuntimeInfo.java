package com.taobao.monitor.impl.data.deviceruntimeinfo;

import android.content.Intent;
import android.os.BatteryManager;
import android.os.Debug;
import com.nirvana.tools.logger.cache.p1216db.DBHelpTool;
import com.p1574uc.crashsdk.export.LogType;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.impl.util.BatteryCanaryUtil;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class DeviceRuntimeInfo {
    public static BatteryManager batteryManager;
    public static int lastPlugged;

    public static JSONObject getSnapshot(boolean z, long j) {
        JSONObject jSONObject = new JSONObject();
        try {
            Runtime runtime = Runtime.getRuntime();
            long j2 = runtime.totalMemory() >> 20;
            long jFreeMemory = runtime.freeMemory() >> 20;
            jSONObject.put(LogType.JAVA_TYPE, j2 - jFreeMemory);
            jSONObject.put("dalvikFree", jFreeMemory);
            long nativeHeapSize = Debug.getNativeHeapSize() >> 20;
            long nativeHeapAllocatedSize = Debug.getNativeHeapAllocatedSize() >> 20;
            jSONObject.put("nativeHeapSize", nativeHeapSize);
            jSONObject.put("nativeHeapAllocatedSize", nativeHeapAllocatedSize);
            if (batteryManager == null) {
                batteryManager = (BatteryManager) Global.instance().context().getSystemService("batterymanager");
            }
            jSONObject.put("chargeCounter", batteryManager.getLongProperty(1));
            if (DynamicConstants.needPagePss) {
                jSONObject.put("pss", Debug.getPss() >> 10);
            }
            jSONObject.put("time", j);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (z) {
            try {
                Intent batteryIntentImmediately = BatteryCanaryUtil.getBatteryIntentImmediately(Global.instance().context());
                if (batteryIntentImmediately != null) {
                    jSONObject.put("batteryTemp", batteryIntentImmediately.getIntExtra("temperature", -1) / 10.0f);
                    int intExtra = batteryIntentImmediately.getIntExtra(DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL, 0);
                    int intExtra2 = batteryIntentImmediately.getIntExtra("scale", 100);
                    if (intExtra2 > 0) {
                        jSONObject.put("batteryPct", (intExtra * 100) / intExtra2);
                    }
                    lastPlugged = batteryIntentImmediately.getIntExtra("plugged", 0);
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        return jSONObject;
    }
}
