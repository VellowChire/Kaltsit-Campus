package com.meishu.sdk.core.loader;

import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.loader.AbstractC15975c;
import com.meishu.sdk.core.loader.cache.InterfaceC15978c;
import com.meishu.sdk.core.loader.concurrent.InterfaceC15984f;
import java.util.Map;

/* JADX INFO: renamed from: com.meishu.sdk.core.loader.d */
/* JADX INFO: compiled from: IPlatformLoader.java */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC15986d<Loader extends AbstractC15975c> extends IAdLoader {
    Loader getAdLoader();

    InterfaceC15978c getCacheAdListener();

    InterfaceC15984f getConCurrentListener();

    SdkAdInfo getSdkAdInfo();

    int getTag();

    void setCacheAdListener(InterfaceC15978c interfaceC15978c);

    void setConCurrentLoadListener(InterfaceC15984f interfaceC15984f);

    void setGroupIndex(int i);

    void setLocalParams(Map<String, Object> map);
}
