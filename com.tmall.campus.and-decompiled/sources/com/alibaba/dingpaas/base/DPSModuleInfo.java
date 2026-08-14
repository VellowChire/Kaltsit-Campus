package com.alibaba.dingpaas.base;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DPSModuleInfo {
    public abstract DPSModuleEventHandler getModuleEventHandler();

    public abstract String getModuleName();

    public static final class CppProxy extends DPSModuleInfo {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final AtomicBoolean destroyed = new AtomicBoolean(false);
        private final long nativeRef;

        private native DPSModuleEventHandler getModuleEventHandlerNative(long j);

        private native String getModuleNameNative(long j);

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

        @Override // com.alibaba.dingpaas.base.DPSModuleInfo
        public String getModuleName() {
            return getModuleNameNative(this.nativeRef);
        }

        @Override // com.alibaba.dingpaas.base.DPSModuleInfo
        public DPSModuleEventHandler getModuleEventHandler() {
            return getModuleEventHandlerNative(this.nativeRef);
        }
    }
}
