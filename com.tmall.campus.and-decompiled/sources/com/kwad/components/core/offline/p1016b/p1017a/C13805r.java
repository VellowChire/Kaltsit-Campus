package com.kwad.components.core.offline.p1016b.p1017a;

import com.kwad.components.offline.api.core.api.ISystemProperties;
import com.kwad.sdk.utils.C15593bs;

/* JADX INFO: renamed from: com.kwad.components.core.offline.b.a.r */
/* JADX INFO: loaded from: classes5.dex */
public final class C13805r implements ISystemProperties {
    @Override // com.kwad.components.offline.api.core.api.ISystemProperties
    public final String get(String str, String str2) {
        return C15593bs.get(str, str2);
    }

    @Override // com.kwad.components.offline.api.core.api.ISystemProperties
    public final int getInt(String str, int i) {
        return C15593bs.getInt(str, i);
    }

    @Override // com.kwad.components.offline.api.core.api.ISystemProperties
    public final long getLong(String str, long j) {
        return C15593bs.getLong(str, j);
    }

    @Override // com.kwad.components.offline.api.core.api.ISystemProperties
    public final boolean getBoolean(String str, boolean z) {
        return C15593bs.getBoolean(str, z);
    }
}
