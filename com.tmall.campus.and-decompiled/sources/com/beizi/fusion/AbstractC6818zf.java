package com.beizi.fusion;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.beizi.fusion.asnp.adn.p237ad.download.service.DownloadService;
import com.beizi.fusion.asnp.adn.p237ad.widget.activity.ASNPAdActivity;
import com.beizi.fusion.asnp.adn.p237ad.widget.activity.ASNPDownloadPromptActivity;
import com.beizi.fusion.asnp.adn.p237ad.widget.activity.ASNPLandingPageActivity;
import com.beizi.fusion.asnp.adn.p237ad.widget.activity.ASNPRewardVideoActivity;
import java.net.URISyntaxException;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.beizi.fusion.zf */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6818zf {

    /* JADX INFO: renamed from: com.beizi.fusion.zf$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo21290a();

        /* JADX INFO: renamed from: b */
        void mo21291b();

        /* JADX INFO: renamed from: c */
        void mo21292c();

        /* JADX INFO: renamed from: d */
        void mo21293d();

        /* JADX INFO: renamed from: e */
        void mo21294e();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m26319a(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        Intent intent = new Intent(context, (Class<?>) ASNPDownloadPromptActivity.class);
        intent.putExtra("download_info_key", str2);
        return m26321b(context, intent);
    }

    /* JADX INFO: renamed from: b */
    private static boolean m26321b(Context context, Intent intent) {
        if (intent == null) {
            return false;
        }
        try {
            context.startActivity(intent);
            return true;
        } catch (ActivityNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m26323c(Context context, Intent intent) {
        if (intent == null) {
            return false;
        }
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        try {
            context.startActivity(intent);
            return true;
        } catch (ActivityNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m26325d(Context context, Intent intent) {
        context.startService(intent);
    }

    /* JADX INFO: renamed from: d */
    private static boolean m26326d(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Uri uri = Uri.parse(str);
        String scheme = uri.getScheme();
        String host = uri.getHost();
        List<String> pathSegments = uri.getPathSegments();
        return (TextUtils.isEmpty(scheme) || !"bzopen".equals(scheme) || TextUtils.isEmpty(host) || pathSegments == null || pathSegments.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m26322b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("hwpps://landingpage");
    }

    /* JADX INFO: renamed from: a */
    public static boolean m26316a(Context context, String str, Bundle bundle) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Intent intent = new Intent(context, (Class<?>) ASNPLandingPageActivity.class);
        intent.putExtra("url", str);
        intent.putExtra("ext", bundle);
        return m26323c(context, intent);
    }

    /* JADX INFO: renamed from: c */
    private static boolean m26324c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("intent://");
    }

    /* JADX INFO: renamed from: a */
    public static void m26313a(Context context, ServiceConnection serviceConnection) {
        Intent intent = new Intent(context, (Class<?>) DownloadService.class);
        m26325d(context, intent);
        m26312a(context, intent, serviceConnection);
    }

    /* JADX INFO: renamed from: a */
    public static void m26312a(Context context, Intent intent, ServiceConnection serviceConnection) {
        context.bindService(intent, serviceConnection, 1);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m26317a(Context context, String str, EnumC6127d enumC6127d, String str2) {
        Class<ASNPAdActivity> cls = enumC6127d == EnumC6127d.INTERSTITIAL ? ASNPAdActivity.class : null;
        if (enumC6127d == EnumC6127d.VIDEO) {
            cls = ASNPRewardVideoActivity.class;
        }
        if (cls == null) {
            return false;
        }
        Intent intent = new Intent(context, cls);
        Bundle bundle = new Bundle();
        bundle.putString("SpaceId", str);
        bundle.putString("AdType", enumC6127d.m20511c());
        bundle.putString("consumeId", str2);
        intent.putExtra("AdBundle", bundle);
        return m26323c(context, intent);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m26315a(Context context, String str) {
        return m26318a(context, str, (a) null);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m26318a(Context context, String str, a aVar) {
        return m26320a(context, str, (String) null, aVar);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m26320a(Context context, String str, String str2, a aVar) {
        if (aVar != null) {
            aVar.mo21291b();
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Intent intentM26311a = m26311a(str, str2);
        if (m26314a(context, intentM26311a)) {
            if (aVar != null) {
                aVar.mo21293d();
            }
        } else if (aVar != null) {
            aVar.mo21290a();
        }
        if (m26326d(str)) {
            intentM26311a = m26310a(str);
        }
        boolean zM26321b = m26321b(context, intentM26311a);
        if (zM26321b) {
            if (aVar != null) {
                aVar.mo21292c();
                return zM26321b;
            }
        } else if (aVar != null) {
            aVar.mo21294e();
        }
        return zM26321b;
    }

    /* JADX INFO: renamed from: a */
    private static Intent m26310a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Uri uri = Uri.parse(str);
        Intent intent = new Intent();
        intent.setAction("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.LAUNCHER");
        String queryParameter = uri.getQueryParameter("flags");
        if (!TextUtils.isEmpty(queryParameter)) {
            try {
                if (!queryParameter.startsWith("0x") && !queryParameter.startsWith("0X")) {
                    intent.setFlags(Integer.parseInt(queryParameter));
                } else {
                    intent.setFlags(Integer.parseInt(queryParameter.substring(2), 16));
                }
            } catch (NumberFormatException unused) {
            }
        }
        String host = uri.getHost();
        if (TextUtils.isEmpty(host)) {
            return null;
        }
        intent.setComponent(new ComponentName(host, uri.getPathSegments().get(0)));
        String queryParameter2 = uri.getQueryParameter("rect");
        if (!TextUtils.isEmpty(queryParameter2)) {
            try {
                String[] strArrSplit = queryParameter2.split(SymbolExpUtil.SYMBOL_COLON);
                if (strArrSplit.length == 4) {
                    Rect rect = new Rect();
                    rect.set(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), Integer.parseInt(strArrSplit[3]));
                    intent.setSourceBounds(rect);
                }
            } catch (NumberFormatException unused2) {
            }
        }
        return intent;
    }

    /* JADX INFO: renamed from: a */
    private static Intent m26311a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (m26322b(str)) {
            Intent intent = new Intent();
            intent.setData(Uri.parse(str));
            intent.setFlags(268435456);
            return intent;
        }
        if (m26324c(str)) {
            try {
                Intent uri = Intent.parseUri(str, 1);
                uri.setFlags(268435456);
                return uri;
            } catch (URISyntaxException unused) {
                return null;
            }
        }
        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str));
        intent2.setFlags(268435456);
        if (!TextUtils.isEmpty(str2)) {
            intent2.setPackage(str2);
        }
        return intent2;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m26314a(Context context, Intent intent) {
        return !context.getPackageManager().queryIntentActivities(intent, 65536).isEmpty();
    }
}
