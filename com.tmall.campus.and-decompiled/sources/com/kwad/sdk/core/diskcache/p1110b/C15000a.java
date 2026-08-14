package com.kwad.sdk.core.diskcache.p1110b;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.diskcache.p1109a.C14998a;
import com.kwad.sdk.core.network.p1121a.C15072a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.utils.C15571az;
import com.kwad.sdk.utils.C15581bg;
import java.io.File;
import java.io.IOException;

/* JADX INFO: renamed from: com.kwad.sdk.core.diskcache.b.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15000a {
    private C14998a aRU;

    /* JADX INFO: renamed from: com.kwad.sdk.core.diskcache.b.a$a */
    public static final class a {
        static final C15000a aRV = new C15000a(0);
    }

    private C15000a() {
    }

    public /* synthetic */ C15000a(byte b) {
        this();
    }

    private synchronized void init(Context context) {
        if (this.aRU != null || context == null) {
            return;
        }
        try {
            this.aRU = C14998a.m68286a(C15581bg.m71139ee(context), 1, 1, 209715200L);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: Lx */
    public static C15000a m68327Lx() {
        return a.aRV;
    }

    /* JADX INFO: renamed from: eq */
    public final void m68333eq(String str) {
        if (m68328Ly() || TextUtils.isEmpty(str)) {
            return;
        }
        C15001b.m68335a(this.aRU, str, C15002c.m68338es(str));
    }

    /* JADX INFO: renamed from: a */
    public final boolean m68330a(String str, C15072a.a aVar) {
        File fileM68329er;
        if (!m68328Ly() && !TextUtils.isEmpty(str)) {
            String strM68338es = C15002c.m68338es(str);
            if (C15001b.m68336a(this.aRU, str, strM68338es, aVar) && (fileM68329er = m68329er(strM68338es)) != null && fileM68329er.exists()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m68331b(String str, @NonNull String str2, C15072a.a aVar) {
        File fileM68329er;
        if (!m68328Ly() && !TextUtils.isEmpty(str)) {
            String strM68338es = C15002c.m68338es(str2);
            if (C15001b.m68336a(this.aRU, str, strM68338es, aVar) && (fileM68329er = m68329er(strM68338es)) != null && fileM68329er.exists()) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    /* JADX INFO: renamed from: cO */
    public final File m68332cO(String str) {
        if (m68328Ly() || TextUtils.isEmpty(str)) {
            return null;
        }
        return m68329er(C15002c.m68338es(str));
    }

    @Nullable
    /* JADX INFO: renamed from: er */
    private File m68329er(String str) {
        if (m68328Ly() || TextUtils.isEmpty(str)) {
            return null;
        }
        return C15001b.m68334a(this.aRU, str);
    }

    public final boolean remove(String str) {
        if (m68328Ly()) {
            return false;
        }
        try {
            C15571az.m71061aC(str, "cacheKey is not allowed empty");
            return this.aRU.remove(C15002c.m68338es(str));
        } catch (IOException unused) {
            return false;
        }
    }

    public final void delete() {
        if (m68328Ly()) {
            return;
        }
        try {
            this.aRU.delete();
        } catch (IOException unused) {
        }
    }

    /* JADX INFO: renamed from: Ly */
    private boolean m68328Ly() {
        init(((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext());
        return this.aRU == null;
    }
}
