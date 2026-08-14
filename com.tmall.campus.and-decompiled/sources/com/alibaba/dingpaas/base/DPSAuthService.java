package com.alibaba.dingpaas.base;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DPSAuthService {
    public abstract boolean addListener(DPSAuthListener dPSAuthListener);

    public abstract DPSConnectionStatus getConnectionStatus();

    public abstract DPSNetType getNetType();

    public abstract boolean isLocalLogin();

    public abstract boolean isNetworkAvailable();

    public abstract void kickout(int i, String str, DPSKickoutListener dPSKickoutListener);

    public abstract void login();

    public abstract void logout(DPSLogoutListener dPSLogoutListener);

    public abstract void removeAllListeners();

    public abstract boolean removeListener(DPSAuthListener dPSAuthListener);

    public static final class CppProxy extends DPSAuthService {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final AtomicBoolean destroyed = new AtomicBoolean(false);
        private final long nativeRef;

        private native boolean addListenerNative(long j, DPSAuthListener dPSAuthListener);

        private native DPSConnectionStatus getConnectionStatusNative(long j);

        private native DPSNetType getNetTypeNative(long j);

        private native boolean isLocalLoginNative(long j);

        private native boolean isNetworkAvailableNative(long j);

        private native void kickoutNative(long j, int i, String str, DPSKickoutListener dPSKickoutListener);

        private native void loginNative(long j);

        private native void logoutNative(long j, DPSLogoutListener dPSLogoutListener);

        private native void nativeDestroy(long j);

        private native void removeAllListenersNative(long j);

        private native boolean removeListenerNative(long j, DPSAuthListener dPSAuthListener);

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

        @Override // com.alibaba.dingpaas.base.DPSAuthService
        public boolean isNetworkAvailable() {
            return isNetworkAvailableNative(this.nativeRef);
        }

        @Override // com.alibaba.dingpaas.base.DPSAuthService
        public DPSNetType getNetType() {
            return getNetTypeNative(this.nativeRef);
        }

        @Override // com.alibaba.dingpaas.base.DPSAuthService
        public DPSConnectionStatus getConnectionStatus() {
            return getConnectionStatusNative(this.nativeRef);
        }

        @Override // com.alibaba.dingpaas.base.DPSAuthService
        public boolean isLocalLogin() {
            return isLocalLoginNative(this.nativeRef);
        }

        @Override // com.alibaba.dingpaas.base.DPSAuthService
        public void login() {
            loginNative(this.nativeRef);
        }

        @Override // com.alibaba.dingpaas.base.DPSAuthService
        public void logout(DPSLogoutListener dPSLogoutListener) {
            logoutNative(this.nativeRef, dPSLogoutListener);
        }

        @Override // com.alibaba.dingpaas.base.DPSAuthService
        public void kickout(int i, String str, DPSKickoutListener dPSKickoutListener) {
            kickoutNative(this.nativeRef, i, str, dPSKickoutListener);
        }

        @Override // com.alibaba.dingpaas.base.DPSAuthService
        public boolean addListener(DPSAuthListener dPSAuthListener) {
            return addListenerNative(this.nativeRef, dPSAuthListener);
        }

        @Override // com.alibaba.dingpaas.base.DPSAuthService
        public boolean removeListener(DPSAuthListener dPSAuthListener) {
            return removeListenerNative(this.nativeRef, dPSAuthListener);
        }

        @Override // com.alibaba.dingpaas.base.DPSAuthService
        public void removeAllListeners() {
            removeAllListenersNative(this.nativeRef);
        }
    }
}
