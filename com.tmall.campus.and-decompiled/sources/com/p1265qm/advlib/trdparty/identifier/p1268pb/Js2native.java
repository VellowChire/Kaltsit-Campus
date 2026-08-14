package com.p1265qm.advlib.trdparty.identifier.p1268pb;

import android.os.Build;
import android.os.Handler;
import android.webkit.JavascriptInterface;
import com.p1265qm.advlib.trdparty.identifier.p1266a.C17346c;
import com.p1265qm.advlib.trdparty.identifier.p1267b.C17350a;
import com.p1265qm.advlib.trdparty.identifier.utils.C17355a;
import com.p1265qm.advlib.trdparty.identifier.utils.C17356b;
import com.p1265qm.advlib.trdparty.identifier.utils.p1271r.C17373a;

/* JADX INFO: loaded from: classes6.dex */
public class Js2native {
    @JavascriptInterface
    public String getOs() {
        return "android$" + Build.VERSION.RELEASE;
    }

    @JavascriptInterface
    public String getjsdata(String str) {
        try {
            return C17350a.m75793a(str);
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return "";
        }
    }

    @JavascriptInterface
    public String loadInfo() {
        return InnoMain.loadInfo(C17346c.m75777k());
    }

    @JavascriptInterface
    public void recaptchaOnceResult(String str) {
        try {
            if (C17355a.f64479b.get() == null) {
                return;
            }
            new Handler(C17355a.f64479b.get().getMainLooper()).post(new Runnable() { // from class: com.qm.advlib.trdparty.identifier.pb.Js2native.2
                @Override // java.lang.Runnable
                public void run() {
                    C17356b.m75945a().m75959e();
                }
            });
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
    }

    @JavascriptInterface
    public void recaptchaResult(String str) {
        try {
            if (C17355a.f64479b.get() == null) {
                return;
            }
            new Handler(C17355a.f64479b.get().getMainLooper()).post(new Runnable() { // from class: com.qm.advlib.trdparty.identifier.pb.Js2native.1
                @Override // java.lang.Runnable
                public void run() {
                    C17356b.m75945a().m75958d();
                }
            });
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
    }

    @JavascriptInterface
    public String setjsdata(String str, String str2) {
        try {
            C17350a.m75796a(str, str2);
            return "1";
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return "0";
        }
    }
}
