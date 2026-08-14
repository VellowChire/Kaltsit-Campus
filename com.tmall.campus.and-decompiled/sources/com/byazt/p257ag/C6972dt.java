package com.byazt.p257ag;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.byazt.p441in.C8386w;
import com.byazt.p505ln.C8816jq;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.ubixnow.ooooo.o0O0o;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ag.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 155, 71})
public class C6972dt implements SensorEventListener {

    /* JADX INFO: renamed from: vf */
    public static volatile C6972dt f28175vf;

    /* JADX INFO: renamed from: h */
    public Sensor f28182h;

    /* JADX INFO: renamed from: lg */
    public Sensor f28187lg;

    /* JADX INFO: renamed from: tn */
    public volatile vf f28191tn;

    /* JADX INFO: renamed from: a */
    public volatile boolean f28176a = false;

    /* JADX INFO: renamed from: t */
    public final List<Float> f28190t = new ArrayList(1);

    /* JADX INFO: renamed from: dt */
    public final List<Float> f28179dt = new ArrayList(1);

    /* JADX INFO: renamed from: i */
    public final List<Float> f28183i = new ArrayList(1);

    /* JADX INFO: renamed from: w */
    public final List<Float> f28192w = new ArrayList(1);

    /* JADX INFO: renamed from: mj */
    public final List<Float> f28188mj = new ArrayList(1);

    /* JADX INFO: renamed from: y */
    public final List<Float> f28193y = new ArrayList(1);

    /* JADX INFO: renamed from: g */
    public final int f28181g = 0;

    /* JADX INFO: renamed from: fo */
    public final int f28180fo = 1;

    /* JADX INFO: renamed from: z */
    public final int f28194z = 2;

    /* JADX INFO: renamed from: l */
    public final int f28186l = 16;

    /* JADX INFO: renamed from: ju */
    public final int f28185ju = 32;

    /* JADX INFO: renamed from: qa */
    public long f28189qa = 0;

    /* JADX INFO: renamed from: cz */
    public volatile boolean f28178cz = false;

    /* JADX INFO: renamed from: jq */
    public volatile AtomicInteger f28184jq = new AtomicInteger(0);

    /* JADX INFO: renamed from: c */
    public volatile int f28177c = 0;

    /* JADX INFO: renamed from: com.byazt.ag.dt$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo26678vf(JSONObject jSONObject);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    private C6972dt() {
        this.f28182h = null;
        this.f28187lg = null;
        SensorManager sensorManager = (SensorManager) C8386w.m38397t().getApplicationContext().getSystemService(o0O0o.o00OoO0o);
        if (sensorManager != null) {
            try {
                this.f28182h = sensorManager.getDefaultSensor(1);
                this.f28187lg = sensorManager.getDefaultSensor(2);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C6972dt m26666vf() {
        if (f28175vf == null) {
            synchronized (C6972dt.class) {
                try {
                    if (f28175vf == null) {
                        f28175vf = new C6972dt();
                    }
                } finally {
                }
            }
        }
        return f28175vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m26677vf(vf vfVar) {
        this.f28191tn = vfVar;
    }

    /* JADX INFO: renamed from: a */
    public synchronized boolean m26674a() {
        int i;
        int i2;
        try {
            this.f28177c = 0;
            if (this.f28178cz) {
                return false;
            }
            if (this.f28182h != null && this.f28187lg != null) {
                this.f28178cz = false;
                SensorManager sensorManager = (SensorManager) C8386w.m38397t().getApplicationContext().getSystemService(o0O0o.o00OoO0o);
                i = 1;
                if (sensorManager != null) {
                    try {
                        boolean zRegisterListener = sensorManager.registerListener(this, this.f28182h, 1);
                        boolean zRegisterListener2 = sensorManager.registerListener(this, this.f28187lg, 1);
                        if (!zRegisterListener || !zRegisterListener2) {
                            this.f28177c |= 32;
                            m26662i();
                            m26664mj();
                        } else {
                            this.f28178cz = true;
                            this.f28176a = false;
                        }
                    } catch (Exception unused) {
                        i2 = this.f28177c;
                        i = 32;
                        this.f28177c = i2 | i;
                    }
                    return this.f28178cz;
                }
                i2 = this.f28177c;
            } else {
                this.f28177c |= this.f28182h == null ? 2 : 0;
                int i3 = this.f28177c;
                i = this.f28187lg == null ? 16 : 0;
                i2 = i3;
            }
            this.f28177c = i2 | i;
            return this.f28178cz;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: i */
    private void m26662i() {
        this.f28184jq = new AtomicInteger(0);
        SensorManager sensorManager = (SensorManager) C8386w.m38397t().getApplicationContext().getSystemService(o0O0o.o00OoO0o);
        if (sensorManager != null) {
            Sensor sensor = this.f28182h;
            if (sensor != null) {
                sensorManager.unregisterListener(this, sensor);
            }
            Sensor sensor2 = this.f28187lg;
            if (sensor2 != null) {
                sensorManager.unregisterListener(this, sensor2);
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        Sensor sensor;
        this.f28184jq.incrementAndGet();
        if (sensorEvent == null || (sensor = sensorEvent.sensor) == null) {
            return;
        }
        int type = sensor.getType();
        float[] fArr = sensorEvent.values;
        if (fArr == null || fArr.length < 3) {
            return;
        }
        if (type == 1) {
            if (this.f28190t.size() <= 0) {
                this.f28190t.add(Float.valueOf(sensorEvent.values[0]));
                this.f28179dt.add(Float.valueOf(sensorEvent.values[1]));
                this.f28183i.add(Float.valueOf(sensorEvent.values[2]));
                return;
            }
            m26672w();
            return;
        }
        if (type != 2) {
            return;
        }
        if (this.f28192w.size() <= 0) {
            this.f28192w.add(Float.valueOf(sensorEvent.values[0]));
            this.f28188mj.add(Float.valueOf(sensorEvent.values[1]));
            this.f28193y.add(Float.valueOf(sensorEvent.values[2]));
            return;
        }
        m26672w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m26669vf(float[] fArr) {
        this.f28189qa = System.currentTimeMillis();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("t", m26675dt());
            jSONObject.put("val", new JSONArray(fArr));
            C6971a.m26652vf().m26658vf(jSONObject, "sp_angle");
            C6971a.m26652vf().m26656vf(C8816jq.m41020t(C8386w.m38397t()));
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: w */
    private synchronized void m26672w() {
        if (!this.f28176a && this.f28190t.size() > 0 && this.f28192w.size() > 0) {
            this.f28176a = true;
            m26662i();
            C10182i.m49719a(new AbstractRunnableC10183mj("har") { // from class: com.byazt.ag.dt.1
                @Override // java.lang.Runnable
                public void run() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        float[] fArrM26687vf = C6974t.m26687vf(C6972dt.this.f28190t, C6972dt.this.f28179dt, C6972dt.this.f28183i, C6972dt.this.f28192w, C6972dt.this.f28188mj, C6972dt.this.f28193y);
                        C6972dt.this.m26669vf(fArrM26687vf);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long jM26686w = C6973i.m26679vf().m26686w();
                        long jM26683mj = C6973i.m26679vf().m26683mj();
                        int iM26684t = (int) (((C6973i.m26679vf().m26684t() / 1000) / 60) / 60);
                        if (iM26684t <= 0) {
                            iM26684t = 1;
                        }
                        jSONObject.put("azimuth_unit", jM26686w);
                        jSONObject.put("angle_unit", jM26683mj);
                        LinkedList<JSONObject> linkedListM26654vf = C6971a.m26652vf().m26654vf(0L);
                        jSONObject.put("active", Arrays.toString(C6974t.m26688vf(linkedListM26654vf, iM26684t)));
                        C6975vf.m26691vf().m26698vf(iM26684t);
                        jSONObject.put("screen", Arrays.toString(C6975vf.m26691vf().m26697t()));
                        jSONObject.put("network", Arrays.toString(C6975vf.m26691vf().m26694a()));
                        jSONObject.put("support_net", C6975vf.m26691vf().m26695dt());
                        jSONObject.put("sim_status", C6975vf.m26691vf().m26696i());
                        int[][] iArrM26690vf = C6974t.m26690vf(linkedListM26654vf, jM26686w, jM26683mj);
                        jSONObject.put("ax", Arrays.toString(iArrM26690vf[0]));
                        jSONObject.put("ay", Arrays.toString(iArrM26690vf[1]));
                        jSONObject.put("az", Arrays.toString(iArrM26690vf[2]));
                        int[][] iArrM26690vf2 = C6974t.m26690vf(C6971a.m26652vf().m26654vf(10800000L), jM26686w, jM26683mj);
                        jSONObject.put("ax3", Arrays.toString(iArrM26690vf2[0]));
                        jSONObject.put("ay3", Arrays.toString(iArrM26690vf2[1]));
                        jSONObject.put("az3", Arrays.toString(iArrM26690vf2[2]));
                        int[][] iArrM26690vf3 = C6974t.m26690vf(C6971a.m26652vf().m26654vf(21600000L), jM26686w, jM26683mj);
                        jSONObject.put("ax6", Arrays.toString(iArrM26690vf3[0]));
                        jSONObject.put("ay6", Arrays.toString(iArrM26690vf3[1]));
                        jSONObject.put("az6", Arrays.toString(iArrM26690vf3[2]));
                        jSONObject.put("angleAvg", Arrays.toString(fArrM26687vf));
                        jSONObject.put("timestamp", jCurrentTimeMillis);
                    } catch (Exception unused) {
                        jSONObject = null;
                    }
                    if (C6972dt.this.f28191tn != null) {
                        C6972dt.this.f28191tn.mo26678vf(jSONObject);
                    }
                    C6972dt.this.m26664mj();
                    C6972dt.this.f28178cz = false;
                }
            });
        } else {
            if (this.f28184jq.get() > 3) {
                m26662i();
                m26664mj();
                this.f28178cz = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: mj */
    public void m26664mj() {
        this.f28190t.clear();
        this.f28179dt.clear();
        this.f28183i.clear();
        this.f28192w.clear();
        this.f28188mj.clear();
        this.f28193y.clear();
    }

    /* JADX INFO: renamed from: t */
    public boolean m26676t() {
        return this.f28178cz;
    }

    /* JADX INFO: renamed from: dt */
    public long m26675dt() {
        return this.f28189qa;
    }
}
