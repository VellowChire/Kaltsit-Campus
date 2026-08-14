package com.meishu.sdk.meishu_ad.view;

import android.content.Context;
import android.media.MediaPlayer;
import android.util.AttributeSet;
import android.view.Surface;
import com.meishu.sdk.core.utils.LogUtil;

/* JADX INFO: loaded from: classes5.dex */
public class MeishuVideoCahceTextureView extends MeishuVideoTextureView {
    public MeishuVideoCahceTextureView(Context context) {
        super(context);
    }

    public void setMediaPlayer(MediaPlayer mediaPlayer) {
        if (mediaPlayer == null) {
            LogUtil.m71802e("MeishuVideoCahceTextureView", "setMediaPlayer error. player is null");
            return;
        }
        try {
            getMediaPlayer().release();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            m72182a(mediaPlayer);
            this.f60991g = true;
            LogUtil.m71801d("MeishuVideoCahceTextureView", "setMediaPlayer");
            Surface surface = this.f60992h;
            if (surface != null) {
                mediaPlayer.setSurface(surface);
            }
            try {
                MediaPlayer.OnPreparedListener onPreparedListener = this.f60987c;
                if (onPreparedListener != null) {
                    onPreparedListener.onPrepared(mediaPlayer);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.meishu_ad.view.MeishuVideoTextureView
    public void setVideoPath(String str) {
        LogUtil.m71804i("MeishuVideoCahceTextureView", "CacheVideoMediaPlayer don`t support re setDataSource");
    }

    public MeishuVideoCahceTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MeishuVideoCahceTextureView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
