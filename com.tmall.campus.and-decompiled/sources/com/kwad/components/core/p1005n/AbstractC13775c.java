package com.kwad.components.core.p1005n;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.proxy.C13918h;
import com.kwad.sdk.mvp.AbstractC15470a;
import com.kwad.sdk.mvp.Presenter;

/* JADX INFO: renamed from: com.kwad.components.core.n.c */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13775c<T extends AbstractC15470a> extends C13918h {
    protected T abm;
    protected Presenter mPresenter;

    /* JADX INFO: renamed from: an */
    public abstract T mo63499an();

    @NonNull
    public abstract Presenter onCreatePresenter();

    @Override // com.kwad.sdk.api.core.fragment.KsFragment, com.kwad.sdk.api.core.fragment.AbstractIFragmentLifecycle, com.kwad.sdk.api.core.fragment.IFragmentLifecycle
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        this.abm = (T) mo63499an();
        if (this.mPresenter == null) {
            Presenter presenterOnCreatePresenter = onCreatePresenter();
            this.mPresenter = presenterOnCreatePresenter;
            presenterOnCreatePresenter.m70398N(this.f59381oC);
        }
        this.mPresenter.m70404q(this.abm);
    }

    @Override // com.kwad.sdk.api.core.fragment.KsFragment, com.kwad.sdk.api.core.fragment.AbstractIFragmentLifecycle, com.kwad.sdk.api.core.fragment.IFragmentLifecycle
    public void onDestroyView() {
        super.onDestroyView();
        T t = this.abm;
        if (t != null) {
            t.release();
        }
        onActivityDestroy();
    }

    public void onActivityDestroy() {
        Presenter presenter = this.mPresenter;
        if (presenter != null) {
            presenter.destroy();
        }
        this.f59381oC = null;
    }
}
