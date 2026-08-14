package com.byazt.p575oy;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.View;
import com.anythink.core.common.p119f.C4576a;
import com.byazt.evl.C7715vf;
import com.byazt.hel.C8116dt;
import com.byazt.hel.C8118t;
import com.byazt.kva.C8728a;
import com.byazt.ogx.C9285a;
import com.byazt.ogx.EcBackUpWebView;
import com.byazt.p285bo.C7259i;
import com.byazt.p353ep.C7674w;
import com.byazt.p364fe.C7762a;
import com.byazt.p364fe.C7763dt;
import com.byazt.p399gv.C8076z;
import com.byazt.p505ln.C8805a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8831vf;
import com.byazt.p508lr.C8851t;
import com.byazt.p545nl.PluginConstants;
import com.byazt.p562oh.C9289dt;
import com.byazt.p562oh.C9291t;
import com.byazt.p623rd.C9727lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p794yq.C10944h;
import com.byazt.p800yx.C11023vf;
import com.byazt.p817zn.C11126ju;
import com.byazt.p817zn.C11133n;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11139r;
import com.byazt.rzt.C9871vf;
import com.byazt.wft.C10437dt;
import com.byazt.xjb.C10735vf;
import com.byazt.zjs.C11074a;
import com.byazt.zsh.C11189dt;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import com.bytedance.component.sdk.annotation.DungeonFlag;
import com.bytedance.sdk.openadsdk.TTAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.ubixnow.ooooo.ooOOO0Oo;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.oy.yz */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 37, 434})
public class C9421yz implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public final PluginValueSet f42064vf = C7715vf.m33669vf().m33677vf(11, C11189dt.m54925vf(new Supplier<Integer>() { // from class: com.byazt.oy.yz.1
        @Override // java.util.function.Supplier
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public Integer get() {
            return Integer.valueOf(C9420y.m44864qa().m44905if());
        }
    })).m33678vf(12, "7.6.1.1").m33673a();

    public void register(Object obj) {
        if (C9420y.m44864qa().m44931sh()) {
            m44977a(obj);
        }
        if (obj instanceof Bundle) {
            Bundle bundle = (Bundle) obj;
            if (bundle.containsKey(PluginConstants.KEY_PL_CONFIG_INFO)) {
                C9420y.m44864qa().m44944vf(bundle.getBundle(PluginConstants.KEY_PL_CONFIG_INFO));
                if (C9420y.m44864qa().m44964xj().length() == 0 || C11126ju.m54399a()) {
                    return;
                }
                C8728a.m40437a().m40440t();
                return;
            }
            return;
        }
        if (obj instanceof Function) {
            Function<SparseArray<Object>, Object> function = (Function) obj;
            Object objApply = function.apply(C9289dt.m43885vf().m43888vf(-2147483647).m43890vf(String.class).m43887a());
            if ((objApply instanceof String) && "TTAdInteractionListener".equals(objApply)) {
                m44978vf(new C11074a(function));
                return;
            } else if (!C8118t.m36498a(obj)) {
                m44979vf(function);
                return;
            }
        }
        if ((C9414td.m44762y() || C11136po.m54582y().equals("com.pangolin_demo.toutiao")) && obj != null) {
            C8118t.m36502vf(obj);
        }
        if (C9414td.f41929dt >= 7400 || !(obj instanceof TTAdInteractionListener)) {
            return;
        }
        m44978vf(new C11074a(new C7259i((TTAdInteractionListener) obj)));
    }

    /* JADX INFO: renamed from: vf */
    private void m44978vf(Object obj) {
        C9420y.m44864qa().m44927po().apply(C9289dt.m43885vf().m43888vf(162).m43889vf(0, new C11139r().m54614vf("listener", obj)).m43890vf(Void.class).m43887a());
    }

    @DungeonFlag
    /* JADX INFO: renamed from: a */
    private void m44977a(Object obj) {
        if (obj instanceof Function) {
            Function function = (Function) obj;
            if (m44980vf(function, "qa_common_tool")) {
                C8851t.setQATool(function);
                C9289dt c9289dtM43885vf = C9289dt.m43885vf();
                c9289dtM43885vf.m43888vf(10002).m43890vf(Void.class);
                c9289dtM43885vf.m43889vf(20002, C8851t.getInstance());
                function.apply(c9289dtM43885vf.m43887a());
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private boolean m44980vf(Function function, String str) {
        C9289dt c9289dtM43885vf = C9289dt.m43885vf();
        c9289dtM43885vf.m43888vf(10004).m43890vf(String.class);
        return str.equals(function.apply(c9289dtM43885vf.m43887a()));
    }

    public C9404mg createLoader(Context context) {
        return new C9404mg(context);
    }

    public SparseArray<Object> values() {
        return this.f42064vf.sparseArray();
    }

    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray != null) {
            PluginValueSet pluginValueSetM33673a = C7715vf.m33671vf(sparseArray).m33673a();
            int iIntValue = pluginValueSetM33673a.intValue(-99999987);
            if (iIntValue == -99999986) {
                PluginValueSet pluginValueSet = this.f42064vf;
                if (pluginValueSet != null) {
                    return pluginValueSet.sparseArray();
                }
            } else {
                if (iIntValue == -999800) {
                    return new C9404mg((Context) pluginValueSetM33673a.objectValue(-998000, Context.class));
                }
                if (iIntValue == 16) {
                    C9420y.m44864qa().m44952vf(pluginValueSetM33673a.booleanValue(17, false), (SparseArray<Object>) pluginValueSetM33673a.objectValue(21, SparseArray.class));
                    return null;
                }
                if (iIntValue == 19) {
                    Bundle bundle = (Bundle) pluginValueSetM33673a.objectValue(20, Bundle.class);
                    if (bundle != null) {
                        int i = bundle.getInt(UTDataCollectorNodeColumn.EVENT_ID, -1);
                        int i2 = bundle.getInt(C4576a.a.f11990b, -1);
                        String string = bundle.getString("package_name");
                        String strM41161t = C8831vf.m41161t(bundle.getString("event_token"));
                        C9871vf c9871vf = new C9871vf();
                        try {
                            JSONObject jSONObject = new JSONObject(strM41161t);
                            c9871vf.m47460w(jSONObject.optString("tag"));
                            c9871vf.m47453mj(jSONObject.optString("value"));
                            c9871vf.m47446dt(jSONObject.optString("log_extra"));
                            c9871vf.m47449g(jSONObject.optString("download_url"));
                            c9871vf.m47462y(jSONObject.optString("save_path"));
                        } catch (JSONException unused) {
                        }
                        c9871vf.m47457vf(i);
                        c9871vf.m47455t(string);
                        return C9727lg.m46865vf(c9871vf, i2);
                    }
                    return new Bundle();
                }
                if (iIntValue == 999801) {
                    return this;
                }
                switch (iIntValue) {
                    case 1:
                        setThemeStatus(pluginValueSetM33673a.intValue(11));
                        break;
                    case 2:
                        return getBiddingToken(C7715vf.m33672vf(pluginValueSetM33673a).m33673a(), pluginValueSetM33673a.booleanValue(13), pluginValueSetM33673a.intValue(14));
                    case 3:
                        requestPermissionIfNecessary((Context) pluginValueSetM33673a.objectValue(7, Context.class));
                        break;
                    case 4:
                        register(pluginValueSetM33673a.objectValue(8, Object.class));
                        break;
                    case 5:
                        unregister(pluginValueSetM33673a.objectValue(8, Function.class));
                        break;
                    case 6:
                        return getExtra((Class) pluginValueSetM33673a.objectValue(9, Class.class), (Bundle) pluginValueSetM33673a.objectValue(10, Bundle.class));
                    default:
                        return null;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    private void m44979vf(Function<SparseArray<Object>, Object> function) {
        if (function != null && C7715vf.m33671vf(C9291t.m43898vf(function)).m33673a().intValue(10000) == 1 && C9414td.m44762y()) {
            C9285a.m43852vf().m43872vf(function);
        }
    }

    public void unregister(Object obj) {
        if ((C9414td.m44762y() || C11136po.m54582y().equals("com.pangolin_demo.toutiao")) && obj != null) {
            C8118t.m36500t(obj);
        }
    }

    /* JADX WARN: Type inference failed for: r6v13, types: [T, java.util.HashMap, java.util.Map] */
    public <T> T getExtra(Class<T> cls, Bundle bundle) {
        if (bundle != null) {
            bundle.getInt("type");
        }
        if (C8116dt.m36493vf(cls, bundle)) {
            return (T) C8116dt.m36490vf(C7674w.m33303vf(C9390c.getContext()), cls, bundle);
        }
        boolean z = false;
        if (cls == SparseArray.class || (cls != null && "com.bytedance.sdk.openadsdk.AdConfig".equals(cls.getName()))) {
            if (bundle != null && !bundle.keySet().isEmpty()) {
                if (bundle.containsKey("is_paid")) {
                    C9420y.m44864qa().m44904i(bundle.getBoolean("is_paid"));
                }
                if (bundle.containsKey("extra_data")) {
                    C9420y.m44864qa().m44917mj(bundle.getString("extra_data"));
                }
                if (bundle.containsKey("keywords")) {
                    C9420y.m44864qa().m44966y(bundle.getString("keywords"));
                }
                if (bundle.containsKey("quit_work")) {
                    C9420y.m44864qa().m44952vf(bundle.getBoolean("quit_work", false), (SparseArray<Object>) null);
                }
            }
        } else if (cls == Bundle.class) {
            if (bundle == null) {
                return null;
            }
            int i = bundle.getInt("action", 0);
            if (i == 0) {
                C9420y.m44864qa().m44949vf(bundle.getString("plugin_pkg_name"), bundle.getString(PluginConstants.KEY_PLUGIN_VERSION));
            } else if (i == 1) {
                C10944h.m53426vf().m53442a(bundle.getString(ooOOO0Oo.OooO0Oo), bundle.getString("event_extra"));
            } else if (i == 2) {
                clearFullRewardCache();
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(MediationConstant.RIT_TYPE_SPLASH, 0);
                    jSONObject.put("reward", 0);
                    jSONObject.put("brand", 0);
                    jSONObject.put("other", 0);
                    C11023vf.m53816vf(jSONObject);
                    C8076z.m36216vf(0).clearCache();
                    C11023vf.m53816vf(C9390c.m44357a().m52440zn());
                } catch (Throwable th) {
                    C8826qa.m41126t(th.getMessage());
                }
            }
        } else {
            if (cls == View.class) {
                return (T) new EcBackUpWebView(C9390c.getContext());
            }
            if (cls == Map.class) {
                ?? r6 = (T) new HashMap();
                if (bundle != null && bundle.getString("extra_name").equals("use_mediation_map")) {
                    if (AdSdkInitializerHolder.isSdkInitSuccess() && C9390c.m44357a().m52281gz() && AdSdkInitializerHolder.hasDispatchAdSdkInitializer()) {
                        z = true;
                    }
                    r6.put("use_mediation_map", Boolean.valueOf(z));
                }
                return r6;
            }
            if (cls == Function.class && bundle != null && bundle.getInt("action", 0) == 4) {
                return (T) C10437dt.create();
            }
        }
        return null;
    }

    public void requestPermissionIfNecessary(Context context) {
        if (context == null) {
            return;
        }
        C7763dt c7763dtM44938tn = C9420y.m44864qa().m44938tn();
        if (c7763dtM44938tn != null) {
            boolean zIsCanUseLocation = c7763dtM44938tn.isCanUseLocation();
            boolean zIsCanUsePhoneState = c7763dtM44938tn.isCanUsePhoneState();
            boolean zIsCanUseWriteExternal = c7763dtM44938tn.isCanUseWriteExternal();
            if (!zIsCanUseLocation && !zIsCanUsePhoneState && !zIsCanUseWriteExternal) {
                return;
            }
        }
        Intent intent = new Intent(context, (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 2);
        C8805a.m40974vf(context, intent, null);
    }

    public String getBiddingToken(PluginValueSet pluginValueSet, boolean z, int i) {
        if (pluginValueSet == null || C9390c.m44358vf() == null) {
            return null;
        }
        return C9390c.m44358vf().mo44454vf(new C7762a(pluginValueSet.sparseArray(), C10735vf.m52725a()), z, i);
    }

    public void setThemeStatus(int i) {
        if (i != C9420y.m44864qa().m44905if()) {
            C9420y.m44864qa().m44902i(i);
            Intent intent = new Intent();
            intent.setAction("com.bytedance.openadsdk.themeTypeChangeReceiver");
            intent.putExtra("theme_status_change", i);
            C9390c.getContext().sendBroadcast(intent, C11136po.m54542td());
        }
    }

    public int getThemeStatus() {
        return C9420y.m44864qa().m44905if();
    }

    public void clearFullRewardCache() {
        C11133n.m54445vf("open_ad_sdk_union_meta_cache_kv").clear();
        C11133n.m54445vf("tt_materialMeta").clear();
        C11133n.m54445vf("tt_splash").clear();
    }
}
