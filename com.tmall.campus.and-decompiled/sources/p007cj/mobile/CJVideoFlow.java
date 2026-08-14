package p007cj.mobile;

import android.app.Activity;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import com.anythink.core.common.p157m.p160b.C4875g;
import com.taobao.android.weex_framework.event.MUSEvent;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import p007cj.mobile.listener.CJVideoFlowListener;
import p007cj.mobile.p010ad.KSSDK;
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
public class CJVideoFlow {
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
    public CJVideoFlowListener listener;
    public boolean loadIsBidding;
    public String loadKey;
    public String loadSuccessType;
    public int mId;
    public String requestId;
    public boolean secondIsBidding;
    public int secondPrice;
    public String secondType;
    public long startTime;
    public int width;
    public final String adTypeStr = "videoFlow";
    public int loadNoSim = 1;
    public int parallelNum = 6;
    public String adType = "";
    public int loadPrice = -1;
    public String secondLoadKey = "";
    public int timeOut = 10000;
    public boolean isTimeOut = false;
    public CJVideoFlowListener tempListener = new CJVideoFlowListener() { // from class: cj.mobile.CJVideoFlow.1
        @Override // p007cj.mobile.listener.CJVideoFlowListener
        public void onClick(final View view) {
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJVideoFlow.1.8
                @Override // java.lang.Runnable
                public void run() {
                    if (CJVideoFlow.this.listener != null) {
                        CJVideoFlow.this.listener.onClick(view);
                    }
                }
            });
        }

        @Override // p007cj.mobile.listener.CJVideoFlowListener
        public void onError(final String str, final String str2) {
            if (CJVideoFlow.this.isOnLoad) {
                return;
            }
            CJVideoFlow.this.isOnLoad = true;
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJVideoFlow.1.1
                @Override // java.lang.Runnable
                public void run() {
                    CJVideoFlow.this.biddingResult();
                    if (CJVideoFlow.this.listener != null) {
                        CJVideoFlow.this.listener.onError(str, str2);
                    }
                }
            });
        }

        @Override // p007cj.mobile.listener.CJVideoFlowListener
        public void onLoad(View view) {
            final View videoFlowView;
            if ((CJVideoFlow.this.biddingLoadSize > 0 || CJVideoFlow.this.fallsLoadSize > 0) && !CJVideoFlow.this.isTimeOut) {
                return;
            }
            if (((CJVideoFlow.this.fallsIndex < CJVideoFlow.this.fallsDataSize || CJVideoFlow.this.biddingIndex < CJVideoFlow.this.biddingDataSize) && !CJVideoFlow.this.isTimeOut) || CJVideoFlow.this.isOnLoad) {
                return;
            }
            if (CJVideoFlow.this.loadPrice < 0) {
                CJVideoFlow.this.code = "CJ-10004";
                CJVideoFlow.this.errMsg = "广告填充失败，请稍后尝试~";
                CJVideoFlow.this.tempListener.onError(CJVideoFlow.this.code, CJVideoFlow.this.errMsg);
                return;
            }
            String str = CJVideoFlow.this.loadSuccessType;
            str.hashCode();
            switch (str) {
                case "ks":
                    videoFlowView = ((KSSDK) CJVideoFlow.this.ksSdkMap.get(CJVideoFlow.this.loadKey)).getVideoFlowView();
                    break;
                case "csj":
                    videoFlowView = ((TTSDK) CJVideoFlow.this.ttSdkMap.get(CJVideoFlow.this.loadKey)).getVideoFlowView();
                    break;
                case "gdt":
                    videoFlowView = ((TencentSDK) CJVideoFlow.this.tencentSDKMap.get(CJVideoFlow.this.loadKey)).getVideoFlowView();
                    break;
                default:
                    videoFlowView = null;
                    break;
            }
            if (videoFlowView != null) {
                CJVideoFlow.this.isOnLoad = true;
                Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJVideoFlow.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        CJVideoFlow.this.biddingResult();
                        if (CJVideoFlow.this.listener != null) {
                            CJVideoFlow.this.listener.onLoad(videoFlowView);
                        }
                    }
                });
            } else {
                CJVideoFlow.this.code = "CJ-10004";
                CJVideoFlow.this.errMsg = "广告填充失败，请稍后尝试~";
                CJVideoFlow.this.tempListener.onError(CJVideoFlow.this.code, CJVideoFlow.this.errMsg);
            }
        }

        @Override // p007cj.mobile.listener.CJVideoFlowListener
        public void onShow(final View view) {
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJVideoFlow.1.7
                @Override // java.lang.Runnable
                public void run() {
                    if (CJVideoFlow.this.listener != null) {
                        CJVideoFlow.this.listener.onShow(view);
                    }
                }
            });
        }

        @Override // p007cj.mobile.listener.CJVideoFlowListener
        public void onVideoCompleted(final View view) {
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJVideoFlow.1.6
                @Override // java.lang.Runnable
                public void run() {
                    if (CJVideoFlow.this.listener != null) {
                        CJVideoFlow.this.listener.onVideoCompleted(view);
                    }
                }
            });
        }

        @Override // p007cj.mobile.listener.CJVideoFlowListener
        public void onVideoPaused(final View view) {
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJVideoFlow.1.4
                @Override // java.lang.Runnable
                public void run() {
                    if (CJVideoFlow.this.listener != null) {
                        CJVideoFlow.this.listener.onVideoPaused(view);
                    }
                }
            });
        }

        @Override // p007cj.mobile.listener.CJVideoFlowListener
        public void onVideoResume(final View view) {
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJVideoFlow.1.5
                @Override // java.lang.Runnable
                public void run() {
                    if (CJVideoFlow.this.listener != null) {
                        CJVideoFlow.this.listener.onVideoResume(view);
                    }
                }
            });
        }

        @Override // p007cj.mobile.listener.CJVideoFlowListener
        public void onVideoStart(final View view) {
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJVideoFlow.1.3
                @Override // java.lang.Runnable
                public void run() {
                    if (CJVideoFlow.this.listener != null) {
                        CJVideoFlow.this.listener.onVideoStart(view);
                    }
                }
            });
        }
    };
    public Map<String, TencentSDK> tencentSDKMap = new HashMap();
    public Map<String, TTSDK> ttSdkMap = new HashMap();
    public Map<String, KSSDK> ksSdkMap = new HashMap();
    public Runnable runTimeOut = new Runnable() { // from class: cj.mobile.CJVideoFlow.3
        @Override // java.lang.Runnable
        public void run() {
            if (CJVideoFlow.this.isOnLoad) {
                return;
            }
            CJVideoFlow.this.isTimeOut = true;
            if (CJVideoFlow.this.loadPrice >= 0) {
                CJVideoFlow.this.tempListener.onLoad(null);
                return;
            }
            CJVideoFlow.this.code = "CJ-10008";
            CJVideoFlow.this.errMsg = "加载超时";
            CJVideoFlow.this.tempListener.onError(CJVideoFlow.this.code, CJVideoFlow.this.errMsg);
        }
    };
    public Runnable runFallsError = new Runnable() { // from class: cj.mobile.CJVideoFlow.4
        @Override // java.lang.Runnable
        public void run() {
            CJVideoFlow.this.isFallsError = true;
            if (CJVideoFlow.this.isBiddingError && CJVideoFlow.this.isFallsError && !CJVideoFlow.this.isOnLoad) {
                CJVideoFlow.this.tempListener.onError(CJVideoFlow.this.code, CJVideoFlow.this.errMsg);
            }
        }
    };
    public Runnable runBiddingError = new Runnable() { // from class: cj.mobile.CJVideoFlow.5
        @Override // java.lang.Runnable
        public void run() {
            CJVideoFlow.this.isBiddingError = true;
            if (CJVideoFlow.this.isBiddingError && CJVideoFlow.this.isFallsError && CJVideoFlow.this.loadPrice < 0) {
                CJVideoFlow.this.tempListener.onError(CJVideoFlow.this.code, CJVideoFlow.this.errMsg);
            }
        }
    };
    public Runnable runFallsSort = new Runnable() { // from class: cj.mobile.CJVideoFlow.6
        @Override // java.lang.Runnable
        public void run() {
            CJVideoFlow cJVideoFlow = CJVideoFlow.this;
            cJVideoFlow.sort(cJVideoFlow.fallsData, CJVideoFlow.this.fallsIndex, CJVideoFlow.this.parallelNum);
        }
    };
    public Runnable runBiddingSort = new Runnable() { // from class: cj.mobile.CJVideoFlow.7
        @Override // java.lang.Runnable
        public void run() {
            CJVideoFlow cJVideoFlow = CJVideoFlow.this;
            cJVideoFlow.sortBidding(cJVideoFlow.biddingData, CJVideoFlow.this.biddingIndex);
        }
    };
    public final NewLoadItemListener ensureLoadItemListener = new NewLoadItemListener() { // from class: cj.mobile.CJVideoFlow.8
        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onError(String str, String str2) {
            if (CJVideoFlow.this.loadSuccessType.equals("destroy")) {
                return;
            }
            CJVideoFlow.this.fallsLoadSizeCut();
            if (CJVideoFlow.this.isTimeOut) {
                return;
            }
            if (CJVideoFlow.this.fallsLoadSize > 0 || CJVideoFlow.this.fallsIndex < CJVideoFlow.this.fallsDataSize || CJVideoFlow.this.loadPrice < 0) {
                CJVideoFlow.this.handlerSort.post(new Runnable() { // from class: cj.mobile.CJVideoFlow.8.1
                    @Override // java.lang.Runnable
                    public void run() {
                        CJVideoFlow cJVideoFlow = CJVideoFlow.this;
                        cJVideoFlow.sort(cJVideoFlow.fallsData, CJVideoFlow.this.fallsIndex, 1);
                    }
                });
            } else {
                CJVideoFlow.this.tempListener.onLoad(null);
            }
        }

        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onLoad(String str, String str2, int i) {
            LogUtils.logV("videoFlow-loadSuccess", str + "-" + str2);
            if (CJVideoFlow.this.loadSuccessType.equals("destroy")) {
                return;
            }
            CJVideoFlow.this.fallsLoadSizeCut();
            if (CJVideoFlow.this.isTimeOut) {
                return;
            }
            if (i > CJVideoFlow.this.loadPrice) {
                CJVideoFlow cJVideoFlow = CJVideoFlow.this;
                cJVideoFlow.secondType = cJVideoFlow.loadSuccessType;
                CJVideoFlow cJVideoFlow2 = CJVideoFlow.this;
                cJVideoFlow2.secondPrice = cJVideoFlow2.loadPrice;
                CJVideoFlow cJVideoFlow3 = CJVideoFlow.this;
                cJVideoFlow3.secondIsBidding = cJVideoFlow3.loadIsBidding;
                CJVideoFlow.this.loadIsBidding = false;
                CJVideoFlow cJVideoFlow4 = CJVideoFlow.this;
                cJVideoFlow4.secondLoadKey = cJVideoFlow4.loadKey;
                CJVideoFlow.this.loadPrice = i;
                CJVideoFlow.this.loadSuccessType = str;
                CJVideoFlow.this.loadKey = str2;
            }
            if (CJVideoFlow.this.fallsLoadSize <= 0) {
                CJVideoFlow.this.fallsDataSize = r3.fallsIndex - 1;
                CJVideoFlow.this.tempListener.onLoad(null);
            }
        }

        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onShow(int i) {
            if (i == 9) {
                CJVideoFlow.this.adType = Common.sigStr;
                return;
            }
            if (i == 13) {
                CJVideoFlow.this.adType = Common.csjStr;
                return;
            }
            if (i == 16) {
                CJVideoFlow.this.adType = "gdt";
                return;
            }
            if (i == 19) {
                CJVideoFlow.this.adType = "ks";
            } else if (i == 21) {
                CJVideoFlow.this.adType = Common.bdStr;
            } else {
                if (i != 27) {
                    return;
                }
                CJVideoFlow.this.adType = "as";
            }
        }
    };
    public final NewLoadItemListener biddingLoadItemListener = new NewLoadItemListener() { // from class: cj.mobile.CJVideoFlow.9
        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onError(String str, String str2) {
            CJVideoFlow.this.biddingLoadSizeCut();
            if (CJVideoFlow.this.loadSuccessType.equals("destroy") || CJVideoFlow.this.isTimeOut) {
                return;
            }
            if (CJVideoFlow.this.biddingLoadSize > 0 || CJVideoFlow.this.loadPrice < 0) {
                CJVideoFlow.this.handlerSort.post(CJVideoFlow.this.runBiddingSort);
            } else {
                CJVideoFlow.this.tempListener.onLoad(null);
            }
        }

        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onLoad(String str, String str2, int i) {
            LogUtils.logV("videoFlow-loadSuccess", str + "-" + str2);
            CJVideoFlow.this.biddingLoadSizeCut();
            if (CJVideoFlow.this.loadSuccessType.equals("destroy") || CJVideoFlow.this.isTimeOut) {
                return;
            }
            if (i > CJVideoFlow.this.loadPrice) {
                CJVideoFlow cJVideoFlow = CJVideoFlow.this;
                cJVideoFlow.secondType = cJVideoFlow.loadSuccessType;
                CJVideoFlow cJVideoFlow2 = CJVideoFlow.this;
                cJVideoFlow2.secondPrice = cJVideoFlow2.loadPrice;
                CJVideoFlow cJVideoFlow3 = CJVideoFlow.this;
                cJVideoFlow3.secondIsBidding = cJVideoFlow3.loadIsBidding;
                CJVideoFlow.this.loadIsBidding = true;
                CJVideoFlow cJVideoFlow4 = CJVideoFlow.this;
                cJVideoFlow4.secondLoadKey = cJVideoFlow4.loadKey;
                CJVideoFlow.this.loadPrice = i;
                CJVideoFlow.this.loadSuccessType = str;
                CJVideoFlow.this.loadKey = str2;
            }
            if (CJVideoFlow.this.biddingLoadSize <= 0) {
                CJVideoFlow.this.tempListener.onLoad(null);
            } else {
                CJVideoFlow.this.handlerSort.post(CJVideoFlow.this.runBiddingSort);
            }
        }

        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onShow(int i) {
            if (i == 9) {
                CJVideoFlow.this.adType = Common.sigStr;
                return;
            }
            if (i == 13) {
                CJVideoFlow.this.adType = Common.csjStr;
                return;
            }
            if (i == 16) {
                CJVideoFlow.this.adType = "gdt";
                return;
            }
            if (i == 19) {
                CJVideoFlow.this.adType = "ks";
            } else if (i == 21) {
                CJVideoFlow.this.adType = Common.bdStr;
            } else {
                if (i != 27) {
                    return;
                }
                CJVideoFlow.this.adType = "as";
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

    private void clearMemory() {
        clearMemory(this.fallsData);
        clearMemory(this.biddingData);
    }

    private void fallsLoadSizeAdd() {
        this.fallsLoadSize++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fallsLoadSizeCut() {
        this.fallsLoadSize--;
    }

    private void loadKS(final String str, final String str2, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJVideoFlow.12
            @Override // java.lang.Runnable
            public void run() {
                CJVideoFlow.this.ksSdkMap.put(str, new KSSDK().setIsBidding(z));
                ((KSSDK) CJVideoFlow.this.ksSdkMap.get(str)).setDeduct(CJVideoFlow.this.mId).setPriceCpm(i).settAppKeyTemp(str2).loadVideoFlow(CJVideoFlow.this.activity, str, CJVideoFlow.this.requestId, CJVideoFlow.this.cjPosId, CJVideoFlow.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadQQ(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJVideoFlow.13
            @Override // java.lang.Runnable
            public void run() {
                CJVideoFlow.this.tencentSDKMap.put(str, new TencentSDK().setIsBidding(z));
                ((TencentSDK) CJVideoFlow.this.tencentSDKMap.get(str)).setDeduct(CJVideoFlow.this.mId).setPriceCpm(i).loadDrawInformation(CJVideoFlow.this.activity, str, CJVideoFlow.this.requestId, CJVideoFlow.this.cjPosId, CJVideoFlow.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadTT(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJVideoFlow.11
            @Override // java.lang.Runnable
            public void run() {
                CJVideoFlow.this.ttSdkMap.put(str, new TTSDK().setIsBidding(z));
                ((TTSDK) CJVideoFlow.this.ttSdkMap.get(str)).setDeduct(CJVideoFlow.this.mId).setPriceCpm(i).loadVideoFlow(CJVideoFlow.this.activity, str, CJVideoFlow.this.requestId, CJVideoFlow.this.cjPosId, CJVideoFlow.this.width, CJVideoFlow.this.height, CJVideoFlow.this.tempListener, newLoadItemListener);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sort(JSONArray jSONArray, int i, int i2) {
        String str;
        int i3;
        String str2;
        String strOptString;
        int i4 = i2;
        int i5 = i;
        while (i5 < i + i4 && this.fallsDataSize - 1 >= i5) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i5);
            int i6 = i5 + 1;
            this.fallsIndex = i6;
            String strOptString2 = jSONObjectOptJSONObject.optString("plat");
            int iOptInt = jSONObjectOptJSONObject.optInt(AtomString.ATOM_EXT_sort);
            String strOptString3 = jSONObjectOptJSONObject.optString("id");
            if (strOptString2.indexOf("-") > 0) {
                strOptString2 = strOptString2.substring(0, strOptString2.indexOf("-"));
            }
            int i7 = this.mId;
            if (i7 != 0) {
                str = strOptString2;
                i3 = (int) ((((double) iOptInt) * (10000.0d - ((double) i7))) / 10000.0d);
            } else {
                str = strOptString2;
                i3 = iOptInt;
            }
            if (i3 < this.loadPrice) {
                LogUtils.logV("videoFlow", "已有更高价格：" + str + "-" + strOptString3);
                this.fallsDataSize = this.fallsIndex - 1;
                if (i5 == i) {
                    Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJVideoFlow.10
                        @Override // java.lang.Runnable
                        public void run() {
                            CJVideoFlow.this.tempListener.onLoad(null);
                        }
                    });
                    return;
                }
                return;
            }
            str2 = str;
            strOptString = jSONObjectOptJSONObject.optString("token");
            str2.hashCode();
            switch (str2) {
                case "gm":
                    if (TextUtils.isEmpty(strOptString3) || !Common.isLoadGM) {
                        i4++;
                        LogUtils.logV("videoFlow----" + str2, "未初始化，跳过");
                        break;
                    } else {
                        loadTT(strOptString3.trim(), iOptInt, false, this.ensureLoadItemListener);
                        break;
                    }
                    break;
                case "ks":
                    if (TextUtils.isEmpty(strOptString3) || !Common.isLoadKS) {
                        i4++;
                        LogUtils.logV("videoFlow----" + str2, "未初始化，跳过");
                        break;
                    } else {
                        loadKS(strOptString3.trim(), strOptString, iOptInt, false, this.ensureLoadItemListener);
                        break;
                    }
                    break;
                case "csj":
                    if (TextUtils.isEmpty(strOptString3) || !Common.isLoadCSJ) {
                        i4++;
                        LogUtils.logV("videoFlow----" + str2, "未初始化，跳过");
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
                            i4++;
                            LogUtils.logV("videoFlow----" + str2, "未初始化，跳过");
                        }
                        break;
                    } else {
                        i4++;
                        LogUtils.logV("videoFlow----" + str2, "无手机卡，跳过");
                        break;
                    }
                    break;
                default:
                    i4++;
                    LogUtils.logV("videoFlow----" + str2, "不在正规渠道内，请联系广告商且提供log日志");
                    break;
            }
            if (this.fallsLoadSize >= this.parallelNum) {
                return;
            } else {
                i5 = i6;
            }
        }
        if (this.fallsLoadSize <= 0 && this.loadPrice < 0 && this.fallsIndex >= this.fallsDataSize) {
            this.code = "CJ-10004";
            this.errMsg = "广告填充失败，请稍后尝试~";
            Common.handlerCommon.post(this.runFallsError);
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
            if (strOptString.indexOf("-") > 0) {
                strOptString = strOptString.substring(0, strOptString.indexOf("-"));
            }
            strOptString3 = jSONObjectOptJSONObject.optString("token");
            strOptString.hashCode();
            switch (strOptString) {
                case "gm":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadGM) {
                        LogUtils.logV("videoFlow----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadTT(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "ks":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadKS) {
                        LogUtils.logV("videoFlow----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadKS(strOptString2.trim(), strOptString3, iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "csj":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadCSJ) {
                        LogUtils.logV("videoFlow----" + strOptString, "未初始化，跳过");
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
                            LogUtils.logV("videoFlow----" + strOptString, "未初始化，跳过");
                        }
                        break;
                    } else {
                        LogUtils.logV("videoFlow----" + strOptString, "无手机卡，跳过");
                        break;
                    }
                    break;
                default:
                    LogUtils.logV("videoFlow----" + strOptString, "不在正规渠道内，请联系广告商且提供log日志");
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
            LogUtils.logI("videoFlow-http", this.requestId + "-" + this.parallelNum);
            this.handlerSort.post(this.runFallsSort);
            this.handlerSort.post(this.runBiddingSort);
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
        LogUtils.logV("videoFlow", "sendTask");
        Common.setLastAdInfo(this.activity, this.cjPosId, this.loadSuccessType, i);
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
        clearMemory();
    }

    public void destroy() {
        this.loadSuccessType = "destory";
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

    public void loadAd(final Activity activity, String str, int i, int i2, CJVideoFlowListener cJVideoFlowListener) {
        if (!Common.isInit) {
            cJVideoFlowListener.onError("CJ-10005", "请检查初始化是否成功");
            return;
        }
        this.activity = activity;
        this.cjPosId = str;
        this.listener = cJVideoFlowListener;
        this.width = i;
        this.height = i2;
        initData();
        this.startTime = System.currentTimeMillis();
        LogUtils.logI("开始调用VideoFlow", str);
        if (!SPUtils.getString(activity, "ad" + this.cjPosId).equals("")) {
            toJson(SPUtils.getString(activity, "ad" + this.cjPosId), "");
        }
        Common.handlerCommon.removeCallbacks(this.runTimeOut);
        Common.handlerCommon.postDelayed(this.runTimeOut, this.timeOut);
        HashMap map = new HashMap();
        map.put("appKey", Common.appKey);
        map.put("advertId", str);
        HttpUtils.httpPost(activity, HttpCommon.Http_getAd, map, new HttpCallback() { // from class: cj.mobile.CJVideoFlow.2
            @Override // p007cj.mobile.utils.HttpCallback
            public void onError(IOException iOException) {
                if (SPUtils.getString(activity, "ad" + CJVideoFlow.this.cjPosId).equals("")) {
                    CJVideoFlow.this.code = "CJ-10001";
                    CJVideoFlow.this.errMsg = "网络状态较差，请稍后重试~";
                    Common.handlerCommon.post(CJVideoFlow.this.runFallsError);
                    Common.handlerCommon.post(CJVideoFlow.this.runBiddingError);
                }
            }

            @Override // p007cj.mobile.utils.HttpCallback
            public void onSuccess(String str2) {
                if (SPUtils.getString(activity, "ad" + CJVideoFlow.this.cjPosId).equals("")) {
                    CJVideoFlow.this.toJson(str2, Common.createRequestId());
                }
                SPUtils.putString(activity, "ad" + CJVideoFlow.this.cjPosId, str2);
            }
        });
    }

    private void clearMemory(JSONArray jSONArray) {
        if (jSONArray == null) {
            return;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            String strOptString = jSONObjectOptJSONObject.optString("plat");
            String strOptString2 = jSONObjectOptJSONObject.optString("id");
            if (strOptString.indexOf("-") > 0) {
                strOptString = strOptString.substring(0, strOptString.indexOf("-"));
            }
            if (!strOptString2.equals(this.loadKey)) {
                strOptString.hashCode();
                switch (strOptString) {
                    case "gm":
                    case "csj":
                        if (this.ttSdkMap.get(strOptString2) != null) {
                            this.ttSdkMap.get(strOptString2).destroyVideoFlow();
                            this.ttSdkMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "ks":
                        if (this.ksSdkMap.get(strOptString2) != null) {
                            this.ksSdkMap.get(strOptString2).destroyVideoFlow();
                            this.ksSdkMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "gdt":
                        if (this.tencentSDKMap.get(strOptString2) != null) {
                            this.tencentSDKMap.get(strOptString2).destroyVideoFlow();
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
