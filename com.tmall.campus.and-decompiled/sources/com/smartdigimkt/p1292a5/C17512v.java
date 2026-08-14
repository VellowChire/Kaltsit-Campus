package com.smartdigimkt.p1292a5;

import com.smartdigimkt.p1304c3.C17612b;
import com.smartdigimkt.p1304c3.C17613c;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1323f1.C17855i;
import com.smartdigimkt.p1332g4.AbstractC17996b;
import com.smartdigimkt.p1332g4.C17995a;
import com.smartdigimkt.p1341i1.AbstractC18055t;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1359l1.C18183t;
import com.smartdigimkt.p1359l1.InterfaceC18181r;
import com.smartdigimkt.p1367m3.C18238a;
import com.smartdigimkt.p1367m3.C18240c;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.sdk.api.format.SDMNativeAdListener;

/* JADX INFO: renamed from: com.smartdigimkt.a5.v */
/* JADX INFO: loaded from: classes6.dex */
public final class C17512v implements InterfaceC18181r {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SDMNativeAdListener f65058a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17513w f65059b;

    public C17512v(C17513w c17513w, SDMNativeAdListener sDMNativeAdListener) {
        this.f65059b = c17513w;
        this.f65058a = sDMNativeAdListener;
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18181r
    /* JADX INFO: renamed from: a */
    public final void mo76492a(int i) {
        C18073b c18073b = this.f65059b.f65061b.f66030e;
        if (c18073b == null || c18073b.mo76847e() != 2) {
            return;
        }
        C17855i c17855i = this.f65059b.f65061b;
        C18073b c18073b2 = c17855i.f66030e;
        if (c18073b2 instanceof AbstractC18079h) {
            C18238a c18238a = c17855i.f66037l;
            String str = c18073b2.f67010o0;
            String str2 = c18073b2.f66765a;
            C18240c c18240c = new C18240c(null, null);
            c18240c.f67763a = "1004709";
            c18240c.m77298a(c18238a);
            c18240c.f67774l = String.valueOf(c18238a.f67693O);
            c18240c.f67775m = c18238a.f67694P;
            c18240c.f67776n = c18238a.f67709c;
            c18240c.f67777o = str;
            c18240c.f67778p = str2;
            c18240c.f67779q = String.valueOf(i);
            c18240c.f67780r = "1";
            AbstractC19029h.m77931a(c18240c);
        }
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18164a
    public final void onAdClick(C18183t c18183t) {
        this.f65059b.m76493a("click", "success", "", null);
        AbstractC18055t abstractC18055t = this.f65059b.f65062c;
        if (abstractC18055t.f66702b.f66784p == 67) {
            if (abstractC18055t.m77068a(true, false)) {
                C17613c.m76582a(C19229g.m78213f().m78225d()).m76578a(this.f65059b.f65062c.f66702b.f66765a, 1, 0);
            }
            if (this.f65059b.f65062c.m77068a(false, false)) {
                C17612b.m76581a(C19229g.m78213f().m78225d()).m76578a(this.f65059b.f65062c.f66702b.f66765a, 1, 0);
            }
        }
        SDMNativeAdListener sDMNativeAdListener = this.f65058a;
        if (sDMNativeAdListener != null) {
            sDMNativeAdListener.onAdClick();
        }
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18164a
    public final void onAdClosed() {
        this.f65059b.m76493a("close", "success", "", null);
        SDMNativeAdListener sDMNativeAdListener = this.f65058a;
        if (sDMNativeAdListener != null) {
            sDMNativeAdListener.onAdClosed();
        }
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18164a
    public final void onAdShow(C18183t c18183t) {
        this.f65059b.m76493a("impression", "success", "", null);
        C17513w c17513w = this.f65059b;
        if (c17513w.f65061b.f66030e.f66784p == 67) {
            if (c17513w.f65062c.m77068a(true, true)) {
                C17613c.m76582a(C19229g.m78213f().m78225d()).m76578a(this.f65059b.f65062c.f66702b.f66765a, 0, 1);
            }
            if (this.f65059b.f65062c.m77068a(false, true)) {
                C17612b.m76581a(C19229g.m78213f().m78225d()).m76578a(this.f65059b.f65062c.f66702b.f66765a, 0, 1);
            }
        }
        SDMNativeAdListener sDMNativeAdListener = this.f65058a;
        if (sDMNativeAdListener != null) {
            sDMNativeAdListener.onAdShow();
        }
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18164a
    public final void onDeeplinkCallback(boolean z) {
        this.f65059b.m76493a("deeplink", z ? "success" : "fail", "", null);
        SDMNativeAdListener sDMNativeAdListener = this.f65058a;
        if (sDMNativeAdListener != null) {
            sDMNativeAdListener.onDeeplinkCallback(z);
        }
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18164a
    public final void onShowFailed(C17633f c17633f) {
        String str = c17633f != null ? c17633f.f65399b : "";
        this.f65059b.m76493a("show_failed", "fail", c17633f != null ? c17633f.m76608a() : "", new C17995a(c17633f != null ? c17633f.f65398a : "", str));
        SDMNativeAdListener sDMNativeAdListener = this.f65058a;
        if (sDMNativeAdListener != null) {
            if (c17633f != null) {
                sDMNativeAdListener.onShowFailed(AbstractC17996b.m77003a("20002", c17633f.f65399b));
            } else {
                sDMNativeAdListener.onShowFailed(AbstractC17996b.m77003a("20002", ""));
            }
        }
    }
}
