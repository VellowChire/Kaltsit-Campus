package com.anythink.network.beizi;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.anythink.core.api.ATAdAppInfo;
import com.anythink.nativead.api.ATNativePrepareInfo;
import com.anythink.nativead.unitgroup.api.CustomNativeAd;
import com.beizi.fusion.NativeUnifiedAd;
import com.beizi.fusion.NativeUnifiedAdResponse;
import com.beizi.fusion.model.UnifiedAdDownloadAppInfo;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public class BzATFeedAd extends CustomNativeAd {

    /* JADX INFO: renamed from: a */
    private final String f19253a = BzATFeedAd.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    private NativeUnifiedAd f19254b;

    /* JADX INFO: renamed from: c */
    private final NativeUnifiedAdResponse f19255c;

    /* JADX INFO: renamed from: com.anythink.network.beizi.BzATFeedAd$a */
    public class C5363a extends ATAdAppInfo {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ UnifiedAdDownloadAppInfo f19256a;

        public C5363a(UnifiedAdDownloadAppInfo unifiedAdDownloadAppInfo) {
            this.f19256a = unifiedAdDownloadAppInfo;
        }

        @Override // com.anythink.core.api.ATAdAppInfo
        public String getAppName() {
            return this.f19256a.getAppName();
        }

        @Override // com.anythink.core.api.ATAdAppInfo
        public String getAppPackageName() {
            return null;
        }

        @Override // com.anythink.core.api.ATAdAppInfo
        public String getAppPermissonUrl() {
            return this.f19256a.getAppPermission();
        }

        @Override // com.anythink.core.api.ATAdAppInfo
        public String getAppPrivacyUrl() {
            return this.f19256a.getAppPrivacy();
        }

        @Override // com.anythink.core.api.ATAdAppInfo
        public long getAppSize() {
            return 0L;
        }

        @Override // com.anythink.core.api.ATAdAppInfo
        public String getAppVersion() {
            return this.f19256a.getAppVersion();
        }

        @Override // com.anythink.core.api.ATAdAppInfo
        public String getDownloadCount() {
            return null;
        }

        @Override // com.anythink.core.api.ATAdAppInfo
        public String getFunctionUrl() {
            return this.f19256a.getAppIntro();
        }

        @Override // com.anythink.core.api.ATAdAppInfo
        public String getPublisher() {
            return this.f19256a.getAppDeveloper();
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.beizi.BzATFeedAd$b */
    public class ViewOnClickListenerC5364b implements View.OnClickListener {
        public ViewOnClickListenerC5364b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Log.d(BzATFeedAd.this.f19253a, "notifyAdDislikeClick: " + view);
            BzATFeedAd.this.notifyAdDislikeClick();
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.beizi.BzATFeedAd$c */
    public class RunnableC5365c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ List f19259a;

        public RunnableC5365c(List list) {
            this.f19259a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BzATFeedAd.this.f19255c != null) {
                BzATFeedAd.this.f19255c.registerViewForInteraction(this.f19259a);
            }
        }
    }

    public BzATFeedAd(NativeUnifiedAd nativeUnifiedAd, NativeUnifiedAdResponse nativeUnifiedAdResponse) {
        this.f19254b = nativeUnifiedAd;
        this.f19255c = nativeUnifiedAdResponse;
        m16131a();
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void destroy() {
        NativeUnifiedAd nativeUnifiedAd = this.f19254b;
        if (nativeUnifiedAd != null) {
            nativeUnifiedAd.destroy();
            this.f19254b = null;
        }
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.IATThirdPartyMaterial
    public ATAdAppInfo getAdAppInfo() {
        UnifiedAdDownloadAppInfo downloadAppInfo;
        NativeUnifiedAdResponse nativeUnifiedAdResponse = this.f19255c;
        if (nativeUnifiedAdResponse == null || (downloadAppInfo = nativeUnifiedAdResponse.getDownloadAppInfo()) == null) {
            return null;
        }
        return new C5363a(downloadAppInfo);
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a, com.anythink.core.api.IATThirdPartyMaterial
    public View getAdMediaView(Object... objArr) {
        NativeUnifiedAdResponse nativeUnifiedAdResponse = this.f19255c;
        if (nativeUnifiedAdResponse == null || !nativeUnifiedAdResponse.isVideo()) {
            return null;
        }
        return this.f19255c.getVideoView();
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public ViewGroup getCustomAdContainer() {
        NativeUnifiedAdResponse nativeUnifiedAdResponse = this.f19255c;
        if (nativeUnifiedAdResponse != null) {
            return nativeUnifiedAdResponse.getViewContainer();
        }
        return null;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a
    public void onResume() {
        NativeUnifiedAd nativeUnifiedAd = this.f19254b;
        if (nativeUnifiedAd != null) {
            nativeUnifiedAd.resume();
        }
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a
    public void prepare(View view, ATNativePrepareInfo aTNativePrepareInfo) {
        if (aTNativePrepareInfo == null || view == null) {
            return;
        }
        try {
            bindDislikeListener(new ViewOnClickListenerC5364b());
            List<View> clickViewList = aTNativePrepareInfo.getClickViewList();
            if (clickViewList == null || clickViewList.isEmpty()) {
                return;
            }
            view.post(new RunnableC5365c(clickViewList));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m16131a() {
        try {
            setTitle(this.f19255c.getTitle());
            setIconImageUrl(this.f19255c.getIconUrl());
            setDescriptionText(this.f19255c.getDescription());
            int i = this.f19255c.getDownloadAppInfo() != null ? 1 : 2;
            setNativeInteractionType(i);
            Log.d(this.f19253a, "nativeAdInteractionType: " + i);
            int materialType = this.f19255c.getMaterialType();
            Log.d(this.f19253a, "adPatternType: " + materialType + SymbolExpUtil.SYMBOL_COLON + this.f19255c.isVideo());
            if (this.f19255c.isVideo()) {
                this.mAdSourceType = "1";
            } else {
                this.mAdSourceType = "2";
            }
            setMainImageUrl(this.f19255c.getImageUrl());
            setImageUrlList(this.f19255c.getImgList());
            if (this.f19254b != null) {
                setNetworkInfoMap(BzATInitManager.getInstance().m16138a(this.f19254b.getCustomExtraJsonData(), (Map<String, Object>) null));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
