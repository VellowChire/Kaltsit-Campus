package com.smartdigimkt.p1335h1;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1341i1.AbstractC18055t;
import com.smartdigimkt.p1341i1.C18050o;
import com.smartdigimkt.p1341i1.C18054s;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1343i3.C18072a;
import com.smartdigimkt.p1359l1.AbstractC18165b;
import com.smartdigimkt.p1359l1.C18168e;
import com.smartdigimkt.p1359l1.C18180q;
import com.smartdigimkt.p1359l1.InterfaceC18164a;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import com.smartdigimkt.p1443z.AbstractC19283s;
import com.smartdigimkt.sdk.basead.p1406ui.AsseblemCardSplashATView;
import com.smartdigimkt.sdk.basead.p1406ui.AsseblemSplashATView;
import com.smartdigimkt.sdk.basead.p1406ui.BaseATActivity;
import com.smartdigimkt.sdk.basead.p1406ui.BaseBannerATView;
import com.smartdigimkt.sdk.basead.p1406ui.BaseSdkSplashATView;
import com.smartdigimkt.sdk.basead.p1406ui.BaseSplashATView;
import com.smartdigimkt.sdk.basead.p1406ui.MraidBannerATView;
import com.smartdigimkt.sdk.basead.p1406ui.MraidSplashATView;
import com.smartdigimkt.sdk.basead.p1406ui.SdkBannerATView;
import com.smartdigimkt.sdk.basead.p1406ui.SinglePictureBottomSlideSplashATView;
import com.smartdigimkt.sdk.basead.p1406ui.SinglePictureSplashATView;
import com.smartdigimkt.sdk.basead.p1406ui.h5template.WTWebViewSplashATView;
import java.util.Map;

/* JADX INFO: renamed from: com.smartdigimkt.h1.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C18006c implements InterfaceC18008e {

    /* JADX INFO: renamed from: a */
    public AbstractC18079h f66576a;

    /* JADX INFO: renamed from: b */
    public final C18016a f66577b;

    /* JADX INFO: renamed from: c */
    public InterfaceC18164a f66578c;

    /* JADX INFO: renamed from: d */
    public BaseSplashATView f66579d;

    /* JADX INFO: renamed from: e */
    public BaseBannerATView f66580e;

    public C18006c(AbstractC18079h abstractC18079h, C18016a c18016a) {
        this.f66576a = abstractC18079h;
        this.f66577b = c18016a;
    }

    @Override // com.smartdigimkt.p1335h1.InterfaceC18008e
    /* JADX INFO: renamed from: a */
    public final void mo77020a(Activity activity, Map map, String str, String str2, String str3) {
        C18168e c18168e = AbstractC18165b.f67549a;
        c18168e.f67555a.put(str, new C18004a(this, map, str3, str));
        C18072a c18072a = new C18072a();
        c18072a.f66732c = this.f66576a;
        c18072a.f66733d = str;
        c18072a.f66730a = 1;
        c18072a.f66735f = this.f66577b;
        c18072a.f66734e = AbstractC19244h.m78310y(activity);
        c18072a.f66731b = str2;
        BaseATActivity.m77716a(activity, c18072a);
    }

    @Override // com.smartdigimkt.p1335h1.InterfaceC18008e
    /* JADX INFO: renamed from: b */
    public final void mo77023b(Activity activity, Map map, String str, String str2, String str3) {
        C18168e c18168e = AbstractC18165b.f67549a;
        c18168e.f67555a.put(str, new C18005b(this, map, str3, str));
        C18072a c18072a = new C18072a();
        c18072a.f66732c = this.f66576a;
        c18072a.f66733d = str;
        c18072a.f66730a = 3;
        c18072a.f66735f = this.f66577b;
        c18072a.f66734e = AbstractC19244h.m78310y(activity);
        c18072a.f66731b = str2;
        BaseATActivity.m77716a(activity, c18072a);
    }

    @Override // com.smartdigimkt.p1335h1.InterfaceC18008e
    public final void destroy() {
        BaseSplashATView baseSplashATView = this.f66579d;
        if (baseSplashATView != null) {
            baseSplashATView.destroy();
            this.f66579d = null;
        }
        BaseBannerATView baseBannerATView = this.f66580e;
        if (baseBannerATView != null) {
            baseBannerATView.destroy();
            this.f66580e = null;
        }
    }

    @Override // com.smartdigimkt.p1335h1.InterfaceC18008e
    public final boolean isAdReady() {
        AbstractC18079h abstractC18079h = this.f66576a;
        if (abstractC18079h == null) {
            return false;
        }
        if (abstractC18079h.f66794z != 2 || abstractC18079h.f66756R) {
            return AbstractC19283s.m78386a(abstractC18079h, this.f66577b);
        }
        return false;
    }

    @Override // com.smartdigimkt.p1335h1.InterfaceC18008e
    /* JADX INFO: renamed from: a */
    public final void mo77022a(C18180q c18180q) {
        this.f66578c = c18180q;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007e  */
    @Override // com.smartdigimkt.p1335h1.InterfaceC18008e
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo77021a(ViewGroup viewGroup, Map map, boolean z) {
        int iM77080d = this.f66576a.m77080d();
        if (iM77080d == 2) {
            this.f66579d = new MraidSplashATView(viewGroup.getContext(), this.f66577b, this.f66576a, this.f66578c);
        } else if (iM77080d == 3) {
            if (AbstractC19283s.m78389b(this.f66576a)) {
                this.f66579d = new WTWebViewSplashATView(viewGroup.getContext(), this.f66577b, this.f66576a, this.f66578c);
            } else {
                if (this.f66576a.f66791w.f66948z1 != 1) {
                    InterfaceC18164a interfaceC18164a = this.f66578c;
                    if (interfaceC18164a != null) {
                        interfaceC18164a.onShowFailed(new C17633f(C4691b.f13856k, "Splash show without h5 template html!"));
                        return;
                    }
                    return;
                }
                if (!BaseSdkSplashATView.isSinglePicture(this.f66576a, this.f66577b.f66605r)) {
                    AbstractC18075d abstractC18075d = this.f66577b.f66605r;
                    if (abstractC18075d.f66915o1 == 2 && abstractC18075d.f66907m != 2) {
                        this.f66579d = new SinglePictureBottomSlideSplashATView(viewGroup.getContext(), this.f66577b, this.f66576a, this.f66578c);
                    } else {
                        this.f66579d = new SinglePictureSplashATView(viewGroup.getContext(), this.f66577b, this.f66576a, this.f66578c);
                    }
                } else {
                    AbstractC18075d abstractC18075d2 = this.f66577b.f66605r;
                    if (abstractC18075d2.f66912n1 == 2 && abstractC18075d2.f66907m != 2) {
                        this.f66579d = new AsseblemCardSplashATView(viewGroup.getContext(), this.f66577b, this.f66576a, this.f66578c);
                    } else {
                        this.f66579d = new AsseblemSplashATView(viewGroup.getContext(), this.f66577b, this.f66576a, this.f66578c);
                    }
                }
            }
        } else if (!BaseSdkSplashATView.isSinglePicture(this.f66576a, this.f66577b.f66605r)) {
        }
        this.f66579d.setAdExtraInfoMap(map);
        this.f66579d.setDontCountDown(z);
        viewGroup.addView(this.f66579d, -1, -1);
    }

    @Override // com.smartdigimkt.p1335h1.InterfaceC18008e
    /* JADX INFO: renamed from: a */
    public final View mo77018a(Context context) {
        if (this.f66580e == null && isAdReady()) {
            if (this.f66576a.m77085j()) {
                this.f66580e = new MraidBannerATView(context, this.f66577b, this.f66576a, this.f66578c);
            } else {
                this.f66580e = new SdkBannerATView(context, this.f66577b, this.f66576a, this.f66578c);
            }
        }
        return this.f66580e;
    }

    @Override // com.smartdigimkt.p1335h1.InterfaceC18008e
    /* JADX INFO: renamed from: a */
    public final AbstractC18055t mo77019a(Context context, AbstractC18079h abstractC18079h, C18016a c18016a, boolean z) {
        if (z) {
            return new C18054s(context, abstractC18079h, c18016a, z);
        }
        return new C18050o(context, abstractC18079h, c18016a, z);
    }
}
