package com.anythink.core.debugger;

import android.content.Context;
import com.anythink.core.api.ATSDK;
import com.anythink.core.api.AdError;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4642bn;
import com.anythink.core.common.p121h.C4680v;
import com.anythink.core.common.p157m.AbstractC4877c;
import com.anythink.core.common.p157m.C4902f;
import com.anythink.core.common.p157m.C4916t;
import com.anythink.core.common.p157m.InterfaceC4915s;
import com.anythink.core.debugger.api.DebuggerAdSourceInfo;
import com.anythink.core.debugger.api.DebuggerDeviceInfo;
import com.anythink.core.debugger.api.DebuggerPlacementInfo;
import com.anythink.core.debugger.api.DebuggerSdkInfo;
import com.anythink.core.debugger.api.IDeviceInfoGetter;
import com.anythink.core.debugger.api.IOnlinePlcCfgGetter;
import com.anythink.core.debugger.api.ISdkInfoGetter;
import com.anythink.core.p215e.C5264c;
import com.anythink.core.p215e.C5273l;
import com.anythink.core.p215e.C5275n;
import com.anythink.core.p215e.C5276o;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class CoreDebuggerManager {

    /* JADX INFO: renamed from: a */
    public static final String f18128a = "anythink_debug_place_strategy_obj";

    /* JADX INFO: renamed from: b */
    private static volatile CoreDebuggerManager f18129b;

    /* JADX INFO: renamed from: c */
    private final DebuggerDeviceInfo f18130c = new DebuggerDeviceInfo();

    /* JADX INFO: renamed from: d */
    private final DebuggerSdkInfo f18131d = new DebuggerSdkInfo();

    private CoreDebuggerManager() {
    }

    public static CoreDebuggerManager getInstance() {
        if (f18129b == null) {
            synchronized (CoreDebuggerManager.class) {
                try {
                    if (f18129b == null) {
                        f18129b = new CoreDebuggerManager();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f18129b;
    }

    public void setDeviceInfoGetter(Context context, IDeviceInfoGetter iDeviceInfoGetter) {
        if (iDeviceInfoGetter != null) {
            if (this.f18130c.getDeviceInfoJsonObj() != null) {
                iDeviceInfoGetter.onDeviceInfoCallback(this.f18130c);
                return;
            }
            try {
                JSONObject jSONObjectM11770a = C4902f.m11770a(-1);
                JSONObject jSONObjectM11776b = C4902f.m11776b(-1);
                Iterator<String> itKeys = jSONObjectM11776b.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObjectM11770a.put(next, jSONObjectM11776b.opt(next));
                }
                this.f18130c.setDeviceInfoJsonObj(jSONObjectM11770a);
            } catch (Throwable unused) {
            }
            iDeviceInfoGetter.onDeviceInfoCallback(this.f18130c);
        }
    }

    public void setSdkInfoGetter(ISdkInfoGetter iSdkInfoGetter) {
        C4569s c4569sM8182b = C4569s.m8182b();
        if (iSdkInfoGetter != null) {
            this.f18131d.setInitSdk(c4569sM8182b.m8246X());
            this.f18131d.setAppId(c4569sM8182b.m8334p());
            this.f18131d.setAppKey(c4569sM8182b.m8337q());
            this.f18131d.setDeniedUploadDeviceInfo(c4569sM8182b.m8316f());
            this.f18131d.setHaveLoadAd(c4569sM8182b.f11753c);
            this.f18131d.setHavePreInitNetwork(c4569sM8182b.m8240R());
            this.f18131d.setVersionName(ATSDK.getSDKVersionName());
            iSdkInfoGetter.onSdkInfoCallback(this.f18131d);
        }
    }

    public DebuggerSdkInfo getSdkInfo() {
        return this.f18131d;
    }

    public void reqPlacementConfig(Context context, String str, final IOnlinePlcCfgGetter iOnlinePlcCfgGetter) {
        this.f18131d.setDebugKey(str);
        C4680v c4680v = new C4680v(this.f18131d.getAppId(), this.f18131d.getAppKey());
        c4680v.m10391a(str);
        c4680v.m10396c(C4559i.ac.f11317h);
        new C5264c().m15346a(context, c4680v, new AbstractC4877c() { // from class: com.anythink.core.debugger.CoreDebuggerManager.1
            @Override // com.anythink.core.common.p157m.InterfaceC4915s
            public final void onLoadFinish(int i, Object obj) {
                IOnlinePlcCfgGetter iOnlinePlcCfgGetter2 = iOnlinePlcCfgGetter;
                if (iOnlinePlcCfgGetter2 != null) {
                    iOnlinePlcCfgGetter2.onOnlinePlcCfgCallback(DebuggerPlacementInfo.create(obj, null));
                }
            }

            @Override // com.anythink.core.common.p157m.InterfaceC4915s
            public final void onLoadError(int i, String str2, AdError adError) {
                IOnlinePlcCfgGetter iOnlinePlcCfgGetter2 = iOnlinePlcCfgGetter;
                if (iOnlinePlcCfgGetter2 != null) {
                    iOnlinePlcCfgGetter2.onOnlinePlcCfgError(str2);
                }
            }
        });
    }

    public void reqPlacementGroupInfo(Context context, String str, String str2, final IOnlinePlcCfgGetter iOnlinePlcCfgGetter) {
        new C4916t(context, new C4642bn(this.f18131d.getAppId(), this.f18131d.getAppKey(), str, str2)).mo7194a(0, (InterfaceC4915s) new AbstractC4877c() { // from class: com.anythink.core.debugger.CoreDebuggerManager.2
            @Override // com.anythink.core.common.p157m.InterfaceC4915s
            public final void onLoadFinish(int i, Object obj) {
                IOnlinePlcCfgGetter iOnlinePlcCfgGetter2 = iOnlinePlcCfgGetter;
                if (iOnlinePlcCfgGetter2 != null) {
                    iOnlinePlcCfgGetter2.onOnlinePlcCfgCallback(DebuggerPlacementInfo.create(obj));
                }
            }

            @Override // com.anythink.core.common.p157m.InterfaceC4915s
            public final void onLoadError(int i, String str3, AdError adError) {
                IOnlinePlcCfgGetter iOnlinePlcCfgGetter2 = iOnlinePlcCfgGetter;
                if (iOnlinePlcCfgGetter2 != null) {
                    iOnlinePlcCfgGetter2.onOnlinePlcCfgError(str3);
                }
            }
        });
    }

    public void reqPlacementStrategy(final Context context, final String str, String str2, JSONObject jSONObject, final IOnlinePlcCfgGetter iOnlinePlcCfgGetter) {
        C4642bn c4642bn = new C4642bn(this.f18131d.getAppId(), this.f18131d.getAppKey(), str, str2);
        c4642bn.m9420a(jSONObject);
        c4642bn.m9418a(C4559i.ac.f11317h);
        new C5276o().m15772a(context, c4642bn, new AbstractC4877c() { // from class: com.anythink.core.debugger.CoreDebuggerManager.3
            @Override // com.anythink.core.common.p157m.InterfaceC4915s
            public final void onLoadFinish(int i, Object obj) {
                try {
                    C5273l c5273lM15459a = C5273l.m15459a(str, (JSONObject) obj);
                    if (c5273lM15459a != null) {
                        c5273lM15459a.m15710br();
                        C5275n.m15745a(context).m15754a(str, c5273lM15459a, null, 0);
                        if (iOnlinePlcCfgGetter != null) {
                            DebuggerPlacementInfo debuggerPlacementInfoCreate = DebuggerPlacementInfo.create(null, c5273lM15459a);
                            debuggerPlacementInfoCreate.setDebuggerAdSourceInfo(new DebuggerAdSourceInfo.Builder().setNormalUnitGroupListStr(c5273lM15459a.m15677ax() != null ? c5273lM15459a.m15677ax().toString() : "[]").setAdxUnitGroupListStr(c5273lM15459a.m15623Y() != null ? c5273lM15459a.m15623Y().toString() : "[]").setC2sHeadBiddingUnitGroupListStr(c5273lM15459a.m15631aA() != null ? c5273lM15459a.m15631aA().toString() : "[]").setS2sHeadBiddingUnitGroupListStr(c5273lM15459a.m15679az() != null ? c5273lM15459a.m15679az().toString() : "[]").setAdxOpenUnitGroupListStr(c5273lM15459a.m15638aH() != null ? c5273lM15459a.m15638aH().toString() : "[]").setCustomInHouseHeadBiddingUnitGroupListStr(c5273lM15459a.m15613O() != null ? c5273lM15459a.m15613O().toString() : "[]").setDefaultUnitGroupListStr(c5273lM15459a.m15608J() != null ? c5273lM15459a.m15608J().toString() : "[]").setDirectlyUnitGroupListStr(c5273lM15459a.m15637aG() != null ? c5273lM15459a.m15637aG().toString() : "[]").setC2sDynamicPriceAdSourceListStr(c5273lM15459a.m15711bs() != null ? c5273lM15459a.m15711bs().toString() : "[]").setS2sDynamicPriceAdSourceListStr(c5273lM15459a.m15712bt() != null ? c5273lM15459a.m15712bt().toString() : "[]").setOnlineUnitGroupListStr(c5273lM15459a.m15678ay() != null ? c5273lM15459a.m15678ay().toString() : "[]").setFbInHouseHeadBiddingUnitGroupListStr(c5273lM15459a.m15621W() != null ? c5273lM15459a.m15621W().toString() : "[]").build());
                            iOnlinePlcCfgGetter.onOnlinePlcCfgCallback(debuggerPlacementInfoCreate);
                        }
                    }
                } catch (Throwable th) {
                    IOnlinePlcCfgGetter iOnlinePlcCfgGetter2 = iOnlinePlcCfgGetter;
                    if (iOnlinePlcCfgGetter2 != null) {
                        iOnlinePlcCfgGetter2.onOnlinePlcCfgError("request debug place strategy error: " + th.getMessage());
                    }
                }
            }

            @Override // com.anythink.core.common.p157m.InterfaceC4915s
            public final void onLoadError(int i, String str3, AdError adError) {
                IOnlinePlcCfgGetter iOnlinePlcCfgGetter2 = iOnlinePlcCfgGetter;
                if (iOnlinePlcCfgGetter2 != null) {
                    iOnlinePlcCfgGetter2.onOnlinePlcCfgError(str3);
                }
            }
        });
    }
}
