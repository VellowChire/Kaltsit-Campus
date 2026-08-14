package com.xiaomi.push;

import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.weex_framework.util.AtomString;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.service.C24445ad;
import java.util.Map;

/* JADX INFO: renamed from: com.xiaomi.push.eo */
/* JADX INFO: loaded from: classes8.dex */
public class NotificationBuilderC24281eo extends AbstractNotificationBuilderC24282ep {

    /* JADX INFO: renamed from: a */
    public int f76493a;

    /* JADX INFO: renamed from: a */
    public PendingIntent f76494a;

    /* JADX INFO: renamed from: b */
    public int f76495b;

    /* JADX INFO: renamed from: b */
    public Bitmap f76496b;

    /* JADX INFO: renamed from: c */
    public int f76497c;

    /* JADX INFO: renamed from: c */
    public CharSequence f76498c;

    public NotificationBuilderC24281eo(Context context, int i, String str) {
        super(context, i, str);
        this.f76493a = 16777216;
        this.f76495b = 16777216;
        this.f76497c = 16777216;
    }

    /* JADX INFO: renamed from: a */
    public final Drawable m84735a(int i, int i2, int i3, float f) {
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.setShape(new RoundRectShape(new float[]{f, f, f, f, f, f, f, f}, null, null));
        shapeDrawable.getPaint().setColor(i);
        shapeDrawable.getPaint().setStyle(Paint.Style.FILL);
        shapeDrawable.setIntrinsicWidth(i2);
        shapeDrawable.setIntrinsicHeight(i3);
        return shapeDrawable;
    }

    @Override // com.xiaomi.push.AbstractNotificationBuilderC24282ep
    /* JADX INFO: renamed from: a */
    public NotificationBuilderC24281eo setLargeIcon(Bitmap bitmap) {
        if (m84754b() && bitmap != null) {
            if (bitmap.getWidth() != 984 || bitmap.getHeight() < 177 || bitmap.getHeight() > 207) {
                AbstractC24090b.m83710a("colorful notification bg image resolution error, must [984*177, 984*207]");
            } else {
                this.f76496b = bitmap;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public NotificationBuilderC24281eo m84736a(CharSequence charSequence, PendingIntent pendingIntent) {
        if (m84754b()) {
            this.f76498c = charSequence;
            this.f76494a = pendingIntent;
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public NotificationBuilderC24281eo m84737a(String str) {
        if (m84754b() && !TextUtils.isEmpty(str)) {
            try {
                this.f76495b = Color.parseColor(str);
            } catch (Exception unused) {
                AbstractC24090b.m83710a("parse colorful notification button bg color error");
            }
        }
        return this;
    }

    @Override // com.xiaomi.push.AbstractNotificationBuilderC24282ep
    /* JADX INFO: renamed from: a */
    public String mo84725a() {
        return "notification_colorful";
    }

    @Override // com.xiaomi.push.AbstractNotificationBuilderC24282ep, com.xiaomi.push.NotificationBuilderC24280en
    /* JADX INFO: renamed from: a */
    public void mo84726a() {
        RemoteViews remoteViewsM84744a;
        Bitmap bitmapM84743a;
        boolean zM84751a;
        RemoteViews remoteViewsM84744a2;
        RemoteViews remoteViewsM84744a3;
        Drawable drawableM84735a;
        if (!m84754b()) {
            m84753b();
            return;
        }
        super.mo84726a();
        Resources resources = m84732a().getResources();
        String packageName = m84732a().getPackageName();
        int iM84730a = m84730a(resources, RemoteMessageConst.Notification.ICON, "id", packageName);
        if (((AbstractNotificationBuilderC24282ep) this).f76500a == null) {
            m84749a(iM84730a);
        } else {
            m84744a().setImageViewBitmap(iM84730a, ((AbstractNotificationBuilderC24282ep) this).f76500a);
        }
        int iM84730a2 = m84730a(resources, "title", "id", packageName);
        int iM84730a3 = m84730a(resources, "content", "id", packageName);
        m84744a().setTextViewText(iM84730a2, ((AbstractNotificationBuilderC24282ep) this).f76502a);
        m84744a().setTextViewText(iM84730a3, ((AbstractNotificationBuilderC24282ep) this).f76508b);
        if (!TextUtils.isEmpty(this.f76498c)) {
            int iM84730a4 = m84730a(resources, "buttonContainer", "id", packageName);
            int iM84730a5 = m84730a(resources, AtomString.ATOM_EXT_button, "id", packageName);
            int iM84730a6 = m84730a(resources, "buttonBg", "id", packageName);
            m84744a().setViewVisibility(iM84730a4, 0);
            m84744a().setTextViewText(iM84730a5, this.f76498c);
            m84744a().setOnClickPendingIntent(iM84730a4, this.f76494a);
            if (this.f76495b != 16777216) {
                int iM84741a = m84741a(70.0f);
                int iM84741a2 = m84741a(29.0f);
                m84744a().setImageViewBitmap(iM84730a6, C24445ad.m85973a(m84735a(this.f76495b, iM84741a, iM84741a2, iM84741a2 / 2.0f)));
                m84744a().setTextColor(iM84730a5, m84751a(this.f76495b) ? -1 : -16777216);
            }
        }
        int iM84730a7 = m84730a(resources, "bg", "id", packageName);
        int iM84730a8 = m84730a(resources, "container", "id", packageName);
        if (this.f76493a != 16777216) {
            if (C24414l.m85845a(m84732a()) >= 10) {
                remoteViewsM84744a3 = m84744a();
                drawableM84735a = m84735a(this.f76493a, 984, 192, 30.0f);
            } else {
                remoteViewsM84744a3 = m84744a();
                drawableM84735a = m84735a(this.f76493a, 984, 192, 0.0f);
            }
            remoteViewsM84744a3.setImageViewBitmap(iM84730a7, C24445ad.m85973a(drawableM84735a));
            remoteViewsM84744a2 = m84744a();
            zM84751a = m84751a(this.f76493a);
        } else {
            if (this.f76496b == null) {
                m84744a().setViewVisibility(iM84730a, 8);
                m84744a().setViewVisibility(iM84730a7, 8);
                try {
                    C24199bi.m84165a((Object) this, "setStyle", C24526t.m86352a(m84732a(), "android.app.Notification$DecoratedCustomViewStyle").getConstructor(new Class[0]).newInstance(new Object[0]));
                } catch (Exception unused) {
                    AbstractC24090b.m83710a("load class DecoratedCustomViewStyle failed");
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("miui.customHeight", true);
                addExtras(bundle);
                setCustomContentView(m84744a());
            }
            if (C24414l.m85845a(m84732a()) >= 10) {
                remoteViewsM84744a = m84744a();
                bitmapM84743a = m84743a(this.f76496b, 30.0f);
            } else {
                remoteViewsM84744a = m84744a();
                bitmapM84743a = this.f76496b;
            }
            remoteViewsM84744a.setImageViewBitmap(iM84730a7, bitmapM84743a);
            Map<String, String> map = ((AbstractNotificationBuilderC24282ep) this).f76505a;
            if (map != null && this.f76497c == 16777216) {
                m84740c(map.get("notification_image_text_color"));
            }
            int i = this.f76497c;
            zM84751a = i == 16777216 || !m84751a(i);
            remoteViewsM84744a2 = m84744a();
        }
        m84738a(remoteViewsM84744a2, iM84730a8, iM84730a2, iM84730a3, zM84751a);
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("miui.customHeight", true);
        addExtras(bundle2);
        setCustomContentView(m84744a());
    }

    /* JADX INFO: renamed from: a */
    public final void m84738a(RemoteViews remoteViews, int i, int i2, int i3, boolean z) {
        int iM84741a = m84741a(6.0f);
        remoteViews.setViewPadding(i, iM84741a, 0, iM84741a, 0);
        int i4 = z ? -1 : -16777216;
        remoteViews.setTextColor(i2, i4);
        remoteViews.setTextColor(i3, i4);
    }

    @Override // com.xiaomi.push.AbstractNotificationBuilderC24282ep
    /* JADX INFO: renamed from: a */
    public boolean mo84727a() {
        if (!C24414l.m85851a(m84732a())) {
            return false;
        }
        Resources resources = m84732a().getResources();
        String packageName = m84732a().getPackageName();
        return (m84730a(resources, RemoteMessageConst.Notification.ICON, "id", packageName) == 0 || m84730a(resources, "title", "id", packageName) == 0 || m84730a(resources, "content", "id", packageName) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public NotificationBuilderC24281eo m84739b(String str) {
        if (m84754b() && !TextUtils.isEmpty(str)) {
            try {
                this.f76493a = Color.parseColor(str);
            } catch (Exception unused) {
                AbstractC24090b.m83710a("parse colorful notification bg color error");
            }
        }
        return this;
    }

    @Override // com.xiaomi.push.AbstractNotificationBuilderC24282ep
    /* JADX INFO: renamed from: b */
    public String mo84729b() {
        return "notification_colorful_copy";
    }

    /* JADX INFO: renamed from: c */
    public NotificationBuilderC24281eo m84740c(String str) {
        if (m84754b() && !TextUtils.isEmpty(str)) {
            try {
                this.f76497c = Color.parseColor(str);
            } catch (Exception unused) {
                AbstractC24090b.m83710a("parse colorful notification image text color error");
            }
        }
        return this;
    }
}
