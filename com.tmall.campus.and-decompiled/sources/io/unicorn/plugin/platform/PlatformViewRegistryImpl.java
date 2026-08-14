package io.unicorn.plugin.platform;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class PlatformViewRegistryImpl implements PlatformViewRegistry {
    private final Map<String, PlatformViewFactory> viewFactories = new HashMap();

    public static void preloadClass() {
    }

    @Override // io.unicorn.plugin.platform.PlatformViewRegistry
    public boolean registerViewFactory(String str, PlatformViewFactory platformViewFactory) {
        this.viewFactories.put(str, platformViewFactory);
        return true;
    }

    public PlatformViewFactory getFactory(String str) {
        return this.viewFactories.get(str);
    }
}
