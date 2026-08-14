package com.xiaomi.push;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public final class du$g extends AbstractC24266e {

    /* JADX INFO: renamed from: a */
    public boolean f76427a;

    /* JADX INFO: renamed from: b */
    public boolean f76429b;

    /* JADX INFO: renamed from: c */
    public boolean f76431c;

    /* JADX INFO: renamed from: a */
    public String f76426a = "";

    /* JADX INFO: renamed from: b */
    public String f76428b = "";

    /* JADX INFO: renamed from: c */
    public String f76430c = "";

    /* JADX INFO: renamed from: a */
    public int f76425a = -1;

    /* JADX INFO: renamed from: a */
    public static du$g m84599a(byte[] bArr) {
        return (du$g) new du$g().m84671a(bArr);
    }

    @Override // com.xiaomi.push.AbstractC24266e
    /* JADX INFO: renamed from: a */
    public int mo84462a() {
        if (this.f76425a < 0) {
            mo84470b();
        }
        return this.f76425a;
    }

    @Override // com.xiaomi.push.AbstractC24266e
    /* JADX INFO: renamed from: a */
    public du$g mo84464a(C24190b c24190b) throws C24241d {
        while (true) {
            int iM84110a = c24190b.m84110a();
            if (iM84110a == 0) {
                return this;
            }
            if (iM84110a == 10) {
                m84600a(c24190b.m84114a());
            } else if (iM84110a == 18) {
                m84603b(c24190b.m84114a());
            } else if (iM84110a == 26) {
                m84606c(c24190b.m84114a());
            } else if (!m84674a(c24190b, iM84110a)) {
                return this;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public du$g m84600a(String str) {
        this.f76427a = true;
        this.f76426a = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public String m84601a() {
        return this.f76426a;
    }

    @Override // com.xiaomi.push.AbstractC24266e
    /* JADX INFO: renamed from: a */
    public void mo84468a(C24217c c24217c) throws IOException {
        if (m84602a()) {
            c24217c.m84265a(1, m84601a());
        }
        if (m84605b()) {
            c24217c.m84265a(2, m84604b());
        }
        if (m84608c()) {
            c24217c.m84265a(3, m84607c());
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m84602a() {
        return this.f76427a;
    }

    @Override // com.xiaomi.push.AbstractC24266e
    /* JADX INFO: renamed from: b */
    public int mo84470b() {
        int iM84240a = m84602a() ? C24217c.m84240a(1, m84601a()) : 0;
        if (m84605b()) {
            iM84240a += C24217c.m84240a(2, m84604b());
        }
        if (m84608c()) {
            iM84240a += C24217c.m84240a(3, m84607c());
        }
        this.f76425a = iM84240a;
        return iM84240a;
    }

    /* JADX INFO: renamed from: b */
    public du$g m84603b(String str) {
        this.f76429b = true;
        this.f76428b = str;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public String m84604b() {
        return this.f76428b;
    }

    /* JADX INFO: renamed from: b */
    public boolean m84605b() {
        return this.f76429b;
    }

    /* JADX INFO: renamed from: c */
    public du$g m84606c(String str) {
        this.f76431c = true;
        this.f76430c = str;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public String m84607c() {
        return this.f76430c;
    }

    /* JADX INFO: renamed from: c */
    public boolean m84608c() {
        return this.f76431c;
    }
}
