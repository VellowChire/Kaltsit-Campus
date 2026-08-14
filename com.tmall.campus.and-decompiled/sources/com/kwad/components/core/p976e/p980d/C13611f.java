package com.kwad.components.core.p976e.p980d;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.kwad.sdk.commercial.smallApp.C14495a;
import com.kwad.sdk.commercial.smallApp.JumpFrom;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1106c.C14962b;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.crash.utils.C15320b;
import com.kwad.sdk.utils.C15599by;

/* JADX INFO: renamed from: com.kwad.components.core.e.d.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C13611f {

    /* JADX INFO: renamed from: RE */
    private static boolean f58741RE = false;

    /* JADX INFO: renamed from: e */
    public static int m63354e(Context context, AdTemplate adTemplate) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        if (C15132a.m68784U(adInfoM69168eO) || C15132a.m68785V(adInfoM69168eO)) {
            return 0;
        }
        return m63349a(context, adInfoM69168eO.adConversionInfo.smallAppJumpInfo, JumpFrom.AD_PAGE, adTemplate);
    }

    /* JADX INFO: renamed from: f */
    public static int m63355f(Context context, AdTemplate adTemplate) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        if (C15132a.m68785V(adInfoM69168eO)) {
            return 0;
        }
        return m63353b(context, adInfoM69168eO.adConversionInfo.smallAppJumpInfo, JumpFrom.AD_PAGE, adTemplate);
    }

    /* JADX INFO: renamed from: G */
    public static boolean m63348G(AdInfo adInfo) {
        AdInfo.SmallAppJumpInfo smallAppJumpInfo;
        return (adInfo == null || (smallAppJumpInfo = adInfo.adConversionInfo.smallAppJumpInfo) == null || TextUtils.isEmpty(smallAppJumpInfo.mediaSmallAppId) || TextUtils.isEmpty(adInfo.adConversionInfo.smallAppJumpInfo.originId) || TextUtils.isEmpty(adInfo.adConversionInfo.smallAppJumpInfo.smallAppJumpUrl)) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public static int m63349a(Context context, AdInfo.SmallAppJumpInfo smallAppJumpInfo, JumpFrom jumpFrom, AdTemplate adTemplate) {
        if (!C15132a.m68790a(smallAppJumpInfo)) {
            C14495a.m66976a(adTemplate, jumpFrom, smallAppJumpInfo, "smallAppJumpInfo is invalid");
            C14552c.m67189n(adTemplate, 1);
            return 0;
        }
        Cursor cursor = null;
        try {
            C14495a.m66975a(adTemplate, jumpFrom, smallAppJumpInfo);
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage("com.tencent.mm");
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.addCategory("android.intent.category.LAUNCHER");
            intent.addFlags(268435456);
            intent.setComponent(launchIntentForPackage.getComponent());
            context.startActivity(intent);
            Cursor cursorQuery = context.getContentResolver().query(Uri.parse("content://com.tencent.mm.sdk.comm.provider/launchWXMiniprogram"), null, null, new String[]{smallAppJumpInfo.mediaSmallAppId, smallAppJumpInfo.originId, smallAppJumpInfo.smallAppJumpUrl, "0", ""}, null);
            if (cursorQuery != null) {
                try {
                    C15320b.closeQuietly(cursorQuery);
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery;
                    try {
                        C14495a.m66976a(adTemplate, jumpFrom, smallAppJumpInfo, C15599by.m71284y(th));
                        C14552c.m67189n(adTemplate, 2);
                        C15320b.closeQuietly(cursor);
                        return -1;
                    } catch (Throwable th2) {
                        C15320b.closeQuietly(cursor);
                        throw th2;
                    }
                }
            }
            C14495a.m66979b(adTemplate, jumpFrom, smallAppJumpInfo);
            C14552c.m67148c(adTemplate, "wxsmallapp", 1, null);
            m63350a(jumpFrom, smallAppJumpInfo.mediaSmallAppId, smallAppJumpInfo.originId, smallAppJumpInfo.smallAppJumpUrl, adTemplate);
            C15320b.closeQuietly(cursorQuery);
            return 1;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: b */
    private static int m63353b(Context context, AdInfo.SmallAppJumpInfo smallAppJumpInfo, JumpFrom jumpFrom, AdTemplate adTemplate) {
        if (!C15132a.m68790a(smallAppJumpInfo)) {
            C14495a.m66976a(adTemplate, jumpFrom, smallAppJumpInfo, "smallAppJumpInfo is invalid");
            return 0;
        }
        Cursor cursorQuery = null;
        try {
            C14495a.m66975a(adTemplate, jumpFrom, smallAppJumpInfo);
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage("com.tencent.mm");
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.addCategory("android.intent.category.LAUNCHER");
            intent.addFlags(268435456);
            intent.setComponent(launchIntentForPackage.getComponent());
            context.startActivity(intent);
            cursorQuery = context.getContentResolver().query(Uri.parse("content://com.tencent.mm.sdk.comm.provider/launchWXMiniprogram"), null, null, new String[]{smallAppJumpInfo.mediaSmallAppId, smallAppJumpInfo.originId, smallAppJumpInfo.smallAppJumpUrl, "0", ""}, null);
            if (cursorQuery != null) {
                C15320b.closeQuietly(cursorQuery);
            }
            C14495a.m66979b(adTemplate, jumpFrom, smallAppJumpInfo);
            return 1;
        } catch (Throwable th) {
            try {
                C14495a.m66976a(adTemplate, jumpFrom, smallAppJumpInfo, C15599by.m71284y(th));
                C15320b.closeQuietly(cursorQuery);
                return -1;
            } finally {
                C15320b.closeQuietly(cursorQuery);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m63350a(final JumpFrom jumpFrom, final String str, final String str2, final String str3, final AdTemplate adTemplate) {
        if (m63356qI()) {
            return;
        }
        m63351aG(true);
        int iAbs = Math.abs(C14969e.m68116JK());
        if (iAbs > 0) {
            C15599by.m71276a(new Runnable() { // from class: com.kwad.components.core.e.d.f.1
                @Override // java.lang.Runnable
                public final void run() {
                    C13611f.m63351aG(false);
                    C14962b.m68046LW();
                    if (C14962b.isAppOnForeground()) {
                        return;
                    }
                    C14495a.m66977a(adTemplate, jumpFrom, str, str2, str3);
                    C14552c.m67133a(adTemplate, "wxsmallapp", 1);
                }
            }, null, ((long) iAbs) * 1000);
        } else {
            m63351aG(false);
        }
    }

    /* JADX INFO: renamed from: qI */
    private static boolean m63356qI() {
        return f58741RE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: aG */
    public static void m63351aG(boolean z) {
        f58741RE = z;
    }
}
