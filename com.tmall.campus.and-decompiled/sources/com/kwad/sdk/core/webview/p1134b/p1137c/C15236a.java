package com.kwad.sdk.core.webview.p1134b.p1137c;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.crash.utils.C15320b;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: renamed from: com.kwad.sdk.core.webview.b.c.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15236a {
    /* JADX INFO: renamed from: f */
    public static void m69554f(Context context, String str, String str2) throws IOException {
        ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(str));
        while (true) {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            if (nextEntry == null) {
                break;
            }
            String name = nextEntry.getName();
            String strM69552cs = m69552cs(context);
            if (!new File(strM69552cs, name).getAbsolutePath().startsWith(strM69552cs)) {
                break;
            }
            if (nextEntry.isDirectory()) {
                if (!name.contains("../")) {
                    new File(str2 + File.separator + name.substring(0, name.length() - 1)).mkdirs();
                }
            } else {
                File file = new File(str2 + File.separator + name);
                if (!file.exists()) {
                    file.getParentFile().mkdirs();
                    file.createNewFile();
                }
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = zipInputStream.read(bArr);
                    if (i == -1) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, i);
                    fileOutputStream.flush();
                }
                C15320b.closeQuietly(fileOutputStream);
            }
        }
        C15320b.closeQuietly(zipInputStream);
    }

    /* JADX INFO: renamed from: cr */
    private static File m69551cr(Context context) {
        File filesDir = context.getFilesDir();
        if (filesDir != null) {
            return filesDir;
        }
        return new File("/data/data/" + context.getPackageName() + "/file/");
    }

    /* JADX INFO: renamed from: cs */
    private static String m69552cs(Context context) {
        String str = m69551cr(context) + File.separator + "offlinepackage";
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return str;
    }

    /* JADX INFO: renamed from: K */
    public static String m69547K(Context context, String str) {
        String strM69552cs = m69552cs(context);
        if (TextUtils.isEmpty(strM69552cs)) {
            return null;
        }
        return strM69552cs + File.separator + str;
    }

    /* JADX INFO: renamed from: ct */
    public static File m69553ct(Context context) throws IOException {
        String strM69552cs = m69552cs(context);
        if (TextUtils.isEmpty(strM69552cs)) {
            return null;
        }
        m69557fQ(strM69552cs);
        File file = new File(strM69552cs, "packageIndex.json");
        if (!file.exists()) {
            file.createNewFile();
        }
        return file;
    }

    /* JADX INFO: renamed from: L */
    public static String m69548L(Context context, String str) {
        String strM69552cs = m69552cs(context);
        if (TextUtils.isEmpty(strM69552cs)) {
            return null;
        }
        return strM69552cs + File.separator + str + ".zip";
    }

    /* JADX INFO: renamed from: M */
    public static String m69549M(Context context, String str) {
        String strM69552cs = m69552cs(context);
        if (TextUtils.isEmpty(strM69552cs)) {
            return null;
        }
        return strM69552cs + File.separator + str;
    }

    /* JADX INFO: renamed from: N */
    public static String m69550N(Context context, String str) {
        String strM69552cs = m69552cs(context);
        if (TextUtils.isEmpty(strM69552cs)) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(strM69552cs);
        String str2 = File.separator;
        sb.append(str2);
        sb.append(str);
        sb.append(str2);
        sb.append("_manifest_.json");
        return sb.toString();
    }

    /* JADX INFO: renamed from: fO */
    public static String m69555fO(String str) {
        try {
            return Uri.parse(str).getQueryParameter("sceneId");
        } catch (Throwable unused) {
            C14994c.m68249e("HybridFileUtils", "getSceneId This isn't a hierarchical URI url is " + str);
            return "";
        }
    }

    /* JADX INFO: renamed from: fP */
    public static String m69556fP(String str) {
        try {
            List<String> pathSegments = Uri.parse(str).getPathSegments();
            String str2 = (pathSegments == null || pathSegments.size() <= 0) ? null : pathSegments.get(pathSegments.size() - 1);
            return (TextUtils.isEmpty(str2) || !str2.contains(".zip")) ? "" : str2.substring(0, str2.indexOf(".zip"));
        } catch (Throwable unused) {
            C14994c.m68249e("HybridFileUtils", "getZipName This isn't a hierarchical URI url is " + str);
            return "";
        }
    }

    /* JADX INFO: renamed from: fQ */
    private static boolean m69557fQ(String str) {
        File file = new File(str);
        if (file.exists()) {
            return true;
        }
        return file.mkdirs();
    }
}
