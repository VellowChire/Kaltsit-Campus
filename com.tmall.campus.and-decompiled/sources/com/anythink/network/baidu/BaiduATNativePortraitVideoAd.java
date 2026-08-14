package com.anythink.network.baidu;

import android.content.Context;
import android.view.View;
import com.anythink.core.api.ATSDKGlobalSetting;
import com.anythink.nativead.api.ATNativePrepareInfo;
import com.anythink.nativead.unitgroup.api.CustomNativeAd;
import com.baidu.mobads.sdk.api.BaiduNativeManager;
import com.baidu.mobads.sdk.api.FeedPortraitVideoView;
import com.baidu.mobads.sdk.api.IFeedPortraitListener;
import com.baidu.mobads.sdk.api.NativeResponse;
import com.baidu.mobads.sdk.api.RequestParameters;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class BaiduATNativePortraitVideoAd extends BaiduATNativeAd {

    /* JADX INFO: renamed from: j */
    private FeedPortraitVideoView f19158j;

    /* JADX INFO: renamed from: k */
    private Context f19159k;

    /* JADX INFO: renamed from: l */
    BaiduNativeManager f19160l;

    /* JADX INFO: renamed from: m */
    RequestParameters f19161m;

    /* JADX INFO: renamed from: n */
    boolean f19162n;

    public interface LoadCallbackListener {
        void onFail(String str, String str2);

        void onSuccess(NativeResponse nativeResponse, CustomNativeAd customNativeAd);
    }

    /* JADX INFO: renamed from: com.anythink.network.baidu.BaiduATNativePortraitVideoAd$a */
    public class C5350a implements BaiduNativeManager.FeedAdListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ LoadCallbackListener f19163a;

        public C5350a(LoadCallbackListener loadCallbackListener) {
            this.f19163a = loadCallbackListener;
        }

        @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.FeedAdListener
        public void onLpClosed() {
        }

        @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.FeedAdListener
        public void onNativeFail(int i, String str, NativeResponse nativeResponse) {
            this.f19163a.onFail(i + "", str);
        }

        @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.FeedAdListener
        public void onNativeLoad(List<NativeResponse> list) {
            if (list == null || list.size() <= 0) {
                this.f19163a.onFail("", "callback onNativeLoad but no ad");
                return;
            }
            NativeResponse nativeResponse = list.get(0);
            BaiduATNativePortraitVideoAd baiduATNativePortraitVideoAd = BaiduATNativePortraitVideoAd.this;
            baiduATNativePortraitVideoAd.m16042a(baiduATNativePortraitVideoAd.f19159k, nativeResponse);
            this.f19163a.onSuccess(nativeResponse, BaiduATNativePortraitVideoAd.this);
        }

        @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.FeedAdListener
        public void onNoAd(int i, String str, NativeResponse nativeResponse) {
            this.f19163a.onFail(i + "", str);
        }

        @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.FeedAdListener
        public void onVideoDownloadFailed() {
        }

        @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.FeedAdListener
        public void onVideoDownloadSuccess() {
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.baidu.BaiduATNativePortraitVideoAd$b */
    public class C5351b implements IFeedPortraitListener {
        public C5351b() {
        }

        @Override // com.baidu.mobads.sdk.api.IFeedPortraitListener
        public void pauseBtnClick() {
        }

        @Override // com.baidu.mobads.sdk.api.IFeedPortraitListener
        public void playCompletion() {
            BaiduATNativePortraitVideoAd.this.notifyAdVideoEnd();
        }

        @Override // com.baidu.mobads.sdk.api.IFeedPortraitListener
        public void playError() {
            BaiduATNativePortraitVideoAd.this.notifyAdVideoVideoPlayFail("", "BaiduATNativePortraitVideoAd video play error");
        }

        @Override // com.baidu.mobads.sdk.api.IFeedPortraitListener
        public void playPause() {
        }

        @Override // com.baidu.mobads.sdk.api.IFeedPortraitListener
        public void playRenderingStart() {
            BaiduATNativePortraitVideoAd.this.notifyAdVideoStart();
        }

        @Override // com.baidu.mobads.sdk.api.IFeedPortraitListener
        public void playResume() {
        }
    }

    public BaiduATNativePortraitVideoAd(Context context, BaiduNativeManager baiduNativeManager, RequestParameters requestParameters, boolean z) {
        this.f19159k = context;
        this.f19160l = baiduNativeManager;
        this.f19161m = requestParameters;
        this.f19162n = z;
    }

    @Override // com.anythink.network.baidu.BaiduATNativeAd, com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void destroy() {
        super.destroy();
        FeedPortraitVideoView feedPortraitVideoView = this.f19158j;
        if (feedPortraitVideoView != null) {
            feedPortraitVideoView.stop();
            this.f19158j = null;
        }
    }

    @Override // com.anythink.network.baidu.BaiduATNativeAd, com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a, com.anythink.core.api.IATThirdPartyMaterial
    public View getAdMediaView(Object... objArr) {
        if (this.f19134a == null) {
            return null;
        }
        if (this.f19158j == null) {
            FeedPortraitVideoView feedPortraitVideoView = new FeedPortraitVideoView(this.f19135b);
            this.f19158j = feedPortraitVideoView;
            feedPortraitVideoView.setAdData(this.f19134a);
            Boolean bool = this.f19141h;
            if (bool != null) {
                this.f19158j.setVideoMute(bool.booleanValue());
            } else {
                Boolean bool2 = ATSDKGlobalSetting.isGlobalMute;
                if (bool2 != null) {
                    this.f19158j.setVideoMute(bool2.booleanValue());
                }
            }
            this.f19158j.setFeedPortraitListener(new C5351b());
        }
        return this.f19158j;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.IATThirdPartyMaterial
    public double getVideoProgress() {
        if (this.f19158j != null) {
            return r0.getCurrentPosition() / 1000.0d;
        }
        return 0.0d;
    }

    public void load(LoadCallbackListener loadCallbackListener) {
        this.f19160l.loadPortraitVideoAd(this.f19161m, new C5350a(loadCallbackListener));
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void pauseVideo() {
        super.pauseVideo();
        FeedPortraitVideoView feedPortraitVideoView = this.f19158j;
        if (feedPortraitVideoView != null) {
            feedPortraitVideoView.pause();
        }
    }

    @Override // com.anythink.network.baidu.BaiduATNativeAd, com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a
    public void prepare(View view, ATNativePrepareInfo aTNativePrepareInfo) {
        FeedPortraitVideoView feedPortraitVideoView;
        if (this.f19158j != null) {
            List<View> clickViewList = aTNativePrepareInfo.getClickViewList();
            if (clickViewList == null) {
                clickViewList = new ArrayList<>();
            }
            if (!clickViewList.contains(this.f19158j)) {
                clickViewList.add(this.f19158j);
            }
            aTNativePrepareInfo.setClickViewList(clickViewList);
            super.prepare(this.f19158j, aTNativePrepareInfo);
        } else {
            super.prepare(view, aTNativePrepareInfo);
        }
        if (!this.f19162n || (feedPortraitVideoView = this.f19158j) == null) {
            return;
        }
        feedPortraitVideoView.play();
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void resumeVideo() {
        super.resumeVideo();
        FeedPortraitVideoView feedPortraitVideoView = this.f19158j;
        if (feedPortraitVideoView != null) {
            feedPortraitVideoView.resume();
        }
    }

    @Override // com.anythink.network.baidu.BaiduATNativeAd, com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void setVideoMute(boolean z) {
        super.setVideoMute(z);
        FeedPortraitVideoView feedPortraitVideoView = this.f19158j;
        if (feedPortraitVideoView != null) {
            feedPortraitVideoView.setVideoMute(z);
        }
    }
}
