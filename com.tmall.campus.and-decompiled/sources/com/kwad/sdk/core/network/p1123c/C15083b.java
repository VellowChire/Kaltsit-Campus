package com.kwad.sdk.core.network.p1123c;

import androidx.annotation.Nullable;
import com.kwad.sdk.core.network.C15081c;
import com.kwad.sdk.core.network.p1121a.C15074c;
import com.kwad.sdk.export.proxy.AdHttpBodyBuilder;
import com.kwad.sdk.export.proxy.AdHttpProxy;
import com.kwad.sdk.export.proxy.AdHttpResponseListener;
import java.io.OutputStream;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.network.c.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C15083b implements AdHttpProxy {
    @Override // com.kwad.sdk.export.proxy.AdHttpProxy
    public final C15081c doGet(String str, Map<String, String> map) {
        return C15074c.doGet(str, map);
    }

    @Override // com.kwad.sdk.export.proxy.AdHttpProxy
    public final C15081c doGetWithoutResponse(String str, Map<String, String> map, boolean z) {
        return C15074c.m68572a(str, map, false, z);
    }

    @Override // com.kwad.sdk.export.proxy.AdHttpProxy
    public final C15081c doPost(String str, Map<String, String> map, JSONObject jSONObject) {
        return C15074c.doPost(str, map, jSONObject);
    }

    @Override // com.kwad.sdk.export.proxy.AdHttpProxy
    public final C15081c doPost(String str, Map<String, String> map, Map<String, String> map2) {
        return C15074c.doPost(str, map, map2);
    }

    @Override // com.kwad.sdk.export.proxy.AdHttpProxy
    public final C15081c doPost(String str, Map<String, String> map, AdHttpBodyBuilder adHttpBodyBuilder) {
        return C15074c.doPost(str, map, adHttpBodyBuilder);
    }

    @Override // com.kwad.sdk.export.proxy.AdHttpProxy
    public final boolean downloadUrlToStream(String str, OutputStream outputStream, long j, boolean z, @Nullable AdHttpResponseListener adHttpResponseListener) {
        return C15074c.downloadUrlToStream(str, outputStream, j, z, adHttpResponseListener);
    }
}
