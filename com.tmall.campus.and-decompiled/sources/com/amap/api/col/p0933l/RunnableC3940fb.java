package com.amap.api.col.p0933l;

import android.content.Context;
import android.os.Handler;
import com.amap.api.maps.model.LatLng;
import com.amap.api.trace.TraceLocation;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.3l.fb */
/* JADX INFO: compiled from: TraceHandlerAbstract.java */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC3940fb extends AbstractC3937ez<List<TraceLocation>, List<LatLng>> implements Runnable {

    /* JADX INFO: renamed from: f */
    public List<TraceLocation> f6624f;

    /* JADX INFO: renamed from: g */
    public Handler f6625g;

    /* JADX INFO: renamed from: h */
    public int f6626h;

    /* JADX INFO: renamed from: i */
    public int f6627i;

    /* JADX INFO: renamed from: j */
    public String f6628j;

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public final boolean isSupportIPV6() {
        return true;
    }

    @Override // com.amap.api.col.p0933l.AbstractC3936ey
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object mo3685a(String str) throws C3935ex {
        return m4236b(str);
    }

    public RunnableC3940fb(Context context, Handler handler, List<TraceLocation> list, String str, int i, int i2) {
        super(context, list);
        this.f6624f = list;
        this.f6625g = handler;
        this.f6627i = i;
        this.f6626h = i2;
        this.f6628j = str;
    }

    @Override // com.amap.api.col.p0933l.AbstractC3937ez
    /* JADX INFO: renamed from: c */
    public final String mo4229c() {
        long time;
        JSONArray jSONArray = new JSONArray();
        long j = 0;
        for (int i = 0; i < this.f6624f.size(); i++) {
            TraceLocation traceLocation = this.f6624f.get(i);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("x", traceLocation.getLongitude());
                jSONObject.put("y", traceLocation.getLatitude());
                jSONObject.put("ag", (int) traceLocation.getBearing());
                time = traceLocation.getTime();
            } catch (JSONException e) {
                e.printStackTrace();
            }
            if (i == 0) {
                if (time == 0) {
                    time = (System.currentTimeMillis() - 10000) / 1000;
                }
                jSONObject.put("tm", time / 1000);
            } else {
                if (time != 0) {
                    long j2 = time - j;
                    if (j2 >= 1000) {
                        jSONObject.put("tm", j2 / 1000);
                    } else {
                        jSONObject.put("tm", 1);
                    }
                } else {
                    jSONObject.put("tm", 1);
                }
                jSONArray.put(jSONObject);
            }
            j = time;
            jSONObject.put("sp", (int) traceLocation.getSpeed());
            jSONArray.put(jSONObject);
        }
        ((AbstractC3936ey) this).f6618d = getURL() + "&" + jSONArray.toString();
        return jSONArray.toString();
    }

    /* JADX INFO: renamed from: b */
    public static List<LatLng> m4236b(String str) throws C3935ex {
        JSONObject jSONObject;
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e) {
            e.printStackTrace();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (jSONObject.has("data") && (jSONArrayOptJSONArray = jSONObject.optJSONObject("data").optJSONArray("points")) != null && jSONArrayOptJSONArray.length() != 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                arrayList.add(new LatLng(Double.parseDouble(jSONObjectOptJSONObject.optString("y")), Double.parseDouble(jSONObjectOptJSONObject.optString("x"))));
            }
            return arrayList;
        }
        return arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        new ArrayList();
        try {
            try {
                C3942fd.m4257a().m4261a(this.f6628j, this.f6626h, m4227d());
                C3942fd.m4257a().m4259a(this.f6628j).m4263a(this.f6625g);
            } catch (C3935ex e) {
                C3942fd.m4257a();
                C3942fd.m4258a(this.f6625g, this.f6627i, e.m4225a());
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public final String getURL() {
        String str = "key=" + C3945fg.m4293f(((AbstractC3936ey) this).f6617c);
        String strM4359a = C3947fi.m4359a();
        return "http://restsdk.amap.com/v4/grasproad/driving?" + str + "&ts=".concat(String.valueOf(strM4359a)) + "&scode=".concat(String.valueOf(C3947fi.m4361a(((AbstractC3936ey) this).f6617c, strM4359a, str)));
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public final String getIPV6URL() {
        return C3908dx.m3947a(getURL());
    }
}
