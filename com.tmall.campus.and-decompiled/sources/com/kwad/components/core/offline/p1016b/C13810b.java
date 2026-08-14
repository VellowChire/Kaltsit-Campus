package com.kwad.components.core.offline.p1016b;

import android.content.Context;
import com.ksad.annotation.invoker.ForInvoker;
import com.kwad.components.core.offline.p1016b.p1017a.C13799l;
import com.kwad.components.offline.api.OfflineHostProvider;
import com.kwad.components.offline.p1049a.C14215b;
import com.kwad.components.offline.p1052b.C14226b;
import com.kwad.components.offline.p1054c.C14230b;
import com.kwad.components.offline.p1056d.C14233b;
import com.kwad.components.offline.p1057e.C14248c;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15621i;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.kwad.components.core.offline.b.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13810b {
    private static final AtomicBoolean mHasInit = new AtomicBoolean();

    public static void init(final Context context) {
        AtomicBoolean atomicBoolean = mHasInit;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        OfflineHostProvider.get().init(context, new C13799l());
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.offline.b.b.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C13810b.m64038aC(context);
            }
        });
    }

    @ForInvoker(methodId = "initOC")
    /* JADX INFO: renamed from: aC */
    public static void m64038aC(Context context) {
        C14215b.m65497aV(context);
        C14226b.m65506aV(context);
        C14230b.m65515aV(context);
        C14233b.m65521aV(context);
        C14248c.m65556aV(context);
    }
}
