package com.kwad.sdk.p1154i;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.i.i */
/* JADX INFO: loaded from: classes5.dex */
final class C15361i implements InterfaceC15354b {
    public double aJV;
    public String biJ;
    public String biK;
    public String biL;
    public long biM = System.currentTimeMillis();

    /* JADX INFO: renamed from: RZ */
    public static C15361i m70026RZ() {
        return new C15361i();
    }

    /* JADX INFO: renamed from: gX */
    public final C15361i m70027gX(String str) {
        this.biJ = str;
        return this;
    }

    /* JADX INFO: renamed from: gY */
    public final C15361i m70028gY(String str) {
        this.biK = str;
        return this;
    }

    /* JADX INFO: renamed from: gZ */
    public final C15361i m70029gZ(String str) {
        this.biL = str;
        return this;
    }

    /* JADX INFO: renamed from: l */
    public final C15361i m70030l(double d) {
        this.aJV = d;
        return this;
    }

    @Override // com.kwad.sdk.p1154i.InterfaceC15354b
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        C15355c.m69981a(jSONObject, "ratio", Double.valueOf(this.aJV));
        C15355c.m69981a(jSONObject, "ratio_count", Double.valueOf(C15362j.m70040m(this.aJV)));
        C15355c.putValue(jSONObject, "log_build_time_ms", this.biM);
        C15355c.putValue(jSONObject, "log_level", this.biJ);
        C15355c.putValue(jSONObject, "log_tag", this.biK);
        C15355c.putValue(jSONObject, "log_content", this.biL);
        return jSONObject;
    }
}
