package com.dingtalk.gaea.android.bridge;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public abstract class NetworkInterfaceMonitorManager {
    public abstract NetworkInterfaceMonitor getNetworkInterfaceMonitorProvider();

    public abstract void setNetworkInterfaceMonitorProvider(NetworkInterfaceMonitor networkInterfaceMonitor);

    public static NetworkInterfaceMonitorManager sharedManager() {
        return CppProxy.sharedManager();
    }

    public static final class CppProxy extends NetworkInterfaceMonitorManager {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final AtomicBoolean destroyed = new AtomicBoolean(false);
        private final long nativeRef;

        private native NetworkInterfaceMonitor getNetworkInterfaceMonitorProviderNative(long j);

        private native void nativeDestroy(long j);

        private native void setNetworkInterfaceMonitorProviderNative(long j, NetworkInterfaceMonitor networkInterfaceMonitor);

        public static native NetworkInterfaceMonitorManager sharedManager();

        private CppProxy(long j) {
            if (j == 0) {
                throw new RuntimeException("nativeRef is zero");
            }
            this.nativeRef = j;
        }

        public void djinniPrivateDestroy() {
            if (this.destroyed.getAndSet(true)) {
                return;
            }
            nativeDestroy(this.nativeRef);
        }

        public void finalize() throws Throwable {
            djinniPrivateDestroy();
            super.finalize();
        }

        @Override // com.dingtalk.gaea.android.bridge.NetworkInterfaceMonitorManager
        public void setNetworkInterfaceMonitorProvider(NetworkInterfaceMonitor networkInterfaceMonitor) {
            setNetworkInterfaceMonitorProviderNative(this.nativeRef, networkInterfaceMonitor);
        }

        @Override // com.dingtalk.gaea.android.bridge.NetworkInterfaceMonitorManager
        public NetworkInterfaceMonitor getNetworkInterfaceMonitorProvider() {
            return getNetworkInterfaceMonitorProviderNative(this.nativeRef);
        }
    }
}
