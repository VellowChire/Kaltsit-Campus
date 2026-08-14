package com.meishu.sdk.core.loader;

import com.meishu.sdk.core.p1175ad.banner.C15907d;
import com.meishu.sdk.core.p1175ad.banner.InterfaceC15905b;
import com.meishu.sdk.core.p1175ad.draw.C15910c;
import com.meishu.sdk.core.p1175ad.draw.InterfaceC15908a;
import com.meishu.sdk.core.p1175ad.fullscreenvideo.C15914d;
import com.meishu.sdk.core.p1175ad.fullscreenvideo.InterfaceC15913c;
import com.meishu.sdk.core.p1175ad.image.C15917c;
import com.meishu.sdk.core.p1175ad.image.InterfaceC15916b;
import com.meishu.sdk.core.p1175ad.interstitial.C15920c;
import com.meishu.sdk.core.p1175ad.interstitial.InterfaceC15919b;
import com.meishu.sdk.core.p1175ad.media.C15922b;
import com.meishu.sdk.core.p1175ad.media.InterfaceC15921a;
import com.meishu.sdk.core.p1175ad.paster.C15927d;
import com.meishu.sdk.core.p1175ad.paster.InterfaceC15925b;
import com.meishu.sdk.core.p1175ad.recycler.C15930c;
import com.meishu.sdk.core.p1175ad.recycler.InterfaceC15928a;
import com.meishu.sdk.core.p1175ad.reward.C15934c;
import com.meishu.sdk.core.p1175ad.reward.InterfaceC15932a;
import com.meishu.sdk.core.p1175ad.splash.C15940f;
import com.meishu.sdk.core.p1175ad.splash.InterfaceC15938d;

/* JADX INFO: renamed from: com.meishu.sdk.core.loader.e */
/* JADX INFO: compiled from: ListenerProxyFactory.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15987e {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static <T> T m71729a(InterfaceC15986d interfaceC15986d, IAdLoadListener iAdLoadListener) {
        return iAdLoadListener instanceof InterfaceC15928a ? (T) new C15930c(interfaceC15986d, (InterfaceC15928a) iAdLoadListener) : iAdLoadListener instanceof InterfaceC15905b ? (T) new C15907d(interfaceC15986d, (InterfaceC15905b) iAdLoadListener) : iAdLoadListener instanceof InterfaceC15938d ? (T) new C15940f(interfaceC15986d, (InterfaceC15938d) iAdLoadListener) : iAdLoadListener instanceof InterfaceC15932a ? (T) new C15934c(interfaceC15986d, (InterfaceC15932a) iAdLoadListener) : iAdLoadListener instanceof InterfaceC15919b ? (T) new C15920c(interfaceC15986d, (InterfaceC15919b) iAdLoadListener) : iAdLoadListener instanceof InterfaceC15921a ? (T) new C15922b(interfaceC15986d, (InterfaceC15921a) iAdLoadListener) : iAdLoadListener instanceof InterfaceC15916b ? (T) new C15917c(interfaceC15986d, (InterfaceC15916b) iAdLoadListener) : iAdLoadListener instanceof InterfaceC15908a ? (T) new C15910c(interfaceC15986d, (InterfaceC15908a) iAdLoadListener) : iAdLoadListener instanceof InterfaceC15925b ? (T) new C15927d(interfaceC15986d, (InterfaceC15925b) iAdLoadListener) : iAdLoadListener instanceof InterfaceC15913c ? (T) new C15914d(interfaceC15986d, (InterfaceC15913c) iAdLoadListener) : iAdLoadListener;
    }
}
