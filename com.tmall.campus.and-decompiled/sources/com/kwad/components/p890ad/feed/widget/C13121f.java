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

/* JADX INFO: renamed from: com.kwad.components.ad.feed.widget.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C13121f extends AbstractViewOnClickListenerC13117b {
    @Override // com.kwad.components.p890ad.feed.widget.AbstractViewOnClickListenerC13117b
    public final int getDefaultClickArea() {
        return 3;
    }

    public C13121f(@NonNull Context context) {
        super(context);
        setmIsShowComplianceView(false);
        setRadiusDp(4);
    }

    @Override // com.kwad.components.p890ad.feed.widget.AbstractViewOnClickListenerC13117b, com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b
    /* JADX INFO: renamed from: bC */
    public final void mo59625bC() {
        super.mo59625bC();
        View viewFindViewById = findViewById(C14385R.id.ksad_feed_biserial_image);
        if (viewFindViewById != null) {
            viewFindViewById.setClipToOutline(true);
        }
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b
    public final int getLayoutId() {
        return C14385R.layout.ksad_feed_biserial_image;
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
        this.f55443hX.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.feed.widget.f.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                ViewGroup.LayoutParams layoutParams = C13121f.this.f55445hZ.getLayoutParams();
                layoutParams.width = C13121f.this.getWidth();
                C13121f.this.f55445hZ.setRatio(1.7857142686843872d);
                C13121f.this.f55445hZ.setLayoutParams(layoutParams);
                List<String> listM68877bg = C15132a.m68877bg(C13121f.this.mAdInfo);
                if (listM68877bg.size() > 0) {
                    C13121f.this.f55432hP = SystemClock.elapsedRealtime();
                    KSImageLoader.loadFeeImage(C13121f.this.f55443hX, listM68877bg.get(0), C13121f.this.mAdTemplate, C13121f.this.f55437hU);
                    return;
                }
                C14994c.m68249e("FeedBiserialImageView", "getImageUrlList size less than one");
            }
        });
    }
}
