package com.kwad.components.core.page.recycle;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.kwad.sdk.mvp.Presenter;

/* JADX INFO: renamed from: com.kwad.components.core.page.recycle.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13876c extends RecyclerView.ViewHolder {
    public final C13878e adl;
    public final Presenter mPresenter;

    public C13876c(View view, Presenter presenter, C13878e c13878e) {
        super(view);
        this.adl = c13878e;
        this.mPresenter = presenter;
        presenter.m70398N(view);
    }
}
