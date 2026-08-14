package com.beizi.fusion;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.baidu.mobads.sdk.internal.C5735bn;
import com.beizi.fusion.model.RequestInfo;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.beizi.fusion.uf */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6633uf {

    /* JADX INFO: renamed from: b */
    private static C6633uf f26579b;

    /* JADX INFO: renamed from: a */
    private String f26580a;

    /* JADX INFO: renamed from: com.beizi.fusion.uf$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b implements Runnable {

        /* JADX INFO: renamed from: a */
        private final AbstractHandlerC6594t4 f26581a;

        /* JADX INFO: renamed from: b */
        private int f26582b;

        /* JADX INFO: renamed from: com.beizi.fusion.uf$b$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a extends AbstractHandlerC6594t4 {

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Context f26583b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Context context, Context context2) {
                super(context);
                this.f26583b = context2;
            }

            @Override // com.beizi.fusion.AbstractHandlerC6594t4
            /* JADX INFO: renamed from: a */
            public void mo24564a(Message message) {
                Context contextM24563a;
                if (message == null) {
                    return;
                }
                try {
                    if (message.what == b.this.f26582b && (contextM24563a = m24563a()) != null) {
                        if (System.currentTimeMillis() - AbstractC6236go.m21582a(this.f26583b, "updateUserAgentTime") < C5735bn.f21294e) {
                            return;
                        }
                        WebView webView = new WebView(contextM24563a);
                        WebView.setWebContentsDebuggingEnabled(false);
                        webView.getSettings().setSavePassword(false);
                        String userAgentString = webView.getSettings().getUserAgentString();
                        RequestInfo.getInstance(contextM24563a).updateUserAgent(userAgentString);
                        AbstractC6593t3.m24562e(userAgentString);
                        AbstractC6236go.m21585a(contextM24563a, "userAgent", userAgentString);
                        AbstractC6236go.m21584a(contextM24563a, "updateUserAgentTime", Long.valueOf(System.currentTimeMillis()));
                    }
                } catch (Exception unused) {
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f26581a == null) {
                return;
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = this.f26582b;
            this.f26581a.sendMessage(messageObtain);
        }

        private b(Context context) {
            this.f26582b = 100100;
            this.f26581a = new a(context, context);
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C6633uf m24733a() {
        try {
            if (f26579b == null) {
                synchronized (C6633uf.class) {
                    f26579b = new C6633uf();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return f26579b;
    }

    /* JADX INFO: renamed from: b */
    public String m24736b(Context context) {
        if (TextUtils.isEmpty(this.f26580a)) {
            this.f26580a = AbstractC6236go.m21586b(context, "userAgent");
        }
        try {
            if (TextUtils.isEmpty(this.f26580a)) {
                this.f26580a = WebSettings.getDefaultUserAgent(context);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return this.f26580a;
    }

    /* JADX INFO: renamed from: a */
    public void m24734a(Context context) {
        if (TextUtils.isEmpty(this.f26580a)) {
            Executors.newSingleThreadScheduledExecutor().schedule(new b(context), 15000L, TimeUnit.MILLISECONDS);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24735a(String str) {
        this.f26580a = str;
    }
}
