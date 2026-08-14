package p007cj.mobile.p012fw.activity;

import p007cj.mobile.p012fw.activity.PtgInteractionPortraitActivity;

/* JADX INFO: renamed from: cj.mobile.fw.activity._c */
/* JADX INFO: loaded from: classes.dex */
public final class C2070_c implements PtgInteractionPortraitActivity.InterfaceC2064_d {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ PtgInteractionPortraitActivity f2763_a;

    public C2070_c(PtgInteractionPortraitActivity ptgInteractionPortraitActivity) {
        this.f2763_a = ptgInteractionPortraitActivity;
    }

    @Override // p007cj.mobile.p012fw.activity.PtgInteractionPortraitActivity.InterfaceC2064_d
    /* JADX INFO: renamed from: _a */
    public final void mo1242_a() {
        try {
            if (this.f2763_a.isFinishing()) {
                return;
            }
            this.f2763_a.finish();
        } catch (Exception unused) {
        }
    }
}
