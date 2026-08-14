package com.kwad.components.core.p982f;

import android.content.Context;
import com.kwad.sdk.core.p1100a.C14538d;
import com.kwad.sdk.core.p1100a.InterfaceC14539e;

/* JADX INFO: renamed from: com.kwad.components.core.f.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13622b implements InterfaceC14539e {
    @Override // com.kwad.sdk.components.InterfaceC14511b
    public final void init(Context context) {
    }

    @Override // com.kwad.sdk.components.InterfaceC14511b
    public final int priority() {
        return -200;
    }

    @Override // com.kwad.sdk.core.p1100a.InterfaceC14539e
    public final String getResponseData(String str) {
        return C14538d.getResponseData(str);
    }

    @Override // com.kwad.sdk.core.p1100a.InterfaceC14539e
    /* JADX INFO: renamed from: ax */
    public final String mo63382ax(String str) {
        return C14538d.m67044ax(str);
    }

    @Override // com.kwad.sdk.components.InterfaceC14511b
    public final Class getComponentsType() {
        return InterfaceC14539e.class;
    }
}
