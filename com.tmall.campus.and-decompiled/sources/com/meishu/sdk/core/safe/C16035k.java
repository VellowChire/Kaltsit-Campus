package com.meishu.sdk.core.safe;

import android.media.MediaPlayer;
import com.meishu.sdk.core.exception.C15971a;

/* JADX INFO: renamed from: com.meishu.sdk.core.safe.k */
/* JADX INFO: compiled from: SafeOnVideoSizeChangedListener.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16035k implements MediaPlayer.OnVideoSizeChangedListener {
    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
        try {
            safeOnVideoSizeChanged(mediaPlayer, i, i2);
        } catch (Throwable th) {
            th.printStackTrace();
            C15971a.m71707a(th);
        }
    }

    public void safeOnVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
    }
}
