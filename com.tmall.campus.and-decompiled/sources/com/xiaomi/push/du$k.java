package com.xiaomi.push;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public final class du$k extends AbstractC24266e {

    /* JADX INFO: renamed from: a */
    public boolean f76448a;

    /* JADX INFO: renamed from: b */
    public boolean f76452b;

    /* JADX INFO: renamed from: c */
    public boolean f76453c;

    /* JADX INFO: renamed from: d */
    public boolean f76454d;

    /* JADX INFO: renamed from: e */
    public boolean f76455e;

    /* JADX INFO: renamed from: g */
    public boolean f76457g;

    /* JADX INFO: renamed from: a */
    public String f76447a = "";

    /* JADX INFO: renamed from: b */
    public String f76451b = "";

    /* JADX INFO: renamed from: a */
    public long f76446a = 0;

    /* JADX INFO: renamed from: b */
    public long f76450b = 0;

    /* JADX INFO: renamed from: f */
    public boolean f76456f = false;

    /* JADX INFO: renamed from: a */
    public int f76445a = 0;

    /* JADX INFO: renamed from: b */
    public int f76449b = -1;

    /* JADX INFO: renamed from: a */
    public static du$k m84627a(byte[] bArr) {
        return (du$k) new du$k().m84671a(bArr);
    }

    @Override // com.xiaomi.push.AbstractC24266e
    /* JADX INFO: renamed from: a */
    public int mo84462a() {
        if (this.f76449b < 0) {
            mo84470b();
        }
        return this.f76449b;
    }

    /* JADX INFO: renamed from: a */
    public long m84628a() {
        return this.f76446a;
    }

    /* JADX INFO: renamed from: a */
    public du$k m84629a(int i) {
        this.f76457g = true;
        this.f76445a = i;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public du$k m84630a(long j) {
        this.f76453c = true;
        this.f76446a = j;
        return this;
    }

    @Override // com.xiaomi.push.AbstractC24266e
    /* JADX INFO: renamed from: a */
    public du$k mo84464a(C24190b c24190b) throws C24241d {
        while (true) {
            int iM84110a = c24190b.m84110a();
            if (iM84110a == 0) {
                return this;
            }
            if (iM84110a == 10) {
                m84631a(c24190b.m84114a());
            } else if (iM84110a == 18) {
                m84637b(c24190b.m84114a());
            } else if (iM84110a == 24) {
                m84630a(c24190b.m84112a());
            } else if (iM84110a == 32) {
                m84636b(c24190b.m84112a());
            } else if (iM84110a == 40) {
                m84632a(c24190b.m84118a());
            } else if (iM84110a == 48) {
                m84629a(c24190b.m84122b());
            } else if (!m84674a(c24190b, iM84110a)) {
                return this;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public du$k m84631a(String str) {
        this.f76448a = true;
        this.f76447a = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public du$k m84632a(boolean z) {
        this.f76455e = true;
        this.f76456f = z;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public String m84633a() {
        return this.f76447a;
    }

    @Override // com.xiaomi.push.AbstractC24266e
    /* JADX INFO: renamed from: a */
    public void mo84468a(C24217c c24217c) throws IOException {
        if (m84634a()) {
            c24217c.m84265a(1, m84633a());
        }
        if (m84639b()) {
            c24217c.m84265a(2, m84638b());
        }
        if (m84641c()) {
            c24217c.m84262a(3, m84628a());
        }
        if (m84642d()) {
            c24217c.m84262a(4, m84635b());
        }
        if (m84644f()) {
            c24217c.m84266a(5, m84643e());
        }
        if (m84645g()) {
            c24217c.m84261a(6, m84640c());
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m84634a() {
        return this.f76448a;
    }

    @Override // com.xiaomi.push.AbstractC24266e
    /* JADX INFO: renamed from: b */
    public int mo84470b() {
        int iM84240a = m84634a() ? C24217c.m84240a(1, m84633a()) : 0;
        if (m84639b()) {
            iM84240a += C24217c.m84240a(2, m84638b());
        }
        if (m84641c()) {
            iM84240a += C24217c.m84237a(3, m84628a());
        }
        if (m84642d()) {
            iM84240a += C24217c.m84237a(4, m84635b());
        }
        if (m84644f()) {
            iM84240a += C24217c.m84241a(5, m84643e());
        }
        if (m84645g()) {
            iM84240a += C24217c.m84236a(6, m84640c());
        }
        this.f76449b = iM84240a;
        return iM84240a;
    }

    /* JADX INFO: renamed from: b */
    public long m84635b() {
        return this.f76450b;
    }

    /* JADX INFO: renamed from: b */
    public du$k m84636b(long j) {
        this.f76454d = true;
        this.f76450b = j;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public du$k m84637b(String str) {
        this.f76452b = true;
        this.f76451b = str;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public String m84638b() {
        return this.f76451b;
    }

    /* JADX INFO: renamed from: b */
    public boolean m84639b() {
        return this.f76452b;
    }

    /* JADX INFO: renamed from: c */
    public int m84640c() {
        return this.f76445a;
    }

    /* JADX INFO: renamed from: c */
    public boolean m84641c() {
        return this.f76453c;
    }

    /* JADX INFO: renamed from: d */
    public boolean m84642d() {
        return this.f76454d;
    }

    /* JADX INFO: renamed from: e */
    public boolean m84643e() {
        return this.f76456f;
    }

    /* JADX INFO: renamed from: f */
    public boolean m84644f() {
        return this.f76455e;
    }

    /* JADX INFO: renamed from: g */
    public boolean m84645g() {
        return this.f76457g;
    }
}
