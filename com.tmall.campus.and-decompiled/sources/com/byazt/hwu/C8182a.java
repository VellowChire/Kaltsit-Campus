package com.byazt.hwu;

import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.byazt.p335du.C7565w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.ydj.C10890g;
import com.byazt.ydj.C10891i;
import com.byazt.ydj.C10894mj;
import com.byazt.ydj.C10898y;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.plugin.Plugin;
import com.bytedance.pangle.util.FieldUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.hwu.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1198, 63})
public class C8182a {

    /* JADX INFO: renamed from: a */
    public static Map<String, Integer> f35642a;

    /* JADX INFO: renamed from: vf */
    public static String f35643vf;

    static {
        HashMap map = new HashMap();
        f35642a = map;
        map.put("arm64-v8a", 64);
        f35642a.put("armeabi-v7a", 32);
        f35642a.put("armeabi", 32);
        f35642a.put("x86_64", 64);
        f35642a.put("x86", 32);
        f35642a.put("mips64", 64);
        f35642a.put("mips", 32);
        f35643vf = m37053t();
    }

    /* JADX INFO: renamed from: vf */
    public static void m37059vf(File file, File file2, String str, Map<String, List<ZipEntry>> map) throws Throwable {
        ZipFile zipFile = null;
        try {
            m37060vf(str, file2);
            ZipFile zipFile2 = new ZipFile(file);
            if (map == null) {
                try {
                    map = m37058vf(zipFile2);
                } catch (Throwable th) {
                    th = th;
                    zipFile = zipFile2;
                    if (zipFile != null) {
                        zipFile.close();
                    }
                    throw th;
                }
            }
            boolean zM37064vf = m37064vf(map, f35643vf);
            ZeusLogger.m55330i(ZeusLogger.TAG_SO, "NativeLibHelper copyNativeLib pre-verify-matchHostAbi[" + zM37064vf + "], pkg=" + str);
            if (zM37064vf) {
                List<ZipEntry> listM37057vf = m37057vf(map);
                if (listM37057vf != null && !listM37057vf.isEmpty()) {
                    if (!file2.exists()) {
                        file2.mkdirs();
                    }
                    Iterator<ZipEntry> it = listM37057vf.iterator();
                    while (it.hasNext()) {
                        m37062vf(zipFile2, it.next(), file2);
                    }
                }
                ZeusLogger.m55330i(ZeusLogger.TAG_INSTALL, "NativeLibHelper copyNativeLib, supportedSoEntries empty, pkg=".concat(String.valueOf(str)));
                zipFile2.close();
                return;
            }
            zipFile2.close();
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m37060vf(String str, File file) throws IOException {
        Plugin plugin = Zeus.getPlugin(str);
        if (plugin.mSharedHostSos.size() == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList(plugin.mSharedHostSos);
        String str2 = Zeus.getAppApplication().getApplicationInfo().nativeLibraryDir;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        String[] strArrSplit = str2.split(File.pathSeparator);
        for (String str3 : plugin.mSharedHostSos) {
            for (String str4 : strArrSplit) {
                File file2 = new File(str4, str3);
                if (arrayList.contains(str3) && file2.exists()) {
                    C10898y.m53200vf(file2.getAbsolutePath(), new File(file, str3).getAbsolutePath());
                    ZeusLogger.m55330i(ZeusLogger.TAG_INSTALL, "NativeLibHelper copySoFromHost, hostSoPath=" + file2.getAbsolutePath());
                    arrayList.remove(str3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private static Map<String, List<ZipEntry>> m37058vf(ZipFile zipFile) {
        String[] strArrSplit;
        HashMap map = new HashMap();
        Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
        Pattern patternCompile = Pattern.compile("^lib/[^/]+/lib[^/]+.so$");
        while (enumerationEntries.hasMoreElements()) {
            ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
            if (!zipEntryNextElement.isDirectory() && !zipEntryNextElement.getName().contains("../") && zipEntryNextElement.getName().startsWith("lib/") && patternCompile.matcher(zipEntryNextElement.getName()).matches() && (strArrSplit = zipEntryNextElement.getName().split(File.separator)) != null && strArrSplit.length >= 2) {
                String str = strArrSplit[strArrSplit.length - 2];
                if (f35642a.containsKey(str)) {
                    if (map.get(str) == null) {
                        map.put(str, new LinkedList());
                    }
                    ((List) map.get(str)).add(zipEntryNextElement);
                }
            }
        }
        ZeusLogger.m55330i(ZeusLogger.TAG_SO, "NativeLibHelper getAllSoZipEntries, zipFile=" + zipFile.getName() + ", soEntries=" + map.toString());
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: vf */
    private static List<ZipEntry> m37057vf(Map<String, List<ZipEntry>> map) {
        LinkedList linkedList;
        HashSet hashSet;
        if (map == null || map.isEmpty()) {
            return null;
        }
        linkedList = new LinkedList();
        hashSet = new HashSet();
        String str = f35643vf;
        str.hashCode();
        switch (str) {
            case "mips64":
                m37061vf(map, "mips64", linkedList, hashSet);
                return linkedList;
            case "x86_64":
                m37061vf(map, "x86_64", linkedList, hashSet);
                return linkedList;
            case "armeabi":
                m37061vf(map, "armeabi", linkedList, hashSet);
                m37061vf(map, "armeabi-v7a", linkedList, hashSet);
                return linkedList;
            case "x86":
                m37061vf(map, "x86", linkedList, hashSet);
                return linkedList;
            case "mips":
                m37061vf(map, "mips", linkedList, hashSet);
                return linkedList;
            case "armeabi-v7a":
                m37061vf(map, "armeabi-v7a", linkedList, hashSet);
                m37061vf(map, "armeabi", linkedList, hashSet);
                return linkedList;
            case "arm64-v8a":
                m37061vf(map, "arm64-v8a", linkedList, hashSet);
                return linkedList;
            default:
                return linkedList;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m37061vf(Map<String, List<ZipEntry>> map, String str, List<ZipEntry> list, Set<String> set) {
        List<ZipEntry> list2 = map.get(str);
        if (list2 == null || list2.size() == 0) {
            return;
        }
        for (ZipEntry zipEntry : list2) {
            String strSubstring = zipEntry.getName().substring(zipEntry.getName().lastIndexOf(File.separator) + 1);
            if (!set.contains(strSubstring)) {
                list.add(zipEntry);
                set.add(strSubstring);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m37062vf(ZipFile zipFile, ZipEntry zipEntry, File file) throws IOException {
        String name = zipEntry.getName();
        if (name.contains("..")) {
            return;
        }
        File file2 = new File(file, name.substring(name.lastIndexOf(File.separator) + 1));
        int i = 0;
        boolean z = false;
        do {
            if (file2.exists()) {
                file2.delete();
            }
            try {
                ZeusLogger.m55330i(ZeusLogger.TAG_INSTALL, "NativeLibHelper copySoZipEntry, soZipEntry=" + zipEntry + ", targetSoFile=" + file2);
                C10894mj.m53183vf(zipFile.getInputStream(zipEntry), new FileOutputStream(file2));
                z = true;
            } catch (IOException e) {
                if (i >= 3) {
                    throw e;
                }
                i++;
            }
        } while (!z);
    }

    /* JADX INFO: renamed from: vf */
    public static String m37055vf() {
        String str = f35643vf;
        if (str != null) {
            return str;
        }
        String strM37053t = m37053t();
        f35643vf = strM37053t;
        return strM37053t;
    }

    /* JADX INFO: renamed from: a */
    public static int m37049a() {
        return f35642a.get(m37055vf()).intValue();
    }

    /* JADX INFO: renamed from: t */
    private static String m37053t() {
        JSONObject jSONObjectM37052dt = m37052dt();
        String strM37056vf = m37056vf(jSONObjectM37052dt);
        return strM37056vf == null ? m37050a(jSONObjectM37052dt) : strM37056vf;
    }

    /* JADX INFO: renamed from: vf */
    private static String m37056vf(JSONObject jSONObject) {
        if (!C10890g.m53136vf()) {
            return null;
        }
        try {
            String str = (String) FieldUtils.readField(Zeus.getAppApplication().getApplicationInfo(), "primaryCpuAbi");
            ZeusLogger.m55334w(ZeusLogger.TAG_SO, "NativeLibHelper inferHostAbiAuto, primaryCpuAbi=".concat(String.valueOf(str)));
            m37063vf(jSONObject, "primaryCpuAbi", str);
            if (str == null) {
                return null;
            }
            int i = 0;
            if (C10890g.m53125g()) {
                try {
                    i = Process.is64Bit() ? 64 : 32;
                    ZeusLogger.m55334w(ZeusLogger.TAG_SO, "NativeLibHelper inferHostAbiAuto, processMode=".concat(String.valueOf(i)));
                } catch (Exception unused) {
                    ZeusLogger.m55334w(ZeusLogger.TAG_SO, "NativeLibHelper inferHostAbiAuto, processMode exception default=".concat(String.valueOf(i)));
                }
            } else {
                ZeusLogger.m55334w(ZeusLogger.TAG_SO, "NativeLibHelper inferHostAbiAuto, processMode default=0");
            }
            m37063vf(jSONObject, "processMode", String.valueOf(i));
            if (i != 0) {
                if (f35642a.get(str).intValue() != i) {
                    return null;
                }
                ZeusLogger.m55334w(ZeusLogger.TAG_SO, "NativeLibHelper inferHostAbiAuto2, sHostAbi=".concat(str));
                return str;
            }
            ZeusLogger.m55334w(ZeusLogger.TAG_SO, "NativeLibHelper inferHostAbiAuto1, sHostAbi=".concat(str));
            return str;
        } catch (Exception e) {
            ZeusLogger.errReport(ZeusLogger.TAG_SO, "NativeLibHelper inferHostAbiAuto failed!", e);
            m37063vf(jSONObject, "autoError", "1");
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m37050a(JSONObject jSONObject) {
        HashSet hashSet;
        String[] strArr;
        try {
            ZipFile zipFile = new ZipFile(new File(Zeus.getAppApplication().getPackageManager().getPackageInfo(Zeus.getAppApplication().getPackageName(), 0).applicationInfo.sourceDir));
            hashSet = new HashSet(m37058vf(zipFile).keySet());
            try {
                zipFile.close();
            } catch (IOException unused) {
                ZeusLogger.m55334w(ZeusLogger.TAG_SO, "NativeLibHelper inferHostAbiManual, close sourceApkZipFile error!");
            }
            if (C10890g.m53136vf()) {
                strArr = Build.SUPPORTED_ABIS;
            } else {
                strArr = new String[]{Build.CPU_ABI, Build.CPU_ABI2};
            }
        } catch (Throwable th) {
            ZeusLogger.errReport(ZeusLogger.TAG_SO, "NativeLibHelper inferHostAbiManual failed!", th);
            m37063vf(jSONObject, "manualError", "1");
        }
        if (hashSet.isEmpty()) {
            ZeusLogger.m55334w(ZeusLogger.TAG_SO, "NativeLibHelper inferHostAbiManual, host source apk .so is empty, use supportedABIs[0]=" + strArr[0]);
            m37063vf(jSONObject, "supportedABI0", strArr[0]);
            return strArr[0];
        }
        for (String str : strArr) {
            if (hashSet.contains(str)) {
                ZeusLogger.m55334w(ZeusLogger.TAG_SO, "NativeLibHelper inferHostAbiManual, match cpuAbi=".concat(String.valueOf(str)));
                m37063vf(jSONObject, "matchCpuAbi", str);
                return str;
            }
        }
        if (C10890g.m53136vf()) {
            String[] strArr2 = Build.SUPPORTED_ABIS;
            m37063vf(jSONObject, "defaultABI0", strArr2[0]);
            return strArr2[0];
        }
        String str2 = Build.CPU_ABI;
        m37063vf(jSONObject, "defaultABI", str2);
        return str2;
    }

    /* JADX INFO: renamed from: vf */
    public static C10891i<Boolean, Map<String, List<ZipEntry>>> m37054vf(File file) throws Throwable {
        ZipFile zipFile;
        boolean z;
        HashMap map = new HashMap();
        ZipFile zipFile2 = null;
        try {
            try {
                zipFile = new ZipFile(file);
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e) {
            e = e;
        }
        try {
            map.putAll(m37058vf(zipFile));
            if (map.isEmpty()) {
                ZeusLogger.m55330i(ZeusLogger.TAG_SO, "NativeLibHelper isPluginApkMatchHostAbi [true] soEntries empty, ".concat(String.valueOf(file)));
                z = true;
            } else {
                boolean zM37064vf = m37064vf(map, f35643vf);
                if (zM37064vf) {
                    ZeusLogger.m55330i(ZeusLogger.TAG_SO, "NativeLibHelper isPluginApkMatchHostAbi [" + zM37064vf + "], " + file);
                } else {
                    ZeusLogger.m55334w(ZeusLogger.TAG_SO, "NativeLibHelper isPluginApkMatchHostAbi [" + zM37064vf + "], " + file);
                }
                z = zM37064vf;
            }
            C10891i<Boolean, Map<String, List<ZipEntry>>> c10891i = new C10891i<>(Boolean.valueOf(z), map);
            try {
                zipFile.close();
            } catch (IOException unused) {
                ZeusLogger.m55334w(ZeusLogger.TAG_SO, "NativeLibHelper isPluginApkMatchHostAbi, close sourceApkZipFile error!");
            }
            return c10891i;
        } catch (IOException e2) {
            e = e2;
            zipFile2 = zipFile;
            ZeusLogger.errReport(ZeusLogger.TAG_SO, "NativeLibHelper isPluginApkMatchHostAbi, get sourceApk ZipFile failed!", e);
            C10891i<Boolean, Map<String, List<ZipEntry>>> c10891i2 = new C10891i<>(Boolean.FALSE, map);
            if (zipFile2 != null) {
                try {
                    zipFile2.close();
                } catch (IOException unused2) {
                    ZeusLogger.m55334w(ZeusLogger.TAG_SO, "NativeLibHelper isPluginApkMatchHostAbi, close sourceApkZipFile error!");
                }
            }
            return c10891i2;
        } catch (Throwable th2) {
            th = th2;
            zipFile2 = zipFile;
            if (zipFile2 != null) {
                try {
                    zipFile2.close();
                } catch (IOException unused3) {
                    ZeusLogger.m55334w(ZeusLogger.TAG_SO, "NativeLibHelper isPluginApkMatchHostAbi, close sourceApkZipFile error!");
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m37064vf(Map<String, List<ZipEntry>> map, String str) {
        if (TextUtils.equals(str, "armeabi") || TextUtils.equals(str, "armeabi-v7a")) {
            return map.containsKey("armeabi") || map.containsKey("armeabi-v7a");
        }
        return map.containsKey(str);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m37051a(File file) throws Throwable {
        ZipFile zipFile;
        ZipFile zipFile2 = null;
        try {
            try {
                zipFile = new ZipFile(file);
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e) {
            e = e;
        }
        try {
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            Pattern patternCompile = Pattern.compile("^lib/[^/]+/lib[^/]+.so$");
            while (enumerationEntries.hasMoreElements()) {
                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                if (!zipEntryNextElement.isDirectory() && patternCompile.matcher(zipEntryNextElement.getName()).matches()) {
                    try {
                        zipFile.close();
                        return true;
                    } catch (IOException unused) {
                        ZeusLogger.m55334w(ZeusLogger.TAG_SO, "NativeLibHelper hasNativeLib, close sourceApkZipFile error!");
                        return true;
                    }
                }
            }
            try {
                zipFile.close();
            } catch (IOException unused2) {
                ZeusLogger.m55334w(ZeusLogger.TAG_SO, "NativeLibHelper hasNativeLib, close sourceApkZipFile error!");
            }
            return false;
        } catch (IOException e2) {
            e = e2;
            zipFile2 = zipFile;
            ZeusLogger.errReport(ZeusLogger.TAG_SO, "NativeLibHelper hasNativeLib, get sourceApk ZipFile failed!", e);
            if (zipFile2 != null) {
                try {
                    zipFile2.close();
                } catch (IOException unused3) {
                    ZeusLogger.m55334w(ZeusLogger.TAG_SO, "NativeLibHelper hasNativeLib, close sourceApkZipFile error!");
                }
            }
            return false;
        } catch (Throwable th2) {
            th = th2;
            zipFile2 = zipFile;
            if (zipFile2 != null) {
                try {
                    zipFile2.close();
                } catch (IOException unused4) {
                    ZeusLogger.m55334w(ZeusLogger.TAG_SO, "NativeLibHelper hasNativeLib, close sourceApkZipFile error!");
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m37063vf(JSONObject jSONObject, String str, String str2) {
        try {
            jSONObject.put(str, str2);
        } catch (JSONException e) {
            C7565w.m32366vf(e);
        }
    }

    /* JADX INFO: renamed from: dt */
    private static JSONObject m37052dt() {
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
            C7565w.m32366vf(e);
        }
        return jSONObject;
    }
}
