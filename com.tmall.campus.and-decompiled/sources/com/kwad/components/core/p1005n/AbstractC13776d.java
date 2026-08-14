package com.kwad.components.core.p1005n;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.mvp.AbstractC15470a;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.widget.KSFrameLayout;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: renamed from: com.kwad.components.core.n.d */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13776d<T extends AbstractC15470a> extends KSFrameLayout {
    public T abm;
    public Presenter mPresenter;

    /* JADX INFO: renamed from: oC */
    protected ViewGroup f59332oC;

    /* JADX INFO: renamed from: a */
    public abstract void mo59078a(@NonNull ViewGroup viewGroup);

    /* JADX INFO: renamed from: al */
    public boolean mo59081al() {
        return false;
    }

    /* JADX INFO: renamed from: an */
    public abstract T mo59082an();

    @LayoutRes
    public abstract int getLayoutId();

    public abstract void initData();

    @NonNull
    public abstract Presenter onCreatePresenter();

    /* JADX INFO: renamed from: tq */
    public ViewGroup mo63966tq() {
        return null;
    }

    public AbstractC13776d(Context context) {
        this(context, null);
    }

    private AbstractC13776d(Context context, AttributeSet attributeSet) {
        this(context, null, 0);
    }

    private AbstractC13776d(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        C14994c.m68256w("jky", this + " BaseMVPView init createOnChild: " + mo59081al());
        if (mo59081al()) {
            return;
        }
        m63965tp();
    }

    /* JADX INFO: renamed from: tp */
    public final void m63965tp() {
        C14994c.m68256w("jky", this + " BaseMVPView createView");
        initData();
        if (getLayoutId() > 0) {
            this.f59332oC = (ViewGroup) C15668m.inflate(getContext(), getLayoutId(), this);
        } else {
            this.f59332oC = mo63966tq();
        }
        mo59078a(this.f59332oC);
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    /* JADX INFO: renamed from: ae */
    public void mo59080ae() {
        super.mo59080ae();
        C14994c.m68256w("jky", this + " BaseMVPView onViewAttached");
        initMVP();
    }

    private void initMVP() {
        this.abm = (T) mo59082an();
        C14994c.m68256w("jky", this + " BaseMVPView initMVP mCallerContext: " + this.abm);
        if (this.mPresenter == null) {
            this.mPresenter = onCreatePresenter();
            C14994c.m68256w("jky", this + " BaseMVPView initMVP mPresenter: " + this.mPresenter + ", mContainerView: + " + this.f59332oC);
            this.mPresenter.m70398N(this.f59332oC);
        }
        this.mPresenter.m70404q(this.abm);
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    /* JADX INFO: renamed from: af */
    public void mo59666af() {
        super.mo59666af();
        T t = this.abm;
        if (t != null) {
            t.release();
        }
        Presenter presenter = this.mPresenter;
        if (presenter != null) {
            presenter.destroy();
        }
    }
}
