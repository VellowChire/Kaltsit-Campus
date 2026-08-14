package com.byazt.p505ln;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.byazt.ln.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 236, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C8834y {
    /* JADX WARN: Removed duplicated region for block: B:10:0x0043  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static File m41187vf(Context context, boolean z, String str, String str2) {
        String strConcat;
        String str3;
        String strM41180a = m41180a(context);
        if (z) {
            strConcat = m41188vf(context) + "-" + str;
        } else {
            strConcat = "/".concat(String.valueOf(str));
        }
        if (strM41180a != null) {
            String str4 = File.separator;
            if (!strM41180a.endsWith(str4)) {
                str3 = strM41180a + str4;
            } else {
                str3 = "";
            }
        }
        String str5 = str3 + strConcat;
        File file = new File(str5);
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(str5, str2);
    }

    /* JADX INFO: renamed from: a */
    public static File m41179a(Context context, boolean z, String str, String str2) {
        String strM41184t = m41184t(context);
        if (z) {
            str = m41188vf(context) + "-" + str;
        }
        if (strM41184t != null) {
            String str3 = File.separator;
            if (!strM41184t.endsWith(str3)) {
                strM41184t = strM41184t + str3;
            }
        }
        String str4 = strM41184t + str;
        File file = new File(str4);
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(str4, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0038  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static File m41186vf(Context context, boolean z, String str) {
        String str2;
        String strM41180a = m41180a(context);
        if (z) {
            str = m41188vf(context) + "-" + str;
        }
        if (strM41180a != null) {
            String str3 = File.separator;
            if (!strM41180a.endsWith(str3)) {
                str2 = strM41180a + str3;
            } else {
                str2 = "";
            }
        }
        File file = new File(str2 + str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX INFO: renamed from: a */
    public static File m41178a(Context context, boolean z, String str) {
        String absolutePath = C8821mj.m41055a(context, false, null).getAbsolutePath();
        if (z) {
            str = m41188vf(context) + "-" + str;
        }
        if (absolutePath != null) {
            String str2 = File.separator;
            if (!absolutePath.endsWith(str2)) {
                absolutePath = absolutePath + str2;
            }
        }
        File file = new File(absolutePath + str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0032 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x002c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0022 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String m41180a(Context context) {
        boolean z;
        File fileM41056dt;
        if (context == null) {
            return null;
        }
        try {
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        if (!"mounted".equals(Environment.getExternalStorageState())) {
            if (Environment.isExternalStorageRemovable()) {
                z = false;
            }
            if (z) {
                fileM41056dt = null;
            } else {
                try {
                    fileM41056dt = C8821mj.m41056dt(context, false, null);
                } catch (Throwable unused) {
                    fileM41056dt = null;
                }
            }
            if (fileM41056dt == null) {
                try {
                    fileM41056dt = C8821mj.m41055a(context, false, null);
                } catch (Throwable unused2) {
                }
            }
            if (fileM41056dt != null) {
                return null;
            }
            return fileM41056dt.getPath();
        }
        z = true;
        if (z) {
        }
        if (fileM41056dt == null) {
        }
        if (fileM41056dt != null) {
        }
    }

    /* JADX INFO: renamed from: t */
    private static String m41184t(Context context) {
        File fileM41055a;
        if (context == null || (fileM41055a = C8821mj.m41055a(context, false, null)) == null) {
            return null;
        }
        return fileM41055a.getPath();
    }

    /* JADX INFO: renamed from: vf */
    public static List<File> m41189vf(File file) {
        LinkedList linkedList = new LinkedList();
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return linkedList;
        }
        List<File> listAsList = Arrays.asList(fileArrListFiles);
        Collections.sort(listAsList, new vf(null));
        return listAsList;
    }

    /* JADX INFO: renamed from: a */
    public static void m41181a(File file) throws IOException {
        if (file.exists()) {
            C8826qa.m41125dt("splashLoadAd", "update file modify time");
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (file.setLastModified(jCurrentTimeMillis)) {
                return;
            }
            m41183i(file);
            if (file.lastModified() < jCurrentTimeMillis) {
                C8826qa.m41121a("Files", "Last modified date " + new Date(file.lastModified()) + " is not set for file " + file.getAbsolutePath());
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m41185t(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isFile()) {
            try {
                file.delete();
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null && fileArrListFiles.length > 0) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    m41185t(file2);
                } else {
                    try {
                        file2.delete();
                    } catch (Throwable unused2) {
                    }
                }
            }
        }
        try {
            file.delete();
        } catch (Throwable unused3) {
        }
    }

    /* JADX INFO: renamed from: i */
    private static void m41183i(File file) throws IOException {
        RandomAccessFile randomAccessFile;
        long j;
        long length = file.length();
        if (length == 0) {
            m41190w(file);
            return;
        }
        try {
            randomAccessFile = new RandomAccessFile(file, "rwd");
            j = length - 1;
        } catch (Throwable unused) {
            randomAccessFile = null;
        }
        try {
            randomAccessFile.seek(j);
            byte b = randomAccessFile.readByte();
            randomAccessFile.seek(j);
            randomAccessFile.write(b);
            randomAccessFile.close();
        } catch (Throwable unused2) {
            if (randomAccessFile != null) {
                randomAccessFile.close();
            }
        }
    }

    /* JADX INFO: renamed from: w */
    private static void m41190w(File file) throws IOException {
        if (!file.delete() || !file.createNewFile()) {
            throw new IOException("Error recreate zero-size file ".concat(String.valueOf(file)));
        }
    }

    /* JADX INFO: renamed from: com.byazt.ln.y$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 236, MediaPlayer.MEDIA_PLAYER_OPTION_TT_HLS_DRM_TOKEN})
    public static final class vf implements Comparator<File> {
        private vf() {
        }

        /* JADX INFO: renamed from: vf */
        private int m41192vf(long j, long j2) {
            if (j < j2) {
                return -1;
            }
            return j == j2 ? 0 : 1;
        }

        public /* synthetic */ vf(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public int compare(File file, File file2) {
            return m41192vf(file.lastModified(), file2.lastModified());
        }
    }

    /* JADX INFO: renamed from: dt */
    public static byte[] m41182dt(File file) {
        FileInputStream fileInputStream;
        long length;
        Long lValueOf;
        if (file != null && file.isFile() && file.exists() && file.canRead() && file.length() > 0) {
            try {
                length = file.length();
                lValueOf = Long.valueOf(length);
                fileInputStream = new FileInputStream(file);
            } catch (Throwable unused) {
                fileInputStream = null;
            }
            try {
                byte[] bArr = new byte[lValueOf.intValue()];
                if (fileInputStream.read(bArr) == length) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable unused2) {
                    }
                    return bArr;
                }
            } catch (Throwable unused3) {
                if (fileInputStream != null) {
                }
                return null;
            }
            try {
                fileInputStream.close();
            } catch (Throwable unused4) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: com.byazt.ln.y$1, reason: invalid class name */
    @InterfaceC10114vf(m49241vf = {0, 1, 236, MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_START_OFFSET})
    public static class AnonymousClass1 implements Comparator<File> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public int compare(File file, File file2) {
            long jLastModified = file2.lastModified() - file.lastModified();
            if (jLastModified == 0) {
                return 0;
            }
            return jLastModified < 0 ? -1 : 1;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m41188vf(Context context) {
        String strM41061vf = C8823ot.m41061vf(context);
        return (TextUtils.isEmpty(strM41061vf) || !strM41061vf.contains(SymbolExpUtil.SYMBOL_COLON)) ? strM41061vf : strM41061vf.replace(SymbolExpUtil.SYMBOL_COLON, "-");
    }
}
