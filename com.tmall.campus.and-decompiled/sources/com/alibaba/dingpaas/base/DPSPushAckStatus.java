package com.alibaba.dingpaas.base;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DPSPushAckStatus {
    public abstract void ackException();

    public abstract void ackInvalid();

    public abstract void ackStatus(int i);

    public abstract void ackSuccess();

    public static final class CppProxy extends DPSPushAckStatus {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final AtomicBoolean destroyed = new AtomicBoolean(false);
        private final long nativeRef;

        private native void ackExceptionNative(long j);

        private native void ackInvalidNative(long j);

        private native void ackStatusNative(long j, int i);

        private native void ackSuccessNative(long j);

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

        @Override // com.alibaba.dingpaas.base.DPSPushAckStatus
        public void ackSuccess() {
            ackSuccessNative(this.nativeRef);
        }

        @Override // com.alibaba.dingpaas.base.DPSPushAckStatus
        public void ackInvalid() {
            ackInvalidNative(this.nativeRef);
        }

        @Override // com.alibaba.dingpaas.base.DPSPushAckStatus
        public void ackException() {
            ackExceptionNative(this.nativeRef);
        }

        @Override // com.alibaba.dingpaas.base.DPSPushAckStatus
        public void ackStatus(int i) {
            ackStatusNative(this.nativeRef, i);
        }
    }
}
