package com.ubixnow.adtype.nativead.custom;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.ubixnow.adtype.nativead.api.UMNCustomVideoCallBack;
import com.ubixnow.adtype.nativead.api.UMNNativeMaterial;
import com.ubixnow.core.C23485R;
import com.ubixnow.core.bean.UMNNativeExtraInfo;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o000O00;
import com.ubixnow.ooooo.o000O00O;
import com.ubixnow.ooooo.o000oOoO;
import com.ubixnow.ooooo.o00O00o0;
import com.ubixnow.ooooo.o0O0o;
import com.ubixnow.ooooo.o0OOOO00;
import com.ubixnow.ooooo.o0OoOo0;
import com.ubixnow.ooooo.o0oO0O0o;
import com.ubixnow.ooooo.o0oO0Ooo;
import com.ubixnow.ooooo.o0oOOo;
import com.ubixnow.ooooo.oO00O0o0;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o00O;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class UMNCustomNativeAd extends o000oOoO {
    public static final int INTERACTION_UNKNOWN = 0;
    public static final double MAX_STAR_RATING = 5.0d;
    public static final double MIN_STAR_RATING = 0.0d;
    private static final AtomicInteger sNextGeneratedId = new AtomicInteger(1);
    private View adLogoView;
    private String adSource;
    public o0OoOo0 configInfo;
    public UMNNativeMaterial.DownloadAppinfo downloadAppinfo;
    public o00O00o0 feedbackMaterialBean;
    public o000O00 loadListener;
    private View.OnClickListener mCloseViewListener;
    private Map<String, Object> mNetworkInfoMap;
    private int mVideoHeight;
    private int mVideoWidth;
    private int mainImgHeight;
    private int mainImgWidth;
    private UMNNativeMaterial material;
    private ViewGroup rootVg;
    private int videoDuration;
    public final String TAG = InternalFrame.f52494ID + UMNCustomNativeAd.class.getSimpleName();
    private String mMainImageUrl = "";
    private String mIconImageUrl = "";
    private String mTitle = "";
    private String mText = "";
    private Double mStarRating = Double.valueOf(0.0d);
    private String buttonText = "";
    private String mVideoUrl = "";
    private String mAdFrom = "";
    public String materialType = "2";
    public List<String> mImageUrlList = new ArrayList();
    public List<String> materialImageList = new ArrayList();
    private int mInteractionType = 0;
    private int eventType = 0;

    private void checkMaterial(final UMNCustomNativeAd uMNCustomNativeAd, String str) {
        int i = "3".equals(str) ? 2 : 1;
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        final ArrayList arrayList = new ArrayList();
        if (uMNCustomNativeAd.getImageUrlList() != null && uMNCustomNativeAd.getImageUrlList().size() == 0) {
            uMNCustomNativeAd.getImageUrlList().add(uMNCustomNativeAd.getMainImageUrl());
            oO00o00O.OooO0O0(this.TAG, "----getImageUrlList   " + uMNCustomNativeAd.getMainImageUrl());
        }
        for (int i2 = 0; i2 < uMNCustomNativeAd.getImageUrlList().size(); i2++) {
            if (i2 != 0) {
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
                sb2.append(SymbolExpUtil.SYMBOL_COMMA);
            }
            sb.append(uMNCustomNativeAd.getImageUrlList().get(i2));
            try {
                String strOooO00o = oO00O0o0.OooO00o(uMNCustomNativeAd.getImageUrlList().get(i2));
                arrayList.add(strOooO00o);
                sb2.append(strOooO00o);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        final int i3 = o0oO0Ooo.OooO0O0;
        this.configInfo.checkMaterialStatus = 0;
        final int i4 = i;
        o0oO0O0o.OooO00o(i, sb.toString(), uMNCustomNativeAd.getTitle(), uMNCustomNativeAd.getDescriptionText(), sb2.toString(), new o0oO0O0o.OooO0O0() { // from class: com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd.2
            @Override // com.ubixnow.ooooo.o0oO0O0o.OooO0O0
            public void onFail(int i5, String str2) {
                oO00o00O.OooO0O0(UMNCustomNativeAd.this.TAG, " ---Response--auditType:" + i3 + " onFail：" + str2);
                UMNCustomNativeAd uMNCustomNativeAd2 = UMNCustomNativeAd.this;
                o000O00 o000o00 = uMNCustomNativeAd2.loadListener;
                if (o000o00 != null) {
                    if (i3 == 2) {
                        uMNCustomNativeAd2.configInfo.checkMaterialStatus = 3;
                    }
                    o000o00.onAdCacheSuccess(uMNCustomNativeAd2.configInfo);
                    UMNCustomNativeAd.this.trackMaterialUrl(uMNCustomNativeAd.materialImageList, arrayList, i4);
                }
            }

            @Override // com.ubixnow.ooooo.o0oO0O0o.OooO0O0
            public void onResponse(int i5) {
                UMNCustomNativeAd uMNCustomNativeAd2 = UMNCustomNativeAd.this;
                if (uMNCustomNativeAd2.loadListener != null) {
                    int i6 = i3;
                    if (i6 == 2 && i5 != 1) {
                        uMNCustomNativeAd2.configInfo.checkMaterialStatus = 4;
                    } else if (i6 == 3 && i5 == 2) {
                        uMNCustomNativeAd2.configInfo.checkMaterialStatus = 4;
                    }
                    oO00o00O.OooO0O0(uMNCustomNativeAd2.TAG, " ---Response--审核code： " + i5 + " auditType:" + i3);
                    UMNCustomNativeAd.this.trackMaterialUrl(uMNCustomNativeAd.materialImageList, arrayList, i4);
                    UMNCustomNativeAd uMNCustomNativeAd3 = UMNCustomNativeAd.this;
                    uMNCustomNativeAd3.loadListener.onAdCacheSuccess(uMNCustomNativeAd3.configInfo);
                }
            }
        });
    }

    public static int generateViewId() {
        AtomicInteger atomicInteger;
        int i;
        int i2;
        do {
            try {
                atomicInteger = sNextGeneratedId;
                i = atomicInteger.get();
                i2 = i + 1;
                if (i2 > 16777215) {
                    i2 = 1;
                }
            } catch (Exception e) {
                e.printStackTrace();
                return -1;
            }
        } while (!atomicInteger.compareAndSet(i, i2));
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isShakeAd() {
        return this.configInfo.getBaseAdConfig().OooO00o.OooOOoo != null && this.configInfo.getBaseAdConfig().OooO00o.OooOOoo.OooO0OO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void trackMaterialUrl(List<String> list, List<String> list2, int i) {
        try {
            HashMap map = new HashMap();
            o0OOOO00 o0oooo00 = this.configInfo.getBaseAdConfig().OooO00o;
            map.put("ad_type", i + "");
            if (o0oooo00.OooOO0O == 1) {
                map.put(o0O0o.o000Ooo0, this.configInfo.getBiddingEcpm() + "");
            } else {
                map.put(o0O0o.o000Ooo0, o0oooo00.OooO + "");
            }
            map.put("bid_type", o0oooo00.OooOO0O + "");
            JSONArray jSONArray = new JSONArray();
            for (int i2 = 0; i2 < list2.size(); i2++) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("img_url", list.get(i2));
                    jSONObject.put("img_id", list2.get(i2));
                    jSONArray.put(jSONObject);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            map.put(o0O0o.o000o0O0, jSONArray.toString());
            for (int i3 = 0; i3 < list.size(); i3++) {
                oO00o00O.OooO0O0("------trackMaterialUrl", "img  " + list.get(i3));
            }
            o0oOOo.OooO00o(o0O0o.o000O0oo, map, this.configInfo.getBaseAdConfig());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.ubixnow.ooooo.o000oOoO
    public final void bindDislikeListener(View.OnClickListener onClickListener) {
    }

    public final boolean checkHasCloseViewListener() {
        return this.mCloseViewListener != null;
    }

    @Override // com.ubixnow.ooooo.o000oOoO
    public void clear(View view) {
    }

    @Override // com.ubixnow.ooooo.o000OO
    public void destroy() {
    }

    public String getAdFrom() {
        return this.mAdFrom;
    }

    @Override // com.ubixnow.ooooo.o000oOoO
    public View getAdIconView() {
        return null;
    }

    public Bitmap getAdLogo() {
        return null;
    }

    public final View getAdLogoView() {
        return this.adLogoView;
    }

    @Override // com.ubixnow.ooooo.o000oOoO
    public View getAdMediaView(Object... objArr) {
        return null;
    }

    public String getAdSource() {
        String str = this.adSource;
        return str == null ? "" : str;
    }

    public String getButtonText() {
        return this.buttonText;
    }

    @Override // com.ubixnow.ooooo.o000oOoO
    public ViewGroup getCustomAdContainer() {
        return null;
    }

    public String getDescriptionText() {
        return this.mText;
    }

    public UMNNativeMaterial.DownloadAppinfo getDownloadAppinfo() {
        return this.downloadAppinfo;
    }

    public int getEventType() {
        return this.eventType;
    }

    public String getIconImageUrl() {
        return this.mIconImageUrl;
    }

    public final List<String> getImageUrlList() {
        return this.mImageUrlList;
    }

    public ViewGroup getItemRootView() {
        return this.rootVg;
    }

    public String getMainImageUrl() {
        return this.mMainImageUrl;
    }

    public int getMainImgHeight() {
        return this.mainImgHeight;
    }

    public int getMainImgWidth() {
        return this.mainImgWidth;
    }

    public UMNNativeMaterial getMaterial() {
        if (this.material == null) {
            this.material = new UMNNativeMaterial() { // from class: com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd.1
                @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial
                public UMNNativeMaterial.DownloadAppinfo downloadAppinfo() {
                    return UMNCustomNativeAd.this.downloadAppinfo;
                }

                @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial
                public String getActionDescription() {
                    return UMNCustomNativeAd.this.getButtonText();
                }

                @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial
                public String getAdFrom() {
                    return UMNCustomNativeAd.this.getAdFrom();
                }

                @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial
                public View getAdMediaView(Object... objArr) {
                    return UMNCustomNativeAd.this.getAdMediaView(objArr);
                }

                @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial
                public String getAdSource() {
                    return UMNCustomNativeAd.this.getAdSource();
                }

                @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial
                public String getAdType() {
                    return UMNCustomNativeAd.this.getAdType();
                }

                @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial
                public UMNCustomVideoCallBack getCustomVideo() {
                    return null;
                }

                @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial
                public String getDescriptionText() {
                    return UMNCustomNativeAd.this.getDescriptionText();
                }

                @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial
                public UMNNativeMaterial.DownloadAppinfo getDownloadAppinfo() {
                    return UMNCustomNativeAd.this.downloadAppinfo;
                }

                @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial
                public String getIconImageUrl() {
                    return UMNCustomNativeAd.this.getIconImageUrl();
                }

                @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial
                public List<String> getImageUrlList() {
                    return UMNCustomNativeAd.this.getImageUrlList();
                }

                @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial
                public int getMainImageHeight() {
                    return UMNCustomNativeAd.this.getMainImgHeight();
                }

                @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial
                public String getMainImageUrl() {
                    return UMNCustomNativeAd.this.getMainImageUrl();
                }

                @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial
                public int getMainImageWidth() {
                    return UMNCustomNativeAd.this.getMainImgWidth();
                }

                @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial
                public int getNativeAdInteractionType() {
                    return UMNCustomNativeAd.this.getNativeAdInteractionType();
                }

                @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial
                public Map<String, Object> getNetworkInfoMap() {
                    return null;
                }

                @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial
                public String getTitle() {
                    return UMNCustomNativeAd.this.getTitle();
                }

                @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial
                public int getVideoDuration() {
                    return UMNCustomNativeAd.this.getVideoDuration();
                }

                @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial
                public int getVideoHeight() {
                    return UMNCustomNativeAd.this.getVideoHeight();
                }

                @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial
                public String getVideoUrl() {
                    return UMNCustomNativeAd.this.getVideoUrl();
                }

                @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial
                public int getVideoWidth() {
                    return UMNCustomNativeAd.this.getVideoWidth();
                }

                @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial
                public boolean isShakeAd() {
                    return UMNCustomNativeAd.this.isShakeAd();
                }
            };
        }
        return this.material;
    }

    public void getMaterialImgs(List<UMNCustomNativeAd> list, String str) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    UMNCustomNativeAd uMNCustomNativeAd = list.get(0);
                    this.materialImageList.addAll(uMNCustomNativeAd.getImageUrlList());
                    List<String> list2 = this.materialImageList;
                    if (list2 != null && list2.size() > 0) {
                        if (this.materialImageList.size() == 3) {
                            if (this.materialImageList.get(0).equals(this.materialImageList.get(1)) || this.materialImageList.get(0).equals(this.materialImageList.get(2))) {
                                this.materialImageList.remove(0);
                            } else if (uMNCustomNativeAd.getImageUrlList().get(2).equals(this.materialImageList.get(1))) {
                                this.materialImageList.remove(1);
                            }
                        }
                        if (this.materialImageList.size() == 2 && this.materialImageList.get(0).equals(this.materialImageList.get(1))) {
                            this.materialImageList.remove(1);
                        }
                    } else if (!TextUtils.isEmpty(uMNCustomNativeAd.getMainImageUrl())) {
                        this.materialImageList.add(uMNCustomNativeAd.getMainImageUrl());
                    }
                    uMNCustomNativeAd.materialImageList = this.materialImageList;
                    checkMaterial(uMNCustomNativeAd, str);
                }
            } catch (Exception e) {
                showLog(this.TAG, "----checkMaterial:Exception " + e.getMessage());
            }
        }
    }

    public int getNativeAdInteractionType() {
        return this.mInteractionType;
    }

    public String getNativeExpressType() {
        return "0";
    }

    public View getNativeShakeView(Context context) {
        return (ViewGroup) LayoutInflater.from(context).inflate(C23485R.layout.ubixnow_native_shake, (ViewGroup) null);
    }

    public final Map<String, Object> getNetworkInfoMap() {
        return this.mNetworkInfoMap;
    }

    public View getShakeView(View view) {
        return null;
    }

    public String getTitle() {
        return this.mTitle;
    }

    public int getVideoDuration() {
        return this.videoDuration;
    }

    public int getVideoHeight() {
        return this.mVideoHeight;
    }

    public final String getVideoUrl() {
        return this.mVideoUrl;
    }

    public int getVideoWidth() {
        return this.mVideoWidth;
    }

    public void impressionTrack(View view) {
    }

    @Override // com.ubixnow.ooooo.o000oOoO
    public boolean isNativeExpress() {
        return false;
    }

    public boolean isValid() {
        return true;
    }

    public void loadCallback(boolean z, String str, int i, o000O00O o000o00o) {
        if (this.loadListener == null) {
            return;
        }
        if (o000o00o == null || o000o00o.getBaseAdConfig() == null || o000o00o.getBaseAdConfig().OooO0Oo != 2) {
            loadCallback(z, str, i);
        } else {
            this.loadListener.onAdCacheSuccess(this.configInfo);
        }
    }

    public List<Integer> noAuditList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(9);
        return arrayList;
    }

    public void onADRenderFail(String str, String str2, o0OoOo0 o0oooo0) {
        try {
            showLog(this.TAG, "onRenderFail code=" + str + " msg=" + str2);
            o000O00 o000o00 = this.loadListener;
            if (o000o00 != null) {
                o000o00.onAdRenderFail(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, str + "", str2).setInfo((Object) o0oooo0));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void onAdDataLoaded(o0OoOo0 o0oooo0) {
        try {
            showLog(this.TAG, "onAdDataLoaded");
            o000O00 o000o00 = this.loadListener;
            if (o000o00 != null) {
                o000o00.onAdDataLoaded(o0oooo0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.ubixnow.ooooo.o000oOoO
    public void onPause() {
    }

    @Override // com.ubixnow.ooooo.o000oOoO
    public void onResume() {
    }

    @Override // com.ubixnow.ooooo.o000oOoO
    public void pauseVideo() {
    }

    @Override // com.ubixnow.ooooo.o000oOoO
    public void regist(ViewGroup viewGroup, UMNNativeExtraInfo uMNNativeExtraInfo) {
    }

    public void registerDownloadConfirmListener() {
    }

    @Override // com.ubixnow.ooooo.o000oOoO
    public void resumeVideo() {
    }

    public final void setAdFrom(String str) {
        this.mAdFrom = str;
    }

    public final void setAdLogoView(View view) {
        this.adLogoView = view;
    }

    public void setAdSource(String str) {
        this.adSource = str;
    }

    public void setButtonText(String str) {
        if (str != null) {
            this.buttonText = str;
        }
    }

    public final void setDescriptionText(String str) {
        if (str != null) {
            this.mText = str;
        }
    }

    public final void setEventType(int i) {
        this.eventType = i;
    }

    public final void setIconImageUrl(String str) {
        this.mIconImageUrl = str;
    }

    public final void setImageUrlList(List<String> list) {
        o00O00o0 o00o00o0;
        if (list != null) {
            o0OoOo0 o0oooo0 = this.configInfo;
            if (o0oooo0 != null && (o00o00o0 = o0oooo0.feedbackMaterialBean) != null) {
                o00o00o0.OooO00o(list);
            }
            this.mImageUrlList = list;
        }
    }

    public final void setMainImageUrl(String str) {
        o00O00o0 o00o00o0;
        o0OoOo0 o0oooo0 = this.configInfo;
        if (o0oooo0 != null && (o00o00o0 = o0oooo0.feedbackMaterialBean) != null) {
            o00o00o0.OooO00o(str);
        }
        this.mMainImageUrl = str;
    }

    public void setMainImgHeight(int i) {
        this.mainImgHeight = i;
    }

    public void setMainImgWidth(int i) {
        this.mainImgWidth = i;
    }

    public final void setNativeInteractionType(int i) {
        this.mInteractionType = i;
    }

    public final void setNetworkInfoMap(Map<String, Object> map) {
        this.mNetworkInfoMap = map;
    }

    public void setRootView(ViewGroup viewGroup) {
        this.rootVg = viewGroup;
    }

    public final void setStarRating(Double d) {
        if (d == null) {
            this.mStarRating = null;
        } else {
            if (d.doubleValue() < 0.0d || d.doubleValue() > 5.0d) {
                return;
            }
            this.mStarRating = d;
        }
    }

    public final void setTitle(String str) {
        if (str != null) {
            this.mTitle = str;
        }
    }

    public void setVideoDuration(int i) {
        this.videoDuration = i;
    }

    public void setVideoHeight(int i) {
        this.mVideoHeight = i;
    }

    @Override // com.ubixnow.ooooo.o000oOoO
    public void setVideoMute(boolean z) {
    }

    public final void setVideoUrl(String str) {
        o00O00o0 o00o00o0;
        o0OoOo0 o0oooo0 = this.configInfo;
        if (o0oooo0 != null && (o00o00o0 = o0oooo0.feedbackMaterialBean) != null) {
            o00o00o0.OooO00o(str);
        }
        this.mVideoUrl = str;
    }

    public void setVideoWidth(int i) {
        this.mVideoWidth = i;
    }

    @Override // com.ubixnow.ooooo.o000oOoO
    public void startVideo() {
    }

    @Override // com.ubixnow.ooooo.o000oOoO
    public void stopVideo() {
    }

    public void transferContainer(ViewGroup viewGroup) {
    }

    public void unregeisterDownloadConfirmListener() {
    }

    public void loadCallback(boolean z, String str, int i) {
        String str2;
        if (this.loadListener == null) {
            return;
        }
        int i2 = o0oO0Ooo.OooO0O0;
        if ((i2 != 3 && i2 != 2) || noAuditList().contains(Integer.valueOf(i))) {
            showLog(this.TAG, oO00o00O.OooO0OO("k5"));
            this.loadListener.onAdCacheSuccess(this.configInfo);
            return;
        }
        o0OoOo0 o0oooo0 = this.configInfo;
        int i3 = (o0oooo0 == null || o0oooo0.getBaseAdConfig() == null || this.configInfo.getBaseAdConfig().OooOOOO == null) ? 0 : this.configInfo.getBaseAdConfig().OooOOOO.Oooo00O;
        if ("7".equals(str)) {
            str2 = "1";
        } else {
            str2 = "3".equals(str) ? "2" : "";
        }
        if (oO00o00O.OooO00o) {
            showLog("-----loadCallback", "是否为视频： " + z + oO00o00O.OooO0OO("k10") + o0oO0Ooo.OooO0O0 + TextNode.PADDING_TEXT + this.configInfo.getBaseAdConfig().OooOO0o + TextNode.PADDING_TEXT + this.configInfo.getBaseAdConfig().OooOOO0 + TextNode.PADDING_TEXT + str2);
        }
        if (this.configInfo.getBaseAdConfig().OooOO0o.contains(i + "") || this.configInfo.getBaseAdConfig().OooOOO0.contains(str2)) {
            if (oO00o00O.OooO00o) {
                oO00o00O.OooO0OO(this.TAG, oO00o00O.OooO0OO("k9") + str2 + " 广告源=" + i);
            }
            this.loadListener.onAdCacheSuccess(this.configInfo);
            return;
        }
        if (z) {
            showLog("-----loadCallback", " 视频：checkMaterial " + i3);
            if (i3 != 2) {
                this.configInfo.checkMaterialStatus = 2;
            }
            o0OoOo0 o0oooo02 = this.configInfo;
            o0oooo02.isMaterialTypeVideo = true;
            this.loadListener.onAdCacheSuccess(o0oooo02);
            return;
        }
        getMaterialImgs(this.configInfo.OooO00o, str);
    }
}
