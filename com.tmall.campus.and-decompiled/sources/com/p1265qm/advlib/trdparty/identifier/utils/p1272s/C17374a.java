package com.p1265qm.advlib.trdparty.identifier.utils.p1272s;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityManager;
import androidx.core.app.NotificationCompat;
import com.alipay.sdk.p048m.p087u.C3786n;
import com.anythink.core.common.p157m.C4902f;
import com.kuaishou.weapon.p887p0.C12930bg;
import com.kuaishou.weapon.p887p0.C13009t;
import com.p1265qm.advlib.trdparty.identifier.p1267b.C17350a;
import com.p1265qm.advlib.trdparty.identifier.utils.p1269p.C17370a;
import com.p1265qm.advlib.trdparty.identifier.utils.p1271r.C17373a;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.weex_framework.common.MUSConfig;
import java.io.File;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.utils.s.a */
/* JADX INFO: loaded from: classes6.dex */
public class C17374a {

    /* JADX INFO: renamed from: a */
    private static volatile C17374a f64577a;

    /* JADX INFO: renamed from: c */
    private boolean f64579c;

    /* JADX INFO: renamed from: d */
    private Context f64580d;

    /* JADX INFO: renamed from: e */
    private String[] f64581e;

    /* JADX INFO: renamed from: f */
    private String f64582f;

    /* JADX INFO: renamed from: b */
    private int f64578b = 0;

    /* JADX INFO: renamed from: g */
    private String[] f64583g = {"Alarms", MUSConfig.ANDROID, "DCIM", "Movies", "Music", "Notifications", "Pictures", "Podcasts", "Ringtones", C12930bg.f54270j};

    /* JADX INFO: renamed from: h */
    private String[] f64584h = {"com.google.android", "com.android.settings", "com.android.packageinstaller", "com.android.iconnect", "com.baidu", "com.bjbyhd.screenreader_huawei", "com.huawei", "com.didi.es.psngr", C3786n.f5621b, "com.miui", "com.xiaomi.gamecenter.sdk.service", "com.netease.nie.yosemite", "com.tencent", "com.meizu", "com.sohu.inputmethod.sogou", "com.vivo", "com.oppo", "com.coloros", "com.gionee", "com.gome", "com.sec.android.app.camera", "com.samsung.android", "com.UCMobile", "com.amigo", "com.fooview", "com.singulariti.niapp", "com.honeycomb.launcher", "com.myos.appsstore", "com.hunting.matrix", "com.kugou.android.ringtone", "com.oneapp.max", "com.hmct", "com.android.timeservice", "com.colorphone.smooth.dialer", "com.yufly.mobilemanager", "com.xmiles.callshow", "com.qualcomm.qti.perfdump", "com.aliyun", "cn.nubia", "zte.com.market", "com.snda.lantern.wifilocating", "com.phone.booster", "com.normandy.booster", "com.omarea", "com.noxgroup.app.cleaner", "com.oh.super.cleaner", "com.nirenr.talkman.geek", "com.mycheering", "com.microsoft", "com.cootek", "com.cleanmaster", "cn.kuwo", "com.lenovo", "com.mydream.wifi"};

    private C17374a(Context context) {
        this.f64579c = false;
        this.f64580d = context;
        String[] strArrSplit = C17350a.m75832v().split(SymbolExpUtil.SYMBOL_COMMA);
        this.f64581e = strArrSplit;
        if (strArrSplit.length <= 0 || !TextUtils.equals(strArrSplit[0], "tmn")) {
            return;
        }
        this.f64579c = true;
    }

    /* JADX INFO: renamed from: a */
    public static C17374a m76073a(Context context) {
        if (f64577a == null) {
            synchronized (C17374a.class) {
                try {
                    if (f64577a == null) {
                        f64577a = new C17374a(context);
                    }
                } finally {
                }
            }
        }
        return f64577a;
    }

    /* JADX INFO: renamed from: c */
    private String m76075c() {
        StringBuilder sb = new StringBuilder();
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f64580d.getSystemService("accessibility");
        if (accessibilityManager == null) {
            return sb.toString();
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(16);
        if (enabledAccessibilityServiceList == null || enabledAccessibilityServiceList.size() == 0) {
            return sb.toString();
        }
        for (AccessibilityServiceInfo accessibilityServiceInfo : enabledAccessibilityServiceList) {
            if (!m76074a(accessibilityServiceInfo.getId())) {
                String[] strArr = accessibilityServiceInfo.packageNames;
                if (strArr == null) {
                    sb.append(accessibilityServiceInfo.getId());
                    sb.append(SymbolExpUtil.SYMBOL_COMMA);
                } else {
                    for (String str : strArr) {
                        if (this.f64580d.getPackageName().equals(str)) {
                            sb.append(accessibilityServiceInfo.getId());
                            sb.append(SymbolExpUtil.SYMBOL_COMMA);
                        }
                    }
                }
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: d */
    private String m76076d() {
        try {
            int i = this.f64580d.getPackageManager().getApplicationInfo(this.f64580d.getPackageName(), 128).uid;
            return C13009t.f54748i + (i / 100000) + "_a" + (i % 10000);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: e */
    private int m76077e() {
        try {
            return this.f64580d.getPackageManager().getApplicationInfo(this.f64580d.getPackageName(), 128).uid / 100000;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return 0;
        }
    }

    /* JADX INFO: renamed from: f */
    public String m76080f() {
        String absolutePath = this.f64580d.getFilesDir().getAbsolutePath();
        String str = absolutePath.split("/")[4];
        C17373a.m76066a((Object) ("check div: " + absolutePath + "-----" + str + "  p: " + this.f64580d.getPackageName()));
        if (TextUtils.equals(str, this.f64580d.getPackageName())) {
            str = m76077e() != 0 ? NotificationCompat.CATEGORY_SYSTEM : "";
        }
        return TextUtils.isEmpty(str) ? m76078a() : str;
    }

    /* JADX INFO: renamed from: b */
    public String m76079b() {
        if (TextUtils.isEmpty(this.f64582f)) {
            this.f64582f = m76075c();
        }
        return this.f64582f;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0099 A[PHI: r6
  0x0099: PHI (r6v19 java.lang.String) = (r6v4 java.lang.String), (r6v5 java.lang.String) binds: [B:18:0x0097, B:21:0x00a1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String m76078a() throws Throwable {
        String strM76076d = m76076d();
        String str = Integer.parseInt(strM76076d.split("a")[1]) < 10 ? "processid " + strM76076d : "";
        String strM76047a = C17370a.m76047a("ps -A | grep " + strM76076d);
        if (TextUtils.isEmpty(strM76047a)) {
            str = str + "ps empty";
        }
        String[] strArrSplit = strM76047a.split("\n");
        if (strArrSplit.length <= 3) {
            str = str + "ps count " + strArrSplit.length;
        }
        for (String str2 : strArrSplit) {
            int iLastIndexOf = str2.lastIndexOf(TextNode.PADDING_TEXT);
            String strSubstring = str2.substring(iLastIndexOf <= 0 ? 0 : iLastIndexOf + 1);
            String str3 = "com.qihoo.magic";
            if (strSubstring.contains("com.qihoo.magic")) {
                str = str3;
            } else {
                str3 = "com.excelliance.dualaid";
                if (strSubstring.contains("com.excelliance.dualaid")) {
                }
            }
            if (!TextUtils.equals(strSubstring, "sh") && !TextUtils.equals(strSubstring, C4902f.f15209bf) && !TextUtils.equals(strSubstring, "grep") && !strSubstring.contains(SymbolExpUtil.SYMBOL_COLON) && new File(String.format("/data/data/%s", strSubstring)).exists() && !TextUtils.equals(strSubstring, this.f64580d.getPackageName())) {
                str = strSubstring;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: a */
    private boolean m76074a(String str) {
        for (String str2 : this.f64584h) {
            if (str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }
}
