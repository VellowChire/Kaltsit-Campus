package com.kwad.components.p890ad.widget.tailframe.appbar;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import com.kwad.sdk.C14385R;

/* JADX INFO: loaded from: classes5.dex */
public class TailFrameBarAppLandscape extends AbstractC13566a {
    public TailFrameBarAppLandscape(Context context) {
        this(context, null);
    }

    public TailFrameBarAppLandscape(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TailFrameBarAppLandscape(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.kwad.components.p890ad.widget.tailframe.appbar.AbstractC13566a
    public int getLayoutId() {
        return C14385R.layout.ksad_video_tf_bar_app_landscape;
    }
}
