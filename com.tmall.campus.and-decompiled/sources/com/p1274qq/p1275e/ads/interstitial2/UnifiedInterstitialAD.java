package com.p1274qq.p1275e.ads.interstitial2;

import android.app.Activity;
import android.content.Context;
import com.p1274qq.p1275e.ads.LiteAbstractAD;
import com.p1274qq.p1275e.ads.cfg.VideoOption;
import com.p1274qq.p1275e.ads.rewardvideo.ServerSideVerificationOptions;
import com.p1274qq.p1275e.comm.constants.LoadAdParams;
import com.p1274qq.p1275e.comm.listeners.ADRewardListener;
import com.p1274qq.p1275e.comm.listeners.NegativeFeedbackListener;
import com.p1274qq.p1275e.comm.p1276pi.IReward;
import com.p1274qq.p1275e.comm.p1276pi.NFBI;
import com.p1274qq.p1275e.comm.p1276pi.POFactory;
import com.p1274qq.p1275e.comm.p1276pi.UIADI;
import com.p1274qq.p1275e.comm.util.AdErrorConvertor;
import com.p1274qq.p1275e.comm.util.GDTLogger;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public class UnifiedInterstitialAD extends LiteAbstractAD<UIADI> implements NFBI, IReward {

    /* JADX INFO: renamed from: i */
    private AtomicInteger f64683i;

    /* JADX INFO: renamed from: j */
    private AtomicInteger f64684j;

    /* JADX INFO: renamed from: k */
    private volatile VideoOption f64685k;

    /* JADX INFO: renamed from: l */
    private volatile int f64686l;

    /* JADX INFO: renamed from: m */
    private volatile int f64687m;

    /* JADX INFO: renamed from: n */
    private volatile LoadAdParams f64688n;

    /* JADX INFO: renamed from: o */
    private UnifiedInterstitialADListener f64689o;

    /* JADX INFO: renamed from: p */
    private ServerSideVerificationOptions f64690p;

    /* JADX INFO: renamed from: q */
    private final ADListenerAdapter f64691q;

    public UnifiedInterstitialAD(Activity activity, String str, UnifiedInterstitialADListener unifiedInterstitialADListener) {
        this(activity, str, unifiedInterstitialADListener, null);
    }

    @Override // com.p1274qq.p1275e.ads.AbstractAD
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public UIADI mo76115a(Context context, POFactory pOFactory, String str, String str2, String str3) {
        return pOFactory.getUnifiedInterstitialADDelegate((Activity) context, str, str2, str3, this.f64691q);
    }

    public void close() {
        T t = this.f64599a;
        if (t != 0) {
            ((UIADI) t).close();
        }
    }

    public void destroy() {
        T t = this.f64599a;
        if (t != 0) {
            ((UIADI) t).destroy();
        } else {
            m76120a("destroy");
        }
    }

    public String getAdNetWorkName() {
        T t = this.f64599a;
        if (t != 0) {
            return ((UIADI) t).getAdNetWorkName();
        }
        m76120a("getAdNetWorkName");
        return null;
    }

    public int getAdPatternType() {
        T t = this.f64599a;
        if (t != 0) {
            return ((UIADI) t).getAdPatternType();
        }
        m76120a("getAdPatternType");
        return 0;
    }

    public int getVideoDuration() {
        T t = this.f64599a;
        if (t != 0) {
            return ((UIADI) t).getVideoDuration();
        }
        m76120a("getVideoDuration");
        return 0;
    }

    public void loadAD() {
        if (m76121a()) {
            if (!m76123b()) {
                this.f64683i.incrementAndGet();
                return;
            }
            T t = this.f64599a;
            if (t != 0) {
                ((UIADI) t).loadAd();
            } else {
                m76120a("loadAD");
            }
        }
    }

    public void loadFullScreenAD() {
        if (m76121a()) {
            if (!m76123b()) {
                this.f64684j.incrementAndGet();
                return;
            }
            T t = this.f64599a;
            if (t != 0) {
                ((UIADI) t).loadFullScreenAD();
            } else {
                m76120a("loadFullScreenAD");
            }
        }
    }

    public void setLoadAdParams(LoadAdParams loadAdParams) {
        this.f64688n = loadAdParams;
        T t = this.f64599a;
        if (t != 0) {
            ((UIADI) t).setLoadAdParams(this.f64688n);
        }
    }

    public void setMaxVideoDuration(int i) {
        this.f64687m = i;
        if (this.f64687m > 0 && this.f64686l > this.f64687m) {
            GDTLogger.m76282e("maxVideoDuration 设置值非法，不得小于minVideoDuration");
        }
        T t = this.f64599a;
        if (t != 0) {
            ((UIADI) t).setMaxVideoDuration(i);
        }
    }

    public void setMediaListener(UnifiedInterstitialMediaListener unifiedInterstitialMediaListener) {
        this.f64691q.setMediaListener(unifiedInterstitialMediaListener);
    }

    public void setMinVideoDuration(int i) {
        this.f64686l = i;
        if (this.f64687m > 0 && this.f64686l > this.f64687m) {
            GDTLogger.m76282e("minVideoDuration 设置值非法，不得大于maxVideoDuration");
        }
        T t = this.f64599a;
        if (t != 0) {
            ((UIADI) t).setMinVideoDuration(i);
        }
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.NFBI
    public void setNegativeFeedbackListener(NegativeFeedbackListener negativeFeedbackListener) {
        this.f64691q.setNegativeFeedbackListener(negativeFeedbackListener);
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.IReward
    public void setRewardListener(ADRewardListener aDRewardListener) {
        this.f64691q.setAdRewardListener(aDRewardListener);
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.IReward
    public void setServerSideVerificationOptions(ServerSideVerificationOptions serverSideVerificationOptions) {
        this.f64690p = serverSideVerificationOptions;
        T t = this.f64599a;
        if (t != 0) {
            ((UIADI) t).setServerSideVerificationOptions(serverSideVerificationOptions);
        }
    }

    public void setVideoOption(VideoOption videoOption) {
        this.f64685k = videoOption;
        T t = this.f64599a;
        if (t != 0) {
            ((UIADI) t).setVideoOption(videoOption);
        }
    }

    public void show() {
        T t = this.f64599a;
        if (t != 0) {
            ((UIADI) t).show();
        } else {
            m76120a("show");
        }
    }

    public void showFullScreenAD(Activity activity) {
        T t = this.f64599a;
        if (t != 0) {
            ((UIADI) t).showFullScreenAD(activity);
        } else {
            m76120a("showFullScreenAD");
        }
    }

    public UnifiedInterstitialAD(Activity activity, String str, UnifiedInterstitialADListener unifiedInterstitialADListener, Map map) {
        this.f64683i = new AtomicInteger(0);
        this.f64684j = new AtomicInteger(0);
        this.f64689o = unifiedInterstitialADListener;
        this.f64691q = new ADListenerAdapter(this.f64689o);
        m76117a(activity, str);
    }

    @Override // com.p1274qq.p1275e.ads.AbstractAD
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo76119a(UIADI uiadi) {
        setVideoOption(this.f64685k);
        setMinVideoDuration(this.f64686l);
        setMaxVideoDuration(this.f64687m);
        setLoadAdParams(this.f64688n);
        setServerSideVerificationOptions(this.f64690p);
        while (this.f64683i.getAndDecrement() > 0) {
            loadAD();
        }
        while (this.f64684j.getAndDecrement() > 0) {
            loadFullScreenAD();
        }
    }

    @Override // com.p1274qq.p1275e.ads.AbstractAD
    /* JADX INFO: renamed from: b */
    public void mo76122b(int i) {
        UnifiedInterstitialADListener unifiedInterstitialADListener = this.f64689o;
        if (unifiedInterstitialADListener != null) {
            unifiedInterstitialADListener.onNoAD(AdErrorConvertor.formatErrorCode(i));
        }
    }

    public void show(Activity activity) {
        T t = this.f64599a;
        if (t != 0) {
            ((UIADI) t).show(activity);
        } else {
            m76120a("show");
        }
    }

    public UnifiedInterstitialAD(Activity activity, String str, UnifiedInterstitialADListener unifiedInterstitialADListener, Map map, String str2) {
        this.f64683i = new AtomicInteger(0);
        this.f64684j = new AtomicInteger(0);
        this.f64689o = unifiedInterstitialADListener;
        this.f64691q = new ADListenerAdapter(this.f64689o);
        m76118a(activity, str, str2);
    }
}
