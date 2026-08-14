package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1359l1.C18183t;
import com.smartdigimkt.p1359l1.InterfaceC18164a;
import com.smartdigimkt.p1372n2.C18339u;
import com.smartdigimkt.p1396r1.C18573a0;
import com.smartdigimkt.p1396r1.InterfaceC18584b3;
import com.smartdigimkt.p1442y4.AbstractC19247k;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseBannerATView extends BaseATView {

    /* JADX INFO: renamed from: G */
    public static final /* synthetic */ int f69063G = 0;

    /* JADX INFO: renamed from: C */
    public final InterfaceC18164a f69064C;

    /* JADX INFO: renamed from: D */
    public CloseImageView f69065D;

    /* JADX INFO: renamed from: E */
    public final C18339u f69066E;

    /* JADX INFO: renamed from: F */
    public View f69067F;
    public final String TAG;

    public BaseBannerATView(Context context) {
        super(context);
        this.TAG = getClass().getSimpleName();
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: a */
    public final void mo77726a(C18183t c18183t) {
        InterfaceC18164a interfaceC18164a = this.f69064C;
        if (interfaceC18164a != null) {
            interfaceC18164a.onAdClick(c18183t);
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: g */
    public final void mo77735g() {
        InterfaceC18164a interfaceC18164a = this.f69064C;
        if (interfaceC18164a != null) {
            interfaceC18164a.onAdShow(new C18183t());
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    public int getATViewType() {
        return 4;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    public RelativeLayout.LayoutParams getSpecialNoteViewLayoutParams() {
        int measuredHeight = getMeasuredHeight() - AbstractC19247k.m78321a(getContext(), 12.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        layoutParams.setMargins(0, measuredHeight, 0, 0);
        return layoutParams;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C18339u c18339u;
        if (this.f69067F == null) {
            this.f69067F = findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_guide2click_container", "id"));
        }
        View view = this.f69067F;
        return ((view == null || view.getVisibility() != 0) && (c18339u = this.f69066E) != null) ? c18339u.m77354a(motionEvent) : super.onInterceptTouchEvent(motionEvent);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        C18339u c18339u;
        if (this.f69067F == null) {
            this.f69067F = findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_guide2click_container", "id"));
        }
        View view = this.f69067F;
        if ((view != null && view.getVisibility() == 0) || (c18339u = this.f69066E) == null) {
            return super.onTouchEvent(motionEvent);
        }
        c18339u.m77353a(this, motionEvent);
        return true;
    }

    @Override // android.view.View
    public void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        if (z) {
            mo77722a(110);
        } else {
            mo77722a(111);
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (Build.VERSION.SDK_INT < 28) {
            if (z) {
                mo77722a(110);
            } else {
                mo77722a(111);
            }
        }
    }

    public BaseBannerATView(Context context, C18016a c18016a, AbstractC18074c abstractC18074c, InterfaceC18164a interfaceC18164a) {
        AbstractC18075d abstractC18075d;
        super(context, c18016a, abstractC18074c);
        this.TAG = getClass().getSimpleName();
        this.f69064C = interfaceC18164a;
        if (c18016a == null || (abstractC18075d = c18016a.f66605r) == null || abstractC18075d.f66914o0 < 2) {
            return;
        }
        C18339u c18339u = new C18339u();
        this.f69066E = c18339u;
        c18339u.f67980e = new C18573a0(this);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: a */
    public final void mo77723a(int i, int i2) {
        super.mo77723a(i, i2);
        m77720a((InterfaceC18584b3) this.f69065D, true);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: a */
    public final void mo77728a(boolean z) {
        InterfaceC18164a interfaceC18164a = this.f69064C;
        if (interfaceC18164a != null) {
            interfaceC18164a.onDeeplinkCallback(z);
        }
    }
}
