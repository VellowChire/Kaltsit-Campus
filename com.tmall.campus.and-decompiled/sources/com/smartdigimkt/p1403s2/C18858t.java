package com.smartdigimkt.p1403s2;

import android.text.TextUtils;
import android.webkit.ConsoleMessage;
import android.webkit.JsPromptResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.smartdigimkt.p1434x2.C19196a;
import java.util.Objects;

/* JADX INFO: renamed from: com.smartdigimkt.s2.t */
/* JADX INFO: loaded from: classes6.dex */
public final class C18858t extends WebChromeClient {

    /* JADX INFO: renamed from: a */
    public InterfaceC18841c f68855a;

    /* JADX INFO: renamed from: b */
    public C18845g f68856b;

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) throws C19196a {
        if (consoleMessage == null || consoleMessage.messageLevel() == null) {
            return super.onConsoleMessage(consoleMessage);
        }
        int i = AbstractC18857s.f68854a[consoleMessage.messageLevel().ordinal()];
        if (i == 1 || i == 2 || i != 3) {
            Objects.toString(consoleMessage.messageLevel());
            consoleMessage.message();
        } else {
            Objects.toString(consoleMessage.messageLevel());
            consoleMessage.message();
        }
        if (consoleMessage.messageLevel() != ConsoleMessage.MessageLevel.LOG) {
            return super.onConsoleMessage(consoleMessage);
        }
        if (this.f68856b == null) {
            return super.onConsoleMessage(consoleMessage);
        }
        String strMessage = consoleMessage.message();
        if (!TextUtils.isEmpty(strMessage) && strMessage.startsWith("atwt:")) {
            C18845g c18845g = this.f68856b;
            c18845g.getClass();
            if (AbstractC18846h.f68839a[0].equals("atwt:")) {
                c18845g.f68836a = AbstractC18846h.f68840b;
                this.f68856b.m77597a(strMessage);
                return true;
            }
        }
        return super.onConsoleMessage(consoleMessage);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        return false;
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        super.onProgressChanged(webView, i);
        InterfaceC18841c interfaceC18841c = this.f68855a;
        if (interfaceC18841c != null) {
            interfaceC18841c.mo77589a(webView, i);
        }
    }
}
