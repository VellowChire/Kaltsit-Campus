package android.taobao.windvane.jsbridge.api;

import android.app.Application;
import android.content.ContextWrapper;
import android.os.Build;
import android.taobao.windvane.config.GlobalConfig;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.jsbridge.utils.DeviceInfo;
import android.taobao.windvane.jsbridge.utils.YearClass;
import android.taobao.windvane.util.TaoLog;
import com.taobao.application.common.ApmManager;
import com.taobao.application.common.IAppPreferences;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.taobao.wireless.security.sdk.SecurityGuardManager;

/* JADX INFO: loaded from: classes.dex */
public class WVNativeDetector extends WVApiPlugin {
    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if ("getDeviceYear".equals(str)) {
            detectYearClass(str2, wVCallBackContext);
            return true;
        }
        if ("getCurrentUsage".equals(str)) {
            getCurrentUsage(str2, wVCallBackContext);
            return true;
        }
        if ("getModelInfo".equals(str)) {
            getModelInfo(wVCallBackContext, str2);
            return true;
        }
        if ("isSimulator".equals(str)) {
            isSimulator(str2, wVCallBackContext);
            return true;
        }
        if (!"getPerformanceInfo".equals(str)) {
            return false;
        }
        getPerformanceInfo(str2, wVCallBackContext);
        return true;
    }

    public final void detectYearClass(String str, WVCallBackContext wVCallBackContext) {
        int i = YearClass.get(this.mContext);
        if (i == -1) {
            wVCallBackContext.error();
            return;
        }
        WVResult wVResult = new WVResult();
        wVResult.addData("deviceYear", Integer.toString(i));
        wVCallBackContext.success(wVResult);
    }

    public void getModelInfo(WVCallBackContext wVCallBackContext, String str) {
        WVResult wVResult = new WVResult();
        wVResult.addData("model", Build.MODEL);
        wVResult.addData("brand", Build.BRAND);
        wVCallBackContext.success(wVResult);
    }

    public final void getCurrentUsage(String str, WVCallBackContext wVCallBackContext) {
        WVResult wVResult = new WVResult();
        Application application = GlobalConfig.context;
        if (application == null) {
            wVCallBackContext.error();
            return;
        }
        float totalMemory = DeviceInfo.getTotalMemory(application) / 1048576;
        float freeMemorySize = totalMemory - (DeviceInfo.getFreeMemorySize(GlobalConfig.context) / 1048576);
        wVResult.addData("cpuUsage", Float.toString(DeviceInfo.getProcessCpuRate()));
        wVResult.addData("memoryUsage", Float.toString(freeMemorySize / totalMemory));
        wVResult.addData("totalMemory", Float.toString(totalMemory));
        wVResult.addData("usedMemory", Float.toString(freeMemorySize));
        wVCallBackContext.success(wVResult);
    }

    public final void isSimulator(String str, WVCallBackContext wVCallBackContext) {
        WVResult wVResult = new WVResult();
        try {
            boolean zIsSimulator = SecurityGuardManager.getInstance(new ContextWrapper(this.mContext)).getSimulatorDetectComp().isSimulator();
            TaoLog.m22i("WVNativeDetector", "Current phone is simulator: " + zIsSimulator);
            wVResult.addData("isSimulator", Boolean.valueOf(zIsSimulator));
            wVCallBackContext.success(wVResult);
        } catch (Throwable th) {
            wVResult.addData(TLogEventConst.PARAM_ERR_MSG, th.getMessage());
            wVCallBackContext.error(wVResult);
        }
    }

    public final void getPerformanceInfo(String str, WVCallBackContext wVCallBackContext) {
        WVResult wVResult = new WVResult();
        try {
            IAppPreferences appPreferences = ApmManager.getAppPreferences();
            int i = appPreferences.getInt("deviceScore", -1);
            int i2 = appPreferences.getInt("cpuScore", -1);
            int i3 = appPreferences.getInt("memScore", -1);
            wVResult.addData("deviceScore", Integer.valueOf(i));
            wVResult.addData("cpuScore", Integer.valueOf(i2));
            wVResult.addData("memScore", Integer.valueOf(i3));
            wVCallBackContext.success(wVResult);
        } catch (Throwable th) {
            wVResult.addData(TLogEventConst.PARAM_ERR_MSG, th.getMessage());
            wVCallBackContext.error(wVResult);
        }
    }
}
