package p007cj.mobile;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.anythink.core.common.p157m.p160b.C4875g;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.weex_framework.event.MUSEvent;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import p007cj.mobile.listener.CJInterstitialListener;
import p007cj.mobile.p010ad.BDSDK;
import p007cj.mobile.p010ad.BeiZiSdk;
import p007cj.mobile.p010ad.FWSDK;
import p007cj.mobile.p010ad.HuiXSDK;
import p007cj.mobile.p010ad.JTSDK;
import p007cj.mobile.p010ad.JYSDK;
import p007cj.mobile.p010ad.KSSDK;
import p007cj.mobile.p010ad.OctopusSDK;
import p007cj.mobile.p010ad.QXSDK;
import p007cj.mobile.p010ad.QuMengSDK;
import p007cj.mobile.p010ad.SigMobSDK;
import p007cj.mobile.p010ad.SupplySDK;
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
public class CJInterstitial {
    public Context activity;
    public JSONArray biddingData;
    public int biddingDataSize;
    public int biddingIndex;
    public int biddingLoadSize;
    public String cjPosId;
    public String code;
    public String errMsg;
    public JSONArray fallsData;
    public int fallsDataSize;
    public int fallsIndex;
    public int fallsLoadSize;
    public int full_padding;
    public Handler handlerSort;
    public boolean isBiddingError;
    public boolean isBiddingResult;
    public boolean isFallsError;
    public boolean isOnLoad;
    public boolean isShowPadding;
    public CJInterstitialListener listener;
    public boolean loadIsBidding;
    public String loadKey;
    public String loadSuccessType;
    public int mId;
    public String requestId;
    public boolean secondIsBidding;
    public int secondPrice;
    public String secondType;
    public long startTime;
    public SupplySDK supplySDK;
    public final String adTypeStr = MediationConstant.RIT_TYPE_INTERSTITIAL;
    public int loadNoSim = 1;
    public int parallelNum = 6;
    public CJInterstitialListener tempListener = new CJInterstitialListener() { // from class: cj.mobile.CJInterstitial.1
        @Override // p007cj.mobile.listener.CJInterstitialListener
        public void onClick() {
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJInterstitial.1.4
                @Override // java.lang.Runnable
                public void run() {
                    if (CJInterstitial.this.listener != null) {
                        CJInterstitial.this.listener.onClick();
                    }
                }
            });
        }

        @Override // p007cj.mobile.listener.CJInterstitialListener
        public void onClose() {
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJInterstitial.1.5
                @Override // java.lang.Runnable
                public void run() {
                    if (CJInterstitial.this.listener != null) {
                        CJInterstitial.this.listener.onClose();
                    }
                }
            });
        }

        @Override // p007cj.mobile.listener.CJInterstitialListener
        public void onError(final String str, final String str2) {
            if (CJInterstitial.this.isOnLoad) {
                return;
            }
            CJInterstitial.this.isOnLoad = true;
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJInterstitial.1.2
                @Override // java.lang.Runnable
                public void run() {
                    CJInterstitial.this.biddingResult();
                    if (CJInterstitial.this.listener != null) {
                        CJInterstitial.this.listener.onError(str, str2);
                    }
                }
            });
        }

        @Override // p007cj.mobile.listener.CJInterstitialListener
        public void onLoad() {
            if ((CJInterstitial.this.biddingLoadSize > 0 || CJInterstitial.this.fallsLoadSize > 0) && !CJInterstitial.this.isTimeOut) {
                return;
            }
            if (((CJInterstitial.this.fallsIndex < CJInterstitial.this.fallsDataSize || CJInterstitial.this.biddingIndex < CJInterstitial.this.biddingDataSize) && !CJInterstitial.this.isTimeOut) || CJInterstitial.this.isOnLoad) {
                return;
            }
            if (CJInterstitial.this.loadPrice >= 0) {
                CJInterstitial.this.isOnLoad = true;
                Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJInterstitial.1.3
                    @Override // java.lang.Runnable
                    public void run() {
                        CJInterstitial.this.biddingResult();
                        CJInterstitial cJInterstitial = CJInterstitial.this;
                        cJInterstitial.adType = cJInterstitial.loadSuccessType;
                        if (CJInterstitial.this.listener != null) {
                            CJInterstitial.this.listener.onLoad();
                        }
                    }
                });
            } else {
                CJInterstitial.this.code = "CJ-10004";
                CJInterstitial.this.errMsg = "广告填充失败，请稍后尝试~";
                CJInterstitial.this.tempListener.onError(CJInterstitial.this.code, CJInterstitial.this.errMsg);
            }
        }

        @Override // p007cj.mobile.listener.CJInterstitialListener
        public void onShow() {
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJInterstitial.1.1
                @Override // java.lang.Runnable
                public void run() {
                    if (CJInterstitial.this.listener != null) {
                        CJInterstitial.this.listener.onShow();
                    }
                }
            });
        }
    };
    public Map<String, TencentSDK> tencentSDKMap = new HashMap();
    public Map<String, TTSDK> ttSdkMap = new HashMap();
    public Map<String, KSSDK> ksSdkMap = new HashMap();
    public Map<String, BDSDK> bdSdkMap = new HashMap();
    public Map<String, QuMengSDK> quMengSDKMap = new HashMap();
    public Map<String, SigMobSDK> sigMobSDKMap = new HashMap();
    public Map<String, TaKuSDK> tkSdkMap = new HashMap();
    public Map<String, OctopusSDK> octopusSDKMap = new HashMap();
    public Map<String, JYSDK> jySDKMap = new HashMap();
    public Map<String, BeiZiSdk> bzSdkMap = new HashMap();
    public Map<String, WangMSDK> wmSDKMap = new HashMap();
    public Map<String, HuiXSDK> huiXSDKMap = new HashMap();
    public Map<String, FWSDK> fwSDKMap = new HashMap();
    public Map<String, JTSDK> jtSDKMap = new HashMap();
    public Map<String, ZFSDK> zfSDKMap = new HashMap();
    public Map<String, QXSDK> qxSDKMap = new HashMap();
    public String adType = "";
    public int loadPrice = -1;
    public String secondLoadKey = "";
    public int timeOut = 10000;
    public boolean isTimeOut = false;
    public boolean isVideoSound = false;
    public Runnable runTimeOut = new Runnable() { // from class: cj.mobile.CJInterstitial.3
        @Override // java.lang.Runnable
        public void run() {
            if (CJInterstitial.this.isOnLoad) {
                return;
            }
            CJInterstitial.this.isTimeOut = true;
            if (CJInterstitial.this.loadPrice >= 0) {
                CJInterstitial.this.tempListener.onLoad();
                return;
            }
            CJInterstitial.this.code = "CJ-10008";
            CJInterstitial.this.errMsg = "加载超时";
            CJInterstitial.this.tempListener.onError(CJInterstitial.this.code, CJInterstitial.this.errMsg);
        }
    };
    public Runnable runFallsError = new Runnable() { // from class: cj.mobile.CJInterstitial.4
        @Override // java.lang.Runnable
        public void run() {
            CJInterstitial.this.isFallsError = true;
            if (CJInterstitial.this.isBiddingError && CJInterstitial.this.isFallsError && !CJInterstitial.this.isOnLoad) {
                CJInterstitial.this.tempListener.onError(CJInterstitial.this.code, CJInterstitial.this.errMsg);
            }
        }
    };
    public Runnable runBiddingError = new Runnable() { // from class: cj.mobile.CJInterstitial.5
        @Override // java.lang.Runnable
        public void run() {
            CJInterstitial.this.isBiddingError = true;
            if (CJInterstitial.this.isBiddingError && CJInterstitial.this.isFallsError && CJInterstitial.this.loadPrice < 0) {
                CJInterstitial.this.tempListener.onError(CJInterstitial.this.code, CJInterstitial.this.errMsg);
            }
        }
    };
    public Runnable runSortFirst = new Runnable() { // from class: cj.mobile.CJInterstitial.6
        @Override // java.lang.Runnable
        public void run() {
            if (Common.initState == 2) {
                CJInterstitial.this.handlerSort.post(CJInterstitial.this.runBiddingSort);
                CJInterstitial.this.handlerSort.post(CJInterstitial.this.runFallsSort);
            } else {
                if (CJInterstitial.this.isOnLoad) {
                    return;
                }
                LogUtils.logV(MediationConstant.RIT_TYPE_INTERSTITIAL, "waitInit");
                CJInterstitial.this.handlerSort.postDelayed(CJInterstitial.this.runSortFirst, 200L);
            }
        }
    };
    public Runnable runFallsSort = new Runnable() { // from class: cj.mobile.CJInterstitial.7
        @Override // java.lang.Runnable
        public void run() {
            CJInterstitial cJInterstitial = CJInterstitial.this;
            cJInterstitial.sort(cJInterstitial.fallsData, CJInterstitial.this.fallsIndex, CJInterstitial.this.parallelNum);
        }
    };
    public Runnable runBiddingSort = new Runnable() { // from class: cj.mobile.CJInterstitial.8
        @Override // java.lang.Runnable
        public void run() {
            CJInterstitial cJInterstitial = CJInterstitial.this;
            cJInterstitial.sortBidding(cJInterstitial.biddingData, CJInterstitial.this.biddingIndex);
        }
    };
    public final NewLoadItemListener ensureLoadItemListener = new NewLoadItemListener() { // from class: cj.mobile.CJInterstitial.9
        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onError(String str, String str2) {
            if (CJInterstitial.this.loadSuccessType.equals("destroy")) {
                return;
            }
            CJInterstitial.this.fallsLoadSizeCut();
            if (CJInterstitial.this.isTimeOut) {
                return;
            }
            if (CJInterstitial.this.fallsLoadSize > 0 || CJInterstitial.this.fallsIndex < CJInterstitial.this.fallsDataSize || CJInterstitial.this.loadPrice < 0) {
                CJInterstitial.this.handlerSort.post(new Runnable() { // from class: cj.mobile.CJInterstitial.9.1
                    @Override // java.lang.Runnable
                    public void run() {
                        CJInterstitial cJInterstitial = CJInterstitial.this;
                        cJInterstitial.sort(cJInterstitial.fallsData, CJInterstitial.this.fallsIndex, 1);
                    }
                });
            } else {
                CJInterstitial.this.tempListener.onLoad();
            }
        }

        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onLoad(String str, String str2, int i) {
            LogUtils.logV("interstitial-loadSuccess", str + "-" + str2);
            if (CJInterstitial.this.loadSuccessType.equals("destroy")) {
                return;
            }
            CJInterstitial.this.fallsLoadSizeCut();
            if (CJInterstitial.this.isTimeOut) {
                return;
            }
            if (i > CJInterstitial.this.loadPrice) {
                CJInterstitial cJInterstitial = CJInterstitial.this;
                cJInterstitial.secondType = cJInterstitial.loadSuccessType;
                CJInterstitial cJInterstitial2 = CJInterstitial.this;
                cJInterstitial2.secondPrice = cJInterstitial2.loadPrice;
                CJInterstitial cJInterstitial3 = CJInterstitial.this;
                cJInterstitial3.secondIsBidding = cJInterstitial3.loadIsBidding;
                CJInterstitial.this.loadIsBidding = false;
                CJInterstitial cJInterstitial4 = CJInterstitial.this;
                cJInterstitial4.secondLoadKey = cJInterstitial4.loadKey;
                CJInterstitial.this.loadPrice = i;
                CJInterstitial.this.loadSuccessType = str;
                CJInterstitial.this.loadKey = str2;
            }
            if (CJInterstitial.this.fallsLoadSize <= 0) {
                CJInterstitial.this.fallsDataSize = r3.fallsIndex - 1;
                CJInterstitial.this.tempListener.onLoad();
            }
        }

        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onShow(int i) {
            if (i == 9) {
                CJInterstitial.this.adType = Common.sigStr;
                return;
            }
            if (i == 13) {
                CJInterstitial.this.adType = Common.csjStr;
                return;
            }
            if (i == 16) {
                CJInterstitial.this.adType = "gdt";
                return;
            }
            if (i == 19) {
                CJInterstitial.this.adType = "ks";
            } else if (i == 21) {
                CJInterstitial.this.adType = Common.bdStr;
            } else {
                if (i != 27) {
                    return;
                }
                CJInterstitial.this.adType = "as";
            }
        }
    };
    public final NewLoadItemListener biddingLoadItemListener = new NewLoadItemListener() { // from class: cj.mobile.CJInterstitial.10
        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onError(String str, String str2) {
            CJInterstitial.this.biddingLoadSizeCut();
            if (CJInterstitial.this.loadSuccessType.equals("destroy") || CJInterstitial.this.isTimeOut) {
                return;
            }
            if (CJInterstitial.this.biddingLoadSize > 0 || CJInterstitial.this.loadPrice < 0) {
                CJInterstitial.this.handlerSort.post(CJInterstitial.this.runBiddingSort);
            } else {
                CJInterstitial.this.tempListener.onLoad();
            }
        }

        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onLoad(String str, String str2, int i) {
            LogUtils.logV("interstitial-loadSuccess", str + "-" + str2);
            CJInterstitial.this.biddingLoadSizeCut();
            if (CJInterstitial.this.loadSuccessType.equals("destroy") || CJInterstitial.this.isTimeOut) {
                return;
            }
            if (i > CJInterstitial.this.loadPrice) {
                CJInterstitial cJInterstitial = CJInterstitial.this;
                cJInterstitial.secondType = cJInterstitial.loadSuccessType;
                CJInterstitial cJInterstitial2 = CJInterstitial.this;
                cJInterstitial2.secondPrice = cJInterstitial2.loadPrice;
                CJInterstitial cJInterstitial3 = CJInterstitial.this;
                cJInterstitial3.secondIsBidding = cJInterstitial3.loadIsBidding;
                CJInterstitial.this.loadIsBidding = true;
                CJInterstitial cJInterstitial4 = CJInterstitial.this;
                cJInterstitial4.secondLoadKey = cJInterstitial4.loadKey;
                CJInterstitial.this.loadPrice = i;
                CJInterstitial.this.loadSuccessType = str;
                CJInterstitial.this.loadKey = str2;
            }
            if (CJInterstitial.this.biddingLoadSize <= 0) {
                CJInterstitial.this.tempListener.onLoad();
            } else {
                CJInterstitial.this.handlerSort.post(CJInterstitial.this.runBiddingSort);
            }
        }

        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onShow(int i) {
            if (i == 9) {
                CJInterstitial.this.adType = Common.sigStr;
                return;
            }
            if (i == 13) {
                CJInterstitial.this.adType = Common.csjStr;
                return;
            }
            if (i == 16) {
                CJInterstitial.this.adType = "gdt";
                return;
            }
            if (i == 19) {
                CJInterstitial.this.adType = "ks";
            } else if (i == 21) {
                CJInterstitial.this.adType = Common.bdStr;
            } else {
                if (i != 27) {
                    return;
                }
                CJInterstitial.this.adType = "as";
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

    private void initData() {
        this.mId = 0;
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
        this.fallsLoadSize = 0;
        this.biddingLoadSize = 0;
        this.isBiddingError = false;
        this.isTimeOut = false;
        this.isBiddingResult = false;
        this.fallsIndex = 0;
        this.isOnLoad = false;
        this.biddingIndex = 0;
        this.loadPrice = -1;
        this.loadKey = "";
        this.isFallsError = false;
        Common.ThreadFallsStart();
        this.handlerSort = new Handler(Common.threadFallsSort.getLooper());
    }

    private void loadBD(final String str, final int i, final String str2, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJInterstitial.24
            @Override // java.lang.Runnable
            public void run() {
                if (CJInterstitial.this.bdSdkMap.get(str) == null) {
                    CJInterstitial.this.bdSdkMap.put(str, new BDSDK().setIsBidding(z));
                }
                ((BDSDK) CJInterstitial.this.bdSdkMap.get(str)).setDeduct(CJInterstitial.this.mId).setIsVideoSound(CJInterstitial.this.isVideoSound).setIsContendAppKey(str2).setPriceCpm(i).loadInterstitial(CJInterstitial.this.activity, str, CJInterstitial.this.requestId, CJInterstitial.this.cjPosId, CJInterstitial.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadBeiZi(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJInterstitial.18
            @Override // java.lang.Runnable
            public void run() {
                if (CJInterstitial.this.bzSdkMap.get(str) == null) {
                    CJInterstitial.this.bzSdkMap.put(str, new BeiZiSdk().setIsBidding(z));
                }
                ((BeiZiSdk) CJInterstitial.this.bzSdkMap.get(str)).setDeduct(CJInterstitial.this.mId).setPriceCpm(i).loadInterstitial(CJInterstitial.this.activity, CJInterstitial.this.cjPosId, str, CJInterstitial.this.requestId, CJInterstitial.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadFW(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJInterstitial.15
            @Override // java.lang.Runnable
            public void run() {
                if (CJInterstitial.this.fwSDKMap.get(str) == null) {
                    CJInterstitial.this.fwSDKMap.put(str, new FWSDK().setIsBidding(z));
                }
                ((FWSDK) CJInterstitial.this.fwSDKMap.get(str)).setDeduct(CJInterstitial.this.mId).setIsVideoSound(CJInterstitial.this.isVideoSound).setPriceCpm(i).loadInterstitial(CJInterstitial.this.activity, CJInterstitial.this.cjPosId, str, CJInterstitial.this.requestId, CJInterstitial.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadHX(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJInterstitial.16
            @Override // java.lang.Runnable
            public void run() {
                if (CJInterstitial.this.huiXSDKMap.get(str) == null) {
                    CJInterstitial.this.huiXSDKMap.put(str, new HuiXSDK().setIsBidding(z));
                }
                ((HuiXSDK) CJInterstitial.this.huiXSDKMap.get(str)).setDeduct(CJInterstitial.this.mId).setPriceCpm(i).loadInterstitial(CJInterstitial.this.activity, CJInterstitial.this.cjPosId, str, CJInterstitial.this.requestId, CJInterstitial.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadJT(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJInterstitial.14
            @Override // java.lang.Runnable
            public void run() {
                if (CJInterstitial.this.jtSDKMap.get(str) == null) {
                    CJInterstitial.this.jtSDKMap.put(str, new JTSDK().setIsBidding(z));
                }
                ((JTSDK) CJInterstitial.this.jtSDKMap.get(str)).setDeduct(CJInterstitial.this.mId).setPriceCpm(i).loadInterstitial(CJInterstitial.this.activity, CJInterstitial.this.cjPosId, str, CJInterstitial.this.requestId, CJInterstitial.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadJY(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJInterstitial.19
            @Override // java.lang.Runnable
            public void run() {
                if (CJInterstitial.this.jySDKMap.get(str) == null) {
                    CJInterstitial.this.jySDKMap.put(str, new JYSDK().setIsBidding(z));
                }
                ((JYSDK) CJInterstitial.this.jySDKMap.get(str)).setIsVideoSound(CJInterstitial.this.isVideoSound).setDeduct(CJInterstitial.this.mId).setPriceCpm(i).loadInterstitial(CJInterstitial.this.activity, CJInterstitial.this.cjPosId, str, CJInterstitial.this.requestId, CJInterstitial.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadKS(final String str, final String str2, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJInterstitial.26
            @Override // java.lang.Runnable
            public void run() {
                if (CJInterstitial.this.ksSdkMap.get(str) == null) {
                    CJInterstitial.this.ksSdkMap.put(str, new KSSDK().setIsBidding(z));
                }
                ((KSSDK) CJInterstitial.this.ksSdkMap.get(str)).setIsVideoSound(CJInterstitial.this.isVideoSound).setDeduct(CJInterstitial.this.mId).settAppKeyTemp(str2).setPriceCpm(i).loadInterstitial(CJInterstitial.this.activity, CJInterstitial.this.cjPosId, CJInterstitial.this.requestId, str, CJInterstitial.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadQM(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJInterstitial.22
            @Override // java.lang.Runnable
            public void run() {
                if (CJInterstitial.this.quMengSDKMap.get(str) == null) {
                    CJInterstitial.this.quMengSDKMap.put(str, new QuMengSDK().setIsBidding(z));
                }
                ((QuMengSDK) CJInterstitial.this.quMengSDKMap.get(str)).setDeduct(CJInterstitial.this.mId).setPriceCpm(i).loadInterstitial(CJInterstitial.this.activity, CJInterstitial.this.cjPosId, str, CJInterstitial.this.requestId, CJInterstitial.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadQQ(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJInterstitial.28
            @Override // java.lang.Runnable
            public void run() {
                if (CJInterstitial.this.tencentSDKMap.get(str) == null) {
                    CJInterstitial.this.tencentSDKMap.put(str, new TencentSDK().setIsBidding(z));
                }
                ((TencentSDK) CJInterstitial.this.tencentSDKMap.get(str)).setIsVideoSound(CJInterstitial.this.isVideoSound).setDeduct(CJInterstitial.this.mId).setPriceCpm(i).loadInterstitial(CJInterstitial.this.activity, str, CJInterstitial.this.requestId, CJInterstitial.this.cjPosId, CJInterstitial.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadQX(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJInterstitial.12
            @Override // java.lang.Runnable
            public void run() {
                if (CJInterstitial.this.qxSDKMap.get(str) == null) {
                    CJInterstitial.this.qxSDKMap.put(str, new QXSDK().setIsBidding(z));
                }
                ((QXSDK) CJInterstitial.this.qxSDKMap.get(str)).setDeduct(CJInterstitial.this.mId).setPriceCpm(i).loadInterstitial(CJInterstitial.this.activity, CJInterstitial.this.cjPosId, str, CJInterstitial.this.requestId, CJInterstitial.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadSig(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJInterstitial.25
            @Override // java.lang.Runnable
            public void run() {
                if (CJInterstitial.this.sigMobSDKMap.get(str) == null) {
                    CJInterstitial.this.sigMobSDKMap.put(str, new SigMobSDK().setIsBidding(z));
                }
                ((SigMobSDK) CJInterstitial.this.sigMobSDKMap.get(str)).setDeduct(CJInterstitial.this.mId).setPriceCpm(i).loadInterstitial(CJInterstitial.this.activity, CJInterstitial.this.requestId, str, CJInterstitial.this.cjPosId, CJInterstitial.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadTK(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJInterstitial.21
            @Override // java.lang.Runnable
            public void run() {
                if (CJInterstitial.this.tkSdkMap.get(str) == null) {
                    CJInterstitial.this.tkSdkMap.put(str, new TaKuSDK().setIsBidding(z));
                }
                ((TaKuSDK) CJInterstitial.this.tkSdkMap.get(str)).setDeduct(CJInterstitial.this.mId).setPriceCpm(i).loadInterstitial(CJInterstitial.this.activity, CJInterstitial.this.cjPosId, CJInterstitial.this.requestId, str, CJInterstitial.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadTT(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJInterstitial.27
            @Override // java.lang.Runnable
            public void run() {
                if (CJInterstitial.this.ttSdkMap.get(str) == null) {
                    CJInterstitial.this.ttSdkMap.put(str, new TTSDK().setIsBidding(z));
                }
                ((TTSDK) CJInterstitial.this.ttSdkMap.get(str)).setDeduct(CJInterstitial.this.mId).setPriceCpm(i).loadInterstitial(CJInterstitial.this.activity, CJInterstitial.this.cjPosId, CJInterstitial.this.requestId, str, CJInterstitial.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadWM(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJInterstitial.17
            @Override // java.lang.Runnable
            public void run() {
                if (CJInterstitial.this.wmSDKMap.get(str) == null) {
                    CJInterstitial.this.wmSDKMap.put(str, new WangMSDK().setIsBidding(z));
                }
                ((WangMSDK) CJInterstitial.this.wmSDKMap.get(str)).setDeduct(CJInterstitial.this.mId).setIsVideoSound(CJInterstitial.this.isVideoSound).setPriceCpm(i).loadInterstitial(CJInterstitial.this.activity, CJInterstitial.this.cjPosId, str, CJInterstitial.this.requestId, CJInterstitial.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadZF(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJInterstitial.13
            @Override // java.lang.Runnable
            public void run() {
                if (CJInterstitial.this.zfSDKMap.get(str) == null) {
                    CJInterstitial.this.zfSDKMap.put(str, new ZFSDK().setIsBidding(z));
                }
                ((ZFSDK) CJInterstitial.this.zfSDKMap.get(str)).setDeduct(CJInterstitial.this.mId).setPriceCpm(i).loadInterstitial(CJInterstitial.this.activity, CJInterstitial.this.cjPosId, str, CJInterstitial.this.requestId, CJInterstitial.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadZY(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJInterstitial.20
            @Override // java.lang.Runnable
            public void run() {
                if (CJInterstitial.this.octopusSDKMap.get(str) == null) {
                    CJInterstitial.this.octopusSDKMap.put(str, new OctopusSDK().setIsBidding(z));
                }
                ((OctopusSDK) CJInterstitial.this.octopusSDKMap.get(str)).setDeduct(CJInterstitial.this.mId).setPriceCpm(i).loadInterstitial(CJInterstitial.this.activity, CJInterstitial.this.cjPosId, str, CJInterstitial.this.requestId, CJInterstitial.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void showSupply(int i, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(false);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJInterstitial.23
            @Override // java.lang.Runnable
            public void run() {
                if (CJInterstitial.this.supplySDK == null) {
                    CJInterstitial.this.supplySDK = new SupplySDK();
                }
                CJInterstitial.this.supplySDK.loadInterstitial(CJInterstitial.this.activity, CJInterstitial.this.requestId, CJInterstitial.this.cjPosId, CJInterstitial.this.tempListener, newLoadItemListener);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x04ca, code lost:
    
        if (r17.fallsLoadSize <= 0) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x04cd, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x04ce, code lost:
    
        r0 = r17.full_padding;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x04d0, code lost:
    
        if (r0 < 1) goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x04d4, code lost:
    
        if (r17.isShowPadding != false) goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x04d6, code lost:
    
        r17.isShowPadding = true;
        showSupply(r0, r17.ensureLoadItemListener);
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x04de, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x04e1, code lost:
    
        if (r17.loadPrice >= 0) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x04e3, code lost:
    
        if (r0 >= 1) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x04e9, code lost:
    
        if (r17.fallsIndex < r17.fallsDataSize) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x04eb, code lost:
    
        r17.code = "CJ-10004";
        r17.errMsg = "广告填充失败，请稍后尝试~";
        p007cj.mobile.utils.Common.handlerCommon.post(r17.runFallsError);
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x04fc, code lost:
    
        return;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0163  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void sort(JSONArray jSONArray, int i, int i2) {
        int i3 = i2;
        int i4 = i;
        while (true) {
            byte b = 1;
            if (i4 < i + i3) {
                try {
                    if (this.fallsDataSize - 1 >= i4) {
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
                            LogUtils.logV(MediationConstant.RIT_TYPE_INTERSTITIAL, "已有更高价格：" + strOptString + "-" + strOptString2);
                            this.fallsDataSize = this.fallsIndex - 1;
                            if (i4 == i) {
                                Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJInterstitial.11
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        CJInterstitial.this.tempListener.onLoad();
                                    }
                                });
                            }
                            return;
                        }
                        String strOptString3 = jSONObjectOptJSONObject.optString("token");
                        switch (strOptString.hashCode()) {
                            case 3122:
                                b = !strOptString.equals("as") ? (byte) -1 : (byte) 10;
                                break;
                            case 3138:
                                if (strOptString.equals(Common.bdStr)) {
                                    b = 4;
                                    break;
                                }
                                break;
                            case 3281:
                                if (strOptString.equals(Common.fwStr)) {
                                    b = 13;
                                    break;
                                }
                                break;
                            case 3302:
                                if (strOptString.equals(Common.GroM)) {
                                    break;
                                }
                                break;
                            case 3344:
                                if (strOptString.equals(Common.hxStr)) {
                                    b = 12;
                                    break;
                                }
                                break;
                            case 3402:
                                if (strOptString.equals(Common.jtStr)) {
                                    b = 14;
                                    break;
                                }
                                break;
                            case 3407:
                                if (strOptString.equals(Common.jyStr)) {
                                    b = 9;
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
                                    b = 5;
                                    break;
                                }
                                break;
                            case 3623:
                                if (strOptString.equals(Common.qxStr)) {
                                    b = 16;
                                    break;
                                }
                                break;
                            case 3703:
                                if (strOptString.equals(Common.tkStr)) {
                                    b = 7;
                                    break;
                                }
                                break;
                            case 3798:
                                if (strOptString.equals(Common.wmStr)) {
                                    b = 11;
                                    break;
                                }
                                break;
                            case 3884:
                                if (strOptString.equals(Common.zfStr)) {
                                    b = 15;
                                    break;
                                }
                                break;
                            case 3903:
                                if (strOptString.equals(Common.octopusStr)) {
                                    b = 8;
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
                                    b = 6;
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
                                    LogUtils.logV("interstitial----" + strOptString, "无手机卡，跳过");
                                } else if (!TextUtils.isEmpty(strOptString2) && Common.isLoadGDT) {
                                    loadQQ(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                                } else {
                                    i3++;
                                    LogUtils.logV("interstitial----" + strOptString, "未初始化，跳过");
                                }
                                break;
                            case 1:
                            case 2:
                                if (!TextUtils.isEmpty(strOptString2) && (Common.isLoadCSJ || Common.isLoadGM)) {
                                    loadTT(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                                } else {
                                    i3++;
                                    LogUtils.logV("interstitial----" + strOptString, "未初始化，跳过");
                                }
                                break;
                            case 3:
                                if (!TextUtils.isEmpty(strOptString2) && Common.isLoadKS) {
                                    loadKS(strOptString2.trim(), strOptString3, iOptInt, false, this.ensureLoadItemListener);
                                } else {
                                    i3++;
                                    LogUtils.logV("interstitial----" + strOptString, "未初始化，跳过");
                                }
                                break;
                            case 4:
                                if (!TextUtils.isEmpty(strOptString2) && Common.isLoadBD) {
                                    loadBD(strOptString2.trim(), iOptInt, strOptString3, false, this.ensureLoadItemListener);
                                } else {
                                    i3++;
                                    LogUtils.logV("interstitial----" + strOptString, "未初始化，跳过");
                                }
                                break;
                            case 5:
                                if (!TextUtils.isEmpty(strOptString2) && Common.isLoadQM) {
                                    loadQM(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                                } else {
                                    i3++;
                                    LogUtils.logV("interstitial----" + strOptString, "未初始化，跳过");
                                }
                                break;
                            case 6:
                                if (!TextUtils.isEmpty(strOptString2) && Common.isLoadSIG) {
                                    loadSig(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                                } else {
                                    i3++;
                                    LogUtils.logV("interstitial----" + strOptString, "未初始化，跳过");
                                }
                                break;
                            case 7:
                                if (!TextUtils.isEmpty(strOptString2) && Common.isLoadTK) {
                                    loadTK(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                                } else {
                                    i3++;
                                    LogUtils.logV("interstitial----" + strOptString, "未初始化，跳过");
                                }
                                break;
                            case 8:
                                if (!TextUtils.isEmpty(strOptString2) && Common.isLoadZY) {
                                    loadZY(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                                } else {
                                    i3++;
                                    LogUtils.logV("interstitial----" + strOptString, "未初始化，跳过");
                                }
                                break;
                            case 9:
                                if (!TextUtils.isEmpty(strOptString2) && Common.isLoadJY) {
                                    loadJY(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                                } else {
                                    i3++;
                                    LogUtils.logV("interstitial----" + strOptString, "未初始化，跳过");
                                }
                                break;
                            case 10:
                                if (!TextUtils.isEmpty(strOptString2) && Common.isLoadBZ) {
                                    loadBeiZi(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                                } else {
                                    i3++;
                                    LogUtils.logV("interstitial----" + strOptString, "未初始化，跳过");
                                }
                                break;
                            case 11:
                                if (!TextUtils.isEmpty(strOptString2) && Common.isLoadWM) {
                                    loadWM(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                                } else {
                                    i3++;
                                    LogUtils.logV("interstitial----" + strOptString, "未初始化，跳过");
                                }
                                break;
                            case 12:
                                if (!TextUtils.isEmpty(strOptString2) && Common.isLoadHX) {
                                    loadHX(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                                } else {
                                    i3++;
                                    LogUtils.logV("interstitial----" + strOptString, "未初始化，跳过");
                                }
                                break;
                            case 13:
                                if (!TextUtils.isEmpty(strOptString2) && Common.isLoadFW) {
                                    loadFW(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                                } else {
                                    i3++;
                                    LogUtils.logV("interstitial----" + strOptString, "未初始化，跳过");
                                }
                                break;
                            case 14:
                                if (!TextUtils.isEmpty(strOptString2) && Common.isLoadJT) {
                                    loadJT(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                                } else {
                                    i3++;
                                    LogUtils.logV("interstitial----" + strOptString, "未初始化，跳过");
                                }
                                break;
                            case 15:
                                if (!TextUtils.isEmpty(strOptString2) && Common.isLoadZF) {
                                    loadZF(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                                } else {
                                    i3++;
                                    LogUtils.logV("interstitial----" + strOptString, "未初始化，跳过");
                                }
                                break;
                            case 16:
                                if (!TextUtils.isEmpty(strOptString2) && Common.isLoadQX) {
                                    loadQX(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                                } else {
                                    i3++;
                                    LogUtils.logV("interstitial----" + strOptString, "未初始化，跳过");
                                }
                                break;
                            default:
                                i3++;
                                LogUtils.logV("interstitial----" + strOptString, "不在正规渠道内，请联系广告商且提供log日志");
                                break;
                        }
                        if (this.fallsLoadSize >= this.parallelNum) {
                            return;
                        } else {
                            i4 = i5;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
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
                        LogUtils.logV("interstitial----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadBeiZi(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "bd":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadBD) {
                        LogUtils.logV("interstitial----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadBD(strOptString2.trim(), iOptInt, strOptString3, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "fw":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadFW) {
                        LogUtils.logV("interstitial----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadFW(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "gm":
                case "csj":
                    if (TextUtils.isEmpty(strOptString2) || (!Common.isLoadCSJ && !Common.isLoadGM)) {
                        LogUtils.logV("interstitial----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadTT(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "hx":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadHX) {
                        LogUtils.logV("interstitial----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadHX(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "jt":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadJT) {
                        LogUtils.logV("interstitial----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadJT(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "jy":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadJY) {
                        LogUtils.logV("interstitial----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadJY(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "ks":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadKS) {
                        LogUtils.logV("interstitial----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadKS(strOptString2.trim(), strOptString3, iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "qm":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadQM) {
                        LogUtils.logV("interstitial----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadQM(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "qx":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadQX) {
                        LogUtils.logV("interstitial----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadQX(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "tk":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadTK) {
                        LogUtils.logV("interstitial----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadTK(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "wm":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadWM) {
                        LogUtils.logV("interstitial----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadWM(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "zf":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadZF) {
                        LogUtils.logV("interstitial----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadZF(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "zy":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadZY) {
                        LogUtils.logV("interstitial----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadZY(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "gdt":
                    if (this.loadNoSim != 0 || Common.isHasSim != 0) {
                        if (!TextUtils.isEmpty(strOptString2) && Common.isLoadGDT) {
                            loadQQ(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        } else {
                            LogUtils.logV("interstitial----" + strOptString, "未初始化，跳过");
                        }
                        break;
                    } else {
                        LogUtils.logV("interstitial----" + strOptString, "无手机卡，跳过");
                        break;
                    }
                    break;
                case "sig":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadSIG) {
                        LogUtils.logV("interstitial----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadSig(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                default:
                    LogUtils.logV("interstitial----" + strOptString, "不在正规渠道内，请联系广告商且提供log日志");
                    break;
            }
            if (this.biddingLoadSize >= this.parallelNum) {
                return;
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
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("code");
            String strOptString = jSONObject.optString("message");
            if (iOptInt != 1) {
                this.code = "CJ-" + iOptInt;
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
            this.full_padding = jSONObject.optInt("fp");
            int iOptInt2 = jSONObject.optInt("con");
            this.parallelNum = iOptInt2;
            if (iOptInt2 < 1) {
                this.parallelNum = 6;
            }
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
            LogUtils.logI("interstitial-http", this.requestId + "-" + this.parallelNum);
            if (Common.initState == 1) {
                LogUtils.logV(MediationConstant.RIT_TYPE_INTERSTITIAL, "waitInit");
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
        HttpUtils.sendHttpTask(this.activity, this.cjPosId, this.mId, this.requestId, System.currentTimeMillis() - this.startTime);
        Common.setLastAdInfo(this.activity, this.cjPosId, this.loadSuccessType, i);
        for (Map.Entry<String, TencentSDK> entry : this.tencentSDKMap.entrySet()) {
            if (entry.getKey().equals(this.loadKey)) {
                entry.getValue().biddingSuccess(i2);
            } else {
                entry.getValue().biddingFail(i, this.loadIsBidding, this.loadSuccessType);
            }
        }
        for (Map.Entry<String, QuMengSDK> entry2 : this.quMengSDKMap.entrySet()) {
            if (entry2.getKey().equals(this.loadKey)) {
                entry2.getValue().biddingSuccess(i2);
            } else {
                entry2.getValue().biddingFail(i, this.loadSuccessType);
            }
        }
        for (Map.Entry<String, KSSDK> entry3 : this.ksSdkMap.entrySet()) {
            if (entry3.getKey().equals(this.loadKey)) {
                entry3.getValue().biddingSuccess(i2);
            } else {
                entry3.getValue().biddingFail(i, this.loadSuccessType);
            }
        }
        for (Map.Entry<String, SigMobSDK> entry4 : this.sigMobSDKMap.entrySet()) {
            if (entry4.getKey().equals(this.loadKey)) {
                entry4.getValue().biddingSuccess(i2);
            } else {
                entry4.getValue().biddingFail(i, this.loadSuccessType);
            }
        }
        for (Map.Entry<String, BDSDK> entry5 : this.bdSdkMap.entrySet()) {
            if (entry5.getKey().equals(this.loadKey)) {
                entry5.getValue().biddingSuccess(i2);
            } else {
                entry5.getValue().biddingFail(i);
            }
        }
        for (Map.Entry<String, OctopusSDK> entry6 : this.octopusSDKMap.entrySet()) {
            if (entry6.getKey().equals(this.loadKey)) {
                entry6.getValue().biddingSuccess(i2);
            } else {
                entry6.getValue().biddingFail(i, this.loadSuccessType);
            }
        }
        for (Map.Entry<String, JYSDK> entry7 : this.jySDKMap.entrySet()) {
            if (entry7.getKey().equals(this.loadKey)) {
                entry7.getValue().biddingSuccess(i2);
            } else {
                entry7.getValue().biddingFail(i, this.loadSuccessType);
            }
        }
        for (Map.Entry<String, WangMSDK> entry8 : this.wmSDKMap.entrySet()) {
            if (entry8.getKey().equals(this.loadKey)) {
                entry8.getValue().biddingSuccess();
            }
        }
        for (Map.Entry<String, HuiXSDK> entry9 : this.huiXSDKMap.entrySet()) {
            if (entry9.getKey().equals(this.loadKey)) {
                entry9.getValue().biddingSuccess(i);
            } else {
                entry9.getValue().biddingFail(i, this.loadSuccessType);
            }
        }
        for (Map.Entry<String, FWSDK> entry10 : this.fwSDKMap.entrySet()) {
            if (entry10.getKey().equals(this.loadKey)) {
                entry10.getValue().biddingSuccess(i, i2);
            } else {
                entry10.getValue().biddingFail(i);
            }
        }
    }

    public void destroy() {
        LogUtils.logV(MediationConstant.RIT_TYPE_INTERSTITIAL, "destroy");
        this.loadSuccessType = "destroy";
        this.loadKey = "";
        this.activity = null;
        Iterator<Map.Entry<String, TTSDK>> it = this.ttSdkMap.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().destroyInterstitial();
        }
        this.ttSdkMap.clear();
        Iterator<Map.Entry<String, TencentSDK>> it2 = this.tencentSDKMap.entrySet().iterator();
        while (it2.hasNext()) {
            it2.next().getValue().destroyInterstitial();
        }
        this.tencentSDKMap.clear();
        Iterator<Map.Entry<String, KSSDK>> it3 = this.ksSdkMap.entrySet().iterator();
        while (it3.hasNext()) {
            it3.next().getValue().destroyInterstitial();
        }
        this.ksSdkMap.clear();
        Iterator<Map.Entry<String, BDSDK>> it4 = this.bdSdkMap.entrySet().iterator();
        while (it4.hasNext()) {
            it4.next().getValue().destroyInterstitial();
        }
        this.bdSdkMap.clear();
        Iterator<Map.Entry<String, SigMobSDK>> it5 = this.sigMobSDKMap.entrySet().iterator();
        while (it5.hasNext()) {
            it5.next().getValue().destroyInterstitial();
        }
        this.sigMobSDKMap.clear();
        Iterator<Map.Entry<String, OctopusSDK>> it6 = this.octopusSDKMap.entrySet().iterator();
        while (it6.hasNext()) {
            it6.next().getValue().destroyInterstitial();
        }
        this.octopusSDKMap.clear();
        Iterator<Map.Entry<String, JYSDK>> it7 = this.jySDKMap.entrySet().iterator();
        while (it7.hasNext()) {
            it7.next().getValue().destroyInterstitial();
        }
        this.jySDKMap.clear();
        Iterator<Map.Entry<String, WangMSDK>> it8 = this.wmSDKMap.entrySet().iterator();
        while (it8.hasNext()) {
            it8.next().getValue().destroyInterstitial();
        }
        this.wmSDKMap.clear();
        Iterator<Map.Entry<String, HuiXSDK>> it9 = this.huiXSDKMap.entrySet().iterator();
        while (it9.hasNext()) {
            it9.next().getValue().destroyInterstitial();
        }
        this.huiXSDKMap.clear();
        Iterator<Map.Entry<String, FWSDK>> it10 = this.fwSDKMap.entrySet().iterator();
        while (it10.hasNext()) {
            it10.next().getValue().destroyInterstitial();
        }
        this.fwSDKMap.clear();
        Iterator<Map.Entry<String, JTSDK>> it11 = this.jtSDKMap.entrySet().iterator();
        while (it11.hasNext()) {
            it11.next().getValue().destroyInterstitial();
        }
        this.jtSDKMap.clear();
        Iterator<Map.Entry<String, ZFSDK>> it12 = this.zfSDKMap.entrySet().iterator();
        while (it12.hasNext()) {
            it12.next().getValue().destroyInterstitial();
        }
        this.zfSDKMap.clear();
        Iterator<Map.Entry<String, QXSDK>> it13 = this.qxSDKMap.entrySet().iterator();
        while (it13.hasNext()) {
            it13.next().getValue().destroyInterstitial();
        }
        this.qxSDKMap.clear();
    }

    public String getAdType() {
        return this.adType;
    }

    public int getEcpm() {
        if (this.mId == 0) {
            return 0;
        }
        return this.loadPrice;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public boolean isValid() {
        String str = this.loadSuccessType;
        return (str == null || str.equals("") || this.loadSuccessType.equals("destroy")) ? false : true;
    }

    public void loadAd(final Context context, String str, CJInterstitialListener cJInterstitialListener) {
        if (!Common.isInit) {
            cJInterstitialListener.onError("CJ-10005", "请检查初始化是否成功");
            return;
        }
        this.activity = context;
        this.cjPosId = str;
        this.listener = cJInterstitialListener;
        initData();
        this.startTime = System.currentTimeMillis();
        LogUtils.logI("开始调用Interstitial", str);
        final String string = SPUtils.getString(context, "ad" + this.cjPosId);
        if (!string.equals("")) {
            toJson(string, "");
        }
        Common.handlerCommon.removeCallbacks(this.runTimeOut);
        Common.handlerCommon.postDelayed(this.runTimeOut, this.timeOut);
        HashMap map = new HashMap();
        map.put("appKey", Common.appKey);
        map.put("advertId", str);
        HttpUtils.httpPost(context, HttpCommon.Http_getAd, map, new HttpCallback() { // from class: cj.mobile.CJInterstitial.2
            @Override // p007cj.mobile.utils.HttpCallback
            public void onError(IOException iOException) {
                if (string.equals("")) {
                    CJInterstitial.this.code = "CJ-10001";
                    CJInterstitial.this.errMsg = "网络状态较差，请稍后重试~";
                    Common.handlerCommon.post(CJInterstitial.this.runFallsError);
                    Common.handlerCommon.post(CJInterstitial.this.runBiddingError);
                }
            }

            @Override // p007cj.mobile.utils.HttpCallback
            public void onSuccess(String str2) {
                if (string.equals("")) {
                    CJInterstitial.this.toJson(str2, Common.createRequestId());
                }
                SPUtils.putString(context, "ad" + CJInterstitial.this.cjPosId, str2);
            }
        });
    }

    public CJInterstitial setIsVideoSound(boolean z) {
        this.isVideoSound = z;
        return this;
    }

    public void setListener(CJInterstitialListener cJInterstitialListener) {
        this.listener = cJInterstitialListener;
    }

    public void showAd(Activity activity) {
        if (this.loadSuccessType.equals("destroy")) {
            return;
        }
        biddingResult();
        LogUtils.logV("interstitial-show", this.loadSuccessType + "-" + this.loadKey);
        String str = this.loadSuccessType;
        if (str == null || str.equals("")) {
            this.tempListener.onError("CJ-10007", "请先确认load成功，再进行展示");
            return;
        }
        String str2 = this.loadSuccessType;
        str2.hashCode();
        switch (str2) {
            case "as":
                if (this.bzSdkMap.get(this.loadKey) != null) {
                    this.bzSdkMap.get(this.loadKey).showInterstitial(activity);
                    break;
                }
                break;
            case "bd":
                if (this.bdSdkMap.get(this.loadKey) != null) {
                    this.bdSdkMap.get(this.loadKey).showInterstitial(activity);
                    break;
                }
                break;
            case "fw":
                if (this.fwSDKMap.get(this.loadKey) != null) {
                    this.fwSDKMap.get(this.loadKey).showInterstitial(activity);
                    break;
                }
                break;
            case "gm":
            case "csj":
                if (this.ttSdkMap.get(this.loadKey) != null) {
                    this.ttSdkMap.get(this.loadKey).showInterstitial(activity);
                    break;
                }
                break;
            case "hx":
                if (this.huiXSDKMap.get(this.loadKey) != null) {
                    this.huiXSDKMap.get(this.loadKey).showInterstitial(activity);
                    break;
                }
                break;
            case "jt":
                if (this.jtSDKMap.get(this.loadKey) != null) {
                    this.jtSDKMap.get(this.loadKey).showInterstitial(activity);
                    break;
                }
                break;
            case "jy":
                if (this.jySDKMap.get(this.loadKey) != null) {
                    this.jySDKMap.get(this.loadKey).showInterstitial(activity);
                    break;
                }
                break;
            case "ks":
                if (this.ksSdkMap.get(this.loadKey) != null) {
                    this.ksSdkMap.get(this.loadKey).showInterstitial(activity);
                    break;
                }
                break;
            case "qm":
                if (this.quMengSDKMap.get(this.loadKey) != null) {
                    this.quMengSDKMap.get(this.loadKey).showInterstitial(activity);
                    break;
                }
                break;
            case "qx":
                if (this.qxSDKMap.get(this.loadKey) != null) {
                    this.qxSDKMap.get(this.loadKey).showInterstitial(activity);
                    break;
                }
                break;
            case "tk":
                if (this.tkSdkMap.get(this.loadKey) != null) {
                    this.tkSdkMap.get(this.loadKey).showInterstitial(activity);
                    break;
                }
                break;
            case "wm":
                if (this.wmSDKMap.get(this.loadKey) != null) {
                    this.wmSDKMap.get(this.loadKey).showInterstitial(activity);
                    break;
                }
                break;
            case "zf":
                if (this.zfSDKMap.get(this.loadKey) != null) {
                    this.zfSDKMap.get(this.loadKey).showInterstitial(activity);
                    break;
                }
                break;
            case "zy":
                if (this.octopusSDKMap.get(this.loadKey) != null) {
                    this.octopusSDKMap.get(this.loadKey).showInterstitial(activity);
                    break;
                }
                break;
            case "gdt":
                if (this.tencentSDKMap.get(this.loadKey) != null) {
                    this.tencentSDKMap.get(this.loadKey).showInterstitial(activity);
                    break;
                }
                break;
            case "sig":
                if (this.sigMobSDKMap.get(this.loadKey) != null) {
                    this.sigMobSDKMap.get(this.loadKey).showInterstitial(activity);
                    break;
                }
                break;
            case "sup":
                SupplySDK supplySDK = this.supplySDK;
                if (supplySDK != null) {
                    supplySDK.showInterstitial(activity);
                    break;
                }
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
                    case "bd":
                        if (this.bdSdkMap.get(strOptString2) != null) {
                            this.bdSdkMap.get(strOptString2).destroyInterstitial();
                            this.bdSdkMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "fw":
                        if (this.fwSDKMap.get(strOptString2) != null) {
                            this.fwSDKMap.get(strOptString2).destroyInterstitial();
                            this.fwSDKMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "gm":
                    case "csj":
                        if (this.ttSdkMap.get(strOptString2) != null) {
                            this.ttSdkMap.get(strOptString2).destroyInterstitial();
                            this.ttSdkMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "hx":
                        if (this.huiXSDKMap.get(strOptString2) != null) {
                            this.huiXSDKMap.get(strOptString2).destroyInterstitial();
                            this.huiXSDKMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "jt":
                        if (this.jtSDKMap.get(strOptString2) != null) {
                            this.jtSDKMap.get(strOptString2).destroyInterstitial();
                            this.jtSDKMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "jy":
                        if (this.jySDKMap.get(strOptString2) != null) {
                            this.jySDKMap.get(strOptString2).destroyInterstitial();
                            this.jySDKMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "ks":
                        if (this.ksSdkMap.get(strOptString2) != null) {
                            this.ksSdkMap.get(strOptString2).destroyInterstitial();
                            this.ksSdkMap.remove(strOptString2);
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
                            this.tkSdkMap.get(strOptString2).destroyInterstitial();
                            this.tkSdkMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "wm":
                        if (this.wmSDKMap.get(strOptString2) != null) {
                            this.wmSDKMap.get(strOptString2).destroyInterstitial();
                            this.wmSDKMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "zy":
                        if (this.octopusSDKMap.get(strOptString2) != null) {
                            this.octopusSDKMap.get(strOptString2).destroyInterstitial();
                            this.octopusSDKMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "gdt":
                        if (this.tencentSDKMap.get(strOptString2) != null) {
                            this.tencentSDKMap.get(strOptString2).destroyInterstitial();
                            this.tencentSDKMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "sig":
                        if (this.sigMobSDKMap.get(strOptString2) != null) {
                            this.sigMobSDKMap.get(strOptString2).destroyInterstitial();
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
