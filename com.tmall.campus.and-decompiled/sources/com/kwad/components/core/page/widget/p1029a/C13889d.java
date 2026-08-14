package com.kwad.components.core.page.widget.p1029a;

import android.app.Activity;
import android.app.Fragment;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.page.widget.p1029a.AbstractDialogInterfaceOnKeyListenerC13887b;
import com.kwad.components.core.proxy.AbstractDialogFragmentC13920j;
import com.kwad.sdk.p1084c.p1085a.C14445a;

/* JADX INFO: renamed from: com.kwad.components.core.page.widget.a.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13889d {
    private AbstractDialogFragmentC13920j aht;

    /* JADX INFO: renamed from: a */
    public final AbstractDialogFragmentC13920j m64438a(String str, Activity activity, AbstractDialogFragmentC13920j abstractDialogFragmentC13920j) {
        return m64435a(str, activity, abstractDialogFragmentC13920j, new C13891f(), -1);
    }

    /* JADX INFO: renamed from: a */
    private AbstractDialogFragmentC13920j m64435a(String str, Activity activity, AbstractDialogFragmentC13920j abstractDialogFragmentC13920j, InterfaceC13892g interfaceC13892g, int i) {
        return m64436a(str, activity, abstractDialogFragmentC13920j, interfaceC13892g, -1, null);
    }

    /* JADX INFO: renamed from: a */
    private AbstractDialogFragmentC13920j m64436a(String str, Activity activity, AbstractDialogFragmentC13920j abstractDialogFragmentC13920j, InterfaceC13892g interfaceC13892g, int i, @Nullable C13888c c13888c) {
        if (interfaceC13892g == null) {
            interfaceC13892g = new C13891f();
        }
        C13890e c13890eMo64443bc = interfaceC13892g.mo64443bc(str);
        c13890eMo64443bc.ahE = i;
        c13890eMo64443bc.ahG = null;
        c13890eMo64443bc.ahz = 0.8f;
        c13890eMo64443bc.ahA = C14445a.m66635a(activity, 4.0f);
        m64437a(activity, c13890eMo64443bc);
        return m64433a(activity, abstractDialogFragmentC13920j, c13890eMo64443bc);
    }

    /* JADX INFO: renamed from: a */
    private static void m64437a(Activity activity, C13890e c13890e) {
        float f = c13890e.ahx;
        if (f >= 1.0f) {
            c13890e.ahw = true;
            c13890e.ahx = 1.0f;
        } else if (f < 0.0f) {
            c13890e.ahx = 0.0f;
        }
        if (c13890e.ahw) {
            c13890e.ahy = C14445a.m66662k(activity);
            return;
        }
        float f2 = c13890e.ahx;
        if (f2 <= 0.0f || f2 > 1.0f) {
            return;
        }
        c13890e.ahy = C14445a.m66662k(activity) * f;
    }

    /* JADX INFO: renamed from: a */
    private AbstractDialogFragmentC13920j m64433a(Activity activity, AbstractDialogFragmentC13920j abstractDialogFragmentC13920j, C13890e c13890e) {
        AbstractDialogFragmentC13920j abstractDialogFragmentC13920jM64434a = m64434a(abstractDialogFragmentC13920j, c13890e);
        this.aht = abstractDialogFragmentC13920jM64434a;
        abstractDialogFragmentC13920jM64434a.m64525a(activity.getFragmentManager(), "WEB_HALF_DIALOG");
        return this.aht;
    }

    /* JADX INFO: renamed from: a */
    private AbstractDialogFragmentC13920j m64434a(AbstractDialogFragmentC13920j abstractDialogFragmentC13920j, C13890e c13890e) {
        DialogFragmentC13886a dialogFragmentC13886aM64370a = DialogFragmentC13886a.m64370a(c13890e);
        if (!c13890e.ahC) {
            dialogFragmentC13886aM64370a.m64397bC((int) c13890e.ahy);
        }
        return m64432a(dialogFragmentC13886aM64370a, abstractDialogFragmentC13920j, c13890e);
    }

    /* JADX INFO: renamed from: a */
    private AbstractDialogInterfaceOnKeyListenerC13887b m64432a(@NonNull DialogFragmentC13886a dialogFragmentC13886a, final AbstractDialogFragmentC13920j abstractDialogFragmentC13920j, C13890e c13890e) {
        dialogFragmentC13886a.m64395a(new AbstractDialogInterfaceOnKeyListenerC13887b.a() { // from class: com.kwad.components.core.page.widget.a.d.1
            @Override // com.kwad.components.core.page.widget.p1029a.AbstractDialogInterfaceOnKeyListenerC13887b.a
            /* JADX INFO: renamed from: vj */
            public final Fragment mo64399vj() {
                return abstractDialogFragmentC13920j;
            }
        });
        int i = c13890e.ahE;
        if (i > 0) {
            dialogFragmentC13886a.m64396bB(i);
        }
        return dialogFragmentC13886a;
    }

    public final void dismiss() {
        AbstractDialogFragmentC13920j abstractDialogFragmentC13920j = this.aht;
        if (abstractDialogFragmentC13920j != null) {
            abstractDialogFragmentC13920j.dismiss();
        }
    }
}
