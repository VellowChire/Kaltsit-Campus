package com.meishu.sdk.core.webview;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.webkit.DownloadListener;
import com.meishu.sdk.core.AdSdk;
import java.lang.reflect.Constructor;

/* JADX INFO: renamed from: com.meishu.sdk.core.webview.d */
/* JADX INFO: compiled from: DownloadListener.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16157d implements DownloadListener {

    /* JADX INFO: renamed from: a */
    public Context f60408a;

    /* JADX INFO: renamed from: b */
    public a f60409b;

    /* JADX INFO: renamed from: com.meishu.sdk.core.webview.d$a */
    /* JADX INFO: compiled from: DownloadListener.java */
    public interface a {
        void onDownloadStart();
    }

    public C16157d(Context context) {
        this.f60408a = context;
    }

    /* JADX INFO: renamed from: a */
    public static C16157d m72044a(Context context) {
        try {
            if (AdSdk.adConfig() != null && AdSdk.adConfig().webViewDownloadListener() != null) {
                Constructor<? extends C16157d> declaredConstructor = AdSdk.adConfig().webViewDownloadListener().getDeclaredConstructor(Context.class);
                declaredConstructor.setAccessible(true);
                return declaredConstructor.newInstance(context);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return new C16157d(context);
    }

    @Override // android.webkit.DownloadListener
    public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        try {
            this.f60408a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            a aVar = this.f60409b;
            if (aVar != null) {
                aVar.onDownloadStart();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
