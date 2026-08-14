package com.meishu.sdk.core.safe;

import android.media.MediaPlayer;
import com.meishu.sdk.core.exception.C15971a;

/* JADX INFO: renamed from: com.meishu.sdk.core.safe.e */
/* JADX INFO: compiled from: SafeMediaPlayerOnCompletionListener.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16029e implements MediaPlayer.OnCompletionListener {
    /* JADX INFO: renamed from: a */
    public void mo71781a(MediaPlayer mediaPlayer) {
        throw null;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        try {
            mo71781a(mediaPlayer);
        } catch (Throwable th) {
            th.printStackTrace();
            C15971a.m71707a(th);
        }
    }
}
