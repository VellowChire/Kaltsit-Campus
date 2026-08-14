package com.kwad.sdk.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.p1107d.C14994c;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.kwad.sdk.utils.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C15619g {
    private static HashMap<String, ArrayList<String>> bof = new HashMap<>();
    private static String bog;

    @Nullable
    /* JADX INFO: renamed from: Q */
    private static ArrayList<String> m71339Q(Context context, String str) {
        String packageName;
        if (context == null || (packageName = context.getPackageName()) == null) {
            return null;
        }
        if (bof.get(str) != null) {
            return bof.get(str);
        }
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            for (Signature signature : getSignatures(context, packageName)) {
                String strM71340a = "error!";
                if ("MD5".equals(str)) {
                    strM71340a = m71340a(signature, "MD5");
                } else if ("SHA1".equals(str)) {
                    strM71340a = m71340a(signature, "SHA1");
                } else if ("SHA256".equals(str)) {
                    strM71340a = m71340a(signature, "SHA256");
                }
                arrayList.add(strM71340a);
            }
        } catch (Exception e) {
            C14994c.m68249e("AppSigningUtil", "签名信息列表获取失败 " + e.getMessage());
        }
        bof.put(str, arrayList);
        return arrayList;
    }

    @Nullable
    /* JADX INFO: renamed from: cN */
    public static String m71341cN(Context context) {
        if (!TextUtils.isEmpty(bog)) {
            return bog;
        }
        ArrayList<String> arrayListM71339Q = m71339Q(context, "SHA1");
        if (arrayListM71339Q != null && arrayListM71339Q.size() != 0) {
            bog = arrayListM71339Q.get(0);
        }
        return bog;
    }

    private static Signature[] getSignatures(Context context, String str) {
        try {
            PackageInfo packageInfo = C15546aa.getPackageInfo(context, str, 64);
            if (packageInfo == null) {
                return null;
            }
            return packageInfo.signatures;
        } catch (Exception e) {
            C14994c.m68249e("AppSigningUtil", e.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m71340a(Signature signature, String str) {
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
            return sb.substring(0, sb.length() - 1);
        } catch (Exception e) {
            C14994c.m68249e("AppSigningUtil", e.getMessage());
            return "error!";
        }
    }
}
