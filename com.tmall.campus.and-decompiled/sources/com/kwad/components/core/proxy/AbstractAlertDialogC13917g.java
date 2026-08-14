package com.kwad.components.core.proxy;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.annotation.CallSuper;
import androidx.annotation.LayoutRes;
import com.kwad.components.core.p975d.C13589a;
import com.kwad.sdk.C15472o;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: renamed from: com.kwad.components.core.proxy.g */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractAlertDialogC13917g extends AlertDialog {

    /* JADX INFO: renamed from: DY */
    protected ViewGroup f59380DY;
    public Activity mActivity;
    protected final Context mContext;

    /* JADX INFO: renamed from: dB */
    public float mo60229dB() {
        return -1.0f;
    }

    /* JADX INFO: renamed from: dC */
    public ViewGroup mo60230dC() {
        return null;
    }

    /* JADX INFO: renamed from: g */
    public abstract void mo60231g(View view);

    @LayoutRes
    public abstract int getLayoutId();

    /* JADX INFO: renamed from: pH */
    public boolean mo63145pH() {
        return false;
    }

    public AbstractAlertDialogC13917g(Activity activity) {
        super(activity);
        setOwnerActivity(activity);
        this.mActivity = activity;
        this.mContext = C15668m.wrapContextIfNeed(activity);
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            if (getLayoutId() != 0) {
                this.f59380DY = (ViewGroup) C15668m.inflate(this.mContext, getLayoutId(), null);
            } else {
                this.f59380DY = mo60230dC();
            }
            setContentView(this.f59380DY);
            setCanceledOnTouchOutside(mo63145pH());
            getWindow().getDecorView().setPadding(0, 0, 0, 0);
            getWindow().setBackgroundDrawable(new ColorDrawable(0));
            getWindow().clearFlags(131072);
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            if (mo60229dB() != -1.0f) {
                attributes.dimAmount = mo60229dB();
            }
            getWindow().setAttributes(attributes);
            setCancelable(true);
            mo60231g(this.f59380DY);
        } catch (Throwable th) {
            if (C15472o.m70427Gs().m70445Fu()) {
                C13589a.reportSdkCaughtException(th);
                dismiss();
                return;
            }
            throw th;
        }
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        super.setContentView(i);
        this.f59380DY = (ViewGroup) C15668m.inflate(this.mContext, i, null);
    }

    @Override // android.app.Dialog
    public <T extends View> T findViewById(int i) {
        T t = (T) this.f59380DY.findViewById(i);
        return t != null ? t : (T) super.findViewById(i);
    }

    @Override // android.app.Dialog
    @CallSuper
    public void onStart() {
        super.onStart();
        setTitle((CharSequence) null);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    @CallSuper
    public void dismiss() {
        Activity activity = this.mActivity;
        if (activity == null) {
            return;
        }
        try {
            C15668m.m71602u(activity);
        } catch (Throwable unused) {
        }
        try {
            super.dismiss();
        } catch (Throwable th) {
            C14994c.printStackTrace(th);
        }
    }
}
