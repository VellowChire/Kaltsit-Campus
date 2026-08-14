package com.bykv.p828vk.component.ttvideo.player;

import android.util.AndroidRuntimeException;
import com.bykv.p828vk.component.ttvideo.player.MediaTransport;

/* JADX INFO: loaded from: classes4.dex */
@JNINamespace("PLAYER")
public class NativeMediaTransport extends MediaTransport {
    @Override // com.bykv.p828vk.component.ttvideo.player.MediaTransport
    public void sendPacket(MediaTransport.MediaPacket mediaPacket) {
        throw new AndroidRuntimeException("Should not be here");
    }

    @CalledByNative
    private static boolean isNativeMediaTransport(MediaTransport mediaTransport) {
        return mediaTransport instanceof NativeMediaTransport;
    }
}
