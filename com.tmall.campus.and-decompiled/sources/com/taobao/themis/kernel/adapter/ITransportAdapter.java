package com.taobao.themis.kernel.adapter;

import androidx.annotation.WorkerThread;
import com.taobao.themis.kernel.basic.TMSAdapter;
import com.taobao.themis.kernel.extension.instance.INetworkTracker;
import com.taobao.themis.kernel.network.http.RVHttpRequest;
import com.taobao.themis.kernel.network.http.RVHttpResponse;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ITransportAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface ITransportAdapter extends TMSAdapter {
    @WorkerThread
    @Nullable
    RVHttpResponse httpRequest(@NotNull RVHttpRequest rVHttpRequest, @Nullable INetworkTracker iNetworkTracker) throws ExecutionException, InterruptedException, IOException;

    /* JADX INFO: compiled from: ITransportAdapter.kt */
    public static final class DefaultImpls {
        public static /* synthetic */ RVHttpResponse httpRequest$default(ITransportAdapter iTransportAdapter, RVHttpRequest rVHttpRequest, INetworkTracker iNetworkTracker, int i, Object obj) throws ExecutionException, InterruptedException, IOException {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: httpRequest");
            }
            if ((i & 2) != 0) {
                iNetworkTracker = null;
            }
            iTransportAdapter.httpRequest(rVHttpRequest, iNetworkTracker);
            return null;
        }
    }
}
