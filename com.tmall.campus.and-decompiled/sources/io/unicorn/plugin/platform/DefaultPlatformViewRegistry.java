package io.unicorn.plugin.platform;

import android.text.TextUtils;
import com.taobao.android.weex_framework.p1469ui.UINodeRegistry;
import com.taobao.android.weex_framework.util.WeexTracing;
import io.unicorn.embedding.engine.FlutterJNI;
import io.unicorn.plugin.platformview.PlatformViewInputFactory;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class DefaultPlatformViewRegistry {
    private static volatile DefaultPlatformViewRegistry sInstance;
    private final Map<String, PlatformViewFactory> viewFactories;

    private DefaultPlatformViewRegistry() {
        HashMap map = new HashMap();
        this.viewFactories = map;
        map.put("input", new PlatformViewInputFactory());
    }

    public static DefaultPlatformViewRegistry getInstance() {
        if (sInstance == null) {
            synchronized (DefaultPlatformViewRegistry.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new DefaultPlatformViewRegistry();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public boolean registerViewFactory(String str, PlatformViewFactory platformViewFactory) {
        if (this.viewFactories.containsKey(str)) {
            return false;
        }
        this.viewFactories.put(str, platformViewFactory);
        return true;
    }

    public void registerBuiltInPlatformViews(PlatformViewRegistry platformViewRegistry, FlutterJNI flutterJNI) {
        WeexTracing.begin("registerPlatformView");
        for (Map.Entry<String, PlatformViewFactory> entry : this.viewFactories.entrySet()) {
            if (platformViewRegistry.registerViewFactory(entry.getKey(), entry.getValue())) {
                flutterJNI.registerPlatformView(entry.getKey());
            }
        }
        for (String str : UINodeRegistry.getAllPlatformViewTypes()) {
            if (!TextUtils.isEmpty(str)) {
                flutterJNI.registerPlatformView(str);
            }
        }
        WeexTracing.end("registerPlatformView");
    }
}
