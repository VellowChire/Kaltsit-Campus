package com.xiaomi.push;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public final class du$h extends AbstractC24266e {

    /* JADX INFO: renamed from: a */
    public boolean f76434a;

    /* JADX INFO: renamed from: b */
    public boolean f76436b;

    /* JADX INFO: renamed from: a */
    public int f76432a = 0;

    /* JADX INFO: renamed from: a */
    public String f76433a = "";

    /* JADX INFO: renamed from: b */
    public int f76435b = -1;

    /* JADX INFO: renamed from: a */
    public static du$h m84609a(byte[] bArr) {
        return (du$h) new du$h().m84671a(bArr);
    }

    @Override // com.xiaomi.push.AbstractC24266e
    /* JADX INFO: renamed from: a */
    public int mo84462a() {
        if (this.f76435b < 0) {
            mo84470b();
        }
        return this.f76435b;
    }

    /* JADX INFO: renamed from: a */
    public du$h m84610a(int i) {
        this.f76434a = true;
        this.f76432a = i;
        return this;
    }

    @Override // com.xiaomi.push.AbstractC24266e
    /* JADX INFO: renamed from: a */
    public du$h mo84464a(C24190b c24190b) throws C24241d {
        while (true) {
            int iM84110a = c24190b.m84110a();
            if (iM84110a == 0) {
                return this;
            }
            if (iM84110a == 8) {
                m84610a(c24190b.m84122b());
            } else if (iM84110a == 18) {
                m84611a(c24190b.m84114a());
            } else if (!m84674a(c24190b, iM84110a)) {
                return this;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public du$h m84611a(String str) {
        this.f76436b = true;
        this.f76433a = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public String m84612a() {
        return this.f76433a;
    }

    @Override // com.xiaomi.push.AbstractC24266e
    /* JADX INFO: renamed from: a */
    public void mo84468a(C24217c c24217c) throws IOException {
        if (m84613a()) {
            c24217c.m84261a(1, m84615c());
        }
        if (m84614b()) {
            c24217c.m84265a(2, m84612a());
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m84613a() {
        return this.f76434a;
    }

    @Override // com.xiaomi.push.AbstractC24266e
    /* JADX INFO: renamed from: b */
    public int mo84470b() {
        int iM84236a = m84613a() ? C24217c.m84236a(1, m84615c()) : 0;
        if (m84614b()) {
            iM84236a += C24217c.m84240a(2, m84612a());
        }
        this.f76435b = iM84236a;
        return iM84236a;
    }

    /* JADX INFO: renamed from: b */
    public boolean m84614b() {
        return this.f76436b;
    }

    /* JADX INFO: renamed from: c */
    public int m84615c() {
        return this.f76432a;
    }
}
