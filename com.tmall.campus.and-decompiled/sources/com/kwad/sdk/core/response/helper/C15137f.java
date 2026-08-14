package com.kwad.sdk.core.response.helper;

import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.kwad.framework.p1060a.C14250a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.utils.C15581bg;
import com.kwad.sdk.utils.C15592br;
import com.kwad.sdk.utils.C15637y;
import java.io.File;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.kwad.sdk.core.response.helper.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C15137f {
    private String aXD;

    public /* synthetic */ C15137f(byte b) {
        this();
    }

    private C15137f() {
        this.aXD = m69195NB();
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.response.helper.f$a */
    public static class a {
        private static final C15137f aXE = new C15137f(0);
    }

    /* JADX INFO: renamed from: Nz */
    public static C15137f m69196Nz() {
        return a.aXE;
    }

    @Nullable
    @WorkerThread
    /* JADX INFO: renamed from: NA */
    public final String m69198NA() {
        return this.aXD;
    }

    @WorkerThread
    /* JADX INFO: renamed from: fn */
    public final void m69199fn(String str) throws Throwable {
        if (C15592br.isEquals(this.aXD, str)) {
            return;
        }
        this.aXD = str;
        m69197fo(str);
    }

    @Nullable
    @WorkerThread
    /* JADX INFO: renamed from: NB */
    private static String m69195NB() {
        try {
            File file = new File(C15581bg.m71144ej(((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext()));
            if (file.exists()) {
                return C15637y.m71457a(file, Charset.forName("UTF-8"));
            }
            return null;
        } catch (Exception e) {
            if (!C14250a.f59543pe.booleanValue()) {
                return null;
            }
            C14994c.printStackTraceOnly(e);
            return null;
        }
    }

    @WorkerThread
    /* JADX INFO: renamed from: fo */
    private static void m69197fo(String str) throws Throwable {
        try {
            C15637y.m71461a(new File(C15581bg.m71144ej(((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext())), str, Charset.forName("UTF-8"), false);
        } catch (Exception e) {
            if (C14250a.f59543pe.booleanValue()) {
                C14994c.printStackTraceOnly(e);
            }
        }
    }
}
