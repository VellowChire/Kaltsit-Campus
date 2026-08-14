package com.taobao.update.framework;

import android.app.Application;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.taobao.update.Config;
import com.taobao.update.activitymanager.ActivityLifecycleCallbacksImpl;
import com.taobao.update.adapter.ThreadExecutor;
import com.taobao.update.adapter.UIConfirm;
import com.taobao.update.adapter.UIToast;
import com.taobao.update.adapter.UserAction;
import com.taobao.update.adapter.impl.LogImpl;
import com.taobao.update.adapter.impl.ThreadExecutorImpl;
import com.taobao.update.adapter.impl.UIConfirmImpl;
import com.taobao.update.adapter.impl.UINotifyImpl;
import com.taobao.update.adapter.impl.UISysNotifyImpl;
import com.taobao.update.adapter.impl.UIToastImpl;
import com.taobao.update.utils.MainThreadExecutor;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes7.dex */
public class UpdateRuntime {
    public static int bundleUpdateMinDisk = 200;
    public static boolean forceInstallAfaterDownload;
    public static boolean installBundleAfterDownload;
    public static boolean popDialogBeforeInstall;
    public static String processName;
    public static String sAppName;
    public static Application sContext;
    public static String sGroup;
    public static int sLogoResourceId;
    public static String sTTid;

    public static void init(Application application, Config config) {
        sContext = application;
        sGroup = config.group;
        sTTid = config.ttid;
        if (!TextUtils.isEmpty(config.appName)) {
            sAppName = config.appName;
        } else {
            sAppName = application.getApplicationInfo().loadLabel(application.getPackageManager()).toString();
        }
        sContext.registerActivityLifecycleCallbacks(new ActivityLifecycleCallbacksImpl());
        UIConfirmImpl.sClickbg2Exit = false;
        Class[] clsArr = new Class[1];
        Class<UIToastImpl> cls = config.uiToastClass;
        if (cls == null) {
            cls = UIToastImpl.class;
        }
        clsArr[0] = cls;
        BeanFactory.registerClass(clsArr);
        Class<UISysNotifyImpl> cls2 = config.uiSysNotifyClass;
        if (cls2 == null) {
            cls2 = UISysNotifyImpl.class;
        }
        BeanFactory.registerClass("sysnotify", cls2);
        Class<UINotifyImpl> cls3 = config.uiNotifyClass;
        if (cls3 == null) {
            cls3 = UINotifyImpl.class;
        }
        BeanFactory.registerClass(AgooConstants.MESSAGE_NOTIFICATION, cls3);
        Class[] clsArr2 = new Class[1];
        Class<UIConfirmImpl> cls4 = config.uiConfirmClass;
        if (cls4 == null) {
            cls4 = UIConfirmImpl.class;
        }
        clsArr2[0] = cls4;
        BeanFactory.registerClass(clsArr2);
        Object logImpl = config.logImpl;
        if (logImpl == null) {
            logImpl = new LogImpl();
        }
        BeanFactory.registerInstance(logImpl);
        Object threadExecutorImpl = config.threadExecutorImpl;
        if (threadExecutorImpl == null) {
            threadExecutorImpl = new ThreadExecutorImpl();
        }
        BeanFactory.registerInstance(threadExecutorImpl);
        popDialogBeforeInstall = config.popDialogBeforeInstall;
        forceInstallAfaterDownload = config.forceInstallAfaterDownload;
        installBundleAfterDownload = config.installBundleAfterDownload;
        bundleUpdateMinDisk = config.bundleUpdateMinDisk;
        sLogoResourceId = sContext.getApplicationInfo().icon;
    }

    public static Application getContext() {
        return sContext;
    }

    public static void doUIAlertForConfirm(final String str, final UserAction userAction) {
        MainThreadExecutor.execute(new Runnable() { // from class: com.taobao.update.framework.UpdateRuntime.1
            @Override // java.lang.Runnable
            public void run() {
                UIConfirm uIConfirm = (UIConfirm) BeanFactory.getInstance(UIConfirm.class);
                if (uIConfirm != null) {
                    uIConfirm.alertForConfirm(str, userAction);
                } else {
                    Log.e("Updater", "UIConfirm is null");
                }
            }
        });
    }

    public static void toast(final String str) {
        MainThreadExecutor.execute(new Runnable() { // from class: com.taobao.update.framework.UpdateRuntime.2
            @Override // java.lang.Runnable
            public void run() {
                UIToast uIToast = (UIToast) BeanFactory.getInstance(UIToast.class);
                if (uIToast != null) {
                    uIToast.toast(str);
                }
            }
        });
    }

    public static void log(String str) {
        com.taobao.update.adapter.Log log = (com.taobao.update.adapter.Log) BeanFactory.getInstance(com.taobao.update.adapter.Log.class);
        if (log != null) {
            log.debug("update.sdk", str);
        } else {
            Log.d("update.sdk", str);
        }
    }

    public static void log(String str, Throwable th) {
        com.taobao.update.adapter.Log log = (com.taobao.update.adapter.Log) BeanFactory.getInstance(com.taobao.update.adapter.Log.class);
        if (log != null) {
            log.error("update.sdk", str, th);
        } else {
            Log.e("update.sdk", str, th);
        }
    }

    public static void execute(final Runnable runnable) {
        ThreadExecutor threadExecutor = (ThreadExecutor) BeanFactory.getInstance(ThreadExecutor.class);
        if (threadExecutor != null) {
            threadExecutor.execute(runnable);
        } else {
            new Thread(new Runnable() { // from class: com.taobao.update.framework.UpdateRuntime.3
                @Override // java.lang.Runnable
                public void run() {
                    Process.setThreadPriority(10);
                    runnable.run();
                }
            }).start();
        }
    }
}
