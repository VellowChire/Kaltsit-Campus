package com.taobao.monitor.impl.data.network;

import com.taobao.monitor.impl.trace.DispatcherManager;
import com.taobao.monitor.impl.trace.IDispatcher;
import com.taobao.monitor.impl.trace.NetworkStageDispatcher;
import com.taobao.network.lifecycle.IMtopLifecycle;
import com.taobao.network.lifecycle.INetworkLifecycle;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class NetworkLifecycleImpl implements INetworkLifecycle, IMtopLifecycle {
    public NetworkStageDispatcher stageDispatcher = null;

    @Override // com.taobao.network.lifecycle.INetworkLifecycle
    public void onEvent(String str, String str2, Map<String, Object> map) {
    }

    @Override // com.taobao.network.lifecycle.INetworkLifecycle
    public void onValidRequest(String str, String str2, Map<String, Object> map) {
    }

    public NetworkLifecycleImpl() {
        init();
    }

    public final void init() {
        IDispatcher<?> dispatcher = DispatcherManager.getDispatcher("NETWORK_STAGE_DISPATCHER");
        if (dispatcher instanceof NetworkStageDispatcher) {
            this.stageDispatcher = (NetworkStageDispatcher) dispatcher;
        }
    }

    @Override // com.taobao.network.lifecycle.INetworkLifecycle
    public void onRequest(String str, String str2, Map<String, Object> map) {
        if (DispatcherManager.isEmpty(this.stageDispatcher)) {
            return;
        }
        this.stageDispatcher.dispatchNetworkStage(0);
    }

    @Override // com.taobao.network.lifecycle.INetworkLifecycle
    public void onFinished(String str, Map<String, Object> map) {
        if (DispatcherManager.isEmpty(this.stageDispatcher)) {
            return;
        }
        this.stageDispatcher.dispatchNetworkStage(1);
    }
}
