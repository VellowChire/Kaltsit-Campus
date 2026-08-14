package com.meishu.sdk.core.webview;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.net.Uri;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.meishu.sdk.C15841R;
import com.meishu.sdk.core.utils.C16115r0;
import com.meishu.sdk.core.utils.LogUtil;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: renamed from: com.meishu.sdk.core.webview.m */
/* JADX INFO: compiled from: WebViewClient.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16177m extends WebViewClient {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f60430d = 0;

    /* JADX INFO: renamed from: a */
    public Context f60431a;

    /* JADX INFO: renamed from: b */
    public HashMap<String, Integer> f60432b = new HashMap<>();

    /* JADX INFO: renamed from: c */
    public volatile boolean f60433c = false;

    public C16177m(Context context) {
        this.f60431a = context;
    }

    /* JADX INFO: renamed from: a */
    public boolean mo72046a(Intent intent) {
        if (intent.resolveActivity(this.f60431a.getPackageManager()) != null) {
            intent.setFlags(268435456);
            ActivityInfo activityInfoResolveActivityInfo = intent.resolveActivityInfo(this.f60431a.getPackageManager(), 65536);
            if (activityInfoResolveActivityInfo != null && activityInfoResolveActivityInfo.exported) {
                intent.setFlags(intent.getFlags() & (-196));
                HashSet hashSet = new HashSet();
                hashSet.add("android.intent.action.CHOOSER");
                hashSet.add("android.intent.action.SEND");
                hashSet.add("android.intent.action.SEND_MULTIPLE");
                hashSet.add("android.media.action.IMAGE_CAPTURE");
                hashSet.add("android.media.action.IMAGE_CAPTURE_SECURE");
                hashSet.add("android.media.action.VIDEO_CAPTURE");
                if (hashSet.contains(intent.getAction())) {
                    return false;
                }
                this.f60431a.startActivity(intent);
                return true;
            }
        }
        return false;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        m72057a(webView);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        ComponentName callingActivity;
        if (str.startsWith("http")) {
            return false;
        }
        try {
            String scheme = Uri.parse(str).getScheme();
            HashMap<String, Integer> map = C16115r0.f60273h;
            if (map != null) {
                for (String str2 : map.keySet()) {
                    if (scheme != null && scheme.equals(str2)) {
                        if (this.f60432b.containsKey(str2)) {
                            Integer num = this.f60432b.get(str2);
                            if (num != null) {
                                this.f60432b.put(str2, Integer.valueOf(num.intValue() + 1));
                            }
                        } else {
                            this.f60432b.put(str2, 0);
                        }
                        Integer num2 = C16115r0.f60273h.get(str2);
                        Integer num3 = this.f60432b.get(str2);
                        if (num2 != null && num3 != null && num3.intValue() < num2.intValue()) {
                        }
                        return true;
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            Intent uri = Intent.parseUri(str, 0);
            uri.addCategory("android.intent.category.BROWSABLE");
            uri.setComponent(null);
            uri.setSelector(null);
            Context context = this.f60431a;
            if ((context instanceof Activity) && ((callingActivity = ((Activity) context).getCallingActivity()) == null || this.f60431a.getPackageName().equalsIgnoreCase(callingActivity.getPackageName()))) {
                mo72046a(uri);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m72057a(WebView webView) {
        if (this.f60433c) {
            return;
        }
        this.f60433c = true;
        try {
            Context context = webView.getContext();
            if (context instanceof Activity) {
                View viewFindViewById = ((Activity) context).findViewById(C15841R.id.ms_webivew_loading);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(8);
                }
            } else {
                LogUtil.m71802e("WebViewClient", "context is`not activity");
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
