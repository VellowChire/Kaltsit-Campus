package com.taobao.zcache.core;

import android.content.res.AssetManager;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import com.taobao.zcache.Error;
import com.taobao.zcache.IZCachePushService;
import com.taobao.zcache.PackRequest;
import com.taobao.zcache.PackUpdateProgressCallback;
import com.taobao.zcache.PushMessageCallback;
import com.taobao.zcache.ResourceRequest;
import com.taobao.zcache.ResourceResponse;
import com.taobao.zcache.ResourceResponseCallback;
import com.taobao.zcache.ZCacheConfig;
import com.taobao.zcache.core.ConfigService;
import com.taobao.zcache.core.NetworkUtils;
import com.taobao.zcache.network.DownloadFinishedCallback;
import com.taobao.zcache.network.DownloadTask;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
@Keep
class ZCacheCoreProxy implements IZCacheCore {
    private static final ResourceResponse InvalidURLResponse = ResourceResponse.getErrorResponse(new Error(3004, "invalid url"));
    private final AssetManager _assetManager;
    private IZCachePushService _pushService;

    private native void cleanupNative();

    private native void clearNative(String str);

    private native void clearResourceNative(String str, String str2, String str3);

    private native void clientActivedNative();

    private native void clientDeactivedNative();

    private native String getACacheRootPathNative(String str, String str2);

    private native long getAccessAPINative();

    private native ResourceResponse getResourceNative(String str, String str2, Map<String, String> map, String str3, int i);

    private native void getResourceNative(String str, String str2, Map<String, String> map, String str3, int i, ResourceResponseCallback resourceResponseCallback);

    private native void installPreloadNative(String str);

    private native boolean isInstalledNative(String str, String str2, String str3);

    private native boolean isResourceInstalledNative(String str, String str2, Map<String, String> map, String str3);

    /* JADX INFO: Access modifiers changed from: private */
    public native void onConfigUpdatedNative(long j, String str, JSONObject jSONObject);

    /* JADX INFO: Access modifiers changed from: private */
    public native void onPushMessageNative(long j, List<String> list);

    /* JADX INFO: Access modifiers changed from: private */
    public native void onSendRequestFinishedNative(long j, int i, long j2, Map<String, String> map, Error error, byte[] bArr);

    private native void prefetchNative(List<String> list, String str);

    private native void registerAcceptNative(String str, String str2, String str3);

    private static native void registerPushServiceNative();

    public static native void registerUpdateListenerNative(String str);

    private native void removePackNative(String str, String str2, String str3);

    private native void setDefaultConfigNative(String str, String str2, String str3, double d);

    public static native void setEnvNative(int i);

    public static native void setLocaleNative(String str);

    /* JADX INFO: Access modifiers changed from: private */
    public native void setNetworkStatusNative(int i);

    private native void setPackMinSeqNative(String str, long j, String str2);

    public static native boolean setProxyNative(ZCacheCoreProxy zCacheCoreProxy, AssetManager assetManager, String str, boolean z, boolean z2);

    private native void setupNative(String str, String str2, int i);

    private native void setupSubProcessNative();

    private native void startUpdateNative();

    private native void syncSubProcessConfigNative();

    public static native void unregisterUpdateListenerNative(String str);

    private native void updatePackNative(String str, String str2, String str3, PackUpdateCallback packUpdateCallback, Object obj);

    @Override // com.taobao.zcache.core.IZCacheCore
    public boolean isInstalled(PackRequest packRequest) {
        return false;
    }

    public ZCacheCoreProxy(AssetManager assetManager) {
        this._assetManager = assetManager;
        setNetworkStatusNative(NetworkUtils.networkStatus());
        NetworkUtils.setListener(new NetworkUtils.NetworkListener() { // from class: com.taobao.zcache.core.ZCacheCoreProxy.1
            @Override // com.taobao.zcache.core.NetworkUtils.NetworkListener
            public void onNetworkChanged(int i) {
                RVLLog.build(RVLLevel.Verbose, "ZCache/Info").event("NetworkStatus").append("status", Integer.valueOf(i)).done();
                ZCacheCoreProxy.this.setNetworkStatusNative(i);
            }
        });
    }

    @Override // com.taobao.zcache.core.IZCacheCore
    public void registerAccept(String str, String str2, String str3) {
        registerAcceptNative(str, str2, str3);
    }

    private boolean verifySignV1(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        return RSAUtil.verifySignV1(bArr, bArr2);
    }

    private boolean verifySignV2(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        return RSAUtil.verifySignV2(bArr, bArr2);
    }

    private void onUpdateFinished(int i) {
        UpdateManager.onZCacheUpdated(i);
    }

    private void onPackUpdated(String str, String[] strArr) {
        if (str == null) {
            return;
        }
        UpdateManager.onPackUpdated(str, strArr);
    }

    private String[] enumerateAssetPath(String str) {
        try {
            String[] list = this._assetManager.list(str);
            for (int i = 0; i < list.length; i++) {
                if (this._assetManager.list(str + list[i]).length > 0) {
                    list[i] = list[i] + "/";
                }
            }
            return list;
        } catch (IOException unused) {
            return new String[0];
        }
    }

    private void registerConfigUpdateListener(String str, final long j) {
        ConfigService.registerConfigUpdateListener(str, new ConfigService.ConfigUpdateCallback() { // from class: com.taobao.zcache.core.ZCacheCoreProxy.2
            @Override // com.taobao.zcache.core.ConfigService.ConfigUpdateCallback
            public void invoke(String str2, JSONObject jSONObject) {
                ZCacheCoreProxy.this.onConfigUpdatedNative(j, str2, jSONObject);
            }
        });
    }

    private JSONObject getCrowdConfig(String str) {
        if (UTABTestManager.supportUTABTest) {
            return UTABTestManager.getVariants(str);
        }
        return null;
    }

    private void commitMonitor(String str, Map<String, String> map, Map<String, Double> map2) {
        Monitor.commitMonitor(str, map, map2);
    }

    private void sendRequest(String str, int i, String str2, HashMap<String, String> map, String str3, String str4, Object obj, final long j) {
        PackUpdateProgressCallback packUpdateProgressCallback = obj instanceof PackUpdateProgressCallback ? (PackUpdateProgressCallback) obj : null;
        if (str == null) {
            onSendRequestFinishedNative(j, 0, 0L, null, new Error(1001, "request \"null\" invalid URL"), null);
        } else {
            DownloadTask.sendRequest(new DownloadTask(str, i, str2, map, str3, str4, packUpdateProgressCallback, new DownloadFinishedCallback() { // from class: com.taobao.zcache.core.ZCacheCoreProxy.3
                @Override // com.taobao.zcache.network.DownloadFinishedCallback
                public void onDownloadFinished(int i2, long j2, Map<String, String> map2, Error error, @Nullable byte[] bArr) {
                    ZCacheCoreProxy.this.onSendRequestFinishedNative(j, i2, j2, map2, error, bArr);
                }
            }));
        }
    }

    public void registerPushService(IZCachePushService iZCachePushService) {
        if (iZCachePushService == null) {
            return;
        }
        this._pushService = iZCachePushService;
        registerPushServiceNative();
    }

    private void subscribePushMessage(String str, final long j) {
        IZCachePushService iZCachePushService = this._pushService;
        if (iZCachePushService == null) {
            return;
        }
        iZCachePushService.subscribePushMessage(str, new PushMessageCallback() { // from class: com.taobao.zcache.core.ZCacheCoreProxy.4
            @Override // com.taobao.zcache.PushMessageCallback
            public void onPushMessage(List<String> list) {
                ZCacheCoreProxy.this.onPushMessageNative(j, list);
            }
        });
    }

    @Override // com.taobao.zcache.core.IZCacheCore
    public void setDefaultConfig(ZCacheConfig zCacheConfig) {
        setDefaultConfigNative(zCacheConfig.configPrefixRelease, zCacheConfig.zipPrefixRelease, zCacheConfig.ACacheZipPrefixRelease, zCacheConfig.configUpdateInterval);
    }

    @Override // com.taobao.zcache.core.IZCacheCore
    public void setup(String str, String str2, int i) {
        setupNative(str, str2, i);
    }

    @Override // com.taobao.zcache.core.IZCacheCore
    public void startUpdate() {
        startUpdateNative();
    }

    @Override // com.taobao.zcache.core.IZCacheCore
    public void setupSubProcess() {
        setupSubProcessNative();
    }

    @Override // com.taobao.zcache.core.IZCacheCore
    public void syncSubProcessConfig() {
        syncSubProcessConfigNative();
    }

    @Override // com.taobao.zcache.core.IZCacheCore, com.taobao.zcache.IZCacheClientListener
    public void clientActived() {
        clientActivedNative();
    }

    @Override // com.taobao.zcache.core.IZCacheCore, com.taobao.zcache.IZCacheClientListener
    public void clientDeactived() {
        clientDeactivedNative();
    }

    @Override // com.taobao.zcache.core.IZCacheCore
    public long getAccessAPI() {
        return getAccessAPINative();
    }

    @Override // com.taobao.zcache.core.IZCacheCore
    public void installPreload(String str) {
        installPreloadNative(str);
    }

    @Override // com.taobao.zcache.core.IZCacheCore
    public boolean isResourceInstalled(ResourceRequest resourceRequest) {
        if (resourceRequest == null) {
            return false;
        }
        return isResourceInstalledNative(resourceRequest.getUrl(), resourceRequest.getReferrer(), resourceRequest.getHeader(), resourceRequest.getTraceId());
    }

    @Override // com.taobao.zcache.core.IZCacheCore
    public ResourceResponse getResource(ResourceRequest resourceRequest) {
        if (resourceRequest == null || TextUtils.isEmpty(resourceRequest.getUrl())) {
            return InvalidURLResponse;
        }
        return getResourceNative(resourceRequest.getUrl(), resourceRequest.getReferrer(), resourceRequest.getHeader(), resourceRequest.getTraceId(), resourceRequest.getRequestType().value);
    }

    @Override // com.taobao.zcache.core.IZCacheCore
    public void getResource(ResourceRequest resourceRequest, ResourceResponseCallback resourceResponseCallback) {
        if (resourceResponseCallback == null) {
            return;
        }
        if (resourceRequest == null || TextUtils.isEmpty(resourceRequest.getUrl())) {
            resourceResponseCallback.finish(InvalidURLResponse);
        } else {
            getResourceNative(resourceRequest.getUrl(), resourceRequest.getReferrer(), resourceRequest.getHeader(), resourceRequest.getTraceId(), resourceRequest.getRequestType().value, resourceResponseCallback);
        }
    }

    @Override // com.taobao.zcache.core.IZCacheCore
    public String getACacheRootPath(String str, String str2) {
        return getACacheRootPathNative(str, str2);
    }

    @Override // com.taobao.zcache.core.IZCacheCore
    public void prefetch(List<String> list, String str) {
        prefetchNative(list, str);
    }

    @Override // com.taobao.zcache.core.IZCacheCore
    public void updatePack(@NonNull PackRequest packRequest, @Nullable PackUpdateCallback packUpdateCallback, @Nullable PackUpdateProgressCallback packUpdateProgressCallback) {
        throw null;
    }

    @Override // com.taobao.zcache.core.IZCacheCore
    public void removePack(PackRequest packRequest) {
        throw null;
    }

    @Override // com.taobao.zcache.core.IZCacheCore
    public void cleanup() {
        cleanupNative();
    }

    @Override // com.taobao.zcache.core.IZCacheCore
    public void clear(String str) {
        clearNative(str);
    }

    @Override // com.taobao.zcache.core.IZCacheCore
    public void clearResource(String str, String str2, String str3) {
        clearResourceNative(str, str2, str3);
    }

    @Override // com.taobao.zcache.core.IZCacheCore
    public void setPackMinSeq(@NonNull String str, long j, String str2) {
        setPackMinSeqNative(str, j, str2);
    }
}
