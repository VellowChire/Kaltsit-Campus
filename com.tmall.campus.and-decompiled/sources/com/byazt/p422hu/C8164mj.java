package com.byazt.p422hu;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.byazt.p256af.C6965a;
import com.byazt.p271az.C7088k;
import com.byazt.p364fe.C7762a;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p428i.C8209z;
import com.byazt.p505ln.C8815i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p763xd.C10668l;
import com.bykv.p828vk.component.ttvideo.player.C11367C;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import com.taobao.android.weex_framework.event.MUSEvent;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.hu.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 775, 120})
public class C8164mj {

    /* JADX INFO: renamed from: a */
    public volatile boolean f35586a;

    /* JADX INFO: renamed from: c */
    public final String f35587c;

    /* JADX INFO: renamed from: cp */
    public float[] f35588cp;

    /* JADX INFO: renamed from: cz */
    public int f35589cz;

    /* JADX INFO: renamed from: dt */
    public View f35590dt;

    /* JADX INFO: renamed from: fo */
    public final C10668l f35591fo;

    /* JADX INFO: renamed from: h */
    public volatile JSONArray f35593h;

    /* JADX INFO: renamed from: i */
    public boolean f35594i;

    /* JADX INFO: renamed from: jq */
    public int f35595jq;

    /* JADX INFO: renamed from: ju */
    public volatile JSONArray f35596ju;

    /* JADX INFO: renamed from: l */
    public int f35597l;

    /* JADX INFO: renamed from: lg */
    public volatile JSONArray f35598lg;

    /* JADX INFO: renamed from: ot */
    public float[] f35600ot;

    /* JADX INFO: renamed from: qa */
    public int f35601qa;

    /* JADX INFO: renamed from: t */
    public volatile boolean f35602t;

    /* JADX INFO: renamed from: tn */
    public volatile SensorEventListener f35603tn;

    /* JADX INFO: renamed from: vf */
    public volatile boolean f35604vf;

    /* JADX INFO: renamed from: y */
    public volatile JSONObject f35606y;

    /* JADX INFO: renamed from: z */
    public int f35607z;

    /* JADX INFO: renamed from: w */
    public long f35605w = -1;

    /* JADX INFO: renamed from: mj */
    public long f35599mj = -1;

    /* JADX INFO: renamed from: g */
    public final List<JSONObject> f35592g = new ArrayList();

    public C8164mj(C7088k c7088k) {
        this.f35587c = c7088k.m28347pw();
        C10668l c10668lM52420xc = C9390c.m44357a().m52420xc();
        this.f35591fo = c10668lM52420xc;
        C7762a c7762aM28208fy = c7088k.m28208fy();
        if (c10668lM52420xc == null || c7762aM28208fy == null) {
            return;
        }
        int iMo28807c = c7762aM28208fy.mo28807c();
        this.f35604vf = c10668lM52420xc.m52126vf(iMo28807c);
        this.f35586a = c10668lM52420xc.m52122a(iMo28807c);
        this.f35602t = c10668lM52420xc.m52124t(iMo28807c) && m36969a();
    }

    /* JADX INFO: renamed from: a */
    private boolean m36969a() {
        C8815i c8815iM41010vf = C8815i.m41010vf(C9390c.getContext());
        return (c8815iM41010vf.mo41013vf(10) == null || c8815iM41010vf.mo41013vf(4) == null || c8815iM41010vf.mo41013vf(15) == null) ? false : true;
    }

    /* JADX INFO: renamed from: vf */
    public void m36981vf(ViewGroup viewGroup, MotionEvent motionEvent, boolean z) {
        if (this.f35604vf) {
            try {
                int action = motionEvent.getAction();
                if (action == 0) {
                    this.f35590dt = m36972vf(viewGroup, motionEvent.getX(), motionEvent.getY());
                    this.f35594i = z;
                    this.f35605w = motionEvent.getEventTime();
                    this.f35606y = new JSONObject();
                    this.f35606y.putOpt("began", m36974vf(motionEvent));
                    this.f35592g.clear();
                    return;
                }
                if (action != 1) {
                    if (action == 2) {
                        this.f35592g.add(m36974vf(motionEvent));
                        return;
                    } else if (action != 3) {
                        return;
                    }
                }
                View view = this.f35590dt;
                if (view != null && view.equals(m36972vf(viewGroup, motionEvent.getX(), motionEvent.getY())) && this.f35594i && z) {
                    return;
                }
                if (this.f35606y != null) {
                    this.f35606y.putOpt(MUSEvent.ON_ENDED, m36974vf(motionEvent));
                    this.f35606y.putOpt("moves", m36973vf(this.f35592g, this.f35591fo.m52125vf()));
                }
                m36971t();
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private void m36971t() {
        Object objM26585dt = C6965a.m26585dt(this.f35587c, 1);
        if (objM26585dt instanceof JSONArray) {
            ((JSONArray) objM26585dt).put(this.f35606y);
        } else {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(this.f35606y);
            C6965a.m26594vf(this.f35587c, 1, jSONArray);
        }
        this.f35606y = null;
    }

    /* JADX INFO: renamed from: vf */
    private JSONArray m36973vf(List<JSONObject> list, int i) {
        if (list.isEmpty()) {
            return null;
        }
        int size = list.size();
        int i2 = 0;
        int i3 = size > i ? (size / i) - 1 : 0;
        JSONArray jSONArray = new JSONArray();
        if (i3 > 0) {
            while (i2 < i) {
                i2++;
                int i4 = (i2 * i3) - 1;
                if (i4 < size) {
                    jSONArray.put(list.get(i4));
                }
            }
        } else {
            int iMin = Math.min(size, i);
            while (i2 < iMin) {
                jSONArray.put(list.get(i2));
                i2++;
            }
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: vf */
    private View m36972vf(ViewGroup viewGroup, float f, float f2) {
        View view = null;
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && m36979vf(f, f2, childAt)) {
                if (childAt instanceof ViewGroup) {
                    View viewM36972vf = m36972vf((ViewGroup) childAt, f, f2);
                    if (viewM36972vf != null) {
                        childAt = viewM36972vf;
                    }
                    if (childAt.isClickable()) {
                        return childAt;
                    }
                    view = childAt;
                } else if (childAt.isClickable()) {
                    return childAt;
                }
            }
        }
        return view;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m36979vf(float f, float f2, View view) {
        return f >= ((float) view.getLeft()) && f <= ((float) view.getRight()) && f2 >= ((float) view.getTop()) && f2 <= ((float) view.getBottom());
    }

    /* JADX INFO: renamed from: vf */
    private JSONObject m36974vf(MotionEvent motionEvent) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("nums", motionEvent.getPointerCount());
            jSONObject.put("x", String.format("%.2f", Float.valueOf(motionEvent.getX())));
            jSONObject.put("y", String.format("%.2f", Float.valueOf(motionEvent.getY())));
            jSONObject.put(TimeDisplaySetting.TIME_DISPLAY_SETTING, motionEvent.getEventTime() - this.f35605w);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m36967a(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        try {
            C6965a.m26594vf(this.f35587c, 0, new C8166vf(abstractViewOnTouchListenerC8137t).m36987vf());
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m36970dt() {
        if (this.f35602t && this.f35603tn == null) {
            this.f35596ju = new JSONArray();
            this.f35593h = new JSONArray();
            this.f35598lg = new JSONArray();
            this.f35600ot = new float[9];
            this.f35588cp = new float[3];
            this.f35607z = this.f35591fo.m52121a();
            this.f35597l = this.f35591fo.m52123t();
            this.f35603tn = new SensorEventListener() { // from class: com.byazt.hu.mj.1
                @Override // android.hardware.SensorEventListener
                public void onAccuracyChanged(Sensor sensor, int i) {
                }

                @Override // android.hardware.SensorEventListener
                public void onSensorChanged(SensorEvent sensorEvent) {
                    C8164mj.this.m36975vf(sensorEvent);
                }
            };
            C8815i c8815iM41010vf = C8815i.m41010vf(C9390c.getContext());
            c8815iM41010vf.mo41015vf(this.f35603tn, c8815iM41010vf.mo41013vf(10), this.f35597l);
            c8815iM41010vf.mo41015vf(this.f35603tn, c8815iM41010vf.mo41013vf(4), this.f35597l);
            c8815iM41010vf.mo41015vf(this.f35603tn, c8815iM41010vf.mo41013vf(15), this.f35597l);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m36980vf() {
        if (this.f35603tn != null) {
            this.f35603tn = null;
            C8815i.m41010vf(C9390c.getContext()).mo41014vf(this.f35603tn);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("accelerometer", this.f35596ju);
                jSONObject.putOpt("gyro", this.f35593h);
                jSONObject.putOpt("device", this.f35598lg);
                C6965a.m26594vf(this.f35587c, 2, jSONObject);
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m36975vf(SensorEvent sensorEvent) {
        int i;
        int type = sensorEvent.sensor.getType();
        if (this.f35599mj < 0) {
            this.f35599mj = sensorEvent.timestamp;
        }
        if (type == 4) {
            int i2 = this.f35589cz;
            if (i2 < this.f35607z) {
                this.f35589cz = i2 + 1;
                m36968a(this.f35593h, sensorEvent);
            }
        } else if (type == 10) {
            int i3 = this.f35601qa;
            if (i3 < this.f35607z) {
                this.f35601qa = i3 + 1;
                m36968a(this.f35596ju, sensorEvent);
            }
        } else if (type == 15 && (i = this.f35595jq) < this.f35607z) {
            this.f35595jq = i + 1;
            m36978vf(this.f35598lg, sensorEvent);
        }
        int i4 = this.f35601qa;
        int i5 = this.f35607z;
        if (i4 < i5 || this.f35589cz < i5 || this.f35595jq < i5) {
            return;
        }
        m36980vf();
    }

    /* JADX INFO: renamed from: vf */
    private void m36978vf(JSONArray jSONArray, SensorEvent sensorEvent) {
        float[] fArr;
        float[] fArr2;
        if (jSONArray == null || sensorEvent == null || (fArr = this.f35600ot) == null || this.f35588cp == null || (fArr2 = sensorEvent.values) == null || fArr2.length < 4) {
            return;
        }
        SensorManager.getRotationMatrixFromVector(fArr, fArr2);
        SensorManager.getOrientation(this.f35600ot, this.f35588cp);
        float degrees = (float) Math.toDegrees(this.f35588cp[0]);
        float degrees2 = (float) Math.toDegrees(this.f35588cp[1]);
        float degrees3 = (float) Math.toDegrees(this.f35588cp[2]);
        float f = (degrees + 360.0f) % 360.0f;
        float fMax = Math.max(-90.0f, Math.min(90.0f, degrees2));
        float f2 = (degrees3 + 360.0f) % 360.0f;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("pitch", Math.round(((double) fMax) * 100.0d) / 100.0d);
            jSONObject.put("roll", Math.round(((double) f2) * 100.0d) / 100.0d);
            jSONObject.put("yaw", Math.round(((double) f) * 100.0d) / 100.0d);
            jSONObject.put(TimeDisplaySetting.TIME_DISPLAY_SETTING, (sensorEvent.timestamp - this.f35599mj) / C11367C.MICROS_PER_SECOND);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        jSONArray.put(jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private void m36968a(JSONArray jSONArray, SensorEvent sensorEvent) {
        if (jSONArray == null || sensorEvent == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("x", Math.round(((double) sensorEvent.values[0]) * 100.0d) / 100.0d);
            jSONObject.put("y", Math.round(((double) sensorEvent.values[1]) * 100.0d) / 100.0d);
            jSONObject.put(C8209z.f35854vf, Math.round(((double) sensorEvent.values[2]) * 100.0d) / 100.0d);
            jSONObject.put(TimeDisplaySetting.TIME_DISPLAY_SETTING, (sensorEvent.timestamp - this.f35599mj) / C11367C.MICROS_PER_SECOND);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        jSONArray.put(jSONObject);
    }

    /* JADX INFO: renamed from: vf */
    public void m36982vf(final AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        m36970dt();
        if (this.f35586a) {
            this.f35586a = false;
            final View viewM36677g = abstractViewOnTouchListenerC8137t.m36677g();
            if (viewM36677g != null) {
                viewM36677g.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.byazt.hu.mj.2
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public void onGlobalLayout() {
                        viewM36677g.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                        C8164mj.this.m36967a(abstractViewOnTouchListenerC8137t);
                    }
                });
            }
        }
    }
}
