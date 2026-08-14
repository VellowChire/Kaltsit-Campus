package com.kwad.sdk.p1146d;

import android.content.Context;
import android.content.Intent;
import com.kwad.sdk.DownloadTask;
import com.kwad.sdk.api.proxy.app.DownloadService;
import com.kwad.sdk.core.p1107d.C14994c;

/* JADX INFO: renamed from: com.kwad.sdk.d.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15330a {
    /* JADX INFO: renamed from: a */
    public static void m69891a(Context context, String str, DownloadTask.DownloadRequest downloadRequest) {
        try {
            Intent intent = new Intent(context, (Class<?>) DownloadService.class);
            intent.putExtra("download_service_type_tag", 1);
            intent.putExtra("download_service_id_tag", str);
            intent.putExtra("download_service_args_tag", downloadRequest);
            context.startService(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: H */
    public static void m69890H(Context context, String str) {
        C14994c.m68247d("DownloadClient", "pauseDownload");
        try {
            Intent intent = new Intent(context, (Class<?>) DownloadService.class);
            intent.putExtra("download_service_type_tag", 2);
            intent.putExtra("download_service_id_tag", str);
            context.startService(intent);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m69892e(Context context, String str, String str2) {
        C14994c.m68247d("DownloadClient", "cancelDownload");
        try {
            Intent intent = new Intent(context, (Class<?>) DownloadService.class);
            intent.putExtra("download_service_type_tag", 4);
            intent.putExtra("download_service_id_tag", str);
            intent.putExtra("download_service_path", str2);
            context.startService(intent);
        } catch (Exception unused) {
        }
    }
}
