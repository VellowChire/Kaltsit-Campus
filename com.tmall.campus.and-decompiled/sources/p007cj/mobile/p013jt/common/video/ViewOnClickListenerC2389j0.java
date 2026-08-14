package p007cj.mobile.p013jt.common.video;

import android.view.View;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.core.JuTuiAssets;

/* JADX INFO: renamed from: cj.mobile.jt.common.video.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnClickListenerC2389j0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2395m0 f3405a;

    public ViewOnClickListenerC2389j0(C2395m0 c2395m0) {
        this.f3405a = c2395m0;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C2395m0 c2395m0 = this.f3405a;
        boolean z = !c2395m0.f3453f;
        c2395m0.f3453f = z;
        if (z) {
            c2395m0.f3449b.setImageBitmap(JuTuiAssets.getAsset2Bitmap(c2395m0.getContext(), JuTuiAssets.IC_VOLUME_OFF));
        } else {
            c2395m0.f3449b.setImageBitmap(JuTuiAssets.getAsset2Bitmap(c2395m0.getContext(), JuTuiAssets.IC_VOLUME_ON));
        }
        C2395m0 c2395m02 = this.f3405a;
        InterfaceC2393l0 interfaceC2393l0 = c2395m02.f3455h;
        if (interfaceC2393l0 != null) {
            boolean z2 = c2395m02.f3453f;
            C2168a.m1336a("JuTuiVideoPlayer", "Control overlay mute clicked: " + z2);
            ((C2378e) interfaceC2393l0).f3389a.setMuted(z2);
        }
    }
}
