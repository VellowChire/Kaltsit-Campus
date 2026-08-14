package com.kwad.components.core.page.widget.p1029a;

import android.app.Activity;
import android.app.Dialog;
import android.app.Fragment;
import android.content.ComponentCallbacks2;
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
import androidx.annotation.StyleRes;
import com.kwad.components.core.p1037t.C13974q;
import com.kwad.components.core.p1037t.C13980w;
import com.kwad.components.core.proxy.AbstractDialogFragmentC13920j;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.p1159l.p1160a.C15385a;
import com.kwad.sdk.service.ServiceProvider;
import java.util.Objects;

/* JADX INFO: renamed from: com.kwad.components.core.page.widget.a.b */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractDialogInterfaceOnKeyListenerC13887b extends AbstractDialogFragmentC13920j implements DialogInterface.OnKeyListener {

    @StyleRes
    private int agB;
    protected a agC;
    protected Fragment agD;
    protected int agx;
    protected int agy;
    private boolean agz;
    protected View mRootView;
    protected boolean agv = false;
    protected boolean agw = true;
    protected boolean agA = true;
    private boolean agE = true;
    private int agF = -1;
    private float agG = -1.0f;
    private final C15385a mBackPressDelete = new C15385a();
    private boolean agH = true;
    protected int agI = C14385R.style.ksad_Theme_Dialog_Translucent;

    /* JADX INFO: renamed from: com.kwad.components.core.page.widget.a.b$a */
    public interface a {
        /* JADX INFO: renamed from: vj */
        Fragment mo64399vj();
    }

    /* JADX INFO: renamed from: bB */
    public final AbstractDialogInterfaceOnKeyListenerC13887b m64396bB(@StyleRes int i) {
        this.agB = i;
        return this;
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (i == 4) {
            return this.mBackPressDelete.onBackPressed();
        }
        return false;
    }

    @Override // com.kwad.components.core.proxy.AbstractDialogFragmentC13920j
    /* JADX INFO: renamed from: a */
    public final View mo60450a(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        a aVar = this.agC;
        if (aVar != null) {
            this.agD = aVar.mo64399vj();
            try {
                getChildFragmentManager().beginTransaction().replace(C14385R.id.ksad_half_container_content_fragment, this.agD).commitAllowingStateLoss();
                getChildFragmentManager().executePendingTransactions();
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
            }
        }
        if (this.mRootView == null) {
            this.mRootView = layoutInflater.inflate(getLayoutId(), viewGroup, true);
        }
        return this.mRootView;
    }

    @Override // android.app.DialogFragment
    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnKeyListener(this);
        dialogOnCreateDialog.setCanceledOnTouchOutside(this.agH);
        if (mo64383uW() != 0) {
            setStyle(1, mo64383uW());
        }
        return dialogOnCreateDialog;
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Dialog dialog = getDialog();
        m64388b(dialog);
        Window window = dialog != null ? dialog.getWindow() : null;
        super.onActivityCreated(bundle);
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            if (this.agF < 0 && !Objects.equals(getTag(), "sensitive_words")) {
                this.agF = C13980w.m64755aR(ServiceProvider.getContext().getApplicationContext()) ? -2 : -1;
            }
            window.setLayout(-1, this.agF);
            if (this.agG > -1.0f) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.dimAmount = this.agG;
                window.setAttributes(attributes);
            }
        }
        if (dialog != null) {
            dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.kwad.components.core.page.widget.a.b.1
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    ComponentCallbacks2 componentCallbacks2 = AbstractDialogInterfaceOnKeyListenerC13887b.this.agD;
                    if (!(componentCallbacks2 instanceof DialogInterface.OnKeyListener)) {
                        return false;
                    }
                    ((DialogInterface.OnKeyListener) componentCallbacks2).onKey(dialogInterface, i, keyEvent);
                    return false;
                }
            });
        }
    }

    /* JADX INFO: renamed from: vd */
    private boolean m64389vd() {
        return this.agw;
    }

    /* JADX INFO: renamed from: ve */
    private boolean m64390ve() {
        return this.agv;
    }

    /* JADX INFO: renamed from: b */
    private void m64388b(Dialog dialog) {
        int iM66662k;
        Window window = dialog == null ? null : dialog.getWindow();
        if (window != null) {
            int i = -2;
            if (m64389vd()) {
                iM66662k = -2;
            } else {
                iM66662k = this.agy;
                if (iM66662k == 0) {
                    iM66662k = C14445a.m66662k(getActivity());
                }
            }
            if (!m64390ve() && (i = this.agx) == 0) {
                i = -1;
            }
            window.setLayout(i, iM66662k);
            window.setGravity(17);
            if (!this.agA) {
                window.setBackgroundDrawable(new ColorDrawable(0));
                window.setDimAmount(0.0f);
            }
            boolean zM64393vh = m64393vh();
            int i2 = this.agB;
            if (i2 == 0) {
                if (m64392vg()) {
                    window.setWindowAnimations(m64391vf());
                }
            } else {
                window.setWindowAnimations(i2);
            }
            window.setGravity((this.agz && zM64393vh) ? 21 : 81);
        }
    }

    /* JADX INFO: renamed from: vf */
    private static int m64391vf() {
        return C14385R.style.ksad_Theme_Slide;
    }

    /* JADX INFO: renamed from: vg */
    private boolean m64392vg() {
        return this.agE;
    }

    /* JADX INFO: renamed from: vh */
    private boolean m64393vh() {
        Activity activity = getActivity();
        if (C13974q.isInMultiWindowMode(activity)) {
            return C13974q.m64734e(activity);
        }
        Resources resources = ServiceProvider.getContext().getApplicationContext().getResources();
        return (resources == null || resources.getConfiguration() == null || resources.getConfiguration().orientation != 2) ? false : true;
    }

    public int getLayoutId() {
        return C14385R.layout.ksad_half_container_dialog_fragment;
    }

    /* JADX INFO: renamed from: a */
    public final void m64395a(a aVar) {
        this.agC = aVar;
    }

    /* JADX INFO: renamed from: bC */
    public final void m64397bC(int i) {
        this.agF = i;
        m64394vi();
    }

    /* JADX INFO: renamed from: j */
    public final void m64398j(float f) {
        this.agG = f;
    }

    /* JADX INFO: renamed from: vi */
    private void m64394vi() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(-1, this.agF);
    }

    public final void setCanceledOnTouchOutside(boolean z) {
        this.agH = z;
        if (getDialog() != null) {
            getDialog().setCanceledOnTouchOutside(this.agH);
        }
    }

    /* JADX INFO: renamed from: uW */
    public int mo64383uW() {
        return this.agI;
    }
}
