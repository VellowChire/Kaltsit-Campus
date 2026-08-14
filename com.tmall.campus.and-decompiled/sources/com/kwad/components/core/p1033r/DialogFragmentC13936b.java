package com.kwad.components.core.p1033r;

import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.webview.tachikoma.p1045d.C14159b;
import com.kwad.components.core.webview.tachikoma.p1045d.C14160c;
import com.kwad.components.core.webview.tachikoma.p1045d.DialogFragmentC14162e;
import com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14170c;

/* JADX INFO: renamed from: com.kwad.components.core.r.b */
/* JADX INFO: loaded from: classes5.dex */
public final class DialogFragmentC13936b extends DialogFragmentC14162e {
    protected InterfaceC14170c akL;

    /* JADX INFO: renamed from: a */
    public static DialogFragmentC13936b m64613a(DialogFragmentC14162e.b bVar) {
        DialogFragmentC13936b dialogFragmentC13936b = new DialogFragmentC13936b();
        dialogFragmentC13936b.mAdResultData = bVar.m65228iH();
        dialogFragmentC13936b.f59502Cd = bVar.getTemplateId();
        Bundle bundle = new Bundle();
        bundle.putString("templateId", bVar.getTemplateId());
        dialogFragmentC13936b.setArguments(bundle);
        return dialogFragmentC13936b;
    }

    @Override // com.kwad.components.core.webview.tachikoma.p1045d.DialogFragmentC14162e, android.app.Fragment
    public final void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        InterfaceC14170c interfaceC14170c = this.akL;
        if (interfaceC14170c != null) {
            interfaceC14170c.mo61105hm();
        }
    }

    @Override // com.kwad.components.core.webview.tachikoma.p1045d.DialogFragmentC14162e, android.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        InterfaceC14170c interfaceC14170c = this.akL;
        if (interfaceC14170c != null) {
            interfaceC14170c.mo61136hu();
        }
    }

    @Override // com.kwad.components.core.webview.tachikoma.p1045d.DialogFragmentC14162e
    /* JADX INFO: renamed from: kQ */
    public final C14159b mo61190kQ() {
        return super.mo61190kQ();
    }

    @Override // com.kwad.components.core.webview.tachikoma.p1045d.DialogFragmentC14162e
    /* JADX INFO: renamed from: kR */
    public final C14160c mo61191kR() {
        return new C13937c();
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static DialogFragmentC13936b m64612a(DialogFragmentC13936b dialogFragmentC13936b, Activity activity, InterfaceC14170c interfaceC14170c) {
        if (activity == null || activity.isFinishing()) {
            return null;
        }
        dialogFragmentC13936b.akL = interfaceC14170c;
        dialogFragmentC13936b.show(activity.getFragmentManager(), "webTKCloseDialog");
        return dialogFragmentC13936b;
    }
}
