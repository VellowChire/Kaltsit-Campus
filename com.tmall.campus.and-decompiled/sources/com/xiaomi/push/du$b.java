package com.xiaomi.push;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public final class du$b extends AbstractC24266e {

    /* JADX INFO: renamed from: a */
    public boolean f76367a;

    /* JADX INFO: renamed from: c */
    public boolean f76371c;

    /* JADX INFO: renamed from: d */
    public boolean f76373d;

    /* JADX INFO: renamed from: e */
    public boolean f76374e;

    /* JADX INFO: renamed from: b */
    public boolean f76369b = false;

    /* JADX INFO: renamed from: a */
    public int f76366a = 0;

    /* JADX INFO: renamed from: b */
    public int f76368b = 0;

    /* JADX INFO: renamed from: c */
    public int f76370c = 0;

    /* JADX INFO: renamed from: d */
    public int f76372d = -1;

    /* JADX INFO: renamed from: a */
    public static du$b m84515a(byte[] bArr) {
        return (du$b) new du$b().m84671a(bArr);
    }

    @Override // com.xiaomi.push.AbstractC24266e
    /* JADX INFO: renamed from: a */
    public int mo84462a() {
        if (this.f76372d < 0) {
            mo84470b();
        }
        return this.f76372d;
    }

    /* JADX INFO: renamed from: a */
    public du$b m84516a(int i) {
        this.f76371c = true;
        this.f76366a = i;
        return this;
    }

    @Override // com.xiaomi.push.AbstractC24266e
    /* JADX INFO: renamed from: a */
    public du$b mo84464a(C24190b c24190b) throws C24241d {
        while (true) {
            int iM84110a = c24190b.m84110a();
            if (iM84110a == 0) {
                return this;
            }
            if (iM84110a == 8) {
                m84517a(c24190b.m84118a());
            } else if (iM84110a == 24) {
                m84516a(c24190b.m84122b());
            } else if (iM84110a == 32) {
                m84519b(c24190b.m84122b());
            } else if (iM84110a == 40) {
                m84522c(c24190b.m84122b());
            } else if (!m84674a(c24190b, iM84110a)) {
                return this;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public du$b m84517a(boolean z) {
        this.f76367a = true;
        this.f76369b = z;
        return this;
    }

    @Override // com.xiaomi.push.AbstractC24266e
    /* JADX INFO: renamed from: a */
    public void mo84468a(C24217c c24217c) throws IOException {
        if (m84520b()) {
            c24217c.m84266a(1, m84518a());
        }
        if (m84523c()) {
            c24217c.m84261a(3, m84521c());
        }
        if (m84525d()) {
            c24217c.m84261a(4, m84524d());
        }
        if (m84527e()) {
            c24217c.m84261a(5, m84526e());
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m84518a() {
        return this.f76369b;
    }

    @Override // com.xiaomi.push.AbstractC24266e
    /* JADX INFO: renamed from: b */
    public int mo84470b() {
        int iM84241a = m84520b() ? C24217c.m84241a(1, m84518a()) : 0;
        if (m84523c()) {
            iM84241a += C24217c.m84236a(3, m84521c());
        }
        if (m84525d()) {
            iM84241a += C24217c.m84236a(4, m84524d());
        }
        if (m84527e()) {
            iM84241a += C24217c.m84236a(5, m84526e());
        }
        this.f76372d = iM84241a;
        return iM84241a;
    }

    /* JADX INFO: renamed from: b */
    public du$b m84519b(int i) {
        this.f76373d = true;
        this.f76368b = i;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public boolean m84520b() {
        return this.f76367a;
    }

    /* JADX INFO: renamed from: c */
    public int m84521c() {
        return this.f76366a;
    }

    /* JADX INFO: renamed from: c */
    public du$b m84522c(int i) {
        this.f76374e = true;
        this.f76370c = i;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public boolean m84523c() {
        return this.f76371c;
    }

    /* JADX INFO: renamed from: d */
    public int m84524d() {
        return this.f76368b;
    }

    /* JADX INFO: renamed from: d */
    public boolean m84525d() {
        return this.f76373d;
    }

    /* JADX INFO: renamed from: e */
    public int m84526e() {
        return this.f76370c;
    }

    /* JADX INFO: renamed from: e */
    public boolean m84527e() {
        return this.f76374e;
    }
}
