package com.baidu.oauth.sdkbqt.view;

import android.content.Intent;
import android.view.View;

/* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.view.d */
/* JADX INFO: loaded from: classes2.dex */
public class ViewOnClickListenerC5871d implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ActivityC5868a f22024a;

    public ViewOnClickListenerC5871d(ActivityC5868a activityC5868a) {
        this.f22024a = activityC5868a;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Intent intent = new Intent("android.settings.SETTINGS");
        intent.setFlags(270532608);
        this.f22024a.startActivity(intent);
    }
}
