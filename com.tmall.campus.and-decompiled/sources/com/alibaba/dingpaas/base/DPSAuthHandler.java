package com.alibaba.dingpaas.base;

import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DPSAuthHandler {
    public abstract DPSAuthListener onGetAuthListener();

    public abstract HashMap<String, String> onGetRegHeader();

    public static final class CppProxy extends DPSAuthHandler {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final AtomicBoolean destroyed = new AtomicBoolean(false);
        private final long nativeRef;

        private native void nativeDestroy(long j);

        private native DPSAuthListener onGetAuthListenerNative(long j);

        private native HashMap<String, String> onGetRegHeaderNative(long j);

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

        @Override // com.alibaba.dingpaas.base.DPSAuthHandler
        public HashMap<String, String> onGetRegHeader() {
            return onGetRegHeaderNative(this.nativeRef);
        }

        @Override // com.alibaba.dingpaas.base.DPSAuthHandler
        public DPSAuthListener onGetAuthListener() {
            return onGetAuthListenerNative(this.nativeRef);
        }
    }
}
