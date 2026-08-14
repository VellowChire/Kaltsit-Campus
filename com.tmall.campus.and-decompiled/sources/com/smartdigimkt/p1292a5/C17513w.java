package com.smartdigimkt.p1292a5;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.smartdigimkt.p1323f1.AbstractC17852f;
import com.smartdigimkt.p1323f1.C17853g;
import com.smartdigimkt.p1323f1.C17855i;
import com.smartdigimkt.p1335h1.InterfaceC18008e;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1341i1.AbstractC18055t;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1359l1.C18180q;
import com.smartdigimkt.p1367m3.C18238a;
import com.smartdigimkt.p1367m3.C18240c;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1417u3.C19025d;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19246j;
import com.smartdigimkt.p1442y4.AbstractC19259w;
import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.SDMAd;
import com.smartdigimkt.sdk.api.format.SDMLossInfo;
import com.smartdigimkt.sdk.api.format.SDMNativeAd;
import com.smartdigimkt.sdk.api.format.SDMNativeAdListener;
import com.smartdigimkt.sdk.api.format.SDMNativeAdMediaViewListener;
import com.smartdigimkt.sdk.api.format.SDMWinInfo;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: renamed from: com.smartdigimkt.a5.w */
/* JADX INFO: loaded from: classes6.dex */
public final class C17513w implements SDMNativeAd {

    /* JADX INFO: renamed from: a */
    public final C17489a f65060a = new C17489a();

    /* JADX INFO: renamed from: b */
    public final C17855i f65061b;

    /* JADX INFO: renamed from: c */
    public final AbstractC18055t f65062c;

    /* JADX INFO: renamed from: d */
    public boolean f65063d;

    /* JADX INFO: renamed from: e */
    public WeakReference f65064e;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C17513w(C17855i c17855i) {
        AbstractC18055t abstractC18055tMo77019a;
        C17853g c17853g;
        this.f65061b = c17855i;
        if (TextUtils.isEmpty(c17855i.f66030e.f66736u0)) {
            InterfaceC18008e interfaceC18008e = c17855i.f66034i;
            if (interfaceC18008e != null) {
                abstractC18055tMo77019a = interfaceC18008e.mo77019a(c17855i.f66027b, c17855i.f66030e, c17855i.f66028c, c17855i.f66053n);
            }
        } else {
            InterfaceC18008e interfaceC18008e2 = c17855i.f66034i;
            abstractC18055tMo77019a = interfaceC18008e2 != null ? interfaceC18008e2.mo77019a(c17855i.f66027b, c17855i.f66030e, c17855i.f66028c, c17855i.f66053n) : null;
        }
        if (abstractC18055tMo77019a != null && (c17853g = c17855i.f66029d) != null) {
            abstractC18055tMo77019a.mo77065a(c17853g.f66046h, c17853g.f66047i);
            C17853g c17853g2 = c17855i.f66029d;
            abstractC18055tMo77019a.f66711k = c17853g2.f66051m;
            abstractC18055tMo77019a.mo77048a(c17853g2.f66039a == 0);
            abstractC18055tMo77019a.mo77067a(c17855i.f66029d.f66052n);
        }
        this.f65062c = abstractC18055tMo77019a;
        this.f65063d = false;
    }

    /* JADX INFO: renamed from: a */
    public final void m76493a(String str, String str2, String str3, AdError adError) {
        C17489a c17489a = this.f65060a;
        c17489a.f65028a = this.f65061b;
        C17489a.m76479a(c17489a, str, str2, adError);
        C17855i c17855i = this.f65061b;
        AbstractC19259w.m78359a(c17855i != null ? c17855i.f66037l : null, str, str2, str3);
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final void destroy() {
        this.f65062c.mo77049b();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final View generateShakeViewContainer() {
        return this.f65062c.mo77062c();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final String getAdChoiceIconUrl() {
        AbstractC18079h abstractC18079h = this.f65062c.f66702b;
        return abstractC18079h != null ? abstractC18079h.f66775g : "";
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final int getAdImageHeight() {
        int i;
        AbstractC18079h abstractC18079h = this.f65062c.f66702b;
        if (abstractC18079h == null) {
            return 0;
        }
        synchronized (abstractC18079h) {
            i = abstractC18079h.f66748J;
        }
        return i;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final int getAdImageWidth() {
        int i;
        AbstractC18079h abstractC18079h = this.f65062c.f66702b;
        if (abstractC18079h == null) {
            return 0;
        }
        synchronized (abstractC18079h) {
            i = abstractC18079h.f66747I;
        }
        return i;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final int getAdType() {
        return this.f65062c.f66708h;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final int getAdVideoHeight() {
        AbstractC18079h abstractC18079h = this.f65062c.f66702b;
        if (abstractC18079h != null) {
            return abstractC18079h.f66750L;
        }
        return 0;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final int getAdVideoWidth() {
        AbstractC18079h abstractC18079h = this.f65062c.f66702b;
        if (abstractC18079h != null) {
            return abstractC18079h.f66749K;
        }
        return 0;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final String getAppName() {
        AbstractC18079h abstractC18079h = this.f65062c.f66702b;
        return abstractC18079h != null ? abstractC18079h.f67005j0 : "";
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final String getAppVersion() {
        AbstractC18079h abstractC18079h = this.f65062c.f66702b;
        return abstractC18079h != null ? abstractC18079h.f66787s : "";
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final String getCallToAction() {
        AbstractC18079h abstractC18079h = this.f65062c.f66702b;
        return abstractC18079h != null ? abstractC18079h.f66776h : "";
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final ViewGroup getCustomAdContainer() {
        return this.f65062c.mo77063d();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final String getDescription() {
        AbstractC18079h abstractC18079h = this.f65062c.f66702b;
        return abstractC18079h != null ? abstractC18079h.f66771d : "";
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final int getDownloadStatus() {
        AbstractC18079h abstractC18079h;
        AbstractC18055t abstractC18055t = this.f65062c;
        if (abstractC18055t.f66704d || (abstractC18079h = abstractC18055t.f66702b) == null) {
            return 0;
        }
        return abstractC18079h.f66746H;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final String getFunctionUrl() {
        AbstractC18079h abstractC18079h = this.f65062c.f66702b;
        return abstractC18079h != null ? abstractC18079h.f66790v : "";
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final String getIcon() {
        AbstractC18079h abstractC18079h = this.f65062c.f66702b;
        return abstractC18079h != null ? abstractC18079h.f66773e : "";
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final int getInteractionType() {
        AbstractC18079h abstractC18079h = this.f65062c.f66702b;
        if (abstractC18079h != null) {
            return abstractC18079h.f66783o;
        }
        return 0;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final String getMainImageUrl() {
        AbstractC18079h abstractC18079h = this.f65062c.f66702b;
        return abstractC18079h != null ? abstractC18079h.f66774f : "";
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final View getMediaView(Context context, SDMNativeAdMediaViewListener sDMNativeAdMediaViewListener) {
        View viewMo77060a = this.f65062c.mo77060a(context, new C17511u(sDMNativeAdMediaViewListener));
        this.f65064e = new WeakReference(viewMo77060a);
        return viewMo77060a;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final String getPermissionUrl() {
        AbstractC18079h abstractC18079h = this.f65062c.f66702b;
        return abstractC18079h != null ? abstractC18079h.f66789u : "";
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final String getPrivacyUrl() {
        AbstractC18079h abstractC18079h = this.f65062c.f66702b;
        return abstractC18079h != null ? abstractC18079h.f66788t : "";
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final String getPublisher() {
        AbstractC18079h abstractC18079h = this.f65062c.f66702b;
        return abstractC18079h != null ? abstractC18079h.f66786r : "";
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMAdHandler
    public final SDMAd getSDMAd() {
        C17855i c17855i = this.f65061b;
        if (c17855i != null) {
            return new C17501k(c17855i);
        }
        return null;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final String getTitle() {
        AbstractC18079h abstractC18079h = this.f65062c.f66702b;
        return abstractC18079h != null ? abstractC18079h.f66769c : "";
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final long getVideoCurrentPosition() {
        return this.f65062c.mo77051f();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final long getVideoDuration() {
        AbstractC18079h abstractC18079h = this.f65062c.f66702b;
        if (abstractC18079h == null) {
            return 0L;
        }
        long j = abstractC18079h.f66751M;
        return j > 0 ? j : abstractC18079h.f67000e0 * 1000;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final boolean isAdReady() {
        boolean zM76829a;
        int i;
        String str;
        int i2;
        String str2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C17855i c17855i = this.f65061b;
        if (c17855i != null) {
            C18238a c18238a = c17855i.f66037l;
            String str3 = c18238a != null ? c18238a.f67705a : "";
            int iM76831b = c17855i.m76831b();
            this.f65061b.getClass();
            zM76829a = AbstractC17852f.m76829a(iM76831b);
            if (iM76831b == 1) {
                C17492b0.m76487a(this.f65061b, new SDMLossInfo(SDMLossInfo.LOSS_REASON.LOSS_TO_EXPIRE, 0.0d));
                this.f65062c.mo77049b();
            }
            i = iM76831b;
            str = str3;
        } else {
            zM76829a = false;
            i = 0;
            str = "";
        }
        AbstractC19029h.m77938a(zM76829a, str, this.f65061b, System.currentTimeMillis() - jCurrentTimeMillis, i);
        C17855i c17855i2 = this.f65061b;
        if (c17855i2 != null) {
            C18016a c18016a = c17855i2.f66028c;
            str2 = c18016a != null ? c18016a.f66588a : "";
            i2 = c18016a != null ? c18016a.f66589b : 0;
        } else {
            i2 = 0;
            str2 = "";
        }
        if (zM76829a) {
            AbstractC19259w.m78360a(str2, AbstractC19246j.m78318a(String.valueOf(i2)), "isready", String.valueOf(true), "");
        } else {
            AbstractC19259w.m78360a(str2, AbstractC19246j.m78318a(String.valueOf(i2)), "isready", String.valueOf(false), "");
        }
        return zM76829a;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final boolean isDownloadApp() {
        AbstractC18055t abstractC18055t = this.f65062c;
        AbstractC18079h abstractC18079h = abstractC18055t.f66702b;
        return (abstractC18079h == null || (TextUtils.isEmpty(abstractC18079h.f66786r) && TextUtils.isEmpty(abstractC18055t.f66702b.f67005j0) && TextUtils.isEmpty(abstractC18055t.f66702b.f66789u) && TextUtils.isEmpty(abstractC18055t.f66702b.f66788t) && TextUtils.isEmpty(abstractC18055t.f66702b.f66790v) && TextUtils.isEmpty(abstractC18055t.f66702b.f66787s))) ? false : true;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final boolean isTemplateAd() {
        return this.f65062c.mo77069g();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMAdHandler
    public final void notifyLoss(SDMLossInfo sDMLossInfo) {
        C17492b0.m76487a(this.f65061b, sDMLossInfo);
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMAdHandler
    public final void notifyWin(SDMWinInfo sDMWinInfo) {
        C17492b0.m76488a(this.f65061b, sDMWinInfo);
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final void onPause() {
        this.f65062c.mo77070h();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final void onResume() {
        this.f65062c.mo77071i();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final void pauseVideo() {
        this.f65062c.mo77052j();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final void registerAdView(View view, List list, List list2, FrameLayout.LayoutParams layoutParams, View view2) {
        C18073b c18073b;
        if (!this.f65063d) {
            this.f65063d = true;
            C17855i c17855i = this.f65061b;
            if (c17855i != null) {
                c17855i.m76832c();
            }
            C19025d.m77907a(C19229g.m78213f().m78225d()).m77909a(13, this.f65061b.f66037l);
        }
        this.f65062c.mo77071i();
        this.f65062c.mo77046a(view, list, list2, layoutParams, view2);
        if (this.f65062c.mo77069g() || (c18073b = this.f65061b.f66030e) == null || c18073b.mo76847e() != 2 || !(this.f65061b.f66030e instanceof AbstractC18079h)) {
            return;
        }
        WeakReference weakReference = this.f65064e;
        View view3 = weakReference != null ? (View) weakReference.get() : null;
        boolean z = (view3 == null || view3.getParent() == null) ? false : true;
        C17855i c17855i2 = this.f65061b;
        C18238a c18238a = c17855i2.f66037l;
        C18073b c18073b2 = c17855i2.f66030e;
        String str = c18073b2.f67010o0;
        String str2 = c18073b2.f66765a;
        C18240c c18240c = new C18240c(null, null);
        c18240c.f67763a = "1004710";
        c18240c.m77298a(c18238a);
        c18240c.f67774l = String.valueOf(c18238a.f67693O);
        c18240c.f67775m = c18238a.f67694P;
        c18240c.f67776n = str;
        c18240c.f67777o = str2;
        c18240c.f67778p = z ? "1" : "2";
        AbstractC19029h.m77931a(c18240c);
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final void resumeVideo() {
        this.f65062c.mo77053k();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final void setAutoPlay(String str) {
        this.f65062c.mo77067a(str);
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final void setListener(SDMNativeAdListener sDMNativeAdListener) {
        this.f65062c.mo77066a(new C18180q(this.f65061b, new C17512v(this, sDMNativeAdListener)));
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final void setMute(boolean z) {
        this.f65062c.mo77048a(z);
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final void unregisterView() {
        this.f65062c.mo77054l();
    }
}
