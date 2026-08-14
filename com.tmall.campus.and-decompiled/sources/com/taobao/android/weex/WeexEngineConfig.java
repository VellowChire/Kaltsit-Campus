package com.taobao.android.weex;

import android.app.Application;
import android.content.Context;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import anet.channel.GlobalAppRuntimeInfo;
import com.taobao.android.alimuise.MUSHttpAdapter;
import com.taobao.android.weex.storage.IWeexStorageFactory;
import com.taobao.android.weex.storage.WeexStorageFactoryImpl;
import com.taobao.android.weex_framework.IMUSActivityNav;
import com.taobao.android.weex_framework.IWeexAudioResolver;
import com.taobao.android.weex_framework.IWeexVideoResolver;
import com.taobao.android.weex_framework.adapter.IMUSApmAdapter;
import com.taobao.android.weex_framework.adapter.IMUSFontAdapter;
import com.taobao.android.weex_framework.adapter.IMUSHttpAdapter;
import com.taobao.android.weex_framework.adapter.IMUSImageAdapter;
import com.taobao.android.weex_framework.adapter.IWXNavigationAdapter;
import com.taobao.android.weex_framework.adapter.IWeex2ExceptionAdapter;
import com.taobao.android.weex_framework.adapter.IWeexApplicationAdapter;
import com.taobao.android.weex_framework.adapter.IWeexConfigAdapter;
import com.taobao.android.weex_framework.adapter.impl.OrangeConfigAdapter;
import com.taobao.android.weex_framework.module.builtin.storage.DefaultWXStorage;
import com.taobao.android.weex_framework.module.builtin.storage.IMUSStorageAdapter;
import com.taobao.android.weex_framework.performance.IApmGenerator;
import com.taobao.android.weex_framework.util.MUSLog;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexEngineConfig {
    public static Class<? extends IApmGenerator> apmAdapter = null;
    public static Application application = null;
    public static Class<? extends IWeexApplicationAdapter> applicationAdapter = null;
    public static Class<? extends IWeexAudioResolver> audioResolver = null;
    private static Integer deviceLevel = null;
    public static Future<Integer> deviceLevelGetter = null;
    public static Class<? extends IWeex2ExceptionAdapter> exceptionAdapter = null;
    public static String extendMUSUserAgent = null;
    public static String extendWXUserAgent = null;
    public static volatile boolean isDebug = false;
    private static boolean isOpenDarkMode = false;
    public static Class<? extends IMUSApmAdapter> musApmAdapter;
    public static Class<? extends IMUSFontAdapter> musFontAdapter;
    public static Class<? extends IMUSImageAdapter> musImageAdapter;
    public static Class<? extends IMUSActivityNav> navAdapter;
    public static Class<? extends IWeexVideoResolver> videoResolver;
    public static Class<? extends IWXNavigationAdapter> wxNavigationAdapter;
    public static final Map<String, Object> wxEnvironment = new ConcurrentHashMap();
    public static final Map<String, Object> systemEnvironment = new ConcurrentHashMap();
    public static final Map<String, Object> sdkEnvironment = new ConcurrentHashMap();
    public static final Map<String, Object> appEnvironment = new ConcurrentHashMap();
    public static Class<? extends IMUSHttpAdapter> httpAdapter = MUSHttpAdapter.class;
    public static Class<? extends IMUSStorageAdapter> storageAdapter = DefaultWXStorage.class;
    public static Class<? extends IWeexConfigAdapter> configAdapter = OrangeConfigAdapter.class;
    public static Class<? extends IWeexStorageFactory> storageFactoryAdapter = WeexStorageFactoryImpl.class;
    public static final Map<String, String> builtinFontMaps = new ConcurrentHashMap();
    public static final Map<Integer, Integer> builtinDarkModeColorMaps = new ConcurrentHashMap();
    public static boolean sEnableRenderNode = true;

    public static Application getApplication() {
        Application application2 = application;
        return application2 != null ? application2 : getGlobalApplication();
    }

    public static Application getGlobalApplication() {
        try {
            Context context = GlobalAppRuntimeInfo.getContext();
            if (context != null) {
                return (Application) context.getApplicationContext();
            }
        } catch (Throwable unused) {
        }
        return reflectCallWeexPluginClass();
    }

    @Nullable
    private static Application reflectCallWeexPluginClass() {
        try {
            Object objInvoke = Class.forName("com.taobao.android.weex_plugin.WeexPlugin").getDeclaredMethod("getApplication", new Class[0]).invoke(null, new Object[0]);
            if (objInvoke instanceof Application) {
                return (Application) objInvoke;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static int getDeviceLevel() {
        Integer num = deviceLevel;
        if (num != null) {
            return num.intValue();
        }
        Future<Integer> future = deviceLevelGetter;
        if (future == null) {
            return 0;
        }
        try {
            Integer num2 = future.get();
            deviceLevel = num2;
            return num2.intValue();
        } catch (Throwable th) {
            MUSLog.m78528e(th);
            return 0;
        }
    }

    public static void setDeviceLevel(int i) {
        deviceLevel = Integer.valueOf(i);
    }

    public static boolean isOpenDarkMode() {
        return isOpenDarkMode;
    }

    public static void enableDarkMode() {
        isOpenDarkMode = true;
    }
}
