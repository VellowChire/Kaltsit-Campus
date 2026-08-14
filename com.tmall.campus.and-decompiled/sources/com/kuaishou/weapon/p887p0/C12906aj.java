package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.aj */
/* JADX INFO: loaded from: classes5.dex */
public class C12906aj {

    /* JADX INFO: renamed from: b */
    private static final String[] f54178b = {"/data/local/", "/data/local/bin/", "/data/local/xbin/", "/sbin/", "/su/bin/", "/system/bin/", "/system/bin/.ext/", "/system/bin/failsafe/", "/system/sd/xbin/", "/system/usr/we-need-root/", "/system/xbin/", "/cache/", "/data/", "/dev/"};

    /* JADX INFO: renamed from: a */
    private Context f54179a;

    public C12906aj(Context context) {
        this.f54179a = context;
    }

    /* JADX INFO: renamed from: a */
    public int m58078a() {
        try {
            for (String str : m58076a(C12930bg.f54286z)) {
                if (new File(str, C12930bg.f54285y).exists()) {
                    return 1;
                }
            }
        } catch (Exception unused) {
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m58077b() {
        try {
            String strM58212a = C12929bf.m58212a("ro.build.display.id");
            if (TextUtils.isEmpty(strM58212a)) {
                return false;
            }
            if (strM58212a.contains("flyme")) {
                return true;
            }
            if (strM58212a.toLowerCase().contains("flyme")) {
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public String m58080c() {
        try {
            if (Build.VERSION.SDK_INT > 29) {
                return null;
            }
            return C12897aa.m58042a().m58045b("su -v").replace("\n", "");
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public int m58081d() {
        String strM58044a = C12897aa.m58042a().m58044a("ro.secure");
        return (strM58044a == null || !"0".equals(strM58044a)) ? 1 : 0;
    }

    /* JADX INFO: renamed from: e */
    public int m58082e() {
        String strM58044a = C12897aa.m58042a().m58044a("ro.debuggable");
        return (strM58044a == null || !"0".equals(strM58044a)) ? 1 : 0;
    }

    /* JADX INFO: renamed from: f */
    public int m58083f() {
        String strM58044a = C12897aa.m58042a().m58044a("ro.adb.secure");
        return (strM58044a == null || !"0".equals(strM58044a)) ? 1 : 0;
    }

    /* JADX INFO: renamed from: a */
    private String[] m58076a(String[] strArr) {
        String str;
        ArrayList arrayList = new ArrayList(Arrays.asList(strArr));
        try {
            str = System.getenv("PATH");
        } catch (Exception unused) {
        }
        if (str != null && !"".equals(str)) {
            String[] strArrSplit = str.split(SymbolExpUtil.SYMBOL_COLON);
            int length = strArrSplit.length;
            for (int i = 0; i < length; i++) {
                String str2 = strArrSplit[i];
                if (!str2.endsWith("/")) {
                    str2 = str2 + DXTemplateNamePathUtil.DIR;
                }
                if (!arrayList.contains(str2)) {
                    arrayList.add(str2);
                }
            }
            return (String[]) arrayList.toArray(new String[0]);
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    /* JADX INFO: renamed from: a */
    public String m58079a(String str) {
        try {
            return C12897aa.m58042a().m58045b(str).replace("\n", "");
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: g */
    public JSONObject m58084g() {
        try {
            JSONObject jSONObject = new JSONObject();
            String strM58079a = m58079a(" which su ");
            if (!TextUtils.isEmpty(strM58079a) && strM58079a.length() > 2) {
                jSONObject.put("0", 1);
                jSONObject.put("0-p", strM58079a);
            } else {
                jSONObject.put("0", 0);
            }
            String strM58079a2 = m58079a(" id ");
            if (!TextUtils.isEmpty(strM58079a2)) {
                if (strM58079a2.toLowerCase().contains("uid=0")) {
                    jSONObject.put("1", 1);
                } else {
                    jSONObject.put("1", 0);
                }
            }
            String strM58079a3 = m58079a(" busybox df ");
            if (!TextUtils.isEmpty(strM58079a3) && !strM58079a3.contains("not found")) {
                if (strM58079a3.length() > 30) {
                    jSONObject.put("2", 1);
                } else {
                    jSONObject.put("2", 0);
                }
            }
            if (jSONObject.length() > 0) {
                return jSONObject;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public int m58085h() {
        return new File("/system/app/Superuser.apk").exists() ? 1 : 0;
    }

    /* JADX INFO: renamed from: i */
    public String m58086i() {
        for (String str : f54178b) {
            if (new File(str, "magisk").exists()) {
                return str + "magisk";
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: j */
    public String m58087j() {
        for (String str : f54178b) {
            if (new File(str, C12930bg.f54285y).exists()) {
                return str + C12930bg.f54285y;
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: k */
    public String m58088k() {
        try {
            throw new Exception("");
        } catch (Exception e) {
            for (StackTraceElement stackTraceElement : e.getStackTrace()) {
                if (stackTraceElement.getClassName().equals("com.android.internal.os.ZygoteInit") || stackTraceElement.getMethodName().equals("invoked") || stackTraceElement.getMethodName().equals("main") || stackTraceElement.getMethodName().equals("handleHookedMethod")) {
                    return stackTraceElement.getClassName();
                }
            }
            return "";
        }
    }
}
