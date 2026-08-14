package com.meishu.sdk.platform;

import android.content.Context;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.loader.AbstractC15975c;
import com.meishu.sdk.core.loader.C15987e;
import com.meishu.sdk.core.loader.IAdLoadListener;
import com.meishu.sdk.core.loader.InterfaceC15986d;
import com.meishu.sdk.core.loader.cache.InterfaceC15978c;
import com.meishu.sdk.core.loader.concurrent.InterfaceC15984f;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BasePlatformLoader<Loader extends AbstractC15975c, LoaderListener extends IAdLoadListener> implements InterfaceC15986d<Loader> {
    public Loader adLoader;
    private InterfaceC15978c cacheAdListener;
    public InterfaceC15984f conCurrentListener;
    public Context context;
    private int groupIndex;
    public LoaderListener loadListener;
    public InterfaceC15986d next;
    public SdkAdInfo sdkAdInfo;
    public Map<String, Object> localParams = new HashMap();
    private int index = -1;

    public BasePlatformLoader(Loader loader, SdkAdInfo sdkAdInfo) {
        this.adLoader = loader;
        this.sdkAdInfo = sdkAdInfo;
        this.context = loader.getContext();
        this.loadListener = (LoaderListener) C15987e.m71729a(this, loader.getLoaderListener());
    }

    @Override // com.meishu.sdk.core.loader.IAdLoader
    public void destroy() {
    }

    @Override // com.meishu.sdk.core.loader.InterfaceC15986d
    public Loader getAdLoader() {
        return this.adLoader;
    }

    @Override // com.meishu.sdk.core.loader.InterfaceC15986d
    public InterfaceC15978c getCacheAdListener() {
        return this.cacheAdListener;
    }

    @Override // com.meishu.sdk.core.loader.InterfaceC15986d
    public InterfaceC15984f getConCurrentListener() {
        return this.conCurrentListener;
    }

    @Override // com.meishu.sdk.core.loader.IAdLoader
    public Context getContext() {
        return this.context;
    }

    public int getGroupIndex() {
        return this.groupIndex;
    }

    @Override // com.meishu.sdk.core.loader.IAdLoader
    public LoaderListener getLoaderListener() {
        return this.loadListener;
    }

    public Map<String, Object> getLocalParams() {
        return this.localParams;
    }

    @Override // com.meishu.sdk.core.loader.InterfaceC15986d
    public SdkAdInfo getSdkAdInfo() {
        return this.sdkAdInfo;
    }

    @Override // com.meishu.sdk.core.loader.InterfaceC15986d
    public int getTag() {
        return this.index;
    }

    public InterfaceC15986d next() {
        return this.next;
    }

    public void sendGdtWinResult(boolean z, int i) {
    }

    @Override // com.meishu.sdk.core.loader.InterfaceC15986d
    public void setCacheAdListener(InterfaceC15978c interfaceC15978c) {
        this.cacheAdListener = interfaceC15978c;
    }

    @Override // com.meishu.sdk.core.loader.InterfaceC15986d
    public void setConCurrentLoadListener(InterfaceC15984f interfaceC15984f) {
        this.conCurrentListener = interfaceC15984f;
    }

    @Override // com.meishu.sdk.core.loader.InterfaceC15986d
    public void setGroupIndex(int i) {
        this.groupIndex = i;
    }

    @Override // com.meishu.sdk.core.loader.InterfaceC15986d
    public void setLocalParams(Map<String, Object> map) {
        this.localParams = map;
    }

    public void setNext(InterfaceC15986d interfaceC15986d) {
        this.next = interfaceC15986d;
    }

    public void setTag(int i) {
        this.index = i;
    }
}
