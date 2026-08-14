package com.amap.api.col.p0933l;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClient;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.amap.api.maps.model.MyLocationStyle;
import com.amap.api.services.district.DistrictSearchQuery;
import com.anythink.core.common.C4813k;
import com.autonavi.aps.amapapi.utils.C5628b;
import com.taobao.android.weex_framework.util.AtomString;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.3l.i */
/* JADX INFO: compiled from: H5LocationClient.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4019i {

    /* JADX INFO: renamed from: c */
    public a f7341c;

    /* JADX INFO: renamed from: d */
    public Context f7342d;

    /* JADX INFO: renamed from: f */
    public WebView f7344f;

    /* JADX INFO: renamed from: a */
    public Object f7339a = new Object();

    /* JADX INFO: renamed from: e */
    public AMapLocationClient f7343e = null;

    /* JADX INFO: renamed from: g */
    public String f7345g = "AMap.Geolocation.cbk";

    /* JADX INFO: renamed from: b */
    public AMapLocationClientOption f7340b = null;

    /* JADX INFO: renamed from: h */
    public volatile boolean f7346h = false;

    public C4019i(Context context, WebView webView) {
        this.f7344f = null;
        this.f7341c = null;
        this.f7342d = context.getApplicationContext();
        this.f7344f = webView;
        this.f7341c = new a();
    }

    /* JADX INFO: renamed from: a */
    public final void m5060a() {
        if (this.f7344f == null || this.f7342d == null || this.f7346h) {
            return;
        }
        try {
            this.f7344f.getSettings().setJavaScriptEnabled(true);
            this.f7344f.addJavascriptInterface(this, "AMapAndroidLoc");
            if (!TextUtils.isEmpty(this.f7344f.getUrl())) {
                this.f7344f.reload();
            }
            if (this.f7343e == null) {
                AMapLocationClient aMapLocationClient = new AMapLocationClient(this.f7342d);
                this.f7343e = aMapLocationClient;
                aMapLocationClient.setLocationListener(this.f7341c);
            }
            this.f7346h = true;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m5062b() {
        synchronized (this.f7339a) {
            try {
                this.f7346h = false;
                AMapLocationClient aMapLocationClient = this.f7343e;
                if (aMapLocationClient != null) {
                    aMapLocationClient.unRegisterLocationListener(this.f7341c);
                    this.f7343e.stopLocation();
                    this.f7343e.onDestroy();
                    this.f7343e = null;
                }
                this.f7340b = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m5061a(String str) {
        boolean z;
        if (this.f7340b == null) {
            this.f7340b = new AMapLocationClientOption();
        }
        int iOptInt = 5;
        long jOptLong = 30000;
        try {
            JSONObject jSONObject = new JSONObject(str);
            jOptLong = jSONObject.optLong("to", 30000L);
            z = jSONObject.optInt("useGPS", 1) == 1;
            try {
                z = jSONObject.optInt("watch", 0) == 1;
                iOptInt = jSONObject.optInt("interval", 5);
                String strOptString = jSONObject.optString("callback", null);
                if (!TextUtils.isEmpty(strOptString)) {
                    this.f7345g = strOptString;
                } else {
                    this.f7345g = "AMap.Geolocation.cbk";
                }
            } catch (Throwable unused) {
                z = z;
                z = z;
            }
        } catch (Throwable unused2) {
            z = false;
            z = false;
        }
        try {
            this.f7340b.setHttpTimeOut(jOptLong);
            if (z) {
                this.f7340b.setLocationMode(AMapLocationClientOption.AMapLocationMode.Hight_Accuracy);
            } else {
                this.f7340b.setLocationMode(AMapLocationClientOption.AMapLocationMode.Battery_Saving);
            }
            this.f7340b.setOnceLocation(!z);
            if (z) {
                this.f7340b.setInterval(iOptInt * 1000);
            }
        } catch (Throwable unused3) {
        }
    }

    @JavascriptInterface
    public final void getLocation(String str) {
        synchronized (this.f7339a) {
            try {
                if (this.f7346h) {
                    m5061a(str);
                    AMapLocationClient aMapLocationClient = this.f7343e;
                    if (aMapLocationClient != null) {
                        aMapLocationClient.setLocationOption(this.f7340b);
                        this.f7343e.stopLocation();
                        this.f7343e.startLocation();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @JavascriptInterface
    public final void stopLocation() {
        AMapLocationClient aMapLocationClient;
        if (this.f7346h && (aMapLocationClient = this.f7343e) != null) {
            aMapLocationClient.stopLocation();
        }
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: b */
    public final void m5063b(String str) {
        try {
            WebView webView = this.f7344f;
            if (webView != null) {
                webView.evaluateJavascript("javascript:" + this.f7345g + "('" + str + "')", new ValueCallback<String>() { // from class: com.amap.api.col.3l.i.1
                    @Override // android.webkit.ValueCallback
                    public final /* bridge */ /* synthetic */ void onReceiveValue(String str2) {
                    }
                });
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "H5LocationClient", "callbackJs()");
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m5058b(AMapLocation aMapLocation) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (aMapLocation == null) {
                jSONObject.put("errorCode", -1);
                jSONObject.put(MyLocationStyle.ERROR_INFO, "unknownError");
            } else if (aMapLocation.getErrorCode() == 0) {
                jSONObject.put("errorCode", 0);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("x", aMapLocation.getLongitude());
                jSONObject2.put("y", aMapLocation.getLatitude());
                jSONObject2.put(C4813k.f14638T, aMapLocation.getAccuracy());
                jSONObject2.put("type", aMapLocation.getLocationType());
                jSONObject2.put(DistrictSearchQuery.KEYWORDS_COUNTRY, aMapLocation.getCountry());
                jSONObject2.put(DistrictSearchQuery.KEYWORDS_PROVINCE, aMapLocation.getProvince());
                jSONObject2.put(DistrictSearchQuery.KEYWORDS_CITY, aMapLocation.getCity());
                jSONObject2.put("cityCode", aMapLocation.getCityCode());
                jSONObject2.put(DistrictSearchQuery.KEYWORDS_DISTRICT, aMapLocation.getDistrict());
                jSONObject2.put("adCode", aMapLocation.getAdCode());
                jSONObject2.put("street", aMapLocation.getStreet());
                jSONObject2.put("streetNum", aMapLocation.getStreetNum());
                jSONObject2.put(AtomString.ATOM_EXT_floor, aMapLocation.getFloor());
                jSONObject2.put("address", aMapLocation.getAddress());
                jSONObject.put("result", jSONObject2);
            } else {
                jSONObject.put("errorCode", aMapLocation.getErrorCode());
                jSONObject.put(MyLocationStyle.ERROR_INFO, aMapLocation.getErrorInfo());
                jSONObject.put("locationDetail", aMapLocation.getLocationDetail());
            }
        } catch (Throwable unused) {
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.i$a */
    /* JADX INFO: compiled from: H5LocationClient.java */
    public class a implements AMapLocationListener {
        public a() {
        }

        @Override // com.amap.api.location.AMapLocationListener
        public final void onLocationChanged(AMapLocation aMapLocation) {
            if (C4019i.this.f7346h) {
                C4019i.this.m5063b(C4019i.m5058b(aMapLocation));
            }
        }
    }
}
