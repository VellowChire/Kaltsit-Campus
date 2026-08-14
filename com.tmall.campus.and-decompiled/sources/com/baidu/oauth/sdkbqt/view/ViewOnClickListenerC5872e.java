package com.baidu.oauth.sdkbqt.view;

import android.view.View;

/* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.view.e */
/* JADX INFO: loaded from: classes2.dex */
public class ViewOnClickListenerC5872e implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ View f22025a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ActivityC5868a f22026b;

    public ViewOnClickListenerC5872e(ActivityC5868a activityC5868a, View view) {
        this.f22026b = activityC5868a;
        this.f22025a = view;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f22026b.runOnUiThread(new RunnableC5873f(this));
    }
}
