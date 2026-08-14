package com.byazt.p817zn;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.byazt.ckr.C7388vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.ubixnow.ooooo.oO00OOOo;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.zn.fj */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 104, 937})
public class C11119fj {

    /* JADX INFO: renamed from: vf */
    public static String f50981vf;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0071 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0076 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.Reader] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.io.Reader] */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.io.FileReader, java.io.Reader] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m54343vf(String str) {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        Exception e;
        ?? r7;
        StringBuilder sb = new StringBuilder();
        ?? r1 = 0;
        try {
            try {
                File file = new File("data/data/com.union_test.toutiao/" + ((String) str));
                if (!file.exists()) {
                    return null;
                }
                str = new FileReader(file);
                try {
                    bufferedReader2 = new BufferedReader(str);
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                break;
                            }
                            sb.append(line);
                        } catch (Exception e2) {
                            e = e2;
                            r7 = str;
                        }
                    }
                    String string = sb.toString();
                    try {
                        str.close();
                    } catch (Throwable unused) {
                    }
                    try {
                        bufferedReader2.close();
                    } catch (Throwable unused2) {
                    }
                    return string;
                } catch (Exception e3) {
                    bufferedReader2 = null;
                    e = e3;
                    r7 = str;
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = null;
                    r1 = str;
                    if (r1 != 0) {
                    }
                    if (bufferedReader == null) {
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e4) {
            bufferedReader2 = null;
            e = e4;
            r7 = 0;
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
            if (r1 != 0) {
                try {
                    r1.close();
                } catch (Throwable unused3) {
                }
            }
            if (bufferedReader == null) {
                try {
                    bufferedReader.close();
                    throw th;
                } catch (Throwable unused4) {
                    throw th;
                }
            }
            throw th;
        }
        C8826qa.m41139vf(e);
        if (r7 != 0) {
            try {
                r7.close();
            } catch (Throwable unused5) {
            }
        }
        if (bufferedReader2 != null) {
            try {
                bufferedReader2.close();
            } catch (Throwable unused6) {
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m54346vf() {
        if (C8826qa.m41130t()) {
            return C9420y.m44864qa().m44877bp();
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public static String m54344vf(String str, String str2) {
        return str.contains("https://api-access.pangolin-sdk-toutiao.com") ? str.replace("https://api-access.pangolin-sdk-toutiao.com", str2) : str;
    }

    /* JADX INFO: renamed from: a */
    public static String m54341a(String str) {
        try {
            if (!m54346vf()) {
                return str;
            }
            String strM44970yq = C9420y.m44864qa().m44970yq();
            return TextUtils.isEmpty(strM44970yq) ? str : Uri.parse(str).buildUpon().appendQueryParameter(m54340a(), strM44970yq).appendQueryParameter(oO00OOOo.OooO0OO, "5001121").toString();
        } catch (Throwable unused) {
            return str;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m54345vf(Map<String, String> map) {
        if (m54346vf()) {
            map.put("x-app-id", "5001121");
            String strM44970yq = C9420y.m44864qa().m44970yq();
            if (TextUtils.isEmpty(strM44970yq)) {
                return;
            }
            map.put("x-device-id", strM44970yq);
        }
    }

    /* JADX INFO: renamed from: t */
    public static String m54342t(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            String strM31150t = C7388vf.m31150t();
            if (!TextUtils.isEmpty(strM31150t)) {
                strM31150t = strM31150t.replaceAll("\\.", "");
            }
            return Uri.parse(str).buildUpon().appendQueryParameter("sdkVersion", strM31150t).toString();
        } catch (Exception unused) {
            return str;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m54340a() {
        if (TextUtils.isEmpty(f50981vf)) {
            f50981vf = new String(Base64.decode("ZGV2aWNlX2lk", 0));
        }
        return f50981vf;
    }
}
