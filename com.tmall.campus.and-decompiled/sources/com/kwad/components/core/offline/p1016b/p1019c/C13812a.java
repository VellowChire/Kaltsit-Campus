package com.kwad.components.core.offline.p1016b.p1019c;

import android.content.Context;
import android.view.Surface;
import androidx.annotation.NonNull;
import com.kwad.components.core.p1037t.C13958a;
import com.kwad.components.core.video.C14001b;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener;
import com.kwad.components.offline.api.core.video.IKsMediaPlayer;
import com.kwad.components.offline.api.core.video.IKsMediaPlayerView;
import com.kwad.components.offline.api.core.video.IMediaPlayer;
import com.kwad.components.offline.api.core.video.listener.OfflineVideoPlayStateListener;
import com.kwad.components.offline.api.core.video.listener.ReleaseCallback;
import com.kwad.components.offline.api.core.video.listener.VideoMuteStateChangeListener;
import com.kwad.components.offline.api.core.video.mdoel.KsPlayerLogParams;
import com.kwad.components.offline.api.core.video.mdoel.PlayVideoInfo;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.video.p1127a.InterfaceC15171c;
import com.kwad.sdk.core.video.p1127a.p1128a.C15169a;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15571az;
import com.kwad.sdk.utils.C15599by;

/* JADX INFO: renamed from: com.kwad.components.core.offline.b.c.a */
/* JADX INFO: loaded from: classes5.dex */
final class C13812a implements IKsMediaPlayer {

    /* JADX INFO: renamed from: CE */
    private boolean f59339CE;

    /* JADX INFO: renamed from: CH */
    private OfflineOnAudioConflictListener f59340CH;
    private IMediaPlayer.OnInfoListener acA;
    private boolean acB;
    private C14001b acw;
    private C13814c acx;
    private VideoMuteStateChangeListener acy;
    private InterfaceC15171c.d acz;
    private Context mContext;
    private DetailVideoView mDetailVideoView;

    /* JADX INFO: renamed from: qO */
    private boolean f59341qO = true;
    private int acC = -1;

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final int getMaxVolume() {
        return 0;
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final int getVolume() {
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m64042b(C13812a c13812a, boolean z) {
        c13812a.f59341qO = false;
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final C13812a m64046a(@NonNull C14001b c14001b) {
        C15571az.checkNotNull(c14001b);
        this.acw = c14001b;
        return this;
    }

    /* JADX INFO: renamed from: tG */
    public final C14001b m64047tG() {
        return this.acw;
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final IMediaPlayer getMediaPlayer() {
        InterfaceC15171c interfaceC15171cM64867xm = this.acw.m64867xm();
        if (interfaceC15171cM64867xm == null) {
            return null;
        }
        C13814c c13814c = this.acx;
        if (c13814c == null || c13814c.m64052tJ() != interfaceC15171cM64867xm) {
            this.acx = new C13814c().m64051b(interfaceC15171cM64867xm);
        }
        return this.acx;
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final void setSurface(Surface surface) {
        this.acw.setSurface(surface);
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final void initMediaPlayer(@NonNull PlayVideoInfo playVideoInfo, @NonNull IKsMediaPlayerView iKsMediaPlayerView) {
        if (!(iKsMediaPlayerView instanceof C13813b)) {
            C14994c.m68249e("KsMediaPlayer", "videoView not instanceof KsMediaPlayerView");
            return;
        }
        DetailVideoView detailVideoViewM64050tI = ((C13813b) iKsMediaPlayerView).m64050tI();
        this.mDetailVideoView = detailVideoViewM64050tI;
        this.mContext = detailVideoViewM64050tI.getContext().getApplicationContext();
        this.acw.m64858a(C13815d.m64057a(playVideoInfo), this.mDetailVideoView);
        int i = this.acC;
        if (i != -1) {
            setVideoAdaptStrategy(i);
        }
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final void initMediaPlayer(@NonNull PlayVideoInfo playVideoInfo, boolean z, boolean z2, @NonNull IKsMediaPlayerView iKsMediaPlayerView) {
        if (!(iKsMediaPlayerView instanceof C13813b)) {
            C14994c.m68249e("KsMediaPlayer", "videoView not instanceof KsMediaPlayerView");
        } else {
            this.acw.m64859a(C13815d.m64057a(playVideoInfo), z, z2, ((C13813b) iKsMediaPlayerView).m64050tI());
        }
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final int getMediaPlayerType() {
        return this.acw.getMediaPlayerType();
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final void addOnPreparedListener(IMediaPlayer.OnPreparedListener onPreparedListener) {
        this.acw.m64861a(C13815d.m64062a(getMediaPlayer(), onPreparedListener));
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final void addOnInfoListener(IMediaPlayer.OnInfoListener onInfoListener) {
        this.acw.m64860a(C13815d.m64061a(getMediaPlayer(), onInfoListener));
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final void removeInfoListener(IMediaPlayer.OnInfoListener onInfoListener) {
        this.acw.m64864b(C13815d.m64061a(getMediaPlayer(), onInfoListener));
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final void notifyOnInfoListener(IMediaPlayer iMediaPlayer, int i, int i2) {
        if (!(iMediaPlayer instanceof C13814c)) {
            C14994c.m68249e("KsMediaPlayer", "videoView not instanceof KsMediaPlayerView");
        } else {
            this.acw.m64862a(((C13814c) iMediaPlayer).m64052tJ(), i, i2);
        }
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final void setRadius(float f, float f2, float f3, float f4) {
        this.acw.setRadius(f, f2, f3, f4);
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final boolean isPreparing() {
        return this.acw.isPreparing();
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final boolean isPrepared() {
        return this.acw.isPrepared();
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final boolean isPlaying() {
        return this.acw.isPlaying();
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final void setDataSource(@NonNull PlayVideoInfo playVideoInfo) {
        this.acw.m64863b(C13815d.m64057a(playVideoInfo));
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final void prepareAsync() {
        this.acw.prepareAsync();
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final void start() {
        this.acw.start();
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final void start(long j) {
        this.acw.start(j);
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final void restart() {
        this.acw.restart();
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final void resetAndPlay(PlayVideoInfo playVideoInfo) {
        C14001b c14001b = this.acw;
        C13815d.m64057a(playVideoInfo);
        c14001b.m64868xp();
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final void resume() {
        this.acw.resume();
        if (this.f59341qO || (this.acB && this.f59339CE)) {
            Context context = this.mContext;
            if (context != null) {
                C13958a.m64675aO(context).m64678bd(this.acB);
            }
            if (this.acB && this.f59339CE) {
                this.f59339CE = false;
                setAudioEnabled(true);
                this.f59341qO = true;
            } else if (this.f59339CE) {
                setAudioEnabled(false);
            }
        }
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final void stopAndPrepareAsync() {
        this.acw.stopAndPrepareAsync();
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final boolean pause() {
        return this.acw.pause();
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final void release(ReleaseCallback releaseCallback, boolean z) {
        this.acw.m64856a(C13815d.m64053a(releaseCallback), z);
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final void release(ReleaseCallback releaseCallback) {
        this.acw.m64855a(C13815d.m64053a(releaseCallback));
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final void release() {
        this.acw.release();
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final void releaseAsync() {
        Context context = this.mContext;
        if (context != null) {
            C13958a.m64675aO(context).m64677b(this.f59340CH);
        }
        this.acw.releaseAsync();
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final void seekTo(long j) {
        this.acw.seekTo(j);
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final void setVolume(float f, float f2) {
        this.acw.setVolume(f, f2);
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final void setAudioEnabled(final boolean z) {
        Context context;
        if (z && (context = this.mContext) != null) {
            C13958a.m64675aO(context).m64678bd(true);
        }
        if (z == this.f59341qO) {
            C15169a.m69272fs("autoVoice");
        } else {
            this.f59341qO = z;
            C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.offline.b.c.a.1
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    C13812a.this.acw.setAudioEnabled(z);
                    if (C13812a.this.acy != null) {
                        C13812a.this.acy.onMuteStateChanged(!z);
                    }
                }
            });
        }
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final void setSpeed(float f) {
        this.acw.setSpeed(f);
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final int getVideoWidth() {
        return this.acw.getVideoWidth();
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final int getVideoHeight() {
        return this.acw.getVideoHeight();
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final long getDuration() {
        return this.acw.getDuration();
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final long getPlayDuration() {
        return this.acw.getPlayDuration();
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final long getCurrentPosition() {
        return this.acw.getCurrentPosition();
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final int getBufferPercentage() {
        return this.acw.getBufferPercentage();
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final void registerVideoPlayStateListener(OfflineVideoPlayStateListener offlineVideoPlayStateListener) {
        this.acw.m64865c(C13815d.m64055a(offlineVideoPlayStateListener));
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final void unRegisterVideoPlayStateListener(OfflineVideoPlayStateListener offlineVideoPlayStateListener) {
        this.acw.m64866d(C13815d.m64055a(offlineVideoPlayStateListener));
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final void registerVideoMuteStateListener(VideoMuteStateChangeListener videoMuteStateChangeListener) {
        this.acy = videoMuteStateChangeListener;
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final void registerOnInfoListener(IMediaPlayer.OnInfoListener onInfoListener) {
        this.acA = onInfoListener;
        if (this.acz == null) {
            InterfaceC15171c.d dVar = new InterfaceC15171c.d() { // from class: com.kwad.components.core.offline.b.c.a.2
                @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c.d
                /* JADX INFO: renamed from: m */
                public final boolean mo64048m(int i, int i2) {
                    if (C13812a.this.acA != null) {
                        return C13812a.this.acA.onInfo(C13812a.this.getMediaPlayer(), i, i2);
                    }
                    return false;
                }
            };
            this.acz = dVar;
            this.acw.m64860a(dVar);
        }
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final void unRegisterOnInfoListener() {
        this.acA = null;
        InterfaceC15171c.d dVar = this.acz;
        if (dVar != null) {
            this.acw.m64864b(dVar);
            this.acz = null;
        }
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final void clear() {
        this.acw.clear();
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final void onPlayStateChanged(int i) {
        this.acw.onPlayStateChanged(i);
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final String getStateString(int i) {
        return C14001b.getStateString(i);
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final void updateKsPlayLogParam(KsPlayerLogParams ksPlayerLogParams) {
        this.acw.m64857a(C13815d.m64056a(ksPlayerLogParams));
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final String getCurrentPlayingUrl() {
        return this.acw.getCurrentPlayingUrl();
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final void setForceGetAudioFocus(boolean z) {
        this.acB = z;
        Context context = this.mContext;
        if (context != null) {
            C13958a.m64675aO(context).m64676a(m64045tH());
        }
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final void setVideoAdaptStrategy(int i) {
        this.acC = i;
        DetailVideoView detailVideoView = this.mDetailVideoView;
        if (detailVideoView != null) {
            detailVideoView.m64787g(true, i);
        }
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final void setIsAlphaVideoPlayer(boolean z) {
        this.acw.setIsAlphaVideoPlayer(z);
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final boolean getAlphaVideoValid() {
        return this.acw.getAlphaVideoValid();
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final void setClickCoordForOpaque(float f, float f2) {
        this.acw.setClickCoordForOpaque(f, f2);
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayer
    public final void setTKPlayer() {
        this.acw.setTKPlayer();
    }

    /* JADX INFO: renamed from: tH */
    private OfflineOnAudioConflictListener m64045tH() {
        if (this.f59340CH == null) {
            this.f59340CH = new OfflineOnAudioConflictListener() { // from class: com.kwad.components.core.offline.b.c.a.3
                @Override // com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener
                public final void onAudioBeOccupied() {
                    if (C13812a.this.f59341qO) {
                        C13812a.this.f59339CE = true;
                        C13812a.m64042b(C13812a.this, false);
                    }
                    C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.offline.b.c.a.3.1
                        @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                        public final void doTask() {
                            C13812a.this.acw.setAudioEnabled(false);
                            if (C13812a.this.acy != null) {
                                C13812a.this.acy.onMuteStateChanged(true);
                            }
                        }
                    });
                }

                @Override // com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener
                public final void onAudioBeReleased() {
                    C13812a.this.f59339CE = false;
                }
            };
        }
        return this.f59340CH;
    }
}
