package com.bykv.p828vk.component.ttvideo.player;

/* JADX INFO: loaded from: classes4.dex */
@JNINamespace("PLAYER")
public class NativeObject {
    protected long mNativeObj = 0;

    private native void nativeRelease(long j);

    public void finalize() throws Throwable {
    }

    public synchronized void release() {
        long j = this.mNativeObj;
        if (j != 0) {
            nativeRelease(j);
            this.mNativeObj = 0L;
        }
    }

    public void setNativeObj(long j) {
        this.mNativeObj = j;
    }

    @CalledByNative
    private long getNativeObj() {
        return this.mNativeObj;
    }
}
