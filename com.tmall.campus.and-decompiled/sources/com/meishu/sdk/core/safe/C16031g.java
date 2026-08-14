package com.meishu.sdk.core.safe;

import android.media.MediaPlayer;
import com.meishu.sdk.core.exception.C15971a;

/* JADX INFO: renamed from: com.meishu.sdk.core.safe.g */
/* JADX INFO: compiled from: SafeMediaPlayerOnInfoListener.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16031g implements MediaPlayer.OnInfoListener {
    @Override // android.media.MediaPlayer.OnInfoListener
    public final boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
        try {
            return safeOnInfo(mediaPlayer, i, i2);
        } catch (Throwable th) {
            th.printStackTrace();
            C15971a.m71707a(th);
            return false;
        }
    }

    public boolean safeOnInfo(MediaPlayer mediaPlayer, int i, int i2) {
        return false;
    }
}
