package com.kwad.components.p890ad.reward.p948k.p949a;

import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.kwad.components.core.webview.tachikoma.p1045d.C14159b;
import com.kwad.components.core.webview.tachikoma.p1045d.C14160c;
import com.kwad.components.core.webview.tachikoma.p1045d.DialogFragmentC14162e;
import com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14170c;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.sdk.core.response.helper.C15133b;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.k.a.b */
/* JADX INFO: loaded from: classes5.dex */
public final class DialogFragmentC13306b extends DialogFragmentC14162e {

    /* JADX INFO: renamed from: Ck */
    private static WeakReference<DialogFragmentC13306b> f56758Ck;

    /* JADX INFO: renamed from: Ch */
    private C13290g f56759Ch;

    /* JADX INFO: renamed from: Cj */
    private long f56760Cj;

    /* JADX INFO: renamed from: kP */
    private static boolean m61188kP() {
        WeakReference<DialogFragmentC13306b> weakReference = f56758Ck;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public static DialogFragmentC13306b m61186a(C13290g c13290g, DialogFragmentC14162e.b bVar) {
        DialogFragmentC13306b dialogFragmentC13306b = new DialogFragmentC13306b();
        dialogFragmentC13306b.f56759Ch = c13290g;
        dialogFragmentC13306b.mAdResultData = bVar.m65228iH();
        dialogFragmentC13306b.f59502Cd = bVar.getTemplateId();
        dialogFragmentC13306b.auG = bVar.m65229lJ();
        dialogFragmentC13306b.auP = bVar.m65230zz();
        Bundle bundle = new Bundle();
        bundle.putString("templateId", bVar.getTemplateId());
        dialogFragmentC13306b.setArguments(bundle);
        return dialogFragmentC13306b;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static DialogFragmentC13306b m61187a(DialogFragmentC13306b dialogFragmentC13306b, Activity activity, long j, InterfaceC14170c interfaceC14170c, DialogFragmentC14162e.a aVar) {
        if (activity == null || activity.isFinishing() || m61188kP()) {
            return null;
        }
        dialogFragmentC13306b.akL = interfaceC14170c;
        dialogFragmentC13306b.auH = aVar;
        dialogFragmentC13306b.show(activity.getFragmentManager(), "tkCloseDialog");
        if (j > 0) {
            dialogFragmentC13306b.m61189t(j);
        }
        f56758Ck = new WeakReference<>(dialogFragmentC13306b);
        return dialogFragmentC13306b;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static DialogFragmentC13306b m61185a(C13290g c13290g, Activity activity, long j, DialogInterface.OnDismissListener onDismissListener, InterfaceC14170c interfaceC14170c) {
        if (activity == null || activity.isFinishing() || m61188kP()) {
            return null;
        }
        DialogFragmentC14162e.b bVar = new DialogFragmentC14162e.b();
        bVar.m65223a(c13290g.mAdResultData);
        bVar.m65224bP(C15133b.m69120er(c13290g.mAdTemplate));
        DialogFragmentC13306b dialogFragmentC13306bM61186a = m61186a(c13290g, bVar);
        dialogFragmentC13306bM61186a.akL = interfaceC14170c;
        dialogFragmentC13306bM61186a.m65214d(onDismissListener);
        dialogFragmentC13306bM61186a.m61189t(j);
        dialogFragmentC13306bM61186a.show(activity.getFragmentManager(), "tkExtraReward");
        f56758Ck = new WeakReference<>(dialogFragmentC13306bM61186a);
        return dialogFragmentC13306bM61186a;
    }

    @Override // com.kwad.components.core.webview.tachikoma.p1045d.DialogFragmentC14162e
    /* JADX INFO: renamed from: kQ */
    public final C14159b mo61190kQ() {
        return new C13305a(this.f56759Ch);
    }

    @Override // com.kwad.components.core.webview.tachikoma.p1045d.DialogFragmentC14162e
    /* JADX INFO: renamed from: kR */
    public final C14160c mo61191kR() {
        return new C13307c();
    }

    @Override // com.kwad.components.core.webview.tachikoma.p1045d.DialogFragmentC14162e
    /* JADX INFO: renamed from: kS */
    public final void mo61192kS() {
        super.mo61192kS();
        this.auC.f59500Cj = this.f56760Cj;
    }

    @Override // com.kwad.components.core.webview.tachikoma.p1045d.DialogFragmentC14162e, android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f56759Ch = null;
        f56758Ck = null;
    }

    /* JADX INFO: renamed from: t */
    private void m61189t(long j) {
        this.f56760Cj = j;
        C14159b c14159b = this.auC;
        if (c14159b != null) {
            c14159b.f59500Cj = j;
        }
    }
}
