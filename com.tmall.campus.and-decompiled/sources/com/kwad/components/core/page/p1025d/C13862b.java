package com.kwad.components.core.page.p1025d;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.page.recycle.C13878e;
import com.kwad.components.core.widget.FeedVideoView;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15134c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.service.ServiceProvider;

/* JADX INFO: renamed from: com.kwad.components.core.page.d.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13862b extends Presenter {
    private int adO;
    private FeedVideoView adP;

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        final C13878e c13878e = (C13878e) m70400SB();
        KsAdVideoPlayConfig ksAdVideoPlayConfigBuild = new KsAdVideoPlayConfig.Builder().videoSoundEnable(c13878e.adTemplate.mIsAudioEnable).build();
        FeedVideoView feedVideoView = (FeedVideoView) getRootView();
        this.adP = feedVideoView;
        feedVideoView.mo59628d(C15134c.m69144ez(c13878e.adTemplate));
        this.adP.m65426a(ksAdVideoPlayConfigBuild, c13878e.f59370QS);
        this.adP.setVisibility(0);
        final AdInfo adInfoM69168eO = C15136e.m69168eO(c13878e.adTemplate);
        this.adP.setOnEndBtnClickListener(new View.OnClickListener() { // from class: com.kwad.components.core.page.d.b.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                try {
                    if (C15132a.m68802aL(adInfoM69168eO)) {
                        if (c13878e.f59370QS != null) {
                            C13606a.m63178a(new C13606a.a(C13862b.this.getActivity()).m63221as(false).m63222at(false).m63226ax(true).m63206aJ(c13878e.adTemplate).m63224av(false));
                            C14552c.m67123a(c13878e.adTemplate, 50, C13862b.this.adP.getTouchCoords());
                            return;
                        }
                        return;
                    }
                    RecyclerView recyclerView = c13878e.afs;
                    if (recyclerView == null || recyclerView.getAdapter() == null || c13878e.afs.getAdapter().getItemCount() <= 1) {
                        return;
                    }
                    c13878e.afs.scrollToPosition(1);
                    C14552c.m67123a(c13878e.adTemplate, 50, C13862b.this.adP.getTouchCoords());
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }
        });
        if (C15132a.m68839aw(adInfoM69168eO)) {
            this.adP.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.core.page.d.b.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    try {
                        if (C15132a.m68802aL(adInfoM69168eO)) {
                            if (c13878e.f59370QS != null) {
                                C13606a.m63178a(new C13606a.a(C13862b.this.getActivity()).m63221as(false).m63222at(false).m63226ax(true).m63206aJ(c13878e.adTemplate).m63224av(false));
                                C14552c.m67123a(c13878e.adTemplate, MediaPlayer.MEDIA_PLAYER_OPTION_BIT_RATE, C13862b.this.adP.getTouchCoords());
                                return;
                            }
                            return;
                        }
                        RecyclerView recyclerView = c13878e.afs;
                        if (recyclerView == null || recyclerView.getAdapter() == null || c13878e.afs.getAdapter().getItemCount() <= 1) {
                            return;
                        }
                        c13878e.afs.scrollToPosition(1);
                        C14552c.m67123a(c13878e.adTemplate, MediaPlayer.MEDIA_PLAYER_OPTION_BIT_RATE, C13862b.this.adP.getTouchCoords());
                    } catch (Throwable th) {
                        ServiceProvider.reportSdkCaughtException(th);
                    }
                }
            });
        }
        this.adP.setWindowFullScreenListener(new FeedVideoView.InterfaceC14196a() { // from class: com.kwad.components.core.page.d.b.3
            @Override // com.kwad.components.core.widget.FeedVideoView.InterfaceC14196a
            /* JADX INFO: renamed from: uh */
            public final void mo64285uh() {
                RecyclerView recyclerView = c13878e.afs;
                if (recyclerView != null) {
                    C13862b.this.adO = recyclerView.computeVerticalScrollOffset();
                }
            }

            @Override // com.kwad.components.core.widget.FeedVideoView.InterfaceC14196a
            /* JADX INFO: renamed from: ui */
            public final void mo64286ui() {
                RecyclerView recyclerView = c13878e.afs;
                if (recyclerView != null) {
                    recyclerView.scrollToPosition(C13862b.this.adO);
                }
            }
        });
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.adP.release();
    }
}
