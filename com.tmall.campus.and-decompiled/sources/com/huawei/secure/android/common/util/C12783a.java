package com.huawei.secure.android.common.util;

/* JADX INFO: renamed from: com.huawei.secure.android.common.util.a */
/* JADX INFO: loaded from: classes5.dex */
public class C12783a {
    private int index = 0;
    private int mark = 0;

    /* JADX INFO: renamed from: q */
    private String f53951q;

    /* JADX INFO: renamed from: r */
    private Character f53952r;

    /* JADX INFO: renamed from: s */
    private Character f53953s;

    public C12783a(String str) {
        this.f53951q = str;
    }

    /* JADX INFO: renamed from: a */
    public void m57614a(Character ch) {
        this.f53952r = ch;
    }

    /* JADX INFO: renamed from: a */
    public int m57613a() {
        return this.index;
    }

    public boolean hasNext() {
        if (this.f53952r != null) {
            return true;
        }
        String str = this.f53951q;
        return (str == null || str.length() == 0 || this.index >= this.f53951q.length()) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public Character m57615b() {
        Character ch = this.f53952r;
        if (ch != null) {
            this.f53952r = null;
            return ch;
        }
        String str = this.f53951q;
        if (str == null || str.length() == 0 || this.index >= this.f53951q.length()) {
            return null;
        }
        String str2 = this.f53951q;
        int i = this.index;
        this.index = i + 1;
        return Character.valueOf(str2.charAt(i));
    }

    /* JADX INFO: renamed from: c */
    public Character m57616c() {
        Character chM57615b = m57615b();
        if (chM57615b != null && m57611b(chM57615b)) {
            return chM57615b;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public Character m57618d() {
        Character chM57615b = m57615b();
        if (chM57615b != null && m57612c(chM57615b)) {
            return chM57615b;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m57611b(Character ch) {
        if (ch == null) {
            return false;
        }
        char cCharValue = ch.charValue();
        return (cCharValue >= '0' && cCharValue <= '9') || (cCharValue >= 'a' && cCharValue <= 'f') || (cCharValue >= 'A' && cCharValue <= 'F');
    }

    /* JADX INFO: renamed from: c */
    public static boolean m57612c(Character ch) {
        char cCharValue;
        return ch != null && (cCharValue = ch.charValue()) >= '0' && cCharValue <= '7';
    }

    /* JADX INFO: renamed from: e */
    public Character m57619e() {
        Character ch = this.f53952r;
        if (ch != null) {
            return ch;
        }
        String str = this.f53951q;
        if (str == null || str.length() == 0 || this.index >= this.f53951q.length()) {
            return null;
        }
        return Character.valueOf(this.f53951q.charAt(this.index));
    }

    /* JADX INFO: renamed from: c */
    public boolean m57617c(char c) {
        Character ch = this.f53952r;
        if (ch != null && ch.charValue() == c) {
            return true;
        }
        String str = this.f53951q;
        return str != null && str.length() != 0 && this.index < this.f53951q.length() && this.f53951q.charAt(this.index) == c;
    }

    /* JADX INFO: renamed from: f */
    public void m57620f() {
        this.f53953s = this.f53952r;
        this.mark = this.index;
    }

    public void reset() {
        this.f53952r = this.f53953s;
        this.index = this.mark;
    }

    /* JADX INFO: renamed from: g */
    public String m57621g() {
        String strSubstring = this.f53951q.substring(this.index);
        if (this.f53952r == null) {
            return strSubstring;
        }
        return this.f53952r + strSubstring;
    }
}
