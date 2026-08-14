package com.smartdigimkt.sdk.api;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.p1298b4.C17561b;
import com.smartdigimkt.p1319e4.C17798b;
import com.smartdigimkt.p1319e4.RunnableC17797a;
import com.smartdigimkt.p1431x.C19187a;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1447z3.C19305c;
import com.smartdigimkt.sdk.api.format.IMyOfferAdManager;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class SDMSDK {
    private static volatile SDMSDK instance;
    private static Object lockObject = new Object();
    private volatile boolean mHasInit = false;
    private volatile SDMSetting mSdmSetting = new SDMSetting();
    private volatile ISDMDirectlyOfferSetting mDirectlyOfferSetting = new C19187a();

    public interface InitCallBack {
        void fail(String str);

        void success();
    }

    private SDMSDK() {
    }

    public static SDMSDK getInstance() {
        if (instance == null) {
            synchronized (lockObject) {
                try {
                    if (instance == null) {
                        instance = new SDMSDK();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    public ISDMDirectlyOfferSetting getDirectlyOfferSetting() {
        return this.mDirectlyOfferSetting;
    }

    public IMyOfferAdManager getMyOfferAdManager() {
        if (C17561b.f65168a == null) {
            synchronized (C17561b.class) {
                try {
                    if (C17561b.f65168a == null) {
                        C17561b.f65168a = new C17561b();
                    }
                } finally {
                }
            }
        }
        return C17561b.f65168a;
    }

    public String getSDKVersion() {
        return "UA_6.5.68";
    }

    public ISDMAdManager getSDMAdManager() {
        return C19305c.m78407a();
    }

    public SDMSetting getSetting() {
        return this.mSdmSetting;
    }

    public void init(Context context, SDMInitConfig sDMInitConfig) {
        try {
            if (this.mHasInit) {
                return;
            }
            this.mHasInit = true;
            C19229g.m78213f().m78217a(context, sDMInitConfig);
        } catch (Throwable unused) {
        }
    }

    public void integrationChecking(Context context, Map<String, Object> map, IntegrationCheckListener integrationCheckListener) {
        if (context == null) {
            if (integrationCheckListener != null) {
                integrationCheckListener.onValidationFail("context is null");
                return;
            }
            return;
        }
        C17798b c17798b = C19229g.m78213f().f70885t;
        if (c17798b.f65904c == null) {
            C19202e.m78157a().m78165c(new RunnableC17797a(c17798b, integrationCheckListener, map, context));
        } else if (integrationCheckListener != null) {
            if (TextUtils.isEmpty(c17798b.f65904c)) {
                integrationCheckListener.onValidationSucceed();
            } else {
                integrationCheckListener.onValidationFail(c17798b.f65904c);
            }
        }
    }

    public boolean isNetworkLogDebug() {
        return C19229g.m78213f().m78231k();
    }

    public boolean isUseLocalLogo() {
        return false;
    }

    public void start(InitCallBack initCallBack) {
        C19229g.m78213f().m78219a(initCallBack);
    }
}
