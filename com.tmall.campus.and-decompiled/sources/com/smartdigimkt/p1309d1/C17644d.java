package com.smartdigimkt.p1309d1;

import android.text.TextUtils;
import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1448z4.AbstractC19311f;
import java.net.URLDecoder;
import java.util.Objects;

/* JADX INFO: renamed from: com.smartdigimkt.d1.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C17644d extends WebChromeClient {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ DialogC17649i f65443a;

    public C17644d(DialogC17649i dialogC17649i) {
        this.f65443a = dialogC17649i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        if (consoleMessage == null) {
            return false;
        }
        String str = this.f65443a.f65448a;
        Objects.toString(consoleMessage.messageLevel());
        consoleMessage.message();
        if (consoleMessage.messageLevel() != ConsoleMessage.MessageLevel.LOG) {
            return super.onConsoleMessage(consoleMessage);
        }
        String strMessage = consoleMessage.message();
        DialogC17649i dialogC17649i = this.f65443a;
        dialogC17649i.getClass();
        if (!TextUtils.isEmpty(strMessage) && strMessage.startsWith("HybridInteractCall")) {
            String[] strArrSplit = strMessage.split("_");
            if (strArrSplit.length >= 2) {
                String str2 = strArrSplit[1];
                if (!TextUtils.isEmpty(str2)) {
                    str2.getClass();
                    switch (str2) {
                        case "showfeedback":
                            dialogC17649i.f65452e.setVisibility(0);
                            dialogC17649i.f65467t.setVisibility(8);
                            break;
                        case "close":
                            C19202e.m78157a().m78160a(30L, (Runnable) new RunnableC17648h(dialogC17649i));
                            break;
                        case "browser":
                            try {
                                String strSubstring = strMessage.substring(27);
                                if (!TextUtils.isEmpty(strSubstring)) {
                                    strSubstring = URLDecoder.decode(strSubstring);
                                }
                                if (!TextUtils.isEmpty(strSubstring)) {
                                    AbstractC19311f.m78416a(strSubstring);
                                }
                                break;
                            } catch (Throwable unused) {
                                break;
                            }
                            break;
                    }
                }
            }
        }
        return false;
    }
}
