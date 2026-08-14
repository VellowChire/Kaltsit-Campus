package com.taobao.android.dinamicx.videoc.core.impl;

import androidx.annotation.NonNull;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.videoc.core.IDXVideoController;
import com.taobao.android.dinamicx.videoc.core.IDXVideoNotifier;
import com.taobao.android.dinamicx.videoc.core.listener.IDXVideoListener;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class DXVideoListenerNotifier implements IDXVideoNotifier<IDXVideoListener> {
    public static final int DEFAULT_MAX_PLAYING_VIDEO = 1;
    private final int mMaxPlayingVideo;
    private final Set<Integer> mPlayingVideo;

    public DXVideoListenerNotifier() {
        this.mPlayingVideo = new HashSet();
        this.mMaxPlayingVideo = 1;
    }

    public DXVideoListenerNotifier(int i) {
        this.mPlayingVideo = new HashSet();
        this.mMaxPlayingVideo = i;
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IDXVideoNotifier
    public boolean isVideoPlaying(IDXVideoListener iDXVideoListener) {
        return this.mPlayingVideo.contains(Integer.valueOf(iDXVideoListener.hashCode()));
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IDXVideoNotifier
    public void notifyVideoPlay(IDXVideoController<?, IDXVideoListener> iDXVideoController, @NonNull IDXVideoListener iDXVideoListener, @NonNull String str) {
        if (this.mPlayingVideo.contains(Integer.valueOf(iDXVideoListener.hashCode())) || this.mPlayingVideo.size() >= this.mMaxPlayingVideo) {
            return;
        }
        this.mPlayingVideo.add(Integer.valueOf(iDXVideoListener.hashCode()));
        if (DinamicXEngine.isDebug()) {
            DXLog.m78477e("DXVideoController", "notifyVideoPlay: " + iDXVideoListener);
        }
        iDXVideoListener.onCanPlay(iDXVideoController, str);
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IDXVideoNotifier
    public void notifyVideoStop(IDXVideoController<?, IDXVideoListener> iDXVideoController, @NonNull IDXVideoListener iDXVideoListener, @NonNull String str) {
        if (this.mPlayingVideo.contains(Integer.valueOf(iDXVideoListener.hashCode()))) {
            removePlayingVideo(iDXVideoListener);
            if (DinamicXEngine.isDebug()) {
                DXLog.m78477e("DXVideoController", "notifyVideoStop: " + iDXVideoListener);
            }
            iDXVideoListener.onShouldStop(iDXVideoController, str);
        }
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IDXVideoNotifier
    public void removePlayingVideo(@NonNull IDXVideoListener iDXVideoListener) {
        this.mPlayingVideo.remove(Integer.valueOf(iDXVideoListener.hashCode()));
    }

    @Override // com.taobao.android.dinamicx.videoc.core.IDXVideoNotifier
    public int remainingVideoCount() {
        return Math.max(0, this.mMaxPlayingVideo - this.mPlayingVideo.size());
    }
}
