package p007cj.mobile;

import android.content.Context;
import android.widget.LinearLayout;
import p007cj.mobile._an;
import p007cj.mobile.adsdk.lib.model.AdSlot;

/* JADX INFO: loaded from: classes.dex */
public abstract class _ap extends LinearLayout implements _am {

    /* JADX INFO: renamed from: _a */
    public InterfaceC1695_v f284_a;

    /* JADX INFO: renamed from: _b */
    public AdSlot f285_b;

    public _ap(Context context) {
        super(context);
        mo396_a(context);
    }

    /* JADX INFO: renamed from: _a */
    public abstract void mo396_a(Context context);

    @Override // p007cj.mobile._am
    /* JADX INFO: renamed from: _a */
    public final boolean mo405_a() {
        return !hasWindowFocus();
    }

    @Override // p007cj.mobile._am
    /* JADX INFO: renamed from: _b */
    public final boolean mo406_b() {
        return _fl.m682_a(getContext());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    public abstract void setAd(C1522_f c1522_f);

    public void setAdClickListener(InterfaceC1577_h interfaceC1577_h) {
    }

    public void setAdRenderListener(InterfaceC1695_v interfaceC1695_v) {
        this.f284_a = interfaceC1695_v;
    }

    public void setAdvertSlot(AdSlot adSlot) {
        this.f285_b = adSlot;
    }

    public abstract /* synthetic */ void setVisibilityChanged(_an.InterfaceC1459_a interfaceC1459_a);
}
