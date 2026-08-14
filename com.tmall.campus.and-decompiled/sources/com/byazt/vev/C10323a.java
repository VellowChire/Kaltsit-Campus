package com.byazt.vev;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.vev.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 847, 63})
public class C10323a {

    /* JADX INFO: renamed from: a */
    public String f46910a;

    /* JADX INFO: renamed from: t */
    public Map<String, String> f46911t;

    /* JADX INFO: renamed from: vf */
    public Uri f46912vf;

    public C10323a(WebResourceRequest webResourceRequest, String str) {
        if (webResourceRequest != null) {
            this.f46912vf = webResourceRequest.getUrl();
            this.f46910a = webResourceRequest.getMethod();
            this.f46911t = webResourceRequest.getRequestHeaders();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f46912vf = Uri.parse(str);
        this.f46910a = "GET";
    }

    /* JADX INFO: renamed from: vf */
    public Uri m50430vf() {
        return this.f46912vf;
    }

    /* JADX INFO: renamed from: a */
    public String m50428a() {
        return this.f46910a;
    }

    /* JADX INFO: renamed from: t */
    public Map<String, String> m50429t() {
        return this.f46911t;
    }
}
