package com.kwad.sdk.export.proxy;

import androidx.annotation.Nullable;
import com.kwad.sdk.core.network.C15081c;
import java.io.OutputStream;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public interface AdHttpProxy {
    C15081c doGet(String str, Map<String, String> map);

    C15081c doGetWithoutResponse(String str, Map<String, String> map, boolean z);

    C15081c doPost(String str, Map<String, String> map, AdHttpBodyBuilder adHttpBodyBuilder);

    C15081c doPost(String str, Map<String, String> map, Map<String, String> map2);

    C15081c doPost(String str, Map<String, String> map, JSONObject jSONObject);

    boolean downloadUrlToStream(String str, OutputStream outputStream, long j, boolean z, @Nullable AdHttpResponseListener adHttpResponseListener);
}
