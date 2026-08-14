package com.tmall.campus.push;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.taobao.agoo.BaseNotifyClickActivity;
import com.taobao.agoo.TaobaoRegister;
import com.tmall.campus.push.agoo.AgooTracker;
import com.tmall.campus.route.Router;
import com.tmall.campus.utils.ActivityStack;
import com.tmall.campus.utils.AppInfo;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.android.agoo.common.AgooConstants;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: NotificationDispatchActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0002J\u0012\u0010\b\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014J\u0012\u0010\u000b\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u000e\u001a\u00020\u0006H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/push/NotificationDispatchActivity;", "Lcom/taobao/agoo/BaseNotifyClickActivity;", "()V", "source", "", "handleUrlInDifCase", "", "url", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onMessage", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", "openSplashActivity", "campus_push_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class NotificationDispatchActivity extends BaseNotifyClickActivity {

    @Nullable
    public String source;

    @Override // com.taobao.agoo.BaseNotifyClickActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.source = getIntent().getStringExtra(AgooConstants.MESSAGE_SOURCE);
        String stringExtra = getIntent().getStringExtra("message_url");
        getIntent().getStringExtra("message_title");
        String stringExtra2 = getIntent().getStringExtra("message_id");
        NotificationUtils.INSTANCE.clearNotificationsByUrl(this, stringExtra);
        AgooTracker agooTracker = AgooTracker.INSTANCE;
        agooTracker.reportClick("onCreate", String.valueOf(this.source));
        if (stringExtra2 != null && stringExtra != null) {
            agooTracker.reportClick("onReceive", stringExtra2, stringExtra);
        }
        TaobaoRegister.clickMessage(AppInfo.getAppContext(), stringExtra2, null);
        String str = this.source;
        if (str == null || str.length() == 0) {
            return;
        }
        try {
            try {
                handleUrlInDifCase(stringExtra);
            } catch (Exception e) {
                openSplashActivity();
                e.printStackTrace();
                AgooTracker.INSTANCE.reportError(String.valueOf(e.getMessage()));
            }
        } finally {
            finish();
        }
    }

    public final void openSplashActivity() {
        Router.INSTANCE.navigation(this, "/main/splash", new Pair[0]);
    }

    @Override // com.taobao.agoo.BaseNotifyClickActivity
    public void onMessage(@Nullable Intent intent) {
        AgooTracker agooTracker;
        super.onMessage(intent);
        if (Intrinsics.areEqual(this.source, "agoo")) {
            return;
        }
        try {
            try {
                agooTracker = AgooTracker.INSTANCE;
                String[] strArr = new String[2];
                strArr[0] = "onMessage";
                strArr[1] = String.valueOf(intent != null ? intent.getStringExtra(AgooConstants.MESSAGE_BODY) : null);
                agooTracker.reportClick(strArr);
            } catch (Exception e) {
                openSplashActivity();
                AgooTracker.INSTANCE.reportError(String.valueOf(e.getMessage()));
                e.printStackTrace();
            }
            if (intent == null) {
                openSplashActivity();
                finish();
                return;
            }
            String stringExtra = intent.getStringExtra(AgooConstants.MESSAGE_BODY);
            if (stringExtra == null) {
                openSplashActivity();
                finish();
                return;
            }
            JSONObject jSONObject = new JSONObject(stringExtra);
            agooTracker.reportClick(stringExtra);
            handleUrlInDifCase(jSONObject.has("url") ? jSONObject.getString("url") : null);
            if (jSONObject.has("title")) {
                NotificationUtils.INSTANCE.clearNotificationsByTitle(this, jSONObject.getString("title"));
            }
            finish();
        } catch (Throwable th) {
            finish();
            throw th;
        }
    }

    public final void handleUrlInDifCase(String url) {
        AgooTracker agooTracker = AgooTracker.INSTANCE;
        StringBuilder sb = new StringBuilder();
        sb.append("url: ");
        sb.append(url);
        sb.append(", activity count: ");
        ActivityStack activityStack = ActivityStack.INSTANCE;
        sb.append(activityStack.getActivityCount());
        agooTracker.reportClick("handleUrlInDifCase", sb.toString());
        if (url == null || url.length() == 0) {
            openSplashActivity();
            return;
        }
        if (activityStack.getActivityCount() == 1) {
            PushManager.INSTANCE.setNotificationUrl(url);
            openSplashActivity();
        } else {
            PushManager pushManager = PushManager.INSTANCE;
            Uri uri = Uri.parse(url);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            pushManager.handle(this, uri);
        }
    }
}
