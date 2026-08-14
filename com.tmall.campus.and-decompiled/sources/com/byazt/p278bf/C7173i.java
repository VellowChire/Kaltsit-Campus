package com.byazt.p278bf;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.text.TextUtils;
import com.byazt.kmn.C8661a;
import com.byazt.orr.C9361i;
import com.byazt.p364fe.C7763dt;
import com.byazt.p399gv.C8075y;
import com.byazt.p468js.C8567dt;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8826qa;
import com.byazt.p549nr.BaseConstants;
import com.byazt.p575oy.C9389a;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p721vl.InterfaceC10342vf;
import com.byazt.p772xn.InterfaceC10782e;
import com.byazt.p772xn.InterfaceC10800qa;
import com.byazt.p817zn.C11136po;
import com.byazt.rzt.C9870t;
import com.byazt.rzt.C9871vf;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.abilitykit.AKBaseAbility;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.bf.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 583, 73})
public class C7173i implements InterfaceC7171dt {

    /* JADX INFO: renamed from: vf */
    public C7175t f29953vf;

    public C7173i(C7175t c7175t) {
        this.f29953vf = c7175t;
    }

    /* JADX INFO: renamed from: t */
    private String m29389t(C9871vf c9871vf) {
        ApplicationInfo applicationInfo;
        if (!this.f29953vf.m29405vf()) {
            return "enable_install_notification";
        }
        C7763dt c7763dtM44880cz = C9420y.m44864qa().m44880cz();
        if (c7763dtM44880cz != null && !c7763dtM44880cz.isCanUseMessage()) {
            return "isCanUseMessage";
        }
        if (c9871vf.m47459w() == 0) {
            return "enable_notification=0";
        }
        Context context = C9390c.getContext();
        if (context != null && (applicationInfo = context.getApplicationInfo()) != null && applicationInfo.targetSdkVersion >= 33 && Build.VERSION.SDK_INT >= 33 && !C9361i.m44241vf().m44245a(C9390c.getContext(), "android.permission.POST_NOTIFICATIONS")) {
            return "post_notifications_deny";
        }
        if (m29396vf(1440L, this.f29953vf.m29406w(), 1000 * this.f29953vf.m29402i())) {
            return null;
        }
        return "max_times_limit";
    }

    @Override // com.byazt.p278bf.InterfaceC7171dt
    /* JADX INFO: renamed from: vf */
    public boolean mo29365vf(final C9871vf c9871vf) {
        String strM29389t = m29389t(c9871vf);
        if (TextUtils.isEmpty(strM29389t)) {
            C8811fo.m41000vf().postDelayed(new Runnable() { // from class: com.byazt.bf.i.1
                @Override // java.lang.Runnable
                public void run() {
                    C7173i.this.m29393vf(c9871vf, "startUnInstallNotification");
                }
            }, this.f29953vf.m29401dt() * 1000);
            return true;
        }
        m29395vf(RemoteMessageConst.NOTIFICATION, c9871vf, "install", "othershow", strM29389t, AKBaseAbility.CALLBACK_FAILURE);
        return false;
    }

    /* JADX INFO: renamed from: dt */
    private String m29388dt(C9871vf c9871vf) {
        ApplicationInfo applicationInfo;
        if (!this.f29953vf.m29400a()) {
            return "enable_action_notification=0";
        }
        if (c9871vf.m47459w() == 0) {
            return "enable_notification=0";
        }
        Context context = C9390c.getContext();
        if (context != null && (applicationInfo = context.getApplicationInfo()) != null && applicationInfo.targetSdkVersion >= 33 && Build.VERSION.SDK_INT >= 33 && !C9361i.m44241vf().m44245a(C9390c.getContext(), "android.permission.POST_NOTIFICATIONS")) {
            return "post_notifications_deny";
        }
        if (m29396vf(1440L, this.f29953vf.m29406w(), 1000 * this.f29953vf.m29402i())) {
            return null;
        }
        return "max_times_limit";
    }

    @Override // com.byazt.p278bf.InterfaceC7171dt
    /* JADX INFO: renamed from: a */
    public boolean mo29364a(C9871vf c9871vf) {
        String strM29388dt = m29388dt(c9871vf);
        if (TextUtils.isEmpty(strM29388dt)) {
            m29393vf(c9871vf, "pushUnActiveFromMarketMessage");
            return true;
        }
        m29395vf(RemoteMessageConst.NOTIFICATION, c9871vf, "open", "othershow", strM29388dt, AKBaseAbility.CALLBACK_FAILURE);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m29393vf(final C9871vf c9871vf, final String str) {
        if (c9871vf == null) {
            return;
        }
        C8661a.m40084vf(c9871vf.m47442a()).config(Bitmap.Config.ARGB_4444).type(2).mo35635to(new InterfaceC10782e<Bitmap>() { // from class: com.byazt.bf.i.2
            @Override // com.byazt.p772xn.InterfaceC10782e
            public void onFailed(int i, String str2, Throwable th) {
            }

            @Override // com.byazt.p772xn.InterfaceC10782e
            public void onSuccess(InterfaceC10800qa<Bitmap> interfaceC10800qa) {
                if (interfaceC10800qa != null) {
                    Bitmap result = interfaceC10800qa.getResult();
                    final Bitmap bitmapM29390vf = C7173i.m29390vf(result, 10.0f);
                    if (result != null) {
                        final boolean zM54478a = C11136po.m54478a(c9871vf.m47454t());
                        C7173i.m29395vf(RemoteMessageConst.NOTIFICATION, c9871vf, zM54478a ? "open" : "install", "othershow", str + "_" + c9871vf.m47454t(), "success");
                        C8075y.m36205vf(new Runnable() { // from class: com.byazt.bf.i.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                C9870t.m47428vf(c9871vf, "com.csj.install", zM54478a ? 1 : 2, bitmapM29390vf);
                            }
                        });
                    }
                }
            }
        }, 4);
    }

    /* JADX INFO: renamed from: vf */
    public static void m29395vf(String str, final C9871vf c9871vf, final String str2, String str3, final String str4, final String str5) {
        C8567dt.m39510vf(str, str3, c9871vf.m47461y(), c9871vf.m47450i(), new InterfaceC10342vf() { // from class: com.byazt.bf.i.3
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("type", str2);
                jSONObject2.put("installer_package_name", c9871vf.m47454t());
                if (!TextUtils.isEmpty(str4)) {
                    jSONObject2.put("error_message", str4);
                }
                if (!TextUtils.isEmpty(str5)) {
                    jSONObject2.put("status", str5);
                }
                if (jSONObject != null) {
                    jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2);
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static Bitmap m29390vf(Bitmap bitmap, float f) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        RectF rectF = new RectF(rect);
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        canvas.drawRoundRect(rectF, f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m29396vf(long j, int i, long j2) {
        int i2;
        try {
            Long lValueOf = -1L;
            try {
                lValueOf = Long.valueOf(60000 * j);
                i2 = i;
            } catch (Exception e) {
                C8826qa.m41123a("xgc_notification", "error", e.getMessage());
                i2 = -1;
            }
            if (lValueOf.longValue() >= 0 && i2 >= 0 && lValueOf.longValue() != 0 && i2 != 0) {
                String strM29391vf = m29391vf();
                StringBuilder sb = new StringBuilder();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (TextUtils.isEmpty(strM29391vf)) {
                    sb.append(jCurrentTimeMillis);
                    m29394vf(sb.toString());
                    return true;
                }
                String[] strArrSplit = strM29391vf.split("_");
                int length = strArrSplit.length;
                if (length < i2) {
                    if (jCurrentTimeMillis - Long.parseLong(strArrSplit[length - 1]) <= j2) {
                        return false;
                    }
                    for (String str : strArrSplit) {
                        sb.append(str);
                        sb.append("_");
                    }
                    sb.append(jCurrentTimeMillis);
                    m29394vf(sb.toString());
                    return true;
                }
                int i3 = length - i2;
                long j3 = Long.parseLong(strArrSplit[i3]);
                if (jCurrentTimeMillis - Long.parseLong(strArrSplit[length - 1]) > j2 && jCurrentTimeMillis - j3 > lValueOf.longValue()) {
                    for (int i4 = i3; i4 < length; i4++) {
                        String str2 = strArrSplit[i4];
                        if (i4 != i3 && !TextUtils.isEmpty(str2)) {
                            sb.append(str2);
                            sb.append("_");
                        }
                    }
                    sb.append(jCurrentTimeMillis);
                    m29394vf(sb.toString());
                    return true;
                }
            }
            return false;
        } catch (Exception e2) {
            C8826qa.m41139vf(e2);
            C8826qa.m41121a("xgc_notification", "exception:" + e2.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m29391vf() {
        return C9389a.m44356vf().get("notification_a", "");
    }

    /* JADX INFO: renamed from: vf */
    public static void m29394vf(String str) {
        C9389a.m44356vf().put("notification_a", str);
    }
}
