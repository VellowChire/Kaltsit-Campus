package com.bykv.p828vk.component.ttvideo.player;

import android.util.AndroidRuntimeException;

/* JADX INFO: loaded from: classes4.dex */
@JNINamespace("PLAYER")
public class NativeLoadControl extends LoadControl {
    @Override // com.bykv.p828vk.component.ttvideo.player.LoadControl
    public int onTrackSelected(int i) {
        throw new AndroidRuntimeException("Should not be here");
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.LoadControl
    public int onCodecStackSelected(int i) {
        throw new AndroidRuntimeException("Should not be here");
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.LoadControl
    public int onFilterStackSelected(int i) {
        throw new AndroidRuntimeException("Should not be here");
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.LoadControl
    public boolean shouldStartPlayback(long j, float f, boolean z) {
        throw new AndroidRuntimeException("Should not be here");
    }

    @CalledByNative
    private static boolean isNativeLoadControl(LoadControl loadControl) {
        return loadControl instanceof NativeLoadControl;
    }
}
