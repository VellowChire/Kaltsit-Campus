package com.anythink.network.octopus;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.anythink.nativead.api.ATNativePrepareInfo;
import com.anythink.nativead.unitgroup.api.CustomNativeAd;
import com.octopus.p1218ad.NativeAd;
import com.octopus.p1218ad.NativeAdResponse;
import com.octopus.p1218ad.internal.nativead.NativeAdEventListener;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ZyATFeedAd extends CustomNativeAd {

    /* JADX INFO: renamed from: a */
    private final String f19872a = ZyATFeedAd.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    private NativeAd f19873b;

    /* JADX INFO: renamed from: c */
    private NativeAdResponse f19874c;

    /* JADX INFO: renamed from: d */
    private Context f19875d;

    /* JADX INFO: renamed from: com.anythink.network.octopus.ZyATFeedAd$a */
    public class C5487a implements NativeAdEventListener {
        public C5487a() {
        }

        @Override // com.octopus.p1218ad.internal.nativead.NativeAdEventListener
        public void onADExposed() {
            String unused = ZyATFeedAd.this.f19872a;
            ZyATFeedAd.this.notifyAdImpression();
        }

        @Override // com.octopus.p1218ad.internal.nativead.NativeAdEventListener
        public void onAdClick() {
            String unused = ZyATFeedAd.this.f19872a;
            ZyATFeedAd.this.notifyAdClicked();
        }

        @Override // com.octopus.p1218ad.internal.nativead.NativeAdEventListener
        public void onAdClose() {
            String unused = ZyATFeedAd.this.f19872a;
            ZyATFeedAd.this.notifyAdDislikeClick();
        }

        @Override // com.octopus.p1218ad.internal.nativead.NativeAdEventListener
        public void onAdRenderFailed(int i) {
            String unused = ZyATFeedAd.this.f19872a;
        }
    }

    public ZyATFeedAd(Context context, NativeAd nativeAd, NativeAdResponse nativeAdResponse) {
        this.f19875d = context.getApplicationContext();
        this.f19873b = nativeAd;
        this.f19874c = nativeAdResponse;
        m16699a();
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void clear(View view) {
        m16700a(view);
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void destroy() {
        NativeAd nativeAd = this.f19873b;
        if (nativeAd != null) {
            nativeAd.destroy();
            this.f19873b = null;
        }
        NativeAdResponse nativeAdResponse = this.f19874c;
        if (nativeAdResponse != null) {
            nativeAdResponse.destroy();
            this.f19874c = null;
        }
        this.f19875d = null;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.IATThirdPartyMaterial
    public Bitmap getAdLogo() {
        NativeAdResponse nativeAdResponse = this.f19874c;
        if (nativeAdResponse != null) {
            return nativeAdResponse.getLogo(this.f19875d);
        }
        return null;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a, com.anythink.core.api.IATThirdPartyMaterial
    public View getAdMediaView(Object... objArr) {
        try {
            NativeAdResponse nativeAdResponse = this.f19874c;
            if (nativeAdResponse != null) {
                return nativeAdResponse.getVideoView(this.f19875d);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public boolean isNativeExpress() {
        return false;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a
    public void prepare(View view, ATNativePrepareInfo aTNativePrepareInfo) {
        if (view == null) {
            return;
        }
        try {
            ViewGroup viewGroup = (ViewGroup) view;
            List<View> clickViewList = aTNativePrepareInfo.getClickViewList();
            if (clickViewList == null) {
                clickViewList = new ArrayList<>();
                m16701a(clickViewList, view);
            }
            this.f19874c.bindUnifiedView(viewGroup, clickViewList, new C5487a());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m16699a() {
        try {
            NativeAdResponse nativeAdResponse = this.f19874c;
            if (nativeAdResponse != null) {
                int materialType = nativeAdResponse.getMaterialType();
                int i = 1;
                if (materialType == 2) {
                    this.mAdSourceType = "1";
                } else if (materialType == 1) {
                    this.mAdSourceType = "2";
                }
                Log.d(this.f19872a, "materialType: " + materialType);
                if (this.f19874c.getInteractionType() != 2) {
                    i = 2;
                }
                setNativeInteractionType(i);
                Log.d(this.f19872a, "nativeAdInteractionType: " + i);
                setTitle(this.f19874c.getTitle());
                setDescriptionText(this.f19874c.getDescription());
                setIconImageUrl(this.f19874c.getIconUrl());
                setMainImageUrl(this.f19874c.getImageUrl());
                setImageUrlList(this.f19874c.getImageUrls());
                setCallToActionText(this.f19874c.getButtonText());
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m16701a(List<View> list, View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                m16701a(list, viewGroup.getChildAt(i));
            }
            return;
        }
        list.add(view);
    }

    /* JADX INFO: renamed from: a */
    private void m16700a(View view) {
        if (view == null) {
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                m16700a(viewGroup.getChildAt(i));
            }
            return;
        }
        view.setOnClickListener(null);
        view.setClickable(false);
    }
}
