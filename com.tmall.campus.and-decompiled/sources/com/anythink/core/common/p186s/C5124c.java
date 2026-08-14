package com.anythink.core.common.p186s;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.common.p117d.C4570t;

/* JADX INFO: renamed from: com.anythink.core.common.s.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5124c {

    /* JADX INFO: renamed from: a */
    private final Context f17191a;

    /* JADX INFO: renamed from: b */
    private final String f17192b;

    /* JADX INFO: renamed from: c */
    private final int f17193c;

    /* JADX INFO: renamed from: d */
    private final int f17194d;

    public /* synthetic */ C5124c(Context context, String str, int i, int i2, byte b) {
        this(context, str, i, i2);
    }

    private C5124c(Context context, String str, int i, int i2) {
        this.f17191a = context;
        this.f17192b = str;
        this.f17193c = i;
        this.f17194d = i2;
    }

    /* JADX INFO: renamed from: a */
    public final Context m13854a() {
        return this.f17191a;
    }

    /* JADX INFO: renamed from: b */
    public final String m13855b() {
        return this.f17192b;
    }

    /* JADX INFO: renamed from: c */
    public final int m13856c() {
        return this.f17193c;
    }

    /* JADX INFO: renamed from: d */
    public final int m13857d() {
        return this.f17194d;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.s.c$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private Context f17195a;

        /* JADX INFO: renamed from: b */
        private String f17196b;

        /* JADX INFO: renamed from: c */
        private int f17197c;

        /* JADX INFO: renamed from: d */
        private int f17198d;

        /* JADX INFO: renamed from: a */
        public final a m13860a(Context context) {
            this.f17195a = context;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m13861a(String str) {
            this.f17196b = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m13859a(int i) {
            this.f17197c = i;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final a m13863b(int i) {
            this.f17198d = i;
            return this;
        }

        /* JADX INFO: renamed from: b */
        private void m13858b() {
            if (TextUtils.isEmpty(this.f17196b) || !this.f17196b.equalsIgnoreCase(C4570t.b.f11861g)) {
                return;
            }
            this.f17197c = 0;
        }

        /* JADX INFO: renamed from: a */
        public final C5124c m13862a() {
            if (!TextUtils.isEmpty(this.f17196b) && this.f17196b.equalsIgnoreCase(C4570t.b.f11861g)) {
                this.f17197c = 0;
            }
            return new C5124c(this.f17195a, this.f17196b, this.f17197c, this.f17198d, (byte) 0);
        }
    }
}
