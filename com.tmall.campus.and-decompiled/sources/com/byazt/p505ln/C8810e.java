package com.byazt.p505ln;

import android.text.TextUtils;
import com.byazt.p428i.C8209z;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ln.e */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 236, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_MTU})
public class C8810e {

    /* JADX INFO: renamed from: a */
    public static volatile C8810e f39068a;

    /* JADX INFO: renamed from: i */
    public Map<Integer, Map<String, Object>> f39070i;

    /* JADX INFO: renamed from: vf */
    public vf f39072vf;

    /* JADX INFO: renamed from: t */
    public Map<Integer, JSONObject> f39071t = new ConcurrentHashMap(1);

    /* JADX INFO: renamed from: dt */
    public boolean f39069dt = false;

    /* JADX INFO: renamed from: com.byazt.ln.e$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo40997vf(int i, Map<String, Object> map);
    }

    /* JADX INFO: renamed from: vf */
    public static C8810e m40988vf() {
        if (f39068a == null) {
            synchronized (C8810e.class) {
                try {
                    if (f39068a == null) {
                        f39068a = new C8810e();
                    }
                } finally {
                }
            }
        }
        return f39068a;
    }

    /* JADX INFO: renamed from: vf */
    public void m40992vf(int i, int i2) {
        if (i == 0) {
            return;
        }
        try {
            JSONObject jSONObject = this.f39071t.get(Integer.valueOf(i));
            if (jSONObject == null) {
                jSONObject = new JSONObject();
                this.f39071t.put(Integer.valueOf(i), jSONObject);
            }
            jSONObject.put("click_calculation_type", i2);
            jSONObject.put("click_calculation_time", System.currentTimeMillis());
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public JSONObject m40991vf(int i) {
        Map<Integer, JSONObject> map;
        if (i == 0 || (map = this.f39071t) == null) {
            return null;
        }
        return map.get(Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: a */
    public void m40989a(int i) {
        if (i == 0) {
            return;
        }
        try {
            Map<Integer, JSONObject> map = this.f39071t;
            if (map != null) {
                if (map.size() > 20) {
                    this.f39071t.clear();
                } else {
                    this.f39071t.remove(Integer.valueOf(i));
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m40996vf(boolean z) {
        this.f39069dt = z;
        if (z && this.f39070i == null) {
            this.f39070i = new ConcurrentHashMap();
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m40993vf(int i, int i2, float[] fArr) {
        if (!this.f39069dt || i == 0 || this.f39072vf == null) {
            return;
        }
        try {
            Map<String, Object> map = this.f39070i.get(Integer.valueOf(i));
            if (map == null) {
                return;
            }
            HashMap map2 = new HashMap(map);
            map2.put("hashcode", Integer.valueOf(i));
            map2.put("type", Integer.valueOf(i2));
            if (i2 == 1) {
                map2.put("x", Float.valueOf(fArr[0]));
                map2.put("y", Float.valueOf(fArr[1]));
                map2.put(C8209z.f35854vf, Float.valueOf(fArr[2]));
            } else {
                map2.put("x", Double.valueOf(Math.toDegrees(fArr[0])));
                map2.put("y", Double.valueOf(Math.toDegrees(fArr[1])));
                map2.put(C8209z.f35854vf, Double.valueOf(Math.toDegrees(fArr[2])));
            }
            this.f39072vf.mo40997vf(i, map2);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m40994vf(int i, String str, Object obj) {
        if (!this.f39069dt || i == 0 || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            Map<String, Object> concurrentHashMap = this.f39070i.get(Integer.valueOf(i));
            if (concurrentHashMap == null) {
                concurrentHashMap = new ConcurrentHashMap<>();
                this.f39070i.put(Integer.valueOf(i), concurrentHashMap);
            }
            concurrentHashMap.put(str, obj);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: t */
    public void m40990t(int i) {
        if (this.f39069dt && i != 0) {
            try {
                this.f39070i.remove(Integer.valueOf(i));
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m40995vf(vf vfVar) {
        this.f39072vf = vfVar;
    }
}
