package com.alibaba.dingpaas.aim;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AIMTraceService {
    public abstract void registerTraceListener(AIMTraceListener aIMTraceListener);

    public static final class CppProxy extends AIMTraceService {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final AtomicBoolean destroyed = new AtomicBoolean(false);
        private final long nativeRef;

        private native void nativeDestroy(long j);

        private native void registerTraceListenerNative(long j, AIMTraceListener aIMTraceListener);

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

        @Override // com.alibaba.dingpaas.aim.AIMTraceService
        public void registerTraceListener(AIMTraceListener aIMTraceListener) {
            registerTraceListenerNative(this.nativeRef, aIMTraceListener);
        }
    }
}
