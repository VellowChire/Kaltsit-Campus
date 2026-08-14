package com.kwad.components.p890ad.reward.p948k.p949a;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p1001j.C13763c;
import com.kwad.components.core.p1001j.C13765e;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.p976e.p981e.C13618g;
import com.kwad.components.core.webview.jshandler.C14046am;
import com.kwad.components.core.webview.jshandler.C14094y;
import com.kwad.components.core.webview.tachikoma.C14177i;
import com.kwad.components.core.webview.tachikoma.InterfaceC14178j;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.p940c.C13266e;
import com.kwad.components.p890ad.reward.p948k.C13320l;
import com.kwad.components.p890ad.reward.p948k.C13321m;
import com.kwad.components.p890ad.reward.p948k.C13322n;
import com.kwad.components.p890ad.reward.p948k.C13323o;
import com.kwad.components.p890ad.reward.p948k.C13324p;
import com.kwad.components.p890ad.reward.p948k.C13325q;
import com.kwad.components.p890ad.reward.p948k.C13326r;
import com.kwad.components.p890ad.reward.p948k.C13328t;
import com.kwad.components.p890ad.reward.p948k.InterfaceC13327s;
import com.kwad.components.p890ad.reward.page.BackPressHandleResult;
import com.kwad.sdk.components.InterfaceC14529t;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.k.a.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13308d extends C14177i implements InterfaceC13327s, C14094y.b {

    /* JADX INFO: renamed from: Cn */
    private C13266e f56764Cn;

    /* JADX INFO: renamed from: Co */
    private C13321m f56765Co;

    /* JADX INFO: renamed from: Cp */
    private C13320l f56766Cp;

    /* JADX INFO: renamed from: Cq */
    private C13322n f56767Cq;

    /* JADX INFO: renamed from: Cr */
    private List<AdTemplate> f56768Cr;

    /* JADX INFO: renamed from: Cs */
    @Nullable
    private DialogInterface.OnDismissListener f56769Cs;

    @Nullable
    private C13609d mApkDownloadHelper;

    /* JADX INFO: renamed from: ua */
    private WeakReference<C13290g> f56770ua;

    public C13308d(@NonNull C13290g c13290g, long j, Context context) {
        super(j, context);
        this.f56768Cr = null;
        this.f56770ua = new WeakReference<>(c13290g);
    }

    public C13308d(C13290g c13290g, long j, Context context, @Nullable DialogInterface.OnDismissListener onDismissListener) {
        super(-1L, context);
        this.f56768Cr = null;
        this.f56769Cs = onDismissListener;
        this.f56770ua = new WeakReference<>(c13290g);
    }

    /* JADX INFO: renamed from: kT */
    public final C13266e m61201kT() {
        return this.f56764Cn;
    }

    /* JADX INFO: renamed from: kU */
    public final C13320l m61202kU() {
        return this.f56766Cp;
    }

    /* JADX INFO: renamed from: hJ */
    public final BackPressHandleResult m61200hJ() {
        C13321m c13321m = this.f56765Co;
        if (c13321m == null) {
            return BackPressHandleResult.NOT_HANDLED;
        }
        c13321m.m61217kM();
        return BackPressHandleResult.HANDLED;
    }

    @Override // com.kwad.components.core.webview.tachikoma.C14177i
    /* JADX INFO: renamed from: a */
    public final void mo61195a(@Nullable Activity activity, AdResultData adResultData, InterfaceC14178j interfaceC14178j) {
        super.mo61195a(activity, adResultData, interfaceC14178j);
        WeakReference<C13290g> weakReference = this.f56770ua;
        C13290g c13290g = weakReference != null ? weakReference.get() : null;
        if (c13290g != null) {
            c13290g.m61056a(this);
        }
    }

    @Override // com.kwad.components.core.webview.tachikoma.C14177i
    /* JADX INFO: renamed from: kV */
    public final void mo61203kV() {
        super.mo61203kV();
        WeakReference<C13290g> weakReference = this.f56770ua;
        C13290g c13290g = weakReference != null ? weakReference.get() : null;
        if (c13290g != null) {
            c13290g.m61072b(this);
        }
    }

    @Override // com.kwad.components.core.webview.tachikoma.C14177i
    /* JADX INFO: renamed from: a */
    public final void mo60140a(C15229b c15229b, C13609d c13609d, InterfaceC14529t interfaceC14529t, ViewGroup viewGroup) {
        super.mo60140a(c15229b, c13609d, interfaceC14529t, viewGroup);
        this.mApkDownloadHelper = c13609d;
        WeakReference<C13290g> weakReference = this.f56770ua;
        InterfaceC15240a c13325q = new C13325q(c15229b, c13609d, weakReference != null ? weakReference.get() : null, this.f59507Cj, this, this.f56769Cs);
        C13618g.m63360qK().m63361a(this);
        interfaceC14529t.mo65540c(c13325q);
        C13266e c13266e = new C13266e();
        this.f56764Cn = c13266e;
        interfaceC14529t.mo65540c(c13266e);
        Context context = this.mContext;
        WeakReference<C13290g> weakReference2 = this.f56770ua;
        interfaceC14529t.mo65540c(new C13328t(context, weakReference2 != null ? weakReference2.get() : null));
        WeakReference<C13290g> weakReference3 = this.f56770ua;
        interfaceC14529t.mo65540c(new C13323o(weakReference3 != null ? weakReference3.get() : null));
        C13321m c13321m = new C13321m();
        this.f56765Co = c13321m;
        interfaceC14529t.mo65540c(c13321m);
        C13320l c13320l = new C13320l();
        this.f56766Cp = c13320l;
        interfaceC14529t.mo65540c(c13320l);
        List<AdTemplate> list = this.f56768Cr;
        if (list != null) {
            this.f56766Cp.m61216g(list);
            this.f56768Cr = null;
        }
        C14094y c14094y = new C14094y(c15229b);
        c14094y.m65139a(this);
        interfaceC14529t.mo65540c(c14094y);
        C13322n c13322n = new C13322n();
        this.f56767Cq = c13322n;
        interfaceC14529t.mo65540c(c13322n);
        interfaceC14529t.mo65540c(new C13326r(this.f56770ua));
    }

    @Override // com.kwad.components.core.webview.tachikoma.C14177i
    /* JADX INFO: renamed from: c */
    public final C14046am mo61198c(C15229b c15229b) {
        WeakReference<C13290g> weakReference = this.f56770ua;
        return new C13324p(weakReference != null ? weakReference.get() : null, getTkTemplateId(), this.f59507Cj, c15229b);
    }

    /* JADX INFO: renamed from: h */
    public final void m61199h(List<AdTemplate> list) {
        this.f56768Cr = list;
    }

    @Override // com.kwad.components.core.webview.tachikoma.C14177i, com.kwad.components.core.p976e.p981e.InterfaceC13617f
    public final void show() {
        super.show();
        WeakReference<C13290g> weakReference = this.f56770ua;
        if (weakReference != null) {
            weakReference.get().m61043E(true);
        }
    }

    @Override // com.kwad.components.core.webview.tachikoma.C14177i, com.kwad.components.core.p976e.p981e.InterfaceC13617f
    public final void dismiss() {
        WeakReference<C13290g> weakReference = this.f56770ua;
        if (weakReference != null) {
            weakReference.get().m61043E(false);
        }
        super.dismiss();
    }

    @Override // com.kwad.components.core.webview.jshandler.C14094y.b
    /* JADX INFO: renamed from: aa */
    public final void mo61196aa(AdTemplate adTemplate) {
        C13763c c13763c = new C13763c(adTemplate, C13765e.AGGREGATION);
        WeakReference<C13290g> weakReference = this.f56770ua;
        C13290g c13290g = weakReference != null ? weakReference.get() : null;
        if (c13290g != null) {
            c13290g.m61076b(c13763c);
        }
    }

    @Override // com.kwad.components.p890ad.reward.p948k.InterfaceC13327s
    /* JADX INFO: renamed from: ac */
    public final void mo61197ac(boolean z) {
        C13322n c13322n = this.f56767Cq;
        if (c13322n != null) {
            c13322n.m61218ab(z);
        }
    }
}
