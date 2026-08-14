package com.kwad.components.offline.p1049a;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.components.core.offline.p1016b.p1017a.C13801n;
import com.kwad.components.offline.api.adInnerEc.IAdInnerEcOfflineCompo;
import com.kwad.components.offline.api.adInnerEc.IAdInnerEcOfflineCompoInitConfig;
import com.kwad.components.offline.api.core.api.IOfflineCompoWrapper;
import com.kwad.components.offline.api.core.soloader.ISoLoader;
import com.kwad.components.offline.api.core.soloader.SoLoadListener;
import com.kwad.components.offline.p1049a.p1050a.C14214a;

/* JADX INFO: renamed from: com.kwad.components.offline.a.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C14216c implements IAdInnerEcOfflineCompoInitConfig {
    @Override // com.kwad.components.offline.api.adInnerEc.IAdInnerEcOfflineCompoInitConfig
    public final ISoLoader soLoader() {
        return new ISoLoader() { // from class: com.kwad.components.offline.a.c.1
            @Override // com.kwad.components.offline.api.core.soloader.ISoLoader
            public final void loadSo(Context context, @NonNull SoLoadListener soLoadListener) {
                C14214a.m65486a(context, soLoadListener);
            }
        };
    }

    @Override // com.kwad.components.offline.api.IOfflineCompoInitConfig
    public final IOfflineCompoWrapper wrapper() {
        return new C13801n(IAdInnerEcOfflineCompo.PACKAGE_NAME);
    }
}
