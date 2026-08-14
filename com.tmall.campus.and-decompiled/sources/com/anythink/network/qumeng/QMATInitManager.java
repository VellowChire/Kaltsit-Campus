package com.anythink.network.qumeng;

import android.content.Context;
import android.os.Bundle;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATBiddingResult;
import com.anythink.core.api.ATCustomLoadListener;
import com.anythink.core.api.ATDeviceUtils;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.ATSDK;
import com.anythink.core.api.ATSDKGlobalSetting;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.MediationInitCallback;
import com.qumeng.advlib.api.AiClkAdManager;
import com.qumeng.advlib.core.IMultiAdObject;
import com.qumeng.advlib.core.QMConfig;
import com.qumeng.advlib.core.QMCustomControl;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class QMATInitManager extends ATInitMediation {

    /* JADX INFO: renamed from: f */
    private static QMATInitManager f19939f;

    /* JADX INFO: renamed from: a */
    private String f19940a = QMATInitManager.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    private boolean f19941b;

    /* JADX INFO: renamed from: c */
    private QMCustomControl f19942c;

    /* JADX INFO: renamed from: d */
    private int f19943d;

    /* JADX INFO: renamed from: e */
    private Boolean f19944e;

    /* JADX INFO: renamed from: com.anythink.network.qumeng.QMATInitManager$a */
    public class C5500a extends QMCustomControl {
        public C5500a() {
        }

        @Override // com.qumeng.advlib.core.QMCustomControl
        public String getOaid() {
            return ATDeviceUtils.getOaid();
        }
    }

    private QMATInitManager() {
    }

    public static synchronized QMATInitManager getInstance() {
        try {
            if (f19939f == null) {
                f19939f = new QMATInitManager();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f19939f;
    }

    /* JADX INFO: renamed from: a */
    public Bundle m16750a(Map<String, Object> map) {
        Bundle bundle;
        Bundle bundle2 = null;
        try {
            Object obj = map.get(QMATConst.EXTRA_BUNDLE);
            if (obj instanceof Bundle) {
                bundle = (Bundle) obj;
                Objects.toString(bundle);
            } else {
                bundle = null;
            }
            if (bundle != null) {
                bundle2 = new Bundle(bundle);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return bundle2 == null ? new Bundle() : bundle2;
    }

    @Override // com.anythink.core.api.ATInitMediation
    public int getAdapterBridgeVersion() {
        return 1;
    }

    @Override // com.anythink.core.api.ATInitMediation
    public String getAdapterVersion() {
        return "3.481.10.447.1.0";
    }

    @Override // com.anythink.core.api.ATInitMediation
    public String getNetworkName() {
        return "QuMeng";
    }

    @Override // com.anythink.core.api.ATInitMediation
    public String getNetworkSDKClass() {
        return "com.qumeng.advlib.api.AiClkAdManager";
    }

    @Override // com.anythink.core.api.ATInitMediation
    public String getNetworkVersion() {
        return AiClkAdManager.getSdkVersion();
    }

    public void handleAdLoadedCallback(boolean z, IMultiAdObject iMultiAdObject, ATBiddingListener aTBiddingListener, ATCustomLoadListener aTCustomLoadListener, BaseAd... baseAdArr) {
        if (iMultiAdObject == null) {
            if (aTCustomLoadListener != null) {
                aTCustomLoadListener.onAdLoadError("", "Qumeng adModel is empty");
            }
            if (aTBiddingListener != null) {
                aTBiddingListener.onC2SBidResult(ATBiddingResult.fail("Qumeng adModel is empty"));
                return;
            }
            return;
        }
        if (!z) {
            if (aTCustomLoadListener != null) {
                aTCustomLoadListener.onAdCacheLoaded(baseAdArr);
                return;
            }
            return;
        }
        BaseAd baseAd = (baseAdArr == null || baseAdArr.length <= 0) ? null : baseAdArr[0];
        if (aTBiddingListener == null) {
            return;
        }
        aTBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(iMultiAdObject.getECPM(), System.currentTimeMillis() + "", new QMATBiddingNotice(iMultiAdObject), ATAdConst.CURRENCY.RMB_CENT), baseAd);
    }

    @Override // com.anythink.core.api.ATInitMediation
    public void initSDK(Context context, Map<String, Object> map, MediationInitCallback mediationInitCallback) {
        try {
            this.f19943d = ATSDK.getPersionalizedAdStatus();
        } catch (Throwable unused) {
        }
        AiClkAdManager.getInstance().setPersonalRecommend(this.f19943d != 2);
        if (this.f19941b) {
            if (mediationInitCallback != null) {
                mediationInitCallback.onSuccess();
                return;
            }
            return;
        }
        synchronized (this) {
            try {
                if (this.f19941b) {
                    if (mediationInitCallback != null) {
                        mediationInitCallback.onSuccess();
                    }
                    return;
                }
                QMConfig.Builder builder = new QMConfig.Builder();
                QMCustomControl qMCustomControl = this.f19942c;
                if (qMCustomControl != null) {
                    builder.customControl(qMCustomControl);
                } else {
                    builder.customControl(new C5500a());
                }
                Boolean bool = this.f19944e;
                if (bool != null) {
                    builder.agreePrivacyStrategy(bool.booleanValue());
                }
                setShakeStatus();
                AiClkAdManager.getInstance().init(builder.build(context));
                this.f19941b = true;
                if (mediationInitCallback != null) {
                    mediationInitCallback.onSuccess();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setAgreePrivacyStrategy(boolean z) {
        this.f19944e = Boolean.valueOf(z);
    }

    public void setQMCustomControl(QMCustomControl qMCustomControl) {
        this.f19942c = qMCustomControl;
    }

    public void setShakeStatus() {
        Boolean boolIsShakeEnabled = ATSDKGlobalSetting.isShakeEnabled(74);
        if (boolIsShakeEnabled != null) {
            AiClkAdManager.getInstance().setTwistSwitch(boolIsShakeEnabled.booleanValue());
        }
    }
}
