package com.taobao.android.abilitykit.utils;

import android.R;
import android.app.Activity;
import android.app.ActivityOptions;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.os.Build;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.WindowManager;
import android.view.WindowMetrics;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.taobao.android.autosize.TBDeviceUtils;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.tao.log.TLog;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class Utils {
    @Nullable
    public static Context tryGetActivity(@Nullable Context context) {
        for (Context baseContext = context; baseContext instanceof ContextWrapper; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof Activity) {
                return baseContext;
            }
        }
        return context;
    }

    public static Context tryGetActivityFromView(View view) {
        if (view == null) {
            return null;
        }
        if (view.getContext() instanceof Activity) {
            return view.getContext();
        }
        while (view.getParent() != null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
            if (view.getContext() instanceof Activity) {
                return view.getContext();
            }
        }
        return null;
    }

    private Utils() {
    }

    public static String getStringValueByKeys(Map map, String str, String... strArr) {
        if (map != null && !map.isEmpty() && strArr != null && strArr.length > 0) {
            for (String str2 : strArr) {
                Object obj = map.get(str2);
                if (obj != null) {
                    return obj.toString();
                }
            }
        }
        return str;
    }

    public static boolean isLargeScreen(Context context) {
        return TBDeviceUtils.isFoldDevice(context) || TBDeviceUtils.isTablet(context);
    }

    public static int getStatusBarHeight(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static Bitmap decodeSampledBitmapFromResource(Resources resources, int i, int i2, int i3) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        try {
            BitmapFactory.decodeResource(resources, i, options);
            options.inSampleSize = calculateInSampleSize(options, i2, i3);
            options.inJustDecodeBounds = false;
            return BitmapFactory.decodeResource(resources, i, options);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int calculateInSampleSize(@NonNull BitmapFactory.Options options, int i, int i2) {
        int i3 = options.outHeight;
        int i4 = options.outWidth;
        if (i3 > i2 || i4 > i) {
            return Math.min(Math.round(i3 / i2), Math.round(i4 / i));
        }
        return 1;
    }

    public static String getStringParamFromIntent(Intent intent, String str) {
        if (intent == null || TextUtils.isEmpty(str)) {
            return "";
        }
        String stringExtra = intent.getStringExtra(str);
        if (TextUtils.isEmpty(stringExtra)) {
            stringExtra = getValueFormQueryParams(intent, str);
        }
        return stringExtra == null ? "" : stringExtra;
    }

    public static String getValueFormQueryParams(Intent intent, String str) {
        if (intent.getData() == null) {
            return null;
        }
        try {
            return intent.getData().getQueryParameter(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    @RequiresApi(api = 19)
    public static List<Activity> getAllActivities() {
        ArrayList arrayList = new ArrayList();
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Method declaredMethod = cls.getDeclaredMethod("currentActivityThread", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, new Object[0]);
            Field declaredField = cls.getDeclaredField("mActivities");
            boolean zIsAccessible = declaredField.isAccessible();
            declaredField.setAccessible(true);
            ArrayMap arrayMap = (ArrayMap) declaredField.get(objInvoke);
            declaredField.setAccessible(zIsAccessible);
            Iterator it = arrayMap.keySet().iterator();
            while (it.hasNext()) {
                Object obj = arrayMap.get(it.next());
                if (obj != null) {
                    Field declaredField2 = obj.getClass().getDeclaredField("activity");
                    boolean zIsAccessible2 = declaredField2.isAccessible();
                    declaredField2.setAccessible(true);
                    Object obj2 = declaredField2.get(obj);
                    StringBuilder sb = new StringBuilder();
                    sb.append("current stack activity = ");
                    sb.append(obj2 == null ? "" : obj2.getClass().getName());
                    sb.append(" isFinish = ");
                    sb.append(((Activity) obj2).isFinishing());
                    TLog.loge(AKConst.STD_POP_TAG, AKConst.STD_POP_TAG, sb.toString());
                    declaredField2.setAccessible(zIsAccessible2);
                    if (!((Activity) obj2).isFinishing()) {
                        arrayList.add(obj2);
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }

    public static boolean isLargeScreenRatio(Context context, boolean z) {
        if (context == null || !OrangeUtil.calScreenRatioWhenLand(context) || z) {
            return true;
        }
        Point screenSize = getScreenSize(context);
        int i = screenSize.x;
        int i2 = screenSize.y;
        float f = i / (i2 * 2.0f);
        boolean z2 = f > OrangeUtil.getDefaultScreenRatio();
        TLog.loge(AKConst.STD_POP_TAG, AKConst.STD_POP_TAG, "current ScreenRatio : " + f + " isLargeScreenRatio = " + z2 + " width = " + i + " height = " + i2);
        if (!z2) {
            AppMonitor.Counter.commit("AbilityKit", "AndroidSmallScreenRatio", Build.BRAND + "|" + Build.DEVICE + "|" + Build.MANUFACTURER + "|" + Build.MODEL + "|" + Build.PRODUCT + "|" + f, 1.0d);
        }
        return z2;
    }

    public static Point getScreenSize(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService(AtomString.ATOM_EXT_window);
        Point point = new Point();
        if (OrangeUtil.useWindowMetricsCalculator() && Build.VERSION.SDK_INT >= 30) {
            WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
            point.x = currentWindowMetrics.getBounds().width();
            point.y = currentWindowMetrics.getBounds().height();
        } else {
            windowManager.getDefaultDisplay().getRealSize(point);
        }
        return point;
    }

    public static boolean setTranslucent(Activity activity, boolean z) {
        if (OrangeUtil.translucentFullScreenPadDrawer() && activity != null && Build.VERSION.SDK_INT >= 30) {
            return activity.setTranslucent(z);
        }
        return false;
    }

    @RequiresApi(api = 21)
    public static boolean convertActivityToTranslucentAfterL(Activity activity) {
        try {
            Method declaredMethod = Activity.class.getDeclaredMethod("getActivityOptions", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(activity, new Object[0]);
            Class<?> cls = null;
            for (Class<?> cls2 : Activity.class.getDeclaredClasses()) {
                if (cls2.getSimpleName().contains("TranslucentConversionListener")) {
                    cls = cls2;
                }
            }
            Method declaredMethod2 = Activity.class.getDeclaredMethod("convertToTranslucent", cls, ActivityOptions.class);
            declaredMethod2.setAccessible(true);
            declaredMethod2.invoke(activity, null, objInvoke);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean isActTransparent(ActivityInfo activityInfo, Context context) {
        if (activityInfo == null) {
            return true;
        }
        return new ContextThemeWrapper(context.getApplicationContext(), activityInfo.getThemeResource()).getTheme().obtainStyledAttributes(new int[]{R.attr.windowIsTranslucent}).getBoolean(0, false);
    }

    public static int getActivityBgGround(ActivityInfo activityInfo, Context context) {
        if (context != null && activityInfo != null) {
            try {
                ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context.getApplicationContext(), activityInfo.getThemeResource());
                TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.getTheme().obtainStyledAttributes(new int[]{R.attr.windowBackground});
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
                typedArrayObtainStyledAttributes.recycle();
                if (resourceId != 0 && "color".equals(contextThemeWrapper.getResources().getResourceTypeName(resourceId))) {
                    return contextThemeWrapper.getResources().getColor(resourceId, null);
                }
            } catch (Exception unused) {
            }
        }
        return 0;
    }
}
