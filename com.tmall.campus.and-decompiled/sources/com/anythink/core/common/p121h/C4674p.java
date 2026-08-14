package com.anythink.core.common.p121h;

import android.text.TextUtils;
import com.anythink.core.api.bridge.ATBaseAdAdapter;

/* JADX INFO: renamed from: com.anythink.core.common.h.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C4674p {

    /* JADX INFO: renamed from: a */
    public ATBaseAdAdapter f13479a;

    /* JADX INFO: renamed from: b */
    private Throwable f13480b;

    /* JADX INFO: renamed from: c */
    private String f13481c;

    public C4674p(ATBaseAdAdapter aTBaseAdAdapter) {
        this.f13479a = aTBaseAdAdapter;
    }

    public C4674p(Throwable th) {
        this.f13480b = th;
    }

    /* JADX INFO: renamed from: a */
    public final String m10361a() {
        return this.f13481c;
    }

    /* JADX INFO: renamed from: a */
    public final void m10362a(String str) {
        this.f13481c = str;
    }

    /* JADX INFO: renamed from: b */
    public final String m10363b(String str) {
        Throwable th = this.f13480b;
        if (th != null && !(th instanceof ClassNotFoundException)) {
            String message = th.getMessage();
            if (!TextUtils.isEmpty(message)) {
                return message;
            }
            String message2 = this.f13480b.getCause() != null ? this.f13480b.getCause().getMessage() : "";
            if (!TextUtils.isEmpty(message2)) {
                return message2;
            }
        }
        return str;
    }
}
