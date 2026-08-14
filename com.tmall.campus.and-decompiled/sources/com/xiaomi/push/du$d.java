package com.xiaomi.push;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public final class du$d extends AbstractC24266e {

    /* JADX INFO: renamed from: a */
    public boolean f76390a;

    /* JADX INFO: renamed from: c */
    public boolean f76394c;

    /* JADX INFO: renamed from: d */
    public boolean f76395d;

    /* JADX INFO: renamed from: e */
    public boolean f76396e;

    /* JADX INFO: renamed from: b */
    public boolean f76392b = false;

    /* JADX INFO: renamed from: a */
    public String f76389a = "";

    /* JADX INFO: renamed from: b */
    public String f76391b = "";

    /* JADX INFO: renamed from: c */
    public String f76393c = "";

    /* JADX INFO: renamed from: a */
    public int f76388a = -1;

    /* JADX INFO: renamed from: a */
    public static du$d m84546a(byte[] bArr) {
        return (du$d) new du$d().m84671a(bArr);
    }

    @Override // com.xiaomi.push.AbstractC24266e
    /* JADX INFO: renamed from: a */
    public int mo84462a() {
        if (this.f76388a < 0) {
            mo84470b();
        }
        return this.f76388a;
    }

    @Override // com.xiaomi.push.AbstractC24266e
    /* JADX INFO: renamed from: a */
    public du$d mo84464a(C24190b c24190b) throws C24241d {
        while (true) {
            int iM84110a = c24190b.m84110a();
            if (iM84110a == 0) {
                return this;
            }
            if (iM84110a == 8) {
                m84548a(c24190b.m84118a());
            } else if (iM84110a == 18) {
                m84547a(c24190b.m84114a());
            } else if (iM84110a == 26) {
                m84551b(c24190b.m84114a());
            } else if (iM84110a == 34) {
                m84554c(c24190b.m84114a());
            } else if (!m84674a(c24190b, iM84110a)) {
                return this;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public du$d m84547a(String str) {
        this.f76394c = true;
        this.f76389a = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public du$d m84548a(boolean z) {
        this.f76390a = true;
        this.f76392b = z;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public String m84549a() {
        return this.f76389a;
    }

    @Override // com.xiaomi.push.AbstractC24266e
    /* JADX INFO: renamed from: a */
    public void mo84468a(C24217c c24217c) throws IOException {
        if (m84553b()) {
            c24217c.m84266a(1, m84550a());
        }
        if (m84556c()) {
            c24217c.m84265a(2, m84549a());
        }
        if (m84557d()) {
            c24217c.m84265a(3, m84552b());
        }
        if (m84558e()) {
            c24217c.m84265a(4, m84555c());
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m84550a() {
        return this.f76392b;
    }

    @Override // com.xiaomi.push.AbstractC24266e
    /* JADX INFO: renamed from: b */
    public int mo84470b() {
        int iM84241a = m84553b() ? C24217c.m84241a(1, m84550a()) : 0;
        if (m84556c()) {
            iM84241a += C24217c.m84240a(2, m84549a());
        }
        if (m84557d()) {
            iM84241a += C24217c.m84240a(3, m84552b());
        }
        if (m84558e()) {
            iM84241a += C24217c.m84240a(4, m84555c());
        }
        this.f76388a = iM84241a;
        return iM84241a;
    }

    /* JADX INFO: renamed from: b */
    public du$d m84551b(String str) {
        this.f76395d = true;
        this.f76391b = str;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public String m84552b() {
        return this.f76391b;
    }

    /* JADX INFO: renamed from: b */
    public boolean m84553b() {
        return this.f76390a;
    }

    /* JADX INFO: renamed from: c */
    public du$d m84554c(String str) {
        this.f76396e = true;
        this.f76393c = str;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public String m84555c() {
        return this.f76393c;
    }

    /* JADX INFO: renamed from: c */
    public boolean m84556c() {
        return this.f76394c;
    }

    /* JADX INFO: renamed from: d */
    public boolean m84557d() {
        return this.f76395d;
    }

    /* JADX INFO: renamed from: e */
    public boolean m84558e() {
        return this.f76396e;
    }
}
