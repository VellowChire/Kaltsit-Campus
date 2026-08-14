package com.anythink.core.common.inner.p136ui.p141d;

import android.text.TextUtils;
import com.anythink.core.basead.p105b.C4472c;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.core.common.inner.ui.d.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4786a {

    /* JADX INFO: renamed from: a */
    private static volatile C4786a f14423a;

    /* JADX INFO: renamed from: b */
    private Map<String, C4472c> f14424b = new HashMap();

    private C4786a() {
    }

    /* JADX INFO: renamed from: a */
    public static C4786a m11209a() {
        if (f14423a == null) {
            synchronized (C4786a.class) {
                try {
                    if (f14423a == null) {
                        f14423a = new C4786a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f14423a;
    }

    /* JADX INFO: renamed from: a */
    public final void m11211a(String str, C4472c c4472c) {
        if (TextUtils.isEmpty(str) || c4472c == null) {
            return;
        }
        this.f14424b.put(str, c4472c);
    }

    /* JADX INFO: renamed from: a */
    public final C4472c m11210a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.f14424b.remove(str);
    }
}
