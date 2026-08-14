package com.anythink.core.common.p164n.p165a;

import java.util.Locale;

/* JADX INFO: renamed from: com.anythink.core.common.n.a.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C4934l {

    /* JADX INFO: renamed from: a */
    public static final int f15461a = 60;

    /* JADX INFO: renamed from: b */
    public static final int f15462b = -1;

    /* JADX INFO: renamed from: c */
    public static final int f15463c = 1;

    /* JADX INFO: renamed from: d */
    public static final int f15464d = 28;

    /* JADX INFO: renamed from: e */
    public static final int f15465e = 5;

    /* JADX INFO: renamed from: f */
    public static final int f15466f = 16;

    /* JADX INFO: renamed from: g */
    public final String f15467g;

    /* JADX INFO: renamed from: h */
    public final int f15468h;

    /* JADX INFO: renamed from: i */
    public final int f15469i;

    /* JADX INFO: renamed from: j */
    public final long f15470j;

    /* JADX INFO: renamed from: k */
    public final int f15471k;

    /* JADX INFO: renamed from: l */
    public final String f15472l;

    /* JADX INFO: renamed from: com.anythink.core.common.n.a.l$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final int f15473a = 0;

        /* JADX INFO: renamed from: b */
        public static final int f15474b = 1;

        /* JADX INFO: renamed from: c */
        public static final int f15475c = 2;

        /* JADX INFO: renamed from: d */
        public static final int f15476d = 3;

        /* JADX INFO: renamed from: e */
        public static final int f15477e = 4;

        /* JADX INFO: renamed from: f */
        public static final int f15478f = 5;
    }

    public C4934l(String str, int i, int i2, long j, int i3, String str2) {
        this.f15467g = str;
        this.f15468h = i;
        this.f15469i = i2 <= 0 ? i2 == -1 ? -1 : 60 : i2;
        this.f15470j = j;
        this.f15471k = i3;
        this.f15472l = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof C4934l)) {
            C4934l c4934l = (C4934l) obj;
            if (this.f15467g.equals(c4934l.f15467g) && this.f15468h == c4934l.f15468h && this.f15469i == c4934l.f15469i && this.f15470j == c4934l.f15470j) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m11869a() {
        return this.f15468h == 1;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m11870b() {
        return this.f15468h == 28;
    }

    /* JADX INFO: renamed from: c */
    private boolean m11867c() {
        return this.f15468h == 5;
    }

    /* JADX INFO: renamed from: d */
    private boolean m11868d() {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        int i = this.f15469i;
        return i != -1 && this.f15470j + ((long) i) <= jCurrentTimeMillis;
    }

    /* JADX INFO: renamed from: a */
    private boolean m11866a(long j) {
        int i = this.f15469i;
        return i != -1 && this.f15470j + ((long) i) <= j;
    }

    public final String toString() {
        return String.format(Locale.getDefault(), "{type:%s, value:%s, source:%s, server:%s, timestamp:%d, ttl:%d}", Integer.valueOf(this.f15468h), this.f15467g, Integer.valueOf(this.f15471k), this.f15472l, Long.valueOf(this.f15470j), Integer.valueOf(this.f15469i));
    }
}
