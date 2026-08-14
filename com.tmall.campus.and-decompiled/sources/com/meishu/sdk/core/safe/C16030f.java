package com.meishu.sdk.core.safe;

import android.media.MediaPlayer;
import com.meishu.sdk.core.exception.C15971a;

/* JADX INFO: renamed from: com.meishu.sdk.core.safe.f */
/* JADX INFO: compiled from: SafeMediaPlayerOnErrorListener.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16030f implements MediaPlayer.OnErrorListener {
    /* JADX INFO: renamed from: a */
    public boolean mo71782a(MediaPlayer mediaPlayer, int i, int i2) {
        throw null;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        try {
            return mo71782a(mediaPlayer, i, i2);
        } catch (Throwable th) {
            th.printStackTrace();
            C15971a.m71707a(th);
            return false;
        }
    }
}
