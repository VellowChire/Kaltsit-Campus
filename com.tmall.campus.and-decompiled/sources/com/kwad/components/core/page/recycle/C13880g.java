package com.kwad.components.core.page.recycle;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: com.kwad.components.core.page.recycle.g */
/* JADX INFO: loaded from: classes5.dex */
public class C13880g extends RecyclerView {
    private boolean afu;

    public C13880g(Context context) {
        super(context);
    }

    public C13880g(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public C13880g(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public void setIngoreTmpDetachedFlag(boolean z) {
        this.afu = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public void removeDetachedView(View view, boolean z) {
        if (!this.afu) {
            super.removeDetachedView(view, z);
        } else {
            super.removeDetachedView(view, z);
        }
    }
}
