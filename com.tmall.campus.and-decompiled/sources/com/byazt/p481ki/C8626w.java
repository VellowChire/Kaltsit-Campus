package com.byazt.p481ki;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p281bi.C7239a;
import com.byazt.p399gv.C8075y;
import com.byazt.p505ln.C8826qa;
import com.byazt.p562oh.C9288a;
import com.byazt.p562oh.C9289dt;
import com.byazt.p562oh.C9290i;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9420y;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p794yq.C10940a;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11144vf;
import com.byazt.xjb.C10735vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import com.ubixnow.ooooo.oO00OOOo;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;
import p1609qm.p1610qm.p1611qm.C25842a;

/* JADX INFO: renamed from: com.byazt.ki.w */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_IGNORE_BACKGROUND_RENDERSTALL, 80})
public class C8626w implements InterfaceC8624t, C11144vf.a, Function {
    public static final int INIT_FAIL = -1;
    public static final int INIT_SUCCESS = 0;

    /* JADX INFO: renamed from: t */
    public Function<SparseArray<Object>, Object> f38250t;

    /* JADX INFO: renamed from: vf */
    public AtomicBoolean f38251vf = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a */
    public AtomicBoolean f38249a = new AtomicBoolean(false);

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        switch (((Integer) sparseArray.get(0)).intValue()) {
            case 1:
                init((Context) sparseArray.get(1), (Function) sparseArray.get(2));
                return null;
            case 2:
                return Boolean.valueOf(isPitayaEnvAvailable());
            case 3:
                return Boolean.valueOf(isPitayaInitSuccess());
            case 4:
                runTask((String) sparseArray.get(1), (JSONObject) sparseArray.get(2), (Function) sparseArray.get(3));
                return null;
            case 5:
                onAppLogEvent((String) sparseArray.get(1), (JSONObject) sparseArray.get(2));
                return null;
            case 6:
                queryPackage((String) sparseArray.get(1), (Function) sparseArray.get(2));
                return null;
            default:
                return null;
        }
    }

    @Override // com.byazt.p817zn.C11144vf.a
    public void onAppExit() {
    }

    @Override // com.byazt.p817zn.C11144vf.a
    public void onAppStart() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m39976vf(long j, C8620i c8620i) {
        C10944h.m53426vf().m53466vf(j, c8620i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m39975vf() {
        C11144vf c11144vfM44932t = C9420y.m44864qa().m44932t();
        if (c11144vfM44932t != null) {
            c11144vfM44932t.m54668vf(this);
        }
    }

    /* JADX INFO: renamed from: a */
    private Function<SparseArray<Object>, Object> m39971a() {
        Function<SparseArray<Object>, Object> functionM44359vf = C9390c.m44359vf(10003);
        if (functionM44359vf != null && isPitayaInitSuccess()) {
            return functionM44359vf;
        }
        return null;
    }

    @Override // com.byazt.p817zn.C11144vf.a
    public void onAppForeground() {
        Function<SparseArray<Object>, Object> functionM39971a;
        try {
            if (C9420y.m44864qa().m44899gn() || (functionM39971a = m39971a()) == null) {
                return;
            }
            functionM39971a.apply(C9289dt.m43885vf().m43888vf(1008).m43890vf(Void.class).m43889vf(36, 0).m43887a());
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    @Override // com.byazt.p817zn.C11144vf.a
    public void onAppBackground() {
        Function<SparseArray<Object>, Object> functionM39971a;
        try {
            if (C9420y.m44864qa().m44899gn() || (functionM39971a = m39971a()) == null) {
                return;
            }
            functionM39971a.apply(C9289dt.m43885vf().m43888vf(1008).m43890vf(Void.class).m43889vf(36, 1).m43887a());
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    @Override // com.byazt.p481ki.InterfaceC8624t
    public boolean isPitayaInitSuccess() {
        return this.f38249a.get();
    }

    @Override // com.byazt.p481ki.InterfaceC8624t
    public void runTask(String str, JSONObject jSONObject, Function<SparseArray<Object>, Object> function) {
        Function<SparseArray<Object>, Object> functionM44359vf = C9390c.m44359vf(10003);
        if (functionM44359vf == null) {
            if (function != null) {
                function.apply(C9289dt.m43885vf().m43888vf(8).m43890vf(Void.class).m43889vf(-99999979, C9290i.m43891vf().m43893vf(-6).m43896vf(false).m43895vf("predict bridge is null").m43894vf(C9289dt.m43885vf().m43889vf(5, str).m43887a()).m43892a()).m43887a());
                return;
            }
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("run_package_start", System.currentTimeMillis());
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        functionM44359vf.apply(C9289dt.m43885vf().m43888vf(1003).m43890vf(Void.class).m43889vf(25, str).m43889vf(26, jSONObject).m43889vf(1, function).m43889vf(37, jSONObject2).m43887a());
    }

    /* JADX INFO: renamed from: vf */
    private boolean m39978vf(String str) {
        JSONArray jSONArrayM52416wm;
        if (!TextUtils.isEmpty(str) && (jSONArrayM52416wm = C9390c.m44357a().m52416wm()) != null && jSONArrayM52416wm.length() != 0) {
            for (int i = 0; i < jSONArrayM52416wm.length(); i++) {
                String strOptString = jSONArrayM52416wm.optString(i);
                if (!TextUtils.isEmpty(strOptString) && strOptString.equals(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.byazt.p481ki.InterfaceC8624t
    public void onAppLogEvent(final String str, final JSONObject jSONObject) {
        final Function<SparseArray<Object>, Object> functionM39971a;
        if (jSONObject != null && m39978vf(str) && (functionM39971a = m39971a()) != null && isPitayaInitSuccess()) {
            C8075y.m36204vf(new AbstractRunnableC10183mj("csj-pita-log") { // from class: com.byazt.ki.w.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        functionM39971a.apply(C9289dt.m43885vf().m43888vf(1002).m43890vf(Void.class).m43889vf(23, str).m43889vf(24, jSONObject.toString()).m43887a());
                    } catch (Exception e) {
                        C8826qa.m41139vf(e);
                    }
                }
            });
        }
    }

    @Override // com.byazt.p481ki.InterfaceC8624t
    public void init(Context context, final Function<SparseArray<Object>, Object> function) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Function<SparseArray<Object>, Object> functionM44359vf = C9390c.m44359vf(10003);
        if (functionM44359vf == null) {
            if (function != null) {
                function.apply(C9289dt.m43885vf().m43888vf(-1).m43890vf(Void.class).m43887a());
                return;
            }
            return;
        }
        if (isPitayaInitSuccess()) {
            if (function != null) {
                function.apply(C9289dt.m43885vf().m43888vf(0).m43890vf(Void.class).m43887a());
                return;
            }
            return;
        }
        try {
            if (this.f38251vf.compareAndSet(false, true)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(oO00OOOo.OooO0OO, "1371");
                jSONObject.put("channel", C9414td.f41937y);
                jSONObject.put("core_api_version", C9414td.f41932i);
                jSONObject.put("core_plugin_version", "7.6.1.1");
                jSONObject.put("debug", false);
                jSONObject.put(C25842a.f78984d, true);
                jSONObject.put("download_concurrency", 2);
                jSONObject.put("py_concurrency", 2);
                jSONObject.put("provide_applog", true);
                jSONObject.put("sdk_session_id", C10940a.f49818vf);
                m39973t();
                functionM44359vf.apply(C9289dt.m43886vf(C7715vf.m33669vf().m33677vf(21, jSONObject).m33677vf(22, context).m33677vf(38, this.f38250t).m33677vf(1, new AbstractC8627y() { // from class: com.byazt.ki.w.2
                    @Override // com.byazt.p481ki.AbstractC8627y
                    /* JADX INFO: renamed from: vf */
                    public PluginValueSet mo39979vf(int i, C8620i c8620i) {
                        C8626w.this.f38249a.set(c8620i.m39947vf());
                        if (!c8620i.m39947vf()) {
                            if (c8620i.m39946a() != null) {
                                C8826qa.m41125dt("pitaya_ext_plugin", "pit error:" + c8620i.m39946a().toString());
                            }
                            Function function2 = function;
                            if (function2 != null) {
                                function2.apply(C9289dt.m43885vf().m43888vf(-1).m43890vf(Void.class).m43887a());
                            }
                        } else {
                            Function function3 = function;
                            if (function3 != null) {
                                function3.apply(C9289dt.m43885vf().m43888vf(0).m43890vf(Void.class).m43887a());
                            }
                            C8626w.this.m39975vf();
                        }
                        C8626w.this.m39976vf(System.currentTimeMillis() - jCurrentTimeMillis, c8620i);
                        return super.mo39979vf(i, c8620i);
                    }
                }).m33677vf(13, C10182i.m49726vf()).m33673a().sparseArray()).m43888vf(1001).m43890vf(Void.class).m43887a());
            }
        } catch (Throwable th) {
            C8826qa.m41125dt("pitaya_ext_plugin", "pit#initPit:" + th.getMessage());
            if (function != null) {
                function.apply(C9289dt.m43885vf().m43888vf(-1).m43890vf(Void.class).m43887a());
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private void m39973t() {
        if (this.f38250t == null) {
            this.f38250t = new AbstractC8627y() { // from class: com.byazt.ki.w.3
                @Override // com.byazt.p481ki.AbstractC8627y, com.byazt.ezw.AbstractC7729dt
                public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
                    JSONObject jSONObject;
                    try {
                        JSONObject jSONObjectM39941vf = C8618fo.m39941vf(pluginValueSet, 10);
                        if (jSONObjectM39941vf == null) {
                            C9288a c9288a = new C9288a((SparseArray) pluginValueSet.objectValue(-99999979, SparseArray.class));
                            if (c9288a.m43882dt() != null) {
                                jSONObjectM39941vf = C8618fo.m39941vf(c9288a.m43882dt(), 10);
                            }
                        }
                        if (jSONObjectM39941vf == null) {
                            return (T) C9289dt.m43885vf().m43889vf(37, new JSONObject()).m43887a();
                        }
                        switch (i) {
                            case 1:
                                C8625vf.m39967vf().m39970vf(jSONObjectM39941vf.optString("module"), jSONObjectM39941vf.optString("key"), jSONObjectM39941vf.optString("value"), C10735vf.m52726dt());
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("success", true);
                                return (T) C9289dt.m43885vf().m43889vf(37, jSONObject2).m43887a();
                            case 2:
                                String strOptString = jSONObjectM39941vf.optString("module");
                                String strOptString2 = jSONObjectM39941vf.optString("key");
                                String strM39969vf = C8625vf.m39967vf().m39969vf(strOptString, strOptString2, C10735vf.m52726dt());
                                JSONObject jSONObject3 = new JSONObject();
                                jSONObject3.put(strOptString2, strM39969vf);
                                return (T) C9289dt.m43885vf().m43889vf(37, jSONObject3).m43887a();
                            case 3:
                                C8625vf.m39967vf().m39970vf(jSONObjectM39941vf.optString("module"), jSONObjectM39941vf.optString("key"), BiddingConst.ADN_ID.OTHER, C10735vf.m52726dt());
                                JSONObject jSONObject4 = new JSONObject();
                                jSONObject4.put("success", true);
                                return (T) C9289dt.m43885vf().m43889vf(37, jSONObject4).m43887a();
                            case 4:
                                String strOptString3 = jSONObjectM39941vf.optString("module", jSONObjectM39941vf.optString("table"));
                                String strOptString4 = jSONObjectM39941vf.optString("key");
                                String strM39969vf2 = C8625vf.m39967vf().m39969vf(strOptString3, strOptString4, C10735vf.m52726dt());
                                JSONObject jSONObject5 = new JSONObject();
                                jSONObject5.put(strOptString4, strM39969vf2);
                                return (T) C9289dt.m43885vf().m43889vf(37, jSONObject5).m43887a();
                            case 5:
                                String strOptString5 = jSONObjectM39941vf.optString("module", jSONObjectM39941vf.optString("table"));
                                String strOptString6 = jSONObjectM39941vf.optString("key");
                                String strOptString7 = jSONObjectM39941vf.optString("value");
                                if (!TextUtils.isEmpty(strOptString5) && !TextUtils.isEmpty(strOptString6)) {
                                    C8625vf.m39967vf().m39970vf(strOptString5, strOptString6, strOptString7, C10735vf.m52726dt());
                                    jSONObject = new JSONObject();
                                    jSONObject.put("success", true);
                                } else {
                                    jSONObject = new JSONObject();
                                    jSONObject.put("success", false);
                                }
                                return (T) C9289dt.m43885vf().m43889vf(37, jSONObject).m43887a();
                            case 6:
                                C8625vf.m39967vf().m39970vf(jSONObjectM39941vf.optString("module", jSONObjectM39941vf.optString("table")), jSONObjectM39941vf.optString("key"), BiddingConst.ADN_ID.OTHER, C10735vf.m52726dt());
                                JSONObject jSONObject6 = new JSONObject();
                                jSONObject6.put("success", true);
                                return (T) C9289dt.m43885vf().m43889vf(37, jSONObject6).m43887a();
                            default:
                                return (T) super.applyFunction(i, pluginValueSet, cls);
                        }
                    } catch (JSONException e) {
                        C8826qa.m41139vf(e);
                        return (T) C9289dt.m43885vf().m43889vf(37, new JSONObject()).m43887a();
                    }
                }
            };
        }
    }

    @Override // com.byazt.p481ki.InterfaceC8624t
    public boolean isPitayaEnvAvailable() {
        int i;
        if (!C9414td.m44760vf() || (i = Build.VERSION.SDK_INT) < 28) {
            return false;
        }
        if (isColorOS() && i == 29) {
            return false;
        }
        return C7239a.m29907a(C9390c.m44357a().m52431yq());
    }

    public boolean isColorOS() {
        String str = Build.MANUFACTURER;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.toLowerCase().contains("oppo") || str.toLowerCase().contains("realme");
    }

    @Override // com.byazt.p481ki.InterfaceC8624t
    public void queryPackage(String str, Function<SparseArray<Object>, Object> function) {
        Function<SparseArray<Object>, Object> functionM44359vf = C9390c.m44359vf(10003);
        if (functionM44359vf != null) {
            C7715vf c7715vfM33669vf = C7715vf.m33669vf();
            c7715vfM33669vf.m33677vf(1, function);
            c7715vfM33669vf.m33678vf(25, str);
            functionM44359vf.apply(C9289dt.m43886vf(c7715vfM33669vf.m33673a().sparseArray()).m43888vf(1004).m43890vf(Void.class).m43887a());
        }
    }
}
