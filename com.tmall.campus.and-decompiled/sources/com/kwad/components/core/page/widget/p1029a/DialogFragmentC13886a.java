package com.kwad.components.core.page.widget.p1029a;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p1037t.AbstractViewOnClickListenerC13966i;
import com.kwad.components.core.p1037t.C13969l;
import com.kwad.components.core.p1037t.C13979v;
import com.kwad.components.core.page.widget.p1029a.C13888c;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.view.RoundCornerNewLayout;
import com.kwad.sdk.lib.p1161ad.desigin.KSCoordinatorLayout;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import java.util.Map;

/* JADX INFO: renamed from: com.kwad.components.core.page.widget.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class DialogFragmentC13886a extends AbstractDialogInterfaceOnKeyListenerC13887b {
    private C13888c agl;
    private ColorDrawable agn;
    private C13969l.a agp;
    private Handler agq;
    private InterfaceC13893h agr;
    private C13890e agm = new C13890e();
    private int ago = 4;
    private String ags = null;

    @Override // com.kwad.components.core.page.widget.p1029a.AbstractDialogInterfaceOnKeyListenerC13887b
    /* JADX INFO: renamed from: uW */
    public final int mo64383uW() {
        return C14385R.style.ksad_Theme_Dialog_Popup_ContainerTransparent;
    }

    /* JADX INFO: renamed from: a */
    public static DialogFragmentC13886a m64370a(C13890e c13890e) {
        DialogFragmentC13886a dialogFragmentC13886a = new DialogFragmentC13886a();
        Bundle bundle = new Bundle();
        bundle.putParcelable("containerParams", c13890e);
        dialogFragmentC13886a.setArguments(bundle);
        return dialogFragmentC13886a;
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            Parcelable parcelable = getArguments().getParcelable("containerParams");
            if (parcelable instanceof C13890e) {
                this.agm = (C13890e) parcelable;
            }
            this.agl = this.agm.ahG;
        }
        m64398j(this.agm.ahz);
        Map<String, String> map = this.agm.ahH;
        if (map != null) {
            this.ags = map.get("merchantLaunchToken");
        }
    }

    @Override // android.app.Fragment
    public final void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
    }

    @Override // com.kwad.components.core.page.widget.p1029a.AbstractDialogInterfaceOnKeyListenerC13887b, android.app.DialogFragment, android.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        m64379uY();
        super.onActivityCreated(bundle);
        m64380uZ();
        m64381va();
        m64378uX();
    }

    /* JADX INFO: renamed from: uX */
    private void m64378uX() {
        if (getDialog() == null) {
            return;
        }
        C13890e c13890e = this.agm;
        if (c13890e == null || c13890e.ahF) {
            getDialog().getWindow().setSoftInputMode(18);
            this.agp = new C13969l.a() { // from class: com.kwad.components.core.page.widget.a.a.1
                @Override // com.kwad.components.core.p1037t.C13969l.a
                /* JADX INFO: renamed from: bz */
                public final void mo64384bz(int i) {
                    DialogFragmentC13886a.this.m64375by(i);
                }

                @Override // com.kwad.components.core.p1037t.C13969l.a
                /* JADX INFO: renamed from: vc */
                public final void mo64385vc() {
                    if (DialogFragmentC13886a.this.agq == null) {
                        DialogFragmentC13886a.this.agq = new Handler();
                    }
                    DialogFragmentC13886a.this.agq.postDelayed(new Runnable() { // from class: com.kwad.components.core.page.widget.a.a.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            DialogFragmentC13886a.this.m64375by(0);
                        }
                    }, 20L);
                }
            };
            C13969l.m64721a(getDialog().getWindow(), this.agp);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: by */
    public void m64375by(int i) {
        View viewFindViewById;
        if (getView() == null || i < 0 || (viewFindViewById = getView().findViewById(C14385R.id.ksad_half_bottom_container)) == null) {
            return;
        }
        viewFindViewById.setPadding(0, 0, 0, i);
    }

    /* JADX INFO: renamed from: uY */
    private void m64379uY() {
        if (this.agm.ahD) {
            return;
        }
        C13979v.m64753c(getDialog().getWindow());
    }

    /* JADX INFO: renamed from: uZ */
    private void m64380uZ() {
        if (!this.agm.ahD) {
            C13979v.m64754d(getDialog().getWindow());
        } else {
            getDialog().getWindow().clearFlags(2);
            getDialog().getWindow().setLayout(-1, -2);
        }
        if (this.agm.ahC) {
            return;
        }
        Window window = getDialog().getWindow();
        C13890e c13890e = this.agm;
        getContext();
        window.setLayout(-1, (int) c13890e.m64439vn());
    }

    /* JADX INFO: renamed from: va */
    private void m64381va() {
        if (getView() != null) {
            View viewFindViewById = getView().findViewById(C14385R.id.ksad_container_coordinator_layout);
            viewFindViewById.setOnClickListener(new AbstractViewOnClickListenerC13966i() { // from class: com.kwad.components.core.page.widget.a.a.2
            });
            if (this.agm.ahC) {
                ColorDrawable colorDrawable = new ColorDrawable(Color.parseColor("#80000000"));
                this.agn = colorDrawable;
                colorDrawable.setAlpha(0);
                viewFindViewById.setBackground(this.agn);
                FrameLayout frameLayout = (FrameLayout) getView().findViewById(C14385R.id.ksad_half_container_content_fragment);
                if (frameLayout != null) {
                    frameLayout.setBackgroundColor(0);
                    if (this.agl == null) {
                        this.agl = new C13888c();
                    }
                    this.agl.m64416aW(true);
                    this.agl.m64422k(0.8f);
                    C13888c c13888c = this.agl;
                    C13890e c13890e = this.agm;
                    getContext();
                    c13888c.m64417bD((int) c13890e.m64439vn());
                    ((KSCoordinatorLayout.LayoutParams) frameLayout.getLayoutParams()).setBehavior(this.agl);
                    this.agl.m64415a(new C13888c.a() { // from class: com.kwad.components.core.page.widget.a.a.3
                        @Override // com.kwad.components.core.page.widget.p1029a.C13888c.a
                        /* JADX INFO: renamed from: bA */
                        public final void mo64386bA(int i) {
                            if (i == 5) {
                                DialogFragmentC13886a.this.dismissAllowingStateLoss();
                            }
                            DialogFragmentC13886a dialogFragmentC13886a = DialogFragmentC13886a.this;
                            if (dialogFragmentC13886a.agD instanceof InterfaceC13893h) {
                                dialogFragmentC13886a.m64382vb();
                            }
                            if (DialogFragmentC13886a.this.agr != null && i != 1) {
                                InterfaceC13893h unused = DialogFragmentC13886a.this.agr;
                            }
                            if (i != 1) {
                                DialogFragmentC13886a.this.ago = i;
                            }
                        }

                        @Override // com.kwad.components.core.page.widget.p1029a.C13888c.a
                        /* JADX INFO: renamed from: i */
                        public final void mo64387i(float f) {
                            if (DialogFragmentC13886a.this.agr != null) {
                                InterfaceC13893h unused = DialogFragmentC13886a.this.agr;
                            }
                            DialogFragmentC13886a.this.m64377h(f);
                        }
                    });
                }
            }
            m64377h(0.0f);
            setCanceledOnTouchOutside(!this.agm.ahB);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vb */
    public void m64382vb() {
        if (((InterfaceC13893h) this.agD).m64444vo()) {
            return;
        }
        int i = this.ago;
        if (i == 3 || i == 4) {
            this.agl.setState(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public void m64377h(float f) {
        if (getView() != null) {
            FrameLayout frameLayout = (FrameLayout) getView().findViewById(C14385R.id.ksad_half_container_content_fragment);
            if (frameLayout instanceof RoundCornerNewLayout) {
                ((RoundCornerNewLayout) frameLayout).setTopRadius(f < 1.0f ? C14445a.m66635a(getView().getContext(), this.agm.ahA) : 0);
            }
        }
    }

    @Override // com.kwad.components.core.page.widget.p1029a.AbstractDialogInterfaceOnKeyListenerC13887b
    public final int getLayoutId() {
        return C14385R.layout.ksad_half_bottom_dialog_fragment;
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        Handler handler = this.agq;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.agq = null;
        }
        super.onDestroy();
    }

    @Override // com.kwad.components.core.proxy.AbstractDialogFragmentC13920j, android.app.DialogFragment
    public final void dismiss() {
        if (this.agp != null && getDialog() != null && getDialog().getWindow() != null) {
            C13969l.m64722b(getDialog().getWindow(), this.agp);
            this.agp = null;
        }
        dismissAllowingStateLoss();
    }
}
