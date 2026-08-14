package com.kwad.sdk.utils;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.kwad.sdk.crash.utils.C15326h;
import java.io.File;

/* JADX INFO: renamed from: com.kwad.sdk.utils.bp */
/* JADX INFO: loaded from: classes5.dex */
public final class C15590bp {
    /* JADX INFO: renamed from: Wy */
    public static boolean m71192Wy() {
        return C15554ai.m70958m("ksadsdk_pref", "config_data_transfer", false);
    }

    /* JADX INFO: renamed from: Wz */
    private static void m71193Wz() {
        C15554ai.m70956l("ksadsdk_pref", "config_data_transfer", true);
    }

    /* JADX INFO: renamed from: WA */
    public static void m71188WA() {
        C15554ai.m70956l("ksadsdk_pref", "splash_daily_transfer", true);
    }

    /* JADX INFO: renamed from: WB */
    public static boolean m71189WB() {
        return C15554ai.m70958m("ksadsdk_pref", "splash_daily_transfer", false);
    }

    /* JADX INFO: renamed from: WC */
    public static void m71190WC() {
        C15554ai.m70956l("ksadsdk_pref", "reward_auto_transfer", true);
    }

    /* JADX INFO: renamed from: WD */
    public static boolean m71191WD() {
        return C15554ai.m70958m("ksadsdk_pref", "reward_auto_transfer", false);
    }

    /* JADX INFO: renamed from: i */
    public static void m71195i(final Context context, final String str, final String str2) {
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.utils.bp.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C15590bp.m71196j(context, str, str2);
            }
        });
    }

    /* JADX INFO: renamed from: j */
    public static void m71196j(Context context, String str, String str2) {
        if (context != null) {
            C15326h.m69887k(new File(context.getFilesDir(), str).getAbsolutePath(), str2, false);
            m71193Wz();
        }
    }

    @Nullable
    @WorkerThread
    /* JADX INFO: renamed from: aE */
    public static String m71194aE(Context context, String str) {
        if (context == null) {
            return "";
        }
        File file = new File(context.getFilesDir(), str);
        if (!file.exists()) {
            return "";
        }
        try {
            String strM69870J = C15326h.m69870J(file);
            return TextUtils.isEmpty(strM69870J) ? "" : strM69870J;
        } catch (Throwable unused) {
            return "";
        }
    }
}
