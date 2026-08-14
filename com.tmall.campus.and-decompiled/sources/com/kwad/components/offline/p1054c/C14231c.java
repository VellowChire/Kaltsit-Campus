package com.kwad.components.offline.p1054c;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.components.core.offline.p1016b.p1017a.C13801n;
import com.kwad.components.offline.api.adWaynePlayer.IAdWaynePlayerOfflineCompo;
import com.kwad.components.offline.api.adWaynePlayer.IAdWaynePlayerOfflineCompoInitConfig;
import com.kwad.components.offline.api.core.api.IOfflineCompoWrapper;
import com.kwad.components.offline.api.core.soloader.ISoLoader;
import com.kwad.components.offline.api.core.soloader.SoLoadListener;
import com.kwad.components.offline.p1054c.p1055a.C14229a;

/* JADX INFO: renamed from: com.kwad.components.offline.c.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C14231c implements IAdWaynePlayerOfflineCompoInitConfig {
    @Override // com.kwad.components.offline.api.IOfflineCompoInitConfig
    public final IOfflineCompoWrapper wrapper() {
        return new C13801n(IAdWaynePlayerOfflineCompo.PACKAGE_NAME);
    }

    @Override // com.kwad.components.offline.api.adWaynePlayer.IAdWaynePlayerOfflineCompoInitConfig
    public final ISoLoader soLoader() {
        return new ISoLoader() { // from class: com.kwad.components.offline.c.c.1
            @Override // com.kwad.components.offline.api.core.soloader.ISoLoader
            public final void loadSo(Context context, @NonNull SoLoadListener soLoadListener) {
                C14229a.m65508a(context, soLoadListener);
            }
        };
    }
}
