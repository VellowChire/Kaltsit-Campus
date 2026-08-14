package com.kwad.components.p890ad.p930j;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.byazt.p439il.AdBaseConstants;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.utils.C15580bf;
import com.kwad.sdk.utils.C15594bt;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.kwad.components.ad.j.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13215b {

    /* JADX INFO: renamed from: com.kwad.components.ad.j.b$a */
    @KsJson
    public static class a extends AbstractC14472a {

        /* JADX INFO: renamed from: Np */
        public String f56175Np = C15594bt.m71225WK();

        /* JADX INFO: renamed from: Nq */
        public String f56176Nq = C15594bt.m71227WM();

        /* JADX INFO: renamed from: Nr */
        public String f56177Nr = C15594bt.getOsVersion();

        /* JADX INFO: renamed from: Ns */
        public String f56178Ns = C15594bt.m71233WS();

        /* JADX INFO: renamed from: Nt */
        public String f56179Nt = C15580bf.getDeviceId();

        /* JADX INFO: renamed from: Nu */
        public String f56180Nu;

        /* JADX INFO: renamed from: Nv */
        public String f56181Nv;
        public int status;
    }

    /* JADX INFO: renamed from: ak */
    public static void m60542ak(Context context) {
        context.getPackageManager();
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndType(Uri.parse("content://com.kwad.kwadsdk.adFileProvider/ksad_external_files_path/Download/test.apk"), AdBaseConstants.MIME_APK);
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 131072);
        C14994c.m68247d("InstallerCheckReport", "reportDeviceLocalInstaller installers size: " + listQueryIntentActivities.size());
        if (listQueryIntentActivities.size() <= 0) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                C14994c.m68247d("InstallerCheckReport", "reportDeviceLocalInstaller info: " + resolveInfo);
                jSONArray.put(resolveInfo.activityInfo.packageName);
            }
            String string = jSONArray.toString();
            a aVar = new a();
            aVar.status = 2;
            aVar.f56181Nv = string;
            C14994c.m68247d("InstallerCheckReport", "reportDeviceLocalInstaller: " + aVar.toJson());
            C14471c.m66829x(aVar);
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
        }
    }

    /* JADX INFO: renamed from: al */
    public static void m60543al(Context context) {
        String strM60544b = m60544b(context, "SP_OPEN_FILE_RECORD", "");
        C14994c.m68247d("InstallerCheckReport", "reportInstallerCheckRecord start installCheckRecord: " + strM60544b);
        if (TextUtils.isEmpty(strM60544b)) {
            return;
        }
        a aVar = new a();
        aVar.status = 1;
        aVar.f56180Nu = strM60544b;
        C14994c.m68247d("InstallerCheckReport", "reportInstallerCheckRecord report msg:" + aVar.toJson());
        C14471c.m66829x(aVar);
        m60545g(context, "SP_OPEN_FILE_RECORD");
    }

    /* JADX INFO: renamed from: b */
    private static String m60544b(Context context, String str, String str2) {
        try {
            return context.getSharedPreferences("kssdk_api_pref", 0).getString(str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    /* JADX INFO: renamed from: g */
    private static void m60545g(Context context, String str) {
        try {
            context.getSharedPreferences("kssdk_api_pref", 0).edit().remove(str).apply();
        } catch (Throwable unused) {
        }
    }
}
