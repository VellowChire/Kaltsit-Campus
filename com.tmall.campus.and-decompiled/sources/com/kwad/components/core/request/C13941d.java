package com.kwad.components.core.request;

import androidx.annotation.NonNull;
import com.kwad.sdk.core.response.model.AdResultData;

/* JADX INFO: renamed from: com.kwad.components.core.request.d */
/* JADX INFO: loaded from: classes5.dex */
public class C13941d extends AbstractC13940c {
    @Override // com.kwad.components.core.request.InterfaceC13949l
    /* JADX INFO: renamed from: b */
    public void mo59301b(@NonNull AdResultData adResultData) {
    }

    @Override // com.kwad.components.core.request.InterfaceC13949l
    public void onError(int i, String str) {
    }

    @Override // com.kwad.components.core.request.AbstractC13940c
    /* JADX INFO: renamed from: a */
    public void mo59160a(@NonNull AdResultData adResultData, boolean z) {
        mo59301b(adResultData);
    }

    @Override // com.kwad.components.core.request.AbstractC13940c
    /* JADX INFO: renamed from: a */
    public void mo62265a(int i, String str, boolean z) {
        onError(i, str);
    }
}
