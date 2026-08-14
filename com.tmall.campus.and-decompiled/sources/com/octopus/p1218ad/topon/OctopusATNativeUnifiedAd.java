package com.octopus.p1218ad.topon;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.anythink.nativead.api.ATNativePrepareInfo;
import com.anythink.nativead.unitgroup.api.CustomNativeAd;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.octopus.p1218ad.NativeAd;
import com.octopus.p1218ad.NativeAdResponse;
import com.octopus.p1218ad.internal.nativead.NativeAdEventListener;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class OctopusATNativeUnifiedAd extends CustomNativeAd {
    private static final String TAG = "OctopusATNativeUnifiedAd";
    private NativeAdResponse mAdResponse;
    private Context mContext;
    private NativeAd mNativeAd;

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void clear(View view) {
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public boolean isNativeExpress() {
        return false;
    }

    public OctopusATNativeUnifiedAd(Context context, NativeAd nativeAd, NativeAdResponse nativeAdResponse) {
        this.mContext = context.getApplicationContext();
        this.mNativeAd = nativeAd;
        this.mAdResponse = nativeAdResponse;
        setAdData();
    }

    public void setAdData() {
        setTitle(this.mAdResponse.getTitle());
        setDescriptionText(this.mAdResponse.getDescription());
        setIconImageUrl(this.mAdResponse.getIconUrl());
        setMainImageUrl(this.mAdResponse.getImageUrl());
        setImageUrlList(this.mAdResponse.getImageUrls());
        setCallToActionText(this.mAdResponse.getButtonText());
    }

    private void getChildView(List<View> list, View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                getChildView(list, viewGroup.getChildAt(i));
            }
            return;
        }
        list.add(view);
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a
    public void prepare(View view, ATNativePrepareInfo aTNativePrepareInfo) {
        if (view == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        List<View> clickViewList = aTNativePrepareInfo.getClickViewList();
        if (clickViewList == null) {
            clickViewList = new ArrayList<>();
            getChildView(clickViewList, view);
        }
        this.mAdResponse.bindUnifiedView(viewGroup, clickViewList, new NativeAdEventListener() { // from class: com.octopus.ad.topon.OctopusATNativeUnifiedAd.1
            @Override // com.octopus.p1218ad.internal.nativead.NativeAdEventListener
            public void onAdClick() {
                Log.i(OctopusATNativeUnifiedAd.TAG, IAdInterListener.AdCommandType.AD_CLICK);
                OctopusATNativeUnifiedAd.this.notifyAdClicked();
            }

            @Override // com.octopus.p1218ad.internal.nativead.NativeAdEventListener
            public void onADExposed() {
                Log.i(OctopusATNativeUnifiedAd.TAG, "onADExposed");
                OctopusATNativeUnifiedAd.this.notifyAdImpression();
            }

            @Override // com.octopus.p1218ad.internal.nativead.NativeAdEventListener
            public void onAdRenderFailed(int i) {
                Log.i(OctopusATNativeUnifiedAd.TAG, "onADExposed");
            }

            @Override // com.octopus.p1218ad.internal.nativead.NativeAdEventListener
            public void onAdClose() {
                Log.i(OctopusATNativeUnifiedAd.TAG, "onAdClose");
                OctopusATNativeUnifiedAd.this.notifyAdDislikeClick();
            }
        });
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.IATThirdPartyMaterial
    public Bitmap getAdLogo() {
        NativeAdResponse nativeAdResponse = this.mAdResponse;
        if (nativeAdResponse != null) {
            return nativeAdResponse.getLogo(this.mContext);
        }
        return null;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a, com.anythink.core.api.IATThirdPartyMaterial
    public View getAdMediaView(Object... objArr) {
        try {
            NativeAdResponse nativeAdResponse = this.mAdResponse;
            if (nativeAdResponse != null) {
                return nativeAdResponse.getVideoView(this.mContext);
            }
            return null;
        } catch (Exception e) {
            Log.e("OctopusAd", e.getMessage());
            return null;
        }
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void destroy() {
        NativeAd nativeAd = this.mNativeAd;
        if (nativeAd != null) {
            nativeAd.destroy();
            this.mNativeAd = null;
        }
        this.mContext = null;
        this.mAdResponse = null;
    }
}
