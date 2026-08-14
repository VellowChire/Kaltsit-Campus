package com.xiaomi.push;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.taobao.android.dinamic.DinamicConstant;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.service.C24445ad;
import com.xiaomi.push.service.C24455ap;
import com.xiaomi.push.service.C24456aq;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.xiaomi.push.ep */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractNotificationBuilderC24282ep extends NotificationBuilderC24280en {

    /* JADX INFO: renamed from: a */
    public int f76499a;

    /* JADX INFO: renamed from: a */
    public Bitmap f76500a;

    /* JADX INFO: renamed from: a */
    public RemoteViews f76501a;

    /* JADX INFO: renamed from: a */
    public CharSequence f76502a;

    /* JADX INFO: renamed from: a */
    public String f76503a;

    /* JADX INFO: renamed from: a */
    public ArrayList<Notification.Action> f76504a;

    /* JADX INFO: renamed from: a */
    public Map<String, String> f76505a;

    /* JADX INFO: renamed from: a */
    public boolean f76506a;

    /* JADX INFO: renamed from: b */
    public int f76507b;

    /* JADX INFO: renamed from: b */
    public CharSequence f76508b;

    /* JADX INFO: renamed from: b */
    public boolean f76509b;

    public AbstractNotificationBuilderC24282ep(Context context, int i, String str) {
        super(context);
        this.f76504a = new ArrayList<>();
        this.f76507b = 0;
        this.f76503a = str;
        this.f76499a = i;
        m84756c();
    }

    public AbstractNotificationBuilderC24282ep(Context context, String str) {
        this(context, 0, str);
    }

    /* JADX INFO: renamed from: a */
    public int m84741a(float f) {
        return (int) ((f * m84732a().getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX INFO: renamed from: a */
    public final Bitmap m84742a() {
        return C24445ad.m85973a(C24318g.m84961a(m84732a(), this.f76503a));
    }

    /* JADX INFO: renamed from: a */
    public Bitmap m84743a(Bitmap bitmap, float f) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        canvas.drawRoundRect(new RectF(rect), f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        if (!bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: a */
    public final RemoteViews m84744a() {
        return this.f76501a;
    }

    /* JADX INFO: renamed from: a */
    public NotificationBuilderC24280en m84745a(Map<String, String> map) {
        this.f76505a = map;
        return this;
    }

    @Override // android.app.Notification.Builder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractNotificationBuilderC24282ep addAction(int i, CharSequence charSequence, PendingIntent pendingIntent) {
        addAction(new Notification.Action(i, charSequence, pendingIntent));
        return this;
    }

    @Override // android.app.Notification.Builder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractNotificationBuilderC24282ep addAction(Notification.Action action) {
        if (action != null) {
            this.f76504a.add(action);
        }
        int i = this.f76507b;
        this.f76507b = i + 1;
        m84750a(i, action);
        return this;
    }

    @Override // android.app.Notification.Builder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractNotificationBuilderC24282ep setLargeIcon(Bitmap bitmap) {
        this.f76500a = bitmap;
        return this;
    }

    @Override // android.app.Notification.Builder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractNotificationBuilderC24282ep setContentTitle(CharSequence charSequence) {
        this.f76502a = charSequence;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo84725a();

    @Override // com.xiaomi.push.NotificationBuilderC24280en
    /* JADX INFO: renamed from: a */
    public void mo84726a() {
        super.mo84726a();
        Bundle bundle = new Bundle();
        if (m84759d()) {
            bundle.putBoolean("mipush.customCopyLayout", this.f76509b);
        } else {
            bundle.putBoolean("mipush.customCopyLayout", false);
        }
        bundle.putBoolean("miui.customHeight", false);
        bundle.putBoolean("mipush.customNotification", true);
        bundle.putInt("mipush.customLargeIconId", m84731a("large_icon"));
        if (this.f76504a.size() > 0) {
            Notification.Action[] actionArr = new Notification.Action[this.f76504a.size()];
            this.f76504a.toArray(actionArr);
            bundle.putParcelableArray("mipush.customActions", actionArr);
        }
        if (m84757c() || !C24456aq.m86096a(m84732a().getContentResolver())) {
            m84758d();
        } else {
            bundle.putCharSequence("mipush.customTitle", this.f76502a);
            bundle.putCharSequence("mipush.customContent", this.f76508b);
        }
        addExtras(bundle);
    }

    /* JADX INFO: renamed from: a */
    public void m84749a(int i) {
        Bitmap bitmapM84742a = m84742a();
        if (bitmapM84742a != null) {
            m84744a().setImageViewBitmap(i, bitmapM84742a);
            return;
        }
        int iM84969b = C24318g.m84969b(m84732a(), this.f76503a);
        if (iM84969b != 0) {
            m84744a().setImageViewResource(i, iM84969b);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m84750a(int i, Notification.Action action) {
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo84727a();

    /* JADX INFO: renamed from: a */
    public final boolean m84751a(int i) {
        return ((((double) Color.red(i)) * 0.299d) + (((double) Color.green(i)) * 0.587d)) + (((double) Color.blue(i)) * 0.114d) < 192.0d;
    }

    @Override // android.app.Notification.Builder
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractNotificationBuilderC24282ep setContentText(CharSequence charSequence) {
        this.f76508b = charSequence;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public abstract String mo84729b();

    /* JADX INFO: renamed from: b */
    public final void m84753b() {
        super.setContentTitle(this.f76502a);
        super.setContentText(this.f76508b);
        Bitmap bitmap = this.f76500a;
        if (bitmap != null) {
            super.setLargeIcon(bitmap);
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m84754b() {
        return this.f76506a;
    }

    /* JADX INFO: renamed from: c */
    public final String m84755c() {
        boolean zM84760e = m84760e();
        this.f76509b = zM84760e;
        return zM84760e ? mo84729b() : mo84725a();
    }

    /* JADX INFO: renamed from: c */
    public final void m84756c() {
        int iM84730a = m84730a(m84732a().getResources(), m84755c(), DinamicConstant.DEFAULT_TEMPLATE_TYPE, m84732a().getPackageName());
        if (iM84730a == 0) {
            AbstractC24090b.m83710a("create RemoteViews failed, no such layout resource was found");
        } else {
            this.f76501a = new RemoteViews(m84732a().getPackageName(), iM84730a);
            this.f76506a = mo84727a();
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m84757c() {
        Map<String, String> map = this.f76505a;
        return map != null && Boolean.parseBoolean(map.get("custom_builder_set_title"));
    }

    /* JADX INFO: renamed from: d */
    public final void m84758d() {
        super.setContentTitle(this.f76502a);
        super.setContentText(this.f76508b);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m84759d() {
        return (TextUtils.isEmpty(mo84729b()) || TextUtils.isEmpty(this.f76503a)) ? false : true;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m84760e() {
        return m84759d() && m84761f();
    }

    /* JADX INFO: renamed from: f */
    public final boolean m84761f() {
        List<StatusBarNotification> listM86084b = C24455ap.m86062a(m84732a(), this.f76503a).m86084b();
        if (listM86084b != null && !listM86084b.isEmpty()) {
            for (StatusBarNotification statusBarNotification : listM86084b) {
                if (statusBarNotification.getId() == this.f76499a) {
                    if (statusBarNotification.getNotification() == null) {
                        return false;
                    }
                    return !r0.extras.getBoolean("mipush.customCopyLayout", true);
                }
            }
        }
        return false;
    }
}
