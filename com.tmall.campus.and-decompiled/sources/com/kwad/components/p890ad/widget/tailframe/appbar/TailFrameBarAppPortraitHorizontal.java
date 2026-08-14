package com.kwad.components.p890ad.widget.tailframe.appbar;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;

/* JADX INFO: loaded from: classes5.dex */
public class TailFrameBarAppPortraitHorizontal extends AbstractC13566a {
    public TailFrameBarAppPortraitHorizontal(Context context) {
        this(context, null);
    }

    public TailFrameBarAppPortraitHorizontal(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TailFrameBarAppPortraitHorizontal(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.kwad.components.p890ad.widget.tailframe.appbar.AbstractC13566a
    public int getLayoutId() {
        return C14385R.layout.ksad_video_tf_bar_app_portrait_horizontal;
    }

    @Override // com.kwad.components.p890ad.widget.tailframe.appbar.AbstractC13566a
    /* JADX INFO: renamed from: n */
    public final void mo62957n(@NonNull AdTemplate adTemplate) {
        if (C15136e.m69156S(adTemplate)) {
            this.f58448Ia.setBackgroundColor(ContextCompat.getColor(getContext(), C14385R.color.ksad_translucent));
            this.f58453nV.setTextColor(Color.parseColor("#FFFFFF"));
            this.f58449Ox.setTextColor(Color.parseColor("#FFFFFF"));
        } else {
            this.f58448Ia.setBackgroundColor(Color.parseColor("#FFFFFF"));
        }
        super.mo62957n(adTemplate);
    }
}
