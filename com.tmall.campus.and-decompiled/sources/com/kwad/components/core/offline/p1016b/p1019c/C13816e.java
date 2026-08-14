package com.kwad.components.core.offline.p1016b.p1019c;

import android.content.Context;
import com.kwad.components.core.video.C14001b;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.components.offline.api.core.video.BaseKsMediaPlayerView;
import com.kwad.components.offline.api.core.video.IKsMediaPlayer;
import com.kwad.components.offline.api.core.video.IKsMediaPlayerView;
import com.kwad.components.offline.api.core.video.IVideo;

/* JADX INFO: renamed from: com.kwad.components.core.offline.b.c.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C13816e implements IVideo {
    @Override // com.kwad.components.offline.api.core.video.IVideo
    public final BaseKsMediaPlayerView createMediaPlayerView(Context context) {
        DetailVideoView detailVideoView = new DetailVideoView(context);
        detailVideoView.setAd(true);
        detailVideoView.setFillXY(true);
        detailVideoView.updateTextureViewGravity(17);
        detailVideoView.m64787g(true, 1);
        return new C13813b(context).m64049b(detailVideoView);
    }

    @Override // com.kwad.components.offline.api.core.video.IVideo
    public final IKsMediaPlayer createMediaPlayer(IKsMediaPlayerView iKsMediaPlayerView) {
        if (!(iKsMediaPlayerView instanceof C13813b)) {
            throw new IllegalArgumentException("playerView not instanceof KsMediaPlayerView");
        }
        return new C13812a().m64046a(new C14001b(((C13813b) iKsMediaPlayerView).m64050tI()));
    }
}
