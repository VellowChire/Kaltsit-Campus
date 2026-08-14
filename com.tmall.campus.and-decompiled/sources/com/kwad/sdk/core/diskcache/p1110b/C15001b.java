package com.kwad.sdk.core.diskcache.p1110b;

import androidx.annotation.NonNull;
import com.kwad.sdk.core.diskcache.p1109a.C14998a;
import com.kwad.sdk.core.network.p1121a.C15072a;
import com.kwad.sdk.crash.utils.C15320b;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15621i;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: com.kwad.sdk.core.diskcache.b.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C15001b {
    /* JADX INFO: renamed from: a */
    public static void m68335a(@NonNull final C14998a c14998a, @NonNull final String str, @NonNull final String str2) {
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.core.diskcache.b.b.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                OutputStream outputStreamM68309es = null;
                try {
                    C14998a.a aVarM68304eo = c14998a.m68304eo(str2);
                    if (aVarM68304eo != null) {
                        outputStreamM68309es = aVarM68304eo.m68309es(0);
                        if (C15001b.m68337a(str, outputStreamM68309es, new C15072a.a())) {
                            aVarM68304eo.commit();
                        } else {
                            aVarM68304eo.abort();
                        }
                        c14998a.flush();
                    }
                    C15320b.closeQuietly(outputStreamM68309es);
                } catch (IOException unused) {
                    C15320b.closeQuietly(outputStreamM68309es);
                } catch (Throwable th) {
                    C15320b.closeQuietly(outputStreamM68309es);
                    throw th;
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static File m68334a(@NonNull C14998a c14998a, @NonNull String str) throws Throwable {
        C14998a.c cVarM68303en;
        C14998a.c cVar = null;
        try {
            cVarM68303en = c14998a.m68303en(str);
            if (cVarM68303en != null) {
                try {
                    File fileM68324ev = cVarM68303en.m68324ev(0);
                    C15320b.closeQuietly(cVarM68303en);
                    return fileM68324ev;
                } catch (IOException unused) {
                } catch (Throwable th) {
                    th = th;
                    cVar = cVarM68303en;
                    C15320b.closeQuietly(cVar);
                    throw th;
                }
            }
        } catch (IOException unused2) {
            cVarM68303en = null;
        } catch (Throwable th2) {
            th = th2;
        }
        C15320b.closeQuietly(cVarM68303en);
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m68336a(@NonNull C14998a c14998a, @NonNull String str, @NonNull String str2, C15072a.a aVar) {
        boolean z = false;
        OutputStream outputStreamM68309es = null;
        try {
            try {
                C14998a.a aVarM68304eo = c14998a.m68304eo(str2);
                if (aVarM68304eo != null) {
                    outputStreamM68309es = aVarM68304eo.m68309es(0);
                    if (m68337a(str, outputStreamM68309es, aVar)) {
                        aVarM68304eo.commit();
                        z = true;
                    } else {
                        aVarM68304eo.abort();
                    }
                    c14998a.flush();
                }
            } catch (IOException e) {
                aVar.msg = e.getMessage();
            }
            C15320b.closeQuietly(outputStreamM68309es);
            return z;
        } catch (Throwable th) {
            C15320b.closeQuietly(outputStreamM68309es);
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m68337a(String str, OutputStream outputStream, C15072a.a aVar) {
        return C15072a.m68565a(str, outputStream, aVar, -1L, true, null);
    }
}
