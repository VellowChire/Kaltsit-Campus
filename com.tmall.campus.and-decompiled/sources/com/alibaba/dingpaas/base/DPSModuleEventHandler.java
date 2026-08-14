package com.alibaba.dingpaas.base;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DPSModuleEventHandler {
    public abstract void onAppDidEnterBackground();

    public abstract void onAppWillEnterForeground();

    public abstract void onBeforeEngineStart(String str);

    public abstract void onBeforeManagerCreate(DPSUserId dPSUserId);

    public abstract void onEngineReleased();

    public abstract void onEngineStarted();

    public abstract DPSAuthHandler onGetAuthHandler(DPSUserId dPSUserId);

    public abstract ArrayList<DPSSyncProtocolInfo> onGetSyncProtocolInfo();

    public abstract void onInitModuleForUser(DPSUserId dPSUserId, DPSModuleEventHandlerCallback dPSModuleEventHandlerCallback, DPSServiceProvider dPSServiceProvider);

    public abstract void onManagerCreateFinished(DPSUserId dPSUserId, DPSError dPSError);

    public abstract void onReleaseManager(DPSUserId dPSUserId);

    public static final class CppProxy extends DPSModuleEventHandler {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final AtomicBoolean destroyed = new AtomicBoolean(false);
        private final long nativeRef;

        private native void nativeDestroy(long j);

        private native void onAppDidEnterBackgroundNative(long j);

        private native void onAppWillEnterForegroundNative(long j);

        private native void onBeforeEngineStartNative(long j, String str);

        private native void onBeforeManagerCreateNative(long j, DPSUserId dPSUserId);

        private native void onEngineReleasedNative(long j);

        private native void onEngineStartedNative(long j);

        private native DPSAuthHandler onGetAuthHandlerNative(long j, DPSUserId dPSUserId);

        private native ArrayList<DPSSyncProtocolInfo> onGetSyncProtocolInfoNative(long j);

        private native void onInitModuleForUserNative(long j, DPSUserId dPSUserId, DPSModuleEventHandlerCallback dPSModuleEventHandlerCallback, DPSServiceProvider dPSServiceProvider);

        private native void onManagerCreateFinishedNative(long j, DPSUserId dPSUserId, DPSError dPSError);

        private native void onReleaseManagerNative(long j, DPSUserId dPSUserId);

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

        @Override // com.alibaba.dingpaas.base.DPSModuleEventHandler
        public void onBeforeEngineStart(String str) {
            onBeforeEngineStartNative(this.nativeRef, str);
        }

        @Override // com.alibaba.dingpaas.base.DPSModuleEventHandler
        public void onEngineStarted() {
            onEngineStartedNative(this.nativeRef);
        }

        @Override // com.alibaba.dingpaas.base.DPSModuleEventHandler
        public void onBeforeManagerCreate(DPSUserId dPSUserId) {
            onBeforeManagerCreateNative(this.nativeRef, dPSUserId);
        }

        @Override // com.alibaba.dingpaas.base.DPSModuleEventHandler
        public void onInitModuleForUser(DPSUserId dPSUserId, DPSModuleEventHandlerCallback dPSModuleEventHandlerCallback, DPSServiceProvider dPSServiceProvider) {
            onInitModuleForUserNative(this.nativeRef, dPSUserId, dPSModuleEventHandlerCallback, dPSServiceProvider);
        }

        @Override // com.alibaba.dingpaas.base.DPSModuleEventHandler
        public void onManagerCreateFinished(DPSUserId dPSUserId, DPSError dPSError) {
            onManagerCreateFinishedNative(this.nativeRef, dPSUserId, dPSError);
        }

        @Override // com.alibaba.dingpaas.base.DPSModuleEventHandler
        public void onReleaseManager(DPSUserId dPSUserId) {
            onReleaseManagerNative(this.nativeRef, dPSUserId);
        }

        @Override // com.alibaba.dingpaas.base.DPSModuleEventHandler
        public void onAppDidEnterBackground() {
            onAppDidEnterBackgroundNative(this.nativeRef);
        }

        @Override // com.alibaba.dingpaas.base.DPSModuleEventHandler
        public void onAppWillEnterForeground() {
            onAppWillEnterForegroundNative(this.nativeRef);
        }

        @Override // com.alibaba.dingpaas.base.DPSModuleEventHandler
        public void onEngineReleased() {
            onEngineReleasedNative(this.nativeRef);
        }

        @Override // com.alibaba.dingpaas.base.DPSModuleEventHandler
        public DPSAuthHandler onGetAuthHandler(DPSUserId dPSUserId) {
            return onGetAuthHandlerNative(this.nativeRef, dPSUserId);
        }

        @Override // com.alibaba.dingpaas.base.DPSModuleEventHandler
        public ArrayList<DPSSyncProtocolInfo> onGetSyncProtocolInfo() {
            return onGetSyncProtocolInfoNative(this.nativeRef);
        }
    }
}
