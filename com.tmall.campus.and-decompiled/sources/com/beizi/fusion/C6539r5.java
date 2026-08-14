package com.beizi.fusion;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.r5 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6539r5 {

    /* JADX INFO: renamed from: a */
    private EnumC6430n7 f26002a;

    /* JADX INFO: renamed from: b */
    private EnumC6386m7 f26003b;

    /* JADX INFO: renamed from: c */
    private C6512q5 f26004c;

    /* JADX INFO: renamed from: d */
    private boolean f26005d;

    /* JADX INFO: renamed from: e */
    private int f26006e;

    /* JADX INFO: renamed from: com.beizi.fusion.r5$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private EnumC6430n7 f26007a;

        /* JADX INFO: renamed from: b */
        private EnumC6386m7 f26008b;

        /* JADX INFO: renamed from: c */
        private C6512q5 f26009c;

        /* JADX INFO: renamed from: d */
        private boolean f26010d;

        /* JADX INFO: renamed from: e */
        private int f26011e;

        /* JADX INFO: renamed from: a */
        public a m24087a(EnumC6430n7 enumC6430n7) {
            this.f26007a = enumC6430n7;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m24086a(EnumC6386m7 enumC6386m7) {
            this.f26008b = enumC6386m7;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m24088a(C6512q5 c6512q5) {
            this.f26009c = c6512q5;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m24089a(boolean z) {
            this.f26010d = z;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m24085a(int i) {
            this.f26011e = i;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C6539r5 m24090a() {
            C6539r5 c6539r5 = new C6539r5();
            c6539r5.f26004c = this.f26009c;
            c6539r5.f26002a = this.f26007a;
            c6539r5.f26003b = this.f26008b;
            c6539r5.f26005d = this.f26010d;
            c6539r5.f26006e = this.f26011e;
            return c6539r5;
        }
    }

    private C6539r5() {
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m24084a() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.f26005d) {
                jSONObject.put("net", this.f26002a.m23287b());
                jSONObject.put("isp", this.f26003b.m22990b());
            } else {
                jSONObject.put("net", this.f26002a);
                jSONObject.put("isp", this.f26003b);
            }
            C6512q5 c6512q5 = this.f26004c;
            if (c6512q5 != null) {
                jSONObject.put("geo", c6512q5.m23955a());
            }
            jSONObject.put("isVpn", this.f26006e);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }
}
