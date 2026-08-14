package com.alibaba.dingpaas.base;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DPSManager {
    public abstract DPSAuthService getAuthService();

    public abstract DPSRpcService getRpcService();

    public abstract DPSSyncService getSyncService();

    public abstract DPSUserId getUserId();

    public abstract DPSUtService getUtService();

    public static final class CppProxy extends DPSManager {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final AtomicBoolean destroyed = new AtomicBoolean(false);
        private final long nativeRef;

        private native DPSAuthService getAuthServiceNative(long j);

        private native DPSRpcService getRpcServiceNative(long j);

        private native DPSSyncService getSyncServiceNative(long j);

        private native DPSUserId getUserIdNative(long j);

        private native DPSUtService getUtServiceNative(long j);

        private native void nativeDestroy(long j);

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

        @Override // com.alibaba.dingpaas.base.DPSManager
        public DPSUserId getUserId() {
            return getUserIdNative(this.nativeRef);
        }

        @Override // com.alibaba.dingpaas.base.DPSManager
        public DPSAuthService getAuthService() {
            return getAuthServiceNative(this.nativeRef);
        }

        @Override // com.alibaba.dingpaas.base.DPSManager
        public DPSSyncService getSyncService() {
            return getSyncServiceNative(this.nativeRef);
        }

        @Override // com.alibaba.dingpaas.base.DPSManager
        public DPSRpcService getRpcService() {
            return getRpcServiceNative(this.nativeRef);
        }

        @Override // com.alibaba.dingpaas.base.DPSManager
        public DPSUtService getUtService() {
            return getUtServiceNative(this.nativeRef);
        }
    }
}
