package com.byazt.p575oy;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import com.ali.user.open.tbauth.TbAuthConstants;
import com.anythink.core.common.p119f.C4582g;
import com.anythink.core.common.p119f.C4592q;
import com.byazt.bhf.C7231w;
import com.byazt.cti.C7427vf;
import com.byazt.cxp.C7460a;
import com.byazt.cxp.C7461dt;
import com.byazt.cxp.C7462i;
import com.byazt.cxp.C7463t;
import com.byazt.cxp.C7464vf;
import com.byazt.cxp.C7465w;
import com.byazt.etf.C7709t;
import com.byazt.gpz.C8037a;
import com.byazt.hel.C8120w;
import com.byazt.mad.C8890a;
import com.byazt.nqo.C9199dt;
import com.byazt.nqo.C9205t;
import com.byazt.nqo.C9206vf;
import com.byazt.nqo.C9209z;
import com.byazt.nrl.C9210a;
import com.byazt.ogx.C9285a;
import com.byazt.p271az.C7058a;
import com.byazt.p271az.C7067da;
import com.byazt.p271az.C7071dt;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7100o;
import com.byazt.p271az.C7101oi;
import com.byazt.p271az.C7110s;
import com.byazt.p271az.C7118vf;
import com.byazt.p271az.C7120wh;
import com.byazt.p271az.C7125y;
import com.byazt.p278bf.C7172g;
import com.byazt.p278bf.C7176vf;
import com.byazt.p326dk.C7520a;
import com.byazt.p331dq.InterfaceC7545vf;
import com.byazt.p334dt.C7555a;
import com.byazt.p346eh.C7632vf;
import com.byazt.p364fe.C7762a;
import com.byazt.p374fr.C7870a;
import com.byazt.p378fv.C7906z;
import com.byazt.p397gs.C8057vf;
import com.byazt.p399gv.C8067g;
import com.byazt.p406hd.C8111vf;
import com.byazt.p417hp.C8145t;
import com.byazt.p443ip.C8391vf;
import com.byazt.p445ir.C8395a;
import com.byazt.p466jq.C8554t;
import com.byazt.p468js.C8567dt;
import com.byazt.p468js.C8573vf;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8831vf;
import com.byazt.p505ln.C8832w;
import com.byazt.p545nl.PluginConstants;
import com.byazt.p562oh.C9289dt;
import com.byazt.p562oh.C9291t;
import com.byazt.p568on.C9321a;
import com.byazt.p575oy.C9420y;
import com.byazt.p575oy.InterfaceC9408p;
import com.byazt.p595pw.C9530i;
import com.byazt.p604qe.C9572a;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9809i;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p649se.C9907w;
import com.byazt.p670ta.C10096vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p682tq.AbstractC10149vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p699ui.C10219vf;
import com.byazt.p720vi.AbstractC10337dt;
import com.byazt.p720vi.C10338i;
import com.byazt.p720vi.C10339t;
import com.byazt.p744wk.C10465vf;
import com.byazt.p763xd.C10666g;
import com.byazt.p763xd.C10673y;
import com.byazt.p763xd.InterfaceC10667i;
import com.byazt.p767xh.C10726dt;
import com.byazt.p794yq.C10940a;
import com.byazt.p794yq.C10944h;
import com.byazt.p805zb.C11048a;
import com.byazt.p805zb.C11049vf;
import com.byazt.p809zf.C11065a;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11116dt;
import com.byazt.p817zn.C11117e;
import com.byazt.p817zn.C11118f;
import com.byazt.p817zn.C11119fj;
import com.byazt.p817zn.C11120fo;
import com.byazt.p817zn.C11128lg;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11150z;
import com.byazt.p817zn.DeviceUtils;
import com.byazt.pny.C9503dt;
import com.byazt.pny.C9505t;
import com.byazt.pny.C9507w;
import com.byazt.rfk.AbstractC9741dt;
import com.byazt.rfk.C9742i;
import com.byazt.rfk.InterfaceC9740a;
import com.byazt.ryk.C9854vf;
import com.byazt.rzg.EnumC9862a;
import com.byazt.ski.C9944a;
import com.byazt.wft.C10436a;
import com.byazt.wft.C10438t;
import com.byazt.wwl.C10582vf;
import com.byazt.yly.C10935a;
import com.byazt.yly.InterfaceC10936vf;
import com.byazt.yvs.C11009t;
import com.byazt.yvs.C11012y;
import com.byazt.zmq.C11102dt;
import com.byazt.zmq.C11103i;
import com.byazt.zmq.InterfaceC11101a;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.kwad.sdk.api.core.RequestParamsUtils;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import com.mobile.auth.gatewayauth.Constant;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_framework.MUSAppMonitor;
import com.taobao.android.weex_framework.adapter.IWeex2ExceptionAdapter;
import com.ubixnow.ooooo.o0O0o;
import com.ubixnow.ooooo.ooOOO0Oo;
import java.io.IOException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.oy.e */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 37, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_MTU})
public class C9394e implements InterfaceC9408p<C8573vf> {

    /* JADX INFO: renamed from: a */
    public static final AtomicInteger f41637a = new AtomicInteger(0);

    /* JADX INFO: renamed from: t */
    public static final AtomicInteger f41638t = new AtomicInteger(0);

    /* JADX INFO: renamed from: dt */
    public AtomicLong f41639dt = new AtomicLong(0);

    /* JADX INFO: renamed from: vf */
    public final Context f41640vf;

    /* JADX INFO: renamed from: a */
    private boolean m44393a(int i) {
        return i == 3 || i == 4;
    }

    public C9394e(Context context) {
        this.f41640vf = context;
    }

    /* JADX INFO: renamed from: vf */
    public JSONObject m44455vf(C7762a c7762a, C7101oi c7101oi, int i, boolean z, int i2, boolean z2) {
        return m44456vf(c7762a, c7101oi, i, z, i2, z2, (String) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0053  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private JSONObject m44407vf(C7101oi c7101oi) {
        C9206vf.vf vfVarM43410a;
        boolean z;
        boolean z2;
        boolean z3;
        CharSequence title;
        JSONObject jSONObject = new JSONObject();
        boolean z4 = false;
        if (c7101oi != null) {
            try {
                if (TextUtils.isEmpty(c7101oi.f29443tn) || (vfVarM43410a = C9206vf.m43410a(c7101oi.f29443tn)) == null) {
                    z = false;
                    z3 = false;
                } else {
                    z = true;
                    if (TextUtils.isEmpty(vfVarM43410a.f40993vf)) {
                        z2 = false;
                    } else {
                        jSONObject.put("top_page_title", vfVarM43410a.f40993vf);
                        z2 = true;
                    }
                    if (TextUtils.isEmpty(vfVarM43410a.f40988a)) {
                        z3 = false;
                    } else {
                        jSONObject.put("top_page_name", vfVarM43410a.f40988a);
                        z3 = true;
                    }
                    if (TextUtils.isEmpty(vfVarM43410a.f40992t)) {
                        z = false;
                    } else {
                        jSONObject.put("t_name", vfVarM43410a.f40992t);
                    }
                    z4 = z2;
                }
            } catch (Throwable th) {
                C8826qa.m41128t("NetApiImpl", "buildFeatureRequestBody error: ", th);
                return jSONObject;
            }
        }
        if (z4 && z3 && z) {
            return jSONObject;
        }
        Activity activity = null;
        if (C9420y.m44864qa().m44932t() != null && C9420y.m44864qa().m44932t().m54665vf() != null) {
            activity = C9420y.m44864qa().m44932t().m54665vf().get();
        }
        if (activity != null) {
            if (!z4 || !z3) {
                C9209z.m43435vf(activity);
                if (!z4 && (title = activity.getTitle()) != null && title.length() > 0) {
                    jSONObject.put("top_page_title", title.toString());
                }
                if (!z3) {
                    jSONObject.put("top_page_name", activity.getClass().getName());
                }
            }
            if (!z) {
                try {
                    String strM43312w = C9199dt.m43312w();
                    if (!TextUtils.isEmpty(strM43312w)) {
                        jSONObject.put("t_name", strM43312w);
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002a A[Catch: all -> 0x0026, TryCatch #4 {all -> 0x0026, blocks: (B:4:0x0017, B:6:0x0021, B:9:0x002a, B:12:0x0033), top: B:194:0x0017 }] */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JSONObject m44456vf(C7762a c7762a, C7101oi c7101oi, int i, boolean z, int i2, boolean z2, String str) {
        String strM28628a;
        String str2;
        int i3;
        String str3;
        String str4;
        boolean z3;
        String str5;
        String str6;
        JSONObject jSONObjectM44407vf;
        JSONObject jSONObjectM47350a;
        int andSet;
        String strM54559vf;
        int i4;
        JSONObject jSONObject = new JSONObject();
        if (c7101oi != null) {
            try {
                if (!TextUtils.isEmpty(c7101oi.m28628a())) {
                    strM28628a = c7101oi.m28628a();
                } else {
                    strM28628a = !TextUtils.isEmpty(str) ? str : C11136po.m54522mj();
                }
                if (c7762a != null) {
                    try {
                        if (c7762a.mo28822p() != null) {
                            int iM36517vf = C8120w.m36517vf(c7762a.mo28822p());
                            if (iM36517vf == 1) {
                                jSONObject.put("req_type", 1);
                            } else if (iM36517vf == 3) {
                                jSONObject.put("req_type", 3);
                            } else {
                                jSONObject.put("req_type", -1);
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        str2 = strM28628a;
                        m44434vf(str2, c7762a, th);
                        return jSONObject;
                    }
                }
                if (i == 7) {
                    if (c7101oi != null && (i4 = c7101oi.f29444vf) > 0) {
                        jSONObject.put("req_type", i4);
                    }
                    if (c7101oi != null && !TextUtils.isEmpty(c7101oi.f29442t)) {
                        jSONObject.put("pre_sessions", c7101oi.f29442t);
                        jSONObject.put("play_again_count", c7101oi.f29430dt);
                    }
                } else if (i == 8 && c7101oi != null && (i3 = c7101oi.f29444vf) > 0) {
                    jSONObject.put("req_type", i3);
                }
                try {
                    String strM31765i = C7462i.m31753vf().m31765i();
                    String strM31777w = C7462i.m31753vf().m31777w();
                    JSONObject jSONObject2 = new JSONObject();
                    if (!TextUtils.isEmpty(strM31765i)) {
                        jSONObject2.putOpt("version", strM31765i);
                    }
                    if (c7762a != null) {
                        strM54559vf = C11136po.m54559vf(c7762a.mo28809cz());
                        if (!TextUtils.isEmpty(strM54559vf)) {
                            jSONObject2.put("external_ab_vid", strM54559vf);
                        }
                    } else {
                        strM54559vf = null;
                    }
                    if (!TextUtils.isEmpty(strM31777w)) {
                        jSONObject2.putOpt(RemoteMessageConst.MessageBody.PARAM, strM31777w);
                    }
                    if (!TextUtils.isEmpty(strM31765i) || !TextUtils.isEmpty(strM54559vf) || !TextUtils.isEmpty(strM31777w)) {
                        jSONObject.put("abtest", jSONObject2);
                    }
                } catch (Throwable unused) {
                }
                if (i2 == 5 && (andSet = f41638t.getAndSet(0)) > 0) {
                    jSONObject.put("throttle_count", andSet);
                }
                try {
                    jSONObject.put("request_id", strM28628a);
                    if (z2) {
                        jSONObject.put("exemption_req", 1);
                    }
                    jSONObject.put("ad_sdk_version", C9414td.f41932i);
                    jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, "7.6.1.1");
                    jSONObject.put("is_plugin", C9414td.m44760vf());
                    jSONObject.put("sdk_boost_type", C10096vf.m49112i());
                    jSONObject.put("is_use_tt_video", C9414td.m44756i() ? 1 : 2);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C9285a c9285aM43852vf = C9285a.m43852vf();
                    int iM43861t = c9285aM43852vf.m43861t();
                    jSONObject.put("live_sdk_status", iM43861t);
                    jSONObject.put("live_auth_status", c9285aM43852vf.m43858i());
                    jSONObject.put("live_sdk_config", c9285aM43852vf.m43877y());
                    jSONObject.put("live_ad_click_count", c9285aM43852vf.m43875w());
                    C9420y.m44864qa().m44910l();
                    if (iM43861t != 2) {
                        try {
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            str4 = strM28628a;
                            try {
                                jSONObject.put(ooOOO0Oo.OooO, jElapsedRealtime - Process.getStartElapsedRealtime());
                                jSONObject.put("live_last_init_time", jElapsedRealtime - c9285aM43852vf.m43857g());
                            } catch (Throwable th2) {
                                th = th2;
                                str2 = str4;
                                m44434vf(str2, c7762a, th);
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            str4 = strM28628a;
                            str2 = str4;
                            m44434vf(str2, c7762a, th);
                        }
                    } else {
                        str4 = strM28628a;
                    }
                    try {
                        jSONObject.put("csj_type", C9420y.m44864qa().m44920mp() ? 1 : 0);
                        jSONObject.put("pma_data", C8111vf.m36471vf().m36472a());
                        String strM43860mj = c9285aM43852vf.m43860mj();
                        if (!TextUtils.isEmpty(strM43860mj)) {
                            jSONObject.put("live_plugin_version", strM43860mj);
                        }
                        c7101oi.m28633vf("liveInfo", System.currentTimeMillis() - jCurrentTimeMillis, i2 == 5);
                        jSONObject.put("source_type", "app");
                        jSONObject.put("logsdk_version", C7461dt.m31667vf().m31686i(i));
                        jSONObject.put("app", DeviceUtils.m54190vf(i, i2 == 4 || i2 == 5));
                        JSONObject jSONObjectM31829vf = C7464vf.m31829vf(this.f41640vf, i);
                        if (jSONObjectM31829vf != null) {
                            if (!C9390c.m44357a().m52259fc() && !C7172g.m29369a()) {
                                jSONObjectM31829vf.remove("free_space");
                            }
                            if (c7762a != null && c7762a.mo28819lg() > 0) {
                                jSONObjectM31829vf.put(Constant.PROTOCOL_WEB_VIEW_ORIENTATION, c7762a.mo28819lg());
                            }
                            if (C7461dt.m31667vf().m31694mj(i)) {
                                jSONObjectM31829vf.put("wifi_signal", "unknown");
                                jSONObjectM31829vf.put("cellular_signal", "unknown");
                            } else {
                                jSONObjectM31829vf.put("wifi_signal", DeviceUtils.m54188vf(0));
                                jSONObjectM31829vf.put("cellular_signal", DeviceUtils.m54188vf(1));
                            }
                            if (i2 != 4) {
                                jSONObjectM31829vf.put("sof_chara", C11117e.m54334w());
                            }
                            C11150z.m54718vf(jSONObjectM31829vf);
                            jSONObjectM31829vf.put("cpu_arch", C11117e.m54319ju());
                            jSONObjectM31829vf.put("direction", C8391vf.m38418vf().m38428w());
                            jSONObjectM31829vf.put("font_size", C11009t.m53743t().m53752fo());
                            jSONObjectM31829vf.put("gpu_model", C11012y.m53796vf());
                        }
                        jSONObject.put("device", jSONObjectM31829vf);
                        jSONObject.put("pan_code_serial", MUSAppMonitor.AvailErrorCode.TEMPLATE_ERROR);
                        jSONObject.put("user", m44409vf(c7762a, i));
                        jSONObject.put("ua", ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getWebViewUA(false));
                        jSONObject.put("channel", C9414td.f41937y);
                        String[] strArrM31834vf = C7464vf.m31834vf(i);
                        String strConcat = "";
                        if (strArrM31834vf == null || strArrM31834vf.length < 2) {
                            z3 = false;
                            str5 = "";
                            str6 = str5;
                        } else {
                            z3 = false;
                            str6 = strArrM31834vf[0];
                            str5 = strArrM31834vf[1];
                        }
                        jSONObject.put(TbAuthConstants.f4322IP, str6);
                        jSONObject.put("client_ipv6", str5);
                        jSONObject.put("client_ipv4", C7464vf.m31828vf(str6, i));
                        JSONArray jSONArray = new JSONArray();
                        jSONArray.put(m44410vf(c7762a, i, c7101oi));
                        jSONObject.put("adslots", jSONArray);
                        int i5 = c7101oi.f29433h;
                        if (i5 > 0) {
                            jSONObject.put("load_ad_api", i5);
                        }
                        C7464vf.m31833vf(jSONObject, i);
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("start2req_time", SystemClock.elapsedRealtime() - C9400jq.f41842i);
                        jSONObject3.put("start_type", !C9400jq.f41840a.get() ? 1 : 0);
                        jSONObject3.put("show_count", C8567dt.f37725vf);
                        jSONObject.put("ads_parameter", jSONObject3);
                        m44438vf(jSONObject, c7101oi);
                        long jCurrentTimeMillis2 = System.currentTimeMillis() / 1000;
                        jSONObject.put(TimeDisplaySetting.TIME_DISPLAY_SETTING, jCurrentTimeMillis2);
                        if (c7762a.mo28810dt() != null && str4 != null) {
                            str3 = str4;
                            try {
                                strConcat = String.valueOf(jCurrentTimeMillis2).concat(c7762a.mo28810dt()).concat(str3);
                            } catch (Throwable th4) {
                                th = th4;
                                str2 = str3;
                                m44434vf(str2, c7762a, th);
                            }
                        }
                        jSONObject.put("req_sign", C8832w.m41168a(strConcat));
                        if (i2 == 4) {
                            long jCurrentTimeMillis3 = System.currentTimeMillis();
                            jSONObject.putOpt("has_pre_fetch", Boolean.valueOf(C9390c.m44357a().m52408vf(c7762a.mo28810dt())));
                            if (C9390c.m44357a().m52216a(c7762a.mo28810dt())) {
                                if (7 == c7762a.mo28807c()) {
                                    z3 = true;
                                }
                                m44442vf(z3, jSONObject, c7762a.mo28810dt());
                            } else {
                                C10944h.m53426vf().m53485vf(c7762a.mo28810dt(), (String) null, (String) null, true);
                            }
                            C9391cp c9391cp = c7101oi.f29438lg;
                            if (c9391cp != null) {
                                c9391cp.m44368vf("precache_time", System.currentTimeMillis() - jCurrentTimeMillis3);
                            }
                        }
                        if (z) {
                            jSONObject.put("ad_sdk_version", C9414td.f41932i);
                            return jSONObject;
                        }
                        if (i2 == 3) {
                            jSONObject.put("material_keys", C11136po.m54555vf(c7762a));
                        }
                        if (C9390c.m44357a().m52272gb()) {
                            jSONObject.put("feature_data", C11009t.m53743t().m53754i());
                        }
                        if (C9390c.m44357a().m52258fb() && (jSONObjectM47350a = C9854vf.m47342vf().m47350a()) != null && jSONObjectM47350a.length() > 0) {
                            jSONObject.putOpt("feature_data_v2", jSONObjectM47350a);
                        }
                        if (c7101oi.f29444vf != 2 && c7101oi.f29426a != 2 && C9205t.m43406dt() == 1 && (jSONObjectM44407vf = m44407vf(c7101oi)) != null && jSONObjectM44407vf.length() > 0) {
                            jSONObject.put("load_feature", jSONObjectM44407vf);
                        }
                        int i6 = c7101oi.f29429cz;
                        if (i6 > 0) {
                            jSONObject.put("second_page_type", i6);
                            jSONObject.put("second_page_origin_req_id", c7101oi.f29435jq);
                        }
                        C7427vf.m31327vf(jSONObject);
                    } catch (Throwable th5) {
                        th = th5;
                        str3 = str4;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    str3 = strM28628a;
                }
            } catch (Throwable th7) {
                th = th7;
                str2 = null;
                m44434vf(str2, c7762a, th);
                return jSONObject;
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    private void m44434vf(String str, C7762a c7762a, Throwable th) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("req_id", str);
            if (c7762a != null) {
                jSONObject.putOpt("slot", c7762a.mo28810dt());
            }
            C10944h.m53426vf().m53489vf("b_ad_req", jSONObject, th);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m44438vf(JSONObject jSONObject, C7101oi c7101oi) {
        JSONArray jSONArray;
        if (c7101oi == null || (jSONArray = c7101oi.f29445w) == null) {
            return;
        }
        try {
            jSONObject.put("source_temai_product_ids", jSONArray);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m44413vf(C7058a c7058a, long j, long j2, long j3, long j4) {
        if (c7058a == null) {
            return;
        }
        c7058a.m27568vf(j);
        c7058a.m27554a(j3);
        c7058a.m27565t(j2);
        c7058a.m27557dt(j4);
    }

    /* JADX INFO: renamed from: a */
    private boolean m44394a(String str) {
        if (C9505t.m45461vf()) {
            return true;
        }
        if (!C9505t.m45462vf(str)) {
            return false;
        }
        String strM45457a = C9505t.m45457a();
        if (!TextUtils.isEmpty(strM45457a)) {
            C10944h.m53432vf(strM45457a, System.currentTimeMillis(), false);
        }
        return true;
    }

    /* JADX INFO: renamed from: t */
    private boolean m44399t(String str) {
        if (C9505t.m45460t()) {
            return true;
        }
        if (!C9505t.m45458a(str)) {
            return false;
        }
        String strM45459dt = C9505t.m45459dt();
        if (!TextUtils.isEmpty(strM45459dt)) {
            C10944h.m53432vf(strM45459dt, System.currentTimeMillis(), true);
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m44445vf(String str, C7101oi c7101oi) {
        float fM31761dt = C7462i.m31753vf().m31761dt();
        if (c7101oi != null && c7101oi.f29434i == 2 && fM31761dt > 0.0f) {
            return m44399t(str);
        }
        return m44394a(str);
    }

    @Override // com.byazt.p575oy.InterfaceC9408p
    /* JADX INFO: renamed from: vf */
    public void mo44458vf(final C7762a c7762a, final C7101oi c7101oi, final int i, InterfaceC9408p.a aVar) {
        final C10465vf c10465vf = new C10465vf(aVar);
        c10465vf.m51069vf(i);
        if ((i != 3 || !C7231w.m29790vf(c7762a)) && Looper.myLooper() == Looper.getMainLooper()) {
            C10182i.m49722dt(new AbstractRunnableC10183mj("get_ad") { // from class: com.byazt.oy.e.1
                @Override // java.lang.Runnable
                public void run() {
                    C9394e.this.m44447dt(c7762a, c7101oi, i, c10465vf);
                }
            });
        } else {
            m44447dt(c7762a, c7101oi, i, c10465vf);
        }
    }

    @Override // com.byazt.p575oy.InterfaceC9408p
    /* JADX INFO: renamed from: a */
    public void mo44446a(final C7762a c7762a, final C7101oi c7101oi, final int i, InterfaceC9408p.a aVar) {
        final C10465vf c10465vf = new C10465vf(aVar);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            C10182i.m49719a(new AbstractRunnableC10183mj("bid_pre") { // from class: com.byazt.oy.e.12
                @Override // java.lang.Runnable
                public void run() {
                    C9394e.this.m44416vf(c7762a, c7101oi, i, c10465vf, "/api/ad/union/server_bidding/pre_cache/", 2);
                }
            });
        } else {
            m44416vf(c7762a, c7101oi, i, c10465vf, "/api/ad/union/server_bidding/pre_cache/", 2);
        }
    }

    /* JADX INFO: renamed from: vf */
    public C11048a m44452vf(C7762a c7762a, C7058a c7058a, C7101oi c7101oi, int i, int i2, InterfaceC9408p.a aVar, boolean z) {
        C11048a c11048aM31843a;
        C10438t.m50960vf(c7762a);
        boolean z2 = i2 == 5;
        c7101oi.m28634vf("buildAdBodyReady", z2);
        JSONObject jSONObjectM44455vf = m44455vf(c7762a, c7101oi, i, false, i2, z);
        c7101oi.m28634vf("doBuildAdBody", z2);
        if (jSONObjectM44455vf == null) {
            c7058a.m27567vf(-9);
            aVar.mo38803vf(-9, C9405mj.m44681vf(-9), c7058a);
            return null;
        }
        String string = jSONObjectM44455vf.toString();
        if (i2 == 5) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            c11048aM31843a = C7465w.m31838vf().m31849vf(string);
            c7101oi.m28633vf("encrypt", System.currentTimeMillis() - jCurrentTimeMillis, z2);
        } else {
            c11048aM31843a = C7465w.m31838vf().m31843a(string);
        }
        if (c11048aM31843a == null) {
            c7058a.m27567vf(-9);
            aVar.mo38803vf(-9, C9405mj.m44681vf(-9), c7058a);
            return null;
        }
        c11048aM31843a.m53877vf(jSONObjectM44455vf);
        return c11048aM31843a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m44416vf(C7762a c7762a, C7101oi c7101oi, int i, InterfaceC9408p.a aVar, String str, int i2) {
        m44391a(c7762a, c7101oi, i, aVar, str, i2);
    }

    /* JADX INFO: renamed from: dt */
    public void m44447dt(C7762a c7762a, C7101oi c7101oi, int i, InterfaceC9408p.a aVar) {
        m44391a(c7762a, c7101oi, i, aVar, "/api/ad/union/sdk/get_ads/", 5);
    }

    /* JADX INFO: renamed from: a */
    private void m44391a(final C7762a c7762a, final C7101oi c7101oi, final int i, final InterfaceC9408p.a aVar, String str, final int i2) {
        final C7058a c7058a = new C7058a();
        c7058a.m27569vf(c7762a);
        try {
            boolean[] zArr = {false};
            if (m44443vf(c7762a, c7058a, aVar, i2 == 5, c7101oi, i, zArr)) {
                return;
            }
            C10338i c10338iM44400vf = m44400vf(c7762a, c7101oi, i, aVar, str, i2, c7058a, zArr[0]);
            if (c10338iM44400vf == null) {
                c7058a.m27567vf(-15);
                aVar.mo38803vf(-15, C9405mj.m44681vf(-15), c7058a);
            } else {
                c10338iM44400vf.m50520vf(new AbstractC10149vf() { // from class: com.byazt.oy.e.19
                    @Override // com.byazt.p682tq.AbstractC10149vf
                    /* JADX INFO: renamed from: vf */
                    public void mo28623vf(AbstractC10337dt abstractC10337dt, C11065a c11065a) {
                        C9394e.this.m44430vf(abstractC10337dt, c11065a, c7058a, aVar, c7762a, c7101oi, i, i2);
                    }

                    @Override // com.byazt.p682tq.AbstractC10149vf
                    /* JADX INFO: renamed from: vf */
                    public void mo28624vf(AbstractC10337dt abstractC10337dt, IOException iOException) {
                        C9394e.this.m44431vf(abstractC10337dt, iOException, c7058a, aVar);
                    }
                });
                C9393dt.m44375vf().m44382t();
                m44411vf();
            }
        } catch (Throwable th) {
            m44435vf(th, c7058a, aVar);
        }
    }

    /* JADX INFO: renamed from: vf */
    private boolean m44443vf(C7762a c7762a, C7058a c7058a, InterfaceC9408p.a aVar, boolean z, C7101oi c7101oi, int i, boolean[] zArr) {
        if (aVar == null) {
            return true;
        }
        if (!C10666g.m52113vf()) {
            c7058a.m27567vf(1000);
            aVar.mo38803vf(1000, "广告请求开关已关闭,请联系穿山甲管理员", c7058a);
            return true;
        }
        if (z) {
            c7101oi.m28634vf("execGetAdReady", z);
            if (!TextUtils.isEmpty(c7762a.mo28821ot()) && c7101oi.f29434i <= 0) {
                m44414vf(c7058a, c7762a, aVar, c7101oi, i);
                C10940a.m53411vf();
                return true;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (m44445vf(c7762a.mo28810dt(), c7101oi)) {
                if (C9507w.m45465vf().m45470vf(c7762a.mo28810dt(), c7762a.m34116s())) {
                    zArr[0] = true;
                    return false;
                }
                c7058a.m27567vf(-8);
                aVar.mo38803vf(-8, C9405mj.m44681vf(-8), c7058a);
                f41638t.incrementAndGet();
                C10940a.m53411vf();
                return true;
            }
            c7101oi.m28633vf("checkCallFreq", System.currentTimeMillis() - jCurrentTimeMillis, z);
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private void m44414vf(C7058a c7058a, C7762a c7762a, final InterfaceC9408p.a aVar, C7101oi c7101oi, int i) {
        c7058a.m27564t(2);
        c7058a.m27570vf(c7762a.mo28821ot());
        try {
            boolean z = false;
            JSONObject jSONObjectM31840vf = C7465w.m31840vf(new JSONObject(c7762a.mo28821ot()), false, true);
            if (jSONObjectM31840vf == null) {
                m44427vf(aVar, c7058a);
                return;
            }
            vf vfVarM44472vf = vf.m44472vf(jSONObjectM31840vf, c7762a, c7101oi);
            c7058a.m27571vf(vfVarM44472vf.f41735fo);
            m44395dt(vfVarM44472vf.f41736g);
            int i2 = vfVarM44472vf.f41734dt;
            if (i2 != 20000) {
                c7058a.m27567vf(i2);
                aVar.mo38803vf(vfVarM44472vf.f41734dt, "reason: " + vfVarM44472vf.f41741w + "  message: " + vfVarM44472vf.f41737i, c7058a);
                return;
            }
            C7118vf c7118vf = vfVarM44472vf.f41742y;
            if (c7118vf == null) {
                m44427vf(aVar, c7058a);
                return;
            }
            c7118vf.m28923vf(jSONObjectM31840vf);
            List<C7088k> listM28914a = vfVarM44472vf.f41742y.m28914a();
            if (listM28914a != null) {
                List<C7088k> arrayList = new ArrayList<>(listM28914a);
                for (C7088k c7088k : listM28914a) {
                    C7088k c7088kM54308vf = C11116dt.m54308vf(c7088k.m28327or(), i, c7088k.m28184el());
                    if (c7088kM54308vf != null) {
                        arrayList.remove(c7088k);
                        c7088kM54308vf.m28317n(c7088k.m28246ig());
                        arrayList.add(c7088kM54308vf);
                    } else if (c7088k.m28168dh()) {
                        final String str = vfVarM44472vf.f41738mj;
                        if (!TextUtils.isEmpty(str) && c7101oi != null) {
                            c7101oi.m28632vf(str);
                        }
                        final String strMo28810dt = c7762a.mo28810dt();
                        final String strM54555vf = C11136po.m54555vf(c7762a);
                        C9390c.m44358vf().mo44449t(c7762a, c7101oi, i, new InterfaceC9408p.a() { // from class: com.byazt.oy.e.20
                            @Override // com.byazt.p575oy.InterfaceC9408p.a
                            /* JADX INFO: renamed from: vf */
                            public void mo38803vf(int i3, String str2, C7058a c7058a2) {
                                C10944h.m53426vf().m53463vf(i3, str2, str, strMo28810dt, strM54555vf);
                                aVar.mo38803vf(i3, str2, c7058a2);
                            }

                            @Override // com.byazt.p575oy.InterfaceC9408p.a
                            /* JADX INFO: renamed from: vf */
                            public void mo38804vf(C7118vf c7118vf2, C7058a c7058a2) {
                                C10944h.m53426vf().m53463vf(0, "success", str, strMo28810dt, strM54555vf);
                                aVar.mo38804vf(c7118vf2, c7058a2);
                            }
                        });
                        z = true;
                    }
                }
                if (z) {
                    return;
                } else {
                    vfVarM44472vf.f41742y.m28922vf(arrayList);
                }
            }
            aVar.mo38804vf(vfVarM44472vf.f41742y, c7058a);
        } catch (Throwable th) {
            C8826qa.m41128t("NetApiImpl", "get ad error: ", th);
            m44427vf(aVar, c7058a);
        }
    }

    /* JADX INFO: renamed from: vf */
    private C10338i m44400vf(C7762a c7762a, C7101oi c7101oi, int i, InterfaceC9408p.a aVar, String str, int i2, C7058a c7058a, boolean z) throws JSONException {
        byte[] bytes;
        Map<String, String> mapM50959vf;
        C11048a c11048aM44452vf = m44452vf(c7762a, c7058a, c7101oi, i, i2, aVar, z);
        if (c11048aM44452vf == null) {
            return null;
        }
        String strM54557vf = C11136po.m54557vf(str, true);
        C10338i c10338iM53991a = C9530i.m45672vf().m45673a().m53991a();
        String strM39439vf = C8554t.m39439vf(c10338iM53991a, strM54557vf);
        c10338iM53991a.m50510vf(strM39439vf);
        if (c11048aM44452vf.m53874vf() != null) {
            C8554t.m39440vf(c11048aM44452vf.m53874vf(), 0);
        }
        if (i2 == 5) {
            if (c11048aM44452vf.m53871dt() != null) {
                JSONObject jSONObjectM53871dt = c11048aM44452vf.m53871dt();
                c10338iM53991a.m50523vf(jSONObjectM53871dt);
                bytes = jSONObjectM53871dt.toString().getBytes(StandardCharsets.UTF_8);
                c10338iM53991a.m50511vf(false);
            } else {
                if (c11048aM44452vf.m53873t() == null) {
                    return null;
                }
                bytes = c11048aM44452vf.m53873t();
                c10338iM53991a.m50521vf("application/octet-stream", bytes);
                c10338iM53991a.m50511vf(true);
            }
        } else {
            JSONObject jSONObjectM53871dt2 = c11048aM44452vf.m53871dt();
            c10338iM53991a.m50523vf(jSONObjectM53871dt2);
            bytes = jSONObjectM53871dt2.toString().getBytes(StandardCharsets.UTF_8);
        }
        boolean z2 = i2 == 5;
        c7101oi.m28634vf("doHttpReqSignReady", z2);
        C7632vf c7632vfM33063vf = C7632vf.m33063vf(true);
        c7101oi.m28634vf("MSInst", z2);
        Map<String, String> mapM33066vf = c7632vfM33063vf.m33066vf(strM39439vf, bytes);
        c7101oi.m28634vf("doHttpReqSign", z2);
        if (mapM33066vf == null) {
            mapM33066vf = new HashMap<>();
        }
        if (i2 == 5 && (mapM50959vf = C10438t.m50959vf(c7762a.mo28810dt())) != null) {
            mapM33066vf.putAll(mapM50959vf);
        }
        C11119fj.m54345vf(mapM33066vf);
        Map<String, String> mapM53872i = c11048aM44452vf.m53872i();
        c10338iM53991a.m50504a(RequestParamsUtils.USER_AGENT_KEY, ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getWebViewUA(false));
        if (mapM53872i != null) {
            mapM33066vf.putAll(mapM53872i);
        }
        if (mapM33066vf.size() > 0) {
            for (Map.Entry<String, String> entry : mapM33066vf.entrySet()) {
                c10338iM53991a.m50504a(entry.getKey(), entry.getValue());
            }
        }
        c10338iM53991a.m50507i(m44404vf(bytes, mapM53872i, c11048aM44452vf));
        c7101oi.m28634vf("appendHeader", z2);
        return c10338iM53991a;
    }

    /* JADX INFO: renamed from: vf */
    private Map<String, Object> m44404vf(byte[] bArr, Map<String, String> map, C11048a c11048a) {
        HashMap map2 = new HashMap();
        try {
            C11049vf c11049vf = new C11049vf();
            c11049vf.m53916y(System.currentTimeMillis());
            c11049vf.m53889g(bArr == null ? 0L : bArr.length);
            c11049vf.m53904t(c11048a.m53869a());
            if (map != null) {
                c11049vf.m53910vf(map.get("x-pglcypher"));
            }
            c11049vf.m53911vf(c11048a.m53874vf());
            InterfaceC9809i interfaceC9809iM54313a = C11117e.m54313a();
            c11049vf.m53880a(interfaceC9809iM54313a != null ? interfaceC9809iM54313a.getSpecificArmorLoadStatus() : 0);
            c11049vf.m53908vf(C9390c.m44357a().m52399uj());
            map2.put("load_time_model", c11049vf);
        } catch (Exception unused) {
        }
        return map2;
    }

    /* JADX INFO: renamed from: vf */
    private void m44411vf() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f41639dt.get() >= 30000) {
            this.f41639dt.set(jCurrentTimeMillis);
            C8811fo.m41000vf().postDelayed(new Runnable() { // from class: com.byazt.oy.e.21
                @Override // java.lang.Runnable
                public void run() {
                    C10673y.m52179vf((InterfaceC10667i) null).m52188dt();
                }
            }, 10000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m44431vf(AbstractC10337dt abstractC10337dt, IOException iOException, C7058a c7058a, InterfaceC9408p.a aVar) {
        C10940a.m53411vf();
        if (iOException != null) {
            c7058a.m27567vf(602);
            aVar.mo38803vf(602, iOException.getMessage(), c7058a);
            C8826qa.m41138vf("NetApiImpl", "onFailure: ", 601);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m44435vf(Throwable th, C7058a c7058a, InterfaceC9408p.a aVar) {
        if (aVar != null) {
            c7058a.m27567vf(4000);
            aVar.mo38803vf(4000, th.getMessage(), c7058a);
            C8826qa.m41129t("NetApiImpl", " msg = ", th.getMessage());
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m44433vf(C11065a c11065a, C7762a c7762a, int i, C7101oi c7101oi, InterfaceC9408p.a aVar, C7058a c7058a, AbstractC10337dt abstractC10337dt) {
        vf vfVar;
        String str;
        JSONObject jSONObject;
        int i2;
        JSONObject jSONObject2;
        C7101oi c7101oi2 = c7101oi;
        C7058a c7058a2 = c7058a;
        if (c11065a == null) {
            return;
        }
        if (c11065a.m53977g()) {
            try {
                C11049vf c11049vfM44401vf = m44401vf(abstractC10337dt);
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strM53978i = c11065a.m53978i();
                c7058a2.m27570vf(strM53978i);
                C10436a c10436a = C10436a.f47462vf;
                if (c10436a != null) {
                    c10436a.m50946dt("NetApiImpl", "response:");
                    C10436a.f47462vf.m50946dt("NetApiImpl", strM53978i);
                }
                JSONObject jSONObject3 = new JSONObject(strM53978i);
                int iOptInt = jSONObject3.optInt(o0O0o.o000o000);
                String strOptString = new JSONObject(c7762a.mo28821ot()).optString("auction_price");
                int i3 = 20000;
                try {
                    if (iOptInt != 20000) {
                        if (iOptInt == 40046) {
                            c7058a2.m27567vf(iOptInt);
                            aVar.mo38803vf(40046, C9405mj.m44681vf(iOptInt), c7058a2);
                            return;
                        }
                        return;
                    }
                    JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject("adms");
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    while (itKeys.hasNext()) {
                        JSONObject jSONObject4 = new JSONObject(jSONObjectOptJSONObject.optString(itKeys.next()));
                        jSONObject4.put("auction_price", strOptString);
                        JSONObject jSONObjectM31840vf = C7465w.m31840vf(jSONObject4, false, true);
                        if (jSONObjectM31840vf == null) {
                            m44427vf(aVar, c7058a);
                            return;
                        }
                        vf vfVarM44472vf = vf.m44472vf(jSONObjectM31840vf, c7762a, c7101oi2);
                        c7058a2.m27571vf(vfVarM44472vf.f41735fo);
                        int i4 = vfVarM44472vf.f41734dt;
                        if (i4 != i3) {
                            c7058a2.m27567vf(i4);
                            aVar.mo38803vf(vfVarM44472vf.f41734dt, "reason: " + vfVarM44472vf.f41741w + "  message: " + vfVarM44472vf.f41737i, c7058a2);
                            C9507w.m45465vf().m45468vf(c7762a.mo28810dt(), vfVarM44472vf.f41734dt, vfVarM44472vf.f41741w, c7762a.m34116s());
                            return;
                        }
                        C7118vf c7118vf = vfVarM44472vf.f41742y;
                        if (c7118vf == null) {
                            m44427vf(aVar, c7058a);
                            return;
                        }
                        c7118vf.m28923vf(jSONObjectM31840vf);
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        if (c7101oi2 != null) {
                            try {
                                vfVar = vfVarM44472vf;
                                str = strOptString;
                                jSONObject = jSONObjectOptJSONObject;
                                i2 = 20000;
                                jSONObject2 = jSONObjectM31840vf;
                                m44413vf(c7058a, c11049vfM44401vf.m53888g() - c7101oi2.f29446y, vfVarM44472vf.f41740vf, jCurrentTimeMillis - c11049vfM44401vf.m53888g(), jCurrentTimeMillis2 - jCurrentTimeMillis);
                            } catch (Throwable th) {
                                th = th;
                                C8826qa.m41128t("NetApiImpl", "get ad error: ", th);
                                m44427vf(aVar, c7058a);
                                return;
                            }
                        } else {
                            vfVar = vfVarM44472vf;
                            jSONObject = jSONObjectOptJSONObject;
                            jSONObject2 = jSONObjectM31840vf;
                            str = strOptString;
                            i2 = i3;
                        }
                        aVar.mo38804vf(vfVar.f41742y, c7058a);
                        C9572a.m45900vf().m45908vf(jSONObject2);
                        jSONObjectOptJSONObject = jSONObject;
                        c7101oi2 = c7101oi;
                        c7058a2 = c7058a;
                        strOptString = str;
                        i3 = i2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            int iM53974a = c11065a.m53974a();
            String strM53981t = c11065a.m53981t();
            c7058a2.m27567vf(iM53974a);
            aVar.mo38803vf(iM53974a, strM53981t, c7058a2);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m44448i(final C7762a c7762a, final C7101oi c7101oi, final int i, InterfaceC9408p.a aVar) {
        final C10465vf c10465vf = new C10465vf(aVar);
        C10182i.m49719a(new AbstractRunnableC10183mj("bid_p_f") { // from class: com.byazt.oy.e.22
            @Override // java.lang.Runnable
            public void run() {
                C9394e.this.m44416vf(c7762a, c7101oi, i, c10465vf, "/api/ad/union/server_bidding/pre_fetch/", 1);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    private void m44432vf(C11065a c11065a, C7762a c7762a, int i, C7101oi c7101oi, InterfaceC9408p.a aVar, C7058a c7058a) {
        if (c11065a != null) {
            try {
                JSONArray jSONArrayOptJSONArray = new JSONObject(c11065a.m53978i()).optJSONArray("ads");
                if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                    if (aVar != null) {
                        aVar.mo38803vf(-9, C9405mj.m44681vf(-9), c7058a);
                        return;
                    }
                    return;
                }
                int iM52375sh = C9390c.m44357a().m52375sh();
                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.getJSONObject(i2).optJSONObject("creative");
                    if (jSONObjectOptJSONObject != null) {
                        JSONObject jSONObjectM31840vf = C7465w.m31840vf(new JSONObject(jSONObjectOptJSONObject.optString("adm")), false, true);
                        if (jSONObjectM31840vf == null && aVar != null) {
                            aVar.mo38803vf(-9, C9405mj.m44681vf(-9), c7058a);
                        } else {
                            vf vfVarM44472vf = vf.m44472vf(jSONObjectM31840vf, c7762a, c7101oi);
                            C11116dt.m54309vf(vfVarM44472vf.f41742y, i, iM52375sh, c7762a.m34116s());
                            if (aVar != null) {
                                aVar.mo38804vf(vfVarM44472vf.f41742y, c7058a);
                            }
                        }
                    } else if (aVar != null) {
                        aVar.mo38803vf(-9, C9405mj.m44681vf(-9), c7058a);
                    }
                }
            } catch (Exception e) {
                C8826qa.m41139vf(e);
                if (aVar != null) {
                    aVar.mo38803vf(-9, C9405mj.m44681vf(-9), c7058a);
                }
            }
        }
    }

    @Override // com.byazt.p575oy.InterfaceC9408p
    /* JADX INFO: renamed from: t */
    public void mo44449t(final C7762a c7762a, final C7101oi c7101oi, final int i, InterfaceC9408p.a aVar) {
        final C10465vf c10465vf = new C10465vf(aVar);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            C10182i.m49719a(new AbstractRunnableC10183mj("bid_g_m") { // from class: com.byazt.oy.e.23
                @Override // java.lang.Runnable
                public void run() {
                    C9394e.this.m44416vf(c7762a, c7101oi, i, c10465vf, "/api/ad/union/server_bidding/get_materials/", 3);
                }
            });
        } else {
            m44416vf(c7762a, c7101oi, i, c10465vf, "/api/ad/union/server_bidding/get_materials/", 3);
        }
    }

    /* JADX INFO: renamed from: vf */
    private C11049vf m44401vf(AbstractC10337dt abstractC10337dt) {
        try {
            Object obj = abstractC10337dt.m50508t().get("load_time_model");
            if (obj instanceof C11049vf) {
                C11049vf c11049vf = (C11049vf) obj;
                c11049vf.m53905t(true);
                return c11049vf;
            }
        } catch (Throwable unused) {
        }
        return new C11049vf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: vf */
    public void m44430vf(AbstractC10337dt abstractC10337dt, C11065a c11065a, C7058a c7058a, InterfaceC9408p.a aVar, C7762a c7762a, C7101oi c7101oi, int i, int i2) {
        String str;
        C11049vf c11049vf;
        long length;
        final JSONObject jSONObjectM31840vf;
        final boolean zBooleanValue;
        vf vfVar;
        JSONObject jSONObject;
        C11049vf c11049vf2;
        int i3;
        long length2;
        if (c11065a == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!c11065a.m53977g()) {
            int iM53974a = c11065a.m53974a();
            String strM53981t = c11065a.m53981t();
            c7058a.m27567vf(iM53974a);
            aVar.mo38803vf(iM53974a, strM53981t, c7058a);
            C9507w.m45465vf().m45468vf(c7762a != null ? c7762a.mo28810dt() : "", iM53974a, 0, c7762a.m34116s());
            C9944a.m48001a();
            return;
        }
        if (i2 == 1) {
            m44432vf(c11065a, c7762a, i, c7101oi, aVar, c7058a);
            return;
        }
        if (i2 == 3) {
            m44433vf(c11065a, c7762a, i, c7101oi, aVar, c7058a, abstractC10337dt);
            return;
        }
        C11049vf c11049vfM44401vf = m44401vf(abstractC10337dt);
        c11049vfM44401vf.m53914w(jCurrentTimeMillis);
        C10940a.m53411vf();
        try {
            final String strM53978i = c11065a.m53978i();
            if (i2 == 5) {
                byte[] bArrM53988z = c11065a.m53988z();
                Pair<Boolean, JSONObject> pairM31837vf = C7465w.m31837vf(c11065a, "get_ads", true);
                jSONObjectM31840vf = (JSONObject) pairM31837vf.second;
                zBooleanValue = ((Boolean) pairM31837vf.first).booleanValue();
                if (zBooleanValue) {
                    length2 = TextUtils.isEmpty(strM53978i) ? 0L : strM53978i.getBytes(StandardCharsets.UTF_8).length;
                    c7058a.m27570vf(strM53978i);
                } else {
                    length2 = bArrM53988z == null ? 0L : bArrM53988z.length;
                }
                length = length2;
                if (C10436a.f47462vf == null || jSONObjectM31840vf == null) {
                    c11049vf = c11049vfM44401vf;
                } else {
                    c11049vf = c11049vfM44401vf;
                    C10182i.m49719a(new AbstractRunnableC10183mj("logAdapter") { // from class: com.byazt.oy.e.24
                        @Override // java.lang.Runnable
                        public void run() {
                            Object obj;
                            try {
                                String string = "";
                                if (zBooleanValue) {
                                    string = strM53978i;
                                } else {
                                    Pair<Integer, JSONObject> pairM31848vf = C7465w.m31838vf().m31848vf(jSONObjectM31840vf.toString(), false);
                                    if (pairM31848vf != null && (obj = pairM31848vf.second) != null) {
                                        string = ((JSONObject) obj).toString();
                                    }
                                }
                                if (C10436a.f47462vf == null || TextUtils.isEmpty(string)) {
                                    return;
                                }
                                C10436a.f47462vf.m50946dt("NetApiImpl", "response:");
                                C10436a.f47462vf.m50946dt("NetApiImpl", string);
                            } catch (Exception e) {
                                C8826qa.m41126t(e.getMessage());
                            }
                        }
                    });
                }
            } else {
                c11049vf = c11049vfM44401vf;
                c7058a.m27570vf(strM53978i);
                C10436a c10436a = C10436a.f47462vf;
                if (c10436a != null) {
                    c10436a.m50946dt("NetApiImpl", "response:");
                    C10436a.f47462vf.m50946dt("NetApiImpl", strM53978i);
                }
                JSONObject jSONObject2 = new JSONObject(strM53978i);
                length = TextUtils.isEmpty(strM53978i) ? 0L : strM53978i.getBytes(StandardCharsets.UTF_8).length;
                jSONObjectM31840vf = C7465w.m31840vf(jSONObject2, false, true);
                zBooleanValue = false;
            }
            JSONObject jSONObject3 = jSONObjectM31840vf;
            C11049vf c11049vf3 = c11049vf;
            c11049vf3.m53900mj(length);
            if (jSONObject3 == null) {
                m44427vf(aVar, c7058a);
                return;
            }
            C8554t.m39438a(jSONObject3, 0);
            vf vfVarM44472vf = vf.m44472vf(jSONObject3, c7762a, c7101oi);
            c7058a.m27571vf(vfVarM44472vf.f41735fo);
            m44395dt(vfVarM44472vf.f41736g);
            int i4 = vfVarM44472vf.f41734dt;
            if (i4 != 20000) {
                c7058a.m27567vf(i4);
                c7058a.m27553a(vfVarM44472vf.f41741w);
                aVar.mo38803vf(vfVarM44472vf.f41734dt, "reason: " + vfVarM44472vf.f41741w + "  message: " + vfVarM44472vf.f41737i, c7058a);
                C9507w.m45465vf().m45468vf(c7762a != null ? c7762a.mo28810dt() : "", vfVarM44472vf.f41734dt, vfVarM44472vf.f41741w, c7762a.m34116s());
                return;
            }
            C7118vf c7118vf = vfVarM44472vf.f41742y;
            if (c7118vf == null) {
                m44427vf(aVar, c7058a);
                return;
            }
            c7118vf.m28923vf(jSONObject3);
            c11049vf3.m53881a(System.currentTimeMillis());
            if (c7101oi != null) {
                vfVar = vfVarM44472vf;
                c11049vf2 = c11049vf3;
                jSONObject = jSONObject3;
                str = "NetApiImpl";
                i3 = 0;
                try {
                    m44413vf(c7058a, c11049vf3.m53888g() - c7101oi.f29446y, vfVarM44472vf.f41740vf, c11049vf3.m53913w() - c11049vf3.m53888g(), c11049vf3.m53879a() - c11049vf3.m53913w());
                } catch (Throwable th) {
                    th = th;
                    C8826qa.m41128t(str, "get ad error: ", th);
                    m44427vf(aVar, c7058a);
                    return;
                }
            } else {
                vfVar = vfVarM44472vf;
                jSONObject = jSONObject3;
                c11049vf2 = c11049vf3;
                str = "NetApiImpl";
                i3 = 0;
            }
            aVar.mo38804vf(vfVar.f41742y, c7058a);
            for (C7088k c7088k : vfVar.f41742y.m28914a()) {
                if (c7101oi != null) {
                    c7088k.m28531yz(c7101oi.m28628a());
                    c7088k.m28192fa().m27617vf(c7101oi.f29444vf);
                    c7088k.m28192fa().m27612a(1);
                }
                if (C10582vf.m51642vf(c7088k) || C10582vf.m51630dt(c7088k)) {
                    C7870a.m34700vf().m34706vf(this.f41640vf, C10582vf.m51632g(c7088k));
                }
            }
            if (c11049vf2.m53898l() && vfVar.f41742y.m28914a() != null && !vfVar.f41742y.m28914a().isEmpty()) {
                C7088k c7088k2 = vfVar.f41742y.m28914a().get(i3);
                C9393dt.m44375vf().m44384vf(c7088k2);
                String strM54471a = C11136po.m54471a(i);
                int i5 = i3;
                C11049vf c11049vf4 = c11049vf2;
                c11049vf4.m53882a(i2 != 5 ? 1 : i5);
                c11049vf4.m53912vf((i2 != 5 || zBooleanValue) ? 1 : i5);
                c11049vf4.m53893i(c11065a.m53986w());
                c11049vf4.m53885dt(c11065a.m53980mj());
                c11049vf4.m53909vf(vfVar.f41740vf);
                C7906z c7906zM53979l = c11065a.m53979l();
                if (c7906zM53979l != null) {
                    c11049vf4.m53887fo(c7906zM53979l.f33877vf);
                    c11049vf4.m53918z(c7906zM53979l.f33872a);
                    c11049vf4.m53897l(c7906zM53979l.f33876t);
                    c11049vf4.m53896ju(c7906zM53979l.f33873dt);
                    c11049vf4.m53891h(c7906zM53979l.f33874i);
                }
                m44415vf(c7101oi, c7088k2, strM54471a, c11049vf4);
            }
            C9572a.m45900vf().m45908vf(jSONObject);
            C9944a.m48001a();
        } catch (Throwable th2) {
            th = th2;
            str = "NetApiImpl";
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m44395dt(String str) {
        C11128lg.m54408vf(str);
        if (C7632vf.m33062vf() != null) {
            C7632vf.m33062vf().m33067vf(str);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m44415vf(C7101oi c7101oi, C7088k c7088k, String str, C11049vf c11049vf) {
        long jM53879a;
        long j;
        if (C9390c.m44357a().m52238da() && c11049vf != null) {
            JSONObject jSONObject = new JSONObject();
            if (c7101oi != null) {
                try {
                    if (c7101oi.f29446y > 0) {
                        jSONObject.put("client_start_time", c11049vf.m53888g() - c7101oi.f29446y);
                        jM53879a = c11049vf.m53879a() - c7101oi.f29446y;
                    } else {
                        jM53879a = 0;
                    }
                    if (c7101oi.f29432g > 0) {
                        jSONObject.put("real_user_duration", c11049vf.m53879a() - c7101oi.f29432g);
                        jSONObject.put("switch_st1_time", c7101oi.f29446y - c7101oi.f29432g);
                    }
                    j = jM53879a;
                } catch (Exception unused) {
                    return;
                }
            } else {
                j = 0;
            }
            jSONObject.put("net_send_time", c11049vf.m53892i() - c11049vf.m53888g());
            jSONObject.put("net_rcv_time", c11049vf.m53884dt() - c11049vf.m53892i());
            jSONObject.put("net_callback_time", c11049vf.m53913w() - c11049vf.m53884dt());
            jSONObject.put("network_time", c11049vf.m53913w() - c11049vf.m53888g());
            jSONObject.put("sever_time", c11049vf.m53907vf());
            jSONObject.put("client_end_time", c11049vf.m53879a() - c11049vf.m53913w());
            if (c11049vf.m53886fo() > 0) {
                jSONObject.put("req_body_length", c11049vf.m53886fo());
            }
            if (c11049vf.m53915y() > 0) {
                jSONObject.put("res_body_length", c11049vf.m53915y());
            }
            if (!TextUtils.isEmpty(c11049vf.m53917z())) {
                jSONObject.put("x-pglcypher", c11049vf.m53917z());
            }
            jSONObject.put("cypher_v", c11049vf.m53894jq());
            jSONObject.put("armor_s", c11049vf.m53906tn());
            long jM53903t = c11049vf.m53903t();
            if (jM53903t > 0) {
                jSONObject.put("raw_req_length", jM53903t);
            }
            int i = 1;
            jSONObject.put("sdk_parallel_load", 1);
            jSONObject.put("net_module", C7463t.m31802vf().m31820w());
            if (!c11049vf.m53901mj()) {
                i = 2;
            }
            jSONObject.put("has_base64", i);
            jSONObject.put("req_build_opt", C7463t.m31802vf().m31815mj());
            jSONObject.put("is_boost", C10096vf.m49112i());
            jSONObject.put("opt_config", String.valueOf(C9390c.m44357a().m52391tk()));
            jSONObject.put("report_index", f41637a.getAndIncrement());
            if (c11049vf.m53902qa() > 0) {
                jSONObject.put("net_whqueue", c11049vf.m53890h() - c11049vf.m53895ju());
                jSONObject.put("net_wtqueue", c11049vf.m53899lg() - c11049vf.m53890h());
                jSONObject.put("net_oconn", c11049vf.m53883cz() - c11049vf.m53902qa());
                jSONObject.put("net_bconn", c11049vf.m53902qa() - c11049vf.m53899lg());
            }
            try {
                JSONObject jSONObjectM44367vf = c7101oi.f29438lg.m44367vf(-1L);
                Iterator<String> itKeys = jSONObjectM44367vf.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!TextUtils.isEmpty(next)) {
                        jSONObject.put(next, jSONObjectM44367vf.opt(next));
                    }
                }
            } catch (Exception unused2) {
            }
            C8567dt.m39491vf(c7088k, str, "load_ad_time", j, jSONObject);
        }
    }

    @Override // com.byazt.p575oy.InterfaceC9408p
    /* JADX INFO: renamed from: vf */
    public void mo44459vf(C9321a c9321a, List<C9907w> list) {
        JSONObject jSONObjectM44389a;
        if (C10666g.m52113vf() && (jSONObjectM44389a = m44389a(c9321a, list)) != null) {
            C11118f c11118f = new C11118f(C9530i.m45672vf().m45673a().m53998w());
            c11118f.m50510vf(C11136po.m54588z("/api/ad/union/dislike_event/"));
            c11118f.m54338t(jSONObjectM44389a, C7555a.AD_TAG_DISLIKE);
            c11118f.m50520vf(new AbstractC10149vf() { // from class: com.byazt.oy.e.25
                @Override // com.byazt.p682tq.AbstractC10149vf
                /* JADX INFO: renamed from: vf */
                public void mo28623vf(AbstractC10337dt abstractC10337dt, C11065a c11065a) {
                }

                @Override // com.byazt.p682tq.AbstractC10149vf
                /* JADX INFO: renamed from: vf */
                public void mo28624vf(AbstractC10337dt abstractC10337dt, IOException iOException) {
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m44389a(C9321a c9321a, List<C9907w> list) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("action", C7555a.AD_TAG_DISLIKE);
            jSONObject2.put("timestamp", System.currentTimeMillis());
            jSONObject2.put("ad_sdk_version", C9414td.f41932i);
            C8890a.m41316vf(jSONObject2);
            if (c9321a != null) {
                jSONObject2.put("extra", c9321a.m44041i());
                if (c9321a.m44043t() == null) {
                    c9321a.m44045vf("other");
                }
                jSONObject2.put("dislike_source", c9321a.m44043t());
            }
            String strM44403vf = m44403vf(list);
            if (strM44403vf != null) {
                jSONObject2.put("comment", strM44403vf);
                list.clear();
            } else {
                jSONObject2.put("comment", (Object) null);
            }
            jSONObject2.put("filter_words", m44387a(list));
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject2);
            jSONObject.put("actions", jSONArray);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    private String m44403vf(List<C9907w> list) {
        if (list.get(0).getId().equals("0:00")) {
            return list.get(0).getName();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private JSONArray m44387a(List<C9907w> list) {
        if (list == null || list.isEmpty()) {
            return new JSONArray();
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<C9907w> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().getId());
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: vf */
    public static void m44427vf(InterfaceC9408p.a aVar, C7058a c7058a) {
        c7058a.m27567vf(-1);
        aVar.mo38803vf(-1, C9405mj.m44681vf(-1), c7058a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m44429vf(InterfaceC9408p.i iVar) {
        iVar.mo44701vf(-1, C9405mj.m44681vf(-1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m44428vf(InterfaceC9408p.dt dtVar) {
        dtVar.mo30513vf(-1, C9405mj.m44681vf(-1));
    }

    /* JADX INFO: renamed from: vf */
    private JSONObject m44409vf(C7762a c7762a, int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            m44441vf(jSONObject, "keywords", C9420y.m44864qa().m44889e());
            jSONObject.put("protection_of_minors", C9420y.m44864qa().m44914m());
            if (!C7461dt.m31667vf().m31694mj(i)) {
                C8890a.m41307a(this.f41640vf, jSONObject);
            }
            String strM44386a = m44386a(c7762a);
            if (!TextUtils.equals("[]", strM44386a)) {
                m44441vf(jSONObject, "data", strM44386a);
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    private static JSONArray m44406vf(JSONArray jSONArray, String str) {
        JSONObject jSONObject;
        if (str != null) {
            try {
                jSONObject = new JSONObject();
                jSONObject.put("name", "can_use_sensor");
                jSONObject.put("value", str);
            } catch (Exception e) {
                C8826qa.m41139vf(e);
                return jSONArray;
            }
        } else {
            jSONObject = null;
        }
        if (jSONObject == null) {
            return jSONArray;
        }
        if (jSONArray != null && jSONArray.length() > 0) {
            jSONArray.put(jSONArray.length(), jSONObject);
            return jSONArray;
        }
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put(0, jSONObject);
        return jSONArray2;
    }

    /* JADX INFO: renamed from: a */
    private static String m44386a(C7762a c7762a) {
        String strM44398t = m44398t(c7762a);
        Map<String, Object> mapM44937td = C9420y.m44864qa().m44937td();
        if (mapM44937td != null && !mapM44937td.isEmpty()) {
            try {
                JSONArray jSONArray = TextUtils.isEmpty(strM44398t) ? new JSONArray() : new JSONArray(strM44398t);
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("name") : "";
                    if (!TextUtils.isEmpty(strOptString) && mapM44937td.containsKey(strOptString)) {
                        mapM44937td.remove(strOptString);
                    }
                }
                for (Map.Entry<String, Object> entry : mapM44937td.entrySet()) {
                    if (!TextUtils.isEmpty(entry.getKey())) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("name", entry.getKey());
                        jSONObject.put("value", entry.getValue());
                        jSONArray.put(jSONObject);
                    }
                }
                return m44405vf(jSONArray).toString();
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
        return strM44398t;
    }

    /* JADX INFO: renamed from: a */
    private static JSONArray m44388a(JSONArray jSONArray, String str) {
        JSONObject jSONObject;
        try {
            if (TextUtils.equals("0", str)) {
                jSONObject = new JSONObject();
                jSONObject.put("name", "is_shake_ads");
                jSONObject.put("value", "0");
                C9420y.m44864qa().m44870a("0");
            } else {
                jSONObject = null;
            }
            if (jSONObject == null) {
                return jSONArray;
            }
            if (jSONArray != null && jSONArray.length() > 0) {
                jSONArray.put(jSONArray.length(), jSONObject);
                return jSONArray;
            }
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(0, jSONObject);
            return jSONArray2;
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            return jSONArray;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static String m44402vf(String str, String str2) {
        if (str2 == null) {
            return str;
        }
        if (TextUtils.isEmpty(str)) {
            JSONArray jSONArrayM44388a = m44388a(m44406vf((JSONArray) null, str2), str2);
            if (jSONArrayM44388a == null) {
                return null;
            }
            return jSONArrayM44388a.toString();
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            boolean z = false;
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && TextUtils.equals(jSONObjectOptJSONObject.optString("name"), "is_shake_ads")) {
                    if (TextUtils.equals("0", str2)) {
                        jSONObjectOptJSONObject.put("value", "0");
                        C9420y.m44864qa().m44870a("0");
                    } else {
                        C9420y.m44864qa().m44870a(jSONObjectOptJSONObject.optString("value"));
                    }
                    z = true;
                }
            }
            if (!z) {
                jSONArray = m44388a(jSONArray, str2);
            }
            JSONArray jSONArrayM44406vf = m44406vf(jSONArray, str2);
            return jSONArrayM44406vf == null ? str : jSONArrayM44406vf.toString();
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            return str;
        }
    }

    /* JADX INFO: renamed from: t */
    private static String m44398t(C7762a c7762a) {
        String strM44962ww = C9420y.m44864qa().m44962ww();
        String strM44901i = C9420y.m44864qa().m44901i();
        C9420y.m44864qa().m44870a((String) null);
        String strMo28808cp = c7762a != null ? c7762a.mo28808cp() : null;
        if (TextUtils.isEmpty(strM44962ww)) {
            return m44402vf(strMo28808cp, strM44901i);
        }
        try {
            if (!TextUtils.isEmpty(strM44962ww) && strM44962ww.contains("game_adapter_did")) {
                strM44962ww = m44405vf(new JSONArray(strM44962ww)).toString();
            }
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        if (TextUtils.isEmpty(strMo28808cp)) {
            return m44402vf(strM44962ww, strM44901i);
        }
        HashSet hashSet = new HashSet();
        try {
            JSONArray jSONArray = new JSONArray(strMo28808cp);
            int length = jSONArray.length();
            boolean z = false;
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                if (jSONObject != null) {
                    String strOptString = jSONObject.optString("name", null);
                    if (TextUtils.equals("is_shake_ads", strOptString)) {
                        if (TextUtils.equals(strM44901i, "0")) {
                            jSONObject.put("value", "0");
                            C9420y.m44864qa().m44870a("0");
                        } else {
                            C9420y.m44864qa().m44870a(jSONObject.optString("value"));
                        }
                        z = true;
                    }
                    hashSet.add(strOptString);
                }
            }
            try {
                JSONArray jSONArray2 = new JSONArray(strM44962ww);
                int length2 = jSONArray2.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    JSONObject jSONObject2 = jSONArray2.getJSONObject(i2);
                    if (jSONObject2 != null) {
                        String strOptString2 = jSONObject2.optString("name", null);
                        if (!hashSet.contains(strOptString2)) {
                            if (TextUtils.equals("is_shake_ads", strOptString2)) {
                                if (TextUtils.equals(strM44901i, "0")) {
                                    jSONObject2.put("value", "0");
                                    C9420y.m44864qa().m44870a("0");
                                } else {
                                    C9420y.m44864qa().m44870a(jSONObject2.optString("value"));
                                }
                                z = true;
                            }
                            jSONArray.put(jSONObject2);
                        }
                    }
                }
                if (!z) {
                    jSONArray = m44388a(jSONArray, strM44901i);
                }
                return m44406vf(m44405vf(jSONArray), strM44901i).toString();
            } catch (Throwable unused) {
                return m44402vf(strMo28808cp, strM44901i);
            }
        } catch (Throwable unused2) {
            return m44402vf(strM44962ww, strM44901i);
        }
    }

    /* JADX INFO: renamed from: vf */
    private static JSONArray m44405vf(JSONArray jSONArray) throws JSONException {
        if (C9414td.m44762y() && jSONArray != null && jSONArray.length() != 0) {
            JSONArray jSONArray2 = new JSONArray();
            int length = jSONArray.length();
            JSONObject jSONObject = null;
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                if (jSONObject2 != null) {
                    String strOptString = jSONObject2.optString("name", null);
                    if (!"device_id".equals(strOptString)) {
                        if ("game_adapter_did".equals(strOptString)) {
                            jSONObject = jSONObject2;
                        } else {
                            jSONArray2.put(jSONObject2);
                        }
                    }
                }
            }
            if (jSONObject != null) {
                jSONObject.put("name", "device_id");
                jSONArray2.put(jSONObject);
                return jSONArray2;
            }
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: vf */
    private void m44441vf(JSONObject jSONObject, String str, String str2) throws JSONException {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        jSONObject.put(str, str2);
    }

    /* JADX INFO: renamed from: vf */
    private JSONObject m44410vf(C7762a c7762a, int i, C7101oi c7101oi) {
        Object obj;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", c7762a.mo28810dt());
            jSONObject.put(MediationConstant.KEY_GM_PRIME_RIT, c7762a.mo28826tn());
            jSONObject.put("show_seq", c7762a.mo28816jq());
            jSONObject.put("adtype", i);
            jSONObject.put("themeStatus", C9420y.m44864qa().m44905if());
            jSONObject.put(C4582g.a.f12060l, 0);
            jSONObject.put(C4592q.a.f12179i, C11009t.m53743t().m53756vf(c7762a.mo28810dt()));
            JSONObject jSONObjectM36774vf = C8145t.m36774vf(i, c7762a.m34116s());
            if (jSONObjectM36774vf != null) {
                try {
                    JSONObject jSONObject2 = new JSONObject(jSONObjectM36774vf.toString());
                    C7125y.t tVarM29028vf = C7125y.m29028vf(i);
                    C7125y.i iVarM29079cz = tVarM29028vf != null ? tVarM29028vf.m29079cz() : null;
                    if (iVarM29079cz != null && iVarM29079cz.m29054a() && iVarM29079cz.m29071t() > 0) {
                        long jM38455vf = C8395a.m38450vf().m38455vf(i, c7762a.mo28810dt());
                        if (jM38455vf > 0) {
                            jSONObject2.put("dynamic_tmax", jM38455vf);
                        }
                        jSONObject2.put("dynamic_tmax_type", iVarM29079cz.m29062i());
                    }
                    jSONObjectM36774vf = jSONObject2;
                } catch (Throwable unused) {
                }
                jSONObject.put("ca_interval_info", jSONObjectM36774vf);
            }
            Object objM36771a = C8145t.m36771a(i, c7762a.mo28810dt());
            if (objM36771a != null) {
                jSONObject.put("client_cache_info", objM36771a);
            }
            if (!TextUtils.isEmpty(c7762a.mo28827vf()) || !TextUtils.isEmpty(c7762a.mo28806a()) || !TextUtils.isEmpty(c7762a.mo28825t()) || C10438t.m50963vf()) {
                JSONObject jSONObject3 = new JSONObject();
                if (!TextUtils.isEmpty(c7762a.mo28827vf())) {
                    jSONObject3.put(MediationConstant.EXTRA_ADID, c7762a.mo28827vf());
                }
                if (!TextUtils.isEmpty(c7762a.mo28806a())) {
                    jSONObject3.put("creative_id", c7762a.mo28806a());
                }
                if (c7762a.mo28825t() != null) {
                    jSONObject3.put("ext", c7762a.mo28825t());
                }
                C10438t.m50962vf(jSONObject3, c7762a.mo28810dt());
                jSONObject.put("preview_ads", jSONObject3);
            }
            if (C10438t.m50963vf() && C9420y.m44864qa().m44936tc()) {
                C10438t.m50951a(jSONObject, c7762a.mo28810dt());
            }
            C9420y.t tVarM44884dh = C9420y.m44864qa().m44884dh();
            if (tVarM44884dh != null && C11136po.m54582y().equals("com.pangolin_demo.toutiao")) {
                tVarM44884dh.m44976vf(jSONObject);
            }
            int iMo28818l = 1;
            if (i == 3 || i == 4) {
                if (c7101oi != null) {
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("publisher_timeout_control", c7101oi.f29431fo);
                    jSONObject4.put("time_out_control", c7101oi.f29447z);
                    jSONObject4.put("time_out", c7101oi.f29437l);
                    jSONObject.put("tmax", jSONObject4);
                }
                jSONObject.put("splash_button_type", 1);
            }
            if (c7101oi != null) {
                jSONObject.put("render_method", c7101oi.f29439mj);
                int i2 = c7101oi.f29439mj;
                if (i2 == 1) {
                    if (m44396dt(c7762a)) {
                        m44412vf(i, jSONObject);
                    } else {
                        m44440vf(jSONObject, "accepted_size", c7762a.mo28828w(), c7762a.mo28820mj());
                    }
                } else if (i2 == 2) {
                    if (c7762a.mo28830y() <= 0.0f || c7762a.mo28813g() <= 0.0f) {
                        if (m44396dt(c7762a)) {
                            m44412vf(i, jSONObject);
                        } else {
                            m44440vf(jSONObject, "accepted_size", c7762a.mo28828w(), c7762a.mo28820mj());
                        }
                    } else {
                        m44439vf(jSONObject, "accepted_size", C11112ab.m54256t(this.f41640vf, c7762a.mo28830y()), C11112ab.m54256t(this.f41640vf, c7762a.mo28813g()));
                    }
                }
            } else {
                jSONObject.put("render_method", 1);
                m44440vf(jSONObject, "accepted_size", c7762a.mo28828w(), c7762a.mo28820mj());
            }
            jSONObject.put("ptpl_ids", C7460a.m31658vf().m31662vf(c7762a.mo28810dt(), i));
            jSONObject.put("ptpl_ids_v3", C7460a.m31658vf().m31660a(c7762a.mo28810dt(), i));
            if (i == 5 || i == 9) {
                String string = C10726dt.m52709vf(C9420y.m44864qa().m44925ot(), "ad_show_real_size").getString(c7762a.mo28810dt(), null);
                if (!TextUtils.isEmpty(string)) {
                    jSONObject.put("real_size", new JSONObject(string));
                }
            }
            jSONObject.put("pos", C11136po.m54504i(i));
            jSONObject.put("is_support_dpl", c7762a.mo28812fo());
            jSONObject.put("if_support_render_control", c7762a.mo28831z() ? 1 : 0);
            jSONObject.put("support_icon_style", (C9414td.f41929dt < 5900 || !c7762a.mo28829ww()) ? 0 : 1);
            if (i == 3 || i == 4) {
                jSONObject.put("splash_load_type", C9390c.m44357a().m52426y(C11136po.m54466a(c7762a)));
            }
            if (i == 1 || i == 2) {
                jSONObject.put("is_origin_ad", true);
            }
            if (c7101oi != null && (obj = c7101oi.f29436ju) != null) {
                jSONObject.put("session_params", obj);
            }
            int iMo28818l2 = c7762a.mo28818l();
            if (i == 7) {
                if (C7110s.m28791vf()) {
                    jSONObject.put("insert_ad_control", 1);
                    jSONObject.put("insert_ad_req_num", C7110s.m28778i());
                }
                if (C7110s.m28785t()) {
                    jSONObject.put("refresh_ad_control", 1);
                    jSONObject.put("refresh_ad_req_num", C7110s.m28782mj());
                }
                if (C7110s.m28773dt()) {
                    jSONObject.put("force_refresh_ad_control", 1);
                    jSONObject.put("refresh_ad_req_num", C7110s.m28782mj());
                }
                iMo28818l2 = 1;
            }
            if (i == 8) {
                boolean zM52317lg = C9390c.m44357a().m52317lg(c7762a.mo28810dt());
                boolean zM45455vf = C9503dt.m45455vf(c7762a.mo28810dt());
                if (!zM52317lg) {
                    jSONObject.put("refresh_control", 0);
                } else if (zM45455vf) {
                    jSONObject.put("refresh_control", 0);
                    C10944h.m53426vf().m53441a(new InterfaceC7545vf() { // from class: com.byazt.oy.e.2
                        @Override // com.byazt.p331dq.InterfaceC7545vf
                        /* JADX INFO: renamed from: vf */
                        public InterfaceC10936vf mo27576vf() throws Exception {
                            JSONObject jSONObject5 = new JSONObject();
                            try {
                                jSONObject5.put(InnoMain.INNO_KEY_CID, "");
                            } catch (JSONException e) {
                                C8826qa.m41139vf(e);
                            }
                            return C10935a.m53374a().m53397vf("refresh_max").m53378a(jSONObject5.toString());
                        }
                    }, "refresh_max");
                } else {
                    jSONObject.put("refresh_control", 1);
                    jSONObject.put("refresh_ad_req_num", C9390c.m44357a().m52319ln());
                }
                if (C7110s.m28768a()) {
                    jSONObject.put("insert_ad_control", 1);
                    jSONObject.put("insert_ad_req_num", C7110s.m28798w());
                }
            } else {
                iMo28818l = iMo28818l2;
            }
            if (c7101oi != null && c7101oi.f29445w != null) {
                iMo28818l = c7762a.mo28818l();
            }
            jSONObject.put("ad_count", iMo28818l);
        } catch (Exception unused2) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    private void m44412vf(int i, JSONObject jSONObject) {
        if (m44393a(i)) {
            m44440vf(jSONObject, "accepted_size", C11112ab.m54234dt(this.f41640vf), C11112ab.m54244i(this.f41640vf));
        } else {
            m44440vf(jSONObject, "accepted_size", 640, 320);
        }
    }

    /* JADX INFO: renamed from: dt */
    private boolean m44396dt(C7762a c7762a) {
        return c7762a != null && c7762a.mo28820mj() == 320 && c7762a.mo28828w() == 640;
    }

    /* JADX INFO: renamed from: vf */
    private void m44440vf(JSONObject jSONObject, String str, int i, int i2) {
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            if (i > 0 && i2 > 0) {
                jSONObject2.put("width", i);
                jSONObject2.put("height", i2);
            } else {
                jSONObject2.put("width", 640);
                jSONObject2.put("height", 320);
            }
            jSONArray.put(jSONObject2);
            jSONObject.put(str, jSONArray);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m44439vf(JSONObject jSONObject, String str, float f, float f2) {
        if (f <= 0.0f || f2 < 0.0f) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONObject2.put("width", (int) f);
            jSONObject2.put("height", (int) f2);
            jSONArray.put(jSONObject2);
            jSONObject.put(str, jSONArray);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: com.byazt.oy.e$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 37, 675})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public final long f41733a;

        /* JADX INFO: renamed from: dt */
        public final int f41734dt;

        /* JADX INFO: renamed from: fo */
        public final ArrayList<Integer> f41735fo;

        /* JADX INFO: renamed from: g */
        public final String f41736g;

        /* JADX INFO: renamed from: i */
        public final String f41737i;

        /* JADX INFO: renamed from: mj */
        public final String f41738mj;

        /* JADX INFO: renamed from: t */
        public final long f41739t;

        /* JADX INFO: renamed from: vf */
        public final int f41740vf;

        /* JADX INFO: renamed from: w */
        public final int f41741w;

        /* JADX INFO: renamed from: y */
        public final C7118vf f41742y;

        private vf(String str, int i, int i2, String str2, int i3, String str3, C7118vf c7118vf, long j, long j2, ArrayList<Integer> arrayList) {
            this.f41740vf = i;
            this.f41734dt = i2;
            this.f41737i = str2;
            this.f41738mj = str3;
            this.f41742y = c7118vf;
            this.f41736g = str;
            this.f41741w = i3;
            this.f41733a = j;
            this.f41739t = j2;
            this.f41735fo = arrayList;
        }

        /* JADX INFO: renamed from: vf */
        public static vf m44471vf(JSONObject jSONObject) {
            return m44472vf(jSONObject, null, null);
        }

        /* JADX INFO: renamed from: vf */
        public static vf m44472vf(JSONObject jSONObject, C7762a c7762a, C7101oi c7101oi) {
            Object obj;
            String strOptString = jSONObject.optString("did");
            int iOptInt = jSONObject.optInt("processing_time_ms");
            long jOptLong = jSONObject.optLong("s_receive_ts");
            long jOptLong2 = jSONObject.optLong("s_send_ts");
            int iOptInt2 = jSONObject.optInt(o0O0o.o000o000);
            String strOptString2 = jSONObject.optString("desc");
            String strOptString3 = jSONObject.optString("request_id");
            int iOptInt3 = jSONObject.optInt("reason");
            Pair<C7118vf, ArrayList<Integer>> pairM44825vf = C9416vf.m44825vf(jSONObject, c7762a, c7101oi, jOptLong2);
            if (pairM44825vf != null && (obj = pairM44825vf.first) != null) {
                ((C7118vf) obj).m28919vf(jSONObject.optLong("request_after"));
            }
            if (pairM44825vf == null) {
                return new vf(strOptString, iOptInt, iOptInt2, strOptString2, iOptInt3, strOptString3, null, jOptLong, jOptLong2, null);
            }
            return new vf(strOptString, iOptInt, iOptInt2, strOptString2, iOptInt3, strOptString3, (C7118vf) pairM44825vf.first, jOptLong, jOptLong2, (ArrayList) pairM44825vf.second);
        }
    }

    @Override // com.byazt.p575oy.InterfaceC9408p
    /* JADX INFO: renamed from: vf */
    public void mo44465vf(JSONObject jSONObject, final InterfaceC9408p.i iVar) {
        if (!C10666g.m52113vf()) {
            if (iVar != null) {
                iVar.mo44701vf(1000, "广告请求开关已关闭,请联系穿山甲管理员");
            }
        } else {
            if (jSONObject == null || iVar == null) {
                return;
            }
            C11118f c11118f = new C11118f(C9530i.m45672vf().m45673a().m53998w());
            c11118f.m50510vf(C11136po.m54588z("/api/ad/union/sdk/reward_video/reward/"));
            c11118f.m54338t(jSONObject, "verify");
            c11118f.m50520vf(new AbstractC10149vf() { // from class: com.byazt.oy.e.3
                @Override // com.byazt.p682tq.AbstractC10149vf
                /* JADX INFO: renamed from: vf */
                public void mo28623vf(AbstractC10337dt abstractC10337dt, C11065a c11065a) {
                    if (c11065a != null) {
                        if (c11065a.m53977g()) {
                            try {
                                Object obj = C7465w.m31837vf(c11065a, "verify", false).second;
                                dt dtVarM44469vf = dt.m44469vf(obj != null ? (JSONObject) obj : new JSONObject(c11065a.m53978i()));
                                int i = dtVarM44469vf.f41729vf;
                                if (i != 20000) {
                                    iVar.mo44701vf(i, C9405mj.m44681vf(i));
                                    return;
                                } else if (dtVarM44469vf.f41728t == null) {
                                    C9394e.this.m44429vf(iVar);
                                    return;
                                } else {
                                    iVar.mo44702vf(dtVarM44469vf);
                                    return;
                                }
                            } catch (Exception e) {
                                C8826qa.m41139vf(e);
                            }
                        } else {
                            String strM44681vf = C9405mj.m44681vf(-2);
                            int iM53974a = c11065a.m53974a();
                            if (!c11065a.m53977g() && !TextUtils.isEmpty(c11065a.m53981t())) {
                                strM44681vf = c11065a.m53981t();
                            }
                            iVar.mo44701vf(iM53974a, strM44681vf);
                            return;
                        }
                    }
                    C9394e.this.m44429vf(iVar);
                }

                @Override // com.byazt.p682tq.AbstractC10149vf
                /* JADX INFO: renamed from: vf */
                public void mo28624vf(AbstractC10337dt abstractC10337dt, IOException iOException) {
                    iVar.mo44701vf(-2, iOException.getMessage());
                }
            });
        }
    }

    @Override // com.byazt.p575oy.InterfaceC9408p
    /* JADX INFO: renamed from: vf */
    public void mo44464vf(JSONObject jSONObject, final InterfaceC9408p.dt dtVar) {
        if (!C10666g.m52113vf()) {
            if (dtVar != null) {
                dtVar.mo30513vf(1000, "广告请求开关已关闭,请联系穿山甲管理员");
            }
        } else {
            if (jSONObject == null || dtVar == null) {
                return;
            }
            JSONObject jSONObjectM41167vf = C8831vf.m41167vf(jSONObject);
            C10338i c10338iM53991a = C9530i.m45672vf().m45673a().m53991a();
            c10338iM53991a.m50510vf(C11136po.m54588z("/api/ad/union/sdk/reward_video/live_room/reward"));
            c10338iM53991a.m50519t(jSONObjectM41167vf.toString());
            c10338iM53991a.m50520vf(new AbstractC10149vf() { // from class: com.byazt.oy.e.4
                @Override // com.byazt.p682tq.AbstractC10149vf
                /* JADX INFO: renamed from: vf */
                public void mo28623vf(AbstractC10337dt abstractC10337dt, C11065a c11065a) {
                    if (c11065a != null) {
                        if (c11065a.m53977g() && !TextUtils.isEmpty(c11065a.m53978i())) {
                            try {
                                JSONObject jSONObject2 = new JSONObject(c11065a.m53978i());
                                String strM41161t = jSONObject2.optInt("cypher", -1) == 3 ? C8831vf.m41161t(jSONObject2.optString("message")) : null;
                                if (!TextUtils.isEmpty(strM41161t)) {
                                    try {
                                        jSONObject2 = new JSONObject(strM41161t);
                                    } catch (Throwable unused) {
                                    }
                                }
                                t tVarM44470vf = t.m44470vf(jSONObject2);
                                int i = tVarM44470vf.f41732vf;
                                if (i != 20000) {
                                    dtVar.mo30513vf(i, C9405mj.m44681vf(i));
                                    return;
                                } else if (tVarM44470vf.f41731t == null) {
                                    C9394e.this.m44428vf(dtVar);
                                    return;
                                } else {
                                    dtVar.mo30514vf(tVarM44470vf);
                                    return;
                                }
                            } catch (JSONException e) {
                                C8826qa.m41139vf(e);
                            }
                        } else {
                            String strM44681vf = C9405mj.m44681vf(-2);
                            int iM53974a = c11065a.m53974a();
                            if (!c11065a.m53977g() && !TextUtils.isEmpty(c11065a.m53981t())) {
                                strM44681vf = c11065a.m53981t();
                            }
                            dtVar.mo30513vf(iM53974a, strM44681vf);
                            return;
                        }
                    }
                    C9394e.this.m44428vf(dtVar);
                }

                @Override // com.byazt.p682tq.AbstractC10149vf
                /* JADX INFO: renamed from: vf */
                public void mo28624vf(AbstractC10337dt abstractC10337dt, IOException iOException) {
                    dtVar.mo30513vf(-2, iOException.getMessage());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.byazt.oy.e$dt */
    @InterfaceC10114vf(m49241vf = {0, 1, 37, 1956})
    public static class dt {

        /* JADX INFO: renamed from: a */
        public final boolean f41727a;

        /* JADX INFO: renamed from: t */
        public final C7067da f41728t;

        /* JADX INFO: renamed from: vf */
        public final int f41729vf;

        private dt(int i, boolean z, C7067da c7067da) {
            this.f41729vf = i;
            this.f41727a = z;
            this.f41728t = c7067da;
        }

        /* JADX INFO: renamed from: vf */
        public static dt m44469vf(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            int iOptInt = jSONObject.optInt("code");
            boolean zOptBoolean = jSONObject.optBoolean("verify");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            C7067da c7067da = new C7067da();
            if (jSONObjectOptJSONObject != null) {
                try {
                    c7067da.m27742vf(jSONObjectOptJSONObject.optInt("reason"));
                    c7067da.m27739a(jSONObjectOptJSONObject.optInt("corp_type"));
                    c7067da.m27740t(jSONObjectOptJSONObject.optInt("reward_amount"));
                    c7067da.m27743vf(jSONObjectOptJSONObject.optString("reward_name"));
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                }
            }
            return new dt(iOptInt, zOptBoolean, c7067da);
        }
    }

    /* JADX INFO: renamed from: com.byazt.oy.e$t */
    @InterfaceC10114vf(m49241vf = {0, 1, 37, 1465})
    public static class t {

        /* JADX INFO: renamed from: a */
        public final String f41730a;

        /* JADX INFO: renamed from: t */
        public final C7100o f41731t;

        /* JADX INFO: renamed from: vf */
        public final int f41732vf;

        private t(int i, String str, C7100o c7100o) {
            this.f41732vf = i;
            this.f41730a = str;
            this.f41731t = c7100o;
        }

        /* JADX INFO: renamed from: vf */
        public static t m44470vf(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            int iOptInt = jSONObject.optInt("code");
            String strOptString = jSONObject.optString("message");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            C7100o c7100o = new C7100o();
            if (jSONObjectOptJSONObject != null) {
                try {
                    c7100o.m28626vf(jSONObjectOptJSONObject.optBoolean("is_open"));
                    c7100o.m28625vf(jSONObjectOptJSONObject.optString("req_id"));
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                }
            }
            return new t(iOptInt, strOptString, c7100o);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00e3 A[PHI: r1
  0x00e3: PHI (r1v9 java.lang.String) = (r1v8 java.lang.String), (r1v11 java.lang.String) binds: [B:31:0x00c9, B:36:0x00d9] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.byazt.p575oy.InterfaceC9408p
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String mo44454vf(C7762a c7762a, boolean z, int i) {
        int iMo28807c;
        String strOptString;
        int iIntValue;
        JSONObject jSONObject = new JSONObject();
        C7101oi c7101oi = new C7101oi();
        String strM28628a = c7101oi.m28628a();
        m44417vf(c7762a, strM28628a);
        C9391cp c9391cp = c7101oi.f29438lg;
        if (3 == c7762a.mo28807c()) {
            c7101oi.f29446y = System.currentTimeMillis();
            c7101oi.f29439mj = 2;
        }
        if (z) {
            c7101oi.f29439mj = 2;
        }
        if (1 == c7762a.mo28824qa() || 2 == c7762a.mo28824qa()) {
            c7101oi.f29439mj = 2;
        }
        if (c7101oi.f29439mj != 2 && C9390c.m44357a().m52271g(c7762a.mo28810dt())) {
            c7101oi.f29439mj = 2;
        }
        if (c7762a.mo28807c() > 0) {
            iMo28807c = c7762a.mo28807c();
        } else {
            iMo28807c = i > 0 ? i : 0;
        }
        JSONObject jSONObjectM44456vf = m44456vf(c7762a, c7101oi, iMo28807c, true, 4, false, strM28628a);
        c9391cp.m44365a("adbody_time");
        m44444vf(c7762a, c7101oi, iMo28807c);
        c9391cp.m44365a("prefetch_time");
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.putOpt(RequestParamsUtils.USER_AGENT_KEY, ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getWebViewUA(false));
            c9391cp.m44365a("request_headers_time");
            jSONObject.putOpt(ProtocolConst.VAL_POSITION_HEADER, jSONObject2);
            jSONObject.putOpt("bid_request", jSONObjectM44456vf);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        Pair<Integer, JSONObject> pairM31848vf = C7465w.m31838vf().m31848vf(jSONObject.toString(), true);
        c9391cp.m44365a("encry_time");
        try {
            C10944h.m53426vf().m53462vf(i, c9391cp);
        } catch (Throwable unused) {
        }
        strOptString = "";
        if (pairM31848vf == null) {
            iIntValue = 3;
        } else {
            Object obj = pairM31848vf.second;
            strOptString = obj != null ? ((JSONObject) obj).optString("message") : "";
            Object obj2 = pairM31848vf.first;
            if (obj2 != null) {
                iIntValue = ((Integer) obj2).intValue();
            }
        }
        if (iIntValue != 3) {
            return "0000000004" + strOptString;
        }
        return "0000000003" + strOptString;
    }

    /* JADX INFO: renamed from: vf */
    private void m44417vf(final C7762a c7762a, String str) {
        String string = UUID.randomUUID().toString();
        C9210a c9210a = (C9210a) C9742i.m46974vf(0);
        c9210a.m43440a(string, c7762a.m34116s());
        c9210a.m46972vf(string, new C7709t());
        c9210a.m46973vf(str, string);
        c9210a.m46970vf(string, new AbstractC9741dt.vf() { // from class: com.byazt.oy.e.5
            @Override // com.byazt.rfk.AbstractC9741dt.vf
            /* JADX INFO: renamed from: vf */
            public void mo26597vf(InterfaceC9740a interfaceC9740a) {
                C7762a c7762a2;
                if (!(interfaceC9740a instanceof C8037a) || (c7762a2 = c7762a) == null) {
                    return;
                }
                C8037a c8037a = (C8037a) interfaceC9740a;
                c8037a.f34744vf = c7762a2;
                c8037a.f43825y = c7762a2.mo28810dt();
                c8037a.f43823mj = c7762a.mo28807c();
            }
        });
        c9210a.m43441vf(string, EnumC9862a.STARTED);
    }

    /* JADX INFO: renamed from: vf */
    private boolean m44444vf(C7762a c7762a, C7101oi c7101oi, int i) {
        boolean zM52408vf = C9390c.m44357a().m52408vf(c7762a.mo28810dt());
        if (zM52408vf) {
            m44448i(c7762a, c7101oi, i, new InterfaceC9408p.a() { // from class: com.byazt.oy.e.6
                @Override // com.byazt.p575oy.InterfaceC9408p.a
                /* JADX INFO: renamed from: vf */
                public void mo38803vf(int i2, String str, C7058a c7058a) {
                    C10944h.m53426vf().m53458vf(i2);
                }

                @Override // com.byazt.p575oy.InterfaceC9408p.a
                /* JADX INFO: renamed from: vf */
                public void mo38804vf(C7118vf c7118vf, C7058a c7058a) {
                    C10944h.m53426vf().m53458vf(0);
                }
            });
        }
        return zM52408vf;
    }

    /* JADX INFO: renamed from: vf */
    private void m44442vf(boolean z, JSONObject jSONObject, String str) throws Exception {
        String strM49886vf = C10219vf.m49880vf().m49886vf(z, str);
        String strOptString = "0";
        String str2 = null;
        if (strM49886vf != null && !TextUtils.isEmpty(strM49886vf)) {
            if (TextUtils.equals(strM49886vf, "0")) {
                str2 = "0";
            } else if (TextUtils.equals(strM49886vf, "1")) {
                str2 = "1";
            } else {
                JSONObject jSONObject2 = new JSONObject(strM49886vf);
                jSONObject.putOpt("cache_info", jSONObject2);
                strOptString = jSONObject2.optString("req_id");
            }
        }
        C10944h.m53426vf().m53485vf(str, strOptString, str2, false);
    }

    @Override // com.byazt.p575oy.InterfaceC9408p
    /* JADX INFO: renamed from: vf */
    public String mo44453vf(C7762a c7762a) {
        return mo44454vf(c7762a, false, -1);
    }

    @Override // com.byazt.p575oy.InterfaceC9408p
    /* JADX INFO: renamed from: vf */
    public void mo44461vf(String str, String str2, final InterfaceC9408p.vf vfVar) {
        if (!C10666g.m52113vf()) {
            if (vfVar != null) {
                vfVar.mo40324vf(false, -1L, 0L);
                return;
            }
            return;
        }
        if (str == null || str2 == null || vfVar == null) {
            return;
        }
        JSONObject jSONObjectM54141vf = C11102dt.m54141vf(str, str2);
        C11118f c11118f = new C11118f(C9530i.m45672vf().m45673a().m53998w());
        String strM54588z = C11136po.m54588z("/api/ad/union/sdk/material/check/");
        try {
            if (TextUtils.isEmpty(new URL(strM54588z).getQuery())) {
                strM54588z = strM54588z + "?abort_aes=1";
            } else {
                strM54588z = strM54588z + "&abort_aes=1";
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        c11118f.m50510vf(strM54588z);
        c11118f.m54338t(jSONObjectM54141vf, "check_ad");
        c11118f.m50520vf(new AbstractC10149vf() { // from class: com.byazt.oy.e.7
            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28623vf(AbstractC10337dt abstractC10337dt, C11065a c11065a) {
                if (c11065a != null) {
                    if (c11065a.m53977g()) {
                        boolean z = false;
                        if (c11065a.m53978i() != null) {
                            try {
                                a aVarM44468vf = a.m44468vf(new JSONObject(c11065a.m53978i()));
                                j = aVarM44468vf.f41726vf;
                                z = aVarM44468vf.f41725a;
                            } catch (JSONException e2) {
                                C8826qa.m41139vf(e2);
                            }
                        }
                        vfVar.mo40324vf(z, j, c11065a.m53976fo());
                        return;
                    }
                    vfVar.mo40324vf(false, c11065a.m53974a() != 0 ? c11065a.m53974a() : -1L, c11065a.m53976fo());
                }
            }

            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28624vf(AbstractC10337dt abstractC10337dt, IOException iOException) {
                vfVar.mo40324vf(false, 0L, 0L);
            }
        });
    }

    @Override // com.byazt.p575oy.InterfaceC9408p
    /* JADX INFO: renamed from: vf */
    public void mo44467vf(JSONObject jSONObject, final InterfaceC11101a interfaceC11101a) {
        if (interfaceC11101a == null) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C11118f c11118f = new C11118f(C9530i.m45672vf().m45673a().m53998w());
        String strM54588z = C11136po.m54588z("/api/ad/union/sdk/material/cali/");
        try {
            if (TextUtils.isEmpty(new URL(strM54588z).getQuery())) {
                strM54588z = strM54588z + "?abort_aes=1";
            } else {
                strM54588z = strM54588z + "&abort_aes=1";
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        c11118f.m50510vf(strM54588z);
        c11118f.m54338t(jSONObject, "checkAndCorrectAd");
        c11118f.m50520vf(new AbstractC10149vf() { // from class: com.byazt.oy.e.8
            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28623vf(AbstractC10337dt abstractC10337dt, C11065a c11065a) {
                long j;
                if (c11065a != null) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (c11065a.m53977g()) {
                        try {
                            Object obj = C7465w.m31837vf(c11065a, "checkAndCorrectAd", false).second;
                            C11103i c11103iM54142vf = null;
                            JSONObject jSONObject2 = obj != null ? (JSONObject) obj : null;
                            if (jSONObject2 != null) {
                                try {
                                    c11103iM54142vf = C11103i.m54142vf(jSONObject2);
                                    j = c11103iM54142vf != null ? c11103iM54142vf.f50882vf : -1L;
                                } catch (Exception e2) {
                                    C8826qa.m41139vf(e2);
                                    j = -1;
                                }
                            } else {
                                j = -1;
                            }
                            interfaceC11101a.mo54140vf(c11103iM54142vf, j, jCurrentTimeMillis2);
                            return;
                        } catch (Exception unused) {
                        }
                    }
                    interfaceC11101a.mo54140vf(null, c11065a.m53974a() != 0 ? c11065a.m53974a() : -1L, jCurrentTimeMillis2);
                }
            }

            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28624vf(AbstractC10337dt abstractC10337dt, IOException iOException) {
                interfaceC11101a.mo54140vf(null, -1L, 0L);
            }
        });
    }

    @Override // com.byazt.p575oy.InterfaceC9408p
    /* JADX INFO: renamed from: vf */
    public C8057vf mo44451vf(int i) {
        String strM52233cm;
        C8057vf c8057vfM36077dt = null;
        if (!C10666g.m52113vf()) {
            return null;
        }
        if (i == 2) {
            strM52233cm = C9390c.m44357a().m52394to();
        } else {
            strM52233cm = C9390c.m44357a().m52233cm();
        }
        if (TextUtils.isEmpty(strM52233cm)) {
            return null;
        }
        C10339t c10339tM53994t = C9530i.m45672vf().m45673a().m53994t();
        c10339tM53994t.m50510vf(C11119fj.m54341a(strM52233cm));
        C11065a c11065aMo50499vf = c10339tM53994t.mo50499vf();
        if (c11065aMo50499vf != null) {
            try {
                if (c11065aMo50499vf.m53977g()) {
                    if (i == 2) {
                        c8057vfM36077dt = C7520a.m32180i(c11065aMo50499vf.m53978i());
                    } else {
                        c8057vfM36077dt = C8057vf.m36077dt(c11065aMo50499vf.m53978i());
                    }
                }
            } catch (Exception unused) {
            }
        }
        return c8057vfM36077dt;
    }

    @Override // com.byazt.p575oy.InterfaceC9408p
    /* JADX INFO: renamed from: vf */
    public C7071dt mo44450vf(final C7088k c7088k, String str) {
        String strM28361qt;
        String strM54543td;
        if (c7088k != null) {
            strM28361qt = c7088k.m28361qt();
            strM54543td = C11136po.m54543td(c7088k);
        } else {
            strM28361qt = null;
            strM54543td = null;
        }
        C10339t c10339tM53994t = C9530i.m45672vf().m45673a().m53994t();
        c10339tM53994t.m50510vf("https://" + C9390c.m44357a().m52302jl() + "/customer/api/app/pkg_info");
        c10339tM53994t.m50525vf("convert_id", strM28361qt);
        c10339tM53994t.m50525vf("package_name", strM54543td);
        c10339tM53994t.m50525vf("download_url", C8067g.m36151a(str));
        String str2 = strM28361qt + "_" + strM54543td + "_" + str;
        C7071dt c7071dtM29411vf = C7176vf.m29411vf(str2);
        if (c7071dtM29411vf != null) {
            return c7071dtM29411vf;
        }
        final C11065a[] c11065aArr = {null};
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        c10339tM53994t.m50524vf(new AbstractC10149vf() { // from class: com.byazt.oy.e.9
            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28623vf(AbstractC10337dt abstractC10337dt, C11065a c11065a) {
                c11065aArr[0] = c11065a;
                countDownLatch.countDown();
            }

            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28624vf(final AbstractC10337dt abstractC10337dt, final IOException iOException) {
                countDownLatch.countDown();
                C10944h.m53426vf().m53441a(new InterfaceC7545vf() { // from class: com.byazt.oy.e.9.1
                    @Override // com.byazt.p331dq.InterfaceC7545vf
                    /* JADX INFO: renamed from: vf */
                    public InterfaceC10936vf mo27576vf() throws Exception {
                        JSONObject jSONObject = new JSONObject();
                        AbstractC10337dt abstractC10337dt2 = abstractC10337dt;
                        if (abstractC10337dt2 != null) {
                            jSONObject.putOpt("net_extra", abstractC10337dt2.m50505dt());
                        }
                        IOException iOException2 = iOException;
                        if (iOException2 != null) {
                            jSONObject.putOpt("io_error", iOException2.getMessage());
                        }
                        C10935a<C10935a> c10935aM53374a = C10935a.m53374a();
                        C7088k c7088k2 = c7088k;
                        return c10935aM53374a.m53401y(c7088k2 != null ? c7088k2.mo28488w_() : "").m53397vf("pkg_info_failed").m53378a(jSONObject.toString());
                    }
                }, "pkg_info_failed");
            }
        });
        try {
            countDownLatch.await(2L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            C8826qa.m41139vf(e);
        }
        try {
            C11065a c11065a = c11065aArr[0];
            if (c11065a != null && c11065a.m53977g() && !TextUtils.isEmpty(c11065aArr[0].m53978i()) && new JSONObject(c11065aArr[0].m53978i()).optInt("code", -1) == 0) {
                C7071dt c7071dt = new C7071dt(new JSONObject(c11065aArr[0].m53978i()));
                C7176vf.m29413vf(str2, c7071dt);
                return c7071dt;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    @Override // com.byazt.p575oy.InterfaceC9408p
    /* JADX INFO: renamed from: vf */
    public void mo44457vf(final C7120wh c7120wh, final String str, final String str2, final InterfaceC9408p.t tVar, final int i, final long j) {
        if (tVar == null) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            C10182i.m49719a(new AbstractRunnableC10183mj("get_wlink") { // from class: com.byazt.oy.e.10
                @Override // java.lang.Runnable
                public void run() {
                    C9394e.this.m44390a(c7120wh, str, str2, tVar, i, j);
                }
            });
        } else {
            m44390a(c7120wh, str, str2, tVar, i, j);
        }
    }

    /* JADX INFO: renamed from: vf */
    private JSONObject m44408vf(C7120wh c7120wh, String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("adv_id", c7120wh.m28962t());
            jSONObject.put("site_id", c7120wh.m28956dt());
            jSONObject.put(IWeex2ExceptionAdapter.KEY_CRASH_INFO_URL, str);
            jSONObject.put("log_extra", str2);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m44390a(C7120wh c7120wh, String str, String str2, final InterfaceC9408p.t tVar, int i, long j) {
        JSONObject jSONObjectM44408vf = m44408vf(c7120wh, str, str2);
        C10338i c10338iM53991a = C9530i.m45672vf().m45673a().m53991a();
        if (i == 1) {
            c10338iM53991a.m50510vf(c7120wh.m28961mj());
        } else {
            c10338iM53991a.m50510vf(c7120wh.m28965vf());
        }
        c10338iM53991a.m50523vf(jSONObjectM44408vf);
        c10338iM53991a.m50507i(new HashMap());
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        C8811fo.m41000vf().postDelayed(new Runnable() { // from class: com.byazt.oy.e.11
            @Override // java.lang.Runnable
            public void run() {
                if (atomicBoolean.get()) {
                    return;
                }
                atomicBoolean.set(true);
                tVar.mo44703vf(602, "time out!");
            }
        }, j);
        c10338iM53991a.m50520vf(new AbstractC10149vf() { // from class: com.byazt.oy.e.13
            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28623vf(AbstractC10337dt abstractC10337dt, C11065a c11065a) {
                if (atomicBoolean.get()) {
                    return;
                }
                atomicBoolean.set(true);
                if (c11065a == null) {
                    tVar.mo44703vf(603, "response is null!");
                    return;
                }
                if (c11065a.m53977g()) {
                    try {
                        JSONObject jSONObject = new JSONObject(c11065a.m53978i());
                        String strOptString = jSONObject.optString("message");
                        int iOptInt = jSONObject.optInt("status", -1);
                        if (iOptInt != 200) {
                            tVar.mo44703vf(iOptInt, strOptString);
                            return;
                        }
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                        if (jSONObjectOptJSONObject == null) {
                            tVar.mo44703vf(606, strOptString + ", data is null!");
                            return;
                        }
                        tVar.mo44704vf(jSONObjectOptJSONObject);
                        return;
                    } catch (Throwable th) {
                        tVar.mo44703vf(605, th.getMessage());
                        return;
                    }
                }
                tVar.mo44703vf(c11065a.m53974a(), c11065a.m53981t());
            }

            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28624vf(AbstractC10337dt abstractC10337dt, IOException iOException) {
                if (atomicBoolean.get()) {
                    return;
                }
                atomicBoolean.set(true);
                tVar.mo44703vf(601, iOException.getMessage());
            }
        });
    }

    @Override // com.byazt.p575oy.InterfaceC9408p
    /* JADX INFO: renamed from: vf */
    public void mo44460vf(String str) {
        m44397i(str);
    }

    @Override // com.byazt.p575oy.InterfaceC9408p
    /* JADX INFO: renamed from: vf */
    public void mo44466vf(final JSONObject jSONObject, final InterfaceC9408p.t<C11065a> tVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            C10182i.m49726vf().execute(new Runnable() { // from class: com.byazt.oy.e.14
                @Override // java.lang.Runnable
                public void run() {
                    C9394e.this.m44392a(jSONObject, (InterfaceC9408p.t<C11065a>) tVar);
                }
            });
        } else {
            m44392a(jSONObject, tVar);
        }
    }

    @Override // com.byazt.p575oy.InterfaceC9408p
    /* JADX INFO: renamed from: vf */
    public void mo44463vf(final Function<SparseArray<Object>, Object> function) {
        C10338i c10338iM53991a = C9530i.m45672vf().m45673a().m53991a();
        c10338iM53991a.m50510vf("https://" + C9420y.m44864qa().m44883dg() + "/ad_union_qa/sdk/query_config_list");
        c10338iM53991a.m50504a("x-pglcypher", "4");
        c10338iM53991a.m50504a("x-ad-sdk-version", C9414td.f41932i);
        c10338iM53991a.m50504a("x-plugin-version", "7.6.1.1");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("app_id", C9420y.m44864qa().m44925ot());
            jSONObject.put("os", "android");
            jSONObject.put("ad_sdk_version", C9414td.f41932i);
            jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, "7.6.1.1");
        } catch (Throwable unused) {
        }
        byte[] bArrM54348vf = C11120fo.m54348vf(jSONObject.toString().getBytes(StandardCharsets.UTF_8));
        final InterfaceC9809i interfaceC9809iM54313a = C11117e.m54313a();
        if (interfaceC9809iM54313a == null) {
            m44436vf(function, -4, "armor service init fail");
        } else {
            c10338iM53991a.m50521vf("application/octet-stream", interfaceC9809iM54313a.encrypt(bArrM54348vf));
            c10338iM53991a.m50520vf(new AbstractC10149vf() { // from class: com.byazt.oy.e.15
                @Override // com.byazt.p682tq.AbstractC10149vf
                /* JADX INFO: renamed from: vf */
                public void mo28623vf(AbstractC10337dt abstractC10337dt, C11065a c11065a) {
                    byte[] bArrDecrypt;
                    Function function2 = function;
                    if (function2 == null || c11065a == null) {
                        C9394e.this.m44436vf((Function<SparseArray<Object>, Object>) function2, -1, "response is null");
                        return;
                    }
                    String str = c11065a.m53975dt().get("content-type");
                    String str2 = c11065a.m53975dt().get("x-pglcypher");
                    if (TextUtils.equals(str, "application/octet-stream") || TextUtils.equals(str2, "4")) {
                        bArrDecrypt = interfaceC9809iM54313a.decrypt(c11065a.m53988z());
                    } else {
                        bArrDecrypt = c11065a.m53978i().getBytes();
                    }
                    String strM54347a = C11120fo.m54347a(bArrDecrypt);
                    if (TextUtils.isEmpty(strM54347a)) {
                        C9394e.this.m44436vf((Function<SparseArray<Object>, Object>) function, -3, "response unGzipStr is null");
                        return;
                    }
                    try {
                        JSONObject jSONObject2 = new JSONObject(strM54347a);
                        int iOptInt = jSONObject2.optInt("code", -1);
                        String strOptString = jSONObject2.optString("message");
                        if (iOptInt != 0) {
                            C9394e.this.m44436vf((Function<SparseArray<Object>, Object>) function, iOptInt, strOptString);
                            return;
                        }
                        String strOptString2 = jSONObject2.optString("data");
                        if (TextUtils.isEmpty(strOptString2)) {
                            C9394e.this.m44436vf((Function<SparseArray<Object>, Object>) function, iOptInt, "response data is empty");
                        } else {
                            C9394e.this.m44437vf((Function<SparseArray<Object>, Object>) function, strOptString2);
                        }
                    } catch (JSONException unused2) {
                        C9394e.this.m44436vf((Function<SparseArray<Object>, Object>) function, -1, "response create json error");
                    }
                }

                @Override // com.byazt.p682tq.AbstractC10149vf
                /* JADX INFO: renamed from: vf */
                public void mo28624vf(AbstractC10337dt abstractC10337dt, IOException iOException) {
                    C9394e.this.m44436vf((Function<SparseArray<Object>, Object>) function, -2, "response onFailure");
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m44437vf(Function<SparseArray<Object>, Object> function, String str) {
        if (function != null) {
            function.apply(C9289dt.m43885vf().m43888vf(10000).m43890vf(Void.class).m43889vf(0, str).m43887a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m44436vf(Function<SparseArray<Object>, Object> function, int i, String str) {
        if (function != null) {
            function.apply(C9289dt.m43885vf().m43888vf(10001).m43890vf(Void.class).m43889vf(0, Integer.valueOf(i)).m43889vf(1, str).m43887a());
        }
    }

    @Override // com.byazt.p575oy.InterfaceC9408p
    /* JADX INFO: renamed from: vf */
    public void mo44462vf(final Map<String, Object> map, final Function<SparseArray<Object>, Object> function) {
        if (map == null || map.size() == 0) {
            return;
        }
        C10338i c10338iM53991a = C9530i.m45672vf().m45673a().m53991a();
        c10338iM53991a.m50510vf("https://" + C9420y.m44864qa().m44883dg() + "/ad_union_qa/sdk/get_ad_config");
        c10338iM53991a.m50504a("x-pglcypher", "4");
        c10338iM53991a.m50504a("x-ad-sdk-version", C9414td.f41932i);
        c10338iM53991a.m50504a("x-plugin-version", "7.6.1.1");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("app_id", C9420y.m44864qa().m44925ot());
            jSONObject.put("os", "android");
            jSONObject.put("ad_sdk_version", C9414td.f41932i);
            jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, "7.6.1.1");
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            byte[] bArrM54348vf = C11120fo.m54348vf(jSONObject.toString().getBytes(StandardCharsets.UTF_8));
            final InterfaceC9809i interfaceC9809iM54313a = C11117e.m54313a();
            if (interfaceC9809iM54313a == null) {
                m44436vf(function, -4, "armor service init fail");
            } else {
                c10338iM53991a.m50521vf("application/octet-stream", interfaceC9809iM54313a.encrypt(bArrM54348vf));
                c10338iM53991a.m50520vf(new AbstractC10149vf() { // from class: com.byazt.oy.e.16
                    @Override // com.byazt.p682tq.AbstractC10149vf
                    /* JADX INFO: renamed from: vf */
                    public void mo28623vf(AbstractC10337dt abstractC10337dt, C11065a c11065a) {
                        String strM54347a;
                        int iOptInt = -1;
                        if (c11065a == null) {
                            C9394e.this.m44436vf((Function<SparseArray<Object>, Object>) function, -1, "response is null");
                            return;
                        }
                        String str = c11065a.m53975dt().get("content-type");
                        String str2 = c11065a.m53975dt().get("x-pglcypher");
                        String strOptString = "";
                        if (TextUtils.equals(str, "application/octet-stream") || TextUtils.equals(str2, "4")) {
                            strM54347a = C11120fo.m54347a(interfaceC9809iM54313a.decrypt(c11065a.m53988z()));
                            if (!TextUtils.isEmpty(strM54347a)) {
                                PluginValueSet pluginValueSetM43897a = C9291t.m43897a(function);
                                if (!TextUtils.isEmpty(strM54347a) && function != null && pluginValueSetM43897a != null && TextUtils.equals((CharSequence) pluginValueSetM43897a.objectValue(0, String.class), "GetAdConfigImpl")) {
                                    C9420y.m44864qa().m44946vf(new C9420y.t(map, strM54347a));
                                }
                                iOptInt = 0;
                            } else {
                                strOptString = "data is null";
                            }
                        } else {
                            try {
                                JSONObject jSONObject2 = new JSONObject(c11065a.m53978i());
                                iOptInt = jSONObject2.optInt("code");
                                String strOptString2 = jSONObject2.optString("message");
                                try {
                                    strOptString = jSONObject2.optString("data");
                                    PluginValueSet pluginValueSetM43897a2 = C9291t.m43897a(function);
                                    if (!TextUtils.isEmpty(strOptString) && function != null && pluginValueSetM43897a2 != null && TextUtils.equals((CharSequence) pluginValueSetM43897a2.objectValue(0, String.class), "GetAdConfigImpl")) {
                                        C9420y.m44864qa().m44946vf(new C9420y.t(map, strOptString));
                                    }
                                } catch (JSONException unused) {
                                }
                                String str3 = strOptString;
                                strOptString = strOptString2;
                                strM54347a = str3;
                            } catch (JSONException unused2) {
                                strM54347a = "";
                            }
                        }
                        if (iOptInt == 0) {
                            C9394e.this.m44437vf((Function<SparseArray<Object>, Object>) function, strM54347a);
                        } else {
                            C9394e.this.m44436vf((Function<SparseArray<Object>, Object>) function, iOptInt, strOptString);
                        }
                    }

                    @Override // com.byazt.p682tq.AbstractC10149vf
                    /* JADX INFO: renamed from: vf */
                    public void mo28624vf(AbstractC10337dt abstractC10337dt, IOException iOException) {
                        C9394e.this.m44436vf((Function<SparseArray<Object>, Object>) function, -2, "response onFailure");
                    }
                });
            }
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m44392a(JSONObject jSONObject, final InterfaceC9408p.t<C11065a> tVar) {
        String strM54557vf = C11136po.m54557vf("/api/ad/union/sdk/apply_coupon/v2", false);
        C11118f c11118f = new C11118f(C9530i.m45672vf().m45673a().m53998w());
        c11118f.m50510vf(strM54557vf);
        c11118f.m54338t(jSONObject, "coupon_apply");
        c11118f.m50507i(new HashMap());
        c11118f.m50520vf(new AbstractC10149vf() { // from class: com.byazt.oy.e.17
            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28623vf(AbstractC10337dt abstractC10337dt, C11065a c11065a) {
                InterfaceC9408p.t tVar2 = tVar;
                if (tVar2 != null) {
                    tVar2.mo44704vf(c11065a);
                }
            }

            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28624vf(AbstractC10337dt abstractC10337dt, IOException iOException) {
                InterfaceC9408p.t tVar2 = tVar;
                if (tVar2 != null) {
                    tVar2.mo44703vf(601, iOException.getMessage());
                }
            }
        });
    }

    /* JADX INFO: renamed from: i */
    private void m44397i(String str) {
        C10339t c10339tM53994t = C9530i.m45672vf().m45673a().m53994t();
        c10339tM53994t.m50510vf(str);
        c10339tM53994t.m50524vf(new AbstractC10149vf() { // from class: com.byazt.oy.e.18
            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28623vf(AbstractC10337dt abstractC10337dt, C11065a c11065a) {
            }

            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28624vf(AbstractC10337dt abstractC10337dt, IOException iOException) {
            }
        });
    }

    /* JADX INFO: renamed from: com.byazt.oy.e$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 37, 1482})
    public static class a {

        /* JADX INFO: renamed from: a */
        public final boolean f41725a;

        /* JADX INFO: renamed from: vf */
        public final int f41726vf;

        private a(int i, boolean z) {
            this.f41726vf = i;
            this.f41725a = z;
        }

        /* JADX INFO: renamed from: vf */
        public static a m44468vf(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            return new a(jSONObject.optInt("error_code"), jSONObject.optBoolean("result"));
        }
    }
}
