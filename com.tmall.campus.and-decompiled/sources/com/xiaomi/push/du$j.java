package com.xiaomi.push;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public final class du$j extends AbstractC24266e {

    /* JADX INFO: renamed from: a */
    public boolean f76443a;

    /* JADX INFO: renamed from: b */
    public boolean f76444b;

    /* JADX INFO: renamed from: a */
    public C24163a f76441a = C24163a.f76036a;

    /* JADX INFO: renamed from: a */
    public du$b f76442a = null;

    /* JADX INFO: renamed from: a */
    public int f76440a = -1;

    /* JADX INFO: renamed from: a */
    public static du$j m84620a(byte[] bArr) {
        return (du$j) new du$j().m84671a(bArr);
    }

    @Override // com.xiaomi.push.AbstractC24266e
    /* JADX INFO: renamed from: a */
    public int mo84462a() {
        if (this.f76440a < 0) {
            mo84470b();
        }
        return this.f76440a;
    }

    /* JADX INFO: renamed from: a */
    public C24163a m84621a() {
        return this.f76441a;
    }

    /* JADX INFO: renamed from: a */
    public du$b m84622a() {
        return this.f76442a;
    }

    /* JADX INFO: renamed from: a */
    public du$j m84623a(C24163a c24163a) {
        this.f76443a = true;
        this.f76441a = c24163a;
        return this;
    }

    @Override // com.xiaomi.push.AbstractC24266e
    /* JADX INFO: renamed from: a */
    public du$j mo84464a(C24190b c24190b) throws C24241d {
        while (true) {
            int iM84110a = c24190b.m84110a();
            if (iM84110a == 0) {
                return this;
            }
            if (iM84110a == 10) {
                m84623a(c24190b.m84113a());
            } else if (iM84110a == 18) {
                du$b du_b = new du$b();
                c24190b.m84117a(du_b);
                m84624a(du_b);
            } else if (!m84674a(c24190b, iM84110a)) {
                return this;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public du$j m84624a(du$b du_b) {
        du_b.getClass();
        this.f76444b = true;
        this.f76442a = du_b;
        return this;
    }

    @Override // com.xiaomi.push.AbstractC24266e
    /* JADX INFO: renamed from: a */
    public void mo84468a(C24217c c24217c) throws IOException {
        if (m84625a()) {
            c24217c.m84263a(1, m84621a());
        }
        if (m84626b()) {
            c24217c.m84264a(2, (AbstractC24266e) m84622a());
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m84625a() {
        return this.f76443a;
    }

    @Override // com.xiaomi.push.AbstractC24266e
    /* JADX INFO: renamed from: b */
    public int mo84470b() {
        int iM84238a = m84625a() ? C24217c.m84238a(1, m84621a()) : 0;
        if (m84626b()) {
            iM84238a += C24217c.m84239a(2, (AbstractC24266e) m84622a());
        }
        this.f76440a = iM84238a;
        return iM84238a;
    }

    /* JADX INFO: renamed from: b */
    public boolean m84626b() {
        return this.f76444b;
    }
}
