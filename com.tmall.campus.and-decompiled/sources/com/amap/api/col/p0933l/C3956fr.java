package com.amap.api.col.p0933l;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.amap.api.col.3l.fr */
/* JADX INFO: compiled from: SDKInfo.java */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC3998hf(m4882a = "a")
public final class C3956fr {

    /* JADX INFO: renamed from: a */
    @InterfaceC3999hg(m4884a = "a1", m4885b = 6)
    public String f6887a;

    /* JADX INFO: renamed from: b */
    @InterfaceC3999hg(m4884a = "a2", m4885b = 6)
    public String f6888b;

    /* JADX INFO: renamed from: c */
    @InterfaceC3999hg(m4884a = "a6", m4885b = 2)
    public int f6889c;

    /* JADX INFO: renamed from: d */
    @InterfaceC3999hg(m4884a = "a3", m4885b = 6)
    public String f6890d;

    /* JADX INFO: renamed from: e */
    @InterfaceC3999hg(m4884a = "a4", m4885b = 6)
    public String f6891e;

    /* JADX INFO: renamed from: f */
    @InterfaceC3999hg(m4884a = "a5", m4885b = 6)
    public String f6892f;

    /* JADX INFO: renamed from: g */
    public String f6893g;

    /* JADX INFO: renamed from: h */
    public String f6894h;

    /* JADX INFO: renamed from: i */
    public String f6895i;

    /* JADX INFO: renamed from: j */
    public String f6896j;

    /* JADX INFO: renamed from: k */
    public String f6897k;

    /* JADX INFO: renamed from: l */
    public String[] f6898l;

    public /* synthetic */ C3956fr(a aVar, byte b) {
        this(aVar);
    }

    public C3956fr() {
        this.f6889c = 1;
        this.f6898l = null;
    }

    public C3956fr(a aVar) {
        this.f6889c = 1;
        this.f6898l = null;
        this.f6893g = aVar.f6899a;
        this.f6894h = aVar.f6900b;
        this.f6896j = aVar.f6901c;
        this.f6895i = aVar.f6902d;
        this.f6889c = aVar.f6903e ? 1 : 0;
        this.f6897k = aVar.f6904f;
        this.f6898l = aVar.f6905g;
        this.f6888b = C3957fs.m4539b(this.f6894h);
        this.f6887a = C3957fs.m4539b(this.f6896j);
        this.f6890d = C3957fs.m4539b(this.f6895i);
        this.f6891e = C3957fs.m4539b(m4503a(this.f6898l));
        this.f6892f = C3957fs.m4539b(this.f6897k);
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.fr$a */
    /* JADX INFO: compiled from: SDKInfo.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public String f6899a;

        /* JADX INFO: renamed from: b */
        public String f6900b;

        /* JADX INFO: renamed from: c */
        public String f6901c;

        /* JADX INFO: renamed from: d */
        public String f6902d;

        /* JADX INFO: renamed from: e */
        public boolean f6903e = true;

        /* JADX INFO: renamed from: f */
        public String f6904f = "standard";

        /* JADX INFO: renamed from: g */
        public String[] f6905g = null;

        public a(String str, String str2, String str3) {
            this.f6899a = str2;
            this.f6900b = str2;
            this.f6902d = str3;
            this.f6901c = str;
        }

        /* JADX INFO: renamed from: a */
        public final a m4520a(String[] strArr) {
            if (strArr != null) {
                this.f6905g = (String[]) strArr.clone();
            }
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m4519a(String str) {
            this.f6900b = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final C3956fr m4521a() throws C3944ff {
            if (this.f6905g == null) {
                throw new C3944ff("sdk packages is null");
            }
            return new C3956fr(this, (byte) 0);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4506a(boolean z) {
        this.f6889c = z ? 1 : 0;
    }

    /* JADX INFO: renamed from: a */
    public final String m4505a() {
        if (TextUtils.isEmpty(this.f6896j) && !TextUtils.isEmpty(this.f6887a)) {
            this.f6896j = C3957fs.m4543c(this.f6887a);
        }
        return this.f6896j;
    }

    /* JADX INFO: renamed from: b */
    public final String m4507b() {
        return this.f6893g;
    }

    /* JADX INFO: renamed from: c */
    public final String m4508c() {
        if (TextUtils.isEmpty(this.f6894h) && !TextUtils.isEmpty(this.f6888b)) {
            this.f6894h = C3957fs.m4543c(this.f6888b);
        }
        return this.f6894h;
    }

    /* JADX INFO: renamed from: d */
    public final String m4509d() {
        if (TextUtils.isEmpty(this.f6897k) && !TextUtils.isEmpty(this.f6892f)) {
            this.f6897k = C3957fs.m4543c(this.f6892f);
        }
        if (TextUtils.isEmpty(this.f6897k)) {
            this.f6897k = "standard";
        }
        return this.f6897k;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m4510e() {
        return this.f6889c == 1;
    }

    /* JADX INFO: renamed from: f */
    public final String[] m4511f() {
        String[] strArr = this.f6898l;
        if ((strArr == null || strArr.length == 0) && !TextUtils.isEmpty(this.f6891e)) {
            this.f6898l = m4504a(C3957fs.m4543c(this.f6891e));
        }
        return (String[]) this.f6898l.clone();
    }

    /* JADX INFO: renamed from: a */
    public static String[] m4504a(String str) {
        try {
            return str.split(";");
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m4503a(String[] strArr) {
        if (strArr == null) {
            return null;
        }
        try {
            StringBuilder sb = new StringBuilder();
            for (String str : strArr) {
                sb.append(str);
                sb.append(";");
            }
            return sb.toString();
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (C3956fr.class != obj.getClass()) {
            return false;
        }
        try {
            if (this.f6896j.equals(((C3956fr) obj).f6896j) && this.f6893g.equals(((C3956fr) obj).f6893g)) {
                if (this.f6894h.equals(((C3956fr) obj).f6894h)) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }
}
