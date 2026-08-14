package com.kwad.components.core.widget;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.RequiresApi;

/* JADX INFO: renamed from: com.kwad.components.core.widget.h */
/* JADX INFO: loaded from: classes5.dex */
@RequiresApi(api = 21)
public final class C14212h extends ViewOutlineProvider {
    private float awz;

    private C14212h(float f) {
        this.awz = f;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.awz);
    }

    @RequiresApi(api = 21)
    /* JADX INFO: renamed from: f */
    public static void m65485f(View view, float f) {
        if (f <= 0.0f) {
            view.setOutlineProvider(null);
            view.setClipToOutline(false);
        } else {
            view.setOutlineProvider(new C14212h(f));
            view.setClipToOutline(true);
        }
    }
}
