package com.meishu.sdk.core.webview.jsbridge;

import com.google.gson.Gson;
import com.meishu.sdk.core.utils.C16126v;
import com.meishu.sdk.core.webview.jsbridge.bean.C16166a;
import com.meishu.sdk.platform.p1179ms.InterfaceC16465c;

/* JADX INFO: renamed from: com.meishu.sdk.core.webview.jsbridge.b */
/* JADX INFO: compiled from: OpenWebViewPage.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16165b {

    /* JADX INFO: renamed from: a */
    public C16166a f60424a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC16465c f60425b;

    public C16165b(InterfaceC16465c interfaceC16465c) {
        this.f60425b = interfaceC16465c;
        if (interfaceC16465c != null) {
            try {
                if (interfaceC16465c.mo72070a() != null) {
                    Gson gson = C16126v.f60327a;
                    this.f60424a = (C16166a) gson.fromJson(gson.toJson(interfaceC16465c.mo72070a()), C16166a.class);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m72053a(boolean z, String str) {
        return "{\"open_status\":" + z + ",\"msg\":\"" + str + "\"}";
    }
}
