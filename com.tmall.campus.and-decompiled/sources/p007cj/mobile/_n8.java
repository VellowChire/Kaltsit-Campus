package p007cj.mobile;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.text.TextUtils;
import com.ubixnow.ooooo.o0O0o;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile.adsdk.lib.helper.imp.SensorListener;

/* JADX INFO: loaded from: classes.dex */
public final class _n8 {

    /* JADX INFO: renamed from: _a */
    public static final ConcurrentHashMap<String, SensorManager> f2090_a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: _b */
    public static final ConcurrentHashMap<String, _mz> f2091_b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: _c */
    public static final ConcurrentHashMap<String, AtomicBoolean> f2092_c = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: cj.mobile._n8$_a */
    public class C1671_a {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ Context f2093_a;

        public C1671_a(Context context) {
            this.f2093_a = context;
        }

        /* JADX INFO: renamed from: _a */
        public final void m1000_a(String str, SensorListener sensorListener) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            ConcurrentHashMap<String, AtomicBoolean> concurrentHashMap = _n8.f2092_c;
            AtomicBoolean atomicBoolean = concurrentHashMap.get(str);
            if (atomicBoolean != null && atomicBoolean.get()) {
                concurrentHashMap.remove(str);
                return;
            }
            ConcurrentHashMap<String, _mz> concurrentHashMap2 = _n8.f2091_b;
            if (concurrentHashMap2.containsKey(str)) {
                return;
            }
            SensorManager sensorManager = TextUtils.isEmpty(str) ? null : _n8.f2090_a.get(str);
            if (sensorManager == null) {
                try {
                    sensorManager = (SensorManager) this.f2093_a.getApplicationContext().getSystemService(o0O0o.o00OoO0o);
                    if (sensorManager == null) {
                        return;
                    }
                } catch (Exception unused) {
                    return;
                }
            }
            Sensor defaultSensor = sensorManager.getDefaultSensor(1);
            if (defaultSensor == null) {
                return;
            }
            try {
                Sensor defaultSensor2 = sensorManager.getDefaultSensor(4);
                boolean z = defaultSensor2 != null;
                sensorListener.f2543_a = z;
                if (z) {
                    sensorManager.registerListener(sensorListener, defaultSensor2, 1);
                }
                sensorManager.registerListener(sensorListener, defaultSensor, 1);
                if (!TextUtils.isEmpty(str)) {
                    concurrentHashMap2.put(str, sensorListener);
                }
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                _n8.f2090_a.put(str, sensorManager);
            } catch (Exception unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile._n8$_b */
    public interface InterfaceC1672_b {
        /* JADX INFO: renamed from: _a */
        void mo713_a(float f, float f2, float f3, double d, float f4);
    }

    /* JADX INFO: renamed from: _a */
    public static void m998_a(Context context, InterfaceC1672_b interfaceC1672_b, _n7 _n7Var) {
        float f;
        float f2;
        if (context != null) {
            C1671_a c1671_a = new C1671_a(context);
            SensorListener sensorListener = new SensorListener();
            sensorListener.f2544_b = interfaceC1672_b;
            int i = _n7Var.f2085_b;
            _my _myVar = _n7Var.f2089_f;
            if (_myVar != null) {
                f = _myVar.f2031_a;
                f2 = _myVar.f2032_b;
            } else {
                f = 35.0f;
                f2 = 3.0f;
            }
            try {
                Field declaredField = SensorListener.class.getDeclaredField("defaultSpeed");
                declaredField.setAccessible(true);
                declaredField.set(sensorListener, Integer.valueOf(i));
                declaredField.setAccessible(false);
            } catch (Exception unused) {
                System.out.println();
            }
            try {
                Field declaredField2 = SensorListener.class.getDeclaredField("mainDegree");
                declaredField2.setAccessible(true);
                declaredField2.set(sensorListener, Float.valueOf(f));
                declaredField2.setAccessible(false);
            } catch (Exception unused2) {
                System.out.println();
            }
            try {
                Field declaredField3 = SensorListener.class.getDeclaredField("minorDegree");
                declaredField3.setAccessible(true);
                declaredField3.set(sensorListener, Float.valueOf(f2));
                declaredField3.setAccessible(false);
            } catch (Exception unused3) {
                System.out.println();
            }
            c1671_a.m1000_a(_n7Var.f2084_a, sensorListener);
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m999_a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        f2092_c.put(str, new AtomicBoolean(true));
        _mz _mzVarRemove = TextUtils.isEmpty(str) ? null : f2091_b.remove(str);
        SensorManager sensorManagerRemove = TextUtils.isEmpty(str) ? null : f2090_a.remove(str);
        if (sensorManagerRemove != null && _mzVarRemove != null) {
            try {
                sensorManagerRemove.unregisterListener(_mzVarRemove);
            } catch (Exception unused) {
            }
        }
        if (_mzVarRemove != null) {
            try {
                _mzVarRemove.mo986_a();
            } catch (Exception unused2) {
            }
        }
        f2092_c.remove(str);
    }
}
