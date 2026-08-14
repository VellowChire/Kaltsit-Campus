package com.byazt.p289bu;

import android.os.SystemClock;
import android.text.TextUtils;
import com.anythink.core.common.p119f.C4594s;
import com.byazt.abx.InterfaceC6959vf;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7115tn;
import com.byazt.p331dq.InterfaceC7545vf;
import com.byazt.p364fe.C7762a;
import com.byazt.p399gv.C8070l;
import com.byazt.p399gv.C8076z;
import com.byazt.p427hz.C8196w;
import com.byazt.p468js.C8567dt;
import com.byazt.p481ki.C8621ju;
import com.byazt.p505ln.C8826qa;
import com.byazt.p549nr.BaseConstants;
import com.byazt.p611qp.InterfaceC9638i;
import com.byazt.p611qp.InterfaceC9643vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p721vl.InterfaceC10342vf;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11136po;
import com.byazt.p818zo.C11151a;
import com.byazt.p818zo.C11152cz;
import com.byazt.p818zo.C11154fo;
import com.byazt.p818zo.C11155g;
import com.byazt.p818zo.C11156h;
import com.byazt.p818zo.C11157i;
import com.byazt.p818zo.C11158ju;
import com.byazt.p818zo.C11159l;
import com.byazt.p818zo.C11160lg;
import com.byazt.p818zo.C11161mj;
import com.byazt.p818zo.C11162qa;
import com.byazt.p818zo.C11163t;
import com.byazt.p818zo.C11165w;
import com.byazt.p818zo.C11166y;
import com.byazt.p818zo.C11167z;
import com.byazt.wuj.C10554vf;
import com.byazt.yly.C10935a;
import com.byazt.yly.InterfaceC10936vf;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import java.io.File;
import java.util.Collections;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: renamed from: com.byazt.bu.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1130, 71})
public class C7279dt {

    /* JADX INFO: renamed from: vf */
    public static final Map<InterfaceC6959vf, C11152cz> f30546vf = Collections.synchronizedMap(new WeakHashMap());

    /* JADX INFO: renamed from: vf */
    public static JSONObject m30245vf(C8196w c8196w, String str, int i, int i2, C7088k c7088k, long j) {
        InterfaceC9638i videoH264;
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("session_id", str);
            }
            if (i > 0) {
                jSONObject.put("play_type", String.valueOf(i));
            }
            if (C8070l.m36175vf(c7088k)) {
                jSONObject.put("is_audio", 1);
            }
            if (c8196w != null) {
                if (C10554vf.m51549vf(c7088k)) {
                    jSONObject.put("codec", c7088k.m28294m());
                    videoH264 = null;
                } else if (c8196w.isH265()) {
                    videoH264 = c8196w.getVideoH265();
                    jSONObject.put("codec", "h265");
                } else {
                    videoH264 = c8196w.getVideoH264();
                }
                if (videoH264 != null) {
                    jSONObject.put("video_resolution", videoH264.getResolution());
                    jSONObject.put("video_size", Long.valueOf(videoH264.getSize()));
                    String video_url = videoH264.getVideo_url();
                    jSONObject.put(C4594s.a.f12185b, video_url);
                    jSONObject.put("is_expired", C11136po.m54519lg(video_url));
                    jSONObject.put("send_duration", Math.floor(System.currentTimeMillis() - (C11136po.m54517lg(c7088k) * 1000.0d)));
                    jSONObject.put("start_duration", j);
                    jSONObject.put("player_type", i2);
                    jSONObject.put("play_speed_ratio", videoH264.getPlay_speed_ratio());
                    if (videoH264.getStart() > 0.0d) {
                        jSONObject.put("start", videoH264.getStart());
                    }
                }
            }
            if (c7088k != null) {
                jSONObject.put("dynamic_join_type", c7088k.m28383sm());
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    public static void m30252vf(C11151a<C11159l> c11151a) {
        m30230a(c11151a, "load_video_start");
    }

    /* JADX INFO: renamed from: a */
    public static void m30229a(C11151a<C11158ju> c11151a) {
        m30230a(c11151a, "load_video_success");
    }

    /* JADX INFO: renamed from: t */
    public static void m30239t(C11151a<C11167z> c11151a) {
        m30230a(c11151a, "load_video_error");
    }

    /* JADX INFO: renamed from: dt */
    public static void m30234dt(C11151a<C11154fo> c11151a) {
        m30230a(c11151a, "load_video_cancel");
    }

    /* JADX INFO: renamed from: vf */
    public static int m30240vf(C7088k c7088k, C8196w c8196w, long j) {
        int iM28133ay = c7088k.m28133ay();
        InterfaceC9643vf interfaceC9643vfM36216vf = C8076z.m36216vf(iM28133ay);
        if (iM28133ay != 0) {
            if (iM28133ay == 1) {
                return interfaceC9643vfM36216vf.isVideoCached(c8196w) ? 1 : 2;
            }
            return 3;
        }
        boolean zIsPreloadAll = c8196w.isPreloadAll();
        int preloadSize = c8196w.getPreloadSize();
        long videoSize = c8196w.getVideoSize();
        if (zIsPreloadAll) {
            preloadSize = (int) videoSize;
        }
        int pitayaCacheSize = c8196w.getPitayaCacheSize();
        if (pitayaCacheSize > 0) {
            preloadSize = pitayaCacheSize;
        }
        boolean z = j >= ((long) preloadSize);
        boolean z2 = j >= videoSize;
        if (j == 0) {
            return 2;
        }
        if (z2) {
            return 4;
        }
        return (!z || preloadSize == 0) ? 1 : 5;
    }

    /* JADX INFO: renamed from: vf */
    public static String m30242vf() {
        return UUID.randomUUID().toString();
    }

    /* JADX INFO: renamed from: vf */
    public static void m30250vf(final C7088k c7088k, final InterfaceC6959vf interfaceC6959vf, final C8196w c8196w, final boolean z, final String str) {
        C7280t.m30256vf().m30257vf(new Runnable() { // from class: com.byazt.bu.dt.1
            @Override // java.lang.Runnable
            public void run() {
                C7088k c7088k2 = c7088k;
                if (c7088k2 == null || interfaceC6959vf == null || c8196w == null) {
                    return;
                }
                long cachedSize = C8076z.m36216vf(c7088k2.m28133ay()).getCachedSize(c8196w);
                int iM30240vf = C7279dt.m30240vf(c7088k, c8196w, cachedSize);
                C7279dt.f30546vf.put(interfaceC6959vf, new C11152cz(SystemClock.elapsedRealtime(), str, iM30240vf, c8196w, c7088k));
                C11162qa c11162qa = new C11162qa();
                if (cachedSize > 0) {
                    c11162qa.m54796vf(cachedSize);
                }
                c11162qa.m54797vf(z);
                C8621ju.m39958vf(iM30240vf, cachedSize, c7088k, c8196w);
                C8196w c8196w2 = c8196w;
                JSONObject jSONObjectM30245vf = C7279dt.m30245vf(c8196w2, str, iM30240vf, c8196w2.getPlayerType(), c7088k, 0L);
                C7279dt.m30255vf(jSONObjectM30245vf, c8196w.getExtra("EXTRA_PLAY_START"));
                C11151a c11151a = new C11151a(c7088k, C11136po.m54473a(c7088k), jSONObjectM30245vf, c11162qa);
                c11151a.m54729vf(c8196w.getPlayerType() == -1);
                C7279dt.m30230a(c11151a, "play_start");
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m30246vf(final InterfaceC6959vf interfaceC6959vf, final C11152cz.vf vfVar) {
        C7280t.m30256vf().m30257vf(new Runnable() { // from class: com.byazt.bu.dt.4
            @Override // java.lang.Runnable
            public void run() {
                C11152cz c11152cz;
                if (interfaceC6959vf == null || vfVar == null || (c11152cz = (C11152cz) C7279dt.f30546vf.get(interfaceC6959vf)) == null) {
                    return;
                }
                C8196w c8196wM54731dt = c11152cz.m54731dt();
                C7088k c7088kM54732i = c11152cz.m54732i();
                if (c8196wM54731dt == null || c7088kM54732i == null) {
                    return;
                }
                if (!C8070l.m36175vf(c7088kM54732i) || C7115tn.m28847a(c7088kM54732i)) {
                    if (!vfVar.m54746ju()) {
                        C7279dt.m30228a(c7088kM54732i, c8196wM54731dt, vfVar);
                    }
                    C11155g c11155g = new C11155g();
                    c11155g.m54766a(vfVar.m54743h() ? 1 : 0);
                    c11155g.m54768vf(vfVar.m54748lg() ? 1 : 0);
                    c11155g.m54767a(C8076z.m36216vf(c7088kM54732i.m28133ay()).getCachedSize(c8196wM54731dt));
                    long jElapsedRealtime = SystemClock.elapsedRealtime() - c11152cz.m54734vf();
                    c11155g.m54769vf(jElapsedRealtime);
                    JSONObject jSONObjectM30245vf = C7279dt.m30245vf(c8196wM54731dt, c11152cz.m54730a(), c11152cz.m54733t(), c8196wM54731dt.getPlayerType(), c7088kM54732i, jElapsedRealtime);
                    C7279dt.m30255vf(jSONObjectM30245vf, c8196wM54731dt.getExtra("EXTRA_PLAY_START"));
                    C11151a c11151a = new C11151a(c7088kM54732i, C11136po.m54473a(c7088kM54732i), jSONObjectM30245vf, c11155g);
                    c11151a.m54729vf(vfVar.m54746ju());
                    C7279dt.m30230a(c11151a, C7279dt.m30224a(c7088kM54732i, "feed_play"));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static String m30224a(C7088k c7088k, String str) {
        if (c7088k == null || !C11136po.m54583y(c7088k) || !C11136po.m54499g(c7088k)) {
            return str;
        }
        str.hashCode();
        switch (str) {
        }
        return str;
    }

    /* JADX INFO: renamed from: vf */
    public static String m30243vf(InterfaceC6959vf interfaceC6959vf) {
        C11152cz c11152cz;
        if (interfaceC6959vf == null || (c11152cz = f30546vf.get(interfaceC6959vf)) == null) {
            return DXRecyclerLayout.LOAD_MORE_EMPTY;
        }
        String strM54730a = c11152cz.m54730a();
        return TextUtils.isEmpty(strM54730a) ? DXRecyclerLayout.LOAD_MORE_EMPTY : strM54730a;
    }

    /* JADX INFO: renamed from: vf */
    public static void m30247vf(final InterfaceC6959vf interfaceC6959vf, final C11152cz.vf vfVar, final int i) {
        C7280t.m30256vf().m30257vf(new Runnable() { // from class: com.byazt.bu.dt.5
            @Override // java.lang.Runnable
            public void run() {
                C11152cz c11152cz;
                if (interfaceC6959vf == null || vfVar == null || (c11152cz = (C11152cz) C7279dt.f30546vf.get(interfaceC6959vf)) == null) {
                    return;
                }
                C8196w c8196wM54731dt = c11152cz.m54731dt();
                C7088k c7088kM54732i = c11152cz.m54732i();
                if (c8196wM54731dt == null || c7088kM54732i == null) {
                    return;
                }
                long jM54735a = vfVar.m54735a();
                long jM54739dt = vfVar.m54739dt();
                if (jM54739dt <= 0 || jM54735a <= 0) {
                    return;
                }
                C11166y c11166y = new C11166y();
                c11166y.m54812vf(vfVar.m54751t());
                c11166y.m54810a(jM54739dt);
                c11166y.m54811vf(i);
                c11166y.m54813vf(vfVar.m54750qa());
                JSONObject jSONObjectM30245vf = C7279dt.m30245vf(c8196wM54731dt, c11152cz.m54730a(), c11152cz.m54733t(), c8196wM54731dt.getPlayerType(), c7088kM54732i, SystemClock.elapsedRealtime() - c11152cz.m54734vf());
                C7279dt.m30255vf(jSONObjectM30245vf, c8196wM54731dt.getExtra("EXTRA_PLAY_ACTION"));
                C11151a c11151a = new C11151a(c7088kM54732i, C11136po.m54473a(c7088kM54732i), jSONObjectM30245vf, c11166y);
                c11151a.m54729vf(vfVar.m54746ju());
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", jM54735a);
                    jSONObject.put("percent", vfVar.m54742g());
                    C7279dt.m30231a(c11151a, "feed_pause", jSONObject);
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m30227a(final InterfaceC6959vf interfaceC6959vf, final C11152cz.vf vfVar) {
        C7280t.m30256vf().m30257vf(new Runnable() { // from class: com.byazt.bu.dt.6
            @Override // java.lang.Runnable
            public void run() {
                C11152cz c11152cz;
                if (interfaceC6959vf == null || vfVar == null || (c11152cz = (C11152cz) C7279dt.f30546vf.get(interfaceC6959vf)) == null) {
                    return;
                }
                C8196w c8196wM54731dt = c11152cz.m54731dt();
                C7088k c7088kM54732i = c11152cz.m54732i();
                if (c8196wM54731dt == null || c7088kM54732i == null) {
                    return;
                }
                long jM54735a = vfVar.m54735a();
                long jM54739dt = vfVar.m54739dt();
                if (jM54739dt <= 0 || jM54735a <= 0) {
                    return;
                }
                C11165w c11165w = new C11165w();
                c11165w.m54809vf(vfVar.m54751t());
                c11165w.m54808a(jM54739dt);
                JSONObject jSONObjectM30245vf = C7279dt.m30245vf(c8196wM54731dt, c11152cz.m54730a(), c11152cz.m54733t(), c8196wM54731dt.getPlayerType(), c7088kM54732i, SystemClock.elapsedRealtime() - c11152cz.m54734vf());
                C7279dt.m30255vf(jSONObjectM30245vf, c8196wM54731dt.getExtra("EXTRA_PLAY_ACTION"));
                C11151a c11151a = new C11151a(c7088kM54732i, C11136po.m54473a(c7088kM54732i), jSONObjectM30245vf, c11165w);
                c11151a.m54729vf(vfVar.m54746ju());
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", jM54735a);
                    jSONObject.put("percent", vfVar.m54742g());
                    C7279dt.m30231a(c11151a, "feed_continue", jSONObject);
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m30248vf(final InterfaceC6959vf interfaceC6959vf, final C11152cz.vf vfVar, final String str, final int i, final boolean z) {
        C7280t.m30256vf().m30257vf(new Runnable() { // from class: com.byazt.bu.dt.7
            @Override // java.lang.Runnable
            public void run() {
                C11152cz c11152cz;
                if (interfaceC6959vf == null || vfVar == null || (c11152cz = (C11152cz) C7279dt.f30546vf.get(interfaceC6959vf)) == null) {
                    return;
                }
                C8196w c8196wM54731dt = c11152cz.m54731dt();
                C7088k c7088kM54732i = c11152cz.m54732i();
                if (c8196wM54731dt == null || c7088kM54732i == null) {
                    return;
                }
                long jM54735a = vfVar.m54735a();
                long jM54739dt = vfVar.m54739dt();
                if (jM54739dt < 0) {
                    return;
                }
                C11160lg c11160lg = new C11160lg();
                c11160lg.m54787t(vfVar.m54751t());
                c11160lg.m54785dt(jM54739dt);
                c11160lg.m54786t(vfVar.m54744i());
                c11160lg.m54784dt(vfVar.m54761w());
                c11160lg.m54782a(i);
                c11160lg.m54783a(C8076z.m36216vf(c7088kM54732i.m28133ay()).getCachedSize(c8196wM54731dt));
                c11160lg.m54790vf(str);
                JSONArray jSONArrayM54755vf = vfVar.m54755vf();
                if (jSONArrayM54755vf != null) {
                    c11160lg.m54791vf(jSONArrayM54755vf);
                }
                c11160lg.m54789vf(jM54735a);
                c11160lg.m54788vf(vfVar.m54742g());
                c11160lg.m54792vf(z);
                JSONObject jSONObjectM30245vf = C7279dt.m30245vf(c8196wM54731dt, c11152cz.m54730a(), c11152cz.m54733t(), c8196wM54731dt.getPlayerType(), c7088kM54732i, SystemClock.elapsedRealtime() - c11152cz.m54734vf());
                C7279dt.m30255vf(jSONObjectM30245vf, c8196wM54731dt.getExtra("EXTRA_PLAY_START"));
                C11151a c11151a = new C11151a(c7088kM54732i, C11136po.m54473a(c7088kM54732i), jSONObjectM30245vf, c11160lg);
                c11151a.m54729vf(vfVar.m54746ju());
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", jM54735a);
                    jSONObject.put("percent", vfVar.m54742g());
                    C7279dt.m30231a(c11151a, "play_error", jSONObject);
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                }
                C7280t.m30256vf().m30258vf(new Runnable() { // from class: com.byazt.bu.dt.7.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C7279dt.f30546vf.remove(interfaceC6959vf);
                    }
                }, 1000L);
            }
        });
    }

    /* JADX INFO: renamed from: t */
    public static void m30238t(final InterfaceC6959vf interfaceC6959vf, final C11152cz.vf vfVar) {
        C7280t.m30256vf().m30257vf(new Runnable() { // from class: com.byazt.bu.dt.8
            @Override // java.lang.Runnable
            public void run() {
                C11152cz c11152cz;
                if (interfaceC6959vf == null || vfVar == null || (c11152cz = (C11152cz) C7279dt.f30546vf.get(interfaceC6959vf)) == null) {
                    return;
                }
                C8196w c8196wM54731dt = c11152cz.m54731dt();
                C7088k c7088kM54732i = c11152cz.m54732i();
                if (c8196wM54731dt == null || c7088kM54732i == null) {
                    return;
                }
                long jM54735a = vfVar.m54735a();
                long jM54739dt = vfVar.m54739dt();
                C11163t c11163t = new C11163t();
                c11163t.m54802t(vfVar.m54751t());
                c11163t.m54800dt(jM54739dt);
                c11163t.m54798a(vfVar.m54749mj());
                c11163t.m54801t(vfVar.m54763y());
                c11163t.m54799a(C8076z.m36216vf(c7088kM54732i.m28133ay()).getCachedSize(c8196wM54731dt));
                c11163t.m54804vf(jM54735a);
                c11163t.m54803vf(vfVar.m54742g());
                JSONObject jSONObjectM30245vf = C7279dt.m30245vf(c8196wM54731dt, c11152cz.m54730a(), c11152cz.m54733t(), c8196wM54731dt.getPlayerType(), c7088kM54732i, SystemClock.elapsedRealtime() - c11152cz.m54734vf());
                C7279dt.m30255vf(jSONObjectM30245vf, c8196wM54731dt.getExtra("EXTRA_PLAY_START"));
                C11151a c11151a = new C11151a(c7088kM54732i, C11136po.m54473a(c7088kM54732i), jSONObjectM30245vf, c11163t);
                c11151a.m54729vf(vfVar.m54746ju());
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", jM54735a);
                    jSONObject.put("percent", vfVar.m54742g());
                    C7279dt.m30231a(c11151a, "endcard_skip", jSONObject);
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                }
                C7280t.m30256vf().m30258vf(new Runnable() { // from class: com.byazt.bu.dt.8.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C7279dt.f30546vf.remove(interfaceC6959vf);
                    }
                }, 1000L);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m30249vf(final InterfaceC6959vf interfaceC6959vf, final C11152cz.vf vfVar, final Map<String, Object> map, final int i) {
        C7280t.m30256vf().m30257vf(new Runnable() { // from class: com.byazt.bu.dt.9
            @Override // java.lang.Runnable
            public void run() {
                C11152cz c11152cz;
                if (interfaceC6959vf == null || vfVar == null || (c11152cz = (C11152cz) C7279dt.f30546vf.get(interfaceC6959vf)) == null) {
                    return;
                }
                C8196w c8196wM54731dt = c11152cz.m54731dt();
                C7088k c7088kM54732i = c11152cz.m54732i();
                if (c8196wM54731dt == null || c7088kM54732i == null) {
                    return;
                }
                long jM54735a = vfVar.m54735a();
                long jM54739dt = vfVar.m54739dt();
                if (jM54739dt <= 0) {
                    return;
                }
                C11157i c11157i = new C11157i();
                c11157i.m54774a(vfVar.m54751t());
                c11157i.m54777vf(jM54739dt);
                c11157i.m54773a(vfVar.m54741fo());
                c11157i.m54775t(vfVar.m54764z());
                c11157i.m54776vf(i);
                JSONObject jSONObjectM30245vf = C7279dt.m30245vf(c8196wM54731dt, c11152cz.m54730a(), c11152cz.m54733t(), c8196wM54731dt.getPlayerType(), c7088kM54732i, SystemClock.elapsedRealtime() - c11152cz.m54734vf());
                C7279dt.m30255vf(jSONObjectM30245vf, map);
                C11151a c11151a = new C11151a(c7088kM54732i, C11136po.m54473a(c7088kM54732i), jSONObjectM30245vf, c11157i);
                c11151a.m54729vf(vfVar.m54746ju());
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", jM54735a);
                    jSONObject.put("percent", vfVar.m54742g());
                    C8621ju.m39959vf(jM54735a, c7088kM54732i, c8196wM54731dt);
                    C7279dt.m30231a(c11151a, C7279dt.m30224a(c7088kM54732i, "feed_break"), jSONObject);
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                }
                C7279dt.f30546vf.remove(interfaceC6959vf);
            }
        });
    }

    /* JADX INFO: renamed from: dt */
    public static void m30233dt(final InterfaceC6959vf interfaceC6959vf, final C11152cz.vf vfVar) {
        C7280t.m30256vf().m30257vf(new Runnable() { // from class: com.byazt.bu.dt.10
            @Override // java.lang.Runnable
            public void run() {
                C11152cz.vf vfVar2;
                InterfaceC6959vf interfaceC6959vf2 = interfaceC6959vf;
                if (interfaceC6959vf2 == null || (vfVar2 = vfVar) == null) {
                    return;
                }
                C7279dt.m30235i(interfaceC6959vf2, vfVar2);
                C11152cz c11152cz = (C11152cz) C7279dt.f30546vf.get(interfaceC6959vf);
                if (c11152cz == null) {
                    return;
                }
                C8196w c8196wM54731dt = c11152cz.m54731dt();
                C7088k c7088kM54732i = c11152cz.m54732i();
                if (c8196wM54731dt == null || c7088kM54732i == null) {
                    return;
                }
                long jM54735a = vfVar.m54735a();
                long jM54739dt = vfVar.m54739dt();
                if (jM54739dt <= 0) {
                    return;
                }
                C11161mj c11161mj = new C11161mj();
                c11161mj.m54793a(vfVar.m54751t());
                c11161mj.m54795vf(jM54739dt);
                c11161mj.m54794vf(vfVar.m54764z());
                JSONObject jSONObjectM30245vf = C7279dt.m30245vf(c8196wM54731dt, c11152cz.m54730a(), c11152cz.m54733t(), c8196wM54731dt.getPlayerType(), c7088kM54732i, SystemClock.elapsedRealtime() - c11152cz.m54734vf());
                C7279dt.m30255vf(jSONObjectM30245vf, c8196wM54731dt.getExtra("EXTRA_PLAY_ACTION"));
                C11151a c11151a = new C11151a(c7088kM54732i, C11136po.m54473a(c7088kM54732i), jSONObjectM30245vf, c11161mj);
                c11151a.m54729vf(vfVar.m54746ju());
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", jM54735a);
                    jSONObject.put("percent", vfVar.m54742g());
                    C8621ju.m39959vf(jM54735a, c7088kM54732i, c8196wM54731dt);
                    C7279dt.m30231a(c11151a, C7279dt.m30224a(c7088kM54732i, "feed_over"), jSONObject);
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                }
                C7279dt.f30546vf.remove(interfaceC6959vf);
            }
        });
    }

    /* JADX INFO: renamed from: i */
    public static void m30235i(final InterfaceC6959vf interfaceC6959vf, final C11152cz.vf vfVar) {
        C7280t.m30256vf().m30257vf(new Runnable() { // from class: com.byazt.bu.dt.11
            @Override // java.lang.Runnable
            public void run() {
                C11152cz.vf vfVar2;
                if (interfaceC6959vf == null || (vfVar2 = vfVar) == null) {
                    return;
                }
                if (vfVar2.m54747l() > 0) {
                    C11152cz c11152cz = (C11152cz) C7279dt.f30546vf.get(interfaceC6959vf);
                    if (c11152cz == null) {
                        return;
                    }
                    C8196w c8196wM54731dt = c11152cz.m54731dt();
                    C7088k c7088kM54732i = c11152cz.m54732i();
                    if (c8196wM54731dt == null || c7088kM54732i == null) {
                        return;
                    }
                    long jM54739dt = vfVar.m54739dt();
                    if (jM54739dt <= 0) {
                        return;
                    }
                    C11156h c11156h = new C11156h();
                    c11156h.m54772vf(vfVar.m54751t());
                    c11156h.m54770a(jM54739dt);
                    c11156h.m54771vf(vfVar.m54747l());
                    JSONObject jSONObjectM30245vf = C7279dt.m30245vf(c8196wM54731dt, c11152cz.m54730a(), c11152cz.m54733t(), c8196wM54731dt.getPlayerType(), c7088kM54732i, SystemClock.elapsedRealtime() - c11152cz.m54734vf());
                    C7279dt.m30255vf(jSONObjectM30245vf, c8196wM54731dt.getExtra("EXTRA_PLAY_ACTION"));
                    C11151a c11151a = new C11151a(c7088kM54732i, C11136po.m54473a(c7088kM54732i), jSONObjectM30245vf, c11156h);
                    c11151a.m54729vf(vfVar.m54746ju());
                    C7279dt.m30230a(c11151a, "play_buffer");
                    return;
                }
                C8826qa.m41136vf("VideoEventManager", "Cancel log report when buffer count is 0");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m30230a(C11151a c11151a, String str) {
        m30231a(c11151a, str, (JSONObject) null);
    }

    /* JADX INFO: renamed from: i */
    private static boolean m30236i(C11151a c11151a) {
        C7088k c7088kM54728vf;
        C7762a c7762aM28208fy;
        if (c11151a == null || !c11151a.m54726i() || (c7088kM54728vf = c11151a.m54728vf()) == null || (c7762aM28208fy = c7088kM54728vf.m28208fy()) == null) {
            return false;
        }
        String strMo28808cp = c7762aM28208fy.mo28808cp();
        if (TextUtils.isEmpty(strMo28808cp)) {
            return false;
        }
        try {
            JSONArray jSONArray = new JSONArray(strMo28808cp);
            int length = jSONArray.length();
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArray.getJSONObject(i).optString("name");
                if ("content_did".equalsIgnoreCase(strOptString)) {
                    z = true;
                } else if ("content_utmsource".equalsIgnoreCase(strOptString)) {
                    z2 = true;
                } else if ("content_sdk_version".equalsIgnoreCase(strOptString)) {
                    z3 = true;
                }
            }
            return z && z2 && z3;
        } catch (JSONException e) {
            e.getMessage();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m30231a(final C11151a c11151a, String str, JSONObject jSONObject) {
        if (c11151a == null) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (c11151a.m54726i() && !TextUtils.isEmpty(c11151a.m54724a()) && !m30236i(c11151a)) {
            String strM54724a = c11151a.m54724a();
            strM54724a.hashCode();
            switch (strM54724a) {
                case "stream":
                case "embeded_ad":
                case "draw_ad":
                    str = "customer_".concat(String.valueOf(str));
                    break;
            }
        }
        C7278a.m30217vf(str, c11151a.m54728vf());
        C8567dt.m39497vf(c11151a.m54728vf(), c11151a.m54724a(), str, jSONObject, new InterfaceC10342vf() { // from class: com.byazt.bu.dt.2
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject2) throws JSONException {
                JSONObject jSONObjectM54727t = c11151a.m54727t();
                if (c11151a.m54725dt() != null) {
                    c11151a.m54725dt().mo54765a_(jSONObjectM54727t);
                }
                jSONObject2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObjectM54727t.toString());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m30228a(final C7088k c7088k, final C8196w c8196w, final C11152cz.vf vfVar) {
        C10944h.m53426vf().m53441a(new InterfaceC7545vf() { // from class: com.byazt.bu.dt.3
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("service_duration", C7279dt.m30237t(c8196w));
                jSONObject.put("player_duration", vfVar.m54739dt());
                jSONObject.put("cache_path_type", C8076z.m36211dt());
                jSONObject.put("url", c8196w.getUrl());
                jSONObject.put(FileProvider.ATTR_PATH, C7279dt.m30232dt(c8196w));
                jSONObject.put("player_type", c8196w.getPlayerType());
                return C10935a.m53374a().m53397vf("pangle_video_play_state").m53395vf(C11136po.m54586z(c7088k)).m53378a(jSONObject.toString());
            }
        }, "pangle_video_play_state");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static long m30237t(C8196w c8196w) {
        if (c8196w == null) {
            return 0L;
        }
        InterfaceC9638i videoH265 = c8196w.isH265() ? c8196w.getVideoH265() : c8196w.getVideoH264();
        if (videoH265 != null) {
            return Double.valueOf(videoH265.getVideo_duration() * 1000.0d).longValue();
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public static String m30232dt(C8196w c8196w) {
        return new File(c8196w.getCacheParentDir(), c8196w.getFileNameKey()).getAbsolutePath();
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C8196w m30223a(InterfaceC6959vf interfaceC6959vf) {
        if (interfaceC6959vf == null) {
            return null;
        }
        C11152cz c11152cz = f30546vf.get(interfaceC6959vf);
        if (c11152cz == null) {
            return null;
        }
        return c11152cz.m54731dt();
    }

    /* JADX INFO: renamed from: vf */
    public static void m30255vf(JSONObject jSONObject, Object obj) {
        if (jSONObject == null) {
            return;
        }
        Map map = null;
        try {
            if (obj instanceof Map) {
                map = (Map) obj;
            }
        } catch (Exception unused) {
        }
        if (map != null) {
            try {
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
            } catch (JSONException e) {
                C8826qa.m41139vf(e);
            }
        }
    }
}
