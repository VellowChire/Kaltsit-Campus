package com.kwad.components.offline.p1049a;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.components.core.offline.p1008a.p1009a.InterfaceC13778a;
import com.kwad.components.offline.api.adInnerEc.IAdInnerEcOfflineCompo;
import com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcExternalModule;
import com.kwad.sdk.service.ServiceProvider;

/* JADX INFO: renamed from: com.kwad.components.offline.a.a */
/* JADX INFO: loaded from: classes5.dex */
public class C14213a implements InterfaceC13778a {
    private final IAdInnerEcOfflineCompo awH;

    @Override // com.kwad.sdk.components.InterfaceC14511b
    public final void init(Context context) {
    }

    public C14213a(@NonNull IAdInnerEcOfflineCompo iAdInnerEcOfflineCompo) {
        this.awH = iAdInnerEcOfflineCompo;
    }

    @Override // com.kwad.sdk.components.InterfaceC14511b
    public final Class getComponentsType() {
        return C14213a.class;
    }

    @Override // com.kwad.sdk.components.InterfaceC14511b
    public final int priority() {
        return this.awH.priority();
    }

    @Override // com.kwad.components.core.offline.p1008a.p1009a.InterfaceC13778a
    /* JADX INFO: renamed from: tr */
    public final boolean mo63969tr() {
        return this.awH.getState() == IAdInnerEcOfflineCompo.AdInnerEcState.READY;
    }

    @Override // com.kwad.components.core.offline.p1008a.p1009a.InterfaceC13778a
    /* JADX INFO: renamed from: ts */
    public final IAdInnerEcExternalModule mo63970ts() {
        if (!mo63969tr()) {
            return null;
        }
        try {
            return this.awH.getAdInnerEcExternalModule();
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
            return null;
        }
    }
}
