package com.baidu.oauth.sdkbqt.view;

import android.content.Intent;
import com.baidu.oauth.sdkbqt.callback.AbstractC5865b;
import com.baidu.oauth.sdkbqt.p233a.C5836i;
import com.baidu.oauth.sdkbqt.result.C5867b;

/* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.view.j */
/* JADX INFO: loaded from: classes2.dex */
public class C5874j extends AbstractC5865b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WebViewActivity f22028a;

    public C5874j(WebViewActivity webViewActivity) {
        this.f22028a = webViewActivity;
    }

    @Override // com.baidu.oauth.sdkbqt.callback.OauthCallback
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onSuccess(C5867b c5867b) {
        Intent intent = new Intent();
        intent.putExtra("extra_oauth_result_json", c5867b.f22014a.toString());
        this.f22028a.f22017f = true;
        this.f22028a.setResult(-1, intent);
        this.f22028a.finish();
    }

    @Override // com.baidu.oauth.sdkbqt.callback.OauthCallback
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onFailure(C5867b c5867b) {
        this.f22028a.setResult(0, C5836i.m18750a(c5867b.getResultCode(), c5867b.getResultMsg()));
        this.f22028a.finish();
    }
}
