package com.kwad.sdk.utils;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.p439il.AdBaseConstants;
import com.kwad.sdk.C14444c;
import com.kwad.sdk.api.core.fragment.FileProvider;
import java.io.File;
import java.util.Iterator;

/* JADX INFO: renamed from: com.kwad.sdk.utils.av */
/* JADX INFO: loaded from: classes5.dex */
public final class C15567av {
    @SuppressLint({"UnspecifiedImmutableFlag"})
    /* JADX INFO: renamed from: a */
    public static PendingIntent m71045a(Context context, int i, @NonNull Intent intent) {
        return PendingIntent.getBroadcast(context, i, intent, 201326592);
    }

    @SuppressLint({"UnspecifiedImmutableFlag"})
    /* JADX INFO: renamed from: b */
    private static PendingIntent m71047b(Context context, int i, @NonNull Intent intent) {
        return PendingIntent.getActivity(context, i, intent, 201326592);
    }

    @SuppressLint({"QueryPermissionsNeeded"})
    /* JADX INFO: renamed from: a */
    public static PendingIntent m71046a(Context context, File file, int i, boolean z) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addFlags(268435459);
        Uri uriM71048c = m71048c(context, file);
        intent.setDataAndType(uriM71048c, AdBaseConstants.MIME_APK);
        Iterator<ResolveInfo> it = context.getPackageManager().queryIntentActivities(intent, 65536).iterator();
        while (it.hasNext()) {
            context.grantUriPermission(it.next().activityInfo.packageName, uriM71048c, 3);
        }
        if (z) {
            C14444c.m66614Ey();
            if (C14444c.m66611EB()) {
                intent = m71050j(intent);
            }
        }
        return m71047b(context, i, intent);
    }

    /* JADX INFO: renamed from: c */
    private static Uri m71048c(Context context, File file) {
        return FileProvider.getUriForFile(context, context.getPackageName() + ".adFileProvider", file);
    }

    /* JADX INFO: renamed from: j */
    private static Intent m71050j(Intent intent) {
        Intent intent2 = new Intent("intent.action.requestInstallPermission");
        intent2.putExtra("fromNotification", true);
        intent2.putExtra("pendingIntent", intent);
        intent2.addFlags(268435456);
        return intent2;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public static PendingIntent m71049d(Context context, String str, int i) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            return null;
        }
        return m71047b(context, i, launchIntentForPackage);
    }
}
