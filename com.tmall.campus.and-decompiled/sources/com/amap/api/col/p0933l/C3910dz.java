package com.amap.api.col.p0933l;

import android.content.Context;
import android.util.Log;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.MarkerOptions;
import com.amap.api.maps.model.PolygonOptions;
import com.amap.api.maps.model.PolylineOptions;
import com.meizu.cloud.pushsdk.notification.model.AppIconSetting;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.3l.dz */
/* JADX INFO: compiled from: LinkLogManager.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3910dz {

    /* JADX INFO: renamed from: a */
    public static Map<String, InterfaceC3912ea> f6335a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b */
    public static String f6336b = "";

    /* JADX INFO: renamed from: a */
    public static void m3987a(Context context) {
        if (context == null) {
            return;
        }
        try {
            m3994b();
            C3968gc.m4651a(C3908dx.m3941a()).m4661a(context.getApplicationContext());
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m3994b() {
        try {
            f6335a.put("overlay", new C3914ec());
            f6335a.put("normal", new C3913eb());
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m3988a(String str, String str2) {
        m3986a(0, "normal", f6336b, str, str2);
    }

    /* JADX INFO: renamed from: b */
    public static void m3995b(String str, String str2) {
        m3986a(1, "normal", f6336b, str, str2);
    }

    /* JADX INFO: renamed from: c */
    public static void m3996c(String str, String str2) {
        m3986a(1, "overlay", f6336b, str, str2);
    }

    /* JADX INFO: renamed from: a */
    public static void m3986a(int i, String str, String str2, String str3, String str4) {
        Map<String, InterfaceC3912ea> map;
        InterfaceC3912ea interfaceC3912ea;
        try {
            String str5 = str3 + str4;
            if (C3909dy.f6329b) {
                m3985a(i, str2, str5);
            }
            if (!C3909dy.f6328a || (map = f6335a) == null || (interfaceC3912ea = map.get(str)) == null) {
                return;
            }
            interfaceC3912ea.mo4029a(i, str2, str5);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m3993a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            boolean zM4319a = C3946fh.m4319a(jSONObject.optString("able", ""), false);
            boolean zM4319a2 = C3946fh.m4319a(jSONObject.optString("mobile", ""), false);
            boolean zM4319a3 = C3946fh.m4319a(jSONObject.optString("debugupload", ""), false);
            boolean zM4319a4 = C3946fh.m4319a(jSONObject.optString("debugwrite", ""), false);
            boolean zM4319a5 = C3946fh.m4319a(jSONObject.optString("forcedUpload", ""), false);
            C3909dy.f6328a = zM4319a;
            boolean zM4319a6 = C3946fh.m4319a(jSONObject.optString(AppIconSetting.DEFAULT_LARGE_ICON, ""), false);
            String strOptString = jSONObject.optString("dis", "");
            if (!zM4319a6 || C3957fs.m4550e(strOptString)) {
                C3968gc.m4651a(C3908dx.m3941a()).m4664a(zM4319a, zM4319a2, zM4319a4, zM4319a3, Arrays.asList(jSONObject.optString(AtomString.ATOM_EXT_filter, "").split("&")));
                if (zM4319a5) {
                    C3968gc.m4651a(C3908dx.m3941a()).m4663a(zM4319a5);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m3984a() {
        try {
            if (C3909dy.f6328a) {
                Iterator<Map.Entry<String, InterfaceC3912ea>> it = f6335a.entrySet().iterator();
                while (it.hasNext()) {
                    it.next().getValue().mo4028a();
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m3985a(int i, String str, String str2) {
        if (i == 0) {
            Log.i("linklog", str + TextNode.PADDING_TEXT + str2);
            return;
        }
        Log.e("linklog", str + TextNode.PADDING_TEXT + str2);
    }

    /* JADX INFO: renamed from: a */
    public static void m3989a(String str, String str2, MarkerOptions markerOptions) {
        if (markerOptions != null) {
            m3996c(str, str2 + TextNode.PADDING_TEXT + markerOptions.getPosition() + TextNode.PADDING_TEXT + markerOptions.getIcons());
            return;
        }
        m3996c(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public static void m3992a(String str, String str2, List<MarkerOptions> list) {
        if (list != null) {
            Iterator<MarkerOptions> it = list.iterator();
            while (it.hasNext()) {
                m3989a(str, str2, it.next());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m3991a(String str, String str2, PolylineOptions polylineOptions) {
        if (polylineOptions != null) {
            StringBuilder sb = new StringBuilder();
            List<LatLng> points = polylineOptions.getPoints();
            if (points != null) {
                sb.append("points size =");
                sb.append(points.size());
            }
            sb.append(";width=");
            sb.append(polylineOptions.getWidth());
            sb.append(";color=");
            sb.append(polylineOptions.getColor());
            sb.append(";visible=");
            sb.append(polylineOptions.isVisible());
            m3996c(str, str2 + TextNode.PADDING_TEXT + sb.toString());
            return;
        }
        m3996c(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public static void m3990a(String str, String str2, PolygonOptions polygonOptions) {
        if (polygonOptions != null) {
            StringBuilder sb = new StringBuilder();
            List<LatLng> points = polygonOptions.getPoints();
            if (points != null) {
                sb.append("points size =");
                sb.append(points.size());
            }
            sb.append(";width=");
            sb.append(polygonOptions.getStrokeWidth());
            sb.append(";fillColor=");
            sb.append(polygonOptions.getFillColor());
            sb.append(";strokeColor=");
            sb.append(polygonOptions.getStrokeColor());
            sb.append(";visible=");
            sb.append(polygonOptions.isVisible());
            m3996c(str, str2 + TextNode.PADDING_TEXT + sb.toString());
            return;
        }
        m3996c(str, str2);
    }
}
