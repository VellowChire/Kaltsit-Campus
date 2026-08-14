package com.taobao.android.weex_framework;

import android.app.Application;
import android.content.Context;
import androidx.annotation.AnyThread;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.taobao.android.weex.WeexEngine;
import com.taobao.android.weex.WeexEngineImpl;
import com.taobao.android.weex.WeexLoader;
import com.taobao.android.weex_framework.jni.MUSCommonNativeBridge;
import com.taobao.android.weex_framework.module.MUSModule;
import com.taobao.android.weex_framework.module.MUSModuleManager;
import com.taobao.android.weex_framework.module.ModuleFactory;
import com.taobao.android.weex_framework.p1469ui.IMUSNodeHolder;
import com.taobao.android.weex_framework.p1469ui.INode;
import com.taobao.android.weex_framework.p1469ui.UINodeRegistry;
import com.taobao.android.weex_framework.platform.SimpleComponentHolder;
import com.taobao.android.weex_framework.util.MUSViewUtil;
import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class MUSEngine implements Serializable {
    private static volatile boolean sDelayedJobDone = false;

    public interface InitApplicationCallback {
        void afterInitFinished();
    }

    @AnyThread
    public static void setUpGlobalConfig(String str, String str2) {
    }

    public static void initApplicationAsync(@NonNull Application application, @Nullable final InitApplicationCallback initApplicationCallback) {
        WeexEngineImpl.getInstance().initApplicationAsync(null, application, new WeexEngine.InitApplicationCallback() { // from class: com.taobao.android.weex_framework.MUSEngine.1
            @Override // com.taobao.android.weex.WeexEngine.InitApplicationCallback
            public void afterInitFinished() {
                InitApplicationCallback initApplicationCallback2 = initApplicationCallback;
                if (initApplicationCallback2 != null) {
                    initApplicationCallback2.afterInitFinished();
                }
            }
        });
    }

    @AnyThread
    public static boolean isInitDone() {
        return WeexLoader.isInitDone(null);
    }

    public static void updateLayoutParams(Context context) {
        if (context == null) {
            context = MUSEnvironment.getApplication();
        }
        if (context == null) {
            return;
        }
        registerLayoutParamsToNative(context);
    }

    private static void registerLayoutParamsToNative(Context context) {
        MUSViewUtil.updateScreenConst(MUSViewUtil.getScreenWidthNoCache(context), MUSViewUtil.getScreenHeightNoCache(context), context.getResources().getDisplayMetrics().density);
    }

    @AnyThread
    public static void registerUINode(String str, @NonNull Class<? extends INode> cls) {
        UINodeRegistry.registerUINode(str, cls);
    }

    @AnyThread
    public static void registerUINode(String str, IMUSNodeHolder iMUSNodeHolder) {
        UINodeRegistry.registerUINode(str, iMUSNodeHolder);
    }

    @AnyThread
    public static void registerUINode(String str, @NonNull Class<? extends INode> cls, boolean z) {
        UINodeRegistry.registerUINode(str, cls, z);
    }

    @AnyThread
    public static void registerPlatformView(String str, @NonNull Class<?> cls) {
        UINodeRegistry.registerPlatformView(str, new SimpleComponentHolder(cls));
    }

    @AnyThread
    public static void registerPlatformView(String str, @NonNull SimpleComponentHolder simpleComponentHolder) {
        UINodeRegistry.registerPlatformView(str, simpleComponentHolder);
    }

    @AnyThread
    public static boolean registerModule(String str, Class<? extends MUSModule> cls) {
        return MUSModuleManager.registerModule(str, cls);
    }

    @AnyThread
    public static boolean registerModule(String str, Class<? extends MUSModule> cls, boolean z) {
        return MUSModuleManager.registerModule(str, cls, z);
    }

    @AnyThread
    public static boolean registerModule(String str, ModuleFactory moduleFactory, boolean z) {
        return MUSModuleManager.registerModule(str, moduleFactory, z);
    }

    @AnyThread
    public static boolean hasJSBindingPlugin(String str) {
        return MUSCommonNativeBridge.hasGlobalJSBindingPlugin(str);
    }

    @MainThread
    public static void updateDelayedNativeRegister() {
        if (!sDelayedJobDone && UINodeRegistry.registerCustomMeasureNode()) {
            sDelayedJobDone = true;
        }
    }

    public static void resetDelayedNativeRegisterState() {
        sDelayedJobDone = false;
    }
}
