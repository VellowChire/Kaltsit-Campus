package com.p1274qq.p1275e.ads.banner2;

import android.app.Activity;
import android.content.Context;
import com.p1274qq.p1275e.ads.LiteAbstractAD;
import com.p1274qq.p1275e.ads.rewardvideo.ServerSideVerificationOptions;
import com.p1274qq.p1275e.comm.constants.LoadAdParams;
import com.p1274qq.p1275e.comm.listeners.ADRewardListener;
import com.p1274qq.p1275e.comm.listeners.NegativeFeedbackListener;
import com.p1274qq.p1275e.comm.p1276pi.IReward;
import com.p1274qq.p1275e.comm.p1276pi.NFBI;
import com.p1274qq.p1275e.comm.p1276pi.POFactory;
import com.p1274qq.p1275e.comm.p1276pi.UBVI;
import com.p1274qq.p1275e.comm.util.AdErrorConvertor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
class UnifiedBannerAD extends LiteAbstractAD<UBVI> implements NFBI, IReward {

    /* JADX INFO: renamed from: i */
    private UnifiedBannerADListener f64618i;

    /* JADX INFO: renamed from: j */
    private AtomicInteger f64619j;

    /* JADX INFO: renamed from: k */
    private int f64620k;

    /* JADX INFO: renamed from: l */
    private LoadAdParams f64621l;

    /* JADX INFO: renamed from: m */
    private UnifiedBannerView f64622m;

    /* JADX INFO: renamed from: n */
    private final ADListenerAdapter f64623n;

    /* JADX INFO: renamed from: o */
    private volatile ServerSideVerificationOptions f64624o;

    public UnifiedBannerAD(Activity activity, UnifiedBannerView unifiedBannerView, String str, UnifiedBannerADListener unifiedBannerADListener) {
        this(unifiedBannerView, unifiedBannerADListener);
        m76117a(activity, str);
    }

    @Override // com.p1274qq.p1275e.ads.AbstractAD
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public UBVI mo76115a(Context context, POFactory pOFactory, String str, String str2, String str3) {
        return pOFactory.getUnifiedBannerViewDelegate(this.f64622m, (Activity) context, str, str2, str3, this.f64623n);
    }

    /* JADX INFO: renamed from: c */
    public void m76127c(int i) {
        this.f64620k = i;
        T t = this.f64599a;
        if (t != 0) {
            ((UBVI) t).setRefresh(i);
        }
    }

    public void destroy() {
        T t = this.f64599a;
        if (t != 0) {
            ((UBVI) t).destroy();
        } else {
            m76120a("destroy");
        }
    }

    public String getAdNetWorkName() {
        T t = this.f64599a;
        if (t != 0) {
            return ((UBVI) t).getAdNetWorkName();
        }
        m76120a("getAdNetWorkName");
        return null;
    }

    public void loadAD() {
        if (m76121a()) {
            if (!m76123b()) {
                this.f64619j.incrementAndGet();
                return;
            }
            T t = this.f64599a;
            if (t != 0) {
                ((UBVI) t).fetchAd();
            } else {
                m76120a("loadAD");
            }
        }
    }

    public void onWindowFocusChanged(boolean z) {
        T t = this.f64599a;
        if (t != 0) {
            ((UBVI) t).onWindowFocusChanged(z);
        }
    }

    public void setLoadAdParams(LoadAdParams loadAdParams) {
        this.f64621l = loadAdParams;
        T t = this.f64599a;
        if (t != 0) {
            ((UBVI) t).setLoadAdParams(loadAdParams);
        }
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.NFBI
    public void setNegativeFeedbackListener(NegativeFeedbackListener negativeFeedbackListener) {
        this.f64623n.setNegativeFeedbackListener(negativeFeedbackListener);
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.IReward
    public void setRewardListener(ADRewardListener aDRewardListener) {
        this.f64623n.setAdRewardListener(aDRewardListener);
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.IReward
    public void setServerSideVerificationOptions(ServerSideVerificationOptions serverSideVerificationOptions) {
        this.f64624o = serverSideVerificationOptions;
        T t = this.f64599a;
        if (t != 0) {
            ((UBVI) t).setServerSideVerificationOptions(serverSideVerificationOptions);
        }
    }

    public UnifiedBannerAD(Activity activity, UnifiedBannerView unifiedBannerView, String str, String str2, UnifiedBannerADListener unifiedBannerADListener) {
        this(unifiedBannerView, unifiedBannerADListener);
        m76118a(activity, str, str2);
    }

    @Override // com.p1274qq.p1275e.ads.AbstractAD
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo76119a(UBVI ubvi) {
        m76127c(this.f64620k);
        setLoadAdParams(this.f64621l);
        ubvi.setServerSideVerificationOptions(this.f64624o);
        while (this.f64619j.getAndDecrement() > 0) {
            loadAD();
        }
    }

    @Override // com.p1274qq.p1275e.ads.AbstractAD
    /* JADX INFO: renamed from: b */
    public void mo76122b(int i) {
        UnifiedBannerADListener unifiedBannerADListener = this.f64618i;
        if (unifiedBannerADListener != null) {
            unifiedBannerADListener.onNoAD(AdErrorConvertor.formatErrorCode(i));
        }
    }

    private UnifiedBannerAD(UnifiedBannerView unifiedBannerView, UnifiedBannerADListener unifiedBannerADListener) {
        this.f64619j = new AtomicInteger(0);
        this.f64620k = 30;
        this.f64621l = null;
        this.f64618i = unifiedBannerADListener;
        this.f64622m = unifiedBannerView;
        this.f64623n = new ADListenerAdapter(unifiedBannerADListener);
    }
}
