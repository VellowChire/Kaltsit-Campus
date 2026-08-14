package com.kwad.sdk.core.network;

import androidx.annotation.Nullable;
import com.kwad.components.offline.api.BuildConfig;
import com.kwad.framework.p1061b.C14251a;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.components.DevelopMangerComponents;
import com.kwad.sdk.core.p1119i.C15046a;
import com.kwad.sdk.core.p1119i.InterfaceC15048c;
import com.kwad.sdk.core.request.model.C15124a;
import com.kwad.sdk.core.request.model.C15126c;
import com.kwad.sdk.core.request.model.C15127d;
import com.kwad.sdk.core.request.model.C15128e;
import com.kwad.sdk.core.request.model.C15130g;
import com.kwad.sdk.core.request.model.StatusInfo;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.utils.C15579be;
import com.kwad.sdk.utils.p1172c.C15605d;
import com.taobao.accs.common.Constants;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;

/* JADX INFO: renamed from: com.kwad.sdk.core.network.d */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC15084d extends AbstractC15076b {
    public static final String TRACK_ID_KEY = "kuaishou-tracing-token";
    public static boolean hadCreateInstance = false;

    public boolean enablePrivateInfoObtain() {
        return true;
    }

    public boolean needAppList() {
        return false;
    }

    public boolean needAppendKuaHeader() {
        return true;
    }

    public boolean needDeviceInfoBody() {
        return true;
    }

    public AbstractC15084d() {
        this(0, null);
    }

    public AbstractC15084d(int i, @Nullable SceneImpl sceneImpl) {
        hadCreateInstance = true;
        if (needAppendKuaHeader()) {
            appendKUAHeader();
        }
        if (needDeviceInfoBody()) {
            putBody("deviceInfo", C15605d.m71307k(needAppList(), i));
        }
        if (sceneImpl != null) {
            putBody("statusInfo", StatusInfo.m68749e(sceneImpl));
        }
    }

    private void appendKUAHeader() {
        InterfaceC15528f interfaceC15528f;
        InterfaceC15048c interfaceC15048cM68528k = C15046a.m68528k(true, false);
        if (interfaceC15048cM68528k == null || (interfaceC15528f = (InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)) == null) {
            return;
        }
        addHeader("KUA", interfaceC15048cM68528k.mo68541cd(interfaceC15528f.getContext()));
    }

    @Override // com.kwad.sdk.core.network.AbstractC15076b
    public void buildBaseBody() {
        try {
            putBody(ProtocolConst.KEY_PROTOCOL_VERSION, "2.0");
            putBody("SDKVersion", BuildConfig.VERSION_NAME);
            putBody("SDKVersionCode", BuildConfig.VERSION_CODE);
            putBody("sdkApiVersion", ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getApiVersion());
            putBody("sdkApiVersionCode", ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getApiVersionCode());
            putBody("sdkType", 1);
            putBody("appInfo", C15124a.m68750Np());
            putBody("tkVersion", "6.2.3");
            putBody("adSdkVersion", BuildConfig.VERSION_NAME);
            putBody("networkInfo", C15127d.m68763Nt());
            putBody("liveSupportMode", ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).mo70125tu() ? 1 : 0);
            putBody("waynePlayerSupportMode", ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).mo70124tt() ? 1 : 0);
            putBody("closureSupportMode", ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).mo70123tr() ? 1 : 0);
            putBody(Constants.KEY_USER_ID, C15130g.m68767Nw());
            putBody("requestSessionData", C15101q.m68673Mj().m68675eL(getUrl()));
            putBody("timestamp", System.currentTimeMillis());
            if (enablePrivateInfoObtain()) {
                buildBaseBodyWithPrivateInfo();
            }
        } catch (Throwable th) {
            reportSdkCaughtException(th);
        }
        putBody("mediumDisableSensor", C15579be.useSensorManagerDisable());
        putBody("kwaiMerchantSdkVersion", "1.1.0");
    }

    public void buildBaseBodyWithPrivateInfo() {
        try {
            putBody("geoInfo", C15126c.m68762Ns());
            putBody("kGeoInfo", ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).mo70119Fz());
            putBody("ext", C15128e.m68765Nv());
        } catch (Throwable th) {
            reportSdkCaughtException(th);
        }
    }

    @Override // com.kwad.sdk.core.network.AbstractC15076b
    public void buildBaseHeader() {
        if (C14251a.f59544pe.booleanValue()) {
            C14513d.m67002f(DevelopMangerComponents.class);
            addHeader("trace-context", "{\"laneId\":\"STAGING.online.u\"}");
            C14513d.m67002f(DevelopMangerComponents.class);
        }
    }
}
