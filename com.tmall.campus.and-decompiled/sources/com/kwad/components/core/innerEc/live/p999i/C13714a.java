package com.kwad.components.core.innerEc.live.p999i;

import com.kwad.components.offline.api.core.adInnerEc.longconnection.ServerException;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.i.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13714a {
    /* JADX INFO: renamed from: l */
    public static ServerException m63753l(Throwable th) {
        ServerException serverException = (ServerException) th;
        return new ServerException(serverException.errorCode, serverException.subCode, serverException.errorMessage);
    }
}
