package com.alibaba.dingpaas.base;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DPSHttpSendRequestCallback {
    public abstract void onFailure(DPSGaeaHttpErrorResult dPSGaeaHttpErrorResult);

    public abstract void onSuccess(DPSGaeaHttpRequest dPSGaeaHttpRequest, DPSGaeaHttpResponse dPSGaeaHttpResponse);

    public static final class CppProxy extends DPSHttpSendRequestCallback {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final AtomicBoolean destroyed = new AtomicBoolean(false);
        private final long nativeRef;

        private native void nativeDestroy(long j);

        private native void onFailureNative(long j, DPSGaeaHttpErrorResult dPSGaeaHttpErrorResult);

        private native void onSuccessNative(long j, DPSGaeaHttpRequest dPSGaeaHttpRequest, DPSGaeaHttpResponse dPSGaeaHttpResponse);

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

        @Override // com.alibaba.dingpaas.base.DPSHttpSendRequestCallback
        public void onSuccess(DPSGaeaHttpRequest dPSGaeaHttpRequest, DPSGaeaHttpResponse dPSGaeaHttpResponse) {
            onSuccessNative(this.nativeRef, dPSGaeaHttpRequest, dPSGaeaHttpResponse);
        }

        @Override // com.alibaba.dingpaas.base.DPSHttpSendRequestCallback
        public void onFailure(DPSGaeaHttpErrorResult dPSGaeaHttpErrorResult) {
            onFailureNative(this.nativeRef, dPSGaeaHttpErrorResult);
        }
    }
}
