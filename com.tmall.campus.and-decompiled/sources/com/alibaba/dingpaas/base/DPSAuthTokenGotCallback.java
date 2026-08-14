package com.alibaba.dingpaas.base;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DPSAuthTokenGotCallback {
    public abstract void onFailure(int i, String str);

    public abstract void onSuccess(DPSAuthToken dPSAuthToken);

    public static final class CppProxy extends DPSAuthTokenGotCallback {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final AtomicBoolean destroyed = new AtomicBoolean(false);
        private final long nativeRef;

        private native void nativeDestroy(long j);

        private native void onFailureNative(long j, int i, String str);

        private native void onSuccessNative(long j, DPSAuthToken dPSAuthToken);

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

        @Override // com.alibaba.dingpaas.base.DPSAuthTokenGotCallback
        public void onSuccess(DPSAuthToken dPSAuthToken) {
            onSuccessNative(this.nativeRef, dPSAuthToken);
        }

        @Override // com.alibaba.dingpaas.base.DPSAuthTokenGotCallback
        public void onFailure(int i, String str) {
            onFailureNative(this.nativeRef, i, str);
        }
    }
}
