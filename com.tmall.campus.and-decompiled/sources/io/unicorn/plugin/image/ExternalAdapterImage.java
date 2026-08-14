package io.unicorn.plugin.image;

import androidx.annotation.NonNull;
import io.unicorn.embedding.engine.FlutterJNI;

/* JADX INFO: loaded from: classes8.dex */
public class ExternalAdapterImage {
    private ExternalAdapterImageProvider mProvider;

    public static final class SingleHolder {
        private static final ExternalAdapterImage INSTANCE = new ExternalAdapterImage();

        private SingleHolder() {
        }
    }

    public static ExternalAdapterImage instance() {
        return SingleHolder.INSTANCE;
    }

    private ExternalAdapterImage() {
        this.mProvider = null;
    }

    public void installProvider(@NonNull ExternalAdapterImageProvider externalAdapterImageProvider) {
        if (externalAdapterImageProvider != null) {
            this.mProvider = externalAdapterImageProvider;
            FlutterJNI.nativeInstallFlutterExternalAdapterImageProvider();
        }
    }

    public ExternalAdapterImageProvider getProvider() {
        return this.mProvider;
    }
}
