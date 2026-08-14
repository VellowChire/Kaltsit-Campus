package com.amap.api.col.p0933l;

import android.text.TextUtils;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.zip.CRC32;
import java.util.zip.CheckedInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: renamed from: com.amap.api.col.3l.bu */
/* JADX INFO: compiled from: UnZipFile.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3853bu {

    /* JADX INFO: renamed from: a */
    public b f6096a;

    /* JADX INFO: renamed from: com.amap.api.col.3l.bu$a */
    /* JADX INFO: compiled from: UnZipFile.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public boolean f6098a = false;
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.bu$c */
    /* JADX INFO: compiled from: UnZipFile.java */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo3603a();

        /* JADX INFO: renamed from: a */
        void mo3604a(long j);
    }

    public C3853bu(InterfaceC3850br interfaceC3850br, InterfaceC3849bq interfaceC3849bq) {
        this.f6096a = new b(interfaceC3850br, interfaceC3849bq);
    }

    /* JADX INFO: renamed from: a */
    public final void m3601a() {
        b bVar = this.f6096a;
        if (bVar != null) {
            bVar.m3611f();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3602b() {
        b bVar = this.f6096a;
        if (bVar != null) {
            m3596a(bVar);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m3596a(b bVar) {
        if (bVar == null) {
            return;
        }
        final InterfaceC3849bq interfaceC3849bqM3609d = bVar.m3609d();
        if (interfaceC3849bqM3609d != null) {
            interfaceC3849bqM3609d.mo3414p();
        }
        String strM3605a = bVar.m3605a();
        String strM3607b = bVar.m3607b();
        if (TextUtils.isEmpty(strM3605a) || TextUtils.isEmpty(strM3607b)) {
            if (bVar.m3610e().f6098a) {
                if (interfaceC3849bqM3609d != null) {
                    interfaceC3849bqM3609d.mo3416r();
                    return;
                }
                return;
            } else {
                if (interfaceC3849bqM3609d != null) {
                    interfaceC3849bqM3609d.mo3415q();
                    return;
                }
                return;
            }
        }
        File file = new File(strM3605a);
        if (!file.exists()) {
            if (bVar.m3610e().f6098a) {
                if (interfaceC3849bqM3609d != null) {
                    interfaceC3849bqM3609d.mo3416r();
                    return;
                }
                return;
            } else {
                if (interfaceC3849bqM3609d != null) {
                    interfaceC3849bqM3609d.mo3415q();
                    return;
                }
                return;
            }
        }
        File file2 = new File(strM3607b);
        if (!file2.exists()) {
            file2.mkdirs();
        }
        c cVar = new c() { // from class: com.amap.api.col.3l.bu.1
            @Override // com.amap.api.col.p0933l.C3853bu.c
            /* JADX INFO: renamed from: a */
            public final void mo3604a(long j) {
                try {
                    InterfaceC3849bq interfaceC3849bq = interfaceC3849bqM3609d;
                    if (interfaceC3849bq != null) {
                        interfaceC3849bq.mo3393a(j);
                    }
                } catch (Exception unused) {
                }
            }

            @Override // com.amap.api.col.p0933l.C3853bu.c
            /* JADX INFO: renamed from: a */
            public final void mo3603a() {
                InterfaceC3849bq interfaceC3849bq = interfaceC3849bqM3609d;
                if (interfaceC3849bq != null) {
                    interfaceC3849bq.mo3415q();
                }
            }
        };
        try {
            if (bVar.m3610e().f6098a && interfaceC3849bqM3609d != null) {
                interfaceC3849bqM3609d.mo3416r();
            }
            m3598a(file, file2, cVar, bVar);
            if (bVar.m3610e().f6098a) {
                if (interfaceC3849bqM3609d != null) {
                    interfaceC3849bqM3609d.mo3416r();
                }
            } else if (interfaceC3849bqM3609d != null) {
                interfaceC3849bqM3609d.mo3400b(bVar.m3608c());
            }
        } catch (Throwable unused) {
            if (bVar.m3610e().f6098a) {
                if (interfaceC3849bqM3609d != null) {
                    interfaceC3849bqM3609d.mo3416r();
                }
            } else if (interfaceC3849bqM3609d != null) {
                interfaceC3849bqM3609d.mo3415q();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m3598a(File file, File file2, c cVar, b bVar) throws Exception {
        StringBuffer stringBuffer = new StringBuffer();
        a aVarM3610e = bVar.m3610e();
        long size = 0;
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            CheckedInputStream checkedInputStream = new CheckedInputStream(fileInputStream, new CRC32());
            ZipInputStream zipInputStream = new ZipInputStream(checkedInputStream);
            while (true) {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry != null) {
                    if (aVarM3610e != null && aVarM3610e.f6098a) {
                        zipInputStream.closeEntry();
                        zipInputStream.close();
                        checkedInputStream.close();
                        fileInputStream.close();
                        break;
                    }
                    if (!nextEntry.isDirectory()) {
                        if (!m3600a(nextEntry.getName())) {
                            cVar.mo3603a();
                            break;
                        } else {
                            stringBuffer.append(nextEntry.getName());
                            stringBuffer.append(";");
                        }
                    }
                    size += nextEntry.getSize();
                    zipInputStream.closeEntry();
                } else {
                    break;
                }
            }
            bVar.m3606a(stringBuffer.toString());
            zipInputStream.close();
            checkedInputStream.close();
            fileInputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        long j = size;
        FileInputStream fileInputStream2 = new FileInputStream(file);
        CheckedInputStream checkedInputStream2 = new CheckedInputStream(fileInputStream2, new CRC32());
        ZipInputStream zipInputStream2 = new ZipInputStream(checkedInputStream2);
        m3599a(file2, zipInputStream2, j, cVar, aVarM3610e);
        zipInputStream2.close();
        checkedInputStream2.close();
        fileInputStream2.close();
    }

    /* JADX INFO: renamed from: a */
    public static void m3599a(File file, ZipInputStream zipInputStream, long j, c cVar, a aVar) throws Exception {
        int iM3595a = 0;
        while (true) {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            if (nextEntry == null) {
                return;
            }
            if (aVar != null && aVar.f6098a) {
                zipInputStream.closeEntry();
                return;
            }
            String str = file.getPath() + File.separator + nextEntry.getName();
            if (!m3600a(nextEntry.getName())) {
                if (cVar != null) {
                    cVar.mo3603a();
                    return;
                }
                return;
            } else {
                File file2 = new File(str);
                m3597a(file2);
                if (nextEntry.isDirectory()) {
                    file2.mkdirs();
                } else {
                    iM3595a += m3595a(file2, zipInputStream, iM3595a, j, cVar, aVar);
                }
                zipInputStream.closeEntry();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m3600a(String str) {
        return (str.contains("..") || str.contains("/") || str.contains("\\") || str.contains("%")) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public static int m3595a(File file, ZipInputStream zipInputStream, long j, long j2, c cVar, a aVar) throws Exception {
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
        byte[] bArr = new byte[1024];
        int i = 0;
        while (true) {
            int i2 = zipInputStream.read(bArr, 0, 1024);
            if (i2 != -1) {
                if (aVar != null && aVar.f6098a) {
                    bufferedOutputStream.close();
                    return i;
                }
                bufferedOutputStream.write(bArr, 0, i2);
                i += i2;
                if (j2 > 0 && cVar != null) {
                    long j3 = ((((long) i) + j) * 100) / j2;
                    if (aVar == null || !aVar.f6098a) {
                        cVar.mo3604a(j3);
                    }
                }
            } else {
                bufferedOutputStream.close();
                return i;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m3597a(File file) {
        File parentFile = file.getParentFile();
        if (parentFile.exists()) {
            return;
        }
        m3597a(parentFile);
        parentFile.mkdir();
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.bu$b */
    /* JADX INFO: compiled from: UnZipFile.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        public String f6099a;

        /* JADX INFO: renamed from: b */
        public String f6100b;

        /* JADX INFO: renamed from: c */
        public InterfaceC3849bq f6101c;

        /* JADX INFO: renamed from: d */
        public a f6102d = new a();

        /* JADX INFO: renamed from: e */
        public String f6103e;

        public b(InterfaceC3850br interfaceC3850br, InterfaceC3849bq interfaceC3849bq) {
            this.f6101c = null;
            this.f6099a = interfaceC3850br.mo3422x();
            this.f6100b = interfaceC3850br.mo3423y();
            this.f6101c = interfaceC3849bq;
        }

        /* JADX INFO: renamed from: a */
        public final void m3606a(String str) {
            if (str.length() > 1) {
                this.f6103e = str;
            }
        }

        /* JADX INFO: renamed from: a */
        public final String m3605a() {
            return this.f6099a;
        }

        /* JADX INFO: renamed from: b */
        public final String m3607b() {
            return this.f6100b;
        }

        /* JADX INFO: renamed from: c */
        public final String m3608c() {
            return this.f6103e;
        }

        /* JADX INFO: renamed from: d */
        public final InterfaceC3849bq m3609d() {
            return this.f6101c;
        }

        /* JADX INFO: renamed from: e */
        public final a m3610e() {
            return this.f6102d;
        }

        /* JADX INFO: renamed from: f */
        public final void m3611f() {
            this.f6102d.f6098a = true;
        }
    }
}
