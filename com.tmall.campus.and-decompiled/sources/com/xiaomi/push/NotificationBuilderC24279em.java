package com.xiaomi.push;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import java.util.Map;

/* JADX INFO: renamed from: com.xiaomi.push.em */
/* JADX INFO: loaded from: classes8.dex */
public class NotificationBuilderC24279em extends AbstractNotificationBuilderC24282ep {

    /* JADX INFO: renamed from: a */
    public int f76489a;

    /* JADX INFO: renamed from: b */
    public Bitmap f76490b;

    /* JADX INFO: renamed from: c */
    public Bitmap f76491c;

    public NotificationBuilderC24279em(Context context, String str) {
        super(context, str);
        this.f76489a = 16777216;
    }

    @Override // com.xiaomi.push.AbstractNotificationBuilderC24282ep
    /* JADX INFO: renamed from: a */
    public NotificationBuilderC24279em setLargeIcon(Bitmap bitmap) {
        if (m84754b() && bitmap != null) {
            if (bitmap.getWidth() != 984 || 184 > bitmap.getHeight() || bitmap.getHeight() > 1678) {
                AbstractC24090b.m83710a("colorful notification banner image resolution error, must belong to [984*184, 984*1678]");
            } else {
                this.f76490b = bitmap;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public NotificationBuilderC24279em m84724a(String str) {
        if (m84754b() && !TextUtils.isEmpty(str)) {
            try {
                this.f76489a = Color.parseColor(str);
            } catch (Exception unused) {
                AbstractC24090b.m83710a("parse banner notification image text color error");
            }
        }
        return this;
    }

    @Override // com.xiaomi.push.AbstractNotificationBuilderC24282ep, android.app.Notification.Builder
    /* JADX INFO: renamed from: a */
    public AbstractNotificationBuilderC24282ep setLargeIcon(Bitmap bitmap) {
        return this;
    }

    @Override // com.xiaomi.push.AbstractNotificationBuilderC24282ep
    /* JADX INFO: renamed from: a */
    public String mo84725a() {
        return "notification_banner";
    }

    @Override // com.xiaomi.push.AbstractNotificationBuilderC24282ep, com.xiaomi.push.NotificationBuilderC24280en
    /* JADX INFO: renamed from: a */
    public void mo84726a() {
        RemoteViews remoteViewsM84744a;
        Bitmap bitmapM84743a;
        if (!m84754b() || this.f76490b == null) {
            m84753b();
            return;
        }
        super.mo84726a();
        Resources resources = m84732a().getResources();
        String packageName = m84732a().getPackageName();
        int iM84730a = m84730a(resources, "bg", "id", packageName);
        if (C24414l.m85845a(m84732a()) >= 10) {
            remoteViewsM84744a = m84744a();
            bitmapM84743a = m84743a(this.f76490b, 30.0f);
        } else {
            remoteViewsM84744a = m84744a();
            bitmapM84743a = this.f76490b;
        }
        remoteViewsM84744a.setImageViewBitmap(iM84730a, bitmapM84743a);
        int iM84730a2 = m84730a(resources, RemoteMessageConst.Notification.ICON, "id", packageName);
        if (this.f76491c != null) {
            m84744a().setImageViewBitmap(iM84730a2, this.f76491c);
        } else {
            m84749a(iM84730a2);
        }
        int iM84730a3 = m84730a(resources, "title", "id", packageName);
        m84744a().setTextViewText(iM84730a3, ((AbstractNotificationBuilderC24282ep) this).f76502a);
        Map<String, String> map = ((AbstractNotificationBuilderC24282ep) this).f76505a;
        if (map != null && this.f76489a == 16777216) {
            m84724a(map.get("notification_image_text_color"));
        }
        RemoteViews remoteViewsM84744a2 = m84744a();
        int i = this.f76489a;
        remoteViewsM84744a2.setTextColor(iM84730a3, (i == 16777216 || !m84751a(i)) ? -1 : -16777216);
        setCustomContentView(m84744a());
        Bundle bundle = new Bundle();
        bundle.putBoolean("miui.customHeight", true);
        addExtras(bundle);
    }

    @Override // com.xiaomi.push.AbstractNotificationBuilderC24282ep
    /* JADX INFO: renamed from: a */
    public boolean mo84727a() {
        if (!C24414l.m85851a(m84732a())) {
            return false;
        }
        Resources resources = m84732a().getResources();
        String packageName = m84732a().getPackageName();
        return (m84730a(m84732a().getResources(), "bg", "id", m84732a().getPackageName()) == 0 || m84730a(resources, RemoteMessageConst.Notification.ICON, "id", packageName) == 0 || m84730a(resources, "title", "id", packageName) == 0 || C24414l.m85845a(m84732a()) < 9) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public NotificationBuilderC24279em m84728b(Bitmap bitmap) {
        if (m84754b() && bitmap != null) {
            this.f76491c = bitmap;
        }
        return this;
    }

    @Override // com.xiaomi.push.AbstractNotificationBuilderC24282ep
    /* JADX INFO: renamed from: b */
    public String mo84729b() {
        return null;
    }
}
