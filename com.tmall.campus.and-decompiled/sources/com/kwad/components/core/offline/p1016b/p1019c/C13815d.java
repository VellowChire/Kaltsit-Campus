package com.kwad.components.core.offline.p1016b.p1019c;

import android.media.TimedText;
import com.kwad.components.core.video.C14001b;
import com.kwad.components.core.video.InterfaceC14008i;
import com.kwad.components.core.video.InterfaceC14011l;
import com.kwad.components.offline.api.core.video.IMediaPlayer;
import com.kwad.components.offline.api.core.video.listener.OfflineMediaPlayStateListener;
import com.kwad.components.offline.api.core.video.listener.OfflineVideoPlayStateListener;
import com.kwad.components.offline.api.core.video.listener.ReleaseCallback;
import com.kwad.components.offline.api.core.video.mdoel.KsPlayerLogParams;
import com.kwad.components.offline.api.core.video.mdoel.PlayVideoInfo;
import com.kwad.sdk.contentalliance.p1098a.p1099a.C14530a;
import com.kwad.sdk.contentalliance.p1098a.p1099a.C14531b;
import com.kwad.sdk.core.video.p1127a.InterfaceC15171c;
import com.kwad.sdk.service.ServiceProvider;

/* JADX INFO: renamed from: com.kwad.components.core.offline.b.c.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13815d {
    /* JADX INFO: renamed from: a */
    public static C14531b m64057a(PlayVideoInfo playVideoInfo) {
        if (playVideoInfo == null) {
            return null;
        }
        return new C14531b.a(playVideoInfo.videoUrl).m67018dR(playVideoInfo.manifest).m67015b(m64056a(playVideoInfo.ksplayerLogParams)).m67014a(playVideoInfo.videoPlayerStatus).m67016bD(playVideoInfo.isNoCache).m67013IG();
    }

    /* JADX INFO: renamed from: a */
    public static C14530a m64056a(KsPlayerLogParams ksPlayerLogParams) {
        if (ksPlayerLogParams == null) {
            return null;
        }
        C14530a c14530a = new C14530a();
        c14530a.photoId = ksPlayerLogParams.photoId;
        c14530a.clickTime = ksPlayerLogParams.clickTime;
        c14530a.adStyle = ksPlayerLogParams.adStyle;
        c14530a.contentType = ksPlayerLogParams.contentType;
        return c14530a;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC15171c.e m64062a(final IMediaPlayer iMediaPlayer, final IMediaPlayer.OnPreparedListener onPreparedListener) {
        if (onPreparedListener == null) {
            return null;
        }
        return new InterfaceC15171c.e() { // from class: com.kwad.components.core.offline.b.c.d.1
            @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c.e
            /* JADX INFO: renamed from: a */
            public final void mo59298a(InterfaceC15171c interfaceC15171c) {
                try {
                    onPreparedListener.onPrepared(iMediaPlayer);
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC15171c.b m64059a(final IMediaPlayer iMediaPlayer, final IMediaPlayer.OnCompletionListener onCompletionListener) {
        if (onCompletionListener == null) {
            return null;
        }
        return new InterfaceC15171c.b() { // from class: com.kwad.components.core.offline.b.c.d.4
            @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c.b
            /* JADX INFO: renamed from: tK */
            public final void mo64067tK() {
                onCompletionListener.onCompletion(iMediaPlayer);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC15171c.a m64058a(final IMediaPlayer iMediaPlayer, final IMediaPlayer.OnBufferingUpdateListener onBufferingUpdateListener) {
        if (onBufferingUpdateListener == null) {
            return null;
        }
        return new InterfaceC15171c.a() { // from class: com.kwad.components.core.offline.b.c.d.5
            @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c.a
            /* JADX INFO: renamed from: br */
            public final void mo64068br(int i) {
                onBufferingUpdateListener.onBufferingUpdate(iMediaPlayer, i);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC15171c.g m64063a(final IMediaPlayer iMediaPlayer, final IMediaPlayer.OnSeekCompleteListener onSeekCompleteListener) {
        if (onSeekCompleteListener == null) {
            return null;
        }
        return new InterfaceC15171c.g() { // from class: com.kwad.components.core.offline.b.c.d.6
            @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c.g
            /* JADX INFO: renamed from: tL */
            public final void mo64069tL() {
                onSeekCompleteListener.onSeekComplete(iMediaPlayer);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC15171c.i m64065a(final IMediaPlayer iMediaPlayer, final IMediaPlayer.OnVideoSizeChangedListener onVideoSizeChangedListener) {
        if (onVideoSizeChangedListener == null) {
            return null;
        }
        return new InterfaceC15171c.i() { // from class: com.kwad.components.core.offline.b.c.d.7
            @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c.i
            /* JADX INFO: renamed from: n */
            public final void mo64070n(int i, int i2) {
                onVideoSizeChangedListener.onVideoSizeChanged(iMediaPlayer, i, i2);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC15171c.c m64060a(final IMediaPlayer iMediaPlayer, final IMediaPlayer.OnErrorListener onErrorListener) {
        if (onErrorListener == null) {
            return null;
        }
        return new InterfaceC15171c.c() { // from class: com.kwad.components.core.offline.b.c.d.8
            @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c.c
            /* JADX INFO: renamed from: o */
            public final boolean mo64071o(int i, int i2) {
                return onErrorListener.onError(iMediaPlayer, i, i2);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC15171c.d m64061a(final IMediaPlayer iMediaPlayer, final IMediaPlayer.OnInfoListener onInfoListener) {
        if (onInfoListener == null) {
            return null;
        }
        return new InterfaceC15171c.d() { // from class: com.kwad.components.core.offline.b.c.d.9
            @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c.d
            /* JADX INFO: renamed from: m */
            public final boolean mo64048m(int i, int i2) {
                return onInfoListener.onInfo(iMediaPlayer, i, i2);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC15171c.h m64064a(final IMediaPlayer iMediaPlayer, final IMediaPlayer.OnTimedTextListener onTimedTextListener) {
        if (onTimedTextListener == null) {
            return null;
        }
        return new InterfaceC15171c.h() { // from class: com.kwad.components.core.offline.b.c.d.10
            @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c.h
            /* JADX INFO: renamed from: a */
            public final void mo64066a(TimedText timedText) {
                onTimedTextListener.onTimedText(iMediaPlayer, timedText);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC14011l m64055a(final OfflineVideoPlayStateListener offlineVideoPlayStateListener) {
        if (offlineVideoPlayStateListener == null) {
            return null;
        }
        return new InterfaceC14011l() { // from class: com.kwad.components.core.offline.b.c.d.11
            @Override // com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPreparing() {
                offlineVideoPlayStateListener.onMediaPreparing();
            }

            @Override // com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPrepared() {
                offlineVideoPlayStateListener.onMediaPrepared();
            }

            @Override // com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayProgress(long j, long j2) {
                offlineVideoPlayStateListener.onMediaPlayProgress(j, j2);
            }

            @Override // com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayStart() {
                offlineVideoPlayStateListener.onMediaPlayStart();
            }

            @Override // com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlaying() {
                offlineVideoPlayStateListener.onMediaPlaying();
            }

            @Override // com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayPaused() {
                offlineVideoPlayStateListener.onMediaPlayPaused();
            }

            @Override // com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayCompleted() {
                offlineVideoPlayStateListener.onMediaPlayCompleted();
            }

            @Override // com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayError(int i, int i2) {
                offlineVideoPlayStateListener.onMediaPlayError(i, i2);
            }

            @Override // com.kwad.components.core.video.InterfaceC14011l
            public final void onVideoPlayBufferingPlaying() {
                offlineVideoPlayStateListener.onVideoPlayBufferingPlaying();
            }

            @Override // com.kwad.components.core.video.InterfaceC14011l
            public final void onVideoPlayBufferingPaused() {
                offlineVideoPlayStateListener.onVideoPlayBufferingPaused();
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC14008i m64054a(final OfflineMediaPlayStateListener offlineMediaPlayStateListener) {
        if (offlineMediaPlayStateListener == null) {
            return null;
        }
        return new InterfaceC14008i() { // from class: com.kwad.components.core.offline.b.c.d.2
            @Override // com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPreparing() {
                offlineMediaPlayStateListener.onMediaPreparing();
            }

            @Override // com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPrepared() {
                offlineMediaPlayStateListener.onMediaPrepared();
            }

            @Override // com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayProgress(long j, long j2) {
                offlineMediaPlayStateListener.onMediaPlayProgress(j, j2);
            }

            @Override // com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayStart() {
                offlineMediaPlayStateListener.onMediaPlayStart();
            }

            @Override // com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlaying() {
                offlineMediaPlayStateListener.onMediaPlaying();
            }

            @Override // com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayPaused() {
                offlineMediaPlayStateListener.onMediaPlayPaused();
            }

            @Override // com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayCompleted() {
                offlineMediaPlayStateListener.onMediaPlayCompleted();
            }

            @Override // com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayError(int i, int i2) {
                offlineMediaPlayStateListener.onMediaPlayError(i, i2);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static C14001b.a m64053a(final ReleaseCallback releaseCallback) {
        if (releaseCallback == null) {
            return null;
        }
        return new C14001b.a() { // from class: com.kwad.components.core.offline.b.c.d.3
            @Override // com.kwad.components.core.video.C14001b.a
            public final void onReleaseSuccess() {
                releaseCallback.onReleaseSuccess();
            }
        };
    }
}
