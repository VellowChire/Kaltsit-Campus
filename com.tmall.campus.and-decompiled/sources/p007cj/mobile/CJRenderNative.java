package p007cj.mobile;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.anythink.core.common.p157m.p160b.C4875g;
import com.taobao.android.weex_framework.event.MUSEvent;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import p007cj.mobile.constants.RenderAdInfo;
import p007cj.mobile.listener.CJMediaListener;
import p007cj.mobile.listener.CJRenderListener;
import p007cj.mobile.p010ad.BDSDK;
import p007cj.mobile.p010ad.FWSDK;
import p007cj.mobile.p010ad.JTSDK;
import p007cj.mobile.p010ad.KSSDK;
import p007cj.mobile.p010ad.QuMengSDK;
import p007cj.mobile.p010ad.TencentSDK;
import p007cj.mobile.p010ad.WangMSDK;
import p007cj.mobile.utils.Common;
import p007cj.mobile.utils.HttpCallback;
import p007cj.mobile.utils.HttpCommon;
import p007cj.mobile.utils.HttpUtils;
import p007cj.mobile.utils.LogUtils;
import p007cj.mobile.utils.NewLoadItemListener;
import p007cj.mobile.utils.SPUtils;

/* JADX INFO: loaded from: classes.dex */
public class CJRenderNative {
    public JSONArray biddingData;
    public int biddingDataSize;
    public int biddingIndex;
    public int biddingLoadSize;
    public String cjPosId;
    public String code;
    public Context context;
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
    public CJRenderListener listener;
    public boolean loadIsBidding;
    public String loadKey;
    public String loadSuccessType;
    public int mId;
    public String requestId;
    public boolean secondIsBidding;
    public int secondPrice;
    public String secondType;
    public long startTime;
    public final String adTypeStr = "renderNative";
    public int loadNoSim = 1;
    public int parallelNum = 6;
    public int loadPrice = -1;
    public String secondLoadKey = "";
    public Map<String, TencentSDK> tencentSDKMap = new HashMap();
    public Map<String, KSSDK> ksSDKMap = new HashMap();
    public Map<String, QuMengSDK> quMengSDKMap = new HashMap();
    public Map<String, BDSDK> bdSDKMap = new HashMap();
    public Map<String, FWSDK> fwSDKMap = new HashMap();
    public Map<String, WangMSDK> wmSDKMap = new HashMap();
    public Map<String, JTSDK> jtSDKMap = new HashMap();
    public int timeOut = 10000;
    public boolean isTimeOut = false;
    public boolean isVideoSound = false;
    public RenderAdInfo renderAdInfo = new RenderAdInfo();
    public CJRenderListener tempListener = new CJRenderListener() { // from class: cj.mobile.CJRenderNative.1
        @Override // p007cj.mobile.listener.CJRenderListener
        public void onClick() {
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJRenderNative.1.4
                @Override // java.lang.Runnable
                public void run() {
                    if (CJRenderNative.this.listener != null) {
                        CJRenderNative.this.listener.onClick();
                    }
                }
            });
        }

        @Override // p007cj.mobile.listener.CJRenderListener
        public void onError(final String str, final String str2) {
            if (CJRenderNative.this.isOnLoad) {
                return;
            }
            CJRenderNative.this.isOnLoad = true;
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJRenderNative.1.1
                @Override // java.lang.Runnable
                public void run() {
                    CJRenderNative.this.biddingResult();
                    if (CJRenderNative.this.listener != null) {
                        CJRenderNative.this.listener.onError(str, str2);
                    }
                }
            });
        }

        @Override // p007cj.mobile.listener.CJRenderListener
        public void onLoad() {
            if ((CJRenderNative.this.biddingLoadSize > 0 || CJRenderNative.this.fallsLoadSize > 0) && !CJRenderNative.this.isTimeOut) {
                return;
            }
            if (((CJRenderNative.this.fallsIndex < CJRenderNative.this.fallsDataSize || CJRenderNative.this.biddingIndex < CJRenderNative.this.biddingDataSize) && !CJRenderNative.this.isTimeOut) || CJRenderNative.this.isOnLoad) {
                return;
            }
            if (CJRenderNative.this.loadPrice >= 0) {
                CJRenderNative.this.isOnLoad = true;
                Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJRenderNative.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        CJRenderNative.this.biddingResult();
                        if (CJRenderNative.this.listener != null) {
                            CJRenderNative.this.listener.onLoad();
                        }
                    }
                });
            } else {
                CJRenderNative.this.code = "CJ-10004";
                CJRenderNative.this.errMsg = "广告填充失败，请稍后尝试~";
                CJRenderNative.this.tempListener.onError(CJRenderNative.this.code, CJRenderNative.this.errMsg);
            }
        }

        @Override // p007cj.mobile.listener.CJRenderListener
        public void onShow() {
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJRenderNative.1.3
                @Override // java.lang.Runnable
                public void run() {
                    if (CJRenderNative.this.listener != null) {
                        CJRenderNative.this.listener.onShow();
                    }
                }
            });
        }
    };
    public Runnable runTimeOut = new Runnable() { // from class: cj.mobile.CJRenderNative.3
        @Override // java.lang.Runnable
        public void run() {
            if (CJRenderNative.this.isOnLoad) {
                return;
            }
            CJRenderNative.this.isTimeOut = true;
            if (CJRenderNative.this.loadPrice >= 0) {
                CJRenderNative.this.tempListener.onLoad();
                return;
            }
            CJRenderNative.this.code = "CJ-10008";
            CJRenderNative.this.errMsg = "加载超时";
            CJRenderNative.this.tempListener.onError(CJRenderNative.this.code, CJRenderNative.this.errMsg);
        }
    };
    public Runnable runFallsError = new Runnable() { // from class: cj.mobile.CJRenderNative.4
        @Override // java.lang.Runnable
        public void run() {
            CJRenderNative.this.isFallsError = true;
            if (CJRenderNative.this.isBiddingError && CJRenderNative.this.isFallsError && !CJRenderNative.this.isOnLoad) {
                CJRenderNative.this.tempListener.onError(CJRenderNative.this.code, CJRenderNative.this.errMsg);
            }
        }
    };
    public Runnable runBiddingError = new Runnable() { // from class: cj.mobile.CJRenderNative.5
        @Override // java.lang.Runnable
        public void run() {
            CJRenderNative.this.isBiddingError = true;
            if (CJRenderNative.this.isBiddingError && CJRenderNative.this.isFallsError && CJRenderNative.this.loadPrice < 0) {
                CJRenderNative.this.tempListener.onError(CJRenderNative.this.code, CJRenderNative.this.errMsg);
            }
        }
    };
    public Runnable runFallsSort = new Runnable() { // from class: cj.mobile.CJRenderNative.6
        @Override // java.lang.Runnable
        public void run() {
            CJRenderNative cJRenderNative = CJRenderNative.this;
            cJRenderNative.sort(cJRenderNative.fallsData, CJRenderNative.this.fallsIndex, CJRenderNative.this.parallelNum);
        }
    };
    public Runnable runBiddingSort = new Runnable() { // from class: cj.mobile.CJRenderNative.7
        @Override // java.lang.Runnable
        public void run() {
            CJRenderNative cJRenderNative = CJRenderNative.this;
            cJRenderNative.sortBidding(cJRenderNative.biddingData, CJRenderNative.this.biddingIndex);
        }
    };
    public final NewLoadItemListener ensureLoadItemListener = new NewLoadItemListener() { // from class: cj.mobile.CJRenderNative.8
        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onError(String str, String str2) {
            if (CJRenderNative.this.loadSuccessType.equals("destroy")) {
                return;
            }
            CJRenderNative.this.fallsLoadSizeCut();
            if (CJRenderNative.this.isTimeOut) {
                return;
            }
            if (CJRenderNative.this.fallsLoadSize > 0 || CJRenderNative.this.fallsIndex < CJRenderNative.this.fallsDataSize || CJRenderNative.this.loadPrice < 0) {
                CJRenderNative.this.handlerSort.post(new Runnable() { // from class: cj.mobile.CJRenderNative.8.1
                    @Override // java.lang.Runnable
                    public void run() {
                        CJRenderNative cJRenderNative = CJRenderNative.this;
                        cJRenderNative.sort(cJRenderNative.fallsData, CJRenderNative.this.fallsIndex, 1);
                    }
                });
            } else {
                CJRenderNative.this.tempListener.onLoad();
            }
        }

        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onLoad(String str, String str2, int i) {
            LogUtils.logV("renderNative-loadSuccess", str + "-" + str2);
            if (CJRenderNative.this.loadSuccessType.equals("destroy")) {
                return;
            }
            CJRenderNative.this.fallsLoadSizeCut();
            if (CJRenderNative.this.isTimeOut || CJRenderNative.this.isOnLoad) {
                return;
            }
            if (i > CJRenderNative.this.loadPrice) {
                CJRenderNative cJRenderNative = CJRenderNative.this;
                cJRenderNative.secondType = cJRenderNative.loadSuccessType;
                CJRenderNative cJRenderNative2 = CJRenderNative.this;
                cJRenderNative2.secondPrice = cJRenderNative2.loadPrice;
                CJRenderNative cJRenderNative3 = CJRenderNative.this;
                cJRenderNative3.secondIsBidding = cJRenderNative3.loadIsBidding;
                CJRenderNative.this.loadIsBidding = false;
                CJRenderNative cJRenderNative4 = CJRenderNative.this;
                cJRenderNative4.secondLoadKey = cJRenderNative4.loadKey;
                CJRenderNative.this.loadPrice = i;
                CJRenderNative.this.loadSuccessType = str;
                CJRenderNative.this.loadKey = str2;
            }
            if (CJRenderNative.this.fallsLoadSize <= 0) {
                CJRenderNative.this.fallsDataSize = r3.fallsIndex - 1;
                CJRenderNative.this.tempListener.onLoad();
            }
        }

        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onShow(int i) {
        }
    };
    public final NewLoadItemListener biddingLoadItemListener = new NewLoadItemListener() { // from class: cj.mobile.CJRenderNative.9
        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onError(String str, String str2) {
            CJRenderNative.this.biddingLoadSizeCut();
            if (CJRenderNative.this.loadSuccessType.equals("destroy") || CJRenderNative.this.isTimeOut) {
                return;
            }
            if (CJRenderNative.this.biddingLoadSize > 0 || CJRenderNative.this.loadPrice < 0) {
                CJRenderNative.this.handlerSort.post(CJRenderNative.this.runBiddingSort);
            } else {
                CJRenderNative.this.tempListener.onLoad();
            }
        }

        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onLoad(String str, String str2, int i) {
            LogUtils.logV("renderNative-loadSuccess", str + "-" + str2);
            CJRenderNative.this.biddingLoadSizeCut();
            if (CJRenderNative.this.loadSuccessType.equals("destroy") || CJRenderNative.this.isTimeOut || CJRenderNative.this.isOnLoad) {
                return;
            }
            if (i > CJRenderNative.this.loadPrice) {
                CJRenderNative cJRenderNative = CJRenderNative.this;
                cJRenderNative.secondType = cJRenderNative.loadSuccessType;
                CJRenderNative cJRenderNative2 = CJRenderNative.this;
                cJRenderNative2.secondPrice = cJRenderNative2.loadPrice;
                CJRenderNative cJRenderNative3 = CJRenderNative.this;
                cJRenderNative3.secondIsBidding = cJRenderNative3.loadIsBidding;
                CJRenderNative.this.loadIsBidding = true;
                CJRenderNative cJRenderNative4 = CJRenderNative.this;
                cJRenderNative4.secondLoadKey = cJRenderNative4.loadKey;
                CJRenderNative.this.loadPrice = i;
                CJRenderNative.this.loadSuccessType = str;
                CJRenderNative.this.loadKey = str2;
            }
            if (CJRenderNative.this.biddingLoadSize <= 0) {
                CJRenderNative.this.tempListener.onLoad();
            } else {
                CJRenderNative.this.handlerSort.post(CJRenderNative.this.runBiddingSort);
            }
        }

        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onShow(int i) {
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

    private void loadBD(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJRenderNative.14
            @Override // java.lang.Runnable
            public void run() {
                CJRenderNative.this.bdSDKMap.put(str, new BDSDK().setIsBidding(z));
                ((BDSDK) CJRenderNative.this.bdSDKMap.get(str)).setDeduct(CJRenderNative.this.mId).setPriceCpm(i).loadRenderNative(CJRenderNative.this.context, CJRenderNative.this.cjPosId, str, CJRenderNative.this.requestId, CJRenderNative.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadFW(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJRenderNative.13
            @Override // java.lang.Runnable
            public void run() {
                CJRenderNative.this.fwSDKMap.put(str, new FWSDK().setIsBidding(z));
                ((FWSDK) CJRenderNative.this.fwSDKMap.get(str)).setDeduct(CJRenderNative.this.mId).setPriceCpm(i).loadRenderNative(CJRenderNative.this.context, CJRenderNative.this.cjPosId, str, CJRenderNative.this.requestId, CJRenderNative.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadJT(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJRenderNative.11
            @Override // java.lang.Runnable
            public void run() {
                CJRenderNative.this.jtSDKMap.put(str, new JTSDK().setIsBidding(z));
                ((JTSDK) CJRenderNative.this.jtSDKMap.get(str)).setDeduct(CJRenderNative.this.mId).setPriceCpm(i).loadRenderNative(CJRenderNative.this.context, CJRenderNative.this.cjPosId, str, CJRenderNative.this.requestId, CJRenderNative.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadKS(final String str, final String str2, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJRenderNative.17
            @Override // java.lang.Runnable
            public void run() {
                CJRenderNative.this.ksSDKMap.put(str, new KSSDK().setIsBidding(z));
                ((KSSDK) CJRenderNative.this.ksSDKMap.get(str)).settAppKeyTemp(str2).setDeduct(CJRenderNative.this.mId).setPriceCpm(i).loadRenderNative(CJRenderNative.this.context, CJRenderNative.this.requestId, str, CJRenderNative.this.cjPosId, CJRenderNative.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadQM(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJRenderNative.15
            @Override // java.lang.Runnable
            public void run() {
                CJRenderNative.this.quMengSDKMap.put(str, new QuMengSDK().setIsBidding(z));
                ((QuMengSDK) CJRenderNative.this.quMengSDKMap.get(str)).setDeduct(CJRenderNative.this.mId).setPriceCpm(i).loadRenderNative(CJRenderNative.this.context, CJRenderNative.this.cjPosId, str, CJRenderNative.this.requestId, CJRenderNative.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadQQ(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJRenderNative.16
            @Override // java.lang.Runnable
            public void run() {
                CJRenderNative.this.tencentSDKMap.put(str, new TencentSDK().setIsBidding(z));
                ((TencentSDK) CJRenderNative.this.tencentSDKMap.get(str)).setDeduct(CJRenderNative.this.mId).setPriceCpm(i).loadRenderNative(CJRenderNative.this.context, str, CJRenderNative.this.cjPosId, CJRenderNative.this.requestId, CJRenderNative.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadWM(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJRenderNative.12
            @Override // java.lang.Runnable
            public void run() {
                CJRenderNative.this.wmSDKMap.put(str, new WangMSDK().setIsBidding(z));
                ((WangMSDK) CJRenderNative.this.wmSDKMap.get(str)).setDeduct(CJRenderNative.this.mId).setPriceCpm(i).loadRenderNative(CJRenderNative.this.context, CJRenderNative.this.cjPosId, str, CJRenderNative.this.requestId, CJRenderNative.this.tempListener, newLoadItemListener);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sort(JSONArray jSONArray, int i, int i2) {
        String strOptString;
        if (this.context == null) {
            this.code = "CJ-10006";
            this.errMsg = "Context为null";
            Common.handlerCommon.post(this.runFallsError);
            return;
        }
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
                LogUtils.logV("renderNative", "已有更高价格：" + strOptString2 + "-" + strOptString3);
                this.fallsDataSize = this.fallsIndex - 1;
                if (i4 == i) {
                    Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJRenderNative.10
                        @Override // java.lang.Runnable
                        public void run() {
                            CJRenderNative.this.tempListener.onLoad();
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
                        LogUtils.logV("renderNative----" + strOptString2, "未初始化，跳过");
                        break;
                    } else {
                        loadBD(strOptString3.trim(), iOptInt, false, this.ensureLoadItemListener);
                        break;
                    }
                    break;
                case "fw":
                    if (TextUtils.isEmpty(strOptString3) || !Common.isLoadFW) {
                        i3++;
                        LogUtils.logV("renderNative----" + strOptString2, "未初始化，跳过");
                        break;
                    } else {
                        loadFW(strOptString3.trim(), iOptInt, false, this.ensureLoadItemListener);
                        break;
                    }
                    break;
                case "jt":
                    if (TextUtils.isEmpty(strOptString3) || !Common.isLoadJT) {
                        i3++;
                        LogUtils.logV("renderNative----" + strOptString2, "未初始化，跳过");
                        break;
                    } else {
                        loadJT(strOptString3.trim(), iOptInt, false, this.ensureLoadItemListener);
                        break;
                    }
                    break;
                case "ks":
                    if (TextUtils.isEmpty(strOptString3) || !Common.isLoadKS) {
                        i3++;
                        LogUtils.logV("renderNative----" + strOptString2, "未初始化，跳过");
                        break;
                    } else {
                        loadKS(strOptString3.trim(), strOptString, iOptInt, false, this.ensureLoadItemListener);
                        break;
                    }
                    break;
                case "qm":
                    if (TextUtils.isEmpty(strOptString3) || !Common.isLoadQM) {
                        i3++;
                        LogUtils.logV("renderNative----" + strOptString2, "未初始化，跳过");
                        break;
                    } else {
                        loadQM(strOptString3.trim(), iOptInt, false, this.ensureLoadItemListener);
                        break;
                    }
                    break;
                case "wm":
                    if (TextUtils.isEmpty(strOptString3) || !Common.isLoadWM) {
                        i3++;
                        LogUtils.logV("renderNative----" + strOptString2, "未初始化，跳过");
                        break;
                    } else {
                        loadWM(strOptString3.trim(), iOptInt, false, this.ensureLoadItemListener);
                        break;
                    }
                    break;
                case "gdt":
                    if (this.loadNoSim != 0 || Common.isHasSim != 0) {
                        if (!TextUtils.isEmpty(strOptString3) && Common.isLoadGDT) {
                            loadQQ(strOptString3.trim(), iOptInt, false, this.ensureLoadItemListener);
                        } else {
                            i3++;
                            LogUtils.logV("renderNative----" + strOptString2, "未初始化，跳过");
                        }
                        break;
                    } else {
                        i3++;
                        LogUtils.logV("renderNative----" + strOptString2, "无手机卡，跳过");
                        break;
                    }
                    break;
                default:
                    i3++;
                    LogUtils.logV("renderNative----" + strOptString2, "未匹配的广告源类型");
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
                        LogUtils.logV("renderNative----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadBD(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "fw":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadFW) {
                        LogUtils.logV("renderNative----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadFW(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "jt":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadJT) {
                        LogUtils.logV("renderNative----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadJT(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "ks":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadKS) {
                        LogUtils.logV("renderNative----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadKS(strOptString2.trim(), strOptString3, iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "qm":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadQM) {
                        LogUtils.logV("renderNative----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadQM(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "wm":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadWM) {
                        LogUtils.logV("renderNative----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadWM(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "gdt":
                    if (this.loadNoSim != 0 || Common.isHasSim != 0) {
                        if (!TextUtils.isEmpty(strOptString2) && Common.isLoadGDT) {
                            loadQQ(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        } else {
                            LogUtils.logV("renderNative----" + strOptString, "未初始化，跳过");
                        }
                        break;
                    } else {
                        LogUtils.logV("renderNative----" + strOptString, "无手机卡，跳过");
                        break;
                    }
                    break;
                default:
                    LogUtils.logV("renderNative----" + strOptString, "不在正规渠道内，请联系广告商且提供log日志");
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
            LogUtils.logI("renderNative-http", this.requestId + "-" + this.parallelNum);
            if (Common.initState != 1) {
                this.handlerSort.post(this.runFallsSort);
                this.handlerSort.post(this.runBiddingSort);
            } else {
                LogUtils.logV("renderNative", "waitInit");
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
        Common.setLastAdInfo(this.context, this.cjPosId, this.loadSuccessType, i);
        HttpUtils.sendHttpTask(this.context, this.cjPosId, this.mId, this.requestId, System.currentTimeMillis() - this.startTime);
        LogUtils.logV("renderNative", "sendTask");
        for (Map.Entry<String, TencentSDK> entry : this.tencentSDKMap.entrySet()) {
            if (entry.getKey().equals(this.loadKey)) {
                entry.getValue().biddingSuccess(i2);
            } else {
                entry.getValue().biddingFail(i, this.loadIsBidding, this.loadSuccessType);
            }
        }
        for (Map.Entry<String, KSSDK> entry2 : this.ksSDKMap.entrySet()) {
            if (entry2.getKey().equals(this.loadKey)) {
                entry2.getValue().biddingSuccess(i2);
            } else {
                entry2.getValue().biddingFail(i, this.loadSuccessType);
            }
        }
        for (Map.Entry<String, JTSDK> entry3 : this.jtSDKMap.entrySet()) {
            if (entry3.getKey().equals(this.loadKey)) {
                entry3.getValue().biddingSuccess(i2);
            } else {
                entry3.getValue().biddingFail(i, this.loadSuccessType);
            }
        }
        for (Map.Entry<String, WangMSDK> entry4 : this.wmSDKMap.entrySet()) {
            if (entry4.getKey().equals(this.loadKey)) {
                entry4.getValue().biddingSuccess();
            }
        }
        for (Map.Entry<String, BDSDK> entry5 : this.bdSDKMap.entrySet()) {
            if (entry5.getKey().equals(this.loadKey)) {
                entry5.getValue().biddingSuccess(i2);
            } else {
                entry5.getValue().biddingFail(i);
            }
        }
        for (Map.Entry<String, FWSDK> entry6 : this.fwSDKMap.entrySet()) {
            if (entry6.getKey().equals(this.loadKey)) {
                entry6.getValue().biddingSuccess(i, i2);
            } else {
                entry6.getValue().biddingFail(i);
            }
        }
        for (Map.Entry<String, QuMengSDK> entry7 : this.quMengSDKMap.entrySet()) {
            if (entry7.getKey().equals(this.loadKey)) {
                entry7.getValue().biddingSuccess(i2);
            } else {
                entry7.getValue().biddingFail(i, this.loadSuccessType);
            }
        }
    }

    public void bindMediaView(Context context, ViewGroup viewGroup, CJMediaListener cJMediaListener) {
        String str = this.loadSuccessType;
        str.hashCode();
        switch (str) {
            case "fw":
                this.fwSDKMap.get(this.loadKey).bindMediaView(viewGroup, cJMediaListener);
                break;
            case "ks":
                this.ksSDKMap.get(this.loadKey).bindMediaView(context, viewGroup, cJMediaListener);
                break;
            case "qm":
                this.quMengSDKMap.get(this.loadKey).bindMediaView(context, viewGroup, cJMediaListener);
                break;
            case "wm":
                this.wmSDKMap.get(this.loadKey).bindMediaView(context, viewGroup, cJMediaListener);
                break;
            case "gdt":
                this.tencentSDKMap.get(this.loadKey).bindMediaView(context, viewGroup, cJMediaListener);
                break;
        }
    }

    public void destroy() {
        this.loadSuccessType = "destroy";
        this.loadKey = "";
        LogUtils.logV("renderNative:" + this.cjPosId, "destroy");
        Iterator<Map.Entry<String, TencentSDK>> it = this.tencentSDKMap.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().destroyRenderNative();
        }
        this.tencentSDKMap.clear();
        Iterator<Map.Entry<String, WangMSDK>> it2 = this.wmSDKMap.entrySet().iterator();
        while (it2.hasNext()) {
            it2.next().getValue().destroyRenderNative();
        }
        this.wmSDKMap.clear();
        Iterator<Map.Entry<String, KSSDK>> it3 = this.ksSDKMap.entrySet().iterator();
        while (it3.hasNext()) {
            it3.next().getValue().destroyRenderNative();
        }
        this.ksSDKMap.clear();
        Iterator<Map.Entry<String, QuMengSDK>> it4 = this.quMengSDKMap.entrySet().iterator();
        while (it4.hasNext()) {
            it4.next().getValue().destroy();
        }
        this.quMengSDKMap.clear();
        this.bdSDKMap.clear();
        Iterator<Map.Entry<String, FWSDK>> it5 = this.fwSDKMap.entrySet().iterator();
        while (it5.hasNext()) {
            it5.next().getValue().destroyRenderNative();
        }
        this.fwSDKMap.clear();
        Iterator<Map.Entry<String, JTSDK>> it6 = this.jtSDKMap.entrySet().iterator();
        while (it6.hasNext()) {
            it6.next().getValue().destroyRenderNative();
        }
        this.jtSDKMap.clear();
    }

    public int getEcpm() {
        if (this.mId == 0) {
            return 0;
        }
        return this.loadPrice;
    }

    public String getLoadSuccessType() {
        return this.loadSuccessType;
    }

    public RenderAdInfo getRenderAdInfo() {
        String str = this.loadSuccessType;
        str.hashCode();
        switch (str) {
            case "bd":
                this.renderAdInfo = this.bdSDKMap.get(this.loadKey).getRenderAdInfo();
                break;
            case "fw":
                this.renderAdInfo = this.fwSDKMap.get(this.loadKey).getRenderAdInfo();
                break;
            case "jt":
                this.renderAdInfo = this.jtSDKMap.get(this.loadKey).getRenderAdInfo();
                break;
            case "ks":
                this.renderAdInfo = this.ksSDKMap.get(this.loadKey).getRenderAdInfo();
                break;
            case "qm":
                this.renderAdInfo = this.quMengSDKMap.get(this.loadKey).getRenderAdInfo();
                break;
            case "wm":
                this.renderAdInfo = this.wmSDKMap.get(this.loadKey).getRenderAdInfo();
                break;
            case "gdt":
                this.renderAdInfo = this.tencentSDKMap.get(this.loadKey).getRenderAdInfo();
                break;
        }
        return this.renderAdInfo;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public void initData() {
        this.mId = 0;
        this.loadKey = "";
        this.loadSuccessType = "";
        this.requestId = "";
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

    public void loadAd(final Context context, String str, CJRenderListener cJRenderListener) {
        this.listener = cJRenderListener;
        this.context = context;
        this.cjPosId = str;
        initData();
        this.startTime = System.currentTimeMillis();
        LogUtils.logI("开始调用RenderNative", str);
        if (!SPUtils.getString(context, "ad" + this.cjPosId).equals("")) {
            toJson(SPUtils.getString(context, "ad" + this.cjPosId), "");
        }
        Common.handlerCommon.removeCallbacks(this.runTimeOut);
        Common.handlerCommon.postDelayed(this.runTimeOut, this.timeOut);
        HashMap map = new HashMap();
        map.put("appKey", Common.appKey);
        map.put("advertId", str);
        HttpUtils.httpPost(context, HttpCommon.Http_getAd, map, new HttpCallback() { // from class: cj.mobile.CJRenderNative.2
            @Override // p007cj.mobile.utils.HttpCallback
            public void onError(IOException iOException) {
                if (SPUtils.getString(context, "ad" + CJRenderNative.this.cjPosId).equals("")) {
                    CJRenderNative.this.code = "CJ-10001";
                    CJRenderNative.this.errMsg = "网络状态较差，请稍后重试~";
                    Common.handlerCommon.post(CJRenderNative.this.runFallsError);
                    Common.handlerCommon.post(CJRenderNative.this.runBiddingError);
                }
            }

            @Override // p007cj.mobile.utils.HttpCallback
            public void onSuccess(String str2) {
                if (SPUtils.getString(context, "ad" + CJRenderNative.this.cjPosId).equals("")) {
                    CJRenderNative.this.toJson(str2, Common.createRequestId());
                }
                SPUtils.putString(context, "ad" + CJRenderNative.this.cjPosId, str2);
            }
        });
    }

    public CJRenderNative setVideoSound(boolean z) {
        this.isVideoSound = z;
        return this;
    }

    public View transformView(Context context, ViewGroup viewGroup, List<View> list) {
        String str = this.loadSuccessType;
        str.hashCode();
        switch (str) {
            case "bd":
                return this.bdSDKMap.get(this.loadKey).bindRenderView(context, viewGroup, list, this.loadKey, this.loadPrice, this.mId, this.listener);
            case "fw":
                return this.fwSDKMap.get(this.loadKey).bindRenderView(context, viewGroup, list, this.loadKey, this.loadPrice, this.mId, this.listener);
            case "jt":
                return this.jtSDKMap.get(this.loadKey).bindRenderView(context, viewGroup, list, this.loadKey, this.loadPrice, this.mId, this.listener);
            case "ks":
                return this.ksSDKMap.get(this.loadKey).bindRenderView(context, viewGroup, list, this.loadKey, this.loadPrice, this.mId, this.listener);
            case "qm":
                return this.quMengSDKMap.get(this.loadKey).bindRenderView(context, viewGroup, list, this.loadKey, this.loadPrice, this.mId, this.listener);
            case "wm":
                return this.wmSDKMap.get(this.loadKey).bindRenderView(context, viewGroup, list, this.loadKey, this.loadPrice, this.mId, this.listener);
            case "gdt":
                return this.tencentSDKMap.get(this.loadKey).bindRenderView(context, viewGroup, list);
            default:
                return null;
        }
    }

    private void clearMemory(JSONArray jSONArray) {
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
            if (!strOptString2.equals(this.loadKey)) {
                strOptString.hashCode();
                switch (strOptString) {
                    case "fw":
                        if (this.fwSDKMap.get(strOptString2) != null) {
                            this.fwSDKMap.get(strOptString2).destroyRenderNative();
                            this.fwSDKMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "jt":
                        if (this.jtSDKMap.get(strOptString2) != null) {
                            this.jtSDKMap.get(strOptString2).destroyRenderNative();
                            this.jtSDKMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "ks":
                        if (this.ksSDKMap.get(strOptString2) != null) {
                            this.ksSDKMap.get(strOptString2).destroyRenderNative();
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
                    case "wm":
                        if (this.wmSDKMap.get(strOptString2) != null) {
                            this.wmSDKMap.get(strOptString2).destroyRenderNative();
                            this.wmSDKMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "gdt":
                        if (this.tencentSDKMap.get(strOptString2) != null) {
                            this.tencentSDKMap.get(strOptString2).destroyRenderNative();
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
