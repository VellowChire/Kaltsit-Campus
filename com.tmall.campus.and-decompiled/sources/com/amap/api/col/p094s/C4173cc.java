package com.amap.api.col.p094s;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.amap.api.col.s.cc */
/* JADX INFO: compiled from: SDKInfo.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4173cc {

    /* JADX INFO: renamed from: a */
    public String f8527a;

    /* JADX INFO: renamed from: b */
    public String f8528b;

    /* JADX INFO: renamed from: c */
    public int f8529c;

    /* JADX INFO: renamed from: d */
    public String f8530d;

    /* JADX INFO: renamed from: e */
    public String f8531e;

    /* JADX INFO: renamed from: f */
    public String f8532f;

    /* JADX INFO: renamed from: g */
    public String f8533g;

    /* JADX INFO: renamed from: h */
    public String f8534h;

    /* JADX INFO: renamed from: i */
    public String f8535i;

    /* JADX INFO: renamed from: j */
    public String f8536j;

    /* JADX INFO: renamed from: k */
    public String f8537k;

    /* JADX INFO: renamed from: l */
    public String[] f8538l;

    public /* synthetic */ C4173cc(a aVar, byte b) {
        this(aVar);
    }

    public C4173cc() {
        this.f8529c = 1;
        this.f8538l = null;
    }

    public C4173cc(a aVar) {
        this.f8529c = 1;
        this.f8538l = null;
        this.f8533g = aVar.f8539a;
        this.f8534h = aVar.f8540b;
        this.f8536j = aVar.f8541c;
        this.f8535i = aVar.f8542d;
        this.f8529c = aVar.f8543e ? 1 : 0;
        this.f8537k = aVar.f8544f;
        this.f8538l = aVar.f8545g;
        this.f8528b = C4174cd.m6164b(this.f8534h);
        this.f8527a = C4174cd.m6164b(this.f8536j);
        this.f8530d = C4174cd.m6164b(this.f8535i);
        this.f8531e = C4174cd.m6164b(m6127a(this.f8538l));
        this.f8532f = C4174cd.m6164b(this.f8537k);
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.cc$a */
    /* JADX INFO: compiled from: SDKInfo.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public String f8539a;

        /* JADX INFO: renamed from: b */
        public String f8540b;

        /* JADX INFO: renamed from: c */
        public String f8541c;

        /* JADX INFO: renamed from: d */
        public String f8542d;

        /* JADX INFO: renamed from: e */
        public boolean f8543e = true;

        /* JADX INFO: renamed from: f */
        public String f8544f = "standard";

        /* JADX INFO: renamed from: g */
        public String[] f8545g = null;

        public a(String str, String str2, String str3) {
            this.f8539a = str2;
            this.f8540b = str2;
            this.f8542d = str3;
            this.f8541c = str;
        }

        /* JADX INFO: renamed from: a */
        public final a m6144a(boolean z) {
            this.f8543e = z;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m6145a(String[] strArr) {
            if (strArr != null) {
                this.f8545g = (String[]) strArr.clone();
            }
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m6143a(String str) {
            this.f8540b = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final C4173cc m6146a() throws C4160bq {
            if (this.f8545g == null) {
                throw new C4160bq("sdk packages is null");
            }
            return new C4173cc(this, (byte) 0);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m6129a() {
        this.f8529c = 1;
    }

    /* JADX INFO: renamed from: b */
    public final String m6130b() {
        if (TextUtils.isEmpty(this.f8536j) && !TextUtils.isEmpty(this.f8527a)) {
            this.f8536j = C4174cd.m6167c(this.f8527a);
        }
        return this.f8536j;
    }

    /* JADX INFO: renamed from: c */
    public final String m6131c() {
        return this.f8533g;
    }

    /* JADX INFO: renamed from: d */
    public final String m6132d() {
        if (TextUtils.isEmpty(this.f8534h) && !TextUtils.isEmpty(this.f8528b)) {
            this.f8534h = C4174cd.m6167c(this.f8528b);
        }
        return this.f8534h;
    }

    /* JADX INFO: renamed from: e */
    public final String m6133e() {
        if (TextUtils.isEmpty(this.f8537k) && !TextUtils.isEmpty(this.f8532f)) {
            this.f8537k = C4174cd.m6167c(this.f8532f);
        }
        if (TextUtils.isEmpty(this.f8537k)) {
            this.f8537k = "standard";
        }
        return this.f8537k;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m6134f() {
        return this.f8529c == 1;
    }

    /* JADX INFO: renamed from: g */
    public final String[] m6135g() {
        String[] strArr = this.f8538l;
        if ((strArr == null || strArr.length == 0) && !TextUtils.isEmpty(this.f8531e)) {
            this.f8538l = m6128a(C4174cd.m6167c(this.f8531e));
        }
        return (String[]) this.f8538l.clone();
    }

    /* JADX INFO: renamed from: a */
    public static String[] m6128a(String str) {
        try {
            return str.split(";");
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m6127a(String[] strArr) {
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
        if (C4173cc.class != obj.getClass()) {
            return false;
        }
        try {
            if (this.f8536j.equals(((C4173cc) obj).f8536j) && this.f8533g.equals(((C4173cc) obj).f8533g)) {
                if (this.f8534h.equals(((C4173cc) obj).f8534h)) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }
}
