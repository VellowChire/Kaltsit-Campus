package com.xiaomi.push;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public final class du$f extends AbstractC24266e {

    /* JADX INFO: renamed from: a */
    public boolean f76421a;

    /* JADX INFO: renamed from: b */
    public boolean f76423b;

    /* JADX INFO: renamed from: c */
    public boolean f76424c;

    /* JADX INFO: renamed from: a */
    public String f76420a = "";

    /* JADX INFO: renamed from: b */
    public String f76422b = "";

    /* JADX INFO: renamed from: a */
    public du$b f76419a = null;

    /* JADX INFO: renamed from: a */
    public int f76418a = -1;

    /* JADX INFO: renamed from: a */
    public static du$f m84589a(byte[] bArr) {
        return (du$f) new du$f().m84671a(bArr);
    }

    @Override // com.xiaomi.push.AbstractC24266e
    /* JADX INFO: renamed from: a */
    public int mo84462a() {
        if (this.f76418a < 0) {
            mo84470b();
        }
        return this.f76418a;
    }

    /* JADX INFO: renamed from: a */
    public du$b m84590a() {
        return this.f76419a;
    }

    @Override // com.xiaomi.push.AbstractC24266e
    /* JADX INFO: renamed from: a */
    public du$f mo84464a(C24190b c24190b) throws C24241d {
        while (true) {
            int iM84110a = c24190b.m84110a();
            if (iM84110a == 0) {
                return this;
            }
            if (iM84110a == 10) {
                m84592a(c24190b.m84114a());
            } else if (iM84110a == 18) {
                m84595b(c24190b.m84114a());
            } else if (iM84110a == 26) {
                du$b du_b = new du$b();
                c24190b.m84117a(du_b);
                m84591a(du_b);
            } else if (!m84674a(c24190b, iM84110a)) {
                return this;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public du$f m84591a(du$b du_b) {
        du_b.getClass();
        this.f76424c = true;
        this.f76419a = du_b;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public du$f m84592a(String str) {
        this.f76421a = true;
        this.f76420a = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public String m84593a() {
        return this.f76420a;
    }

    @Override // com.xiaomi.push.AbstractC24266e
    /* JADX INFO: renamed from: a */
    public void mo84468a(C24217c c24217c) throws IOException {
        if (m84594a()) {
            c24217c.m84265a(1, m84593a());
        }
        if (m84597b()) {
            c24217c.m84265a(2, m84596b());
        }
        if (m84598c()) {
            c24217c.m84264a(3, (AbstractC24266e) m84590a());
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m84594a() {
        return this.f76421a;
    }

    @Override // com.xiaomi.push.AbstractC24266e
    /* JADX INFO: renamed from: b */
    public int mo84470b() {
        int iM84240a = m84594a() ? C24217c.m84240a(1, m84593a()) : 0;
        if (m84597b()) {
            iM84240a += C24217c.m84240a(2, m84596b());
        }
        if (m84598c()) {
            iM84240a += C24217c.m84239a(3, (AbstractC24266e) m84590a());
        }
        this.f76418a = iM84240a;
        return iM84240a;
    }

    /* JADX INFO: renamed from: b */
    public du$f m84595b(String str) {
        this.f76423b = true;
        this.f76422b = str;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public String m84596b() {
        return this.f76422b;
    }

    /* JADX INFO: renamed from: b */
    public boolean m84597b() {
        return this.f76423b;
    }

    /* JADX INFO: renamed from: c */
    public boolean m84598c() {
        return this.f76424c;
    }
}
