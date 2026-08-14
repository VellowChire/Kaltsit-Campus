package com.byazt.p519mf;

import com.byazt.p323dg.C7503a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p519mf.C8926vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p772xn.InterfaceC10781dt;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: com.byazt.mf.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 580, 63})
public class C8923a implements InterfaceC10781dt {

    /* JADX INFO: renamed from: a */
    public C8926vf f39566a;

    /* JADX INFO: renamed from: vf */
    public long f39567vf;

    public C8923a(File file, long j, ExecutorService executorService) {
        this.f39567vf = j;
        try {
            this.f39566a = C8926vf.m41703vf(file, 20210302, 1, j, executorService);
        } catch (IOException e) {
            C8826qa.m41121a("LruCountDiskCache", e.toString());
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.byazt.p772xn.InterfaceC10781dt
    /* JADX INFO: renamed from: vf */
    public InputStream mo41680vf(String str) {
        C8926vf c8926vf = this.f39566a;
        if (c8926vf == null) {
            return null;
        }
        try {
            C8926vf.t tVarM41713vf = c8926vf.m41713vf(str);
            if (tVarM41713vf != null) {
                return tVarM41713vf.m41730vf(0);
            }
        } catch (IOException e) {
            C8826qa.m41121a("LruCountDiskCache", e.getMessage());
        }
        return null;
    }

    @Override // com.byazt.p772xn.InterfaceC10806vf
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo41684vf(String str, byte[] bArr) throws Throwable {
        Closeable closeable;
        C8926vf.vf vfVarM41711a;
        C8926vf c8926vf = this.f39566a;
        if (c8926vf == null || bArr == null || str == null) {
            return false;
        }
        Closeable closeable2 = null;
        C8926vf.vf vfVar = null;
        try {
            try {
                vfVarM41711a = c8926vf.m41711a(str);
            } catch (IOException e) {
                e = e;
                closeable = null;
            }
            try {
                if (vfVarM41711a == null) {
                    C8826qa.m41121a("LruCountDiskCache", "save " + str + " failed for edit null");
                    C7503a.m32099vf(null);
                    return false;
                }
                OutputStream outputStreamM41735vf = vfVarM41711a.m41735vf(0);
                if (outputStreamM41735vf != C8926vf.f39576t) {
                    outputStreamM41735vf.write(bArr);
                    vfVarM41711a.m41736vf();
                    this.f39566a.m41714vf();
                    C7503a.m32099vf(outputStreamM41735vf);
                    return true;
                }
                C8826qa.m41121a("LruCountDiskCache", "save " + str + " failed for null OutputStream");
                C7503a.m32099vf(outputStreamM41735vf);
                return false;
            } catch (IOException e2) {
                e = e2;
                closeable = null;
                vfVar = vfVarM41711a;
                try {
                    C8826qa.m41121a("LruCountDiskCache", e.toString());
                    if (vfVar != null) {
                        try {
                            vfVar.m41734a();
                        } catch (IOException unused) {
                        }
                    }
                    C7503a.m32099vf(closeable);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    closeable2 = closeable;
                    C7503a.m32099vf(closeable2);
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            C7503a.m32099vf(closeable2);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // com.byazt.p772xn.InterfaceC10806vf
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public byte[] mo41681vf(String str) throws Throwable {
        Closeable closeable;
        ?? r8;
        ByteArrayOutputStream byteArrayOutputStream;
        ?? r82;
        ?? r83;
        C8926vf c8926vf = this.f39566a;
        ?? r2 = 0;
        if (c8926vf != null) {
            try {
                if (str != 0) {
                    try {
                        C8926vf.t tVarM41713vf = c8926vf.m41713vf((String) str);
                        if (tVarM41713vf == null) {
                            C7503a.m32099vf(null);
                            C7503a.m32099vf(null);
                            return null;
                        }
                        str = tVarM41713vf.m41730vf(0);
                        if (str != 0) {
                            try {
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                try {
                                    byte[] bArr = new byte[1024];
                                    while (true) {
                                        int i = str.read(bArr);
                                        if (i == -1) {
                                            break;
                                        }
                                        byteArrayOutputStream.write(bArr, 0, i);
                                    }
                                } catch (IOException e) {
                                    e = e;
                                    r82 = str;
                                } catch (OutOfMemoryError e2) {
                                    e = e2;
                                    r8 = str;
                                    C8826qa.m41121a("LruCountDiskCache", e.toString());
                                    r83 = r8;
                                    C7503a.m32099vf(r83);
                                    C7503a.m32099vf(byteArrayOutputStream);
                                    return null;
                                }
                            } catch (IOException e3) {
                                e = e3;
                                byteArrayOutputStream = null;
                                r82 = str;
                            } catch (OutOfMemoryError e4) {
                                e = e4;
                                byteArrayOutputStream = null;
                                r8 = str;
                                C8826qa.m41121a("LruCountDiskCache", e.toString());
                                r83 = r8;
                                C7503a.m32099vf(r83);
                                C7503a.m32099vf(byteArrayOutputStream);
                                return null;
                            } catch (Throwable th) {
                                th = th;
                                closeable = null;
                                r2 = str;
                                C7503a.m32099vf(r2);
                                C7503a.m32099vf(closeable);
                                throw th;
                            }
                        } else {
                            byteArrayOutputStream = null;
                        }
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        C7503a.m32099vf(str);
                        C7503a.m32099vf(byteArrayOutputStream);
                        return byteArray;
                    } catch (IOException e5) {
                        e = e5;
                        r82 = 0;
                        byteArrayOutputStream = null;
                    } catch (OutOfMemoryError e6) {
                        e = e6;
                        r8 = 0;
                        byteArrayOutputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        closeable = null;
                        C7503a.m32099vf(r2);
                        C7503a.m32099vf(closeable);
                        throw th;
                    }
                    C8826qa.m41121a("LruCountDiskCache", e.toString());
                    r83 = r82;
                    C7503a.m32099vf(r83);
                    C7503a.m32099vf(byteArrayOutputStream);
                    return null;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        return null;
    }

    @Override // com.byazt.p772xn.InterfaceC10806vf
    /* JADX INFO: renamed from: vf */
    public void mo41682vf() {
        try {
            this.f39566a.delete();
        } catch (IOException e) {
            C8826qa.w("LruCountDiskCache", e);
        }
    }

    @Override // com.byazt.p772xn.InterfaceC10806vf
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public boolean mo41678a(String str) {
        try {
            try {
                C8926vf.t tVarM41713vf = this.f39566a.m41713vf(str);
                boolean z = tVarM41713vf != null;
                C7503a.m32099vf(tVarM41713vf);
                return z;
            } catch (IOException e) {
                C8826qa.m41121a("LruCountDiskCache", e.getMessage());
                C7503a.m32099vf(null);
                return false;
            }
        } catch (Throwable th) {
            C7503a.m32099vf(null);
            throw th;
        }
    }

    @Override // com.byazt.p772xn.InterfaceC10806vf
    /* JADX INFO: renamed from: vf */
    public void mo41683vf(double d) {
        this.f39566a.m41715vf((long) (this.f39567vf * d));
    }
}
