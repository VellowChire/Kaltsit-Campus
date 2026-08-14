package com.kwad.sdk.components;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.sdk.app.AppPackageInfo;
import com.kwad.sdk.p1151g.InterfaceC15341a;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.components.p */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC14525p extends InterfaceC14511b {
    /* JADX INFO: renamed from: D */
    JSONObject mo60087D(String str);

    /* JADX INFO: renamed from: P */
    Map<String, AppPackageInfo> mo60088P(Context context);

    /* JADX INFO: renamed from: a */
    void mo60089a(Context context, InterfaceC15341a<JSONArray> interfaceC15341a);

    /* JADX INFO: renamed from: b */
    JSONArray[] mo60090b(Context context, List<String> list);

    @NonNull
    /* JADX INFO: renamed from: c */
    JSONArray mo60091c(@NonNull Map<String, AppPackageInfo> map);

    /* JADX INFO: renamed from: e */
    JSONObject mo60092e(Context context, String str);
}
