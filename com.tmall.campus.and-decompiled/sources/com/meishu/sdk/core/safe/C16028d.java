package com.meishu.sdk.core.safe;

import android.media.MediaPlayer;
import com.meishu.sdk.core.exception.C15971a;

/* JADX INFO: renamed from: com.meishu.sdk.core.safe.d */
/* JADX INFO: compiled from: SafeMediaPlayerOnBufferingUpdateListener.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16028d implements MediaPlayer.OnBufferingUpdateListener {
    /* JADX INFO: renamed from: a */
    public void mo71780a(MediaPlayer mediaPlayer, int i) {
        throw null;
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
        try {
            mo71780a(mediaPlayer, i);
        } catch (Throwable th) {
            th.printStackTrace();
            C15971a.m71707a(th);
        }
    }
}
