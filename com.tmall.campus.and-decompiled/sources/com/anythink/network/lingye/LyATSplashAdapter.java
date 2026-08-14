package com.anythink.network.lingye;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATBiddingResult;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.ErrorCode;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.anythink.splashad.unitgroup.api.CustomSplashAdapter;
import com.anythink.splashad.unitgroup.api.CustomSplashEventListener;
import java.util.Map;
import java.util.Objects;
import p007cj.mobile.CJSplash;
import p007cj.mobile.listener.CJSplashListener;

/* JADX INFO: loaded from: classes2.dex */
public class LyATSplashAdapter extends CustomSplashAdapter {

    /* JADX INFO: renamed from: a */
    private final String f19685a = LyATSplashAdapter.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    private String f19686b = "";

    /* JADX INFO: renamed from: c */
    boolean f19687c = false;

    /* JADX INFO: renamed from: d */
    private CJSplash f19688d;

    /* JADX INFO: renamed from: com.anythink.network.lingye.LyATSplashAdapter$a */
    public class C5445a implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19689a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f19690b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Map f19691c;

        public C5445a(Context context, Map map, Map map2) {
            this.f19689a = context;
            this.f19690b = map;
            this.f19691c = map2;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            LyATSplashAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            LyATSplashAdapter.this.m16540a(this.f19689a, this.f19690b, this.f19691c);
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.lingye.LyATSplashAdapter$b */
    public class C5446b implements CJSplashListener {
        public C5446b() {
        }

        @Override // p007cj.mobile.listener.CJSplashListener
        public void onClick() {
            String unused = LyATSplashAdapter.this.f19685a;
            if (((CustomSplashAdapter) LyATSplashAdapter.this).mImpressionListener != null) {
                ((CustomSplashAdapter) LyATSplashAdapter.this).mImpressionListener.onSplashAdClicked();
            }
        }

        @Override // p007cj.mobile.listener.CJSplashListener
        public void onClose() {
            String unused = LyATSplashAdapter.this.f19685a;
            if (((CustomSplashAdapter) LyATSplashAdapter.this).mImpressionListener != null) {
                ((CustomSplashAdapter) LyATSplashAdapter.this).mImpressionListener.onSplashAdDismiss();
            }
        }

        @Override // p007cj.mobile.listener.CJSplashListener
        public void onError(String str, String str2) {
            String unused = LyATSplashAdapter.this.f19685a;
            LyATSplashAdapter.this.notifyATLoadFail(str, str2);
        }

        @Override // p007cj.mobile.listener.CJSplashListener
        public void onLoad() {
            String unused = LyATSplashAdapter.this.f19685a;
            Objects.toString(LyATSplashAdapter.this.f19688d);
            if (LyATSplashAdapter.this.f19688d == null) {
                LyATSplashAdapter.this.notifyATLoadFail("", "mSplashAd is null");
                return;
            }
            LyATSplashAdapter lyATSplashAdapter = LyATSplashAdapter.this;
            if (!lyATSplashAdapter.f19687c) {
                if (((ATBaseAdInternalAdapter) lyATSplashAdapter).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) LyATSplashAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                    return;
                }
                return;
            }
            if (lyATSplashAdapter.mBiddingListener != null) {
                String unused2 = lyATSplashAdapter.f19685a;
                LyATSplashAdapter.this.f19688d.getEcpm();
                LyATSplashAdapter.this.f19688d.isValid();
                int ecpm = LyATSplashAdapter.this.f19688d.getEcpm();
                if (ecpm <= 0) {
                    LyATSplashAdapter.this.mBiddingListener.onC2SBidResult(ATBiddingResult.fail("error price: " + ecpm));
                    return;
                }
                LyATBiddingNotice lyATBiddingNotice = new LyATBiddingNotice(LyATSplashAdapter.this.f19688d);
                LyATSplashAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(ecpm, System.currentTimeMillis() + "", lyATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT), null);
            }
        }

        @Override // p007cj.mobile.listener.CJSplashListener
        public void onShow() {
            String unused = LyATSplashAdapter.this.f19685a;
            if (((CustomSplashAdapter) LyATSplashAdapter.this).mImpressionListener != null) {
                ((CustomSplashAdapter) LyATSplashAdapter.this).mImpressionListener.onSplashAdShow();
            }
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return LyATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        CJSplash cJSplash = this.f19688d;
        if (cJSplash != null) {
            cJSplash.destroy();
            this.f19688d = null;
        }
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return LyATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f19686b;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return LyATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean isAdReady() {
        CJSplash cJSplash = this.f19688d;
        return cJSplash != null && cJSplash.isValid();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        if (!m16543a(map, map2)) {
            notifyATLoadFail("", "app_id or slot_id is empty!");
        } else {
            LyATInitManager.getInstance().initSDK(context, map, new C5445a(context.getApplicationContext(), map, map2));
        }
    }

    @Override // com.anythink.splashad.unitgroup.api.CustomSplashAdapter
    public void show(Activity activity, ViewGroup viewGroup) {
        try {
            Objects.toString(viewGroup);
            CJSplash cJSplash = this.f19688d;
            if (cJSplash == null || !cJSplash.isValid()) {
                m16542a("mSplashAd is null or is not ready");
            } else {
                this.f19688d.showAd(activity, viewGroup);
            }
        } catch (Throwable th) {
            m16542a(th.getMessage());
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        this.f19687c = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16540a(Context context, Map<String, Object> map, Map<String, Object> map2) {
        int i = 0;
        int i2 = map2.containsKey(ATAdConst.KEY.AD_WIDTH) ? Integer.parseInt(map2.get(ATAdConst.KEY.AD_WIDTH).toString()) : 0;
        try {
            if (map2.containsKey(ATAdConst.KEY.AD_HEIGHT)) {
                i = Integer.parseInt(map2.get(ATAdConst.KEY.AD_HEIGHT).toString());
            }
        } catch (Throwable unused) {
        }
        if (i2 <= 0) {
            try {
                i2 = context.getResources().getDisplayMetrics().widthPixels;
            } catch (Throwable th) {
                notifyATLoadFail("", th.getMessage());
                return;
            }
        }
        int i3 = i2;
        if (i <= 0) {
            i = context.getResources().getDisplayMetrics().heightPixels;
        }
        Thread.currentThread().getName();
        CJSplash cJSplash = new CJSplash();
        this.f19688d = cJSplash;
        cJSplash.loadAd(context, this.f19686b, i3, i, new C5446b());
    }

    /* JADX INFO: renamed from: a */
    private void m16542a(String str) {
        this.mDismissType = 99;
        CustomSplashEventListener customSplashEventListener = this.mImpressionListener;
        if (customSplashEventListener != null) {
            customSplashEventListener.onSplashAdShowFail(ErrorCode.getErrorCode(ErrorCode.adShowError, "", str));
            this.mImpressionListener.onSplashAdDismiss();
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m16543a(Map<String, Object> map, Map<String, Object> map2) {
        String stringFromMap = ATInitMediation.getStringFromMap(map, "app_id");
        this.f19686b = ATInitMediation.getStringFromMap(map, "unit_id");
        return (TextUtils.isEmpty(stringFromMap) || TextUtils.isEmpty(this.f19686b)) ? false : true;
    }
}
