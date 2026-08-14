package com.smartdigimkt.p1410t2;

import android.view.View;
import android.view.ViewGroup;
import com.smartdigimkt.p1403s2.AbstractC18839a;
import com.smartdigimkt.p1439y1.C19221d;
import com.smartdigimkt.sdk.basead.p1406ui.RoundCornerRelativeLayout;

/* JADX INFO: renamed from: com.smartdigimkt.t2.c */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18959c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f70022a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f70023b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f70024c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f70025d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f70026e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f70027f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f70028g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ int f70029h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f70030i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f70031j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ AbstractC18962f f70032k;

    public RunnableC18959c(AbstractC18962f abstractC18962f, Object obj, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        this.f70032k = abstractC18962f;
        this.f70022a = obj;
        this.f70023b = i;
        this.f70024c = i2;
        this.f70025d = i3;
        this.f70026e = i4;
        this.f70027f = i5;
        this.f70028g = i6;
        this.f70029h = i7;
        this.f70030i = i8;
        this.f70031j = i9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C19221d c19221d = this.f70032k.f70046b;
        View view = c19221d.f70827p;
        if (view == null) {
            view = c19221d.f70819h;
        }
        if (view == null) {
            AbstractC18839a.m77586a(this.f70022a, "playerViewContainer empty");
            return;
        }
        view.setX(this.f70023b);
        view.setY(this.f70024c);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = this.f70025d;
            layoutParams.height = this.f70026e;
            view.setLayoutParams(layoutParams);
        }
        this.f70032k.f70046b.m78201a(this.f70027f == 1, null, null);
        if (view instanceof RoundCornerRelativeLayout) {
            ((RoundCornerRelativeLayout) view).setRadius(this.f70028g, this.f70029h, this.f70030i, this.f70031j);
        }
        view.requestLayout();
        AbstractC18839a.m77588b(this.f70022a, "");
        InterfaceC18957a interfaceC18957a = this.f70032k.f70045a;
        if (interfaceC18957a != null) {
            interfaceC18957a.mo76835a();
        }
    }
}
