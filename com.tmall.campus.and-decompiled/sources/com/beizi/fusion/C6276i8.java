package com.beizi.fusion;

import java.util.Objects;

/* JADX INFO: renamed from: com.beizi.fusion.i8 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6276i8 {

    /* JADX INFO: renamed from: d */
    public static final C6276i8 f24568d = new C6276i8("", "", false);

    /* JADX INFO: renamed from: e */
    public static final C6276i8 f24569e = new C6276i8("\n", "  ", true);

    /* JADX INFO: renamed from: a */
    private final String f24570a;

    /* JADX INFO: renamed from: b */
    private final String f24571b;

    /* JADX INFO: renamed from: c */
    private final boolean f24572c;

    private C6276i8(String str, String str2, boolean z) {
        Objects.requireNonNull(str, "newline == null");
        Objects.requireNonNull(str2, "indent == null");
        if (!str.matches("[\r\n]*")) {
            throw new IllegalArgumentException("Only combinations of \\n and \\r are allowed in newline.");
        }
        if (!str2.matches("[ \t]*")) {
            throw new IllegalArgumentException("Only combinations of spaces and tabs are allowed in indent.");
        }
        this.f24570a = str;
        this.f24571b = str2;
        this.f24572c = z;
    }

    /* JADX INFO: renamed from: a */
    public String m22088a() {
        return this.f24571b;
    }

    /* JADX INFO: renamed from: b */
    public String m22089b() {
        return this.f24570a;
    }

    /* JADX INFO: renamed from: c */
    public boolean m22090c() {
        return this.f24572c;
    }
}
