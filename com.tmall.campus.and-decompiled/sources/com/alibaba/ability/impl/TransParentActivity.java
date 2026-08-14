package com.alibaba.ability.impl;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TransParentActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class TransParentActivity extends Activity {

    @NotNull
    public static final Companion Companion = new Companion(null);
    public static HashMap<String, ActivityCallBacks> callBacks = new HashMap<>();
    public ActivityCallBacks activityCallBack;

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        getWindow().addFlags(32);
        super.onCreate(bundle);
        getWindow().setGravity(51);
        Window window = getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "window");
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.x = 0;
        attributes.y = 0;
        attributes.height = 1;
        attributes.width = 1;
        Window window2 = getWindow();
        Intrinsics.checkNotNullExpressionValue(window2, "window");
        window2.setAttributes(attributes);
        String stringExtra = getIntent().getStringExtra("cb_uuid");
        if (stringExtra == null || stringExtra.length() == 0) {
            finish();
            return;
        }
        ActivityCallBacks activityCallBacksRemove = callBacks.remove(stringExtra);
        if (activityCallBacksRemove == null) {
            finish();
        } else {
            this.activityCallBack = activityCallBacksRemove;
            activityCallBacksRemove.onActivityCreated(this, bundle);
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        ActivityCallBacks activityCallBacks = this.activityCallBack;
        if (activityCallBacks != null) {
            activityCallBacks.onActivityResumed(this);
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        ActivityCallBacks activityCallBacks = this.activityCallBack;
        if (activityCallBacks != null) {
            activityCallBacks.onActivityStarted(this);
        }
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        ActivityCallBacks activityCallBacks = this.activityCallBack;
        if (activityCallBacks != null) {
            activityCallBacks.onActivityStopped(this);
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ActivityCallBacks activityCallBacks = this.activityCallBack;
        if (activityCallBacks != null) {
            activityCallBacks.onActivityDestroyed(this);
        }
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        ActivityCallBacks activityCallBacks = this.activityCallBack;
        if (activityCallBacks != null) {
            activityCallBacks.onActivityResult(i, i2, intent);
        }
        super.onActivityResult(i, i2, intent);
    }

    /* JADX INFO: compiled from: TransParentActivity.kt */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
