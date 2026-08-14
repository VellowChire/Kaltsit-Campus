package com.alipay.android.phone.mobilesdk.socketcraft.platform.threadpool;

import com.alipay.android.phone.mobilesdk.socketcraft.integrated.threadpool.MPaaSNetworkAsyncTaskExecutor;
import com.alipay.android.phone.mobilesdk.socketcraft.platform.PlatformUtil;
import com.alipay.android.phone.mobilesdk.socketcraft.platform.logcat.SCLogCatUtil;

/* JADX INFO: loaded from: classes2.dex */
public class SCNetworkAsyncTaskExecutorFactory {
    private static final String MPAAS_THREAD_POOL_IMPL = "com.alipay.android.phone.mobilesdk.socketcraft.integrated.threadpool.MPaaSNetworkAsyncTaskExecutor";
    private static SCNetworkAsyncTaskExecutor scNetworkAsyncTaskExecutor;

    public static final SCNetworkAsyncTaskExecutor getInstance() {
        SCNetworkAsyncTaskExecutor sCNetworkAsyncTaskExecutor = scNetworkAsyncTaskExecutor;
        if (sCNetworkAsyncTaskExecutor != null) {
            return sCNetworkAsyncTaskExecutor;
        }
        synchronized (SCNetworkAsyncTaskExecutorFactory.class) {
            try {
                SCNetworkAsyncTaskExecutor sCNetworkAsyncTaskExecutor2 = scNetworkAsyncTaskExecutor;
                if (sCNetworkAsyncTaskExecutor2 != null) {
                    return sCNetworkAsyncTaskExecutor2;
                }
                if (PlatformUtil.isAndroidMPaaSPlatform()) {
                    try {
                        SCNetworkAsyncTaskExecutor sCNetworkAsyncTaskExecutor3 = (SCNetworkAsyncTaskExecutor) MPaaSNetworkAsyncTaskExecutor.class.newInstance();
                        scNetworkAsyncTaskExecutor = sCNetworkAsyncTaskExecutor3;
                        return sCNetworkAsyncTaskExecutor3;
                    } catch (Throwable th) {
                        SCLogCatUtil.error("SCNetworkAsyncTaskExecutorFactory", String.format("Instance class: %s error", MPAAS_THREAD_POOL_IMPL), th);
                    }
                }
                if (scNetworkAsyncTaskExecutor == null) {
                    scNetworkAsyncTaskExecutor = new DefaultSCNetworkAsyncTaskExecutor();
                }
                return scNetworkAsyncTaskExecutor;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
