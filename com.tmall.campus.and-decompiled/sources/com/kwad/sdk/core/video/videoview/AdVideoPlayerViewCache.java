package com.kwad.sdk.core.video.videoview;

import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class AdVideoPlayerViewCache {

    /* JADX INFO: renamed from: GI */
    private HashMap<String, WeakReference<TextureViewSurfaceTextureListenerC15175a>> f59647GI;

    public /* synthetic */ AdVideoPlayerViewCache(byte b) {
        this();
    }

    public enum Holder {
        INSTANCE;

        private AdVideoPlayerViewCache mInstance = new AdVideoPlayerViewCache(0);

        Holder() {
        }

        public final AdVideoPlayerViewCache getInstance() {
            return this.mInstance;
        }
    }

    public static AdVideoPlayerViewCache getInstance() {
        return Holder.INSTANCE.getInstance();
    }

    private AdVideoPlayerViewCache() {
        this.f59647GI = new HashMap<>(1);
    }

    /* JADX INFO: renamed from: a */
    public final void m69299a(String str, TextureViewSurfaceTextureListenerC15175a textureViewSurfaceTextureListenerC15175a) {
        this.f59647GI.put(str, new WeakReference<>(textureViewSurfaceTextureListenerC15175a));
    }

    public final void remove(String str) {
        this.f59647GI.remove(str);
    }

    /* JADX INFO: renamed from: ft */
    public final TextureViewSurfaceTextureListenerC15175a m69300ft(String str) {
        WeakReference<TextureViewSurfaceTextureListenerC15175a> weakReference = this.f59647GI.get(str);
        if (weakReference != null) {
            TextureViewSurfaceTextureListenerC15175a textureViewSurfaceTextureListenerC15175a = weakReference.get();
            if (textureViewSurfaceTextureListenerC15175a != null) {
                return textureViewSurfaceTextureListenerC15175a;
            }
            this.f59647GI.remove(str);
        }
        return null;
    }
}
