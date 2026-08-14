package com.taobao.android.weex_framework.util;

import android.app.Application;
import android.util.Log;
import com.alibaba.p035ha.bizerrorreporter.BizErrorReporter;
import com.alibaba.p035ha.bizerrorreporter.module.AggregationType;
import com.alibaba.p035ha.bizerrorreporter.module.BizErrorModule;
import com.taobao.android.weex_framework.BuildConfig;
import com.taobao.android.weex_framework.MUSEnvironment;
import java.util.Random;

/* JADX INFO: loaded from: classes6.dex */
public class RemoteException {
    private static final String LOG_TAG = "[Weex]ExceptionReport";
    private static final RemoteExceptionInterface sRemoteAdapter = makeDefault();

    public interface RemoteExceptionInterface {
        void reportException(String str, Throwable th);
    }

    private static RemoteExceptionInterface makeDefault() {
        try {
            return new RemoteExceptionInterface() { // from class: com.taobao.android.weex_framework.util.RemoteException.1
                private Random mRandom = new Random(System.currentTimeMillis());

                @Override // com.taobao.android.weex_framework.util.RemoteException.RemoteExceptionInterface
                public void reportException(String str, Throwable th) {
                    if (th == null) {
                        return;
                    }
                    try {
                        Application application = MUSEnvironment.getApplication();
                        if (application == null) {
                            Log.e(RemoteException.LOG_TAG, "report before init");
                            return;
                        }
                        int exceptionReportSampleRate = WeexConfigUtil.getExceptionReportSampleRate();
                        if (exceptionReportSampleRate <= 0) {
                            MUSLog.m78525e(RemoteException.LOG_TAG, "reportRemoteException disabled");
                            return;
                        }
                        int iNextInt = this.mRandom.nextInt(exceptionReportSampleRate);
                        if (iNextInt != 0) {
                            MUSLog.m78525e(RemoteException.LOG_TAG, "reportRemoteException skip: " + iNextInt + " in " + exceptionReportSampleRate);
                            return;
                        }
                        BizErrorModule bizErrorModule = new BizErrorModule();
                        bizErrorModule.aggregationType = AggregationType.STACK;
                        bizErrorModule.businessType = "WEEX2_NATIVE_EXCEPTION";
                        bizErrorModule.exceptionCode = "JavaException";
                        bizErrorModule.exceptionId = "0";
                        bizErrorModule.exceptionDetail = str == null ? "<empty>" : str;
                        bizErrorModule.exceptionVersion = BuildConfig.VERSION_NAME;
                        bizErrorModule.thread = Thread.currentThread();
                        bizErrorModule.throwable = th;
                        BizErrorReporter.getInstance().send(application, bizErrorModule);
                        MUSLog.m78525e(RemoteException.LOG_TAG, "reportRemoteException: " + str + ", " + th);
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                }
            };
        } catch (Throwable unused) {
            Log.e(LOG_TAG, "no BizErrorModule");
            return new NoopRemoteExceptionInterface();
        }
    }

    public static RemoteExceptionInterface getInstance() {
        return sRemoteAdapter;
    }

    public static class NoopRemoteExceptionInterface implements RemoteExceptionInterface {
        @Override // com.taobao.android.weex_framework.util.RemoteException.RemoteExceptionInterface
        public void reportException(String str, Throwable th) {
        }

        private NoopRemoteExceptionInterface() {
        }
    }
}
