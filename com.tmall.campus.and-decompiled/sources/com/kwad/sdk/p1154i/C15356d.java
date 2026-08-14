package com.kwad.sdk.p1154i;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.i.d */
/* JADX INFO: loaded from: classes5.dex */
final class C15356d implements InterfaceC15354b {
    public List<C15357e> bil;
    public long intervalTime;

    @Override // com.kwad.sdk.p1154i.InterfaceC15354b
    public final JSONObject toJson() {
        return null;
    }

    /* JADX INFO: renamed from: RJ */
    public final long m69982RJ() {
        long j = this.intervalTime;
        if (j > 0) {
            return j;
        }
        return 5000L;
    }

    public final void parseJson(@Nullable JSONObject jSONObject) {
        this.intervalTime = jSONObject.optInt("intervalTime", 5000);
        this.bil = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("configList");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                C15357e c15357e = new C15357e();
                c15357e.parseJson(jSONArrayOptJSONArray.optJSONObject(i));
                this.bil.add(c15357e);
            }
        }
    }
}
