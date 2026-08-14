package com.anythink.network.qumeng;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.anythink.china.api.CustomAdapterDownloadListener;
import com.anythink.core.api.ATAdAppInfo;
import com.anythink.core.api.ATSDKGlobalSetting;
import com.anythink.core.api.ATShakeViewListener;
import com.anythink.nativead.api.ATNativePrepareExInfo;
import com.anythink.nativead.api.ATNativePrepareInfo;
import com.anythink.nativead.unitgroup.AbstractC5318a;
import com.anythink.nativead.unitgroup.api.CustomNativeAd;
import com.qumeng.advlib.core.AppInformation;
import com.qumeng.advlib.core.IAppDownloadListener;
import com.qumeng.advlib.core.IMultiAdObject;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class QMATNativeAd extends CustomNativeAd {
    public static final String TAG = "QMATNativeAd";

    /* JADX INFO: renamed from: a */
    private IMultiAdObject f19953a;

    /* JADX INFO: renamed from: b */
    private Context f19954b;

    /* JADX INFO: renamed from: c */
    private boolean f19955c;

    /* JADX INFO: renamed from: d */
    private FrameLayout f19956d;

    /* JADX INFO: renamed from: com.anythink.network.qumeng.QMATNativeAd$a */
    public class C5504a implements IMultiAdObject.MediaStateListener {
        public C5504a() {
        }

        @Override // com.qumeng.advlib.core.IMultiAdObject.MediaStateListener
        public void onVideoCompleted() {
            QMATNativeAd.this.notifyAdVideoEnd();
        }

        @Override // com.qumeng.advlib.core.IMultiAdObject.MediaStateListener
        public void onVideoPause() {
        }

        @Override // com.qumeng.advlib.core.IMultiAdObject.MediaStateListener
        public void onVideoReady() {
        }

        @Override // com.qumeng.advlib.core.IMultiAdObject.MediaStateListener
        public void onVideoResume() {
        }

        @Override // com.qumeng.advlib.core.IMultiAdObject.MediaStateListener
        public void onVideoStart() {
            QMATNativeAd.this.notifyAdVideoStart();
        }

        @Override // com.qumeng.advlib.core.IMultiAdObject.MediaStateListener
        public void onVideoStop() {
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.qumeng.QMATNativeAd$b */
    public class C5505b implements IAppDownloadListener {

        /* JADX INFO: renamed from: a */
        boolean f19958a;

        /* JADX INFO: renamed from: b */
        String f19959b;

        /* JADX INFO: renamed from: c */
        long f19960c;

        /* JADX INFO: renamed from: d */
        long f19961d;

        public C5505b() {
        }

        @Override // com.qumeng.advlib.core.IAppDownloadListener
        public void onDownloadActive(long j, long j2, String str) {
            this.f19961d = j2;
            if (this.f19958a) {
                if (((AbstractC5318a) QMATNativeAd.this).mDownloadListener == null || !(((AbstractC5318a) QMATNativeAd.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                    return;
                }
                ((CustomAdapterDownloadListener) ((AbstractC5318a) QMATNativeAd.this).mDownloadListener).onDownloadUpdate(j, j2, "", str);
                return;
            }
            this.f19958a = true;
            this.f19960c = j;
            this.f19959b = str;
            if (((AbstractC5318a) QMATNativeAd.this).mDownloadListener == null || !(((AbstractC5318a) QMATNativeAd.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                return;
            }
            ((CustomAdapterDownloadListener) ((AbstractC5318a) QMATNativeAd.this).mDownloadListener).onDownloadStart(j, j2, "", str);
        }

        @Override // com.qumeng.advlib.core.IAppDownloadListener
        public void onDownloadCompleted(String str) {
            String str2 = QMATNativeAd.TAG;
            if (((AbstractC5318a) QMATNativeAd.this).mDownloadListener == null || !(((AbstractC5318a) QMATNativeAd.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                return;
            }
            ((CustomAdapterDownloadListener) ((AbstractC5318a) QMATNativeAd.this).mDownloadListener).onDownloadFinish(this.f19960c, "", str);
        }

        @Override // com.qumeng.advlib.core.IAppDownloadListener
        public void onDownloadFailed() {
            this.f19958a = false;
            String str = QMATNativeAd.TAG;
            if (((AbstractC5318a) QMATNativeAd.this).mDownloadListener == null || !(((AbstractC5318a) QMATNativeAd.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                return;
            }
            ((CustomAdapterDownloadListener) ((AbstractC5318a) QMATNativeAd.this).mDownloadListener).onDownloadFail(this.f19960c, this.f19961d, "", this.f19959b);
        }

        @Override // com.qumeng.advlib.core.IAppDownloadListener
        public void onDownloadPaused(long j, long j2, String str) {
            String str2 = QMATNativeAd.TAG;
            if (this.f19958a) {
                this.f19958a = false;
                if (((AbstractC5318a) QMATNativeAd.this).mDownloadListener == null || !(((AbstractC5318a) QMATNativeAd.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                    return;
                }
                ((CustomAdapterDownloadListener) ((AbstractC5318a) QMATNativeAd.this).mDownloadListener).onDownloadPause(j, j2, "", str);
            }
        }

        @Override // com.qumeng.advlib.core.IAppDownloadListener
        public void onIdle() {
            String str = QMATNativeAd.TAG;
        }

        @Override // com.qumeng.advlib.core.IAppDownloadListener
        public void onInstalled(String str) {
            String str2 = QMATNativeAd.TAG;
            if (((AbstractC5318a) QMATNativeAd.this).mDownloadListener == null || !(((AbstractC5318a) QMATNativeAd.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                return;
            }
            ((CustomAdapterDownloadListener) ((AbstractC5318a) QMATNativeAd.this).mDownloadListener).onInstalled("", str);
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.qumeng.QMATNativeAd$c */
    public class C5506c implements IMultiAdObject.ADStateListener {
        public C5506c() {
        }

        @Override // com.qumeng.advlib.core.IMultiAdObject.ADStateListener
        public void onAdEvent(int i, @NonNull Bundle bundle) {
            if (i == 2) {
                QMATNativeAd.this.notifyAdDislikeClick();
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.qumeng.QMATNativeAd$d */
    public class C5507d implements IMultiAdObject.ADEventListener {
        public C5507d() {
        }

        @Override // com.qumeng.advlib.core.IMultiAdObject.ADEventListener
        public void onADExposed() {
            QMATNativeAd.this.notifyAdImpression();
        }

        @Override // com.qumeng.advlib.core.IMultiAdObject.ADEventListener
        public void onAdClick() {
            QMATNativeAd.this.notifyAdClicked();
        }

        @Override // com.qumeng.advlib.core.IMultiAdObject.ADEventListener
        public void onAdFailed(String str) {
            Log.e(QMATNativeAd.TAG, "onAdFailed: " + str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public QMATNativeAd(Context context, IMultiAdObject iMultiAdObject, boolean z) {
        Integer num;
        Integer num2;
        this.f19954b = context.getApplicationContext();
        this.f19953a = iMultiAdObject;
        this.f19955c = z;
        this.f19956d = new FrameLayout(context.getApplicationContext());
        Pair<Integer, Integer> mediaSize = this.f19953a.getMediaSize();
        if (mediaSize != null) {
            num = (Integer) mediaSize.first;
            num2 = (Integer) mediaSize.second;
        } else {
            num = null;
            num2 = null;
        }
        int materialType = this.f19953a.getMaterialType();
        if (materialType == 9) {
            this.mAdSourceType = "1";
            if (num != null) {
                setVideoWidth(num.intValue());
            }
            if (num2 != null) {
                setVideoHeight(num2.intValue());
            }
        } else if (materialType == 1 || materialType == 2 || materialType == 3) {
            this.mAdSourceType = "2";
            if (num != null) {
                setMainImageWidth(num.intValue());
            }
            if (num2 != null) {
                setMainImageHeight(num2.intValue());
            }
        } else if (materialType == 4) {
        }
        setAdChoiceIconUrl(this.f19953a.getQMLogo());
        setVideoDuration(this.f19953a.getVideoDuration());
        setImageUrlList(this.f19953a.getImageUrls());
        setNetworkInfoMap(this.f19953a.getExtraInfo());
    }

    public void cancelDownload() {
        try {
            IMultiAdObject iMultiAdObject = this.f19953a;
            if (iMultiAdObject != null) {
                iMultiAdObject.getDownloadAdController().cancelDownload();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void changeDownloadStatus() {
        try {
            IMultiAdObject iMultiAdObject = this.f19953a;
            if (iMultiAdObject != null) {
                iMultiAdObject.getDownloadAdController().changeDownloadStatus();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void destroy() {
        IMultiAdObject iMultiAdObject = this.f19953a;
        if (iMultiAdObject != null) {
            iMultiAdObject.destroy();
        }
        this.f19953a = null;
        this.f19956d = null;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.IATThirdPartyMaterial
    public ATAdAppInfo getAdAppInfo() {
        AppInformation appInformation;
        IMultiAdObject iMultiAdObject = this.f19953a;
        if (iMultiAdObject == null || (appInformation = iMultiAdObject.getAppInformation()) == null) {
            return null;
        }
        return new QMATAppInfo(this.f19953a, appInformation);
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.IATThirdPartyMaterial
    public String getAdFrom() {
        return "趣盟";
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a, com.anythink.core.api.IATThirdPartyMaterial
    public View getAdMediaView(Object... objArr) {
        try {
            IMultiAdObject iMultiAdObject = this.f19953a;
            if (iMultiAdObject == null) {
                return null;
            }
            if (this.f19955c) {
                return this.f19956d;
            }
            if (iMultiAdObject.getMaterialType() == 4 || this.f19953a.getMaterialType() == 9) {
                return this.f19953a.getVideoView(this.f19954b);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.IATThirdPartyMaterial
    public String getCallToActionText() {
        IMultiAdObject iMultiAdObject = this.f19953a;
        return (iMultiAdObject == null || iMultiAdObject.getInteractionType() != 2) ? super.getCallToActionText() : "立即下载";
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.IATThirdPartyMaterial
    public String getDescriptionText() {
        IMultiAdObject iMultiAdObject = this.f19953a;
        return iMultiAdObject != null ? iMultiAdObject.getDesc() : "";
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.IATThirdPartyMaterial
    public String getIconImageUrl() {
        IMultiAdObject iMultiAdObject = this.f19953a;
        return iMultiAdObject != null ? iMultiAdObject.getAppLogoUrl() : "";
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.IATThirdPartyMaterial
    public String getMainImageUrl() {
        IMultiAdObject iMultiAdObject = this.f19953a;
        return (iMultiAdObject == null || iMultiAdObject.getImageUrls() == null || this.f19953a.getImageUrls().size() <= 0) ? "" : this.f19953a.getImageUrls().get(0);
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.IATThirdPartyMaterial
    public int getNativeAdInteractionType() {
        IMultiAdObject iMultiAdObject = this.f19953a;
        if (iMultiAdObject == null) {
            return 0;
        }
        int interactionType = iMultiAdObject.getInteractionType();
        if (interactionType != 1) {
            return interactionType != 2 ? 0 : 1;
        }
        return 2;
    }

    @Override // com.anythink.nativead.unitgroup.AbstractC5318a, com.anythink.core.api.IATThirdPartyMaterial
    public View getShakeView(int i, int i2, ATShakeViewListener aTShakeViewListener) {
        Boolean boolIsShakeEnabled = ATSDKGlobalSetting.isShakeEnabled(74);
        if (boolIsShakeEnabled == null || boolIsShakeEnabled.booleanValue()) {
            return super.getShakeView(i, i2, aTShakeViewListener);
        }
        return null;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.IATThirdPartyMaterial
    public String getTitle() {
        IMultiAdObject iMultiAdObject = this.f19953a;
        return iMultiAdObject != null ? iMultiAdObject.getTitle() : "";
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public boolean isNativeExpress() {
        return this.f19955c;
    }

    @Override // com.anythink.core.api.BaseAd
    public boolean isValid() {
        IMultiAdObject iMultiAdObject = this.f19953a;
        return iMultiAdObject != null && iMultiAdObject.isValid();
    }

    public void prepare(View view, List<View> list, ATNativePrepareInfo aTNativePrepareInfo) {
        IMultiAdObject iMultiAdObject = this.f19953a;
        if (iMultiAdObject == null) {
            Log.e(TAG, "prepare: adModel is null");
            return;
        }
        try {
            iMultiAdObject.setADStateListener(new C5506c());
            C5507d c5507d = new C5507d();
            if (this.f19955c) {
                this.f19953a.bindView(this.f19956d, c5507d);
            } else if (view instanceof ViewGroup) {
                List<View> creativeClickViewList = aTNativePrepareInfo instanceof ATNativePrepareExInfo ? ((ATNativePrepareExInfo) aTNativePrepareInfo).getCreativeClickViewList() : null;
                if (creativeClickViewList != null) {
                    this.f19953a.bindEvent((ViewGroup) view, list, creativeClickViewList, c5507d);
                } else {
                    this.f19953a.bindEvent((ViewGroup) view, list, c5507d);
                }
            }
            m16764a();
        } catch (Throwable th) {
            Log.e(TAG, "prepare: error", th);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m16764a() {
        this.f19953a.setOnMediaStateListener(new C5504a());
        this.f19953a.setDownloadListener(new C5505b());
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a
    public void prepare(View view, ATNativePrepareInfo aTNativePrepareInfo) {
        prepare(view, aTNativePrepareInfo.getClickViewList(), aTNativePrepareInfo);
    }
}
