package com.kwad.components.core.p1005n;

import androidx.annotation.CallSuper;
import com.kwad.components.core.p1005n.C13771a;
import com.kwad.components.core.p1005n.p1006a.InterfaceC13772a;
import com.kwad.components.core.proxy.AbstractC13916f;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.service.ServiceProvider;
import java.util.Iterator;

/* JADX INFO: renamed from: com.kwad.components.core.n.b */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13774b<T extends C13771a> extends AbstractC13916f {
    public T mCallerContext;
    protected Presenter mPresenter;

    public abstract T onCreateCallerContext();

    public abstract Presenter onCreatePresenter();

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    @CallSuper
    public void onActivityCreate() {
        try {
            super.onActivityCreate();
            initMVP();
            notifyOnCreate();
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public void initMVP() {
        this.mCallerContext = (T) onCreateCallerContext();
        if (this.mPresenter == null) {
            Presenter presenterOnCreatePresenter = onCreatePresenter();
            this.mPresenter = presenterOnCreatePresenter;
            presenterOnCreatePresenter.m70398N(this.mRootView);
        }
        this.mPresenter.m70404q(this.mCallerContext);
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f, com.kwad.sdk.api.proxy.IActivityProxy
    @CallSuper
    public void onResume() {
        try {
            super.onResume();
            notifyOnResume();
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f, com.kwad.sdk.api.proxy.IActivityProxy
    @CallSuper
    public void onPause() {
        try {
            super.onPause();
            notifyOnPause();
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f, com.kwad.sdk.api.proxy.IActivityProxy
    @CallSuper
    public void onDestroy() {
        try {
            super.onDestroy();
            notifyOnDestroy();
            T t = this.mCallerContext;
            if (t != null) {
                t.release();
            }
            Presenter presenter = this.mPresenter;
            if (presenter != null) {
                presenter.destroy();
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    private void notifyOnCreate() {
        T t = this.mCallerContext;
        if (t == null) {
            return;
        }
        Iterator<InterfaceC13772a> it = t.abk.iterator();
        while (it.hasNext()) {
            it.next().mo61101hk();
        }
    }

    private void notifyOnResume() {
        T t = this.mCallerContext;
        if (t == null) {
            return;
        }
        Iterator<InterfaceC13772a> it = t.abk.iterator();
        while (it.hasNext()) {
            it.next().mo61099c(this);
        }
    }

    private void notifyOnPause() {
        T t = this.mCallerContext;
        if (t == null) {
            return;
        }
        Iterator<InterfaceC13772a> it = t.abk.iterator();
        while (it.hasNext()) {
            it.next().mo61100d(this);
        }
    }

    private void notifyOnDestroy() {
        T t = this.mCallerContext;
        if (t == null) {
            return;
        }
        Iterator<InterfaceC13772a> it = t.abk.iterator();
        while (it.hasNext()) {
            it.next().mo61102hl();
        }
    }
}
