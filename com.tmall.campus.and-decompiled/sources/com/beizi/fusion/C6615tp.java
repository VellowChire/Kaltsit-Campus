package com.beizi.fusion;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.WebView;
import com.alipay.sdk.p048m.p090x.AbstractC3792c;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.beizi.fusion.tp */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6615tp {

    /* JADX INFO: renamed from: a */
    private String f26525a;

    /* JADX INFO: renamed from: com.beizi.fusion.tp$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static C6615tp f26526a = new C6615tp();
    }

    /* JADX INFO: renamed from: com.beizi.fusion.tp$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class d implements Runnable {

        /* JADX INFO: renamed from: a */
        private final AbstractHandlerC6377lq f26527a;

        @Override // java.lang.Runnable
        public void run() {
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            this.f26527a.sendMessage(messageObtain);
        }

        private d(Context context) {
            this.f26527a = new c(context);
        }
    }

    /* JADX INFO: renamed from: a */
    public static C6615tp m24674a() {
        return b.f26526a;
    }

    /* JADX INFO: renamed from: b */
    public String m24677b(Context context) {
        if (!TextUtils.isEmpty(this.f26525a)) {
            return this.f26525a;
        }
        String strM24567a = AbstractC6595t5.m24567a(context, AbstractC6595t5.m24568a(AbstractC3792c.f5672d), "UA_CIP", "");
        return !TextUtils.isEmpty(strM24567a) ? C6215g3.m21307b(strM24567a) : "";
    }

    private C6615tp() {
        if (b.f26526a != null) {
            throw new RuntimeException("Singleton ...");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24676a(String str) {
        this.f26525a = str;
    }

    /* JADX INFO: renamed from: a */
    public void m24675a(Context context) {
        InterfaceC6251hb interfaceC6251hb = (InterfaceC6251hb) C6207fn.m21236a().m25701b(context);
        if (interfaceC6251hb != null) {
            interfaceC6251hb.mo21091a(new d(context), 5L, TimeUnit.SECONDS);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.tp$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class c extends AbstractHandlerC6377lq {
        public c(Context context) {
            super(context);
        }

        /* JADX INFO: renamed from: a */
        private WebView m24679a(Context context) {
            WebView webView = new WebView(context);
            WebView.setWebContentsDebuggingEnabled(false);
            webView.getSettings().setSavePassword(false);
            return webView;
        }

        @Override // com.beizi.fusion.AbstractHandlerC6377lq
        /* JADX INFO: renamed from: a */
        public void mo22121a(Message message) {
            Context contextM22873a;
            if (message == null || message.what != 1 || (contextM22873a = m22873a()) == null || AbstractC6429n6.m23285a(AbstractC6595t5.m24565a(contextM22873a, AbstractC6595t5.m24568a(AbstractC3792c.f5672d), "UA_LAST", 0L), 2)) {
                return;
            }
            String userAgentString = m24679a(contextM22873a).getSettings().getUserAgentString();
            if (TextUtils.isEmpty(userAgentString)) {
                return;
            }
            AbstractC6595t5.m24574b(contextM22873a, AbstractC6595t5.m24568a(AbstractC3792c.f5672d), "UA_CIP", C6215g3.m21308c(userAgentString));
            AbstractC6595t5.m24573b(contextM22873a, AbstractC6595t5.m24568a(AbstractC3792c.f5672d), "UA_LAST", System.currentTimeMillis());
        }
    }
}
