package com.kwad.components.core.webview.tachikoma.p1045d;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.proxy.AbstractDialogFragmentC13920j;
import com.kwad.components.core.webview.tachikoma.AbstractC14179k;
import com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14170c;
import com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14172e;
import com.kwad.components.offline.api.p1051tk.model.StyleTemplate;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.components.InterfaceC14521l;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.widget.KSFrameLayout;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.d.e */
/* JADX INFO: loaded from: classes5.dex */
public class DialogFragmentC14162e extends AbstractDialogFragmentC13920j {

    /* JADX INFO: renamed from: Cd */
    public String f59502Cd;
    private KSFrameLayout aif;
    public InterfaceC14170c akL;
    protected StyleTemplate akN;
    protected C14159b auC;
    protected InterfaceC14521l auE;
    protected AbstractC14179k auF;
    public boolean auG;
    public a auH;
    private InterfaceC14172e auK;
    private C14161d auN;
    protected List<DialogInterface.OnDismissListener> auO = new CopyOnWriteArrayList();
    public boolean auP = false;
    public AdResultData mAdResultData;
    private Presenter mPresenter;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.d.e$a */
    public interface a {
        /* JADX INFO: renamed from: ho */
        boolean mo61104ho();
    }

    /* JADX INFO: renamed from: b */
    public static DialogFragmentC14162e m65209b(b bVar) {
        DialogFragmentC14162e dialogFragmentC14162e = new DialogFragmentC14162e();
        dialogFragmentC14162e.mAdResultData = bVar.m65228iH();
        dialogFragmentC14162e.f59502Cd = bVar.getTemplateId();
        dialogFragmentC14162e.auG = bVar.auG;
        dialogFragmentC14162e.auP = bVar.auP;
        dialogFragmentC14162e.akN = bVar.auR;
        dialogFragmentC14162e.auE = bVar.auE;
        dialogFragmentC14162e.auF = bVar.auS;
        Bundle bundle = new Bundle();
        bundle.putString("templateId", bVar.getTemplateId());
        dialogFragmentC14162e.setArguments(bundle);
        return dialogFragmentC14162e;
    }

    /* JADX INFO: renamed from: a */
    public final void m65213a(InterfaceC14172e interfaceC14172e) {
        this.auK = interfaceC14172e;
    }

    /* JADX INFO: renamed from: d */
    public final void m65214d(DialogInterface.OnDismissListener onDismissListener) {
        if (onDismissListener != null) {
            this.auO.add(onDismissListener);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m65215e(DialogInterface.OnDismissListener onDismissListener) {
        this.auO.remove(onDismissListener);
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f59502Cd = getArguments().getString("templateId");
    }

    @Override // com.kwad.components.core.proxy.AbstractDialogFragmentC13920j
    /* JADX INFO: renamed from: a */
    public final View mo60450a(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        if (this.aif == null) {
            this.aif = (KSFrameLayout) layoutInflater.inflate(C14385R.layout.ksad_video_tk_dialog_layout, viewGroup, false);
        }
        return this.aif;
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onDestroyView() {
        try {
            super.onDestroyView();
        } catch (Throwable th) {
            C14994c.m68249e("TkDialogFragment", "destroy view failed:" + th);
        }
        KSFrameLayout kSFrameLayout = this.aif;
        if (kSFrameLayout != null && (kSFrameLayout.getParent() instanceof ViewGroup)) {
            ((ViewGroup) this.aif.getParent()).removeView(this.aif);
            this.aif = null;
        }
        InterfaceC14172e interfaceC14172e = this.auK;
        if (interfaceC14172e != null) {
            interfaceC14172e.mo65206hu();
        }
    }

    @Override // android.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        m65207G(view);
        InterfaceC14170c interfaceC14170c = this.akL;
        if (interfaceC14170c != null) {
            interfaceC14170c.mo61105hm();
        }
        InterfaceC14172e interfaceC14172e = this.auK;
        if (interfaceC14172e != null) {
            interfaceC14172e.mo65205hm();
        }
    }

    /* JADX INFO: renamed from: G */
    private void m65207G(View view) {
        if (this.auC == null) {
            this.auC = mo61190kQ();
        }
        mo61192kS();
        if (this.mPresenter == null) {
            Presenter presenterM65210bJ = m65210bJ();
            this.mPresenter = presenterM65210bJ;
            presenterM65210bJ.m70398N(view);
        }
        this.mPresenter.m70404q(this.auC);
    }

    /* JADX INFO: renamed from: kQ */
    public C14159b mo61190kQ() {
        return new C14159b();
    }

    /* JADX INFO: renamed from: bJ */
    private Presenter m65210bJ() {
        Presenter presenter = new Presenter();
        this.mPresenter = presenter;
        if (this.auC.auF != null) {
            presenter.m70401a(m65212zy());
        } else {
            presenter.m70401a(mo61191kR());
        }
        return this.mPresenter;
    }

    /* JADX INFO: renamed from: kR */
    public C14160c mo61191kR() {
        return new C14160c();
    }

    /* JADX INFO: renamed from: zy */
    private C14161d m65212zy() {
        if (this.auN == null) {
            this.auN = new C14161d();
        }
        return this.auN;
    }

    /* JADX INFO: renamed from: kS */
    public void mo61192kS() {
        this.auC.m65200a(this.mAdResultData);
        this.auC.mActivity = getActivity();
        C14159b c14159b = this.auC;
        c14159b.asx = this;
        c14159b.auD = this.aif;
        c14159b.f59499Cd = this.f59502Cd;
        c14159b.akN = this.akN;
        c14159b.auG = this.auG;
        c14159b.auE = this.auE;
        c14159b.auF = this.auF;
        c14159b.auH = this.auH;
        c14159b.akL = this.akL;
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        InterfaceC14170c interfaceC14170c = this.akL;
        if (interfaceC14170c != null) {
            interfaceC14170c.mo61136hu();
        }
        for (DialogInterface.OnDismissListener onDismissListener : this.auO) {
            if (onDismissListener != null) {
                onDismissListener.onDismiss(dialogInterface);
            }
        }
        InterfaceC14521l interfaceC14521l = this.auE;
        if (interfaceC14521l != null) {
            interfaceC14521l.callbackDialogDismiss();
        }
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Presenter presenter = this.mPresenter;
        if (presenter != null) {
            presenter.destroy();
            this.mPresenter = null;
        }
        C14159b c14159b = this.auC;
        if (c14159b != null) {
            c14159b.release();
            this.auC = null;
        }
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        Window window;
        Resources resources;
        int identifier;
        try {
            super.onActivityCreated(bundle);
        } catch (Throwable unused) {
        }
        if (getDialog() == null || (window = getDialog().getWindow()) == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.dimAmount = 0.0f;
        attributes.width = -1;
        attributes.height = -1;
        window.setAttributes(attributes);
        getDialog().setCanceledOnTouchOutside(false);
        window.getDecorView().setPadding(0, 0, 0, 0);
        window.setLayout(-1, -1);
        getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(0));
        window.setSoftInputMode(16);
        if (m65211f(getDialog().getOwnerActivity())) {
            window.setFlags(1024, 1024);
        }
        try {
            if (this.auE.isHideNavigationBar() && getContext() != null && (resources = getContext().getResources()) != null && (identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android")) > 0 && getContext().getResources().getDimensionPixelSize(identifier) > 0) {
                getDialog().getWindow().getDecorView().setSystemUiVisibility(5382);
            }
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
        }
        getDialog().setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.kwad.components.core.webview.tachikoma.d.e.1
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (i != 4 || keyEvent.getAction() != 0) {
                    return false;
                }
                DialogFragmentC14162e dialogFragmentC14162e = DialogFragmentC14162e.this;
                if (dialogFragmentC14162e.auP) {
                    return true;
                }
                if (dialogFragmentC14162e.auN != null) {
                    return DialogFragmentC14162e.this.auN.onBackPressed();
                }
                return false;
            }
        });
    }

    /* JADX INFO: renamed from: f */
    private static boolean m65211f(Activity activity) {
        return activity != null && (activity.getWindow().getAttributes().flags & 1024) == 1024;
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.d.e$b */
    public static class b {
        private InterfaceC14521l auE;
        private boolean auG;
        private boolean auP;
        private StyleTemplate auR;
        private AbstractC14179k auS;
        private AdResultData mAdResultData;
        private String templateId;

        /* JADX INFO: renamed from: iH */
        public final AdResultData m65228iH() {
            return this.mAdResultData;
        }

        /* JADX INFO: renamed from: a */
        public final void m65223a(AdResultData adResultData) {
            this.mAdResultData = adResultData;
        }

        public final String getTemplateId() {
            return this.templateId;
        }

        /* JADX INFO: renamed from: bP */
        public final void m65224bP(String str) {
            this.templateId = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m65222a(StyleTemplate styleTemplate) {
            this.auR = styleTemplate;
        }

        /* JADX INFO: renamed from: a */
        public final void m65221a(AbstractC14179k abstractC14179k) {
            this.auS = abstractC14179k;
        }

        /* JADX INFO: renamed from: lJ */
        public final boolean m65229lJ() {
            return this.auG;
        }

        /* JADX INFO: renamed from: bo */
        public final void m65225bo(boolean z) {
            this.auG = false;
        }

        /* JADX INFO: renamed from: bp */
        public final void m65226bp(boolean z) {
            this.auP = true;
        }

        /* JADX INFO: renamed from: zz */
        public final boolean m65230zz() {
            return this.auP;
        }

        /* JADX INFO: renamed from: c */
        public final void m65227c(InterfaceC14521l interfaceC14521l) {
            this.auE = interfaceC14521l;
        }
    }
}
