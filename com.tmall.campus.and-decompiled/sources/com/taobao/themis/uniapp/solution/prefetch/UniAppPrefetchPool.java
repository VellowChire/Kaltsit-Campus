package com.taobao.themis.uniapp.solution.prefetch;

import com.taobao.themis.kernel.preload.UniAppDocumentLoadInfo;
import com.taobao.themis.uniapp.solution.extension.instance.MTOPPrefetchExtension;
import com.taobao.themis.uniapp.solution.extension.page.MainDocumentExtension;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UniAppMainDocumentPrefetch.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0012¨\u0006\u0018"}, m86443d2 = {"Lcom/taobao/themis/uniapp/solution/prefetch/UniAppPrefetchPool;", "", "", "navUrl", "Lcom/taobao/themis/kernel/preload/UniAppDocumentLoadInfo;", "consumeMainDocumentPrefetch", "(Ljava/lang/String;)Lcom/taobao/themis/kernel/preload/UniAppDocumentLoadInfo;", "Lcom/taobao/themis/uniapp/solution/extension/page/MainDocumentExtension;", "consumeMainDocumentPrefetchV2", "(Ljava/lang/String;)Lcom/taobao/themis/uniapp/solution/extension/page/MainDocumentExtension;", "Lcom/taobao/themis/uniapp/solution/extension/instance/MTOPPrefetchExtension;", "consumeDataPrefetch", "(Ljava/lang/String;)Lcom/taobao/themis/uniapp/solution/extension/instance/MTOPPrefetchExtension;", "Lcom/taobao/themis/uniapp/solution/prefetch/ManifestPrefetchClient;", "consumeManifestPrefetch", "(Ljava/lang/String;)Lcom/taobao/themis/uniapp/solution/prefetch/ManifestPrefetchClient;", "Ljava/util/concurrent/ConcurrentHashMap;", "mainDocumentPrefetchMap", "Ljava/util/concurrent/ConcurrentHashMap;", "mainDocumentPrefetchMapV2", "dataPrefetchMap", "manifestPrefetchMap", "<init>", "()V", "themis_uniapp_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public final class UniAppPrefetchPool {

    @NotNull
    public static final UniAppPrefetchPool INSTANCE = new UniAppPrefetchPool();

    @NotNull
    public static final ConcurrentHashMap<String, UniAppDocumentLoadInfo> mainDocumentPrefetchMap = new ConcurrentHashMap<>();

    @NotNull
    public static final ConcurrentHashMap<String, MainDocumentExtension> mainDocumentPrefetchMapV2 = new ConcurrentHashMap<>();

    @NotNull
    public static final ConcurrentHashMap<String, MTOPPrefetchExtension> dataPrefetchMap = new ConcurrentHashMap<>();

    @NotNull
    public static final ConcurrentHashMap<String, ManifestPrefetchClient> manifestPrefetchMap = new ConcurrentHashMap<>();

    @Nullable
    public final UniAppDocumentLoadInfo consumeMainDocumentPrefetch(@Nullable String navUrl) {
        if (navUrl == null) {
            return null;
        }
        return mainDocumentPrefetchMap.remove(navUrl);
    }

    @Nullable
    public final MainDocumentExtension consumeMainDocumentPrefetchV2(@Nullable String navUrl) {
        if (navUrl == null) {
            return null;
        }
        return mainDocumentPrefetchMapV2.remove(navUrl);
    }

    @Nullable
    public final MTOPPrefetchExtension consumeDataPrefetch(@Nullable String navUrl) {
        if (navUrl == null) {
            return null;
        }
        return dataPrefetchMap.remove(navUrl);
    }

    @Nullable
    public final ManifestPrefetchClient consumeManifestPrefetch(@Nullable String navUrl) {
        if (navUrl == null) {
            return null;
        }
        return manifestPrefetchMap.remove(navUrl);
    }
}
