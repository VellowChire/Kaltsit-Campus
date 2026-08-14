package com.taobao.analysis.abtest;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import androidx.annotation.Keep;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.util.ALog;
import anet.channel.util.AppLifecycle;
import com.taobao.analysis.util.ThreadPoolExecutorFactory;
import com.taobao.android.speed.TBSpeed;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class ABTestCenter {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final String SPEED_BUCKET_DEFAULT = "";
    private static final String SP_UTABTEST_PRE = "nw_abtest_";
    private static final String TAG = "falco.ABTestManager";
    private static final String UTABTEST_NAMESPACE = "middleware_yixiu";
    private static Method getExperimentBucketIdMethod;
    private static Method getValueMethod;
    private static Method getVariationMethod;
    private static Method isSpeedEditionMethod;
    private static boolean isTbSpeedSdkValid;
    private static boolean isUTABTestValid;
    private static volatile String tbSpeedBucket;
    private static Class tbSpeedClazz;
    private static Class utABTestClazz;
    private static Method utABTestMethod;
    private static Map<String, UTABTestInfo> utabTestInfos = new ConcurrentHashMap();
    private static Class variationClazz;
    private static Class variationSetClazz;

    static {
        try {
            Class<?> cls = Class.forName("com.alibaba.ut.abtest.UTABTest");
            utABTestClazz = cls;
            utABTestMethod = cls.getMethod("activate", String.class, String.class);
            Class<?> cls2 = Class.forName("com.alibaba.ut.abtest.VariationSet");
            variationSetClazz = cls2;
            getVariationMethod = cls2.getMethod("getVariation", String.class);
            getExperimentBucketIdMethod = variationSetClazz.getMethod("getExperimentBucketId", new Class[0]);
            Class<?> cls3 = Class.forName("com.alibaba.ut.abtest.Variation");
            variationClazz = cls3;
            getValueMethod = cls3.getMethod("getValueAsString", String.class);
            isUTABTestValid = true;
        } catch (Exception e) {
            isUTABTestValid = false;
            ALog.m355e(TAG, "UTABTest not support.", null, e, new Object[0]);
        }
        try {
            String str = TBSpeed.TAO_SUB_EDITION_DEFAULT;
            tbSpeedClazz = TBSpeed.class;
            isSpeedEditionMethod = TBSpeed.class.getDeclaredMethod("isSpeedEdition", Context.class, String.class);
            isTbSpeedSdkValid = true;
        } catch (Exception e2) {
            isTbSpeedSdkValid = false;
            ALog.m355e(TAG, "TBSpeed not support.", null, e2, new Object[0]);
        }
        AppLifecycle.registerLifecycleListener(new AppLifecycle.AppLifecycleListener() { // from class: com.taobao.analysis.abtest.ABTestCenter.1
            @Override // anet.channel.util.AppLifecycle.AppLifecycleListener
            public void forground() {
            }

            @Override // anet.channel.util.AppLifecycle.AppLifecycleListener
            public void background() {
                ThreadPoolExecutorFactory.submitFullTraceTask(new Runnable() { // from class: com.taobao.analysis.abtest.ABTestCenter.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ABTestCenter.updateUTABTestInfo();
                    }
                });
            }
        });
    }

    public static boolean isTBSpeedEdition(String str) {
        Method method;
        if (!isTbSpeedSdkValid || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Context context = GlobalAppRuntimeInfo.getContext();
            if (context == null || (method = isSpeedEditionMethod) == null) {
                return false;
            }
            return ((Boolean) method.invoke(tbSpeedClazz, context, str)).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    public static String getTBSpeedBucket() {
        String str = "";
        if (!isTbSpeedSdkValid) {
            return null;
        }
        String str2 = tbSpeedBucket;
        if (str2 != null) {
            return str2;
        }
        try {
            Method declaredMethod = tbSpeedClazz.getDeclaredMethod("getSubEdition", new Class[0]);
            if (declaredMethod != null) {
                str2 = (String) declaredMethod.invoke(tbSpeedClazz, new Object[0]);
            }
        } catch (Exception e) {
            ALog.m355e(TAG, "getTbSpeedInfo fail.", null, e, new Object[0]);
            if (str2 != null) {
            }
        }
        if (str2 != null) {
            str = str2;
        }
        tbSpeedBucket = str;
        return str;
    }

    public static String getUTABTestBucketId(String str) {
        String strValueOf;
        if (!isUTABTestValid || TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (ABTestCenter.class) {
            try {
                Map<String, UTABTestInfo> map = utabTestInfos;
                UTABTestInfo uTABTestInfo = map.get(str);
                if (uTABTestInfo == null) {
                    UTABTestInfo uTABTestInfo2 = new UTABTestInfo(str, getString(SP_UTABTEST_PRE + str));
                    map.put(str, uTABTestInfo2);
                    utabTestInfos = map;
                    uTABTestInfo = uTABTestInfo2;
                }
                strValueOf = String.valueOf(uTABTestInfo.bucketId);
            } catch (Throwable th) {
                throw th;
            }
        }
        return strValueOf;
    }

    public static String getUTABTestValue(String str, String str2) {
        String str3;
        if (!isUTABTestValid || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        synchronized (ABTestCenter.class) {
            try {
                Map<String, UTABTestInfo> map = utabTestInfos;
                UTABTestInfo uTABTestInfo = map.get(str);
                if (uTABTestInfo == null) {
                    uTABTestInfo = new UTABTestInfo(str, getString(SP_UTABTEST_PRE + str));
                }
                if (!uTABTestInfo.configMap.containsKey(str2)) {
                    uTABTestInfo.configMap.put(str2, null);
                }
                map.put(str, uTABTestInfo);
                utabTestInfos = map;
                str3 = uTABTestInfo.configMap.get(str2);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void updateUTABTestInfo() {
        UTABTestInfo value;
        if (isUTABTestValid) {
            try {
                for (Map.Entry<String, UTABTestInfo> entry : utabTestInfos.entrySet()) {
                    String key = entry.getKey();
                    Object objInvoke = utABTestMethod.invoke(utABTestClazz, UTABTEST_NAMESPACE, key);
                    if (objInvoke != null && (value = entry.getValue()) != null) {
                        UTABTestInfo uTABTestInfo = new UTABTestInfo(key);
                        boolean z = false;
                        for (Map.Entry<String, String> entry2 : value.configMap.entrySet()) {
                            String key2 = entry2.getKey();
                            Object objInvoke2 = getVariationMethod.invoke(objInvoke, key2);
                            if (objInvoke2 == null) {
                                break;
                            }
                            String str = (String) getValueMethod.invoke(objInvoke2, "");
                            uTABTestInfo.configMap.put(key2, str);
                            if (!TextUtils.isEmpty(str) && !str.equals(entry2.getValue())) {
                                z = true;
                            }
                        }
                        long jLongValue = ((Long) getExperimentBucketIdMethod.invoke(objInvoke, new Object[0])).longValue();
                        uTABTestInfo.bucketId = jLongValue;
                        if (jLongValue != value.bucketId || z) {
                            putString(SP_UTABTEST_PRE + key, uTABTestInfo.toString());
                        }
                    }
                    return;
                }
            } catch (Throwable th) {
                ALog.m355e(TAG, "updateUTABTestInfo error.", null, th, new Object[0]);
            }
        }
    }

    private static void putString(String str, String str2) {
        Context context;
        if (TextUtils.isEmpty(str) || (context = GlobalAppRuntimeInfo.getContext()) == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(context).edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    private static String getString(String str) {
        Context context;
        if (TextUtils.isEmpty(str) || (context = GlobalAppRuntimeInfo.getContext()) == null) {
            return null;
        }
        return PreferenceManager.getDefaultSharedPreferences(context).getString(str, null);
    }
}
