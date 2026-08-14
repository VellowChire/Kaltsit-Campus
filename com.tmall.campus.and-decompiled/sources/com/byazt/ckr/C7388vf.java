package com.byazt.ckr;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.byazt.cxp.C7461dt;
import com.byazt.p505ln.C8816jq;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8828t;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11128lg;
import com.byazt.p817zn.C11136po;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.component.sdk.annotation.HungeonFlag;
import java.util.Locale;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ckr.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SKIP_NULL_TAG, 16})
public class C7388vf {

    /* JADX INFO: renamed from: a */
    public static volatile String f31111a;

    /* JADX INFO: renamed from: t */
    public static String f31112t;

    /* JADX INFO: renamed from: vf */
    public static volatile String f31113vf;

    /* JADX INFO: renamed from: vf */
    public static String m31152vf() {
        return "open_news";
    }

    /* JADX INFO: renamed from: a */
    public static String m31144a() {
        return "1371";
    }

    /* JADX INFO: renamed from: t */
    public static String m31150t() {
        return "7.6.1.1";
    }

    /* JADX INFO: renamed from: dt */
    public static String m31145dt() {
        return C9414td.f41932i;
    }

    /* JADX INFO: renamed from: i */
    public static String m31148i() {
        return C11136po.m54494fo();
    }

    /* JADX INFO: renamed from: w */
    public static String m31154w() {
        return C9420y.m44864qa().m44879cp();
    }

    /* JADX INFO: renamed from: mj */
    public static String m31149mj() {
        return C8816jq.m41019mj(C9390c.getContext());
    }

    /* JADX INFO: renamed from: y */
    public static String m31155y() {
        return C11128lg.m54407vf();
    }

    /* JADX INFO: renamed from: g */
    public static String m31147g() {
        String string;
        try {
        } catch (Throwable th) {
            C8826qa.m41123a("getApplicationName:", th);
        }
        if (f31113vf != null) {
            return f31113vf;
        }
        Context context = C9390c.getContext();
        ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
        if (applicationInfo == null) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        Bundle bundle = applicationInfo.metaData;
        if (bundle != null && bundle.keySet() != null) {
            for (String str : bundle.keySet()) {
                if (str != null && str.toLowerCase().contains("channel")) {
                    Object obj = bundle.get(str);
                    if (obj == null) {
                        string = "";
                    } else {
                        string = obj.toString();
                    }
                    jSONObject.putOpt(str, string);
                }
            }
        }
        f31113vf = jSONObject.toString();
        return f31113vf;
    }

    /* JADX INFO: renamed from: fo */
    public static String m31146fo() {
        if (f31111a != null) {
            return f31111a;
        }
        Context context = C9390c.getContext();
        try {
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            f31111a = (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 128));
        } catch (Exception unused) {
        }
        return f31111a;
    }

    /* JADX INFO: renamed from: vf */
    public static int m31151vf(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.targetSdkVersion;
        } catch (PackageManager.NameNotFoundException e) {
            C8826qa.m41139vf(e);
            return 0;
        }
    }

    @HungeonFlag
    /* JADX INFO: renamed from: z */
    public static String m31156z() {
        try {
            if (!TextUtils.isEmpty(f31112t)) {
                return f31112t;
            }
            String strM31697t = C7461dt.m31667vf().m31697t("app_sha1", 2592000000L);
            f31112t = strM31697t;
            if (!TextUtils.isEmpty(strM31697t)) {
                return f31112t;
            }
            String strM41150vf = C8828t.m41150vf(C9390c.getContext());
            f31112t = strM41150vf;
            if (!m31153vf(strM41150vf)) {
                return "";
            }
            f31112t = f31112t.toUpperCase(Locale.getDefault());
            C7461dt.m31667vf().m31700t("app_sha1", f31112t);
            return f31112t;
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m31153vf(String str) {
        String[] strArrSplit;
        if (TextUtils.isEmpty(str) || (strArrSplit = str.split(SymbolExpUtil.SYMBOL_COLON)) == null || strArrSplit.length < 20) {
            return false;
        }
        for (String str2 : strArrSplit) {
            if (!"00".equals(str2)) {
                return true;
            }
        }
        return false;
    }
}
