package com.p1274qq.p1275e.ads.splash;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.p1274qq.p1275e.ads.LiteAbstractAD;
import com.p1274qq.p1275e.ads.rewardvideo.ServerSideVerificationOptions;
import com.p1274qq.p1275e.comm.adevent.ADEvent;
import com.p1274qq.p1275e.comm.adevent.ADListener;
import com.p1274qq.p1275e.comm.constants.LoadAdParams;
import com.p1274qq.p1275e.comm.listeners.ADRewardListener;
import com.p1274qq.p1275e.comm.p1276pi.IReward;
import com.p1274qq.p1275e.comm.p1276pi.NSPVI;
import com.p1274qq.p1275e.comm.p1276pi.POFactory;
import com.p1274qq.p1275e.comm.util.AdErrorConvertor;
import com.p1274qq.p1275e.comm.util.GDTLogger;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class SplashAD extends LiteAbstractAD<NSPVI> implements IReward {

    /* JADX INFO: renamed from: i */
    private volatile ViewGroup f64752i;

    /* JADX INFO: renamed from: j */
    private volatile SplashADListener f64753j;

    /* JADX INFO: renamed from: k */
    private volatile ADRewardListener f64754k;

    /* JADX INFO: renamed from: l */
    private volatile LoadAdParams f64755l;

    /* JADX INFO: renamed from: m */
    private volatile boolean f64756m;

    /* JADX INFO: renamed from: n */
    private volatile boolean f64757n;

    /* JADX INFO: renamed from: o */
    private volatile boolean f64758o;

    /* JADX INFO: renamed from: p */
    private volatile int f64759p;

    /* JADX INFO: renamed from: q */
    private volatile byte[] f64760q;

    /* JADX INFO: renamed from: r */
    private volatile ServerSideVerificationOptions f64761r;

    /* JADX INFO: renamed from: s */
    private int f64762s;

    public class ADListenerAdapter implements ADListener {
        private ADListenerAdapter() {
        }

        @Override // com.p1274qq.p1275e.comm.adevent.ADListener
        public void onADEvent(ADEvent aDEvent) {
            if (SplashAD.this.f64753j == null) {
                return;
            }
            int type = aDEvent.getType();
            if (type == 112) {
                Long l = (Long) aDEvent.getParam(Long.class);
                if (l != null) {
                    SplashAD.this.f64753j.onADTick(l.longValue());
                }
                return;
            }
            switch (type) {
                case 100:
                    Long l2 = (Long) aDEvent.getParam(Long.class);
                    if (l2 != null) {
                        SplashAD.this.f64753j.onADLoaded(l2.longValue());
                    }
                    break;
                case 101:
                    SplashAD.this.f64753j.onNoAD(AdErrorConvertor.getAdError(aDEvent));
                    break;
                case 102:
                    SplashAD.this.f64753j.onADPresent();
                    break;
                case 103:
                    SplashAD.this.f64753j.onADExposure();
                    break;
                case 104:
                    if (SplashAD.this.f64754k != null) {
                        HashMap map = new HashMap();
                        String str = (String) aDEvent.getParam(String.class);
                        if (str != null) {
                            map.put("transId", str);
                        }
                        String str2 = (String) aDEvent.getParam(1, String.class);
                        if (!TextUtils.isEmpty(str2)) {
                            map.put(IReward.DEV_EXT, str2);
                        }
                        SplashAD.this.f64754k.onReward(map);
                    }
                    break;
                case 105:
                    SplashAD.this.f64753j.onADClicked();
                    break;
                case 106:
                    SplashAD.this.f64753j.onADDismissed();
                    break;
            }
        }
    }

    public SplashAD(Context context, String str, SplashADListener splashADListener) {
        this(context, str, splashADListener, 0);
    }

    private void fetchAndShowIn(ViewGroup viewGroup) {
        m76183a(viewGroup, false);
    }

    private void fetchFullScreenAndShowIn(ViewGroup viewGroup) {
        m76183a(viewGroup, true);
    }

    public void fetchAdOnly() {
        m76184a(false);
    }

    public void fetchFullScreenAdOnly() {
        m76184a(true);
    }

    public String getAdNetWorkName() {
        T t = this.f64599a;
        if (t != 0) {
            return ((NSPVI) t).getAdNetWorkName();
        }
        m76120a("getAdNetWorkName");
        return null;
    }

    @Deprecated
    public Bitmap getZoomOutBitmap() {
        GDTLogger.m76282e("注意！开屏V+功能已废弃，调用不生效");
        return null;
    }

    public void preLoad() {
        if (m76121a()) {
            if (!m76123b()) {
                this.f64756m = true;
                return;
            }
            T t = this.f64599a;
            if (t != 0) {
                ((NSPVI) t).preload();
            } else {
                m76120a("preLoad");
            }
        }
    }

    @Deprecated
    public void setAdLogoMargin(int i, int i2) {
    }

    public void setDeveloperLogo(int i) {
        T t = this.f64599a;
        if (t == 0) {
            this.f64759p = i;
        } else {
            ((NSPVI) t).setDeveloperLogo(i);
        }
    }

    public void setLoadAdParams(LoadAdParams loadAdParams) {
        T t = this.f64599a;
        if (t != 0) {
            ((NSPVI) t).setLoadAdParams(loadAdParams);
        } else {
            this.f64755l = loadAdParams;
        }
    }

    @Deprecated
    public void setPreloadView(View view) {
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.IReward
    public void setRewardListener(ADRewardListener aDRewardListener) {
        this.f64754k = aDRewardListener;
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.IReward
    public void setServerSideVerificationOptions(ServerSideVerificationOptions serverSideVerificationOptions) {
        this.f64761r = serverSideVerificationOptions;
        T t = this.f64599a;
        if (t != 0) {
            ((NSPVI) t).setServerSideVerificationOptions(serverSideVerificationOptions);
        }
    }

    public void showAd(ViewGroup viewGroup) {
        m76186b(viewGroup, false);
    }

    public void showFullScreenAd(ViewGroup viewGroup) {
        m76186b(viewGroup, true);
    }

    @Deprecated
    public void zoomOutAnimationFinish() {
        GDTLogger.m76282e("注意！开屏V+功能已废弃，调用不生效");
    }

    public SplashAD(Context context, String str, SplashADListener splashADListener, int i) {
        this.f64756m = false;
        this.f64753j = splashADListener;
        this.f64762s = i;
        m76117a(context, str);
    }

    @Override // com.p1274qq.p1275e.ads.AbstractAD
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public NSPVI mo76115a(Context context, POFactory pOFactory, String str, String str2, String str3) {
        return pOFactory.getNativeSplashAdView(context, str, str2, str3);
    }

    public void setDeveloperLogo(byte[] bArr) {
        T t = this.f64599a;
        if (t == 0) {
            this.f64760q = bArr;
        } else {
            ((NSPVI) t).setDeveloperLogo(bArr);
        }
    }

    public SplashAD(Context context, String str, SplashADListener splashADListener, int i, String str2) {
        this.f64756m = false;
        this.f64753j = splashADListener;
        this.f64762s = i;
        m76118a(context, str, str2);
    }

    /* JADX INFO: renamed from: a */
    private void m76183a(ViewGroup viewGroup, boolean z) {
        if (viewGroup == null) {
            GDTLogger.m76282e("传入参数有误：传入container参数为空");
            m76116a(4001);
            return;
        }
        T t = this.f64599a;
        if (t == 0) {
            this.f64758o = z;
            this.f64752i = viewGroup;
            return;
        }
        NSPVI nspvi = (NSPVI) t;
        if (z) {
            nspvi.fetchFullScreenAndShowIn(viewGroup);
        } else {
            nspvi.fetchAndShowIn(viewGroup);
        }
    }

    @Override // com.p1274qq.p1275e.ads.AbstractAD
    /* JADX INFO: renamed from: b */
    public void mo76122b(int i) {
        if (this.f64753j != null) {
            this.f64753j.onNoAD(AdErrorConvertor.formatErrorCode(i));
        }
    }

    /* JADX INFO: renamed from: a */
    private void m76184a(boolean z) {
        if (m76121a()) {
            if (!m76123b()) {
                this.f64758o = z;
                this.f64757n = true;
                return;
            }
            T t = this.f64599a;
            if (t == 0) {
                m76120a("fetchAdInner");
                return;
            }
            NSPVI nspvi = (NSPVI) t;
            if (z) {
                nspvi.fetchFullScreenAdOnly();
            } else {
                nspvi.fetchAdOnly();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m76186b(ViewGroup viewGroup, boolean z) {
        if (viewGroup == null) {
            GDTLogger.m76282e("传入参数错误，container参数为空");
            m76116a(4001);
            return;
        }
        T t = this.f64599a;
        if (t == 0) {
            this.f64752i = viewGroup;
            return;
        }
        NSPVI nspvi = (NSPVI) t;
        if (z) {
            nspvi.showFullScreenAd(viewGroup);
        } else {
            nspvi.showAd(viewGroup);
        }
    }

    @Override // com.p1274qq.p1275e.ads.AbstractAD
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo76119a(NSPVI nspvi) {
        if (this.f64755l != null) {
            nspvi.setLoadAdParams(this.f64755l);
        }
        if (this.f64759p != 0) {
            nspvi.setDeveloperLogo(this.f64759p);
        }
        if (this.f64760q != null) {
            nspvi.setDeveloperLogo(this.f64760q);
        }
        nspvi.setFetchDelay(this.f64762s);
        nspvi.setAdListener(new ADListenerAdapter());
        nspvi.setServerSideVerificationOptions(this.f64761r);
        if (this.f64752i != null) {
            if (this.f64758o) {
                fetchFullScreenAndShowIn(this.f64752i);
            } else {
                fetchAndShowIn(this.f64752i);
            }
        }
        if (this.f64756m) {
            nspvi.preload();
            this.f64756m = false;
        }
        if (this.f64757n) {
            if (this.f64758o) {
                nspvi.fetchFullScreenAdOnly();
            } else {
                nspvi.fetchAdOnly();
            }
            this.f64757n = false;
        }
    }
}
