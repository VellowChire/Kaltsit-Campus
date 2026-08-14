package com.p1274qq.p1275e.ads.nativ;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.p1274qq.p1275e.ads.cfg.VideoOption;
import com.p1274qq.p1275e.ads.nativ.widget.NativeAdContainer;
import com.p1274qq.p1275e.ads.rewardvideo.ServerSideVerificationOptions;
import com.p1274qq.p1275e.comm.adevent.ADEvent;
import com.p1274qq.p1275e.comm.adevent.ADEventListener;
import com.p1274qq.p1275e.comm.adevent.ADListener;
import com.p1274qq.p1275e.comm.compliance.DownloadConfirmCallBack;
import com.p1274qq.p1275e.comm.compliance.DownloadConfirmListener;
import com.p1274qq.p1275e.comm.listeners.ADRewardListener;
import com.p1274qq.p1275e.comm.listeners.NegativeFeedbackListener;
import com.p1274qq.p1275e.comm.p1276pi.IReward;
import com.p1274qq.p1275e.comm.util.AdErrorConvertor;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class NativeUnifiedADDataAdapter implements NativeUnifiedADData, DownloadConfirmListener, IReward {

    /* JADX INFO: renamed from: a */
    private NativeUnifiedADData f64729a;

    /* JADX INFO: renamed from: b */
    private NativeADEventListener f64730b;

    /* JADX INFO: renamed from: c */
    private NativeADMediaListener f64731c;

    /* JADX INFO: renamed from: d */
    private DownloadConfirmListener f64732d;

    /* JADX INFO: renamed from: e */
    private NegativeFeedbackListener f64733e;

    /* JADX INFO: renamed from: f */
    private ADRewardListener f64734f;

    public class UnifiedAdListener implements ADListener {
        private UnifiedAdListener() {
        }

        @Override // com.p1274qq.p1275e.comm.adevent.ADListener
        public void onADEvent(ADEvent aDEvent) {
            if (NativeUnifiedADDataAdapter.this.m76168a(aDEvent) || NativeUnifiedADDataAdapter.this.m76170b(aDEvent) || NativeUnifiedADDataAdapter.this.m76172c(aDEvent)) {
                return;
            }
            NativeUnifiedADDataAdapter.this.m76174d(aDEvent);
        }
    }

    public NativeUnifiedADDataAdapter(NativeUnifiedADData nativeUnifiedADData) {
        this.f64729a = nativeUnifiedADData;
        if (nativeUnifiedADData instanceof ADEventListener) {
            ((ADEventListener) nativeUnifiedADData).setAdListener(new UnifiedAdListener());
        }
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData
    public void bindAdToCustomVideo(ViewGroup viewGroup, Context context, List<View> list, List<View> list2) {
        this.f64729a.bindAdToCustomVideo(viewGroup, context, list, list2);
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData
    public void bindAdToView(Context context, NativeAdContainer nativeAdContainer, FrameLayout.LayoutParams layoutParams, List<View> list) {
        this.f64729a.bindAdToView(context, nativeAdContainer, layoutParams, list);
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData
    public void bindCTAViews(List<View> list) {
        this.f64729a.bindCTAViews(list);
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData
    public void bindImageViews(List<ImageView> list, int i) {
        this.f64729a.bindImageViews(list, i);
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData
    public void bindMediaView(MediaView mediaView, VideoOption videoOption, NativeADMediaListener nativeADMediaListener) {
        this.f64731c = nativeADMediaListener;
        this.f64729a.bindMediaView(mediaView, videoOption, nativeADMediaListener);
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData
    public void destroy() {
        this.f64729a.destroy();
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData
    public boolean equalsAdData(NativeUnifiedADData nativeUnifiedADData) {
        return this.f64729a.equalsAdData(nativeUnifiedADData);
    }

    public NativeUnifiedADData getAdData() {
        return this.f64729a;
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData
    public int getAdPatternType() {
        return this.f64729a.getAdPatternType();
    }

    @Override // com.p1274qq.p1275e.comm.compliance.ApkDownloadComplianceInterface
    public String getApkInfoUrl() {
        return this.f64729a.getApkInfoUrl();
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData
    public NativeUnifiedADAppMiitInfo getAppMiitInfo() {
        return this.f64729a.getAppMiitInfo();
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData
    public double getAppPrice() {
        return this.f64729a.getAppPrice();
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData
    public int getAppScore() {
        return this.f64729a.getAppScore();
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData
    public int getAppStatus() {
        return this.f64729a.getAppStatus();
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData
    public String getButtonText() {
        return this.f64729a.getButtonText();
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData
    public String getCTAText() {
        return this.f64729a.getCTAText();
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData
    public CustomizeVideo getCustomizeVideo() {
        return this.f64729a.getCustomizeVideo();
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData
    public String getDesc() {
        return this.f64729a.getDesc();
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData
    public long getDownloadCount() {
        return this.f64729a.getDownloadCount();
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.LADI
    public int getECPM() {
        return this.f64729a.getECPM();
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.LADI
    public String getECPMLevel() {
        return this.f64729a.getECPMLevel();
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.LADI
    public Map<String, Object> getExtraInfo() {
        return this.f64729a.getExtraInfo();
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData
    public String getIconUrl() {
        return this.f64729a.getIconUrl();
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData
    public List<String> getImgList() {
        return this.f64729a.getImgList();
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData
    public String getImgUrl() {
        return this.f64729a.getImgUrl();
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData
    public int getPictureHeight() {
        return this.f64729a.getPictureHeight();
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData
    public int getPictureWidth() {
        return this.f64729a.getPictureWidth();
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData
    public int getProgress() {
        return this.f64729a.getProgress();
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData
    public String getTitle() {
        return this.f64729a.getTitle();
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData
    public int getVideoCurrentPosition() {
        return this.f64729a.getVideoCurrentPosition();
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData
    public int getVideoDuration() {
        return this.f64729a.getVideoDuration();
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData
    public boolean isAppAd() {
        return this.f64729a.isAppAd();
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.LADI
    public boolean isValid() {
        return this.f64729a.isValid();
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData
    public boolean isWeChatCanvasAd() {
        return this.f64729a.isWeChatCanvasAd();
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData
    public void negativeFeedback() {
        this.f64729a.negativeFeedback();
    }

    @Override // com.p1274qq.p1275e.comm.compliance.DownloadConfirmListener
    public void onDownloadConfirm(Activity activity, int i, String str, DownloadConfirmCallBack downloadConfirmCallBack) {
        DownloadConfirmListener downloadConfirmListener = this.f64732d;
        if (downloadConfirmListener != null) {
            downloadConfirmListener.onDownloadConfirm(activity, i, str, downloadConfirmCallBack);
        }
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData
    public void pauseAppDownload() {
        this.f64729a.pauseAppDownload();
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData
    public void pauseVideo() {
        this.f64729a.pauseVideo();
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData
    public void resume() {
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData
    public void resumeAppDownload() {
        this.f64729a.resumeAppDownload();
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData
    public void resumeVideo() {
        this.f64729a.resumeVideo();
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.IBidding
    public void sendLossNotification(int i, int i2, String str) {
        this.f64729a.sendLossNotification(i, i2, str);
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.IBidding
    public void sendWinNotification(int i) {
        this.f64729a.sendWinNotification(i);
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.IBidding
    public void setBidECPM(int i) {
        this.f64729a.setBidECPM(i);
    }

    @Override // com.p1274qq.p1275e.comm.compliance.ApkDownloadComplianceInterface
    public void setDownloadConfirmListener(DownloadConfirmListener downloadConfirmListener) {
        this.f64732d = downloadConfirmListener;
        NativeUnifiedADData nativeUnifiedADData = this.f64729a;
        if (nativeUnifiedADData != null) {
            nativeUnifiedADData.setDownloadConfirmListener(this);
        }
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData
    public void setNativeAdEventListener(NativeADEventListener nativeADEventListener) {
        this.f64730b = nativeADEventListener;
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.NFBI
    public void setNegativeFeedbackListener(NegativeFeedbackListener negativeFeedbackListener) {
        this.f64733e = negativeFeedbackListener;
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.IReward
    public void setRewardListener(ADRewardListener aDRewardListener) {
        this.f64734f = aDRewardListener;
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.IReward
    public void setServerSideVerificationOptions(ServerSideVerificationOptions serverSideVerificationOptions) {
        this.f64729a.setServerSideVerificationOptions(serverSideVerificationOptions);
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData
    public void setVideoMute(boolean z) {
        this.f64729a.setVideoMute(z);
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData
    public void startVideo() {
        this.f64729a.startVideo();
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData
    public void stopVideo() {
        this.f64729a.stopVideo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m76168a(ADEvent aDEvent) {
        if (this.f64730b == null) {
            return false;
        }
        int type = aDEvent.getType();
        if (type == 103) {
            this.f64730b.onADExposed();
            return true;
        }
        if (type != 105) {
            if (type == 107) {
                this.f64730b.onADError(AdErrorConvertor.getAdError(aDEvent));
                return true;
            }
            if (type != 111) {
                return false;
            }
            this.f64730b.onADStatusChanged();
            return true;
        }
        NativeADEventListener nativeADEventListener = this.f64730b;
        if (!(nativeADEventListener instanceof NativeADEventListenerWithClickInfo)) {
            nativeADEventListener.onADClicked();
            return true;
        }
        ((NativeADEventListenerWithClickInfo) this.f64730b).onADClicked((View) aDEvent.getParam(View.class));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public boolean m76170b(ADEvent aDEvent) {
        if (this.f64731c == null) {
            return false;
        }
        switch (aDEvent.getType()) {
            case 201:
                Integer num = (Integer) aDEvent.getParam(Integer.class);
                if (num != null) {
                    this.f64731c.onVideoLoaded(num.intValue());
                }
                break;
            case 202:
                this.f64731c.onVideoStart();
                break;
            case 203:
                this.f64731c.onVideoResume();
                break;
            case 204:
                this.f64731c.onVideoPause();
                break;
            case 205:
                this.f64731c.onVideoStop();
                break;
            case 206:
                this.f64731c.onVideoCompleted();
                break;
            case 207:
                Integer num2 = (Integer) aDEvent.getParam(Integer.class);
                if (num2 != null) {
                    this.f64731c.onVideoError(AdErrorConvertor.formatErrorCode(num2.intValue()));
                }
                break;
            case 208:
                this.f64731c.onVideoClicked();
                break;
            case 209:
                this.f64731c.onVideoInit();
                break;
            case 210:
                this.f64731c.onVideoReady();
                break;
            case 211:
                this.f64731c.onVideoLoading();
                break;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public boolean m76172c(ADEvent aDEvent) {
        if (this.f64733e == null || aDEvent.getType() != 304) {
            return false;
        }
        this.f64733e.onComplainSuccess();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public boolean m76174d(ADEvent aDEvent) {
        if (this.f64734f == null || aDEvent.getType() != 104) {
            return false;
        }
        HashMap map = new HashMap();
        String str = (String) aDEvent.getParam(String.class);
        if (str != null) {
            map.put("transId", str);
        }
        String str2 = (String) aDEvent.getParam(1, String.class);
        if (!TextUtils.isEmpty(str2)) {
            map.put(IReward.DEV_EXT, str2);
        }
        this.f64734f.onReward(map);
        return true;
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData
    public void bindAdToView(Context context, NativeAdContainer nativeAdContainer, FrameLayout.LayoutParams layoutParams, List<View> list, List<View> list2) {
        this.f64729a.bindAdToView(context, nativeAdContainer, layoutParams, list, list2);
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData
    public void bindImageViews(List<ImageView> list, byte[] bArr) {
        this.f64729a.bindImageViews(list, bArr);
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.IBiddingLoss
    public void sendLossNotification(Map<String, Object> map) {
        this.f64729a.sendLossNotification(map);
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.IBidding
    public void sendWinNotification(Map<String, Object> map) {
        this.f64729a.sendWinNotification(map);
    }
}
