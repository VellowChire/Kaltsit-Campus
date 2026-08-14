package com.taobao.android.weex.module;

import android.text.TextUtils;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.taobao.android.weex.WeexEngineConfig;
import com.taobao.android.weex.WeexModule;
import com.taobao.android.weex.WeexValue;
import com.taobao.android.weex.WeexValueImpl;
import com.taobao.android.weex.util.WeexUtils;
import com.taobao.android.weex_framework.util.MUSLog;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexModuleManager {
    private static volatile ConcurrentMap<String, WeexModuleFactory> sModuleFactoryMap = new ConcurrentHashMap();

    @AnyThread
    public static boolean registerModule(String str, Class<? extends WeexModule> cls) {
        WeexUtils.ASSERT(!WeexInnerModule.class.isAssignableFrom(cls), "Subclass of WeexInnerModule should use registerInnerModule to register");
        return registerModule(str, new WeexSimpleModuleFactory(cls));
    }

    @AnyThread
    private static boolean registerModule(String str, WeexModuleFactory weexModuleFactory) {
        if (!TextUtils.isEmpty(str) && weexModuleFactory != null) {
            if (WeexEngineConfig.isDebug && sModuleFactoryMap != null && sModuleFactoryMap.containsKey(str)) {
                MUSLog.m78533w("register module twice,Module name is  " + str);
            }
            try {
                sModuleFactoryMap.put(str, weexModuleFactory);
                return true;
            } catch (Exception e) {
                MUSLog.m78527e("register module ", e);
            }
        }
        return false;
    }

    @AnyThread
    public static void registerInnerModule(String str, Class<? extends WeexInnerModule> cls, @NonNull String[] strArr) {
        if (TextUtils.isEmpty(str) || cls == null) {
            MUSLog.m78524e("register module illegal");
            return;
        }
        if (WeexEngineConfig.isDebug) {
            if (sModuleFactoryMap.containsKey(str)) {
                MUSLog.m78533w("register module twice,Module name is  " + str);
            }
            WeexUtils.ASSERT(WeexInnerModule.class.isAssignableFrom(cls), "registerInnerModule only support WeexInnerModule");
        }
        sModuleFactoryMap.put(str, new WeexInnerModuleFactory(cls, strArr));
    }

    @AnyThread
    public static void registerInnerModule(String str, Class<? extends WeexInnerModule> cls) {
        if (TextUtils.isEmpty(str) || cls == null) {
            MUSLog.m78524e("register module illegal");
            return;
        }
        if (WeexEngineConfig.isDebug) {
            if (sModuleFactoryMap.containsKey(str)) {
                MUSLog.m78533w("register module twice,Module name is  " + str);
            }
            WeexUtils.ASSERT(WeexInnerModule.class.isAssignableFrom(cls), "registerInnerModule only support WeexInnerModule");
        }
        sModuleFactoryMap.put(str, new WeexInnerModuleFactory(cls));
    }

    @Nullable
    public static WeexModuleFactory<?> requireModuleFactory(String str) {
        return sModuleFactoryMap.get(str);
    }

    public static WeexValue requireModule(String str) {
        WeexModuleFactory<?> weexModuleFactoryRequireModuleFactory = requireModuleFactory(str);
        if (weexModuleFactoryRequireModuleFactory != null) {
            return WeexValueImpl.ofJSONArray(weexModuleFactoryRequireModuleFactory.getMethods());
        }
        return WeexValueImpl.ofUndefined();
    }
}
