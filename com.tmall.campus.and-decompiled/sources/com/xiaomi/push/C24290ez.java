package com.xiaomi.push;

import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.service.C24462aw;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: renamed from: com.xiaomi.push.ez */
/* JADX INFO: loaded from: classes8.dex */
public class C24290ez {
    /* JADX WARN: Type inference failed for: r0v0, types: [com.xiaomi.push.du$c, com.xiaomi.push.e] */
    /* JADX INFO: renamed from: a */
    public static void m84812a(C24462aw.b bVar, String str, AbstractC24303fl abstractC24303fl) {
        String strM84189a;
        ?? r0 = new AbstractC24266e() { // from class: com.xiaomi.push.du$c

            /* JADX INFO: renamed from: a */
            public boolean f76377a;

            /* JADX INFO: renamed from: b */
            public boolean f76379b;

            /* JADX INFO: renamed from: c */
            public boolean f76381c;

            /* JADX INFO: renamed from: d */
            public boolean f76383d;

            /* JADX INFO: renamed from: e */
            public boolean f76385e;

            /* JADX INFO: renamed from: f */
            public boolean f76387f;

            /* JADX INFO: renamed from: a */
            public String f76376a = "";

            /* JADX INFO: renamed from: b */
            public String f76378b = "";

            /* JADX INFO: renamed from: c */
            public String f76380c = "";

            /* JADX INFO: renamed from: d */
            public String f76382d = "";

            /* JADX INFO: renamed from: e */
            public String f76384e = "";

            /* JADX INFO: renamed from: f */
            public String f76386f = "";

            /* JADX INFO: renamed from: a */
            public int f76375a = -1;

            @Override // com.xiaomi.push.AbstractC24266e
            /* JADX INFO: renamed from: a */
            public int mo84462a() {
                if (this.f76375a < 0) {
                    mo84470b();
                }
                return this.f76375a;
            }

            @Override // com.xiaomi.push.AbstractC24266e
            /* JADX INFO: renamed from: a */
            public du$c mo84464a(C24190b c24190b) throws C24241d {
                while (true) {
                    int iM84110a = c24190b.m84110a();
                    if (iM84110a == 0) {
                        return this;
                    }
                    if (iM84110a == 10) {
                        m84528a(c24190b.m84114a());
                    } else if (iM84110a == 18) {
                        m84531b(c24190b.m84114a());
                    } else if (iM84110a == 26) {
                        m84534c(c24190b.m84114a());
                    } else if (iM84110a == 34) {
                        m84537d(c24190b.m84114a());
                    } else if (iM84110a == 42) {
                        m84540e(c24190b.m84114a());
                    } else if (iM84110a == 50) {
                        m84543f(c24190b.m84114a());
                    } else if (!m84674a(c24190b, iM84110a)) {
                        return this;
                    }
                }
            }

            /* JADX INFO: renamed from: a */
            public du$c m84528a(String str2) {
                this.f76377a = true;
                this.f76376a = str2;
                return this;
            }

            /* JADX INFO: renamed from: a */
            public String m84529a() {
                return this.f76376a;
            }

            @Override // com.xiaomi.push.AbstractC24266e
            /* JADX INFO: renamed from: a */
            public void mo84468a(C24217c c24217c) throws IOException {
                if (m84530a()) {
                    c24217c.m84265a(1, m84529a());
                }
                if (m84533b()) {
                    c24217c.m84265a(2, m84532b());
                }
                if (m84536c()) {
                    c24217c.m84265a(3, m84535c());
                }
                if (m84539d()) {
                    c24217c.m84265a(4, m84538d());
                }
                if (m84542e()) {
                    c24217c.m84265a(5, m84541e());
                }
                if (m84545f()) {
                    c24217c.m84265a(6, m84544f());
                }
            }

            /* JADX INFO: renamed from: a */
            public boolean m84530a() {
                return this.f76377a;
            }

            @Override // com.xiaomi.push.AbstractC24266e
            /* JADX INFO: renamed from: b */
            public int mo84470b() {
                int iM84240a = m84530a() ? C24217c.m84240a(1, m84529a()) : 0;
                if (m84533b()) {
                    iM84240a += C24217c.m84240a(2, m84532b());
                }
                if (m84536c()) {
                    iM84240a += C24217c.m84240a(3, m84535c());
                }
                if (m84539d()) {
                    iM84240a += C24217c.m84240a(4, m84538d());
                }
                if (m84542e()) {
                    iM84240a += C24217c.m84240a(5, m84541e());
                }
                if (m84545f()) {
                    iM84240a += C24217c.m84240a(6, m84544f());
                }
                this.f76375a = iM84240a;
                return iM84240a;
            }

            /* JADX INFO: renamed from: b */
            public du$c m84531b(String str2) {
                this.f76379b = true;
                this.f76378b = str2;
                return this;
            }

            /* JADX INFO: renamed from: b */
            public String m84532b() {
                return this.f76378b;
            }

            /* JADX INFO: renamed from: b */
            public boolean m84533b() {
                return this.f76379b;
            }

            /* JADX INFO: renamed from: c */
            public du$c m84534c(String str2) {
                this.f76381c = true;
                this.f76380c = str2;
                return this;
            }

            /* JADX INFO: renamed from: c */
            public String m84535c() {
                return this.f76380c;
            }

            /* JADX INFO: renamed from: c */
            public boolean m84536c() {
                return this.f76381c;
            }

            /* JADX INFO: renamed from: d */
            public du$c m84537d(String str2) {
                this.f76383d = true;
                this.f76382d = str2;
                return this;
            }

            /* JADX INFO: renamed from: d */
            public String m84538d() {
                return this.f76382d;
            }

            /* JADX INFO: renamed from: d */
            public boolean m84539d() {
                return this.f76383d;
            }

            /* JADX INFO: renamed from: e */
            public du$c m84540e(String str2) {
                this.f76385e = true;
                this.f76384e = str2;
                return this;
            }

            /* JADX INFO: renamed from: e */
            public String m84541e() {
                return this.f76384e;
            }

            /* JADX INFO: renamed from: e */
            public boolean m84542e() {
                return this.f76385e;
            }

            /* JADX INFO: renamed from: f */
            public du$c m84543f(String str2) {
                this.f76387f = true;
                this.f76386f = str2;
                return this;
            }

            /* JADX INFO: renamed from: f */
            public String m84544f() {
                return this.f76386f;
            }

            /* JADX INFO: renamed from: f */
            public boolean m84545f() {
                return this.f76387f;
            }
        };
        if (!TextUtils.isEmpty(bVar.f77959c)) {
            r0.m84528a(bVar.f77959c);
        }
        if (!TextUtils.isEmpty(bVar.f77961e)) {
            r0.m84537d(bVar.f77961e);
        }
        if (!TextUtils.isEmpty(bVar.f77962f)) {
            r0.m84540e(bVar.f77962f);
        }
        r0.m84531b(bVar.f77955a ? "1" : "0");
        if (TextUtils.isEmpty(bVar.f77960d)) {
            r0.m84534c("XIAOMI-SASL");
        } else {
            r0.m84534c(bVar.f77960d);
        }
        C24292fa c24292fa = new C24292fa();
        c24292fa.m84838c(bVar.f77957b);
        c24292fa.m84824a(Integer.parseInt(bVar.f77963g));
        c24292fa.m84835b(bVar.f77953a);
        c24292fa.m84827a("BIND", (String) null);
        c24292fa.m84826a(c24292fa.m84839e());
        AbstractC24090b.m83710a("[Slim]: bind id=" + c24292fa.m84839e());
        HashMap map = new HashMap();
        map.put("challenge", str);
        map.put("token", bVar.f77959c);
        map.put("chid", bVar.f77963g);
        map.put("from", bVar.f77957b);
        map.put("id", c24292fa.m84839e());
        map.put("to", "xiaomi.com");
        if (bVar.f77955a) {
            map.put("kick", "1");
        } else {
            map.put("kick", "0");
        }
        if (TextUtils.isEmpty(bVar.f77961e)) {
            map.put("client_attrs", "");
        } else {
            map.put("client_attrs", bVar.f77961e);
        }
        if (TextUtils.isEmpty(bVar.f77962f)) {
            map.put("cloud_attrs", "");
        } else {
            map.put("cloud_attrs", bVar.f77962f);
        }
        if (bVar.f77960d.equals("XIAOMI-PASS") || bVar.f77960d.equals("XMPUSH-PASS")) {
            strM84189a = C24202bl.m84189a(bVar.f77960d, null, map, bVar.f77964h);
        } else {
            bVar.f77960d.equals("XIAOMI-SASL");
            strM84189a = null;
        }
        r0.m84543f(strM84189a);
        c24292fa.m84829a(r0.m84675a(), (String) null);
        abstractC24303fl.mo84877b(c24292fa);
    }

    /* JADX INFO: renamed from: a */
    public static void m84813a(String str, String str2, AbstractC24303fl abstractC24303fl) {
        C24292fa c24292fa = new C24292fa();
        c24292fa.m84838c(str2);
        c24292fa.m84824a(Integer.parseInt(str));
        c24292fa.m84827a("UBND", (String) null);
        abstractC24303fl.mo84877b(c24292fa);
    }
}
