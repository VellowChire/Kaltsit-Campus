package com.anythink.core.common.p116c;

import android.content.Context;

/* JADX INFO: renamed from: com.anythink.core.common.c.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4547d implements InterfaceC4548e {

    /* JADX INFO: renamed from: a */
    static final int f11184a = 1;

    /* JADX INFO: renamed from: b */
    static final int f11185b = 2;

    /* JADX INFO: renamed from: c */
    static final int f11186c = 3;

    /* JADX INFO: renamed from: d */
    protected String f11187d;

    /* JADX INFO: renamed from: e */
    protected Context f11188e;

    /* JADX INFO: renamed from: f */
    protected String f11189f;

    /* JADX INFO: renamed from: g */
    protected long f11190g;

    public AbstractC4547d(Context context, String str, String str2, long j) {
        this.f11187d = str;
        this.f11188e = context;
        this.f11189f = str2;
        this.f11190g = j;
    }

    @Override // com.anythink.core.common.p116c.InterfaceC4548e
    /* JADX INFO: renamed from: a */
    public final String mo8059a() {
        return this.f11187d;
    }

    /* JADX INFO: renamed from: d */
    private String m8057d() {
        return this.f11189f;
    }

    /* JADX INFO: renamed from: e */
    private long m8058e() {
        return this.f11190g;
    }
}
