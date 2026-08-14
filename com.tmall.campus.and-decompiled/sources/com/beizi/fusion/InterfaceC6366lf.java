package com.beizi.fusion;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: com.beizi.fusion.lf */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC6366lf {

    /* JADX INFO: renamed from: com.beizi.fusion.lf$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static InterfaceC6366lf m22733a() {
            return new C6153dq();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.lf$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b {

        /* JADX INFO: renamed from: a */
        private long f24976a;

        /* JADX INFO: renamed from: b */
        private long f24977b;

        /* JADX INFO: renamed from: c */
        private float f24978c;

        /* JADX INFO: renamed from: d */
        private float f24979d;

        /* JADX INFO: renamed from: e */
        private float f24980e;

        /* JADX INFO: renamed from: f */
        private float f24981f;

        /* JADX INFO: renamed from: g */
        private float f24982g;

        /* JADX INFO: renamed from: h */
        private float f24983h;

        /* JADX INFO: renamed from: i */
        private float f24984i;

        /* JADX INFO: renamed from: j */
        private float f24985j;

        /* JADX INFO: renamed from: k */
        private float f24986k;

        /* JADX INFO: renamed from: l */
        private float f24987l;

        /* JADX INFO: renamed from: m */
        private int f24988m;

        /* JADX INFO: renamed from: n */
        private int f24989n;

        /* JADX INFO: renamed from: a */
        public float m22734a() {
            return this.f24980e;
        }

        /* JADX INFO: renamed from: b */
        public float m22737b() {
            return this.f24981f;
        }

        /* JADX INFO: renamed from: c */
        public long m22739c() {
            return this.f24976a;
        }

        /* JADX INFO: renamed from: d */
        public float m22741d() {
            return this.f24978c;
        }

        /* JADX INFO: renamed from: e */
        public float m22743e() {
            return this.f24979d;
        }

        /* JADX INFO: renamed from: f */
        public float m22744f() {
            return this.f24984i;
        }

        /* JADX INFO: renamed from: g */
        public float m22745g() {
            return this.f24985j;
        }

        /* JADX INFO: renamed from: h */
        public long m22746h() {
            return this.f24977b;
        }

        /* JADX INFO: renamed from: i */
        public float m22747i() {
            return this.f24982g;
        }

        /* JADX INFO: renamed from: j */
        public float m22748j() {
            return this.f24983h;
        }

        /* JADX INFO: renamed from: k */
        public int m22749k() {
            return this.f24989n;
        }

        /* JADX INFO: renamed from: l */
        public int m22750l() {
            return this.f24988m;
        }

        /* JADX INFO: renamed from: m */
        public float m22751m() {
            return this.f24986k;
        }

        /* JADX INFO: renamed from: n */
        public float m22752n() {
            return this.f24987l;
        }

        /* JADX INFO: renamed from: o */
        public void m22753o() {
            this.f24976a = System.currentTimeMillis();
        }

        /* JADX INFO: renamed from: p */
        public void m22754p() {
            this.f24977b = System.currentTimeMillis();
        }

        /* JADX INFO: renamed from: a */
        public void m22735a(float f, float f2) {
            this.f24980e = f;
            this.f24981f = f2;
        }

        /* JADX INFO: renamed from: b */
        public void m22738b(float f, float f2) {
            this.f24978c = f;
            this.f24979d = f2;
        }

        /* JADX INFO: renamed from: c */
        public void m22740c(float f, float f2) {
            this.f24984i = f;
            this.f24985j = f2;
        }

        /* JADX INFO: renamed from: d */
        public void m22742d(float f, float f2) {
            this.f24982g = f;
            this.f24983h = f2;
        }

        /* JADX INFO: renamed from: a */
        public void m22736a(View view) {
            this.f24986k = view.getX();
            this.f24987l = view.getY();
            this.f24988m = view.getMeasuredWidth();
            this.f24989n = view.getMeasuredHeight();
        }
    }

    /* JADX INFO: renamed from: a */
    b mo20785a();

    /* JADX INFO: renamed from: a */
    void mo20786a(MotionEvent motionEvent);

    /* JADX INFO: renamed from: a */
    void mo20787a(View view);

    /* JADX INFO: renamed from: a */
    void mo20788a(View view, int i);

    /* JADX INFO: renamed from: a */
    void mo20789a(View view, View view2, MotionEvent motionEvent);
}
