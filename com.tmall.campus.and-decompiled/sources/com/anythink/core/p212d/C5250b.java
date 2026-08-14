package com.anythink.core.p212d;

import com.anythink.core.common.p121h.AbstractC4651bw;
import com.anythink.core.common.p121h.C4619ar;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.p212d.p213a.C5249d;
import com.anythink.core.p212d.p214b.C5253c;
import com.anythink.core.p215e.C5267f;
import com.anythink.core.p215e.C5273l;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.d.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5250b {

    /* JADX INFO: renamed from: a */
    private static volatile C5250b f18078a;

    /* JADX INFO: renamed from: b */
    private final C5253c f18079b = new C5253c();

    private C5250b() {
    }

    /* JADX INFO: renamed from: a */
    public static C5250b m15010a() {
        if (f18078a == null) {
            synchronized (C5250b.class) {
                try {
                    if (f18078a == null) {
                        f18078a = new C5250b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f18078a;
    }

    /* JADX INFO: renamed from: a */
    public final void m15015a(String str, String str2, int i, C4619ar c4619ar, C4652bx c4652bx) {
        this.f18079b.mo15026a(str, str2, i, c4619ar != null ? c4619ar.m9078b() : null, c4652bx);
    }

    /* JADX INFO: renamed from: a */
    public final void m15014a(AbstractC4651bw abstractC4651bw, C4652bx c4652bx) {
        this.f18079b.mo15025a(abstractC4651bw, c4652bx);
    }

    /* JADX INFO: renamed from: a */
    public final JSONObject m15012a(String str) {
        return this.f18079b.mo15023a(str, 0);
    }

    /* JADX INFO: renamed from: a */
    public final JSONObject m15013a(String str, int i) {
        return this.f18079b.mo15024a(str, 4, i);
    }

    /* JADX INFO: renamed from: b */
    public final void m15016b(String str) {
        this.f18079b.mo15027b(str);
    }

    /* JADX INFO: renamed from: a */
    public final C5249d m15011a(String str, C5273l c5273l, C5267f c5267f) {
        return this.f18079b.mo15020a(str, c5273l.m15676aw(), c5267f);
    }
}
