package com.anythink.core.common.p145l.p156g;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.anythink.core.api.ATAdAppInfo;
import com.anythink.core.api.ATCompViewListener;
import com.anythink.core.api.ATCustomVideo;
import com.anythink.core.api.ATNativeAdInfo;
import com.anythink.core.api.ATShakeViewListener;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.IATAdvertiserInfoOperate;
import com.anythink.core.basead.p105b.C4471b;
import com.anythink.core.common.C4813k;
import com.anythink.core.common.inner.p136ui.thirdparty.ThirdPartyMediaView;
import com.anythink.core.common.p117d.InterfaceC4564n;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p202v.C5202p;
import com.anythink.core.p215e.C5273l;
import com.mobile.auth.gatewayauth.Constant;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.core.common.l.g.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C4848d extends BaseAd implements InterfaceC4845a, Serializable {

    /* JADX INFO: renamed from: a */
    private int f14826a;

    /* JADX INFO: renamed from: b */
    private int f14827b;

    /* JADX INFO: renamed from: c */
    private int f14828c;

    /* JADX INFO: renamed from: d */
    private int f14829d;

    /* JADX INFO: renamed from: e */
    private int f14830e;

    /* JADX INFO: renamed from: f */
    private BaseAd f14831f;

    /* JADX INFO: renamed from: g */
    private Map<String, Object> f14832g;

    /* JADX INFO: renamed from: h */
    private View f14833h;

    /* JADX INFO: renamed from: i */
    private int f14834i;

    /* JADX INFO: renamed from: j */
    private int f14835j;

    /* JADX INFO: renamed from: k */
    private int f14836k;

    /* JADX INFO: renamed from: l */
    private volatile ThirdPartyMediaView f14837l;

    /* JADX INFO: renamed from: m */
    private final Object f14838m = new Object();

    /* JADX INFO: renamed from: n */
    private int f14839n;

    /* JADX INFO: renamed from: t */
    private static void m11537t() {
    }

    public C4848d(BaseAd baseAd, Map<String, Object> map) {
        this.f14826a = 1;
        this.f14827b = 5;
        this.f14828c = 1;
        this.f14830e = 5;
        this.f14839n = 1;
        this.f14831f = baseAd;
        this.f14832g = map;
        this.f14826a = C5202p.m14642a(map, Constant.PROTOCOL_WEB_VIEW_ORIENTATION, 1);
        this.f14827b = C5202p.m14642a(map, "countdown", 5);
        this.f14828c = C5202p.m14642a(map, "allows_skip", 1);
        this.f14839n = C5202p.m14642a(map, C4813k.f14653aH, 1);
        this.f14829d = ((Integer) C5202p.m14643a(this.f14832g, C4813k.f14655aJ, 3)).intValue();
        int iM14642a = C5202p.m14642a(map, "s_c_t", 0);
        if (iM14642a >= 0) {
            this.f14830e = iM14642a;
        }
        this.f14836k = C5202p.m14642a(map, "c_b_i_r", 0);
        this.f14834i = 1;
        try {
            Object obj = map.get("render_type");
            if (obj != null) {
                this.f14834i = Integer.parseInt(obj.toString());
            }
            Object obj2 = map.get("template_type");
            if (obj != null) {
                this.f14835j = Integer.parseInt(obj2.toString());
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m11535a(Map<String, Object> map) {
        this.f14826a = C5202p.m14642a(map, Constant.PROTOCOL_WEB_VIEW_ORIENTATION, 1);
        this.f14827b = C5202p.m14642a(map, "countdown", 5);
        this.f14828c = C5202p.m14642a(map, "allows_skip", 1);
        this.f14839n = C5202p.m14642a(map, C4813k.f14653aH, 1);
        this.f14829d = ((Integer) C5202p.m14643a(this.f14832g, C4813k.f14655aJ, 3)).intValue();
        int iM14642a = C5202p.m14642a(map, "s_c_t", 0);
        if (iM14642a >= 0) {
            this.f14830e = iM14642a;
        }
        this.f14836k = C5202p.m14642a(map, "c_b_i_r", 0);
        this.f14834i = 1;
        try {
            Object obj = map.get("render_type");
            if (obj != null) {
                this.f14834i = Integer.parseInt(obj.toString());
            }
            Object obj2 = map.get("template_type");
            if (obj != null) {
                this.f14835j = Integer.parseInt(obj2.toString());
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.anythink.core.common.p145l.p156g.InterfaceC4845a
    /* JADX INFO: renamed from: a */
    public final int mo11514a() {
        return this.f14826a;
    }

    @Override // com.anythink.core.common.p145l.p156g.InterfaceC4845a
    /* JADX INFO: renamed from: b */
    public final long mo11515b() {
        return this.f14827b;
    }

    @Override // com.anythink.core.common.p145l.p156g.InterfaceC4845a
    /* JADX INFO: renamed from: c */
    public final int mo11516c() {
        int i = this.f14828c;
        return (i != 1 && i == 0) ? 1 : 0;
    }

    @Override // com.anythink.core.common.p145l.p156g.InterfaceC4845a
    /* JADX INFO: renamed from: d */
    public final int mo11517d() {
        int i = this.f14829d;
        if (i != 1) {
            return i != 2 ? 2 : 1;
        }
        return 0;
    }

    @Override // com.anythink.core.common.p145l.p156g.InterfaceC4845a
    /* JADX INFO: renamed from: e */
    public final int mo11518e() {
        return this.f14836k;
    }

    @Override // com.anythink.core.common.p145l.p156g.InterfaceC4845a
    /* JADX INFO: renamed from: f */
    public final int mo11519f() {
        return this.f14830e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    @Override // com.anythink.core.common.p145l.p156g.InterfaceC4845a
    /* JADX INFO: renamed from: g */
    public final int mo11520g() {
        Object obj;
        BaseAd baseAd = this.f14831f;
        ?? Equals = (baseAd == null || baseAd.getDetail() == null || this.f14831f.getDetail().m10173Y() != 8 || (obj = this.f14832g.get("video_muted")) == null) ? -1 : TextUtils.equals(obj.toString(), "0");
        return Equals == -1 ? C5202p.m14642a(this.f14832g, "video_muted", 0) : Equals;
    }

    @Override // com.anythink.core.api.BaseAd
    public final void setTrackingInfo(C4672n c4672n) {
        this.f14831f.setTrackingInfo(c4672n);
    }

    @Override // com.anythink.core.api.BaseAd
    public final C4672n getDetail() {
        return this.f14831f.getDetail();
    }

    @Override // com.anythink.core.api.BaseAd
    public final void setNetworkInfoMap(Map<String, Object> map) {
        this.f14831f.setNetworkInfoMap(map);
    }

    @Override // com.anythink.core.api.BaseAd, com.anythink.core.api.IATThirdPartyMaterial
    public final Map<String, Object> getNetworkInfoMap() {
        return this.f14831f.getNetworkInfoMap();
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final View getCallToActionButton() {
        return this.f14831f.getCallToActionButton();
    }

    @Override // com.anythink.core.api.BaseAd
    public final void destroy() {
        this.f14831f.destroy();
    }

    @Override // com.anythink.core.api.BaseAd
    public final void setNativeEventListener(InterfaceC4564n interfaceC4564n) {
        this.f14831f.setNativeEventListener(interfaceC4564n);
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final View getAdIconView() {
        BaseAd baseAd;
        if (this.f14833h == null && (baseAd = this.f14831f) != null) {
            this.f14833h = baseAd.getAdIconView();
        }
        return this.f14833h;
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final String getTitle() {
        return this.f14831f.getTitle();
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final String getDescriptionText() {
        return this.f14831f.getDescriptionText();
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final String getMainImageUrl() {
        return this.f14831f.getMainImageUrl();
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final String getIconImageUrl() {
        return this.f14831f.getIconImageUrl();
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final String getCallToActionText() {
        return this.f14831f.getCallToActionText();
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final Double getStarRating() {
        return this.f14831f.getStarRating();
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final String getVideoUrl() {
        return this.f14831f.getVideoUrl();
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final String getAdChoiceIconUrl() {
        return this.f14831f.getAdChoiceIconUrl();
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final String getAdFrom() {
        return this.f14831f.getAdFrom();
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final View getAdLogoView() {
        return this.f14831f.getAdLogoView();
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final List<String> getImageUrlList() {
        return this.f14831f.getImageUrlList();
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final ATAdAppInfo getAdAppInfo() {
        return this.f14831f.getAdAppInfo();
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final Bitmap getAdLogo() {
        return this.f14831f.getAdLogo();
    }

    @Override // com.anythink.core.api.BaseAd
    public final ViewGroup getCustomAdContainer() {
        return this.f14831f.getCustomAdContainer();
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final int getMainImageHeight() {
        return this.f14831f.getMainImageHeight();
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final int getMainImageWidth() {
        return this.f14831f.getMainImageWidth();
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final int getNativeExpressWidth() {
        return this.f14831f.getNativeExpressWidth();
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final int getNativeExpressHeight() {
        return this.f14831f.getNativeExpressHeight();
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final int getVideoWidth() {
        return this.f14831f.getVideoWidth();
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final int getVideoHeight() {
        return this.f14831f.getVideoHeight();
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final double getAppPrice() {
        return this.f14831f.getAppPrice();
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final int getAppCommentNum() {
        return this.f14831f.getAppCommentNum();
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final String getAdvertiserName() {
        return this.f14831f.getAdvertiserName();
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final int getNativeType() {
        return this.f14831f.getNativeType();
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final int getNativeAdInteractionType() {
        return this.f14831f.getNativeAdInteractionType();
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final double getVideoDuration() {
        return this.f14831f.getVideoDuration();
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final double getVideoProgress() {
        return this.f14831f.getVideoProgress();
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final String getAdType() {
        return this.f14831f.getAdType();
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final ATCustomVideo getNativeCustomVideo() {
        BaseAd baseAd = this.f14831f;
        if (baseAd != null) {
            return baseAd.getNativeCustomVideo();
        }
        return null;
    }

    @Override // com.anythink.core.api.BaseAd
    public final void registerListener(View view, List<View> list, FrameLayout.LayoutParams layoutParams) {
        BaseAd baseAd = this.f14831f;
        if (baseAd != null) {
            baseAd.registerListener(view, list, layoutParams);
        }
    }

    @Override // com.anythink.core.api.BaseAd
    public final void registerListener(View view, List<View> list, FrameLayout.LayoutParams layoutParams, C4471b c4471b) {
        BaseAd baseAd = this.f14831f;
        if (baseAd != null) {
            baseAd.registerListener(view, list, layoutParams, c4471b);
        }
    }

    @Override // com.anythink.core.api.BaseAd
    public final void registerListener(View view, ATNativeAdInfo.AdPrepareInfo adPrepareInfo) {
        BaseAd baseAd = this.f14831f;
        if (baseAd != null) {
            baseAd.registerListener(view, adPrepareInfo);
        }
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final String getDomain() {
        BaseAd baseAd = this.f14831f;
        return baseAd != null ? baseAd.getDomain() : "";
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final String getWarning() {
        BaseAd baseAd = this.f14831f;
        return baseAd != null ? baseAd.getWarning() : "";
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final View getShakeView(int i, int i2, ATShakeViewListener aTShakeViewListener) {
        BaseAd baseAd = this.f14831f;
        if (baseAd != null) {
            return baseAd.getShakeView(i, i2, aTShakeViewListener);
        }
        return null;
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final View getSlideView(int i, int i2, int i3, ATShakeViewListener aTShakeViewListener) {
        BaseAd baseAd = this.f14831f;
        if (baseAd != null) {
            return baseAd.getSlideView(i, i2, i3, aTShakeViewListener);
        }
        return null;
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final View getRoateView(Map<String, Object> map, ATCompViewListener aTCompViewListener) {
        BaseAd baseAd = this.f14831f;
        if (baseAd != null) {
            return baseAd.getRoateView(map, aTCompViewListener);
        }
        return null;
    }

    @Override // com.anythink.core.api.BaseAd
    public final void setVideoMute(boolean z) {
        BaseAd baseAd = this.f14831f;
        if (baseAd != null) {
            baseAd.setVideoMute(z);
        }
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final IATAdvertiserInfoOperate getAdvertiserInfoOperate() {
        BaseAd baseAd = this.f14831f;
        if (baseAd != null) {
            return baseAd.getAdvertiserInfoOperate();
        }
        return null;
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final boolean supportSetPermissionClickViewList() {
        BaseAd baseAd = this.f14831f;
        return baseAd != null && baseAd.supportSetPermissionClickViewList();
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final int getDownloadStatus() {
        return this.f14831f.getDownloadStatus();
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final int getDownloadProgress() {
        return this.f14831f.getDownloadProgress();
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final boolean supportSetPrivacyClickViewList() {
        BaseAd baseAd = this.f14831f;
        return baseAd != null && baseAd.supportSetPrivacyClickViewList();
    }

    @Override // com.anythink.core.common.p145l.p156g.InterfaceC4845a
    /* JADX INFO: renamed from: h */
    public final int mo11521h() {
        Map<String, Object> map = this.f14832g;
        if (map != null && map.containsKey(C5273l.a.f18701aq)) {
            Object obj = this.f14832g.get(C5273l.a.f18701aq);
            if (obj instanceof Integer) {
                return ((Integer) obj).intValue();
            }
        }
        return 1;
    }

    @Override // com.anythink.core.common.p145l.p156g.InterfaceC4845a
    /* JADX INFO: renamed from: i */
    public final int[] mo11522i() {
        int[] iArr = {1, 2, 3, 4, 5};
        Map<String, Object> map = this.f14832g;
        if (map == null || !map.containsKey(C5273l.a.f18702ar)) {
            return iArr;
        }
        Object obj = this.f14832g.get(C5273l.a.f18702ar);
        return obj instanceof int[] ? (int[]) obj : iArr;
    }

    @Override // com.anythink.core.common.p145l.p156g.InterfaceC4845a
    /* JADX INFO: renamed from: j */
    public final int mo11523j() {
        return ((Integer) C5202p.m14643a(this.f14832g, C4813k.f14658aM, 0)).intValue();
    }

    /* JADX INFO: renamed from: r */
    public final boolean m11539r() {
        return mo11523j() == 0;
    }

    @Override // com.anythink.core.api.BaseAd
    public final void clear(View view) {
        BaseAd baseAd = this.f14831f;
        if (baseAd != null) {
            baseAd.clear(view);
        }
    }

    @Override // com.anythink.core.api.BaseAd
    public final void resumeVideo() {
        BaseAd baseAd = this.f14831f;
        if (baseAd != null) {
            baseAd.resumeVideo();
        }
    }

    @Override // com.anythink.core.api.BaseAd
    public final void pauseVideo() {
        BaseAd baseAd = this.f14831f;
        if (baseAd != null) {
            baseAd.pauseVideo();
        }
    }

    @Override // com.anythink.core.api.BaseAd
    public final void setDevParams(Map<String, Object> map) {
        BaseAd baseAd = this.f14831f;
        if (baseAd != null) {
            baseAd.setDevParams(map);
        }
    }

    @Override // com.anythink.core.api.BaseAd
    public final boolean isNativeExpress() {
        BaseAd baseAd = this.f14831f;
        if (baseAd != null) {
            return baseAd.isNativeExpress();
        }
        return false;
    }

    @Override // com.anythink.core.common.p145l.p156g.InterfaceC4845a
    /* JADX INFO: renamed from: k */
    public final int mo11524k() {
        return ((Integer) C5202p.m14643a(this.f14832g, C4813k.f14656aK, 1)).intValue();
    }

    @Override // com.anythink.core.common.p145l.p156g.InterfaceC4845a
    /* JADX INFO: renamed from: l */
    public final int mo11525l() {
        return ((Integer) C5202p.m14643a(this.f14832g, C4813k.f14659aN, 1)).intValue();
    }

    @Override // com.anythink.core.common.p145l.p156g.InterfaceC4845a
    /* JADX INFO: renamed from: n */
    public final int mo11527n() {
        return ((Integer) C5202p.m14643a(this.f14832g, C4813k.f14655aJ, 3)).intValue();
    }

    @Override // com.anythink.core.common.p145l.p156g.InterfaceC4845a
    /* JADX INFO: renamed from: m */
    public final int mo11526m() {
        return ((Integer) C5202p.m14643a(this.f14832g, C4813k.f14651aF, 1)).intValue();
    }

    @Override // com.anythink.core.common.p145l.p156g.InterfaceC4845a
    /* JADX INFO: renamed from: o */
    public final int mo11528o() {
        return ((Integer) C5202p.m14643a(this.f14832g, C4813k.f14652aG, 2)).intValue();
    }

    @Override // com.anythink.core.common.p145l.p156g.InterfaceC4845a
    /* JADX INFO: renamed from: p */
    public final String mo11529p() {
        return (String) C5202p.m14643a(this.f14832g, "size", "");
    }

    /* JADX INFO: renamed from: a */
    private boolean m11536a(Object... objArr) {
        return getAdMediaView(objArr) == null && TextUtils.isEmpty(getMainImageUrl());
    }

    @Override // com.anythink.core.common.p145l.p156g.InterfaceC4845a
    /* JADX INFO: renamed from: q */
    public final int mo11530q() {
        if (this.f14834i == 1) {
            return 3;
        }
        return this.f14835j;
    }

    /* JADX INFO: renamed from: u */
    private boolean m11538u() {
        return (mo11517d() == 0 || isNativeExpress()) ? false : true;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m11540s() {
        return this.f14839n == 2;
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final View getAdMediaView(Object... objArr) {
        if (mo11517d() != 0 && !isNativeExpress()) {
            if (this.f14837l == null) {
                synchronized (this.f14838m) {
                    if (this.f14837l == null) {
                        try {
                            BaseAd baseAd = this.f14831f;
                            View adMediaView = baseAd != null ? baseAd.getAdMediaView(objArr) : null;
                            if (adMediaView != null) {
                                if (adMediaView.getParent() instanceof ViewGroup) {
                                    ((ViewGroup) adMediaView.getParent()).removeView(adMediaView);
                                }
                                this.f14837l = new ThirdPartyMediaView(adMediaView.getContext());
                                this.f14837l.setInterceptTouchEvent(true);
                                this.f14837l.addView(adMediaView);
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }
            }
            return this.f14837l;
        }
        BaseAd baseAd2 = this.f14831f;
        if (baseAd2 != null) {
            return baseAd2.getAdMediaView(objArr);
        }
        return null;
    }
}
