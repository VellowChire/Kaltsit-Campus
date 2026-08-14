package com.xiaomi.push;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;

/* JADX INFO: renamed from: com.xiaomi.push.en */
/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"NewApi"})
public class NotificationBuilderC24280en extends Notification.Builder {

    /* JADX INFO: renamed from: a */
    public Context f76492a;

    public NotificationBuilderC24280en(Context context) {
        super(context);
        this.f76492a = context;
    }

    /* JADX INFO: renamed from: a */
    public int m84730a(Resources resources, String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        return resources.getIdentifier(str, str2, str3);
    }

    /* JADX INFO: renamed from: a */
    public final int m84731a(String str) {
        return m84730a(m84732a().getResources(), str, "id", m84732a().getPackageName());
    }

    /* JADX INFO: renamed from: a */
    public Context m84732a() {
        return this.f76492a;
    }

    @Override // android.app.Notification.Builder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public NotificationBuilderC24280en addExtras(Bundle bundle) {
        super.addExtras(bundle);
        return this;
    }

    @Override // android.app.Notification.Builder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public NotificationBuilderC24280en setCustomContentView(RemoteViews remoteViews) {
        super.setCustomContentView(remoteViews);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public void mo84726a() {
    }

    @Override // android.app.Notification.Builder
    public Notification build() {
        mo84726a();
        return super.build();
    }
}
