package com.byazt.vog;

import android.content.Context;
import android.content.pm.ProviderInfo;
import android.text.TextUtils;
import com.byazt.p420hs.C8155a;
import com.byazt.p472jy.C8581vf;
import com.byazt.p478ke.C8600a;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8653i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p540nf.InterfaceC9133dt;
import com.byazt.p551nt.C9221a;
import com.byazt.p551nt.C9246vf;
import com.byazt.p567om.C9313a;
import com.byazt.p622rc.C9716vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.C10287a;
import com.byazt.xlh.InterfaceC10751t;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.vog.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 168, 15})
public class C10350t {

    /* JADX INFO: renamed from: vf */
    public static volatile C10350t f47013vf;

    /* JADX INFO: renamed from: t */
    public Map<String, C9716vf> f47015t = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public InterfaceC10751t f47014a = C8581vf.m39679dt();

    private C10350t() {
    }

    /* JADX INFO: renamed from: vf */
    public static C10350t m50560vf() {
        if (f47013vf == null) {
            synchronized (C10350t.class) {
                try {
                    if (f47013vf == null) {
                        f47013vf = new C10350t();
                    }
                } finally {
                }
            }
        }
        return f47013vf;
    }

    /* JADX INFO: renamed from: a */
    private void m50557a(JSONObject jSONObject) {
        this.f47015t.clear();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
            C9716vf c9716vfM46776vf = C9716vf.m46776vf(next, jSONObjectOptJSONObject);
            if (jSONObjectOptJSONObject != null && c9716vfM46776vf != null) {
                this.f47015t.put(next, c9716vfM46776vf);
            }
        }
    }

    /* JADX INFO: renamed from: w */
    private void m50563w() {
        String string = this.f47014a.getString("adn_init_config", null);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        if (!string.startsWith("[") && !string.startsWith("{")) {
            string = C9246vf.m43606a(string, C9221a.m43480vf());
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            m50557a(new JSONObject(string));
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m50570vf(final JSONObject jSONObject) {
        if (jSONObject != null) {
            m50557a(jSONObject);
            if (C8155a.m36855a().m41511t()) {
                C8653i.m40019dt(new Runnable() { // from class: com.byazt.vog.t.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String string = jSONObject.toString();
                        if (TextUtils.isEmpty(string)) {
                            return;
                        }
                        C10350t.this.f47014a.put("adn_init_config", string);
                    }
                });
            } else {
                String string = jSONObject.toString();
                if (!TextUtils.isEmpty(string)) {
                    this.f47014a.put("adn_init_config", string);
                }
            }
        }
        m50559t(jSONObject);
    }

    /* JADX INFO: renamed from: t */
    private void m50559t(final JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        C8653i.m40019dt(new Runnable() { // from class: com.byazt.vog.t.2
            @Override // java.lang.Runnable
            public void run() {
                C8600a.m39797vf().m39799vf(jSONObject);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public C9716vf m50569vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (this.f47015t.size() == 0) {
            m50563w();
        }
        return this.f47015t.get(str);
    }

    /* JADX INFO: renamed from: a */
    public List<C9716vf> m50564a() {
        if (this.f47015t.size() == 0) {
            m50563w();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, C9716vf>> it = this.f47015t.entrySet().iterator();
        while (it.hasNext()) {
            C9716vf value = it.next().getValue();
            if (value != null && value.m46779i()) {
                arrayList.add(value);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: t */
    public Map<String, C9716vf> m50568t() {
        if (this.f47015t.size() == 0) {
            m50563w();
        }
        return new ConcurrentHashMap(this.f47015t);
    }

    /* JADX INFO: renamed from: a */
    public boolean m50565a(String str) {
        C9716vf c9716vf;
        if (this.f47015t.size() == 0) {
            m50563w();
        }
        Map<String, C9716vf> map = this.f47015t;
        return (map == null || (c9716vf = map.get(str)) == null || !c9716vf.m46779i()) ? false : true;
    }

    /* JADX INFO: renamed from: dt */
    public boolean m50566dt() {
        if (this.f47015t.size() == 0) {
            m50563w();
        }
        return this.f47015t.isEmpty();
    }

    /* JADX INFO: renamed from: mj */
    private Set<String> m50558mj() {
        HashSet hashSet = new HashSet();
        if (this.f47015t.size() != 0) {
            for (Map.Entry<String, C9716vf> entry : this.f47015t.entrySet()) {
                C9716vf value = entry.getValue();
                if (value != null && !value.m46779i()) {
                    hashSet.add(entry.getKey());
                }
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: i */
    public synchronized void m50567i() {
        try {
            Context context = C8155a.getContext();
            if (context == null) {
                return;
            }
            Set<String> setM50558mj = m50558mj();
            if (setM50558mj.size() == 0) {
                return;
            }
            int i = context.getApplicationInfo().targetSdkVersion;
            C8651a.m40000a("TTMediationSDK_SDK_Init", "------------------ 聚合 接入信息 start ---------------------");
            C8651a.m40009vf("TTMediationSDK_SDK_Init", "当前接入的聚合 SDK版本是：" + C10287a.m50322a());
            List<String> listM50562vf = m50562vf(context);
            if (listM50562vf != null) {
                for (String str : setM50558mj) {
                    if (!MediationConstant.ADN_UNITY.equals(str) && !MediationConstant.ADN_MINTEGRAL.equals(str) && !"xiaomi".equals(str)) {
                        if (!listM50562vf.contains(str)) {
                            C8651a.m40003dt("TTMediationSDK_SDK_Init", "未按要求接入三方广告sdk【" + str + "】，请检查接入配置");
                        } else {
                            C8651a.m40000a("TTMediationSDK_SDK_Init", "已按要求接入三方广告sdk【" + str + "】");
                        }
                    }
                }
            }
            C8651a.m40000a("TTMediationSDK_SDK_Init", "------------------ GroMore 接入信息 end ---------------------");
            C8651a.m40000a("TTMediationSDK_SDK_Init", "------------------ GroMore 版本信息 start ---------------------");
            for (String str2 : setM50558mj) {
                if (!TextUtils.equals(str2, MediationConstant.ADN_PANGLE) && !TextUtils.equals(str2, MediationConstant.ADN_UNITY) && !TextUtils.equals(str2, MediationConstant.ADN_MINTEGRAL)) {
                    InterfaceC9133dt interfaceC9133dtM44000vf = C9313a.m43996vf().m44000vf(str2);
                    if (interfaceC9133dtM44000vf != null) {
                        interfaceC9133dtM44000vf.checkVersion();
                    } else {
                        C8651a.m40003dt("TTMediationSDK_InitChecker", "没有引入" + str2 + "Adapter,请检查相关引入情况");
                    }
                }
            }
            C8651a.m40000a("TTMediationSDK_SDK_Init", "------------------ GroMore 版本信息 end ---------------------");
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: vf */
    private List<String> m50562vf(Context context) {
        List<ProviderInfo> listQueryContentProviders = context.getPackageManager().queryContentProviders(context.getApplicationInfo().processName, context.getApplicationInfo().uid, 131072);
        if (listQueryContentProviders == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        context.getPackageName();
        Iterator<ProviderInfo> it = listQueryContentProviders.iterator();
        while (it.hasNext()) {
            String str = it.next().name;
            str.hashCode();
            switch (str) {
                case "com.baidu.mobads.sdk.api.BdFileProvider":
                    arrayList.add("baidu");
                    break;
                case "com.mbridge.msdk.foundation.tools.MBFileProvider":
                    arrayList.add(MediationConstant.ADN_MINTEGRAL);
                    break;
                case "com.sigmob.sdk.SigmobFileProvider":
                case "com.sigmob.sdk.SigmobFileV4Provider":
                    arrayList.add("sigmob");
                    break;
                case "com.tencent.klevin.utils.FileProvider":
                    arrayList.add(MediationConstant.ADN_KLEVIN);
                    break;
                case "com.bykv.vk.openvk.TTFileProvider":
                case "com.bytedance.sdk.openadsdk.TTFileProvider":
                    arrayList.add(MediationConstant.ADN_PANGLE);
                    break;
                case "com.kwad.sdk.api.proxy.app.AdSdkFileProvider":
                    arrayList.add("ks");
                    break;
                case "com.unity":
                    arrayList.add(MediationConstant.ADN_UNITY);
                    break;
                case "com.qq.e.comm.GDTFileProvider":
                    arrayList.add("gdt");
                    break;
            }
        }
        return arrayList;
    }
}
