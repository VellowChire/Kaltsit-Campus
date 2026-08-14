package com.taobao.falco;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import anet.channel.util.ALog;
import com.taobao.analysis.util.ThreadPoolExecutorFactory;
import com.taobao.application.common.Apm$OnAppLaunchListener;
import com.taobao.application.common.ApmManager;
import com.taobao.falco.FalcoNativePageLifecycleCallbacks;
import com.taobao.monitor.procedure.IProcedure;
import com.taobao.monitor.procedure.ProcedureManagerProxy;
import java.util.HashMap;
import mtopsdk.xstate.util.XStateConstants;

/* JADX INFO: loaded from: classes6.dex */
public class FalcoEnvironmentInjector implements Apm$OnAppLaunchListener, FalcoNativePageLifecycleCallbacks.ActivityLifeCycleCallback, FalcoNativePageLifecycleCallbacks.FragmentLifeCycleCallback {
    public final FalcoEnvironmentImpl mEnvironment;

    @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.ActivityLifeCycleCallback
    public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
    }

    @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.ActivityLifeCycleCallback
    public void onActivityDestroyed(@NonNull Activity activity) {
    }

    @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.ActivityLifeCycleCallback
    public void onActivityPaused(@NonNull Activity activity) {
    }

    @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.ActivityLifeCycleCallback
    public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
    }

    @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.ActivityLifeCycleCallback
    public void onActivityStarted(@NonNull Activity activity) {
    }

    @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.ActivityLifeCycleCallback
    public void onActivityStopped(@NonNull Activity activity) {
    }

    @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.FragmentLifeCycleCallback
    public void onFragmentCreated(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
    }

    @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.FragmentLifeCycleCallback
    public void onFragmentDestroyed(FragmentManager fragmentManager, Fragment fragment) {
    }

    @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.FragmentLifeCycleCallback
    public void onFragmentPaused(FragmentManager fragmentManager, Fragment fragment) {
    }

    @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.FragmentLifeCycleCallback
    public void onFragmentPreAttached(FragmentManager fragmentManager, Fragment fragment, Context context) {
    }

    @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.FragmentLifeCycleCallback
    public void onFragmentSaveInstanceState(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
    }

    @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.FragmentLifeCycleCallback
    public void onFragmentStarted(FragmentManager fragmentManager, Fragment fragment) {
    }

    @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.FragmentLifeCycleCallback
    public void onFragmentStopped(FragmentManager fragmentManager, Fragment fragment) {
    }

    public FalcoEnvironmentInjector(FalcoEnvironmentImpl falcoEnvironmentImpl) {
        this.mEnvironment = falcoEnvironmentImpl;
    }

    public void init() {
        ApmManager.addAppLaunchListener(this);
        FalcoNativePageLifecycleCallbacks.getInstance().registerActivityLifeCycleCallback(this);
        FalcoNativePageLifecycleCallbacks.getInstance().registerFragmentLifeCycleCallback(this);
        injectEnvToApm(ProcedureManagerProxy.PROXY.getCurrentActivityProcedure(), true);
        injectEnvToApm(ProcedureManagerProxy.PROXY.getCurrentFragmentProcedure(), true);
    }

    @Override // com.taobao.application.common.IAppLaunchListener
    public void onLaunchChanged(int i, int i2) {
        injectEnvToApm(ProcedureManagerProxy.PROXY.getLauncherProcedure(), false);
    }

    @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.ActivityLifeCycleCallback
    public void onActivityResumed(@NonNull Activity activity) {
        injectEnvToApm(ProcedureManagerProxy.PROXY.getActivityProcedure(activity), true);
    }

    @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.FragmentLifeCycleCallback
    public void onFragmentResumed(FragmentManager fragmentManager, Fragment fragment) {
        injectEnvToApm(ProcedureManagerProxy.PROXY.getFragmentProcedure(fragment), true);
    }

    public final void injectEnvToApm(final IProcedure iProcedure, final boolean z) {
        if (iProcedure == null) {
            ALog.m356e("falco.env.injector", "[injectEnvToApm] procedure is null", null, new Object[0]);
        } else {
            ThreadPoolExecutorFactory.submitFalcoEnvTask(new Runnable() { // from class: com.taobao.falco.FalcoEnvironmentInjector.1
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    HashMap map = new HashMap(45);
                    map.put("envFalcoId", FalcoEnvironmentInjector.this.mEnvironment.falcoId());
                    FalcoMemoryInfo falcoMemoryInfoMemoryInfo = FalcoEnvironmentInjector.this.mEnvironment.memoryInfo();
                    map.put("memTotal", Long.valueOf(falcoMemoryInfoMemoryInfo.memTotal));
                    map.put("memFree", Long.valueOf(falcoMemoryInfoMemoryInfo.memFree));
                    map.put("appMemUsage", Long.valueOf(falcoMemoryInfoMemoryInfo.javaMemUsage));
                    FalcoCPUInfo falcoCPUInfoCpuInfo = FalcoEnvironmentInjector.this.mEnvironment.cpuInfo();
                    map.put("cpuCores", Integer.valueOf(falcoCPUInfoCpuInfo.cpuCores));
                    map.put("deviceCpuUsage", Float.valueOf(falcoCPUInfoCpuInfo.deviceCpuUsage));
                    map.put("appCpuUsage", Float.valueOf(falcoCPUInfoCpuInfo.appCpuUsage));
                    FalcoStorageInfo falcoStorageInfoStorageInfo = FalcoEnvironmentInjector.this.mEnvironment.storageInfo();
                    map.put("diskTotal", Long.valueOf(falcoStorageInfoStorageInfo.diskTotal));
                    map.put("diskFree", Long.valueOf(falcoStorageInfoStorageInfo.diskFree));
                    FalcoNetworkInfo falcoNetworkInfoNetworkInfo = FalcoEnvironmentInjector.this.mEnvironment.networkInfo();
                    map.put(XStateConstants.KEY_NETTYPE, falcoNetworkInfoNetworkInfo.netType);
                    map.put("apn", falcoNetworkInfoNetworkInfo.apn);
                    map.put("wifiSsid", falcoNetworkInfoNetworkInfo.wifiSsid);
                    map.put("carrier", falcoNetworkInfoNetworkInfo.carrier);
                    map.put("isAirplaneMode", Integer.valueOf(falcoNetworkInfoNetworkInfo.isAirplaneMode));
                    map.put("isWifiEnabled", Integer.valueOf(falcoNetworkInfoNetworkInfo.isWifiEnabled));
                    map.put("isWifiRestricted", Integer.valueOf(falcoNetworkInfoNetworkInfo.isWifiRestricted));
                    map.put("isCellularRestricted", Integer.valueOf(falcoNetworkInfoNetworkInfo.isCellularRestricted));
                    map.put("proxyType", Integer.valueOf(falcoNetworkInfoNetworkInfo.proxyType));
                    map.put("ipStack", Integer.valueOf(falcoNetworkInfoNetworkInfo.ipStack));
                    FalcoNetworkMetrics falcoNetworkMetricsNetworkMetrics = FalcoEnvironmentInjector.this.mEnvironment.networkMetrics();
                    map.put("srttAvgCDN", Double.valueOf(falcoNetworkMetricsNetworkMetrics.srttAvgCDN));
                    map.put("srttMaxCDN", Double.valueOf(falcoNetworkMetricsNetworkMetrics.srttMaxCDN));
                    map.put("srttMinCDN", Double.valueOf(falcoNetworkMetricsNetworkMetrics.srttMinCDN));
                    map.put("srttAvgIDC", Double.valueOf(falcoNetworkMetricsNetworkMetrics.srttAvgIDC));
                    map.put("srttMaxIDC", Double.valueOf(falcoNetworkMetricsNetworkMetrics.srttMaxIDC));
                    map.put("srttMinIDC", Double.valueOf(falcoNetworkMetricsNetworkMetrics.srttMinIDC));
                    map.put("frttAvgCDN", Double.valueOf(falcoNetworkMetricsNetworkMetrics.frttAvgCDN));
                    map.put("frttMaxCDN", Double.valueOf(falcoNetworkMetricsNetworkMetrics.frttMaxCDN));
                    map.put("frttMinCDN", Double.valueOf(falcoNetworkMetricsNetworkMetrics.frttMinCDN));
                    map.put("frttAvgIDC", Double.valueOf(falcoNetworkMetricsNetworkMetrics.frttAvgIDC));
                    map.put("frttMaxIDC", Double.valueOf(falcoNetworkMetricsNetworkMetrics.frttMaxIDC));
                    map.put("frttMinIDC", Double.valueOf(falcoNetworkMetricsNetworkMetrics.frttMinIDC));
                    map.put("lossratioAvgCDN", Double.valueOf(falcoNetworkMetricsNetworkMetrics.lossratioAvgCDN));
                    map.put("lossratioMaxCDN", Double.valueOf(falcoNetworkMetricsNetworkMetrics.lossratioMaxCDN));
                    map.put("lossratioAvgIDC", Double.valueOf(falcoNetworkMetricsNetworkMetrics.lossratioAvgIDC));
                    map.put("lossratioMaxIDC", Double.valueOf(falcoNetworkMetricsNetworkMetrics.lossratioMaxIDC));
                    map.put("recentWinCount", Long.valueOf(falcoNetworkMetricsNetworkMetrics.recentWinCount));
                    map.put("recentWinFail", Long.valueOf(falcoNetworkMetricsNetworkMetrics.recentWinFail));
                    map.put("recentWinBWE", Long.valueOf(falcoNetworkMetricsNetworkMetrics.recentWinBWE));
                    map.put("mtuCDN", Long.valueOf(falcoNetworkMetricsNetworkMetrics.mtuCDN));
                    map.put("mtuIDC", Long.valueOf(falcoNetworkMetricsNetworkMetrics.mtuIDC));
                    map.put("signalDBM", Integer.valueOf(falcoNetworkMetricsNetworkMetrics.signalDBM));
                    map.put("signalRSSI", Integer.valueOf(falcoNetworkMetricsNetworkMetrics.signalRSSI));
                    map.put("signalSINR", Integer.valueOf(falcoNetworkMetricsNetworkMetrics.signalSINR));
                    map.put("score", Integer.valueOf(falcoNetworkMetricsNetworkMetrics.score));
                    if (!z) {
                        map.put("temperature", Integer.valueOf(FalcoEnvironmentInjector.this.mEnvironment.batteryInfo().temperature));
                    }
                    ALog.m356e("falco.env.injector", "[injectEnvToApm] spend time: " + (System.currentTimeMillis() - jCurrentTimeMillis), null, new Object[0]);
                    iProcedure.addProperty("additional_env", map);
                }
            });
        }
    }
}
