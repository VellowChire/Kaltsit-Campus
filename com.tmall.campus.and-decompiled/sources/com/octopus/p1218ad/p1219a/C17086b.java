package com.octopus.p1218ad.p1219a;

import com.octopus.p1218ad.Octopus;
import com.octopus.p1218ad.internal.C17306q;
import com.octopus.p1218ad.model.ShakeValue;
import com.octopus.p1218ad.model.UserProfile;
import com.octopus.p1218ad.p1219a.C17090f;
import com.octopus.p1218ad.p1219a.C17091g;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.octopus.ad.a.b */
/* JADX INFO: compiled from: AdRequest.java */
/* JADX INFO: loaded from: classes6.dex */
public final class C17086b {

    /* JADX INFO: renamed from: com.octopus.ad.a.b$b */
    /* JADX INFO: compiled from: AdRequest.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        private String f62318a;

        /* JADX INFO: renamed from: b */
        private String f62319b;

        /* JADX INFO: renamed from: c */
        private String f62320c;

        /* JADX INFO: renamed from: d */
        private C17091g.i f62321d;

        /* JADX INFO: renamed from: e */
        private C17091g.g f62322e;

        /* JADX INFO: renamed from: f */
        private long f62323f;

        /* JADX INFO: renamed from: g */
        private String f62324g;

        /* JADX INFO: renamed from: h */
        private String f62325h;

        /* JADX INFO: renamed from: i */
        private String f62326i;

        /* JADX INFO: renamed from: j */
        private String f62327j;

        /* JADX INFO: renamed from: k */
        private String f62328k;

        /* JADX INFO: renamed from: l */
        private int f62329l;

        /* JADX INFO: renamed from: m */
        private long f62330m;

        /* JADX INFO: renamed from: n */
        private long f62331n;

        /* JADX INFO: renamed from: o */
        private boolean f62332o;

        /* JADX INFO: renamed from: p */
        private ShakeValue f62333p;

        /* JADX INFO: renamed from: q */
        private C17090f.a f62334q;

        /* JADX INFO: renamed from: r */
        private C17090f.c f62335r;

        /* JADX INFO: renamed from: s */
        private C17090f.b f62336s;

        /* JADX INFO: renamed from: t */
        private ArrayList<a> f62337t;

        private b() {
        }

        /* JADX INFO: renamed from: a */
        private String m73490a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("version", this.f62318a);
                jSONObject.put("soVersion", this.f62319b);
                jSONObject.put("groupVersion", this.f62320c);
                jSONObject.put("srcType", this.f62321d);
                jSONObject.put("reqType", this.f62322e);
                jSONObject.put("timeStamp", this.f62323f);
                jSONObject.put("appid", this.f62324g);
                jSONObject.put("reqid", this.f62325h);
                jSONObject.put("retryReq", this.f62329l);
                jSONObject.put("appVersion", this.f62326i);
                jSONObject.put("appName", this.f62327j);
                jSONObject.put("packageName", this.f62328k);
                jSONObject.put("appInstallTime", this.f62330m);
                jSONObject.put("appUpdateTime", this.f62331n);
                jSONObject.put("isCanShake", this.f62332o ? 1 : 0);
                if (this.f62333p != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("acceleration", this.f62333p.getAcceleration());
                    jSONObject2.put("angle", this.f62333p.getAngle());
                    jSONObject2.put("time", this.f62333p.getTime());
                    jSONObject.put("shakeValue", jSONObject2);
                }
                UserProfile userProfile = Octopus.getUserProfile();
                if (userProfile != null) {
                    jSONObject.put("userProfile", userProfile.toJson());
                }
                C17090f.a aVar = this.f62334q;
                if (aVar != null) {
                    jSONObject.put("devInfo", aVar.m74020a());
                }
                C17090f.c cVar = this.f62335r;
                if (cVar != null) {
                    jSONObject.put("envInfo", cVar.m74063a());
                }
                C17090f.b bVar = this.f62336s;
                if (bVar != null) {
                    jSONObject.put("locInfo", bVar.m74059a());
                }
                ArrayList<a> arrayList = this.f62337t;
                if (arrayList != null && !arrayList.isEmpty()) {
                    JSONArray jSONArray = new JSONArray();
                    for (int i = 0; i < this.f62337t.size(); i++) {
                        jSONArray.put(this.f62337t.get(i).m73477a());
                    }
                    jSONObject.put("adReqInfo", jSONArray);
                }
                return jSONObject.toString();
            } catch (Exception e) {
                C17177f.m74450a("OctopusAd", "An Exception Caught", e);
                return null;
            }
        }

        public String toString() {
            return m73490a();
        }

        /* JADX INFO: renamed from: com.octopus.ad.a.b$b$a */
        /* JADX INFO: compiled from: AdRequest.java */
        public static final class a {

            /* JADX INFO: renamed from: a */
            private String f62338a;

            /* JADX INFO: renamed from: b */
            private String f62339b;

            /* JADX INFO: renamed from: c */
            private String f62340c;

            /* JADX INFO: renamed from: d */
            private C17091g.i f62341d;

            /* JADX INFO: renamed from: e */
            private C17091g.g f62342e;

            /* JADX INFO: renamed from: f */
            private long f62343f;

            /* JADX INFO: renamed from: g */
            private String f62344g;

            /* JADX INFO: renamed from: h */
            private String f62345h;

            /* JADX INFO: renamed from: i */
            private String f62346i;

            /* JADX INFO: renamed from: j */
            private String f62347j;

            /* JADX INFO: renamed from: k */
            private String f62348k;

            /* JADX INFO: renamed from: l */
            private int f62349l;

            /* JADX INFO: renamed from: m */
            private long f62350m;

            /* JADX INFO: renamed from: n */
            private long f62351n;

            /* JADX INFO: renamed from: p */
            private ShakeValue f62353p;

            /* JADX INFO: renamed from: q */
            private C17090f.a f62354q;

            /* JADX INFO: renamed from: r */
            private C17090f.c f62355r;

            /* JADX INFO: renamed from: s */
            private C17090f.b f62356s;

            /* JADX INFO: renamed from: o */
            private boolean f62352o = true;

            /* JADX INFO: renamed from: t */
            private ArrayList<a> f62357t = new ArrayList<>();

            /* JADX INFO: renamed from: a */
            public a m73511a(String str) {
                this.f62338a = str;
                return this;
            }

            /* JADX INFO: renamed from: b */
            public a m73516b(String str) {
                this.f62339b = str;
                return this;
            }

            /* JADX INFO: renamed from: c */
            public a m73518c(String str) {
                this.f62340c = str;
                return this;
            }

            /* JADX INFO: renamed from: a */
            public a m73509a(C17091g.i iVar) {
                this.f62341d = iVar;
                return this;
            }

            /* JADX INFO: renamed from: a */
            public a m73508a(C17091g.g gVar) {
                this.f62342e = gVar;
                return this;
            }

            /* JADX INFO: renamed from: a */
            public a m73504a(long j) {
                this.f62343f = j;
                return this;
            }

            /* JADX INFO: renamed from: d */
            public a m73519d(String str) {
                this.f62344g = str;
                return this;
            }

            /* JADX INFO: renamed from: e */
            public a m73520e(String str) {
                this.f62345h = str;
                return this;
            }

            /* JADX INFO: renamed from: a */
            public a m73503a(int i) {
                this.f62349l = i;
                return this;
            }

            /* JADX INFO: renamed from: f */
            public a m73521f(String str) {
                this.f62346i = str;
                return this;
            }

            /* JADX INFO: renamed from: g */
            public a m73522g(String str) {
                this.f62347j = str;
                return this;
            }

            /* JADX INFO: renamed from: h */
            public a m73523h(String str) {
                this.f62348k = str;
                return this;
            }

            /* JADX INFO: renamed from: b */
            public a m73515b(long j) {
                this.f62350m = j;
                return this;
            }

            /* JADX INFO: renamed from: c */
            public a m73517c(long j) {
                this.f62351n = j;
                return this;
            }

            /* JADX INFO: renamed from: a */
            public a m73512a(boolean z) {
                this.f62352o = z;
                return this;
            }

            /* JADX INFO: renamed from: a */
            public a m73510a(ShakeValue shakeValue) {
                this.f62353p = shakeValue;
                return this;
            }

            /* JADX INFO: renamed from: a */
            public a m73505a(C17090f.a aVar) {
                this.f62354q = aVar;
                return this;
            }

            /* JADX INFO: renamed from: a */
            public a m73507a(C17090f.c cVar) {
                this.f62355r = cVar;
                return this;
            }

            /* JADX INFO: renamed from: a */
            public a m73506a(C17090f.b bVar) {
                this.f62356s = bVar;
                return this;
            }

            /* JADX INFO: renamed from: a */
            public b m73513a() {
                b bVar = new b();
                bVar.f62324g = this.f62344g;
                bVar.f62325h = this.f62345h;
                bVar.f62329l = this.f62349l;
                bVar.f62334q = this.f62354q;
                bVar.f62322e = this.f62342e;
                bVar.f62330m = this.f62350m;
                bVar.f62321d = this.f62341d;
                bVar.f62323f = this.f62343f;
                bVar.f62327j = this.f62347j;
                bVar.f62328k = this.f62348k;
                bVar.f62331n = this.f62351n;
                bVar.f62332o = this.f62352o;
                bVar.f62333p = this.f62353p;
                bVar.f62335r = this.f62355r;
                bVar.f62336s = this.f62356s;
                bVar.f62337t = this.f62357t;
                bVar.f62326i = this.f62346i;
                bVar.f62318a = this.f62338a;
                bVar.f62319b = this.f62339b;
                bVar.f62320c = this.f62340c;
                return bVar;
            }

            /* JADX INFO: renamed from: a */
            public void m73514a(a aVar) {
                this.f62357t.add(aVar);
            }
        }
    }

    /* JADX INFO: renamed from: com.octopus.ad.a.b$a */
    /* JADX INFO: compiled from: AdRequest.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        private String f62308a;

        /* JADX INFO: renamed from: b */
        private String f62309b;

        /* JADX INFO: renamed from: c */
        private String f62310c;

        /* JADX INFO: renamed from: d */
        private long f62311d;

        /* JADX INFO: renamed from: e */
        private String f62312e;

        /* JADX INFO: renamed from: a */
        public JSONObject m73477a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("slotId", this.f62308a);
                jSONObject.put("spaceParam", this.f62309b);
                jSONObject.put("requestUUID", this.f62310c);
                jSONObject.put("channelReserveTs", this.f62311d);
                jSONObject.put("sdkExtInfo", this.f62312e);
                jSONObject.put("ssl", C17306q.m75560a().f64252g);
                jSONObject.put("ipv6", C17306q.m75560a().f64253h);
                return jSONObject;
            } catch (Exception e) {
                C17177f.m74450a("OctopusAd", "An Exception Caught", e);
                return null;
            }
        }

        private a() {
        }

        /* JADX INFO: renamed from: com.octopus.ad.a.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AdRequest.java */
        public static final class C26202a {

            /* JADX INFO: renamed from: a */
            private String f62313a;

            /* JADX INFO: renamed from: b */
            private String f62314b;

            /* JADX INFO: renamed from: c */
            private String f62315c;

            /* JADX INFO: renamed from: d */
            private long f62316d;

            /* JADX INFO: renamed from: e */
            private String f62317e;

            /* JADX INFO: renamed from: a */
            public C26202a m73478a(String str) {
                this.f62313a = str;
                return this;
            }

            /* JADX INFO: renamed from: b */
            public C26202a m73480b(String str) {
                this.f62314b = str;
                return this;
            }

            /* JADX INFO: renamed from: c */
            public C26202a m73481c(String str) {
                this.f62315c = str;
                return this;
            }

            /* JADX INFO: renamed from: a */
            public a m73479a() {
                a aVar = new a();
                aVar.f62311d = this.f62316d;
                aVar.f62310c = this.f62315c;
                aVar.f62312e = this.f62317e;
                aVar.f62309b = this.f62314b;
                aVar.f62308a = this.f62313a;
                return aVar;
            }
        }
    }
}
