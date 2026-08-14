package com.amap.api.col.p094s;

import java.util.HashMap;

/* JADX INFO: renamed from: com.amap.api.col.s.ai */
/* JADX INFO: compiled from: RequestCacheControl.java */
/* JADX INFO: loaded from: classes2.dex */
public class C4125ai {

    /* JADX INFO: renamed from: a */
    public static volatile C4125ai f8105a;

    /* JADX INFO: renamed from: b */
    public HashMap<String, C4126aj> f8106b = new HashMap<>();

    /* JADX INFO: renamed from: a */
    public static C4125ai m5724a() {
        if (f8105a == null) {
            synchronized (C4125ai.class) {
                try {
                    if (f8105a == null) {
                        f8105a = new C4125ai();
                    }
                } finally {
                }
            }
        }
        return f8105a;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized C4126aj m5726a(String str) {
        return this.f8106b.get(str);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m5730a(String str, C4126aj c4126aj) {
        this.f8106b.put(str, c4126aj);
    }

    /* JADX INFO: renamed from: a */
    public final c m5725a(b bVar) {
        c cVarM5740a;
        if (bVar == null) {
            return null;
        }
        for (C4126aj c4126aj : this.f8106b.values()) {
            if (c4126aj != null && (cVarM5740a = c4126aj.m5740a(bVar)) != null) {
                return cVarM5740a;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m5728a(b bVar, Object obj) {
        for (C4126aj c4126aj : this.f8106b.values()) {
            if (c4126aj != null) {
                c4126aj.m5743a(bVar, obj);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m5731b(b bVar) {
        if (bVar == null) {
            return false;
        }
        for (C4126aj c4126aj : this.f8106b.values()) {
            if (c4126aj != null && c4126aj.m5749b(bVar)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final void m5727a(a aVar) {
        if (aVar == null) {
            return;
        }
        for (C4126aj c4126aj : this.f8106b.values()) {
            if (c4126aj != null) {
                c4126aj.mo5742a(aVar);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m5729a(String str, a aVar) {
        C4126aj c4126aj;
        if (str == null || aVar == null || (c4126aj = this.f8106b.get(str)) == null) {
            return;
        }
        c4126aj.mo5742a(aVar);
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.ai$c */
    /* JADX INFO: compiled from: RequestCacheControl.java */
    public static class c {

        /* JADX INFO: renamed from: a */
        public Object f8113a;

        /* JADX INFO: renamed from: b */
        public boolean f8114b;

        public c(Object obj, boolean z) {
            this.f8113a = obj;
            this.f8114b = z;
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.ai$b */
    /* JADX INFO: compiled from: RequestCacheControl.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        public String f8111a;

        /* JADX INFO: renamed from: b */
        public Object f8112b;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && b.class == obj.getClass()) {
                b bVar = (b) obj;
                String str = this.f8111a;
                if (str == null) {
                    return bVar.f8111a == null && this.f8112b == bVar.f8112b;
                }
                if (str.equals(bVar.f8111a) && this.f8112b == bVar.f8112b) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            String str = this.f8111a;
            int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
            Object obj = this.f8112b;
            return iHashCode + (obj != null ? obj.hashCode() : 0);
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.ai$a */
    /* JADX INFO: compiled from: RequestCacheControl.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public boolean f8107a = true;

        /* JADX INFO: renamed from: b */
        public long f8108b = 86400;

        /* JADX INFO: renamed from: c */
        public int f8109c = 10;

        /* JADX INFO: renamed from: d */
        public double f8110d = 0.0d;

        /* JADX INFO: renamed from: a */
        public final boolean m5736a() {
            return this.f8107a;
        }

        /* JADX INFO: renamed from: a */
        public final void m5735a(boolean z) {
            this.f8107a = z;
        }

        /* JADX INFO: renamed from: b */
        public final long m5737b() {
            return this.f8108b;
        }

        /* JADX INFO: renamed from: a */
        public final void m5734a(long j) {
            this.f8108b = j;
        }

        /* JADX INFO: renamed from: c */
        public final int m5738c() {
            return this.f8109c;
        }

        /* JADX INFO: renamed from: a */
        public final void m5733a(int i) {
            this.f8109c = i;
        }

        /* JADX INFO: renamed from: d */
        public final double m5739d() {
            return this.f8110d;
        }

        /* JADX INFO: renamed from: a */
        public final void m5732a(double d) {
            this.f8110d = d;
        }
    }
}
