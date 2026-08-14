package com.ubixnow.ooooo;

import android.text.TextUtils;
import com.ubixnow.adtype.nativead.api.UMNNativeAd;
import com.ubixnow.adtype.nativead.api.UMNNativeAdBean;
import com.ubixnow.adtype.nativead.api.UMNNativeListener;
import com.ubixnow.adtype.nativead.api.UMNNativeMaterial;
import com.ubixnow.core.api.UMNError;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o0OO000;
import com.ubixnow.utils.BaseUtils;
import org.json.JSONObject;

/* JADX INFO: compiled from: NativeExportCallBack.java */
/* JADX INFO: loaded from: classes8.dex */
public class oo000o extends o000OO0O {
    public UMNNativeListener OooOOOO;

    /* JADX INFO: compiled from: NativeExportCallBack.java */
    public class OooO00o implements Runnable {
        public final /* synthetic */ o000O0 OooO00o;
        public final /* synthetic */ o000O00O OooO0O0;

        public OooO00o(o000O0 o000o0, o000O00O o000o00o) {
            this.OooO00o = o000o0;
            this.OooO0O0 = o000o00o;
        }

        @Override // java.lang.Runnable
        public void run() {
            oo000o.this.OooOOO0.add(1);
            oo000o.this.OooO0O0(this.OooO00o, this.OooO0O0);
            o0OoOo0 o0oooo0 = (o0OoOo0) this.OooO0O0;
            UMNNativeAdBean uMNNativeAdBean = new UMNNativeAdBean(this.OooO00o, o0oooo0);
            uMNNativeAdBean.extraMap.put("platform_name", o0OO000.o0OO00O.OooO00o(o0oooo0.getBaseAdConfig().OooO00o.OooO0OO));
            uMNNativeAdBean.extraMap.put("platform_slot_id", o0oooo0.getBaseAdConfig().OooO00o.OooO0o0);
            JSONObject jSONObject = this.OooO0O0.devMaterialInfo;
            if (jSONObject != null) {
                uMNNativeAdBean.extraMap.put("material_info", jSONObject.toString());
            }
            if (oo000o.this.OooO00o(this.OooO00o)) {
                oo000o.this.OooO00o(this.OooO00o, new ErrorInfo(o0O0o.o0000O, o0O0o.o0000OO0));
            } else if (o0OO000.o000oOoO.OooO00o != 0) {
                oo000o.this.OooO00o(this.OooO00o, new ErrorInfo(o0O0o.o0000OO, o0O0o.o0000OOO));
            } else {
                if (oO00o00O.OooO00o) {
                    oO00o00O.OooO0O0(UMNNativeAd.TAG, "回调开发者：onAdLoadSuccess： " + this.OooO0O0.getBaseAdConfig().OooO00o.OooO + " SlotId:" + this.OooO0O0.getBaseAdConfig().OooO00o.OooO0o0 + " PlatformId:" + this.OooO0O0.getBaseAdConfig().OooO00o.OooO0OO);
                }
                oo000o.this.OooO0O0(this.OooO00o.OooOOo, this.OooO0O0);
                oo000o.this.OooOOOO.onLoaded(uMNNativeAdBean);
            }
            if (oO00o00O.OooO00o) {
                oO00o00O.OooO0Oo("------NativeExportCallBack_返回的内容:\ngetNativeAdInteractionType:" + uMNNativeAdBean.getMaterial().getNativeAdInteractionType() + "\n getAdType:" + uMNNativeAdBean.getMaterial().getAdType() + "\n getMainImageUrl:" + uMNNativeAdBean.getMaterial().getMainImageUrl() + "\n getAdFrom:" + uMNNativeAdBean.getMaterial().getAdFrom() + "\n getTitle:" + uMNNativeAdBean.getMaterial().getTitle() + "\n getAdSource:" + uMNNativeAdBean.getMaterial().getAdSource() + "\n getDescriptionText:" + uMNNativeAdBean.getMaterial().getDescriptionText() + "\n getIconImageUrl:" + uMNNativeAdBean.getMaterial().getIconImageUrl() + "\n getVideoUrl:" + uMNNativeAdBean.getMaterial().getVideoUrl() + "\nMainImageUrl:" + uMNNativeAdBean.getMaterial().getMainImageUrl() + "\nMainImageWidth:" + uMNNativeAdBean.getMaterial().getMainImageWidth() + "\nMainImageHeight:" + uMNNativeAdBean.getMaterial().getMainImageHeight() + "\nvideoWidth:" + uMNNativeAdBean.getMaterial().getVideoWidth() + "\nvideoHeight:" + uMNNativeAdBean.getMaterial().getVideoHeight() + "\ncta text:" + uMNNativeAdBean.getMaterial().getActionDescription() + "\n getImageUrlList:" + uMNNativeAdBean.getMaterial().getImageUrlList().toString() + "\n getVideoDuration:" + uMNNativeAdBean.getMaterial().getVideoDuration());
                UMNNativeMaterial.DownloadAppinfo downloadAppinfo = uMNNativeAdBean.getMaterial().getDownloadAppinfo();
                if (downloadAppinfo != null) {
                    oO00o00O.OooO0Oo("------NativeExportCallBack_六要素:\n APP开发者_getAppPublisher:" + downloadAppinfo.getAppPublisher() + "\n APP名称_getAppName:" + downloadAppinfo.getAppName() + "\n APP版本号_getAppVersionName:" + downloadAppinfo.getAppVersionName() + "\n APP权限协议_getPermissionUrl:" + downloadAppinfo.getPermissionUrl() + "\n APP隐私协议_getPrivacyAgreementUrl:" + downloadAppinfo.getPrivacyAgreementUrl() + "\n APP功能介绍_getFunctionUrl:" + downloadAppinfo.getFunctionUrl() + "\nAPP大小_getAppSize:" + downloadAppinfo.getAppSize());
                }
            }
        }
    }

    /* JADX INFO: compiled from: NativeExportCallBack.java */
    public class OooO0O0 implements Runnable {
        public final /* synthetic */ o000O0 OooO00o;
        public final /* synthetic */ ErrorInfo OooO0O0;

        public OooO0O0(o000O0 o000o0, ErrorInfo errorInfo) {
            this.OooO00o = o000o0;
            this.OooO0O0 = errorInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            oo000o.this.OooOOO0.add(5);
            oo000o.this.OooO00o(this.OooO00o.OooOOo, this.OooO0O0);
            ErrorInfo errorInfo = this.OooO0O0;
            UMNError uMNError = new UMNError(errorInfo.code, errorInfo.msg);
            if (!TextUtils.isEmpty(this.OooO0O0.platFormCode)) {
                uMNError.platFormCode = this.OooO0O0.platFormCode;
            }
            if (!TextUtils.isEmpty(this.OooO0O0.platFormMsg)) {
                uMNError.platFormMsg = this.OooO0O0.platFormMsg;
            }
            oo000o.this.OooOOOO.onError(uMNError);
        }
    }

    @Override // com.ubixnow.ooooo.o000OO0O
    public void OooO00o(o000O0 o000o0, o000O00O o000o00o) {
        try {
            if (OooO00o(1) || this.OooOOOO == null) {
                return;
            }
            BaseUtils.runInMainThread(new OooO00o(o000o0, o000o00o));
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    @Override // com.ubixnow.ooooo.o000OO0O
    public void OooO00o(o000O0 o000o0, ErrorInfo errorInfo) {
        if (OooO00o(5) || this.OooOOOO == null) {
            return;
        }
        oO00o00O.OooO0O0(UMNNativeAd.TAG, "回调开发者：onError：" + errorInfo.toString());
        BaseUtils.runInMainThread(new OooO0O0(o000o0, errorInfo));
    }
}
