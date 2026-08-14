package com.baidu.mobads.sdk.internal;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.c */
/* JADX INFO: loaded from: classes2.dex */
public class C5748c {

    /* JADX INFO: renamed from: a */
    private static volatile C5748c f21377a;

    /* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.c$a */
    public interface a {

        /* JADX INFO: renamed from: a */
        public static final String f21378a = "remote_adserv";

        /* JADX INFO: renamed from: b */
        public static final String f21379b = "remote_novel";
    }

    private C5748c() {
    }

    /* JADX INFO: renamed from: a */
    public static C5748c m18329a() {
        if (f21377a == null) {
            synchronized (C5748c.class) {
                try {
                    if (f21377a == null) {
                        f21377a = new C5748c();
                    }
                } finally {
                }
            }
        }
        return f21377a;
    }

    /* JADX INFO: renamed from: a */
    public C5712as m18330a(String str) {
        return new C5712as(str);
    }
}
