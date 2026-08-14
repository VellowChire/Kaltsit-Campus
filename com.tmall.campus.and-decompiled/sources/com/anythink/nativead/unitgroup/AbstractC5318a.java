package com.anythink.nativead.unitgroup;

import android.content.Context;
import android.view.View;
import com.anythink.core.api.ATCompViewListener;
import com.anythink.core.api.ATEventInterface;
import com.anythink.core.api.ATNetworkConfirmInfo;
import com.anythink.core.api.ATShakeViewListener;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.IATAdvertiserInfoOperate;
import com.anythink.core.common.p117d.InterfaceC4564n;
import com.anythink.core.common.p117d.InterfaceC4565o;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.nativead.api.ATNativePrepareInfo;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.nativead.unitgroup.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5318a extends BaseAd {
    private static final String TAG = "a";
    protected C4672n mAdTrackingInfo;
    protected ATEventInterface mDownloadListener;
    private InterfaceC4564n mNativeEventListener;
    private ATNativePrepareInfo nativePrepareInfo;
    public final int NETWORK_UNKNOW = -1;
    protected String mAdSourceType = "0";
    protected int mNetworkType = -1;

    public abstract void bindDislikeListener(View.OnClickListener onClickListener);

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public abstract View getAdIconView();

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public abstract View getAdMediaView(Object... objArr);

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public IATAdvertiserInfoOperate getAdvertiserInfoOperate() {
        return null;
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public int getDownloadProgress() {
        return 0;
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public int getDownloadStatus() {
        return 0;
    }

    public Object getObject() {
        return null;
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public View getRoateView(Map<String, Object> map, ATCompViewListener aTCompViewListener) {
        return null;
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public View getShakeView(int i, int i2, ATShakeViewListener aTShakeViewListener) {
        return null;
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public View getSlideView(int i, int i2, int i3, ATShakeViewListener aTShakeViewListener) {
        return null;
    }

    public final void notifyCountDown(int i) {
    }

    public abstract void onPause();

    public abstract void onResume();

    public abstract void prepare(View view, ATNativePrepareInfo aTNativePrepareInfo);

    @Override // com.anythink.core.api.BaseAd
    public void setDevParams(Map<String, Object> map) {
    }

    @Override // com.anythink.core.api.BaseAd
    public final void setTrackingInfo(C4672n c4672n) {
        this.mAdTrackingInfo = c4672n;
    }

    @Override // com.anythink.core.api.BaseAd
    public final C4672n getDetail() {
        return this.mAdTrackingInfo;
    }

    @Override // com.anythink.core.api.BaseAd
    public void setNativeEventListener(InterfaceC4564n interfaceC4564n) {
        this.mNativeEventListener = interfaceC4564n;
    }

    public final void notifyAdClicked() {
        InterfaceC4564n interfaceC4564n = this.mNativeEventListener;
        if (interfaceC4564n != null) {
            interfaceC4564n.onAdClicked(null);
        }
    }

    public final void notifyAdImpression() {
        InterfaceC4564n interfaceC4564n = this.mNativeEventListener;
        if (interfaceC4564n != null) {
            interfaceC4564n.onAdImpressed();
        }
    }

    public final void notifyAdVideoStart() {
        InterfaceC4564n interfaceC4564n = this.mNativeEventListener;
        if (interfaceC4564n != null) {
            interfaceC4564n.onAdVideoStart();
        }
    }

    public final void notifyAdVideoEnd() {
        InterfaceC4564n interfaceC4564n = this.mNativeEventListener;
        if (interfaceC4564n != null) {
            interfaceC4564n.onAdVideoEnd();
        }
    }

    public final void notifyAdVideoVideoPlayFail(String str, String str2) {
        InterfaceC4564n interfaceC4564n = this.mNativeEventListener;
        if (interfaceC4564n == null || !(interfaceC4564n instanceof InterfaceC4565o)) {
            return;
        }
        ((InterfaceC4565o) interfaceC4564n).mo8145a(str, str2);
    }

    public final void notifyDeeplinkCallback(boolean z) {
        InterfaceC4564n interfaceC4564n = this.mNativeEventListener;
        if (interfaceC4564n != null) {
            interfaceC4564n.onDeeplinkCallback(z);
        }
    }

    public final void notifyAdVideoPlayProgress(int i) {
        InterfaceC4564n interfaceC4564n = this.mNativeEventListener;
        if (interfaceC4564n != null) {
            interfaceC4564n.onAdVideoProgress(i);
        }
    }

    public final void notifyAdDislikeClick() {
        InterfaceC4564n interfaceC4564n = this.mNativeEventListener;
        if (interfaceC4564n != null) {
            interfaceC4564n.onAdDislikeButtonClick();
        }
    }

    public final void notifyDownloadConfirm(Context context, View view, ATNetworkConfirmInfo aTNetworkConfirmInfo) {
        InterfaceC4564n interfaceC4564n = this.mNativeEventListener;
        if (interfaceC4564n != null) {
            interfaceC4564n.onDownloadConfirmCallback(context, view, aTNetworkConfirmInfo);
        }
    }

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public final String getAdType() {
        return this.mAdSourceType;
    }

    public final void setDownloadListener(ATEventInterface aTEventInterface) {
        this.mDownloadListener = aTEventInterface;
    }

    public final void setNativePrepareInfo(ATNativePrepareInfo aTNativePrepareInfo) {
        this.nativePrepareInfo = aTNativePrepareInfo;
    }

    public final ATNativePrepareInfo getNativePrepareInfo() {
        return this.nativePrepareInfo;
    }
}
