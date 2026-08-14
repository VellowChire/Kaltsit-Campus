package com.octopus.p1218ad.p1219a;

import com.huawei.hms.adapter.internal.CommonCode;
import com.octopus.p1218ad.model.OctLocation;
import com.octopus.p1218ad.p1219a.C17091g;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.octopus.ad.a.f */
/* JADX INFO: compiled from: CommonInfo.java */
/* JADX INFO: loaded from: classes6.dex */
public final class C17090f {

    /* JADX INFO: renamed from: com.octopus.ad.a.f$a */
    /* JADX INFO: compiled from: CommonInfo.java */
    public static class a {

        /* JADX INFO: renamed from: A */
        private String f62618A;

        /* JADX INFO: renamed from: B */
        private String f62619B;

        /* JADX INFO: renamed from: C */
        private String f62620C;

        /* JADX INFO: renamed from: D */
        private String f62621D;

        /* JADX INFO: renamed from: E */
        private String f62622E;

        /* JADX INFO: renamed from: F */
        private HashSet<String> f62623F;

        /* JADX INFO: renamed from: G */
        private String f62624G;

        /* JADX INFO: renamed from: H */
        private String f62625H;

        /* JADX INFO: renamed from: I */
        private boolean f62626I;

        /* JADX INFO: renamed from: J */
        private String f62627J;

        /* JADX INFO: renamed from: K */
        private String f62628K;

        /* JADX INFO: renamed from: L */
        private String f62629L;

        /* JADX INFO: renamed from: a */
        public boolean f62630a;

        /* JADX INFO: renamed from: b */
        public boolean f62631b;

        /* JADX INFO: renamed from: c */
        public String f62632c;

        /* JADX INFO: renamed from: d */
        public String f62633d;

        /* JADX INFO: renamed from: e */
        public String f62634e;

        /* JADX INFO: renamed from: f */
        public String f62635f;

        /* JADX INFO: renamed from: g */
        public String f62636g;

        /* JADX INFO: renamed from: h */
        public String f62637h;

        /* JADX INFO: renamed from: i */
        private String f62638i;

        /* JADX INFO: renamed from: j */
        private String f62639j;

        /* JADX INFO: renamed from: k */
        private String f62640k;

        /* JADX INFO: renamed from: l */
        private String f62641l;

        /* JADX INFO: renamed from: m */
        private C17091g.e f62642m;

        /* JADX INFO: renamed from: n */
        private C17091g.b f62643n;

        /* JADX INFO: renamed from: o */
        private String f62644o;

        /* JADX INFO: renamed from: p */
        private String f62645p;

        /* JADX INFO: renamed from: q */
        private String f62646q;

        /* JADX INFO: renamed from: r */
        private String f62647r;

        /* JADX INFO: renamed from: s */
        private String f62648s;

        /* JADX INFO: renamed from: t */
        private String f62649t;

        /* JADX INFO: renamed from: u */
        private String f62650u;

        /* JADX INFO: renamed from: v */
        private String f62651v;

        /* JADX INFO: renamed from: w */
        private String f62652w;

        /* JADX INFO: renamed from: x */
        private String f62653x;

        /* JADX INFO: renamed from: y */
        private String f62654y;

        /* JADX INFO: renamed from: z */
        private String f62655z;

        private a() {
        }

        /* JADX INFO: renamed from: a */
        public JSONObject m74020a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("sdkUID", this.f62638i);
                jSONObject.put("imei", this.f62639j);
                jSONObject.put("idfa", this.f62640k);
                jSONObject.put("os", this.f62641l);
                jSONObject.put("platform", this.f62642m);
                jSONObject.put("devType", this.f62643n);
                jSONObject.put("brand", this.f62644o);
                jSONObject.put("model", this.f62645p);
                jSONObject.put("make", this.f62646q);
                jSONObject.put(CommonCode.MapKey.HAS_RESOLUTION, this.f62647r);
                jSONObject.put("screenSize", this.f62648s);
                jSONObject.put("language", this.f62649t);
                jSONObject.put("countryCode", this.f62650u);
                jSONObject.put("density", this.f62651v);
                jSONObject.put("ppi", this.f62652w);
                jSONObject.put("androidID", this.f62653x);
                jSONObject.put(ProtocolConst.KEY_ROOT, this.f62654y);
                jSONObject.put("vpnOpen", this.f62630a);
                jSONObject.put("devMode", this.f62631b);
                jSONObject.put("outOaid", this.f62618A);
                jSONObject.put("oaid", this.f62655z);
                jSONObject.put("hoaid", this.f62620C);
                jSONObject.put("gaid", this.f62619B);
                jSONObject.put("bootMark", this.f62621D);
                jSONObject.put("updateMark", this.f62622E);
                jSONObject.put("ag", this.f62624G);
                jSONObject.put("hms", this.f62625H);
                jSONObject.put("sysVersion", this.f62632c);
                jSONObject.put("appstoreVersion", this.f62633d);
                jSONObject.put("browserVersion", this.f62634e);
                jSONObject.put("visionWindowVersion", this.f62635f);
                jSONObject.put("vivoMiniGameVersion", this.f62636g);
                jSONObject.put("vivoMusicVersion", this.f62637h);
                jSONObject.put("wx_installed", this.f62626I);
                jSONObject.put("physicalMemory", this.f62627J);
                jSONObject.put("harddiskSize", this.f62628K);
                jSONObject.put("appList", this.f62629L);
                return jSONObject;
            } catch (Exception e) {
                C17177f.m74450a("OctopusAd", "An Exception Caught", e);
                return null;
            }
        }

        /* JADX INFO: renamed from: com.octopus.ad.a.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CommonInfo.java */
        public static class C26204a {

            /* JADX INFO: renamed from: A */
            private String f62656A;

            /* JADX INFO: renamed from: B */
            private String f62657B;

            /* JADX INFO: renamed from: C */
            private String f62658C;

            /* JADX INFO: renamed from: D */
            private String f62659D;

            /* JADX INFO: renamed from: E */
            private String f62660E;

            /* JADX INFO: renamed from: F */
            private HashSet<String> f62661F;

            /* JADX INFO: renamed from: G */
            private String f62662G;

            /* JADX INFO: renamed from: H */
            private String f62663H;

            /* JADX INFO: renamed from: I */
            private boolean f62664I;

            /* JADX INFO: renamed from: J */
            private String f62665J;

            /* JADX INFO: renamed from: K */
            private String f62666K;

            /* JADX INFO: renamed from: L */
            private String f62667L;

            /* JADX INFO: renamed from: a */
            public String f62668a;

            /* JADX INFO: renamed from: b */
            public String f62669b;

            /* JADX INFO: renamed from: c */
            public String f62670c;

            /* JADX INFO: renamed from: d */
            public String f62671d;

            /* JADX INFO: renamed from: e */
            public String f62672e;

            /* JADX INFO: renamed from: f */
            public String f62673f;

            /* JADX INFO: renamed from: g */
            private String f62674g;

            /* JADX INFO: renamed from: h */
            private String f62675h;

            /* JADX INFO: renamed from: i */
            private String f62676i;

            /* JADX INFO: renamed from: j */
            private String f62677j;

            /* JADX INFO: renamed from: k */
            private C17091g.e f62678k;

            /* JADX INFO: renamed from: l */
            private C17091g.b f62679l;

            /* JADX INFO: renamed from: m */
            private String f62680m;

            /* JADX INFO: renamed from: n */
            private String f62681n;

            /* JADX INFO: renamed from: o */
            private String f62682o;

            /* JADX INFO: renamed from: p */
            private String f62683p;

            /* JADX INFO: renamed from: q */
            private String f62684q;

            /* JADX INFO: renamed from: r */
            private String f62685r;

            /* JADX INFO: renamed from: s */
            private String f62686s;

            /* JADX INFO: renamed from: t */
            private String f62687t;

            /* JADX INFO: renamed from: u */
            private String f62688u;

            /* JADX INFO: renamed from: v */
            private String f62689v;

            /* JADX INFO: renamed from: w */
            private boolean f62690w;

            /* JADX INFO: renamed from: x */
            private boolean f62691x;

            /* JADX INFO: renamed from: y */
            private String f62692y;

            /* JADX INFO: renamed from: z */
            private String f62693z;

            /* JADX INFO: renamed from: a */
            public C26204a m74029a(String str) {
                this.f62674g = str;
                return this;
            }

            /* JADX INFO: renamed from: b */
            public C26204a m74032b(String str) {
                this.f62675h = str;
                return this;
            }

            /* JADX INFO: renamed from: c */
            public C26204a m74034c(String str) {
                this.f62676i = str;
                return this;
            }

            /* JADX INFO: renamed from: d */
            public C26204a m74036d(String str) {
                this.f62677j = str;
                return this;
            }

            /* JADX INFO: renamed from: a */
            public C26204a m74028a(C17091g.e eVar) {
                this.f62678k = eVar;
                return this;
            }

            /* JADX INFO: renamed from: a */
            public C26204a m74027a(C17091g.b bVar) {
                this.f62679l = bVar;
                return this;
            }

            /* JADX INFO: renamed from: e */
            public C26204a m74037e(String str) {
                this.f62680m = str;
                return this;
            }

            /* JADX INFO: renamed from: f */
            public C26204a m74038f(String str) {
                this.f62681n = str;
                return this;
            }

            /* JADX INFO: renamed from: g */
            public C26204a m74039g(String str) {
                this.f62682o = str;
                return this;
            }

            /* JADX INFO: renamed from: h */
            public C26204a m74040h(String str) {
                this.f62683p = str;
                return this;
            }

            /* JADX INFO: renamed from: i */
            public C26204a m74041i(String str) {
                this.f62684q = str;
                return this;
            }

            /* JADX INFO: renamed from: j */
            public C26204a m74042j(String str) {
                this.f62685r = str;
                return this;
            }

            /* JADX INFO: renamed from: k */
            public C26204a m74043k(String str) {
                this.f62686s = str;
                return this;
            }

            /* JADX INFO: renamed from: l */
            public C26204a m74044l(String str) {
                this.f62687t = str;
                return this;
            }

            /* JADX INFO: renamed from: m */
            public C26204a m74045m(String str) {
                this.f62688u = str;
                return this;
            }

            /* JADX INFO: renamed from: n */
            public C26204a m74046n(String str) {
                this.f62689v = str;
                return this;
            }

            /* JADX INFO: renamed from: o */
            public C26204a m74047o(String str) {
                this.f62692y = str;
                return this;
            }

            /* JADX INFO: renamed from: p */
            public C26204a m74048p(String str) {
                this.f62693z = str;
                return this;
            }

            /* JADX INFO: renamed from: q */
            public C26204a m74049q(String str) {
                this.f62656A = str;
                return this;
            }

            /* JADX INFO: renamed from: r */
            public C26204a m74050r(String str) {
                this.f62657B = str;
                return this;
            }

            /* JADX INFO: renamed from: s */
            public C26204a m74051s(String str) {
                this.f62658C = str;
                return this;
            }

            /* JADX INFO: renamed from: t */
            public C26204a m74052t(String str) {
                this.f62659D = str;
                return this;
            }

            /* JADX INFO: renamed from: u */
            public C26204a m74053u(String str) {
                this.f62660E = str;
                return this;
            }

            /* JADX INFO: renamed from: v */
            public C26204a m74054v(String str) {
                this.f62662G = str;
                return this;
            }

            /* JADX INFO: renamed from: w */
            public C26204a m74055w(String str) {
                this.f62663H = str;
                return this;
            }

            /* JADX INFO: renamed from: x */
            public C26204a m74056x(String str) {
                this.f62668a = str;
                return this;
            }

            /* JADX INFO: renamed from: y */
            public C26204a m74057y(String str) {
                this.f62669b = str;
                return this;
            }

            /* JADX INFO: renamed from: z */
            public C26204a m74058z(String str) {
                this.f62670c = str;
                return this;
            }

            /* JADX INFO: renamed from: A */
            public C26204a m74021A(String str) {
                this.f62671d = str;
                return this;
            }

            /* JADX INFO: renamed from: B */
            public C26204a m74022B(String str) {
                this.f62672e = str;
                return this;
            }

            /* JADX INFO: renamed from: C */
            public C26204a m74023C(String str) {
                this.f62673f = str;
                return this;
            }

            /* JADX INFO: renamed from: a */
            public C26204a m74030a(boolean z) {
                this.f62664I = z;
                return this;
            }

            /* JADX INFO: renamed from: D */
            public C26204a m74024D(String str) {
                this.f62665J = str;
                return this;
            }

            /* JADX INFO: renamed from: E */
            public C26204a m74025E(String str) {
                this.f62666K = str;
                return this;
            }

            /* JADX INFO: renamed from: F */
            public C26204a m74026F(String str) {
                this.f62667L = str;
                return this;
            }

            /* JADX INFO: renamed from: b */
            public C26204a m74033b(boolean z) {
                this.f62690w = z;
                return this;
            }

            /* JADX INFO: renamed from: c */
            public C26204a m74035c(boolean z) {
                this.f62691x = z;
                return this;
            }

            /* JADX INFO: renamed from: a */
            public a m74031a() {
                a aVar = new a();
                aVar.f62643n = this.f62679l;
                aVar.f62642m = this.f62678k;
                aVar.f62653x = this.f62689v;
                aVar.f62654y = this.f62692y;
                aVar.f62630a = this.f62690w;
                aVar.f62631b = this.f62691x;
                aVar.f62649t = this.f62685r;
                aVar.f62650u = this.f62686s;
                aVar.f62651v = this.f62687t;
                aVar.f62652w = this.f62688u;
                aVar.f62645p = this.f62681n;
                aVar.f62646q = this.f62682o;
                aVar.f62639j = this.f62675h;
                aVar.f62647r = this.f62683p;
                aVar.f62648s = this.f62684q;
                aVar.f62641l = this.f62677j;
                aVar.f62638i = this.f62674g;
                aVar.f62618A = this.f62656A;
                aVar.f62655z = this.f62693z;
                aVar.f62620C = this.f62658C;
                aVar.f62619B = this.f62657B;
                aVar.f62640k = this.f62676i;
                aVar.f62644o = this.f62680m;
                aVar.f62623F = this.f62661F;
                aVar.f62621D = this.f62659D;
                aVar.f62622E = this.f62660E;
                aVar.f62624G = this.f62662G;
                aVar.f62625H = this.f62663H;
                aVar.f62632c = this.f62668a;
                aVar.f62633d = this.f62669b;
                aVar.f62634e = this.f62670c;
                aVar.f62635f = this.f62671d;
                aVar.f62636g = this.f62672e;
                aVar.f62637h = this.f62673f;
                aVar.f62626I = this.f62664I;
                aVar.f62627J = this.f62665J;
                aVar.f62628K = this.f62666K;
                aVar.f62629L = this.f62667L;
                return aVar;
            }
        }
    }

    /* JADX INFO: renamed from: com.octopus.ad.a.f$c */
    /* JADX INFO: compiled from: CommonInfo.java */
    public static class c {

        /* JADX INFO: renamed from: a */
        private C17091g.d f62695a;

        /* JADX INFO: renamed from: b */
        private C17091g.c f62696b;

        private c() {
        }

        /* JADX INFO: renamed from: a */
        public JSONObject m74063a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("net", this.f62695a);
                jSONObject.put("isp", this.f62696b);
                return jSONObject;
            } catch (Exception e) {
                C17177f.m74450a("OctopusAd", "An Exception Caught", e);
                return null;
            }
        }

        /* JADX INFO: renamed from: com.octopus.ad.a.f$c$a */
        /* JADX INFO: compiled from: CommonInfo.java */
        public static final class a {

            /* JADX INFO: renamed from: a */
            private C17091g.d f62697a;

            /* JADX INFO: renamed from: b */
            private C17091g.c f62698b;

            /* JADX INFO: renamed from: a */
            public a m74065a(C17091g.d dVar) {
                this.f62697a = dVar;
                return this;
            }

            /* JADX INFO: renamed from: a */
            public a m74064a(C17091g.c cVar) {
                this.f62698b = cVar;
                return this;
            }

            /* JADX INFO: renamed from: a */
            public c m74066a() {
                c cVar = new c();
                cVar.f62695a = this.f62697a;
                cVar.f62696b = this.f62698b;
                return cVar;
            }
        }
    }

    /* JADX INFO: renamed from: com.octopus.ad.a.f$b */
    /* JADX INFO: compiled from: CommonInfo.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        private OctLocation f62694a;

        /* JADX INFO: renamed from: a */
        public void m74060a(OctLocation octLocation) {
            this.f62694a = octLocation;
        }

        /* JADX INFO: renamed from: a */
        public JSONObject m74059a() {
            try {
                if (this.f62694a == null) {
                    return null;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("longitude", this.f62694a.getLongitude());
                jSONObject.put("latitude", this.f62694a.getLatitude());
                jSONObject.put("type", this.f62694a.getType());
                jSONObject.put("time", this.f62694a.getTime());
                return jSONObject;
            } catch (Exception e) {
                C17177f.m74450a("OctopusAd", "An Exception Caught", e);
                return null;
            }
        }
    }
}
