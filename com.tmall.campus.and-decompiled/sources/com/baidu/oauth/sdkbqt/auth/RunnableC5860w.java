package com.baidu.oauth.sdkbqt.auth;

import android.text.TextUtils;
import android.webkit.JsPromptResult;
import com.baidu.oauth.sdkbqt.auth.C5846i;

/* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.auth.w */
/* JADX INFO: loaded from: classes2.dex */
public class RunnableC5860w implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f22002a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ JsPromptResult f22003b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String[] f22004c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C5858u f22005d;

    public RunnableC5860w(C5858u c5858u, String str, JsPromptResult jsPromptResult, String[] strArr) {
        this.f22005d = c5858u;
        this.f22002a = str;
        this.f22003b = jsPromptResult;
        this.f22004c = strArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        C5846i.e eVarM18822a = C5846i.e.m18822a(this.f22002a);
        if (eVarM18822a != null) {
            String strM18823a = eVarM18822a.m18823a();
            if ("oauth_sso_hash".equals(strM18823a)) {
                this.f22005d.f21999a.f21970u = this.f22003b;
            }
            if (!TextUtils.isEmpty(strM18823a) && this.f22005d.f21999a.f21955d.get(strM18823a) != null) {
                this.f22004c[0] = ((C5846i.a) this.f22005d.f21999a.f21955d.get(strM18823a)).mo18763a(eVarM18822a);
            }
            if (eVarM18822a.m18824b().size() > 2 && "prompt_on_cancel".equals(eVarM18822a.m18824b().get(2))) {
                this.f22003b.cancel();
                return;
            } else {
                if ("oauth_sso_hash".equals(strM18823a)) {
                    return;
                }
                this.f22003b.confirm(this.f22004c[0]);
                return;
            }
        }
        this.f22003b.cancel();
    }
}
