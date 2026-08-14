package p007cj.mobile;

import android.content.Context;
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
import p007cj.mobile.listener.CJNativeExpressListener;
import p007cj.mobile.p010ad.BDSDK;
import p007cj.mobile.p010ad.BeiZiSdk;
import p007cj.mobile.p010ad.FWSDK;
import p007cj.mobile.p010ad.HuiXSDK;
import p007cj.mobile.p010ad.JDSDK;
import p007cj.mobile.p010ad.JTSDK;
import p007cj.mobile.p010ad.JYSDK;
import p007cj.mobile.p010ad.KSSDK;
import p007cj.mobile.p010ad.OctopusSDK;
import p007cj.mobile.p010ad.QXSDK;
import p007cj.mobile.p010ad.QuMengSDK;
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
public class CJNativeExpress {
    public Context activity;
    public JSONArray biddingData;
    public int biddingDataSize;
    public int biddingIndex;
    public int biddingLoadSize;
    public String cjPosId;
    public String code;
    public int count;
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
    public CJNativeExpressListener listener;
    public boolean loadIsBidding;
    public String loadKey;
    public int mId;
    public String requestId;
    public int secondPrice;
    public long startTime;
    public int width;
    public final String adTypeStr = "nativeExpress";
    public int loadNoSim = 1;
    public int parallelNum = 6;
    public String loadSuccessType = "";
    public String adType = "";
    public int loadPrice = -1;
    public int timeOut = 10000;
    public boolean isTimeOut = false;
    public boolean isVideoSound = false;
    public int autoPlay = 0;
    public Map<String, TencentSDK> tencentSDKMap = new HashMap();
    public Map<String, TTSDK> ttSdkMap = new HashMap();
    public Map<String, KSSDK> ksSdkMap = new HashMap();
    public Map<String, BDSDK> bdSdkMap = new HashMap();
    public Map<String, TaKuSDK> tkSdkMap = new HashMap();
    public Map<String, QuMengSDK> qmSdkMap = new HashMap();
    public Map<String, BeiZiSdk> bzSdkMap = new HashMap();
    public Map<String, JYSDK> jySDKMap = new HashMap();
    public Map<String, OctopusSDK> octopusSDKMap = new HashMap();
    public Map<String, WangMSDK> wmSDKMap = new HashMap();
    public Map<String, HuiXSDK> huiXSDKMap = new HashMap();
    public Map<String, FWSDK> fwSDKMap = new HashMap();
    public Map<String, JDSDK> jdSDKMap = new HashMap();
    public Map<String, ZFSDK> zfSDKMap = new HashMap();
    public Map<String, QXSDK> qxSDKMap = new HashMap();
    public Map<String, JTSDK> jtSDKMap = new HashMap();
    public CJNativeExpressListener tempListener = new CJNativeExpressListener() { // from class: cj.mobile.CJNativeExpress.1
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:143:0x0407  */
        @Override // p007cj.mobile.listener.CJNativeExpressListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void loadSuccess(View view) {
            final View nativeExpressView;
            if ((CJNativeExpress.this.biddingLoadSize > 0 || CJNativeExpress.this.fallsLoadSize > 0) && !CJNativeExpress.this.isTimeOut) {
                return;
            }
            if (((CJNativeExpress.this.fallsIndex < CJNativeExpress.this.fallsDataSize || CJNativeExpress.this.biddingIndex < CJNativeExpress.this.biddingDataSize) && !CJNativeExpress.this.isTimeOut) || CJNativeExpress.this.isOnLoad) {
                return;
            }
            if (CJNativeExpress.this.loadPrice < 0) {
                CJNativeExpress.this.code = "CJ-10004";
                CJNativeExpress.this.errMsg = "广告填充失败，请稍后尝试~";
                CJNativeExpress.this.tempListener.onError(CJNativeExpress.this.code, CJNativeExpress.this.errMsg);
                return;
            }
            CJNativeExpress.this.isOnLoad = true;
            String str = CJNativeExpress.this.loadSuccessType;
            str.hashCode();
            switch (str) {
                case "as":
                    if (CJNativeExpress.this.bzSdkMap.get(CJNativeExpress.this.loadKey) == null) {
                        nativeExpressView = null;
                        break;
                    } else {
                        nativeExpressView = ((BeiZiSdk) CJNativeExpress.this.bzSdkMap.get(CJNativeExpress.this.loadKey)).getNativeExpressView();
                        break;
                    }
                    break;
                case "bd":
                    if (CJNativeExpress.this.bdSdkMap.get(CJNativeExpress.this.loadKey) != null) {
                        nativeExpressView = ((BDSDK) CJNativeExpress.this.bdSdkMap.get(CJNativeExpress.this.loadKey)).getNativeExpressView();
                        break;
                    }
                    break;
                case "fw":
                    if (CJNativeExpress.this.fwSDKMap.get(CJNativeExpress.this.loadKey) != null) {
                        nativeExpressView = ((FWSDK) CJNativeExpress.this.fwSDKMap.get(CJNativeExpress.this.loadKey)).getNativeExpressView();
                        break;
                    }
                    break;
                case "gm":
                case "csj":
                    if (CJNativeExpress.this.ttSdkMap.get(CJNativeExpress.this.loadKey) != null) {
                        nativeExpressView = ((TTSDK) CJNativeExpress.this.ttSdkMap.get(CJNativeExpress.this.loadKey)).getNativeExpressView();
                        break;
                    }
                    break;
                case "hx":
                    if (CJNativeExpress.this.huiXSDKMap.get(CJNativeExpress.this.loadKey) != null) {
                        nativeExpressView = ((HuiXSDK) CJNativeExpress.this.huiXSDKMap.get(CJNativeExpress.this.loadKey)).getNativeExpressView();
                        break;
                    }
                    break;
                case "jd":
                    if (CJNativeExpress.this.jdSDKMap.get(CJNativeExpress.this.loadKey) != null) {
                        nativeExpressView = ((JDSDK) CJNativeExpress.this.jdSDKMap.get(CJNativeExpress.this.loadKey)).getNativeExpressView();
                        break;
                    }
                    break;
                case "jt":
                    if (CJNativeExpress.this.jtSDKMap.get(CJNativeExpress.this.loadKey) != null) {
                        nativeExpressView = ((JTSDK) CJNativeExpress.this.jtSDKMap.get(CJNativeExpress.this.loadKey)).getNativeExpressView();
                        break;
                    }
                    break;
                case "jy":
                    if (CJNativeExpress.this.jySDKMap.get(CJNativeExpress.this.loadKey) != null) {
                        nativeExpressView = ((JYSDK) CJNativeExpress.this.jySDKMap.get(CJNativeExpress.this.loadKey)).getNativeExpressView();
                        break;
                    }
                    break;
                case "ks":
                    if (CJNativeExpress.this.ksSdkMap.get(CJNativeExpress.this.loadKey) != null) {
                        nativeExpressView = ((KSSDK) CJNativeExpress.this.ksSdkMap.get(CJNativeExpress.this.loadKey)).getNativeExpressView();
                        break;
                    }
                    break;
                case "qm":
                    if (CJNativeExpress.this.qmSdkMap.get(CJNativeExpress.this.loadKey) != null) {
                        nativeExpressView = ((QuMengSDK) CJNativeExpress.this.qmSdkMap.get(CJNativeExpress.this.loadKey)).getNativeExpressView();
                        break;
                    }
                    break;
                case "qx":
                    if (CJNativeExpress.this.qxSDKMap.get(CJNativeExpress.this.loadKey) != null) {
                        nativeExpressView = ((QXSDK) CJNativeExpress.this.qxSDKMap.get(CJNativeExpress.this.loadKey)).getNativeExpressView();
                        break;
                    }
                    break;
                case "tk":
                    if (CJNativeExpress.this.tkSdkMap.get(CJNativeExpress.this.loadKey) != null) {
                        nativeExpressView = ((TaKuSDK) CJNativeExpress.this.tkSdkMap.get(CJNativeExpress.this.loadKey)).getNativeExpressView();
                        break;
                    }
                    break;
                case "wm":
                    if (CJNativeExpress.this.wmSDKMap.get(CJNativeExpress.this.loadKey) != null) {
                        nativeExpressView = ((WangMSDK) CJNativeExpress.this.wmSDKMap.get(CJNativeExpress.this.loadKey)).getNativeExpressView();
                        break;
                    }
                    break;
                case "zf":
                    if (CJNativeExpress.this.zfSDKMap.get(CJNativeExpress.this.loadKey) != null) {
                        nativeExpressView = ((ZFSDK) CJNativeExpress.this.zfSDKMap.get(CJNativeExpress.this.loadKey)).getNativeExpressView();
                        break;
                    }
                    break;
                case "zy":
                    if (CJNativeExpress.this.octopusSDKMap.get(CJNativeExpress.this.loadKey) != null) {
                        nativeExpressView = ((OctopusSDK) CJNativeExpress.this.octopusSDKMap.get(CJNativeExpress.this.loadKey)).getNativeExpressView();
                        break;
                    }
                    break;
                case "gdt":
                    if (CJNativeExpress.this.tencentSDKMap.get(CJNativeExpress.this.loadKey) != null) {
                        nativeExpressView = ((TencentSDK) CJNativeExpress.this.tencentSDKMap.get(CJNativeExpress.this.loadKey)).getNativeExpressView();
                        break;
                    }
                    break;
            }
            if (nativeExpressView != null) {
                Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJNativeExpress.1.5
                    @Override // java.lang.Runnable
                    public void run() {
                        CJNativeExpress.this.biddingResult();
                        CJNativeExpress cJNativeExpress = CJNativeExpress.this;
                        cJNativeExpress.adType = cJNativeExpress.loadSuccessType;
                        if (CJNativeExpress.this.listener != null) {
                            CJNativeExpress.this.listener.loadSuccess(nativeExpressView);
                        }
                    }
                });
                return;
            }
            CJNativeExpress.this.code = "CJ-10004";
            CJNativeExpress.this.errMsg = "广告填充失败，请稍后尝试~";
            CJNativeExpress.this.tempListener.onError(CJNativeExpress.this.code, CJNativeExpress.this.errMsg);
        }

        @Override // p007cj.mobile.listener.CJNativeExpressListener
        public void onClick(final View view) {
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJNativeExpress.1.3
                @Override // java.lang.Runnable
                public void run() {
                    if (CJNativeExpress.this.listener != null) {
                        CJNativeExpress.this.listener.onClick(view);
                    }
                }
            });
        }

        @Override // p007cj.mobile.listener.CJNativeExpressListener
        public void onClose(final View view) {
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJNativeExpress.1.4
                @Override // java.lang.Runnable
                public void run() {
                    if (CJNativeExpress.this.listener != null) {
                        CJNativeExpress.this.listener.onClose(view);
                    }
                }
            });
        }

        @Override // p007cj.mobile.listener.CJNativeExpressListener
        public void onError(final String str, final String str2) {
            if (CJNativeExpress.this.isOnLoad) {
                return;
            }
            CJNativeExpress.this.isOnLoad = true;
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJNativeExpress.1.2
                @Override // java.lang.Runnable
                public void run() {
                    CJNativeExpress.this.biddingResult();
                    if (CJNativeExpress.this.listener != null) {
                        CJNativeExpress.this.listener.onError(str, str2);
                    }
                }
            });
        }

        @Override // p007cj.mobile.listener.CJNativeExpressListener
        public void onShow(final View view) {
            Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJNativeExpress.1.1
                @Override // java.lang.Runnable
                public void run() {
                    if (CJNativeExpress.this.listener != null) {
                        CJNativeExpress.this.listener.onShow(view);
                    }
                }
            });
        }
    };
    public Runnable runTimeOut = new Runnable() { // from class: cj.mobile.CJNativeExpress.3
        @Override // java.lang.Runnable
        public void run() {
            if (CJNativeExpress.this.isOnLoad) {
                return;
            }
            CJNativeExpress.this.isTimeOut = true;
            if (CJNativeExpress.this.loadPrice >= 0) {
                CJNativeExpress.this.tempListener.loadSuccess(null);
                return;
            }
            CJNativeExpress.this.code = "CJ-10008";
            CJNativeExpress.this.errMsg = "加载超时";
            CJNativeExpress.this.tempListener.onError(CJNativeExpress.this.code, CJNativeExpress.this.errMsg);
        }
    };
    public Runnable runFallsError = new Runnable() { // from class: cj.mobile.CJNativeExpress.4
        @Override // java.lang.Runnable
        public void run() {
            CJNativeExpress.this.isFallsError = true;
            if (CJNativeExpress.this.isBiddingError && CJNativeExpress.this.isFallsError && !CJNativeExpress.this.isOnLoad) {
                CJNativeExpress.this.tempListener.onError(CJNativeExpress.this.code, CJNativeExpress.this.errMsg);
            }
        }
    };
    public Runnable runBiddingError = new Runnable() { // from class: cj.mobile.CJNativeExpress.5
        @Override // java.lang.Runnable
        public void run() {
            CJNativeExpress.this.isBiddingError = true;
            if (CJNativeExpress.this.isBiddingError && CJNativeExpress.this.isFallsError && CJNativeExpress.this.loadPrice < 0) {
                CJNativeExpress.this.tempListener.onError(CJNativeExpress.this.code, CJNativeExpress.this.errMsg);
            }
        }
    };
    public Runnable runSortFirst = new Runnable() { // from class: cj.mobile.CJNativeExpress.6
        @Override // java.lang.Runnable
        public void run() {
            if (Common.initState == 2) {
                CJNativeExpress.this.handlerSort.post(CJNativeExpress.this.runBiddingSort);
                CJNativeExpress.this.handlerSort.post(CJNativeExpress.this.runFallsSort);
            } else {
                if (CJNativeExpress.this.isOnLoad) {
                    return;
                }
                LogUtils.logV("nativeExpress", "waitInit");
                CJNativeExpress.this.handlerSort.postDelayed(CJNativeExpress.this.runSortFirst, 200L);
            }
        }
    };
    public Runnable runFallsSort = new Runnable() { // from class: cj.mobile.CJNativeExpress.7
        @Override // java.lang.Runnable
        public void run() {
            CJNativeExpress cJNativeExpress = CJNativeExpress.this;
            cJNativeExpress.sort(cJNativeExpress.fallsData, CJNativeExpress.this.fallsIndex, CJNativeExpress.this.parallelNum);
        }
    };
    public Runnable runBiddingSort = new Runnable() { // from class: cj.mobile.CJNativeExpress.8
        @Override // java.lang.Runnable
        public void run() {
            CJNativeExpress cJNativeExpress = CJNativeExpress.this;
            cJNativeExpress.sortBidding(cJNativeExpress.biddingData, CJNativeExpress.this.biddingIndex);
        }
    };
    public NewLoadItemListener ensureLoadItemListener = new NewLoadItemListener() { // from class: cj.mobile.CJNativeExpress.9
        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onError(String str, String str2) {
            if (CJNativeExpress.this.loadSuccessType.equals("destroy")) {
                return;
            }
            CJNativeExpress.this.fallsLoadSizeCut();
            if (CJNativeExpress.this.isTimeOut) {
                return;
            }
            if (CJNativeExpress.this.fallsLoadSize > 0 || CJNativeExpress.this.fallsIndex < CJNativeExpress.this.fallsDataSize || CJNativeExpress.this.loadPrice < 0) {
                CJNativeExpress.this.handlerSort.post(new Runnable() { // from class: cj.mobile.CJNativeExpress.9.1
                    @Override // java.lang.Runnable
                    public void run() {
                        CJNativeExpress cJNativeExpress = CJNativeExpress.this;
                        cJNativeExpress.sort(cJNativeExpress.fallsData, CJNativeExpress.this.fallsIndex, 1);
                    }
                });
            } else {
                CJNativeExpress.this.tempListener.loadSuccess(null);
            }
        }

        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onLoad(String str, String str2, int i) {
            LogUtils.logV("nativeExpress-loadSuccess", str + "-" + str2);
            if (CJNativeExpress.this.loadSuccessType.equals("destroy")) {
                return;
            }
            CJNativeExpress.this.fallsLoadSizeCut();
            if (CJNativeExpress.this.isTimeOut) {
                return;
            }
            if (i > CJNativeExpress.this.loadPrice) {
                CJNativeExpress cJNativeExpress = CJNativeExpress.this;
                cJNativeExpress.secondPrice = cJNativeExpress.loadPrice;
                CJNativeExpress.this.loadIsBidding = false;
                CJNativeExpress.this.loadPrice = i;
                CJNativeExpress.this.loadSuccessType = str;
                CJNativeExpress.this.loadKey = str2;
            }
            if (CJNativeExpress.this.fallsLoadSize <= 0) {
                CJNativeExpress.this.fallsDataSize = r3.fallsIndex - 1;
                CJNativeExpress.this.tempListener.loadSuccess(null);
            }
        }

        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onShow(int i) {
            if (i == 9) {
                CJNativeExpress.this.adType = Common.sigStr;
                return;
            }
            if (i == 13) {
                CJNativeExpress.this.adType = Common.csjStr;
                return;
            }
            if (i == 16) {
                CJNativeExpress.this.adType = "gdt";
                return;
            }
            if (i == 19) {
                CJNativeExpress.this.adType = "ks";
            } else if (i == 21) {
                CJNativeExpress.this.adType = Common.bdStr;
            } else {
                if (i != 27) {
                    return;
                }
                CJNativeExpress.this.adType = "as";
            }
        }
    };
    public final NewLoadItemListener biddingLoadItemListener = new NewLoadItemListener() { // from class: cj.mobile.CJNativeExpress.10
        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onError(String str, String str2) {
            CJNativeExpress.this.biddingLoadSizeCut();
            if (CJNativeExpress.this.loadSuccessType.equals("destroy") || CJNativeExpress.this.isTimeOut) {
                return;
            }
            if (CJNativeExpress.this.biddingLoadSize > 0 || CJNativeExpress.this.loadPrice < 0) {
                CJNativeExpress.this.handlerSort.post(CJNativeExpress.this.runBiddingSort);
            } else {
                CJNativeExpress.this.tempListener.loadSuccess(null);
            }
        }

        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onLoad(String str, String str2, int i) {
            LogUtils.logV("nativeExpress-loadSuccess", str + "-" + str2);
            CJNativeExpress.this.biddingLoadSizeCut();
            if (CJNativeExpress.this.loadSuccessType.equals("destroy") || CJNativeExpress.this.isTimeOut) {
                return;
            }
            if (i > CJNativeExpress.this.loadPrice) {
                CJNativeExpress cJNativeExpress = CJNativeExpress.this;
                cJNativeExpress.secondPrice = cJNativeExpress.loadPrice;
                CJNativeExpress.this.loadIsBidding = true;
                CJNativeExpress.this.loadPrice = i;
                CJNativeExpress.this.loadSuccessType = str;
                CJNativeExpress.this.loadKey = str2;
            }
            if (CJNativeExpress.this.biddingLoadSize <= 0) {
                CJNativeExpress.this.tempListener.loadSuccess(null);
            } else {
                CJNativeExpress.this.handlerSort.post(CJNativeExpress.this.runBiddingSort);
            }
        }

        @Override // p007cj.mobile.utils.NewLoadItemListener
        public void onShow(int i) {
            if (i == 9) {
                CJNativeExpress.this.adType = Common.sigStr;
                return;
            }
            if (i == 13) {
                CJNativeExpress.this.adType = Common.csjStr;
                return;
            }
            if (i == 16) {
                CJNativeExpress.this.adType = "gdt";
                return;
            }
            if (i == 19) {
                CJNativeExpress.this.adType = "ks";
            } else if (i == 21) {
                CJNativeExpress.this.adType = Common.bdStr;
            } else {
                if (i != 27) {
                    return;
                }
                CJNativeExpress.this.adType = "as";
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

    private void loadBD(final String str, final int i, final String str2, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJNativeExpress.23
            @Override // java.lang.Runnable
            public void run() {
                CJNativeExpress.this.bdSdkMap.put(str, new BDSDK().setIsBidding(z));
                ((BDSDK) CJNativeExpress.this.bdSdkMap.get(str)).setDeduct(CJNativeExpress.this.mId).setIsVideoSound(CJNativeExpress.this.isVideoSound).setIsContendAppKey(str2).setPriceCpm(i).loadNativeExpress(CJNativeExpress.this.activity, CJNativeExpress.this.cjPosId, CJNativeExpress.this.requestId, str, CJNativeExpress.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadBZ(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJNativeExpress.20
            @Override // java.lang.Runnable
            public void run() {
                CJNativeExpress.this.bzSdkMap.put(str, new BeiZiSdk().setIsBidding(z));
                ((BeiZiSdk) CJNativeExpress.this.bzSdkMap.get(str)).setDeduct(CJNativeExpress.this.mId).setPriceCpm(i).loadNativeExpress(CJNativeExpress.this.activity, CJNativeExpress.this.cjPosId, CJNativeExpress.this.requestId, str, CJNativeExpress.this.width, CJNativeExpress.this.height, CJNativeExpress.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadFW(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJNativeExpress.15
            @Override // java.lang.Runnable
            public void run() {
                CJNativeExpress.this.fwSDKMap.put(str, new FWSDK().setIsBidding(z));
                ((FWSDK) CJNativeExpress.this.fwSDKMap.get(str)).setDeduct(CJNativeExpress.this.mId).setIsVideoSound(CJNativeExpress.this.isVideoSound).setPriceCpm(i).loadNativeExpress(CJNativeExpress.this.activity, CJNativeExpress.this.cjPosId, str, CJNativeExpress.this.requestId, CJNativeExpress.this.width, CJNativeExpress.this.height, CJNativeExpress.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadHX(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJNativeExpress.16
            @Override // java.lang.Runnable
            public void run() {
                CJNativeExpress.this.huiXSDKMap.put(str, new HuiXSDK().setIsBidding(z));
                ((HuiXSDK) CJNativeExpress.this.huiXSDKMap.get(str)).setDeduct(CJNativeExpress.this.mId).setPriceCpm(i).loadNativeExpress(CJNativeExpress.this.activity, CJNativeExpress.this.cjPosId, str, CJNativeExpress.this.requestId, CJNativeExpress.this.width, CJNativeExpress.this.height, CJNativeExpress.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadJD(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJNativeExpress.14
            @Override // java.lang.Runnable
            public void run() {
                CJNativeExpress.this.jdSDKMap.put(str, new JDSDK().setIsBidding(z));
                ((JDSDK) CJNativeExpress.this.jdSDKMap.get(str)).setDeduct(CJNativeExpress.this.mId).setPriceCpm(i).loadNativeExpress(CJNativeExpress.this.activity, CJNativeExpress.this.requestId, CJNativeExpress.this.cjPosId, str, CJNativeExpress.this.width, CJNativeExpress.this.height, CJNativeExpress.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadJT(final String str, final int i, final boolean z, final String str2, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJNativeExpress.11
            @Override // java.lang.Runnable
            public void run() {
                CJNativeExpress.this.jtSDKMap.put(str, new JTSDK().setIsBidding(z));
                ((JTSDK) CJNativeExpress.this.jtSDKMap.get(str)).setDeduct(CJNativeExpress.this.mId).setPriceCpm(i).loadNativeExpress(CJNativeExpress.this.activity, CJNativeExpress.this.cjPosId, str, CJNativeExpress.this.requestId, CJNativeExpress.this.width, CJNativeExpress.this.height, str2, CJNativeExpress.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadJY(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJNativeExpress.19
            @Override // java.lang.Runnable
            public void run() {
                CJNativeExpress.this.jySDKMap.put(str, new JYSDK().setIsBidding(z));
                ((JYSDK) CJNativeExpress.this.jySDKMap.get(str)).setDeduct(CJNativeExpress.this.mId).setIsVideoSound(CJNativeExpress.this.isVideoSound).setPriceCpm(i).loadNativeExpress(CJNativeExpress.this.activity, CJNativeExpress.this.cjPosId, CJNativeExpress.this.requestId, str, CJNativeExpress.this.width, CJNativeExpress.this.height, CJNativeExpress.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadKS(final String str, final int i, final String str2, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJNativeExpress.24
            @Override // java.lang.Runnable
            public void run() {
                CJNativeExpress.this.ksSdkMap.put(str, new KSSDK().setIsBidding(z));
                ((KSSDK) CJNativeExpress.this.ksSdkMap.get(str)).setDeduct(CJNativeExpress.this.mId).setIsVideoSound(CJNativeExpress.this.isVideoSound).setPriceCpm(i).settAppKeyTemp(str2).loadNativeExpress(CJNativeExpress.this.activity, CJNativeExpress.this.cjPosId, CJNativeExpress.this.requestId, str, CJNativeExpress.this.width, CJNativeExpress.this.height, CJNativeExpress.this.count, CJNativeExpress.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadQM(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJNativeExpress.21
            @Override // java.lang.Runnable
            public void run() {
                CJNativeExpress.this.qmSdkMap.put(str, new QuMengSDK().setIsBidding(z));
                ((QuMengSDK) CJNativeExpress.this.qmSdkMap.get(str)).setDeduct(CJNativeExpress.this.mId).setPriceCpm(i).loadNativeExpress(CJNativeExpress.this.activity, CJNativeExpress.this.cjPosId, CJNativeExpress.this.requestId, str, CJNativeExpress.this.width, CJNativeExpress.this.height, CJNativeExpress.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadQQ(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJNativeExpress.26
            @Override // java.lang.Runnable
            public void run() {
                CJNativeExpress.this.tencentSDKMap.put(str, new TencentSDK().setIsBidding(z));
                ((TencentSDK) CJNativeExpress.this.tencentSDKMap.get(str)).setAutoPlay(CJNativeExpress.this.autoPlay).setIsVideoSound(CJNativeExpress.this.isVideoSound).setDeduct(CJNativeExpress.this.mId).setPriceCpm(i).showInformation(CJNativeExpress.this.activity, CJNativeExpress.this.cjPosId, CJNativeExpress.this.requestId, CJNativeExpress.this.width, CJNativeExpress.this.height, CJNativeExpress.this.count, str, CJNativeExpress.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadQX(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJNativeExpress.12
            @Override // java.lang.Runnable
            public void run() {
                CJNativeExpress.this.qxSDKMap.put(str, new QXSDK().setIsBidding(z));
                ((QXSDK) CJNativeExpress.this.qxSDKMap.get(str)).setDeduct(CJNativeExpress.this.mId).setPriceCpm(i).loadNativeExpress(CJNativeExpress.this.activity, CJNativeExpress.this.cjPosId, str, CJNativeExpress.this.requestId, CJNativeExpress.this.width, CJNativeExpress.this.height, CJNativeExpress.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadTK(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJNativeExpress.22
            @Override // java.lang.Runnable
            public void run() {
                CJNativeExpress.this.tkSdkMap.put(str, new TaKuSDK().setIsBidding(z));
                ((TaKuSDK) CJNativeExpress.this.tkSdkMap.get(str)).setDeduct(CJNativeExpress.this.mId).setPriceCpm(i).loadNativeExpress(CJNativeExpress.this.activity, CJNativeExpress.this.cjPosId, CJNativeExpress.this.requestId, str, CJNativeExpress.this.width, CJNativeExpress.this.height, CJNativeExpress.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadTT(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJNativeExpress.25
            @Override // java.lang.Runnable
            public void run() {
                CJNativeExpress.this.ttSdkMap.put(str, new TTSDK().setIsBidding(z));
                ((TTSDK) CJNativeExpress.this.ttSdkMap.get(str)).setDeduct(CJNativeExpress.this.mId).setPriceCpm(i).loadNativeExpress(CJNativeExpress.this.activity, CJNativeExpress.this.requestId, CJNativeExpress.this.cjPosId, CJNativeExpress.this.width, CJNativeExpress.this.height, CJNativeExpress.this.count, str, CJNativeExpress.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadWM(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJNativeExpress.17
            @Override // java.lang.Runnable
            public void run() {
                CJNativeExpress.this.wmSDKMap.put(str, new WangMSDK().setIsBidding(z));
                ((WangMSDK) CJNativeExpress.this.wmSDKMap.get(str)).setDeduct(CJNativeExpress.this.mId).setIsVideoSound(CJNativeExpress.this.isVideoSound).setPriceCpm(i).loadNativeExpress(CJNativeExpress.this.activity, CJNativeExpress.this.cjPosId, str, CJNativeExpress.this.requestId, CJNativeExpress.this.width, CJNativeExpress.this.height, CJNativeExpress.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadZF(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJNativeExpress.13
            @Override // java.lang.Runnable
            public void run() {
                CJNativeExpress.this.zfSDKMap.put(str, new ZFSDK().setIsBidding(z));
                ((ZFSDK) CJNativeExpress.this.zfSDKMap.get(str)).setDeduct(CJNativeExpress.this.mId).setPriceCpm(i).loadNativeExpress(CJNativeExpress.this.activity, CJNativeExpress.this.cjPosId, str, CJNativeExpress.this.requestId, CJNativeExpress.this.width, CJNativeExpress.this.height, CJNativeExpress.this.tempListener, newLoadItemListener);
            }
        });
    }

    private void loadZY(final String str, final int i, final boolean z, final NewLoadItemListener newLoadItemListener) {
        addLoadSize(z);
        Common.handlerCommon.post(new Runnable() { // from class: cj.mobile.CJNativeExpress.18
            @Override // java.lang.Runnable
            public void run() {
                CJNativeExpress.this.octopusSDKMap.put(str, new OctopusSDK().setIsBidding(z));
                ((OctopusSDK) CJNativeExpress.this.octopusSDKMap.get(str)).setDeduct(CJNativeExpress.this.mId).setPriceCpm(i).loadNativeExpress(CJNativeExpress.this.activity, CJNativeExpress.this.cjPosId, str, CJNativeExpress.this.requestId, CJNativeExpress.this.width, CJNativeExpress.this.height, CJNativeExpress.this.tempListener, newLoadItemListener);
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
                LogUtils.logV("nativeExpress", "已有更高价格：" + strOptString2 + "-" + strOptString3);
                this.fallsDataSize = this.fallsIndex - 1;
                if (i4 == i) {
                    this.tempListener.loadSuccess(null);
                    return;
                }
                return;
            }
            strOptString = jSONObjectOptJSONObject.optString("token");
            strOptString2.hashCode();
            switch (strOptString2) {
                case "as":
                    if (TextUtils.isEmpty(strOptString3) || !Common.isLoadBZ) {
                        LogUtils.logV("nativeExpress----" + strOptString2, "未初始化，跳过");
                        break;
                    } else {
                        loadBZ(strOptString3.trim(), iOptInt, false, this.ensureLoadItemListener);
                        break;
                    }
                    break;
                case "bd":
                    if (TextUtils.isEmpty(strOptString3) || !Common.isLoadBD) {
                        i3++;
                        LogUtils.logV("nativeExpress----" + strOptString2, "未初始化，跳过");
                        break;
                    } else {
                        loadBD(strOptString3.trim(), iOptInt, strOptString, false, this.ensureLoadItemListener);
                        break;
                    }
                    break;
                case "fw":
                    if (TextUtils.isEmpty(strOptString3) || !Common.isLoadFW) {
                        LogUtils.logV("nativeExpress----" + strOptString2, "未初始化，跳过");
                        break;
                    } else {
                        loadFW(strOptString3.trim(), iOptInt, false, this.ensureLoadItemListener);
                        break;
                    }
                    break;
                case "gm":
                    if (TextUtils.isEmpty(strOptString3) || !Common.isLoadGM) {
                        i3++;
                        LogUtils.logV("nativeExpress----" + strOptString2, "未初始化，跳过");
                        break;
                    } else {
                        loadTT(strOptString3.trim(), iOptInt, false, this.ensureLoadItemListener);
                        break;
                    }
                    break;
                case "hx":
                    if (TextUtils.isEmpty(strOptString3) || !Common.isLoadHX) {
                        LogUtils.logV("nativeExpress----" + strOptString2, "未初始化，跳过");
                        break;
                    } else {
                        loadHX(strOptString3.trim(), iOptInt, false, this.ensureLoadItemListener);
                        break;
                    }
                    break;
                case "jd":
                    if (TextUtils.isEmpty(strOptString3) || !Common.isLoadJD) {
                        LogUtils.logV("nativeExpress----" + strOptString2, "未初始化，跳过");
                        break;
                    } else {
                        loadJD(strOptString3.trim(), iOptInt, false, this.ensureLoadItemListener);
                        break;
                    }
                    break;
                case "jt":
                    if (TextUtils.isEmpty(strOptString3) || !Common.isLoadJT) {
                        LogUtils.logV("nativeExpress----" + strOptString2, "未初始化，跳过");
                        break;
                    } else {
                        loadJT(strOptString3.trim(), iOptInt, false, strOptString, this.ensureLoadItemListener);
                        break;
                    }
                    break;
                case "jy":
                    if (TextUtils.isEmpty(strOptString3) || !Common.isLoadJY) {
                        LogUtils.logV("nativeExpress----" + strOptString2, "未初始化，跳过");
                        break;
                    } else {
                        loadJY(strOptString3.trim(), iOptInt, false, this.ensureLoadItemListener);
                        break;
                    }
                    break;
                case "ks":
                    if (TextUtils.isEmpty(strOptString3) || !Common.isLoadKS) {
                        i3++;
                        LogUtils.logV("nativeExpress----" + strOptString2, "未初始化，跳过");
                        break;
                    } else {
                        loadKS(strOptString3.trim(), iOptInt, strOptString, false, this.ensureLoadItemListener);
                        break;
                    }
                    break;
                case "qm":
                    if (TextUtils.isEmpty(strOptString3) || !Common.isLoadQM) {
                        LogUtils.logV("nativeExpress----" + strOptString2, "未初始化，跳过");
                        break;
                    } else {
                        loadQM(strOptString3.trim(), iOptInt, false, this.ensureLoadItemListener);
                        break;
                    }
                    break;
                case "qx":
                    if (TextUtils.isEmpty(strOptString3) || !Common.isLoadQX) {
                        LogUtils.logV("nativeExpress----" + strOptString2, "未初始化，跳过");
                        break;
                    } else {
                        loadQX(strOptString3.trim(), iOptInt, false, this.ensureLoadItemListener);
                        break;
                    }
                    break;
                case "tk":
                    if (TextUtils.isEmpty(strOptString3) || !Common.isLoadTK) {
                        i3++;
                        LogUtils.logV("nativeExpress----" + strOptString2, "未初始化，跳过");
                        break;
                    } else {
                        loadTK(strOptString3.trim(), iOptInt, false, this.ensureLoadItemListener);
                        break;
                    }
                    break;
                case "wm":
                    if (TextUtils.isEmpty(strOptString3) || !Common.isLoadWM) {
                        LogUtils.logV("nativeExpress----" + strOptString2, "未初始化，跳过");
                        break;
                    } else {
                        loadWM(strOptString3.trim(), iOptInt, false, this.ensureLoadItemListener);
                        break;
                    }
                    break;
                case "zf":
                    if (TextUtils.isEmpty(strOptString3) || !Common.isLoadZF) {
                        LogUtils.logV("nativeExpress----" + strOptString2, "未初始化，跳过");
                        break;
                    } else {
                        loadZF(strOptString3.trim(), iOptInt, false, this.ensureLoadItemListener);
                        break;
                    }
                    break;
                case "zy":
                    if (TextUtils.isEmpty(strOptString3) || !Common.isLoadZY) {
                        LogUtils.logV("nativeExpress----" + strOptString2, "未初始化，跳过");
                        break;
                    } else {
                        loadZY(strOptString3.trim(), iOptInt, false, this.ensureLoadItemListener);
                        break;
                    }
                    break;
                case "csj":
                    if (TextUtils.isEmpty(strOptString3) || !Common.isLoadCSJ) {
                        i3++;
                        LogUtils.logV("nativeExpress----" + strOptString2, "未初始化，跳过");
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
                            LogUtils.logV("nativeExpress----" + strOptString2, "未初始化，跳过");
                        }
                        break;
                    } else {
                        i3++;
                        LogUtils.logV("nativeExpress----" + strOptString2, "无手机卡，跳过");
                        break;
                    }
                    break;
                default:
                    i3++;
                    LogUtils.logV("nativeExpress----" + strOptString2, "不在正规渠道内，请联系广告商且提供log日志");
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
                case "as":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadBZ) {
                        LogUtils.logV("nativeExpress----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadBZ(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "bd":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadBD) {
                        LogUtils.logV("nativeExpress----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadBD(strOptString2.trim(), iOptInt, strOptString3, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "fw":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadFW) {
                        LogUtils.logV("nativeExpress----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadFW(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "gm":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadGM) {
                        LogUtils.logV("nativeExpress----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadTT(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "hx":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadHX) {
                        LogUtils.logV("nativeExpress----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadHX(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "jd":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadJD) {
                        LogUtils.logV("nativeExpress----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadJD(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "jt":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadJT) {
                        LogUtils.logV("nativeExpress----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadJT(strOptString2.trim(), iOptInt, true, strOptString3, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "jy":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadJY) {
                        LogUtils.logV("nativeExpress----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadJY(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "ks":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadKS) {
                        LogUtils.logV("nativeExpress----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadKS(strOptString2.trim(), iOptInt, strOptString3, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "qm":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadQM) {
                        LogUtils.logV("nativeExpress----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadQM(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "qx":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadQX) {
                        LogUtils.logV("nativeExpress----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadQX(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "tk":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadTK) {
                        LogUtils.logV("nativeExpress----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadTK(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "wm":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadWM) {
                        LogUtils.logV("nativeExpress----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadWM(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "zf":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadZF) {
                        LogUtils.logV("nativeExpress----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadZF(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "zy":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadZY) {
                        LogUtils.logV("nativeExpress----" + strOptString, "未初始化，跳过");
                        break;
                    } else {
                        loadZY(strOptString2.trim(), iOptInt, true, this.biddingLoadItemListener);
                        break;
                    }
                    break;
                case "csj":
                    if (TextUtils.isEmpty(strOptString2) || !Common.isLoadCSJ) {
                        LogUtils.logV("nativeExpress----" + strOptString, "未初始化，跳过");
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
                            LogUtils.logV("nativeExpress----" + strOptString, "未初始化，跳过");
                        }
                        break;
                    } else {
                        LogUtils.logV("nativeExpress----" + strOptString, "无手机卡，跳过");
                        break;
                    }
                    break;
                default:
                    LogUtils.logV("nativeExpress----" + strOptString, "不在正规渠道内，请联系广告商且提供log日志");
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
            LogUtils.logI("nativeExpress-http", this.requestId + "-" + this.parallelNum);
            if (Common.initState == 1) {
                LogUtils.logV("nativeExpress", "waitInit");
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
        for (Map.Entry<String, QuMengSDK> entry3 : this.qmSdkMap.entrySet()) {
            QuMengSDK value3 = entry3.getValue();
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
        for (Map.Entry<String, JYSDK> entry5 : this.jySDKMap.entrySet()) {
            JYSDK value5 = entry5.getValue();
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
        for (Map.Entry<String, WangMSDK> entry7 : this.wmSDKMap.entrySet()) {
            WangMSDK value7 = entry7.getValue();
            if (entry7.getKey().equals(this.loadKey)) {
                value7.biddingSuccess();
            }
        }
        for (Map.Entry<String, HuiXSDK> entry8 : this.huiXSDKMap.entrySet()) {
            HuiXSDK value8 = entry8.getValue();
            if (entry8.getKey().equals(this.loadKey)) {
                value8.biddingSuccess(i);
            } else {
                value8.biddingFail(i, this.loadSuccessType);
            }
        }
        for (Map.Entry<String, FWSDK> entry9 : this.fwSDKMap.entrySet()) {
            FWSDK value9 = entry9.getValue();
            if (entry9.getKey().equals(this.loadKey)) {
                value9.biddingSuccess(i, i2);
            } else {
                value9.biddingFail(i);
            }
        }
        clearMemory();
    }

    public void destroy() {
        this.loadSuccessType = "destroy";
        this.loadKey = "";
        LogUtils.logV("nativeExpress:" + this.cjPosId, "destroy");
        Iterator<Map.Entry<String, TTSDK>> it = this.ttSdkMap.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().destroyInformation();
        }
        this.ttSdkMap.clear();
        Iterator<Map.Entry<String, TencentSDK>> it2 = this.tencentSDKMap.entrySet().iterator();
        while (it2.hasNext()) {
            it2.next().getValue().destroyInformation();
        }
        Iterator<Map.Entry<String, WangMSDK>> it3 = this.wmSDKMap.entrySet().iterator();
        while (it3.hasNext()) {
            it3.next().getValue().destroyNativeExpress();
        }
        Iterator<Map.Entry<String, HuiXSDK>> it4 = this.huiXSDKMap.entrySet().iterator();
        while (it4.hasNext()) {
            it4.next().getValue().destroyNativeExpress();
        }
        this.huiXSDKMap.clear();
        this.tencentSDKMap.clear();
        this.tkSdkMap.clear();
        this.bdSdkMap.clear();
        this.ksSdkMap.clear();
        this.wmSDKMap.clear();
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

    public void loadAd(final Context context, int i, int i2, String str, CJNativeExpressListener cJNativeExpressListener) {
        this.activity = context;
        this.cjPosId = str;
        this.listener = cJNativeExpressListener;
        this.width = i;
        this.height = i2;
        this.count = 1;
        initData();
        this.startTime = System.currentTimeMillis();
        LogUtils.logI("开始调用NativeExpress", str);
        LogUtils.logI("wh", "width:" + i + "-height:" + i2);
        if (!SPUtils.getString(context, "ad" + this.cjPosId).equals("")) {
            toJson(SPUtils.getString(context, "ad" + this.cjPosId), "");
        }
        Common.handlerCommon.removeCallbacks(this.runTimeOut);
        Common.handlerCommon.postDelayed(this.runTimeOut, this.timeOut);
        HashMap map = new HashMap();
        map.put("appKey", Common.appKey);
        map.put("advertId", str);
        HttpUtils.httpPost(context, HttpCommon.Http_getAd, map, new HttpCallback() { // from class: cj.mobile.CJNativeExpress.2
            @Override // p007cj.mobile.utils.HttpCallback
            public void onError(IOException iOException) {
                if (SPUtils.getString(context, "ad" + CJNativeExpress.this.cjPosId).equals("")) {
                    CJNativeExpress.this.code = "CJ-10001";
                    CJNativeExpress.this.errMsg = "网络状态较差，请稍后重试~";
                    Common.handlerCommon.post(CJNativeExpress.this.runFallsError);
                    Common.handlerCommon.post(CJNativeExpress.this.runBiddingError);
                }
            }

            @Override // p007cj.mobile.utils.HttpCallback
            public void onSuccess(String str2) {
                if (SPUtils.getString(context, "ad" + CJNativeExpress.this.cjPosId).equals("")) {
                    CJNativeExpress.this.toJson(str2, Common.createRequestId());
                }
                SPUtils.putString(context, "ad" + CJNativeExpress.this.cjPosId, str2);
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
            if (strOptString != null && strOptString.indexOf("-") > 0) {
                strOptString = strOptString.substring(0, strOptString.indexOf("-"));
            }
            if (!strOptString2.equals(this.loadKey)) {
                strOptString.hashCode();
                switch (strOptString) {
                    case "bd":
                        if (this.bdSdkMap.get(strOptString2) != null) {
                            this.bdSdkMap.get(strOptString2).destroyNativeExpress();
                            this.bdSdkMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "gm":
                    case "csj":
                        if (this.ttSdkMap.get(strOptString2) != null) {
                            this.ttSdkMap.get(strOptString2).destroyInformation();
                            this.ttSdkMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "hx":
                        if (this.huiXSDKMap.get(strOptString2) != null) {
                            this.huiXSDKMap.get(strOptString2).destroyNativeExpress();
                            this.huiXSDKMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "ks":
                        if (this.ksSdkMap.get(strOptString2) != null) {
                            this.ksSdkMap.get(strOptString2).destroyNativeExpress();
                            this.ksSdkMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "tk":
                        if (this.tkSdkMap.get(strOptString2) != null) {
                            this.tkSdkMap.get(strOptString2).destroyNativeExpress();
                            this.tkSdkMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "wm":
                        if (this.wmSDKMap.get(strOptString2) != null) {
                            this.wmSDKMap.get(strOptString2).destroyNativeExpress();
                            this.wmSDKMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "zy":
                        if (this.octopusSDKMap.get(strOptString2) != null) {
                            this.octopusSDKMap.get(strOptString2).destroyNativeExpress();
                            this.octopusSDKMap.remove(strOptString2);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case "gdt":
                        if (this.tencentSDKMap.get(strOptString2) != null) {
                            this.tencentSDKMap.get(strOptString2).destroyInformation();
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
