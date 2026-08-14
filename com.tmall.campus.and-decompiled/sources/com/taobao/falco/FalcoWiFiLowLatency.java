package com.taobao.falco;

import android.content.Context;
import android.net.wifi.WifiManager;
import android.os.Build;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.util.ALog;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.analysis.scene.SceneIdentifier;
import com.taobao.analysis.util.ThreadPoolExecutorFactory;
import com.taobao.android.ab.api.ABGlobal;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public class FalcoWiFiLowLatency {
    public static String LOCK_UNIQUE_TAG;
    public Context mContext;
    public SceneIdentifier.LifecycleListener mLifecycleListener;
    public NetworkStatusHelper.INetworkStatusChangeListener mStatusChangeListener;
    public WifiManager.WifiLock mWifiLock;
    public boolean mWifiLockStarted;

    public FalcoWiFiLowLatency() {
        this.mWifiLockStarted = false;
        this.mLifecycleListener = new SceneIdentifier.LifecycleListener() { // from class: com.taobao.falco.FalcoWiFiLowLatency.1
            @Override // com.taobao.analysis.scene.SceneIdentifier.LifecycleListener
            public void foreground() {
                FalcoWiFiLowLatency.this.startWifiWakeLock();
            }

            @Override // com.taobao.analysis.scene.SceneIdentifier.LifecycleListener
            public void background() {
                FalcoWiFiLowLatency.this.stopWifiWakeLock();
            }
        };
        this.mStatusChangeListener = new NetworkStatusHelper.INetworkStatusChangeListener() { // from class: com.taobao.falco.FalcoWiFiLowLatency.2
            @Override // anet.channel.status.NetworkStatusHelper.INetworkStatusChangeListener
            public void onNetworkStatusChanged(NetworkStatusHelper.NetworkStatus networkStatus) {
                if (networkStatus == NetworkStatusHelper.NetworkStatus.WIFI) {
                    FalcoWiFiLowLatency.this.startWifiWakeLock();
                } else {
                    FalcoWiFiLowLatency.this.stopWifiWakeLock();
                }
            }
        };
    }

    public static class Holder {
        public static final FalcoWiFiLowLatency INSTANCE = new FalcoWiFiLowLatency();
    }

    public static FalcoWiFiLowLatency getInstance() {
        return Holder.INSTANCE;
    }

    public void init(final Context context) {
        ThreadPoolExecutorFactory.submitFalcoScreenShotTask(new Runnable() { // from class: com.taobao.falco.FalcoWiFiLowLatency.3
            @Override // java.lang.Runnable
            public void run() {
                FalcoWiFiLowLatency.this.doInit(context);
            }
        });
    }

    public final void doInit(Context context) {
        if (FalcoUtils.isMainProcess(context)) {
            if (!ABGlobal.isFeatureOpened(context, "falco_wifi_low_latency")) {
                ALog.m356e("falco.WiFiLowLatency", "[init] falco_wifi_low_latency is not open.", null, new Object[0]);
                return;
            }
            LOCK_UNIQUE_TAG = "LockManager@" + UUID.randomUUID().toString();
            this.mContext = context;
            startWifiWakeLock();
            SceneIdentifier.registerLifecycleListener(this.mLifecycleListener);
            NetworkStatusHelper.addStatusChangeListener(this.mStatusChangeListener);
        }
    }

    public final void startWifiWakeLock() {
        ThreadPoolExecutorFactory.submitFalcoScreenShotTask(new Runnable() { // from class: com.taobao.falco.FalcoWiFiLowLatency.4
            @Override // java.lang.Runnable
            public void run() {
                if (!NetworkStatusHelper.getStatus().isWifi() || SceneIdentifier.isAppBackground()) {
                    return;
                }
                FalcoWiFiLowLatency.this.doStartWifiWakeLock();
            }
        });
    }

    public final void doStartWifiWakeLock() {
        if (this.mWifiLockStarted) {
            return;
        }
        ALog.m356e("falco.WiFiLowLatency", "[startWifiWakeLock] wifi wake lock.", null, new Object[0]);
        WifiManager wifiManager = (WifiManager) this.mContext.getSystemService(UtilityImpl.NET_TYPE_WIFI);
        if (Build.VERSION.SDK_INT >= 29) {
            this.mWifiLock = wifiManager.createWifiLock(4, LOCK_UNIQUE_TAG);
        } else {
            this.mWifiLock = wifiManager.createWifiLock(3, LOCK_UNIQUE_TAG);
        }
        this.mWifiLock.acquire();
        this.mWifiLockStarted = true;
    }

    public final void stopWifiWakeLock() {
        ThreadPoolExecutorFactory.submitFalcoScreenShotTask(new Runnable() { // from class: com.taobao.falco.FalcoWiFiLowLatency.5
            @Override // java.lang.Runnable
            public void run() {
                FalcoWiFiLowLatency.this.doStopWifiWakeLock();
            }
        });
    }

    public final void doStopWifiWakeLock() {
        if (this.mWifiLockStarted) {
            ALog.m356e("falco.WiFiLowLatency", "[stopWifiWakeLock] release lock.", null, new Object[0]);
            WifiManager.WifiLock wifiLock = this.mWifiLock;
            if (wifiLock != null && wifiLock.isHeld()) {
                this.mWifiLock.release();
                this.mWifiLock = null;
            }
            this.mWifiLockStarted = false;
        }
    }
}
