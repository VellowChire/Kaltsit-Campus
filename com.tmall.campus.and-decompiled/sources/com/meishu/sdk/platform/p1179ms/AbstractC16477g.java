package com.meishu.sdk.platform.p1179ms;

import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.loader.AbstractC15975c;
import com.meishu.sdk.core.loader.IAdLoadListener;
import com.meishu.sdk.core.p1175ad.AdSlot;
import com.meishu.sdk.platform.BasePlatformLoader;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.g */
/* JADX INFO: compiled from: MeishuLoader.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC16477g<T extends AdSlot, Loader extends AbstractC15975c, LoaderListener extends IAdLoadListener> extends BasePlatformLoader<Loader, LoaderListener> {

    /* JADX INFO: renamed from: a */
    public T f61198a;

    public AbstractC16477g(Loader loader, T t) {
        super(loader, new SdkAdInfo());
        this.f61198a = t;
    }

    /* JADX INFO: renamed from: a */
    public T m72226a() {
        return this.f61198a;
    }

    @Override // com.meishu.sdk.platform.BasePlatformLoader, com.meishu.sdk.core.loader.IAdLoader
    public void destroy() {
    }
}
