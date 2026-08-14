package com.byazt.p505ln;

import android.content.Context;
import android.content.pm.Signature;
import com.byazt.p675tg.InterfaceC10114vf;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.byazt.ln.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 236, 15})
public final class C8828t {

    /* JADX INFO: renamed from: vf */
    public static HashMap<String, ArrayList<String>> f39199vf = new HashMap<>();

    /* JADX INFO: renamed from: vf */
    public static ArrayList<String> m41152vf(Context context, String str) {
        ArrayList<String> arrayList = null;
        if (context != null && str != null) {
            String packageName = context.getPackageName();
            if (packageName == null) {
                return null;
            }
            if (f39199vf.get(str) != null) {
                return f39199vf.get(str);
            }
            arrayList = new ArrayList<>();
            try {
                for (Signature signature : m41149a(context, packageName)) {
                    String strM41151vf = "error!";
                    if ("MD5".equals(str)) {
                        strM41151vf = m41151vf(signature, "MD5");
                    } else if ("SHA1".equals(str)) {
                        strM41151vf = m41151vf(signature, "SHA1");
                    } else if ("SHA256".equals(str)) {
                        strM41151vf = m41151vf(signature, "SHA256");
                    }
                    arrayList.add(strM41151vf);
                }
            } catch (Exception e) {
                C8826qa.m41126t(e.toString());
            }
            f39199vf.put(str, arrayList);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: vf */
    public static String m41150vf(Context context) {
        StringBuilder sb = new StringBuilder();
        ArrayList<String> arrayListM41152vf = m41152vf(context, "SHA1");
        if (arrayListM41152vf != null && arrayListM41152vf.size() != 0) {
            for (int i = 0; i < arrayListM41152vf.size(); i++) {
                sb.append(arrayListM41152vf.get(i));
                if (i < arrayListM41152vf.size() - 1) {
                    sb.append(SymbolExpUtil.SYMBOL_COMMA);
                }
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    private static Signature[] m41149a(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 64).signatures;
        } catch (Exception e) {
            C8826qa.m41126t(e.toString());
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static String m41151vf(Signature signature, String str) {
        byte[] byteArray = signature.toByteArray();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            if (messageDigest == null) {
                return "error!";
            }
            byte[] bArrDigest = messageDigest.digest(byteArray);
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3).toUpperCase());
                sb.append(SymbolExpUtil.SYMBOL_COLON);
            }
            return sb.substring(0, sb.length() - 1).toString();
        } catch (Exception e) {
            C8826qa.m41126t(e.toString());
            return "error!";
        }
    }
}
