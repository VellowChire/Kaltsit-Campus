package com.p1265qm.advlib.trdparty.identifier.utils;

import android.text.TextUtils;
import com.anythink.core.common.p157m.C4902f;
import com.anythink.core.common.p157m.C4913q;
import com.p1265qm.advlib.trdparty.identifier.utils.p1270q.C17371a;
import com.p1265qm.advlib.trdparty.identifier.utils.p1271r.C17373a;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.util.Locale;

/* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.utils.d */
/* JADX INFO: loaded from: classes6.dex */
public class C17358d {
    /* JADX INFO: renamed from: a */
    private static String m75973a(String str) throws Throwable {
        Process processExec;
        BufferedOutputStream bufferedOutputStream;
        BufferedInputStream bufferedInputStream;
        if (!C4902f.f15209bf.equals(str) && !"cat /proc/self/cgroup".equals(str)) {
            return "";
        }
        BufferedInputStream bufferedInputStream2 = null;
        try {
            processExec = Runtime.getRuntime().exec("sh");
            try {
                bufferedOutputStream = new BufferedOutputStream(processExec.getOutputStream());
                try {
                    try {
                        bufferedInputStream = new BufferedInputStream(processExec.getInputStream());
                    } catch (Exception e) {
                        e = e;
                    }
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e2) {
                e = e2;
                bufferedOutputStream = null;
                C17373a.m76069a((Throwable) e);
                C17371a.m76054a(bufferedOutputStream);
                C17371a.m76054a(bufferedInputStream2);
                C17371a.m76055a(processExec);
                return "";
            } catch (Throwable th2) {
                th = th2;
                bufferedOutputStream = null;
                C17371a.m76054a(bufferedOutputStream);
                C17371a.m76054a(bufferedInputStream2);
                C17371a.m76055a(processExec);
                throw th;
            }
            try {
                bufferedOutputStream.write(str.getBytes());
                bufferedOutputStream.write(10);
                bufferedOutputStream.flush();
                bufferedOutputStream.close();
                processExec.waitFor();
                String strM75972a = m75972a(bufferedInputStream);
                C17371a.m76054a(bufferedOutputStream);
                C17371a.m76054a(bufferedInputStream);
                C17371a.m76055a(processExec);
                return strM75972a;
            } catch (Exception e3) {
                e = e3;
                bufferedInputStream2 = bufferedInputStream;
                C17373a.m76069a((Throwable) e);
                C17371a.m76054a(bufferedOutputStream);
                C17371a.m76054a(bufferedInputStream2);
                C17371a.m76055a(processExec);
                return "";
            } catch (Throwable th3) {
                th = th3;
                bufferedInputStream2 = bufferedInputStream;
                C17371a.m76054a(bufferedOutputStream);
                C17371a.m76054a(bufferedInputStream2);
                C17371a.m76055a(processExec);
                throw th;
            }
        } catch (Exception e4) {
            e = e4;
            processExec = null;
        } catch (Throwable th4) {
            th = th4;
            processExec = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m75974b() {
        try {
            String strM75971a = m75971a();
            if (TextUtils.isEmpty(strM75971a)) {
                return false;
            }
            String strM75973a = m75973a(C4902f.f15209bf);
            if (TextUtils.isEmpty(strM75973a)) {
                return false;
            }
            String[] strArrSplit = strM75973a.split("\n");
            if (strArrSplit.length <= 0) {
                return false;
            }
            int i = 0;
            for (String str : strArrSplit) {
                if (str.contains(strM75971a)) {
                    int iLastIndexOf = str.lastIndexOf(TextNode.PADDING_TEXT);
                    if (new File(String.format("/data/data/%s", str.substring(iLastIndexOf <= 0 ? 0 : iLastIndexOf + 1))).exists()) {
                        i++;
                    }
                }
            }
            return i > 1;
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m75975b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            if (!Character.isDigit(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    private static String m75972a(BufferedInputStream bufferedInputStream) {
        int i;
        if (bufferedInputStream == null) {
            return "";
        }
        byte[] bArr = new byte[512];
        StringBuilder sb = new StringBuilder();
        do {
            try {
                i = bufferedInputStream.read(bArr);
                if (i > 0) {
                    sb.append(new String(bArr, 0, i));
                }
            } catch (Exception e) {
                C17373a.m76069a((Throwable) e);
            }
        } while (i >= 512);
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static String m75971a() throws Throwable {
        String strM75973a = m75973a("cat /proc/self/cgroup");
        if (TextUtils.isEmpty(strM75973a)) {
            return null;
        }
        int iLastIndexOf = strM75973a.lastIndexOf("uid");
        int iLastIndexOf2 = strM75973a.lastIndexOf("/pid");
        if (iLastIndexOf < 0) {
            return null;
        }
        if (iLastIndexOf2 <= 0) {
            iLastIndexOf2 = strM75973a.length();
        }
        try {
            String strReplaceAll = strM75973a.substring(iLastIndexOf + 4, iLastIndexOf2).replaceAll("\n", "");
            if (!m75975b(strReplaceAll)) {
                return null;
            }
            return String.format(Locale.CHINA, "u0_a%d", Integer.valueOf(Integer.parseInt(strReplaceAll) + C4913q.f15306l));
        } catch (Exception e) {
            C17373a.m76069a((Throwable) e);
            return null;
        }
    }
}
