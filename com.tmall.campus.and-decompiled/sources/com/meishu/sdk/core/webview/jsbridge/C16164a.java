package com.meishu.sdk.core.webview.jsbridge;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.utils.C16068b1;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16109p0;
import com.meishu.sdk.core.utils.C16126v;
import com.meishu.sdk.core.webview.jsbridge.bean.C16166a;
import com.meishu.sdk.core.webview.jsbridge.bean.InvokeDeepLinkParam;
import com.meishu.sdk.platform.p1179ms.InterfaceC16465c;

/* JADX INFO: renamed from: com.meishu.sdk.core.webview.jsbridge.a */
/* JADX INFO: compiled from: InvokeDeepLink.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16164a {

    /* JADX INFO: renamed from: a */
    public C16166a f60422a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC16465c f60423b;

    /* JADX INFO: renamed from: com.meishu.sdk.core.webview.jsbridge.a$a */
    /* JADX INFO: compiled from: InvokeDeepLink.java */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo72040a(int i, String str);
    }

    public C16164a(InterfaceC16465c interfaceC16465c) {
        this.f60423b = interfaceC16465c;
        if (interfaceC16465c != null) {
            try {
                if (interfaceC16465c.mo72070a() != null) {
                    Gson gson = C16126v.f60327a;
                    this.f60422a = (C16166a) gson.fromJson(gson.toJson(interfaceC16465c.mo72070a()), C16166a.class);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m72052a(InvokeDeepLinkParam invokeDeepLinkParam, final a aVar) {
        String string;
        try {
            if (TextUtils.isEmpty(invokeDeepLinkParam.getDeep_link())) {
                if (aVar != null) {
                    aVar.mo72040a(1002, "depp_link为空");
                    return;
                }
                return;
            }
            C16068b1.m71836a(this.f60422a, 22, 0, "js_dp_start");
            if (C16078f.m71869a(invokeDeepLinkParam.getDeep_link())) {
                this.f60422a.deep_link = invokeDeepLinkParam.getDeep_link();
                C16078f.m71867a(AdSdk.getContext(), this.f60422a, this.f60423b, false, true, new C16109p0.a() { // from class: com.meishu.sdk.core.webview.jsbridge.a$$ExternalSyntheticLambda0
                    @Override // com.meishu.sdk.core.utils.C16109p0.a
                    /* JADX INFO: renamed from: a */
                    public final void mo71879a(boolean z) {
                        this.f$0.m72051a(aVar, z);
                    }
                });
            } else if (aVar != null) {
                aVar.mo72040a(1001, "唤起失败. 未安装");
            }
        } catch (Exception e) {
            e.printStackTrace();
            StringBuilder sb = new StringBuilder();
            sb.append("未知错误:");
            try {
                string = e.toString();
            } catch (Exception unused) {
                string = "";
            }
            sb.append(string);
            String string2 = sb.toString();
            if (aVar != null) {
                aVar.mo72040a(1002, string2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m72051a(a aVar, boolean z) {
        if (!z) {
            if (aVar != null) {
                aVar.mo72040a(1001, "唤起失败");
            }
        } else {
            C16068b1.m71836a(this.f60422a, 23, 0, "js_dp_success");
            if (aVar != null) {
                aVar.mo72040a(1000, "唤起成功");
            }
        }
    }
}
