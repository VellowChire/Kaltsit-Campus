package com.byazt.p290bv;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.File;
import java.io.IOException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.bv.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 876, 63})
public class C7282a {

    /* JADX INFO: renamed from: a */
    public static String f30584a;

    /* JADX INFO: renamed from: t */
    public static Map<String, Integer> f30585t = new HashMap();

    /* JADX INFO: renamed from: vf */
    public static String f30586vf;

    static {
        if (C7283dt.m30272vf()) {
            f30584a = Build.SUPPORTED_ABIS[0];
        } else {
            f30584a = Build.CPU_ABI;
        }
        f30585t.put("arm64-v8a", 64);
        f30585t.put("armeabi-v7a", 32);
        f30585t.put("armeabi", 32);
        f30585t.put("x86_64", 64);
        f30585t.put("x86", 32);
        f30585t.put("mips64", 64);
        f30585t.put("mips", 32);
        f30586vf = m30264a();
    }

    /* JADX INFO: renamed from: vf */
    private static Map<String, List<ZipEntry>> m30269vf(ZipFile zipFile) {
        String[] strArrSplit;
        HashMap map = new HashMap();
        Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
        Pattern patternCompile = Pattern.compile("^lib/[^/]+/lib[^/]+.so$");
        while (enumerationEntries.hasMoreElements()) {
            ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
            if (!zipEntryNextElement.isDirectory() && patternCompile.matcher(zipEntryNextElement.getName()).matches() && (strArrSplit = zipEntryNextElement.getName().split(File.separator)) != null && strArrSplit.length >= 2) {
                String str = strArrSplit[strArrSplit.length - 2];
                if (f30585t.containsKey(str)) {
                    if (map.get(str) == null) {
                        map.put(str, new LinkedList());
                    }
                    ((List) map.get(str)).add(zipEntryNextElement);
                }
            }
        }
        C8826qa.m41136vf("NativeLibHelper", "NativeLibHelper getAllSoZipEntries, zipFile=" + zipFile.getName() + ", soEntries=" + map.toString());
        return map;
    }

    /* JADX INFO: renamed from: vf */
    public static String m30267vf() {
        String str = f30586vf;
        if (str != null) {
            return str;
        }
        String strM30264a = m30264a();
        f30586vf = strM30264a;
        return strM30264a;
    }

    /* JADX INFO: renamed from: a */
    private static String m30264a() {
        JSONObject jSONObjectM30266t = m30266t();
        String strM30268vf = m30268vf(jSONObjectM30266t);
        return strM30268vf == null ? m30265a(jSONObjectM30266t) : strM30268vf;
    }

    /* JADX INFO: renamed from: vf */
    private static String m30268vf(JSONObject jSONObject) {
        if (!C7283dt.m30272vf()) {
            return null;
        }
        try {
            String str = (String) C7286vf.m30313vf(C9390c.getContext().getApplicationInfo(), "primaryCpuAbi");
            C8826qa.m41121a("NativeLibHelper", "NativeLibHelper inferHostAbiAuto, primaryCpuAbi=".concat(String.valueOf(str)));
            m30270vf(jSONObject, "primaryCpuAbi", str);
            if (str == null) {
                return null;
            }
            int i = 0;
            if (C7283dt.m30271a()) {
                try {
                    i = Process.is64Bit() ? 64 : 32;
                    C8826qa.m41121a("NativeLibHelper", "NativeLibHelper inferHostAbiAuto, processMode=".concat(String.valueOf(i)));
                } catch (Exception unused) {
                    C8826qa.m41121a("NativeLibHelper", "NativeLibHelper inferHostAbiAuto, processMode exception default=".concat(String.valueOf(i)));
                }
            } else {
                C8826qa.m41121a("NativeLibHelper", "NativeLibHelper inferHostAbiAuto, processMode default=0");
            }
            m30270vf(jSONObject, "processMode", String.valueOf(i));
            if (i != 0) {
                if (f30585t.get(str).intValue() != i) {
                    return null;
                }
                C8826qa.m41121a("NativeLibHelper", "NativeLibHelper inferHostAbiAuto2, sHostAbi=".concat(str));
                return str;
            }
            C8826qa.m41121a("NativeLibHelper", "NativeLibHelper inferHostAbiAuto1, sHostAbi=".concat(str));
            return str;
        } catch (Exception e) {
            C8826qa.m41128t("NativeLibHelper", "NativeLibHelper inferHostAbiAuto failed!", e);
            m30270vf(jSONObject, "autoError", "1");
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m30265a(JSONObject jSONObject) {
        HashSet hashSet;
        String[] strArr;
        try {
            Context context = C9390c.getContext();
            ZipFile zipFile = new ZipFile(new File(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.sourceDir));
            hashSet = new HashSet(m30269vf(zipFile).keySet());
            try {
                zipFile.close();
            } catch (IOException unused) {
                C8826qa.m41121a("NativeLibHelper", "NativeLibHelper inferHostAbiManual, close sourceApkZipFile error!");
            }
            if (C7283dt.m30272vf()) {
                strArr = Build.SUPPORTED_ABIS;
            } else {
                strArr = new String[]{Build.CPU_ABI, Build.CPU_ABI2};
            }
        } catch (Throwable th) {
            C8826qa.m41128t("NativeLibHelper", "NativeLibHelper inferHostAbiManual failed!", th);
            m30270vf(jSONObject, "manualError", "1");
        }
        if (hashSet.isEmpty()) {
            C8826qa.m41121a("NativeLibHelper", "NativeLibHelper inferHostAbiManual, host source apk .so is empty, use supportedABIs[0]=" + strArr[0]);
            m30270vf(jSONObject, "supportedABI0", strArr[0]);
            return strArr[0];
        }
        for (String str : strArr) {
            if (hashSet.contains(str)) {
                C8826qa.m41121a("NativeLibHelper", "NativeLibHelper inferHostAbiManual, match cpuAbi=".concat(String.valueOf(str)));
                m30270vf(jSONObject, "matchCpuAbi", str);
                return str;
            }
        }
        if (C7283dt.m30272vf()) {
            String[] strArr2 = Build.SUPPORTED_ABIS;
            m30270vf(jSONObject, "defaultABI0", strArr2[0]);
            return strArr2[0];
        }
        String str2 = Build.CPU_ABI;
        m30270vf(jSONObject, "defaultABI", str2);
        return str2;
    }

    /* JADX INFO: renamed from: vf */
    private static void m30270vf(JSONObject jSONObject, String str, String str2) {
        try {
            jSONObject.put(str, str2);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: t */
    private static JSONObject m30266t() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("primaryCpuAbi", "0");
            jSONObject.put("processMode", "0");
            jSONObject.put("supportedABI0", "0");
            jSONObject.put("matchCpuAbi", "0");
            jSONObject.put("defaultABI0", "0");
            jSONObject.put("defaultABI", "0");
            jSONObject.put("autoError", "0");
            jSONObject.put("manualError", "0");
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        return jSONObject;
    }
}
