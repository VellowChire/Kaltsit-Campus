package com.taobao.android.weex_ability.p1468xr;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.alibaba.android.split.core.splitinstall.SplitInstallManager;
import com.alibaba.android.split.core.splitinstall.SplitInstallSessionState;
import com.android.tools.bundleInfo.BundleInfoManager;
import com.taobao.android.weex_framework.util.MUSLog;
import com.taobao.appbundle.AppBundle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class XRInitializer {
    public static final String FEATURE = "TB3DSpace";
    private static final String TAG = "XRInitializer";
    private List<WeakReference<FeatureInstallStateUpdatedListener>> mInstallListenerQueue;
    private SplitInstallManager mSplitInstallManager;
    private boolean hasLoaded = false;
    private boolean isAppOSInited = false;
    private int mSessionId = Integer.MIN_VALUE;

    public interface OnFetchBundleListener {
        void onFetchFailed();

        void onFetchSuccess();
    }

    private boolean isFeatureInstalled(String str) {
        return false;
    }

    public void destroy() {
    }

    public static /* synthetic */ SplitInstallManager access$500(XRInitializer xRInitializer) {
        xRInitializer.getClass();
        return null;
    }

    public XRInitializer() {
        try {
            AppBundle.Companion.instance().getFakeManager();
            this.mInstallListenerQueue = new ArrayList(4);
            MUSLog.m78531i(TAG, "fatal error. failed to get split manager.");
        } catch (Throwable th) {
            MUSLog.m78531i(TAG, "fatal error. failed to create XRInitializer: " + th.getMessage());
        }
    }

    public void loadWith3DSpaceActivity(Context context, @NonNull OnFetchBundleListener onFetchBundleListener) {
        if (this.hasLoaded) {
            MUSLog.m78525e(TAG, "already loaded...");
        } else if (BundleInfoManager.instance().getDynamicFeatureInfo(FEATURE) == null) {
            injectXROS(onFetchBundleListener);
        } else {
            onFetchBundleListener.onFetchFailed();
            MUSLog.m78525e(TAG, "failed to fetch(code: 0x001)");
        }
    }

    /* JADX INFO: renamed from: com.taobao.android.weex_ability.xr.XRInitializer$1 */
    public class C204151 extends BroadcastReceiver {
        final /* synthetic */ OnFetchBundleListener val$listener;

        public C204151(OnFetchBundleListener onFetchBundleListener) {
            this.val$listener = onFetchBundleListener;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            XRInitializer.this.injectXROS(this.val$listener);
            XRInitializer.this.hasLoaded = false;
            LocalBroadcastManager.getInstance(context.getApplicationContext()).unregisterReceiver(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void injectXROS(final OnFetchBundleListener onFetchBundleListener) {
        try {
            Class.forName("com.taobao.android.weex.plugin.xr.XREnvironment").getDeclaredMethod("setup", Runnable.class, Runnable.class).invoke(null, new Runnable() { // from class: com.taobao.android.weex_ability.xr.XRInitializer.2
                @Override // java.lang.Runnable
                public void run() {
                    if (onFetchBundleListener != null) {
                        XRInitializer.this.isAppOSInited = true;
                        onFetchBundleListener.onFetchSuccess();
                    }
                }
            }, new Runnable() { // from class: com.taobao.android.weex_ability.xr.XRInitializer.3
                @Override // java.lang.Runnable
                public void run() {
                    if (onFetchBundleListener != null) {
                        XRInitializer.this.isAppOSInited = false;
                        onFetchBundleListener.onFetchFailed();
                    }
                }
            });
        } catch (Throwable th) {
            onFetchBundleListener.onFetchFailed();
            MUSLog.m78526e(TAG, "failed to inject xr os environment because of " + th.getMessage(), th);
        }
    }

    public boolean isAppOSInited() {
        return this.isAppOSInited;
    }

    public static class FeatureInstallStateUpdatedListener {
        private final OnFetchBundleListener mListener;
        private final WeakReference<XRInitializer> mWeakHost;

        public FeatureInstallStateUpdatedListener(XRInitializer xRInitializer, OnFetchBundleListener onFetchBundleListener) {
            this.mWeakHost = new WeakReference<>(xRInitializer);
            this.mListener = onFetchBundleListener;
        }

        public void onStateUpdate(SplitInstallSessionState splitInstallSessionState) {
            XRInitializer xRInitializer = this.mWeakHost.get();
            if (xRInitializer != null) {
                if (XRInitializer.isUIThread()) {
                    if (splitInstallSessionState.sessionId() == xRInitializer.mSessionId) {
                        try {
                            int iStatus = splitInstallSessionState.status();
                            if (iStatus == 5) {
                                this.mListener.onFetchSuccess();
                                XRInitializer.access$500(xRInitializer);
                                throw null;
                            }
                            if (iStatus == 6) {
                                this.mListener.onFetchFailed();
                                XRInitializer.access$500(xRInitializer);
                                throw null;
                            }
                            MUSLog.m78521d(XRInitializer.TAG, "update fetch state: " + splitInstallSessionState.status() + " | " + splitInstallSessionState.moduleNames().toString());
                            return;
                        } catch (Throwable th) {
                            MUSLog.m78521d(XRInitializer.TAG, "unknown error:" + th.getMessage());
                            return;
                        }
                    }
                    return;
                }
                MUSLog.m78525e(XRInitializer.TAG, "fatal error. onStateUpdate called on wrong thread: " + Thread.currentThread().getName());
                return;
            }
            MUSLog.m78525e(XRInitializer.TAG, "fatal error. host object recycled...");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isUIThread() {
        return Looper.getMainLooper() == Looper.myLooper();
    }
}
