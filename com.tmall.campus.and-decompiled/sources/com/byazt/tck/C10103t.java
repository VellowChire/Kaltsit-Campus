package com.byazt.tck;

import android.content.pm.PackageInfo;
import android.util.Log;
import androidx.annotation.NonNull;
import com.byazt.bfn.C7186t;
import com.byazt.dxk.C7579a;
import com.byazt.eye.C7722vf;
import com.byazt.hwu.C8182a;
import com.byazt.hwu.C8185t;
import com.byazt.p335du.C7565w;
import com.byazt.p381fz.C7926i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p785yc.C10879a;
import com.byazt.xjd.C10736a;
import com.byazt.xjd.C10737t;
import com.byazt.xlv.C10755a;
import com.byazt.xlv.C10757i;
import com.byazt.xml.C10776z;
import com.byazt.ydj.C10890g;
import com.byazt.ydj.C10891i;
import com.byazt.ydj.C10892ju;
import com.byazt.ydj.C10894mj;
import com.byazt.ydj.C10898y;
import com.bytedance.pangle.GlobalParam;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.ZeusLogger;
import com.taobao.android.weex_framework.event.MUSEvent;
import com.ubixnow.ooooo.o0O0o;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.tck.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1255, 15})
public class C10103t {

    /* JADX INFO: renamed from: vf */
    public static final C10776z f45545vf = C10776z.m52844vf();

    /* JADX INFO: renamed from: vf */
    public static boolean m49162vf(final File file, final String str, final int i) {
        final StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("useOpt;");
        final boolean[] zArr = {false};
        try {
            C10776z c10776z = f45545vf;
            c10776z.m52853vf(1000, 0, str, i, null);
            C10736a c10736aM52731vf = C10736a.m52731vf(ZeusLogger.TAG_INSTALL, "PluginInstaller", "install:".concat(String.valueOf(str)));
            m49159vf(C7579a.f32187dt, C7579a.vf.f32210jq, str, i, -1L, null);
            m49146a(str, i);
            C10894mj.m53186vf(C8185t.m37088vf(str, i));
            C7722vf.m33717vf(false, new C7722vf.vf() { // from class: com.byazt.tck.t.1
                @Override // com.byazt.eye.C7722vf.vf
                /* JADX INFO: renamed from: vf */
                public void mo33718vf() throws Throwable {
                    C10103t.m49164w(file, str, i, stringBuffer);
                }
            }, new C7722vf.vf() { // from class: com.byazt.tck.t.2
                @Override // com.byazt.eye.C7722vf.vf
                /* JADX INFO: renamed from: vf */
                public void mo33718vf() throws Throwable {
                    final Map mapM49154mj = C10103t.m49154mj(file, str, i, stringBuffer);
                    C10103t.m49165y(file, str, i, stringBuffer);
                    C10103t.m49148a(C10103t.m49152g(file, str, i, stringBuffer), str, i, stringBuffer);
                    if (!C10890g.m53132mj()) {
                        C10103t.m49147a(str, i, (Map<String, List<ZipEntry>>) mapM49154mj, stringBuffer);
                        zArr[0] = C10103t.m49149a(str, i, false, stringBuffer);
                        C10103t.m49156t(str, i);
                    } else {
                        final boolean[] zArr2 = {false};
                        C7722vf.m33717vf(false, new C7722vf.vf() { // from class: com.byazt.tck.t.2.1
                            @Override // com.byazt.eye.C7722vf.vf
                            /* JADX INFO: renamed from: vf */
                            public void mo33718vf() throws Throwable {
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                C10103t.m49147a(str, i, (Map<String, List<ZipEntry>>) mapM49154mj, stringBuffer);
                            }
                        }, new C7722vf.vf() { // from class: com.byazt.tck.t.2.2
                            @Override // com.byazt.eye.C7722vf.vf
                            /* JADX INFO: renamed from: vf */
                            public void mo33718vf() throws Throwable {
                                boolean[] zArr3 = zArr2;
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                zArr3[0] = C10103t.m49151fo(file, str, i, stringBuffer);
                            }
                        });
                        zArr[0] = C10103t.m49149a(str, i, zArr2[0], stringBuffer);
                    }
                }
            });
            C10894mj.m53182vf(file);
            m49159vf(C7579a.f32190i, C7579a.vf.f32225tn, str, i, c10736aM52731vf.m52732vf(), stringBuffer.toString());
            c10736aM52731vf.m52733vf("success");
            c10776z.m52853vf(1100, 0, str, i, null);
            return true;
        } catch (Throwable th) {
            if (th instanceof vf) {
                ZeusLogger.m55335w(ZeusLogger.TAG_INSTALL, "PluginInstaller " + str + " install failed.", th);
            } else {
                ZeusLogger.m55335w(ZeusLogger.TAG_INSTALL, "PluginInstaller " + str + " install failed unknown error.", th);
                m49159vf(C7579a.f32190i, C7579a.vf.f32200c, str, i, -1L, stringBuffer.toString());
                f45545vf.m52853vf(1100, -1, str, i, th);
            }
            if (zArr[0]) {
                C10892ju.m53141vf().m53168vf(str, i, "install");
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m49146a(String str, int i) {
        int iM53143a = C10892ju.m53141vf().m53143a(str, i, "install");
        int iM53143a2 = C10892ju.m53141vf().m53143a(str, i, MUSEvent.ON_LOAD);
        int removeApkEntryFlag = GlobalParam.getInstance().getRemoveApkEntryFlag(str);
        if (iM53143a > 3 || iM53143a2 > 3) {
            removeApkEntryFlag = 0;
        }
        C10892ju.m53141vf().m53166vf(str, i, removeApkEntryFlag);
        C10892ju.m53141vf().m53160t(str, i, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static boolean m49149a(String str, int i, boolean z, StringBuffer stringBuffer) {
        int iM53173y = C10892ju.m53141vf().m53173y(str, i);
        boolean z2 = (iM53173y & 1) != 0;
        boolean z3 = (iM53173y & 2) != 0;
        if (!z2 && !z3) {
            stringBuffer.append("removeEntry skip;");
            return false;
        }
        boolean z4 = z && z2;
        String strM37075a = C8185t.m37075a(str, i);
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zM53075vf = C10879a.m53075vf(strM37075a, z4, z3, str, i, 1);
        stringBuffer.append("removeEntry cost:");
        stringBuffer.append(System.currentTimeMillis() - jCurrentTimeMillis);
        stringBuffer.append(";");
        return zM53075vf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m49148a(String str, String str2, int i, StringBuffer stringBuffer) throws vf {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        int iM29455vf = new C7186t().m29455vf(new File(str), false, sb);
        stringBuffer.append(iM29455vf == 100 ? "modifyRes" : "noModifyRes");
        stringBuffer.append(" cost:");
        stringBuffer.append(System.currentTimeMillis() - jCurrentTimeMillis);
        stringBuffer.append(";");
        if (iM29455vf == 100 || iM29455vf == 200) {
            return;
        }
        String string = sb.toString();
        m49159vf(C7579a.f32190i, C7579a.vf.f32231yz, str2, i, -1L, string);
        f45545vf.m52853vf(1100, -2, str2, i, null);
        throw new vf("modifyRes failed. result = " + iM29455vf + ", errorLog = " + string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static void m49164w(File file, String str, int i, StringBuffer stringBuffer) throws vf {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                StringBuilder sb = new StringBuilder();
                if (C7926i.m35133vf(file.getAbsolutePath(), str, sb)) {
                } else {
                    throw new RuntimeException("安装包签名校验失败[1]:".concat(String.valueOf(sb)));
                }
            } catch (Exception e) {
                m49159vf(C7579a.f32190i, C7579a.vf.f32217ot, str, i, -1L, Log.getStackTraceString(e));
                f45545vf.m52853vf(1100, -3, str, i, e);
                throw new vf(e.getMessage(), e);
            }
        } finally {
            stringBuffer.append("checkSignature cost:");
            stringBuffer.append(System.currentTimeMillis() - jCurrentTimeMillis);
            stringBuffer.append(";");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: mj */
    public static Map<String, List<ZipEntry>> m49154mj(File file, String str, int i, StringBuffer stringBuffer) throws vf {
        String str2 = "插件包包含so不符合宿主ABI类型";
        if (!GlobalParam.getInstance().checkMatchHostAbi()) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                C10891i<Boolean, Map<String, List<ZipEntry>>> c10891iM37054vf = C8182a.m37054vf(file);
                boolean zBooleanValue = c10891iM37054vf.f49487vf.booleanValue();
                Map<String, List<ZipEntry>> map = c10891iM37054vf.f49486a;
                if (zBooleanValue) {
                    return map;
                }
                throw new vf(str2);
            } catch (Exception e) {
                m49159vf(C7579a.f32190i, C7579a.vf.f32224td, str, i, -1L, null);
                f45545vf.m52853vf(1100, -5, str, i, e);
                throw new vf(str2, e);
            }
        } finally {
            stringBuffer.append("checkMatchHostAbi cost:");
            stringBuffer.append(System.currentTimeMillis() - jCurrentTimeMillis);
            stringBuffer.append(";");
        }
        stringBuffer.append("checkMatchHostAbi cost:");
        stringBuffer.append(System.currentTimeMillis() - jCurrentTimeMillis);
        stringBuffer.append(";");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static void m49165y(File file, String str, int i, StringBuffer stringBuffer) throws vf {
        PackageInfo packageArchiveInfo;
        List listAsList;
        String[] strArr;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                PackageInfo packageInfo = Zeus.getAppApplication().getPackageManager().getPackageInfo(Zeus.getAppApplication().getPackageName(), 4096);
                packageArchiveInfo = Zeus.getAppApplication().getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), 4096);
                listAsList = Arrays.asList(packageInfo.requestedPermissions);
                strArr = packageArchiveInfo.requestedPermissions;
            } catch (Exception e) {
                m49159vf(C7579a.f32190i, C7579a.vf.f32201cp, str, i, -1L, null);
                f45545vf.m52853vf(1100, -4, str, i, e);
                throw new vf("安装包权限校验失败", e);
            }
        } finally {
            stringBuffer.append("checkPermissions cost:");
            stringBuffer.append(System.currentTimeMillis() - jCurrentTimeMillis);
            stringBuffer.append(";");
        }
        if (strArr != null && strArr.length > 0) {
            ArrayList arrayList = new ArrayList();
            for (String str2 : packageArchiveInfo.requestedPermissions) {
                if (!listAsList.contains(str2)) {
                    arrayList.add(str2);
                }
            }
            if (!arrayList.isEmpty()) {
                ZeusLogger.m55334w("PluginInstaller", "The following permissions are declared in the plugin but not in the host: ".concat(String.valueOf(arrayList)));
                if (GlobalParam.getInstance().checkPermission()) {
                    throw new vf("The following permissions are declared in the plugin but not in the host: ".concat(String.valueOf(arrayList)));
                }
                stringBuffer.append("checkPermissions cost:");
                stringBuffer.append(System.currentTimeMillis() - jCurrentTimeMillis);
                stringBuffer.append(";");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static String m49152g(File file, String str, int i, StringBuffer stringBuffer) throws vf {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strM37075a = C8185t.m37075a(str, i);
        try {
            try {
                C10898y.m53200vf(file.getAbsolutePath(), strM37075a);
                return strM37075a;
            } catch (Exception e) {
                m49159vf(C7579a.f32190i, C7579a.vf.f32218p, str, i, -1L, null);
                f45545vf.m52853vf(1100, -6, str, i, e);
                throw new vf("安装包拷贝失败", e);
            }
        } finally {
            stringBuffer.append("copyApk cost:");
            stringBuffer.append(System.currentTimeMillis() - jCurrentTimeMillis);
            stringBuffer.append(";");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m49147a(String str, int i, Map<String, List<ZipEntry>> map, StringBuffer stringBuffer) throws vf {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                C8182a.m37059vf(new File(C8185t.m37075a(str, i)), new File(C8185t.m37077dt(str, i)), str, map);
            } catch (Exception e) {
                m49159vf(C7579a.f32190i, C7579a.vf.f32204e, str, i, -1L, C10737t.m52735vf((Object) e));
                f45545vf.m52853vf(1100, -7, str, i, e);
                throw new vf("安装包动态库拷贝失败", e);
            }
        } finally {
            stringBuffer.append("copySo cost:");
            stringBuffer.append(System.currentTimeMillis() - jCurrentTimeMillis);
            stringBuffer.append(";");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: fo */
    public static boolean m49151fo(File file, String str, int i, StringBuffer stringBuffer) throws vf {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                if (C10890g.m53132mj()) {
                    String strM37084t = C8185t.m37084t(str, i);
                    String strM37075a = C8185t.m37075a(str, i);
                    StringBuilder sb = new StringBuilder();
                    sb.append(strM37084t);
                    String str2 = File.separator;
                    sb.append(str2);
                    sb.append(C10755a.m52774vf(strM37075a));
                    String string = sb.toString();
                    if (C10755a.m52775vf(strM37075a, strM37084t + str2 + C10755a.m52774vf(strM37075a))) {
                        if (C10755a.m52776vf(string)) {
                            stringBuffer.append("dexOpt1 cost:");
                            stringBuffer.append(System.currentTimeMillis() - jCurrentTimeMillis);
                            stringBuffer.append(";");
                            return true;
                        }
                    }
                }
                stringBuffer.append("dexOpt1 cost:");
                stringBuffer.append(System.currentTimeMillis() - jCurrentTimeMillis);
                stringBuffer.append(";");
                return false;
            } catch (Exception e) {
                m49159vf(C7579a.f32190i, C7579a.vf.f32228ww, str, i, -1L, null);
                throw new vf("dexOpt1失败", e);
            }
        } catch (Throwable th) {
            stringBuffer.append("dexOpt1 cost:");
            stringBuffer.append(System.currentTimeMillis() - jCurrentTimeMillis);
            stringBuffer.append(";");
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static void m49156t(String str, int i) throws vf {
        try {
            if (!C10890g.m53137w() && !C10890g.m53138y()) {
                return;
            }
            C10892ju.m53141vf().m53144a(str, i, false);
            C10755a.m52772vf(Zeus.getAppApplication()).edit().putInt(str, i).apply();
            C10757i.m52800vf();
        } catch (Exception e) {
            m49159vf(C7579a.f32190i, C7579a.vf.f32228ww, str, i, -1L, null);
            throw new vf("dexOpt2失败", e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m49159vf(String str, int i, @NonNull String str2, int i2, long j, String str3) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject.putOpt(o0O0o.o000o000, C10737t.m52735vf(Integer.valueOf(i)));
            jSONObject.putOpt("plugin_package_name", C10737t.m52735vf(str2));
            jSONObject.putOpt("version_code", C10737t.m52735vf(Integer.valueOf(i2)));
            jSONObject3.putOpt("duration", Integer.valueOf(C10737t.m52734a(Long.valueOf(j))));
            jSONObject2.putOpt("message", C10737t.m52735vf(str3));
        } catch (JSONException e) {
            C7565w.m32366vf(e);
        }
        C7579a.m32427vf().m32429vf(str, jSONObject, jSONObject3, jSONObject2);
    }

    /* JADX INFO: renamed from: com.byazt.tck.t$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1255, 77})
    public static class vf extends IOException {
        private vf(String str) {
            super(str);
        }

        private vf(String str, Throwable th) {
            super(str, th);
        }
    }
}
