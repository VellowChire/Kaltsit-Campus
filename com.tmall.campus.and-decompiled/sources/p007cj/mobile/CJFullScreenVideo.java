package p007cj.mobile;

import android.app.Activity;
import android.os.Handler;
import android.text.TextUtils;
import com.anythink.core.common.p157m.p160b.C4875g;
import com.taobao.android.weex_framework.event.MUSEvent;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import p007cj.mobile.listener.CJFullListener;
import p007cj.mobile.p010ad.BDSDK;
import p007cj.mobile.p010ad.KSSDK;
import p007cj.mobile.p010ad.SigMobSDK;
import p007cj.mobile.p010ad.TTSDK;
import p007cj.mobile.p010ad.TencentSDK;
import p007cj.mobile.utils.Common;
import p007cj.mobile.utils.HttpCallback;
import p007cj.mobile.utils.HttpCommon;
import p007cj.mobile.utils.HttpUtils;
import p007cj.mobile.utils.LogUtils;
import p007cj.mobile.utils.NewLoadItemListener;
import p007cj.mobile.utils.SPUtils;

/* JADX INFO: loaded from: classes.dex */
public class CJFullScreenVideo {
    public Activity activity;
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
    public Handler handlerSort;
    public boolean isBiddingError;
    public boolean isBiddingResult;
    public boolean isFallsError;
    public boolean isOnLoad;
    public CJFullListener listener;
    public boolean loadIsBidding;
    public String loadKey;
    public int mId;
    public String requestId;
    public boolean secondIsBidding;
    public int secondPrice;
    public String secondType;
    public long startTime;
    public final String adTypeStr = "fullScreen";
    public int loadNoSim = 1;
    public int parallelNum = 6;
    public Map<String, TencentSDK> tencentSDKMap = new HashMap();
    public Map<String, TTSDK> ttSdkMap = new HashMap();
    public Map<String, KSSDK> ksSdkMap = new HashMap();
    public Map<String, BDSDK> bdSdkMap = new HashMap();
    public Map<String, SigMobSDK> sigMobSDKMap = new HashMap();
    public String loadSuccessType = "";
    public String adType = "";
    public int loadPrice = -1;
    public String secondLoadKey = "";
    public int timeOut = 10000;
    public boolean isTimeOut = false;
    public CJFullListener tempListener = new CJFullListener() { // from class: cj.mobile.CJFullScreenVideo.1
        @Override // p007cj.mobile.listener.CJFullListener
        public void onClick() {
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJFullScreenVideo.1.3
                @Override // java.lang.Runnable
                public void run() {
                    if (CJFullScreenVideo.this.listener != null) {
                        CJFullScreenVideo.this.listener.onClick();
                    }
                }
            });
        }

        @Override // p007cj.mobile.listener.CJFullListener
        public void onClose() {
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJFullScreenVideo.1.4
                @Override // java.lang.Runnable
                public void run() {
                    if (CJFullScreenVideo.this.listener != null) {
                        CJFullScreenVideo.this.listener.onClose();
                    }
                }
            });
        }

        @Override // p007cj.mobile.listener.CJFullListener
        public void onError(final String str, final String str2) {
            if (CJFullScreenVideo.this.isOnLoad) {
                return;
            }
            CJFullScreenVideo.this.isOnLoad = true;
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJFullScreenVideo.1.2
                @Override // java.lang.Runnable
                public void run() {
                    CJFullScreenVideo.this.biddingResult();
                    if (CJFullScreenVideo.this.listener != null) {
                        CJFullScreenVideo.this.listener.onError(str, str2);
                    }
                }
            });
        }

        @Override // p007cj.mobile.listener.CJFullListener
        public void onLoad() {
            if ((CJFullScreenVideo.this.biddingLoadSize > 0 || CJFullScreenVideo.this.fallsLoadSize > 0) && !CJFullScreenVideo.this.isTimeOut) {
                return;
            }
            if (((CJFullScreenVideo.this.fallsIndex < CJFullScreenVideo.this.fallsDataSize || CJFullScreenVideo.this.biddingIndex < CJFullScreenVideo.this.biddingDataSize) && !CJFullScreenVideo.this.isTimeOut) || CJFullScreenVideo.this.isOnLoad) {
                return;
            }
            if (CJFullScreenVideo.this.loadPrice >= 0) {
                CJFullScreenVideo.this.isOnLoad = true;
                Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJFullScreenVideo.1.6
                    @Override // java.lang.Runnable
                    public void run() {
                        CJFullScreenVideo.this.biddingResult();
                        CJFullScreenVideo cJFullScreenVideo = CJFullScreenVideo.this;
                        cJFullScreenVideo.adType = cJFullScreenVideo.loadSuccessType;
                        if (CJFullScreenVideo.this.listener != null) {
                            CJFullScreenVideo.this.listener.onLoad();
                        }
                    }
                });
            } else {
                CJFullScreenVideo.this.code = "CJ-10004";
                CJFullScreenVideo.this.errMsg = "广告填充失败，请稍后尝试~";
                CJFullScreenVideo.this.tempListener.onError(CJFullScreenVideo.this.code, CJFullScreenVideo.this.errMsg);
            }
        }

        @Override // p007cj.mobile.listener.CJFullListener
        public void onShow() {
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJFullScreenVideo.1.1
                @Override // java.lang.Runnable
                public void run() {
                    if (CJFullScreenVideo.this.listener != null) {
                        CJFullScreenVideo.this.listener.onShow();
                    }
                }
            });
        }

        @Override // p007cj.mobile.listener.CJFullListener
        public void onVideoEnd() {
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJFullScreenVideo.1.5
                @Override // java.lang.Runnable
                public void run() {
                    if (CJFullScreenVideo.this.listener != null) {
                        CJFullScreenVideo.this.listener.onVideoEnd();
                    }
                }
            });
        }

        @Override // p007cj.mobile.listener.CJFullListener
        public void onVideoStart() {
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJFullScreenVideo.1.7
                @Override // java.lang.Runnable
                public void run() {
                    if (CJFullScreenVideo.this.listener != null) {
                        CJFullScreenVideo.this.listener.onVideoStart();
                    }
                }
            });
        }
    };
    public Runnable runTimeOut = new Runnable() { // from class: cj.mobile.CJFullScreenVideo.3
        @Override // java.lang.Runnable
        public void run() {
            if (CJFullScreenVideo.this.isOnLoad) {
                return;
            }
            CJFullScreenVideo.this.isTimeOut = true;
            if (CJFullScreenVideo.this.loadPrice >= 0) {
                CJFullScreenVideo.this.tempListener.onLoad();
                return;
            }
            CJFullScreenVideo.this.code = "CJ-10008";
            CJFullScreenVideo.this.errMsg = "加载超时";
            CJFullScreenVideo.this.tempListener.onError(CJFullScreenVideo.this.code, CJFullScreenVideo.this.errMsg);
        }
    };
    public Runnable runFallsError = new Runnable() { // from class: cj.mobile.CJFullScreenVideo.4
        @Override // java.lang.Runnable
        public void run() {
            CJFullScreenVideo.this.isFallsError = true;
            if (CJFullScreenVideo.this.isBiddingError && CJFullScreenVideo.this.isFallsError && !CJFullScreenVideo.this.isOnLoad) {
                CJFullScreenVideo.this.tempListener.onError(CJFullScreenVideo.this.code, CJFullScreenVideo.this.errMsg);
            }
        }
    };
    public Runnable runBiddingError = new Runnable() { // from class: cj.mobile.CJFullScreenVideo.5
        @Override // java.lang.Runnable
        public void run() {
            CJFullScreenVideo.this.isBiddingError = true;
            if (CJFullScreenVideo.this.isBiddingError && CJFullScreenVideo.this.isFallsError && CJFullScreenVideo.this.loadPrice < 0) {
                CJFullScreenVideo.this.tempListener.onError(CJFullScreenVideo.this.code, CJFullScreenVideo.this.errMsg);
            }
        }
    };
    public Runnable runFallsSort = new Runnable() { // from class: cj.mobile.CJFullScreenVideo.6
        @Override // java.lang.Runnable
        public void run() {
            CJFullScreenVideo cJFullScreenVideo = CJFullScreenVideo.this;
            cJFullScreenVideo.sort(cJFullScreenVideo.fallsData, CJFullScreenVideo.this.fallsIndex, CJFullScreenVideo.this.parallelNum);
        }
    };
    public Runnable runBiddingSort = new Runnable() { // from class: cj.mobile.CJFullScreenVideo.7
        @Override // java.lang.Runnable
        public void run() {
            CJFullScreenVideo cJFullScreenVideo = CJFullScreenVideo.this;
            cJFullScreenVideo.sortBidding(cJFullScreenVideo.biddingData, CJFullScreenVideo.this.biddingIndex);
        }
    };
    public NewLoadItemListener ensureLoadItemListener = new NewLoadItemListener() { // from class: cj.mobile.CJFullScreenVideo.8
        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onError(String str, String str2) {
            if (CJFullScreenVideo.this.loadSuccessType.equals("destroy")) {
                return;
            }
            CJFullScreenVideo.this.fallsLoadSizeCut();
            if (CJFullScreenVideo.this.isTimeOut) {
                return;
            }
            if (CJFullScreenVideo.this.fallsLoadSize > 0 || CJFullScreenVideo.this.fallsIndex < CJFullScreenVideo.this.fallsDataSize || CJFullScreenVideo.this.loadPrice < 0) {
                CJFullScreenVideo.this.handlerSort.post(new Runnable() { // from class: cj.mobile.CJFullScreenVideo.8.1
                    @Override // java.lang.Runnable
                    public void run() {
                        CJFullScreenVideo cJFullScreenVideo = CJFullScreenVideo.this;
                        cJFullScreenVideo.sort(cJFullScreenVideo.fallsData, CJFullScreenVideo.this.fallsIndex, 1);
                    }
                });
            } else {
                CJFullScreenVideo.this.tempListener.onLoad();
            }
        }

        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onLoad(String str, String str2, int i) {
            LogUtils.logV("fullScreen-loadSuccess", str + "-" + str2);
            if (CJFullScreenVideo.this.loadSuccessType.equals("destroy")) {
                return;
            }
            CJFullScreenVideo.this.fallsLoadSizeCut();
            if (CJFullScreenVideo.this.isTimeOut) {
                return;
            }
            if (i > CJFullScreenVideo.this.loadPrice) {
                CJFullScreenVideo cJFullScreenVideo = CJFullScreenVideo.this;
                cJFullScreenVideo.secondType = cJFullScreenVideo.loadSuccessType;
                CJFullScreenVideo cJFullScreenVideo2 = CJFullScreenVideo.this;
                cJFullScreenVideo2.secondPrice = cJFullScreenVideo2.loadPrice;
                CJFullScreenVideo cJFullScreenVideo3 = CJFullScreenVideo.this;
                cJFullScreenVideo3.secondIsBidding = cJFullScreenVideo3.loadIsBidding;
                CJFullScreenVideo.this.loadIsBidding = false;
                CJFullScreenVideo cJFullScreenVideo4 = CJFullScreenVideo.this;
                cJFullScreenVideo4.secondLoadKey = cJFullScreenVideo4.loadKey;
                CJFullScreenVideo.this.loadPrice = i;
                CJFullScreenVideo.this.loadSuccessType = str;
                CJFullScreenVideo.this.loadKey = str2;
            }
            if (CJFullScreenVideo.this.fallsLoadSize <= 0) {
                CJFullScreenVideo.this.fallsDataSize = r3.fallsIndex - 1;
                CJFullScreenVideo.this.tempListener.onLoad();
            }
        }

        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onShow(int i) {
            if (i == 9) {
                CJFullScreenVideo.this.adType = Common.sigStr;
                return;
            }
            if (i == 13) {
                CJFullScreenVideo.this.adType = Common.csjStr;
                return;
            }
            if (i == 16) {
                CJFullScreenVideo.this.adType = "gdt";
                return;
            }
            if (i == 19) {
                CJFullScreenVideo.this.adType = "ks";
            } else if (i == 21) {
                CJFullScreenVideo.this.adType = Common.bdStr;
            } else {
                if (i != 27) {
                    return;
                }
                CJFullScreenVideo.this.adType = "as";
            }
        }
    };
    public final NewLoadItemListener biddingLoadItemListener = new NewLoadItemListener() { // from class: cj.mobile.CJFullScreenVideo.9
        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onError(String str, String str2) {
            CJFullScreenVideo.this.biddingLoadSizeCut();
            if (CJFullScreenVideo.this.loadSuccessType.equals("destroy") || CJFullScreenVideo.this.isTimeOut) {
                return;
            }
            if (CJFullScreenVideo.this.biddingLoadSize > 0 || CJFullScreenVideo.this.loadPrice < 0) {
                CJFullScreenVideo.this.handlerSort.post(CJFullScreenVideo.this.runBiddingSort);
            } else {
                CJFullScreenVideo.this.tempListener.onLoad();
            }
        }

        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onLoad(String str, String str2, int i) {
            LogUtils.logV("fullScreen-loadSuccess", str + "-" + str2);
            CJFullScreenVideo.this.biddingLoadSizeCut();
            if (CJFullScreenVideo.this.loadSuccessType.equals("destroy") || CJFullScreenVideo.this.isTimeOut) {
                return;
            }
            if (i > CJFullScreenVideo.this.loadPrice) {
                CJFullScreenVideo cJFullScreenVideo = CJFullScreenVideo.this;
                cJFullScreenVideo.secondType = cJFullScreenVideo.loadSuccessType;
                CJFullScreenVideo cJFullScreenVideo2 = CJFullScreenVideo.this;
                cJFullScreenVideo2.secondPrice = cJFullScreenVideo2.loadPrice;
                CJFullScreenVideo cJFullScreenVideo3 = CJFullScreenVideo.this;
                cJFullScreenVideo3.secondIsBidding = cJFullScreenVideo3.loadIsBidding;
                CJFullScreenVideo.this.loadIsBidding = true;
                CJFullScreenVideo cJFullScreenVideo4 = CJFullScreenVideo.this;
                cJFullScreenVideo4.secondLoadKey = cJFullScreenVideo4.loadKey;
                CJFullScreenVideo.this.loadPrice = i;
                CJFullScreenVideo.this.loadSuccessType = str;
                CJFullScreenVideo.this.loadKey = str2;
            }
            if (CJFullScreenVideo.this.biddingLoadSize <= 0) {
                CJFullScreenVideo.this.tempListener.onLoad();
            } else {
                CJFullScreenVideo.this.handlerSort.post(CJFullScreenVideo.this.runBiddingSort);
            }
        }

        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onShow(int i) {
            if (i == 9) {
                CJFullScreenVideo.this.adType = Common.sigStr;
                return;
            }
            if (i == 13) {
                CJFullScreenVideo.this.adType = Common.csjStr;
                return;
            }
            if (i == 16) {
                CJFullScreenVideo.this.adType = "gdt";
                return;
            }
            if (i == 19) {
                CJFullScreenVideo.this.adType = "ks";
            } else if (i == 21) {
                CJFullScreenVideo.this.adType = Common.bdStr;
            } else {
                if (i != 27) {
                    return;
                }
                CJFullScreenVideo.this.adType = "as";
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
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJFullScreenVideo.11
            @Override // java.lang.Runnable
            public void run() {
                if (CJFullScreenVideo.this.bdSdkMap.get(str) == null) {
                    CJFullScreenVideo.this.bdSdkMap.put(str, new BDSDK().setIsBidding(z));
                }
                ((BDSDK) CJFullScreenVideo.this.bdSdkMap.get(str)).setDeduct(CJFullScreenVideo.this.mId).setIsContendAppKey(str2).setPriceCpm(i).loadFull(CJFullScreenVideo.this.activity, CJFullScreenVideo.this.requestId, str, CJFullScreenVideo.this.cjPosId, CJFullScreenVideo.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadKS(final String str, final String str2, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJFullScreenVideo.13
            @Override // java.lang.Runnable
            public void run() {
                if (CJFullScreenVideo.this.ksSdkMap.get(str) == null) {
                    CJFullScreenVideo.this.ksSdkMap.put(str, new KSSDK().setIsBidding(z));
                }
                ((KSSDK) CJFullScreenVideo.this.ksSdkMap.get(str)).setDeduct(CJFullScreenVideo.this.mId).settAppKeyTemp(str2).setPriceCpm(i).loadFull(CJFullScreenVideo.this.activity, CJFullScreenVideo.this.requestId, str, CJFullScreenVideo.this.cjPosId, CJFullScreenVideo.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadQQ(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJFullScreenVideo.15
            @Override // java.lang.Runnable
            public void run() {
                if (CJFullScreenVideo.this.tencentSDKMap.get(str) == null) {
                    CJFullScreenVideo.this.tencentSDKMap.put(str, new TencentSDK().setIsBidding(z));
                }
                ((TencentSDK) CJFullScreenVideo.this.tencentSDKMap.get(str)).setDeduct(CJFullScreenVideo.this.mId).setPriceCpm(i).loadFull(CJFullScreenVideo.this.activity, CJFullScreenVideo.this.requestId, str, CJFullScreenVideo.this.cjPosId, CJFullScreenVideo.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadSIG(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJFullScreenVideo.12
            @Override // java.lang.Runnable
            public void run() {
                if (CJFullScreenVideo.this.sigMobSDKMap.get(str) == null) {
                    CJFullScreenVideo.this.sigMobSDKMap.put(str, new SigMobSDK().setIsBidding(z));
                }
                ((SigMobSDK) CJFullScreenVideo.this.sigMobSDKMap.get(str)).setDeduct(CJFullScreenVideo.this.mId).setPriceCpm(i).loadFullScreen(CJFullScreenVideo.this.activity, CJFullScreenVideo.this.requestId, str, CJFullScreenVideo.this.cjPosId, CJFullScreenVideo.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadTT(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJFullScreenVideo.14
            @Override // java.lang.Runnable
            public void run() {
                if (CJFullScreenVideo.this.ttSdkMap.get(str) == null) {
                    CJFullScreenVideo.this.ttSdkMap.put(str, new TTSDK().setIsBidding(z));
                }
                ((TTSDK) CJFullScreenVideo.this.ttSdkMap.get(str)).setDeduct(CJFullScreenVideo.this.mId).setPriceCpm(i).loadFull(CJFullScreenVideo.this.activity, str, CJFullScreenVideo.this.cjPosId, CJFullScreenVideo.this.requestId, CJFullScreenVideo.this.tempListener, newLoadItemListener);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sort(JSONArray jSONArray, int i, int i2) {
        String strOptString;
        int i3 = i2;
        int i4 = i;
        while (i4 < i + i3) {
            if (this.fallsDataSize - 1 < i4) {
                if (this.fallsLoadSize > 0 && this.loadPrice < 0 && this.fallsIndex >= this.fallsDataSize) {
                    this.code = "CJ-10004";
                    this.errMsg = "广告填充失败，请稍后尝试~";
                    Common.handlerCommon.post(this.runFallsError);
                }
                return;
            }
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i4);
            int i5 = i4 + 1;
            this.fallsIndex = i5;
            String strOptString2 = jSONObjectOptJSONObject.optString("plat");
            int iOptInt = jSONObjectOptJSONObject.optInt(AtomString.ATOM_EXT_sort);
            String strOptString3 = jSONObjectOptJSONObject.optString("id");
            if (strOptString2 != null && strOptString2.indexOf("-") > 0) {
                strOptString2 = strOptString2.substring(0, strOptString2.indexOf("-"));
            }
            int i6 = this.mId;
            if ((i6 != 0 ? (int) ((((double) iOptInt) * (10000.0d - ((double) i6))) / 10000.0d) : iOptInt) < this.loadPrice) {
                LogUtils.logV("fullScreen", "已有更高价格：" + strOptString2 + "-" + strOptString3);
                this.fallsDataSize = this.fallsIndex - 1;
                if (i4 == i) {
                    Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJFullScreenVideo.10
                        @Override // java.lang.Runnable
                        public void run() {
                            CJFullScreenVideo.this.tempListener.onLoad();
                        }
                    });
                    return;
                }
                return;
            }
            strOptString = jSONObjectOptJSONObject.optString("token");
            strOptString2.hashCode();
            switch (strOptString2) {
                case "bd":
                    if (TextUtils.isEmpty(strOptString3) || !Common.isLoadBD) {
                        i3++;
                        LogUtils.logV("fullScreen----" + strOptString2, "未初始化，跳过");
                        break;
                    } else {
                        loadBD(strOptString3.trim(), iOptInt, strOptString, false, this.ensureLoadItemListener);
                        break;
                    }
                    break;
                case "gm":
                    if (TextUtils.isEmpty(strOptString3) || !Common.isLoadGM) {
                        i3++;
                        LogUtils.logV("fullScreen----" + strOptString2, "未初始化，跳过");
                        break;
                    } else {
                        loadTT(strOptString3.trim(), iOptInt, false, this.ensureLoadItemListener);
                        break;
                    }
                    break;
                case "ks":
                    if (TextUtils.isEmpty(strOptString3) || !Common.isLoadKS) {
                        i3++;
                        LogUtils.logV("fullScreen----" + strOptString2, "未初始化，跳过");
                        break;
                    } else {
                        loadKS(strOptString3.trim(), strOptString, iOptInt, false, this.ensureLoadItemListener);
                        break;
                    }
                    break;
                case "csj":
                    if (TextUtils.isEmpty(strOptString3) || !Common.isLoadCSJ) {
                        i3++;
                        LogUtils.logV("fullScreen----" + strOptString2, "未初始化，跳过");
                        break;
                    } else {
                        loadTT(strOptString3.trim(), iOptInt, false, this.ensureLoadItemListener);
                        break;
                    }
                    break;
                case "gdt":
                    if (this.loadNoSim != 0 || Common.isHasSim != 0) {
                        if (!TextUtils.isEmpty(strOptString3) && Common.isLoadGDT) {
                            loadQQ(strOptString3.trim(), iOptInt, false, this.ensureLoadItemListener);
                        } else {
                            i3++;
                            LogUtils.logV("fullScreen----" + strOptString2, "未初始化，跳过");
                        }
                        break;
                    } else {
                        i3++;
                        LogUtils.logV("fullScreen----" + strOptString2, "无手机卡，跳过");
                        break;
                    }
                    break;
                case "sig":
                    if (TextUtils.isEmpty(strOptString3) || !Common.isLoadSIG) {
                        i3++;
                        LogUtils.logV("fullScreen----" + strOptString2, "未初始化，跳过");
                        break;
                    } else {
                        loadSIG(strOptString3.trim(), iOptInt, false, this.ensureLoadItemListener);
                        break;
                    }
                    break;
                default:
                    i3++;
                    LogUtils.logV("fullScreen----" + strOptString2, "不在正规渠道内，请联系广告商且提供log日志");
                    break;
            }
            if (this.fallsLoadSize >= this.parallelNum) {
                return;
            } else {
                i4 = i5;
            }
        }
        if (this.fallsLoadSize > 0) {
            return;
        }
        this.code = "CJ-10004";
        this.errMsg = "广告填充失败，请稍后尝试~";
        Common.handlerCommon.post(this.runFallsError);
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
                case "bd":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadBD) {
                        LogUtils.logV("fullScreen----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadBD(strOptString2.trim(), iOptInt, strOptString3, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "gm":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadGM) {
                        LogUtils.logV("fullScreen----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadTT(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "ks":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadKS) {
                        LogUtils.logV("fullScreen----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadKS(strOptString2.trim(), strOptString3, iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "csj":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadCSJ) {
                        LogUtils.logV("fullScreen----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadTT(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "gdt":
                    if (this.loadNoSim != 0 || Common.isHasSim != 0) {
                        if (!TextUtils.isEmpty(strOptString2) && Common.isLoadGDT) {
                            loadQQ(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        } else {
                            LogUtils.logV("fullScreen----" + strOptString, "未初始化，跳过");
                        }
                        break;
                    } else {
                        LogUtils.logV("fullScreen----" + strOptString, "无手机卡，跳过");
                        break;
                    }
                    break;
                case "sig":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadSIG) {
                        LogUtils.logV("fullScreen----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadSIG(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                default:
                    LogUtils.logV("fullScreen----" + strOptString, "不在正规渠道内，请联系广告商且提供log日志");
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
            LogUtils.logI("fullScreen-http", this.requestId + "-" + this.parallelNum);
            if (Common.initState != 1) {
                this.handlerSort.post(this.runFallsSort);
                this.handlerSort.post(this.runBiddingSort);
            } else {
                LogUtils.logV("fullScreen", "waitInit");
                this.handlerSort.postDelayed(this.runFallsSort, 200L);
                this.handlerSort.postDelayed(this.runBiddingSort, 200L);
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
        Common.setLastAdInfo(this.activity, this.cjPosId, this.loadSuccessType, i);
        HttpUtils.sendHttpTask(this.activity, this.cjPosId, this.mId, this.requestId, System.currentTimeMillis() - this.startTime);
        for (Map.Entry<String, TencentSDK> entry : this.tencentSDKMap.entrySet()) {
            TencentSDK value = entry.getValue();
            if (entry.getKey().equals(this.loadKey)) {
                value.biddingSuccess(i2);
            } else {
                value.biddingFail(i, this.loadIsBidding, this.loadSuccessType);
            }
        }
        for (Map.Entry<String, KSSDK> entry2 : this.ksSdkMap.entrySet()) {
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
        for (Map.Entry<String, BDSDK> entry4 : this.bdSdkMap.entrySet()) {
            BDSDK value4 = entry4.getValue();
            if (entry4.getKey().equals(this.loadKey)) {
                value4.biddingSuccess(i2);
            } else {
                value4.biddingFail(i);
            }
        }
    }

    public void destroy() {
        this.loadSuccessType = "destroy";
        this.loadKey = "";
        this.activity = null;
        Iterator<Map.Entry<String, TTSDK>> it = this.ttSdkMap.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().destroyFullScreen();
        }
        this.ttSdkMap.clear();
        Iterator<Map.Entry<String, TencentSDK>> it2 = this.tencentSDKMap.entrySet().iterator();
        while (it2.hasNext()) {
            it2.next().getValue().destroyFullScoreen();
        }
        this.tencentSDKMap.clear();
        Iterator<Map.Entry<String, KSSDK>> it3 = this.ksSdkMap.entrySet().iterator();
        while (it3.hasNext()) {
            it3.next().getValue().destroyFullScreen();
        }
        this.ksSdkMap.clear();
        Iterator<Map.Entry<String, SigMobSDK>> it4 = this.sigMobSDKMap.entrySet().iterator();
        while (it4.hasNext()) {
            it4.next().getValue().destroyFullScreen();
        }
        this.sigMobSDKMap.clear();
        Iterator<Map.Entry<String, BDSDK>> it5 = this.bdSdkMap.entrySet().iterator();
        while (it5.hasNext()) {
            it5.next().getValue().destroyFullScreen();
        }
        this.bdSdkMap.clear();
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

    public void loadAd(final Activity activity, String str, CJFullListener cJFullListener) {
        if (!Common.isInit) {
            cJFullListener.onError("CJ-10005", "请检查初始化是否成功");
            return;
        }
        this.activity = activity;
        this.cjPosId = str;
        this.listener = cJFullListener;
        initData();
        this.startTime = System.currentTimeMillis();
        LogUtils.logI("开始调用fullScreen", str);
        final String string = SPUtils.getString(activity, "ad" + this.cjPosId);
        if (!string.equals("")) {
            toJson(string, "");
        }
        Common.handlerCommon.removeCallbacks(this.runTimeOut);
        Common.handlerCommon.postDelayed(this.runTimeOut, this.timeOut);
        HashMap map = new HashMap();
        map.put("appKey", Common.appKey);
        map.put("advertId", str);
        HttpUtils.httpPost(activity, HttpCommon.Http_getAd, map, new HttpCallback() { // from class: cj.mobile.CJFullScreenVideo.2
            @Override // p007cj.mobile.utils.HttpCallback
            public void onError(IOException iOException) {
                if (string.equals("")) {
                    CJFullScreenVideo.this.code = "CJ-10001";
                    CJFullScreenVideo.this.errMsg = "网络状态较差，请稍后重试~";
                    Common.handlerCommon.post(CJFullScreenVideo.this.runFallsError);
                    Common.handlerCommon.post(CJFullScreenVideo.this.runBiddingError);
                }
            }

            @Override // p007cj.mobile.utils.HttpCallback
            public void onSuccess(String str2) {
                if (string.equals("")) {
                    CJFullScreenVideo.this.toJson(str2, Common.createRequestId());
                }
                SPUtils.putString(activity, "ad" + CJFullScreenVideo.this.cjPosId, str2);
            }
        });
    }

    public void showAd(Activity activity) {
        if (this.loadSuccessType.equals("destroy")) {
            return;
        }
        biddingResult();
        LogUtils.logV("fullScreen-show", this.loadSuccessType + "-" + this.loadKey);
        String str = this.loadSuccessType;
        if (str == null || str.equals("")) {
            this.listener.onError("CJ-10007", "请先确认load成功，再进行展示");
            return;
        }
        String str2 = this.loadSuccessType;
        str2.hashCode();
        switch (str2) {
            case "bd":
                this.bdSdkMap.get(this.loadKey).showFull();
                break;
            case "gm":
            case "csj":
                this.ttSdkMap.get(this.loadKey).showFullScreen(activity);
                break;
            case "ks":
                this.ksSdkMap.get(this.loadKey).showFullAd(activity);
                break;
            case "gdt":
                this.tencentSDKMap.get(this.loadKey).showFullAd(activity);
                break;
            case "sig":
                this.sigMobSDKMap.get(this.loadKey).showFullScreen(activity);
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
                            this.bdSdkMap.get(strOptString2).destroyFullScreen();
                            this.bdSdkMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "gm":
                    case "csj":
                        if (this.ttSdkMap.get(strOptString2) != null) {
                            this.ttSdkMap.get(strOptString2).destroyFullScreen();
                            this.ttSdkMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "ks":
                        if (this.ksSdkMap.get(strOptString2) != null) {
                            this.ksSdkMap.get(strOptString2).destroyFullScreen();
                            this.ksSdkMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "gdt":
                        if (this.tencentSDKMap.get(strOptString2) != null) {
                            this.tencentSDKMap.get(strOptString2).destroyFullScoreen();
                            this.tencentSDKMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "sig":
                        if (this.sigMobSDKMap.get(strOptString2) != null) {
                            this.sigMobSDKMap.get(strOptString2).destroyFullScreen();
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
