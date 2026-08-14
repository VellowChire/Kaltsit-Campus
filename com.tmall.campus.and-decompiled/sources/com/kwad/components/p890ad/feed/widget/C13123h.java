package com.kwad.components.p890ad.feed.widget;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.ad.feed.widget.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C13123h extends AbstractViewOnClickListenerC13117b {
    @Override // com.kwad.components.p890ad.feed.widget.AbstractViewOnClickListenerC13117b
    public final int getDefaultClickArea() {
        return 3;
    }

    public C13123h(@NonNull Context context) {
        super(context);
        setRadiusDp(12);
    }

    @Override // com.kwad.components.p890ad.feed.widget.AbstractViewOnClickListenerC13117b, com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b
    /* JADX INFO: renamed from: bC */
    public final void mo59625bC() {
        super.mo59625bC();
        View viewFindViewById = findViewById(C14385R.id.ksad_feed_novel_image);
        if (viewFindViewById != null) {
            viewFindViewById.setClipToOutline(true);
        }
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b
    public final int getLayoutId() {
        return C14385R.layout.ksad_feed_novel_regular_image;
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b
    public final void setMargin(int i) {
        if (C14969e.m68152KD()) {
            return;
        }
        setBackgroundColor(-1);
    }

    @Override // com.kwad.components.p890ad.feed.widget.AbstractViewOnClickListenerC13117b
    /* JADX INFO: renamed from: cr */
    public final void mo59626cr() {
        this.f55443hX.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.feed.widget.h.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                ViewGroup.LayoutParams layoutParams = C13123h.this.f55445hZ.getLayoutParams();
                layoutParams.width = C13123h.this.getWidth();
                C13123h.this.f55445hZ.setRatio(1.7857142686843872d);
                C13123h.this.f55445hZ.setLayoutParams(layoutParams);
                List<String> listM68877bg = C15132a.m68877bg(C13123h.this.mAdInfo);
                if (listM68877bg.size() > 0) {
                    C13123h.this.f55432hP = SystemClock.elapsedRealtime();
                    KSImageLoader.loadFeeImage(C13123h.this.f55443hX, listM68877bg.get(0), C13123h.this.mAdTemplate, C13123h.this.f55437hU);
                    return;
                }
                C14994c.m68249e("FeedNovelImageView", "getImageUrlList size less than one");
            }
        });
    }
}
