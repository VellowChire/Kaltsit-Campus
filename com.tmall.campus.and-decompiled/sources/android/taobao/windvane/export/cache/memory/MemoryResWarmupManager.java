package android.taobao.windvane.export.cache.memory;

import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.export.cache.memory.model.ResourceItemModel;
import android.taobao.windvane.extra.core.WVCore;
import android.taobao.windvane.thread.ThreadPoolProvider;
import android.taobao.windvane.util.MimeTypeEnum;
import android.taobao.windvane.util.TaoLog;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.luck.picture.lib.config.PictureMimeType;
import com.p1574uc.webview.export.WebResourceResponse;
import com.p1574uc.webview.export.extension.StorageUtils;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.zcache.ResourceRequest;
import com.taobao.zcache.ResourceResponse;
import com.taobao.zcache.ZCache;
import java.io.ByteArrayInputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class MemoryResWarmupManager {

    public interface WarmupCallback {
        void onFinish(boolean z, @Nullable String str);
    }

    public static void warmup(@NonNull final ResourceItemModel resourceItemModel, @Nullable final WarmupCallback warmupCallback) {
        warmupInternal(resourceItemModel, new WarmupCallback() { // from class: android.taobao.windvane.export.cache.memory.MemoryResWarmupManager.1
            @Override // android.taobao.windvane.export.cache.memory.MemoryResWarmupManager.WarmupCallback
            public void onFinish(boolean z, @Nullable String str) {
                MemoryResWarmupManager.notifyCallback(warmupCallback, z, str);
                TaoLog.m22i("MemoryResWarmupManager", "warmup " + resourceItemModel.src + TextNode.PADDING_TEXT + resourceItemModel.mode + TextNode.PADDING_TEXT + resourceItemModel.type + TextNode.PADDING_TEXT + z + TextNode.PADDING_TEXT + str);
            }
        });
    }

    public static void warmupInternal(@NonNull ResourceItemModel resourceItemModel, @Nullable WarmupCallback warmupCallback) {
        String str;
        if (TextUtils.isEmpty(resourceItemModel.mode)) {
            resourceItemModel.mode = "only_if_cached";
        }
        if (!WVCommonConfig.commonConfig.enableResourcePreWarm) {
            notifyCallback(warmupCallback, false, "resource prewarm is disabled");
            return;
        }
        if (resourceItemModel.mode == null || (str = resourceItemModel.src) == null || resourceItemModel.type == null) {
            notifyCallback(warmupCallback, false, "required field is null");
            return;
        }
        if (!str.startsWith("https://")) {
            notifyCallback(warmupCallback, false, "src is not https");
            return;
        }
        if (!WVCore.getInstance().isUCSupport()) {
            notifyCallback(warmupCallback, false, "uc not support");
            return;
        }
        if (!isTypeAndSrcMatched(resourceItemModel)) {
            notifyCallback(warmupCallback, false, "type and src is not matched");
            return;
        }
        if ("only_if_cached".equals(resourceItemModel.mode)) {
            warmupOnlyIfCached(resourceItemModel, warmupCallback);
        } else if ("normal".equals(resourceItemModel.mode)) {
            notifyCallback(warmupCallback, false, "unsupported mode");
        } else {
            notifyCallback(warmupCallback, false, "invalid mode");
        }
    }

    public static void warmupOnlyIfCached(@NonNull final ResourceItemModel resourceItemModel, @Nullable final WarmupCallback warmupCallback) {
        runOnIOThread(new Runnable() { // from class: android.taobao.windvane.export.cache.memory.MemoryResWarmupManager.2
            @Override // java.lang.Runnable
            public void run() {
                MemoryResWarmupManager.warmupIfHttpCacheExists(resourceItemModel, new WarmupCallback() { // from class: android.taobao.windvane.export.cache.memory.MemoryResWarmupManager.2.1
                    @Override // android.taobao.windvane.export.cache.memory.MemoryResWarmupManager.WarmupCallback
                    public void onFinish(boolean z, @Nullable String str) {
                        if (z) {
                            MemoryResWarmupManager.notifyCallback(warmupCallback, true, str);
                        } else {
                            RunnableC00382 runnableC00382 = RunnableC00382.this;
                            MemoryResWarmupManager.warmupIfZCacheExists(resourceItemModel, warmupCallback);
                        }
                    }
                });
            }
        });
    }

    public static void warmupIfHttpCacheExists(@NonNull final ResourceItemModel resourceItemModel, @Nullable final WarmupCallback warmupCallback) {
        StorageUtils.getResourceFromHttpCache(resourceItemModel.src, new ValueCallback<WebResourceResponse>() { // from class: android.taobao.windvane.export.cache.memory.MemoryResWarmupManager.3
            @Override // android.webkit.ValueCallback
            public void onReceiveValue(WebResourceResponse webResourceResponse) {
                if (webResourceResponse == null) {
                    MemoryResWarmupManager.notifyCallback(warmupCallback, false, "response is null");
                } else if (webResourceResponse.getStatusCode() != 200) {
                    MemoryResWarmupManager.notifyCallback(warmupCallback, false, webResourceResponse.getReasonPhrase());
                } else {
                    MemoryResWarmupManager.precacheWebResponse(resourceItemModel, webResourceResponse, warmupCallback);
                    MemoryResWarmupManager.notifyCallback(warmupCallback, true, "from http cache");
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void warmupIfZCacheExists(@NonNull ResourceItemModel resourceItemModel, @Nullable WarmupCallback warmupCallback) {
        String mimeType;
        ResourceResponse resource = ZCache.getResource(new ResourceRequest(resourceItemModel.src));
        if (resource != null && resource.getError() == null && resource.getData() != null) {
            if ("js".equals(resourceItemModel.type)) {
                mimeType = MimeTypeEnum.JS.getMimeType();
            } else if ("css".equals(resourceItemModel.type)) {
                mimeType = MimeTypeEnum.CSS.getMimeType();
            } else if ("image".equals(resourceItemModel.type)) {
                String str = resourceItemModel.src;
                if (TextUtils.isEmpty(str)) {
                    notifyCallback(warmupCallback, false, "url is empty");
                    return;
                }
                if (str.endsWith(PictureMimeType.JPG)) {
                    mimeType = MimeTypeEnum.JPG.getMimeType();
                } else if (str.endsWith(PictureMimeType.PNG)) {
                    mimeType = MimeTypeEnum.PNG.getMimeType();
                } else if (str.endsWith(".heic")) {
                    mimeType = MimeTypeEnum.HEIC.getMimeType();
                } else if (str.endsWith(".gif")) {
                    mimeType = MimeTypeEnum.GIF.getMimeType();
                } else {
                    mimeType = str.endsWith(".webp") ? MimeTypeEnum.WEBP.getMimeType() : null;
                }
            }
            precacheWebResponse(resourceItemModel, new WebResourceResponse(mimeType, "UTF-8", new ByteArrayInputStream(resource.getData())), warmupCallback);
            notifyCallback(warmupCallback, true, "from zcache");
            return;
        }
        notifyCallback(warmupCallback, false, "not in ZCache");
    }

    public static void precacheWebResponse(@NonNull ResourceItemModel resourceItemModel, @Nullable WebResourceResponse webResourceResponse, @Nullable WarmupCallback warmupCallback) {
        HashMap map = new HashMap();
        map.put(resourceItemModel.src, webResourceResponse);
        StorageUtils.precacheResources(map, createCacheParams());
    }

    public static void notifyCallback(@Nullable final WarmupCallback warmupCallback, final boolean z, @Nullable final String str) {
        if (warmupCallback != null) {
            runOnIOThread(new Runnable() { // from class: android.taobao.windvane.export.cache.memory.MemoryResWarmupManager.4
                @Override // java.lang.Runnable
                public void run() {
                    warmupCallback.onFinish(z, str);
                }
            });
        }
    }

    public static void runOnIOThread(Runnable runnable) {
        ThreadPoolProvider.getThreadPool().execute(runnable);
    }

    public static Map<String, String> createCacheParams() {
        HashMap map = new HashMap();
        map.put("maxAge", "3600");
        map.put("ignoreQuery", "0");
        map.put("isMainRes", "0");
        map.put("useOnce", "1");
        return map;
    }

    public static boolean isTypeAndSrcMatched(@NonNull ResourceItemModel resourceItemModel) {
        if ("css".equals(resourceItemModel.type)) {
            return resourceItemModel.src.endsWith(".css");
        }
        if ("js".equals(resourceItemModel.type)) {
            return resourceItemModel.src.endsWith(".js");
        }
        if ("image".equals(resourceItemModel.type)) {
            String str = resourceItemModel.src;
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            if (str.endsWith(PictureMimeType.JPG) || str.endsWith(PictureMimeType.PNG) || str.endsWith(".heic") || str.endsWith(".gif") || str.endsWith(".webp")) {
                return true;
            }
        }
        return false;
    }
}
