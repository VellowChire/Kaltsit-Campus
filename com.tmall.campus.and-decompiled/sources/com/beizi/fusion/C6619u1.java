package com.beizi.fusion;

import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.u1 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6619u1 {

    /* JADX INFO: renamed from: a */
    private String f26539a;

    /* JADX INFO: renamed from: b */
    private String f26540b;

    /* JADX INFO: renamed from: c */
    private String f26541c;

    /* JADX INFO: renamed from: d */
    private long f26542d;

    /* JADX INFO: renamed from: e */
    private String f26543e;

    /* JADX INFO: renamed from: f */
    private int f26544f;

    /* JADX INFO: renamed from: g */
    private List f26545g;

    /* JADX INFO: renamed from: h */
    private int f26546h;

    /* JADX INFO: renamed from: i */
    private String f26547i;

    /* JADX INFO: renamed from: j */
    private String f26548j;

    /* JADX INFO: renamed from: k */
    private String f26549k;

    /* JADX INFO: renamed from: com.beizi.fusion.u1$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private String f26550a;

        /* JADX INFO: renamed from: b */
        private String f26551b;

        /* JADX INFO: renamed from: c */
        private String f26552c;

        /* JADX INFO: renamed from: d */
        private long f26553d;

        /* JADX INFO: renamed from: e */
        private String f26554e;

        /* JADX INFO: renamed from: f */
        private int f26555f;

        /* JADX INFO: renamed from: g */
        private List f26556g;

        /* JADX INFO: renamed from: h */
        private int f26557h;

        /* JADX INFO: renamed from: i */
        private String f26558i;

        /* JADX INFO: renamed from: j */
        private String f26559j;

        /* JADX INFO: renamed from: k */
        private String f26560k;

        /* JADX INFO: renamed from: a */
        public a m24699a(List list) {
            this.f26556g = list;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public a m24701b(int i) {
            this.f26555f = i;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m24703c(String str) {
            this.f26560k = str;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public a m24704d(String str) {
            this.f26552c = str;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public a m24705e(String str) {
            this.f26550a = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m24697a(int i) {
            this.f26557h = i;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public a m24702b(String str) {
            this.f26558i = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m24698a(String str) {
            this.f26559j = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C6619u1 m24700a() {
            C6619u1 c6619u1 = new C6619u1();
            c6619u1.f26542d = this.f26553d;
            c6619u1.f26541c = this.f26552c;
            c6619u1.f26543e = this.f26554e;
            c6619u1.f26540b = this.f26551b;
            c6619u1.f26539a = this.f26550a;
            c6619u1.f26544f = this.f26555f;
            c6619u1.f26545g = this.f26556g;
            c6619u1.f26546h = this.f26557h;
            c6619u1.f26547i = this.f26558i;
            c6619u1.f26548j = this.f26559j;
            c6619u1.f26549k = this.f26560k;
            return c6619u1;
        }
    }

    private C6619u1() {
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m24696a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("spaceID", this.f26539a);
            jSONObject.put("spaceParam", this.f26540b);
            jSONObject.put("requestUUID", this.f26541c);
            jSONObject.put("channelReserveTs", this.f26542d);
            jSONObject.put("sdkExtInfo", this.f26543e);
            jSONObject.put("isCache", this.f26544f);
            List list = this.f26545g;
            if (list != null && list.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < this.f26545g.size(); i++) {
                    jSONArray.put(this.f26545g.get(i));
                }
                jSONObject.put("orderList", jSONArray);
            }
            jSONObject.put("interactionType", this.f26546h);
            jSONObject.put("modelVersion", this.f26547i);
            jSONObject.put("blackListVersion", this.f26548j);
            jSONObject.put("oppoInfo", this.f26549k);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }
}
