package com.anythink.network.baidu;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.anythink.china.api.CustomAdapterDownloadListener;
import com.anythink.core.api.ATSDKGlobalSetting;
import com.anythink.core.api.ATShakeViewListener;
import com.anythink.nativead.api.ATNativePrepareExInfo;
import com.anythink.nativead.api.ATNativePrepareInfo;
import com.anythink.nativead.unitgroup.AbstractC5318a;
import com.anythink.nativead.unitgroup.api.CustomNativeAd;
import com.anythink.network.baidu.impression.BDImpressionController;
import com.anythink.network.baidu.impression.BDImpressionTracker;
import com.baidu.mobads.sdk.api.NativeResponse;
import com.baidu.mobads.sdk.api.XNativeView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class BaiduATNativeAd extends CustomNativeAd {

    /* JADX INFO: renamed from: i */
    private static final String f19133i = "BaiduATNativeAd";

    /* JADX INFO: renamed from: a */
    protected NativeResponse f19134a;

    /* JADX INFO: renamed from: b */
    protected Context f19135b;

    /* JADX INFO: renamed from: c */
    BDImpressionTracker f19136c;

    /* JADX INFO: renamed from: d */
    boolean f19137d;

    /* JADX INFO: renamed from: e */
    private boolean f19138e = false;

    /* JADX INFO: renamed from: f */
    private Map<String, Object> f19139f;

    /* JADX INFO: renamed from: g */
    private XNativeView f19140g;

    /* JADX INFO: renamed from: h */
    Boolean f19141h;

    /* JADX INFO: renamed from: com.anythink.network.baidu.BaiduATNativeAd$a */
    public class C5341a implements NativeResponse.AdInteractionListener {
        public C5341a() {
        }

        @Override // com.baidu.mobads.sdk.api.NativeResponse.AdInteractionListener
        public void adActReward(int i) {
            Log.e(BaiduATNativeAd.f19133i, "Baidu Native adActReward:" + i);
            try {
                BaiduATNativeAd.this.notifyAdActReward(i);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // com.baidu.mobads.sdk.api.NativeResponse.AdInteractionListener
        public void adActRewardSuccess() {
            Log.e(BaiduATNativeAd.f19133i, "Baidu Native adActRewardSuccess:");
            try {
                BaiduATNativeAd.this.notifyAdActRewardSuccess();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // com.baidu.mobads.sdk.api.NativeResponse.AdInteractionListener
        public void onADExposed() {
            BDImpressionTracker bDImpressionTracker = BaiduATNativeAd.this.f19136c;
            if (bDImpressionTracker != null) {
                bDImpressionTracker.clear();
                BaiduATNativeAd.this.f19136c = null;
            }
            BaiduATNativeAd.this.notifyAdImpression();
        }

        @Override // com.baidu.mobads.sdk.api.NativeResponse.AdInteractionListener
        public void onADExposureFailed(int i) {
            Log.e(BaiduATNativeAd.f19133i, "Baidu Native onADExposureFailed:" + i);
        }

        @Override // com.baidu.mobads.sdk.api.NativeResponse.AdInteractionListener
        public void onADStatusChanged() {
            NativeResponse nativeResponse;
            if (((AbstractC5318a) BaiduATNativeAd.this).mDownloadListener == null || (nativeResponse = BaiduATNativeAd.this.f19134a) == null) {
                return;
            }
            long appSize = nativeResponse.getAppSize();
            String title = BaiduATNativeAd.this.f19134a.getTitle();
            String appPackage = BaiduATNativeAd.this.f19134a.getAppPackage();
            long downloadProgress = (((long) BaiduATNativeAd.this.getDownloadProgress()) * appSize) / 100;
            int downloadStatus = BaiduATNativeAd.this.getDownloadStatus();
            if (downloadStatus != 1) {
                if (downloadStatus == 2) {
                    ((CustomAdapterDownloadListener) ((AbstractC5318a) BaiduATNativeAd.this).mDownloadListener).onInstalled(appPackage, title);
                    return;
                }
                if (downloadStatus == 4) {
                    if (BaiduATNativeAd.this.f19138e) {
                        ((CustomAdapterDownloadListener) ((AbstractC5318a) BaiduATNativeAd.this).mDownloadListener).onDownloadUpdate(appSize, downloadProgress, appPackage, title);
                        return;
                    } else {
                        ((CustomAdapterDownloadListener) ((AbstractC5318a) BaiduATNativeAd.this).mDownloadListener).onDownloadStart(appSize, downloadProgress, appPackage, title);
                        BaiduATNativeAd.this.f19138e = true;
                        return;
                    }
                }
                if (downloadStatus == 5) {
                    ((CustomAdapterDownloadListener) ((AbstractC5318a) BaiduATNativeAd.this).mDownloadListener).onDownloadFinish(appSize, appPackage, title);
                    BaiduATNativeAd.this.f19138e = false;
                    return;
                } else if (downloadStatus == 6) {
                    ((CustomAdapterDownloadListener) ((AbstractC5318a) BaiduATNativeAd.this).mDownloadListener).onDownloadFail(appSize, downloadProgress, appPackage, title);
                    BaiduATNativeAd.this.f19138e = false;
                    return;
                } else if (downloadStatus != 7) {
                    return;
                }
            }
            if (BaiduATNativeAd.this.f19138e) {
                ((CustomAdapterDownloadListener) ((AbstractC5318a) BaiduATNativeAd.this).mDownloadListener).onDownloadPause(appSize, downloadProgress, appPackage, title);
                BaiduATNativeAd.this.f19138e = false;
            }
        }

        @Override // com.baidu.mobads.sdk.api.NativeResponse.AdInteractionListener
        public void onAdClick() {
            BaiduATNativeAd.this.notifyAdClicked();
        }

        @Override // com.baidu.mobads.sdk.api.NativeResponse.AdInteractionListener
        public void onAdUnionClick() {
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.baidu.BaiduATNativeAd$b */
    public class C5342b extends BDImpressionController {
        public C5342b() {
        }

        @Override // com.anythink.network.baidu.impression.BDImpressionController, com.anythink.network.baidu.impression.BDImpressionInterface
        public void recordImpression(View view) {
            try {
                NativeResponse nativeResponse = BaiduATNativeAd.this.f19134a;
                if (nativeResponse == null || view == null) {
                    return;
                }
                nativeResponse.recordImpression(view);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.baidu.BaiduATNativeAd$c */
    public class C5343c implements XNativeView.INativeViewClickListener {
        public C5343c() {
        }

        @Override // com.baidu.mobads.sdk.api.XNativeView.INativeViewClickListener
        public void onNativeViewClick(XNativeView xNativeView) {
            BaiduATNativeAd.this.notifyAdClicked();
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.baidu.BaiduATNativeAd$d */
    public class C5344d implements NativeResponse.AdShakeViewListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ATShakeViewListener f19145a;

        public C5344d(ATShakeViewListener aTShakeViewListener) {
            this.f19145a = aTShakeViewListener;
        }

        @Override // com.baidu.mobads.sdk.api.NativeResponse.AdShakeViewListener
        public void onDismiss() {
            ATShakeViewListener aTShakeViewListener = this.f19145a;
            if (aTShakeViewListener != null) {
                aTShakeViewListener.onDismiss();
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.baidu.BaiduATNativeAd$e */
    public class C5345e implements NativeResponse.AdShakeViewListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ATShakeViewListener f19147a;

        public C5345e(ATShakeViewListener aTShakeViewListener) {
            this.f19147a = aTShakeViewListener;
        }

        @Override // com.baidu.mobads.sdk.api.NativeResponse.AdShakeViewListener
        public void onDismiss() {
            ATShakeViewListener aTShakeViewListener = this.f19147a;
            if (aTShakeViewListener != null) {
                aTShakeViewListener.onDismiss();
            }
        }
    }

    public BaiduATNativeAd() {
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void clear(View view) {
        m16034b(view);
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void destroy() {
        this.f19134a = null;
        XNativeView xNativeView = this.f19140g;
        if (xNativeView != null) {
            xNativeView.setNativeItem(null);
            this.f19140g.setNativeViewClickListener(null);
            this.f19140g = null;
        }
        this.f19135b = null;
        BDImpressionTracker bDImpressionTracker = this.f19136c;
        if (bDImpressionTracker != null) {
            bDImpressionTracker.clear();
            this.f19136c = null;
        }
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a, com.anythink.core.api.IATThirdPartyMaterial
    public View getAdMediaView(Object... objArr) {
        NativeResponse nativeResponse = this.f19134a;
        if (nativeResponse == null || nativeResponse.getMaterialType() != NativeResponse.MaterialType.VIDEO) {
            return null;
        }
        if (this.f19140g == null) {
            XNativeView xNativeView = new XNativeView(this.f19135b);
            this.f19140g = xNativeView;
            xNativeView.setNativeItem(this.f19134a);
            Boolean bool = this.f19141h;
            if (bool != null) {
                this.f19140g.setVideoMute(bool.booleanValue());
            } else {
                Boolean bool2 = ATSDKGlobalSetting.isGlobalMute;
                if (bool2 != null) {
                    this.f19140g.setVideoMute(bool2.booleanValue());
                }
            }
            if (!this.f19137d) {
                this.f19140g.setNativeViewClickListener(new C5343c());
            }
        }
        return this.f19140g;
    }

    @Override // com.anythink.nativead.unitgroup.AbstractC5318a, com.anythink.core.api.IATThirdPartyMaterial
    public int getDownloadProgress() {
        int downloadStatus;
        NativeResponse nativeResponse = this.f19134a;
        if (nativeResponse == null || (downloadStatus = nativeResponse.getDownloadStatus()) < 0 || downloadStatus > 100) {
            return 0;
        }
        return downloadStatus;
    }

    @Override // com.anythink.nativead.unitgroup.AbstractC5318a, com.anythink.core.api.IATThirdPartyMaterial
    public int getDownloadStatus() {
        NativeResponse nativeResponse = this.f19134a;
        if (nativeResponse == null) {
            return 0;
        }
        int downloadStatus = nativeResponse.getDownloadStatus();
        if (downloadStatus == -1) {
            return 1;
        }
        if (downloadStatus >= 0 && downloadStatus <= 100) {
            return 4;
        }
        switch (downloadStatus) {
            case 101:
                return 5;
            case 102:
                return 7;
            case 103:
                return 2;
            case 104:
                return 6;
            default:
                return 0;
        }
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.IATThirdPartyMaterial
    public int getMainImageHeight() {
        NativeResponse nativeResponse = this.f19134a;
        if (nativeResponse != null) {
            return nativeResponse.getMainPicHeight();
        }
        return 0;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.IATThirdPartyMaterial
    public int getMainImageWidth() {
        NativeResponse nativeResponse = this.f19134a;
        if (nativeResponse != null) {
            return nativeResponse.getMainPicWidth();
        }
        return 0;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.IATThirdPartyMaterial
    public int getNativeAdInteractionType() {
        NativeResponse nativeResponse = this.f19134a;
        if (nativeResponse == null) {
            return 0;
        }
        int adActionType = nativeResponse.getAdActionType();
        if (adActionType == 1) {
            return 2;
        }
        if (adActionType != 2) {
            return adActionType != 3 ? 0 : 3;
        }
        return 1;
    }

    @Override // com.anythink.nativead.unitgroup.AbstractC5318a
    public Object getObject() {
        return this.f19134a;
    }

    @Override // com.anythink.nativead.unitgroup.AbstractC5318a, com.anythink.core.api.IATThirdPartyMaterial
    public View getShakeView(int i, int i2, ATShakeViewListener aTShakeViewListener) {
        NativeResponse nativeResponse = this.f19134a;
        if (nativeResponse != null) {
            return nativeResponse.renderShakeView(i, i2, new C5344d(aTShakeViewListener));
        }
        return null;
    }

    @Override // com.anythink.nativead.unitgroup.AbstractC5318a, com.anythink.core.api.IATThirdPartyMaterial
    public View getSlideView(int i, int i2, int i3, ATShakeViewListener aTShakeViewListener) {
        NativeResponse nativeResponse = this.f19134a;
        if (nativeResponse != null) {
            return nativeResponse.renderSlideView(i, i2, i3, new C5345e(aTShakeViewListener));
        }
        return null;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd
    public void impressionTrack(View view) {
        NativeResponse nativeResponse = this.f19134a;
        if (nativeResponse == null || view == null) {
            return;
        }
        nativeResponse.recordImpression(view);
        notifyAdImpression();
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a
    public void prepare(View view, ATNativePrepareInfo aTNativePrepareInfo) {
        List<View> creativeClickViewList;
        if (this.f19134a != null) {
            List<View> arrayList = new ArrayList<>();
            if ((aTNativePrepareInfo instanceof ATNativePrepareExInfo) && (creativeClickViewList = ((ATNativePrepareExInfo) aTNativePrepareInfo).getCreativeClickViewList()) != null) {
                arrayList = creativeClickViewList;
            }
            List<View> clickViewList = aTNativePrepareInfo.getClickViewList();
            if (clickViewList == null || clickViewList.size() == 0) {
                clickViewList = m16031a(view);
            }
            this.f19134a.registerViewForInteraction(view, clickViewList, arrayList, new C5341a());
        }
        XNativeView xNativeView = this.f19140g;
        if (xNativeView != null) {
            xNativeView.render();
        }
        try {
            BDImpressionTracker bDImpressionTracker = this.f19136c;
            if (bDImpressionTracker != null) {
                bDImpressionTracker.addView(view, new C5342b());
            }
        } catch (Throwable unused) {
        }
    }

    public void setData(NativeResponse nativeResponse) {
        setIconImageUrl(nativeResponse.getIconUrl());
        if (TextUtils.isEmpty(nativeResponse.getImageUrl())) {
            List<String> multiPicUrls = nativeResponse.getMultiPicUrls();
            if (multiPicUrls != null && multiPicUrls.size() > 0) {
                setMainImageUrl(multiPicUrls.get(0));
                setMainImageWidth(nativeResponse.getMainPicWidth());
                setMainImageHeight(nativeResponse.getMainPicHeight());
            }
        } else {
            setMainImageUrl(nativeResponse.getImageUrl());
            setMainImageWidth(nativeResponse.getMainPicWidth());
            setMainImageHeight(nativeResponse.getMainPicHeight());
        }
        setMainImageWidth(nativeResponse.getMainPicWidth());
        setMainImageHeight(nativeResponse.getMainPicHeight());
        setImageUrlList(nativeResponse.getMultiPicUrls());
        setVideoUrl(nativeResponse.getVideoUrl());
        setVideoDuration(nativeResponse.getDuration());
        setAdChoiceIconUrl(nativeResponse.getBaiduLogoUrl());
        setTitle(nativeResponse.getTitle());
        setDescriptionText(nativeResponse.getDesc());
        setCallToActionText(nativeResponse.getActButtonString());
        setAdvertiserName(nativeResponse.getBrandName());
        int i = nativeResponse.getAdActionType() == 1 ? 2 : 0;
        if (nativeResponse.getAdActionType() == 2) {
            i = 1;
        }
        if (nativeResponse.getAdActionType() == 3) {
            i = 3;
        }
        setNativeInteractionType(i);
        if (nativeResponse.getAdActionType() == 2) {
            setAdAppInfo(new BaiduATDownloadAppInfo(nativeResponse));
        }
        if (TextUtils.equals(nativeResponse.getAdMaterialType(), NativeResponse.MaterialType.VIDEO.getValue())) {
            this.mAdSourceType = "1";
        } else {
            this.mAdSourceType = "2";
        }
        int adActionType = this.f19134a.getAdActionType();
        if (adActionType == 1) {
            setNativeInteractionType(2);
        } else if (adActionType == 2) {
            setNativeInteractionType(1);
        } else {
            if (adActionType != 3) {
                return;
            }
            setNativeInteractionType(3);
        }
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void setVideoMute(boolean z) {
        this.f19141h = Boolean.valueOf(z);
        XNativeView xNativeView = this.f19140g;
        if (xNativeView != null) {
            xNativeView.setVideoMute(z);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m16034b(View view) {
        if (view == null) {
            return;
        }
        if (!(view instanceof ViewGroup) || view == this.f19140g) {
            view.setOnClickListener(null);
            view.setClickable(false);
        } else {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                m16034b(viewGroup.getChildAt(i));
            }
        }
    }

    public BaiduATNativeAd(Context context, NativeResponse nativeResponse, boolean z, boolean z2) {
        m16042a(context, nativeResponse);
        this.f19137d = z;
        if (z2) {
            if (this.f19139f == null) {
                this.f19139f = new HashMap();
            }
            this.f19139f.put(BaiduATConst.EN_P_KEY, nativeResponse.getPECPM());
        }
        setNetworkInfoMap(this.f19139f);
    }

    /* JADX INFO: renamed from: a */
    public void m16042a(Context context, NativeResponse nativeResponse) {
        Context applicationContext = context.getApplicationContext();
        this.f19135b = applicationContext;
        this.f19136c = new BDImpressionTracker(applicationContext, 50);
        this.f19134a = nativeResponse;
        this.f19139f = BaiduATInitManager.getInstance().m15989a(nativeResponse.getAdDataForKey("request_id"), (Map<String, Object>) null);
        setData(this.f19134a);
    }

    /* JADX INFO: renamed from: a */
    private void m16032a(View view, View.OnClickListener onClickListener) {
        if ((view instanceof ViewGroup) && view != this.f19140g) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                m16032a(viewGroup.getChildAt(i), onClickListener);
            }
            return;
        }
        view.setOnClickListener(onClickListener);
    }

    /* JADX INFO: renamed from: a */
    private List<View> m16031a(View view) {
        ArrayList arrayList = new ArrayList();
        if ((view instanceof ViewGroup) && view != this.f19140g) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                arrayList.addAll(m16031a(viewGroup.getChildAt(i)));
            }
        } else {
            arrayList.add(view);
        }
        return arrayList;
    }
}
