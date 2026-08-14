package com.byazt.p481ki;

import android.text.TextUtils;
import android.util.SparseArray;
import com.anythink.core.common.p119f.C4576a;
import com.anythink.core.common.p119f.C4594s;
import com.byazt.p271az.C7088k;
import com.byazt.p289bu.C7278a;
import com.byazt.p309cr.C7415t;
import com.byazt.p364fe.C7762a;
import com.byazt.p427hz.C8196w;
import com.byazt.p505ln.C8816jq;
import com.byazt.p505ln.C8826qa;
import com.byazt.p562oh.C9288a;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9406n;
import com.byazt.p575oy.C9414td;
import com.byazt.p610qo.C9619dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11128lg;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11144vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.Calendar;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ki.ju */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_IGNORE_BACKGROUND_RENDERSTALL, 3})
public class C8621ju {

    /* JADX INFO: renamed from: dt */
    public JSONObject f38239dt;

    /* JADX INFO: renamed from: t */
    public JSONObject f38240t;

    /* JADX INFO: renamed from: vf */
    public static final ConcurrentHashMap<String, JSONObject> f38238vf = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a */
    public static AtomicInteger f38237a = new AtomicInteger();

    /* JADX INFO: renamed from: vf */
    private static String m39952vf(int i, String str) {
        int iIncrementAndGet = f38237a.incrementAndGet();
        return i + "-" + C11128lg.m54407vf() + "-" + iIncrementAndGet + "-" + str + "-" + System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: vf */
    private static JSONObject m39957vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return f38238vf.get(str);
    }

    /* JADX INFO: renamed from: vf */
    public static void m39958vf(int i, long j, C7088k c7088k, C8196w c8196w) {
        C7762a c7762aM28208fy;
        if (c7088k == null || c8196w == null || (c7762aM28208fy = c7088k.m28208fy()) == null) {
            return;
        }
        try {
            JSONObject jSONObjectM39957vf = m39957vf(c7762aM28208fy.mo28810dt());
            if (jSONObjectM39957vf != null) {
                String fileNameKey = c8196w.getFileNameKey();
                String strOptString = jSONObjectM39957vf.optString("trace_id");
                if (!TextUtils.isEmpty(strOptString) && strOptString.contains(fileNameKey)) {
                    jSONObjectM39957vf.put("play_type", i);
                    jSONObjectM39957vf.put("cache_size", j);
                }
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m39959vf(long j, C7088k c7088k, C8196w c8196w) {
        C7762a c7762aM28208fy;
        if (c7088k == null || c8196w == null || (c7762aM28208fy = c7088k.m28208fy()) == null) {
            return;
        }
        try {
            JSONObject jSONObjectM39957vf = m39957vf(c7762aM28208fy.mo28810dt());
            if (jSONObjectM39957vf != null) {
                String strOptString = jSONObjectM39957vf.optString("trace_id");
                if (!TextUtils.isEmpty(strOptString) && strOptString.contains(c8196w.getFileNameKey())) {
                    jSONObjectM39957vf.put("play_duration", j);
                    jSONObjectM39957vf.put("pitaya_meet_cache", 1);
                }
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m39949a(C8196w c8196w) {
        JSONObject jSONObject = new JSONObject();
        try {
            C7088k c7088kM31216vf = C7415t.m31216vf(c8196w);
            if (c7088kM31216vf != null) {
                String strM54554vf = C11136po.m54554vf(c7088kM31216vf, "");
                int i = !TextUtils.isEmpty(strM54554vf) ? Integer.parseInt(strM54554vf) : 0;
                int iM54586z = C11136po.m54586z(c7088kM31216vf);
                jSONObject.put("video_count", C7278a.m30216vf());
                JSONObject jSONObjectM39953vf = m39953vf();
                jSONObject.put("device", jSONObjectM39953vf);
                JSONObject jSONObjectM39954vf = m39954vf(c8196w, i, iM54586z);
                jSONObject.put("current_video", jSONObjectM39954vf);
                jSONObject.put("predict_use", m39957vf(String.valueOf(i)));
                jSONObject.put("csj_plugin", m39948a());
                jSONObject.put("package", m39951a("video_cache"));
                jSONObject.put(C4576a.a.f12000l, jSONObjectM39953vf.optInt(C4576a.a.f12000l));
                jSONObject.put("video_size", c8196w.getVideoSize());
                jSONObject.put("rit", i);
                jSONObject.put("preload_size", c8196w.getPreloadSize());
                jSONObject.put("access", jSONObjectM39953vf.optString("access"));
                jSONObject.put("sdk_fg_time", jSONObjectM39953vf.optLong("sdk_fg_time"));
                jSONObject.put("ad_slot_type", jSONObjectM39954vf.optInt("ad_slot_type"));
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m39951a(final String str) {
        InterfaceC8624t interfaceC8624t = (InterfaceC8624t) C9619dt.getService("pitaya");
        if (interfaceC8624t != null) {
            interfaceC8624t.queryPackage(str, new AbstractC8627y() { // from class: com.byazt.ki.ju.1
                @Override // com.byazt.p481ki.AbstractC8627y
                /* JADX INFO: renamed from: t */
                public PluginValueSet mo39962t(int i, SparseArray<Object> sparseArray) {
                    if (sparseArray == null) {
                        return null;
                    }
                    C9288a c9288a = new C9288a(sparseArray);
                    PluginValueSet pluginValueSetM43882dt = c9288a.m43882dt();
                    boolean zM43884vf = c9288a.m43884vf();
                    if (pluginValueSetM43882dt != null) {
                        if (TextUtils.equals(str, pluginValueSetM43882dt.stringValue(5))) {
                            if (zM43884vf) {
                                C8621ju.this.f38240t = C8618fo.m39941vf(pluginValueSetM43882dt, 3);
                                JSONObject unused = C8621ju.this.f38240t;
                            } else {
                                C8621ju.this.f38239dt = C8618fo.m39941vf(pluginValueSetM43882dt, 4);
                            }
                        }
                    }
                    return super.mo39962t(i, sparseArray);
                }
            });
        } else {
            this.f38240t = new JSONObject();
        }
        return this.f38240t;
    }

    /* JADX INFO: renamed from: vf */
    private JSONObject m39953vf() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("access", C8816jq.m41019mj(C9390c.getContext()));
            jSONObject.put(C4576a.a.f12000l, Calendar.getInstance().get(11));
            long jCurrentTimeMillis = System.currentTimeMillis() - C11144vf.f51093a;
            if (jCurrentTimeMillis > 0) {
                jSONObject.put("sdk_fg_time", jCurrentTimeMillis);
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    private JSONObject m39954vf(C8196w c8196w, int i, int i2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("video_size", c8196w.getVideoSize());
            jSONObject.put("preload_size", c8196w.getPreloadSize());
            jSONObject.put("video_duration", c8196w.getCurrentVideoInfo().getVideo_duration());
            jSONObject.put("ad_slot_type", i2);
            jSONObject.put("rit", i);
            jSONObject.put(C4594s.a.f12185b, c8196w.getUrl());
            jSONObject.put("preload_all", c8196w.isPreloadAll());
            jSONObject.put("trace_id", m39952vf(i, c8196w.getFileNameKey()));
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    public static void m39960vf(C8196w c8196w, JSONObject jSONObject, int i, int i2) {
        int iOptInt;
        if (c8196w == null || jSONObject == null || (iOptInt = jSONObject.optInt("rit", 0)) <= 0) {
            return;
        }
        f38238vf.put(String.valueOf(iOptInt), jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m39948a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("core_api_code", C9414td.f41929dt);
            jSONObject.put("core_plugin_code", 7611);
            jSONObject.put("ext_api_code", C9414td.f41936w);
            jSONObject.put("ext_plugin_code", C9406n.m44682a());
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    public JSONObject m39961vf(C8196w c8196w) {
        return m39949a(c8196w);
    }
}
