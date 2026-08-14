package com.anythink.core.common.p157m.p162d.p163a;

import com.anythink.core.common.p157m.p162d.AbstractC4898f;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.anythink.core.common.m.d.a.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4891b extends AbstractC4893d {

    /* JADX INFO: renamed from: c */
    private static final int f15045c = 2;

    /* JADX INFO: renamed from: a */
    protected String f15046a = getClass().getSimpleName();

    @Override // com.anythink.core.common.p157m.p162d.p163a.AbstractC4893d
    /* JADX INFO: renamed from: a */
    public final synchronized void mo11738a(AbstractC4898f abstractC4898f, AbstractC4898f.a aVar) {
        InputStream inputStream = this.f15050b.getInputStream();
        if (m11747a(inputStream) != 2) {
            if (aVar != null) {
                aVar.mo11755a((Object) null);
            }
            return;
        }
        inputStream.read(new byte[1], 0, 1);
        byte[] bArr = new byte[4];
        inputStream.read(bArr, 0, 4);
        int i = ByteBuffer.wrap(bArr).getInt();
        if (i <= 0) {
            if (aVar != null) {
                aVar.mo11755a((Object) null);
            }
            return;
        }
        byte[] bArr2 = new byte[i];
        inputStream.read(bArr2, 0, i);
        String str = new String(bArr2);
        if (aVar != null) {
            aVar.mo11755a(str);
        }
    }
}
