package com.beizi.fusion;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.q5 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6512q5 {

    /* JADX INFO: renamed from: a */
    private String f25909a;

    /* JADX INFO: renamed from: b */
    private String f25910b;

    /* JADX INFO: renamed from: c */
    private String f25911c;

    /* JADX INFO: renamed from: d */
    private long f25912d;

    /* JADX INFO: renamed from: com.beizi.fusion.q5$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private String f25913a;

        /* JADX INFO: renamed from: b */
        private String f25914b;

        /* JADX INFO: renamed from: c */
        private String f25915c;

        /* JADX INFO: renamed from: d */
        private long f25916d;

        /* JADX INFO: renamed from: a */
        public a m23957a(String str) {
            this.f25914b = str;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public a m23959b(String str) {
            this.f25913a = str;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m23960c(String str) {
            this.f25915c = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m23956a(long j) {
            this.f25916d = j;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C6512q5 m23958a() {
            C6512q5 c6512q5 = new C6512q5();
            c6512q5.f25909a = this.f25913a;
            c6512q5.f25910b = this.f25914b;
            c6512q5.f25911c = this.f25915c;
            c6512q5.f25912d = this.f25916d;
            return c6512q5;
        }
    }

    private C6512q5() {
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m23955a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("longitude", this.f25909a);
            jSONObject.put("latitude", this.f25910b);
            jSONObject.put("name", this.f25911c);
            jSONObject.put("timeStamp", this.f25912d);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }
}
