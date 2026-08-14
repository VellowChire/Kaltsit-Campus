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
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import p007cj.mobile.listener.CJIconListener;
import p007cj.mobile.p010ad.HicSDK;
import p007cj.mobile.utils.Common;
import p007cj.mobile.utils.HttpCallback;
import p007cj.mobile.utils.HttpCommon;
import p007cj.mobile.utils.HttpUtils;
import p007cj.mobile.utils.LogUtils;
import p007cj.mobile.utils.NewLoadItemListener;
import p007cj.mobile.utils.SPUtils;

/* JADX INFO: loaded from: classes.dex */
public class CJIcon {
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
    public CJIconListener listener;
    public boolean loadIsBidding;
    public String loadKey;
    public int mId;
    public String requestId;
    public int secondPrice;
    public long startTime;
    public final String adTypeStr = "Icon";
    public int loadNoSim = 1;
    public int parallelNum = 6;
    public String loadSuccessType = "";
    public String adType = "";
    public int loadPrice = -1;
    public int timeOut = 10000;
    public boolean isTimeOut = false;
    public Map<String, HicSDK> hicSDKMap = new HashMap();
    public boolean isShowClose = false;
    public boolean setIsShowFullPage = true;
    public boolean isVerticalPage = true;
    public CJIconListener tempListener = new CJIconListener() { // from class: cj.mobile.CJIcon.1
        @Override // p007cj.mobile.listener.CJIconListener
        public void loadSuccess(View view) {
            if ((CJIcon.this.biddingLoadSize > 0 || CJIcon.this.fallsLoadSize > 0) && !CJIcon.this.isTimeOut) {
                return;
            }
            if (((CJIcon.this.fallsIndex < CJIcon.this.fallsDataSize || CJIcon.this.biddingIndex < CJIcon.this.biddingDataSize) && !CJIcon.this.isTimeOut) || CJIcon.this.isOnLoad) {
                return;
            }
            if (CJIcon.this.loadPrice < 0) {
                CJIcon.this.code = "CJ-10004";
                CJIcon.this.errMsg = "广告填充失败，请稍后尝试~";
                CJIcon.this.tempListener.onError(CJIcon.this.code, CJIcon.this.errMsg);
                return;
            }
            CJIcon.this.isOnLoad = true;
            String str = CJIcon.this.loadSuccessType;
            str.hashCode();
            final View iconView = (str.equals(Common.hicStr) && CJIcon.this.hicSDKMap.get(CJIcon.this.loadKey) != null) ? ((HicSDK) CJIcon.this.hicSDKMap.get(CJIcon.this.loadKey)).getIconView() : null;
            if (iconView != null) {
                Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJIcon.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        CJIcon cJIcon = CJIcon.this;
                        cJIcon.adType = cJIcon.loadSuccessType;
                        CJIcon.this.biddingResult();
                        if (CJIcon.this.listener != null) {
                            CJIcon.this.listener.loadSuccess(iconView);
                        }
                    }
                });
                return;
            }
            CJIcon.this.code = "CJ-10004";
            CJIcon.this.errMsg = "广告填充失败，请稍后尝试~";
            CJIcon.this.tempListener.onError(CJIcon.this.code, CJIcon.this.errMsg);
        }

        @Override // p007cj.mobile.listener.CJIconListener
        public void onClick() {
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJIcon.1.4
                @Override // java.lang.Runnable
                public void run() {
                    if (CJIcon.this.listener != null) {
                        CJIcon.this.listener.onClick();
                    }
                }
            });
        }

        @Override // p007cj.mobile.listener.CJIconListener
        public void onClose() {
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJIcon.1.5
                @Override // java.lang.Runnable
                public void run() {
                    if (CJIcon.this.listener != null) {
                        CJIcon.this.listener.onClose();
                    }
                }
            });
        }

        @Override // p007cj.mobile.listener.CJIconListener
        public void onError(final String str, final String str2) {
            if (CJIcon.this.isOnLoad) {
                return;
            }
            CJIcon.this.isOnLoad = true;
            CJIcon.this.biddingResult();
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJIcon.1.3
                @Override // java.lang.Runnable
                public void run() {
                    if (CJIcon.this.listener != null) {
                        CJIcon.this.listener.onError(str, str2);
                    }
                }
            });
        }

        @Override // p007cj.mobile.listener.CJIconListener
        public void onShow() {
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJIcon.1.2
                @Override // java.lang.Runnable
                public void run() {
                    if (CJIcon.this.listener != null) {
                        CJIcon.this.listener.onShow();
                    }
                }
            });
        }
    };
    public Runnable runTimeOut = new Runnable() { // from class: cj.mobile.CJIcon.2
        @Override // java.lang.Runnable
        public void run() {
            if (CJIcon.this.isOnLoad) {
                return;
            }
            CJIcon.this.isTimeOut = true;
            if (CJIcon.this.loadPrice >= 0) {
                CJIcon.this.tempListener.loadSuccess(null);
                return;
            }
            CJIcon.this.code = "CJ-10008";
            CJIcon.this.errMsg = "加载超时";
            CJIcon.this.tempListener.onError(CJIcon.this.code, CJIcon.this.errMsg);
        }
    };
    public Runnable runFallsError = new Runnable() { // from class: cj.mobile.CJIcon.4
        @Override // java.lang.Runnable
        public void run() {
            CJIcon.this.isFallsError = true;
            if (CJIcon.this.isBiddingError && CJIcon.this.isFallsError && !CJIcon.this.isOnLoad) {
                CJIcon.this.tempListener.onError(CJIcon.this.code, CJIcon.this.errMsg);
            }
        }
    };
    public Runnable runBiddingError = new Runnable() { // from class: cj.mobile.CJIcon.5
        @Override // java.lang.Runnable
        public void run() {
            CJIcon.this.isBiddingError = true;
            if (CJIcon.this.isBiddingError && CJIcon.this.isFallsError && CJIcon.this.loadPrice < 0) {
                CJIcon.this.tempListener.onError(CJIcon.this.code, CJIcon.this.errMsg);
            }
        }
    };
    public Runnable runSortFirst = new Runnable() { // from class: cj.mobile.CJIcon.6
        @Override // java.lang.Runnable
        public void run() {
            if (Common.initState == 2) {
                CJIcon.this.handlerSort.post(CJIcon.this.runBiddingSort);
                CJIcon.this.handlerSort.post(CJIcon.this.runFallsSort);
            } else {
                if (CJIcon.this.isOnLoad) {
                    return;
                }
                LogUtils.logV("Icon", "waitInit");
                CJIcon.this.handlerSort.postDelayed(CJIcon.this.runSortFirst, 200L);
            }
        }
    };
    public Runnable runFallsSort = new Runnable() { // from class: cj.mobile.CJIcon.7
        @Override // java.lang.Runnable
        public void run() {
            CJIcon cJIcon = CJIcon.this;
            cJIcon.sort(cJIcon.fallsData, CJIcon.this.fallsIndex, CJIcon.this.parallelNum);
        }
    };
    public Runnable runBiddingSort = new Runnable() { // from class: cj.mobile.CJIcon.8
        @Override // java.lang.Runnable
        public void run() {
            CJIcon cJIcon = CJIcon.this;
            cJIcon.sortBidding(cJIcon.biddingData, CJIcon.this.biddingIndex);
        }
    };
    public NewLoadItemListener ensureLoadItemListener = new NewLoadItemListener() { // from class: cj.mobile.CJIcon.9
        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onError(String str, String str2) {
            if (CJIcon.this.loadSuccessType.equals("destroy")) {
                return;
            }
            CJIcon.this.fallsLoadSizeCut();
            if (CJIcon.this.isTimeOut) {
                return;
            }
            if (CJIcon.this.fallsLoadSize > 0 || CJIcon.this.fallsIndex < CJIcon.this.fallsDataSize || CJIcon.this.loadPrice < 0) {
                CJIcon.this.handlerSort.post(new Runnable() { // from class: cj.mobile.CJIcon.9.1
                    @Override // java.lang.Runnable
                    public void run() {
                        CJIcon cJIcon = CJIcon.this;
                        cJIcon.sort(cJIcon.fallsData, CJIcon.this.fallsIndex, 1);
                    }
                });
            } else {
                CJIcon.this.tempListener.loadSuccess(null);
            }
        }

        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onLoad(String str, String str2, int i) {
            LogUtils.logV("Icon-loadSuccess", str + "-" + str2);
            if (CJIcon.this.loadSuccessType.equals("destroy")) {
                return;
            }
            CJIcon.this.fallsLoadSizeCut();
            if (CJIcon.this.isTimeOut) {
                return;
            }
            if (i > CJIcon.this.loadPrice) {
                CJIcon cJIcon = CJIcon.this;
                cJIcon.secondPrice = cJIcon.loadPrice;
                CJIcon.this.loadIsBidding = false;
                CJIcon.this.loadPrice = i;
                CJIcon.this.loadSuccessType = str;
                CJIcon.this.loadKey = str2;
            }
            if (CJIcon.this.fallsLoadSize <= 0) {
                CJIcon.this.fallsDataSize = r3.fallsIndex - 1;
                CJIcon.this.tempListener.loadSuccess(null);
            }
        }

        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onShow(int i) {
            if (i == 9) {
                CJIcon.this.adType = Common.sigStr;
                return;
            }
            if (i == 13) {
                CJIcon.this.adType = Common.csjStr;
                return;
            }
            if (i == 16) {
                CJIcon.this.adType = "gdt";
                return;
            }
            if (i == 19) {
                CJIcon.this.adType = "ks";
            } else if (i == 21) {
                CJIcon.this.adType = Common.bdStr;
            } else {
                if (i != 27) {
                    return;
                }
                CJIcon.this.adType = "as";
            }
        }
    };
    public final NewLoadItemListener biddingLoadItemListener = new NewLoadItemListener() { // from class: cj.mobile.CJIcon.10
        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onError(String str, String str2) {
            CJIcon.this.biddingLoadSizeCut();
            if (CJIcon.this.loadSuccessType.equals("destroy") || CJIcon.this.isTimeOut) {
                return;
            }
            if (CJIcon.this.biddingLoadSize > 0 || CJIcon.this.loadPrice < 0) {
                CJIcon.this.handlerSort.post(CJIcon.this.runBiddingSort);
            } else {
                CJIcon.this.tempListener.loadSuccess(null);
            }
        }

        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onLoad(String str, String str2, int i) {
            LogUtils.logV("Icon-loadSuccess", str + "-" + str2);
            CJIcon.this.biddingLoadSizeCut();
            if (CJIcon.this.loadSuccessType.equals("destroy") || CJIcon.this.isTimeOut) {
                return;
            }
            if (i > CJIcon.this.loadPrice) {
                CJIcon cJIcon = CJIcon.this;
                cJIcon.secondPrice = cJIcon.loadPrice;
                CJIcon.this.loadIsBidding = true;
                CJIcon.this.loadPrice = i;
                CJIcon.this.loadSuccessType = str;
                CJIcon.this.loadKey = str2;
            }
            if (CJIcon.this.biddingLoadSize <= 0) {
                CJIcon.this.tempListener.loadSuccess(null);
            } else {
                CJIcon.this.handlerSort.post(CJIcon.this.runBiddingSort);
            }
        }

        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onShow(int i) {
            if (i == 9) {
                CJIcon.this.adType = Common.sigStr;
                return;
            }
            if (i == 13) {
                CJIcon.this.adType = Common.csjStr;
                return;
            }
            if (i == 16) {
                CJIcon.this.adType = "gdt";
                return;
            }
            if (i == 19) {
                CJIcon.this.adType = "ks";
            } else if (i == 21) {
                CJIcon.this.adType = Common.bdStr;
            } else {
                if (i != 27) {
                    return;
                }
                CJIcon.this.adType = "as";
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

    private void fallsLoadSizeAdd() {
        this.fallsLoadSize++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fallsLoadSizeCut() {
        this.fallsLoadSize--;
    }

    private void loadHIC(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJIcon.11
            @Override // java.lang.Runnable
            public void run() {
                CJIcon.this.hicSDKMap.put(str, new HicSDK().setIsBidding(z).setInfo(CJIcon.this.isShowClose, CJIcon.this.setIsShowFullPage, CJIcon.this.isVerticalPage));
                ((HicSDK) CJIcon.this.hicSDKMap.get(str)).setDeduct(CJIcon.this.mId).setPriceCpm(i).loadIcon(CJIcon.this.activity, CJIcon.this.cjPosId, str, CJIcon.this.requestId, CJIcon.this.tempListener, newLoadItemListener);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sort(JSONArray jSONArray, int i, int i2) {
        String str;
        int i3;
        int i4 = i2;
        int i5 = i;
        while (i5 < i + i4 && this.fallsDataSize - 1 >= i5) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i5);
            int i6 = i5 + 1;
            this.fallsIndex = i6;
            String strOptString = jSONObjectOptJSONObject.optString("plat");
            int iOptInt = jSONObjectOptJSONObject.optInt(AtomString.ATOM_EXT_sort);
            String strOptString2 = jSONObjectOptJSONObject.optString("id");
            if (strOptString != null && strOptString.indexOf("-") > 0) {
                strOptString = strOptString.substring(0, strOptString.indexOf("-"));
            }
            int i7 = this.mId;
            if (i7 != 0) {
                str = "-";
                i3 = (int) ((((double) iOptInt) * (10000.0d - ((double) i7))) / 10000.0d);
            } else {
                str = "-";
                i3 = iOptInt;
            }
            if (i3 < this.loadPrice) {
                LogUtils.logV("Icon", "已有更高价格：" + strOptString + str + strOptString2);
                this.fallsDataSize = this.fallsIndex + (-1);
                if (i5 == i) {
                    this.tempListener.loadSuccess(null);
                    return;
                }
                return;
            }
            jSONObjectOptJSONObject.optString("token");
            strOptString.hashCode();
            if (!strOptString.equals(Common.hicStr)) {
                i4++;
                LogUtils.logV("Icon----" + strOptString, "不在正规渠道内，请联系广告商且提供log日志");
            } else if (TextUtils.isEmpty(strOptString2) || !Common.isLoadHIC) {
                i4++;
                LogUtils.logV("Icon----" + strOptString, "未初始化，跳过");
            } else {
                loadHIC(strOptString2.trim(), iOptInt, false, this.ensureLoadItemListener);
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
        while (i < this.biddingDataSize) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            i++;
            this.biddingIndex = i;
            String strOptString = jSONObjectOptJSONObject.optString("plat");
            int iOptInt = jSONObjectOptJSONObject.optInt(AtomString.ATOM_EXT_sort);
            String strOptString2 = jSONObjectOptJSONObject.optString("id");
            if (strOptString != null && strOptString.indexOf("-") > 0) {
                strOptString = strOptString.substring(0, strOptString.indexOf("-"));
            }
            jSONObjectOptJSONObject.optString("token");
            strOptString.hashCode();
            if (!strOptString.equals(Common.hicStr)) {
                LogUtils.logV("Icon----" + strOptString, "不在正规渠道内，请联系广告商且提供log日志");
            } else if (TextUtils.isEmpty(strOptString2) || !Common.isLoadHIC) {
                LogUtils.logV("Icon----" + strOptString, "未初始化，跳过");
            } else {
                loadHIC(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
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
            LogUtils.logI("Icon-http", this.requestId + "-" + this.parallelNum);
            if (Common.initState == 1) {
                LogUtils.logV("Icon", "waitInit");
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
        HttpUtils.sendHttpTask(this.activity, this.cjPosId, this.mId, this.requestId, System.currentTimeMillis() - this.startTime);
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

    public void loadAd(final Activity activity, String str, CJIconListener cJIconListener) {
        this.activity = activity;
        this.cjPosId = str;
        this.listener = cJIconListener;
        initData();
        this.startTime = System.currentTimeMillis();
        LogUtils.logI("开始调用Icon", str);
        if (!SPUtils.getString(activity, "ad" + this.cjPosId).equals("")) {
            toJson(SPUtils.getString(activity, "ad" + this.cjPosId), "");
        }
        Common.handlerCommon.removeCallbacks(this.runTimeOut);
        Common.handlerCommon.postDelayed(this.runTimeOut, this.timeOut);
        HashMap map = new HashMap();
        map.put("appKey", Common.appKey);
        map.put("advertId", str);
        HttpUtils.httpPost(activity, HttpCommon.Http_getAd, map, new HttpCallback() { // from class: cj.mobile.CJIcon.3
            @Override // p007cj.mobile.utils.HttpCallback
            public void onError(IOException iOException) {
                if (SPUtils.getString(activity, "ad" + CJIcon.this.cjPosId).equals("")) {
                    CJIcon.this.code = "CJ-10001";
                    CJIcon.this.errMsg = "网络状态较差，请稍后重试~";
                    Common.handlerCommon.post(CJIcon.this.runFallsError);
                    Common.handlerCommon.post(CJIcon.this.runBiddingError);
                }
            }

            @Override // p007cj.mobile.utils.HttpCallback
            public void onSuccess(String str2) {
                if (SPUtils.getString(activity, "ad" + CJIcon.this.cjPosId).equals("")) {
                    CJIcon.this.toJson(str2, Common.createRequestId());
                }
                SPUtils.putString(activity, "ad" + CJIcon.this.cjPosId, str2);
            }
        });
    }

    public CJIcon setIsShowClose(boolean z) {
        this.isShowClose = z;
        return this;
    }

    public CJIcon setIsShowFullPage(boolean z) {
        this.setIsShowFullPage = z;
        return this;
    }

    public CJIcon setIsVerticalPage(boolean z) {
        this.isVerticalPage = z;
        return this;
    }
}
