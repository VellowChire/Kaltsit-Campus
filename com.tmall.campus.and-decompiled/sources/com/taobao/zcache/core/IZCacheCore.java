package com.taobao.zcache.core;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.taobao.zcache.IZCacheClientListener;
import com.taobao.zcache.PackRequest;
import com.taobao.zcache.PackUpdateProgressCallback;
import com.taobao.zcache.ResourceRequest;
import com.taobao.zcache.ResourceResponse;
import com.taobao.zcache.ResourceResponseCallback;
import com.taobao.zcache.ZCacheConfig;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@Keep
@RestrictTo({RestrictTo.Scope.LIBRARY})
public interface IZCacheCore extends IZCacheClientListener {
    void cleanup();

    void clear(String str);

    void clearResource(String str, String str2, String str3);

    @Override // com.taobao.zcache.IZCacheClientListener
    void clientActived();

    @Override // com.taobao.zcache.IZCacheClientListener
    void clientDeactived();

    String getACacheRootPath(String str, String str2);

    long getAccessAPI();

    ResourceResponse getResource(ResourceRequest resourceRequest);

    void getResource(ResourceRequest resourceRequest, ResourceResponseCallback resourceResponseCallback);

    void installPreload(String str);

    boolean isInstalled(PackRequest packRequest);

    boolean isResourceInstalled(ResourceRequest resourceRequest);

    void prefetch(List<String> list, String str);

    void registerAccept(String str, String str2, String str3);

    void removePack(PackRequest packRequest);

    void setDefaultConfig(ZCacheConfig zCacheConfig);

    void setPackMinSeq(@NonNull String str, long j, String str2);

    void setup(String str, String str2, int i);

    void setupSubProcess();

    void startUpdate();

    void syncSubProcessConfig();

    void updatePack(@NonNull PackRequest packRequest, @Nullable PackUpdateCallback packUpdateCallback, @Nullable PackUpdateProgressCallback packUpdateProgressCallback);
}
