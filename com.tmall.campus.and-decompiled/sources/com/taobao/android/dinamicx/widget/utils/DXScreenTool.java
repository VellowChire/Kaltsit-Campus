package com.taobao.android.dinamicx.widget.utils;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.taobao.android.dinamicx.DXGlobalCenter;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.IDXAutoSizeInterface;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.model.DXScreenConfig;
import com.taobao.android.dinamicx.widget.DXTextViewWidgetNode;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class DXScreenTool {
    public static int DEFAULT_WIDTH_SPEC = 0;
    private static final String SUFFIX_AP = "ap";
    public static final String SUFFIX_DXP = "dxp";
    private static final String SUFFIX_NP = "np";
    public static final int WIDTH_REFER = 375;
    private static int globalOrientation;
    private static boolean hasSetGlobalOrientation;
    public static final int DEFAULT_HEIGHT_SPEC = DXWidgetNode.DXMeasureSpec.makeMeasureSpec(8388607, 0);
    private static int WIDTH_SCREEN = -1;
    private static float DENSITY = -1.0f;
    private static Map<String, Integer> cacheMap = new ConcurrentHashMap();
    private static int isFoldDevice = -1;
    public static String CONST_ENABLE_SCREEN_CONFIG = "enableScreenConfig";

    public static int getPx(Context context, String str, int i) {
        return getPx(null, context, str, i);
    }

    public static int getPx(DinamicXEngine dinamicXEngine, Context context, String str, int i) {
        return getPx(dinamicXEngine, context, str, i, true);
    }

    public static int getPx(DinamicXEngine dinamicXEngine, Context context, String str, int i, boolean z) {
        int iAp2px;
        if (TextUtils.isEmpty(str)) {
            if (DinamicXEngine.isDebug()) {
                DXLog.m78472d("DinamicX", "size属性为空字符串");
            }
            return i;
        }
        if (cacheMap.containsKey(str)) {
            return cacheMap.get(str).intValue();
        }
        try {
            if (str.contains("np")) {
                iAp2px = dip2px(context, Float.parseFloat(str.replace("np", "")));
            } else if (str.contains("ap")) {
                float f = Float.parseFloat(str.replace("ap", ""));
                if (z && dinamicXEngine != null) {
                    iAp2px = ap2px(dinamicXEngine, context, f);
                } else {
                    iAp2px = ap2px(context, f);
                }
            } else {
                float f2 = Float.parseFloat(str);
                if (z && dinamicXEngine != null) {
                    iAp2px = ap2px(dinamicXEngine, context, f2);
                } else {
                    iAp2px = ap2px(context, f2);
                }
            }
            i = iAp2px;
            if (DXScreenConfig.isPhone()) {
                cacheMap.put(str, Integer.valueOf(i));
            }
        } catch (NumberFormatException unused) {
            if (DinamicXEngine.isDebug()) {
                DXLog.m78483w("DinamicX", str, "写法错误，解析出错");
            }
        }
        return i;
    }

    public static int dip2px(Context context, float f) {
        return Math.round(f * getDensity(context));
    }

    @Deprecated
    public static int ap2px(Context context, float f) {
        return Math.round(getScreenWidth(context) * (f / 375.0f));
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @Deprecated
    public static DinamicXEngine getEngineByView(@Nullable View view) {
        if (view == null) {
            return null;
        }
        DXWidgetNode nodeFromTagWidgetNodeOnView = DXUtils.getNodeFromTagWidgetNodeOnView(view);
        if (nodeFromTagWidgetNodeOnView instanceof DXWidgetNode) {
            return nodeFromTagWidgetNodeOnView.getEngine();
        }
        return null;
    }

    public static int ap2px(@Nullable DinamicXEngine dinamicXEngine, @Nullable Context context, float f) {
        Context applicationContext = context == null ? DinamicXEngine.getApplicationContext() : context;
        if (DXScreenConfig.isPhoneMode()) {
            return ap2px(context, f);
        }
        if (DinamicXEngine.isDebug() && dinamicXEngine == null) {
            DXLog.m78477e("DXScreenTool", "ap2px 获取像素单位 engine 为空，请处理");
            throw new RuntimeException("获取像素单位 engine 为空，请处理");
        }
        Activity currentActivity = dinamicXEngine == null ? null : dinamicXEngine.getCurrentActivity();
        if (currentActivity != null) {
            applicationContext = currentActivity;
        }
        return ap2pxInternal(dinamicXEngine, applicationContext, f);
    }

    public static int ap2DesignScalePx(@NonNull Activity activity, float f) {
        IDXAutoSizeInterface idxAutoSizeInterface = DXGlobalCenter.getIdxAutoSizeInterface();
        return Math.round(f * (idxAutoSizeInterface == null ? 1.0f : idxAutoSizeInterface.getScalingRatio(activity)) * getDensity(activity));
    }

    public static int px2DesignScaleAp(@NonNull Activity activity, float f) {
        IDXAutoSizeInterface idxAutoSizeInterface = DXGlobalCenter.getIdxAutoSizeInterface();
        return Math.round((f / (idxAutoSizeInterface == null ? 1.0f : idxAutoSizeInterface.getScalingRatio(activity))) / getDensity(activity));
    }

    private static int ap2pxInternal(DinamicXEngine dinamicXEngine, Context context, float f) {
        float scalingRatio;
        DXScreenConfig screenConfig = DXScreenConfig.getScreenConfig(dinamicXEngine);
        if (screenConfig != null && screenConfig.getCustomScale() != null) {
            return screenConfig.getCustomScale().ap2Px(dinamicXEngine, context, f);
        }
        boolean zEnableScale = DXScreenConfig.enableScale(screenConfig);
        int windowWidth = screenConfig == null ? 0 : screenConfig.getWindowWidth();
        if (!zEnableScale) {
            float f2 = f / 375.0f;
            if (windowWidth <= 0) {
                windowWidth = getScreenWidthInternal(context);
            }
            return Math.round(windowWidth * f2);
        }
        IDXAutoSizeInterface idxAutoSizeInterface = DXGlobalCenter.getIdxAutoSizeInterface();
        if ((context instanceof Activity) && idxAutoSizeInterface != null) {
            scalingRatio = idxAutoSizeInterface.getScalingRatio((Activity) context);
        } else {
            if (DXScreenConfig.isPhoneMode()) {
                return ap2px(context, f);
            }
            scalingRatio = 1.0f;
        }
        return Math.round(f * scalingRatio * getDensity(context));
    }

    public static int px2ap(DinamicXEngine dinamicXEngine, Context context, float f) {
        Context applicationContext = context == null ? DinamicXEngine.getApplicationContext() : context;
        if (DinamicXEngine.isDebug() && dinamicXEngine == null) {
            DXLog.m78477e("DXScreenTool", "px2ap 获取像素单位 engine 为空，请处理");
            throw new RuntimeException("获取像素单位 engine 为空，请处理");
        }
        Activity currentActivity = dinamicXEngine == null ? null : dinamicXEngine.getCurrentActivity();
        if (currentActivity != null) {
            applicationContext = currentActivity;
        }
        if (DXScreenConfig.isPhoneMode()) {
            return px2ap(context, f);
        }
        return px2apInternal(dinamicXEngine, applicationContext, f);
    }

    private static int px2apInternal(DinamicXEngine dinamicXEngine, Context context, float f) {
        float scalingRatio;
        DXScreenConfig screenConfig = DXScreenConfig.getScreenConfig(dinamicXEngine);
        if (screenConfig != null && screenConfig.getCustomScale() != null) {
            return screenConfig.getCustomScale().px2Ap(dinamicXEngine, context, f);
        }
        boolean zEnableScale = DXScreenConfig.enableScale(screenConfig);
        int windowWidth = screenConfig == null ? 0 : screenConfig.getWindowWidth();
        if (!zEnableScale) {
            float f2 = f * 375.0f;
            if (windowWidth <= 0) {
                windowWidth = getScreenWidthInternal(context);
            }
            return Math.round(f2 / windowWidth);
        }
        IDXAutoSizeInterface idxAutoSizeInterface = DXGlobalCenter.getIdxAutoSizeInterface();
        if ((context instanceof Activity) && idxAutoSizeInterface != null) {
            scalingRatio = idxAutoSizeInterface.getScalingRatio((Activity) context);
        } else {
            if (DXScreenConfig.isPhoneMode()) {
                return px2ap(context, f);
            }
            scalingRatio = 1.0f;
        }
        return Math.round((f / scalingRatio) / getDensity(context));
    }

    public static int px2ap(Context context, float f) {
        return Math.round((f * 375.0f) / getScreenWidth(context));
    }

    public static float px2dip(Context context, int i) {
        return (i / context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    public static float px2sp(Context context, float f) {
        return f / context.getResources().getDisplayMetrics().scaledDensity;
    }

    public static float getDensity(Context context) {
        return getDensity(context, false);
    }

    public static float getDensity(Context context, boolean z) {
        if (DENSITY < 0.0f || z) {
            DENSITY = context.getResources().getDisplayMetrics().density;
        }
        return DENSITY;
    }

    private static int getScreenWidthInternal(Context context) {
        IDXAutoSizeInterface idxAutoSizeInterface = DXGlobalCenter.getIdxAutoSizeInterface();
        if ((context instanceof Activity) && idxAutoSizeInterface != null) {
            return idxAutoSizeInterface.getWindowWidth((Activity) context);
        }
        if (context == null) {
            context = DinamicXEngine.getApplicationContext();
        }
        return getScreenWidth(context, false);
    }

    public static int getScreenWidth(Context context) {
        return getScreenWidth(context, false);
    }

    public static int getScreenHeight(Context context) {
        DisplayMetrics displayMetrics;
        if (context == null || (displayMetrics = context.getResources().getDisplayMetrics()) == null) {
            return 0;
        }
        return displayMetrics.heightPixels;
    }

    public static int getScreenWidth(Context context, boolean z) {
        int i;
        if (DXGlobalCenter.getIdxAutoSizeInterface() != null && !DXScreenConfig.isPhone()) {
            return DXGlobalCenter.getIdxAutoSizeInterface().getScreenWidth(context, z);
        }
        if (WIDTH_SCREEN < 0 || z) {
            if (context == null || context.getResources() == null) {
                return 0;
            }
            Configuration configuration = context.getResources().getConfiguration();
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            if (displayMetrics == null) {
                return 0;
            }
            if (!hasSetGlobalOrientation || (i = globalOrientation) == 3) {
                if ((configuration == null || configuration.orientation != 1) && configuration != null && configuration.orientation == 2) {
                    WIDTH_SCREEN = Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels);
                } else {
                    WIDTH_SCREEN = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
                }
            } else if (i == 1) {
                WIDTH_SCREEN = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
            } else if (i == 2) {
                WIDTH_SCREEN = Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels);
            }
        }
        return WIDTH_SCREEN;
    }

    public static int getDefaultWidthSpec() {
        return getDefaultWidthSpec(false);
    }

    public static int getWindowWidthSpec(@NonNull Activity activity) {
        IDXAutoSizeInterface idxAutoSizeInterface = DXGlobalCenter.getIdxAutoSizeInterface();
        if (idxAutoSizeInterface != null) {
            return DXWidgetNode.DXMeasureSpec.makeMeasureSpec(idxAutoSizeInterface.getWindowWidth(activity), 1073741824);
        }
        return getDefaultWidthSpec();
    }

    public static int getWindowWidth(@NonNull Activity activity) {
        IDXAutoSizeInterface idxAutoSizeInterface = DXGlobalCenter.getIdxAutoSizeInterface();
        if (idxAutoSizeInterface != null) {
            return idxAutoSizeInterface.getWindowWidth(activity);
        }
        return getScreenWidth(activity);
    }

    public static int getDefaultWidthSpec(boolean z) {
        if ((DEFAULT_WIDTH_SPEC == 0 || z) && DinamicXEngine.getApplicationContext() != null) {
            DEFAULT_WIDTH_SPEC = DXWidgetNode.DXMeasureSpec.makeMeasureSpec(getScreenWidth(DinamicXEngine.getApplicationContext()), 1073741824);
        }
        return DEFAULT_WIDTH_SPEC;
    }

    public static int getDefaultHeightSpec() {
        return DEFAULT_HEIGHT_SPEC;
    }

    public static void forceResetScreenSize(boolean z) {
        forceResetScreenSize(z, null);
    }

    public static void forceResetScreenSize(boolean z, @Nullable Activity activity) {
        int i = WIDTH_SCREEN;
        Context applicationContext = activity;
        if (DinamicXEngine.getApplicationContext() != null) {
            if (activity == null) {
                applicationContext = DinamicXEngine.getApplicationContext();
            }
            if (i != getScreenWidth(applicationContext, DXScreenConfig.isPhone() || z) || z) {
                getDefaultWidthSpec(true);
                getDensity(DinamicXEngine.getApplicationContext(), true);
                cacheMap.clear();
                DXTextViewWidgetNode.clearStaticField();
            }
        }
    }

    public static boolean isPortraitLayout() {
        IDXAutoSizeInterface idxAutoSizeInterface = DXGlobalCenter.getIdxAutoSizeInterface();
        return idxAutoSizeInterface == null || idxAutoSizeInterface.isPortraitLayout(DinamicXEngine.getApplicationContext());
    }

    public static void _setGlobalOrientation(int i) {
        if (hasSetGlobalOrientation) {
            return;
        }
        globalOrientation = i;
        hasSetGlobalOrientation = true;
    }

    private static int isFoldDevice(Context context) {
        int i = isFoldDevice;
        if (i >= 0) {
            return i;
        }
        boolean zIsFoldDevice = DXGlobalCenter.getIdxAutoSizeInterface().isFoldDevice(context);
        isFoldDevice = zIsFoldDevice ? 1 : 0;
        return zIsFoldDevice ? 1 : 0;
    }
}
