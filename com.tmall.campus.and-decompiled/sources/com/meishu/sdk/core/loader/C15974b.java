package com.meishu.sdk.core.loader;

import com.meishu.sdk.core.loader.IAdLoadListener;
import com.meishu.sdk.core.loader.cache.C15976a;
import com.meishu.sdk.core.loader.cache.InterfaceC15978c;
import com.meishu.sdk.core.loader.concurrent.C15979a;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.platform.p1179ms.AbstractC16477g;

/* JADX INFO: renamed from: com.meishu.sdk.core.loader.b */
/* JADX INFO: compiled from: AdLoadListenerProxy.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15974b<T, K extends IAdLoadListener<T>> implements IAdLoadListener<T> {

    /* JADX INFO: renamed from: a */
    public InterfaceC15986d f59879a;

    /* JADX INFO: renamed from: b */
    public K f59880b;

    public C15974b(InterfaceC15986d interfaceC15986d, K k) {
        this.f59879a = interfaceC15986d;
        this.f59880b = k;
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdClosed() {
        LogUtil.m71801d("AdLoadListenerProxy", "send onAdClosed");
        if (this.f59879a.getCacheAdListener() != null) {
            C15979a c15979a = (C15979a) this.f59879a.getCacheAdListener();
            if (c15979a.f59913b.f59923e.getLoaderListener() != null) {
                c15979a.f59913b.f59923e.getLoaderListener().onAdClosed();
                return;
            }
            return;
        }
        K k = this.f59880b;
        if (k != null) {
            k.onAdClosed();
        }
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdError() {
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdExposure() {
        InterfaceC15986d interfaceC15986d = this.f59879a;
        if (!(interfaceC15986d instanceof AbstractC16477g)) {
            C15973a.m71710a(interfaceC15986d.getContext(), C16088i0.m71902a(this.f59879a.getSdkAdInfo().getImp()));
        }
        if (this.f59879a.getCacheAdListener() != null) {
            C15979a c15979a = (C15979a) this.f59879a.getCacheAdListener();
            if (c15979a.f59913b.f59923e.getLoaderListener() != null) {
                c15979a.f59913b.f59923e.getLoaderListener().onAdExposure();
            }
        } else {
            K k = this.f59880b;
            if (k != null) {
                k.onAdExposure();
            }
        }
        if (this.f59879a.getConCurrentListener() != null) {
            this.f59879a.getConCurrentListener().onAdExposure();
        }
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdLoaded(T t) {
        if (this.f59879a.getConCurrentListener() != null) {
            this.f59879a.getConCurrentListener().mo71728b(t, this.f59879a.getTag());
        }
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdPlatformError(AdPlatformError adPlatformError) {
        LogUtil.m71801d("AdLoadListenerProxy", "send onAdPlatformError");
        K k = this.f59880b;
        if (k != null) {
            k.onAdPlatformError(adPlatformError);
        }
        if (this.f59879a.getConCurrentListener() != null) {
            this.f59879a.getConCurrentListener().mo71725a(adPlatformError, this.f59879a.getTag());
        }
        if (this.f59879a.getCacheAdListener() != null) {
            InterfaceC15978c cacheAdListener = this.f59879a.getCacheAdListener();
            String message = adPlatformError.getMessage();
            int iIntValue = adPlatformError.getCode().intValue();
            long loadedTime = this.f59879a.getSdkAdInfo().getLoadedTime();
            C15979a c15979a = (C15979a) cacheAdListener;
            c15979a.getClass();
            LogUtil.m71802e("ConCurrentManager", "onAdRenderFail");
            C15976a c15976a = c15979a.f59912a;
            if ((c15976a.f59908e ? c15976a.f59909f : c15976a.f59905b.getLoadedTime()) != loadedTime || c15979a.f59913b.f59923e.getLoaderListener() == null) {
                return;
            }
            c15979a.f59913b.f59923e.getLoaderListener().onAdRenderFail(message, iIntValue);
        }
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdReady(T t) {
        if (this.f59879a.getConCurrentListener() != null) {
            this.f59879a.getConCurrentListener().mo71726a(t, this.f59879a.getTag());
        }
    }

    @Override // com.meishu.sdk.core.loader.IAdLoadListener
    public void onAdRenderFail(String str, int i) {
        if (this.f59879a.getConCurrentListener() != null) {
            this.f59879a.getConCurrentListener().mo71727a(str, i, this.f59879a.getTag());
        }
    }
}
