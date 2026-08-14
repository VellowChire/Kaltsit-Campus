package com.kwad.sdk.core.p1119i;

import android.app.ActivityManager;
import android.content.Context;
import android.net.NetworkInfo;
import android.os.Debug;
import android.os.LocaleList;
import android.text.TextUtils;
import android.webkit.WebSettings;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.AbiUtil;
import com.kwad.sdk.utils.C15562aq;
import com.kwad.sdk.utils.C15594bt;
import com.kwad.sdk.utils.C15626n;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: com.kwad.sdk.core.i.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C15047b implements InterfaceC15048c {
    private static Locale aZf;
    private String aTY;
    private boolean aZd = true;
    private Map<String, String> aZe = new LinkedHashMap();

    /* JADX INFO: renamed from: aM */
    private static long m68531aM(long j) {
        if (j > 524288000) {
            return 524288000L;
        }
        return j;
    }

    @Override // com.kwad.sdk.core.p1119i.InterfaceC15048c
    /* JADX INFO: renamed from: bJ */
    public final void mo68540bJ(boolean z) {
        this.aZd = z;
    }

    @Override // com.kwad.sdk.core.p1119i.InterfaceC15048c
    /* JADX INFO: renamed from: OC */
    public final String mo68539OC() {
        if (!this.aZd) {
            return "kwai-android aegon/4.6.3";
        }
        return "kwai-android aegon/4.6.3.1";
    }

    @Override // com.kwad.sdk.core.p1119i.InterfaceC15048c
    /* JADX INFO: renamed from: cd */
    public final String mo68541cd(Context context) {
        return m68534cg(context);
    }

    @Override // com.kwad.sdk.core.p1119i.InterfaceC15048c
    /* JADX INFO: renamed from: ce */
    public final String mo68542ce(Context context) {
        try {
            if (this.aZe.isEmpty()) {
                m68533cf(context);
            }
            StringBuilder sbM68529OD = m68529OD();
            if (this.aZd) {
                sbM68529OD.insert(0, " KRN/3.6.6");
            }
            return sbM68529OD.toString();
        } catch (Throwable th) {
            C14994c.m68256w("KwaiUAGetter", "getWebViewUASuffix: " + th.getMessage());
            return "";
        }
    }

    /* JADX INFO: renamed from: cf */
    private void m68533cf(Context context) {
        this.aZe.put("Yoda", "3.2.11-rc1");
        this.aZe.put("Kwai", "11.8.10");
        this.aZe.put("OS_PRO_BIT", String.valueOf(AbiUtil.isArm64(context) ? 1 : 0));
        this.aZe.put("MAX_PHY_MEM", String.valueOf(C15594bt.m71255et(context) >> 20));
        this.aZe.put("KDT", "PHONE");
        this.aZe.put("AZPREFIX", "az4");
        this.aZe.put("ICFO", "0");
        this.aZe.put("StatusHT", String.valueOf(C14445a.m66649bz(context)));
        this.aZe.put("TitleHT", "44");
        this.aZe.put("NetType", m68535ch(context));
        this.aZe.put("ISLP", String.valueOf(m68536ci(context)));
        this.aZe.put("ISDM", String.valueOf(m68537cj(context)));
        int iM71254es = C15594bt.m71254es(context);
        this.aZe.put("ISLB", String.valueOf((iM71254es <= 0 || iM71254es >= 15) ? 0 : 1));
        this.aZe.put("locale", m68530OE());
        this.aZe.put("SHP", String.valueOf(C15626n.getScreenHeight(context)));
        this.aZe.put("SWP", String.valueOf(C15626n.getScreenWidth(context)));
        this.aZe.put("SD", String.valueOf(C15626n.m71405df(context)));
        this.aZe.put("CD", "0");
        this.aZe.put("ISLM", String.valueOf(m68538ck(context)));
    }

    /* JADX INFO: renamed from: OD */
    private StringBuilder m68529OD() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : this.aZe.entrySet()) {
            sb.append(TextNode.PADDING_TEXT);
            sb.append(entry.getKey());
            sb.append("/");
            sb.append(entry.getValue());
        }
        return sb;
    }

    /* JADX INFO: renamed from: cg */
    private String m68534cg(Context context) {
        if (!TextUtils.isEmpty(this.aTY)) {
            return this.aTY;
        }
        if (context == null) {
            return "";
        }
        try {
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
        }
        if (!TextUtils.isEmpty(this.aTY)) {
            return this.aTY;
        }
        this.aTY = WebSettings.getDefaultUserAgent(context);
        return this.aTY;
    }

    /* JADX INFO: renamed from: ch */
    private static String m68535ch(Context context) {
        NetworkInfo networkInfoM70994dz;
        if (context == null || (networkInfoM70994dz = C15562aq.m70994dz(context)) == null) {
            return "DISABLE";
        }
        int type = networkInfoM70994dz.getType();
        if (type == 0) {
            String subtypeName = networkInfoM70994dz.getSubtypeName();
            return TextUtils.isEmpty(subtypeName) ? networkInfoM70994dz.getTypeName() : subtypeName;
        }
        if (type == 1) {
            return "WIFI";
        }
        return "unknown";
    }

    /* JADX INFO: renamed from: ci */
    private static int m68536ci(Context context) {
        return (!AbiUtil.isArm64(context) || (C15594bt.m71255et(context) >> 20) <= 4096) ? 1 : 0;
    }

    /* JADX INFO: renamed from: cj */
    private static int m68537cj(Context context) {
        try {
            return (context.getResources().getConfiguration().uiMode & 48) == 32 ? 1 : 0;
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
            return 0;
        }
    }

    /* JADX INFO: renamed from: ck */
    private static int m68538ck(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return (memoryInfo.lowMemory || memoryInfo.availMem <= m68531aM(memoryInfo.threshold) + m68532aN(Debug.getPss())) ? 1 : 0;
    }

    /* JADX INFO: renamed from: OE */
    private static String m68530OE() {
        Locale locale = LocaleList.getDefault().get(0);
        aZf = locale;
        if (locale == null) {
            aZf = Locale.CHINESE;
        }
        return aZf.getLanguage();
    }

    /* JADX INFO: renamed from: aN */
    private static long m68532aN(long j) {
        long j2;
        long j3 = j / 512000;
        if (j3 == 0) {
            return 524288000L;
        }
        if (j3 == 1) {
            j2 = j / 2;
        } else {
            j2 = j / 3;
        }
        return j2 * 1024;
    }
}
