package com.baidu.mobads.sdk.internal;

import android.app.Activity;
import android.view.View;
import android.webkit.WebView;
import com.baidu.mobads.sdk.api.NativeCPUManager;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.ah */
/* JADX INFO: loaded from: classes2.dex */
class C5701ah implements NativeCPUManager.DataPostBackListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ Object f21039a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ C5698ae f21040b;

    public C5701ah(C5698ae c5698ae, Object obj) {
        this.f21040b = c5698ae;
        this.f21039a = obj;
    }

    @Override // com.baidu.mobads.sdk.api.NativeCPUManager.DataPostBackListener
    public void postback(JSONObject jSONObject) {
        Object obj = this.f21039a;
        if (obj instanceof Activity) {
            View viewFindViewById = ((Activity) obj).findViewById(17);
            if (viewFindViewById instanceof WebView) {
                this.f21040b.m17927a((WebView) viewFindViewById, jSONObject);
            }
        }
    }
}
