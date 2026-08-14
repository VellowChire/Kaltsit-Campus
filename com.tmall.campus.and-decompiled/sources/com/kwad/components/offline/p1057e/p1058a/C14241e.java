package com.kwad.components.offline.p1057e.p1058a;

import com.kwad.components.offline.api.p1051tk.IOfflineApkLoader;
import com.kwad.components.offline.api.p1051tk.IOfflineApkLoaderHolder;
import com.kwad.sdk.components.InterfaceC14520k;

/* JADX INFO: renamed from: com.kwad.components.offline.e.a.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C14241e implements IOfflineApkLoaderHolder {
    private InterfaceC14520k atj;

    public C14241e(InterfaceC14520k interfaceC14520k) {
        this.atj = interfaceC14520k;
    }

    @Override // com.kwad.components.offline.api.p1051tk.IOfflineApkLoaderHolder
    public final IOfflineApkLoader getApkLoader(int i) {
        return new C14240d(this.atj.mo65386ch(i));
    }

    @Override // com.kwad.components.offline.api.p1051tk.IOfflineApkLoaderHolder
    public final IOfflineApkLoader getApkLoader(String str) {
        return new C14240d(this.atj.mo65385bO(str));
    }
}
