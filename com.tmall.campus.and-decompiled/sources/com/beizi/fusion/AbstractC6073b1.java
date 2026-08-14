package com.beizi.fusion;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.beizi.fusion.b1 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6073b1 implements InterfaceC6628ua {
    /* JADX INFO: renamed from: a */
    public abstract void mo19409a(InterfaceC6600ta interfaceC6600ta);

    @Override // com.beizi.fusion.InterfaceC6628ua
    /* JADX INFO: renamed from: a */
    public final void mo20066a(int i, InputStream inputStream) {
        String strM20133a;
        if (inputStream != null) {
            try {
                strM20133a = AbstractC6086be.m20133a(inputStream, "UTF-8");
            } catch (IOException e) {
                AbstractC6556rm.m24193a(e);
                strM20133a = "";
            }
        } else {
            strM20133a = "";
        }
        mo19409a(new C6432n9(i, strM20133a));
    }
}
