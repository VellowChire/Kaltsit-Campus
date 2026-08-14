package com.byazt.hvi;

import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.dxk.C7579a;
import com.byazt.hwu.C8185t;
import com.byazt.p335du.C7565w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.tck.C10101dt;
import com.byazt.tck.C10103t;
import com.byazt.tck.C10104vf;
import com.byazt.xml.C10776z;
import com.byazt.xml.InterfaceC10770l;
import com.byazt.ydj.C10890g;
import com.byazt.ydj.C10892ju;
import com.byazt.ydj.C10894mj;
import com.byazt.ydj.C10898y;
import com.bytedance.pangle.PluginClassLoader;
import com.bytedance.pangle.ZeusPluginStateListener;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.plugin.Plugin;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.hvi.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1279, 63})
public class C8171a {
    /* JADX INFO: renamed from: vf */
    public static int m37012vf(String str) {
        String strM37087vf;
        File[] fileArrM37078fo;
        int i = -1;
        if (TextUtils.isEmpty(str) || (strM37087vf = C8185t.m37087vf(str)) == null) {
            return -1;
        }
        File[] fileArrListFiles = new File(strM37087vf).listFiles(new FileFilter() { // from class: com.byazt.hvi.a.1
            @Override // java.io.FileFilter
            public boolean accept(File file) {
                return file != null && file.getName().matches("^version-(\\d+)$");
            }
        });
        if (fileArrListFiles != null && fileArrListFiles.length > 0) {
            for (File file : fileArrListFiles) {
                int i2 = Integer.parseInt(file.getName().split("-")[1]);
                if (i2 > i && C10892ju.m53141vf().m53149dt(str, i2) && (fileArrM37078fo = C8185t.m37078fo(str, i2)) != null && fileArrM37078fo.length > 0) {
                    i = i2;
                }
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: vf */
    public static void m37014vf(final String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strM37087vf = C8185t.m37087vf(str);
        if (TextUtils.isEmpty(strM37087vf)) {
            return;
        }
        final String strConcat = "version-".concat(String.valueOf(i));
        new File(strM37087vf).listFiles(new FileFilter() { // from class: com.byazt.hvi.a.2
            @Override // java.io.FileFilter
            public boolean accept(File file) {
                if (file != null && !strConcat.equals(file.getName())) {
                    C10894mj.m53186vf(file.getAbsolutePath());
                    if (file.getName().matches("^version-(\\d+)$")) {
                        C10892ju.m53141vf().m53169vf(str, Integer.parseInt(file.getName().split("-")[1]), false);
                    }
                }
                return false;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0091  */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C8172vf m37013vf(File file, List<File> list) throws JSONException, IOException {
        FileInputStream fileInputStream;
        InputStreamReader inputStreamReader;
        ?? bufferedReader;
        if (file != null && list != null && list.size() > 0) {
            try {
                StringBuilder sb = new StringBuilder();
                fileInputStream = new FileInputStream(file);
                try {
                    inputStreamReader = new InputStreamReader(fileInputStream);
                    try {
                        bufferedReader = new BufferedReader(inputStreamReader);
                        while (true) {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                sb.append(line);
                            } catch (Throwable th) {
                                th = th;
                                bufferedReader = bufferedReader;
                                try {
                                    ZeusLogger.m55334w(ZeusLogger.TAG_INSTALL, "DexPluginUtils parse dex config fail throw error ".concat(String.valueOf(th)));
                                    if (fileInputStream != null) {
                                    }
                                    if (inputStreamReader != null) {
                                    }
                                    if (bufferedReader != 0) {
                                    }
                                    return null;
                                } catch (Throwable th2) {
                                    if (fileInputStream != null) {
                                        fileInputStream.close();
                                    }
                                    if (inputStreamReader != null) {
                                        inputStreamReader.close();
                                    }
                                    if (bufferedReader != 0) {
                                        bufferedReader.close();
                                    }
                                    throw th2;
                                }
                            }
                        }
                        InterfaceC10770l interfaceC10770lM52850dt = C10776z.m52844vf().m52850dt();
                        if (interfaceC10770lM52850dt != null) {
                            String strMo43016vf = interfaceC10770lM52850dt.mo43016vf(sb.toString());
                            if (!TextUtils.isEmpty(strMo43016vf)) {
                                JSONObject jSONObject = new JSONObject(strMo43016vf);
                                ZeusLogger.m55330i(ZeusLogger.TAG_INSTALL, "DexPluginUtils parse dex config json success");
                                C8172vf c8172vfM37018vf = C8172vf.m37018vf(jSONObject, file, list);
                                fileInputStream.close();
                                inputStreamReader.close();
                                bufferedReader.close();
                                return c8172vfM37018vf;
                            }
                            ZeusLogger.m55334w(ZeusLogger.TAG_INSTALL, "DexPluginUtils parse dex config fail decode content is empty");
                        } else {
                            ZeusLogger.m55334w(ZeusLogger.TAG_INSTALL, "DexPluginUtils parse dex config fail decode callback is null");
                        }
                        fileInputStream.close();
                        inputStreamReader.close();
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedReader = 0;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    inputStreamReader = null;
                    bufferedReader = inputStreamReader;
                    ZeusLogger.m55334w(ZeusLogger.TAG_INSTALL, "DexPluginUtils parse dex config fail throw error ".concat(String.valueOf(th)));
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    if (inputStreamReader != null) {
                        inputStreamReader.close();
                    }
                    if (bufferedReader != 0) {
                        bufferedReader.close();
                    }
                    return null;
                }
            } catch (Throwable th5) {
                th = th5;
                fileInputStream = null;
                inputStreamReader = null;
            }
            bufferedReader.close();
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m37015vf(C8172vf c8172vf, long j) {
        List<File> listM37021dt;
        File fileM37022i;
        if (c8172vf != null) {
            listM37021dt = c8172vf.m37021dt();
            fileM37022i = c8172vf.m37022i();
        } else {
            listM37021dt = null;
            fileM37022i = null;
        }
        if (fileM37022i == null || listM37021dt == null || listM37021dt.size() <= 0) {
            ZeusLogger.m55334w(ZeusLogger.TAG_INSTALL, "DexPluginUtils install dex fail config is null");
        } else {
            int iM37024t = c8172vf.m37024t();
            String strM37020a = c8172vf.m37020a();
            ZeusPluginStateListener.postStateChange(strM37020a, 11, new Object[0]);
            C10103t.m49159vf(C7579a.f32187dt, C7579a.vf.f32210jq, strM37020a, iM37024t, -1L, null);
            ZeusLogger.m55330i(ZeusLogger.TAG_INSTALL, "DexPluginUtils install dex start packageName = " + strM37020a + " version is " + iM37024t);
            String strM53175z = C10892ju.m53141vf().m53175z(strM37020a);
            if (!TextUtils.isEmpty(strM53175z) && m37012vf(strM53175z) >= iM37024t) {
                C10103t.m49159vf(C7579a.f32190i, C7579a.vf.f32200c, strM37020a, iM37024t, -1L, "dex installed version more than download version can no install new dex zip");
                ZeusLogger.m55334w(ZeusLogger.TAG_INSTALL, "DexPluginUtils ".concat("dex installed version more than download version can no install new dex zip"));
                return false;
            }
            String strM37023mj = TextUtils.isEmpty(c8172vf.m37023mj()) ? strM37020a : c8172vf.m37023mj();
            if (!C8185t.m37079g(strM37023mj, iM37024t)) {
                try {
                    ZeusLogger.m55330i(ZeusLogger.TAG_INSTALL, "DexPluginUtils install dex no dir need install packageName=" + strM37020a + " version=" + iM37024t);
                    for (File file : listM37021dt) {
                        if (file.getName().endsWith(".dex")) {
                            String strM37089vf = C8185t.m37089vf(strM37023mj, iM37024t, file.getName());
                            ZeusLogger.m55330i(ZeusLogger.TAG_INSTALL, "DexPluginUtils install dex = " + file.getName());
                            C10898y.m53200vf(file.getAbsolutePath(), strM37089vf);
                        }
                    }
                    if (fileM37022i.getName().endsWith(".json")) {
                        String strM37093z = C8185t.m37093z(strM37023mj, iM37024t);
                        ZeusLogger.m55330i(ZeusLogger.TAG_INSTALL, "DexPluginUtils install dex config = " + fileM37022i.getName());
                        C10898y.m53200vf(fileM37022i.getAbsolutePath(), strM37093z);
                    }
                    if (C8185t.m37079g(strM37023mj, iM37024t)) {
                        ZeusLogger.m55330i(ZeusLogger.TAG_INSTALL, "DexPluginUtils install dex success packageName = " + strM37020a + " version = " + iM37024t);
                        ZeusPluginStateListener.postStateChange(strM37020a, 12, new Object[0]);
                        C10103t.m49159vf(C7579a.f32190i, C7579a.vf.f32225tn, strM37020a, iM37024t, SystemClock.elapsedRealtime() - j, "install success");
                        C10892ju.m53141vf().m53169vf(strM37023mj, iM37024t, true);
                        if (!TextUtils.isEmpty(c8172vf.m37023mj())) {
                            C10892ju.m53141vf().m53161t(strM37020a, strM37023mj);
                            C10892ju.m53141vf().m53148dt(strM37020a, strM53175z);
                        }
                        return true;
                    }
                    C10103t.m49159vf(C7579a.f32190i, C7579a.vf.f32200c, strM37020a, iM37024t, -1L, "install dir not exists");
                    ZeusLogger.m55334w(ZeusLogger.TAG_INSTALL, "DexPluginUtils ".concat("install dir not exists"));
                } catch (Exception e) {
                    C10103t.m49159vf(C7579a.f32190i, C7579a.vf.f32200c, strM37020a, iM37024t, -1L, "throw exception: ".concat(String.valueOf(e)));
                    ZeusLogger.m55334w(ZeusLogger.TAG_INSTALL, "DexPluginUtils install dex fail throw exception");
                    C7565w.m32366vf(e);
                }
            } else {
                C10103t.m49159vf(C7579a.f32190i, C7579a.vf.f32225tn, strM37020a, iM37024t, SystemClock.elapsedRealtime() - j, "install success 已经安装完成");
                ZeusLogger.m55330i(ZeusLogger.TAG_INSTALL, "DexPluginUtils install dex already install packageName = " + strM37020a + " version = " + iM37024t);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static String m37011a(String str) {
        return (str == null || !str.endsWith(SymbolExpUtil.SYMBOL_COLON)) ? str : str.substring(0, str.length() - 1);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m37016vf(Plugin plugin, StringBuilder sb) {
        try {
            if (plugin == null) {
                sb.append("loadDexPlugin fail, plugin == null;");
                return false;
            }
            if (!plugin.isInstalled()) {
                sb.append("loadDexPlugin fail, plugin is not installed");
                return false;
            }
            if (!(plugin instanceof C10104vf)) {
                sb.append("loadDexPlugin fail, plugin must be dexPlugin");
                return false;
            }
            String strM53175z = C10892ju.m53141vf().m53175z(plugin.mPkgName);
            if (TextUtils.isEmpty(strM53175z)) {
                strM53175z = plugin.mPkgName;
            }
            int iM37012vf = m37012vf(strM53175z);
            if (iM37012vf == -1) {
                sb.append("loadDexPlugin fail, get Plugin version is -1");
                return false;
            }
            File[] fileArrM37078fo = C8185t.m37078fo(strM53175z, iM37012vf);
            if (fileArrM37078fo != null && fileArrM37078fo.length != 0) {
                String strM37093z = C8185t.m37093z(strM53175z, iM37012vf);
                if (TextUtils.isEmpty(strM37093z)) {
                    sb.append("loadDexPlugin fail, configFileString is empty");
                    return false;
                }
                File file = new File(strM37093z);
                if (file.exists() && file.isFile()) {
                    C8172vf c8172vfM37013vf = m37013vf(file, (List<File>) Arrays.asList(fileArrM37078fo));
                    ((C10104vf) plugin).m49170vf(c8172vfM37013vf);
                    if (c8172vfM37013vf == null) {
                        sb.append("loadDexPlugin fail, config is null");
                        return false;
                    }
                    if (!c8172vfM37013vf.m37026vf()) {
                        sb.append("loadDexPlugin fail, check dex fail");
                        return false;
                    }
                    StringBuilder sb2 = new StringBuilder();
                    for (File file2 : fileArrM37078fo) {
                        if (file2.isFile()) {
                            sb2.append(file2.getAbsolutePath());
                            sb2.append(SymbolExpUtil.SYMBOL_COLON);
                        }
                    }
                    String strM37011a = m37011a(sb2.toString());
                    if (TextUtils.isEmpty(strM37011a)) {
                        sb.append("loadDexPlugin fail, dexPath is empty");
                        return false;
                    }
                    sb.append("loadDexPlugin dexpath: ".concat(String.valueOf(strM37011a)));
                    PluginClassLoader pluginClassLoaderM49132vf = plugin.mClassLoader;
                    if (pluginClassLoaderM49132vf == null) {
                        pluginClassLoaderM49132vf = C10101dt.m49132vf(plugin, strM53175z, sb);
                    }
                    if (pluginClassLoaderM49132vf != null) {
                        if (C10890g.m53124fo()) {
                            sb.append("loadDexPlugin addDexPath success dexPath=".concat(String.valueOf(strM37011a)));
                            return C10101dt.m49141vf(pluginClassLoaderM49132vf, strM37011a);
                        }
                    } else {
                        sb.append("loadDexPlugin makeDexPluginClassLoader fail: classLoader is null");
                    }
                    return false;
                }
                sb.append("loadDexPlugin fail, config file is not exists or is not file");
                return false;
            }
            sb.append("loadDexPlugin fail, get dex files is null or length is 0");
            return false;
        } catch (Throwable th) {
            sb.append("loadDexPlugin fail, throw error ");
            sb.append(th);
            return false;
        }
    }
}
