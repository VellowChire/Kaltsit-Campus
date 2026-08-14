package com.kwad.components.p890ad.splashscreen;

import com.kwad.components.p890ad.splashscreen.p969d.C13493a;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class SplashPlayModuleCache {

    /* JADX INFO: renamed from: GI */
    private HashMap<String, WeakReference<C13493a>> f57816GI;

    public /* synthetic */ SplashPlayModuleCache(byte b) {
        this();
    }

    public enum Holder {
        INSTANCE;

        private SplashPlayModuleCache mInstance = new SplashPlayModuleCache(0);

        Holder() {
        }

        public final SplashPlayModuleCache getInstance() {
            return this.mInstance;
        }
    }

    private SplashPlayModuleCache() {
        this.f57816GI = new HashMap<>(1);
    }
}
