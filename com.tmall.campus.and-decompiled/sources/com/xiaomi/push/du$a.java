package com.xiaomi.push;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public final class du$a extends AbstractC24266e {

    /* JADX INFO: renamed from: a */
    public boolean f76346a;

    /* JADX INFO: renamed from: b */
    public boolean f76349b;

    /* JADX INFO: renamed from: c */
    public boolean f76352c;

    /* JADX INFO: renamed from: d */
    public boolean f76355d;

    /* JADX INFO: renamed from: e */
    public boolean f76358e;

    /* JADX INFO: renamed from: f */
    public boolean f76360f;

    /* JADX INFO: renamed from: g */
    public boolean f76361g;

    /* JADX INFO: renamed from: h */
    public boolean f76362h;

    /* JADX INFO: renamed from: i */
    public boolean f76363i;

    /* JADX INFO: renamed from: j */
    public boolean f76364j;

    /* JADX INFO: renamed from: k */
    public boolean f76365k;

    /* JADX INFO: renamed from: a */
    public int f76343a = 0;

    /* JADX INFO: renamed from: a */
    public long f76344a = 0;

    /* JADX INFO: renamed from: a */
    public String f76345a = "";

    /* JADX INFO: renamed from: b */
    public String f76348b = "";

    /* JADX INFO: renamed from: c */
    public String f76351c = "";

    /* JADX INFO: renamed from: d */
    public String f76354d = "";

    /* JADX INFO: renamed from: e */
    public String f76357e = "";

    /* JADX INFO: renamed from: b */
    public int f76347b = 1;

    /* JADX INFO: renamed from: c */
    public int f76350c = 0;

    /* JADX INFO: renamed from: d */
    public int f76353d = 0;

    /* JADX INFO: renamed from: f */
    public String f76359f = "";

    /* JADX INFO: renamed from: e */
    public int f76356e = -1;

    @Override // com.xiaomi.push.AbstractC24266e
    /* JADX INFO: renamed from: a */
    public int mo84462a() {
        if (this.f76356e < 0) {
            mo84470b();
        }
        return this.f76356e;
    }

    /* JADX INFO: renamed from: a */
    public long m84481a() {
        return this.f76344a;
    }

    /* JADX INFO: renamed from: a */
    public du$a m84482a() {
        this.f76360f = false;
        this.f76354d = "";
        return this;
    }

    /* JADX INFO: renamed from: a */
    public du$a m84483a(int i) {
        this.f76346a = true;
        this.f76343a = i;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public du$a m84484a(long j) {
        this.f76349b = true;
        this.f76344a = j;
        return this;
    }

    @Override // com.xiaomi.push.AbstractC24266e
    /* JADX INFO: renamed from: a */
    public du$a mo84464a(C24190b c24190b) throws C24241d {
        while (true) {
            int iM84110a = c24190b.m84110a();
            switch (iM84110a) {
                case 0:
                    return this;
                case 8:
                    m84483a(c24190b.m84122b());
                    break;
                case 16:
                    m84484a(c24190b.m84123b());
                    break;
                case 26:
                    m84485a(c24190b.m84114a());
                    break;
                case 34:
                    m84489b(c24190b.m84114a());
                    break;
                case 42:
                    m84494c(c24190b.m84114a());
                    break;
                case 50:
                    m84499d(c24190b.m84114a());
                    break;
                case 58:
                    m84503e(c24190b.m84114a());
                    break;
                case 64:
                    m84488b(c24190b.m84122b());
                    break;
                case 72:
                    m84493c(c24190b.m84122b());
                    break;
                case 80:
                    m84498d(c24190b.m84122b());
                    break;
                case 90:
                    m84507f(c24190b.m84114a());
                    break;
                default:
                    if (!m84674a(c24190b, iM84110a)) {
                        return this;
                    }
                    break;
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public du$a m84485a(String str) {
        this.f76352c = true;
        this.f76345a = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public String m84486a() {
        return this.f76345a;
    }

    @Override // com.xiaomi.push.AbstractC24266e
    /* JADX INFO: renamed from: a */
    public void mo84468a(C24217c c24217c) throws IOException {
        if (m84487a()) {
            c24217c.m84261a(1, m84492c());
        }
        if (m84491b()) {
            c24217c.m84277b(2, m84481a());
        }
        if (m84496c()) {
            c24217c.m84265a(3, m84486a());
        }
        if (m84501d()) {
            c24217c.m84265a(4, m84490b());
        }
        if (m84505e()) {
            c24217c.m84265a(5, m84495c());
        }
        if (m84509f()) {
            c24217c.m84265a(6, m84500d());
        }
        if (m84510g()) {
            c24217c.m84265a(7, m84504e());
        }
        if (m84511h()) {
            c24217c.m84261a(8, m84497d());
        }
        if (m84512i()) {
            c24217c.m84261a(9, m84502e());
        }
        if (m84513j()) {
            c24217c.m84261a(10, m84506f());
        }
        if (m84514k()) {
            c24217c.m84265a(11, m84508f());
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m84487a() {
        return this.f76346a;
    }

    @Override // com.xiaomi.push.AbstractC24266e
    /* JADX INFO: renamed from: b */
    public int mo84470b() {
        int iM84236a = m84487a() ? C24217c.m84236a(1, m84492c()) : 0;
        if (m84491b()) {
            iM84236a += C24217c.m84252b(2, m84481a());
        }
        if (m84496c()) {
            iM84236a += C24217c.m84240a(3, m84486a());
        }
        if (m84501d()) {
            iM84236a += C24217c.m84240a(4, m84490b());
        }
        if (m84505e()) {
            iM84236a += C24217c.m84240a(5, m84495c());
        }
        if (m84509f()) {
            iM84236a += C24217c.m84240a(6, m84500d());
        }
        if (m84510g()) {
            iM84236a += C24217c.m84240a(7, m84504e());
        }
        if (m84511h()) {
            iM84236a += C24217c.m84236a(8, m84497d());
        }
        if (m84512i()) {
            iM84236a += C24217c.m84236a(9, m84502e());
        }
        if (m84513j()) {
            iM84236a += C24217c.m84236a(10, m84506f());
        }
        if (m84514k()) {
            iM84236a += C24217c.m84240a(11, m84508f());
        }
        this.f76356e = iM84236a;
        return iM84236a;
    }

    /* JADX INFO: renamed from: b */
    public du$a m84488b(int i) {
        this.f76362h = true;
        this.f76347b = i;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public du$a m84489b(String str) {
        this.f76355d = true;
        this.f76348b = str;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public String m84490b() {
        return this.f76348b;
    }

    /* JADX INFO: renamed from: b */
    public boolean m84491b() {
        return this.f76349b;
    }

    /* JADX INFO: renamed from: c */
    public int m84492c() {
        return this.f76343a;
    }

    /* JADX INFO: renamed from: c */
    public du$a m84493c(int i) {
        this.f76363i = true;
        this.f76350c = i;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public du$a m84494c(String str) {
        this.f76358e = true;
        this.f76351c = str;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public String m84495c() {
        return this.f76351c;
    }

    /* JADX INFO: renamed from: c */
    public boolean m84496c() {
        return this.f76352c;
    }

    /* JADX INFO: renamed from: d */
    public int m84497d() {
        return this.f76347b;
    }

    /* JADX INFO: renamed from: d */
    public du$a m84498d(int i) {
        this.f76364j = true;
        this.f76353d = i;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public du$a m84499d(String str) {
        this.f76360f = true;
        this.f76354d = str;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public String m84500d() {
        return this.f76354d;
    }

    /* JADX INFO: renamed from: d */
    public boolean m84501d() {
        return this.f76355d;
    }

    /* JADX INFO: renamed from: e */
    public int m84502e() {
        return this.f76350c;
    }

    /* JADX INFO: renamed from: e */
    public du$a m84503e(String str) {
        this.f76361g = true;
        this.f76357e = str;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public String m84504e() {
        return this.f76357e;
    }

    /* JADX INFO: renamed from: e */
    public boolean m84505e() {
        return this.f76358e;
    }

    /* JADX INFO: renamed from: f */
    public int m84506f() {
        return this.f76353d;
    }

    /* JADX INFO: renamed from: f */
    public du$a m84507f(String str) {
        this.f76365k = true;
        this.f76359f = str;
        return this;
    }

    /* JADX INFO: renamed from: f */
    public String m84508f() {
        return this.f76359f;
    }

    /* JADX INFO: renamed from: f */
    public boolean m84509f() {
        return this.f76360f;
    }

    /* JADX INFO: renamed from: g */
    public boolean m84510g() {
        return this.f76361g;
    }

    /* JADX INFO: renamed from: h */
    public boolean m84511h() {
        return this.f76362h;
    }

    /* JADX INFO: renamed from: i */
    public boolean m84512i() {
        return this.f76363i;
    }

    /* JADX INFO: renamed from: j */
    public boolean m84513j() {
        return this.f76364j;
    }

    /* JADX INFO: renamed from: k */
    public boolean m84514k() {
        return this.f76365k;
    }
}
