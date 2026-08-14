package com.smartdigimkt.p1292a5;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1361l3.C18190a;
import com.smartdigimkt.p1371n1.C18311j;
import com.smartdigimkt.p1371n1.C18312k;
import com.smartdigimkt.p1371n1.C18313l;
import com.smartdigimkt.p1371n1.C18314m;
import com.smartdigimkt.p1429w3.C19175c;
import com.smartdigimkt.p1429w3.C19180h;
import com.smartdigimkt.sdk.api.format.SDMAd;
import com.smartdigimkt.sdk.api.format.SDMLossInfo;
import com.smartdigimkt.sdk.api.format.SDMNativeAd;
import com.smartdigimkt.sdk.api.format.SDMNativeAdListener;
import com.smartdigimkt.sdk.api.format.SDMNativeAdMediaViewListener;
import com.smartdigimkt.sdk.api.format.SDMWinInfo;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.smartdigimkt.a5.t */
/* JADX INFO: loaded from: classes6.dex */
public final class C17510t implements SDMNativeAd {

    /* JADX INFO: renamed from: a */
    public final C18314m f65056a;

    public C17510t(C18314m c18314m) {
        this.f65056a = c18314m;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final void destroy() {
        this.f65056a.getClass();
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final View generateShakeViewContainer() {
        return null;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final String getAdChoiceIconUrl() {
        C18190a c18190a = this.f65056a.f67888e;
        return c18190a != null ? c18190a.f66775g : "";
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final int getAdImageHeight() {
        int i;
        C18190a c18190a = this.f65056a.f67888e;
        if (c18190a == null) {
            return 0;
        }
        synchronized (c18190a) {
            i = c18190a.f66748J;
        }
        return i;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final int getAdImageWidth() {
        int i;
        C18190a c18190a = this.f65056a.f67888e;
        if (c18190a == null) {
            return 0;
        }
        synchronized (c18190a) {
            i = c18190a.f66747I;
        }
        return i;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final int getAdType() {
        return 0;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final int getAdVideoHeight() {
        return 0;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final int getAdVideoWidth() {
        return 0;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final String getAppName() {
        return "";
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final String getAppVersion() {
        return "";
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final String getCallToAction() {
        C18190a c18190a = this.f65056a.f67888e;
        return c18190a != null ? c18190a.f66776h : "";
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final ViewGroup getCustomAdContainer() {
        return null;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final String getDescription() {
        C18190a c18190a = this.f65056a.f67888e;
        return c18190a != null ? c18190a.f66771d : "";
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final int getDownloadStatus() {
        C18190a c18190a = this.f65056a.f67888e;
        if (c18190a != null) {
            return c18190a.f66746H;
        }
        return 0;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final String getFunctionUrl() {
        return "";
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final String getIcon() {
        C18190a c18190a = this.f65056a.f67888e;
        return c18190a != null ? c18190a.f66773e : "";
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final int getInteractionType() {
        C18190a c18190a = this.f65056a.f67888e;
        if (c18190a != null) {
            return c18190a.f66783o;
        }
        return 0;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final String getMainImageUrl() {
        C18190a c18190a = this.f65056a.f67888e;
        return c18190a != null ? c18190a.f66774f : "";
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final View getMediaView(Context context, SDMNativeAdMediaViewListener sDMNativeAdMediaViewListener) {
        this.f65056a.getClass();
        return null;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final String getPermissionUrl() {
        return "";
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final String getPrivacyUrl() {
        return "";
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final String getPublisher() {
        return "";
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMAdHandler
    public final SDMAd getSDMAd() {
        return null;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final String getTitle() {
        C18190a c18190a = this.f65056a.f67888e;
        return c18190a != null ? c18190a.f66769c : "";
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final long getVideoCurrentPosition() {
        return 0L;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final long getVideoDuration() {
        return 0L;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final boolean isAdReady() {
        C18314m c18314m = this.f65056a;
        if (c18314m != null) {
            return c18314m.mo77338d();
        }
        return false;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final boolean isDownloadApp() {
        return false;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final boolean isTemplateAd() {
        return false;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMAdHandler
    public final void notifyLoss(SDMLossInfo sDMLossInfo) {
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMAdHandler
    public final void notifyWin(SDMWinInfo sDMWinInfo) {
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final void onPause() {
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final void onResume() {
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final void pauseVideo() {
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final void registerAdView(View view, List list, List list2, FrameLayout.LayoutParams layoutParams, View view2) {
        C18190a c18190a;
        C18016a c18016a;
        C18314m c18314m = this.f65056a;
        if (c18314m != null) {
            c18314m.f67905j = view;
            if (view != null && (view instanceof ViewGroup) && (c18190a = c18314m.f67888e) != null && (c18016a = c18314m.f67885b) != null) {
                c18314m.f67910o = new C18313l(c18314m, (ViewGroup) view, c18190a, c18016a, new C18312k(c18314m));
            }
            C18311j c18311j = new C18311j(c18314m);
            if (c18314m.f67903h == null) {
                view.getContext();
                c18314m.f67903h = new C19175c(1);
            }
            c18314m.f67903h.m78108a(view, c18311j);
            if (list == null || list.size() <= 0) {
                C18314m.m77339a(view, c18314m.f67908m);
            } else {
                View[] viewArr = new View[1];
                c18314m.m77341a(view, viewArr);
                View view3 = viewArr[0];
                if (view3 != null) {
                    c18314m.f67907l = view3;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    View view4 = (View) it.next();
                    if (view4 != null) {
                        view4.setOnClickListener(c18314m.f67908m);
                    }
                }
            }
            if (list2 == null || list2.size() <= 0) {
                return;
            }
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                View view5 = (View) it2.next();
                if (view5 != null) {
                    view5.setOnClickListener(c18314m.f67909n);
                }
            }
        }
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final void resumeVideo() {
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final void setAutoPlay(String str) {
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final void setListener(SDMNativeAdListener sDMNativeAdListener) {
        this.f65056a.f67902g = new C17509s(sDMNativeAdListener);
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final void setMute(boolean z) {
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAd
    public final void unregisterView() {
        C19175c c19175c = this.f65056a.f67903h;
        if (c19175c != null) {
            c19175c.f70608b.clear();
            c19175c.f70609c.clear();
            C19180h c19180h = c19175c.f70607a;
            c19180h.f70624d.clear();
            c19180h.f70628h.removeMessages(0);
            c19180h.f70629i = false;
        }
    }
}
