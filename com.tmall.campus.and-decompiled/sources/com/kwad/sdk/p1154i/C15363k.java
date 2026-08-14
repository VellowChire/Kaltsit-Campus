package com.kwad.sdk.p1154i;

import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.i.k */
/* JADX INFO: loaded from: classes5.dex */
final class C15363k implements InterfaceC15354b {
    public JSONObject biP = new JSONObject();
    public String actionId = UUID.randomUUID().toString();

    public C15363k(String str, String str2, C15361i c15361i) {
        JSONObject jSONObjectM69986RM = C15360h.m70001RQ().m70020RU().m69986RM();
        Iterator<String> itKeys = jSONObjectM69986RM.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            C15355c.m69981a(jSONObjectM69986RM, next, jSONObjectM69986RM.opt(next));
        }
        C15355c.putValue(this.biP, "customKey", str);
        C15355c.putValue(this.biP, "customValue", str2);
        C15355c.putValue(this.biP, "timestamp", c15361i.biM);
        C15355c.putValue(this.biP, "actionId", this.actionId);
    }

    @Override // com.kwad.sdk.p1154i.InterfaceC15354b
    public final JSONObject toJson() {
        return this.biP;
    }

    @NonNull
    public final String toString() {
        return this.biP.toString();
    }
}
