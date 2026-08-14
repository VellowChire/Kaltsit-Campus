package com.kwad.framework.filedownloader.p1068f;

import android.app.ActivityManager;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Environment;
import android.text.TextUtils;
import com.kwad.components.offline.api.BuildConfig;
import com.kwad.framework.filedownloader.download.C14277b;
import com.kwad.framework.filedownloader.exception.FileDownloadGiveUpRetryException;
import com.kwad.framework.filedownloader.p1063a.InterfaceC14255b;
import com.kwad.framework.filedownloader.p1066d.C14272c;
import com.kwad.framework.filedownloader.p1067e.InterfaceC14283a;
import com.kwad.sdk.utils.C15575ba;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import mtopsdk.network.util.Constants;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.f.f */
/* JADX INFO: loaded from: classes5.dex */
public class C14294f {
    private static int aDA = 65536;
    private static long aDB = 2000;
    private static String aDC;
    private static Boolean aDD;
    private static Boolean aDE;
    private static final Pattern aDF = Pattern.compile("attachment;\\s*filename\\s*=\\s*\"([^\"]*)\"");

    /* JADX INFO: renamed from: de */
    public static void m65918de(int i) throws IllegalAccessException {
        if (m65900aZ(C14291c.m65867Dx())) {
            aDA = i;
            return;
        }
        throw new IllegalAccessException("This value is used in the :filedownloader process, so set this value in your process is without effect. You can add 'process.non-separate=true' in 'filedownloader.properties' to share the main process to FileDownloadService. Or you can configure this value in 'filedownloader.properties' by 'download.min-progress-step'.");
    }

    /* JADX INFO: renamed from: ai */
    public static void m65901ai(long j) throws IllegalAccessException {
        if (m65900aZ(C14291c.m65867Dx())) {
            aDB = j;
            return;
        }
        throw new IllegalAccessException("This value is used in the :filedownloader process, so set this value in your process is without effect. You can add 'process.non-separate=true' in 'filedownloader.properties' to share the main process to FileDownloadService. Or you can configure this value in 'filedownloader.properties' by 'download.min-progress-time'.");
    }

    /* JADX INFO: renamed from: DB */
    private static int m65889DB() {
        return aDA;
    }

    /* JADX INFO: renamed from: DC */
    private static long m65890DC() {
        return aDB;
    }

    /* JADX INFO: renamed from: DD */
    private static String m65891DD() {
        if (!TextUtils.isEmpty(aDC)) {
            return aDC;
        }
        if (C14291c.m65867Dx().getExternalCacheDir() == null) {
            return Environment.getDownloadCacheDirectory().getAbsolutePath();
        }
        return C14291c.m65867Dx().getExternalCacheDir().getAbsolutePath();
    }

    /* JADX INFO: renamed from: ck */
    public static String m65907ck(String str) {
        return m65887C(m65891DD(), m65908cl(str));
    }

    /* JADX INFO: renamed from: cl */
    private static String m65908cl(String str) {
        return md5(str);
    }

    /* JADX INFO: renamed from: C */
    private static String m65887C(String str, String str2) {
        if (str2 == null) {
            throw new IllegalStateException("can't generate real path, the file name is null");
        }
        if (str == null) {
            throw new IllegalStateException("can't generate real path, the directory is null");
        }
        return m65906c("%s%s%s", str, File.separator, str2);
    }

    /* JADX INFO: renamed from: cm */
    public static String m65909cm(String str) {
        return m65906c("%s.temp", str);
    }

    /* JADX INFO: renamed from: D */
    public static int m65888D(String str, String str2) {
        return C14277b.m65780Ca().m65786Cb().mo65874g(str, str2, false);
    }

    /* JADX INFO: renamed from: g */
    public static int m65919g(String str, String str2, boolean z) {
        return C14277b.m65780Ca().m65786Cb().mo65874g(str, str2, z);
    }

    public static String md5(String str) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
            for (byte b : bArrDigest) {
                int i = b & 255;
                if (i < 16) {
                    sb.append("0");
                }
                sb.append(Integer.toHexString(i));
            }
            return sb.toString();
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("Huh, UTF-8 should be supported?", e);
        } catch (NoSuchAlgorithmException e2) {
            throw new RuntimeException("Huh, MD5 should be supported?", e2);
        }
    }

    /* JADX INFO: renamed from: aZ */
    public static boolean m65900aZ(Context context) {
        boolean zEndsWith;
        Boolean bool = aDD;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (C14293e.m65884Dz().aDv) {
            zEndsWith = true;
        } else {
            if (((ActivityManager) context.getSystemService("activity")) == null) {
                C14292d.m65881d(C14294f.class, "fail to get the activity manager!", new Object[0]);
                return false;
            }
            zEndsWith = C15575ba.getProcessName(context).endsWith(":filedownloader");
        }
        aDD = Boolean.valueOf(zEndsWith);
        return zEndsWith;
    }

    /* JADX INFO: renamed from: c */
    public static String m65906c(String str, Object... objArr) {
        try {
            return String.format(Locale.ENGLISH, str, objArr);
        } catch (Exception unused) {
            return str;
        }
    }

    /* JADX INFO: renamed from: ba */
    public static void m65904ba(Context context) {
        File fileM65905bb = m65905bb(context);
        try {
            fileM65905bb.getParentFile().mkdirs();
            fileM65905bb.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: bb */
    private static File m65905bb(Context context) {
        return new File(context.getFilesDir().getAbsolutePath() + File.separator + "filedownloader", ".old_file_converted");
    }

    /* JADX INFO: renamed from: cn */
    public static String m65910cn(String str) {
        if (str == null) {
            return null;
        }
        try {
            Matcher matcher = aDF.matcher(str);
            if (matcher.find()) {
                return matcher.group(1);
            }
        } catch (IllegalStateException unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static String m65897a(String str, boolean z, String str2) {
        if (str == null) {
            return null;
        }
        if (!z) {
            return str;
        }
        if (str2 == null) {
            return null;
        }
        return m65887C(str, str2);
    }

    /* JADX INFO: renamed from: co */
    public static String m65911co(String str) {
        int length = str.length();
        char c = File.separatorChar;
        int i = (c == '\\' && length > 2 && str.charAt(1) == ':') ? 2 : 0;
        int iLastIndexOf = str.lastIndexOf(c);
        int i2 = (iLastIndexOf != -1 || i <= 0) ? iLastIndexOf : 2;
        if (i2 == -1 || str.charAt(length - 1) == c) {
            return null;
        }
        if (str.indexOf(c) == i2 && str.charAt(i) == c) {
            return str.substring(0, i2 + 1);
        }
        return str.substring(0, i2);
    }

    /* JADX INFO: renamed from: cp */
    public static String m65912cp(String str) {
        return "FileDownloader-" + str;
    }

    /* JADX INFO: renamed from: DE */
    public static boolean m65892DE() {
        ConnectivityManager connectivityManager = (ConnectivityManager) C14291c.m65867Dx().getSystemService("connectivity");
        if (connectivityManager == null) {
            C14292d.m65881d(C14294f.class, "failed to get connectivity manager!", new Object[0]);
            return true;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return activeNetworkInfo == null || activeNetworkInfo.getType() != 1;
    }

    /* JADX INFO: renamed from: cq */
    public static boolean m65913cq(String str) {
        return C14291c.m65867Dx().checkCallingOrSelfPermission(str) == 0;
    }

    /* JADX INFO: renamed from: cr */
    private static long m65914cr(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m65895a(int i, InterfaceC14255b interfaceC14255b) {
        if (interfaceC14255b == null) {
            throw new RuntimeException("connection is null when findEtag");
        }
        String strMo65606bW = interfaceC14255b.mo65606bW("Etag");
        if (C14292d.aDr) {
            C14292d.m65880c(C14294f.class, "etag find %s for task(%d)", strMo65606bW, Integer.valueOf(i));
        }
        return strMo65606bW;
    }

    /* JADX INFO: renamed from: b */
    public static long m65902b(int i, InterfaceC14255b interfaceC14255b) {
        long jM65914cr = m65914cr(interfaceC14255b.mo65606bW(Constants.Protocol.CONTENT_LENGTH));
        String strMo65606bW = interfaceC14255b.mo65606bW("Transfer-Encoding");
        if (jM65914cr < 0) {
            jM65914cr = -1;
            if (strMo65606bW == null || !strMo65606bW.equals("chunked")) {
                if (C14293e.m65884Dz().aDu) {
                    if (C14292d.aDr) {
                        C14292d.m65880c(C14294f.class, "%d response header is not legal but HTTP lenient is true, so handle as the case of transfer encoding chunk", Integer.valueOf(i));
                    }
                } else {
                    throw new FileDownloadGiveUpRetryException("can't know the size of the download file, and its Transfer-Encoding is not Chunked either.\nyou can ignore such exception by add http.lenient=true to the filedownloader.properties");
                }
            }
        }
        return jM65914cr;
    }

    /* JADX INFO: renamed from: a */
    public static String m65896a(InterfaceC14255b interfaceC14255b, String str) {
        String strM65910cn = m65910cn(interfaceC14255b.mo65606bW("Content-Disposition"));
        if (TextUtils.isEmpty(strM65910cn)) {
            strM65910cn = m65908cl(str);
        }
        return strM65910cn.replaceAll("\\/", "_");
    }

    /* JADX INFO: renamed from: cs */
    public static InterfaceC14283a m65915cs(String str) throws IOException {
        if (TextUtils.isEmpty(str)) {
            throw new RuntimeException("found invalid internal destination path, empty");
        }
        File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            file.delete();
            if (!file.createNewFile()) {
                throw new RuntimeException(m65906c("found invalid internal destination path[%s], & path is directory[%B]", str, Boolean.valueOf(file.isDirectory())));
            }
        }
        if (!file.exists() && !file.createNewFile()) {
            throw new IOException(m65906c("create new file error  %s", file.getAbsolutePath()));
        }
        return C14277b.m65780Ca().m65792b(file);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m65903b(int i, C14272c c14272c) {
        return m65898a(i, c14272c, (Boolean) null);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m65898a(int i, C14272c c14272c, Boolean bool) {
        if (c14272c == null) {
            if (C14292d.aDr) {
                C14292d.m65880c(C14294f.class, "can't continue %d model == null", Integer.valueOf(i));
            }
            return false;
        }
        if (c14272c.m65722Cp() == null) {
            if (C14292d.aDr) {
                C14292d.m65880c(C14294f.class, "can't continue %d temp path == null", Integer.valueOf(i));
            }
            return false;
        }
        return m65899a(i, c14272c, c14272c.m65722Cp(), null);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m65899a(int i, C14272c c14272c, String str, Boolean bool) {
        if (str == null) {
            if (C14292d.aDr) {
                C14292d.m65880c(C14294f.class, "can't continue %d path = null", Integer.valueOf(i));
            }
        } else {
            File file = new File(str);
            boolean zExists = file.exists();
            boolean zIsDirectory = file.isDirectory();
            if (!zExists || zIsDirectory) {
                if (C14292d.aDr) {
                    C14292d.m65880c(C14294f.class, "can't continue %d file not suit, exists[%B], directory[%B]", Integer.valueOf(i), Boolean.valueOf(zExists), Boolean.valueOf(zIsDirectory));
                }
            } else {
                long length = file.length();
                long jM65720CX = c14272c.m65720CX();
                if (c14272c.m65723Da() <= 1 && jM65720CX == 0) {
                    if (C14292d.aDr) {
                        C14292d.m65880c(C14294f.class, "can't continue %d the downloaded-record is zero.", Integer.valueOf(i));
                    }
                } else {
                    long total = c14272c.getTotal();
                    if (length < jM65720CX || (total != -1 && (length > total || jM65720CX >= total))) {
                        if (C14292d.aDr) {
                            C14292d.m65880c(C14294f.class, "can't continue %d dirty data fileLength[%d] sofar[%d] total[%d]", Integer.valueOf(i), Long.valueOf(length), Long.valueOf(jM65720CX), Long.valueOf(total));
                        }
                    } else {
                        if (bool == null || bool.booleanValue() || total != length) {
                            return true;
                        }
                        if (C14292d.aDr) {
                            C14292d.m65880c(C14294f.class, "can't continue %d, because of the output stream doesn't support seek, but the task has already pre-allocated, so we only can download it from the very beginning.", Integer.valueOf(i));
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: E */
    public static void m65894E(String str, String str2) {
        m65916ct(str2);
        m65917cu(str);
    }

    /* JADX INFO: renamed from: ct */
    private static void m65916ct(String str) {
        if (str != null) {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    /* JADX INFO: renamed from: cu */
    public static void m65917cu(String str) {
        if (str != null) {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static boolean m65920i(long j, long j2) {
        return j > ((long) m65889DB()) && j2 > m65890DC();
    }

    /* JADX INFO: renamed from: DF */
    public static String m65893DF() {
        return m65906c("FileDownloader/%s", BuildConfig.VERSION_NAME);
    }
}
