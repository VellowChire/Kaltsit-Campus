package com.kwad.components.offline.p1056d;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.components.core.offline.p1008a.p1013e.InterfaceC13782a;
import com.kwad.components.offline.api.obiwan.IObiwanLogcat;
import com.kwad.components.offline.api.obiwan.IObiwanOfflineCompo;

/* JADX INFO: renamed from: com.kwad.components.offline.d.a */
/* JADX INFO: loaded from: classes5.dex */
public class C14232a implements InterfaceC13782a {
    private final IObiwanOfflineCompo axM;

    @Override // com.kwad.sdk.components.InterfaceC14511b
    public final void init(Context context) {
    }

    public C14232a(@NonNull IObiwanOfflineCompo iObiwanOfflineCompo) {
        this.axM = iObiwanOfflineCompo;
    }

    @Override // com.kwad.sdk.components.InterfaceC14511b
    public final Class getComponentsType() {
        return C14232a.class;
    }

    @Override // com.kwad.sdk.components.InterfaceC14511b
    public final int priority() {
        return this.axM.priority();
    }

    public final void updateConfigs() {
        this.axM.updateConfigs();
    }

    public final IObiwanLogcat getLog() {
        return this.axM.getLog();
    }
}
