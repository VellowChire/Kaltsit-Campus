package com.kwad.components.core.offline.p1016b.p1019c;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.components.offline.api.core.video.BaseKsMediaPlayerView;
import com.kwad.components.offline.api.core.video.IKsMediaPlayer;
import com.kwad.components.offline.api.core.video.IKsMediaPlayerView;
import com.kwad.sdk.utils.C15571az;

/* JADX INFO: renamed from: com.kwad.components.core.offline.b.c.b */
/* JADX INFO: loaded from: classes5.dex */
final class C13813b extends BaseKsMediaPlayerView {
    private DetailVideoView acF;

    public C13813b(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: b */
    public final C13813b m64049b(@NonNull DetailVideoView detailVideoView) {
        C15571az.checkNotNull(detailVideoView);
        addView(detailVideoView);
        this.acF = detailVideoView;
        return this;
    }

    /* JADX INFO: renamed from: tI */
    public final DetailVideoView m64050tI() {
        return this.acF;
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayerView
    public final void setMediaPlayer(IKsMediaPlayer iKsMediaPlayer) {
        if (!(iKsMediaPlayer instanceof C13812a)) {
            throw new IllegalArgumentException("mediaPlayer not instanceof KsMediaPlayer");
        }
        this.acF.setMediaPlayer(((C13812a) iKsMediaPlayer).m64047tG());
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayerView
    public final void adaptVideoSize(int i, int i2) {
        this.acF.adaptVideoSize(i, i2);
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayerView
    public final void setAd(boolean z) {
        this.acF.setAd(z);
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayerView
    public final void setHorizontalVideo(boolean z) {
        this.acF.setHorizontalVideo(z);
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayerView
    public final void fixWidth(boolean z) {
        this.acF.fixWidth(z);
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayerView
    public final void setForce(boolean z) {
        this.acF.setForce(z);
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayerView
    public final void setClickListener(final IKsMediaPlayerView.VideoViewClickListener videoViewClickListener) {
        this.acF.setClickListener(videoViewClickListener == null ? null : new DetailVideoView.InterfaceC13989a() { // from class: com.kwad.components.core.offline.b.c.b.1
            @Override // com.kwad.components.core.video.DetailVideoView.InterfaceC13989a
            public final void onClickVideoView() {
                videoViewClickListener.onClickVideoView();
            }

            @Override // com.kwad.components.core.video.DetailVideoView.InterfaceC13989a
            public final void onClickRootView() {
                videoViewClickListener.onClickRootView();
            }
        });
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayerView
    public final void updateTextureViewGravity(int i) {
        this.acF.updateTextureViewGravity(i);
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayerView
    public final int getTextureViewGravity() {
        return this.acF.getTextureViewGravity();
    }

    @Override // com.kwad.components.offline.api.core.video.IKsMediaPlayerView
    public final void setRadius(float f) {
        this.acF.setRadius(f);
    }
}
