package com.alibaba.dingpaas.base;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DPSUtService {
    public abstract boolean addListener(DPSUtListener dPSUtListener);

    public abstract void removeAllListeners();

    public abstract boolean removeListener(DPSUtListener dPSUtListener);

    public static final class CppProxy extends DPSUtService {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final AtomicBoolean destroyed = new AtomicBoolean(false);
        private final long nativeRef;

        private native boolean addListenerNative(long j, DPSUtListener dPSUtListener);

        private native void nativeDestroy(long j);

        private native void removeAllListenersNative(long j);

        private native boolean removeListenerNative(long j, DPSUtListener dPSUtListener);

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

        @Override // com.alibaba.dingpaas.base.DPSUtService
        public boolean addListener(DPSUtListener dPSUtListener) {
            return addListenerNative(this.nativeRef, dPSUtListener);
        }

        @Override // com.alibaba.dingpaas.base.DPSUtService
        public boolean removeListener(DPSUtListener dPSUtListener) {
            return removeListenerNative(this.nativeRef, dPSUtListener);
        }

        @Override // com.alibaba.dingpaas.base.DPSUtService
        public void removeAllListeners() {
            removeAllListenersNative(this.nativeRef);
        }
    }
}
