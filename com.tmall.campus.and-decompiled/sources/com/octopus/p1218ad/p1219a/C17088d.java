package com.octopus.p1218ad.p1219a;

import java.util.Locale;

/* JADX INFO: renamed from: com.octopus.ad.a.d */
/* JADX INFO: compiled from: ClickPositionModel.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17088d {

    /* JADX INFO: renamed from: a */
    private final int f62574a;

    /* JADX INFO: renamed from: b */
    private String f62575b;

    /* JADX INFO: renamed from: c */
    private String f62576c;

    /* JADX INFO: renamed from: d */
    private String f62577d;

    /* JADX INFO: renamed from: e */
    private String f62578e;

    /* JADX INFO: renamed from: f */
    private String f62579f;

    /* JADX INFO: renamed from: g */
    private String f62580g;

    /* JADX INFO: renamed from: h */
    private String f62581h;

    /* JADX INFO: renamed from: i */
    private String f62582i;

    /* JADX INFO: renamed from: j */
    private String f62583j;

    /* JADX INFO: renamed from: k */
    private String f62584k;

    /* JADX INFO: renamed from: l */
    private String f62585l;

    /* JADX INFO: renamed from: m */
    private String f62586m;

    /* JADX INFO: renamed from: n */
    private String f62587n;

    /* JADX INFO: renamed from: o */
    private String f62588o;

    /* JADX INFO: renamed from: p */
    private String f62589p;

    /* JADX INFO: renamed from: q */
    private String f62590q;

    /* JADX INFO: renamed from: r */
    private String f62591r;

    /* JADX INFO: renamed from: s */
    private String f62592s;

    /* JADX INFO: renamed from: t */
    private String f62593t;

    /* JADX INFO: renamed from: u */
    private String f62594u;

    public C17088d(int i) {
        this.f62574a = i;
    }

    public C17088d(int i, int i2, int i3, float f, float f2, float f3, int i4, int i5, int i6) {
        this.f62574a = i == 0 ? 2 : 5;
        this.f62583j = String.valueOf(i2);
        this.f62584k = String.valueOf(i3);
        this.f62585l = m73912a(f);
        this.f62586m = m73912a(f2);
        this.f62587n = m73912a(f3);
        this.f62588o = String.valueOf(i4);
        this.f62589p = String.valueOf(i5);
        this.f62590q = String.valueOf(i6);
        this.f62582i = String.valueOf(System.currentTimeMillis());
        this.f62581h = String.valueOf(System.currentTimeMillis() / 1000);
    }

    /* JADX INFO: renamed from: a */
    public void m73914a(int i, int i2, int i3, int i4) {
        this.f62591r = String.valueOf(i);
        this.f62592s = String.valueOf(i2);
        this.f62593t = String.valueOf(i3);
        this.f62594u = String.valueOf(i4);
    }

    /* JADX INFO: renamed from: a */
    public String m73912a(double d) {
        return String.format(Locale.US, "%.2f", Double.valueOf(d));
    }

    /* JADX INFO: renamed from: a */
    public int m73911a() {
        return this.f62574a;
    }

    /* JADX INFO: renamed from: b */
    public String m73916b() {
        return this.f62575b;
    }

    /* JADX INFO: renamed from: a */
    public void m73913a(int i) {
        this.f62575b = String.valueOf(i);
    }

    /* JADX INFO: renamed from: c */
    public String m73919c() {
        return this.f62576c;
    }

    /* JADX INFO: renamed from: b */
    public void m73917b(int i) {
        this.f62576c = String.valueOf(i);
    }

    /* JADX INFO: renamed from: d */
    public String m73922d() {
        return this.f62577d;
    }

    /* JADX INFO: renamed from: a */
    public void m73915a(String str) {
        this.f62577d = str;
    }

    /* JADX INFO: renamed from: e */
    public String m73925e() {
        return this.f62578e;
    }

    /* JADX INFO: renamed from: c */
    public void m73920c(int i) {
        this.f62578e = String.valueOf(i);
    }

    /* JADX INFO: renamed from: f */
    public String m73927f() {
        return this.f62579f;
    }

    /* JADX INFO: renamed from: d */
    public void m73923d(int i) {
        this.f62579f = String.valueOf(i);
    }

    /* JADX INFO: renamed from: g */
    public String m73929g() {
        return this.f62580g;
    }

    /* JADX INFO: renamed from: b */
    public void m73918b(String str) {
        this.f62580g = str;
    }

    /* JADX INFO: renamed from: h */
    public String m73930h() {
        return this.f62581h;
    }

    /* JADX INFO: renamed from: c */
    public void m73921c(String str) {
        this.f62581h = str;
    }

    /* JADX INFO: renamed from: i */
    public String m73931i() {
        return this.f62582i;
    }

    /* JADX INFO: renamed from: d */
    public void m73924d(String str) {
        this.f62582i = str;
    }

    /* JADX INFO: renamed from: j */
    public String m73932j() {
        return this.f62583j;
    }

    /* JADX INFO: renamed from: e */
    public void m73926e(int i) {
        this.f62583j = String.valueOf(i);
    }

    /* JADX INFO: renamed from: k */
    public String m73933k() {
        return this.f62584k;
    }

    /* JADX INFO: renamed from: f */
    public void m73928f(int i) {
        this.f62584k = String.valueOf(i);
    }

    /* JADX INFO: renamed from: l */
    public String m73934l() {
        return this.f62585l;
    }

    /* JADX INFO: renamed from: m */
    public String m73935m() {
        return this.f62586m;
    }

    /* JADX INFO: renamed from: n */
    public String m73936n() {
        return this.f62587n;
    }

    /* JADX INFO: renamed from: o */
    public String m73937o() {
        return this.f62588o;
    }

    /* JADX INFO: renamed from: p */
    public String m73938p() {
        return this.f62589p;
    }

    /* JADX INFO: renamed from: q */
    public String m73939q() {
        return this.f62590q;
    }

    /* JADX INFO: renamed from: r */
    public String m73940r() {
        return this.f62591r;
    }

    /* JADX INFO: renamed from: s */
    public String m73941s() {
        return this.f62592s;
    }

    /* JADX INFO: renamed from: t */
    public String m73942t() {
        return this.f62593t;
    }

    /* JADX INFO: renamed from: u */
    public String m73943u() {
        return this.f62594u;
    }
}
