package com.taobao.android.dinamicx;

import android.content.Context;
import android.os.Build;
import androidx.annotation.AnyThread;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamic.Dinamic;
import com.taobao.android.dinamic.property.ScreenTool;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprVar;
import com.taobao.android.dinamicx.widget.utils.DXNavigationBarUtils;
import com.taobao.android.dinamicx.widget.utils.DXScreenTool;
import com.taobao.android.weex_framework.common.MUSConfig;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class DXEnvironment {
    public static final String APP = "app";
    public static final String APP_NAME = "appName";
    public static final String APP_VERSION = "appVersion";
    public static final String DEVICE_HEIGHT = "deviceHeight";
    public static final String DEVICE_MODEL = "deviceModel";
    public static final String DEVICE_PIXEL_RATIO = "devicePixelRatio";
    public static final String DEVICE_WIDTH = "deviceWidth";
    public static final String OS_VERSION = "osVersion";
    public static final String PLATFORM = "platform";
    public static final String STATUS_BAR_HEIGHT = "statusBarHeight";
    public static final String SYSTEM = "system";
    public static final String USER_AGENT = "userAgent";
    public static final String USER_AGENT_FORMAT = "DX/%1$s %2$s/%3$s(%4$s) %5$s/%6$s";
    private static final Map<String, DXExprVar> COMMON_CONFIG = new ConcurrentHashMap();
    private static boolean sCommonInit = false;

    @AnyThread
    public static synchronized Map<String, DXExprVar> getConfig() {
        try {
            if (!sCommonInit) {
                sCommonInit = initCommonConfig();
            }
        } catch (Throwable th) {
            throw th;
        }
        return COMMON_CONFIG;
    }

    private static boolean initCommonConfig() {
        Context context = Dinamic.getContext();
        if (context == null) {
            return false;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("platform", (Object) MUSConfig.ANDROID);
        String str = Build.VERSION.RELEASE;
        jSONObject.put("osVersion", (Object) str);
        String appVersion = getAppVersion(context);
        String str2 = Build.MODEL;
        jSONObject.put("userAgent", (Object) String.format(USER_AGENT_FORMAT, "", MUSConfig.ANDROID, str, str2, context.getPackageName(), appVersion));
        jSONObject.put("deviceModel", (Object) str2);
        jSONObject.put("deviceWidth", (Object) Integer.valueOf(DXScreenTool.px2ap(context, ScreenTool.px2sp(context, ScreenTool.getScreenWidth(context)))));
        jSONObject.put("deviceHeight", (Object) Integer.valueOf(DXScreenTool.px2ap(context, ScreenTool.px2sp(context, ScreenTool.getScreenHeight(context)))));
        jSONObject.put("naviBarHeight", (Object) Integer.valueOf(DXScreenTool.px2ap(context, DXNavigationBarUtils.getNavigationBarHeight(context))));
        jSONObject.put("devicePixelRatio", (Object) Integer.valueOf(Math.round(ScreenTool.getScreenWidth(context) / ScreenTool.px2sp(context, r3))));
        jSONObject.put("statusBarHeight", (Object) Integer.valueOf(DXScreenTool.px2ap(context, DXNavigationBarUtils.getStatusBarHeight(context))));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("appName", (Object) context.getPackageName());
        jSONObject2.put("appVersion", (Object) appVersion);
        Map<String, DXExprVar> map = COMMON_CONFIG;
        map.put("system", DXExprVar.ofObject(jSONObject));
        map.put("app", DXExprVar.ofObject(jSONObject2));
        return true;
    }

    private static String getAppVersion(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            return "";
        }
    }
}
