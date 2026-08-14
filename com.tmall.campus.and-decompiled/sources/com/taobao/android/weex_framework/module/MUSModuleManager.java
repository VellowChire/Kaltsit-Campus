package com.taobao.android.weex_framework.module;

import android.text.TextUtils;
import androidx.annotation.AnyThread;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import com.alibaba.fastjson.JSON;
import com.taobao.android.weex.WeexValue;
import com.taobao.android.weex.WeexValueImpl;
import com.taobao.android.weex.musadapter.MUSDKAdapterInstance;
import com.taobao.android.weex.musadapter.NativeInvokeHelperAdapter;
import com.taobao.android.weex_framework.MUSValue;
import com.taobao.android.weex_framework.util.MUSLog;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class MUSModuleManager {
    private static volatile ConcurrentMap<String, ModuleFactory> sModuleFactoryMap = new ConcurrentHashMap();
    private static Map<String, MUSModule> sGlobalModuleMap = new ConcurrentHashMap();

    @AnyThread
    public static boolean registerModule(String str, Class<? extends MUSModule> cls) {
        return registerModule(str, cls, false);
    }

    @AnyThread
    public static boolean registerModule(String str, Class<? extends MUSModule> cls, boolean z) {
        return registerModule(str, new SimpleModuleFactory(cls), z);
    }

    @AnyThread
    public static boolean registerModule(String str, ModuleFactory moduleFactory, boolean z) {
        if (!TextUtils.isEmpty(str) && moduleFactory != null) {
            if (sModuleFactoryMap != null && sModuleFactoryMap.containsKey(str)) {
                MUSLog.m78533w("register module twice,Module name is  " + str);
            }
            try {
                sModuleFactoryMap.put(str, moduleFactory);
                if (!z) {
                    return true;
                }
                try {
                    sGlobalModuleMap.put(str, moduleFactory.buildModule(str, null));
                    return true;
                } catch (Exception e) {
                    MUSLog.m78527e(str + " class must have a default constructor without any parameters.", e);
                    return true;
                }
            } catch (Exception e2) {
                MUSLog.m78527e("register module ", e2);
            }
        }
        return false;
    }

    public static boolean isModuleAvailable(String str) {
        return sModuleFactoryMap.containsKey(str);
    }

    @WorkerThread
    public static Object callModuleMethodAdapter(MUSDKAdapterInstance mUSDKAdapterInstance, String str, String str2, MUSValue[] mUSValueArr, NativeInvokeHelperAdapter nativeInvokeHelperAdapter) {
        if (!isModuleAvailable(str)) {
            return null;
        }
        ModuleFactory moduleFactory = sModuleFactoryMap.get(str);
        MUSModule mUSModuleFindModuleAdapter = findModuleAdapter(mUSDKAdapterInstance, str, moduleFactory);
        if (mUSModuleFindModuleAdapter == null) {
            MUSLog.m78533w("[MUSModuleManager] callModuleMethod " + str + " is not registered");
            return null;
        }
        if (mUSModuleFindModuleAdapter.isGenerated()) {
            try {
                return mUSModuleFindModuleAdapter.dispatchMethod(str2, mUSValueArr, mUSDKAdapterInstance.getExecuteContext());
            } catch (Exception e) {
                MUSLog.eInternal("[Module]", "callModuleMethod " + str + "#" + str2 + "() error", e, "Module: " + str + "<" + mUSModuleFindModuleAdapter.getClass().getSimpleName() + "> 调用报错, 查看adb log修复");
                return null;
            }
        }
        if (moduleFactory.getMethodInvoker(str2) == null) {
            MUSLog.m78533w("[MUSModuleManager] callModuleMethod " + str + "#" + str2 + "() is not defined");
            return null;
        }
        try {
            return nativeInvokeHelperAdapter.invokeModuleMethod(mUSModuleFindModuleAdapter, moduleFactory.getMethodInvoker(str2), mUSValueArr);
        } catch (Exception e2) {
            MUSLog.eInternal("[Module]", "callModuleMethod " + str + "#" + str2 + "() error", e2, "Module: " + str + "<" + mUSModuleFindModuleAdapter.getClass().getSimpleName() + "> 调用报错, 查看adb log修复");
            return null;
        }
    }

    @WorkerThread
    private static MUSModule findModuleAdapter(MUSDKAdapterInstance mUSDKAdapterInstance, String str, ModuleFactory moduleFactory) {
        MUSModule mUSModule = sGlobalModuleMap.get(str);
        if (mUSModule != null) {
            return mUSModule;
        }
        MUSModule module = mUSDKAdapterInstance.getModule(str);
        if (module == null) {
            try {
                module = moduleFactory.buildModule(str, mUSDKAdapterInstance);
                mUSDKAdapterInstance.addModule(str, module);
            } catch (Exception e) {
                MUSLog.eInternal("[Module]", str + " module build instance failed.", e, "Module: " + str + " 构造报错, 查看adb log修复");
                return null;
            }
        }
        return module;
    }

    @Nullable
    @AnyThread
    public static WeexValue getModuleMethodsAdapter(String str) {
        ModuleFactory moduleFactory = sModuleFactoryMap.get(str);
        if (moduleFactory == null) {
            return WeexValueImpl.ofUndefined();
        }
        try {
            return WeexValueImpl.ofJSONArray(JSON.parseArray(moduleFactory.getMethods()));
        } catch (Exception e) {
            MUSLog.m78528e(e);
            return WeexValueImpl.ofUndefined();
        }
    }

    @AnyThread
    public static String getAllModuleInfo() {
        return "";
    }
}
