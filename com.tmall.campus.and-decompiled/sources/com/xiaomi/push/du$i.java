package com.xiaomi.push;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public final class du$i extends AbstractC24266e {

    /* JADX INFO: renamed from: a */
    public boolean f76439a;

    /* JADX INFO: renamed from: a */
    public C24163a f76438a = C24163a.f76036a;

    /* JADX INFO: renamed from: a */
    public int f76437a = -1;

    /* JADX INFO: renamed from: a */
    public static du$i m84616a(byte[] bArr) {
        return (du$i) new du$i().m84671a(bArr);
    }

    @Override // com.xiaomi.push.AbstractC24266e
    /* JADX INFO: renamed from: a */
    public int mo84462a() {
        if (this.f76437a < 0) {
            mo84470b();
        }
        return this.f76437a;
    }

    /* JADX INFO: renamed from: a */
    public C24163a m84617a() {
        return this.f76438a;
    }

    /* JADX INFO: renamed from: a */
    public du$i m84618a(C24163a c24163a) {
        this.f76439a = true;
        this.f76438a = c24163a;
        return this;
    }

    @Override // com.xiaomi.push.AbstractC24266e
    /* JADX INFO: renamed from: a */
    public du$i mo84464a(C24190b c24190b) throws C24241d {
        while (true) {
            int iM84110a = c24190b.m84110a();
            if (iM84110a == 0) {
                return this;
            }
            if (iM84110a == 10) {
                m84618a(c24190b.m84113a());
            } else if (!m84674a(c24190b, iM84110a)) {
                return this;
            }
        }
    }

    @Override // com.xiaomi.push.AbstractC24266e
    /* JADX INFO: renamed from: a */
    public void mo84468a(C24217c c24217c) throws IOException {
        if (m84619a()) {
            c24217c.m84263a(1, m84617a());
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m84619a() {
        return this.f76439a;
    }

    @Override // com.xiaomi.push.AbstractC24266e
    /* JADX INFO: renamed from: b */
    public int mo84470b() {
        int iM84238a = m84619a() ? C24217c.m84238a(1, m84617a()) : 0;
        this.f76437a = iM84238a;
        return iM84238a;
    }
}
