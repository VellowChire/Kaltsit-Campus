package com.p1574uc.webview.internal.interfaces;

import android.content.Context;
import com.p1574uc.webview.base.C23693f;
import com.p1574uc.webview.base.ErrorCode;
import com.p1574uc.webview.base.IExtender;
import com.p1574uc.webview.base.annotations.Interface;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Interface
public interface IStartupController extends IExtender {
    public static final String CORE_CLASS_STARTUP_CONTROLLER = "com.uc.sdk_glue.extension.StartupController";

    void checkAuthorization(Context context, String[] strArr);

    void checkCompatiable(String str, String str2);

    void initCoreEngine(Context context);

    void initCoreLauncherThread();

    void initIcu();

    void initWebViewProvider(Context context);

    boolean loadCoreLibrary(Context context, String str);

    void onDexReady(Context context);

    void onSdkReady();

    void preStartCoreEngine(Context context);

    void preloadCoreClass();

    /* JADX INFO: compiled from: U4Source */
    @Interface
    public static final class Instance {
        private static volatile IStartupController sInstance;

        public static final IStartupController get() {
            if (sInstance != null) {
                return sInstance;
            }
            synchronized (Instance.class) {
                if (sInstance != null) {
                    return sInstance;
                }
                try {
                    sInstance = (IStartupController) C23693f.m81569b(IStartupController.CORE_CLASS_STARTUP_CONTROLLER, "getInstance");
                } catch (Throwable th) {
                    ErrorCode.STARTUP_CTRL_NOT_FOUND.report(th);
                }
                return sInstance;
            }
        }
    }
}
