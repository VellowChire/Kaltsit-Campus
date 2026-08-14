package com.ali.user.open.core.task;

import android.webkit.CookieSyncManager;
import com.ali.user.open.core.AliMemberSDK;
import com.ali.user.open.core.callback.InitResultCallback;
import com.ali.user.open.core.config.ConfigManager;
import com.ali.user.open.core.context.KernelContext;
import com.ali.user.open.core.device.DeviceInfo;
import com.ali.user.open.core.exception.MemberSDKException;
import com.ali.user.open.core.service.MemberExecutorService;
import com.ali.user.open.core.service.RpcService;
import com.ali.user.open.core.service.StorageService;
import com.ali.user.open.core.service.UserTrackerService;
import com.ali.user.open.core.service.impl.ExecutorServiceImpl;
import com.ali.user.open.core.trace.SDKLogger;
import com.ali.user.open.core.util.CommonUtils;
import com.ali.user.open.core.util.ReflectionUtils;
import com.ali.user.open.tbauth.TbAuthLifecycleAdapter;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
public class InitTask implements Callable<Void> {
    private static final String TAG = "initTask";
    private InitResultCallback initResultCallback;

    public InitTask(InitResultCallback initResultCallback) {
        this.initResultCallback = initResultCallback;
    }

    private boolean initialize() {
        SDKLogger.m1851d(TAG, "sdk version = 4.7.1");
        initUtdid();
        try {
            CookieSyncManager.createInstance(KernelContext.getApplicationContext());
            if (!initializeCoreComponents()) {
                return false;
            }
            KernelContext.sdkInitialized = Boolean.TRUE;
            return true;
        } catch (Throwable th) {
            SDKLogger.m1853e(TAG, "fail to sync start", th);
            doWhenException(th);
            return false;
        }
    }

    private void initUtdid() {
        DeviceInfo.init(KernelContext.getApplicationContext());
    }

    private boolean initializeCoreComponents() {
        KernelContext.wrapServiceRegistry();
        ConfigManager.getInstance().init();
        if (!registerRpc() || !registerStorage()) {
            return false;
        }
        try {
            ((StorageService) AliMemberSDK.getService(StorageService.class)).getAppKey();
            ((StorageService) AliMemberSDK.getService(StorageService.class)).getUmid();
            ((StorageService) AliMemberSDK.getService(StorageService.class)).getWUA();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (!registerUserTrack()) {
            return false;
        }
        ReflectionUtils.invoke("com.ali.user.open.module.SessionModule", "init", null, null, null);
        ReflectionUtils.invoke("com.ali.user.open.oauth.module.OauthModule", "init", null, null, null);
        ReflectionUtils.invoke("com.ali.user.open.ucc.module.UccModule", "init", null, null, null);
        ReflectionUtils.invoke("com.ali.user.open.authorize.module.AuthorizeModule", "init", null, null, null);
        KernelContext.registerService(new Class[]{MemberExecutorService.class, ExecutorService.class}, new ExecutorServiceImpl(), null);
        loadDownload();
        boolean zLoadLogin = loadLogin();
        CommonUtils.sendUT("init_step_ucc_load_success");
        SDKLogger.m1851d(TAG, "INIT SUCCESS");
        return zLoadLogin;
    }

    @Override // java.util.concurrent.Callable
    public Void call() {
        ReentrantLock reentrantLock = KernelContext.initLock;
        reentrantLock.lock();
        try {
            asyncRun();
        } catch (Throwable th) {
            try {
                SDKLogger.m1853e(TAG, th.getMessage(), th);
                doWhenException(th);
                reentrantLock = KernelContext.initLock;
            } catch (Throwable th2) {
                KernelContext.initLock.unlock();
                throw th2;
            }
        }
        reentrantLock.unlock();
        return null;
    }

    private void asyncRun() {
        if (!initialize()) {
            SDKLogger.m1851d(TAG, "INIT FAILURE");
            KernelContext.executorService.postUITask(new Runnable() { // from class: com.ali.user.open.core.task.InitTask.1
                @Override // java.lang.Runnable
                public void run() {
                    if (InitTask.this.initResultCallback != null) {
                        InitTask.this.initResultCallback.onFailure(-1, "service register fail");
                    }
                }
            });
        } else {
            KernelContext.executorService.postUITask(new Runnable() { // from class: com.ali.user.open.core.task.InitTask.2
                @Override // java.lang.Runnable
                public void run() {
                    if (InitTask.this.initResultCallback != null) {
                        InitTask.this.initResultCallback.onSuccess();
                    }
                }
            });
            SDKLogger.m1851d(TAG, "INIT SUCCESS");
        }
    }

    private boolean registerStorage() {
        SDKLogger.m1851d(TAG, "registerStorage");
        try {
            KernelContext.isMini = false;
        } catch (Throwable unused) {
        }
        try {
            KernelContext.registerService(new Class[]{StorageService.class}, getServiceInstance("com.ali.user.open.securityguard.SecurityGuardWrapper", null, null), null);
            return true;
        } catch (NoSuchMethodError e) {
            e.printStackTrace();
            return false;
        }
    }

    private boolean registerRpc() {
        SDKLogger.m1851d(TAG, "registerRpc");
        try {
            KernelContext.registerService(new Class[]{RpcService.class}, getServiceInstance("com.ali.user.open.mtop.rpc.impl.MtopRpcServiceImpl", null, null), null);
            return true;
        } catch (NoSuchMethodError e) {
            e.printStackTrace();
            return false;
        }
    }

    private boolean registerUserTrack() {
        SDKLogger.m1851d(TAG, "registerUserTrack");
        try {
            KernelContext.registerService(new Class[]{UserTrackerService.class}, getServiceInstance("com.ali.user.open.ut.UserTrackerImpl", null, null), null);
            return true;
        } catch (NoSuchMethodError e) {
            e.printStackTrace();
            return false;
        }
    }

    private Object getServiceInstance(String str, String[] strArr, Object[] objArr) {
        try {
            return ReflectionUtils.newInstance(str, strArr, objArr);
        } catch (NoSuchMethodError e) {
            e.printStackTrace();
            return null;
        }
    }

    private boolean loadLogin() {
        SDKLogger.m1851d(TAG, "register login service");
        try {
            ReflectionUtils.invoke("com.ali.user.open.tbauth.TbAuthLifecycleAdapter", "init", null, TbAuthLifecycleAdapter.class, null);
        } catch (ClassNotFoundException unused) {
        }
        return true;
    }

    private boolean loadDownload() {
        SDKLogger.m1851d(TAG, "register download jsbridge");
        try {
            ReflectionUtils.invoke("com.ali.user.open.MemberDownload", "init", null, Class.forName("com.ali.user.open.MemberDownload"), null);
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public void doWhenException(Throwable th) {
        String string;
        int i;
        if (th instanceof MemberSDKException) {
            MemberSDKException memberSDKException = (MemberSDKException) th;
            i = memberSDKException.code;
            string = memberSDKException.message;
        } else {
            string = CommonUtils.toString(th);
            i = 10010;
        }
        CommonUtils.onFailure(this.initResultCallback, i, string);
    }
}
