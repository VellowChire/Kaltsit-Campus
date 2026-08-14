package com.xiaomi.push;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class dt$a extends AbstractC24266e {

    /* JADX INFO: renamed from: a */
    public boolean f76335a;

    /* JADX INFO: renamed from: b */
    public boolean f76337b;

    /* JADX INFO: renamed from: d */
    public boolean f76340d;

    /* JADX INFO: renamed from: e */
    public boolean f76341e;

    /* JADX INFO: renamed from: a */
    public int f76333a = 0;

    /* JADX INFO: renamed from: c */
    public boolean f76339c = false;

    /* JADX INFO: renamed from: b */
    public int f76336b = 0;

    /* JADX INFO: renamed from: f */
    public boolean f76342f = false;

    /* JADX INFO: renamed from: a */
    public List<String> f76334a = Collections.emptyList();

    /* JADX INFO: renamed from: c */
    public int f76338c = -1;

    /* JADX INFO: renamed from: a */
    public static dt$a m84460a(byte[] bArr) {
        return (dt$a) new dt$a().m84671a(bArr);
    }

    /* JADX INFO: renamed from: b */
    public static dt$a m84461b(C24190b c24190b) {
        return new dt$a().mo84464a(c24190b);
    }

    @Override // com.xiaomi.push.AbstractC24266e
    /* JADX INFO: renamed from: a */
    public int mo84462a() {
        if (this.f76338c < 0) {
            mo84470b();
        }
        return this.f76338c;
    }

    /* JADX INFO: renamed from: a */
    public dt$a m84463a(int i) {
        this.f76335a = true;
        this.f76333a = i;
        return this;
    }

    @Override // com.xiaomi.push.AbstractC24266e
    /* JADX INFO: renamed from: a */
    public dt$a mo84464a(C24190b c24190b) throws C24241d {
        while (true) {
            int iM84110a = c24190b.m84110a();
            if (iM84110a == 0) {
                return this;
            }
            if (iM84110a == 8) {
                m84463a(c24190b.m84127c());
            } else if (iM84110a == 16) {
                m84466a(c24190b.m84118a());
            } else if (iM84110a == 24) {
                m84471b(c24190b.m84122b());
            } else if (iM84110a == 32) {
                m84472b(c24190b.m84118a());
            } else if (iM84110a == 42) {
                m84465a(c24190b.m84114a());
            } else if (!m84674a(c24190b, iM84110a)) {
                return this;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public dt$a m84465a(String str) {
        str.getClass();
        if (this.f76334a.isEmpty()) {
            this.f76334a = new ArrayList();
        }
        this.f76334a.add(str);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public dt$a m84466a(boolean z) {
        this.f76337b = true;
        this.f76339c = z;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public List<String> m84467a() {
        return this.f76334a;
    }

    @Override // com.xiaomi.push.AbstractC24266e
    /* JADX INFO: renamed from: a */
    public void mo84468a(C24217c c24217c) {
        if (m84469a()) {
            c24217c.m84276b(1, m84474c());
        }
        if (m84475c()) {
            c24217c.m84266a(2, m84473b());
        }
        if (m84477d()) {
            c24217c.m84261a(3, m84476d());
        }
        if (m84480f()) {
            c24217c.m84266a(4, m84479e());
        }
        Iterator<String> it = m84467a().iterator();
        while (it.hasNext()) {
            c24217c.m84265a(5, it.next());
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m84469a() {
        return this.f76335a;
    }

    @Override // com.xiaomi.push.AbstractC24266e
    /* JADX INFO: renamed from: b */
    public int mo84470b() {
        int iM84245a = 0;
        int iM84251b = m84469a() ? C24217c.m84251b(1, m84474c()) : 0;
        if (m84475c()) {
            iM84251b += C24217c.m84241a(2, m84473b());
        }
        if (m84477d()) {
            iM84251b += C24217c.m84236a(3, m84476d());
        }
        if (m84480f()) {
            iM84251b += C24217c.m84241a(4, m84479e());
        }
        Iterator<String> it = m84467a().iterator();
        while (it.hasNext()) {
            iM84245a += C24217c.m84245a(it.next());
        }
        int size = iM84251b + iM84245a + m84467a().size();
        this.f76338c = size;
        return size;
    }

    /* JADX INFO: renamed from: b */
    public dt$a m84471b(int i) {
        this.f76340d = true;
        this.f76336b = i;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public dt$a m84472b(boolean z) {
        this.f76341e = true;
        this.f76342f = z;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public boolean m84473b() {
        return this.f76339c;
    }

    /* JADX INFO: renamed from: c */
    public int m84474c() {
        return this.f76333a;
    }

    /* JADX INFO: renamed from: c */
    public boolean m84475c() {
        return this.f76337b;
    }

    /* JADX INFO: renamed from: d */
    public int m84476d() {
        return this.f76336b;
    }

    /* JADX INFO: renamed from: d */
    public boolean m84477d() {
        return this.f76340d;
    }

    /* JADX INFO: renamed from: e */
    public int m84478e() {
        return this.f76334a.size();
    }

    /* JADX INFO: renamed from: e */
    public boolean m84479e() {
        return this.f76342f;
    }

    /* JADX INFO: renamed from: f */
    public boolean m84480f() {
        return this.f76341e;
    }
}
