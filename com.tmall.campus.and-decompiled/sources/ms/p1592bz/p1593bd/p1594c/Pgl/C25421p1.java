package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import com.volcengine.mobsecBiz.matrix.pgla;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.p1 */
/* JADX INFO: loaded from: classes8.dex */
public final class C25421p1 implements SensorEventListener {

    /* JADX INFO: renamed from: vf */
    private static volatile C25421p1 f78341vf;

    /* JADX INFO: renamed from: a */
    private SensorManager f78342a;

    /* JADX INFO: renamed from: t */
    private int f78345t;

    /* JADX INFO: renamed from: dt */
    private int f78343dt = 0;

    /* JADX INFO: renamed from: i */
    private float[] f78344i = new float[3];

    /* JADX INFO: renamed from: w */
    private ArrayList f78346w = new ArrayList();

    static {
        new DecimalFormat((String) pgla.m83695a(16777217, 0, 0L, "798ae3", new byte[]{118, 117, 27}));
        f78341vf = null;
    }

    private C25421p1(Context context) {
        this.f78342a = null;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            this.f78342a = (SensorManager) applicationContext.getSystemService((String) pgla.m83695a(16777217, 0, 0L, "e754d9", new byte[]{103, 48, 72, 83, 84, 60}));
        }
    }

    /* JADX INFO: renamed from: dt */
    private synchronized void m86501dt() {
        try {
            SensorManager sensorManager = this.f78342a;
            if (sensorManager != null) {
                if (this.f78345t == 0) {
                    if (!this.f78342a.registerListener(this, sensorManager.getDefaultSensor(1), 3)) {
                        return;
                    }
                }
                this.f78345t++;
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: i */
    private synchronized void m86502i() {
        try {
            SensorManager sensorManager = this.f78342a;
            if (sensorManager != null) {
                int i = this.f78345t - 1;
                this.f78345t = i;
                if (i == 0) {
                    sensorManager.unregisterListener(this);
                }
            }
        } catch (Exception unused) {
            pgla.m83695a(16777217, 0, 0L, "802a38", new byte[]{58, 33, 66, 42, 25});
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C25421p1 m86503vf(Context context) {
        if (f78341vf == null) {
            synchronized (C25421p1.class) {
                try {
                    if (f78341vf == null) {
                        f78341vf = new C25421p1(context);
                    }
                } finally {
                }
            }
        }
        return f78341vf;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m86504a() {
        JSONArray jSONArrayM86506vf = m86506vf();
        if (jSONArrayM86506vf == null) {
            return;
        }
        this.f78346w.add(jSONArrayM86506vf);
        try {
            int size = this.f78346w.size();
            if (size > 100) {
                ArrayList arrayList = new ArrayList(this.f78346w.subList(size - 50, size));
                this.f78346w.clear();
                this.f78346w = arrayList;
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        this.f78344i = sensorEvent.values;
        this.f78343dt = 1;
    }

    /* JADX INFO: renamed from: t */
    public final synchronized String m86505t() {
        StringBuilder sb = new StringBuilder();
        int size = this.f78346w.size();
        if (size <= 0) {
            return null;
        }
        try {
            ArrayList arrayList = this.f78346w;
            int i = size - 50;
            if (i <= 0) {
                i = 0;
            }
            List<JSONArray> listSubList = arrayList.subList(i, size);
            if (listSubList.size() > 0) {
                for (JSONArray jSONArray : listSubList) {
                    if (jSONArray != null) {
                        sb.append(jSONArray.get(0).toString());
                        sb.append((String) pgla.m83695a(16777217, 0, 0L, "85f56d", new byte[]{101}));
                        sb.append(jSONArray.get(1).toString());
                        sb.append((String) pgla.m83695a(16777217, 0, 0L, "142404", new byte[]{108}));
                        sb.append(jSONArray.get(2).toString());
                        sb.append((String) pgla.m83695a(16777217, 0, 0L, "8435e7", new byte[]{53}));
                    }
                }
            }
            if (sb.length() > 0) {
                sb.delete(sb.length() - 1, sb.length());
            }
        } catch (Throwable unused) {
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: vf */
    public final JSONArray m86506vf() {
        JSONArray jSONArray;
        BigDecimal bigDecimal;
        try {
            if (pble.m86520vf() == null) {
                return null;
            }
            m86501dt();
            try {
                try {
                    synchronized (this) {
                        int i = 0;
                        while (this.f78343dt == 0 && i < 10) {
                            try {
                                i++;
                                wait(1000L);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    jSONArray = new JSONArray();
                    jSONArray.put(new BigDecimal(this.f78344i[0]).setScale(2, 4));
                    jSONArray.put(new BigDecimal(this.f78344i[1]).setScale(2, 4));
                    bigDecimal = new BigDecimal(this.f78344i[2]);
                } catch (Throwable th2) {
                    JSONArray jSONArray2 = new JSONArray();
                    jSONArray2.put(new BigDecimal(this.f78344i[0]).setScale(2, 4));
                    jSONArray2.put(new BigDecimal(this.f78344i[1]).setScale(2, 4));
                    jSONArray2.put(new BigDecimal(this.f78344i[2]).setScale(2, 4));
                    m86502i();
                    this.f78343dt = 0;
                    throw th2;
                }
            } catch (Exception unused) {
                pgla.m83695a(16777217, 0, 0L, "367a0c", new byte[]{DXNanoExpressionOPCode.OP_LOAD, 39, 71, 42, 8});
                jSONArray = new JSONArray();
                jSONArray.put(new BigDecimal(this.f78344i[0]).setScale(2, 4));
                jSONArray.put(new BigDecimal(this.f78344i[1]).setScale(2, 4));
                bigDecimal = new BigDecimal(this.f78344i[2]);
            }
            jSONArray.put(bigDecimal.setScale(2, 4));
            m86502i();
            this.f78343dt = 0;
            return jSONArray;
        } catch (Throwable unused2) {
            return null;
        }
    }
}
