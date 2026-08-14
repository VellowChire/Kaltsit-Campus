package com.unionpay.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.taobao.accs.common.Constants;
import com.taobao.android.dinamic.DinamicConstant;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Pattern;
import mtopsdk.common.util.SymbolExpUtil;
import org.android.agoo.common.AgooConstants;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.unionpay.utils.b */
/* JADX INFO: loaded from: classes8.dex */
public final class C23892b {

    /* JADX INFO: renamed from: a */
    private static HashMap f75486a = new C23893c();

    /* JADX INFO: renamed from: a */
    public static int m83266a(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Integer.parseInt(str);
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0091  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m83267a(Context context) {
        String str;
        int i;
        String strM83253a = UPUtils.m83253a(context, "configs");
        String strM83253a2 = UPUtils.m83253a(context, Constants.KEY_MODE);
        String strM83253a3 = UPUtils.m83253a(context, DinamicConstant.OR_PREFIX);
        if (TextUtils.isEmpty(strM83253a) || TextUtils.isEmpty(strM83253a2) || TextUtils.isEmpty(strM83253a3)) {
            str = "";
        } else {
            try {
                JSONObject jSONObject = new JSONObject(strM83253a);
                String strM83300a = C23899i.m83300a(jSONObject, "sign");
                try {
                    i = Integer.parseInt(strM83253a2);
                } catch (Exception unused) {
                    i = 0;
                }
                str = new String(Base64.decode(jSONObject.getString("configs"), 2));
                String str2 = jSONObject.has("sePayConf") ? new String(Base64.decode(jSONObject.getString("sePayConf"), 2)) : "";
                if (TextUtils.isEmpty(str2)) {
                    str2 = "";
                }
                String strM83278b = m83278b(UPUtils.m83254a(str + str2 + strM83253a3));
                String strM83252a = UPUtils.m83252a(i, strM83300a);
                if (!TextUtils.isEmpty(strM83252a)) {
                    if (!strM83252a.equals(strM83278b)) {
                    }
                }
            } catch (Exception unused2) {
            }
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                Object objM83299a = C23899i.m83299a(jSONArray, i2);
                if (objM83299a != null) {
                    JSONObject jSONObject2 = (JSONObject) objM83299a;
                    if ("app".equals(C23899i.m83300a(jSONObject2, "type"))) {
                        return new String(Base64.decode(C23899i.m83300a(jSONObject2, "ca"), 2));
                    }
                }
            }
        } catch (Exception unused3) {
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    public static String m83268a(InputStream inputStream, String str) {
        if (inputStream == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[2048];
        while (true) {
            try {
                int i = inputStream.read(bArr);
                if (i <= 0) {
                    return byteArrayOutputStream.toString(str);
                }
                byteArrayOutputStream.write(bArr, 0, i);
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m83269a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strM83300a = C23899i.m83300a(jSONObject, "sign");
            String strM83300a2 = C23899i.m83300a(jSONObject, "configs");
            if (TextUtils.isEmpty(strM83300a) || TextUtils.isEmpty(strM83300a2)) {
                return null;
            }
            String str3 = new String(Base64.decode(strM83300a2, 2));
            String strM83278b = m83278b(UPUtils.m83254a(str3));
            String strM83252a = UPUtils.m83252a(m83266a(str2), strM83300a);
            if (TextUtils.isEmpty(strM83252a)) {
                return null;
            }
            if (strM83252a.equals(strM83278b)) {
                return str3;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m83270a(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            String hexString = Integer.toHexString(bArr[i]);
            int length = hexString.length();
            if (length == 1) {
                hexString = "0" + hexString;
            }
            if (length > 2) {
                hexString = hexString.substring(length - 2, length);
            }
            sb.append(hexString.toUpperCase());
            if (i < bArr.length - 1) {
                sb.append(':');
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m83271a() {
        try {
            return "HUAWEI".equalsIgnoreCase(Build.MANUFACTURER);
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m83272a(Context context, String str) {
        PackageInfo packageInfo = null;
        if (context != null) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null && !TextUtils.isEmpty(str)) {
                    packageInfo = packageManager.getPackageInfo(str, 0);
                }
            } catch (Exception unused) {
            }
        }
        return packageInfo != null;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m83273a(Context context, String str, String str2) {
        int iM83288g;
        int iM83286f = m83286f(context, str);
        try {
            iM83288g = m83288g(str2);
        } catch (Exception unused) {
            iM83288g = Integer.MAX_VALUE;
        }
        return iM83286f >= iM83288g;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m83274a(Context context, String str, String str2, String str3) {
        if (context != null) {
            try {
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                    int iM83286f = m83286f(context, str);
                    int iM83288g = m83288g(str3);
                    if (m83272a(context, str) && iM83286f >= iM83288g) {
                        if (str2.equalsIgnoreCase(m83277b(context, str, "SHA256"))) {
                            return true;
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m83275a(Context context, String str, String str2, String str3, String str4) {
        if (context != null) {
            try {
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                    if (str4 == null || TextUtils.isEmpty(str4)) {
                        str4 = AgooConstants.ACK_BODY_NULL;
                    }
                    String strM83282d = m83282d(context, str);
                    if ((!m83287f(str4) || !TextUtils.isEmpty(strM83282d)) && m83272a(context, str) && (((AgooConstants.ACK_BODY_NULL.equals(str4) || "10".equals(str4)) && str2.equalsIgnoreCase(m83277b(context, str, "SHA1"))) || str2.equalsIgnoreCase(m83277b(context, str, "SHA256")))) {
                        if (m83287f(str4) && strM83282d.matches(str3)) {
                            return true;
                        }
                        if (m83273a(context, str, str3)) {
                            return true;
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m83276a(Context context, JSONObject jSONObject) {
        if (context == null || jSONObject == null) {
            return false;
        }
        return m83275a(context, C23899i.m83300a(jSONObject, "schema"), C23899i.m83300a(jSONObject, "sign"), C23899i.m83300a(jSONObject, "version"), C23899i.m83300a(jSONObject, "checkMode"));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0050 A[Catch: NoSuchAlgorithmException | CertificateEncodingException -> 0x005d, NoSuchAlgorithmException -> 0x005f, Exception -> 0x006c, TRY_LEAVE, TryCatch #1 {Exception -> 0x006c, blocks: (B:4:0x0005, B:9:0x000f, B:15:0x001b, B:17:0x001f, B:19:0x0022, B:21:0x0027, B:22:0x0030, B:28:0x003e, B:33:0x004a, B:35:0x0050, B:42:0x0065, B:40:0x0060, B:31:0x0046, B:25:0x0038, B:12:0x0015), top: B:48:0x0005, inners: #0, #2, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0065 A[Catch: Exception -> 0x006c, TRY_LEAVE, TryCatch #1 {Exception -> 0x006c, blocks: (B:4:0x0005, B:9:0x000f, B:15:0x001b, B:17:0x001f, B:19:0x0022, B:21:0x0027, B:22:0x0030, B:28:0x003e, B:33:0x004a, B:35:0x0050, B:42:0x0065, B:40:0x0060, B:31:0x0046, B:25:0x0038, B:12:0x0015), top: B:48:0x0005, inners: #0, #2, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x003e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String m83277b(Context context, String str, String str2) {
        PackageManager packageManager;
        PackageInfo packageInfo;
        Signature[] signatureArr;
        Signature signature;
        CertificateFactory certificateFactory;
        X509Certificate x509Certificate;
        String strM83270a = null;
        if (context != null) {
            try {
                packageManager = context.getPackageManager();
            } catch (Exception unused) {
            }
        } else {
            packageManager = null;
        }
        if (packageManager != null) {
            try {
                packageInfo = packageManager.getPackageInfo(str, 64);
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
                packageInfo = null;
            }
            if (packageInfo != null && (signatureArr = packageInfo.signatures) != null && signatureArr.length > 0 && (signature = signatureArr[0]) != null) {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(signature.toByteArray());
                try {
                    certificateFactory = CertificateFactory.getInstance("X509");
                } catch (CertificateException e2) {
                    e2.printStackTrace();
                    certificateFactory = null;
                }
                if (certificateFactory == null) {
                    try {
                        x509Certificate = (X509Certificate) certificateFactory.generateCertificate(byteArrayInputStream);
                    } catch (CertificateException e3) {
                        e3.printStackTrace();
                        x509Certificate = null;
                    }
                    try {
                        MessageDigest messageDigest = MessageDigest.getInstance(str2);
                        if (x509Certificate != null) {
                            strM83270a = m83270a(messageDigest.digest(x509Certificate.getEncoded()));
                        }
                    } catch (NoSuchAlgorithmException | CertificateEncodingException e4) {
                        e4.printStackTrace();
                    }
                    if (strM83270a != null) {
                        return strM83270a.replaceAll(SymbolExpUtil.SYMBOL_COLON, "");
                    }
                } else {
                    x509Certificate = null;
                    MessageDigest messageDigest2 = MessageDigest.getInstance(str2);
                    if (x509Certificate != null) {
                    }
                    if (strM83270a != null) {
                    }
                }
            }
        } else {
            packageInfo = null;
            if (packageInfo != null) {
                ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(signature.toByteArray());
                certificateFactory = CertificateFactory.getInstance("X509");
                if (certificateFactory == null) {
                }
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: b */
    public static String m83278b(String str) {
        if (str == null) {
            return "";
        }
        char[] charArray = "0123456789ABCDEF".toCharArray();
        StringBuilder sb = new StringBuilder("");
        for (byte b : str.getBytes()) {
            sb.append(charArray[(b & 240) >> 4]);
            sb.append(charArray[b & 15]);
        }
        return sb.toString().trim();
    }

    /* JADX INFO: renamed from: b */
    public static ArrayList m83279b(Context context, String str) {
        ArrayList arrayList = null;
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                Object objM83299a = C23899i.m83299a(jSONArray, i);
                if (objM83299a instanceof JSONObject) {
                    JSONObject jSONObject = (JSONObject) objM83299a;
                    if ("app".equals(C23899i.m83300a(jSONObject, "type"))) {
                        JSONArray jSONArrayM83301b = C23899i.m83301b(jSONObject, "package_info");
                        ArrayList arrayList2 = new ArrayList();
                        int i2 = 0;
                        while (jSONArrayM83301b != null) {
                            try {
                                if (i2 >= jSONArrayM83301b.length()) {
                                    break;
                                }
                                Object objM83299a2 = C23899i.m83299a(jSONArrayM83301b, i2);
                                if ((objM83299a2 instanceof JSONObject) && m83276a(context, (JSONObject) objM83299a2)) {
                                    arrayList2.add(C23899i.m83300a((JSONObject) objM83299a2, "appEnAbbr"));
                                }
                                i2++;
                            } catch (Exception unused) {
                                return arrayList2;
                            }
                        }
                        arrayList = arrayList2;
                    } else {
                        continue;
                    }
                }
            }
            return arrayList;
        } catch (Exception unused2) {
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m83280c(Context context, String str) {
        return m83277b(context, str, "SHA1");
    }

    /* JADX INFO: renamed from: c */
    public static String m83281c(String str) {
        return !TextUtils.isEmpty((CharSequence) f75486a.get(str)) ? (String) f75486a.get(str) : str;
    }

    /* JADX INFO: renamed from: d */
    public static String m83282d(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 0);
            return packageInfo != null ? packageInfo.versionName : "";
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m83283d(String str) {
        return !Pattern.compile("[^0-9]+").matcher(str).find();
    }

    /* JADX INFO: renamed from: e */
    public static String m83284e(String str) {
        if (str == null) {
            return "";
        }
        try {
            return Pattern.compile("[\":,\\[\\]{}]").matcher(str).replaceAll("").trim();
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m83285e(Context context, String str) {
        return m83272a(context, str);
    }

    /* JADX INFO: renamed from: f */
    private static int m83286f(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 0);
            if (packageInfo != null) {
                return packageInfo.versionCode;
            }
            return 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: f */
    private static boolean m83287f(String str) {
        return AgooConstants.ACK_BODY_NULL.equals(str) || HiAnalyticsConstant.KeyAndValue.NUMBER_01.equals(str);
    }

    /* JADX INFO: renamed from: g */
    private static int m83288g(String str) {
        try {
            return Integer.valueOf(str, 10).intValue();
        } catch (Exception unused) {
            return Integer.MAX_VALUE;
        }
    }
}
