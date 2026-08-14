package com.meishu.sdk.core.safe;

import android.media.MediaPlayer;
import com.meishu.sdk.core.exception.C15971a;

/* JADX INFO: renamed from: com.meishu.sdk.core.safe.h */
/* JADX INFO: compiled from: SafeMediaPlayerOnPreparedListener.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16032h implements MediaPlayer.OnPreparedListener {
    /* JADX INFO: renamed from: a */
    public void mo71783a(MediaPlayer mediaPlayer) {
        throw null;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        try {
            mo71783a(mediaPlayer);
        } catch (Throwable th) {
            th.printStackTrace();
            C15971a.m71707a(th);
        }
    }
}
