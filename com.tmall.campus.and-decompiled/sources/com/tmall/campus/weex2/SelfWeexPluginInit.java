package com.tmall.campus.weex2;

import android.annotation.SuppressLint;
import android.app.Application;
import com.alibaba.analytics.utils.Logger;
import com.taobao.android.weex.WeexEngineConfig;
import com.taobao.android.weex.WeexFactory;
import com.taobao.android.weex_ability.AlicdnImageProvider;
import com.taobao.android.weex_framework.util.MUSLog;
import com.tmall.campus.weex2.module.WeexBridgeModule;
import com.tmall.campus.weex2.platformview.WeexAdPlatformView;
import io.unicorn.adapter.UnicornAdapterJNI;
import io.unicorn.plugin.image.ExternalAdapterImage;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"RestrictedApi"})
public class SelfWeexPluginInit {
    public static void setupUnicornConfig(Application application) {
    }

    public static void setupWeexFrameworkConfig(Application application) {
        WeexEngineConfig.navAdapter = NavAdapter.class;
    }

    public static void initWeexFramework(Application application) {
        WeexFactory.engine().registerModule("weexBridge", WeexBridgeModule.class);
        WeexFactory.engine().registerPlatformView("weexad", WeexAdPlatformView.class);
    }

    public static void initUnicorn(Application application) {
        if (!UnicornAdapterJNI.instance().libraryLoaded()) {
            UnicornAdapterJNI.instance().init2(application);
        } else {
            Logger.m1868e(MUSLog.TAG, "AppWeexEngineAutoInit.initUnicornEngine already loaded so");
        }
        if (ExternalAdapterImage.instance().getProvider() == null) {
            ExternalAdapterImage.instance().installProvider(new AlicdnImageProvider());
        }
    }
}
