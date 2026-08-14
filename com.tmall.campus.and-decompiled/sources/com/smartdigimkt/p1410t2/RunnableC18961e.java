package com.smartdigimkt.p1410t2;

import android.view.View;
import android.view.ViewGroup;
import com.smartdigimkt.p1403s2.AbstractC18839a;
import com.smartdigimkt.sdk.basead.p1406ui.RoundCornerRelativeLayout;

/* JADX INFO: renamed from: com.smartdigimkt.t2.e */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18961e implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f70035a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f70036b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f70037c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f70038d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f70039e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f70040f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f70041g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ int f70042h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f70043i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ AbstractC18962f f70044j;

    public RunnableC18961e(AbstractC18962f abstractC18962f, Object obj, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.f70044j = abstractC18962f;
        this.f70035a = obj;
        this.f70036b = i;
        this.f70037c = i2;
        this.f70038d = i3;
        this.f70039e = i4;
        this.f70040f = i5;
        this.f70041g = i6;
        this.f70042h = i7;
        this.f70043i = i8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f70044j.f70046b.f70827p;
        if (view == null) {
            AbstractC18839a.m77586a(this.f70035a, "videoComponent empty");
            return;
        }
        view.setX(this.f70036b);
        view.setY(this.f70037c);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = this.f70038d;
            layoutParams.height = this.f70039e;
            view.setLayoutParams(layoutParams);
        }
        if (view instanceof RoundCornerRelativeLayout) {
            ((RoundCornerRelativeLayout) view).setRadius(this.f70040f, this.f70041g, this.f70042h, this.f70043i);
        }
        view.requestLayout();
        AbstractC18839a.m77588b(this.f70035a, "");
    }
}
