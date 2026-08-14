package com.kwad.components.core.page.widget;

import android.content.Context;
import android.view.TextureView;
import androidx.annotation.RequiresApi;

/* JADX INFO: renamed from: com.kwad.components.core.page.widget.b */
/* JADX INFO: loaded from: classes5.dex */
@RequiresApi(api = 14)
public final class C13895b extends TextureView {
    public C13895b(Context context) {
        super(context);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        try {
            super.onDetachedFromWindow();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
