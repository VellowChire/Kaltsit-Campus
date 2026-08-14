package com.amap.api.location;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import com.amap.api.col.p0933l.C3885d;
import com.amap.api.col.p0933l.C3948fj;
import com.amap.api.col.p0933l.C3953fo;
import com.amap.api.col.p0933l.C3954fp;
import com.amap.api.col.p0933l.C4012ht;
import com.autonavi.aps.amapapi.utils.C5628b;
import com.autonavi.aps.amapapi.utils.C5633g;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class AMapLocationClient {

    /* JADX INFO: renamed from: a */
    Context f9099a;

    /* JADX INFO: renamed from: b */
    C3885d f9100b;

    public AMapLocationClient(Context context) throws Exception {
        m6811a(context);
        try {
            if (context == null) {
                throw new IllegalArgumentException("Context参数不能为null");
            }
            this.f9099a = context.getApplicationContext();
            this.f9100b = new C3885d(context, null, null);
        } catch (Throwable th) {
            C5628b.m17647a(th, "AMClt", "ne1");
        }
    }

    public AMapLocationClient(Context context, Intent intent) throws Exception {
        m6811a(context);
        try {
            if (context == null) {
                throw new IllegalArgumentException("Context参数不能为null");
            }
            this.f9099a = context.getApplicationContext();
            this.f9100b = new C3885d(this.f9099a, intent, null);
        } catch (Throwable th) {
            C5628b.m17647a(th, "AMClt", "ne2");
        }
    }

    public AMapLocationClient(Looper looper, Context context) throws Exception {
        m6811a(context);
        try {
            if (context == null) {
                throw new IllegalArgumentException("Context参数不能为null");
            }
            this.f9099a = context.getApplicationContext();
            this.f9100b = new C3885d(this.f9099a, null, looper);
        } catch (Throwable th) {
            C5628b.m17647a(th, "AMClt", "ne3");
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m6811a(Context context) throws Exception {
        C3954fp c3954fpM4472a = C3953fo.m4472a(context, C5628b.m17656c());
        if (c3954fpM4472a.f6884a == C3953fo.c.SuccessCode) {
            return;
        }
        Log.e("AMapLocationClient", c3954fpM4472a.f6885b);
        throw new Exception(c3954fpM4472a.f6885b);
    }

    public void setLocationOption(AMapLocationClientOption aMapLocationClientOption) {
        try {
            if (aMapLocationClientOption == null) {
                throw new IllegalArgumentException("LocationManagerOption参数不能为null");
            }
            C3885d c3885d = this.f9100b;
            if (c3885d != null) {
                c3885d.m3784a(aMapLocationClientOption);
            }
            if (aMapLocationClientOption.f9112b) {
                aMapLocationClientOption.f9112b = false;
                JSONObject jSONObject = new JSONObject();
                if (!TextUtils.isEmpty(aMapLocationClientOption.f9113c)) {
                    jSONObject.put("amap_loc_scenes_type", aMapLocationClientOption.f9113c);
                }
                C5633g.m17708a(this.f9099a, "O019", jSONObject);
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "AMClt", "sLocnO");
        }
    }

    public void setLocationListener(AMapLocationListener aMapLocationListener) {
        try {
            if (aMapLocationListener == null) {
                throw new IllegalArgumentException("listener参数不能为null");
            }
            C3885d c3885d = this.f9100b;
            if (c3885d != null) {
                c3885d.m3785a(aMapLocationListener);
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "AMClt", "sLocL");
        }
    }

    public void startLocation() {
        try {
            C3885d c3885d = this.f9100b;
            if (c3885d != null) {
                c3885d.m3790b();
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "AMClt", "stl");
        }
    }

    public void stopLocation() {
        try {
            C3885d c3885d = this.f9100b;
            if (c3885d != null) {
                c3885d.m3794c();
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "AMClt", "stl");
        }
    }

    public AMapLocation getLastKnownLocation() {
        try {
            C3885d c3885d = this.f9100b;
            if (c3885d != null) {
                return c3885d.m3802e();
            }
            return null;
        } catch (Throwable th) {
            C5628b.m17647a(th, "AMClt", "gLastL");
            return null;
        }
    }

    public void startAssistantLocation(WebView webView) {
        try {
            C3885d c3885d = this.f9100b;
            if (c3885d != null) {
                c3885d.m3780a(webView);
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "AMClt", "sttAssL1");
        }
    }

    public void stopAssistantLocation() {
        try {
            C3885d c3885d = this.f9100b;
            if (c3885d != null) {
                c3885d.m3804f();
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "AMClt", "stAssL");
        }
    }

    public String getVersion() {
        return "6.2.0";
    }

    public static void updatePrivacyShow(Context context, boolean z, boolean z2) {
        C3953fo.m4481a(context, z, z2, C5628b.m17656c());
    }

    public static void updatePrivacyAgree(Context context, boolean z) {
        C3953fo.m4480a(context, z, C5628b.m17656c());
    }

    public static void setApiKey(String str) {
        try {
            AMapLocationClientOption.f9101a = str;
        } catch (Throwable th) {
            C5628b.m17647a(th, "AMClt", "sKey");
        }
    }

    public boolean isStarted() {
        try {
            C3885d c3885d = this.f9100b;
            if (c3885d != null) {
                return c3885d.m3788a();
            }
            return false;
        } catch (Throwable th) {
            C5628b.m17647a(th, "AMClt", "isS");
            return false;
        }
    }

    public void unRegisterLocationListener(AMapLocationListener aMapLocationListener) {
        try {
            C3885d c3885d = this.f9100b;
            if (c3885d != null) {
                c3885d.m3793b(aMapLocationListener);
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "AMClt", "unRL");
        }
    }

    public void onDestroy() {
        try {
            C3885d c3885d = this.f9100b;
            if (c3885d != null) {
                c3885d.m3798d();
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "AMClt", "onDy");
        }
    }

    public void enableBackgroundLocation(int i, Notification notification) {
        try {
            C3885d c3885d = this.f9100b;
            if (c3885d != null) {
                c3885d.m3773a(i, notification);
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "AMClt", "eBackL");
        }
    }

    public void disableBackgroundLocation(boolean z) {
        try {
            C3885d c3885d = this.f9100b;
            if (c3885d != null) {
                c3885d.m3787a(z);
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "AMClt", "dBackL");
        }
    }

    public static String getDeviceId(Context context) {
        return C3948fj.m4428u(context);
    }

    public static void setHost(String str) {
        if (TextUtils.isEmpty(str)) {
            C4012ht.f7249a = -1;
            C4012ht.f7250b = "";
        } else {
            C4012ht.f7249a = 1;
            C4012ht.f7250b = str;
        }
    }
}
