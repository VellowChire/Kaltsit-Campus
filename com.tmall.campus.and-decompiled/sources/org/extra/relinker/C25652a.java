package org.extra.relinker;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.extra.relinker.AbstractC25654c;

/* JADX INFO: renamed from: org.extra.relinker.a */
/* JADX INFO: loaded from: classes8.dex */
public class C25652a implements AbstractC25654c.a {

    /* JADX INFO: renamed from: org.extra.relinker.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public ZipFile f78486a;

        /* JADX INFO: renamed from: b */
        public ZipEntry f78487b;

        public a(ZipFile zipFile, ZipEntry zipEntry) {
            this.f78486a = zipFile;
            this.f78487b = zipEntry;
        }
    }

    /* JADX INFO: renamed from: a */
    public final String[] m86648a(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr == null || strArr.length == 0) {
            return new String[]{applicationInfo.sourceDir};
        }
        String[] strArr2 = new String[strArr.length + 1];
        strArr2[0] = applicationInfo.sourceDir;
        System.arraycopy(strArr, 0, strArr2, 1, strArr.length);
        return strArr2;
    }

    /* JADX INFO: renamed from: a */
    public final a m86645a(Context context, String[] strArr, String str, C25655d c25655d) {
        ZipFile zipFile = null;
        for (String str2 : m86648a(context)) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                if (i >= 5) {
                    break;
                }
                try {
                    zipFile = new ZipFile(new File(str2), 1);
                    break;
                } catch (IOException unused) {
                    i = i2;
                }
            }
            if (zipFile != null) {
                int i3 = 0;
                while (true) {
                    int i4 = i3 + 1;
                    if (i3 < 5) {
                        for (String str3 : strArr) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("lib");
                            char c = File.separatorChar;
                            sb.append(c);
                            sb.append(str3);
                            sb.append(c);
                            sb.append(str);
                            String string = sb.toString();
                            c25655d.m86663a("Looking for %s in APK %s...", string, str2);
                            ZipEntry entry = zipFile.getEntry(string);
                            if (entry != null) {
                                return new a(zipFile, entry);
                            }
                        }
                        i3 = i4;
                    } else {
                        try {
                            zipFile.close();
                            break;
                        } catch (IOException unused2) {
                        }
                    }
                }
            }
        }
        return null;
    }

    @Override // org.extra.relinker.AbstractC25654c.a
    /* JADX INFO: renamed from: a */
    public void mo86646a(Context context, String[] strArr, String str, File file, C25655d c25655d) throws Throwable {
        InputStream inputStream;
        FileOutputStream fileOutputStream;
        a aVar = null;
        closeable = null;
        Closeable closeable = null;
        try {
            a aVarM86645a = m86645a(context, strArr, str, c25655d);
            try {
                if (aVarM86645a == null) {
                    throw new C25653b(str);
                }
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    if (i < 5) {
                        c25655d.m86663a("Found %s! Extracting...", str);
                        try {
                            if (file.exists() || file.createNewFile()) {
                                try {
                                    inputStream = aVarM86645a.f78486a.getInputStream(aVarM86645a.f78487b);
                                    try {
                                        fileOutputStream = new FileOutputStream(file);
                                    } catch (FileNotFoundException unused) {
                                        fileOutputStream = null;
                                        m86647a(inputStream);
                                        m86647a(fileOutputStream);
                                        i = i2;
                                    } catch (IOException unused2) {
                                        fileOutputStream = null;
                                        m86647a(inputStream);
                                        m86647a(fileOutputStream);
                                        i = i2;
                                    } catch (Throwable th) {
                                        th = th;
                                    }
                                    try {
                                        long jM86644a = m86644a(inputStream, fileOutputStream);
                                        fileOutputStream.getFD().sync();
                                        if (jM86644a != file.length()) {
                                            m86647a(inputStream);
                                            m86647a(fileOutputStream);
                                        } else {
                                            m86647a(inputStream);
                                            m86647a(fileOutputStream);
                                            file.setReadable(true, false);
                                            file.setExecutable(true, false);
                                            file.setWritable(true);
                                            try {
                                                ZipFile zipFile = aVarM86645a.f78486a;
                                                if (zipFile != null) {
                                                    zipFile.close();
                                                    return;
                                                }
                                                return;
                                            } catch (IOException unused3) {
                                                return;
                                            }
                                        }
                                    } catch (FileNotFoundException unused4) {
                                        m86647a(inputStream);
                                        m86647a(fileOutputStream);
                                    } catch (IOException unused5) {
                                        m86647a(inputStream);
                                        m86647a(fileOutputStream);
                                    } catch (Throwable th2) {
                                        th = th2;
                                        closeable = fileOutputStream;
                                        m86647a(inputStream);
                                        m86647a(closeable);
                                        throw th;
                                    }
                                } catch (FileNotFoundException unused6) {
                                    inputStream = null;
                                } catch (IOException unused7) {
                                    inputStream = null;
                                } catch (Throwable th3) {
                                    th = th3;
                                    inputStream = null;
                                }
                            }
                        } catch (IOException unused8) {
                        }
                        i = i2;
                    } else {
                        c25655d.m86662a("FATAL! Couldn't extract the library from the APK!");
                        try {
                            ZipFile zipFile2 = aVarM86645a.f78486a;
                            if (zipFile2 != null) {
                                zipFile2.close();
                                return;
                            }
                            return;
                        } catch (IOException unused9) {
                            return;
                        }
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                aVar = aVarM86645a;
                if (aVar != null) {
                    try {
                        ZipFile zipFile3 = aVar.f78486a;
                        if (zipFile3 != null) {
                            zipFile3.close();
                        }
                    } catch (IOException unused10) {
                    }
                }
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* JADX INFO: renamed from: a */
    public final long m86644a(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[4096];
        long j = 0;
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                outputStream.flush();
                return j;
            }
            outputStream.write(bArr, 0, i);
            j += (long) i;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m86647a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }
}
