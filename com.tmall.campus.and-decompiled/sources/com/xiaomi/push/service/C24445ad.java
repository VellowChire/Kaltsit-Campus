package com.xiaomi.push.service;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.RemoteViews;
import com.autonavi.amap.mapcore.AMapEngineUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.taobao.android.dinamic.DinamicConstant;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24173aj;
import com.xiaomi.push.C24199bi;
import com.xiaomi.push.C24278el;
import com.xiaomi.push.C24318g;
import com.xiaomi.push.C24364hs;
import com.xiaomi.push.C24374ib;
import com.xiaomi.push.C24414l;
import com.xiaomi.push.C24527u;
import com.xiaomi.push.EnumC24351hf;
import com.xiaomi.push.NotificationBuilderC24279em;
import com.xiaomi.push.NotificationBuilderC24280en;
import com.xiaomi.push.NotificationBuilderC24281eo;
import com.xiaomi.push.service.C24454ao;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.android.agoo.common.AgooConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.xiaomi.push.service.ad */
/* JADX INFO: loaded from: classes8.dex */
public class C24445ad {

    /* JADX INFO: renamed from: a */
    public static long f77884a;

    /* JADX INFO: renamed from: a */
    public static final LinkedList<Pair<Integer, C24374ib>> f77885a = new LinkedList<>();

    /* JADX INFO: renamed from: a */
    public static ExecutorService f77886a = Executors.newCachedThreadPool();

    /* JADX INFO: renamed from: com.xiaomi.push.service.ad$a */
    public static class a implements Callable<Bitmap> {

        /* JADX INFO: renamed from: a */
        public Context f77887a;

        /* JADX INFO: renamed from: a */
        public String f77888a;

        /* JADX INFO: renamed from: a */
        public boolean f77889a;

        public a(String str, Context context, boolean z) {
            this.f77887a = context;
            this.f77888a = str;
            this.f77889a = z;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Bitmap call() throws Throwable {
            Bitmap bitmapM86054a = null;
            if (TextUtils.isEmpty(this.f77888a)) {
                AbstractC24090b.m83710a("Failed get online picture/icon resource cause picUrl is empty");
                return null;
            }
            if (this.f77888a.startsWith("http")) {
                C24454ao.b bVarM86056a = C24454ao.m86056a(this.f77887a, this.f77888a, this.f77889a);
                if (bVarM86056a != null) {
                    return bVarM86056a.f77918a;
                }
            } else {
                bitmapM86054a = C24454ao.m86054a(this.f77887a, this.f77888a);
                if (bitmapM86054a != null) {
                    return bitmapM86054a;
                }
            }
            AbstractC24090b.m83710a("Failed get online picture/icon resource");
            return bitmapM86054a;
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.push.service.ad$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public long f77890a = 0;

        /* JADX INFO: renamed from: a */
        public Notification f77891a;
    }

    /* JADX INFO: renamed from: com.xiaomi.push.service.ad$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public long f77892a = 0;

        /* JADX INFO: renamed from: a */
        public String f77893a;
    }

    /* JADX INFO: renamed from: a */
    public static int m85959a(Context context, String str) {
        return context.getSharedPreferences("pref_notify_type", 0).getInt(str, Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: a */
    public static int m85960a(Context context, String str, String str2) {
        if (str.equals(context.getPackageName())) {
            return context.getResources().getIdentifier(str2, "drawable", str);
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public static int m85961a(Context context, String str, Map<String, String> map) {
        ComponentName componentNameM86236a;
        Intent intentM85970a = m85970a(context, str, map, "notify_effect", "intent_uri", "class_name", "web_uri");
        if (intentM85970a == null || (componentNameM86236a = C24505g.m86236a(context, intentM85970a)) == null) {
            return 0;
        }
        return componentNameM86236a.hashCode();
    }

    /* JADX INFO: renamed from: a */
    public static int m85962a(Map<String, String> map) {
        String str = map == null ? null : map.get("timeout");
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Notification m85963a(Notification notification) {
        Object objM84164a = C24199bi.m84164a(notification, "extraNotification");
        if (objM84164a != null) {
            C24199bi.m84165a(objM84164a, "setCustomizedIcon", Boolean.TRUE);
        }
        return notification;
    }

    /* JADX INFO: renamed from: a */
    public static Notification m85964a(Notification notification, String str) {
        try {
            Field declaredField = Notification.class.getDeclaredField("extraNotification");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(notification);
            Method declaredMethod = obj.getClass().getDeclaredMethod("setTargetPkg", CharSequence.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(obj, str);
        } catch (Exception e) {
            AbstractC24090b.m83713a(e);
        }
        return notification;
    }

    /* JADX INFO: renamed from: a */
    public static PendingIntent m85965a(Context context, C24374ib c24374ib, String str, byte[] bArr, int i) {
        return m85966a(context, c24374ib, str, bArr, i, 0, m85993a(context, c24374ib, str));
    }

    /* JADX INFO: renamed from: a */
    public static PendingIntent m85966a(Context context, C24374ib c24374ib, String str, byte[] bArr, int i, int i2, boolean z) {
        Intent intent;
        int i3 = m86009c(c24374ib) ? 1000 : m85996a(c24374ib) ? 3000 : -1;
        C24364hs c24364hsM85472a = c24374ib.m85472a();
        String strM85267a = c24364hsM85472a != null ? c24364hsM85472a.m85267a() : "";
        boolean zM85996a = m85996a(c24374ib);
        if (c24364hsM85472a != null && !TextUtils.isEmpty(c24364hsM85472a.f77269e)) {
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.setData(Uri.parse(c24364hsM85472a.f77269e));
            intent2.addFlags(268435456);
            intent2.putExtra("messageId", strM85267a);
            intent2.putExtra("eventMessageType", i3);
            return PendingIntent.getActivity(context, 0, intent2, AMapEngineUtils.HALF_MAX_P20_WIDTH);
        }
        if (zM85996a) {
            intent = new Intent();
            intent.setComponent(new ComponentName("com.xiaomi.xmsf", "com.xiaomi.mipush.sdk.PushMessageHandler"));
            intent.putExtra("mipush_payload", bArr);
            intent.putExtra("mipush_notified", true);
            intent.addCategory(String.valueOf(i));
            intent.addCategory(String.valueOf(strM85267a));
        } else {
            intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
            intent.setComponent(new ComponentName(str, "com.xiaomi.mipush.sdk.PushMessageHandler"));
            intent.putExtra("mipush_payload", bArr);
            intent.putExtra("mipush_notified", true);
            intent.addCategory(String.valueOf(i));
            intent.addCategory(String.valueOf(strM85267a));
        }
        intent.putExtra("notification_click_button", i2);
        intent.putExtra("messageId", strM85267a);
        intent.putExtra("eventMessageType", i3);
        if (zM85996a || !z) {
            m85985a(context, intent, c24374ib, c24364hsM85472a);
            return PendingIntent.getService(context, 0, intent, AMapEngineUtils.HALF_MAX_P20_WIDTH);
        }
        Intent intent3 = new Intent();
        intent3.setComponent(m85968a(str));
        intent3.addFlags(276824064);
        intent3.putExtra("mipush_serviceIntent", intent);
        intent3.addCategory(String.valueOf(i));
        intent3.addCategory(String.valueOf(strM85267a));
        intent3.addCategory(String.valueOf(i2));
        m85985a(context, intent3, c24374ib, c24364hsM85472a);
        m85991a(intent3);
        return PendingIntent.getActivity(context, 0, intent3, AMapEngineUtils.HALF_MAX_P20_WIDTH);
    }

    /* JADX INFO: renamed from: a */
    public static PendingIntent m85967a(Context context, String str, C24374ib c24374ib, byte[] bArr, int i, int i2) {
        Map<String, String> mapM85268a = c24374ib.m85472a().m85268a();
        if (mapM85268a == null) {
            return null;
        }
        boolean zM85993a = m85993a(context, c24374ib, str);
        if (zM85993a) {
            return m85966a(context, c24374ib, str, bArr, i, i2, zM85993a);
        }
        Intent intentM85969a = m85969a(context, str, mapM85268a, i2);
        if (intentM85969a != null) {
            return PendingIntent.getActivity(context, 0, intentM85969a, AMapEngineUtils.HALF_MAX_P20_WIDTH);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static ComponentName m85968a(String str) {
        return new ComponentName(str, "com.xiaomi.mipush.sdk.NotificationClickedActivity");
    }

    /* JADX INFO: renamed from: a */
    public static Intent m85969a(Context context, String str, Map<String, String> map, int i) {
        if (m86008b(map)) {
            return m85970a(context, str, map, String.format("cust_btn_%s_ne", Integer.valueOf(i)), String.format("cust_btn_%s_iu", Integer.valueOf(i)), String.format("cust_btn_%s_ic", Integer.valueOf(i)), String.format("cust_btn_%s_wu", Integer.valueOf(i)));
        }
        if (i == 1) {
            return m85970a(context, str, map, "notification_style_button_left_notify_effect", "notification_style_button_left_intent_uri", "notification_style_button_left_intent_class", "notification_style_button_left_web_uri");
        }
        if (i == 2) {
            return m85970a(context, str, map, "notification_style_button_mid_notify_effect", "notification_style_button_mid_intent_uri", "notification_style_button_mid_intent_class", "notification_style_button_mid_web_uri");
        }
        if (i == 3) {
            return m85970a(context, str, map, "notification_style_button_right_notify_effect", "notification_style_button_right_intent_uri", "notification_style_button_right_intent_class", "notification_style_button_right_web_uri");
        }
        if (i != 4) {
            return null;
        }
        return m85970a(context, str, map, "notification_colorful_button_notify_effect", "notification_colorful_button_intent_uri", "notification_colorful_button_intent_class", "notification_colorful_button_web_uri");
    }

    /* JADX INFO: renamed from: a */
    public static Intent m85970a(Context context, String str, Map<String, String> map, String str2, String str3, String str4, String str5) {
        Intent launchIntentForPackage;
        Intent intent;
        StringBuilder sb;
        String message;
        String str6 = map.get(str2);
        if (TextUtils.isEmpty(str6)) {
            return null;
        }
        if (AbstractC24467ba.f77996a.equals(str6)) {
            try {
                launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
            } catch (Exception e) {
                AbstractC24090b.m83718d("Cause: " + e.getMessage());
                launchIntentForPackage = null;
            }
        } else if (AbstractC24467ba.f77997b.equals(str6)) {
            if (map.containsKey(str3)) {
                String str7 = map.get(str3);
                if (str7 != null) {
                    try {
                        intent = Intent.parseUri(str7, 1);
                        try {
                            intent.setPackage(str);
                        } catch (URISyntaxException e2) {
                            e = e2;
                            sb = new StringBuilder();
                            sb.append("Cause: ");
                            message = e.getMessage();
                            sb.append(message);
                            AbstractC24090b.m83718d(sb.toString());
                        }
                    } catch (URISyntaxException e3) {
                        e = e3;
                        intent = null;
                    }
                    launchIntentForPackage = intent;
                }
            } else if (map.containsKey(str4)) {
                String str8 = map.get(str4);
                Intent intent2 = new Intent();
                intent2.setComponent(new ComponentName(str, str8));
                launchIntentForPackage = intent2;
            }
            launchIntentForPackage = null;
        } else {
            if (AbstractC24467ba.f77998c.equals(str6)) {
                String str9 = map.get(str5);
                if (!TextUtils.isEmpty(str9)) {
                    String strTrim = str9.trim();
                    if (!strTrim.startsWith("http://") && !strTrim.startsWith("https://")) {
                        strTrim = "http://" + strTrim;
                    }
                    try {
                        String protocol = new URL(strTrim).getProtocol();
                        if (!"http".equals(protocol)) {
                            if ("https".equals(protocol)) {
                            }
                        }
                        intent = new Intent("android.intent.action.VIEW");
                    } catch (MalformedURLException e4) {
                        e = e4;
                        intent = null;
                    }
                    try {
                        intent.setData(Uri.parse(strTrim));
                        C24456aq.m86093a(context, intent);
                    } catch (MalformedURLException e5) {
                        e = e5;
                        sb = new StringBuilder();
                        sb.append("Cause: ");
                        message = e.getMessage();
                        sb.append(message);
                        AbstractC24090b.m83718d(sb.toString());
                    }
                    launchIntentForPackage = intent;
                }
            }
            launchIntentForPackage = null;
        }
        if (launchIntentForPackage != null) {
            launchIntentForPackage.addFlags(268435456);
            try {
                if (context.getPackageManager().resolveActivity(launchIntentForPackage, 65536) != null) {
                    return launchIntentForPackage;
                }
            } catch (Exception e6) {
                AbstractC24090b.m83718d("Cause: " + e6.getMessage());
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static Bitmap m85971a(Context context, int i) {
        return m85973a(context.getResources().getDrawable(i));
    }

    /* JADX INFO: renamed from: a */
    public static Bitmap m85972a(Context context, String str, boolean z) {
        Bitmap bitmap;
        Future futureSubmit = f77886a.submit(new a(str, context, z));
        try {
            try {
                bitmap = (Bitmap) futureSubmit.get(180L, TimeUnit.SECONDS);
                if (bitmap == null) {
                }
            } finally {
                futureSubmit.cancel(true);
            }
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            AbstractC24090b.m83713a(e);
            futureSubmit.cancel(true);
            bitmap = null;
        }
        return bitmap;
    }

    /* JADX INFO: renamed from: a */
    public static Bitmap m85973a(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        if (intrinsicWidth <= 0) {
            intrinsicWidth = 1;
        }
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight > 0 ? intrinsicHeight : 1, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: a */
    public static RemoteViews m85974a(Context context, C24374ib c24374ib, byte[] bArr) {
        C24364hs c24364hsM85472a = c24374ib.m85472a();
        String strM85981a = m85981a(c24374ib);
        if (c24364hsM85472a != null && c24364hsM85472a.m85268a() != null) {
            Map<String, String> mapM85268a = c24364hsM85472a.m85268a();
            String str = mapM85268a.get("layout_name");
            String str2 = mapM85268a.get("layout_value");
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                try {
                    Resources resourcesForApplication = context.getPackageManager().getResourcesForApplication(strM85981a);
                    int identifier = resourcesForApplication.getIdentifier(str, DinamicConstant.DEFAULT_TEMPLATE_TYPE, strM85981a);
                    if (identifier == 0) {
                        return null;
                    }
                    RemoteViews remoteViews = new RemoteViews(strM85981a, identifier);
                    try {
                        JSONObject jSONObject = new JSONObject(str2);
                        if (jSONObject.has("text")) {
                            JSONObject jSONObject2 = jSONObject.getJSONObject("text");
                            Iterator<String> itKeys = jSONObject2.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                String string = jSONObject2.getString(next);
                                int identifier2 = resourcesForApplication.getIdentifier(next, "id", strM85981a);
                                if (identifier2 > 0) {
                                    remoteViews.setTextViewText(identifier2, string);
                                }
                            }
                        }
                        if (jSONObject.has("image")) {
                            JSONObject jSONObject3 = jSONObject.getJSONObject("image");
                            Iterator<String> itKeys2 = jSONObject3.keys();
                            while (itKeys2.hasNext()) {
                                String next2 = itKeys2.next();
                                String string2 = jSONObject3.getString(next2);
                                int identifier3 = resourcesForApplication.getIdentifier(next2, "id", strM85981a);
                                int identifier4 = resourcesForApplication.getIdentifier(string2, "drawable", strM85981a);
                                if (identifier3 > 0) {
                                    remoteViews.setImageViewResource(identifier3, identifier4);
                                }
                            }
                        }
                        if (jSONObject.has("time")) {
                            JSONObject jSONObject4 = jSONObject.getJSONObject("time");
                            Iterator<String> itKeys3 = jSONObject4.keys();
                            while (itKeys3.hasNext()) {
                                String next3 = itKeys3.next();
                                String string3 = jSONObject4.getString(next3);
                                if (string3.length() == 0) {
                                    string3 = "yy-MM-dd hh:mm";
                                }
                                int identifier5 = resourcesForApplication.getIdentifier(next3, "id", strM85981a);
                                if (identifier5 > 0) {
                                    remoteViews.setTextViewText(identifier5, new SimpleDateFormat(string3).format(new Date(System.currentTimeMillis())));
                                }
                            }
                        }
                        return remoteViews;
                    } catch (JSONException e) {
                        AbstractC24090b.m83713a(e);
                        return null;
                    }
                } catch (PackageManager.NameNotFoundException e2) {
                    AbstractC24090b.m83713a(e2);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static C24173aj.a m85975a(Context context, String str, int i, String str2, Notification notification) {
        return new C24446af(i, str2, context, str, notification);
    }

    @TargetApi(16)
    /* JADX INFO: renamed from: a */
    public static NotificationBuilderC24280en m85976a(Context context, C24374ib c24374ib, byte[] bArr, String str, int i) {
        PendingIntent pendingIntentM85967a;
        String strM85981a = m85981a(c24374ib);
        Map<String, String> mapM85268a = c24374ib.m85472a().m85268a();
        String str2 = mapM85268a.get("notification_style_type");
        C24414l.m85851a(context);
        if ("2".equals(str2)) {
            NotificationBuilderC24280en notificationBuilderC24280en = new NotificationBuilderC24280en(context);
            Bitmap bitmapM85972a = TextUtils.isEmpty(mapM85268a.get("notification_bigPic_uri")) ? null : m85972a(context, mapM85268a.get("notification_bigPic_uri"), false);
            if (bitmapM85972a == null) {
                AbstractC24090b.m83710a("can not get big picture.");
                return notificationBuilderC24280en;
            }
            Notification.BigPictureStyle bigPictureStyle = new Notification.BigPictureStyle(notificationBuilderC24280en);
            bigPictureStyle.bigPicture(bitmapM85972a);
            bigPictureStyle.setSummaryText(str);
            bigPictureStyle.bigLargeIcon((Bitmap) null);
            notificationBuilderC24280en.setStyle(bigPictureStyle);
            return notificationBuilderC24280en;
        }
        if ("1".equals(str2)) {
            NotificationBuilderC24280en notificationBuilderC24280en2 = new NotificationBuilderC24280en(context);
            notificationBuilderC24280en2.setStyle(new Notification.BigTextStyle().bigText(str));
            return notificationBuilderC24280en2;
        }
        if ("4".equals(str2) && C24414l.m85851a(context)) {
            NotificationBuilderC24279em notificationBuilderC24279em = new NotificationBuilderC24279em(context, strM85981a);
            if (!TextUtils.isEmpty(mapM85268a.get("notification_banner_image_uri"))) {
                notificationBuilderC24279em.setLargeIcon(m85972a(context, mapM85268a.get("notification_banner_image_uri"), false));
            }
            if (!TextUtils.isEmpty(mapM85268a.get("notification_banner_icon_uri"))) {
                notificationBuilderC24279em.m84728b(m85972a(context, mapM85268a.get("notification_banner_icon_uri"), false));
            }
            notificationBuilderC24279em.m84745a(mapM85268a);
            return notificationBuilderC24279em;
        }
        if (!"3".equals(str2) || !C24414l.m85851a(context)) {
            return new NotificationBuilderC24280en(context);
        }
        NotificationBuilderC24281eo notificationBuilderC24281eo = new NotificationBuilderC24281eo(context, i, strM85981a);
        if (!TextUtils.isEmpty(mapM85268a.get("notification_colorful_button_text")) && (pendingIntentM85967a = m85967a(context, strM85981a, c24374ib, bArr, i, 4)) != null) {
            notificationBuilderC24281eo.m84736a(mapM85268a.get("notification_colorful_button_text"), pendingIntentM85967a).m84737a(mapM85268a.get("notification_colorful_button_bg_color"));
        }
        if (!TextUtils.isEmpty(mapM85268a.get("notification_colorful_bg_color"))) {
            notificationBuilderC24281eo.m84739b(mapM85268a.get("notification_colorful_bg_color"));
        } else if (!TextUtils.isEmpty(mapM85268a.get("notification_colorful_bg_image_uri"))) {
            notificationBuilderC24281eo.setLargeIcon(m85972a(context, mapM85268a.get("notification_colorful_bg_image_uri"), false));
        }
        notificationBuilderC24281eo.m84745a(mapM85268a);
        return notificationBuilderC24281eo;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0126 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x025b  */
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static b m85977a(Context context, C24374ib c24374ib, byte[] bArr, RemoteViews remoteViews, PendingIntent pendingIntent, int i) throws Throwable {
        NotificationBuilderC24280en notificationBuilderC24280en;
        StringBuilder sb;
        String strM85983a;
        String strM85983a2;
        String strM85983a3;
        boolean z;
        Bitmap bitmapM85972a;
        boolean z2;
        String strM86039a;
        boolean z3;
        long jCurrentTimeMillis;
        boolean z4;
        b bVar;
        int iM85959a;
        String str;
        String str2;
        String str3;
        Notification notification;
        Object objM84164a;
        Bundle bundle;
        String str4;
        String str5;
        String strM86027a;
        String str6;
        Bitmap bitmapM86054a;
        b bVar2 = new b();
        C24364hs c24364hsM85472a = c24374ib.m85472a();
        String strM85981a = m85981a(c24374ib);
        Map<String, String> mapM85268a = c24364hsM85472a.m85268a();
        String[] strArrM85999a = m85999a(context, c24364hsM85472a);
        if (remoteViews != null) {
            notificationBuilderC24280en = new NotificationBuilderC24280en(context);
            notificationBuilderC24280en.setCustomContentView(remoteViews);
        } else {
            notificationBuilderC24280en = (mapM85268a == null || !mapM85268a.containsKey("notification_style_type")) ? new NotificationBuilderC24280en(context) : m85976a(context, c24374ib, bArr, strArrM85999a[1], i);
        }
        NotificationBuilderC24280en notificationBuilderC24280en2 = notificationBuilderC24280en;
        m85992a(notificationBuilderC24280en2, context, c24374ib.m85487b(), c24374ib, bArr, i);
        notificationBuilderC24280en2.setContentTitle(strArrM85999a[0]);
        notificationBuilderC24280en2.setContentText(strArrM85999a[1]);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        notificationBuilderC24280en2.setWhen(jCurrentTimeMillis2);
        String strM85983a4 = m85983a(mapM85268a, "notification_show_when");
        if (TextUtils.isEmpty(strM85983a4)) {
            notificationBuilderC24280en2.setShowWhen(true);
        } else {
            notificationBuilderC24280en2.setShowWhen(Boolean.parseBoolean(strM85983a4));
        }
        notificationBuilderC24280en2.setContentIntent(pendingIntent);
        int iM85960a = m85960a(context, strM85981a, "mipush_notification");
        int iM85960a2 = m85960a(context, strM85981a, "mipush_small_notification");
        if (iM85960a <= 0 || iM85960a2 <= 0) {
            notificationBuilderC24280en2.setSmallIcon(Icon.createWithResource(strM85981a, C24456aq.m86087a(context, strM85981a)));
        } else {
            notificationBuilderC24280en2.setLargeIcon(m85971a(context, iM85960a));
            notificationBuilderC24280en2.setSmallIcon(iM85960a2);
        }
        Bitmap bitmapM85972a2 = mapM85268a == null ? null : m85972a(context, mapM85268a.get("notification_small_icon_uri"), true);
        if (bitmapM85972a2 != null) {
            Object objM84167a = C24199bi.m84167a("android.graphics.drawable.Icon", "createWithBitmap", bitmapM85972a2);
            if (objM84167a != null) {
                C24199bi.m84165a((Object) notificationBuilderC24280en2, "setSmallIcon", objM84167a);
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("miui.isGrayscaleIcon", true);
                notificationBuilderC24280en2.addExtras(bundle2);
                strM85983a2 = m85983a(mapM85268a, "notification_small_icon_color");
                if (!TextUtils.isEmpty(strM85983a2)) {
                    try {
                        C24199bi.m84165a((Object) notificationBuilderC24280en2, "setColor", Integer.valueOf(Color.parseColor(strM85983a2)));
                    } catch (Exception e) {
                        AbstractC24090b.m83718d("fail to set color. " + e);
                    }
                }
                strM85983a3 = m85983a(mapM85268a, "__dynamic_icon_uri");
                boolean z5 = (Boolean.parseBoolean(m85983a(mapM85268a, "__adiom")) && C24414l.m85850a()) ? false : true;
                if (TextUtils.isEmpty(strM85983a3) && z5) {
                    if (strM85983a3.startsWith("http")) {
                        C24454ao.b bVarM86056a = C24454ao.m86056a(context, strM85983a3, true);
                        if (bVarM86056a != null) {
                            bitmapM86054a = bVarM86056a.f77918a;
                            bVar2.f77890a = bVarM86056a.f77917a;
                        } else {
                            bitmapM86054a = null;
                        }
                    } else {
                        bitmapM86054a = C24454ao.m86054a(context, strM85983a3);
                    }
                    if (bitmapM86054a != null) {
                        notificationBuilderC24280en2.setLargeIcon(bitmapM86054a);
                        z = true;
                    }
                } else {
                    z = false;
                }
                bitmapM85972a = mapM85268a != null ? null : m85972a(context, mapM85268a.get("notification_large_icon_uri"), true);
                if (bitmapM85972a != null) {
                    notificationBuilderC24280en2.setLargeIcon(bitmapM85972a);
                }
                if (mapM85268a == null) {
                    String strM85981a2 = mapM85268a.get("notification_group");
                    z2 = Boolean.parseBoolean(mapM85268a.get("notification_is_summary"));
                    boolean z6 = Boolean.parseBoolean(mapM85268a.get("notification_group_disable_default"));
                    if (TextUtils.isEmpty(strM85981a2) && (C24414l.m85850a() || !z6)) {
                        strM85981a2 = m85981a(c24374ib);
                    }
                    C24199bi.m84165a((Object) notificationBuilderC24280en2, "setGroupSummary", Boolean.valueOf(z2));
                    String str7 = mapM85268a.get("notification_style_type");
                    if ("com.xiaomi.xmsf".equals(context.getPackageName()) && ("4".equals(str7) || "3".equals(str7))) {
                        strM86039a = m85981a(c24374ib) + "_custom_" + jCurrentTimeMillis2;
                        z3 = true;
                        notificationBuilderC24280en2.setAutoCancel(true);
                        jCurrentTimeMillis = System.currentTimeMillis();
                        if (mapM85268a != null && mapM85268a.containsKey(RemoteMessageConst.Notification.TICKER)) {
                            notificationBuilderC24280en2.setTicker(mapM85268a.get(RemoteMessageConst.Notification.TICKER));
                        }
                        if (jCurrentTimeMillis - f77884a > 10000) {
                            f77884a = jCurrentTimeMillis;
                            iM85959a = c24364hsM85472a.f77256a;
                            if (m86006b(context, strM85981a)) {
                                iM85959a = m85959a(context, strM85981a);
                            }
                            notificationBuilderC24280en2.setDefaults(iM85959a);
                            if (mapM85268a == null || (iM85959a & 1) == 0) {
                                z4 = z;
                                bVar = bVar2;
                            } else {
                                String str8 = mapM85268a.get("sound_uri");
                                if (!TextUtils.isEmpty(str8)) {
                                    bVar = bVar2;
                                    StringBuilder sb2 = new StringBuilder();
                                    z4 = z;
                                    sb2.append("android.resource://");
                                    sb2.append(strM85981a);
                                    if (str8.startsWith(sb2.toString())) {
                                        notificationBuilderC24280en2.setDefaults(iM85959a ^ 1);
                                        notificationBuilderC24280en2.setSound(Uri.parse(str8));
                                    }
                                }
                            }
                        } else {
                            z4 = z;
                            bVar = bVar2;
                            iM85959a = -100;
                        }
                        if (mapM85268a != null) {
                            C24455ap c24455apM86062a = C24455ap.m86062a(context, strM85981a);
                            if (m85962a(mapM85268a) > 0) {
                                str4 = "com.xiaomi.xmsf";
                                str5 = "0";
                                C24199bi.m84165a((Object) notificationBuilderC24280en2, "setTimeoutAfter", Long.valueOf(r8 * 1000));
                            } else {
                                str4 = "com.xiaomi.xmsf";
                                str5 = "0";
                            }
                            String str9 = mapM85268a.get("channel_id");
                            if (!TextUtils.isEmpty(str9) || context.getApplicationInfo().targetSdkVersion >= 26) {
                                String strM85980a = m85980a(context, strM85981a, mapM85268a);
                                int iM86000b = m86000b(mapM85268a);
                                int i2 = c24364hsM85472a.f77256a;
                                String str10 = mapM85268a.get("channel_description");
                                String str11 = mapM85268a.get("sound_uri");
                                if (iM86000b >= 4 && C24414l.m85851a(context) && m86010c(mapM85268a)) {
                                    int iM86013e = m86013e(mapM85268a);
                                    if (iM86013e == 0) {
                                        AbstractC24090b.m83718d("meet prd of top notification is zero.");
                                        strM86027a = C24451al.m86026a(c24455apM86062a);
                                        str3 = strM85981a;
                                        str = str4;
                                        if (strM86027a == null) {
                                            strM86027a = C24451al.m86027a(c24455apM86062a, str9, strM85980a, str10, i2, iM86000b, str11);
                                        }
                                        C24199bi.m84165a((Object) notificationBuilderC24280en2, "setChannelId", strM86027a);
                                        if (iM85959a == -100) {
                                            C24456aq.m86095a(notificationBuilderC24280en2, z2);
                                        }
                                        if (!"pulldown".equals(C24456aq.m86091a(c24364hsM85472a.m85268a()))) {
                                            str2 = str5;
                                            if (Objects.equals(mapM85268a.get("pull_down_pop_type"), str2)) {
                                                C24456aq.m86095a(notificationBuilderC24280en2, z2);
                                            }
                                        }
                                        str6 = mapM85268a.get("background_color");
                                        if (!TextUtils.isEmpty(str6)) {
                                            try {
                                                int i3 = Integer.parseInt(str6);
                                                notificationBuilderC24280en2.setOngoing(true);
                                                notificationBuilderC24280en2.setColor(i3);
                                                C24199bi.m84165a((Object) notificationBuilderC24280en2, "setColorized", Boolean.TRUE);
                                            } catch (Exception e2) {
                                                AbstractC24090b.m83713a(e2);
                                            }
                                        }
                                    } else {
                                        notificationBuilderC24280en2.setPriority(2);
                                        int iM86011d = m86011d(mapM85268a);
                                        str = str4;
                                        Bundle bundle3 = new Bundle();
                                        str3 = strM85981a;
                                        bundle3.putLong("mipush_org_when", jCurrentTimeMillis2);
                                        bundle3.putBoolean("mipush_n_top_flag", true);
                                        if (iM86011d > 0 && iM86011d <= iM86013e) {
                                            bundle3.putInt("mipush_n_top_fre", iM86011d);
                                        }
                                        if (iM86013e > 0 && iM86011d <= iM86013e) {
                                            bundle3.putInt("mipush_n_top_prd", iM86013e);
                                        }
                                        notificationBuilderC24280en2.addExtras(bundle3);
                                    }
                                } else {
                                    str3 = strM85981a;
                                    str = str4;
                                }
                                strM86027a = null;
                                if (strM86027a == null) {
                                }
                                C24199bi.m84165a((Object) notificationBuilderC24280en2, "setChannelId", strM86027a);
                                if (iM85959a == -100) {
                                }
                                if (!"pulldown".equals(C24456aq.m86091a(c24364hsM85472a.m85268a()))) {
                                }
                                str6 = mapM85268a.get("background_color");
                                if (!TextUtils.isEmpty(str6)) {
                                }
                            } else {
                                str3 = strM85981a;
                                str = str4;
                            }
                            str2 = str5;
                            str6 = mapM85268a.get("background_color");
                            if (!TextUtils.isEmpty(str6)) {
                            }
                        } else {
                            str = "com.xiaomi.xmsf";
                            str2 = "0";
                            str3 = strM85981a;
                        }
                        if (strM86039a != null) {
                            if (!z3) {
                                strM86039a = C24452am.m86036a().m86039a(context, notificationBuilderC24280en2, strM86039a);
                            }
                            C24199bi.m84165a((Object) notificationBuilderC24280en2, "setGroup", strM86039a);
                        }
                        if (C24414l.m85859c() && str.equals(context.getPackageName())) {
                            C24199bi.m84167a("miui.util.NotificationHelper", "setTargetPkg", context, notificationBuilderC24280en2, m85981a(c24374ib));
                        }
                        notification = notificationBuilderC24280en2.getNotification();
                        if (z4 && C24414l.m85850a()) {
                            m85963a(notification);
                        }
                        if (mapM85268a != null && (objM84164a = C24199bi.m84164a(notification, "extraNotification")) != null) {
                            bundle = notification.extras;
                            if (bundle == null) {
                                bundle = new Bundle();
                            }
                            if (!TextUtils.isEmpty(mapM85268a.get("enable_keyguard"))) {
                                C24199bi.m84165a(objM84164a, "setEnableKeyguard", Boolean.valueOf(Boolean.parseBoolean(mapM85268a.get("enable_keyguard"))));
                                bundle.putBoolean("miui.enableKeyguard", Boolean.parseBoolean(mapM85268a.get("enable_keyguard")));
                            }
                            if (!TextUtils.isEmpty(mapM85268a.get("enable_float"))) {
                                C24199bi.m84165a(objM84164a, "setEnableFloat", Boolean.valueOf(Boolean.parseBoolean(mapM85268a.get("enable_float"))));
                                bundle.putBoolean("miui.enableFloat", Boolean.parseBoolean(mapM85268a.get("enable_float")));
                            }
                            if (!TextUtils.isEmpty(mapM85268a.get("float_small_win")) && str2.equals(mapM85268a.get("float_small_win")) && C24318g.m84974d(context, str3)) {
                                bundle.putBoolean("miui.enableFloat", false);
                            }
                            notification.extras = bundle;
                        }
                        b bVar3 = bVar;
                        bVar3.f77891a = notification;
                        return bVar3;
                    }
                    strM86039a = strM85981a2;
                } else {
                    z2 = false;
                    strM86039a = null;
                }
                z3 = false;
                notificationBuilderC24280en2.setAutoCancel(true);
                jCurrentTimeMillis = System.currentTimeMillis();
                if (mapM85268a != null) {
                    notificationBuilderC24280en2.setTicker(mapM85268a.get(RemoteMessageConst.Notification.TICKER));
                }
                if (jCurrentTimeMillis - f77884a > 10000) {
                }
                if (mapM85268a != null) {
                }
                if (strM86039a != null) {
                }
                if (C24414l.m85859c()) {
                    C24199bi.m84167a("miui.util.NotificationHelper", "setTargetPkg", context, notificationBuilderC24280en2, m85981a(c24374ib));
                }
                notification = notificationBuilderC24280en2.getNotification();
                if (z4) {
                    m85963a(notification);
                }
                if (mapM85268a != null) {
                    bundle = notification.extras;
                    if (bundle == null) {
                    }
                    if (!TextUtils.isEmpty(mapM85268a.get("enable_keyguard"))) {
                    }
                    if (!TextUtils.isEmpty(mapM85268a.get("enable_float"))) {
                    }
                    if (!TextUtils.isEmpty(mapM85268a.get("float_small_win"))) {
                        bundle.putBoolean("miui.enableFloat", false);
                    }
                    notification.extras = bundle;
                }
                b bVar32 = bVar;
                bVar32.f77891a = notification;
                return bVar32;
            }
            sb = new StringBuilder();
            sb.append("failed te get small icon with url:");
            strM85983a = mapM85268a.get("notification_small_icon_uri");
        } else {
            sb = new StringBuilder();
            sb.append("failed to get small icon url:");
            strM85983a = m85983a(mapM85268a, "notification_small_icon_uri");
        }
        sb.append(strM85983a);
        AbstractC24090b.m83710a(sb.toString());
        strM85983a2 = m85983a(mapM85268a, "notification_small_icon_color");
        if (!TextUtils.isEmpty(strM85983a2)) {
        }
        strM85983a3 = m85983a(mapM85268a, "__dynamic_icon_uri");
        if (Boolean.parseBoolean(m85983a(mapM85268a, "__adiom"))) {
        }
        if (TextUtils.isEmpty(strM85983a3)) {
            z = false;
        }
        if (mapM85268a != null) {
        }
        if (bitmapM85972a != null) {
        }
        if (mapM85268a == null) {
        }
        z3 = false;
        notificationBuilderC24280en2.setAutoCancel(true);
        jCurrentTimeMillis = System.currentTimeMillis();
        if (mapM85268a != null) {
        }
        if (jCurrentTimeMillis - f77884a > 10000) {
        }
        if (mapM85268a != null) {
        }
        if (strM86039a != null) {
        }
        if (C24414l.m85859c()) {
        }
        notification = notificationBuilderC24280en2.getNotification();
        if (z4) {
        }
        if (mapM85268a != null) {
        }
        b bVar322 = bVar;
        bVar322.f77891a = notification;
        return bVar322;
    }

    /* JADX INFO: renamed from: a */
    public static c m85978a(Context context, C24374ib c24374ib, byte[] bArr) {
        int iM85282c;
        Map<String, String> mapM85268a;
        String str;
        c cVar = new c();
        C24318g.a aVarM84963a = C24318g.m84963a(context, m85981a(c24374ib), true);
        C24364hs c24364hsM85472a = c24374ib.m85472a();
        if (c24364hsM85472a != null) {
            iM85282c = c24364hsM85472a.m85282c();
            mapM85268a = c24364hsM85472a.m85268a();
        } else {
            iM85282c = 0;
            mapM85268a = null;
        }
        int iHashCode = ((m85981a(c24374ib).hashCode() / 10) * 10) + iM85282c;
        if (C24414l.m85851a(context) && aVarM84963a == C24318g.a.NOT_ALLOWED) {
            if (c24364hsM85472a != null) {
                C24278el.m84713a(context.getApplicationContext()).m84720a(c24374ib.m85487b(), m86002b(c24374ib), c24364hsM85472a.m85267a(), "10:" + m85981a(c24374ib));
            }
            str = "Do not notify because user block " + m85981a(c24374ib) + "‘s notification";
        } else {
            C24414l.m85851a(context);
            RemoteViews remoteViewsM85974a = m85974a(context, c24374ib, bArr);
            PendingIntent pendingIntentM85965a = m85965a(context, c24374ib, c24374ib.m85487b(), bArr, iHashCode);
            if (pendingIntentM85965a != null) {
                b bVarM85977a = m85977a(context, c24374ib, bArr, remoteViewsM85974a, pendingIntentM85965a, iHashCode);
                cVar.f77892a = bVarM85977a.f77890a;
                cVar.f77893a = m85981a(c24374ib);
                Notification notification = bVarM85977a.f77891a;
                if (C24414l.m85850a()) {
                    if (!TextUtils.isEmpty(c24364hsM85472a.m85267a())) {
                        notification.extras.putString("message_id", c24364hsM85472a.m85267a());
                    }
                    notification.extras.putString("local_paid", c24374ib.m85479a());
                    C24456aq.m86094a(mapM85268a, notification.extras, "msg_busi_type");
                    C24456aq.m86094a(mapM85268a, notification.extras, "disable_notification_flags");
                    String str2 = c24364hsM85472a.m85278b() == null ? null : c24364hsM85472a.m85278b().get("score_info");
                    if (!TextUtils.isEmpty(str2)) {
                        notification.extras.putString("score_info", str2);
                    }
                    notification.extras.putString("pushUid", m85983a(c24364hsM85472a.f77260a, "n_stats_expose"));
                    notification.extras.putString("eventMessageType", String.valueOf(m86009c(c24374ib) ? 1000 : m85996a(c24374ib) ? 3000 : -1));
                    notification.extras.putString(HiAnalyticsConstant.BI_KEY_TARGET_PACKAGE, m85981a(c24374ib));
                }
                String str3 = c24364hsM85472a.m85268a() != null ? c24364hsM85472a.m85268a().get("message_count") : null;
                if (C24414l.m85850a() && str3 != null) {
                    try {
                        m85984a(notification, Integer.parseInt(str3));
                    } catch (NumberFormatException e) {
                        C24278el.m84713a(context.getApplicationContext()).m84721b(c24374ib.m85487b(), m86002b(c24374ib), c24364hsM85472a.m85267a(), "8");
                        AbstractC24090b.m83718d("fail to set message count. " + e);
                    }
                }
                if (!C24414l.m85859c() && C24414l.m85851a(context)) {
                    m85964a(notification, m85981a(c24374ib));
                }
                String strM85981a = m85981a(c24374ib);
                C24455ap c24455apM86062a = C24455ap.m86062a(context, strM85981a);
                C24414l.m85851a(context);
                C24414l.m85851a(context);
                c24455apM86062a.m86077a(iHashCode, notification);
                if (C24414l.m85850a() && C24414l.m85851a(context)) {
                    C24452am.m86036a().m86041a(context, iHashCode, notification);
                    if (notification != null && notification.extras.getBoolean("mipush_n_top_flag", false)) {
                        m86005b(context, strM85981a, iHashCode, c24364hsM85472a.m85267a(), notification);
                    }
                }
                if (m85996a(c24374ib)) {
                    C24278el.m84713a(context.getApplicationContext()).m84719a(c24374ib.m85487b(), m86002b(c24374ib), c24364hsM85472a.m85267a(), 3002, null);
                }
                if (m86009c(c24374ib)) {
                    C24278el.m84713a(context.getApplicationContext()).m84719a(c24374ib.m85487b(), m86002b(c24374ib), c24364hsM85472a.m85267a(), 1002, null);
                }
                Pair<Integer, C24374ib> pair = new Pair<>(Integer.valueOf(iHashCode), c24374ib);
                LinkedList<Pair<Integer, C24374ib>> linkedList = f77885a;
                synchronized (linkedList) {
                    try {
                        linkedList.add(pair);
                        if (linkedList.size() > 100) {
                            linkedList.remove();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return cVar;
            }
            if (c24364hsM85472a != null) {
                C24278el.m84713a(context.getApplicationContext()).m84720a(c24374ib.m85487b(), m86002b(c24374ib), c24364hsM85472a.m85267a(), AgooConstants.ACK_BODY_NULL);
            }
            str = "The click PendingIntent is null. ";
        }
        AbstractC24090b.m83710a(str);
        return cVar;
    }

    /* JADX INFO: renamed from: a */
    public static String m85980a(Context context, String str, Map<String, String> map) {
        return (map == null || TextUtils.isEmpty(map.get("channel_name"))) ? C24318g.m84971b(context, str) : map.get("channel_name");
    }

    /* JADX INFO: renamed from: a */
    public static String m85981a(C24374ib c24374ib) {
        C24364hs c24364hsM85472a;
        if ("com.xiaomi.xmsf".equals(c24374ib.f77431b) && (c24364hsM85472a = c24374ib.m85472a()) != null && c24364hsM85472a.m85268a() != null) {
            String str = c24364hsM85472a.m85268a().get("miui_package_name");
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return c24374ib.f77431b;
    }

    /* JADX INFO: renamed from: a */
    public static String m85982a(Map<String, String> map, int i) {
        String str = i == 0 ? "notify_effect" : m86008b(map) ? String.format("cust_btn_%s_ne", Integer.valueOf(i)) : i == 1 ? "notification_style_button_left_notify_effect" : i == 2 ? "notification_style_button_mid_notify_effect" : i == 3 ? "notification_style_button_right_notify_effect" : i == 4 ? "notification_colorful_button_notify_effect" : null;
        if (map == null || str == null) {
            return null;
        }
        return map.get(str);
    }

    /* JADX INFO: renamed from: a */
    public static String m85983a(Map<String, String> map, String str) {
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static void m85984a(Notification notification, int i) {
        Object objM84164a = C24199bi.m84164a(notification, "extraNotification");
        if (objM84164a != null) {
            C24199bi.m84165a(objM84164a, "setMessageCount", Integer.valueOf(i));
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m85985a(Context context, Intent intent, C24374ib c24374ib, C24364hs c24364hs) {
        if (c24374ib == null || c24364hs == null) {
            return;
        }
        String strM85983a = m85983a(c24364hs.m85268a(), "notify_effect");
        if (TextUtils.isEmpty(strM85983a)) {
            return;
        }
        if (AbstractC24467ba.f77996a.equals(strM85983a) || AbstractC24467ba.f77997b.equals(strM85983a) || AbstractC24467ba.f77998c.equals(strM85983a)) {
            intent.putExtra("local_paid", c24374ib.f77427a);
            if (!TextUtils.isEmpty(c24374ib.f77431b)) {
                intent.putExtra(HiAnalyticsConstant.BI_KEY_TARGET_PACKAGE, c24374ib.f77431b);
            }
            intent.putExtra("job_key", m85983a(c24364hs.m85268a(), "jobkey"));
            intent.putExtra("target_component", m85961a(context, c24374ib.f77431b, c24364hs.m85268a()));
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m85986a(Context context, String str) {
        m85987a(context, str, -1);
    }

    /* JADX INFO: renamed from: a */
    public static void m85987a(Context context, String str, int i) {
        int iHashCode;
        if (context == null || TextUtils.isEmpty(str) || i < -1) {
            return;
        }
        C24455ap c24455apM86062a = C24455ap.m86062a(context, str);
        List<StatusBarNotification> listM86084b = c24455apM86062a.m86084b();
        if (C24527u.m86362a(listM86084b)) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        boolean z = false;
        if (i == -1) {
            z = true;
            iHashCode = 0;
        } else {
            iHashCode = ((str.hashCode() / 10) * 10) + i;
        }
        Iterator<StatusBarNotification> it = listM86084b.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            StatusBarNotification next = it.next();
            if (!TextUtils.isEmpty(String.valueOf(next.getId()))) {
                int id = next.getId();
                if (z) {
                    linkedList.add(next);
                    c24455apM86062a.m86076a(id);
                } else if (iHashCode == id) {
                    linkedList.add(next);
                    c24455apM86062a.m86076a(id);
                    break;
                }
            }
        }
        m85990a(context, (LinkedList<? extends Object>) linkedList);
    }

    /* JADX INFO: renamed from: a */
    public static void m85989a(Context context, String str, String str2, String str3) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        C24455ap c24455apM86062a = C24455ap.m86062a(context, str);
        List<StatusBarNotification> listM86084b = c24455apM86062a.m86084b();
        if (C24527u.m86362a(listM86084b)) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        for (StatusBarNotification statusBarNotification : listM86084b) {
            Notification notification = statusBarNotification.getNotification();
            if (notification != null && !TextUtils.isEmpty(String.valueOf(statusBarNotification.getId()))) {
                int id = statusBarNotification.getId();
                String strM86090a = C24456aq.m86090a(notification);
                String strM86097b = C24456aq.m86097b(notification);
                if (!TextUtils.isEmpty(strM86090a) && !TextUtils.isEmpty(strM86097b) && m85997a(strM86090a, str2) && m85997a(strM86097b, str3)) {
                    linkedList.add(statusBarNotification);
                    c24455apM86062a.m86076a(id);
                }
            }
        }
        m85990a(context, (LinkedList<? extends Object>) linkedList);
    }

    /* JADX INFO: renamed from: a */
    public static void m85990a(Context context, LinkedList<? extends Object> linkedList) {
        if (linkedList == null || linkedList.size() <= 0) {
            return;
        }
        C24482bp.m86206a(context, "category_clear_notification", "clear_notification", linkedList.size(), "");
    }

    /* JADX INFO: renamed from: a */
    public static void m85991a(Intent intent) {
        try {
            Method declaredMethod = intent.getClass().getDeclaredMethod("addMiuiFlags", Integer.TYPE);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(intent, 2);
        } catch (Exception e) {
            AbstractC24090b.m83716b("insert flags error " + e);
        }
    }

    @TargetApi(16)
    /* JADX INFO: renamed from: a */
    public static void m85992a(NotificationBuilderC24280en notificationBuilderC24280en, Context context, String str, C24374ib c24374ib, byte[] bArr, int i) {
        PendingIntent pendingIntentM85967a;
        PendingIntent pendingIntentM85967a2;
        PendingIntent pendingIntentM85967a3;
        PendingIntent pendingIntentM85967a4;
        Map<String, String> mapM85268a = c24374ib.m85472a().m85268a();
        if (TextUtils.equals("3", mapM85268a.get("notification_style_type")) || TextUtils.equals("4", mapM85268a.get("notification_style_type"))) {
            return;
        }
        if (m86008b(mapM85268a)) {
            for (int i2 = 1; i2 <= 3; i2++) {
                String str2 = mapM85268a.get(String.format("cust_btn_%s_n", Integer.valueOf(i2)));
                if (!TextUtils.isEmpty(str2) && (pendingIntentM85967a4 = m85967a(context, str, c24374ib, bArr, i, i2)) != null) {
                    notificationBuilderC24280en.addAction(0, str2, pendingIntentM85967a4);
                }
            }
            return;
        }
        if (!TextUtils.isEmpty(mapM85268a.get("notification_style_button_left_name")) && (pendingIntentM85967a3 = m85967a(context, str, c24374ib, bArr, i, 1)) != null) {
            notificationBuilderC24280en.addAction(0, mapM85268a.get("notification_style_button_left_name"), pendingIntentM85967a3);
        }
        if (!TextUtils.isEmpty(mapM85268a.get("notification_style_button_mid_name")) && (pendingIntentM85967a2 = m85967a(context, str, c24374ib, bArr, i, 2)) != null) {
            notificationBuilderC24280en.addAction(0, mapM85268a.get("notification_style_button_mid_name"), pendingIntentM85967a2);
        }
        if (TextUtils.isEmpty(mapM85268a.get("notification_style_button_right_name")) || (pendingIntentM85967a = m85967a(context, str, c24374ib, bArr, i, 3)) == null) {
            return;
        }
        notificationBuilderC24280en.addAction(0, mapM85268a.get("notification_style_button_right_name"), pendingIntentM85967a);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m85993a(Context context, C24374ib c24374ib, String str) {
        if (c24374ib != null && c24374ib.m85472a() != null && c24374ib.m85472a().m85268a() != null && !TextUtils.isEmpty(str)) {
            return Boolean.parseBoolean(c24374ib.m85472a().m85268a().get("use_clicked_activity")) && C24505g.m86237a(context, m85968a(str));
        }
        AbstractC24090b.m83710a("should clicked activity params are null.");
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m85994a(Context context, String str) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.importance == 100 && Arrays.asList(runningAppProcessInfo.pkgList).contains(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m85995a(C24364hs c24364hs) {
        if (c24364hs == null) {
            return false;
        }
        String strM85267a = c24364hs.m85267a();
        return !TextUtils.isEmpty(strM85267a) && strM85267a.length() == 22 && "satuigmo".indexOf(strM85267a.charAt(0)) >= 0;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m85996a(C24374ib c24374ib) {
        C24364hs c24364hsM85472a = c24374ib.m85472a();
        return m85995a(c24364hsM85472a) && c24364hsM85472a.m85300l();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m85997a(String str, String str2) {
        return TextUtils.isEmpty(str) || str2.contains(str);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m85998a(Map<String, String> map) {
        if (map == null || !map.containsKey("notify_foreground")) {
            return true;
        }
        return "1".equals(map.get("notify_foreground"));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0074 A[PHI: r0 r3
  0x0074: PHI (r0v4 java.lang.String) = (r0v2 java.lang.String), (r0v5 java.lang.String) binds: [B:18:0x0072, B:10:0x004f] A[DONT_GENERATE, DONT_INLINE]
  0x0074: PHI (r3v14 java.lang.String) = (r3v13 java.lang.String), (r3v20 java.lang.String) binds: [B:18:0x0072, B:10:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String[] m85999a(Context context, C24364hs c24364hs) {
        String str;
        String strM85285c = c24364hs.m85285c();
        String strM85289d = c24364hs.m85289d();
        Map<String, String> mapM85268a = c24364hs.m85268a();
        if (mapM85268a != null) {
            int iIntValue = Float.valueOf((context.getResources().getDisplayMetrics().widthPixels / context.getResources().getDisplayMetrics().density) + 0.5f).intValue();
            if (iIntValue <= 320) {
                String str2 = mapM85268a.get("title_short");
                if (!TextUtils.isEmpty(str2)) {
                    strM85285c = str2;
                }
                str = mapM85268a.get("description_short");
                if (!TextUtils.isEmpty(str)) {
                    strM85289d = str;
                }
            } else if (iIntValue > 360) {
                String str3 = mapM85268a.get("title_long");
                if (!TextUtils.isEmpty(str3)) {
                    strM85285c = str3;
                }
                str = mapM85268a.get("description_long");
                if (!TextUtils.isEmpty(str)) {
                }
            }
        }
        return new String[]{strM85285c, strM85289d};
    }

    /* JADX INFO: renamed from: b */
    public static int m86000b(Map<String, String> map) {
        if (map == null) {
            return 3;
        }
        String str = map.get("channel_importance");
        if (TextUtils.isEmpty(str)) {
            return 3;
        }
        try {
            AbstractC24090b.m83717c("importance=" + str);
            return Integer.parseInt(str);
        } catch (Exception e) {
            AbstractC24090b.m83718d("parsing channel importance error: " + e);
            return 3;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m86001b(int i, String str) {
        return "n_top_update_" + i + "_" + str;
    }

    /* JADX INFO: renamed from: b */
    public static String m86002b(C24374ib c24374ib) {
        return m85996a(c24374ib) ? "E100002" : m86009c(c24374ib) ? "E100000" : m86007b(c24374ib) ? "E100001" : m86012d(c24374ib) ? "E100003" : "";
    }

    /* JADX INFO: renamed from: b */
    public static void m86003b(Context context, String str) {
        context.getSharedPreferences("pref_notify_type", 0).edit().remove(str).commit();
    }

    /* JADX INFO: renamed from: b */
    public static void m86004b(Context context, String str, int i) {
        context.getSharedPreferences("pref_notify_type", 0).edit().putInt(str, i).commit();
    }

    @TargetApi(19)
    /* JADX INFO: renamed from: b */
    public static void m86005b(Context context, String str, int i, String str2, Notification notification) {
        boolean z;
        Notification notification2 = notification;
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || C24455ap.m86062a(context, str) == null) {
            return;
        }
        C24455ap c24455apM86062a = C24455ap.m86062a(context, str);
        if (notification2 == null) {
            List<StatusBarNotification> listM86084b = c24455apM86062a.m86084b();
            if (listM86084b != null) {
                Iterator<StatusBarNotification> it = listM86084b.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        notification2 = null;
                        z = false;
                        break;
                    }
                    StatusBarNotification next = it.next();
                    Notification notification3 = next.getNotification();
                    String string = notification3.extras.getString("message_id");
                    if (i == next.getId() && str2.equals(string)) {
                        z = false;
                        notification2 = notification3;
                        break;
                    }
                }
            } else {
                return;
            }
        } else if (!str2.equals(notification2.extras.getString("message_id"))) {
            return;
        } else {
            z = true;
        }
        if (notification2 != null) {
            if (notification2.getGroupAlertBehavior() != 1) {
                C24199bi.m84170a((Object) notification2, "mGroupAlertBehavior", (Object) 1);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = notification2.extras.getLong("mipush_org_when", 0L);
            int i2 = notification2.extras.getInt("mipush_n_top_fre", 0);
            int iMin = notification2.extras.getInt("mipush_n_top_prd", 0);
            if (iMin <= 0 || iMin < i2) {
                return;
            }
            long j2 = ((long) (iMin * 1000)) + j;
            if (j >= jCurrentTimeMillis || jCurrentTimeMillis >= j2) {
                iMin = 0;
            } else if (i2 > 0 && (iMin = (int) Math.min((j2 - jCurrentTimeMillis) / 1000, i2)) > 0 && !z) {
                notification2.when = jCurrentTimeMillis;
                AbstractC24090b.m83710a("update top notification: " + str2);
                c24455apM86062a.m86077a(i, notification2);
            }
            if (iMin > 0) {
                AbstractC24090b.m83710a("schedule top notification next update delay: " + iMin);
                C24173aj.m84029a(context).m84040a(m86001b(i, str2));
                C24173aj.m84029a(context).m84041b(m85975a(context, str, i, str2, (Notification) null), iMin);
                return;
            }
            String strM86026a = C24451al.m86026a(c24455apM86062a);
            Notification.Builder builderRecoverBuilder = Notification.Builder.recoverBuilder(context, notification2);
            builderRecoverBuilder.setChannelId(strM86026a);
            builderRecoverBuilder.setPriority(0);
            AbstractC24090b.m83710a("update top notification to common: " + str2);
            c24455apM86062a.m86077a(i, builderRecoverBuilder.build());
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m86006b(Context context, String str) {
        return context.getSharedPreferences("pref_notify_type", 0).contains(str);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m86007b(C24374ib c24374ib) {
        C24364hs c24364hsM85472a = c24374ib.m85472a();
        return m85995a(c24364hsM85472a) && c24364hsM85472a.f77262b == 1 && !m85996a(c24374ib);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m86008b(Map<String, String> map) {
        if (map != null) {
            return "6".equals(map.get("notification_style_type"));
        }
        AbstractC24090b.m83710a("meta extra is null");
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m86009c(C24374ib c24374ib) {
        C24364hs c24364hsM85472a = c24374ib.m85472a();
        return m85995a(c24364hsM85472a) && c24364hsM85472a.f77262b == 0 && !m85996a(c24374ib);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m86010c(Map<String, String> map) {
        if (map != null) {
            String str = map.get("notification_top_repeat");
            if (!TextUtils.isEmpty(str)) {
                boolean z = Boolean.parseBoolean(str);
                AbstractC24090b.m83717c("top notification' repeat is " + z);
                return z;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003f  */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m86011d(Map<String, String> map) {
        int i;
        if (map != null) {
            String str = map.get("notification_top_frequency");
            if (TextUtils.isEmpty(str)) {
                i = 0;
            } else {
                try {
                    AbstractC24090b.m83717c("fre of top notification is " + str);
                    i = Integer.parseInt(str);
                } catch (Exception e) {
                    AbstractC24090b.m83718d("parsing top notification frequency error: " + e);
                    i = 0;
                }
            }
        }
        return Math.max(0, i);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m86012d(C24374ib c24374ib) {
        return c24374ib.m85471a() == EnumC24351hf.Registration;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003f  */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m86013e(Map<String, String> map) {
        int i;
        if (map != null) {
            String str = map.get("notification_top_period");
            if (TextUtils.isEmpty(str)) {
                i = 0;
            } else {
                try {
                    AbstractC24090b.m83717c("prd of top notification is " + str);
                    i = Integer.parseInt(str);
                } catch (Exception e) {
                    AbstractC24090b.m83718d("parsing top notification period error: " + e);
                    i = 0;
                }
            }
        }
        return Math.max(0, i);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m86014e(C24374ib c24374ib) {
        return m85996a(c24374ib) || m86009c(c24374ib) || m86007b(c24374ib);
    }
}
