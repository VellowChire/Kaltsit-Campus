package com.kwad.components.core.p1037t;

import android.view.View;

/* JADX INFO: renamed from: com.kwad.components.core.t.i */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractViewOnClickListenerC13966i implements View.OnClickListener {
    private C13967j aly;

    public AbstractViewOnClickListenerC13966i() {
        this(false);
    }

    private AbstractViewOnClickListenerC13966i(boolean z) {
        this.aly = new C13967j(false);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.aly.m64702a(view, this);
    }
}
