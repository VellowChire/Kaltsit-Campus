package com.p1574uc.webview.base.p1576io;

import android.content.Context;
import android.text.TextUtils;
import com.p1574uc.webview.base.EnvInfo;
import com.p1574uc.webview.base.annotations.Reflection;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class PathUtils {

    /* JADX INFO: renamed from: a */
    public static final Map<String, String> f74085a = new HashMap();

    /* JADX INFO: renamed from: a */
    public static File m81599a(Context context) {
        return new File(m81610d(context), "stsdt");
    }

    @Reflection
    public static File getDirCoreLib(File file) {
        return new File(new File(file, "lib"), EnvInfo.is64Bit() ? "arm64-v8a" : "armeabi-v7a");
    }

    @Reflection
    public static File getFileCoreLib(File file) {
        return new File(file, "libwebviewuc.so");
    }

    @Reflection
    public static File getFileJsiLib(File file) {
        return new File(file, "libjsi.so");
    }

    @Reflection
    public static File getFileCoreDex(File file) {
        return new File(file, "core.jar");
    }

    @Reflection
    public static File getFileCoreRawDex(File file) {
        return new File(file, "core.dex");
    }

    /* JADX INFO: renamed from: b */
    public static File m81605b(Context context) {
        return new File(m81610d(context), EnvInfo.is64Bit() ? "lci64" : "lci");
    }

    /* JADX INFO: renamed from: c */
    public static File m81609c(Context context) {
        return m81602a(context.getApplicationInfo().nativeLibraryDir);
    }

    /* JADX INFO: renamed from: a */
    public static File m81602a(String str) {
        return new File(str, "libkernelu4_7z_uc.so");
    }

    @Reflection
    public static File getDirRoot(Context context) {
        return C23700d.m81633a(context.getDir("u4sdk", 0));
    }

    @Reflection
    public static File getDirCache(Context context) {
        return C23700d.m81633a(new File(getDirRoot(context), ".cache"));
    }

    /* JADX INFO: renamed from: d */
    public static File m81610d(Context context) {
        return C23700d.m81633a(new File(getDirRoot(context), ".inner"));
    }

    /* JADX INFO: renamed from: e */
    public static File m81612e(Context context) {
        return C23700d.m81633a(new File(getDirRoot(context), "dlibs"));
    }

    /* JADX INFO: renamed from: f */
    public static File m81613f(Context context) {
        return C23700d.m81633a(new File(getDirRoot(context), "player"));
    }

    /* JADX INFO: renamed from: g */
    public static File m81614g(Context context) {
        return C23700d.m81633a(new File(getDirRoot(context), "cpn"));
    }

    /* JADX INFO: renamed from: h */
    public static File m81615h(Context context) {
        return new File(getDirRoot(context), ".u4patch");
    }

    /* JADX INFO: renamed from: a */
    public static File m81600a(Context context, File file) {
        return C23700d.m81634a(m81612e(context), generateName(file));
    }

    /* JADX INFO: renamed from: a */
    public static File m81601a(Context context, String str, long j, long j2) {
        return C23700d.m81634a(m81612e(context), generateName(str, j, j2));
    }

    /* JADX INFO: renamed from: i */
    public static File m81616i(Context context) {
        return C23700d.m81634a(getDirCache(context), "unz");
    }

    @Reflection
    public static File getDirCacheUpdate(Context context) {
        return C23700d.m81634a(getDirCache(context), "upd");
    }

    /* JADX INFO: renamed from: a */
    public static C23698b m81596a(Context context, String str) {
        return new C23698b(new File(m81610d(context), "lckdlb"), false, str);
    }

    /* JADX INFO: renamed from: a */
    public static Object m81603a() {
        return "lckdlb";
    }

    /* JADX INFO: renamed from: a */
    private static C23699c m81598a(File file, String str) {
        return new C23699c(file, str);
    }

    /* JADX INFO: renamed from: a */
    public static C23699c m81597a(File file) {
        return m81598a(file, ".unz");
    }

    /* JADX INFO: renamed from: b */
    public static C23699c m81604b(File file) {
        return m81598a(file, ".wvf" + EnvInfo.m81485e());
    }

    /* JADX INFO: renamed from: c */
    public static C23699c m81608c(File file) {
        return m81598a(file, ".fc");
    }

    /* JADX INFO: renamed from: b */
    public static String m81606b() {
        return ".ncd" + EnvInfo.m81485e();
    }

    /* JADX INFO: renamed from: d */
    public static File m81611d(File file) {
        if (file == null) {
            return null;
        }
        String name = file.getName();
        if (!TextUtils.isEmpty(name) && name.endsWith(".so")) {
            try {
                File parentFile = file.getParentFile().getParentFile().getParentFile();
                if (parentFile != null) {
                    return parentFile;
                }
            } catch (Throwable unused) {
            }
        }
        return file.getParentFile();
    }

    @Reflection
    public static String generateName(File file) {
        return generateName(file.getAbsolutePath(), file.length(), file.lastModified());
    }

    @Reflection
    public static String generateName(String str, long j, long j2) {
        String strM81607b = m81607b(str.hashCode() + "_" + j + "_" + j2);
        Map<String, String> map = f74085a;
        if (!map.containsKey(strM81607b)) {
            map.put(strM81607b, str + "`" + j + "`" + j2);
        }
        return strM81607b;
    }

    /* JADX INFO: renamed from: b */
    public static String m81607b(String str) {
        return String.valueOf(str.hashCode()).replace('-', '_');
    }
}
