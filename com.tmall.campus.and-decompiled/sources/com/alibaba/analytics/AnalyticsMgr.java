package com.alibaba.analytics;

import android.app.Application;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import com.alibaba.analytics.IAnalytics;
import com.alibaba.analytics.core.ClientVariables;
import com.alibaba.analytics.utils.AppInfoUtil;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.StringUtils;
import com.alibaba.analytics.version.UTBuildInfo;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.byazt.p545nl.PluginConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class AnalyticsMgr {
    public static Application application = null;
    public static WaitingHandler handler = null;
    public static HandlerThread handlerThread = null;
    public static IAnalytics iAnalytics = null;
    public static volatile boolean isInit = false;
    public static final Object sWaitServiceConnectedLock = new Object();
    public static final Object sWaitMainProcessLock = new Object();
    public static RunMode mode = RunMode.Service;
    public static boolean isNeedRestart = false;
    public static String appKey = null;
    public static String channel = null;
    public static String secret = null;
    public static boolean isSecurity = false;
    public static String appVersion = null;
    public static String userNick = null;
    public static String userId = null;
    public static String mUserSite = null;
    public static boolean isDebug = false;
    public static boolean isTurnOnRealTimeDebug = false;
    public static Map<String, String> updateSessionProperties = null;
    public static Map<String, String> realTimeDebugParams = null;
    public static final List<Entity> mRegisterList = Collections.synchronizedList(new ArrayList());
    public static Map<String, String> mGlobalArgsMap = new ConcurrentHashMap();
    public static boolean isBindSuccess = false;
    public static boolean isEncode = false;
    public static String mOpenid = null;
    public static int mDelaySecond = 10;
    public static ServiceConnection mConnection = new ServiceConnection() { // from class: com.alibaba.analytics.AnalyticsMgr.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Logger.m1865d("AnalyticsMgr", "onServiceConnected mConnection", AnalyticsMgr.mConnection);
            if (RunMode.Service == AnalyticsMgr.mode) {
                IAnalytics iAnalyticsAsInterface = IAnalytics.Stub.asInterface(iBinder);
                AnalyticsMgr.iAnalytics = iAnalyticsAsInterface;
                Logger.m1869i("AnalyticsMgr", "onServiceConnected iAnalytics", iAnalyticsAsInterface);
            }
            synchronized (AnalyticsMgr.sWaitServiceConnectedLock) {
                AnalyticsMgr.sWaitServiceConnectedLock.notifyAll();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Logger.m1865d("AnalyticsMgr", "[onServiceDisconnected]");
            synchronized (AnalyticsMgr.sWaitServiceConnectedLock) {
                AnalyticsMgr.sWaitServiceConnectedLock.notifyAll();
            }
            boolean unused = AnalyticsMgr.isNeedRestart = true;
        }
    };

    public static class Entity {
        public DimensionSet dimensionSet;
        public boolean isCommitDetail;
        public MeasureSet measureSet;
        public String module;
        public String monitorPoint;
    }

    public enum RunMode {
        Local,
        Service
    }

    public static void setDelaySecond(int i) {
        if (i < 0 || i > 30) {
            return;
        }
        mDelaySecond = i;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:7|(2:50|8)|12|(8:45|14|(1:53)(5:17|41|18|55|22)|25|26|34|35|36)|52|27|47|28|32|35|36) */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0082, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0083, code lost:
    
        com.alibaba.analytics.utils.Logger.m1868e("AnalyticsMgr", "4", r10);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void init(Application application2) {
        try {
        } catch (Throwable th) {
            Logger.m1873w("AnalyticsMgr", "5", th);
            Logger.m1873w("AnalyticsMgr", "isInit", Boolean.valueOf(isInit), PluginConstants.KEY_SDK_VERSION, UTBuildInfo.getInstance().getFullSDKVersion());
        }
        if (!isInit) {
            Logger.m1869i("AnalyticsMgr", "[init] start sdk_version", UTBuildInfo.getInstance().getFullSDKVersion());
            application = application2;
            HandlerThread handlerThread2 = new HandlerThread("Analytics_Client");
            handlerThread = handlerThread2;
            try {
                handlerThread2.start();
            } catch (Throwable th2) {
                Logger.m1868e("AnalyticsMgr", "1", th2);
            }
            Looper looper = null;
            for (int i = 0; i < 3; i++) {
                try {
                    looper = handlerThread.getLooper();
                    if (looper != null) {
                        break;
                    }
                    try {
                        Thread.sleep(10L);
                    } catch (Throwable th3) {
                        Logger.m1868e("AnalyticsMgr", "2", th3);
                    }
                } catch (Throwable th4) {
                    Logger.m1868e("AnalyticsMgr", "3", th4);
                    WaitingHandler waitingHandler = new WaitingHandler(looper);
                    handler = waitingHandler;
                    waitingHandler.postAtFrontOfQueue(new UtDelayInitTask());
                    isInit = true;
                    Logger.m1865d("AnalyticsMgr", "外面init完成");
                    Logger.m1873w("AnalyticsMgr", "isInit", Boolean.valueOf(isInit), PluginConstants.KEY_SDK_VERSION, UTBuildInfo.getInstance().getFullSDKVersion());
                }
                Logger.m1873w("AnalyticsMgr", "5", th);
                Logger.m1873w("AnalyticsMgr", "isInit", Boolean.valueOf(isInit), PluginConstants.KEY_SDK_VERSION, UTBuildInfo.getInstance().getFullSDKVersion());
            }
            WaitingHandler waitingHandler2 = new WaitingHandler(looper);
            handler = waitingHandler2;
            waitingHandler2.postAtFrontOfQueue(new UtDelayInitTask());
            isInit = true;
            Logger.m1865d("AnalyticsMgr", "外面init完成");
            Logger.m1873w("AnalyticsMgr", "isInit", Boolean.valueOf(isInit), PluginConstants.KEY_SDK_VERSION, UTBuildInfo.getInstance().getFullSDKVersion());
        } else {
            Logger.m1873w("AnalyticsMgr", "isInit", Boolean.valueOf(isInit), PluginConstants.KEY_SDK_VERSION, UTBuildInfo.getInstance().getFullSDKVersion());
        }
    }

    public static String getUid() {
        return userId;
    }

    public static void setChanel(String str) {
        if (checkInit()) {
            handler.postWatingTask(createSetChannelTask(str));
            channel = str;
        }
    }

    public static void setRequestAuthInfo(boolean z, boolean z2, String str, String str2) {
        if (checkInit()) {
            handler.postWatingTask(createSetRequestAuthTask(z, z2, str, str2));
            isSecurity = z;
            appKey = str;
            secret = str2;
            isEncode = z2;
        }
    }

    public static void turnOnRealTimeDebug(Map<String, String> map) {
        if (checkInit()) {
            handler.postWatingTask(createTurnOnRealTimeDebugTask(map));
            realTimeDebugParams = map;
            isTurnOnRealTimeDebug = true;
        }
    }

    public static void turnOffRealTimeDebug() {
        if (checkInit()) {
            handler.postWatingTask(createTurnOffRealTimeDebugTask());
            isTurnOnRealTimeDebug = false;
        }
    }

    public static void setAppVersion(String str) {
        Logger.m1869i("AnalyticsMgr", "aAppVersion", str);
        if (checkInit()) {
            handler.postWatingTask(createSetAppVersionTask(str));
            appVersion = str;
        }
    }

    public static void turnOnDebug() {
        Logger.m1869i("AnalyticsMgr", "turnOnDebug");
        if (checkInit()) {
            handler.postWatingTask(createTurnOnDebugTask());
            isDebug = true;
            Logger.setDebug(true);
        }
    }

    @Deprecated
    public static void updateUserAccount(String str, String str2, String str3) {
        updateUserAccount(str, str2, str3, null);
    }

    public static void updateUserAccount(String str, String str2, String str3, String str4) {
        Logger.m1869i("AnalyticsMgr", "userNick", str, "userId", str2, "openId", str3, "userSite", str4);
        if (checkInit()) {
            handler.postWatingTask(createUpdateUserAccountTask(str, str2, str3, str4));
            updateUserAccountWithOpenId(str, str2, str3, str4);
        }
    }

    public static void updateSessionProperties(Map<String, String> map) {
        if (checkInit()) {
            handler.postWatingTask(createUpdateSessionProperties(map));
            updateSessionProperties = map;
        }
    }

    public static String getValue(String str) {
        IAnalytics iAnalytics2 = iAnalytics;
        if (iAnalytics2 == null) {
            return null;
        }
        try {
            return iAnalytics2.getValue(str);
        } catch (Exception unused) {
            return null;
        }
    }

    public static void setSessionProperties(Map<String, String> map) {
        if (checkInit()) {
            handler.postWatingTask(createSetSessionPropertiesTask(map));
        }
    }

    public static void sessionTimeout() {
        if (checkInit()) {
            handler.postWatingTask(createSessionTimeoutTask());
        }
    }

    public static void onBackground() {
        if (checkInit()) {
            handler.postWatingTask(createOnBackgroundTask());
        }
    }

    public static void onForeground() {
        if (checkInit()) {
            handler.postWatingTask(createOnForegroundTask());
        }
    }

    public static void startMainProcess() {
        if (checkInit()) {
            handler.postWatingTask(createStartMainProcessTask(ClientVariables.getInstance().getTimestampElapsedRealtime()));
        }
    }

    public static boolean checkInit() {
        if (!isInit) {
            Logger.m1865d("AnalyticsMgr", "Please call init() before call other method");
        }
        return isInit;
    }

    public static void newLocalAnalytics() {
        mode = RunMode.Local;
        iAnalytics = new AnalyticsImp(application);
        Logger.m1873w("AnalyticsMgr", "Start AppMonitor Service failed,AppMonitor run in local Mode...");
    }

    public static boolean bindService() {
        boolean zBindService = false;
        if (application == null) {
            return false;
        }
        if (mode != RunMode.Service || !(zBindService = application.getApplicationContext().bindService(new Intent(application.getApplicationContext(), (Class<?>) AnalyticsService.class), mConnection, 1))) {
            newLocalAnalytics();
        }
        Logger.m1869i("AnalyticsMgr", "bindsuccess", Boolean.valueOf(zBindService));
        return zBindService;
    }

    public static void dispatchLocalHits() {
        if (checkInit()) {
            handler.postWatingTask(createDispatchLocalHitTask());
        }
    }

    public static void dispatchSaveCacheDataToLocal() {
        if (checkInit()) {
            handler.postWatingTask(createSaveCacheDataToLocalTask());
        }
    }

    public static Runnable createInitTask() {
        return new Runnable() { // from class: com.alibaba.analytics.AnalyticsMgr.2
            @Override // java.lang.Runnable
            public void run() {
                Logger.m1869i("AnalyticsMgr", "call Remote init start...");
                try {
                    AnalyticsMgr.iAnalytics.initUT();
                } catch (Throwable th) {
                    Logger.m1868e("AnalyticsMgr", "initut error", th);
                    AnalyticsMgr.newLocalAnalytics();
                    try {
                        AnalyticsMgr.iAnalytics.initUT();
                    } catch (Throwable th2) {
                        Logger.m1868e("AnalyticsMgr", "initut error", th2);
                    }
                }
                try {
                    ClientVariables.getInstance().setInitUTServer();
                } catch (Exception unused) {
                }
                Logger.m1869i("AnalyticsMgr", "call Remote init end");
            }
        };
    }

    public static void restart() {
        List<Entity> list;
        Map<String, String> map;
        Logger.m1865d("AnalyticsMgr", "[restart]");
        try {
            if (isNeedRestart) {
                isNeedRestart = false;
                newLocalAnalytics();
                createInitTask().run();
                createSetRequestAuthTask(isSecurity, isEncode, appKey, secret).run();
                createSetChannelTask(channel).run();
                createSetAppVersionTask(appVersion).run();
                createUpdateUserAccountTask(userNick, userId, mOpenid, mUserSite).run();
                createUpdateSessionProperties(updateSessionProperties).run();
                if (isDebug) {
                    createTurnOnDebugTask().run();
                }
                boolean z = isTurnOnRealTimeDebug;
                if (z && (map = realTimeDebugParams) != null) {
                    createSetSessionPropertiesTask(map).run();
                } else if (z) {
                    createTurnOffRealTimeDebugTask().run();
                }
                synchronized (mRegisterList) {
                    int i = 0;
                    while (true) {
                        try {
                            list = mRegisterList;
                        } catch (Throwable th) {
                            Logger.m1868e("AnalyticsMgr", "[RegisterTask.run]", th);
                        } finally {
                        }
                        if (i >= list.size()) {
                            break;
                        }
                        Entity entity = list.get(i);
                        if (entity != null) {
                            createRegisterTask(entity.module, entity.monitorPoint, entity.measureSet, entity.dimensionSet, entity.isCommitDetail).run();
                        }
                        i++;
                    }
                }
                for (Map.Entry<String, String> entry : mGlobalArgsMap.entrySet()) {
                    setGlobalProperty(entry.getKey(), entry.getValue());
                }
            }
        } catch (Throwable th2) {
            Logger.m1868e("AnalyticsMgr", "[restart]", th2);
        }
    }

    public static Runnable createTurnOnRealTimeDebugTask(final Map<String, String> map) {
        return new Runnable() { // from class: com.alibaba.analytics.AnalyticsMgr.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AnalyticsMgr.iAnalytics.turnOnRealTimeDebug(map);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        };
    }

    public static Runnable createTurnOffRealTimeDebugTask() {
        return new Runnable() { // from class: com.alibaba.analytics.AnalyticsMgr.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AnalyticsMgr.iAnalytics.turnOffRealTimeDebug();
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        };
    }

    public static Runnable createSetRequestAuthTask(final boolean z, final boolean z2, final String str, final String str2) {
        return new Runnable() { // from class: com.alibaba.analytics.AnalyticsMgr.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AnalyticsMgr.iAnalytics.setRequestAuthInfo(z, z2, str, str2);
                } catch (Throwable unused) {
                }
            }
        };
    }

    public static Runnable createSetChannelTask(final String str) {
        return new Runnable() { // from class: com.alibaba.analytics.AnalyticsMgr.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AnalyticsMgr.iAnalytics.setChannel(str);
                } catch (Throwable unused) {
                }
            }
        };
    }

    public static Runnable createRegisterTask(final String str, final String str2, final MeasureSet measureSet, final DimensionSet dimensionSet, final boolean z) {
        return new Runnable() { // from class: com.alibaba.analytics.AnalyticsMgr.7
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Logger.m1865d("register stat event", "module", str, " monitorPoint: ", str2);
                    AnalyticsMgr.iAnalytics.register4(str, str2, measureSet, dimensionSet, z);
                } catch (RemoteException e) {
                    AnalyticsMgr.handleRemoteException(e);
                }
            }
        };
    }

    public static Runnable createSetAppVersionTask(final String str) {
        return new Runnable() { // from class: com.alibaba.analytics.AnalyticsMgr.8
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AnalyticsMgr.iAnalytics.setAppVersion(str);
                } catch (Throwable unused) {
                }
            }
        };
    }

    public static Runnable createTurnOnDebugTask() {
        return new Runnable() { // from class: com.alibaba.analytics.AnalyticsMgr.9
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AnalyticsMgr.iAnalytics.turnOnDebug();
                } catch (Throwable unused) {
                }
            }
        };
    }

    public static Runnable createUpdateUserAccountTask(final String str, final String str2, final String str3, final String str4) {
        return new Runnable() { // from class: com.alibaba.analytics.AnalyticsMgr.10
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AnalyticsMgr.iAnalytics.updateUserAccount(str, str2, str3, str4);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        };
    }

    public static Runnable createUpdateSessionProperties(final Map<String, String> map) {
        return new Runnable() { // from class: com.alibaba.analytics.AnalyticsMgr.11
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AnalyticsMgr.iAnalytics.updateSessionProperties(map);
                } catch (Throwable unused) {
                }
            }
        };
    }

    public static Runnable createDispatchLocalHitTask() {
        return new Runnable() { // from class: com.alibaba.analytics.AnalyticsMgr.12
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AnalyticsMgr.iAnalytics.dispatchLocalHits();
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        };
    }

    public static Runnable createSaveCacheDataToLocalTask() {
        return new Runnable() { // from class: com.alibaba.analytics.AnalyticsMgr.13
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AnalyticsMgr.iAnalytics.saveCacheDataToLocal();
                } catch (RemoteException e) {
                    Logger.m1872w("AnalyticsMgr", e, new Object[0]);
                }
            }
        };
    }

    public static Runnable createSetSessionPropertiesTask(final Map<String, String> map) {
        return new Runnable() { // from class: com.alibaba.analytics.AnalyticsMgr.14
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AnalyticsMgr.iAnalytics.setSessionProperties(map);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        };
    }

    public static Runnable createSessionTimeoutTask() {
        return new Runnable() { // from class: com.alibaba.analytics.AnalyticsMgr.15
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AnalyticsMgr.iAnalytics.sessionTimeout();
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        };
    }

    public static Runnable createOnBackgroundTask() {
        return new Runnable() { // from class: com.alibaba.analytics.AnalyticsMgr.16
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Logger.m1865d("AnalyticsMgr", "onBackground");
                    AnalyticsMgr.iAnalytics.onBackground();
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        };
    }

    public static Runnable createOnForegroundTask() {
        return new Runnable() { // from class: com.alibaba.analytics.AnalyticsMgr.17
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Logger.m1865d("AnalyticsMgr", "onForeground");
                    AnalyticsMgr.iAnalytics.onForeground();
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        };
    }

    public static void handleRemoteException(Exception exc) {
        Logger.m1872w("AnalyticsMgr", exc, new Object[0]);
        if (exc instanceof DeadObjectException) {
            restart();
        }
    }

    public static class WaitingHandler extends Handler {
        public WaitingHandler(Looper looper) {
            super(looper);
        }

        public void postWatingTask(Runnable runnable) {
            if (runnable == null) {
                return;
            }
            try {
                Message messageObtain = Message.obtain();
                messageObtain.what = 1;
                messageObtain.obj = runnable;
                sendMessage(messageObtain);
            } catch (Throwable unused) {
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                Object obj = message.obj;
                if (obj != null && (obj instanceof Runnable)) {
                    try {
                        ((Runnable) obj).run();
                    } catch (Throwable th) {
                        Logger.m1867e("AnalyticsMgr", th, new Object[0]);
                    }
                }
            } catch (Throwable th2) {
                Logger.m1867e("AnalyticsMgr", th2, new Object[0]);
            }
            super.handleMessage(message);
        }
    }

    public static class UtDelayInitTask implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                Logger.m1869i("AnalyticsMgr", "延时启动任务");
                synchronized (AnalyticsMgr.sWaitMainProcessLock) {
                    int coreProcessWaitTime = AnalyticsMgr.getCoreProcessWaitTime();
                    if (coreProcessWaitTime > 0) {
                        Logger.m1869i("AnalyticsMgr", "delay " + coreProcessWaitTime + " second to start service,waiting...");
                        try {
                            AnalyticsMgr.sWaitMainProcessLock.wait(coreProcessWaitTime * 1000);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
                boolean unused = AnalyticsMgr.isBindSuccess = AnalyticsMgr.bindService();
                Logger.m1869i("AnalyticsMgr", "isBindSuccess", Boolean.valueOf(AnalyticsMgr.isBindSuccess));
                AnalyticsMgr.handler.postAtFrontOfQueue(new UTInitTimeoutTask());
            } catch (Throwable th) {
                Logger.m1868e("AnalyticsMgr", "6", th);
            }
        }
    }

    public static int getCoreProcessWaitTime() {
        String string = AppInfoUtil.getString(application.getApplicationContext(), "UTANALYTICS_REMOTE_SERVICE_DELAY_SECOND");
        int i = mDelaySecond;
        if (i < 0 || i > 30) {
            i = 10;
        }
        if (TextUtils.isEmpty(string)) {
            return i;
        }
        try {
            int iIntValue = Integer.valueOf(string).intValue();
            return (iIntValue < 0 || iIntValue > 30) ? i : iIntValue;
        } catch (Throwable unused) {
            return i;
        }
    }

    public static class UTInitTimeoutTask implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                if (AnalyticsMgr.isBindSuccess) {
                    Logger.m1869i("AnalyticsMgr", "delay 30 sec to wait the Remote service connected,waiting...");
                    synchronized (AnalyticsMgr.sWaitServiceConnectedLock) {
                        try {
                            AnalyticsMgr.sWaitServiceConnectedLock.wait(30000L);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
                if (AnalyticsMgr.iAnalytics == null) {
                    Logger.m1869i("AnalyticsMgr", "cannot get remote analytics object,new local object");
                    AnalyticsMgr.newLocalAnalytics();
                }
                AnalyticsMgr.createInitTask().run();
            } catch (Throwable th) {
                Logger.m1868e("AnalyticsMgr", "7", th);
            }
        }
    }

    public static void updateUserAccountWithOpenId(String str, String str2, String str3, String str4) {
        userNick = str;
        if (TextUtils.isEmpty(str2)) {
            userId = null;
            mOpenid = null;
        } else if (!TextUtils.isEmpty(str3) || !str2.equals(userId)) {
            userId = str2;
            mOpenid = str3;
        }
        mUserSite = str4;
    }

    public static void setGlobalProperty(String str, String str2) {
        if (checkInit()) {
            if (!StringUtils.isEmpty(str) && str2 != null) {
                mGlobalArgsMap.put(str, str2);
                handler.postWatingTask(createSetGlobalPropertyTask(str, str2));
            } else {
                Logger.m1868e("AnalyticsMgr", "setGlobalProperty", "key is null or key is empty or value is null,please check it!");
            }
        }
    }

    public static Runnable createSetGlobalPropertyTask(final String str, final String str2) {
        return new Runnable() { // from class: com.alibaba.analytics.AnalyticsMgr.18
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AnalyticsMgr.iAnalytics.setGlobalProperty(str, str2);
                } catch (RemoteException e) {
                    AnalyticsMgr.handleRemoteException(e);
                }
            }
        };
    }

    public static Runnable createStartMainProcessTask(final long j) {
        return new Runnable() { // from class: com.alibaba.analytics.AnalyticsMgr.20
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Logger.m1865d("AnalyticsMgr", "startMainProcess");
                    AnalyticsMgr.iAnalytics.startMainProcess(j);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        };
    }
}
