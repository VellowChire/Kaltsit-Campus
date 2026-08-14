package com.byazt.p817zn;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.res.XmlResourceParser;
import android.os.Build;
import android.text.TextUtils;
import com.byazt.orr.C9361i;
import com.byazt.p505ln.C8806c;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.wft.C10438t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.kuaishou.weapon.p887p0.C12995g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: renamed from: com.byazt.zn.cz */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 104, MediaPlayer.MEDIA_PLAYER_OPTION_PREPARE_CACHE_MS})
public class C11115cz {
    /* JADX INFO: renamed from: vf */
    public static void m54307vf() {
        Context context = C9390c.getContext();
        if (context != null && C8826qa.m41130t()) {
            m54305vf(context);
            String packageName = context.getPackageName();
            int i = context.getApplicationInfo().targetSdkVersion;
            PackageManager packageManager = context.getPackageManager();
            boolean z = false;
            boolean z2 = false;
            for (ProviderInfo providerInfo : packageManager.queryContentProviders(context.getApplicationInfo().processName, context.getApplicationInfo().uid, 131072)) {
                if ("com.byazt.oap.TTMultiProvider".equals(providerInfo.name)) {
                    String str = packageName + ".TTMultiProvider";
                    if (TextUtils.isEmpty(str) || !str.equals(providerInfo.authority)) {
                        C8826qa.m41125dt("TTAdSdk-InitChecker", "AndroidManifest.xml中TTMultiProvider配置异常：android:authorities，请参考接入文档");
                        C10438t.m50957t(3, "0");
                    } else {
                        C10438t.m50957t(3, "1");
                    }
                    z = true;
                } else {
                    if (providerInfo.authority.equals(packageName + ".TTFileProvider")) {
                        int i2 = Build.VERSION.SDK_INT;
                        if (i < 24) {
                            C8826qa.m41136vf("TTAdSdk-InitChecker", "TTFileProvider不需要适配：target=" + i + "&phone=" + i2 + ", require=24");
                            C10438t.m50957t(3, "1");
                        } else {
                            if (providerInfo.exported) {
                                C8826qa.m41125dt("TTAdSdk-InitChecker", "AndroidManifest.xml中TTFileProvider配置异常：android:exported，请参考接入文档");
                                C10438t.m50957t(3, "0");
                            }
                            if (!providerInfo.grantUriPermissions) {
                                C8826qa.m41125dt("TTAdSdk-InitChecker", "AndroidManifest.xml中TTFileProvider配置异常：android:grantUriPermissions，请参考接入文档");
                                C10438t.m50957t(3, "0");
                            }
                            try {
                                List<vf> listM54306vf = m54306vf(context, Integer.valueOf(String.valueOf(packageManager.getProviderInfo(new ComponentName(packageName, providerInfo.name), 128).metaData.get(FileProvider.META_DATA_FILE_PROVIDER_PATHS))).intValue());
                                if (listM54306vf != null && !listM54306vf.isEmpty()) {
                                    List<vf> listM54304t = m54304t();
                                    List<vf> listM54303dt = m54303dt();
                                    for (vf vfVar : listM54306vf) {
                                        if (vfVar != null) {
                                            listM54304t.remove(vfVar);
                                            listM54303dt.remove(vfVar);
                                        }
                                    }
                                    if (listM54304t.isEmpty() && listM54303dt.isEmpty()) {
                                        C10438t.m50957t(3, "1");
                                    } else {
                                        Iterator<vf> it = listM54304t.iterator();
                                        while (it.hasNext()) {
                                            C8826qa.m41125dt("TTAdSdk-InitChecker", "    TTFileProvider缺少必要路径：" + it.next().toString());
                                        }
                                        Iterator<vf> it2 = listM54303dt.iterator();
                                        while (it2.hasNext()) {
                                            C8826qa.m41125dt("TTAdSdk-InitChecker", "    TTFileProvider缺少可选路径：" + it2.next().toString());
                                        }
                                        C10438t.m50957t(3, "0");
                                    }
                                } else {
                                    C8826qa.m41125dt("TTAdSdk-InitChecker", "AndroidManifest.xml中TTFileProvider中路径配置异常，请参考接入文档");
                                    C10438t.m50957t(3, "0");
                                }
                            } catch (Throwable th) {
                                C8826qa.m41128t("TTAdSdk-InitChecker", "AndroidManifest.xml中TTFileProvider配置错误，请参考接入文档", th);
                                C10438t.m50957t(3, "0");
                            }
                        }
                        z2 = true;
                    }
                }
            }
            try {
                String[] strArr = packageManager.getPackageInfo(packageName, 4096).requestedPermissions;
                if (strArr != null && strArr.length > 0) {
                    List<String> listM54302a = m54302a();
                    for (String str2 : strArr) {
                        if (str2 != null) {
                            listM54302a.remove(str2);
                        }
                    }
                    if (!listM54302a.isEmpty()) {
                        Iterator<String> it3 = listM54302a.iterator();
                        while (it3.hasNext()) {
                            C8826qa.m41125dt("TTAdSdk-InitChecker", "    可能缺少权限：" + it3.next() + "，请参考接入文档");
                        }
                    }
                } else {
                    C8826qa.m41125dt("TTAdSdk-InitChecker", "AndroidManifest.xml中uses-permission配置丢失，请参考接入文档");
                }
            } catch (Throwable th2) {
                C8826qa.m41128t("TTAdSdk-InitChecker", "AndroidManifest.xml中uses-permission配置错误，请参考接入文档", th2);
            }
            try {
                int i3 = Build.VERSION.SDK_INT;
                if (i < 23) {
                    C8826qa.m41136vf("TTAdSdk-InitChecker", "动态权限不需要适配：target=" + i + "&phone=" + i3 + ", require=23");
                } else {
                    boolean zM44248vf = C9361i.m44241vf().m44248vf(context, "android.permission.READ_PHONE_STATE");
                    boolean zM44248vf2 = C9361i.m44241vf().m44248vf(context, C12995g.f54647h);
                    boolean zM44248vf3 = C9361i.m44241vf().m44248vf(context, C12995g.f54646g);
                    boolean zM44248vf4 = C9361i.m44241vf().m44248vf(context, "android.permission.WRITE_EXTERNAL_STORAGE");
                    if (!zM44248vf) {
                        C8826qa.m41125dt("TTAdSdk-InitChecker", "动态权限没有获取，可能影响转化：android.permission.READ_PHONE_STATE");
                    }
                    if (!zM44248vf2) {
                        C8826qa.m41125dt("TTAdSdk-InitChecker", "动态权限没有获取，可能影响转化：android.permission.ACCESS_COARSE_LOCATION");
                    }
                    if (!zM44248vf3) {
                        C8826qa.m41125dt("TTAdSdk-InitChecker", "动态权限没有获取，可能影响转化：android.permission.ACCESS_FINE_LOCATION");
                    }
                    if (!zM44248vf4) {
                        C8826qa.m41125dt("TTAdSdk-InitChecker", "动态权限没有获取，可能影响转化：android.permission.WRITE_EXTERNAL_STORAGE");
                    }
                }
            } catch (Throwable th3) {
                C8826qa.m41128t("TTAdSdk-InitChecker", "动态权限获取异常，请检查并详细阅读接入文档", th3);
            }
            if (!z) {
                C8826qa.m41125dt("TTAdSdk-InitChecker", "××您没有配置TTMultiProvider，请参考接入文档，否则影响转化××");
            }
            if (z2) {
                return;
            }
            C8826qa.m41125dt("TTAdSdk-InitChecker", "××您没有配置TTFileProvider，请参考接入文档，否则影响转化××");
        }
    }

    /* JADX INFO: renamed from: vf */
    private static String m54305vf(Context context) {
        try {
            return C8806c.m40977a(context);
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    /* JADX INFO: renamed from: a */
    private static List<String> m54302a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C12995g.f54640a);
        arrayList.add(C12995g.f54641b);
        arrayList.add(C12995g.f54643d);
        arrayList.add("android.permission.READ_PHONE_STATE");
        arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
        arrayList.add("android.permission.REQUEST_INSTALL_PACKAGES");
        arrayList.add(C12995g.f54647h);
        arrayList.add(C12995g.f54646g);
        return arrayList;
    }

    /* JADX INFO: renamed from: t */
    private static List<vf> m54304t() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new vf(FileProvider.TAG_EXTERNAL, "tt_external_download", "Download"));
        arrayList.add(new vf(FileProvider.TAG_EXTERNAL_FILES, "tt_external_files_download", "Download"));
        arrayList.add(new vf(FileProvider.TAG_FILES_PATH, "tt_internal_file_download", "Download"));
        arrayList.add(new vf(FileProvider.TAG_CACHE_PATH, "tt_internal_cache_download", "Download"));
        return arrayList;
    }

    /* JADX INFO: renamed from: dt */
    private static List<vf> m54303dt() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new vf(FileProvider.TAG_EXTERNAL, "tt_external_root", "."));
        return arrayList;
    }

    /* JADX INFO: renamed from: vf */
    private static List<vf> m54306vf(Context context, int i) {
        XmlResourceParser xml;
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            xml = context.getResources().getXml(i);
        } catch (Throwable unused) {
            xml = null;
        }
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    int attributeCount = xml.getAttributeCount();
                    String attributeValue = null;
                    String attributeValue2 = null;
                    for (int i2 = 0; i2 < attributeCount; i2++) {
                        String attributeName = xml.getAttributeName(i2);
                        if (attributeName.equals("name")) {
                            attributeValue = xml.getAttributeValue(i2);
                        } else if (attributeName.equals(FileProvider.ATTR_PATH)) {
                            attributeValue2 = xml.getAttributeValue(i2);
                        }
                    }
                    if (!TextUtils.isEmpty(name) && !TextUtils.isEmpty(attributeValue) && !TextUtils.isEmpty(attributeValue2)) {
                        arrayList.add(new vf(name, attributeValue, attributeValue2));
                    }
                }
            }
            xml.close();
            return arrayList;
        } catch (Throwable unused2) {
            if (xml != null) {
                xml.close();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.byazt.zn.cz$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 104, 612})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public String f50965a;

        /* JADX INFO: renamed from: t */
        public String f50966t;

        /* JADX INFO: renamed from: vf */
        public String f50967vf;

        public vf(String str, String str2, String str3) {
            this.f50967vf = str;
            this.f50965a = str2;
            this.f50966t = str3;
        }

        public boolean equals(Object obj) {
            String str;
            if (obj instanceof vf) {
                vf vfVar = (vf) obj;
                String str2 = this.f50967vf;
                return str2 != null && str2.equals(vfVar.f50967vf) && (str = this.f50966t) != null && str.equals(vfVar.f50966t);
            }
            return super.equals(obj);
        }

        public String toString() {
            try {
                return "<" + this.f50967vf + " name=\"" + this.f50965a + "\" path=\"" + this.f50966t + "\" />";
            } catch (Throwable unused) {
                return super.toString();
            }
        }
    }
}
