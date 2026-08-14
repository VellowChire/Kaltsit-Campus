package com.ubixnow.network.jingmei2;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.jd.ad.sdk.dl.addata.JADMaterialData;
import com.jd.ad.sdk.dl.model.JADSlot;
import com.jd.ad.sdk.nativead.JADNative;
import com.jd.ad.sdk.nativead.JADNativeInteractionListener;
import com.jd.ad.sdk.nativead.JADNativeLoadListener;
import com.jd.ad.sdk.nativead.JADNativeSplashInteractionListener;
import com.jd.ad.sdk.nativead.JADNativeWidget;
import com.ubixnow.adtype.nativead.api.UMNNativeParams;
import com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd;
import com.ubixnow.core.bean.UMNNativeExtraInfo;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o000O00;
import com.ubixnow.ooooo.o00O00o0;
import com.ubixnow.ooooo.o0OoOo0;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o00O;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public class Jd2NativeAd extends UMNCustomNativeAd {
    public Activity OooO;
    private final String OooO00o;
    private int OooO0O0;
    private int OooO0OO;
    public JADSlot OooO0Oo;
    public JADNative OooO0o;
    private WeakReference<Context> OooO0o0;
    public JADNative OooO0oO;
    public View OooO0oo;

    public Jd2NativeAd(Context context, UMNNativeParams uMNNativeParams, String str, o0OoOo0 o0oooo0) {
        String str2 = "-----" + Jd2NativeAd.class.getSimpleName();
        this.OooO00o = str2;
        this.configInfo = o0oooo0;
        int i = uMNNativeParams.width;
        this.OooO0O0 = i;
        this.OooO0OO = uMNNativeParams.height;
        if (i <= 0) {
            this.OooO0O0 = 640;
            this.OooO0OO = 360;
        }
        if (o0oooo0 != null) {
            try {
                if (o0oooo0.getBaseAdConfig() != null && o0oooo0.getBaseAdConfig().OooOOOO != null) {
                    String str3 = o0oooo0.getBaseAdConfig().OooOOOO.Oooo0o0;
                    if (!TextUtils.isEmpty(str3) && str3.split("_").length > 1) {
                        int i2 = Integer.parseInt(str3.split("_")[0]);
                        int i3 = Integer.parseInt(str3.split("_")[1]);
                        this.OooO0OO = (this.OooO0O0 * i3) / i2;
                        showLog(str2, "----wServer " + i2 + " hServer: " + i3 + " height " + this.OooO0OO + " width:" + this.OooO0O0);
                    }
                }
            } catch (Exception e) {
                oO00o00O.OooO00o(e);
            }
        }
        showLog(this.OooO00o, "---width:" + this.OooO0O0 + "  height:" + this.OooO0OO);
        this.OooO0Oo = new JADSlot.Builder().setSlotID(str).setImageSize((float) this.OooO0O0, (float) this.OooO0OO).build();
        this.OooO0o0 = new WeakReference<>(context);
        if (uMNNativeParams.cacheAd || !(context instanceof Activity)) {
            return;
        }
        this.OooO = (Activity) context;
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd, com.ubixnow.ooooo.o000OO
    public void destroy() {
        super.destroy();
        showLog(this.OooO00o, "destroy");
        JADNative jADNative = this.OooO0o;
        if (jADNative != null) {
            jADNative.destroy();
        }
        JADNative jADNative2 = this.OooO0oO;
        if (jADNative2 != null) {
            jADNative2.destroy();
        }
        this.OooO = null;
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd
    public View getShakeView(View view) {
        Activity activity;
        Activity activity2 = null;
        try {
            WeakReference<Context> weakReference = this.OooO0o0;
            if (weakReference != null && weakReference.get() != null && (this.OooO0o0.get() instanceof Activity)) {
                activity = (Activity) this.OooO0o0.get();
            } else if (view == null || view.getContext() == null || !(view.getContext() instanceof Activity)) {
                activity = this.OooO;
                if (activity == null) {
                    activity = null;
                }
            } else {
                activity = (Activity) view.getContext();
            }
        } catch (Throwable th) {
            th = th;
        }
        if (activity == null) {
            return null;
        }
        try {
            showLog(this.OooO00o, "getShakeView ");
            Method declaredMethod = JADNativeWidget.class.getDeclaredMethod("getShakeAnimationView", Context.class, String.class);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                this.OooO0oo = (View) declaredMethod.invoke(null, activity, "摇动或点击");
            }
        } catch (Throwable th2) {
            activity2 = activity;
            th = th2;
            try {
                this.OooO0oo = JADNativeWidget.getShakeAnimationView(activity2);
                showLog(this.OooO00o, "-----Throwable " + th.getMessage());
            } catch (Throwable unused) {
                showLog(this.OooO00o, "-----Throwable2 " + th.getMessage());
            }
        }
        return this.OooO0oo;
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd, com.ubixnow.ooooo.o000oOoO
    public boolean isNativeExpress() {
        return false;
    }

    public void loadAd(final o0OoOo0 o0oooo0, final o000O00 o000o00) {
        this.loadListener = o000o00;
        this.OooO0o = new JADNative(this.OooO0Oo);
        this.OooO0Oo.setAdType(2);
        this.OooO0o.loadAd(new JADNativeLoadListener() { // from class: com.ubixnow.network.jingmei2.Jd2NativeAd.1
            public void onLoadFailure(int i, String str) {
                Jd2NativeAd jd2NativeAd = Jd2NativeAd.this;
                jd2NativeAd.showLog(jd2NativeAd.OooO00o, " onError code:" + i + ",msg:" + str);
                o000O00 o000o002 = o000o00;
                if (o000o002 != null) {
                    o000o002.onNoAdError(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, i + "", str).setInfo((Object) o0oooo0));
                }
            }

            public void onLoadSuccess() {
                Jd2NativeAd jd2NativeAd = Jd2NativeAd.this;
                jd2NativeAd.OooO00o(jd2NativeAd.OooO0o);
                o0oooo0.devMaterialInfo = JdUtils.getMaterialInfo(Jd2NativeAd.this.OooO0o);
                Jd2NativeAd jd2NativeAd2 = Jd2NativeAd.this;
                jd2NativeAd2.showLog(jd2NativeAd2.OooO00o, "onADLoaded ");
                if (o0oooo0.getBaseAdConfig().OooO00o.OooOO0O == 1) {
                    Jd2NativeAd jd2NativeAd3 = Jd2NativeAd.this;
                    jd2NativeAd3.showLog(jd2NativeAd3.OooO00o, "price:" + Jd2NativeAd.this.OooO0o.getJADExtra().getPrice());
                    o0oooo0.setBiddingEcpm(Jd2NativeAd.this.OooO0o.getJADExtra().getPrice());
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(Jd2NativeAd.this);
                o0oooo0.OooO00o = arrayList;
                Jd2NativeAd.this.loadCallback(false, "3", 4);
            }
        });
    }

    public void loadSplashAd(final o0OoOo0 o0oooo0, final o000O00 o000o00) {
        this.loadListener = o000o00;
        this.OooO0oO = new JADNative(this.OooO0Oo);
        this.OooO0Oo.setAdType(1);
        this.OooO0Oo.setSkipTime(5);
        this.OooO0oO.loadAd(new JADNativeLoadListener() { // from class: com.ubixnow.network.jingmei2.Jd2NativeAd.2
            public void onLoadFailure(int i, String str) {
                Jd2NativeAd jd2NativeAd = Jd2NativeAd.this;
                jd2NativeAd.showLog(jd2NativeAd.OooO00o, " onError code" + i + ",msg:" + str);
                o000O00 o000o002 = o000o00;
                if (o000o002 != null) {
                    o000o002.onNoAdError(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, i + "", str).setInfo((Object) o0oooo0));
                }
            }

            public void onLoadSuccess() {
                Jd2NativeAd jd2NativeAd = Jd2NativeAd.this;
                jd2NativeAd.OooO00o(jd2NativeAd.OooO0oO);
                o0oooo0.devMaterialInfo = JdUtils.getMaterialInfo(Jd2NativeAd.this.OooO0oO);
                Jd2NativeAd jd2NativeAd2 = Jd2NativeAd.this;
                jd2NativeAd2.showLog(jd2NativeAd2.OooO00o, "onADLoaded ");
                if (o0oooo0.getBaseAdConfig().OooO00o.OooOO0O == 1) {
                    Jd2NativeAd jd2NativeAd3 = Jd2NativeAd.this;
                    jd2NativeAd3.showLog(jd2NativeAd3.OooO00o, "price:" + Jd2NativeAd.this.OooO0oO.getJADExtra().getPrice());
                    o0oooo0.setBiddingEcpm(Jd2NativeAd.this.OooO0oO.getJADExtra().getPrice());
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(Jd2NativeAd.this);
                o0oooo0.OooO00o = arrayList;
                Jd2NativeAd.this.loadCallback(false, "7", 4);
            }
        });
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd, com.ubixnow.ooooo.o000oOoO
    public void regist(ViewGroup viewGroup, UMNNativeExtraInfo uMNNativeExtraInfo) {
        Activity activity;
        ArrayList arrayList = new ArrayList();
        if (uMNNativeExtraInfo.getCloseView() != null) {
            arrayList.add(uMNNativeExtraInfo.getCloseView());
        }
        try {
            WeakReference<Context> weakReference = this.OooO0o0;
            if (weakReference != null && weakReference.get() != null && (this.OooO0o0.get() instanceof Activity)) {
                activity = (Activity) this.OooO0o0.get();
            } else if (viewGroup == null || viewGroup.getContext() == null || !(viewGroup.getContext() instanceof Activity)) {
                activity = this.OooO;
                if (activity == null) {
                    activity = null;
                }
            } else {
                activity = (Activity) viewGroup.getContext();
            }
            Activity activity2 = activity;
            if (activity2 != null) {
                showLog(this.OooO00o, "regist");
                this.OooO0o.registerNativeView(activity2, viewGroup, uMNNativeExtraInfo.getClickViewList(), arrayList, new JADNativeInteractionListener() { // from class: com.ubixnow.network.jingmei2.Jd2NativeAd.3
                    public void onClick(View view) {
                        Jd2NativeAd jd2NativeAd = Jd2NativeAd.this;
                        jd2NativeAd.showLog(jd2NativeAd.OooO00o, "nativeAdDidClick");
                        Jd2NativeAd.this.notifyAdClicked();
                    }

                    public void onClose(View view) {
                        Jd2NativeAd jd2NativeAd = Jd2NativeAd.this;
                        jd2NativeAd.showLog(jd2NativeAd.OooO00o, "nativeAdDidClose");
                    }

                    public void onExposure() {
                        Jd2NativeAd jd2NativeAd = Jd2NativeAd.this;
                        jd2NativeAd.showLog(jd2NativeAd.OooO00o, "onAdShow");
                        Jd2NativeAd.this.notifyAdExposure();
                    }
                });
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0055 A[Catch: Exception -> 0x0033, TRY_LEAVE, TryCatch #0 {Exception -> 0x0033, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:11:0x002a, B:25:0x0055, B:15:0x0037, B:17:0x003d, B:19:0x0045, B:20:0x004c), top: B:29:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void registSplashView(ViewGroup viewGroup, UMNNativeExtraInfo uMNNativeExtraInfo) {
        Activity activity;
        Activity activity2 = null;
        super.regist(viewGroup, null);
        ArrayList arrayList = new ArrayList();
        if (uMNNativeExtraInfo.getCloseView() != null) {
            arrayList.add(uMNNativeExtraInfo.getCloseView());
        }
        try {
            WeakReference<Context> weakReference = this.OooO0o0;
            if (weakReference != null && weakReference.get() != null && (this.OooO0o0.get() instanceof Activity)) {
                activity2 = (Activity) this.OooO0o0.get();
            } else {
                if (viewGroup == null || viewGroup.getContext() == null || !(viewGroup.getContext() instanceof Activity)) {
                    Activity activity3 = this.OooO;
                    if (activity3 != null) {
                        activity = activity3;
                    }
                    if (activity == null) {
                        this.OooO0oO.registerNativeView(activity, viewGroup, uMNNativeExtraInfo.getClickViewList(), arrayList, new JADNativeSplashInteractionListener() { // from class: com.ubixnow.network.jingmei2.Jd2NativeAd.4
                            public void onClick(View view) {
                                Jd2NativeAd jd2NativeAd = Jd2NativeAd.this;
                                jd2NativeAd.showLog(jd2NativeAd.OooO00o, "nativeAdDidClick");
                                Jd2NativeAd.this.notifyAdClicked();
                            }

                            public void onClose(View view) {
                                Jd2NativeAd jd2NativeAd = Jd2NativeAd.this;
                                jd2NativeAd.showLog(jd2NativeAd.OooO00o, "nativeAdDidClose");
                                Jd2NativeAd.this.notifyAdDislikeClick();
                            }

                            public void onCountdown(int i) {
                                Jd2NativeAd jd2NativeAd = Jd2NativeAd.this;
                                jd2NativeAd.showLog(jd2NativeAd.OooO00o, "onCountdown " + i);
                            }

                            public void onExposure() {
                                Jd2NativeAd jd2NativeAd = Jd2NativeAd.this;
                                jd2NativeAd.showLog(jd2NativeAd.OooO00o, "onAdShow");
                                Jd2NativeAd.this.notifyAdExposure();
                            }
                        });
                        return;
                    }
                    return;
                }
                activity2 = (Activity) viewGroup.getContext();
            }
            activity = activity2;
            if (activity == null) {
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OooO00o(JADNative jADNative) {
        try {
            if (jADNative.getDataList() == null || jADNative.getDataList().isEmpty()) {
                return;
            }
            JADMaterialData jADMaterialData = (JADMaterialData) jADNative.getDataList().get(0);
            this.configInfo.feedbackMaterialBean = new o00O00o0(jADMaterialData.getTitle(), jADMaterialData.getResource());
            setTitle(jADMaterialData.getTitle());
            setAdSource("京东广告");
            setMainImgHeight(jADMaterialData.getImageHeight());
            setMainImgWidth(jADMaterialData.getImageWidth());
            setDescriptionText(jADMaterialData.getDescription());
            setVideoHeight(jADMaterialData.getVideoResolutionHeight());
            setVideoWidth(jADMaterialData.getVideoResolutionWidth());
            if (jADMaterialData.getImageUrls() != null && !jADMaterialData.getImageUrls().isEmpty()) {
                setMainImageUrl((String) jADMaterialData.getImageUrls().get(0));
            }
            setImageUrlList(jADMaterialData.getImageUrls());
            try {
                if (jADMaterialData.getMediaSpecSetType() != 10007 && jADMaterialData.getMediaSpecSetType() != 10008 && jADMaterialData.getMediaSpecSetType() != 10009) {
                    showLog(this.OooO00o, "-----IMAGE_TYPE");
                    this.mAdSourceType = "2";
                } else {
                    showLog(this.OooO00o, "-----Video");
                    this.mAdSourceType = "1";
                    this.configInfo.checkMaterialStatus = 7;
                }
                setAdType(this.mAdSourceType);
            } catch (Exception unused) {
            }
            setVideoUrl(jADMaterialData.getVideoUrl());
            setEventType(((JADMaterialData) jADNative.getDataList().get(0)).getEventInteractionType());
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }
}
