package com.anythink.core.common.p186s.p187a;

import com.anythink.core.common.p186s.p187a.p188a.InterfaceC5103b;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: renamed from: com.anythink.core.common.s.a.b */
/* JADX INFO: loaded from: classes2.dex */
final class C5105b {

    /* JADX INFO: renamed from: com.anythink.core.common.s.a.b$b */
    public static abstract class b {

        /* JADX INFO: renamed from: a */
        int f17069a;

        /* JADX INFO: renamed from: a */
        public abstract byte mo13700a();

        /* JADX INFO: renamed from: a */
        public abstract boolean mo13701a(b bVar);
    }

    /* JADX INFO: renamed from: com.anythink.core.common.s.a.b$c */
    public static class c extends b {

        /* JADX INFO: renamed from: b */
        boolean f17070b;

        @Override // com.anythink.core.common.p186s.p187a.C5105b.b
        /* JADX INFO: renamed from: a */
        public final byte mo13700a() {
            return (byte) 1;
        }

        public c(int i, boolean z) {
            this.f17069a = i;
            this.f17070b = z;
        }

        @Override // com.anythink.core.common.p186s.p187a.C5105b.b
        /* JADX INFO: renamed from: a */
        public final boolean mo13701a(b bVar) {
            return bVar.mo13700a() == 1 && ((c) bVar).f17070b == this.f17070b;
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.s.a.b$f */
    public static class f extends b {

        /* JADX INFO: renamed from: b */
        int f17073b;

        @Override // com.anythink.core.common.p186s.p187a.C5105b.b
        /* JADX INFO: renamed from: a */
        public final byte mo13700a() {
            return (byte) 2;
        }

        public f(int i, int i2) {
            this.f17069a = i;
            this.f17073b = i2;
        }

        @Override // com.anythink.core.common.p186s.p187a.C5105b.b
        /* JADX INFO: renamed from: a */
        public final boolean mo13701a(b bVar) {
            return bVar.mo13700a() == 2 && ((f) bVar).f17073b == this.f17073b;
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.s.a.b$e */
    public static class e extends b {

        /* JADX INFO: renamed from: b */
        float f17072b;

        @Override // com.anythink.core.common.p186s.p187a.C5105b.b
        /* JADX INFO: renamed from: a */
        public final byte mo13700a() {
            return (byte) 3;
        }

        public e(int i, float f) {
            this.f17069a = i;
            this.f17072b = f;
        }

        @Override // com.anythink.core.common.p186s.p187a.C5105b.b
        /* JADX INFO: renamed from: a */
        public final boolean mo13701a(b bVar) {
            return bVar.mo13700a() == 3 && ((e) bVar).f17072b == this.f17072b;
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.s.a.b$g */
    public static class g extends b {

        /* JADX INFO: renamed from: b */
        long f17074b;

        @Override // com.anythink.core.common.p186s.p187a.C5105b.b
        /* JADX INFO: renamed from: a */
        public final byte mo13700a() {
            return (byte) 4;
        }

        public g(int i, long j) {
            this.f17069a = i;
            this.f17074b = j;
        }

        @Override // com.anythink.core.common.p186s.p187a.C5105b.b
        /* JADX INFO: renamed from: a */
        public final boolean mo13701a(b bVar) {
            return bVar.mo13700a() == 4 && ((g) bVar).f17074b == this.f17074b;
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.s.a.b$d */
    public static class d extends b {

        /* JADX INFO: renamed from: b */
        double f17071b;

        @Override // com.anythink.core.common.p186s.p187a.C5105b.b
        /* JADX INFO: renamed from: a */
        public final byte mo13700a() {
            return (byte) 5;
        }

        public d(int i, double d) {
            this.f17069a = i;
            this.f17071b = d;
        }

        @Override // com.anythink.core.common.p186s.p187a.C5105b.b
        /* JADX INFO: renamed from: a */
        public final boolean mo13701a(b bVar) {
            return bVar.mo13700a() == 5 && ((d) bVar).f17071b == this.f17071b;
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.s.a.b$j */
    public static abstract class j extends b {

        /* JADX INFO: renamed from: c */
        Object f17076c;

        /* JADX INFO: renamed from: d */
        int f17077d;

        /* JADX INFO: renamed from: e */
        int f17078e;

        /* JADX INFO: renamed from: f */
        boolean f17079f;

        public j(int i, int i2, Object obj, int i3, boolean z) {
            this.f17077d = i;
            this.f17069a = i2;
            this.f17076c = obj;
            this.f17078e = i3;
            this.f17079f = z;
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.s.a.b$i */
    public static class i extends j {
        @Override // com.anythink.core.common.p186s.p187a.C5105b.b
        /* JADX INFO: renamed from: a */
        public final byte mo13700a() {
            return (byte) 6;
        }

        public i(int i, int i2, String str, int i3, boolean z) {
            super(i, i2, str, i3, z);
        }

        @Override // com.anythink.core.common.p186s.p187a.C5105b.b
        /* JADX INFO: renamed from: a */
        public final boolean mo13701a(b bVar) {
            if (bVar.mo13700a() != 6) {
                return false;
            }
            i iVar = (i) bVar;
            return iVar.f17079f == this.f17079f && Objects.equals(iVar.f17076c, this.f17076c);
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.s.a.b$a */
    public static class a extends j {
        @Override // com.anythink.core.common.p186s.p187a.C5105b.b
        /* JADX INFO: renamed from: a */
        public final byte mo13700a() {
            return (byte) 7;
        }

        public a(int i, int i2, Object obj, int i3, boolean z) {
            super(i, i2, obj, i3, z);
        }

        @Override // com.anythink.core.common.p186s.p187a.C5105b.b
        /* JADX INFO: renamed from: a */
        public final boolean mo13701a(b bVar) {
            if (bVar.mo13700a() != 7) {
                return false;
            }
            Object obj = ((a) bVar).f17076c;
            Object obj2 = this.f17076c;
            if (obj2 == obj) {
                return true;
            }
            if (obj2 != null && obj != null) {
                if (obj2 instanceof String) {
                    return obj2.equals(obj);
                }
                if ((obj2 instanceof byte[]) && (obj instanceof byte[])) {
                    return Arrays.equals((byte[]) obj2, (byte[]) obj);
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.s.a.b$h */
    public static class h extends j {

        /* JADX INFO: renamed from: b */
        InterfaceC5103b f17075b;

        @Override // com.anythink.core.common.p186s.p187a.C5105b.b
        /* JADX INFO: renamed from: a */
        public final byte mo13700a() {
            return (byte) 8;
        }

        public h(int i, int i2, Object obj, int i3, boolean z) {
            super(i, i2, obj, i3, z);
        }

        @Override // com.anythink.core.common.p186s.p187a.C5105b.b
        /* JADX INFO: renamed from: a */
        public final boolean mo13701a(b bVar) {
            return bVar.mo13700a() == 8 && Objects.equals(((h) bVar).f17076c, this.f17076c);
        }
    }
}
