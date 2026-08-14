package com.kwad.components.p890ad.feed.widget;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.video.ViewOnClickListenerC13995a;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.utils.C15557al;

/* JADX INFO: renamed from: com.kwad.components.ad.feed.widget.i */
/* JADX INFO: loaded from: classes5.dex */
public final class C13124i extends AbstractViewOnClickListenerC13118c {

    /* JADX INFO: renamed from: iq */
    private final ViewOnClickListenerC13995a.a f55529iq;

    @Override // com.kwad.components.p890ad.feed.widget.AbstractViewOnClickListenerC13118c
    public final int getDefaultClickArea() {
        return 3;
    }

    public C13124i(@NonNull Context context) {
        super(context);
        this.f55529iq = new ViewOnClickListenerC13995a.a() { // from class: com.kwad.components.ad.feed.widget.i.1
            @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a.a
            /* JADX INFO: renamed from: a */
            public final void mo59670a(int i, C15557al.a aVar) {
                int i2;
                int i3 = 3;
                boolean z = false;
                if (i == 1) {
                    i2 = 15;
                } else if (i == 2) {
                    i2 = 16;
                } else if (i != 3) {
                    i2 = 35;
                } else {
                    i2 = 39;
                    i3 = 1;
                    z = true;
                }
                C13124i.this.m59614cp();
                C13606a.m63178a(new C13606a.a(C13124i.this.getContext()).m63206aJ(C13124i.this.mAdTemplate).m63229b(C13124i.this.mApkDownloadHelper).m63210aN(i3).m63221as(z).m63223au(true).m63208aL(5).m63209aM(i2).m63230d(aVar).m63225aw(true).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.feed.widget.i.1.1
                    @Override // com.kwad.components.core.p976e.p980d.C13606a.b
                    public final void onAdClicked() {
                        C13124i.this.m65477zN();
                    }
                }));
            }
        };
        setRadiusDp(12);
    }

    @Override // com.kwad.components.p890ad.feed.widget.AbstractViewOnClickListenerC13118c, com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b
    /* JADX INFO: renamed from: bC */
    public final void mo59625bC() {
        super.mo59625bC();
        View viewFindViewById = findViewById(C14385R.id.ksad_feed_novel_video);
        if (viewFindViewById != null) {
            viewFindViewById.setClipToOutline(true);
        }
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b
    public final int getLayoutId() {
        return C14385R.layout.ksad_feed_novel_regular_video;
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b
    public final void setMargin(int i) {
        if (C14969e.m68152KD()) {
            return;
        }
        setBackgroundColor(-1);
    }

    @Override // com.kwad.components.p890ad.feed.widget.AbstractViewOnClickListenerC13118c
    /* JADX INFO: renamed from: cx */
    public final void mo59669cx() {
        this.f55480ij.setRatio(1.7857143f);
    }

    @Override // com.kwad.components.p890ad.feed.widget.AbstractViewOnClickListenerC13118c
    public final ViewOnClickListenerC13995a.a getVideoAdClickListener() {
        return this.f55529iq;
    }
}
