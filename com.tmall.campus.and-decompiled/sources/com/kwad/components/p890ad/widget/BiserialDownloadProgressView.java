package com.kwad.components.p890ad.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: loaded from: classes5.dex */
public class BiserialDownloadProgressView extends DownloadProgressView {
    public BiserialDownloadProgressView(@NonNull Context context) {
        super(context);
    }

    public BiserialDownloadProgressView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public BiserialDownloadProgressView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.kwad.components.p890ad.widget.DownloadProgressView
    /* JADX INFO: renamed from: ot */
    public final void mo62931ot() {
        C15668m.inflate(getContext(), C14385R.layout.ksad_download_progress_biserial_layout, this);
    }

    @Override // com.kwad.components.p890ad.widget.DownloadProgressView
    /* JADX INFO: renamed from: ou */
    public final void mo62932ou() {
        this.f58418Of = getResources().getDrawable(C14385R.drawable.ksad_feed_download_progress_novel);
    }

    @Override // com.kwad.components.p890ad.widget.DownloadProgressView
    /* JADX INFO: renamed from: ov */
    public final void mo62933ov() {
        this.f58419Og = getResources().getDrawable(C14385R.drawable.ksad_feed_actionbar_before_bg);
    }
}
