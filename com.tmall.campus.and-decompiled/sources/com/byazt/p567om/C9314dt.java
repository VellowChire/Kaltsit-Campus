package com.byazt.p567om;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.aka.C6997a;
import com.byazt.evl.C7715vf;
import com.byazt.ezw.AbstractC7729dt;
import com.byazt.p284bn.C7255t;
import com.byazt.p291bw.C7303vf;
import com.byazt.p420hs.C8157vf;
import com.byazt.p472jy.C8581vf;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8653i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p515mb.C8894a;
import com.byazt.p540nf.InterfaceC9133dt;
import com.byazt.p540nf.InterfaceC9134i;
import com.byazt.p540nf.InterfaceC9135t;
import com.byazt.p562oh.C9289dt;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p688tw.C10163h;
import com.byazt.p688tw.InterfaceC10170t;
import com.byazt.p709ux.C10287a;
import com.byazt.p750wq.C10501i;
import com.byazt.p794yq.C10944h;
import com.byazt.wbk.C10407i;
import com.byazt.xlh.InterfaceC10751t;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Function;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.om.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD, 71})
public class C9314dt extends AbstractC7729dt implements InterfaceC9133dt {

    /* JADX INFO: renamed from: a */
    public Function<SparseArray<Object>, Object> f41268a;

    /* JADX INFO: renamed from: i */
    public Function<SparseArray<Object>, Object> f41270i;

    /* JADX INFO: renamed from: t */
    public String f41272t;

    /* JADX INFO: renamed from: vf */
    public C9317t f41273vf;

    /* JADX INFO: renamed from: w */
    public InterfaceC10170t f41274w;

    /* JADX INFO: renamed from: dt */
    public List<InterfaceC9135t> f41269dt = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: mj */
    public long f41271mj = 0;

    /* JADX INFO: renamed from: y */
    public int f41275y = 0;

    public Map<String, String> getMsdkRequestOptions() {
        return null;
    }

    @Override // com.byazt.p540nf.InterfaceC9133dt
    public String getNetworkSdkPluginVersion() {
        return null;
    }

    public void initializeNetwork(@NonNull Context context, @Nullable Map<String, Object> map, @NonNull InterfaceC9134i interfaceC9134i) {
    }

    public boolean isNewInitFunction() {
        return false;
    }

    public void setMsdkRequestOptions(Map<String, String> map) {
    }

    public C9314dt() {
        C9317t c9317tM44016vf = C9317t.m44016vf(C8157vf.m36867l().m36931xj());
        this.f41273vf = c9317tM44016vf;
        this.f41268a = c9317tM44016vf.m44017vf();
    }

    @Override // com.byazt.p540nf.InterfaceC9132a
    public void initAdn(@NonNull Context context, @NonNull Map<String, Object> map, @NonNull InterfaceC9135t interfaceC9135t) {
        int i;
        long jCurrentTimeMillis;
        Function<SparseArray<Object>, Object> functionM51415t;
        if (!this.f41269dt.contains(interfaceC9135t)) {
            this.f41269dt.add(interfaceC9135t);
        }
        C9289dt c9289dtM43885vf = C9289dt.m43885vf();
        C9315i.m44013vf(c9289dtM43885vf);
        c9289dtM43885vf.m43889vf(3, map.get("app_id"));
        c9289dtM43885vf.m43889vf(8550, Boolean.valueOf(C9420y.m44864qa().m44931sh()));
        c9289dtM43885vf.m43889vf(8, C8157vf.m36867l().m36911tn());
        c9289dtM43885vf.m43889vf(AVMDLDataLoader.KeyIsLiveWatchDurationThreshold, map.get("app_key"));
        String str = (String) map.get(MediationConstant.EXTRA_ADN_NAME);
        this.f41272t = str;
        c9289dtM43885vf.m43889vf(AVMDLDataLoader.KeyIsLiveMobileUploadAllow, getClassName(str));
        c9289dtM43885vf.m43889vf(8560, getAdaperManagerName(this.f41272t));
        c9289dtM43885vf.m43889vf(8003, map.get(MediationConstant.EXTRA_ADN_NAME));
        c9289dtM43885vf.m43889vf(8410, "5.3.20.1.0");
        c9289dtM43885vf.m43889vf(8411, C10287a.m50324t());
        c9289dtM43885vf.m43889vf(8413, "9.4503.0");
        c9289dtM43885vf.m43889vf(8414, "4.680.1550.0");
        c9289dtM43885vf.m43889vf(8417, "4.25.14.0");
        c9289dtM43885vf.m43889vf(8558, "5.3.3.8");
        c9289dtM43885vf.m43889vf(7, Integer.valueOf(m44006vf()));
        c9289dtM43885vf.m43889vf(8425, map);
        c9289dtM43885vf.m43889vf(JosStatusCodes.RNT_CODE_NETWORK_ERROR, this);
        m44008vf(this.f41272t, "initAdn name: " + this.f41272t);
        int i2 = 0;
        try {
            if (C10407i.m50868vf(this.f41272t) && C10407i.m50861i() == 2 && C10501i.m51415t(this.f41272t) == null) {
                jCurrentTimeMillis = System.currentTimeMillis();
                C10501i.m51413dt(this.f41272t);
            } else {
                jCurrentTimeMillis = -1;
            }
            functionM51415t = C10501i.m51415t(this.f41272t);
            m44008vf(this.f41272t, "initAdn: dexBridge: ".concat(String.valueOf(functionM51415t)));
            if (C10501i.m51424vf(this.f41272t)) {
                C10407i.m50867vf(this.f41272t, "dex_status", functionM51415t == null ? 10000 : 20000);
                if (C10407i.m50861i() == 2 && jCurrentTimeMillis != -1) {
                    C10944h.m53426vf().m53465vf(0L, System.currentTimeMillis() - jCurrentTimeMillis, 1, 2);
                }
            }
            i = 1;
        } catch (Throwable th) {
            th = th;
        }
        if (functionM51415t != null) {
            m44008vf(this.f41272t, "initAdn: 走dexpl的ADN初始化");
            c9289dtM43885vf.m43889vf(8563, C10501i.m51417vf(this.f41272t, "adn_init"));
            try {
                this.f41270i = functionM51415t;
                functionM51415t.apply(C9289dt.m43885vf().m43888vf(8240).m43890vf(Void.class).m43889vf(AVMDLDataLoader.KeyIsLiveWaitP2pReadyThreshold, context).m43889vf(8424, c9289dtM43885vf.m43887a()).m43887a());
                C10407i.m50867vf(this.f41272t, "dex_status", 30000);
            } catch (Throwable th2) {
                th = th2;
                i2 = 1;
                C8826qa.m41139vf(th);
                i = i2;
            }
            C10407i.m50867vf(this.f41272t, "adn_init", i);
        }
        m44008vf(this.f41272t, "initAdn: 走Adapter aar的ADN初始化");
        c9289dtM43885vf.m43888vf(8100).m43890vf(Boolean.class);
        Boolean bool = (Boolean) this.f41268a.apply(c9289dtM43885vf.m43887a());
        if (bool != null && bool.booleanValue()) {
            i2 = 1;
        }
        i = i2;
        C10407i.m50867vf(this.f41272t, "adn_init", i);
    }

    /* JADX INFO: renamed from: vf */
    private void m44008vf(String str, String str2) {
        if (str != null) {
            str.equals("gdt");
        }
    }

    /* JADX INFO: renamed from: vf */
    private int m44006vf() {
        C7255t c7255tM36869a = C8157vf.m36867l().m36869a();
        if (c7255tM36869a != null) {
            return c7255tM36869a.m30066yz();
        }
        return 0;
    }

    public static String getClassName(String str) {
        str.hashCode();
        switch (str) {
            case "klevin":
                return MediationConstant.KLEVIN_ADN_CLASS_NAME;
            case "sigmob":
                return MediationConstant.SIGMOB_ADN_CLASS_NAME;
            case "xiaomi":
                return MediationConstant.XIAOMI_ADN_CLASS_NAME;
            case "ks":
                return MediationConstant.KS_ADN_CLASS_NAME;
            case "gdt":
                return MediationConstant.GDT_ADN_CLASS_NAME;
            case "baidu":
                return MediationConstant.BAIDU_ADN_CLASS_NAME;
            case "unity":
                return MediationConstant.UNITY_ADN_CLASS_NAME;
            case "mintegral":
                return MediationConstant.MINTEGRAL_ADN_CLASS_NAME;
            default:
                return null;
        }
    }

    public static String getAdaperManagerName(String str) {
        str.hashCode();
        switch (str) {
            case "sigmob":
                return "a.b.c.d.e.f.sob.SobFunction";
            case "xiaomi":
                return "a.b.c.d.e.f.xmi.XmiFunction";
            case "ks":
                return "a.b.c.d.e.f.kou.KouFunction";
            case "gdt":
                return "a.b.c.d.e.f.gng.GngFunction";
            case "baidu":
                return "a.b.c.d.e.f.bdu.BduFunction";
            case "unity":
                return "a.b.c.d.e.f.uty.UtyFunction";
            case "mintegral":
                return "a.b.c.d.e.f.mal.MalFunction";
            default:
                return null;
        }
    }

    @Override // com.byazt.p540nf.InterfaceC9133dt
    public String getAdapterVersion() {
        Function<SparseArray<Object>, Object> function = this.f41270i;
        if (function != null) {
            Object objApply = function.apply(C9289dt.m43885vf().m43888vf(AVMDLDataLoader.KeyIsLiveLoaderP2pEnable).m43890vf(String.class).m43887a());
            if (objApply instanceof String) {
                return (String) objApply;
            }
        }
        return "";
    }

    @Override // com.byazt.p540nf.InterfaceC9133dt
    public String getBiddingToken(Context context, Map<String, Object> map) {
        if (this.f41270i != null) {
            Object objApply = this.f41270i.apply(C9289dt.m43885vf().m43888vf(8102).m43890vf(String.class).m43889vf(AVMDLDataLoader.KeyIsLiveWaitP2pReadyThreshold, context).m43889vf(AVMDLDataLoader.KeyIsLiveCacheThresholdHttpToP2p, map).m43887a());
            if (objApply instanceof String) {
                return (String) objApply;
            }
        }
        return null;
    }

    @Override // com.byazt.p540nf.InterfaceC9133dt
    public Map<String, Object> getBiddingTokenMap(Context context, Map<String, Object> map) {
        if (this.f41270i != null) {
            Object objApply = this.f41270i.apply(C9289dt.m43885vf().m43888vf(AVMDLDataLoader.KeyIsLiveGetLoaderType).m43890vf(String.class).m43889vf(AVMDLDataLoader.KeyIsLiveWaitP2pReadyThreshold, context).m43889vf(AVMDLDataLoader.KeyIsLiveCacheThresholdHttpToP2p, map).m43887a());
            if (objApply instanceof Map) {
                return (Map) objApply;
            }
        }
        return null;
    }

    public String getAdNetworkName() {
        return this.f41272t;
    }

    @Override // com.byazt.p540nf.InterfaceC9133dt
    public String getNetworkSdkVersion() {
        try {
            Function<SparseArray<Object>, Object> function = this.f41270i;
            if (function != null) {
                Object objApply = function.apply(C9289dt.m43885vf().m43888vf(8104).m43890vf(String.class).m43887a());
                return objApply instanceof String ? (String) objApply : "";
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        return "";
    }

    public String getGroMoreSdkVersion() {
        Function<SparseArray<Object>, Object> function = this.f41270i;
        if (function != null) {
            Object objApply = function.apply(C9289dt.m43885vf().m43888vf(8105).m43890vf(String.class).m43887a());
            if (objApply instanceof String) {
                return (String) objApply;
            }
        }
        return "";
    }

    @Override // com.byazt.p540nf.InterfaceC9133dt
    public void setThemeStatus(Map<String, Object> map) {
        Function<SparseArray<Object>, Object> function = this.f41270i;
        if (function != null) {
            function.apply(C9289dt.m43885vf().m43888vf(8242).m43890vf(Void.class).m43889vf(AVMDLDataLoader.KeyIsLiveCacheThresholdHttpToP2p, map).m43887a());
        }
    }

    @Override // com.byazt.p540nf.InterfaceC9133dt
    public int showOpenOrInstallAppDialog(InterfaceC10170t interfaceC10170t) {
        Function<SparseArray<Object>, Object> function = this.f41270i;
        if (function != null) {
            this.f41274w = interfaceC10170t;
            Object objApply = function.apply(C9289dt.m43885vf().m43888vf(8126).m43890vf(Integer.class).m43887a());
            if (objApply != null) {
                return ((Integer) objApply).intValue();
            }
        }
        return 0;
    }

    @Override // com.byazt.p540nf.InterfaceC9133dt
    public void setPrivacyConfig(C10163h c10163h, SparseArray<Object> sparseArray) {
        Function<SparseArray<Object>, Object> function = this.f41270i;
        if (function == null || c10163h == null) {
            return;
        }
        function.apply(C9289dt.m43885vf().m43888vf(8124).m43890vf(Void.class).m43889vf(8517, sparseArray).m43887a());
    }

    @Override // com.byazt.p540nf.InterfaceC9133dt
    public void checkVersion() {
        try {
            if (C10501i.m51415t(getAdNetworkName()) != null) {
                m44002a();
            } else {
                m44005t();
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m44002a() {
        C8651a.m40000a("TTMediationSDK_SDK_Init", getAdNetworkName() + "版本号：" + getNetworkSdkVersion() + " , 聚合版本号：" + C6997a.m26888t());
    }

    /* JADX INFO: renamed from: t */
    private void m44005t() {
        String strM26888t = C6997a.m26888t();
        if (!TextUtils.isEmpty(getAdapterVersion())) {
            C8651a.m40000a("TTMediationSDK_SDK_Init", getAdNetworkName() + "版本号：" + getNetworkSdkVersion() + " , " + getAdNetworkName() + "Adapter版本号：" + getAdapterVersion() + " , 聚合版本号：" + strM26888t);
            return;
        }
        C8651a.m40003dt("TTMediationSDK_SDK_Init", getAdNetworkName() + "版本号：" + getNetworkSdkVersion() + " , ***" + getAdNetworkName() + "Adapter未接入，请检查***, 聚合版本号：" + strM26888t);
    }

    @Override // com.byazt.p540nf.InterfaceC9133dt
    public long initDuration() {
        return this.f41271mj;
    }

    @Override // com.byazt.p540nf.InterfaceC9133dt
    public int initStatus() {
        return this.f41275y;
    }

    @Override // com.byazt.p540nf.InterfaceC9133dt
    public void clearInitStatus() {
        this.f41275y = 0;
        this.f41271mj = 0L;
    }

    /* JADX INFO: renamed from: dt */
    private void m44003dt() {
        Iterator<InterfaceC9135t> it = this.f41269dt.iterator();
        while (it.hasNext()) {
            it.next().mo35061vf();
        }
        this.f41269dt.clear();
    }

    /* JADX INFO: renamed from: vf */
    private void m44007vf(C7303vf c7303vf) {
        Iterator<InterfaceC9135t> it = this.f41269dt.iterator();
        while (it.hasNext()) {
            it.next().mo35062vf(c7303vf);
        }
        this.f41269dt.clear();
    }

    @Override // com.byazt.ezw.AbstractC7729dt
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (i == 8122) {
            this.f41270i = (Function) pluginValueSet.objectValue(AVMDLDataLoader.KeyIsLiveContainerString, Function.class);
            m44003dt();
        } else if (i == 8123) {
            SparseArray sparseArray = (SparseArray) pluginValueSet.objectValue(-99999979, SparseArray.class);
            if (sparseArray == null) {
                sparseArray = (SparseArray) pluginValueSet.objectValue(-999902, SparseArray.class);
            }
            if (sparseArray == null) {
                sparseArray = (SparseArray) pluginValueSet.objectValue(8022, SparseArray.class);
            }
            if (sparseArray != null) {
                PluginValueSet pluginValueSetM33673a = C7715vf.m33671vf((SparseArray<Object>) sparseArray).m33673a();
                m44007vf(new C7303vf(pluginValueSetM33673a.intValue(-999900), pluginValueSetM33673a.stringValue(-999901)));
                return null;
            }
        } else if (i == 8212) {
            if (this.f41274w != null) {
                this.f41274w.mo26906vf(pluginValueSet.intValue(8095));
            }
        } else if (i == 8266) {
            this.f41270i = (Function) pluginValueSet.objectValue(AVMDLDataLoader.KeyIsLiveContainerString, Function.class);
            m44004i();
        } else if (i == 8270) {
            this.f41275y = pluginValueSet.intValue(8557);
            this.f41271mj = pluginValueSet.longValue(8556) - pluginValueSet.longValue(8555);
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    private void m44004i() {
        C8653i.m40019dt(new Runnable() { // from class: com.byazt.om.dt.1
            @Override // java.lang.Runnable
            public void run() {
                InterfaceC10751t interfaceC10751tM39680i;
                JSONObject jSONObjectM41359a = C8894a.m41359a();
                if (jSONObjectM41359a == null || (interfaceC10751tM39680i = C8581vf.m39680i()) == null) {
                    return;
                }
                interfaceC10751tM39680i.put("gm_adapter_version_list", jSONObjectM41359a.toString());
            }
        });
    }

    public static JSONObject getAdnAdapterVersion() {
        InterfaceC10751t interfaceC10751tM39680i = C8581vf.m39680i();
        if (interfaceC10751tM39680i != null) {
            String string = interfaceC10751tM39680i.getString("gm_adapter_version_list", null);
            if (!TextUtils.isEmpty(string)) {
                try {
                    return new JSONObject(string);
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                }
            }
        }
        return null;
    }
}
