package io.unicorn.adapter;

import android.app.Application;
import androidx.annotation.Keep;
import com.taobao.android.weex_framework.util.MUSLog;
import io.unicorn.FlutterInjector;
import io.unicorn.embedding.engine.loader.FlutterLoader;

/* JADX INFO: loaded from: classes8.dex */
@Keep
public class UnicornAdapterJNI {
    private static final String TAG = "UnicornAdapterJNI";
    private volatile boolean mHasLoaded;

    public static final class SingleHolder {
        private static final UnicornAdapterJNI INSTANCE = new UnicornAdapterJNI();

        private SingleHolder() {
        }
    }

    public static UnicornAdapterJNI instance() {
        return SingleHolder.INSTANCE;
    }

    private UnicornAdapterJNI() {
        this.mHasLoaded = false;
    }

    public void init2(Application application) {
        try {
            FlutterInjector.instance().flutterLoader().startInitialization2(application.getApplicationContext());
            this.mHasLoaded = true;
        } catch (Throwable th) {
            MUSLog.m78528e(th);
        }
    }

    public void preloadSo() {
        FlutterLoader.loadSo();
    }

    public boolean libraryLoaded() {
        return this.mHasLoaded;
    }
}
