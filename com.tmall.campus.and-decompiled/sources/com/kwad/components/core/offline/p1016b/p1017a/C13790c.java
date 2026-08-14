package com.kwad.components.core.offline.p1016b.p1017a;

import android.text.TextUtils;
import com.kwad.components.core.video.C14010k;
import com.kwad.components.offline.api.core.api.ICache;
import com.kwad.sdk.service.ServiceProvider;

/* JADX INFO: renamed from: com.kwad.components.core.offline.b.a.c */
/* JADX INFO: loaded from: classes5.dex */
final class C13790c implements ICache {
    @Override // com.kwad.components.offline.api.core.api.ICache
    public final String getPreCacheUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return C14010k.m64918k(ServiceProvider.getContext(), str);
    }
}
