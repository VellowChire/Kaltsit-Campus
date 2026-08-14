package com.byazt.p545nl;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.SparseArray;
import com.byazt.evl.C7713a;
import com.byazt.evl.C7714t;
import com.byazt.mrm.C8985t;
import com.byazt.p313cv.C7434vf;
import com.byazt.p335du.AbstractC7564vf;
import com.byazt.p335du.C7561dt;
import com.byazt.p335du.C7562i;
import com.byazt.p335du.C7563t;
import com.byazt.p335du.C7565w;
import com.byazt.p351en.C7654vf;
import com.byazt.p398gu.C8061a;
import com.byazt.p545nl.C9154g;
import com.byazt.p555nx.C9256dt;
import com.byazt.p555nx.InterfaceC9258t;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9806g;
import com.byazt.p634rp.InterfaceC9818p;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p761xb.C10645t;
import com.byazt.p801yy.C11024a;
import com.byazt.uzl.C10298t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.EventListener;
import com.bykv.p828vk.openvk.api.proto.Initializer;
import com.bykv.p828vk.openvk.api.proto.Manager;
import com.bykv.p828vk.openvk.api.proto.Result;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.bytedance.android.openliveplugin.process.LiveProcessUtils;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.plugin.Plugin;
import com.bytedance.sdk.openadsdk.AdConfig;
import com.bytedance.sdk.openadsdk.ILiveAdCustomConfig;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.TTAdInteractionListener;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTAppContextHolder;
import com.bytedance.sdk.openadsdk.TTPluginListener;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.nl.fo */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1029, 88})
public class C9153fo extends AbstractC7564vf {

    /* JADX INFO: renamed from: vf */
    public static final vf f40565vf = new vf();

    /* JADX INFO: renamed from: i */
    public C9156mj f40570i;

    /* JADX INFO: renamed from: w */
    public SharedPreferences f40573w;

    /* JADX INFO: renamed from: a */
    public volatile Initializer f40566a = m42956i();

    /* JADX INFO: renamed from: t */
    public volatile Initializer f40572t = null;

    /* JADX INFO: renamed from: dt */
    public volatile Initializer f40567dt = null;

    /* JADX INFO: renamed from: mj */
    public boolean f40571mj = false;

    /* JADX INFO: renamed from: y */
    public int f40574y = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: g */
    public long f40569g = -1;

    /* JADX INFO: renamed from: fo */
    public InterfaceC9258t f40568fo = new InterfaceC9258t() { // from class: com.byazt.nl.fo.1
        @Override // com.byazt.p555nx.InterfaceC9258t
        /* JADX INFO: renamed from: vf */
        public Function<SparseArray<Object>, Object> mo42977vf(int i) {
            return C9153fo.this.m42965vf(i);
        }
    };

    /* JADX INFO: renamed from: z */
    public final Object f40575z = new Object();

    @Override // com.byazt.p335du.AbstractC7564vf
    /* JADX INFO: renamed from: a */
    public boolean mo32313a(Context context, AdConfig adConfig, TTAdSdk.InitCallback initCallback) {
        super.mo32313a(context, adConfig, initCallback);
        this.f40570i = C9156mj.m43028vf("duration");
        try {
            if (LiveProcessUtils.inLiveProcess(TTAppContextHolder.getContext()).booleanValue()) {
                return false;
            }
        } catch (Exception e) {
            C7565w.m32352a("_tt_ad_sdk_", e);
        }
        if (C7562i.m32307vf()) {
            m32311a(C7713a.m33652vf().m33657vf(false).m33654vf(4204).m33656vf("Only support >= 7.0").m33653a());
            return false;
        }
        C9159w.m43058vf(adConfig);
        return true;
    }

    @Override // com.byazt.p335du.AbstractC7564vf
    /* JADX INFO: renamed from: vf */
    public void mo32319vf(Result result) {
        super.mo32319vf(result);
        C9159w.m43056vf();
    }

    @Override // com.byazt.p335du.AbstractC7564vf
    /* JADX INFO: renamed from: vf */
    public boolean mo32321vf(Context context, C7714t c7714t) {
        boolean zM42974vf = m42974vf(context);
        if (zM42974vf && m42975w()) {
            C7565w.m32357t("_tt_ad_sdk_", "force pl");
            return false;
        }
        if (C10298t.m50358a()) {
            C7565w.m32355i("_tt_ad_sdk_", "this device does not support arm64-v8a abi");
            return false;
        }
        if (this.f40566a != null) {
            this.f40571mj = true;
            m32318vf(this.f40566a.getManager(), false);
            m42967vf(context, c7714t, zM42974vf);
            return false;
        }
        m32311a(C7713a.m33652vf().m33657vf(false).m33654vf(4206).m33653a());
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private void m42967vf(final Context context, final C7714t c7714t, boolean z) {
        long jM42961vf = m42961vf(z);
        if (jM42961vf > 0) {
            C7654vf.m33164vf().m33167t().postDelayed(new Runnable() { // from class: com.byazt.nl.fo.2
                @Override // java.lang.Runnable
                public void run() {
                    C7654vf.m33164vf().m33166dt().execute(new Runnable() { // from class: com.byazt.nl.fo.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Initializer initializer = C9153fo.this.f40566a;
                            if (C9153fo.this.m32320vf() || C9153fo.this.f40567dt == initializer) {
                                C7565w.m32357t("_tt_ad_sdk_", "skip boost init, plugin already finished");
                                return;
                            }
                            ValueSet valueSetM33661a = C7714t.m33660vf(c7714t.m33661a().sparseArray()).m33665vf(27, SystemClock.elapsedRealtime()).m33661a();
                            if (initializer != null) {
                                initializer.init(context, valueSetM33661a);
                            }
                        }
                    });
                }
            }, jM42961vf);
        } else {
            this.f40566a.init(context, c7714t.m33661a());
        }
    }

    @Override // com.byazt.p335du.AbstractC7564vf
    /* JADX INFO: renamed from: a */
    public void mo32310a(Context context, final C7714t c7714t) {
        C7565w.m32357t("_tt_ad_sdk_", "async init");
        this.f40570i.m43029a("wait_asyn_cost");
        C9154g.m42993vf(TTAppContextHolder.getContext()).m43009vf(new EventListener() { // from class: com.byazt.nl.fo.3
            @Override // com.bykv.p828vk.openvk.api.proto.EventListener
            public ValueSet onEvent(int i, Result result) {
                if (i == 0) {
                    if (result.isSuccess() && C9153fo.this.f40567dt == null) {
                        C7565w.m32353dt("_tt_ad_sdk_", "from event");
                        C9153fo.this.f40570i.m43029a("wait_pl_install");
                        C9153fo c9153fo = C9153fo.this;
                        c9153fo.m42971vf(c9153fo.f40570i, c7714t);
                        return null;
                    }
                    C7565w.m32353dt("_tt_ad_sdk_", "failed event");
                    return null;
                }
                if (i != 1 || !result.isSuccess() || C9153fo.this.f40567dt != null || c7714t == null) {
                    return null;
                }
                C9153fo.this.f40570i = C9156mj.m43028vf("duration");
                c7714t.m33665vf(1, SystemClock.elapsedRealtime());
                return null;
            }
        });
        if (C10298t.m50358a()) {
            C7565w.m32353dt("_tt_ad_sdk_", "start load pl.");
            m42971vf(this.f40570i, c7714t);
        } else if (m42958mj()) {
            C7565w.m32353dt("_tt_ad_sdk_", "force boost, dont load pl");
        } else if (m42974vf(context)) {
            C7565w.m32353dt("_tt_ad_sdk_", "start load pl..");
            m42971vf(this.f40570i, c7714t);
        } else {
            C7565w.m32353dt("_tt_ad_sdk_", "no pl");
        }
    }

    @Override // com.byazt.p335du.AbstractC7564vf
    /* JADX INFO: renamed from: a */
    public boolean mo32312a() {
        return (C7562i.m32307vf() || this.f40566a == null || !this.f40566a.isInitSuccess()) ? false : true;
    }

    @Override // com.byazt.p335du.AbstractC7564vf
    /* JADX INFO: renamed from: t */
    public AbstractC7564vf.t mo32315t() {
        return f40565vf;
    }

    @Override // com.byazt.p335du.AbstractC7564vf
    /* JADX INFO: renamed from: dt */
    public InterfaceC9258t mo32314dt() {
        return this.f40568fo;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m42974vf(Context context) {
        return C9151a.m42944dt(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public Function<SparseArray<Object>, Object> m42965vf(int i) {
        if (i == 2) {
            return C8985t.instance();
        }
        if (i == 3) {
            return C10645t.instance(TTAppContextHolder.getContext());
        }
        if (i != 4) {
            return null;
        }
        return C7434vf.instance();
    }

    /* JADX INFO: renamed from: i */
    private static Initializer m42956i() {
        String str;
        Object initialInstance;
        try {
            if (C7562i.m32307vf()) {
                return null;
            }
            Zeus.setMainService(C9619dt.getInstance());
            Bundle bundle = new Bundle();
            bundle.putSerializable(PluginConstants.KEY_PL_UPDATE_EVENT_LISTENER, new C9154g.t());
            bundle.putInt("api_sdk_version", 7611);
            InterfaceC9806g interfaceC9806g = (InterfaceC9806g) C9619dt.getService("boost");
            if (interfaceC9806g != null) {
                initialInstance = interfaceC9806g.getInitialInstance(bundle);
                str = null;
            } else {
                str = "service null";
                initialInstance = null;
            }
            if (initialInstance == null) {
                if (str == null) {
                    str = "getNewInstance null";
                }
                C9159w.m43057vf(4206, str, false, null, null);
            }
            return new C7561dt((Function) initialInstance);
        } catch (Throwable th) {
            C9159w.m43057vf(4206, th.getMessage(), false, null, th);
            C7565w.m32356i("_tt_ad_sdk_", "Get direct initializer failed", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.byazt.nl.fo$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 1029, 2286})
    public class a implements Function<SparseArray<Object>, Object> {
        private a() {
        }

        public ValueSet onEvent(int i, Result result) {
            C7565w.m32357t("bstsdk", "Load p_init: " + result.code() + ", message: " + result.message());
            if (result.isSuccess()) {
                if (C9153fo.this.f40567dt != null) {
                    C9153fo c9153fo = C9153fo.this;
                    c9153fo.f40572t = c9153fo.f40566a;
                    C9153fo c9153fo2 = C9153fo.this;
                    c9153fo2.f40566a = c9153fo2.f40567dt;
                    C9153fo c9153fo3 = C9153fo.this;
                    c9153fo3.m32318vf(c9153fo3.f40566a.getManager(), true);
                    C9153fo.this.mo32316vf(2, result);
                }
            } else {
                C7565w.m32355i("_tt_ad_sdk_", "pl init failed, code: " + result.code() + ", msg: " + result.message());
                C9159w.m43057vf(result.code(), result.message(), C9153fo.this.f40571mj ^ true, null, null);
            }
            if (!C9153fo.this.f40571mj) {
                C7565w.m32357t("_tt_ad_sdk_", "pl init callback, !isNonPlInit, finishInit");
                C9153fo.this.m32311a(result);
            } else if (result.isSuccess() && C9153fo.this.m42961vf(true) > 0) {
                C7565w.m32357t("_tt_ad_sdk_", "pl init callback, bst delayed, pl finished first, finishInit");
                C9153fo.this.m32311a(result);
            }
            if (result.isSuccess()) {
                C9155i.m43026vf();
            }
            return null;
        }

        @Override // java.util.function.Function
        public Object apply(SparseArray<Object> sparseArray) {
            if (sparseArray == null) {
                return null;
            }
            ValueSet valueSetM33661a = C7714t.m33660vf(sparseArray).m33661a();
            int iIntValue = valueSetM33661a.intValue(-99999987);
            SparseArray sparseArray2 = (SparseArray) valueSetM33661a.objectValue(-99999979, SparseArray.class);
            if (sparseArray2 != null) {
                ValueSet valueSetM33661a2 = C7714t.m33660vf((SparseArray<Object>) sparseArray2).m33661a();
                onEvent(iIntValue, C7713a.m33652vf().m33654vf(valueSetM33661a2.intValue(-999900)).m33656vf(valueSetM33661a2.stringValue(-999901)).m33657vf(valueSetM33661a2.booleanValue(-999903)).m33655vf(C7714t.m33660vf((SparseArray<Object>) valueSetM33661a2.objectValue(-999902, SparseArray.class)).m33661a()).m33653a());
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m42971vf(C9156mj c9156mj, C7714t c7714t) {
        if (this.f40567dt == null || !this.f40567dt.isInitSuccess()) {
            C7714t c7714tM33660vf = C7714t.m33660vf(c7714t.m33661a().sparseArray());
            c7714tM33660vf.m33666vf(15, new a());
            try {
                if (this.f40567dt == null) {
                    synchronized (t.class) {
                        try {
                            if (this.f40567dt == null) {
                                Initializer initializerM42981vf = t.f40584vf.m42981vf(c9156mj);
                                this.f40567dt = initializerM42981vf;
                                m42972vf(initializerM42981vf, c9156mj, c7714tM33660vf);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Exception e) {
                int iM42951vf = e instanceof C9152dt ? ((C9152dt) e).m42951vf() : 4206;
                C7565w.m32355i("_tt_ad_sdk_", "loadPl failed, code: " + iM42951vf + ", msg: " + e.getMessage());
                C9159w.m43057vf(iM42951vf, e.getMessage(), true, c9156mj, e);
                if (this.f40571mj) {
                    return;
                }
                m32311a(C7713a.m33652vf().m33657vf(false).m33654vf(4206).m33656vf(e.getMessage()).m33653a());
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m42973vf(Manager manager, Result result) {
        if (manager == null || !(manager instanceof C7563t)) {
            return;
        }
        Function<SparseArray<Object>, Object> functionM32308vf = ((C7563t) manager).m32308vf(1);
        if (functionM32308vf instanceof Function) {
            C7565w.m32357t("_tt_ad_sdk_", "quitWork, notify bst manager to quit");
            functionM32308vf.apply(C7714t.m33659vf(1).m33664vf(-99999987, 16).m33666vf(-99999985, Void.class).m33668vf(17, true).m33666vf(21, result.values() == null ? null : result.values().sparseArray()).m33661a().sparseArray());
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m42972vf(Initializer initializer, C9156mj c9156mj, C7714t c7714t) throws C9152dt {
        if (initializer != null) {
            try {
                c9156mj.m43030vf();
                JSONObject jSONObject = new JSONObject();
                c9156mj.m43032vf(jSONObject, 20L);
                jSONObject.put("zeus", C9154g.m42993vf(TTAppContextHolder.getContext()).m43008vf());
                initializer.init(TTAppContextHolder.getContext(), c7714t.m33666vf(9, jSONObject).m33661a());
                if (TTAppContextHolder.getContext() != null) {
                    Zeus.hookHuaWeiVerifier((Application) TTAppContextHolder.getContext().getApplicationContext());
                }
                C7565w.m32350a("_tt_ad_sdk_", "Initialized done");
                return;
            } catch (Exception e) {
                Zeus.unInstallPlugin("com.byted.pangle");
                throw new C9152dt(4207, "Init error", e);
            }
        }
        throw new C9152dt(TTAdConstant.INIT_FAILED_CREATE_INITIALIZER_FAILED, "initializer null");
    }

    /* JADX INFO: renamed from: com.byazt.nl.fo$t */
    @InterfaceC10114vf(m49241vf = {0, 1, 1029, 2284})
    public static final class t {

        /* JADX INFO: renamed from: vf */
        public static final t f40584vf = new t();

        /* JADX INFO: renamed from: a */
        public volatile Initializer f40585a;

        private t() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: vf */
        public Initializer m42981vf(C9156mj c9156mj) throws C9152dt {
            if (this.f40585a == null) {
                synchronized (this) {
                    try {
                        if (this.f40585a == null) {
                            this.f40585a = m42978a(c9156mj);
                        }
                    } finally {
                    }
                }
            }
            return this.f40585a;
        }

        /* JADX INFO: renamed from: a */
        private static Initializer m42978a(C9156mj c9156mj) throws C9152dt {
            try {
                Plugin plugin = Zeus.getPlugin("com.byted.pangle");
                c9156mj.m43029a("call_create_initializer");
                plugin.setApiBridge(C9256dt.instance());
                if (C9154g.m42993vf(TTAppContextHolder.getContext()).m43007vf(c9156mj, 60000) == null) {
                    throw new C9152dt(4205, "Get ClassLoader failed");
                }
                Function pluginBridge = plugin.getPluginBridge();
                if (pluginBridge == null) {
                    throw new C9152dt(4206, "Get Bridge failed");
                }
                c9156mj.m43029a("get_bridge_cost");
                SparseArray sparseArray = new SparseArray();
                Bundle bundle = new Bundle();
                bundle.putSerializable(PluginConstants.KEY_PL_UPDATE_EVENT_LISTENER, new C9154g.t());
                bundle.putInt("api_sdk_version", 7611);
                sparseArray.put(0, bundle);
                sparseArray.put(-99999987, 1);
                c9156mj.m43029a("create_bundle_cost");
                Object objApply = pluginBridge.apply(sparseArray);
                if (objApply == null) {
                    throw new C9152dt(4206, "Get Initializer null");
                }
                c9156mj.m43029a("get_init_method_cost");
                try {
                    C7561dt c7561dt = new C7561dt((Function) objApply);
                    c9156mj.m43029a("get_init_instance_cost");
                    C7565w.m32350a("TTPluginManager", "Create initializer success");
                    return c7561dt;
                } catch (Throwable th) {
                    Zeus.unInstallPlugin("com.byted.pangle");
                    throw th;
                }
            } catch (Throwable th2) {
                if (th2 instanceof C9152dt) {
                    throw th2;
                }
                throw new C9152dt(4206, "Create initializer failed", th2);
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.nl.fo$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1029, MediaPlayer.MEDIA_PLAYER_OPTION_OPEN_VOICE_IN_PREPARE})
    public static final class vf extends AbstractC7564vf.t {
        private vf() {
        }

        @Override // com.byazt.p335du.AbstractC7564vf.t
        /* JADX INFO: renamed from: vf */
        public void mo32346vf(Throwable th) {
            C9154g.m43000vf(th);
        }

        @Override // com.byazt.p335du.AbstractC7564vf.t
        /* JADX INFO: renamed from: vf */
        public Object mo32345vf(Object obj) {
            boolean z = obj instanceof TTPluginListener;
            if (z) {
                C9154g.m42993vf(TTAppContextHolder.getContext()).m43010vf((TTPluginListener) obj);
            }
            if (z) {
                TTPluginListener tTPluginListener = (TTPluginListener) obj;
                return C9154g.m42993vf(TTAppContextHolder.getContext()).m43006vf(tTPluginListener.packageName(), tTPluginListener.config());
            }
            if (obj instanceof ILiveAdCustomConfig) {
                return C8985t.toBridge((ILiveAdCustomConfig) obj);
            }
            if (C11024a.checkType(obj)) {
                return new C11024a(obj);
            }
            return obj instanceof TTAdInteractionListener ? new C8061a((TTAdInteractionListener) obj) : obj;
        }
    }

    /* JADX INFO: renamed from: w */
    private boolean m42975w() {
        m42976y();
        return this.f40574y == 1;
    }

    /* JADX INFO: renamed from: mj */
    private boolean m42958mj() {
        m42976y();
        return this.f40574y == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public long m42961vf(boolean z) {
        m42976y();
        if (this.f40574y != 0 || !z) {
            return 0L;
        }
        if (this.f40569g < 0) {
            try {
                this.f40569g = this.f40573w.getLong("bstlayer_init_delay_time", 0L);
            } catch (Throwable unused) {
                this.f40569g = 0L;
            }
        }
        return this.f40569g;
    }

    /* JADX INFO: renamed from: y */
    private void m42976y() {
        if (this.f40574y == Integer.MIN_VALUE) {
            if (this.f40573w == null) {
                this.f40573w = C9151a.m42942a(TTAppContextHolder.getContext(), "sp_bidding_opt_libra", 0);
            }
            int i = this.f40573w.getInt("bst_pl_exec_conf", -1);
            this.f40574y = i;
            if (i >= 0) {
                return;
            }
            this.f40574y = this.f40573w.getInt("_use_pl_", 0);
        }
    }

    @Override // com.byazt.p335du.AbstractC7564vf
    /* JADX INFO: renamed from: vf */
    public void mo32316vf(int i, Result result) {
        try {
            InterfaceC9818p interfaceC9818p = (InterfaceC9818p) C9619dt.getService("m_d_s");
            if (interfaceC9818p != null) {
                synchronized (this.f40575z) {
                    try {
                        Object data = interfaceC9818p.getData(3);
                        iIntValue = data instanceof Integer ? ((Integer) data).intValue() : -1;
                        if (iIntValue < 0) {
                            interfaceC9818p.setData(3, Integer.valueOf(i));
                        }
                    } finally {
                    }
                }
            }
        } catch (Throwable th) {
            C7565w.m32353dt("_tt_ad_sdk_", th.getMessage());
        }
        if (i == 2 || iIntValue == 2) {
            Initializer initializer = this.f40572t;
            if (this.f40571mj && initializer != null && initializer.isInitSuccess()) {
                m42973vf(initializer.getManager(), result);
                this.f40572t = null;
            }
        }
    }
}
