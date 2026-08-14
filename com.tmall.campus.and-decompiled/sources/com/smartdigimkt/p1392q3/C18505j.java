package com.smartdigimkt.p1392q3;

import android.text.TextUtils;
import com.smartdigimkt.p1385p3.C18479n;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1398r3.AbstractC18803d;
import com.smartdigimkt.p1398r3.C18802c;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1442y4.AbstractC19245i;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

/* JADX INFO: renamed from: com.smartdigimkt.q3.j */
/* JADX INFO: loaded from: classes6.dex */
public final class C18505j extends AbstractC18803d {

    /* JADX INFO: renamed from: d */
    public final C18480o f68369d;

    /* JADX INFO: renamed from: e */
    public InterfaceC18504i f68370e;

    /* JADX INFO: renamed from: f */
    public final String f68371f;

    public C18505j(C18480o c18480o) {
        super(c18480o.f68316b);
        this.f68369d = c18480o;
        this.f68371f = C18479n.m77464a().m77471b(c18480o.f68315a, AbstractC19245i.m78314b(c18480o.f68316b));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0056 A[Catch: all -> 0x004e, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x004e, blocks: (B:23:0x004a, B:30:0x0056), top: B:50:0x0007 }] */
    @Override // com.smartdigimkt.p1398r3.AbstractC18803d
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo76546a(InputStream inputStream) {
        FileOutputStream fileOutputStream;
        String strM77470b;
        byte[] bArr;
        boolean z = false;
        try {
            if (!TextUtils.isEmpty(this.f68371f)) {
                try {
                    strM77470b = C18479n.m77464a().m77470b(this.f68369d.f68315a);
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = null;
                }
                try {
                    if (TextUtils.isEmpty(strM77470b)) {
                        return false;
                    }
                    File file = new File(strM77470b);
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    fileOutputStream = new FileOutputStream(this.f68371f);
                    try {
                        bArr = new byte[2048];
                    } catch (Throwable th2) {
                        th = th2;
                        th.printStackTrace();
                        if (fileOutputStream != null) {
                        }
                        return z;
                    }
                    while (true) {
                        int i = inputStream.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, i);
                    }
                    fileOutputStream.close();
                    z = true;
                    fileOutputStream.close();
                    th.printStackTrace();
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                } catch (Throwable th3) {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th4) {
                            th4.printStackTrace();
                        }
                    }
                    throw th3;
                }
            }
        } catch (Throwable th5) {
            th5.printStackTrace();
        }
        return z;
    }

    @Override // com.smartdigimkt.p1398r3.AbstractC18803d
    /* JADX INFO: renamed from: a */
    public final void mo76544a(C18802c c18802c) {
        C19202e.m78157a().m78161a(c18802c, 4);
    }

    @Override // com.smartdigimkt.p1398r3.AbstractC18803d
    /* JADX INFO: renamed from: a */
    public final void mo76543a() {
        InterfaceC18504i interfaceC18504i = this.f68370e;
        if (interfaceC18504i != null) {
            interfaceC18504i.mo77491a(this.f68369d);
        }
    }

    @Override // com.smartdigimkt.p1398r3.AbstractC18803d
    /* JADX INFO: renamed from: a */
    public final void mo76545a(String str) {
        InterfaceC18504i interfaceC18504i = this.f68370e;
        if (interfaceC18504i != null) {
            interfaceC18504i.mo77492a(this.f68369d, str);
        }
    }
}
