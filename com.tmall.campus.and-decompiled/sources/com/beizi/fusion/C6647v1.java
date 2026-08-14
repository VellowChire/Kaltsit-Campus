package com.beizi.fusion;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.v1 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6647v1 {

    /* JADX INFO: renamed from: a */
    private String f26708a;

    /* JADX INFO: renamed from: b */
    private EnumC6541r7 f26709b;

    /* JADX INFO: renamed from: c */
    private EnumC6514q7 f26710c;

    /* JADX INFO: renamed from: d */
    private long f26711d;

    /* JADX INFO: renamed from: e */
    private String f26712e;

    /* JADX INFO: renamed from: f */
    private String f26713f;

    /* JADX INFO: renamed from: g */
    private String f26714g;

    /* JADX INFO: renamed from: h */
    private long f26715h;

    /* JADX INFO: renamed from: i */
    private long f26716i;

    /* JADX INFO: renamed from: j */
    private C6484p5 f26717j;

    /* JADX INFO: renamed from: k */
    private C6539r5 f26718k;

    /* JADX INFO: renamed from: l */
    private ArrayList f26719l;

    /* JADX INFO: renamed from: m */
    private boolean f26720m;

    /* JADX INFO: renamed from: com.beizi.fusion.v1$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private String f26721a;

        /* JADX INFO: renamed from: b */
        private EnumC6541r7 f26722b;

        /* JADX INFO: renamed from: c */
        private EnumC6514q7 f26723c;

        /* JADX INFO: renamed from: d */
        private long f26724d;

        /* JADX INFO: renamed from: e */
        private String f26725e;

        /* JADX INFO: renamed from: f */
        private String f26726f;

        /* JADX INFO: renamed from: g */
        private String f26727g;

        /* JADX INFO: renamed from: h */
        private long f26728h;

        /* JADX INFO: renamed from: i */
        private long f26729i;

        /* JADX INFO: renamed from: j */
        private C6484p5 f26730j;

        /* JADX INFO: renamed from: k */
        private C6539r5 f26731k;

        /* JADX INFO: renamed from: l */
        private ArrayList f26732l = new ArrayList();

        /* JADX INFO: renamed from: m */
        private boolean f26733m;

        /* JADX INFO: renamed from: a */
        public a m24879a(EnumC6541r7 enumC6541r7) {
            this.f26722b = enumC6541r7;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public a m24885b(String str) {
            this.f26726f = str;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m24886c(long j) {
            this.f26724d = j;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public a m24888d(String str) {
            this.f26721a = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m24877a(EnumC6514q7 enumC6514q7) {
            this.f26723c = enumC6514q7;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public a m24884b(long j) {
            this.f26729i = j;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m24887c(String str) {
            this.f26725e = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m24880a(String str) {
            this.f26727g = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m24875a(long j) {
            this.f26728h = j;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m24876a(C6484p5 c6484p5) {
            this.f26730j = c6484p5;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m24878a(C6539r5 c6539r5) {
            this.f26731k = c6539r5;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m24881a(boolean z) {
            this.f26733m = z;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C6647v1 m24882a() {
            C6647v1 c6647v1 = new C6647v1();
            c6647v1.f26712e = this.f26725e;
            c6647v1.f26717j = this.f26730j;
            c6647v1.f26710c = this.f26723c;
            c6647v1.f26715h = this.f26728h;
            c6647v1.f26709b = this.f26722b;
            c6647v1.f26711d = this.f26724d;
            c6647v1.f26714g = this.f26727g;
            c6647v1.f26716i = this.f26729i;
            c6647v1.f26718k = this.f26731k;
            c6647v1.f26719l = this.f26732l;
            c6647v1.f26713f = this.f26726f;
            c6647v1.f26708a = this.f26721a;
            c6647v1.f26720m = this.f26733m;
            return c6647v1;
        }

        /* JADX INFO: renamed from: a */
        public void m24883a(C6619u1 c6619u1) {
            this.f26732l.add(c6619u1);
        }
    }

    public String toString() {
        return m24866a();
    }

    private C6647v1() {
    }

    /* JADX INFO: renamed from: a */
    private String m24866a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("version", this.f26708a);
            if (this.f26720m) {
                jSONObject.put("srcType", this.f26709b.m24095b());
                jSONObject.put("reqType", this.f26710c.m23974b());
            } else {
                jSONObject.put("srcType", this.f26709b);
                jSONObject.put("reqType", this.f26710c);
            }
            jSONObject.put("timeStamp", this.f26711d);
            jSONObject.put("appid", this.f26712e);
            jSONObject.put("appVersion", this.f26713f);
            jSONObject.put("apkName", this.f26714g);
            jSONObject.put("appInstallTime", this.f26715h);
            jSONObject.put("appUpdateTime", this.f26716i);
            C6484p5 c6484p5 = this.f26717j;
            if (c6484p5 != null) {
                jSONObject.put("devInfo", c6484p5.m23731a());
            }
            C6539r5 c6539r5 = this.f26718k;
            if (c6539r5 != null) {
                jSONObject.put("envInfo", c6539r5.m24084a());
            }
            ArrayList arrayList = this.f26719l;
            if (arrayList != null && arrayList.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < this.f26719l.size(); i++) {
                    jSONArray.put(((C6619u1) this.f26719l.get(i)).m24696a());
                }
                jSONObject.put("adReqInfo", jSONArray);
            }
            return jSONObject.toString();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }
}
