package com.kwad.components.core.innerEc;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.kwad.auth.login.KwadRouteHandlerActivity;
import com.kwad.components.core.offline.p1008a.p1009a.InterfaceC13778a;
import com.kwad.components.offline.api.adInnerEc.login.IAdInnerEcLoginBindListener;
import com.kwad.components.offline.api.adInnerEc.login.InnerEcLoginResponse;
import com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcExternalModule;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.service.C15534c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.utils.C15554ai;
import com.kwad.sdk.utils.C15600bz;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.e */
/* JADX INFO: loaded from: classes5.dex */
public class C13636e {

    /* JADX INFO: renamed from: ST */
    private static volatile C13636e f58828ST;

    /* JADX INFO: renamed from: SV */
    private static final AtomicBoolean f58829SV = new AtomicBoolean(false);

    /* JADX INFO: renamed from: SW */
    private static final AtomicBoolean f58830SW = new AtomicBoolean(false);

    /* JADX INFO: renamed from: SX */
    private static final AtomicBoolean f58831SX = new AtomicBoolean(false);

    /* JADX INFO: renamed from: SU */
    private IAdInnerEcExternalModule f58832SU;
    private final String TAG = "InnerEcLoginManager";

    /* JADX INFO: renamed from: SY */
    private InnerEcUserLoginBindInfo f58833SY = new InnerEcUserLoginBindInfo();

    public final long getUserId() {
        return this.f58833SY.userId;
    }

    @Nullable
    public final String getServiceToken() {
        return this.f58833SY.serviceToken;
    }

    private long getExpire() {
        return this.f58833SY.expire;
    }

    @Nullable
    public final String getSid() {
        return this.f58833SY.sid;
    }

    /* JADX INFO: renamed from: re */
    public final String m63444re() {
        return this.f58833SY.userName;
    }

    /* JADX INFO: renamed from: rf */
    public static C13636e m63439rf() {
        if (f58828ST == null) {
            synchronized (C13636e.class) {
                try {
                    if (f58828ST == null) {
                        f58828ST = new C13636e();
                    }
                } finally {
                }
            }
        }
        if (!f58829SV.get()) {
            f58828ST.init();
        }
        return f58828ST;
    }

    public static boolean isReady() {
        return f58829SV.get();
    }

    private void init() {
        AtomicBoolean atomicBoolean = f58829SV;
        if (atomicBoolean.get() || f58831SX.get()) {
            return;
        }
        AtomicBoolean atomicBoolean2 = f58830SW;
        if (!atomicBoolean2.get()) {
            if (C15600bz.m71285aE(((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getApiVersion(), "4.10.30")) {
                try {
                    int i = KwadRouteHandlerActivity.$r8$clinit;
                    C15534c.putComponentProxy(KwadRouteHandlerActivity.class, RouteHandlerActivityProxy.class);
                } catch (Throwable unused) {
                    f58831SX.set(true);
                    return;
                }
            } else {
                try {
                    C15534c.putComponentProxy(Class.forName("com.kwai.auth.login.kwailogin.applogin.RouteHandlerActivity"), RouteHandlerActivityProxy.class);
                } catch (Throwable unused2) {
                    f58831SX.set(true);
                    return;
                }
            }
            atomicBoolean2.set(true);
        }
        InterfaceC13778a interfaceC13778a = (InterfaceC13778a) C14513d.m67002f(InterfaceC13778a.class);
        if (interfaceC13778a == null || !interfaceC13778a.mo63969tr()) {
            return;
        }
        Context context = ServiceProvider.getContext();
        C14994c.m68256w("InnerEcLoginManager", "getApp: " + context);
        context.getApplicationContext();
        IAdInnerEcExternalModule iAdInnerEcExternalModuleMo63970ts = interfaceC13778a.mo63970ts();
        this.f58832SU = iAdInnerEcExternalModuleMo63970ts;
        if (iAdInnerEcExternalModuleMo63970ts != null) {
            atomicBoolean.set(true);
            m63440rh();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m63441a(Activity activity, IAdInnerEcLoginBindListener iAdInnerEcLoginBindListener, String str) {
        C14994c.m68254i("InnerEcLoginManager", "click start");
        if (!f58829SV.get()) {
            iAdInnerEcLoginBindListener.onFailed(-1, "adInnerEcExternalModule is null", 2);
            return;
        }
        IAdInnerEcExternalModule iAdInnerEcExternalModule = this.f58832SU;
        if (iAdInnerEcExternalModule == null) {
            iAdInnerEcLoginBindListener.onFailed(-1, "adInnerEcExternalModule is null", 2);
        } else {
            iAdInnerEcExternalModule.startLoginAuth(activity, iAdInnerEcLoginBindListener, str);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m63438b(String str, InterfaceC13634c interfaceC13634c, String str2) {
        new C13635d().m63433a(str, interfaceC13634c, str2);
    }

    /* JADX INFO: renamed from: b */
    public final void m63443b(InnerEcUserLoginBindInfo innerEcUserLoginBindInfo) {
        if (innerEcUserLoginBindInfo != null) {
            this.f58833SY = innerEcUserLoginBindInfo;
            C15554ai.m70927c(ServiceProvider.getContext(), innerEcUserLoginBindInfo.toJson().toString(), false);
        }
    }

    /* JADX INFO: renamed from: rg */
    public final boolean m63445rg() {
        if (f58829SV.get() && !C15554ai.m70869Vf()) {
            return (!C15554ai.m70868Ve() || m63440rh()) && getExpire() > 0 && !TextUtils.isEmpty(getServiceToken()) && !TextUtils.isEmpty(getSid()) && getUserId() > 0 && System.currentTimeMillis() < getExpire();
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final void m63442a(InnerEcLoginResponse innerEcLoginResponse, Activity activity) {
        if (!f58829SV.get()) {
            activity.finish();
            return;
        }
        IAdInnerEcExternalModule iAdInnerEcExternalModule = this.f58832SU;
        if (iAdInnerEcExternalModule == null) {
            activity.finish();
        } else {
            iAdInnerEcExternalModule.handleLoginResponse(innerEcLoginResponse, activity);
        }
    }

    /* JADX INFO: renamed from: rh */
    private boolean m63440rh() {
        try {
            String strM70944f = C15554ai.m70944f(ServiceProvider.getContext(), true);
            if (!TextUtils.isEmpty(strM70944f)) {
                InnerEcUserLoginBindInfo innerEcUserLoginBindInfo = new InnerEcUserLoginBindInfo();
                innerEcUserLoginBindInfo.parseJson(new JSONObject(strM70944f));
                this.f58833SY = innerEcUserLoginBindInfo;
            }
            return true;
        } catch (Exception e) {
            C14994c.printStackTrace(e);
            return false;
        }
    }
}
