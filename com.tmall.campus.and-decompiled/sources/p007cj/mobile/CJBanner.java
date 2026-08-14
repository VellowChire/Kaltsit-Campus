package p007cj.mobile;

import android.app.Activity;
import android.os.Handler;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.anythink.core.common.p157m.p160b.C4875g;
import com.taobao.android.weex_framework.event.MUSEvent;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import p007cj.mobile.listener.CJBannerListener;
import p007cj.mobile.p010ad.BDSDK;
import p007cj.mobile.p010ad.FWSDK;
import p007cj.mobile.p010ad.JYSDK;
import p007cj.mobile.p010ad.KSSDK;
import p007cj.mobile.p010ad.OctopusSDK;
import p007cj.mobile.p010ad.QuMengSDK;
import p007cj.mobile.p010ad.TTSDK;
import p007cj.mobile.p010ad.TaKuSDK;
import p007cj.mobile.p010ad.TencentSDK;
import p007cj.mobile.utils.Common;
import p007cj.mobile.utils.HttpCallback;
import p007cj.mobile.utils.HttpCommon;
import p007cj.mobile.utils.HttpUtils;
import p007cj.mobile.utils.LogUtils;
import p007cj.mobile.utils.NewLoadItemListener;
import p007cj.mobile.utils.SPUtils;

/* JADX INFO: loaded from: classes.dex */
public class CJBanner {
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
    public int height;
    public boolean isBiddingError;
    public boolean isBiddingResult;
    public boolean isFallsError;
    public boolean isOnLoad;
    public boolean isShowPadding;
    public CJBannerListener listener;
    public boolean loadIsBidding;
    public String loadKey;
    public String loadSuccessType;
    public int mId;
    public String requestId;
    public int secondPrice;
    public long startTime;
    public int width;
    public final String adTypeStr = "banner";
    public int parallelNum = 6;
    public String adType = "";
    public int loadPrice = -1;
    public CJBannerListener tempListener = new CJBannerListener() { // from class: cj.mobile.CJBanner.1
        @Override // p007cj.mobile.listener.CJBannerListener
        public void onClick() {
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJBanner.1.4
                @Override // java.lang.Runnable
                public void run() {
                    if (CJBanner.this.listener != null) {
                        CJBanner.this.listener.onClick();
                    }
                }
            });
        }

        @Override // p007cj.mobile.listener.CJBannerListener
        public void onClose() {
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJBanner.1.5
                @Override // java.lang.Runnable
                public void run() {
                    if (CJBanner.this.listener != null) {
                        CJBanner.this.listener.onClose();
                    }
                }
            });
        }

        @Override // p007cj.mobile.listener.CJBannerListener
        public void onError(final String str, final String str2) {
            if (CJBanner.this.isOnLoad) {
                return;
            }
            CJBanner.this.isOnLoad = true;
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJBanner.1.2
                @Override // java.lang.Runnable
                public void run() {
                    CJBanner.this.biddingResult();
                    if (CJBanner.this.listener != null) {
                        CJBanner.this.listener.onError(str, str2);
                    }
                }
            });
        }

        @Override // p007cj.mobile.listener.CJBannerListener
        public void onLoad() {
            if ((CJBanner.this.biddingLoadSize > 0 || CJBanner.this.fallsLoadSize > 0) && !CJBanner.this.isTimeOut) {
                return;
            }
            if (((CJBanner.this.fallsIndex < CJBanner.this.fallsDataSize || CJBanner.this.biddingIndex < CJBanner.this.biddingDataSize) && !CJBanner.this.isTimeOut) || CJBanner.this.isOnLoad) {
                return;
            }
            if (CJBanner.this.loadPrice >= 0) {
                CJBanner.this.isOnLoad = true;
                Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJBanner.1.3
                    @Override // java.lang.Runnable
                    public void run() {
                        CJBanner.this.biddingResult();
                        CJBanner cJBanner = CJBanner.this;
                        cJBanner.adType = cJBanner.loadSuccessType;
                        if (CJBanner.this.listener != null) {
                            CJBanner.this.listener.onLoad();
                        }
                    }
                });
            } else {
                CJBanner.this.code = "CJ-10004";
                CJBanner.this.errMsg = "广告填充失败，请稍后尝试~";
                CJBanner.this.tempListener.onError(CJBanner.this.code, CJBanner.this.errMsg);
            }
        }

        @Override // p007cj.mobile.listener.CJBannerListener
        public void onShow() {
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJBanner.1.1
                @Override // java.lang.Runnable
                public void run() {
                    if (CJBanner.this.listener != null) {
                        CJBanner.this.listener.onShow();
                    }
                }
            });
        }
    };
    public Map<String, TTSDK> ttSdkMap = new HashMap();
    public Map<String, TencentSDK> tencentSDKMap = new HashMap();
    public Map<String, TaKuSDK> tkSDKMap = new HashMap();
    public Map<String, KSSDK> ksSDKMap = new HashMap();
    public Map<String, QuMengSDK> qmSDKMap = new HashMap();
    public Map<String, BDSDK> bdSDKMap = new HashMap();
    public Map<String, JYSDK> jySDKMap = new HashMap();
    public Map<String, OctopusSDK> octopusSDKMap = new HashMap();
    public Map<String, FWSDK> fwSDKMap = new HashMap();
    public int timeOut = 10000;
    public boolean isTimeOut = false;
    public Runnable runTimeOut = new Runnable() { // from class: cj.mobile.CJBanner.3
        @Override // java.lang.Runnable
        public void run() {
            if (CJBanner.this.isOnLoad) {
                return;
            }
            CJBanner.this.isTimeOut = true;
            if (CJBanner.this.loadPrice >= 0) {
                CJBanner.this.tempListener.onLoad();
                return;
            }
            CJBanner.this.code = "CJ-10008";
            CJBanner.this.errMsg = "加载超时";
            CJBanner.this.tempListener.onError(CJBanner.this.code, CJBanner.this.errMsg);
        }
    };
    public Runnable runFallsError = new Runnable() { // from class: cj.mobile.CJBanner.4
        @Override // java.lang.Runnable
        public void run() {
            CJBanner.this.isFallsError = true;
            if (CJBanner.this.isBiddingError && CJBanner.this.isFallsError && !CJBanner.this.isOnLoad) {
                CJBanner.this.tempListener.onError(CJBanner.this.code, CJBanner.this.errMsg);
            }
        }
    };
    public Runnable runBiddingError = new Runnable() { // from class: cj.mobile.CJBanner.5
        @Override // java.lang.Runnable
        public void run() {
            CJBanner.this.isBiddingError = true;
            if (CJBanner.this.isBiddingError && CJBanner.this.isFallsError && CJBanner.this.loadPrice < 0) {
                CJBanner.this.tempListener.onError(CJBanner.this.code, CJBanner.this.errMsg);
            }
        }
    };
    public Runnable runSortFirst = new Runnable() { // from class: cj.mobile.CJBanner.6
        @Override // java.lang.Runnable
        public void run() {
            if (Common.initState == 2) {
                CJBanner.this.handlerSort.post(CJBanner.this.runBiddingSort);
                CJBanner.this.handlerSort.post(CJBanner.this.runFallsSort);
            } else {
                if (CJBanner.this.isOnLoad) {
                    return;
                }
                LogUtils.logV("banner", "waitInit");
                CJBanner.this.handlerSort.postDelayed(CJBanner.this.runSortFirst, 200L);
            }
        }
    };
    public Runnable runFallsSort = new Runnable() { // from class: cj.mobile.CJBanner.7
        @Override // java.lang.Runnable
        public void run() {
            CJBanner cJBanner = CJBanner.this;
            cJBanner.sort(cJBanner.fallsData, CJBanner.this.fallsIndex, CJBanner.this.parallelNum);
        }
    };
    public Runnable runBiddingSort = new Runnable() { // from class: cj.mobile.CJBanner.8
        @Override // java.lang.Runnable
        public void run() {
            CJBanner cJBanner = CJBanner.this;
            cJBanner.sortBidding(cJBanner.biddingData, CJBanner.this.biddingIndex);
        }
    };
    public NewLoadItemListener ensureLoadItemListener = new NewLoadItemListener() { // from class: cj.mobile.CJBanner.9
        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onError(String str, String str2) {
            if (CJBanner.this.loadSuccessType.equals("destroy")) {
                return;
            }
            CJBanner.this.fallsLoadSizeCut();
            if (CJBanner.this.isTimeOut) {
                return;
            }
            if (CJBanner.this.fallsLoadSize > 0 || CJBanner.this.fallsIndex < CJBanner.this.fallsDataSize || CJBanner.this.loadPrice < 0) {
                CJBanner.this.handlerSort.post(new Runnable() { // from class: cj.mobile.CJBanner.9.1
                    @Override // java.lang.Runnable
                    public void run() {
                        CJBanner cJBanner = CJBanner.this;
                        cJBanner.sort(cJBanner.fallsData, CJBanner.this.fallsIndex, 1);
                    }
                });
            } else {
                CJBanner.this.tempListener.onLoad();
            }
        }

        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onLoad(String str, String str2, int i) {
            LogUtils.logV("banner-loadSuccess", str + "-" + str2);
            if (CJBanner.this.loadSuccessType.equals("destroy")) {
                return;
            }
            CJBanner.this.fallsLoadSizeCut();
            if (CJBanner.this.isTimeOut) {
                return;
            }
            if (i > CJBanner.this.loadPrice) {
                CJBanner cJBanner = CJBanner.this;
                cJBanner.secondPrice = cJBanner.loadPrice;
                CJBanner.this.loadIsBidding = false;
                CJBanner.this.loadPrice = i;
                CJBanner.this.loadSuccessType = str;
                CJBanner.this.loadKey = str2;
            }
            if (CJBanner.this.fallsLoadSize <= 0) {
                CJBanner.this.fallsDataSize = r3.fallsIndex - 1;
                CJBanner.this.tempListener.onLoad();
            }
        }

        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onShow(int i) {
            if (i == 9) {
                CJBanner.this.adType = Common.sigStr;
                return;
            }
            if (i == 13) {
                CJBanner.this.adType = Common.csjStr;
                return;
            }
            if (i == 16) {
                CJBanner.this.adType = "gdt";
                return;
            }
            if (i == 19) {
                CJBanner.this.adType = "ks";
            } else if (i == 21) {
                CJBanner.this.adType = Common.bdStr;
            } else {
                if (i != 27) {
                    return;
                }
                CJBanner.this.adType = "as";
            }
        }
    };
    public final NewLoadItemListener biddingLoadItemListener = new NewLoadItemListener() { // from class: cj.mobile.CJBanner.10
        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onError(String str, String str2) {
            CJBanner.this.biddingLoadSizeCut();
            if (CJBanner.this.loadSuccessType.equals("destroy") || CJBanner.this.isTimeOut) {
                return;
            }
            if (CJBanner.this.biddingLoadSize > 0 || CJBanner.this.loadPrice < 0) {
                CJBanner.this.handlerSort.post(CJBanner.this.runBiddingSort);
            } else {
                CJBanner.this.tempListener.onLoad();
            }
        }

        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onLoad(String str, String str2, int i) {
            LogUtils.logV("banner-loadSuccess", str + "-" + str2);
            CJBanner.this.biddingLoadSizeCut();
            if (CJBanner.this.loadSuccessType.equals("destroy") || CJBanner.this.isTimeOut) {
                return;
            }
            if (i > CJBanner.this.loadPrice) {
                CJBanner cJBanner = CJBanner.this;
                cJBanner.secondPrice = cJBanner.loadPrice;
                CJBanner.this.loadIsBidding = true;
                CJBanner.this.loadPrice = i;
                CJBanner.this.loadSuccessType = str;
                CJBanner.this.loadKey = str2;
            }
            if (CJBanner.this.biddingLoadSize <= 0) {
                CJBanner.this.tempListener.onLoad();
            } else {
                CJBanner.this.handlerSort.post(CJBanner.this.runBiddingSort);
            }
        }

        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onShow(int i) {
            if (i == 9) {
                CJBanner.this.adType = Common.sigStr;
                return;
            }
            if (i == 13) {
                CJBanner.this.adType = Common.csjStr;
                return;
            }
            if (i == 16) {
                CJBanner.this.adType = "gdt";
                return;
            }
            if (i == 19) {
                CJBanner.this.adType = "ks";
            } else if (i == 21) {
                CJBanner.this.adType = Common.bdStr;
            } else {
                if (i != 27) {
                    return;
                }
                CJBanner.this.adType = "as";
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
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJBanner.20
            @Override // java.lang.Runnable
            public void run() {
                if (CJBanner.this.bdSDKMap.get(str) == null) {
                    CJBanner.this.bdSDKMap.put(str, new BDSDK().setIsBidding(z));
                }
                ((BDSDK) CJBanner.this.bdSDKMap.get(str)).setDeduct(CJBanner.this.mId).setIsContendAppKey(str2).setPriceCpm(i).loadBanner(CJBanner.this.activity, CJBanner.this.cjPosId, CJBanner.this.requestId, str, CJBanner.this.width, CJBanner.this.height, CJBanner.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadFW(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJBanner.12
            @Override // java.lang.Runnable
            public void run() {
                if (CJBanner.this.fwSDKMap.get(str) == null) {
                    CJBanner.this.fwSDKMap.put(str, new FWSDK().setIsBidding(z));
                }
                ((FWSDK) CJBanner.this.fwSDKMap.get(str)).setDeduct(CJBanner.this.mId).setPriceCpm(i).loadBanner(CJBanner.this.activity, CJBanner.this.cjPosId, CJBanner.this.requestId, str, CJBanner.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadJY(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJBanner.14
            @Override // java.lang.Runnable
            public void run() {
                if (CJBanner.this.jySDKMap.get(str) == null) {
                    CJBanner.this.jySDKMap.put(str, new JYSDK().setIsBidding(z));
                }
                ((JYSDK) CJBanner.this.jySDKMap.get(str)).setDeduct(CJBanner.this.mId).setPriceCpm(i).loadBanner(CJBanner.this.activity, CJBanner.this.cjPosId, CJBanner.this.requestId, str, CJBanner.this.width, CJBanner.this.height, CJBanner.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadKS(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJBanner.19
            @Override // java.lang.Runnable
            public void run() {
                if (CJBanner.this.ksSDKMap.get(str) == null) {
                    CJBanner.this.ksSDKMap.put(str, new KSSDK().setIsBidding(z));
                }
                ((KSSDK) CJBanner.this.ksSDKMap.get(str)).setDeduct(CJBanner.this.mId).setPriceCpm(i).loadBanner(CJBanner.this.activity, CJBanner.this.cjPosId, CJBanner.this.requestId, str, CJBanner.this.width, CJBanner.this.height, CJBanner.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadQM(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJBanner.18
            @Override // java.lang.Runnable
            public void run() {
                if (CJBanner.this.qmSDKMap.get(str) == null) {
                    CJBanner.this.qmSDKMap.put(str, new QuMengSDK().setIsBidding(z));
                }
                ((QuMengSDK) CJBanner.this.qmSDKMap.get(str)).setDeduct(CJBanner.this.mId).setPriceCpm(i).loadBanner(CJBanner.this.activity, CJBanner.this.cjPosId, CJBanner.this.requestId, str, CJBanner.this.width, CJBanner.this.height, CJBanner.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadQQ(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJBanner.17
            @Override // java.lang.Runnable
            public void run() {
                if (CJBanner.this.tencentSDKMap.get(str) == null) {
                    CJBanner.this.tencentSDKMap.put(str, new TencentSDK().setIsBidding(z));
                }
                ((TencentSDK) CJBanner.this.tencentSDKMap.get(str)).setDeduct(CJBanner.this.mId).setPriceCpm(i).loadBanner(CJBanner.this.activity, CJBanner.this.cjPosId, CJBanner.this.requestId, str, CJBanner.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadTK(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJBanner.15
            @Override // java.lang.Runnable
            public void run() {
                if (CJBanner.this.tkSDKMap.get(str) == null) {
                    CJBanner.this.tkSDKMap.put(str, new TaKuSDK().setIsBidding(z));
                }
                ((TaKuSDK) CJBanner.this.tkSDKMap.get(str)).setDeduct(CJBanner.this.mId).setPriceCpm(i).loadBanner(CJBanner.this.activity, CJBanner.this.cjPosId, CJBanner.this.requestId, str, CJBanner.this.width, CJBanner.this.height, CJBanner.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadTT(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJBanner.16
            @Override // java.lang.Runnable
            public void run() {
                if (CJBanner.this.ttSdkMap.get(str) == null) {
                    CJBanner.this.ttSdkMap.put(str, new TTSDK().setIsBidding(z));
                }
                ((TTSDK) CJBanner.this.ttSdkMap.get(str)).setDeduct(CJBanner.this.mId).setPriceCpm(i).loadBanner(CJBanner.this.activity, CJBanner.this.cjPosId, CJBanner.this.requestId, str, CJBanner.this.width, CJBanner.this.height, CJBanner.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadZY(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJBanner.13
            @Override // java.lang.Runnable
            public void run() {
                if (CJBanner.this.octopusSDKMap.get(str) == null) {
                    CJBanner.this.octopusSDKMap.put(str, new OctopusSDK().setIsBidding(z));
                }
                ((OctopusSDK) CJBanner.this.octopusSDKMap.get(str)).setDeduct(CJBanner.this.mId).setPriceCpm(i).loadBanner(CJBanner.this.activity, CJBanner.this.cjPosId, CJBanner.this.requestId, str, CJBanner.this.tempListener, newLoadItemListener);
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
                LogUtils.logV("banner", "已有更高价格：" + strOptString2 + "-" + strOptString3);
                this.fallsDataSize = this.fallsIndex - 1;
                if (i4 == i) {
                    Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJBanner.11
                        @Override // java.lang.Runnable
                        public void run() {
                            CJBanner.this.tempListener.onLoad();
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
                    if (!TextUtils.isEmpty(strOptString3) && Common.isLoadBD) {
                        loadBD(strOptString3.trim(), iOptInt, strOptString, false, this.ensureLoadItemListener);
                        break;
                    } else {
                        i3++;
                        LogUtils.logV("banner----" + strOptString2, "未初始化，跳过");
                        break;
                    }
                    break;
                case "fw":
                    if (!TextUtils.isEmpty(strOptString3) && Common.isLoadFW) {
                        loadFW(strOptString3.trim(), iOptInt, false, this.ensureLoadItemListener);
                        break;
                    } else {
                        i3++;
                        LogUtils.logV("banner----" + strOptString2, "未初始化，跳过");
                        break;
                    }
                    break;
                case "gm":
                    if (!TextUtils.isEmpty(strOptString3) && Common.isLoadGM) {
                        loadTT(strOptString3.trim(), iOptInt, false, this.ensureLoadItemListener);
                        break;
                    } else {
                        i3++;
                        LogUtils.logV("banner----" + strOptString2, "未初始化，跳过");
                        break;
                    }
                    break;
                case "jy":
                    if (!TextUtils.isEmpty(strOptString3) && Common.isLoadJY) {
                        loadJY(strOptString3.trim(), iOptInt, false, this.ensureLoadItemListener);
                        break;
                    } else {
                        i3++;
                        LogUtils.logV("banner----" + strOptString2, "未初始化，跳过");
                        break;
                    }
                    break;
                case "ks":
                    if (!TextUtils.isEmpty(strOptString3) && Common.isLoadKS) {
                        loadKS(strOptString3.trim(), iOptInt, false, this.ensureLoadItemListener);
                        break;
                    } else {
                        i3++;
                        LogUtils.logV("banner----" + strOptString2, "未初始化，跳过");
                        break;
                    }
                    break;
                case "qm":
                    if (!TextUtils.isEmpty(strOptString3) && Common.isLoadQM) {
                        loadQM(strOptString3.trim(), iOptInt, false, this.ensureLoadItemListener);
                        break;
                    } else {
                        i3++;
                        LogUtils.logV("banner----" + strOptString2, "未初始化，跳过");
                        break;
                    }
                    break;
                case "tk":
                    if (!TextUtils.isEmpty(strOptString3) && Common.isLoadTK) {
                        loadTK(strOptString3.trim(), iOptInt, false, this.ensureLoadItemListener);
                        break;
                    } else {
                        i3++;
                        LogUtils.logV("banner----" + strOptString2, "未初始化，跳过");
                        break;
                    }
                    break;
                case "zy":
                    if (!TextUtils.isEmpty(strOptString3) && Common.isLoadZY) {
                        loadZY(strOptString3.trim(), iOptInt, false, this.ensureLoadItemListener);
                        break;
                    } else {
                        i3++;
                        LogUtils.logV("banner----" + strOptString2, "未初始化，跳过");
                        break;
                    }
                    break;
                case "csj":
                    if (!TextUtils.isEmpty(strOptString3) && Common.isLoadCSJ) {
                        loadTT(strOptString3.trim(), iOptInt, false, this.ensureLoadItemListener);
                        break;
                    } else {
                        i3++;
                        LogUtils.logV("banner----" + strOptString2, "未初始化，跳过");
                        break;
                    }
                    break;
                case "gdt":
                    if (!TextUtils.isEmpty(strOptString3) && Common.isLoadGDT) {
                        loadQQ(strOptString3.trim(), iOptInt, false, this.ensureLoadItemListener);
                        break;
                    } else {
                        i3++;
                        LogUtils.logV("banner----" + strOptString2, "未初始化，跳过");
                        break;
                    }
                    break;
                default:
                    i3++;
                    LogUtils.logV("banner----" + strOptString2, "不在正规渠道内，请联系广告商且提供log日志");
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
                    if (!TextUtils.isEmpty(strOptString2) && Common.isLoadBD) {
                        loadBD(strOptString2.trim(), iOptInt, strOptString3, true, this.biddingLoadItemListener);
                        break;
                    } else {
                        LogUtils.logV("banner----" + strOptString, "未初始化，跳过");
                        break;
                    }
                    break;
                case "fw":
                    if (!TextUtils.isEmpty(strOptString2) && Common.isLoadFW) {
                        loadFW(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    } else {
                        LogUtils.logV("banner----" + strOptString, "未初始化，跳过");
                        break;
                    }
                    break;
                case "gm":
                    if (!TextUtils.isEmpty(strOptString2) && Common.isLoadGM) {
                        loadTT(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    } else {
                        LogUtils.logV("banner----" + strOptString, "未初始化，跳过");
                        break;
                    }
                    break;
                case "jy":
                    if (!TextUtils.isEmpty(strOptString2) && Common.isLoadJY) {
                        loadJY(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    } else {
                        LogUtils.logV("banner----" + strOptString, "未初始化，跳过");
                        break;
                    }
                    break;
                case "ks":
                    if (!TextUtils.isEmpty(strOptString2) && Common.isLoadKS) {
                        loadKS(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    } else {
                        LogUtils.logV("banner----" + strOptString, "未初始化，跳过");
                        break;
                    }
                    break;
                case "qm":
                    if (!TextUtils.isEmpty(strOptString2) && Common.isLoadQM) {
                        loadQM(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    } else {
                        LogUtils.logV("banner----" + strOptString, "未初始化，跳过");
                        break;
                    }
                    break;
                case "tk":
                    if (!TextUtils.isEmpty(strOptString2) && Common.isLoadTK) {
                        loadTK(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    } else {
                        LogUtils.logV("banner----" + strOptString, "未初始化，跳过");
                        break;
                    }
                    break;
                case "zy":
                    if (!TextUtils.isEmpty(strOptString2) && Common.isLoadZY) {
                        loadZY(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    } else {
                        LogUtils.logV("banner----" + strOptString, "未初始化，跳过");
                        break;
                    }
                    break;
                case "csj":
                    if (!TextUtils.isEmpty(strOptString2) && Common.isLoadCSJ) {
                        loadTT(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    } else {
                        LogUtils.logV("banner----" + strOptString, "未初始化，跳过");
                        break;
                    }
                    break;
                case "gdt":
                    if (!TextUtils.isEmpty(strOptString2) && Common.isLoadGDT) {
                        loadQQ(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    } else {
                        LogUtils.logV("banner----" + strOptString, "未初始化，跳过");
                        break;
                    }
                    break;
                default:
                    LogUtils.logV("banner----" + strOptString, "不在正规渠道内，请联系广告商且提供log日志");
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
            LogUtils.logI("banner-http", this.requestId + "-" + this.parallelNum);
            if (Common.initState == 1) {
                LogUtils.logV("banner", "waitInit");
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
        int i;
        if (this.isBiddingResult) {
            return;
        }
        this.isBiddingResult = true;
        int i2 = this.loadPrice;
        int i3 = this.secondPrice;
        int i4 = this.mId;
        if (i4 != 0) {
            double d = (10000.0d - ((double) i4)) / 10000.0d;
            i = (int) (((double) i2) / d);
            i3 = (int) (((double) i3) / d);
        } else {
            i = i2;
        }
        Common.setLastAdInfo(this.activity, this.cjPosId, this.loadSuccessType, i2);
        HttpUtils.sendHttpTask(this.activity, this.cjPosId, this.mId, this.requestId, System.currentTimeMillis() - this.startTime);
        for (Map.Entry<String, TencentSDK> entry : this.tencentSDKMap.entrySet()) {
            TencentSDK value = entry.getValue();
            if (entry.getKey().equals(this.loadKey)) {
                value.biddingSuccess(i3);
            } else {
                value.biddingFail(i, this.loadIsBidding, this.loadSuccessType);
            }
        }
        for (Map.Entry<String, JYSDK> entry2 : this.jySDKMap.entrySet()) {
            JYSDK value2 = entry2.getValue();
            if (entry2.getKey().equals(this.loadKey)) {
                value2.biddingSuccess(i3);
            } else {
                value2.biddingFail(i, this.loadSuccessType);
            }
        }
        for (Map.Entry<String, OctopusSDK> entry3 : this.octopusSDKMap.entrySet()) {
            OctopusSDK value3 = entry3.getValue();
            if (entry3.getKey().equals(this.loadKey)) {
                value3.biddingSuccess(i3);
            } else {
                value3.biddingFail(i, this.loadSuccessType);
            }
        }
        for (Map.Entry<String, FWSDK> entry4 : this.fwSDKMap.entrySet()) {
            FWSDK value4 = entry4.getValue();
            if (entry4.getKey().equals(this.loadKey)) {
                value4.biddingSuccess(i, i3);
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
            it.next().getValue().destroyBanner();
        }
        this.ttSdkMap.clear();
        Iterator<Map.Entry<String, TencentSDK>> it2 = this.tencentSDKMap.entrySet().iterator();
        while (it2.hasNext()) {
            it2.next().getValue().destroyBanner();
        }
        this.tencentSDKMap.clear();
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
        this.secondPrice = -1;
        this.biddingDataSize = 0;
        this.fallsDataSize = 0;
        this.loadIsBidding = false;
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

    public void loadAd(final Activity activity, String str, int i, int i2, CJBannerListener cJBannerListener) {
        if (!Common.isInit) {
            cJBannerListener.onError("CJ-10005", "请检查初始化是否成功");
            return;
        }
        this.activity = activity;
        this.cjPosId = str;
        this.listener = cJBannerListener;
        this.width = i;
        this.height = i2;
        initData();
        this.startTime = System.currentTimeMillis();
        LogUtils.logI("开始调用Banner", str);
        final String string = SPUtils.getString(activity, "ad" + this.cjPosId);
        if (!string.equals("")) {
            toJson(string, "");
        }
        Common.handlerCommon.removeCallbacks(this.runTimeOut);
        Common.handlerCommon.postDelayed(this.runTimeOut, this.timeOut);
        HashMap map = new HashMap();
        map.put("appKey", Common.appKey);
        map.put("advertId", str);
        HttpUtils.httpPost(activity, HttpCommon.Http_getAd, map, new HttpCallback() { // from class: cj.mobile.CJBanner.2
            @Override // p007cj.mobile.utils.HttpCallback
            public void onError(IOException iOException) {
                if (string.equals("")) {
                    CJBanner.this.code = "CJ-10001";
                    CJBanner.this.errMsg = "网络状态较差，请稍后重试~";
                    Common.handlerCommon.post(CJBanner.this.runFallsError);
                    Common.handlerCommon.post(CJBanner.this.runBiddingError);
                }
            }

            @Override // p007cj.mobile.utils.HttpCallback
            public void onSuccess(String str2) {
                if (string.equals("")) {
                    CJBanner.this.toJson(str2, Common.createRequestId());
                }
                SPUtils.putString(activity, "ad" + CJBanner.this.cjPosId, str2);
            }
        });
    }

    public void showAd(ViewGroup viewGroup) {
        if (this.loadSuccessType.equals("destroy")) {
            return;
        }
        biddingResult();
        LogUtils.logV("banner-show", this.loadSuccessType + "-" + this.loadKey);
        String str = this.loadSuccessType;
        if (str == null || str.equals("")) {
            this.listener.onError("CJ-10007", "请先确认load成功，再进行展示");
            return;
        }
        String str2 = this.loadSuccessType;
        str2.hashCode();
        switch (str2) {
            case "bd":
                this.bdSDKMap.get(this.loadKey).showBanner(viewGroup);
                break;
            case "fw":
                this.fwSDKMap.get(this.loadKey).showBanner(viewGroup);
                break;
            case "gm":
            case "csj":
                this.ttSdkMap.get(this.loadKey).showBanner(viewGroup);
                break;
            case "jy":
                this.jySDKMap.get(this.loadKey).showBanner(viewGroup);
                break;
            case "ks":
                this.ksSDKMap.get(this.loadKey).showBanner(viewGroup);
                break;
            case "qm":
                this.qmSDKMap.get(this.loadKey).showBanner(viewGroup);
                break;
            case "tk":
                this.tkSDKMap.get(this.loadKey).showBanner(viewGroup);
                break;
            case "zy":
                this.octopusSDKMap.get(this.loadKey).showBanner(viewGroup);
                break;
            case "gdt":
                this.tencentSDKMap.get(this.loadKey).showBanner(viewGroup);
                break;
        }
        this.loadSuccessType = "";
        clearMemory(this.loadKey);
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
                    case "gm":
                    case "csj":
                        if (this.ttSdkMap.get(strOptString2) != null) {
                            this.ttSdkMap.get(strOptString2).destroyBanner();
                            this.ttSdkMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "ks":
                        if (this.ksSDKMap.get(strOptString2) != null) {
                            this.ksSDKMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "tk":
                        if (this.tkSDKMap.get(strOptString2) != null) {
                            this.tkSDKMap.get(strOptString2).destroyBanner();
                            this.tkSDKMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "zy":
                        if (this.octopusSDKMap.get(strOptString2) != null) {
                            this.octopusSDKMap.get(strOptString2).destroyBanner();
                            this.octopusSDKMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "gdt":
                        if (this.tencentSDKMap.get(strOptString2) != null) {
                            this.tencentSDKMap.get(strOptString2).destroyBanner();
                            this.tencentSDKMap.remove(strOptString2);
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
