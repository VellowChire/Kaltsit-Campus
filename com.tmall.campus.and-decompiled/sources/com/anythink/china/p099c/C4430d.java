package com.anythink.china.p099c;

import com.anythink.china.p099c.C4431e;
import com.anythink.core.common.p202v.p204b.AbstractRunnableC5187f;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.common.res.image.AbstractC5097b;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.china.c.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C4430d extends AbstractC5097b {

    /* JADX INFO: renamed from: a */
    private final File f10247a;

    /* JADX INFO: renamed from: b */
    private a f10248b;

    /* JADX INFO: renamed from: c */
    private final C4431e.a f10249c;

    /* JADX INFO: renamed from: com.anythink.china.c.d$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo7227a(File file, C4431e.a aVar);

        /* JADX INFO: renamed from: a */
        void mo7228a(File file, C4431e.a aVar, String str);
    }

    @Override // com.anythink.core.common.res.image.AbstractC5097b
    /* JADX INFO: renamed from: a */
    public final Map<String, String> mo7220a() {
        return null;
    }

    @Override // com.anythink.core.common.res.image.AbstractC5097b
    /* JADX INFO: renamed from: b */
    public final void mo7225b() {
    }

    public C4430d(String str, File file, C4431e.a aVar) {
        super(str);
        this.f10247a = file;
        this.f10249c = aVar;
    }

    /* JADX INFO: renamed from: a */
    public final void m7221a(a aVar) {
        this.f10248b = aVar;
    }

    @Override // com.anythink.core.common.res.image.AbstractC5097b
    /* JADX INFO: renamed from: a */
    public final boolean mo7224a(InputStream inputStream) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(this.f10247a.getAbsolutePath());
            byte[] bArr = new byte[1048576];
            while (true) {
                int i = inputStream.read(bArr);
                if (i != -1) {
                    fileOutputStream.write(bArr, 0, i);
                    fileOutputStream.flush();
                } else {
                    fileOutputStream.close();
                    return true;
                }
            }
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.anythink.core.common.res.image.AbstractC5097b
    /* JADX INFO: renamed from: a */
    public final void mo7222a(AbstractRunnableC5187f abstractRunnableC5187f) {
        C5185d.m14395a().m14403a(abstractRunnableC5187f, 2);
    }

    @Override // com.anythink.core.common.res.image.AbstractC5097b
    /* JADX INFO: renamed from: c */
    public final void mo7226c() {
        a aVar = this.f10248b;
        if (aVar != null) {
            aVar.mo7227a(this.f10247a, this.f10249c);
        }
    }

    @Override // com.anythink.core.common.res.image.AbstractC5097b
    /* JADX INFO: renamed from: a */
    public final void mo7223a(String str) {
        a aVar = this.f10248b;
        if (aVar != null) {
            aVar.mo7228a(this.f10247a, this.f10249c, str);
        }
    }
}
