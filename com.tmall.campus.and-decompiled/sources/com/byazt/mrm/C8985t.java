package com.byazt.mrm;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import com.alipay.sdk.p048m.p069k.C3719b;
import com.byazt.evl.C7714t;
import com.byazt.p335du.C7565w;
import com.byazt.p555nx.C9256dt;
import com.byazt.p652sh.C9925lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.tpl.C10147a;
import com.byazt.tpl.C10148vf;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.bytedance.android.live.base.api.ILiveHostContextParam;
import com.bytedance.android.live.base.api.ILiveInitCallback;
import com.bytedance.android.live.base.api.IOuterLiveService;
import com.bytedance.android.live.base.api.MethodChannelService;
import com.bytedance.android.openliveplugin.LivePluginHelper;
import com.bytedance.sdk.openadsdk.ILiveAdCustomConfig;
import com.bytedance.sdk.openadsdk.TTAdManager;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTAppContextHolder;
import com.bytedance.sdk.openadsdk.TTPluginListener;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.weex_framework.util.AtomString;
import com.ubixnow.ooooo.ooOOO0Oo;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.mrm.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1079, 15})
public final class C8985t implements Function<SparseArray<Object>, Object> {
    public static final String TAG = "TTLiveSDkBridge";

    /* JADX INFO: renamed from: vf */
    public static final C8985t f39955vf = new C8985t();

    /* JADX INFO: renamed from: a */
    public volatile Function<SparseArray<Object>, Object> f39956a;

    /* JADX INFO: renamed from: dt */
    public volatile t f39957dt;

    /* JADX INFO: renamed from: i */
    public volatile ILiveInitCallback f39958i;

    /* JADX INFO: renamed from: t */
    public Map<String, String> f39959t;

    private C8985t() {
    }

    public static C8985t instance() {
        return f39955vf;
    }

    public static Function<SparseArray<Object>, Object> toBridge(ILiveAdCustomConfig iLiveAdCustomConfig) {
        return new vf(iLiveAdCustomConfig);
    }

    public void setLiveInitExtra(Map<String, String> map) {
        if (map == null || map.size() == 0) {
            return;
        }
        this.f39959t = map;
    }

    /* JADX INFO: renamed from: vf */
    private Map<String, String> m42037vf(Map map) {
        Object obj = map.get("live_tob_init_extra");
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return new HashMap();
    }

    /* JADX INFO: renamed from: a */
    private void m42030a(Map map) {
        ILiveHostContextParam.Builder builderAddHostInitExtra = new ILiveHostContextParam.Builder().setAppName(String.valueOf(map.get("app_name"))).setChannel(String.valueOf(map.get("channel"))).setECHostAppId(String.valueOf(map.get("ec_host_appid"))).setPartner(String.valueOf(map.get(C3719b.f5160z0))).provideMethodChannel(new MethodChannelService() { // from class: com.byazt.mrm.t.1
            @Override // com.bytedance.android.live.base.api.MethodChannelService
            public Object invokeMethod(String str, Map<String, String> map2) {
                if (C8985t.this.f39956a == null) {
                    return null;
                }
                return C8985t.this.f39956a.apply(C7714t.m33658vf().m33667vf(0, str).m33666vf(1, map2).m33664vf(-99999987, 0).m33661a().sparseArray());
            }

            @Override // com.bytedance.android.live.base.api.MethodChannelService
            public String identity() {
                return MediationConstant.ADN_PANGLE;
            }
        }).setPartnerSecret("p_secret").setHostPermission(new C10148vf(m42033t(map))).setHostActionParam(new C10147a(this.f39956a)).addHostInitExtra(m42037vf(map));
        Map<String, String> map2 = this.f39959t;
        if (map2 != null) {
            builderAddHostInitExtra.addHostInitExtra(map2);
        }
        if (this.f39958i == null) {
            this.f39958i = new a();
        }
        if (TTAppContextHolder.getContext() instanceof Application) {
            builderAddHostInitExtra.setContext((Application) TTAppContextHolder.getContext());
        }
        Boolean boolValueOf = Boolean.valueOf(String.valueOf(map.get("sub_process")));
        C7565w.m32365vf(TAG, "execute live sdk initLive method end, (方法顺利执行结果)result: ", Boolean.valueOf(C8984a.m42028vf(TTAppContextHolder.getContext(), String.valueOf(map.get("g_appid")), builderAddHostInitExtra, this.f39958i, boolValueOf.booleanValue())), " subProcess=", boolValueOf);
    }

    public <T> T callMethod(int i, Map<String, Object> map) {
        if (i == 0) {
            if (!C8984a.m42027vf(getContext(map.get(AtomString.ATOM_EXT_context)), m42034vf(map.get("bundle")))) {
                return (T) 2;
            }
            return (T) 0;
        }
        if (i == 7) {
            return (T) m42031dt(map);
        }
        if (i != 8) {
            return null;
        }
        return (T) m42032i(map);
    }

    /* JADX INFO: renamed from: t */
    private Function<SparseArray<Object>, Object> m42033t(Map map) {
        return C9925lg.m47917vf(map.get("c_control"));
    }

    private Context getContext(Object obj) {
        if (obj instanceof Context) {
            return (Context) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    private Bundle m42034vf(Object obj) {
        if (obj instanceof Bundle) {
            return (Bundle) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: dt */
    private Object m42031dt(Map<String, Object> map) {
        String str;
        try {
            str = (String) map.get("expand_method_name");
            try {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                IOuterLiveService liveRoomService = LivePluginHelper.getLiveRoomService();
                Object[] objArr = (Object[]) map.get("expand_method_param");
                if (objArr != null) {
                    for (int i = 0; i < objArr.length; i++) {
                        Object obj = objArr[i];
                        if (obj instanceof Function) {
                            objArr[i] = new C8986vf((Function) obj);
                        }
                    }
                    return liveRoomService.callExpandMethod(str, objArr);
                }
                return liveRoomService.callExpandMethod(str, new Object[0]);
            } catch (Throwable th) {
                th = th;
                reportException("invokeLiveExpandMethod-".concat(String.valueOf(str)), th);
                C7565w.m32352a(TAG, th);
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
            str = null;
        }
    }

    /* JADX INFO: renamed from: i */
    private Boolean m42032i(Map<String, Object> map) {
        try {
            String str = (String) map.get("scheme_uri");
            if (TextUtils.isEmpty(str)) {
                return Boolean.FALSE;
            }
            Context context = getContext(map.get(AtomString.ATOM_EXT_context));
            Uri uri = Uri.parse(str);
            if (uri != null && context != null) {
                return Boolean.valueOf(C8984a.m42026vf(context, uri));
            }
            return Boolean.FALSE;
        } catch (Throwable th) {
            reportException("handleLiveScheme", th);
            C7565w.m32352a(TAG, th);
            return Boolean.FALSE;
        }
    }

    public static void reportException(String str, Throwable th) {
        try {
            TTAdManager adManager = TTAdSdk.getAdManager();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("scene", str);
            if (th != null) {
                jSONObject.put("msg", Log.getStackTraceString(th));
            }
            Bundle bundle = new Bundle();
            bundle.putInt("action", 1);
            bundle.putString(ooOOO0Oo.OooO0Oo, "exception");
            bundle.putString("event_extra", jSONObject.toString());
            adManager.getExtra(Bundle.class, bundle);
        } catch (Exception e) {
            C7565w.m32352a(TAG, e);
        }
    }

    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        ValueSet valueSetM33661a = C7714t.m33660vf(sparseArray).m33661a();
        int iIntValue = valueSetM33661a.intValue(-99999987);
        if (iIntValue == -99999986) {
            SparseArray sparseArray2 = new SparseArray();
            sparseArray2.put(10000, 2);
            return sparseArray2;
        }
        if (iIntValue == 5) {
            m42030a((Map) valueSetM33661a.objectValue(0, Map.class));
            return null;
        }
        if (iIntValue == 9) {
            this.f39956a = C9925lg.m47917vf(valueSetM33661a.objectValue(0, Object.class));
            if (this.f39957dt != null) {
                if (this.f39957dt.f39964vf != 2 && this.f39957dt.f39964vf != -3) {
                    if (this.f39957dt.f39964vf != 0) {
                        this.f39957dt.m42040vf(this.f39957dt.f39964vf, null, null, null, true);
                    }
                } else {
                    this.f39957dt.m42041vf(this.f39957dt.f39964vf, this.f39957dt.f39962a, true);
                }
            } else {
                this.f39957dt = new t();
                Function<SparseArray<Object>, Object> functionM47917vf = C9925lg.m47917vf(C9256dt.instance().apply(C7714t.m33659vf(2).m33664vf(0, 4).m33664vf(-99999987, 10).m33661a().sparseArray()));
                ValueSet valueSetM33661a2 = C7714t.m33659vf(2).m33664vf(-99999987, 106).m33666vf(0, this.f39957dt).m33661a();
                if (functionM47917vf != null) {
                    functionM47917vf.apply(valueSetM33661a2.sparseArray());
                }
            }
            return null;
        }
        return callMethod(iIntValue, (Map) valueSetM33661a.objectValue(0, Map.class));
    }

    /* JADX INFO: renamed from: com.byazt.mrm.t$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1079, 77})
    public static final class vf implements Function<SparseArray<Object>, Object> {

        /* JADX INFO: renamed from: vf */
        public ILiveAdCustomConfig f39965vf;

        public vf(ILiveAdCustomConfig iLiveAdCustomConfig) {
            this.f39965vf = iLiveAdCustomConfig;
        }

        @Override // java.util.function.Function
        public Object apply(SparseArray<Object> sparseArray) {
            int iIntValue = ((Integer) sparseArray.get(-99999987)).intValue();
            if (iIntValue == -99999986) {
                return C7714t.m33658vf().m33664vf(10000, 1).m33661a().sparseArray();
            }
            if (iIntValue == 0) {
                return Integer.valueOf(this.f39965vf.openLR((String) sparseArray.get(0)));
            }
            if (iIntValue == 1) {
                return this.f39965vf.convertToEnterFromMerge(((Integer) sparseArray.get(0)).intValue());
            }
            if (iIntValue == 2) {
                return this.f39965vf.convertToEnterMethod(((Integer) sparseArray.get(0)).intValue(), ((Boolean) sparseArray.get(1)).booleanValue());
            }
            if (iIntValue == 3) {
                return this.f39965vf.invoke(((Integer) sparseArray.get(0)).intValue(), (Bundle) sparseArray.get(1));
            }
            if (iIntValue == 4) {
                this.f39965vf.onEventV3((String) sparseArray.get(0), (JSONObject) sparseArray.get(1));
                return null;
            }
            if (iIntValue != 5) {
                return null;
            }
            return this.f39965vf;
        }
    }

    /* JADX INFO: renamed from: com.byazt.mrm.t$t */
    @InterfaceC10114vf(m49241vf = {0, 1, 1079, 300})
    public final class t implements TTPluginListener {

        /* JADX INFO: renamed from: a */
        public String f39962a;

        /* JADX INFO: renamed from: vf */
        public int f39964vf;

        @Override // com.bytedance.sdk.openadsdk.TTPluginListener
        public Bundle config() {
            return null;
        }

        private t() {
        }

        @Override // com.bytedance.sdk.openadsdk.TTPluginListener
        public void onPluginListener(int i, ClassLoader classLoader, Resources resources, Bundle bundle) {
            m42040vf(i, classLoader, resources, bundle, false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: vf */
        public void m42040vf(int i, ClassLoader classLoader, Resources resources, Bundle bundle, boolean z) {
            this.f39964vf = i;
            if (C8985t.this.f39956a != null) {
                C8985t.this.f39956a.apply(C7714t.m33658vf().m33664vf(0, i).m33666vf(1, classLoader).m33666vf(2, resources).m33666vf(3, bundle).m33666vf(4, C8985t.this.m42038vf(z)).m33664vf(-99999987, 3).m33661a().sparseArray());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: vf */
        public void m42041vf(int i, String str, boolean z) {
            this.f39964vf = i;
            this.f39962a = str;
            if (C8985t.this.f39956a != null) {
                C7714t c7714tM33664vf = C7714t.m33658vf().m33664vf(0, i);
                if (str != null) {
                    c7714tM33664vf.m33667vf(1, str);
                }
                c7714tM33664vf.m33666vf(2, C8985t.this.m42038vf(z)).m33664vf(-99999987, 2);
                C8985t.this.f39956a.apply(c7714tM33664vf.m33661a().sparseArray());
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTPluginListener
        public String packageName() {
            return "com.byted.live.lite";
        }
    }

    /* JADX INFO: renamed from: com.byazt.mrm.t$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 1079, 228})
    public final class a implements ILiveInitCallback {
        private a() {
        }

        @Override // com.bytedance.android.live.base.api.ILiveInitCallback
        public void onLiveInitFinish() {
            C7565w.m32350a(C8985t.TAG, "onLiveInitFinish!");
            C8984a.m42025vf();
            if (C8985t.this.f39957dt != null) {
                C8985t.this.f39957dt.m42041vf(2, null, false);
            }
            C8985t.this.f39959t = null;
        }

        @Override // com.bytedance.android.live.base.api.ILiveInitCallback
        public void onLiveInitFailed(String str) {
            C7565w.m32365vf(C8985t.TAG, "onLiveInitFailed! ", str);
            if (C8985t.this.f39957dt != null) {
                C8985t.this.f39957dt.m42041vf(-3, str, false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public Map m42038vf(boolean z) {
        HashMap map = new HashMap();
        map.put("onlyUpdateState", Boolean.valueOf(z));
        return map;
    }
}
