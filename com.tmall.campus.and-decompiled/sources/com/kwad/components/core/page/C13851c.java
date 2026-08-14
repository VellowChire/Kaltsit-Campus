package com.kwad.components.core.page;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.core.page.p1022a.InterfaceC13847a;
import com.kwad.components.core.page.p1025d.C13854a;
import com.kwad.components.core.page.p1025d.p1026a.C13856b;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.mvp.Presenter;

/* JADX INFO: renamed from: com.kwad.components.core.page.c */
/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"ViewConstructor"})
public final class C13851c extends C13853d {
    private InterfaceC13847a adB;

    /* JADX INFO: renamed from: a */
    public static C13851c m64198a(Context context, AdWebViewActivityProxy.C13832a c13832a) {
        C13851c c13851c = new C13851c(context);
        c13851c.m64201c(context, c13832a);
        return c13851c;
    }

    @Override // com.kwad.components.core.page.C13853d, com.kwad.components.core.p1005n.AbstractC13776d
    /* JADX INFO: renamed from: a */
    public final void mo59078a(@NonNull ViewGroup viewGroup) {
        super.mo59078a(viewGroup);
        View viewFindViewById = findViewById(C14385R.id.ksad_web_tip_bar);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
    }

    public final void setH5AuthListener(InterfaceC13847a interfaceC13847a) {
        T t = this.abm;
        if (t == 0) {
            this.adB = interfaceC13847a;
        } else {
            ((C13856b) t).setH5AuthListener(interfaceC13847a);
        }
    }

    @Override // com.kwad.components.core.page.C13853d, com.kwad.components.core.p1005n.AbstractC13776d
    /* JADX INFO: renamed from: ub, reason: merged with bridge method [inline-methods] */
    public final C13856b mo59082an() {
        C13856b c13856bMo59082an = super.mo59082an();
        InterfaceC13847a interfaceC13847a = this.adB;
        if (interfaceC13847a != null) {
            c13856bMo59082an.setH5AuthListener(interfaceC13847a);
            this.adB = null;
        }
        return c13856bMo59082an;
    }

    private C13851c(Context context) {
        super(context);
        this.adB = null;
    }

    @Override // com.kwad.components.core.page.C13853d, com.kwad.components.core.p1005n.AbstractC13776d
    @NonNull
    public final Presenter onCreatePresenter() {
        Presenter presenter = new Presenter();
        presenter.m70401a(new C13854a());
        return presenter;
    }
}
