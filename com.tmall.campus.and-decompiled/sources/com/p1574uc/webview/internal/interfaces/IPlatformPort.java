package com.p1574uc.webview.internal.interfaces;

import com.p1574uc.webview.base.IExtender;
import com.p1574uc.webview.base.annotations.Interface;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Interface
public interface IPlatformPort extends IExtender {
    void onDestroy();

    void onLowMemory();

    void onOrientationChanged();

    void onPause();

    void onResume();

    void onScreenLock();

    void onScreenUnLock();

    void onTrimMemory(int i);

    void onWindowSizeChanged();

    /* JADX INFO: compiled from: U4Source */
    @Interface
    public static final class Instance {
        private static volatile IPlatformPort sInstance;

        public static void set(IPlatformPort iPlatformPort) {
            sInstance = iPlatformPort;
        }

        public static IPlatformPort get() {
            return sInstance;
        }
    }
}
