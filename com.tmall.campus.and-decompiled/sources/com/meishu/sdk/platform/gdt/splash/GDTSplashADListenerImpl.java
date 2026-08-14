package com.meishu.sdk.platform.gdt.splash;

import android.text.TextUtils;
import com.meishu.sdk.core.p1175ad.splash.InterfaceC15938d;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.platform.gdt.GDTPlatformError;
import com.p1274qq.p1275e.ads.splash.SplashADListener;
import com.p1274qq.p1275e.comm.util.AdError;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* JADX INFO: loaded from: classes5.dex */
public class GDTSplashADListenerImpl {
    private static final String TAG = "GDTSplashADListenerImpl";
    private boolean isAdClicked;
    private boolean isAdLoaded;
    private long leftMilliseconds;
    private InterfaceC15938d splashADListener;
    private GDTSplashAd splashAd;
    private GDTSplashAdWrapper splashAdWrapper;

    public GDTSplashADListenerImpl(GDTSplashAdWrapper gDTSplashAdWrapper, InterfaceC15938d interfaceC15938d, GDTSplashAd gDTSplashAd) {
        this.splashAdWrapper = gDTSplashAdWrapper;
        this.splashADListener = interfaceC15938d;
        this.splashAd = gDTSplashAd;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public Object createListenerProxy() {
        Class cls = SplashADListener.class;
        if (cls == null) {
            try {
                cls = Class.forName("com.qq.e.ads.splash.SplashADZoomOutListener");
            } catch (ClassNotFoundException unused) {
                return null;
            }
        }
        return Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: com.meishu.sdk.platform.gdt.splash.GDTSplashADListenerImpl.1
            /* JADX WARN: Removed duplicated region for block: B:31:0x0060  */
            @Override // java.lang.reflect.InvocationHandler
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Object invoke(Object obj, Method method, Object[] objArr) {
                try {
                    switch (method.getName()) {
                        case "onADClicked":
                            GDTSplashADListenerImpl.this.onADClicked();
                            return null;
                        case "onADExposure":
                            GDTSplashADListenerImpl.this.onADExposure();
                            return null;
                        case "onADLoaded":
                            GDTSplashADListenerImpl.this.onADLoaded(((Long) objArr[0]).longValue());
                            return null;
                        case "onADTick":
                            GDTSplashADListenerImpl.this.onADTick(((Long) objArr[0]).longValue());
                            return null;
                        case "onADDismissed":
                            GDTSplashADListenerImpl.this.onADDismissed();
                            return null;
                        case "onNoAD":
                            GDTSplashADListenerImpl.this.onNoAD((AdError) objArr[0]);
                            return null;
                        case "onADPresent":
                            GDTSplashADListenerImpl.this.onADPresent();
                            return null;
                        case "isSupportZoomOut":
                            return Boolean.FALSE;
                        default:
                            return null;
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                    return null;
                }
            }
        });
    }

    public void onADClicked() {
        try {
            this.isAdClicked = true;
            if (this.splashAdWrapper.getSdkAdInfo() != null && !TextUtils.isEmpty(this.splashAdWrapper.getSdkAdInfo().getClk())) {
                LogUtil.m71801d(TAG, "send onADClicked");
                C16063a0.m71815a(this.splashAdWrapper.getContext(), C16078f.m71854a(this.splashAdWrapper.getSdkAdInfo().getClk(), this.splashAd), new C16087i());
                this.splashAdWrapper.getSdkAdInfo().getMsLoadedTime();
                this.splashAdWrapper.getAdLoader().getPosId();
            }
            GDTSplashAd gDTSplashAd = this.splashAd;
            if (gDTSplashAd == null || gDTSplashAd.getInteractionListener() == null) {
                return;
            }
            this.splashAd.getInteractionListener().onAdClicked();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void onADDismissed() {
        try {
            InterfaceC15938d interfaceC15938d = this.splashADListener;
            if (interfaceC15938d != null) {
                if (!this.isAdClicked) {
                    if (this.leftMilliseconds < 800) {
                        interfaceC15938d.onAdTimeOver(this.splashAd);
                    } else {
                        interfaceC15938d.onAdSkip(this.splashAd);
                    }
                }
                this.splashADListener.onAdClosed();
            }
            GDTSplashAd gDTSplashAd = this.splashAd;
            if (gDTSplashAd == null || gDTSplashAd.getInteractionListener() == null) {
                return;
            }
            this.splashAd.getInteractionListener().onAdClosed();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void onADExposure() {
        try {
            LogUtil.m71801d(TAG, "send onADExposure");
            C16088i0.m71907a(this.splashAdWrapper.getSdkAdInfo(), this.splashAdWrapper.getAdLoader().getAdContainer());
            InterfaceC15938d interfaceC15938d = this.splashADListener;
            if (interfaceC15938d != null) {
                interfaceC15938d.onAdExposure();
            }
            GDTSplashAd gDTSplashAd = this.splashAd;
            if (gDTSplashAd == null || gDTSplashAd.getInteractionListener() == null) {
                return;
            }
            this.splashAd.getInteractionListener().onAdExposure();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void onADLoaded(long j) {
        LogUtil.m71801d(TAG, "load GDT  succ------------------------");
        try {
            if (this.splashADListener != null) {
                if (this.splashAdWrapper.getSdkAdInfo() != null) {
                    this.splashAdWrapper.getSdkAdInfo().setEcpm(String.valueOf(this.splashAd.getSplashAd().getECPM()));
                }
                this.splashADListener.onAdLoaded(this.splashAd);
                this.splashADListener.onAdReady(this.splashAd);
                this.isAdLoaded = true;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void onADPresent() {
        InterfaceC15938d interfaceC15938d = this.splashADListener;
        if (interfaceC15938d != null) {
            interfaceC15938d.onAdPresent(this.splashAd);
        }
    }

    public void onADTick(long j) {
        try {
            this.leftMilliseconds = j;
            InterfaceC15938d interfaceC15938d = this.splashADListener;
            if (interfaceC15938d != null) {
                interfaceC15938d.onAdTick(j);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void onNoAD(AdError adError) {
        try {
            LogUtil.m71802e(TAG, "onNoAD, code: " + adError.getErrorCode() + ", msg: " + adError.getErrorMsg());
            if (this.isAdLoaded) {
                InterfaceC15938d interfaceC15938d = this.splashADListener;
                if (interfaceC15938d != null) {
                    interfaceC15938d.onAdRenderFail(adError.getErrorMsg(), adError.getErrorCode());
                }
            } else {
                new GDTPlatformError(adError, this.splashAdWrapper.getSdkAdInfo()).post(this.splashADListener);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
