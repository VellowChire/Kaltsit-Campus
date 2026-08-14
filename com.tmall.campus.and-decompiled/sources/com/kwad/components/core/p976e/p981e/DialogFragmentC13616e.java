package com.kwad.components.core.p976e.p981e;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.proxy.AbstractDialogFragmentC13920j;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.p1107d.C14994c;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.e.e.e */
/* JADX INFO: loaded from: classes5.dex */
public final class DialogFragmentC13616e extends AbstractDialogFragmentC13920j {

    /* JADX INFO: renamed from: RL */
    private C13606a.a f58756RL;

    /* JADX INFO: renamed from: RP */
    private boolean f58757RP = false;
    private Activity mActivity;

    /* JADX INFO: renamed from: a */
    public static void m63359a(Activity activity, C13606a.a aVar) {
        if (activity == null || aVar == null) {
            return;
        }
        DialogFragmentC13616e dialogFragmentC13616e = new DialogFragmentC13616e();
        dialogFragmentC13616e.f58756RL = aVar;
        dialogFragmentC13616e.mActivity = activity;
        dialogFragmentC13616e.show(activity.getFragmentManager(), "second_confirm_dialog");
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public final void onStart() {
        super.onStart();
    }

    @Override // android.app.DialogFragment
    @NonNull
    public final Dialog onCreateDialog(Bundle bundle) {
        C13618g.m63360qK().m63363qL();
        C13606a.a aVar = this.f58756RL;
        if (aVar != null) {
            C14552c.m67139b(aVar.getAdTemplate(), 229, (JSONObject) null);
        }
        return super.onCreateDialog(bundle);
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        C13618g.m63360qK().m63364qM();
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.f58757RP) {
            return;
        }
        dismiss();
    }

    @Override // com.kwad.components.core.proxy.AbstractDialogFragmentC13920j
    /* JADX INFO: renamed from: a */
    public final View mo60450a(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        try {
            getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(0));
            getDialog().setCanceledOnTouchOutside(false);
            getDialog().setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.kwad.components.core.e.e.e.1
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    return i == 4;
                }
            });
            if (this.mActivity != null && this.f58756RL != null) {
                this.f58757RP = true;
                return new C13612a(this.mActivity, this, this.f58756RL);
            }
            this.f58757RP = false;
            return null;
        } catch (Exception e) {
            this.f58757RP = false;
            C14994c.printStackTraceOnly(e);
            return null;
        }
    }
}
