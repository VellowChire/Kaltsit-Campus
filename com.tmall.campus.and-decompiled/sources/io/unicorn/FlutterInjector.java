package io.unicorn;

import androidx.annotation.NonNull;
import io.unicorn.embedding.engine.loader.FlutterLoader;

/* JADX INFO: loaded from: classes8.dex */
public final class FlutterInjector {
    private FlutterLoader flutterLoader;
    private boolean shouldLoadNative;

    public static class Holder {
        private static final FlutterInjector instance = new FlutterInjector(true, new FlutterLoader());

        private Holder() {
        }
    }

    public static FlutterInjector instance() {
        return Holder.instance;
    }

    private FlutterInjector(boolean z, @NonNull FlutterLoader flutterLoader) {
        this.shouldLoadNative = z;
        this.flutterLoader = flutterLoader;
    }

    public boolean shouldLoadNative() {
        return this.shouldLoadNative;
    }

    @NonNull
    public FlutterLoader flutterLoader() {
        return this.flutterLoader;
    }
}
