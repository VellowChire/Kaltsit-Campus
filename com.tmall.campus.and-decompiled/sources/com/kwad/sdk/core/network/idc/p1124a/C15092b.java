package com.kwad.sdk.core.network.idc.p1124a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.utils.C15548ac;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.network.idc.a.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C15092b implements InterfaceC14555b {
    private final Map<String, List<String>> aUt = new ConcurrentHashMap();

    @NonNull
    /* JADX INFO: renamed from: Mu */
    private Map<String, List<String>> m68657Mu() {
        return this.aUt;
    }

    /* JADX INFO: renamed from: a */
    public final void m68660a(C15092b c15092b) {
        this.aUt.clear();
        if (c15092b != null) {
            this.aUt.putAll(c15092b.m68657Mu());
        }
    }

    public final boolean isEmpty() {
        return this.aUt.isEmpty();
    }

    @NonNull
    /* JADX INFO: renamed from: Mv */
    public final Set<String> m68659Mv() {
        return this.aUt.keySet();
    }

    @NonNull
    /* JADX INFO: renamed from: eR */
    public final List<String> m68661eR(String str) {
        Map<String, List<String>> map = this.aUt;
        if (map == null) {
            return Collections.emptyList();
        }
        List<String> list = map.get(str);
        return list == null ? Collections.emptyList() : list;
    }

    @Override // com.kwad.sdk.core.InterfaceC14555b
    public final void parseJson(@Nullable JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!TextUtils.isEmpty(next)) {
                map.put(next, C15548ac.m70819h(jSONObject.optJSONArray(next)));
            }
        }
        this.aUt.clear();
        this.aUt.putAll(map);
    }

    @Override // com.kwad.sdk.core.InterfaceC14555b
    public final JSONObject toJson() {
        Map<String, List<String>> map = this.aUt;
        JSONObject jSONObject = new JSONObject();
        for (String str : map.keySet()) {
            C15548ac.putValue(jSONObject, str, C15548ac.m70812Y(map.get(str)));
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: eS */
    public static C15092b m68658eS(String str) {
        C15092b c15092b = new C15092b();
        if (str != null && !str.isEmpty()) {
            try {
                c15092b.parseJson(new JSONObject(str));
            } catch (JSONException e) {
                C14994c.printStackTraceOnly(e);
            }
        }
        return c15092b;
    }
}
