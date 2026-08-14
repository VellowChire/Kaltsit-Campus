package com.anythink.core.common.p164n.p166b.p167a.p174g;

import android.annotation.SuppressLint;
import android.net.ssl.SSLSockets;
import com.anythink.core.common.p164n.p166b.EnumC5000ab;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.g.a */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"NewApi"})
final class C4984a extends C4985b {
    private C4984a(Class<?> cls) {
        super(cls, null, null, null, null, null);
    }

    /* JADX INFO: renamed from: b */
    private static void m12389b(SSLSocket sSLSocket) {
        if (SSLSockets.isSupportedSocket(sSLSocket)) {
            SSLSockets.setUseSessionTickets(sSLSocket, true);
        }
    }

    @Override // com.anythink.core.common.p164n.p166b.p167a.p174g.C4985b, com.anythink.core.common.p164n.p166b.p167a.p174g.C4986c
    /* JADX INFO: renamed from: a */
    public final String mo12390a(SSLSocket sSLSocket) {
        String applicationProtocol = sSLSocket.getApplicationProtocol();
        if (applicationProtocol == null || applicationProtocol.isEmpty()) {
            return null;
        }
        return applicationProtocol;
    }

    /* JADX INFO: renamed from: a */
    public static C4986c m12388a() {
        if (!C4986c.m12422g()) {
            return null;
        }
        try {
            if (C4985b.m12399d() >= 29) {
                return new C4984a(Class.forName("com.android.org.conscrypt.SSLParametersImpl"));
            }
        } catch (ReflectiveOperationException unused) {
        }
        return null;
    }

    @Override // com.anythink.core.common.p164n.p166b.p167a.p174g.C4985b, com.anythink.core.common.p164n.p166b.p167a.p174g.C4986c
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: a */
    public final void mo12391a(SSLSocket sSLSocket, String str, List<EnumC5000ab> list) throws IOException {
        try {
            if (SSLSockets.isSupportedSocket(sSLSocket)) {
                SSLSockets.setUseSessionTickets(sSLSocket, true);
            }
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i = 0; i < size; i++) {
                EnumC5000ab enumC5000ab = list.get(i);
                if (enumC5000ab != EnumC5000ab.HTTP_1_0) {
                    arrayList.add(enumC5000ab.toString());
                }
            }
            sSLParameters.setApplicationProtocols((String[]) arrayList.toArray(new String[0]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalArgumentException e) {
            throw new IOException("Android internal error", e);
        }
    }
}
