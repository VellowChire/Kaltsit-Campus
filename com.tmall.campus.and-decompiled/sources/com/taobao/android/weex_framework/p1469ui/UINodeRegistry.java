package com.taobao.android.weex_framework.p1469ui;

import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.taobao.android.weex.WeexInstanceMode;
import com.taobao.android.weex.WeexLoader;
import com.taobao.android.weex.bridge.WeexPlatformCommonBridge;
import com.taobao.android.weex_framework.MUSEngine;
import com.taobao.android.weex_framework.MUSValue;
import com.taobao.android.weex_framework.jni.MUSCommonNativeBridge;
import com.taobao.android.weex_framework.platform.SimpleComponentHolder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class UINodeRegistry {
    private static final AtomicInteger ID_COUNTER = new AtomicInteger(1);
    private static final Map<String, IMUSNodeHolder> CREATOR_MAP = new ConcurrentHashMap();
    private static final Set<String> CUSTOM_MEASURE = new ConcurrentSkipListSet();
    private static final Map<String, Integer> ID_MAP = new HashMap();
    private static final Map<String, SimpleComponentHolder> PLATFORM_VIEWS = new ConcurrentHashMap();

    @Nullable
    public static UINodeCreator getCreator(String str) {
        return CREATOR_MAP.get(str);
    }

    @AnyThread
    public static void registerUINode(String str, @NonNull Class<? extends INode> cls) {
        registerUINode(str, cls, false);
    }

    @AnyThread
    public static void registerUINode(String str, @NonNull Class<? extends INode> cls, boolean z) {
        registerUINode(str, new SimpleNodeHolder(cls), z);
    }

    @AnyThread
    public static void registerUINode(String str, @NonNull IMUSNodeHolder iMUSNodeHolder, boolean z) {
        CREATOR_MAP.put(str, iMUSNodeHolder);
        if (z) {
            if (!WeexLoader.isInitDone(WeexInstanceMode.SCRIPT) || !MUSCommonNativeBridge.registerUINodeCustomMeasure(MUSValue.ofString(str))) {
                MUSEngine.resetDelayedNativeRegisterState();
            }
            CUSTOM_MEASURE.add(str);
        }
    }

    public static boolean registerCustomMeasureNode() {
        Iterator<String> it = CUSTOM_MEASURE.iterator();
        while (it.hasNext()) {
            if (!MUSCommonNativeBridge.registerUINodeCustomMeasure(MUSValue.ofString(it.next()))) {
                return false;
            }
        }
        return true;
    }

    @AnyThread
    public static void registerUINode(String str, @NonNull IMUSNodeHolder iMUSNodeHolder) {
        registerUINode(str, iMUSNodeHolder, false);
    }

    @AnyThread
    public static void registerPlatformView(String str, @NonNull SimpleComponentHolder simpleComponentHolder) {
        PLATFORM_VIEWS.put(str, simpleComponentHolder);
    }

    public static SimpleComponentHolder getPlatformViewHolder(String str) {
        return PLATFORM_VIEWS.get(str);
    }

    public static Set<String> getAllPlatformViewTypes() {
        return PLATFORM_VIEWS.keySet();
    }

    @AnyThread
    public static void requireUINode(String str) {
        String setterMethods;
        String getterMethods;
        IMUSNodeHolder iMUSNodeHolder = CREATOR_MAP.get(str);
        String dOMMethods = null;
        if (iMUSNodeHolder != null) {
            getterMethods = null;
            dOMMethods = iMUSNodeHolder.getMethods();
            setterMethods = null;
        } else {
            SimpleComponentHolder simpleComponentHolder = PLATFORM_VIEWS.get(str.toLowerCase());
            if (simpleComponentHolder != null) {
                dOMMethods = simpleComponentHolder.getDOMMethods();
                getterMethods = simpleComponentHolder.getGetterMethods();
                setterMethods = simpleComponentHolder.getSetterMethods();
            } else {
                setterMethods = null;
                getterMethods = null;
            }
        }
        if (dOMMethods == null && getterMethods == null && setterMethods == null) {
            return;
        }
        WeexPlatformCommonBridge.registerUINode(str, dOMMethods, getterMethods, setterMethods);
    }
}
