package com.kwad.components.core.offline.p1016b.p1017a;

import com.kwad.components.offline.api.core.api.IAsync;
import com.kwad.sdk.utils.C15599by;
import com.kwad.sdk.utils.C15621i;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.kwad.components.core.offline.b.a.b */
/* JADX INFO: loaded from: classes5.dex */
final class C13789b implements IAsync {
    @Override // com.kwad.components.offline.api.core.api.IAsync
    public final void runOnDefaultExecutor(Runnable runnable) {
        C15621i.execute(runnable);
    }

    @Override // com.kwad.components.offline.api.core.api.IAsync
    public final void execute(Runnable runnable) {
        C15621i.execute(runnable);
    }

    @Override // com.kwad.components.offline.api.core.api.IAsync
    public final void schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        C15621i.schedule(runnable, j, timeUnit);
    }

    @Override // com.kwad.components.offline.api.core.api.IAsync
    public final void runOnUiThread(Runnable runnable) {
        C15599by.runOnUiThread(runnable);
    }

    @Override // com.kwad.components.offline.api.core.api.IAsync
    public final void runOnUiThreadDelay(Runnable runnable, long j) {
        C15599by.runOnUiThreadDelay(runnable, j);
    }
}
