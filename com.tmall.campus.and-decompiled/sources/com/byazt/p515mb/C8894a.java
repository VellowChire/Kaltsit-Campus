package com.byazt.p515mb;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import com.ali.user.mobile.register.RegistConstants;
import com.ali.user.open.tbauth.TbAuthConstants;
import com.anythink.core.common.p117d.C4559i;
import com.baidu.mobads.sdk.internal.C5781d;
import com.byazt.aka.C7004t;
import com.byazt.hpr.C8149vf;
import com.byazt.p291bw.C7303vf;
import com.byazt.p364fe.C7763dt;
import com.byazt.p380fy.C7917dt;
import com.byazt.p380fy.C7918t;
import com.byazt.p420hs.C8155a;
import com.byazt.p420hs.C8156t;
import com.byazt.p420hs.C8157vf;
import com.byazt.p472jy.C8581vf;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8653i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.HandlerC8813gn;
import com.byazt.p534mz.C9039a;
import com.byazt.p540nf.InterfaceC9133dt;
import com.byazt.p545nl.PluginConstants;
import com.byazt.p548no.C9192a;
import com.byazt.p551nt.C9221a;
import com.byazt.p551nt.C9222c;
import com.byazt.p551nt.C9223cp;
import com.byazt.p551nt.C9226e;
import com.byazt.p551nt.C9233ju;
import com.byazt.p551nt.C9238n;
import com.byazt.p551nt.C9246vf;
import com.byazt.p551nt.C9247w;
import com.byazt.p551nt.C9248ww;
import com.byazt.p567om.C9313a;
import com.byazt.p575oy.C9420y;
import com.byazt.p576oz.C9425i;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p634rp.InterfaceC9809i;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p634rp.InterfaceC9824t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p682tq.AbstractC10149vf;
import com.byazt.p688tw.C10172w;
import com.byazt.p688tw.InterfaceC10164i;
import com.byazt.p709ux.C10287a;
import com.byazt.p720vi.AbstractC10337dt;
import com.byazt.p720vi.C10338i;
import com.byazt.p791yk.C10923w;
import com.byazt.p796yt.C10956vf;
import com.byazt.p809zf.C11065a;
import com.byazt.p817zn.C11114cp;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11143tn;
import com.byazt.p817zn.DeviceUtils;
import com.byazt.vog.C10349dt;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.kuaishou.weapon.p887p0.C13009t;
import com.kwad.sdk.api.core.RequestParamsUtils;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import com.mobile.auth.gatewayauth.Constant;
import com.taobao.accs.common.Constants;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import mtopsdk.common.util.HttpHeaderConstant;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.mb.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 983, 63})
public class C8894a implements InterfaceC9804fj.vf {

    /* JADX INFO: renamed from: dt */
    @SuppressLint({"StaticFieldLeak"})
    public static volatile C8894a f39315dt = null;

    /* JADX INFO: renamed from: fo */
    public static boolean f39316fo = true;

    /* JADX INFO: renamed from: vf */
    public static volatile boolean f39317vf = false;

    /* JADX INFO: renamed from: a */
    public final InterfaceC8896vf f39318a;

    /* JADX INFO: renamed from: t */
    public final Context f39322t;

    /* JADX INFO: renamed from: y */
    public final HandlerC8813gn f39324y;

    /* JADX INFO: renamed from: i */
    public final AtomicInteger f39320i = new AtomicInteger(0);

    /* JADX INFO: renamed from: w */
    public final AtomicBoolean f39323w = new AtomicBoolean(false);

    /* JADX INFO: renamed from: mj */
    public final AtomicBoolean f39321mj = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g */
    public final AtomicBoolean f39319g = new AtomicBoolean(false);

    /* JADX INFO: renamed from: z */
    public int f39325z = -1;

    /* JADX INFO: renamed from: com.byazt.mb.a$t */
    public interface t {

        /* JADX INFO: renamed from: vf */
        public static final String f39351vf = C9238n.m43555vf() + ".openadsdk.permission.TT_PANGOLIN";
    }

    /* JADX INFO: renamed from: vf */
    public static C8894a m41370vf(InterfaceC8896vf interfaceC8896vf) {
        if (f39315dt == null) {
            synchronized (C8894a.class) {
                try {
                    if (f39315dt == null) {
                        f39315dt = new C8894a(interfaceC8896vf);
                    }
                } finally {
                }
            }
        }
        return f39315dt;
    }

    private C8894a(InterfaceC8896vf interfaceC8896vf) {
        this.f39318a = interfaceC8896vf == null ? C8155a.m36855a() : interfaceC8896vf;
        Context context = C8155a.getContext();
        this.f39322t = context;
        this.f39324y = new HandlerC8813gn(Looper.getMainLooper(), this);
        if (C8157vf.m36867l().m36887h()) {
            try {
                context.registerReceiver(new a(), new IntentFilter("com.bytedance.msdk.core.setting.SettingsReceiver"), t.f39351vf, null);
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public C8894a m41392vf() {
        C8651a.m40003dt("SdkSettingsHelper", "setting resetRetryCount...");
        this.f39320i.set(0);
        this.f39319g.set(false);
        HandlerC8813gn handlerC8813gn = this.f39324y;
        if (handlerC8813gn != null) {
            handlerC8813gn.removeCallbacksAndMessages(null);
        }
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public void m41394vf(int i, JSONObject jSONObject) {
        try {
            if (this.f39323w.get()) {
                this.f39325z = i;
                C8651a.m40000a("SdkSettingsHelper", "setting 正在加载，无需再次发起请求...");
            } else {
                C8653i.m40019dt(new vf(null, i, jSONObject));
            }
        } catch (Throwable th) {
            C8651a.m40010vf("SdkSettingsHelper", "load sdk settings error: ", th);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m41393vf(int i) {
        if (this.f39319g.get()) {
            C8651a.m40003dt("SdkSettingsHelper", "setting 正在尝试拉取配置中...");
            return;
        }
        C8651a.m40003dt("SdkSettingsHelper", "setting 尝试拉取配置...");
        m41392vf();
        m41391a(i, null);
    }

    /* JADX INFO: renamed from: a */
    public void m41391a(int i, JSONObject jSONObject) {
        ((InterfaceC9824t) C9619dt.getService("embed_applog")).getDid();
        try {
            if (!m41365i()) {
                C8651a.m40000a("SdkSettingsHelper", "setting 缓存未过期，无需再次发起请求...");
            } else if (this.f39323w.get()) {
                C8651a.m40000a("SdkSettingsHelper", "setting 正在加载，无需再次发起请求...");
            } else {
                C8653i.m40019dt(new vf(null, i, jSONObject));
            }
        } catch (Throwable th) {
            C8651a.m40010vf("SdkSettingsHelper", "load sdk settings error: ", th);
        }
    }

    /* JADX INFO: renamed from: i */
    private boolean m41365i() {
        long j = C8581vf.m39682vf().getLong("max_expire_time", 0L);
        if (this.f39321mj.get() && System.currentTimeMillis() > j) {
            C8651a.m40000a("SdkSettingsHelper", "setting 缓存过期，再次发起请求...");
            this.f39321mj.set(false);
            m41392vf();
        }
        return System.currentTimeMillis() > j;
    }

    /* JADX INFO: renamed from: vf */
    private void m41381vf(InterfaceC10164i interfaceC10164i, C7303vf c7303vf, int i, JSONObject jSONObject) throws Throwable {
        long j;
        C8581vf.m39682vf().remove("server_dist_host");
        m41380vf(interfaceC10164i, c7303vf);
        C7918t.m35112w();
        C8651a.m40003dt("SdkSettingsHelper", "setting 配置拉取失败，尝试再次拉取... mLoadingSuccess:" + this.f39321mj.get() + " mRetryCount:" + (this.f39320i.get() + 1));
        this.f39323w.set(false);
        if (this.f39321mj.get()) {
            this.f39319g.set(false);
            this.f39324y.removeCallbacksAndMessages(null);
            return;
        }
        if (this.f39320i.get() > 3) {
            C8651a.m40003dt("SdkSettingsHelper", "setting 最多尝试四次拉取... ");
            return;
        }
        this.f39319g.set(true);
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.arg1 = this.f39320i.get();
        messageObtain.arg2 = i;
        messageObtain.obj = jSONObject;
        int i2 = this.f39320i.get();
        if (i2 < 3) {
            long j2 = 1;
            for (int i3 = 0; i3 <= i2; i3++) {
                j2 *= 3;
            }
            j = j2 * 1000;
        } else {
            j = C4559i.l.f11441c;
        }
        this.f39320i.incrementAndGet();
        this.f39324y.removeCallbacksAndMessages(null);
        this.f39324y.sendMessageDelayed(messageObtain, j);
        C8651a.m40000a("SdkSettingsHelper", "setting 重试次数:" + (i2 + 1) + "  重试间隔：" + j);
    }

    /* JADX INFO: renamed from: vf */
    private Map<String, String> m41372vf(Map<String, String> map) {
        if (map == null || map.size() == 0) {
            return null;
        }
        HashMap map2 = new HashMap();
        for (String str : map.keySet()) {
            if (!TextUtils.isEmpty(str)) {
                map2.put(str.toLowerCase(), map.get(str));
            }
        }
        return map2;
    }

    /* JADX INFO: renamed from: vf */
    private void m41380vf(final InterfaceC10164i interfaceC10164i, final C7303vf c7303vf) {
        C8653i.m40024t(new Runnable() { // from class: com.byazt.mb.a.1
            @Override // java.lang.Runnable
            public void run() {
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m41395vf(final InterfaceC10164i interfaceC10164i) {
        int i = this.f39325z;
        if (i == 2 || i == 3) {
            this.f39325z = -1;
            m41394vf(i, (JSONObject) null);
        }
        if (interfaceC10164i != null) {
            final List<String> listM36930ww = C8157vf.m36867l().m36930ww();
            C8653i.m40024t(new Runnable() { // from class: com.byazt.mb.a.2
                @Override // java.lang.Runnable
                public void run() {
                    interfaceC10164i.mo41545vf(C8155a.m36855a().m41520vf(listM36930ww));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m41384vf(JSONObject jSONObject, String str, long j) {
        try {
            jSONObject.put(str, SystemClock.elapsedRealtime() - j);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m41386vf(final boolean z, final InterfaceC10164i interfaceC10164i, final int i, final JSONObject jSONObject) {
        C8651a.m40000a("SdkSettingsHelper", "requestSetting requestType: ".concat(String.valueOf(i)));
        final int[] iArr = {0};
        final int[] iArr2 = new int[1];
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final JSONObject jSONObject2 = new JSONObject();
        Map<String, JSONObject> mapM45008a = C9425i.m45003dt().m45008a(i);
        final JSONObject jSONObject3 = mapM45008a.get("event_label_value_root");
        JSONObject jSONObject4 = mapM45008a.get("config_req_label_value_root");
        C10338i c10338iM53991a = C9039a.m42502vf().m42503a().m53991a();
        c10338iM53991a.m50510vf(C8156t.m36864vf());
        String strM36932y = C8157vf.m36867l().m36932y();
        if (!TextUtils.isEmpty(strM36932y)) {
            c10338iM53991a.m50504a("X-Tt-Env", strM36932y);
            c10338iM53991a.m50504a("x-use-ppe", "1");
        }
        c10338iM53991a.m50504a(RequestParamsUtils.USER_AGENT_KEY, C10287a.f46706vf);
        try {
            JSONObject jSONObjectM41362a = m41362a(jSONObject4);
            m41384vf(jSONObject2, "params", jElapsedRealtime);
            final boolean z2 = !C8155a.m36855a().m41535w();
            if (z2) {
                c10338iM53991a.m50504a("x-pglcypher", "4");
                c10338iM53991a.m50521vf("application/octet-stream", C9238n.m43549a(jSONObjectM41362a.toString()));
                if (c10338iM53991a.m50518i() != null && c10338iM53991a.m50518i().f33836i != null) {
                    C9238n.m43559vf(C8156t.m36864vf(), c10338iM53991a.m50518i().f33836i, true);
                }
            } else {
                c10338iM53991a.m50519t(m41368t(jSONObjectM41362a));
                if (c10338iM53991a.m50518i() != null && c10338iM53991a.m50518i().f33835dt != null) {
                    C9238n.m43559vf(C8156t.m36864vf(), c10338iM53991a.m50518i().f33835dt, true);
                }
            }
            m41384vf(jSONObject2, "encrypt", jElapsedRealtime);
            c10338iM53991a.m50520vf(new AbstractC10149vf() { // from class: com.byazt.mb.a.3
                @Override // com.byazt.p682tq.AbstractC10149vf
                /* JADX INFO: renamed from: vf */
                public void mo28623vf(AbstractC10337dt abstractC10337dt, final C11065a c11065a) {
                    C8894a.this.m41384vf(jSONObject2, "net", jElapsedRealtime);
                    C8653i.m40030vf(new Runnable() { // from class: com.byazt.mb.a.3.1
                        /* JADX WARN: Can't wrap try/catch for region: R(12:23|81|24|25|91|(4:27|(1:29)|32|(4:89|34|35|36)(2:40|36))(3:41|(2:43|(4:93|45|46|47)(2:50|47))(7:51|(2:53|(4:85|55|56|57)(2:62|57))(1:(1:64)(1:65))|66|67|68|95|69)|72)|37|66|67|68|95|69) */
                        /* JADX WARN: Code restructure failed: missing block: B:71:0x01ee, code lost:
                        
                            r0 = th;
                         */
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public void run() {
                            char c;
                            boolean z3;
                            JSONObject jSONObject5;
                            int iOptInt;
                            JSONObject jSONObject6;
                            String str;
                            char c2;
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            C8894a.this.m41384vf(jSONObject2, "thread", jElapsedRealtime);
                            int[] iArr3 = {-1};
                            C11065a c11065a2 = c11065a;
                            boolean z4 = false;
                            if (c11065a2 != null) {
                                iArr2[0] = c11065a2.m53974a();
                                if (C9238n.m43560vf(c11065a)) {
                                    C9238n.m43559vf(C8156t.m36864vf(), c11065a.m53988z(), false);
                                    String strM43557vf = C9238n.m43557vf(c11065a.m53988z());
                                    AnonymousClass3 anonymousClass32 = AnonymousClass3.this;
                                    C8894a.this.m41384vf(jSONObject2, "decrypt", jElapsedRealtime);
                                    if (C8894a.f39316fo) {
                                        boolean unused = C8894a.f39316fo = false;
                                        try {
                                            jSONObject2.put("isFirstDecrypt", 1);
                                        } catch (JSONException e) {
                                            C8826qa.m41139vf(e);
                                        }
                                    }
                                    if (!TextUtils.isEmpty(strM43557vf)) {
                                        try {
                                            JSONObject jSONObject7 = new JSONObject(strM43557vf);
                                            AnonymousClass3 anonymousClass33 = AnonymousClass3.this;
                                            C8894a.this.m41387vf(iArr2, iArr, c11065a, jSONObject7, strM43557vf, iArr3, interfaceC10164i, jSONObject2, i, z2, jElapsedRealtime, jSONObject);
                                            z3 = true;
                                            c = 0;
                                        } catch (Throwable th) {
                                            AnonymousClass3 anonymousClass34 = AnonymousClass3.this;
                                            c2 = 0;
                                            iArr2[0] = 81014;
                                            C8894a c8894a = C8894a.this;
                                            InterfaceC10164i interfaceC10164i2 = interfaceC10164i;
                                            int i2 = i;
                                            String message = th.getMessage();
                                            AnonymousClass3 anonymousClass35 = AnonymousClass3.this;
                                            c8894a.m41379vf(interfaceC10164i2, i2, 81014, message, z2, jSONObject);
                                            c = c2;
                                            z3 = true;
                                        }
                                    } else {
                                        c2 = 0;
                                        AnonymousClass3 anonymousClass36 = AnonymousClass3.this;
                                        iArr2[0] = 81015;
                                        C8894a.this.m41379vf(interfaceC10164i, i, 81015, "response body is null", z2, jSONObject);
                                    }
                                    c = c2;
                                    z3 = true;
                                } else if (c11065a.m53978i() != null) {
                                    C9238n.m43559vf(C8156t.m36864vf(), c11065a.m53978i(), false);
                                    try {
                                        jSONObject5 = new JSONObject(c11065a.m53978i());
                                        iOptInt = jSONObject5.optInt("cypher", -1);
                                        try {
                                        } catch (Throwable th2) {
                                            th = th2;
                                            z3 = z4;
                                            c = 0;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        c = 0;
                                        z3 = true;
                                    }
                                    if (iOptInt == 4) {
                                        String strOptString = jSONObject5.optString("message");
                                        InterfaceC9809i interfaceC9809iM43561w = C9238n.m43561w();
                                        String strDecryptWithCBC = interfaceC9809iM43561w != null ? interfaceC9809iM43561w.decryptWithCBC(strOptString) : null;
                                        if (TextUtils.isEmpty(strDecryptWithCBC)) {
                                            jSONObject6 = jSONObject5;
                                            str = strDecryptWithCBC;
                                        } else {
                                            try {
                                                jSONObject6 = new JSONObject(strDecryptWithCBC);
                                            } catch (Throwable th4) {
                                                C8826qa.m41139vf(th4);
                                                C8651a.m40009vf("SdkSettingsHelper", ">>>>> setting data error: " + th4.toString());
                                                jSONObject6 = jSONObject5;
                                            }
                                            str = strDecryptWithCBC;
                                        }
                                    } else {
                                        if (iOptInt == 2) {
                                            String strM43556vf = C9238n.m43556vf(jSONObject5.optString("message"));
                                            if (TextUtils.isEmpty(strM43556vf)) {
                                                jSONObject6 = jSONObject5;
                                                str = strM43556vf;
                                            } else {
                                                try {
                                                    jSONObject6 = new JSONObject(strM43556vf);
                                                } catch (Throwable th5) {
                                                    C8651a.m40009vf("SdkSettingsHelper", ">>>>> setting data error: " + th5.toString());
                                                    jSONObject6 = jSONObject5;
                                                }
                                                str = strM43556vf;
                                            }
                                        } else {
                                            z4 = true;
                                            if (iOptInt == 1) {
                                                String strM43606a = C9246vf.m43606a(jSONObject5.optString("message"), C9221a.m43480vf());
                                                if (TextUtils.isEmpty(strM43606a)) {
                                                    jSONObject6 = jSONObject5;
                                                    str = strM43606a;
                                                } else {
                                                    try {
                                                        C8651a.m40009vf("SdkSettingsHelper", "setting data : " + strM43606a.toString());
                                                        jSONObject6 = new JSONObject(strM43606a);
                                                    } catch (Throwable th6) {
                                                        C8651a.m40010vf("SdkSettingsHelper", "setting data error: ", th6);
                                                        jSONObject6 = jSONObject5;
                                                    }
                                                    str = strM43606a;
                                                }
                                            } else if (iOptInt == 0) {
                                                String strOptString2 = jSONObject5.optString("message");
                                                str = strOptString2;
                                                jSONObject6 = new JSONObject(strOptString2);
                                            } else {
                                                jSONObject6 = jSONObject5;
                                                str = null;
                                            }
                                            AnonymousClass3 anonymousClass37 = AnonymousClass3.this;
                                            C8894a.this.m41384vf(jSONObject2, "decrypt", jElapsedRealtime);
                                            AnonymousClass3 anonymousClass38 = AnonymousClass3.this;
                                            z3 = true;
                                            c = 0;
                                            C8894a.this.m41387vf(iArr2, iArr, c11065a, jSONObject6, str, iArr3, interfaceC10164i, jSONObject2, i, z2, jElapsedRealtime, jSONObject);
                                        }
                                        AnonymousClass3 anonymousClass39 = AnonymousClass3.this;
                                        iArr2[c] = 81006;
                                        C8894a c8894a2 = C8894a.this;
                                        InterfaceC10164i interfaceC10164i3 = interfaceC10164i;
                                        int i3 = i;
                                        String message2 = th.getMessage();
                                        AnonymousClass3 anonymousClass310 = AnonymousClass3.this;
                                        c8894a2.m41379vf(interfaceC10164i3, i3, 81006, message2, z2, jSONObject);
                                    }
                                    z4 = true;
                                    AnonymousClass3 anonymousClass372 = AnonymousClass3.this;
                                    C8894a.this.m41384vf(jSONObject2, "decrypt", jElapsedRealtime);
                                    AnonymousClass3 anonymousClass382 = AnonymousClass3.this;
                                    z3 = true;
                                    c = 0;
                                    C8894a.this.m41387vf(iArr2, iArr, c11065a, jSONObject6, str, iArr3, interfaceC10164i, jSONObject2, i, z2, jElapsedRealtime, jSONObject);
                                } else {
                                    c = 0;
                                    z3 = true;
                                    AnonymousClass3 anonymousClass311 = AnonymousClass3.this;
                                    iArr2[0] = 81013;
                                    C8894a.this.m41379vf(interfaceC10164i, i, 81013, "response body is null", z2, jSONObject);
                                }
                            } else {
                                c = 0;
                                z3 = true;
                                AnonymousClass3 anonymousClass312 = AnonymousClass3.this;
                                iArr2[0] = 81007;
                                C8894a.this.m41379vf(interfaceC10164i, i, 81007, "response is null", z2, jSONObject);
                            }
                            AnonymousClass3 anonymousClass313 = AnonymousClass3.this;
                            int i4 = iArr[c];
                            int i5 = iArr2[c];
                            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                            AnonymousClass3 anonymousClass314 = AnonymousClass3.this;
                            C7917dt.m35068vf(i4, i5, jElapsedRealtime2 - jElapsedRealtime, z, i == 0 ? z3 : c, jSONObject3, iArr3[c], jSONObject2);
                        }
                    });
                }

                @Override // com.byazt.p682tq.AbstractC10149vf
                /* JADX INFO: renamed from: vf */
                public void mo28624vf(AbstractC10337dt abstractC10337dt, final IOException iOException) {
                    C8653i.m40030vf(new Runnable() { // from class: com.byazt.mb.a.3.2
                        @Override // java.lang.Runnable
                        public void run() {
                            C8651a.m40003dt("SdkSettingsHelper", "----网络错误，服务器无响应，稍后会尝试重新拉取配置----，setting request failed..." + iOException.getMessage());
                            C8894a.this.f39323w.set(false);
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            iArr[0] = 0;
                            iArr2[0] = -2;
                            C8894a c8894a = C8894a.this;
                            InterfaceC10164i interfaceC10164i2 = interfaceC10164i;
                            int i2 = i;
                            String str = "request fail：" + iOException.getMessage();
                            AnonymousClass3 anonymousClass32 = AnonymousClass3.this;
                            c8894a.m41379vf(interfaceC10164i2, i2, -2, str, z2, jSONObject);
                            AnonymousClass3 anonymousClass33 = AnonymousClass3.this;
                            int i3 = iArr[0];
                            int i4 = iArr2[0];
                            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                            AnonymousClass3 anonymousClass34 = AnonymousClass3.this;
                            C7917dt.m35068vf(i3, i4, jElapsedRealtime2 - jElapsedRealtime, z, i == 0, jSONObject3, -1L, null);
                        }
                    });
                }
            });
        } catch (UnsatisfiedLinkError e) {
            C8826qa.m41139vf(e);
            C8149vf.m36815vf().m36825vf(81017, "GM接口请求异常");
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m41396vf(PluginValueSet pluginValueSet, final JSONObject jSONObject) {
        m41382vf(pluginValueSet);
        InterfaceC8896vf interfaceC8896vf = this.f39318a;
        if (interfaceC8896vf != null) {
            interfaceC8896vf.mo41521vf();
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C10923w.m53287a();
        C10338i c10338iM53991a = C9039a.m42502vf().m42503a().m53991a();
        c10338iM53991a.m50510vf(C8156t.m36864vf());
        c10338iM53991a.m50504a(RequestParamsUtils.USER_AGENT_KEY, C10287a.f46706vf);
        try {
            JSONObject jSONObjectM41361a = m41361a(pluginValueSet);
            c10338iM53991a.m50504a("x-pglcypher", "4");
            c10338iM53991a.m50521vf("application/octet-stream", C9238n.m43549a(jSONObjectM41361a.toString()));
            c10338iM53991a.m50520vf(new AbstractC10149vf() { // from class: com.byazt.mb.a.4
                /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
                @Override // com.byazt.p682tq.AbstractC10149vf
                /* JADX INFO: renamed from: vf */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void mo28623vf(AbstractC10337dt abstractC10337dt, C11065a c11065a) {
                    JSONObject jSONObject2;
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (c11065a == null) {
                        return;
                    }
                    try {
                        if (C9238n.m43560vf(c11065a)) {
                            jSONObject2 = new JSONObject(C9238n.m43557vf(c11065a.m53988z()));
                        } else if (!TextUtils.isEmpty(c11065a.m53978i())) {
                            JSONObject jSONObject3 = new JSONObject(c11065a.m53978i());
                            if (jSONObject3.optInt("cypher", -1) == 4) {
                                String strOptString = jSONObject3.optString("message");
                                InterfaceC9809i interfaceC9809iM43561w = C9238n.m43561w();
                                String strDecryptWithCBC = interfaceC9809iM43561w != null ? interfaceC9809iM43561w.decryptWithCBC(strOptString) : null;
                                jSONObject2 = !TextUtils.isEmpty(strDecryptWithCBC) ? new JSONObject(strDecryptWithCBC) : null;
                            }
                        }
                        if (jSONObject2 == null) {
                            return;
                        }
                        int iOptInt = jSONObject2.optInt("state_code", -80000);
                        if (iOptInt == 20000) {
                            C8894a.this.f39318a.mo41526vf(jSONObject2, jSONObject, true);
                            C10923w.m53297vf(jCurrentTimeMillis2, true, "", 1);
                        } else {
                            C8894a.this.f39318a.mo41526vf(jSONObject2, jSONObject, false);
                            C10923w.m53297vf(jCurrentTimeMillis2, false, jSONObject2.optString("message"), iOptInt);
                        }
                    } catch (Throwable unused) {
                    }
                }

                @Override // com.byazt.p682tq.AbstractC10149vf
                /* JADX INFO: renamed from: vf */
                public void mo28624vf(AbstractC10337dt abstractC10337dt, IOException iOException) {
                    C10923w.m53297vf(System.currentTimeMillis() - jCurrentTimeMillis, false, iOException.getMessage(), -2);
                }
            });
        } catch (UnsatisfiedLinkError unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m41382vf(PluginValueSet pluginValueSet) {
        String str = (String) pluginValueSet.objectValue(261001, String.class);
        C8157vf.m36867l().m36907t(str);
        C9420y.m44864qa().m44933t(str);
        SparseArray sparseArray = (SparseArray) pluginValueSet.objectValue(261012, SparseArray.class);
        if (sparseArray != null) {
            C9420y.m44864qa().m44945vf(new C7763dt(sparseArray));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m41387vf(int[] iArr, int[] iArr2, C11065a c11065a, JSONObject jSONObject, String str, int[] iArr3, InterfaceC10164i interfaceC10164i, JSONObject jSONObject2, int i, boolean z, long j, JSONObject jSONObject3) {
        String str2;
        String str3;
        String str4;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        Map<String, String> mapM41372vf = m41372vf(c11065a.m53975dt());
        if (mapM41372vf != null) {
            str3 = mapM41372vf.get("active-control");
            str4 = mapM41372vf.get(TimeDisplaySetting.TIME_DISPLAY_SETTING);
            str2 = mapM41372vf.get(C13009t.f54758s);
        } else {
            str2 = null;
            str3 = null;
            str4 = null;
        }
        String strM43481vf = C9222c.m43481vf(str + str3 + str4);
        if (!TextUtils.isEmpty(strM43481vf) && strM43481vf.equalsIgnoreCase(str2)) {
            C8155a.m36855a().m41472dt(str3);
        }
        m41383vf(jSONObject);
        int iOptInt = jSONObject.optInt("state_code", -80000);
        String strOptString = jSONObject.optString("message");
        if (iOptInt == 20000) {
            iArr[0] = 20000;
        }
        if (iOptInt == 30004) {
            iArr[0] = 30004;
            this.f39323w.set(false);
            this.f39319g.set(false);
            this.f39324y.removeCallbacksAndMessages(null);
            this.f39318a.mo41525vf(jSONObject);
            m41395vf(interfaceC10164i);
            C7918t.m35092i();
            m41385vf(z, jElapsedRealtime);
            return;
        }
        if (iOptInt == 20000 && !TextUtils.isEmpty(jSONObject.toString())) {
            iArr2[0] = 1;
            iArr[0] = 20000;
            String strM53978i = c11065a.m53978i();
            if (strM53978i != null) {
                iArr3[0] = strM53978i.length();
            }
            this.f39319g.set(false);
            this.f39324y.removeCallbacksAndMessages(null);
            this.f39321mj.set(true);
            this.f39318a.mo41527vf(jSONObject, false, false, jSONObject3);
            m41384vf(jSONObject2, "parse_save", j);
            this.f39323w.set(false);
            m41395vf(interfaceC10164i);
            C7918t.m35092i();
            if (C8157vf.m36867l().m36887h()) {
                m41390y();
            }
            m41385vf(z, jElapsedRealtime);
            return;
        }
        if (iOptInt != -80000) {
            iArr[0] = iOptInt;
        }
        m41379vf(interfaceC10164i, i, iArr[0], (!TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(jSONObject.optString("msg"))) ? strOptString : jSONObject.optString("msg"), z, jSONObject3);
    }

    /* JADX INFO: renamed from: vf */
    private void m41385vf(boolean z, long j) {
        C9248ww.m43635vf(z ? "v4Enc_config" : "v2Enc_config", true, j, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m41379vf(InterfaceC10164i interfaceC10164i, int i, int i2, String str, boolean z, JSONObject jSONObject) {
        if (z) {
            try {
                C8155a.m36855a().m41528vf(true);
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
                return;
            }
        }
        C9248ww.m43635vf(z ? "v4Enc_config" : "v2Enc_config", false, 0L, "code = " + i2 + "，msg = " + str);
        C8651a.m40003dt("SdkSettingsHelper", "----拉取配置失败: " + i2 + " msg = " + str);
        m41381vf(interfaceC10164i, new C7303vf(i2, str), i, jSONObject);
        if (C8155a.m36855a().m41460ab()) {
            return;
        }
        C8149vf.m36815vf().m36825vf(i2, "聚合config请求失败 code = " + i2 + " msg = " + str);
    }

    /* JADX INFO: renamed from: vf */
    public static String m41371vf(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        try {
            try {
                th.printStackTrace(printWriter);
                String string = stringWriter.toString();
                try {
                    stringWriter.close();
                } catch (IOException unused) {
                }
                printWriter.close();
                return string;
            } catch (IOException unused2) {
                printWriter.close();
                return null;
            }
        } catch (Exception unused3) {
            stringWriter.close();
            printWriter.close();
            return null;
        } catch (Throwable th2) {
            try {
                stringWriter.close();
            } catch (IOException unused4) {
            }
            printWriter.close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m41383vf(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.optBoolean("remote_log_enabled")) {
                C8651a.m40006vf();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m41362a(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(TimeDisplaySetting.TIME_DISPLAY_SETTING, System.currentTimeMillis());
            jSONObject2.put("media_sdk_version", C10287a.m50322a());
            jSONObject2.put(PluginConstants.KEY_PLUGIN_VERSION, C10287a.m50323dt());
            jSONObject2.put("is_fusion", 1);
            jSONObject2.put("app_id", C8157vf.m36867l().m36892ju());
            jSONObject2.put("package_name", C9238n.m43555vf());
            jSONObject2.put("app_version", C9238n.m43553t());
            InterfaceC9811ju interfaceC9811ju = (InterfaceC9811ju) C9619dt.getService("device_info_new");
            InterfaceC9824t interfaceC9824t = (InterfaceC9824t) C9619dt.getService("embed_applog");
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("android_id", DeviceUtils.m54172a());
            String strM54189vf = DeviceUtils.m54189vf((Boolean) null);
            jSONObject3.put("imei", strM54189vf);
            jSONObject3.put("imei_md5", C9222c.m43481vf(strM54189vf));
            jSONObject3.put("oaid", interfaceC9824t.getOAID(false));
            jSONObject3.put("applog_did", interfaceC9824t.getDid());
            jSONObject3.put("publisher_did", C8157vf.m36867l().m36891jq());
            jSONObject3.put(Constants.KEY_CONN_TYPE, C11114cp.m54301vf());
            jSONObject3.put("os", interfaceC9811ju.getOs());
            jSONObject3.put("os_version", interfaceC9811ju.getOsVersion());
            jSONObject3.put(Constant.LOGIN_ACTIVITY_VENDOR_KEY, interfaceC9811ju.getVendor());
            jSONObject3.put("device_model", interfaceC9811ju.getDeviceModel());
            jSONObject3.put("mcc", interfaceC9811ju.getMcc());
            jSONObject3.put("mnc", interfaceC9811ju.getMnc());
            jSONObject3.put("time_zone", interfaceC9811ju.getTimeZone());
            jSONObject3.put(TbAuthConstants.f4322IP, C11143tn.m54635vf());
            jSONObject3.put("locale_language", interfaceC9811ju.getLocalLanguage());
            jSONObject3.put("total_space", String.valueOf(C11136po.m54484cz()));
            jSONObject3.put("carrier_name", interfaceC9811ju.getCarrierName());
            jSONObject3.put("device_name", interfaceC9811ju.getDeviceName());
            jSONObject3.put("pb", "");
            jSONObject3.put("boot", interfaceC9811ju.getBoot());
            jSONObject3.put(RegistConstants.REGISTER_COUNTRY_CODE, C8155a.m36855a().m41491l());
            jSONObject3.put("total_mem", C11136po.m54515l());
            jSONObject3.put("device_type", interfaceC9811ju.getDeviceModel());
            jSONObject3.put("language", interfaceC9811ju.getLanguage());
            jSONObject3.put("android_os_version_int", Build.VERSION.SDK_INT);
            jSONObject2.put("device", jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put(C5781d.f21544a, C8157vf.m36867l().m36906t());
            jSONObject2.put("app", jSONObject4);
            jSONObject2.put("grouping_params", m41374vf(C8157vf.m36867l().m36899ot()));
            JSONObject jSONObjectM41360a = m41360a(C8157vf.m36867l().m36899ot());
            if (jSONObjectM41360a != null) {
                jSONObject2.put("user_defined_grouping_params", jSONObjectM41360a);
            }
            if (!C8157vf.m36867l().m36897mj()) {
                jSONObject2.put(HttpHeaderConstant.ETAG, C8155a.m36855a().m41481h());
            }
            if (C9247w.m43622vf(this.f39322t) != null) {
                jSONObject2.put("latitude", r1.f41035vf);
                jSONObject2.put("longitude", r1.f41034a);
            }
            jSONObject2.put("adn_version_list", m41389w());
            C9425i.m45003dt().m45013vf(jSONObject2, jSONObject);
            C9425i.m45003dt().m45012vf(jSONObject2);
            List<String> listM36930ww = C8157vf.m36867l().m36930ww();
            if (listM36930ww != null && listM36930ww.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = listM36930ww.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                jSONObject2.put("primerit_list", jSONArray);
            }
            if (!C9233ju.m43528vf()) {
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("err_type", 1);
                jSONObject5.put("err_msg", "applog so加载失败");
                jSONObject2.put("monitor_alarm", jSONObject5);
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        return jSONObject2;
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m41361a(PluginValueSet pluginValueSet) {
        JSONObject jSONObject = new JSONObject();
        if (pluginValueSet == null) {
            return jSONObject;
        }
        try {
            C10172w c10172wM26928vf = C7004t.m26928vf(C10956vf.m53534vf(pluginValueSet).m53538cz());
            jSONObject.put("need_simple_req", 1);
            jSONObject.put("app_id", pluginValueSet.objectValue(261001, String.class));
            jSONObject.put("media_sdk_version", C10287a.m50322a());
            jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, C10287a.m50323dt());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("os", ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getOs());
            jSONObject2.put("android_id", DeviceUtils.m54172a());
            jSONObject.put("device", jSONObject2);
            if (c10172wM26928vf != null) {
                jSONObject.put("grouping_params", m41374vf(c10172wM26928vf));
                jSONObject.put("user_defined_grouping_params", m41360a(c10172wM26928vf));
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m41374vf(C10172w c10172w) {
        String strM49634a;
        JSONObject jSONObject = new JSONObject();
        if (c10172w != null) {
            try {
                strM49634a = c10172w.m49634a();
            } catch (JSONException e) {
                C8826qa.m41139vf(e);
            }
        } else {
            strM49634a = "";
        }
        jSONObject.put("user_id", strM49634a);
        jSONObject.put("channel", c10172w != null ? c10172w.m49641t() : "");
        jSONObject.put("sub_channel", c10172w != null ? c10172w.m49636dt() : "");
        jSONObject.put("age", c10172w != null ? c10172w.m49638i() : 0);
        jSONObject.put("gender", c10172w != null ? c10172w.m49647w() : "");
        jSONObject.put("user_value_group", c10172w != null ? c10172w.m49640mj() : "");
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m41360a(C10172w c10172w) {
        Map<String, String> mapM49643vf;
        JSONObject jSONObject = new JSONObject();
        if (c10172w != null && (mapM49643vf = c10172w.m49643vf()) != null) {
            try {
                for (String str : mapM49643vf.keySet()) {
                    jSONObject.put(str, mapM49643vf.get(str));
                }
                return jSONObject;
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: w */
    private JSONObject m41389w() {
        JSONObject jSONObject = new JSONObject();
        List<String> listM41366mj = m41366mj();
        if (listM41366mj != null) {
            for (String str : listM41366mj) {
                InterfaceC9133dt interfaceC9133dtM44000vf = C9313a.m43996vf().m44000vf(str);
                if (interfaceC9133dtM44000vf != null) {
                    try {
                        jSONObject.put(str, interfaceC9133dtM44000vf.getNetworkSdkVersion());
                    } catch (JSONException e) {
                        C8826qa.m41139vf(e);
                    }
                }
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m41359a() {
        JSONObject jSONObject = new JSONObject();
        List<String> listM41366mj = m41366mj();
        if (listM41366mj != null) {
            for (String str : listM41366mj) {
                InterfaceC9133dt interfaceC9133dtM44000vf = C9313a.m43996vf().m44000vf(str);
                if (interfaceC9133dtM44000vf != null) {
                    try {
                        String networkSdkVersion = interfaceC9133dtM44000vf.getNetworkSdkVersion();
                        if (!TextUtils.isEmpty(networkSdkVersion)) {
                            jSONObject.put(str, networkSdkVersion);
                        }
                        String adapterVersion = interfaceC9133dtM44000vf.getAdapterVersion();
                        if (!TextUtils.isEmpty(adapterVersion)) {
                            jSONObject.put(str + "Adapter", adapterVersion);
                        }
                    } catch (JSONException e) {
                        C8826qa.m41139vf(e);
                    }
                }
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: mj */
    private static List<String> m41366mj() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(MediationConstant.ADN_PANGLE);
        arrayList.add("gdt");
        arrayList.add(MediationConstant.ADN_UNITY);
        arrayList.add("baidu");
        arrayList.add("sigmob");
        arrayList.add(MediationConstant.ADN_MINTEGRAL);
        arrayList.add("ks");
        arrayList.add(MediationConstant.ADN_KLEVIN);
        arrayList.add("xiaomi");
        return arrayList;
    }

    /* JADX INFO: renamed from: t */
    private String m41368t(JSONObject jSONObject) {
        JSONObject jSONObjectM43558vf = C9238n.m43558vf(jSONObject);
        if (jSONObjectM43558vf != null) {
            return jSONObjectM43558vf.toString();
        }
        return null;
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj.vf
    public void handleMsg(Message message) {
        if (message.what != 1) {
            return;
        }
        int i = message.arg1;
        int i2 = message.arg2;
        if (i == 3) {
            this.f39319g.set(false);
        }
        C8651a.m40003dt("SdkSettingsHelper", "setting 发起尝试拉取配置请求... mLoadingSuccess:" + this.f39321mj.get() + "tryCount:" + (i + 1));
        try {
            if (this.f39321mj.get()) {
                return;
            }
            Object obj = message.obj;
            m41391a(i2, obj instanceof JSONObject ? (JSONObject) obj : null);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: y */
    private static void m41390y() {
        if (C9420y.m44864qa().m44899gn() || C8155a.getContext() == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setPackage(C9238n.m43555vf());
        intent.setAction("com.bytedance.msdk.core.setting.SettingsReceiver");
        intent.putExtra("b_msg_id", 1);
        intent.putExtra("b_msg_process_name", C9226e.m43504a(C8155a.getContext()));
        C8155a.getContext().sendBroadcast(intent, t.f39351vf);
    }

    /* JADX INFO: renamed from: com.byazt.mb.a$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 983, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DECODER_OPENED_TIME})
    public class a extends BroadcastReceiver {
        private a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || C9420y.m44864qa().m44899gn()) {
                return;
            }
            C8651a.m40009vf("SdkSettingsHelper", "--==-- settings receiver");
            if (intent.getIntExtra("b_msg_id", -1) == 1) {
                if (!TextUtils.equals(intent.getStringExtra("b_msg_process_name"), C9226e.m43504a(C8894a.this.f39322t))) {
                    if (C8894a.this.f39318a != null) {
                        C8651a.m40009vf("SdkSettingsHelper", "--==-- settings receiver loadData");
                        C8894a.this.f39318a.mo41529vf(false, null);
                        C10349dt.m50545vf().m50552a();
                        C8651a.m40009vf("SdkSettingsHelper", "--==-- settings receiver loadData end");
                        return;
                    }
                    return;
                }
                C8651a.m40009vf("SdkSettingsHelper", "--==-- settings receiver, same process, return");
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.mb.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 983, 108})
    public class vf implements Runnable {

        /* JADX INFO: renamed from: a */
        public final InterfaceC10164i f39352a;

        /* JADX INFO: renamed from: dt */
        public final JSONObject f39353dt;

        /* JADX INFO: renamed from: t */
        public int f39354t;

        public vf(InterfaceC10164i interfaceC10164i, int i, JSONObject jSONObject) {
            this.f39352a = interfaceC10164i;
            this.f39354t = i;
            this.f39353dt = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!C9223cp.m43491vf(C8894a.this.f39322t)) {
                C8894a.this.f39318a.mo41529vf(false, null);
                return;
            }
            C8894a.this.f39323w.set(true);
            boolean zM41460ab = C8155a.m36855a().m41460ab();
            if (!C8894a.f39317vf) {
                boolean unused = C8894a.f39317vf = true;
                C7917dt.m35073vf(zM41460ab);
            }
            if (C9192a.m43268vf()) {
                return;
            }
            C8894a.this.m41386vf(zM41460ab, this.f39352a, this.f39354t, this.f39353dt);
        }
    }
}
