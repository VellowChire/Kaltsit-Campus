package anet.channel.util;

import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.flow.FlowManager;
import anet.channel.flow.FlowStatHelper;
import anet.channel.fulltrace.AnalysisFactory;
import anet.channel.monitor.caton.CatonStatHelper;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.dispatch.AmdcPriorityHelper;
import anet.channel.thread.ThreadPoolExecutorFactory;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.application.common.ApmManager;
import com.taobao.application.common.IApmEventListener;

/* JADX INFO: loaded from: classes.dex */
public class GlobalAppListener {
    public static GlobalAppLifecycleListener globalAppListener = new GlobalAppLifecycleListener();

    public static void registerApmGlobalAppEventListener() {
        if (globalAppListener == null) {
            globalAppListener = new GlobalAppLifecycleListener();
        }
        globalAppListener.registerAll();
        ApmManager.addApmEventListener(new IApmEventListener() { // from class: anet.channel.util.GlobalAppListener.1
            @Override // com.taobao.application.common.IApmEventListener
            public void onEvent(int i) {
                if (i == 1) {
                    GlobalAppListener.notifyApmListener(false);
                } else {
                    if (i != 2) {
                        return;
                    }
                    GlobalAppListener.notifyApmListener(true);
                }
            }
        });
        ALog.m356e("awcn.GlobalAppListener", "GlobalAppListener, register globalAppListener success! ", null, new Object[0]);
    }

    public static void notifyApmListener(final boolean z) {
        ALog.m356e("awcn.GlobalAppListener", "GlobalAppListener, notifyListener", null, "foreground", Boolean.valueOf(z));
        AnalysisFactory.getV3Instance().recordAppStatus("ApmLifecycle", z ? "foreground" : AtomString.ATOM_EXT_background);
        ThreadPoolExecutorFactory.submitScheduledTask(new Runnable() { // from class: anet.channel.util.GlobalAppListener.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (z) {
                        GlobalAppListener.globalAppListener.forground();
                    } else {
                        GlobalAppListener.globalAppListener.background();
                    }
                } catch (Exception e) {
                    ALog.m355e("awcn.GlobalAppListener", "GlobalAppListener, notifyListener exception.", null, e, new Object[0]);
                }
            }
        });
    }

    public static class GlobalAppLifecycleListener implements NetworkStatusHelper.INetworkStatusChangeListener, NetworkStatusHelper.IVpnProxyStatusChangeListener {
        public void registerAll() {
            NetworkStatusHelper.addStatusChangeListener(this);
            NetworkStatusHelper.registerVpnProxyStatusListener(this);
        }

        @Override // anet.channel.status.NetworkStatusHelper.INetworkStatusChangeListener
        public void onNetworkStatusChanged(NetworkStatusHelper.NetworkStatus networkStatus) {
            ALog.m356e("awcn.GlobalAppListener", "GlobalAppListener，onNetworkStatusChanged. networkStatus=" + networkStatus, null, new Object[0]);
            CatonStatHelper.updateNetworkChange(true);
            FlowStatHelper.dueToNetworkChangedFlowStat(networkStatus);
            long jCurrentTimeMillis = System.currentTimeMillis();
            GlobalAppRuntimeInfo.setNetworkStatusChangedTime(jCurrentTimeMillis);
            GlobalAppRuntimeInfo.setStatusChangedTime(jCurrentTimeMillis);
        }

        public void forground() {
            ALog.m356e("awcn.GlobalAppListener", "GlobalAppListener, enter forground", null, new Object[0]);
            FlowStatHelper.dueToForgroundFlowStat();
            CatonStatHelper.commitCatonStat();
        }

        public void background() {
            ALog.m356e("awcn.GlobalAppListener", "GlobalAppListener, enter background", null, new Object[0]);
            AmdcPriorityHelper.updateFile("bg");
            FlowStatHelper.dueToBackgroundFlowStat();
            CatonStatHelper.shutdownThread();
            CatonStatHelper.commitFgCatonStat();
            NetworkStatusHelper.curVpnChangeCount.set(0);
            FlowManager.commitWifiFgUseCellReqStatic(null, FlowManager.curUseCellFlow, 0);
        }

        @Override // anet.channel.status.NetworkStatusHelper.IVpnProxyStatusChangeListener
        public void onVpnProxyStatusChanged(boolean z, boolean z2) {
            ALog.m356e("awcn.GlobalAppListener", "GlobalAppListener,onVpnProxyStatusChanged", null, new Object[0]);
            GlobalAppRuntimeInfo.setStatusChangedTime(System.currentTimeMillis());
        }
    }
}
