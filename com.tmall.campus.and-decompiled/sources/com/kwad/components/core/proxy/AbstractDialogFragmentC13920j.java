package com.kwad.components.core.proxy;

import android.app.Dialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.C15518q;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.utils.C15547ab;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: renamed from: com.kwad.components.core.proxy.j */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractDialogFragmentC13920j extends DialogFragment {
    /* JADX INFO: renamed from: a */
    public abstract View mo60450a(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup);

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onAttach(Context context) {
        C15518q.checkInitSDK(context);
        super.onAttach(C15668m.wrapContextIfNeed(context));
    }

    @Override // android.app.Fragment
    @Nullable
    public Context getContext() {
        return C15668m.wrapContextIfNeed(super.getContext());
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    @NonNull
    public LayoutInflater onGetLayoutInflater(@Nullable Bundle bundle) {
        return C15668m.m71601eU(C15668m.wrapContextIfNeed(super.onGetLayoutInflater(bundle).getContext()));
    }

    @Override // android.app.Fragment
    @Nullable
    public final View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, Bundle bundle) {
        LayoutInflater layoutInflaterM71601eU = C15668m.m71601eU(C15668m.wrapContextIfNeed(layoutInflater.getContext()));
        if (getDialog() != null) {
            getDialog().requestWindowFeature(1);
        }
        return mo60450a(layoutInflaterM71601eU, viewGroup);
    }

    @Override // android.app.DialogFragment
    public int show(FragmentTransaction fragmentTransaction, String str) {
        try {
            return super.show(fragmentTransaction, str);
        } catch (Throwable unused) {
            return m64524a(fragmentTransaction, str);
        }
    }

    @Override // android.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        try {
            try {
                super.show(fragmentManager, str);
            } catch (Throwable unused) {
                C15547ab.callMethod(this, "showAllowingStateLoss", fragmentManager, str);
            }
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
            m64524a(fragmentManager.beginTransaction(), str);
        }
    }

    /* JADX INFO: renamed from: a */
    private int m64524a(FragmentTransaction fragmentTransaction, String str) {
        try {
            Boolean bool = Boolean.FALSE;
            C15547ab.m70798a(this, "mDismissed", bool);
            C15547ab.m70798a(this, "mShownByMe", Boolean.TRUE);
            C15547ab.m70798a(this, "mViewDestroyed", bool);
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
        }
        return fragmentTransaction.add(this, str).commitAllowingStateLoss();
    }

    @Override // android.app.DialogFragment
    public void dismiss() {
        try {
            if (getActivity() != null && !getActivity().isFinishing()) {
                super.dismissAllowingStateLoss();
            } else if (getActivity() == null) {
                super.dismissAllowingStateLoss();
            }
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
        }
    }

    public final boolean isShowing() {
        Dialog dialog = getDialog();
        if (dialog != null) {
            return dialog.isShowing();
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final void m64525a(FragmentManager fragmentManager, String str) {
        try {
            if (isAdded()) {
                return;
            }
            show(fragmentManager, str);
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
        }
    }
}
