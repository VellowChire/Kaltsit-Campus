package com.byazt.p720vi;

import android.text.TextUtils;
import com.byazt.p378fv.AbstractC7894h;
import com.byazt.p378fv.AbstractC7901qa;
import com.byazt.p378fv.C7898l;
import com.byazt.p378fv.C7904w;
import com.byazt.p378fv.InterfaceC7889a;
import com.byazt.p378fv.InterfaceC7902t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p573ou.C9369i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p682tq.AbstractC10149vf;
import com.byazt.p809zf.C11065a;
import com.taobao.login4android.qrcode.result.Result;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.network.util.Constants;

/* JADX INFO: renamed from: com.byazt.vi.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 429, 63})
public class C10336a extends AbstractC10337dt {

    /* JADX INFO: renamed from: a */
    public File f46963a;

    /* JADX INFO: renamed from: vf */
    public File f46964vf;

    public C10336a(C7898l c7898l) {
        super(c7898l);
    }

    public C10336a(C7898l c7898l, String str, String str2, String str3) {
        super(c7898l);
        m50510vf(str);
        m50501vf(str2, str3);
    }

    /* JADX INFO: renamed from: vf */
    public void m50501vf(String str, String str2) {
        File file = new File(str);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        this.f46964vf = new File(str, str2);
        this.f46963a = new File(str, str2 + ".temp");
    }

    /* JADX INFO: renamed from: vf */
    public void m50500vf(final AbstractC10149vf abstractC10149vf) {
        File file = this.f46964vf;
        if (file == null || this.f46963a == null) {
            if (abstractC10149vf != null) {
                abstractC10149vf.mo28624vf(this, new IOException("File info is null, please exec setFileInfo(String dir, String fileName)"));
                return;
            }
            return;
        }
        if (file.exists() && this.f46964vf.length() != 0 && abstractC10149vf != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C11065a c11065a = new C11065a(true, 200, Result.MSG_SUCCESS, null, null, jCurrentTimeMillis, jCurrentTimeMillis);
            c11065a.m53984vf(this.f46964vf);
            abstractC10149vf.mo28623vf(this, c11065a);
            return;
        }
        long length = this.f46963a.length();
        final long j = length >= 0 ? length : 0L;
        AbstractC7894h.vf vfVar = new AbstractC7894h.vf();
        vfVar.m34926vf((Object) m50502a());
        m50504a("Range", "bytes=" + j + "-");
        if (TextUtils.isEmpty(this.f46974w)) {
            abstractC10149vf.mo28624vf(this, new IOException("Url is Empty"));
            return;
        }
        try {
            vfVar.m34927vf(this.f46974w);
            m50509vf(vfVar);
            this.f46972t.mo34934vf(vfVar.m34921vf().m34920a()).mo34894vf(new InterfaceC7902t() { // from class: com.byazt.vi.a.1
                @Override // com.byazt.p378fv.InterfaceC7902t
                public void onFailure(InterfaceC7889a interfaceC7889a, IOException iOException) {
                    AbstractC10149vf abstractC10149vf2 = abstractC10149vf;
                    if (abstractC10149vf2 != null) {
                        abstractC10149vf2.mo28624vf(C10336a.this, iOException);
                    }
                    C10336a.this.m50492i();
                }

                /* JADX WARN: Removed duplicated region for block: B:136:0x0187 A[EDGE_INSN: B:136:0x0187->B:67:0x0187 BREAK  A[LOOP:1: B:54:0x0153->B:66:0x0183], SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:56:0x015b  */
                /* JADX WARN: Removed duplicated region for block: B:69:0x018c A[Catch: all -> 0x0174, TryCatch #3 {all -> 0x0174, blocks: (B:57:0x0163, B:59:0x0169, B:65:0x0179, B:69:0x018c, B:72:0x0198, B:74:0x01a2, B:76:0x01ae, B:78:0x01ba, B:79:0x01c9, B:80:0x01d6, B:84:0x01f2), top: B:119:0x0163 }] */
                /* JADX WARN: Removed duplicated region for block: B:80:0x01d6 A[Catch: all -> 0x0174, TryCatch #3 {all -> 0x0174, blocks: (B:57:0x0163, B:59:0x0169, B:65:0x0179, B:69:0x018c, B:72:0x0198, B:74:0x01a2, B:76:0x01ae, B:78:0x01ba, B:79:0x01c9, B:80:0x01d6, B:84:0x01f2), top: B:119:0x0163 }] */
                /* JADX WARN: Removed duplicated region for block: B:82:0x01ef  */
                /* JADX WARN: Removed duplicated region for block: B:83:0x01f1  */
                @Override // com.byazt.p378fv.InterfaceC7902t
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void onResponse(InterfaceC7889a interfaceC7889a, AbstractC7901qa abstractC7901qa) throws IOException {
                    RandomAccessFile randomAccessFile;
                    long j2;
                    byte[] bArr;
                    int i;
                    int i2;
                    InputStream inputStream;
                    if (abstractC10149vf == null) {
                        return;
                    }
                    HashMap map = new HashMap();
                    if (abstractC7901qa == null) {
                        return;
                    }
                    C7904w c7904wMo34992mj = abstractC7901qa.mo34992mj();
                    if (c7904wMo34992mj != null) {
                        for (int i3 = 0; i3 < c7904wMo34992mj.m35003vf(); i3++) {
                            map.put(c7904wMo34992mj.m35004vf(i3), c7904wMo34992mj.m35001a(i3));
                        }
                    }
                    C11065a c11065a2 = new C11065a(abstractC7901qa.mo34990dt(), abstractC7901qa.mo34993t(), abstractC7901qa.mo34991i(), map, null, abstractC7901qa.mo34989a(), abstractC7901qa.mo34994vf());
                    if (abstractC7901qa.mo34990dt()) {
                        long jMo34899vf = abstractC7901qa.mo34997w().mo34899vf();
                        if (jMo34899vf <= 0) {
                            jMo34899vf = C10336a.m50493mj(map);
                        }
                        boolean zM50497w = C10336a.m50497w(map);
                        int i4 = -1;
                        if (zM50497w) {
                            jMo34899vf += j;
                            String str = (String) map.get("Content-Range");
                            if (!TextUtils.isEmpty(str)) {
                                String str2 = "bytes " + j + "-" + (jMo34899vf - 1);
                                if (TextUtils.indexOf(str, str2) == -1) {
                                    C10336a.this.m50492i();
                                    abstractC10149vf.mo28624vf(C10336a.this, new IOException("The Content-Range Header is invalid Assume[" + str2 + "] vs Real[" + str + "], please remove the temporary file [" + C10336a.this.f46963a + "]."));
                                    return;
                                }
                            }
                        }
                        if (jMo34899vf > 0 && C10336a.this.f46963a.exists() && C10336a.this.f46963a.length() == jMo34899vf) {
                            C10336a c10336a = C10336a.this;
                            if (!c10336a.f46963a.renameTo(c10336a.f46964vf)) {
                                abstractC10149vf.mo28624vf(C10336a.this, new IOException("Rename fail"));
                                return;
                            } else {
                                c11065a2.m53984vf(C10336a.this.f46964vf);
                                abstractC10149vf.mo28623vf(C10336a.this, c11065a2);
                                return;
                            }
                        }
                        InputStream inputStreamMo34898t = null;
                        try {
                            randomAccessFile = new RandomAccessFile(C10336a.this.f46963a, "rw");
                        } catch (Throwable unused) {
                            randomAccessFile = null;
                        }
                        if (zM50497w) {
                            randomAccessFile.seek(j);
                            j2 = j;
                            try {
                                inputStreamMo34898t = abstractC7901qa.mo34997w().mo34898t();
                                if (C10336a.m50498y(map) && !(inputStreamMo34898t instanceof GZIPInputStream)) {
                                    inputStreamMo34898t = new GZIPInputStream(inputStreamMo34898t);
                                }
                                try {
                                    bArr = new byte[16384];
                                    long j3 = 0;
                                    i = 0;
                                    while (true) {
                                        i2 = inputStreamMo34898t.read(bArr, i, 16384 - i);
                                        if (i2 != i4) {
                                            break;
                                        }
                                        i += i2;
                                        inputStream = inputStreamMo34898t;
                                        j3 += (long) i2;
                                        try {
                                            if (j3 % 16384 == 0 || j3 == jMo34899vf - j) {
                                                randomAccessFile.seek(j2);
                                                randomAccessFile.write(bArr, 0, i);
                                                j2 += (long) i;
                                                i = 0;
                                            }
                                            inputStreamMo34898t = inputStream;
                                            i4 = -1;
                                        } catch (Throwable th) {
                                            th = th;
                                            inputStreamMo34898t = inputStream;
                                            try {
                                                C8826qa.m41139vf(th);
                                                abstractC10149vf.mo28624vf(C10336a.this, new IOException(th.getMessage()));
                                                if (!zM50497w) {
                                                    C10336a.this.m50492i();
                                                }
                                                if (inputStreamMo34898t != null) {
                                                    try {
                                                        inputStreamMo34898t.close();
                                                    } catch (Throwable unused2) {
                                                    }
                                                }
                                                try {
                                                    randomAccessFile.close();
                                                    return;
                                                } catch (Throwable unused3) {
                                                    return;
                                                }
                                            } finally {
                                            }
                                        }
                                    }
                                    InputStream inputStream2 = inputStreamMo34898t;
                                    if (!zM50497w) {
                                        jMo34899vf = C10336a.this.f46963a.length();
                                    }
                                    if (jMo34899vf <= 0 && C10336a.this.f46963a.exists() && C10336a.this.f46963a.length() == jMo34899vf) {
                                        C10336a c10336a2 = C10336a.this;
                                        if (!c10336a2.f46963a.renameTo(c10336a2.f46964vf)) {
                                            abstractC10149vf.mo28624vf(C10336a.this, new IOException("Rename fail"));
                                        } else {
                                            c11065a2.m53984vf(C10336a.this.f46964vf);
                                            abstractC10149vf.mo28623vf(C10336a.this, c11065a2);
                                        }
                                    } else {
                                        AbstractC10149vf abstractC10149vf2 = abstractC10149vf;
                                        C10336a c10336a3 = C10336a.this;
                                        StringBuilder sb = new StringBuilder(" tempFile.length() == fileSize is");
                                        sb.append(C10336a.this.f46963a.length() != jMo34899vf);
                                        abstractC10149vf2.mo28624vf(c10336a3, new IOException(sb.toString()));
                                    }
                                    try {
                                        inputStream2.close();
                                    } catch (Throwable unused4) {
                                    }
                                    try {
                                        randomAccessFile.close();
                                    } catch (Throwable unused5) {
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else {
                            randomAccessFile.setLength(0L);
                            j2 = 0;
                            inputStreamMo34898t = abstractC7901qa.mo34997w().mo34898t();
                            if (C10336a.m50498y(map)) {
                                inputStreamMo34898t = new GZIPInputStream(inputStreamMo34898t);
                            }
                            bArr = new byte[16384];
                            long j32 = 0;
                            i = 0;
                            while (true) {
                                i2 = inputStreamMo34898t.read(bArr, i, 16384 - i);
                                if (i2 != i4) {
                                }
                                inputStreamMo34898t = inputStream;
                                i4 = -1;
                            }
                            InputStream inputStream22 = inputStreamMo34898t;
                            if (!zM50497w) {
                            }
                            if (jMo34899vf <= 0) {
                                AbstractC10149vf abstractC10149vf22 = abstractC10149vf;
                                C10336a c10336a32 = C10336a.this;
                                StringBuilder sb2 = new StringBuilder(" tempFile.length() == fileSize is");
                                sb2.append(C10336a.this.f46963a.length() != jMo34899vf);
                                abstractC10149vf22.mo28624vf(c10336a32, new IOException(sb2.toString()));
                            }
                            inputStream22.close();
                            randomAccessFile.close();
                        }
                    } else {
                        abstractC10149vf.mo28623vf(C10336a.this, c11065a2);
                    }
                }
            });
        } catch (IllegalArgumentException unused) {
            abstractC10149vf.mo28624vf(this, new IOException("Url is not a valid HTTP or HTTPS URL"));
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0250 A[Catch: all -> 0x0232, TryCatch #11 {all -> 0x0232, blocks: (B:87:0x021f, B:94:0x023f, B:103:0x025a, B:105:0x0262, B:107:0x026c, B:109:0x0276, B:113:0x0282, B:117:0x0299, B:121:0x02ad, B:100:0x0250), top: B:195:0x021f }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02da A[Catch: all -> 0x02de, TryCatch #18 {all -> 0x02de, blocks: (B:127:0x02d3, B:129:0x02da, B:132:0x02e0), top: B:208:0x02d3, outer: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x023d A[EDGE_INSN: B:211:0x023d->B:93:0x023d BREAK  A[LOOP:1: B:76:0x01f5->B:88:0x022b], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x023f A[Catch: all -> 0x0232, TryCatch #11 {all -> 0x0232, blocks: (B:87:0x021f, B:94:0x023f, B:103:0x025a, B:105:0x0262, B:107:0x026c, B:109:0x0276, B:113:0x0282, B:117:0x0299, B:121:0x02ad, B:100:0x0250), top: B:195:0x021f }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0247  */
    @Override // com.byazt.p720vi.AbstractC10337dt
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C11065a mo50499vf() {
        long j;
        RandomAccessFile randomAccessFile;
        long j2;
        Throwable th;
        byte[] bArr;
        int i;
        long j3;
        String str;
        int i2;
        InputStream inputStream;
        boolean z;
        long j4;
        File file = this.f46964vf;
        if (file == null || this.f46963a == null) {
            StringBuilder sb = new StringBuilder("file == null: ");
            sb.append(this.f46964vf == null);
            sb.append(" tempFile == null: ");
            sb.append(this.f46963a == null);
            return new C11065a(false, -10, sb.toString(), null, null, 0L, 0L);
        }
        if (file.exists() && this.f46964vf.length() != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C11065a c11065a = new C11065a(true, 200, Result.MSG_SUCCESS, null, null, jCurrentTimeMillis, jCurrentTimeMillis);
            c11065a.m53984vf(this.f46964vf);
            return c11065a;
        }
        long length = this.f46963a.length();
        if (length < 0) {
            length = 0;
        }
        AbstractC7894h.vf vfVar = new AbstractC7894h.vf();
        vfVar.m34926vf((Object) m50502a());
        m50504a("Range", "bytes=" + length + "-");
        String str2 = "DownloadExecutor";
        if (TextUtils.isEmpty(this.f46974w)) {
            C8826qa.m41125dt("DownloadExecutor", "execute: Url is Empty");
            return new C11065a(false, -9, "url is Empty", null, null, 0L, 0L);
        }
        try {
            vfVar.m34927vf(this.f46974w);
            m50509vf(vfVar);
            try {
                AbstractC7901qa abstractC7901qaMo34890a = this.f46972t.mo34934vf(vfVar.m34921vf().m34920a()).mo34890a();
                if (abstractC7901qaMo34890a == null || !abstractC7901qaMo34890a.mo34990dt()) {
                    return new C11065a(false, abstractC7901qaMo34890a == null ? -2 : abstractC7901qaMo34890a.mo34993t(), abstractC7901qaMo34890a == null ? "ok response is null" : abstractC7901qaMo34890a.mo34991i(), null, null, 0L, 0L);
                }
                HashMap map = new HashMap();
                C7904w c7904wMo34992mj = abstractC7901qaMo34890a.mo34992mj();
                if (c7904wMo34992mj != null) {
                    for (int i3 = 0; i3 < c7904wMo34992mj.m35003vf(); i3++) {
                        map.put(c7904wMo34992mj.m35004vf(i3), c7904wMo34992mj.m35001a(i3));
                    }
                }
                C11065a c11065a2 = new C11065a(abstractC7901qaMo34890a.mo34990dt(), abstractC7901qaMo34890a.mo34993t(), abstractC7901qaMo34890a.mo34991i(), map, null, abstractC7901qaMo34890a.mo34989a(), abstractC7901qaMo34890a.mo34994vf());
                long jMo34899vf = abstractC7901qaMo34890a.mo34997w().mo34899vf();
                if (jMo34899vf <= 0) {
                    jMo34899vf = m50493mj(map);
                }
                long length2 = this.f46963a.length();
                boolean zM50497w = m50497w(map);
                if (zM50497w) {
                    jMo34899vf += length2;
                    String str3 = (String) map.get("Content-Range");
                    if (!TextUtils.isEmpty(str3)) {
                        String str4 = "bytes " + length2 + "-" + (jMo34899vf - 1);
                        if (TextUtils.indexOf(str3, str4) == -1) {
                            C9369i.m44277vf("DownloadExecutor", "execute: The Content-Range Header is invalid Assume[" + str4 + "] vs Real[" + str3 + "], please remove the temporary file [" + this.f46963a + "].");
                            m50492i();
                            return new C11065a(false, -7, "realRangeValue failed", null, null, 0L, 0L);
                        }
                    }
                    j = 0;
                } else {
                    j = 0;
                }
                if (jMo34899vf > j && this.f46963a.exists() && this.f46963a.length() == jMo34899vf) {
                    if (this.f46963a.renameTo(this.f46964vf)) {
                        c11065a2.m53984vf(this.f46964vf);
                        return c11065a2;
                    }
                    C9369i.m44277vf("DownloadExecutor", "Rename fail");
                    return new C11065a(false, -6, "rename failed", null, null, 0L, 0L);
                }
                InputStream inputStreamMo34898t = null;
                try {
                    randomAccessFile = new RandomAccessFile(this.f46963a, "rw");
                } catch (Throwable unused) {
                    randomAccessFile = null;
                }
                if (!zM50497w) {
                    randomAccessFile.setLength(0L);
                    j2 = 0;
                    inputStreamMo34898t = abstractC7901qaMo34890a.mo34997w().mo34898t();
                    if (m50498y(map)) {
                        inputStreamMo34898t = new GZIPInputStream(inputStreamMo34898t);
                    }
                    bArr = new byte[16384];
                    i = 0;
                    j3 = 0;
                    while (true) {
                        str = str2;
                        i2 = inputStreamMo34898t.read(bArr, i, 16384 - i);
                        inputStream = inputStreamMo34898t;
                        if (i2 != -1) {
                        }
                        str2 = str;
                        inputStreamMo34898t = inputStream;
                        j3 = j4;
                    }
                    if (i2 == 0) {
                    }
                    if (zM50497w) {
                        jMo34899vf = this.f46963a.length();
                    }
                    if (jMo34899vf > 0) {
                    }
                    StringBuilder sb2 = new StringBuilder(" tempFile.length() == fileSize is");
                    sb2.append(this.f46963a.length() != jMo34899vf ? true : z);
                    String string = sb2.toString();
                    C9369i.m44277vf(str, string);
                    C11065a c11065a3 = new C11065a(false, -4, string, null, null, 0L, 0L);
                    inputStream.close();
                    randomAccessFile.close();
                    return c11065a3;
                }
                randomAccessFile.seek(length);
                j2 = length;
                try {
                    inputStreamMo34898t = abstractC7901qaMo34890a.mo34997w().mo34898t();
                    if (m50498y(map) && !(inputStreamMo34898t instanceof GZIPInputStream)) {
                        inputStreamMo34898t = new GZIPInputStream(inputStreamMo34898t);
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    bArr = new byte[16384];
                    i = 0;
                    j3 = 0;
                    while (true) {
                        str = str2;
                        i2 = inputStreamMo34898t.read(bArr, i, 16384 - i);
                        inputStream = inputStreamMo34898t;
                        if (i2 != -1) {
                            break;
                        }
                        i += i2;
                        RandomAccessFile randomAccessFile2 = randomAccessFile;
                        long j5 = j3 + ((long) i2);
                        try {
                            if (j5 % 16384 == 0 || j5 == jMo34899vf - length) {
                                randomAccessFile = randomAccessFile2;
                                try {
                                    randomAccessFile.seek(j2);
                                    randomAccessFile.write(bArr, 0, i);
                                    j4 = j5;
                                    j2 += (long) i;
                                    i = 0;
                                } catch (Throwable th3) {
                                    th = th3;
                                    th = th;
                                    inputStreamMo34898t = inputStream;
                                    try {
                                        C8826qa.m41139vf(th);
                                        if (!zM50497w) {
                                        }
                                        C11065a c11065a4 = new C11065a(false, -3, "Error occured when FileRequest.parseHttpResponse", null, null, 0L, 0L, th);
                                        if (inputStreamMo34898t != null) {
                                        }
                                        try {
                                            randomAccessFile.close();
                                        } catch (Throwable unused2) {
                                        }
                                        return c11065a4;
                                    } catch (Throwable th4) {
                                        if (inputStreamMo34898t != null) {
                                            try {
                                                inputStreamMo34898t.close();
                                            } catch (Throwable unused3) {
                                            }
                                        }
                                        try {
                                            randomAccessFile.close();
                                            throw th4;
                                        } catch (Throwable unused4) {
                                            throw th4;
                                        }
                                    }
                                }
                            } else {
                                j4 = j5;
                                randomAccessFile = randomAccessFile2;
                            }
                            str2 = str;
                            inputStreamMo34898t = inputStream;
                            j3 = j4;
                        } catch (Throwable th5) {
                            th = th5;
                            randomAccessFile = randomAccessFile2;
                        }
                    }
                    if (i2 == 0) {
                        randomAccessFile.seek(j2);
                        z = false;
                        randomAccessFile.write(bArr, 0, i);
                    } else {
                        z = false;
                    }
                    if (zM50497w || length == 0) {
                        jMo34899vf = this.f46963a.length();
                    }
                    if (jMo34899vf > 0 || !this.f46963a.exists() || this.f46963a.length() != jMo34899vf) {
                        StringBuilder sb22 = new StringBuilder(" tempFile.length() == fileSize is");
                        sb22.append(this.f46963a.length() != jMo34899vf ? true : z);
                        String string2 = sb22.toString();
                        C9369i.m44277vf(str, string2);
                        C11065a c11065a32 = new C11065a(false, -4, string2, null, null, 0L, 0L);
                        try {
                            inputStream.close();
                        } catch (Throwable unused5) {
                        }
                        try {
                            randomAccessFile.close();
                        } catch (Throwable unused6) {
                        }
                        return c11065a32;
                    }
                    if (this.f46963a.renameTo(this.f46964vf)) {
                        c11065a2.m53984vf(this.f46964vf);
                        try {
                            inputStream.close();
                        } catch (Throwable unused7) {
                        }
                        try {
                            randomAccessFile.close();
                        } catch (Throwable unused8) {
                        }
                        return c11065a2;
                    }
                    C11065a c11065a5 = new C11065a(false, -5, "rename failed", null, null, 0L, 0L);
                    try {
                        inputStream.close();
                    } catch (Throwable unused9) {
                    }
                    try {
                        randomAccessFile.close();
                    } catch (Throwable unused10) {
                    }
                    return c11065a5;
                } catch (Throwable th6) {
                    th = th6;
                    th = th;
                    C8826qa.m41139vf(th);
                    if (!zM50497w) {
                        m50492i();
                    }
                    C11065a c11065a42 = new C11065a(false, -3, "Error occured when FileRequest.parseHttpResponse", null, null, 0L, 0L, th);
                    if (inputStreamMo34898t != null) {
                        try {
                            inputStreamMo34898t.close();
                        } catch (Throwable unused11) {
                        }
                    }
                    randomAccessFile.close();
                    return c11065a42;
                }
            } catch (IOException e) {
                C8826qa.m41139vf(e);
                m50492i();
                return new C11065a(false, -1, e.getMessage(), null, null, 0L, 0L, e);
            }
        } catch (IllegalArgumentException unused12) {
            C8826qa.m41125dt("DownloadExecutor", "Url is not a valid HTTP or HTTPS URL");
            return new C11065a(false, -8, "Url is not a valid HTTP or HTTPS URL", null, null, 0L, 0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static boolean m50497w(Map<String, String> map) {
        if (TextUtils.equals(map.get("Accept-Ranges"), "bytes") || TextUtils.equals(map.get("accept-ranges"), "bytes")) {
            return true;
        }
        String str = map.get("Content-Range");
        if (TextUtils.isEmpty(str)) {
            str = map.get("content-range");
        }
        return str != null && str.startsWith("bytes");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: mj */
    public static long m50493mj(Map<String, String> map) {
        String str;
        if (map.containsKey(HttpHeaderConstant.CONTENT_LENGTH)) {
            str = map.get(HttpHeaderConstant.CONTENT_LENGTH);
        } else {
            str = map.containsKey(Constants.Protocol.CONTENT_LENGTH) ? map.get(Constants.Protocol.CONTENT_LENGTH) : null;
        }
        if (TextUtils.isEmpty(str) || str == null) {
            return 0L;
        }
        try {
            return Long.valueOf(str).longValue();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static boolean m50498y(Map<String, String> map) {
        return TextUtils.equals(map.get(Constants.Protocol.CONTENT_ENCODING), "gzip");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m50492i() {
        try {
            this.f46964vf.delete();
        } catch (Throwable unused) {
        }
        try {
            this.f46963a.delete();
        } catch (Throwable unused2) {
        }
    }
}
