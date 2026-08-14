package com.taobao.accs.init;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import android.text.TextUtils;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.asp.PrefsIPCChannel;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.connection.ConnectionServiceManager;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AppMonitorAdapter;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.ForeBackManager;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.aranger.ARanger;
import java.io.Serializable;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class Launcher_InitAgooLifecycle implements Serializable {
    private static final String TAG = "Launcher_InitAgooLifecycle";
    public static Class<?> adaemonClazz;
    public static long coldLaunchTimeInMill;
    public static boolean hasConnected;
    public static boolean mADaemonValid;
    private String mAppKey;
    private int mMode = 0;
    private String mProcess;

    static {
        try {
            adaemonClazz = Class.forName("com.taobao.adaemon.ADaemon");
            mADaemonValid = true;
        } catch (Exception unused) {
            mADaemonValid = false;
        }
        hasConnected = false;
    }

    public void init(Application application, HashMap<String, Object> map) {
        Context applicationContext = application.getApplicationContext();
        GlobalClientInfo.mContext = applicationContext;
        UtilityImpl.debug(applicationContext);
        String str = TAG;
        ALog.m78457i(str, "init", new Object[0]);
        parseMap(map);
        ARanger.init(application);
        coldLaunch(application);
        if (UtilityImpl.isMainProcess(application)) {
            launchInMain(application, map);
            return;
        }
        ALog.m78456e(str, "Launcher_InitAgooLifecycle in " + this.mProcess, new Object[0]);
    }

    private void parseMap(HashMap<String, Object> map) {
        try {
            int iIntValue = ((Integer) map.get("envIndex")).intValue();
            this.mProcess = (String) map.get("process");
            this.mAppKey = (String) map.get("onlineAppKey");
            boolean z = true;
            if (iIntValue == 1) {
                this.mAppKey = (String) map.get("preAppKey");
                this.mMode = 1;
            } else {
                boolean z2 = iIntValue == 2;
                if (iIntValue != 3) {
                    z = false;
                }
                if (z2 | z) {
                    this.mAppKey = (String) map.get("dailyAppkey");
                    this.mMode = 2;
                }
            }
        } catch (Throwable th) {
            ALog.m78455e(TAG, "init get param error", th, new Object[0]);
        }
        if (TextUtils.isEmpty(this.mAppKey)) {
            this.mAppKey = "21646297";
            this.mMode = 0;
        }
    }

    private void coldLaunch(Context context) {
        boolean zIsMainProcess = UtilityImpl.isMainProcess(context);
        if ((!zIsMainProcess || UtilityImpl.isChannelProcessAlive(context)) && (!UtilityImpl.isChannelProcess(context) || UtilityImpl.isMainProcessAlive(context))) {
            return;
        }
        if (ConnectionServiceManager.getInstance().isEnabled(context)) {
            ConnectionServiceManager.getInstance().coldLaunch();
        }
        if (zIsMainProcess) {
            coldLaunchTimeInMill = SystemClock.elapsedRealtime();
        }
    }

    private void launchInMain(Application application, HashMap<String, Object> map) {
        ALog.m78456e(TAG, "Launcher_InitAgooLifecycle in main", new Object[0]);
        ForeBackManager.getManager().initialize(application);
        GlobalClientInfo.getInstance(application).setRemoteAppReceiver("default", Launcher_InitAccs.mAppReceiver);
        ACCSManager.setAppkey(application, this.mAppKey, this.mMode);
        try {
            ARanger.addComponentAuthority(new ComponentName(application, PrefsIPCChannel.CORE_CONTENT_PROVIDER), UtilityImpl.getChannelProcessName(application));
        } catch (Throwable th) {
            ALog.m78455e(TAG, "addComponentAuthority error", th, new Object[0]);
        }
        if (ConnectionServiceManager.getInstance().isAllWeather()) {
            new Launcher_InitAccs().initImpl(application, map, 15);
        }
        if (mADaemonValid) {
            try {
                adaemonClazz.getMethod("initializeLifecycle", Context.class).invoke(null, application);
            } catch (Exception e) {
                ALog.m78455e(TAG, "adaemon initializeLifecycle error", e, new Object[0]);
            }
        }
        if (ConnectionServiceManager.getInstance().isAllWeather()) {
            return;
        }
        registerConnReceiver(GlobalClientInfo.mContext);
    }

    private void registerConnReceiver(final Context context) {
        ThreadPoolExecutorFactory.execute(new Runnable() { // from class: com.taobao.accs.init.Launcher_InitAgooLifecycle.1
            @Override // java.lang.Runnable
            public void run() {
                BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.taobao.accs.init.Launcher_InitAgooLifecycle.1.1
                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context2, Intent intent) {
                        try {
                            if (((TaoBaseService.ConnectInfo) intent.getExtras().get(Constants.KEY_CONNECT_INFO)).connected) {
                                Launcher_InitAgooLifecycle.monitorConnected();
                                context2.unregisterReceiver(this);
                            }
                        } catch (Throwable th) {
                            ALog.m78455e(Launcher_InitAgooLifecycle.TAG, "registerConnReceiver err", th, new Object[0]);
                        }
                    }
                };
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction(Constants.ACTION_CONNECT_INFO);
                context.registerReceiver(broadcastReceiver, intentFilter);
            }
        });
    }

    public static synchronized void monitorConnected() {
        try {
            if (hasConnected) {
                return;
            }
            hasConnected = true;
            if (coldLaunchTimeInMill > 0) {
                final long jElapsedRealtime = SystemClock.elapsedRealtime() - coldLaunchTimeInMill;
                ALog.m78456e(TAG, "accs connected, spent " + jElapsedRealtime, new Object[0]);
                if (jElapsedRealtime > 10000) {
                    AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_COLD_LAUNCH_TIME, "", jElapsedRealtime);
                } else {
                    ThreadPoolExecutorFactory.getScheduledExecutor().schedule(new Runnable() { // from class: com.taobao.accs.init.Launcher_InitAgooLifecycle.2
                        @Override // java.lang.Runnable
                        public void run() {
                            AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_COLD_LAUNCH_TIME, "", jElapsedRealtime);
                        }
                    }, 10L, TimeUnit.SECONDS);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
