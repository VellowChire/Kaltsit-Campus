package com.beizi.fusion;

import android.text.TextUtils;
import com.anythink.core.basead.p104a.C4468e;

/* JADX INFO: renamed from: com.beizi.fusion.nl */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6444nl {

    /* JADX INFO: renamed from: a */
    private String f25464a;

    /* JADX INFO: renamed from: b */
    private String f25465b;

    /* JADX INFO: renamed from: c */
    private String f25466c;

    /* JADX INFO: renamed from: d */
    private String f25467d;

    /* JADX INFO: renamed from: e */
    private int f25468e;

    /* JADX INFO: renamed from: f */
    private String f25469f;

    /* JADX INFO: renamed from: g */
    private String f25470g;

    /* JADX INFO: renamed from: h */
    private String f25471h;

    /* JADX INFO: renamed from: i */
    private String f25472i;

    /* JADX INFO: renamed from: j */
    private String f25473j;

    /* JADX INFO: renamed from: k */
    private String f25474k;

    /* JADX INFO: renamed from: l */
    private String f25475l;

    /* JADX INFO: renamed from: m */
    private String f25476m;

    /* JADX INFO: renamed from: n */
    private String f25477n;

    /* JADX INFO: renamed from: n */
    private boolean m23372n() {
        int i = this.f25468e;
        return i == 2 ? !TextUtils.isEmpty(this.f25476m) && this.f25476m.startsWith("http") : i == 5 && !TextUtils.isEmpty(this.f25476m) && this.f25476m.contains(C4468e.f10428e);
    }

    /* JADX INFO: renamed from: o */
    private boolean m23373o() {
        if (TextUtils.isEmpty(this.f25469f) || TextUtils.isEmpty(this.f25470g) || TextUtils.isEmpty(this.f25471h) || TextUtils.isEmpty(this.f25474k) || TextUtils.isEmpty(this.f25475l)) {
            return false;
        }
        if (TextUtils.isEmpty(this.f25472i) && TextUtils.isEmpty(this.f25473j)) {
            return false;
        }
        int i = this.f25468e;
        return i == 2 || i == 5;
    }

    /* JADX INFO: renamed from: a */
    public void m23375a(int i) {
        this.f25468e = i;
    }

    /* JADX INFO: renamed from: b */
    public String m23377b() {
        return this.f25469f;
    }

    /* JADX INFO: renamed from: c */
    public void m23380c(String str) {
        this.f25469f = str;
    }

    /* JADX INFO: renamed from: d */
    public String m23381d() {
        return this.f25472i;
    }

    /* JADX INFO: renamed from: e */
    public void m23384e(String str) {
        this.f25472i = str;
    }

    /* JADX INFO: renamed from: f */
    public String m23385f() {
        return this.f25471h;
    }

    /* JADX INFO: renamed from: g */
    public void m23388g(String str) {
        this.f25471h = str;
    }

    /* JADX INFO: renamed from: h */
    public String m23389h() {
        return this.f25464a;
    }

    /* JADX INFO: renamed from: i */
    public String m23391i() {
        return this.f25467d;
    }

    /* JADX INFO: renamed from: j */
    public void m23394j(String str) {
        this.f25464a = str;
    }

    /* JADX INFO: renamed from: k */
    public String m23395k() {
        return this.f25466c;
    }

    /* JADX INFO: renamed from: l */
    public String m23397l() {
        return this.f25465b;
    }

    /* JADX INFO: renamed from: m */
    public void m23399m(String str) {
        this.f25465b = str;
    }

    /* JADX INFO: renamed from: a */
    public String m23374a() {
        return this.f25470g;
    }

    /* JADX INFO: renamed from: b */
    public void m23378b(String str) {
        this.f25476m = str;
    }

    /* JADX INFO: renamed from: c */
    public String m23379c() {
        return this.f25473j;
    }

    /* JADX INFO: renamed from: d */
    public void m23382d(String str) {
        this.f25473j = str;
    }

    /* JADX INFO: renamed from: e */
    public String m23383e() {
        return this.f25474k;
    }

    /* JADX INFO: renamed from: f */
    public void m23386f(String str) {
        this.f25474k = str;
    }

    /* JADX INFO: renamed from: g */
    public String m23387g() {
        return this.f25475l;
    }

    /* JADX INFO: renamed from: h */
    public void m23390h(String str) {
        this.f25475l = str;
    }

    /* JADX INFO: renamed from: i */
    public void m23392i(String str) {
        this.f25477n = str;
    }

    /* JADX INFO: renamed from: j */
    public int m23393j() {
        return this.f25468e;
    }

    /* JADX INFO: renamed from: k */
    public void m23396k(String str) {
        this.f25467d = str;
    }

    /* JADX INFO: renamed from: l */
    public void m23398l(String str) {
        this.f25466c = str;
    }

    /* JADX INFO: renamed from: m */
    public boolean m23400m() {
        return TextUtils.isEmpty(this.f25477n) && m23373o() && m23372n();
    }

    /* JADX INFO: renamed from: a */
    public void m23376a(String str) {
        this.f25470g = str;
    }
}
