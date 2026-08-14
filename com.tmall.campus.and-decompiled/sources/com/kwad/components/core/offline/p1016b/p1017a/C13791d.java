package com.kwad.components.core.offline.p1016b.p1017a;

import com.kwad.components.offline.api.core.api.IEncrypt;
import com.kwad.sdk.core.p1100a.C14538d;
import com.kwad.sdk.utils.C15537a;
import com.kwad.sdk.utils.C15559an;
import com.kwad.sdk.utils.C15582bh;
import java.io.File;
import java.io.IOException;

/* JADX INFO: renamed from: com.kwad.components.core.offline.b.a.d */
/* JADX INFO: loaded from: classes5.dex */
final class C13791d implements IEncrypt {
    @Override // com.kwad.components.offline.api.core.api.IEncrypt
    public final String getResponseData(String str) {
        return C14538d.getResponseData(str);
    }

    @Override // com.kwad.components.offline.api.core.api.IEncrypt
    public final byte[] getFileMD5Digest(File file) {
        try {
            return C15537a.getFileMD5Digest(file);
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // com.kwad.components.offline.api.core.api.IEncrypt
    public final String getFileMD5(File file) {
        return C15537a.getFileMD5(file);
    }

    @Override // com.kwad.components.offline.api.core.api.IEncrypt
    public final String getMD5(String str) {
        return C15559an.md5(str);
    }

    @Override // com.kwad.components.offline.api.core.api.IEncrypt
    public final String getSha256(String str) {
        return C15582bh.m71146ia(str);
    }

    @Override // com.kwad.components.offline.api.core.api.IEncrypt
    public final String getFileSha256(File file) {
        return C15582bh.m71145ae(file);
    }
}
