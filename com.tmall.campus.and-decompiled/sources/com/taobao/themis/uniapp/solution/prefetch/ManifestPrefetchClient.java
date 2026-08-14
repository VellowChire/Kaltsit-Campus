package com.taobao.themis.uniapp.solution.prefetch;

import com.taobao.themis.kernel.metaInfo.manifest.AppManifestManager;
import com.taobao.themis.kernel.metaInfo.manifest.request.ManifestRequestClient;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ManifestPrefetchClient.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, m86443d2 = {"Lcom/taobao/themis/uniapp/solution/prefetch/ManifestPrefetchClient;", "", "Lcom/taobao/themis/kernel/metaInfo/manifest/AppManifestManager$RequestCallback;", "callback", "", "getPrefetchAsync", "(Lcom/taobao/themis/kernel/metaInfo/manifest/AppManifestManager$RequestCallback;)V", "Ljava/util/concurrent/atomic/AtomicBoolean;", "hasResponse", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Lcom/taobao/themis/kernel/metaInfo/manifest/request/ManifestRequestClient$Result;", "mResult", "Lcom/taobao/themis/kernel/metaInfo/manifest/request/ManifestRequestClient$Result;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "mCallbacks", "Ljava/util/concurrent/CopyOnWriteArrayList;", "<init>", "()V", "themis_uniapp_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public final class ManifestPrefetchClient {

    @NotNull
    public final AtomicBoolean hasResponse = new AtomicBoolean(false);

    @NotNull
    public final CopyOnWriteArrayList<AppManifestManager.RequestCallback> mCallbacks = new CopyOnWriteArrayList<>();

    @Nullable
    public ManifestRequestClient.Result mResult;

    public final void getPrefetchAsync(@NotNull AppManifestManager.RequestCallback callback) {
        ManifestRequestClient.Result result;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.hasResponse.get() && (result = this.mResult) != null) {
            Intrinsics.checkNotNull(result);
            callback.onCallback(result);
        } else {
            this.mCallbacks.add(callback);
        }
    }
}
