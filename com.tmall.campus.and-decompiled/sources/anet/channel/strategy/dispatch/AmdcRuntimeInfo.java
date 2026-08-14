package anet.channel.strategy.dispatch;

import android.content.Context;
import android.text.TextUtils;
import anet.channel.util.ALog;
import com.nirvana.tools.logger.cache.p1216db.DBHelpTool;
import com.taobao.accs.common.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class AmdcRuntimeInfo {
    public static volatile int amdcLimitLevel = 0;
    public static volatile long amdcLimitTime = 0;
    public static volatile String appChannel = null;
    public static volatile String appName = null;
    public static volatile String appVersion = null;
    public static volatile Context context = null;
    public static volatile List<String> controlList = null;
    public static volatile int controlMode = 0;
    public static IAmdcSign iSign = null;
    public static Map<String, String> params = null;
    public static volatile boolean updateModeEnable = false;

    public static void updateAmdcLimit(int i, int i2) {
        ALog.m357i("awcn.AmdcRuntimeInfo", "set amdc limit", null, DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL, Integer.valueOf(i), "time", Integer.valueOf(i2));
        if (i < 0 || i > 3) {
            return;
        }
        amdcLimitLevel = i;
        amdcLimitTime = System.currentTimeMillis() + (((long) i2) * 1000);
    }

    public static int getAmdcLimitLevel() {
        if (amdcLimitLevel > 0 && System.currentTimeMillis() - amdcLimitTime > 0) {
            amdcLimitTime = 0L;
            amdcLimitLevel = 0;
        }
        return amdcLimitLevel;
    }

    public static void setContext(Context context2) {
        context = context2;
    }

    public static void setSign(IAmdcSign iAmdcSign) {
        ALog.m356e("awcn.AmdcRuntimeInfo", "amdc set sign！1", null, new Object[0]);
        iSign = iAmdcSign;
    }

    public static IAmdcSign getSign() {
        return iSign;
    }

    public static void setAppInfo(String str, String str2, String str3) {
        appName = str;
        appVersion = str2;
        appChannel = str3;
    }

    public static synchronized Map<String, String> getParams() {
        if (params == null) {
            return Collections.EMPTY_MAP;
        }
        return new HashMap(params);
    }

    public static void setControlMode(int i, List<String> list) {
        if ((i != 1 && i != 2) || list == null || list.isEmpty()) {
            controlMode = 0;
            ALog.m356e("awcn.AmdcRuntimeInfo", "[setControlMode]", null, Constants.KEY_MODE, Integer.valueOf(controlMode));
        } else {
            controlMode = i;
            controlList = new ArrayList(list);
            ALog.m356e("awcn.AmdcRuntimeInfo", "[setControlMode]", null, Constants.KEY_MODE, Integer.valueOf(controlMode), "list", controlList);
        }
    }

    public static boolean isAllowAmdcRequest(String str) {
        if (controlMode != 0 && controlList != null && !controlList.isEmpty() && !TextUtils.isEmpty(str)) {
            if (controlMode == 1) {
                return controlList.contains(str);
            }
            if (controlMode == 2) {
                return !controlList.contains(str);
            }
        }
        return true;
    }

    public static boolean isUpdateModeEnable() {
        return updateModeEnable;
    }

    public static void setUpdateModeEnable(boolean z) {
        updateModeEnable = z;
    }
}
