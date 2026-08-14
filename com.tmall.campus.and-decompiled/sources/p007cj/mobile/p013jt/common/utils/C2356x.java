package p007cj.mobile.p013jt.common.utils;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.utils.FileUtil;
import com.luck.picture.lib.config.PictureMimeType;
import com.varbto.utils.api.UtilConst;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import p007cj.mobile.p013jt.common.log.C2168a;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.x */
/* JADX INFO: loaded from: classes.dex */
public final class C2356x {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f3344a = 0;

    static {
        HashMap map = new HashMap();
        map.put(1024, new String[]{UtilConst.CRASH_CAT_B, "KB", "MB", "GB", "TB", "PB", "EB", "ZB", "YB"});
        map.put(1000, new String[]{UtilConst.CRASH_CAT_B, "KiB", "MiB", "GiB", "TiB", "PiB", "EiB", "ZiB", "YiB"});
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX INFO: renamed from: a */
    public static boolean m1553a(int i, String str) throws Throwable {
        HttpURLConnection httpURLConnection;
        boolean z = false;
        if (!TextUtils.isEmpty(str)) {
            ?? r4 = 0;
            HttpURLConnection httpURLConnection2 = null;
            try {
                try {
                    httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception unused) {
            }
            try {
                httpURLConnection.setRequestMethod("HEAD");
                httpURLConnection.setConnectTimeout(3000);
                httpURLConnection.setReadTimeout(3000);
                C2168a.m1335a("start checkUrlValid[" + i + "] " + str);
                httpURLConnection.connect();
                boolean z2 = httpURLConnection.getResponseCode() == 200;
                StringBuilder sb = new StringBuilder("end checkUrlValid[");
                sb.append(i);
                sb.append("] ");
                sb.append(str);
                sb.append(" result=");
                sb.append(z2);
                C2168a.m1335a(sb.toString());
                httpURLConnection.disconnect();
                z = z2;
                r4 = sb;
            } catch (Exception unused2) {
                httpURLConnection2 = httpURLConnection;
                C2168a.m1338b("checkUrlValid error: " + str);
                r4 = httpURLConnection2;
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                    r4 = httpURLConnection2;
                }
            } catch (Throwable th2) {
                th = th2;
                r4 = httpURLConnection;
                if (r4 != 0) {
                    r4.disconnect();
                }
                throw th;
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m1556b(File file) throws Throwable {
        Throwable th;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                try {
                    fileInputStream = new FileInputStream(file);
                } catch (Exception e) {
                    e = e;
                }
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = fileInputStream2;
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            byte[] bArr = new byte[12];
            int i = fileInputStream.read(bArr);
            if (i < 4) {
                try {
                    fileInputStream.close();
                } catch (Exception e3) {
                    C2168a.m1337a("FileUtil", "Error closing file input stream", e3);
                }
                return false;
            }
            if (i >= 8 && bArr[4] == 102 && bArr[5] == 116 && bArr[6] == 121 && bArr[7] == 112) {
                try {
                    fileInputStream.close();
                } catch (Exception e4) {
                    C2168a.m1337a("FileUtil", "Error closing file input stream", e4);
                }
                return true;
            }
            if (i >= 12 && bArr[0] == 82 && bArr[1] == 73 && bArr[2] == 70 && bArr[3] == 70 && bArr[8] == 65 && bArr[9] == 86 && bArr[10] == 73 && bArr[11] == 32) {
                try {
                    fileInputStream.close();
                } catch (Exception e5) {
                    C2168a.m1337a("FileUtil", "Error closing file input stream", e5);
                }
                return true;
            }
            if (i >= 4 && (bArr[0] & 255) == 26 && (bArr[1] & 255) == 69 && (bArr[2] & 255) == 223 && (bArr[3] & 255) == 163) {
                try {
                    fileInputStream.close();
                } catch (Exception e6) {
                    C2168a.m1337a("FileUtil", "Error closing file input stream", e6);
                }
                return true;
            }
            if (i >= 8 && bArr[4] == 102 && bArr[5] == 116 && bArr[6] == 121 && bArr[7] == 112) {
                try {
                    fileInputStream.close();
                } catch (Exception e7) {
                    C2168a.m1337a("FileUtil", "Error closing file input stream", e7);
                }
                return true;
            }
            if (i >= 3 && bArr[0] == 70 && bArr[1] == 76 && bArr[2] == 86) {
                try {
                    fileInputStream.close();
                } catch (Exception e8) {
                    C2168a.m1337a("FileUtil", "Error closing file input stream", e8);
                }
                return true;
            }
            if (file.length() <= FileUtil.LOCAL_REPORT_FILE_MAX_SIZE) {
                try {
                    fileInputStream.close();
                    return false;
                } catch (Exception e9) {
                    C2168a.m1337a("FileUtil", "Error closing file input stream", e9);
                    return false;
                }
            }
            C2168a.m1336a("FileUtil", "Unknown video file header, but file size is reasonable: " + file.getName());
            try {
                fileInputStream.close();
            } catch (Exception e10) {
                C2168a.m1337a("FileUtil", "Error closing file input stream", e10);
            }
            return true;
        } catch (Exception e11) {
            e = e11;
            fileInputStream2 = fileInputStream;
            C2168a.m1337a("FileUtil", "Error reading video file header: " + file.getName(), e);
            if (fileInputStream2 == null) {
                return false;
            }
            try {
                fileInputStream2.close();
                return false;
            } catch (Exception e12) {
                C2168a.m1337a("FileUtil", "Error closing file input stream", e12);
                return false;
            }
        } catch (Throwable th3) {
            th = th3;
            if (fileInputStream == null) {
                throw th;
            }
            try {
                fileInputStream.close();
                throw th;
            } catch (Exception e13) {
                C2168a.m1337a("FileUtil", "Error closing file input stream", e13);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m1552a(File file, String str) {
        try {
            if (!file.exists()) {
                file.createNewFile();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(str.getBytes("UTF-8"));
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static File m1551a(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return context.getCacheDir();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m1555a(String str) {
        if (str == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return lowerCase.equals(PictureMimeType.MP4) || lowerCase.equals(".3gp") || lowerCase.equals(".webm") || lowerCase.equals(".mkv") || lowerCase.equals(PictureMimeType.AVI) || lowerCase.equals(".mov") || lowerCase.equals(".flv") || lowerCase.equals(".m4v") || lowerCase.equals(".ts") || lowerCase.equals(".m3u8");
    }

    /* JADX INFO: renamed from: a */
    public static boolean m1554a(File file) {
        int iLastIndexOf;
        if (file != null && file.exists() && file.canRead()) {
            try {
                long length = file.length();
                if (length < 1024) {
                    C2168a.m1341c("FileUtil", "Video file too small: " + length + " bytes");
                    return false;
                }
                String lowerCase = file.getName().toLowerCase();
                String strSubstring = "";
                if (lowerCase != null && !lowerCase.isEmpty() && (iLastIndexOf = lowerCase.lastIndexOf(46)) > 0 && iLastIndexOf < lowerCase.length() - 1) {
                    strSubstring = lowerCase.substring(iLastIndexOf);
                }
                if (!m1555a(strSubstring)) {
                    C2168a.m1341c("FileUtil", "Unsupported video file extension: " + lowerCase);
                    return false;
                }
                if (m1556b(file)) {
                    C2168a.m1336a("FileUtil", "Video file validation passed: " + lowerCase + ", size: " + (length / 1024) + "KB");
                    return true;
                }
                C2168a.m1341c("FileUtil", "Video file header validation failed: " + lowerCase);
                return false;
            } catch (Exception e) {
                C2168a.m1337a("FileUtil", "Error validating video file: " + file.getName(), e);
            }
        }
        return false;
    }
}
