package p007cj.mobile;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.anythink.core.common.p157m.p160b.C4875g;
import com.taobao.android.weex_framework.event.MUSEvent;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import p007cj.mobile.listener.CJRewardListener;
import p007cj.mobile.p010ad.BDSDK;
import p007cj.mobile.p010ad.FWSDK;
import p007cj.mobile.p010ad.HuiXSDK;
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
import p007cj.mobile.utils.Common;
import p007cj.mobile.utils.CommonSet;
import p007cj.mobile.utils.HttpCallback;
import p007cj.mobile.utils.HttpCommon;
import p007cj.mobile.utils.HttpUtils;
import p007cj.mobile.utils.LogUtils;
import p007cj.mobile.utils.NewLoadItemListener;
import p007cj.mobile.utils.SPUtils;

/* JADX INFO: loaded from: classes.dex */
public class CJRewardVideo {
    public static CJRewardVideo cjRewardVideo;
    public JSONArray biddingData;
    public int biddingDataSize;
    public int biddingIndex;
    public int biddingLoadSize;
    public String cjPosId;
    public String code;
    public Context context;
    public String errMsg;
    public String extend;
    public JSONArray fallsData;
    public int fallsDataSize;
    public int fallsIndex;
    public int fallsLoadSize;
    public int full_padding;
    public Handler handlerSort;
    public boolean isBiddingError;
    public boolean isBiddingResult;
    public boolean isFallsError;
    public boolean isLoading;
    public boolean isOnLoad;
    public boolean isServiceShow;
    public boolean isShowPadding;
    public CJRewardListener listener;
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
    public String userId;
    public final String adTypeStr = "reward";
    public int loadNoSim = 1;
    public int parallelNum = 6;
    public boolean isPreLoad = true;
    public boolean isVideoSound = true;
    public CJRewardListener tempListener = new CJRewardListener() { // from class: cj.mobile.CJRewardVideo.1
        @Override // p007cj.mobile.listener.CJRewardListener
        public void onClick() {
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJRewardVideo.1.3
                @Override // java.lang.Runnable
                public void run() {
                    if (CJRewardVideo.this.listener != null) {
                        CJRewardVideo.this.listener.onClick();
                    }
                }
            });
        }

        @Override // p007cj.mobile.listener.CJRewardListener
        public void onClose() {
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJRewardVideo.1.4
                @Override // java.lang.Runnable
                public void run() {
                    if (CJRewardVideo.this.listener != null) {
                        CJRewardVideo.this.listener.onClose();
                    }
                }
            });
        }

        @Override // p007cj.mobile.listener.CJRewardListener
        public void onError(final String str, final String str2) {
            if (CJRewardVideo.this.isOnLoad) {
                return;
            }
            CJRewardVideo.this.isLoading = false;
            CJRewardVideo.this.isOnLoad = true;
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJRewardVideo.1.2
                @Override // java.lang.Runnable
                public void run() {
                    CJRewardVideo.this.biddingResult();
                    if (CJRewardVideo.this.listener != null) {
                        CJRewardVideo.this.listener.onError(str, str2);
                    }
                }
            });
        }

        @Override // p007cj.mobile.listener.CJRewardListener
        public void onLoad() {
            if ((CJRewardVideo.this.biddingLoadSize > 0 || CJRewardVideo.this.fallsLoadSize > 0) && !CJRewardVideo.this.isTimeOut) {
                return;
            }
            if (((CJRewardVideo.this.fallsIndex < CJRewardVideo.this.fallsDataSize || CJRewardVideo.this.biddingIndex < CJRewardVideo.this.biddingDataSize) && !CJRewardVideo.this.isTimeOut) || CJRewardVideo.this.isOnLoad) {
                return;
            }
            if (CJRewardVideo.this.loadPrice < 0) {
                CJRewardVideo.this.code = "CJ-10004";
                CJRewardVideo.this.errMsg = "广告填充失败，请稍后尝试~";
                CJRewardVideo.this.tempListener.onError(CJRewardVideo.this.code, CJRewardVideo.this.errMsg);
            } else {
                CJRewardVideo.this.isLoading = false;
                CJRewardVideo.this.isOnLoad = true;
                Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJRewardVideo.1.6
                    @Override // java.lang.Runnable
                    public void run() {
                        CJRewardVideo.this.biddingResult();
                        CJRewardVideo cJRewardVideo = CJRewardVideo.this;
                        cJRewardVideo.adType = cJRewardVideo.loadSuccessType;
                        if (CJRewardVideo.this.listener != null) {
                            CJRewardVideo.this.listener.onLoad();
                        }
                    }
                });
            }
        }

        @Override // p007cj.mobile.listener.CJRewardListener
        public void onReward(final String str) {
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJRewardVideo.1.8
                @Override // java.lang.Runnable
                public void run() {
                    if (CJRewardVideo.this.listener != null) {
                        CJRewardVideo.this.listener.onReward(str);
                    }
                }
            });
        }

        @Override // p007cj.mobile.listener.CJRewardListener
        public void onShow() {
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJRewardVideo.1.1
                @Override // java.lang.Runnable
                public void run() {
                    if (CJRewardVideo.this.listener != null) {
                        CJRewardVideo.this.listener.onShow();
                        if (CJRewardVideo.this.isPreLoad) {
                            CJRewardVideo.this.proLoad.sendEmptyMessageDelayed(1, 2000L);
                        }
                    }
                }
            });
        }

        @Override // p007cj.mobile.listener.CJRewardListener
        public void onVideoEnd() {
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJRewardVideo.1.5
                @Override // java.lang.Runnable
                public void run() {
                    if (CJRewardVideo.this.listener != null) {
                        CJRewardVideo.this.listener.onVideoEnd();
                    }
                }
            });
        }

        @Override // p007cj.mobile.listener.CJRewardListener
        public void onVideoStart() {
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJRewardVideo.1.7
                @Override // java.lang.Runnable
                public void run() {
                    if (CJRewardVideo.this.listener != null) {
                        CJRewardVideo.this.listener.onVideoStart();
                    }
                }
            });
        }
    };
    public HashMap<String, TencentSDK> tencentSDKMap = new HashMap<>();
    public HashMap<String, TTSDK> ttSDKMap = new HashMap<>();
    public HashMap<String, KSSDK> ksSDKMap = new HashMap<>();
    public HashMap<String, SigMobSDK> sigMobSDKMap = new HashMap<>();
    public HashMap<String, BDSDK> bdSDKMap = new HashMap<>();
    public HashMap<String, QuMengSDK> quMengSDKMap = new HashMap<>();
    public HashMap<String, TaKuSDK> tkSdkMap = new HashMap<>();
    public HashMap<String, OctopusSDK> octopusSDKMap = new HashMap<>();
    public HashMap<String, JYSDK> jySDKMap = new HashMap<>();
    public HashMap<String, WangMSDK> wmSDKMap = new HashMap<>();
    public HashMap<String, HuiXSDK> huiXSDKMap = new HashMap<>();
    public HashMap<String, FWSDK> fwSDKMap = new HashMap<>();
    public HashMap<String, QXSDK> qxSDKMap = new HashMap<>();
    public int loadPrice = -1;
    public String secondLoadKey = "";
    public String adType = "";
    public int timeOut = 10000;
    public boolean isTimeOut = false;
    public Handler proLoad = new Handler(Looper.getMainLooper()) { // from class: cj.mobile.CJRewardVideo.2
        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            CJRewardVideo cJRewardVideo = CJRewardVideo.this;
            cJRewardVideo.loadAd(cJRewardVideo.cjPosId);
        }
    };
    public Runnable runTimeOut = new Runnable() { // from class: cj.mobile.CJRewardVideo.4
        @Override // java.lang.Runnable
        public void run() {
            if (CJRewardVideo.this.isOnLoad) {
                return;
            }
            CJRewardVideo.this.isTimeOut = true;
            if (CJRewardVideo.this.loadPrice >= 0) {
                CJRewardVideo.this.tempListener.onLoad();
                return;
            }
            CJRewardVideo.this.code = "CJ-10008";
            CJRewardVideo.this.errMsg = "加载超时";
            CJRewardVideo.this.tempListener.onError(CJRewardVideo.this.code, CJRewardVideo.this.errMsg);
        }
    };
    public Runnable runFallsError = new Runnable() { // from class: cj.mobile.CJRewardVideo.5
        @Override // java.lang.Runnable
        public void run() {
            CJRewardVideo.this.isFallsError = true;
            if (CJRewardVideo.this.isBiddingError && CJRewardVideo.this.isFallsError && !CJRewardVideo.this.isOnLoad) {
                CJRewardVideo.this.tempListener.onError(CJRewardVideo.this.code, CJRewardVideo.this.errMsg);
            }
        }
    };
    public Runnable runBiddingError = new Runnable() { // from class: cj.mobile.CJRewardVideo.6
        @Override // java.lang.Runnable
        public void run() {
            CJRewardVideo.this.isBiddingError = true;
            if (CJRewardVideo.this.isBiddingError && CJRewardVideo.this.isFallsError && CJRewardVideo.this.loadPrice < 0) {
                CJRewardVideo.this.tempListener.onError(CJRewardVideo.this.code, CJRewardVideo.this.errMsg);
            }
        }
    };
    public Runnable runSortFirst = new Runnable() { // from class: cj.mobile.CJRewardVideo.7
        @Override // java.lang.Runnable
        public void run() {
            if (Common.initState == 2) {
                CJRewardVideo.this.handlerSort.post(CJRewardVideo.this.runBiddingSort);
                CJRewardVideo.this.handlerSort.post(CJRewardVideo.this.runFallsSort);
            } else {
                if (CJRewardVideo.this.isOnLoad) {
                    return;
                }
                LogUtils.logV("reward", "waitInit");
                CJRewardVideo.this.handlerSort.postDelayed(CJRewardVideo.this.runSortFirst, 200L);
            }
        }
    };
    public Runnable runFallsSort = new Runnable() { // from class: cj.mobile.CJRewardVideo.8
        @Override // java.lang.Runnable
        public void run() {
            CJRewardVideo cJRewardVideo = CJRewardVideo.this;
            cJRewardVideo.sort(cJRewardVideo.fallsData, CJRewardVideo.this.fallsIndex, CJRewardVideo.this.parallelNum);
        }
    };
    public Runnable runBiddingSort = new Runnable() { // from class: cj.mobile.CJRewardVideo.9
        @Override // java.lang.Runnable
        public void run() {
            CJRewardVideo cJRewardVideo = CJRewardVideo.this;
            cJRewardVideo.sortBidding(cJRewardVideo.biddingData, CJRewardVideo.this.biddingIndex);
        }
    };
    public final NewLoadItemListener ensureLoadItemListener = new NewLoadItemListener() { // from class: cj.mobile.CJRewardVideo.10
        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onError(String str, String str2) {
            if (CJRewardVideo.this.loadSuccessType.equals("destroy")) {
                return;
            }
            CJRewardVideo.this.fallsLoadSizeCut();
            if (CJRewardVideo.this.isTimeOut) {
                return;
            }
            if (CJRewardVideo.this.fallsLoadSize > 0 || CJRewardVideo.this.fallsIndex < CJRewardVideo.this.fallsDataSize || CJRewardVideo.this.loadPrice < 0) {
                CJRewardVideo.this.handlerSort.post(new Runnable() { // from class: cj.mobile.CJRewardVideo.10.1
                    @Override // java.lang.Runnable
                    public void run() {
                        CJRewardVideo cJRewardVideo = CJRewardVideo.this;
                        cJRewardVideo.sort(cJRewardVideo.fallsData, CJRewardVideo.this.fallsIndex, 1);
                    }
                });
            } else {
                CJRewardVideo.this.tempListener.onLoad();
            }
        }

        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onLoad(String str, String str2, int i) {
            LogUtils.logV("reward-loadSuccess", str + "-" + str2);
            CJRewardVideo.this.fallsLoadSizeCut();
            if (CJRewardVideo.this.loadSuccessType.equals("destroy") || CJRewardVideo.this.isTimeOut) {
                return;
            }
            if (i > CJRewardVideo.this.loadPrice) {
                CJRewardVideo cJRewardVideo = CJRewardVideo.this;
                cJRewardVideo.secondType = cJRewardVideo.loadSuccessType;
                CJRewardVideo cJRewardVideo2 = CJRewardVideo.this;
                cJRewardVideo2.secondPrice = cJRewardVideo2.loadPrice;
                CJRewardVideo cJRewardVideo3 = CJRewardVideo.this;
                cJRewardVideo3.secondIsBidding = cJRewardVideo3.loadIsBidding;
                CJRewardVideo.this.loadIsBidding = false;
                CJRewardVideo cJRewardVideo4 = CJRewardVideo.this;
                cJRewardVideo4.secondLoadKey = cJRewardVideo4.loadKey;
                CJRewardVideo.this.loadPrice = i;
                CJRewardVideo.this.loadSuccessType = str;
                CJRewardVideo.this.loadKey = str2;
            }
            if (CJRewardVideo.this.fallsLoadSize <= 0) {
                LogUtils.logV("reward", "-fallsLoadSize<=0");
                CJRewardVideo.this.fallsDataSize = r3.fallsIndex - 1;
                CJRewardVideo.this.tempListener.onLoad();
            }
        }

        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onShow(int i) {
            if (i == 9) {
                CJRewardVideo.this.adType = Common.sigStr;
                return;
            }
            if (i == 13) {
                CJRewardVideo.this.adType = Common.csjStr;
                return;
            }
            if (i == 16) {
                CJRewardVideo.this.adType = "gdt";
                return;
            }
            if (i == 19) {
                CJRewardVideo.this.adType = "ks";
            } else if (i == 21) {
                CJRewardVideo.this.adType = Common.bdStr;
            } else {
                if (i != 27) {
                    return;
                }
                CJRewardVideo.this.adType = "as";
            }
        }
    };
    public final NewLoadItemListener biddingLoadItemListener = new NewLoadItemListener() { // from class: cj.mobile.CJRewardVideo.11
        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onError(String str, String str2) {
            CJRewardVideo.this.biddingLoadSizeCut();
            if (CJRewardVideo.this.loadSuccessType.equals("destroy") || CJRewardVideo.this.isTimeOut) {
                return;
            }
            if (CJRewardVideo.this.biddingLoadSize > 0 || CJRewardVideo.this.loadPrice < 0) {
                CJRewardVideo.this.handlerSort.post(CJRewardVideo.this.runBiddingSort);
            } else {
                CJRewardVideo.this.tempListener.onLoad();
            }
        }

        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onLoad(String str, String str2, int i) {
            LogUtils.logV("reward-loadSuccess", str + "-" + str2);
            CJRewardVideo.this.biddingLoadSizeCut();
            if (CJRewardVideo.this.loadSuccessType.equals("destroy") || CJRewardVideo.this.isTimeOut) {
                return;
            }
            if (i > CJRewardVideo.this.loadPrice) {
                CJRewardVideo cJRewardVideo = CJRewardVideo.this;
                cJRewardVideo.secondType = cJRewardVideo.loadSuccessType;
                CJRewardVideo cJRewardVideo2 = CJRewardVideo.this;
                cJRewardVideo2.secondPrice = cJRewardVideo2.loadPrice;
                CJRewardVideo cJRewardVideo3 = CJRewardVideo.this;
                cJRewardVideo3.secondIsBidding = cJRewardVideo3.loadIsBidding;
                CJRewardVideo.this.loadIsBidding = true;
                CJRewardVideo cJRewardVideo4 = CJRewardVideo.this;
                cJRewardVideo4.secondLoadKey = cJRewardVideo4.loadKey;
                CJRewardVideo.this.loadPrice = i;
                CJRewardVideo.this.loadSuccessType = str;
                CJRewardVideo.this.loadKey = str2;
            }
            if (CJRewardVideo.this.biddingLoadSize <= 0) {
                CJRewardVideo.this.tempListener.onLoad();
            } else {
                CJRewardVideo.this.handlerSort.post(CJRewardVideo.this.runBiddingSort);
            }
        }

        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onShow(int i) {
            if (i == 9) {
                CJRewardVideo.this.adType = Common.sigStr;
                return;
            }
            if (i == 13) {
                CJRewardVideo.this.adType = Common.csjStr;
                return;
            }
            if (i == 16) {
                CJRewardVideo.this.adType = "gdt";
                return;
            }
            if (i == 19) {
                CJRewardVideo.this.adType = "ks";
            } else if (i == 21) {
                CJRewardVideo.this.adType = Common.bdStr;
            } else {
                if (i != 27) {
                    return;
                }
                CJRewardVideo.this.adType = "as";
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

    public static CJRewardVideo getInstance() {
        if (cjRewardVideo == null) {
            cjRewardVideo = new CJRewardVideo();
        }
        return cjRewardVideo;
    }

    private void loadBD(final String str, final int i, final String str2, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJRewardVideo.21
            @Override // java.lang.Runnable
            public void run() {
                CJRewardVideo.this.bdSDKMap.put(str, new BDSDK().setIsBidding(z));
                ((BDSDK) CJRewardVideo.this.bdSDKMap.get(str)).setDeduct(CJRewardVideo.this.mId).setIsContendAppKey(str2).setPriceCpm(i).loadReward(CJRewardVideo.this.context, str, CJRewardVideo.this.cjPosId, CJRewardVideo.this.requestId, CJRewardVideo.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadFW(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJRewardVideo.14
            @Override // java.lang.Runnable
            public void run() {
                CJRewardVideo.this.fwSDKMap.put(str, new FWSDK().setIsBidding(z));
                ((FWSDK) CJRewardVideo.this.fwSDKMap.get(str)).setPriceCpm(i).setIsVideoSound(CJRewardVideo.this.isVideoSound).setDeduct(CJRewardVideo.this.mId).loadReward(CJRewardVideo.this.context, CJRewardVideo.this.cjPosId, str, CJRewardVideo.this.requestId, CJRewardVideo.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadHX(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJRewardVideo.15
            @Override // java.lang.Runnable
            public void run() {
                CJRewardVideo.this.huiXSDKMap.put(str, new HuiXSDK().setIsBidding(z));
                ((HuiXSDK) CJRewardVideo.this.huiXSDKMap.get(str)).setPriceCpm(i).setDeduct(CJRewardVideo.this.mId).loadReward(CJRewardVideo.this.context, CJRewardVideo.this.cjPosId, str, CJRewardVideo.this.requestId, CJRewardVideo.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadJY(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJRewardVideo.17
            @Override // java.lang.Runnable
            public void run() {
                CJRewardVideo.this.jySDKMap.put(str, new JYSDK().setIsBidding(z));
                ((JYSDK) CJRewardVideo.this.jySDKMap.get(str)).setPriceCpm(i).setIsVideoSound(CJRewardVideo.this.isVideoSound).setDeduct(CJRewardVideo.this.mId).loadReward(CJRewardVideo.this.context, CJRewardVideo.this.cjPosId, str, CJRewardVideo.this.requestId, CJRewardVideo.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadKS(final String str, final int i, final String str2, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJRewardVideo.24
            @Override // java.lang.Runnable
            public void run() {
                CJRewardVideo.this.ksSDKMap.put(str, new KSSDK().setIsBidding(z));
                ((KSSDK) CJRewardVideo.this.ksSDKMap.get(str)).setDeduct(CJRewardVideo.this.mId).settAppKeyTemp(str2).setPriceCpm(i).loadReward(CJRewardVideo.this.context, CJRewardVideo.this.requestId, str, CJRewardVideo.this.cjPosId, CJRewardVideo.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadQM(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJRewardVideo.20
            @Override // java.lang.Runnable
            public void run() {
                CJRewardVideo.this.quMengSDKMap.put(str, new QuMengSDK().setIsBidding(z));
                ((QuMengSDK) CJRewardVideo.this.quMengSDKMap.get(str)).setDeduct(CJRewardVideo.this.mId).setPriceCpm(i).loadRewardVideo(CJRewardVideo.this.context, str, CJRewardVideo.this.cjPosId, CJRewardVideo.this.requestId, CJRewardVideo.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadQQ(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJRewardVideo.26
            @Override // java.lang.Runnable
            public void run() {
                CJRewardVideo.this.tencentSDKMap.put(str, new TencentSDK().setIsBidding(z));
                ((TencentSDK) CJRewardVideo.this.tencentSDKMap.get(str)).setDeduct(CJRewardVideo.this.mId).setIsVideoSound(CJRewardVideo.this.isVideoSound).setPriceCpm(i).loadReward(CJRewardVideo.this.context, str, CJRewardVideo.this.cjPosId, CJRewardVideo.this.requestId, CJRewardVideo.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadQX(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJRewardVideo.13
            @Override // java.lang.Runnable
            public void run() {
                CJRewardVideo.this.qxSDKMap.put(str, new QXSDK().setIsBidding(z));
                ((QXSDK) CJRewardVideo.this.qxSDKMap.get(str)).setPriceCpm(i).setIsVideoSound(CJRewardVideo.this.isVideoSound).setDeduct(CJRewardVideo.this.mId).loadRewardVideo(CJRewardVideo.this.context, CJRewardVideo.this.cjPosId, str, CJRewardVideo.this.requestId, CJRewardVideo.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadSIG(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJRewardVideo.23
            @Override // java.lang.Runnable
            public void run() {
                CJRewardVideo.this.sigMobSDKMap.put(str, new SigMobSDK().setIsBidding(z));
                ((SigMobSDK) CJRewardVideo.this.sigMobSDKMap.get(str)).setDeduct(CJRewardVideo.this.mId).setPriceCpm(i).loadReward(CJRewardVideo.this.context, CJRewardVideo.this.requestId, str, CJRewardVideo.this.cjPosId, CJRewardVideo.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadTK(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJRewardVideo.19
            @Override // java.lang.Runnable
            public void run() {
                CJRewardVideo.this.tkSdkMap.put(str, new TaKuSDK().setIsBidding(z));
                ((TaKuSDK) CJRewardVideo.this.tkSdkMap.get(str)).setPriceCpm(i).setDeduct(CJRewardVideo.this.mId).loadRewardVideo(CJRewardVideo.this.context, CJRewardVideo.this.cjPosId, CJRewardVideo.this.requestId, str, CJRewardVideo.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadTT(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJRewardVideo.25
            @Override // java.lang.Runnable
            public void run() {
                CJRewardVideo.this.ttSDKMap.put(str, new TTSDK().setIsBidding(z));
                ((TTSDK) CJRewardVideo.this.ttSDKMap.get(str)).setDeduct(CJRewardVideo.this.mId).setPriceCpm(i).loadReward(CJRewardVideo.this.context, str, CJRewardVideo.this.cjPosId, CJRewardVideo.this.requestId, CJRewardVideo.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadWM(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJRewardVideo.16
            @Override // java.lang.Runnable
            public void run() {
                CJRewardVideo.this.wmSDKMap.put(str, new WangMSDK().setIsBidding(z));
                ((WangMSDK) CJRewardVideo.this.wmSDKMap.get(str)).setPriceCpm(i).setIsVideoSound(CJRewardVideo.this.isVideoSound).setDeduct(CJRewardVideo.this.mId).loadReward(CJRewardVideo.this.context, CJRewardVideo.this.cjPosId, str, CJRewardVideo.this.requestId, CJRewardVideo.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadZY(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJRewardVideo.18
            @Override // java.lang.Runnable
            public void run() {
                CJRewardVideo.this.octopusSDKMap.put(str, new OctopusSDK().setIsBidding(z));
                ((OctopusSDK) CJRewardVideo.this.octopusSDKMap.get(str)).setPriceCpm(i).setDeduct(CJRewardVideo.this.mId).loadRewardVideo(CJRewardVideo.this.context, CJRewardVideo.this.cjPosId, str, CJRewardVideo.this.requestId, CJRewardVideo.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void showSupply(final int i, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(false);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJRewardVideo.22
            @Override // java.lang.Runnable
            public void run() {
                CJRewardVideo.this.supplySDK = new SupplySDK();
                CJRewardVideo.this.supplySDK.setFullPadding(i).setIsVideoSound(CJRewardVideo.this.isVideoSound).loadReward(CJRewardVideo.this.context, CJRewardVideo.this.cjPosId, CJRewardVideo.this.requestId, CJRewardVideo.this.tempListener, newLoadItemListener);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0444, code lost:
    
        if (r19.fallsLoadSize <= 0) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0446, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x0447, code lost:
    
        r0 = r19.full_padding;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x0449, code lost:
    
        if (r0 < 1) goto L193;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x044d, code lost:
    
        if (r19.isShowPadding != false) goto L193;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x044f, code lost:
    
        r19.isShowPadding = true;
        showSupply(r0, r19.ensureLoadItemListener);
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x0456, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x0459, code lost:
    
        if (r19.loadPrice >= 0) goto L219;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x045b, code lost:
    
        if (r0 >= 1) goto L220;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x0461, code lost:
    
        if (r19.fallsIndex < r19.fallsDataSize) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x0463, code lost:
    
        r19.code = "CJ-10004";
        r19.errMsg = "广告填充失败，请稍后尝试~";
        p007cj.mobile.utils.Common.handlerCommon.post(r19.runFallsError);
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x0473, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void sort(JSONArray jSONArray, int i, int i2) {
        String str;
        int i3;
        if (this.context == null) {
            this.code = "CJ-10006";
            this.errMsg = "context为null";
            Common.handlerCommon.post(this.runFallsError);
            return;
        }
        int i4 = i2;
        int i5 = i;
        while (true) {
            if (i5 < i + i4 && this.fallsDataSize - 1 >= i5) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i5);
                int i6 = i5 + 1;
                this.fallsIndex = i6;
                String strOptString = jSONObjectOptJSONObject.optString("plat");
                int iOptInt = jSONObjectOptJSONObject.optInt(AtomString.ATOM_EXT_sort);
                String strOptString2 = jSONObjectOptJSONObject.optString("id");
                if (strOptString != null && strOptString.indexOf("-") > 0) {
                    strOptString = strOptString.substring(0, strOptString.indexOf("-"));
                }
                String strOptString3 = jSONObjectOptJSONObject.optString("token");
                int i7 = this.mId;
                if (i7 != 0) {
                    str = strOptString3;
                    i3 = (int) ((((double) iOptInt) * (10000.0d - ((double) i7))) / 10000.0d);
                } else {
                    str = strOptString3;
                    i3 = iOptInt;
                }
                if (i3 < this.loadPrice) {
                    LogUtils.logV("reward", "已有更高价格：" + strOptString + "-" + strOptString2);
                    this.fallsDataSize = this.fallsIndex - 1;
                    if (i5 == i) {
                        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJRewardVideo.12
                            @Override // java.lang.Runnable
                            public void run() {
                                CJRewardVideo.this.tempListener.onLoad();
                            }
                        });
                        return;
                    }
                    return;
                }
                strOptString.hashCode();
                switch (strOptString) {
                    case "bd":
                        if (TextUtils.isEmpty(strOptString2) || !Common.isLoadBD) {
                            i4++;
                            LogUtils.logV("reward----" + strOptString, "未初始化，跳过");
                            break;
                        } else {
                            loadBD(strOptString2.trim(), iOptInt, str, false, this.ensureLoadItemListener);
                            break;
                        }
                        break;
                    case "fw":
                        if (TextUtils.isEmpty(strOptString2) || !Common.isLoadFW) {
                            i4++;
                            LogUtils.logV("reward----" + strOptString, "未初始化，跳过");
                            break;
                        } else {
                            loadFW(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                            break;
                        }
                        break;
                    case "gm":
                        if (TextUtils.isEmpty(strOptString2) || !Common.isLoadGM) {
                            i4++;
                            LogUtils.logV("reward----" + strOptString, "未初始化，跳过");
                            break;
                        } else {
                            loadTT(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                            break;
                        }
                        break;
                    case "hx":
                        if (TextUtils.isEmpty(strOptString2) || !Common.isLoadHX) {
                            i4++;
                            LogUtils.logV("reward----" + strOptString, "未初始化，跳过");
                            break;
                        } else {
                            loadHX(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                            break;
                        }
                        break;
                    case "jy":
                        if (TextUtils.isEmpty(strOptString2) || !Common.isLoadJY) {
                            i4++;
                            LogUtils.logV("reward----" + strOptString, "未初始化，跳过");
                            break;
                        } else {
                            loadJY(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                            break;
                        }
                        break;
                    case "ks":
                        if (TextUtils.isEmpty(strOptString2) || !Common.isLoadKS) {
                            i4++;
                            LogUtils.logV("reward----" + strOptString, "未初始化，跳过");
                            break;
                        } else {
                            loadKS(strOptString2.trim(), iOptInt, str, false, this.ensureLoadItemListener);
                            break;
                        }
                        break;
                    case "qm":
                        if (TextUtils.isEmpty(strOptString2) || !Common.isLoadQM) {
                            i4++;
                            LogUtils.logV("reward----" + strOptString, "未初始化，跳过");
                            break;
                        } else {
                            loadQM(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                            break;
                        }
                        break;
                    case "qx":
                        if (TextUtils.isEmpty(strOptString2) || !Common.isLoadQX) {
                            i4++;
                            LogUtils.logV("reward----" + strOptString, "未初始化，跳过");
                            break;
                        } else {
                            loadQX(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                            break;
                        }
                        break;
                    case "tk":
                        if (TextUtils.isEmpty(strOptString2) || !Common.isLoadTK) {
                            i4++;
                            LogUtils.logV("reward----" + strOptString, "未初始化，跳过");
                            break;
                        } else {
                            loadTK(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                            break;
                        }
                        break;
                    case "wm":
                        if (TextUtils.isEmpty(strOptString2) || !Common.isLoadWM) {
                            i4++;
                            LogUtils.logV("reward----" + strOptString, "未初始化，跳过");
                            break;
                        } else {
                            loadWM(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                            break;
                        }
                        break;
                    case "zy":
                        if (TextUtils.isEmpty(strOptString2) || !Common.isLoadZY) {
                            i4++;
                            LogUtils.logV("reward----" + strOptString, "未初始化，跳过");
                            break;
                        } else {
                            loadZY(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                            break;
                        }
                        break;
                    case "csj":
                        if (TextUtils.isEmpty(strOptString2) || !Common.isLoadCSJ) {
                            i4++;
                            LogUtils.logV("reward----" + strOptString, "未初始化，跳过");
                            break;
                        } else {
                            loadTT(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                            break;
                        }
                        break;
                    case "gdt":
                        if (this.loadNoSim != 0 || Common.isHasSim != 0) {
                            if (Common.maxGDTRewardCount <= SPUtils.getGDTCount(this.context)) {
                                i4++;
                                LogUtils.logV("reward----" + strOptString, "优量汇已达到次数限制，不再请求优量汇广告");
                            } else if (!TextUtils.isEmpty(strOptString2) && Common.isLoadGDT) {
                                loadQQ(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                            } else {
                                i4++;
                                LogUtils.logV("reward----" + strOptString, "未初始化，跳过");
                            }
                            break;
                        } else {
                            i4++;
                            LogUtils.logV("reward----" + strOptString, "无手机卡，跳过");
                            break;
                        }
                        break;
                    case "sig":
                        if (TextUtils.isEmpty(strOptString2) || !Common.isLoadSIG) {
                            i4++;
                            LogUtils.logV("reward----" + strOptString, "未初始化，跳过");
                            break;
                        } else {
                            loadSIG(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
                            break;
                        }
                        break;
                    default:
                        i4++;
                        LogUtils.logV("reward----" + strOptString, "不在正规渠道内，请联系广告商且提供log日志");
                        break;
                }
                if (this.fallsLoadSize >= this.parallelNum) {
                    return;
                } else {
                    i5 = i6;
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
                case "bd":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadBD) {
                        LogUtils.logV("reward----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadBD(strOptString2.trim(), iOptInt, strOptString3, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "fw":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadFW) {
                        LogUtils.logV("reward----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadFW(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "gm":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadGM) {
                        LogUtils.logV("reward----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadTT(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "hx":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadHX) {
                        LogUtils.logV("reward----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadHX(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "jy":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadJY) {
                        LogUtils.logV("reward----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadJY(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "ks":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadKS) {
                        LogUtils.logV("reward----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadKS(strOptString2.trim(), iOptInt, strOptString3, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "qm":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadQM) {
                        LogUtils.logV("reward----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadQM(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "qx":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadQX) {
                        LogUtils.logV("reward----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadQX(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "tk":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadTK) {
                        LogUtils.logV("reward----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadTK(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "wm":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadWM) {
                        LogUtils.logV("reward----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadWM(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "zy":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadZY) {
                        LogUtils.logV("reward----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadZY(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "csj":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadCSJ) {
                        LogUtils.logV("reward----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadTT(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "gdt":
                    if (this.loadNoSim != 0 || Common.isHasSim != 0) {
                        if (Common.maxGDTRewardCount <= SPUtils.getGDTCount(this.context)) {
                            LogUtils.logV("reward----" + strOptString, "优量汇已达到次数限制，不再请求优量汇广告");
                        } else if (!TextUtils.isEmpty(strOptString2) && Common.isLoadGDT) {
                            loadQQ(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        } else {
                            LogUtils.logV("reward----" + strOptString, "未初始化，跳过");
                        }
                        break;
                    } else {
                        LogUtils.logV("reward----" + strOptString, "无手机卡，跳过");
                        break;
                    }
                    break;
                case "sig":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadSIG) {
                        LogUtils.logV("reward----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadSIG(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                default:
                    LogUtils.logV("reward----" + strOptString, "不在正规渠道内，请联系广告商且提供log日志");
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
            LogUtils.logI("reward-http", this.requestId + "-" + this.parallelNum + "-" + this.loadNoSim);
            if (Common.initState == 1) {
                LogUtils.logV("reward", "waitInit");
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
        HttpUtils.sendHttpTask(this.context, this.cjPosId, this.mId, this.requestId, System.currentTimeMillis() - this.startTime);
        LogUtils.logV("reward", "sendTask");
        Common.setLastAdInfo(this.context, this.cjPosId, this.loadSuccessType, i);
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
            BDSDK value4 = entry4.getValue();
            if (entry4.getKey().equals(this.loadKey)) {
                value4.biddingSuccess(i2);
            } else {
                value4.biddingFail(i);
            }
        }
        for (Map.Entry<String, QuMengSDK> entry5 : this.quMengSDKMap.entrySet()) {
            QuMengSDK value5 = entry5.getValue();
            if (entry5.getKey().equals(this.loadKey)) {
                value5.biddingSuccess(i2);
            } else {
                value5.biddingFail(i, this.loadSuccessType);
            }
        }
        for (Map.Entry<String, OctopusSDK> entry6 : this.octopusSDKMap.entrySet()) {
            OctopusSDK value6 = entry6.getValue();
            if (entry6.getKey().equals(this.loadKey)) {
                value6.biddingSuccess(i2);
            } else {
                value6.biddingFail(i, this.loadSuccessType);
            }
        }
        for (Map.Entry<String, JYSDK> entry7 : this.jySDKMap.entrySet()) {
            JYSDK value7 = entry7.getValue();
            if (entry7.getKey().equals(this.loadKey)) {
                value7.biddingSuccess(i2);
            } else {
                value7.biddingFail(i, this.loadSuccessType);
            }
        }
        for (Map.Entry<String, WangMSDK> entry8 : this.wmSDKMap.entrySet()) {
            WangMSDK value8 = entry8.getValue();
            if (entry8.getKey().equals(this.loadKey)) {
                value8.biddingSuccess();
            }
        }
        for (Map.Entry<String, HuiXSDK> entry9 : this.huiXSDKMap.entrySet()) {
            HuiXSDK value9 = entry9.getValue();
            if (entry9.getKey().equals(this.loadKey)) {
                value9.biddingSuccess(i);
            } else {
                value9.biddingFail(i, this.loadSuccessType);
            }
        }
    }

    public void destroy() {
        this.loadSuccessType = "destroy";
        this.loadKey = "";
        this.biddingDataSize = 0;
        this.fallsDataSize = 0;
        this.context = null;
        Iterator<Map.Entry<String, TencentSDK>> it = this.tencentSDKMap.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().destroyReward();
        }
        Iterator<Map.Entry<String, BDSDK>> it2 = this.bdSDKMap.entrySet().iterator();
        while (it2.hasNext()) {
            it2.next().getValue().destroyReward();
        }
        Iterator<Map.Entry<String, TTSDK>> it3 = this.ttSDKMap.entrySet().iterator();
        while (it3.hasNext()) {
            it3.next().getValue().destroyReward();
        }
        Iterator<Map.Entry<String, KSSDK>> it4 = this.ksSDKMap.entrySet().iterator();
        while (it4.hasNext()) {
            it4.next().getValue().destroyReward();
        }
        Iterator<Map.Entry<String, SigMobSDK>> it5 = this.sigMobSDKMap.entrySet().iterator();
        while (it5.hasNext()) {
            it5.next().getValue().destroyReward();
        }
        Iterator<Map.Entry<String, QuMengSDK>> it6 = this.quMengSDKMap.entrySet().iterator();
        while (it6.hasNext()) {
            it6.next().getValue().destroy();
        }
        Iterator<Map.Entry<String, OctopusSDK>> it7 = this.octopusSDKMap.entrySet().iterator();
        while (it7.hasNext()) {
            it7.next().getValue().destroyReward();
        }
        Iterator<Map.Entry<String, WangMSDK>> it8 = this.wmSDKMap.entrySet().iterator();
        while (it8.hasNext()) {
            it8.next().getValue().destroyReward();
        }
        Iterator<Map.Entry<String, HuiXSDK>> it9 = this.huiXSDKMap.entrySet().iterator();
        while (it9.hasNext()) {
            it9.next().getValue().destroyReward();
        }
        this.huiXSDKMap.clear();
        this.bdSDKMap.clear();
        this.tencentSDKMap.clear();
        this.ttSDKMap.clear();
        this.sigMobSDKMap.clear();
        this.quMengSDKMap.clear();
        this.ksSDKMap.clear();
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
        this.isLoading = true;
        Common.ThreadFallsStart();
        this.handlerSort = new Handler(Common.threadFallsSort.getLooper());
    }

    public boolean isLoading() {
        return this.isLoading;
    }

    public boolean isValid() {
        String str = this.loadSuccessType;
        return (str == null || str.equals("") || this.loadSuccessType.equals("destroy")) ? false : true;
    }

    public void loadAd(String str) {
        str.equals(this.cjPosId);
        this.cjPosId = str;
        initData();
        new CommonSet().initSecret();
        this.startTime = System.currentTimeMillis();
        LogUtils.logI("开始调用Reward", str);
        if (!SPUtils.getString(this.context, "ad" + this.cjPosId).equals("")) {
            toJson(SPUtils.getString(this.context, "ad" + this.cjPosId), "");
        }
        Common.handlerCommon.removeCallbacks(this.runTimeOut);
        Common.handlerCommon.postDelayed(this.runTimeOut, this.timeOut);
        HashMap map = new HashMap();
        map.put("appKey", Common.appKey);
        map.put("advertId", str);
        HttpUtils.httpPost(this.context, HttpCommon.Http_getAd, map, new HttpCallback() { // from class: cj.mobile.CJRewardVideo.3
            @Override // p007cj.mobile.utils.HttpCallback
            public void onError(IOException iOException) {
                if (SPUtils.getString(CJRewardVideo.this.context, "ad" + CJRewardVideo.this.cjPosId).equals("")) {
                    CJRewardVideo.this.code = "CJ-10001";
                    CJRewardVideo.this.errMsg = "网络状态较差，请稍后重试~";
                    Common.handlerCommon.post(CJRewardVideo.this.runFallsError);
                    Common.handlerCommon.post(CJRewardVideo.this.runBiddingError);
                }
            }

            @Override // p007cj.mobile.utils.HttpCallback
            public void onSuccess(String str2) {
                if (SPUtils.getString(CJRewardVideo.this.context, "ad" + CJRewardVideo.this.cjPosId).equals("")) {
                    CJRewardVideo.this.toJson(str2, Common.createRequestId());
                }
                SPUtils.putString(CJRewardVideo.this.context, "ad" + CJRewardVideo.this.cjPosId, str2);
            }
        });
    }

    public CJRewardVideo setCjPosId(String str) {
        this.cjPosId = str;
        return this;
    }

    public CJRewardVideo setExtend(String str) {
        this.extend = str;
        return this;
    }

    public CJRewardVideo setIsPreLoad(boolean z) {
        this.isPreLoad = z;
        return this;
    }

    public CJRewardVideo setIsServiceShow(boolean z) {
        this.isServiceShow = z;
        return this;
    }

    public CJRewardVideo setIsVideoSound(boolean z) {
        this.isVideoSound = z;
        return this;
    }

    public CJRewardVideo setListener(CJRewardListener cJRewardListener) {
        this.listener = cJRewardListener;
        return this;
    }

    public CJRewardVideo setMainActivity(Context context) {
        this.context = context;
        return this;
    }

    public CJRewardVideo setUserId(String str) {
        this.userId = str;
        return this;
    }

    public void showAd(Activity activity) {
        if (this.loadSuccessType.equals("destroy")) {
            return;
        }
        biddingResult();
        LogUtils.logV("reward-show", this.loadSuccessType + "-" + this.loadKey);
        String str = this.loadSuccessType;
        if (str == null || str.equals("")) {
            this.tempListener.onError("CJ-10007", "请先确认load成功，再进行展示");
            return;
        }
        String str2 = this.loadSuccessType;
        str2.hashCode();
        switch (str2) {
            case "bd":
                this.bdSDKMap.get(this.loadKey).setIsServiceShow(this.isServiceShow).setInfo(this.userId, this.extend);
                this.bdSDKMap.get(this.loadKey).showReward(activity);
                break;
            case "fw":
                this.fwSDKMap.get(this.loadKey).setIsServiceShow(this.isServiceShow).setInfo(this.userId, this.extend);
                this.fwSDKMap.get(this.loadKey).showReward(activity);
                break;
            case "gm":
            case "csj":
                this.ttSDKMap.get(this.loadKey).setIsServiceShow(this.isServiceShow).setInfo(this.userId, this.extend);
                this.ttSDKMap.get(this.loadKey).showRewardAd(activity);
                break;
            case "hx":
                this.huiXSDKMap.get(this.loadKey).setIsServiceShow(this.isServiceShow).setInfo(this.userId, this.extend);
                this.huiXSDKMap.get(this.loadKey).showReward(activity);
                break;
            case "jy":
                this.jySDKMap.get(this.loadKey).setIsServiceShow(this.isServiceShow).setInfo(this.userId, this.extend);
                this.jySDKMap.get(this.loadKey).showReward(activity);
                break;
            case "ks":
                this.ksSDKMap.get(this.loadKey).setIsServiceShow(this.isServiceShow).setInfo(this.userId, this.extend).setIsVideoSound(this.isVideoSound);
                this.ksSDKMap.get(this.loadKey).showRewardAd(activity);
                break;
            case "qm":
                this.quMengSDKMap.get(this.loadKey).setIsServiceShow(this.isServiceShow).setInfo(this.userId, this.extend);
                this.quMengSDKMap.get(this.loadKey).showReward(activity);
                break;
            case "qx":
                this.qxSDKMap.get(this.loadKey).setIsServiceShow(this.isServiceShow).setInfo(this.userId, this.extend);
                this.qxSDKMap.get(this.loadKey).showRewardVideo(activity);
                break;
            case "tk":
                this.tkSdkMap.get(this.loadKey).setIsServiceShow(this.isServiceShow).setInfo(this.userId, this.extend);
                this.tkSdkMap.get(this.loadKey).showReward(activity);
                break;
            case "wm":
                this.wmSDKMap.get(this.loadKey).setIsServiceShow(this.isServiceShow).setInfo(this.userId, this.extend);
                this.wmSDKMap.get(this.loadKey).showReward(activity);
                break;
            case "zy":
                this.octopusSDKMap.get(this.loadKey).setIsServiceShow(this.isServiceShow).setInfo(this.userId, this.extend);
                this.octopusSDKMap.get(this.loadKey).showReward(activity);
                break;
            case "gdt":
                this.tencentSDKMap.get(this.loadKey).setIsServiceShow(this.isServiceShow).setInfo(this.userId, this.extend);
                this.tencentSDKMap.get(this.loadKey).showReward(activity);
                break;
            case "sig":
                this.sigMobSDKMap.get(this.loadKey).setIsServiceShow(this.isServiceShow).setInfo(this.userId, this.extend);
                this.sigMobSDKMap.get(this.loadKey).showRewardAd(activity);
                break;
            case "sup":
                this.supplySDK.setIsServiceShow(this.isServiceShow).setInfo(this.userId, this.extend);
                this.supplySDK.showReward(activity);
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
                        if (this.bdSDKMap.get(strOptString2) != null) {
                            this.bdSDKMap.get(strOptString2).destroyReward();
                            this.bdSDKMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "gm":
                    case "csj":
                        if (this.ttSDKMap.get(strOptString2) != null) {
                            this.ttSDKMap.get(strOptString2).destroyReward();
                            this.ttSDKMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "ks":
                        if (this.ksSDKMap.get(strOptString2) != null) {
                            this.ksSDKMap.get(strOptString2).destroyReward();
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
                            this.tkSdkMap.get(strOptString2).destroyReward();
                            this.tkSdkMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "wm":
                        if (this.wmSDKMap.get(strOptString2) != null) {
                            this.wmSDKMap.get(strOptString2).destroyReward();
                            this.wmSDKMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "zy":
                        if (this.octopusSDKMap.get(strOptString2) != null) {
                            this.octopusSDKMap.get(strOptString2).destroyReward();
                            this.octopusSDKMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "gdt":
                        if (this.tencentSDKMap.get(strOptString2) != null) {
                            this.tencentSDKMap.get(strOptString2).destroyReward();
                            this.tencentSDKMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "sig":
                        if (this.sigMobSDKMap.get(strOptString2) != null) {
                            this.sigMobSDKMap.get(strOptString2).destroyReward();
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
