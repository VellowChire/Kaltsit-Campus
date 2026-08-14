package com.kwad.components.core.p976e.p981e;

import android.app.DialogFragment;
import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.widget.KSFrameLayout;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: renamed from: com.kwad.components.core.e.e.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13612a extends KSFrameLayout {

    /* JADX INFO: renamed from: RJ */
    private final DialogFragment f58747RJ;

    /* JADX INFO: renamed from: RK */
    private final View f58748RK;

    /* JADX INFO: renamed from: RL */
    private C13606a.a f58749RL;

    public C13612a(@NonNull Context context, DialogFragment dialogFragment, C13606a.a aVar) {
        super(context);
        this.f58747RJ = dialogFragment;
        this.f58749RL = aVar;
        C15668m.inflate(context, C14385R.layout.ksad_seconed_confirm_dialog_layout, this);
        this.f58748RK = findViewById(C14385R.id.ksad_second_confirm_root_view);
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    /* JADX INFO: renamed from: ae */
    public final void mo59080ae() {
        super.mo59080ae();
        Presenter presenterM63357bJ = m63357bJ();
        presenterM63357bJ.m70398N(this.f58748RK);
        presenterM63357bJ.m70404q(m63358qJ());
    }

    /* JADX INFO: renamed from: bJ */
    private static Presenter m63357bJ() {
        Presenter presenter = new Presenter();
        presenter.m70401a(new ViewOnClickListenerC13615d());
        return presenter;
    }

    /* JADX INFO: renamed from: qJ */
    private C13614c m63358qJ() {
        C13614c c13614c = new C13614c();
        c13614c.f58751RJ = this.f58747RJ;
        c13614c.f58752RL = this.f58749RL;
        return c13614c;
    }
}
