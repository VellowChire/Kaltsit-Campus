package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.s */
/* JADX INFO: loaded from: classes5.dex */
public class C13008s {

    /* JADX INFO: renamed from: a */
    public int f54714a;

    /* JADX INFO: renamed from: b */
    public int f54715b;

    /* JADX INFO: renamed from: c */
    public String f54716c;

    /* JADX INFO: renamed from: d */
    public String f54717d;

    /* JADX INFO: renamed from: e */
    public String f54718e;

    /* JADX INFO: renamed from: f */
    public Context f54719f;

    /* JADX INFO: renamed from: g */
    public ClassLoader f54720g;

    /* JADX INFO: renamed from: h */
    public String f54721h;

    /* JADX INFO: renamed from: i */
    public String f54722i;

    /* JADX INFO: renamed from: j */
    public String f54723j;

    /* JADX INFO: renamed from: k */
    public String f54724k;

    /* JADX INFO: renamed from: l */
    public ActivityInfo[] f54725l;

    /* JADX INFO: renamed from: m */
    public String f54726m;

    /* JADX INFO: renamed from: n */
    public String f54727n;

    /* JADX INFO: renamed from: o */
    public String f54728o;

    /* JADX INFO: renamed from: p */
    public int f54729p;

    /* JADX INFO: renamed from: q */
    public int f54730q;

    /* JADX INFO: renamed from: r */
    public PackageInfo f54731r;

    /* JADX INFO: renamed from: s */
    public long f54732s;

    /* JADX INFO: renamed from: t */
    public int f54733t;

    /* JADX INFO: renamed from: u */
    public int f54734u;

    /* JADX INFO: renamed from: v */
    public boolean f54735v;

    /* JADX INFO: renamed from: w */
    public int f54736w;

    /* JADX INFO: renamed from: x */
    public int f54737x = -1;

    /* JADX INFO: renamed from: y */
    public boolean f54738y;

    public C13008s() {
    }

    public C13008s(PackageInfo packageInfo, int i, String str, String str2, String str3, String str4) {
        this.f54731r = packageInfo;
        this.f54714a = i;
        this.f54716c = str;
        this.f54717d = str2;
        this.f54722i = str3;
        this.f54723j = str4;
    }

    public int hashCode() {
        String str = this.f54716c;
        return (str == null ? 0 : str.hashCode()) + 31;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C13008s c13008s = (C13008s) obj;
        String str = this.f54716c;
        if (str == null) {
            if (c13008s.f54716c != null) {
                return false;
            }
        } else if (!str.equals(c13008s.f54716c)) {
            return false;
        }
        return true;
    }
}
