package p007cj.mobile;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class _j6 {

    /* JADX INFO: renamed from: _a */
    public String f1458_a;

    /* JADX INFO: renamed from: _b */
    public String f1459_b;

    /* JADX INFO: renamed from: _c */
    public boolean f1460_c;

    /* JADX INFO: renamed from: cj.mobile._j6$_a */
    public static class C1600_a {

        /* JADX INFO: renamed from: _a */
        public String f1461_a;

        /* JADX INFO: renamed from: _b */
        public String f1462_b;

        /* JADX INFO: renamed from: _c */
        public boolean f1463_c;
    }

    public _j6(C1600_a c1600_a) {
        this.f1458_a = c1600_a.f1461_a;
        this.f1459_b = c1600_a.f1462_b;
        this.f1460_c = c1600_a.f1463_c;
        if (TextUtils.isEmpty(this.f1458_a)) {
            throw new NullPointerException("播放地址为空");
        }
        m804_a(this.f1458_a);
    }

    /* JADX INFO: renamed from: _a */
    public final void m804_a(String str) {
        this.f1458_a = str;
    }
}
