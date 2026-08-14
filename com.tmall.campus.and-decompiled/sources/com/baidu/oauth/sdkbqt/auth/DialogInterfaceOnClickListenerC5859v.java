package com.baidu.oauth.sdkbqt.auth;

import android.content.DialogInterface;
import android.webkit.JsResult;

/* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.auth.v */
/* JADX INFO: loaded from: classes2.dex */
public class DialogInterfaceOnClickListenerC5859v implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ JsResult f22000a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5858u f22001b;

    public DialogInterfaceOnClickListenerC5859v(C5858u c5858u, JsResult jsResult) {
        this.f22001b = c5858u;
        this.f22000a = jsResult;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f22000a.confirm();
    }
}
