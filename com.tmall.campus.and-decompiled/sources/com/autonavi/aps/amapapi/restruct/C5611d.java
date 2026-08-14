package com.autonavi.aps.amapapi.restruct;

import com.p1574uc.webview.base.cyclone.BSError;

/* JADX INFO: renamed from: com.autonavi.aps.amapapi.restruct.d */
/* JADX INFO: compiled from: Cgi.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C5611d {

    /* JADX INFO: renamed from: l */
    public int f20629l;

    /* JADX INFO: renamed from: n */
    public boolean f20631n;

    /* JADX INFO: renamed from: a */
    public int f20618a = 0;

    /* JADX INFO: renamed from: b */
    public int f20619b = 0;

    /* JADX INFO: renamed from: c */
    public int f20620c = 0;

    /* JADX INFO: renamed from: d */
    public int f20621d = 0;

    /* JADX INFO: renamed from: e */
    public long f20622e = 0;

    /* JADX INFO: renamed from: f */
    public int f20623f = 0;

    /* JADX INFO: renamed from: g */
    public int f20624g = 0;

    /* JADX INFO: renamed from: h */
    public int f20625h = 0;

    /* JADX INFO: renamed from: i */
    public int f20626i = 0;

    /* JADX INFO: renamed from: j */
    public int f20627j = 0;

    /* JADX INFO: renamed from: k */
    public int f20628k = BSError.BSDIFF_OLD_FILE_SIZE_MISMATCA;

    /* JADX INFO: renamed from: m */
    public short f20630m = 0;

    /* JADX INFO: renamed from: o */
    public int f20632o = 32767;

    /* JADX INFO: renamed from: p */
    public int f20633p = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: q */
    public int f20634q = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: r */
    public boolean f20635r = true;

    /* JADX INFO: renamed from: s */
    public int f20636s = 99;

    /* JADX INFO: renamed from: t */
    public long f20637t = 0;

    public C5611d(int i, boolean z) {
        this.f20629l = i;
        this.f20631n = z;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof C5611d)) {
            C5611d c5611d = (C5611d) obj;
            int i = c5611d.f20629l;
            if (i != 1) {
                return i != 2 ? i != 3 ? i != 4 ? i == 5 && this.f20629l == 5 && c5611d.f20620c == this.f20620c && c5611d.f20622e == this.f20622e && c5611d.f20634q == this.f20634q : this.f20629l == 4 && c5611d.f20620c == this.f20620c && c5611d.f20621d == this.f20621d && c5611d.f20619b == this.f20619b : this.f20629l == 3 && c5611d.f20620c == this.f20620c && c5611d.f20621d == this.f20621d && c5611d.f20619b == this.f20619b : this.f20629l == 2 && c5611d.f20627j == this.f20627j && c5611d.f20626i == this.f20626i && c5611d.f20625h == this.f20625h;
            }
            if (this.f20629l == 1 && c5611d.f20620c == this.f20620c && c5611d.f20621d == this.f20621d && c5611d.f20619b == this.f20619b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3 = String.valueOf(this.f20629l).hashCode();
        if (this.f20629l == 2) {
            iHashCode = String.valueOf(this.f20627j).hashCode() + String.valueOf(this.f20626i).hashCode();
            iHashCode2 = String.valueOf(this.f20625h).hashCode();
        } else {
            iHashCode = String.valueOf(this.f20620c).hashCode() + String.valueOf(this.f20621d).hashCode();
            iHashCode2 = String.valueOf(this.f20619b).hashCode();
        }
        return iHashCode3 + iHashCode + iHashCode2;
    }

    /* JADX INFO: renamed from: a */
    public final long m17392a() {
        if (this.f20629l == 5) {
            return this.f20622e;
        }
        return this.f20621d;
    }

    /* JADX INFO: renamed from: b */
    public final String m17393b() {
        int i = this.f20629l;
        if (i != 1) {
            if (i == 2) {
                return m17391f();
            }
            if (i != 3 && i != 4 && i != 5) {
                return null;
            }
        }
        return m17390e();
    }

    /* JADX INFO: renamed from: e */
    private String m17390e() {
        return this.f20629l + "#" + this.f20618a + "#" + this.f20619b + "#0#" + m17392a();
    }

    /* JADX INFO: renamed from: f */
    private String m17391f() {
        return this.f20629l + "#" + this.f20625h + "#" + this.f20626i + "#" + this.f20627j;
    }

    /* JADX INFO: renamed from: c */
    public final String m17394c() {
        String strM17393b = m17393b();
        if (strM17393b != null && strM17393b.length() > 0) {
            return (this.f20635r ? 1 : 0) + "#" + strM17393b;
        }
        return "";
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final C5611d clone() {
        C5611d c5611d = new C5611d(this.f20629l, this.f20631n);
        c5611d.f20618a = this.f20618a;
        c5611d.f20619b = this.f20619b;
        c5611d.f20620c = this.f20620c;
        c5611d.f20621d = this.f20621d;
        c5611d.f20622e = this.f20622e;
        c5611d.f20623f = this.f20623f;
        c5611d.f20624g = this.f20624g;
        c5611d.f20625h = this.f20625h;
        c5611d.f20626i = this.f20626i;
        c5611d.f20627j = this.f20627j;
        c5611d.f20628k = this.f20628k;
        c5611d.f20630m = this.f20630m;
        c5611d.f20632o = this.f20632o;
        c5611d.f20633p = this.f20633p;
        c5611d.f20634q = this.f20634q;
        c5611d.f20635r = this.f20635r;
        c5611d.f20636s = this.f20636s;
        c5611d.f20637t = this.f20637t;
        return c5611d;
    }
}
