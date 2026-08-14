package p007cj.mobile;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.anythink.core.common.p157m.p160b.C4875g;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.weex_framework.event.MUSEvent;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONObject;
import p007cj.mobile.listener.CJSplashListener;
import p007cj.mobile.p010ad.BDSDK;
import p007cj.mobile.p010ad.BeiZiSdk;
import p007cj.mobile.p010ad.FWSDK;
import p007cj.mobile.p010ad.HWSDK;
import p007cj.mobile.p010ad.HuiXSDK;
import p007cj.mobile.p010ad.JDSDK;
import p007cj.mobile.p010ad.JTSDK;
import p007cj.mobile.p010ad.JYSDK;
import p007cj.mobile.p010ad.KSSDK;
import p007cj.mobile.p010ad.OctopusSDK;
import p007cj.mobile.p010ad.QXSDK;
import p007cj.mobile.p010ad.QuMengSDK;
import p007cj.mobile.p010ad.SigMobSDK;
import p007cj.mobile.p010ad.SupplySDK;
import p007cj.mobile.p010ad.TBSDK;
import p007cj.mobile.p010ad.TTSDK;
import p007cj.mobile.p010ad.TaKuSDK;
import p007cj.mobile.p010ad.TencentSDK;
import p007cj.mobile.p010ad.WangMSDK;
import p007cj.mobile.p010ad.ZFSDK;
import p007cj.mobile.utils.Common;
import p007cj.mobile.utils.HttpCallback;
import p007cj.mobile.utils.HttpCommon;
import p007cj.mobile.utils.HttpUtils;
import p007cj.mobile.utils.LogUtils;
import p007cj.mobile.utils.NewLoadItemListener;
import p007cj.mobile.utils.SPUtils;

/* JADX INFO: loaded from: classes.dex */
public class CJSplash {
    public JSONArray biddingData;
    public int biddingDataSize;
    public int biddingIndex;
    public int biddingLoadSize;
    public String cjPosId;
    public String code;
    public Context context;
    public String desc;
    public String errMsg;
    public JSONArray fallsData;
    public int fallsDataSize;
    public int fallsIndex;
    public int fallsLoadSize;
    public int full_padding;
    public Handler handlerSort;
    public int height;
    public String imageUrl;
    public boolean isBiddingError;
    public boolean isBiddingResult;
    public boolean isFallsError;
    public boolean isOnLoad;
    public boolean isShowPadding;
    public CJSplashListener listener;
    public boolean loadIsBidding;
    public String loadKey;
    public String loadSuccessType;
    public int mId;
    public String requestId;
    public boolean secondIsBidding;
    public int secondPrice;
    public String secondType;
    public int shakeAngle;
    public int shakeTime;
    public int shakeVelocity;
    public long startTime;
    public SupplySDK supplySDK;
    public String title;
    public int width;
    public final String adTypeStr = MediationConstant.RIT_TYPE_SPLASH;
    public int loadNoSim = 1;
    public String resId = "";
    public CJSplashListener tempListener = new CJSplashListener() { // from class: cj.mobile.CJSplash.1
        @Override // p007cj.mobile.listener.CJSplashListener
        public void onClick() {
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJSplash.1.4
                @Override // java.lang.Runnable
                public void run() {
                    if (CJSplash.this.listener != null) {
                        CJSplash.this.listener.onClick();
                    }
                }
            });
        }

        @Override // p007cj.mobile.listener.CJSplashListener
        public void onClose() {
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJSplash.1.5
                @Override // java.lang.Runnable
                public void run() {
                    if (CJSplash.this.listener != null) {
                        CJSplash.this.listener.onClose();
                    }
                }
            });
        }

        @Override // p007cj.mobile.listener.CJSplashListener
        public void onError(final String str, final String str2) {
            if (CJSplash.this.isOnLoad) {
                return;
            }
            CJSplash.this.isOnLoad = true;
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJSplash.1.2
                @Override // java.lang.Runnable
                public void run() {
                    CJSplash.this.biddingResult();
                    if (CJSplash.this.listener != null) {
                        CJSplash.this.listener.onError(str, str2);
                    }
                }
            });
        }

        @Override // p007cj.mobile.listener.CJSplashListener
        public void onLoad() {
            if ((CJSplash.this.biddingLoadSize > 0 || CJSplash.this.fallsLoadSize > 0) && !CJSplash.this.isTimeOut) {
                return;
            }
            if (((CJSplash.this.fallsIndex < CJSplash.this.fallsDataSize || CJSplash.this.biddingIndex < CJSplash.this.biddingDataSize) && !CJSplash.this.isTimeOut) || CJSplash.this.isOnLoad) {
                return;
            }
            if (CJSplash.this.loadPrice < 0) {
                CJSplash.this.code = "CJ-10004";
                CJSplash.this.errMsg = "广告填充失败，请稍后尝试~";
                CJSplash.this.tempListener.onError(CJSplash.this.code, CJSplash.this.errMsg);
                return;
            }
            CJSplash.this.isOnLoad = true;
            String str = CJSplash.this.loadSuccessType;
            str.hashCode();
            switch (str) {
                case "fw":
                    CJSplash cJSplash = CJSplash.this;
                    cJSplash.resId = ((FWSDK) cJSplash.fwSDKMap.get(CJSplash.this.loadKey)).getResId();
                    CJSplash cJSplash2 = CJSplash.this;
                    cJSplash2.title = ((FWSDK) cJSplash2.fwSDKMap.get(CJSplash.this.loadKey)).getTitle();
                    CJSplash cJSplash3 = CJSplash.this;
                    cJSplash3.imageUrl = ((FWSDK) cJSplash3.fwSDKMap.get(CJSplash.this.loadKey)).getImageUrl();
                    CJSplash cJSplash4 = CJSplash.this;
                    cJSplash4.desc = ((FWSDK) cJSplash4.fwSDKMap.get(CJSplash.this.loadKey)).getDesc();
                    break;
                case "jd":
                    CJSplash cJSplash5 = CJSplash.this;
                    cJSplash5.title = ((JDSDK) cJSplash5.jdSDKMap.get(CJSplash.this.loadKey)).getTitle();
                    CJSplash cJSplash6 = CJSplash.this;
                    cJSplash6.imageUrl = ((JDSDK) cJSplash6.jdSDKMap.get(CJSplash.this.loadKey)).getImageUrl();
                    CJSplash cJSplash7 = CJSplash.this;
                    cJSplash7.desc = ((JDSDK) cJSplash7.jdSDKMap.get(CJSplash.this.loadKey)).getDesc();
                    break;
                case "qm":
                    CJSplash cJSplash8 = CJSplash.this;
                    cJSplash8.resId = ((QuMengSDK) cJSplash8.quMengSDKMap.get(CJSplash.this.loadKey)).getResId();
                    CJSplash cJSplash9 = CJSplash.this;
                    cJSplash9.title = ((QuMengSDK) cJSplash9.quMengSDKMap.get(CJSplash.this.loadKey)).getTitle();
                    CJSplash cJSplash10 = CJSplash.this;
                    cJSplash10.imageUrl = ((QuMengSDK) cJSplash10.quMengSDKMap.get(CJSplash.this.loadKey)).getImageUrl();
                    CJSplash cJSplash11 = CJSplash.this;
                    cJSplash11.desc = ((QuMengSDK) cJSplash11.quMengSDKMap.get(CJSplash.this.loadKey)).getDesc();
                    break;
                case "wm":
                    CJSplash cJSplash12 = CJSplash.this;
                    cJSplash12.resId = ((WangMSDK) cJSplash12.wmSDKMap.get(CJSplash.this.loadKey)).getResId();
                    CJSplash cJSplash13 = CJSplash.this;
                    cJSplash13.title = ((WangMSDK) cJSplash13.wmSDKMap.get(CJSplash.this.loadKey)).getTitle();
                    CJSplash cJSplash14 = CJSplash.this;
                    cJSplash14.imageUrl = ((WangMSDK) cJSplash14.wmSDKMap.get(CJSplash.this.loadKey)).getImageUrl();
                    CJSplash cJSplash15 = CJSplash.this;
                    cJSplash15.desc = ((WangMSDK) cJSplash15.wmSDKMap.get(CJSplash.this.loadKey)).getDesc();
                    break;
                case "zy":
                    CJSplash cJSplash16 = CJSplash.this;
                    cJSplash16.resId = ((OctopusSDK) cJSplash16.octopusSDKMap.get(CJSplash.this.loadKey)).getResId();
                    break;
            }
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJSplash.1.3
                @Override // java.lang.Runnable
                public void run() {
                    CJSplash.this.biddingResult();
                    CJSplash.this.shakeAngle = Common.shakeAngle;
                    CJSplash.this.shakeTime = Common.shakeTime;
                    CJSplash.this.shakeVelocity = Common.shakeVelocity;
                    CJSplash cJSplash17 = CJSplash.this;
                    cJSplash17.adType = cJSplash17.loadSuccessType;
                    if (CJSplash.this.listener != null) {
                        CJSplash.this.listener.onLoad();
                    }
                }
            });
        }

        @Override // p007cj.mobile.listener.CJSplashListener
        public void onShow() {
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJSplash.1.1
                @Override // java.lang.Runnable
                public void run() {
                    if (CJSplash.this.listener != null) {
                        CJSplash.this.listener.onShow();
                    }
                }
            });
        }
    };
    public int timeOut = 5000;
    public boolean isTimeOut = false;
    public int countDownTime = 5;
    public Map<String, TTSDK> ttSDKMap = new HashMap();
    public Map<String, TencentSDK> tencentSDKMap = new HashMap();
    public Map<String, KSSDK> ksSDKMap = new HashMap();
    public Map<String, SigMobSDK> sigMobSDKMap = new HashMap();
    public Map<String, BDSDK> bdSDKMap = new HashMap();
    public Map<String, QuMengSDK> quMengSDKMap = new HashMap();
    public Map<String, BeiZiSdk> beiZiSdkMap = new HashMap();
    public Map<String, TaKuSDK> tkSdkMap = new HashMap();
    public Map<String, OctopusSDK> octopusSDKMap = new HashMap();
    public Map<String, JYSDK> jySDKMap = new HashMap();
    public Map<String, HWSDK> hwSDKMap = new HashMap();
    public Map<String, WangMSDK> wmSDKMap = new HashMap();
    public Map<String, HuiXSDK> hxSDKMap = new HashMap();
    public Map<String, FWSDK> fwSDKMap = new HashMap();
    public Map<String, JDSDK> jdSDKMap = new HashMap();
    public Map<String, JTSDK> jtSDKMap = new HashMap();
    public Map<String, TBSDK> tbSDKMap = new HashMap();
    public Map<String, ZFSDK> zfSDKMap = new HashMap();
    public Map<String, QXSDK> qxSDKMap = new HashMap();
    public int loadPrice = -1;
    public String secondLoadKey = "";
    public String adType = "";
    public int parallelNum = 6;
    public Runnable runTimeOut = new Runnable() { // from class: cj.mobile.CJSplash.3
        @Override // java.lang.Runnable
        public void run() {
            if (CJSplash.this.isOnLoad) {
                return;
            }
            CJSplash.this.isTimeOut = true;
            if (CJSplash.this.loadPrice >= 0) {
                CJSplash.this.tempListener.onLoad();
                return;
            }
            CJSplash.this.code = "CJ-10008";
            CJSplash.this.errMsg = "加载超时";
            CJSplash.this.tempListener.onError(CJSplash.this.code, CJSplash.this.errMsg);
        }
    };
    public Runnable runFallsError = new Runnable() { // from class: cj.mobile.CJSplash.4
        @Override // java.lang.Runnable
        public void run() {
            CJSplash.this.isFallsError = true;
            if (CJSplash.this.isBiddingError && CJSplash.this.isFallsError && !CJSplash.this.isOnLoad) {
                CJSplash.this.tempListener.onError(CJSplash.this.code, CJSplash.this.errMsg);
            }
        }
    };
    public Runnable runBiddingError = new Runnable() { // from class: cj.mobile.CJSplash.5
        @Override // java.lang.Runnable
        public void run() {
            CJSplash.this.isBiddingError = true;
            if (CJSplash.this.isBiddingError && CJSplash.this.isFallsError && CJSplash.this.loadPrice < 0) {
                CJSplash.this.tempListener.onError(CJSplash.this.code, CJSplash.this.errMsg);
            }
        }
    };
    public Runnable runFallsSort = new Runnable() { // from class: cj.mobile.CJSplash.6
        @Override // java.lang.Runnable
        public void run() {
            CJSplash cJSplash = CJSplash.this;
            cJSplash.sort(cJSplash.fallsData, CJSplash.this.fallsIndex, CJSplash.this.parallelNum);
        }
    };
    public Runnable runBiddingSort = new Runnable() { // from class: cj.mobile.CJSplash.7
        @Override // java.lang.Runnable
        public void run() {
            CJSplash cJSplash = CJSplash.this;
            cJSplash.sortBidding(cJSplash.biddingData, CJSplash.this.biddingIndex);
        }
    };
    public Runnable runSortFirst = new Runnable() { // from class: cj.mobile.CJSplash.8
        @Override // java.lang.Runnable
        public void run() {
            if (Common.initState == 2) {
                CJSplash.this.handlerSort.post(CJSplash.this.runBiddingSort);
                CJSplash.this.handlerSort.post(CJSplash.this.runFallsSort);
            } else {
                if (CJSplash.this.isOnLoad) {
                    return;
                }
                LogUtils.logV(MediationConstant.RIT_TYPE_SPLASH, "waitInit");
                CJSplash.this.handlerSort.postDelayed(CJSplash.this.runSortFirst, 200L);
            }
        }
    };
    public final NewLoadItemListener ensureLoadItemListener = new NewLoadItemListener() { // from class: cj.mobile.CJSplash.9
        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onError(String str, String str2) {
            if (CJSplash.this.loadSuccessType.equals("destroy")) {
                return;
            }
            CJSplash.this.fallsLoadSizeCut();
            if (CJSplash.this.isTimeOut) {
                return;
            }
            if (CJSplash.this.fallsLoadSize > 0 || CJSplash.this.fallsIndex < CJSplash.this.fallsDataSize || CJSplash.this.loadPrice < 0) {
                CJSplash.this.handlerSort.post(new Runnable() { // from class: cj.mobile.CJSplash.9.1
                    @Override // java.lang.Runnable
                    public void run() {
                        CJSplash cJSplash = CJSplash.this;
                        cJSplash.sort(cJSplash.fallsData, CJSplash.this.fallsIndex, 1);
                    }
                });
            } else {
                CJSplash.this.tempListener.onLoad();
            }
        }

        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onLoad(String str, String str2, int i) {
            LogUtils.logV("splash-loadSuccess", str + "-" + str2);
            if (CJSplash.this.loadSuccessType.equals("destroy")) {
                return;
            }
            CJSplash.this.fallsLoadSizeCut();
            if (CJSplash.this.isTimeOut) {
                return;
            }
            if (i > CJSplash.this.loadPrice) {
                CJSplash cJSplash = CJSplash.this;
                cJSplash.secondType = cJSplash.loadSuccessType;
                CJSplash cJSplash2 = CJSplash.this;
                cJSplash2.secondPrice = cJSplash2.loadPrice;
                CJSplash cJSplash3 = CJSplash.this;
                cJSplash3.secondIsBidding = cJSplash3.loadIsBidding;
                CJSplash.this.loadIsBidding = false;
                CJSplash cJSplash4 = CJSplash.this;
                cJSplash4.secondLoadKey = cJSplash4.loadKey;
                CJSplash.this.loadPrice = i;
                CJSplash.this.loadSuccessType = str;
                CJSplash.this.loadKey = str2;
            }
            if (CJSplash.this.fallsLoadSize <= 0) {
                CJSplash.this.fallsDataSize = r3.fallsIndex - 1;
                CJSplash.this.tempListener.onLoad();
            }
        }

        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onShow(int i) {
            if (i == 9) {
                CJSplash.this.adType = Common.sigStr;
                return;
            }
            if (i == 13) {
                CJSplash.this.adType = Common.csjStr;
                return;
            }
            if (i == 16) {
                CJSplash.this.adType = "gdt";
                return;
            }
            if (i == 19) {
                CJSplash.this.adType = "ks";
            } else if (i == 21) {
                CJSplash.this.adType = Common.bdStr;
            } else {
                if (i != 27) {
                    return;
                }
                CJSplash.this.adType = "as";
            }
        }
    };
    public final NewLoadItemListener biddingLoadItemListener = new NewLoadItemListener() { // from class: cj.mobile.CJSplash.10
        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onError(String str, String str2) {
            CJSplash.this.biddingLoadSizeCut();
            if (CJSplash.this.loadSuccessType.equals("destroy") || CJSplash.this.isTimeOut) {
                return;
            }
            if (CJSplash.this.biddingLoadSize > 0 || CJSplash.this.loadPrice < 0) {
                CJSplash.this.handlerSort.post(CJSplash.this.runBiddingSort);
            } else {
                CJSplash.this.tempListener.onLoad();
            }
        }

        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onLoad(String str, String str2, int i) {
            LogUtils.logV("splash-loadSuccess", str + "-" + str2);
            CJSplash.this.biddingLoadSizeCut();
            if (CJSplash.this.loadSuccessType.equals("destroy") || CJSplash.this.isTimeOut) {
                return;
            }
            if (i > CJSplash.this.loadPrice) {
                CJSplash cJSplash = CJSplash.this;
                cJSplash.secondType = cJSplash.loadSuccessType;
                CJSplash cJSplash2 = CJSplash.this;
                cJSplash2.secondPrice = cJSplash2.loadPrice;
                CJSplash cJSplash3 = CJSplash.this;
                cJSplash3.secondIsBidding = cJSplash3.loadIsBidding;
                CJSplash.this.loadIsBidding = true;
                CJSplash cJSplash4 = CJSplash.this;
                cJSplash4.secondLoadKey = cJSplash4.loadKey;
                CJSplash.this.loadPrice = i;
                CJSplash.this.loadSuccessType = str;
                CJSplash.this.loadKey = str2;
            }
            if (CJSplash.this.biddingLoadSize <= 0) {
                CJSplash.this.tempListener.onLoad();
            } else {
                CJSplash.this.handlerSort.post(CJSplash.this.runBiddingSort);
            }
        }

        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onShow(int i) {
            if (i == 9) {
                CJSplash.this.adType = Common.sigStr;
                return;
            }
            if (i == 13) {
                CJSplash.this.adType = Common.csjStr;
                return;
            }
            if (i == 16) {
                CJSplash.this.adType = "gdt";
                return;
            }
            if (i == 19) {
                CJSplash.this.adType = "ks";
            } else if (i == 21) {
                CJSplash.this.adType = Common.bdStr;
            } else {
                if (i != 27) {
                    return;
                }
                CJSplash.this.adType = "as";
            }
        }
    };

    private void addLoadSize(boolean z) {
        if (z) {
            biddingLoadSizeAdd();
        } else {
            fallsLoadSizeAdd();
        }
    }

    private void biddingLoadSizeAdd() {
        this.biddingLoadSize++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void biddingLoadSizeCut() {
        this.biddingLoadSize--;
    }

    private void clearMemory(String str) {
        clearMemory(this.fallsData, str);
        clearMemory(this.biddingData, str);
    }

    private void fallsLoadSizeAdd() {
        this.fallsLoadSize++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fallsLoadSizeCut() {
        this.fallsLoadSize--;
    }

    private void loadBD(final String str, final int i, final String str2, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJSplash.27
            @Override // java.lang.Runnable
            public void run() {
                CJSplash.this.bdSDKMap.put(str, new BDSDK().setIsBidding(z));
                ((BDSDK) CJSplash.this.bdSDKMap.get(str)).setDeduct(CJSplash.this.mId).setIsContendAppKey(str2).setPriceCpm(i).loadSplash(CJSplash.this.context, CJSplash.this.cjPosId, CJSplash.this.requestId, str, CJSplash.this.width, CJSplash.this.height, CJSplash.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadBZ(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJSplash.24
            @Override // java.lang.Runnable
            public void run() {
                CJSplash.this.beiZiSdkMap.put(str, new BeiZiSdk().setIsBidding(z));
                ((BeiZiSdk) CJSplash.this.beiZiSdkMap.get(str)).setDeduct(CJSplash.this.mId).setPriceCpm(i).loadSplash(CJSplash.this.context, CJSplash.this.cjPosId, CJSplash.this.requestId, str, CJSplash.this.width, CJSplash.this.height, CJSplash.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadFW(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJSplash.17
            @Override // java.lang.Runnable
            public void run() {
                CJSplash.this.fwSDKMap.put(str, new FWSDK().setIsBidding(z));
                ((FWSDK) CJSplash.this.fwSDKMap.get(str)).setDeduct(CJSplash.this.mId).setPriceCpm(i).loadSplash(CJSplash.this.context, CJSplash.this.cjPosId, CJSplash.this.requestId, str, CJSplash.this.width, CJSplash.this.height, CJSplash.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadHW(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJSplash.20
            @Override // java.lang.Runnable
            public void run() {
                CJSplash.this.hwSDKMap.put(str, new HWSDK().setIsBidding(z));
                ((HWSDK) CJSplash.this.hwSDKMap.get(str)).setDeduct(CJSplash.this.mId).setPriceCpm(i).loadSplash(CJSplash.this.context, CJSplash.this.cjPosId, str, CJSplash.this.requestId, CJSplash.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadHX(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJSplash.18
            @Override // java.lang.Runnable
            public void run() {
                CJSplash.this.hxSDKMap.put(str, new HuiXSDK().setIsBidding(z));
                ((HuiXSDK) CJSplash.this.hxSDKMap.get(str)).setDeduct(CJSplash.this.mId).setPriceCpm(i).loadSplash(CJSplash.this.context, CJSplash.this.cjPosId, CJSplash.this.requestId, str, CJSplash.this.width, CJSplash.this.height, CJSplash.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadJD(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJSplash.16
            @Override // java.lang.Runnable
            public void run() {
                CJSplash.this.jdSDKMap.put(str, new JDSDK().setIsBidding(z));
                ((JDSDK) CJSplash.this.jdSDKMap.get(str)).setDeduct(CJSplash.this.mId).setPriceCpm(i).loadSplash(CJSplash.this.context, CJSplash.this.cjPosId, CJSplash.this.requestId, str, CJSplash.this.width, CJSplash.this.height, CJSplash.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadJT(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJSplash.15
            @Override // java.lang.Runnable
            public void run() {
                CJSplash.this.jtSDKMap.put(str, new JTSDK().setIsBidding(z));
                ((JTSDK) CJSplash.this.jtSDKMap.get(str)).setDeduct(CJSplash.this.mId).setPriceCpm(i).loadSplash(CJSplash.this.context, CJSplash.this.cjPosId, str, CJSplash.this.requestId, CJSplash.this.width, CJSplash.this.height, CJSplash.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadJY(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJSplash.21
            @Override // java.lang.Runnable
            public void run() {
                CJSplash.this.jySDKMap.put(str, new JYSDK().setIsBidding(z));
                ((JYSDK) CJSplash.this.jySDKMap.get(str)).setDeduct(CJSplash.this.mId).setPriceCpm(i).loadSplash(CJSplash.this.context, CJSplash.this.cjPosId, CJSplash.this.requestId, str, CJSplash.this.width, CJSplash.this.height, CJSplash.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadKS(final String str, final String str2, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJSplash.29
            @Override // java.lang.Runnable
            public void run() {
                CJSplash.this.ksSDKMap.put(str, new KSSDK().setIsBidding(z));
                ((KSSDK) CJSplash.this.ksSDKMap.get(str)).setDeduct(CJSplash.this.mId).settAppKeyTemp(str2).setPriceCpm(i).loadSplash(CJSplash.this.context, CJSplash.this.cjPosId, CJSplash.this.requestId, str, CJSplash.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadQM(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJSplash.25
            @Override // java.lang.Runnable
            public void run() {
                CJSplash.this.quMengSDKMap.put(str, new QuMengSDK().setIsBidding(z));
                ((QuMengSDK) CJSplash.this.quMengSDKMap.get(str)).setDeduct(CJSplash.this.mId).setPriceCpm(i).loadSplash(CJSplash.this.context, CJSplash.this.cjPosId, str, CJSplash.this.requestId, CJSplash.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadQQ(final String str, final String str2, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJSplash.31
            @Override // java.lang.Runnable
            public void run() {
                int i2;
                CJSplash.this.tencentSDKMap.put(str, new TencentSDK().setIsBidding(z));
                ((TencentSDK) CJSplash.this.tencentSDKMap.get(str)).setDeduct(CJSplash.this.mId).setPriceCpm(i);
                String str3 = str2;
                if (str3 == null || str3.equals("") || !str2.startsWith("native_")) {
                    ((TencentSDK) CJSplash.this.tencentSDKMap.get(str)).loadSplash(CJSplash.this.context, CJSplash.this.cjPosId, str, CJSplash.this.requestId, CJSplash.this.tempListener, newLoadItemListener);
                    return;
                }
                try {
                    i2 = Integer.parseInt(str2.substring(7));
                } catch (Exception unused) {
                    i2 = 0;
                }
                int iNextInt = new Random().nextInt(100) + 1;
                LogUtils.logV("splash-native-gdt", "bili:" + iNextInt);
                if (iNextInt <= i2) {
                    LogUtils.logV("splash-native-gdt", "iscloseclick=true");
                    ((TencentSDK) CJSplash.this.tencentSDKMap.get(str)).setIsCloseClick(true);
                }
                ((TencentSDK) CJSplash.this.tencentSDKMap.get(str)).loadSplashRender(CJSplash.this.context, CJSplash.this.cjPosId, str, CJSplash.this.requestId, CJSplash.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadQX(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJSplash.12
            @Override // java.lang.Runnable
            public void run() {
                CJSplash.this.qxSDKMap.put(str, new QXSDK().setIsBidding(z));
                ((QXSDK) CJSplash.this.qxSDKMap.get(str)).setDeduct(CJSplash.this.mId).setPriceCpm(i).loadSplash(CJSplash.this.context, CJSplash.this.cjPosId, CJSplash.this.requestId, str, CJSplash.this.width, CJSplash.this.height, CJSplash.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadSIG(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJSplash.28
            @Override // java.lang.Runnable
            public void run() {
                CJSplash.this.sigMobSDKMap.put(str, new SigMobSDK().setIsBidding(z));
                ((SigMobSDK) CJSplash.this.sigMobSDKMap.get(str)).setDeduct(CJSplash.this.mId).setPriceCpm(i).loadSplash(CJSplash.this.context, CJSplash.this.cjPosId, CJSplash.this.requestId, str, CJSplash.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadTB(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJSplash.14
            @Override // java.lang.Runnable
            public void run() {
                CJSplash.this.tbSDKMap.put(str, new TBSDK().setIsBidding(z));
                ((TBSDK) CJSplash.this.tbSDKMap.get(str)).setDeduct(CJSplash.this.mId).setPriceCpm(i).loadSplash(CJSplash.this.context, CJSplash.this.cjPosId, str, CJSplash.this.requestId, CJSplash.this.width, CJSplash.this.height, CJSplash.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadTK(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJSplash.23
            @Override // java.lang.Runnable
            public void run() {
                CJSplash.this.tkSdkMap.put(str, new TaKuSDK().setIsBidding(z));
                ((TaKuSDK) CJSplash.this.tkSdkMap.get(str)).setDeduct(CJSplash.this.mId).setPriceCpm(i).loadSplash(CJSplash.this.context, CJSplash.this.cjPosId, CJSplash.this.requestId, str, CJSplash.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadTT(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJSplash.30
            @Override // java.lang.Runnable
            public void run() {
                CJSplash.this.ttSDKMap.put(str, new TTSDK().setIsBidding(z));
                ((TTSDK) CJSplash.this.ttSDKMap.get(str)).setDeduct(CJSplash.this.mId).setPriceCpm(i).loadSplash(CJSplash.this.context, CJSplash.this.cjPosId, CJSplash.this.requestId, str, CJSplash.this.width, CJSplash.this.height, CJSplash.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadWM(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJSplash.19
            @Override // java.lang.Runnable
            public void run() {
                CJSplash.this.wmSDKMap.put(str, new WangMSDK().setIsBidding(z));
                ((WangMSDK) CJSplash.this.wmSDKMap.get(str)).setCountDownTime(CJSplash.this.countDownTime).setDeduct(CJSplash.this.mId).setPriceCpm(i).loadSplash(CJSplash.this.context, CJSplash.this.cjPosId, str, CJSplash.this.requestId, CJSplash.this.width, CJSplash.this.height, CJSplash.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadZF(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJSplash.13
            @Override // java.lang.Runnable
            public void run() {
                CJSplash.this.zfSDKMap.put(str, new ZFSDK().setIsBidding(z));
                ((ZFSDK) CJSplash.this.zfSDKMap.get(str)).setDeduct(CJSplash.this.mId).setPriceCpm(i).loadSplash(CJSplash.this.context, CJSplash.this.cjPosId, CJSplash.this.requestId, str, CJSplash.this.width, CJSplash.this.height, CJSplash.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadZY(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJSplash.22
            @Override // java.lang.Runnable
            public void run() {
                CJSplash.this.octopusSDKMap.put(str, new OctopusSDK().setIsBidding(z));
                ((OctopusSDK) CJSplash.this.octopusSDKMap.get(str)).setCountDownTime(CJSplash.this.countDownTime).setDeduct(CJSplash.this.mId).setPriceCpm(i).loadSplash(CJSplash.this.context, CJSplash.this.cjPosId, str, CJSplash.this.requestId, CJSplash.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void showSupply(int i, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(false);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJSplash.26
            @Override // java.lang.Runnable
            public void run() {
                CJSplash.this.supplySDK = new SupplySDK();
                CJSplash.this.supplySDK.loadSplash(CJSplash.this.context, CJSplash.this.cjPosId, CJSplash.this.requestId, CJSplash.this.tempListener, newLoadItemListener);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x05b2, code lost:
    
        if (r17.fallsLoadSize <= 0) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x05b5, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x05b6, code lost:
    
        r0 = r17.full_padding;
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x05b8, code lost:
    
        if (r0 < 1) goto L236;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x05bc, code lost:
    
        if (r17.isShowPadding != false) goto L236;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x05be, code lost:
    
        r17.isShowPadding = true;
        showSupply(r0, r17.ensureLoadItemListener);
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x05c6, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x05c9, code lost:
    
        if (r17.loadPrice >= 0) goto L242;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x05cb, code lost:
    
        if (r0 >= 1) goto L242;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x05d1, code lost:
    
        if (r17.fallsIndex < r17.fallsDataSize) goto L242;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x05d3, code lost:
    
        r17.code = "CJ-10004";
        r17.errMsg = "广告填充失败，请稍后尝试~";
        p007cj.mobile.utils.Common.handlerCommon.post(r17.runFallsError);
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x05e4, code lost:
    
        return;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:96:0x019d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void sort(JSONArray jSONArray, int i, int i2) {
        if (this.context == null) {
            this.code = "CJ-10006";
            this.errMsg = "Context为null";
            Common.handlerCommon.post(this.runFallsError);
            return;
        }
        int i3 = i2;
        int i4 = i;
        while (true) {
            byte b = 1;
            if (i4 < i + i3 && this.fallsDataSize - 1 >= i4) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i4);
                int i5 = i4 + 1;
                this.fallsIndex = i5;
                String strOptString = jSONObjectOptJSONObject.optString("plat");
                int iOptInt = jSONObjectOptJSONObject.optInt(AtomString.ATOM_EXT_sort);
                String strOptString2 = jSONObjectOptJSONObject.optString("id");
                if (strOptString != null && strOptString.indexOf("-") > 0) {
                    strOptString = strOptString.substring(0, strOptString.indexOf("-"));
                }
                int i6 = this.mId;
                if ((i6 != 0 ? (int) ((((double) iOptInt) * (10000.0d - ((double) i6))) / 10000.0d) : iOptInt) < this.loadPrice) {
                    LogUtils.logV(MediationConstant.RIT_TYPE_SPLASH, "已有更高价格：" + strOptString + "-" + strOptString2);
                    this.fallsDataSize = this.fallsIndex - 1;
                    if (i4 == i) {
                        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJSplash.11
                            @Override // java.lang.Runnable
                            public void run() {
                                CJSplash.this.tempListener.onLoad();
                            }
                        });
                    }
                    return;
                }
                String strOptString3 = jSONObjectOptJSONObject.optString("token");
                switch (strOptString.hashCode()) {
                    case 3122:
                        b = !strOptString.equals("as") ? (byte) -1 : (byte) 7;
                        break;
                    case 3138:
                        if (strOptString.equals(Common.bdStr)) {
                            b = 5;
                            break;
                        }
                        break;
                    case 3281:
                        if (strOptString.equals(Common.fwStr)) {
                            b = 14;
                            break;
                        }
                        break;
                    case 3302:
                        if (strOptString.equals(Common.GroM)) {
                            break;
                        }
                        break;
                    case 3343:
                        if (strOptString.equals(Common.hwStr)) {
                            b = 11;
                            break;
                        }
                        break;
                    case 3344:
                        if (strOptString.equals(Common.hxStr)) {
                            b = 13;
                            break;
                        }
                        break;
                    case 3386:
                        if (strOptString.equals(Common.jdStr)) {
                            b = 15;
                            break;
                        }
                        break;
                    case 3402:
                        if (strOptString.equals(Common.jtStr)) {
                            b = 16;
                            break;
                        }
                        break;
                    case 3407:
                        if (strOptString.equals(Common.jyStr)) {
                            b = 10;
                            break;
                        }
                        break;
                    case 3432:
                        if (strOptString.equals("ks")) {
                            b = 3;
                            break;
                        }
                        break;
                    case 3612:
                        if (strOptString.equals(Common.qumengStr)) {
                            b = 6;
                            break;
                        }
                        break;
                    case 3623:
                        if (strOptString.equals(Common.qxStr)) {
                            b = 19;
                            break;
                        }
                        break;
                    case 3694:
                        if (strOptString.equals(Common.tbStr)) {
                            b = 17;
                            break;
                        }
                        break;
                    case 3703:
                        if (strOptString.equals(Common.tkStr)) {
                            b = 8;
                            break;
                        }
                        break;
                    case 3798:
                        if (strOptString.equals(Common.wmStr)) {
                            b = 12;
                            break;
                        }
                        break;
                    case 3884:
                        if (strOptString.equals(Common.zfStr)) {
                            b = 18;
                            break;
                        }
                        break;
                    case 3903:
                        if (strOptString.equals(Common.octopusStr)) {
                            b = 9;
                            break;
                        }
                        break;
                    case 98810:
                        if (strOptString.equals(Common.csjStr)) {
                            b = 2;
                            break;
                        }
                        break;
                    case 102199:
                        if (strOptString.equals("gdt")) {
                            b = 0;
                            break;
                        }
                        break;
                    case 113873:
                        if (strOptString.equals(Common.sigStr)) {
                            b = 4;
                            break;
                        }
                        break;
                    default:
                        break;
                }
                switch (b) {
                    case 0:
                        if (this.loadNoSim == 0 && Common.isHasSim == 0) {
                            i3++;
                            LogUtils.logV("splash----" + strOptString, "无手机卡，跳过");
                        } else if (!TextUtils.isEmpty(strOptString2) && Common.isLoadGDT) {
                            loadQQ(strOptString2.trim(), strOptString3, iOptInt, false, this.ensureLoadItemListener);
                        } else {
                            i3++;
                            LogUtils.logV("splash----" + strOptString, "未初始化，跳过");
                        }
                        break;
                    case 1:
                    case 2:
                        if (!TextUtils.isEmpty(strOptString2) && (Common.isLoadCSJ || Common.isLoadGM)) {
                            loadTT(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                        } else {
                            i3++;
                            LogUtils.logV("splash----" + strOptString, "未初始化，跳过");
                        }
                        break;
                    case 3:
                        if (!TextUtils.isEmpty(strOptString2) && Common.isLoadKS) {
                            loadKS(strOptString2.trim(), strOptString3, iOptInt, false, this.ensureLoadItemListener);
                        } else {
                            i3++;
                            LogUtils.logV("splash----" + strOptString, "未初始化，跳过");
                        }
                        break;
                    case 4:
                        if (!TextUtils.isEmpty(strOptString2) && Common.isLoadSIG) {
                            loadSIG(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                        } else {
                            i3++;
                            LogUtils.logV("splash----" + strOptString, "未初始化，跳过");
                        }
                        break;
                    case 5:
                        if (!TextUtils.isEmpty(strOptString2) && Common.isLoadBD) {
                            loadBD(strOptString2.trim(), iOptInt, strOptString3, false, this.ensureLoadItemListener);
                        } else {
                            i3++;
                            LogUtils.logV("splash----" + strOptString, "未初始化，跳过");
                        }
                        break;
                    case 6:
                        if (!TextUtils.isEmpty(strOptString2) && Common.isLoadQM) {
                            loadQM(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                        } else {
                            i3++;
                            LogUtils.logV("splash----" + strOptString, "未初始化，跳过");
                        }
                        break;
                    case 7:
                        if (!TextUtils.isEmpty(strOptString2) && Common.isLoadBZ) {
                            loadBZ(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                        } else {
                            i3++;
                            LogUtils.logV("splash----" + strOptString, "未初始化，跳过");
                        }
                        break;
                    case 8:
                        if (!TextUtils.isEmpty(strOptString2) && Common.isLoadTK) {
                            loadTK(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                        } else {
                            i3++;
                            LogUtils.logV("splash----" + strOptString, "未初始化，跳过");
                        }
                        break;
                    case 9:
                        if (!TextUtils.isEmpty(strOptString2) && Common.isLoadZY) {
                            loadZY(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                        } else {
                            i3++;
                            LogUtils.logV("splash----" + strOptString, "未初始化，跳过");
                        }
                        break;
                    case 10:
                        if (!TextUtils.isEmpty(strOptString2) && Common.isLoadJY) {
                            loadJY(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                        } else {
                            i3++;
                            LogUtils.logV("splash----" + strOptString, "未初始化，跳过");
                        }
                        break;
                    case 11:
                        if (!TextUtils.isEmpty(strOptString2) && Common.isLoadHW) {
                            loadHW(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                        } else {
                            i3++;
                            LogUtils.logV("splash----" + strOptString, "未初始化，跳过");
                        }
                        break;
                    case 12:
                        if (!TextUtils.isEmpty(strOptString2) && Common.isLoadWM) {
                            loadWM(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                        } else {
                            i3++;
                            LogUtils.logV("splash----" + strOptString, "未初始化，跳过");
                        }
                        break;
                    case 13:
                        if (!TextUtils.isEmpty(strOptString2) && Common.isLoadHX) {
                            loadHX(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                        } else {
                            i3++;
                            LogUtils.logV("splash----" + strOptString, "未初始化，跳过");
                        }
                        break;
                    case 14:
                        if (!TextUtils.isEmpty(strOptString2) && Common.isLoadFW) {
                            loadFW(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                        } else {
                            i3++;
                            LogUtils.logV("splash----" + strOptString, "未初始化，跳过");
                        }
                        break;
                    case 15:
                        if (!TextUtils.isEmpty(strOptString2) && Common.isLoadJD) {
                            loadJD(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                        } else {
                            i3++;
                            LogUtils.logV("splash----" + strOptString, "未初始化，跳过");
                        }
                        break;
                    case 16:
                        if (!TextUtils.isEmpty(strOptString2) && Common.isLoadJT) {
                            loadJT(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                        } else {
                            i3++;
                            LogUtils.logV("splash----" + strOptString, "未初始化，跳过");
                        }
                        break;
                    case 17:
                        if (!TextUtils.isEmpty(strOptString2) && Common.isLoadTB) {
                            loadTB(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                        } else {
                            i3++;
                            LogUtils.logV("splash----" + strOptString, "未初始化，跳过");
                        }
                        break;
                    case 18:
                        if (!TextUtils.isEmpty(strOptString2) && Common.isLoadZF) {
                            loadZF(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                        } else {
                            i3++;
                            LogUtils.logV("splash----" + strOptString, "未初始化，跳过");
                        }
                        break;
                    case 19:
                        if (!TextUtils.isEmpty(strOptString2) && Common.isLoadQX) {
                            loadQX(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                        } else {
                            i3++;
                            LogUtils.logV("splash----" + strOptString, "未初始化，跳过");
                        }
                        break;
                    default:
                        i3++;
                        LogUtils.logV("splash----" + strOptString, "未匹配的广告源类型");
                        break;
                }
                if (this.fallsLoadSize >= this.parallelNum) {
                    return;
                } else {
                    i4 = i5;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sortBidding(JSONArray jSONArray, int i) {
        String strOptString;
        int iOptInt;
        String strOptString2;
        String strOptString3;
        if (this.context == null) {
            this.code = "CJ-10006";
            this.errMsg = "Context为null";
            Common.handlerCommon.post(this.runBiddingError);
            return;
        }
        while (i < this.biddingDataSize) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            i++;
            this.biddingIndex = i;
            strOptString = jSONObjectOptJSONObject.optString("plat");
            iOptInt = jSONObjectOptJSONObject.optInt(AtomString.ATOM_EXT_sort);
            strOptString2 = jSONObjectOptJSONObject.optString("id");
            if (strOptString != null && strOptString.indexOf("-") > 0) {
                strOptString = strOptString.substring(0, strOptString.indexOf("-"));
            }
            strOptString3 = jSONObjectOptJSONObject.optString("token");
            strOptString.hashCode();
            switch (strOptString) {
                case "as":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadBZ) {
                        LogUtils.logV("splash----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadBZ(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "bd":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadBD) {
                        LogUtils.logV("splash----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadBD(strOptString2.trim(), iOptInt, strOptString3, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "fw":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadFW) {
                        LogUtils.logV("splash----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadFW(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "gm":
                case "csj":
                    if (TextUtils.isEmpty(strOptString2) || (!Common.isLoadCSJ && !Common.isLoadGM)) {
                        LogUtils.logV("splash----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadTT(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "hx":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadHX) {
                        LogUtils.logV("splash----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadHX(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "jd":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadJD) {
                        LogUtils.logV("splash----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadJD(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "jt":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadJT) {
                        LogUtils.logV("splash----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadJT(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "jy":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadJY) {
                        LogUtils.logV("splash----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadJY(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "ks":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadKS) {
                        LogUtils.logV("splash----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadKS(strOptString2.trim(), strOptString3, iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "qm":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadQM) {
                        LogUtils.logV("splash----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadQM(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "qx":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadQX) {
                        LogUtils.logV("splash----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadQX(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "tb":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadTB) {
                        LogUtils.logV("splash----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadTB(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "tk":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadTK) {
                        LogUtils.logV("splash----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadTK(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "wm":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadWM) {
                        LogUtils.logV("splash----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadWM(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "zf":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadZF) {
                        LogUtils.logV("splash----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadZF(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "zy":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadZY) {
                        LogUtils.logV("splash----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadZY(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "gdt":
                    if (this.loadNoSim != 0 || Common.isHasSim != 0) {
                        if (!TextUtils.isEmpty(strOptString2) && Common.isLoadGDT) {
                            loadQQ(strOptString2.trim(), strOptString3, iOptInt, true, this.biddingLoadItemListener);
                        } else {
                            LogUtils.logV("splash----" + strOptString, "未初始化，跳过");
                        }
                        break;
                    } else {
                        LogUtils.logV("splash----" + strOptString, "无手机卡，跳过");
                        break;
                    }
                    break;
                case "sig":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadSIG) {
                        LogUtils.logV("splash----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadSIG(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                default:
                    LogUtils.logV("splash----" + strOptString, "不在正规渠道内，请联系广告商且提供log日志");
                    break;
            }
        }
        if (this.biddingLoadSize <= 0 && this.loadPrice < 0) {
            this.code = "CJ-10004";
            this.errMsg = "广告填充失败，请稍后尝试~";
            Common.handlerCommon.post(this.runBiddingError);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toJson(String str, String str2) {
        if (!Common.isInit) {
            this.code = "CJ-10005";
            this.errMsg = "请检查初始化是否成功";
            Common.handlerCommon.post(this.runFallsError);
            Common.handlerCommon.post(this.runBiddingError);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("code");
            String strOptString = jSONObject.optString("message");
            if (iOptInt != 1) {
                LogUtils.logV("http-code", iOptInt + "--" + strOptString);
                StringBuilder sb = new StringBuilder();
                sb.append("CJ-");
                sb.append(iOptInt);
                this.code = sb.toString();
                this.errMsg = strOptString;
                Common.handlerCommon.post(this.runFallsError);
                Common.handlerCommon.post(this.runBiddingError);
                return;
            }
            this.fallsData = jSONObject.optJSONArray("data");
            this.biddingData = jSONObject.optJSONArray(C4875g.f14994i);
            if (str2.equals("")) {
                this.requestId = jSONObject.optString("rId");
            } else {
                this.requestId = str2;
            }
            int iOptInt2 = jSONObject.optInt("con");
            this.parallelNum = iOptInt2;
            if (iOptInt2 < 1) {
                this.parallelNum = 6;
            }
            this.full_padding = jSONObject.optInt("fp");
            this.loadNoSim = jSONObject.optInt("lns");
            this.mId = jSONObject.optInt("mId");
            int iOptInt3 = jSONObject.optInt(MUSEvent.ON_LOAD);
            this.timeOut = iOptInt3;
            if (iOptInt3 < 100) {
                this.timeOut = 5000;
            }
            JSONArray jSONArray = this.fallsData;
            int length = 0;
            this.fallsDataSize = jSONArray == null ? 0 : jSONArray.length();
            JSONArray jSONArray2 = this.biddingData;
            if (jSONArray2 != null) {
                length = jSONArray2.length();
            }
            this.biddingDataSize = length;
            LogUtils.logI("splash-http", this.requestId + "-" + this.parallelNum);
            if (Common.initState == 1) {
                LogUtils.logV(MediationConstant.RIT_TYPE_SPLASH, "waitInit");
                this.handlerSort.postDelayed(this.runSortFirst, 200L);
            } else {
                this.handlerSort.post(this.runFallsSort);
                this.handlerSort.post(this.runBiddingSort);
            }
        } catch (Exception unused) {
            this.code = "CJ-10002";
            this.errMsg = "数据解析失败";
            Common.handlerCommon.post(this.runFallsError);
            Common.handlerCommon.post(this.runBiddingError);
        }
    }

    public void biddingResult() {
        if (this.isBiddingResult) {
            return;
        }
        this.isBiddingResult = true;
        int i = this.loadPrice;
        int i2 = this.secondPrice;
        int i3 = this.mId;
        if (i3 != 0) {
            double d = (10000.0d - ((double) i3)) / 10000.0d;
            i = (int) (((double) i) / d);
            i2 = (int) (((double) i2) / d);
        }
        Common.setLastAdInfo(this.context, this.cjPosId, this.loadSuccessType, i);
        HttpUtils.sendHttpTask(this.context, this.cjPosId, this.mId, this.requestId, System.currentTimeMillis() - this.startTime);
        LogUtils.logV(MediationConstant.RIT_TYPE_SPLASH, "sendTask");
        for (Map.Entry<String, TencentSDK> entry : this.tencentSDKMap.entrySet()) {
            TencentSDK value = entry.getValue();
            if (entry.getKey().equals(this.loadKey)) {
                value.biddingSuccess(i2);
            } else {
                value.biddingFail(i, this.loadIsBidding, this.loadSuccessType);
            }
        }
        for (Map.Entry<String, KSSDK> entry2 : this.ksSDKMap.entrySet()) {
            KSSDK value2 = entry2.getValue();
            if (entry2.getKey().equals(this.loadKey)) {
                value2.biddingSuccess(i2);
            } else {
                value2.biddingFail(i, this.loadSuccessType);
            }
        }
        for (Map.Entry<String, SigMobSDK> entry3 : this.sigMobSDKMap.entrySet()) {
            SigMobSDK value3 = entry3.getValue();
            if (entry3.getKey().equals(this.loadKey)) {
                value3.biddingSuccess(i2);
            } else {
                value3.biddingFail(i, this.loadSuccessType);
            }
        }
        for (Map.Entry<String, BDSDK> entry4 : this.bdSDKMap.entrySet()) {
            if (entry4.getKey().equals(this.loadKey)) {
                entry4.getValue().biddingSuccess(i2);
            } else {
                entry4.getValue().biddingFail(i);
            }
        }
        for (Map.Entry<String, QuMengSDK> entry5 : this.quMengSDKMap.entrySet()) {
            if (entry5.getKey().equals(this.loadKey)) {
                entry5.getValue().biddingSuccess(i2);
            } else {
                entry5.getValue().biddingFail(i, this.loadSuccessType);
            }
        }
        for (Map.Entry<String, OctopusSDK> entry6 : this.octopusSDKMap.entrySet()) {
            if (entry6.getKey().equals(this.loadKey)) {
                entry6.getValue().biddingSuccess(i2);
            } else {
                entry6.getValue().biddingFail(i, this.loadSuccessType);
            }
        }
        for (Map.Entry<String, WangMSDK> entry7 : this.wmSDKMap.entrySet()) {
            if (entry7.getKey().equals(this.loadKey)) {
                entry7.getValue().biddingSuccess();
            }
        }
        for (Map.Entry<String, HuiXSDK> entry8 : this.hxSDKMap.entrySet()) {
            if (entry8.getKey().equals(this.loadKey)) {
                entry8.getValue().biddingSuccess(i);
            } else {
                entry8.getValue().biddingFail(i, this.loadSuccessType);
            }
        }
        for (Map.Entry<String, FWSDK> entry9 : this.fwSDKMap.entrySet()) {
            if (entry9.getKey().equals(this.loadKey)) {
                entry9.getValue().biddingSuccess(i, i2);
            } else {
                entry9.getValue().biddingFail(i);
            }
        }
    }

    public void destroy() {
        this.loadSuccessType = "destroy";
        this.loadKey = "";
        this.context = null;
        Iterator<Map.Entry<String, TencentSDK>> it = this.tencentSDKMap.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().destroySplash();
        }
        Iterator<Map.Entry<String, TTSDK>> it2 = this.ttSDKMap.entrySet().iterator();
        while (it2.hasNext()) {
            it2.next().getValue().destroySplash();
        }
        Iterator<Map.Entry<String, KSSDK>> it3 = this.ksSDKMap.entrySet().iterator();
        while (it3.hasNext()) {
            it3.next().getValue().destroySplash();
        }
        Iterator<Map.Entry<String, SigMobSDK>> it4 = this.sigMobSDKMap.entrySet().iterator();
        while (it4.hasNext()) {
            it4.next().getValue().destroySplash();
        }
        Iterator<Map.Entry<String, BDSDK>> it5 = this.bdSDKMap.entrySet().iterator();
        while (it5.hasNext()) {
            it5.next().getValue().destroySplash();
        }
        Iterator<Map.Entry<String, QuMengSDK>> it6 = this.quMengSDKMap.entrySet().iterator();
        while (it6.hasNext()) {
            it6.next().getValue().destroy();
        }
        Iterator<Map.Entry<String, OctopusSDK>> it7 = this.octopusSDKMap.entrySet().iterator();
        while (it7.hasNext()) {
            it7.next().getValue().destroySplash();
        }
        Iterator<Map.Entry<String, HWSDK>> it8 = this.hwSDKMap.entrySet().iterator();
        while (it8.hasNext()) {
            it8.next().getValue().destroySplash();
        }
        Iterator<Map.Entry<String, WangMSDK>> it9 = this.wmSDKMap.entrySet().iterator();
        while (it9.hasNext()) {
            it9.next().getValue().destroySplash();
        }
        Iterator<Map.Entry<String, HuiXSDK>> it10 = this.hxSDKMap.entrySet().iterator();
        while (it10.hasNext()) {
            it10.next().getValue().destroySplash();
        }
        Iterator<Map.Entry<String, FWSDK>> it11 = this.fwSDKMap.entrySet().iterator();
        while (it11.hasNext()) {
            it11.next().getValue().destroySplash();
        }
        Iterator<Map.Entry<String, JTSDK>> it12 = this.jtSDKMap.entrySet().iterator();
        while (it12.hasNext()) {
            it12.next().getValue().destroySplash();
        }
        Iterator<Map.Entry<String, ZFSDK>> it13 = this.zfSDKMap.entrySet().iterator();
        while (it13.hasNext()) {
            it13.next().getValue().destroySplash();
        }
        Iterator<Map.Entry<String, QXSDK>> it14 = this.qxSDKMap.entrySet().iterator();
        while (it14.hasNext()) {
            it14.next().getValue().destroySplash();
        }
        this.hwSDKMap.clear();
        this.tencentSDKMap.clear();
        this.ttSDKMap.clear();
        this.ksSDKMap.clear();
        this.sigMobSDKMap.clear();
        this.bdSDKMap.clear();
        this.quMengSDKMap.clear();
        this.octopusSDKMap.clear();
        this.wmSDKMap.clear();
        this.hxSDKMap.clear();
        this.fwSDKMap.clear();
        this.jtSDKMap.clear();
        this.zfSDKMap.clear();
        this.qxSDKMap.clear();
    }

    public String getAdType() {
        return this.adType;
    }

    public String getDesc() {
        return this.desc;
    }

    public int getEcpm() {
        if (this.mId == 0) {
            return 0;
        }
        return this.loadPrice;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public String getResId() {
        return this.resId;
    }

    public int getShakeAngle() {
        return this.shakeAngle;
    }

    public int getShakeTime() {
        return this.shakeTime;
    }

    public int getShakeVelocity() {
        return this.shakeVelocity;
    }

    public String getTitle() {
        return this.title;
    }

    public void initData() {
        this.mId = 0;
        this.loadKey = "";
        this.loadSuccessType = "";
        this.requestId = "";
        this.adType = "";
        this.secondType = "";
        this.secondLoadKey = "";
        this.secondPrice = -1;
        this.biddingDataSize = 0;
        this.fallsDataSize = 0;
        this.loadIsBidding = false;
        this.secondIsBidding = false;
        this.isShowPadding = false;
        this.fallsIndex = 0;
        this.fallsLoadSize = 0;
        this.biddingLoadSize = 0;
        this.isBiddingResult = false;
        this.isBiddingError = false;
        this.isFallsError = false;
        this.loadPrice = -1;
        this.biddingIndex = 0;
        this.isOnLoad = false;
        this.isTimeOut = false;
        Common.ThreadFallsStart();
        this.handlerSort = new Handler(Common.threadFallsSort.getLooper());
    }

    public boolean isValid() {
        String str = this.loadSuccessType;
        return (str == null || str.equals("") || this.loadSuccessType.equals("destroy")) ? false : true;
    }

    public void loadAd(final Context context, String str, int i, int i2, CJSplashListener cJSplashListener) {
        this.context = context;
        this.cjPosId = str;
        this.listener = cJSplashListener;
        this.width = i;
        this.height = i2;
        initData();
        this.startTime = System.currentTimeMillis();
        LogUtils.logI("开始调用Splash", str);
        LogUtils.logI("Splash", "width:" + i + "-height:" + i2);
        StringBuilder sb = new StringBuilder();
        sb.append("ad");
        sb.append(this.cjPosId);
        final String string = SPUtils.getString(context, sb.toString());
        if (!string.equals("")) {
            toJson(string, "");
        }
        Common.handlerCommon.removeCallbacks(this.runTimeOut);
        Common.handlerCommon.postDelayed(this.runTimeOut, this.timeOut);
        HashMap map = new HashMap();
        map.put("appKey", Common.appKey);
        map.put("advertId", str);
        HttpUtils.httpPost(context, HttpCommon.Http_getAd, map, new HttpCallback() { // from class: cj.mobile.CJSplash.2
            @Override // p007cj.mobile.utils.HttpCallback
            public void onError(IOException iOException) {
                if (string.equals("")) {
                    CJSplash.this.code = "CJ-10001";
                    CJSplash.this.errMsg = "网络状态较差，请稍后重试~";
                    Common.handlerCommon.post(CJSplash.this.runFallsError);
                    Common.handlerCommon.post(CJSplash.this.runBiddingError);
                }
            }

            @Override // p007cj.mobile.utils.HttpCallback
            public void onSuccess(String str2) {
                if (string.equals("")) {
                    CJSplash.this.toJson(str2, Common.createRequestId());
                }
                SPUtils.putString(context, "ad" + CJSplash.this.cjPosId, str2);
            }
        });
    }

    public CJSplash setCountDownTime(int i) {
        if (i < 3) {
            this.countDownTime = 3;
        } else if (i > 6) {
            this.countDownTime = 6;
        } else {
            this.countDownTime = i;
        }
        return this;
    }

    public void setListener(CJSplashListener cJSplashListener) {
        this.listener = cJSplashListener;
    }

    public void showAd(Activity activity, ViewGroup viewGroup) {
        if (this.loadSuccessType.equals("destroy")) {
            return;
        }
        viewGroup.setVisibility(0);
        biddingResult();
        LogUtils.logV("splash-show", this.loadSuccessType + "-" + this.loadKey);
        String str = this.loadSuccessType;
        if (str == null || str.equals("")) {
            this.tempListener.onError("CJ-10007", "请先确认load成功，再进行展示");
            return;
        }
        String str2 = this.loadSuccessType;
        str2.hashCode();
        switch (str2) {
            case "as":
                this.beiZiSdkMap.get(this.loadKey).showSplash(viewGroup);
                break;
            case "bd":
                this.bdSDKMap.get(this.loadKey).showSplash(viewGroup);
                break;
            case "fw":
                this.fwSDKMap.get(this.loadKey).showSplash(viewGroup);
                break;
            case "gm":
            case "csj":
                this.ttSDKMap.get(this.loadKey).showSplash(viewGroup);
                break;
            case "hw":
                this.hwSDKMap.get(this.loadKey).showSplash(viewGroup);
                break;
            case "hx":
                this.hxSDKMap.get(this.loadKey).showSplash(viewGroup);
                break;
            case "jd":
                this.jdSDKMap.get(this.loadKey).showSplash(viewGroup);
                break;
            case "jt":
                this.jtSDKMap.get(this.loadKey).showSplash(viewGroup);
                break;
            case "jy":
                this.jySDKMap.get(this.loadKey).showSplash(viewGroup);
                break;
            case "ks":
                this.ksSDKMap.get(this.loadKey).showSplash(viewGroup);
                break;
            case "qm":
                this.quMengSDKMap.get(this.loadKey).showSplash(viewGroup);
                break;
            case "qx":
                this.qxSDKMap.get(this.loadKey).showSplash(viewGroup);
                break;
            case "tb":
                this.tbSDKMap.get(this.loadKey).showSplash(viewGroup);
                break;
            case "tk":
                this.tkSdkMap.get(this.loadKey).showSplash(activity, viewGroup);
                break;
            case "wm":
                this.wmSDKMap.get(this.loadKey).showSplash(viewGroup);
                break;
            case "zf":
                this.zfSDKMap.get(this.loadKey).showSplash(viewGroup);
                break;
            case "zy":
                this.octopusSDKMap.get(this.loadKey).showSplash(viewGroup);
                break;
            case "gdt":
                this.tencentSDKMap.get(this.loadKey).showSplash(activity, viewGroup);
                break;
            case "sig":
                this.sigMobSDKMap.get(this.loadKey).showSpalsh(viewGroup);
                break;
            case "sup":
                this.supplySDK.showSplash(viewGroup);
                break;
        }
        clearMemory(this.loadKey);
        this.loadSuccessType = "";
    }

    private void clearMemory(JSONArray jSONArray, String str) {
        if (jSONArray == null) {
            return;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            String strOptString = jSONObjectOptJSONObject.optString("plat");
            String strOptString2 = jSONObjectOptJSONObject.optString("id");
            if (strOptString != null && strOptString.indexOf("-") > 0) {
                strOptString = strOptString.substring(0, strOptString.indexOf("-"));
            }
            if (!strOptString2.equals(str)) {
                strOptString.hashCode();
                switch (strOptString) {
                    case "as":
                        if (this.beiZiSdkMap.get(strOptString2) != null) {
                            this.beiZiSdkMap.get(strOptString2).destroySplash();
                            this.beiZiSdkMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "bd":
                        if (this.bdSDKMap.get(strOptString2) != null) {
                            this.bdSDKMap.get(strOptString2).destroySplash();
                            this.bdSDKMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "fw":
                        if (this.fwSDKMap.get(strOptString2) != null) {
                            this.fwSDKMap.get(strOptString2).destroySplash();
                            this.fwSDKMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "gm":
                    case "csj":
                        if (this.ttSDKMap.get(strOptString2) != null) {
                            this.ttSDKMap.get(strOptString2).destroySplash();
                            this.ttSDKMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "jt":
                        if (this.jtSDKMap.get(strOptString2) != null) {
                            this.jtSDKMap.get(strOptString2).destroySplash();
                            this.jtSDKMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "ks":
                        if (this.ksSDKMap.get(strOptString2) != null) {
                            this.ksSDKMap.get(strOptString2).destroySplash();
                            this.ksSDKMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "qm":
                        if (this.quMengSDKMap.get(strOptString2) != null) {
                            this.quMengSDKMap.get(strOptString2).destroy();
                            this.quMengSDKMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "tk":
                        if (this.tkSdkMap.get(strOptString2) != null) {
                            this.tkSdkMap.get(strOptString2).destroy();
                            this.tkSdkMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "wm":
                        if (this.wmSDKMap.get(strOptString2) != null) {
                            this.wmSDKMap.get(strOptString2).destroySplash();
                            this.wmSDKMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "zy":
                        if (this.octopusSDKMap.get(strOptString2) != null) {
                            this.octopusSDKMap.get(strOptString2).destroySplash();
                            this.octopusSDKMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "gdt":
                        if (this.tencentSDKMap.get(strOptString2) != null) {
                            this.tencentSDKMap.get(strOptString2).destroySplash();
                            this.tencentSDKMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "sig":
                        if (this.sigMobSDKMap.get(strOptString2) != null) {
                            this.sigMobSDKMap.get(strOptString2).destroySplash();
                            this.sigMobSDKMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                }
            }
        }
    }
}
