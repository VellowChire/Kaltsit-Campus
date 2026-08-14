package com.p1574uc.webview.base.zip;

import android.content.Context;
import com.p1574uc.webview.base.ErrorCode;
import com.p1574uc.webview.base.GlobalSettings;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.base.UCKnownException;
import com.p1574uc.webview.base.p1576io.C23698b;
import com.p1574uc.webview.base.p1576io.C23699c;
import com.p1574uc.webview.base.p1576io.C23700d;
import com.p1574uc.webview.base.p1576io.PathUtils;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: renamed from: com.uc.webview.base.zip.a */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23713a {

    /* JADX INFO: renamed from: a */
    public static final Set<String> f74166a = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: b */
    public final Context f74167b;

    /* JADX INFO: renamed from: c */
    public final File f74168c;

    /* JADX INFO: renamed from: d */
    public final File f74169d;

    /* JADX INFO: renamed from: e */
    public final C23699c f74170e;

    /* JADX INFO: renamed from: f */
    public final C23698b f74171f;

    /* JADX INFO: renamed from: g */
    public final boolean f74172g = GlobalSettings.getBoolValue(93);

    public C23713a(Context context, File file, File file2) {
        this.f74167b = context;
        this.f74168c = file;
        this.f74169d = file2;
        this.f74170e = PathUtils.m81597a(file2);
        this.f74171f = PathUtils.m81596a(context, "UnZipper");
    }

    /* JADX INFO: renamed from: a */
    public static boolean m81703a(File file) {
        return file != null && file.isDirectory() && f74166a.contains(file.getAbsolutePath());
    }

    /* JADX INFO: renamed from: a */
    public static void m81702a(File file, File file2) {
        if (file.equals(file2)) {
            return;
        }
        try {
            if (file.listFiles() == null) {
                ErrorCode.DECOMPRESS_FINISH_BUT_NO_FILES.report();
            }
            int i = 0;
            if (file2.exists()) {
                C23700d.m81638a("UnZipper", file2, false, (ArrayList<File>) null);
            }
            if (file2.exists()) {
                File file3 = new File(file2.getAbsolutePath() + "-td");
                File file4 = file3;
                while (file4.exists() && (i = i + 1) < 5) {
                    file4 = new File(file3 + String.valueOf(i));
                }
                boolean zRenameTo = file2.renameTo(file4);
                StringBuilder sb = new StringBuilder();
                C23700d.m81639a(sb, file4);
                Log.m81515d("UnZipper", "moveFiles target exception " + zRenameTo + " {" + sb.toString() + "\n}");
            }
            String str = "moveFiles [" + file.getAbsolutePath() + "] to [" + file2.getAbsolutePath() + "]";
            if (!file.renameTo(file2)) {
                Log.m81517e("UnZipper", "failed ".concat(String.valueOf(str)));
                ErrorCode.DECOMPRESS_RENAME_FAILED.report();
            } else {
                Log.m81519i("UnZipper", str);
            }
            C23700d.m81637a("UnZipper", file);
        } catch (Throwable th) {
            C23700d.m81637a("UnZipper", file);
            throw th;
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.base.zip.a$a */
    /* JADX INFO: compiled from: U4Source */
    public class a {

        /* JADX INFO: renamed from: b */
        private File f74174b;

        /* JADX INFO: renamed from: c */
        private File f74175c;

        public a(File file, File file2) {
            this.f74174b = file;
            this.f74175c = file2;
        }

        /* JADX WARN: Removed duplicated region for block: B:42:0x00d4  */
        /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean m81704a() {
            BufferedOutputStream bufferedOutputStream;
            ZipInputStream zipInputStream = null;
            BufferedOutputStream bufferedOutputStream2 = null;
            try {
                try {
                    ZipInputStream zipInputStream2 = new ZipInputStream(new BufferedInputStream(new FileInputStream(this.f74174b)));
                    int i = 0;
                    int i2 = 0;
                    while (true) {
                        try {
                            try {
                                ZipEntry nextEntry = zipInputStream2.getNextEntry();
                                if (nextEntry == null) {
                                    break;
                                }
                                byte[] bArr = new byte[4096];
                                String name = nextEntry.getName();
                                if (name.contains("..")) {
                                    Log.m81517e("UnZipper", String.format("Zip entry [%s] not valid.", name));
                                    ErrorCode.DECOMPRESS_UNTRUSTED_DIR_TRAVERSAL.report();
                                }
                                File file = new File(this.f74175c.getAbsolutePath() + "/" + name);
                                if (name.endsWith("/") || name.endsWith("\\")) {
                                    C23700d.m81633a(file);
                                } else {
                                    C23700d.m81633a(new File(file.getParent()));
                                    bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file), 4096);
                                    while (true) {
                                        try {
                                            int i3 = zipInputStream2.read(bArr, 0, 4096);
                                            if (i3 == -1) {
                                                break;
                                            }
                                            bufferedOutputStream.write(bArr, 0, i3);
                                            i2 += i3;
                                            if (i2 > 1073741824) {
                                                ErrorCode.DECOMPRESS_CONTENTS_TOO_BIG.report();
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            zipInputStream = zipInputStream2;
                                            new UCKnownException(th);
                                            C23700d.m81636a(zipInputStream);
                                            bufferedOutputStream2 = bufferedOutputStream;
                                            if (bufferedOutputStream2 == null) {
                                            }
                                        }
                                    }
                                    bufferedOutputStream.flush();
                                    bufferedOutputStream.close();
                                    zipInputStream2.closeEntry();
                                    i++;
                                    if (i > 1024) {
                                        ErrorCode.DECOMPRESS_FILES_TOO_MANY.report();
                                    }
                                    bufferedOutputStream2 = bufferedOutputStream;
                                }
                            } catch (UCKnownException e) {
                                throw e;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            bufferedOutputStream = bufferedOutputStream2;
                        }
                    }
                    C23700d.m81636a(zipInputStream2);
                } catch (Throwable th3) {
                    C23700d.m81636a((Closeable) null);
                    throw th3;
                }
            } catch (UCKnownException e2) {
                throw e2;
            } catch (Throwable th4) {
                th = th4;
                bufferedOutputStream = null;
            }
            if (bufferedOutputStream2 == null) {
                return true;
            }
            Log.m81517e("UnZipper", "No entry exists in zip file:" + this.f74174b.getAbsolutePath());
            ErrorCode.DECOMPRESS_INVALID_ZIP_FILE.report();
            return true;
        }
    }
}
