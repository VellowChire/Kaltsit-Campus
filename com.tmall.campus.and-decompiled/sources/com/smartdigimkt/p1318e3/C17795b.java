package com.smartdigimkt.p1318e3;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.GeolocationPermissions;
import com.anythink.core.common.p202v.C5201o;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1379o3.InterfaceC18411a;
import com.smartdigimkt.p1379o3.InterfaceC18412b;
import com.smartdigimkt.p1430w4.C19181a;
import com.smartdigimkt.sdk.api.IDlHandler;
import com.smartdigimkt.sdk.api.IExHandler;
import com.smartdigimkt.sdk.api.IExHandlerBaseAd;
import com.smartdigimkt.sdk.api.IOdHandler;
import com.smartdigimkt.sdk.api.IOsExHandler;
import com.smartdigimkt.sdk.api.SDMDmEntity;
import com.smartdigimkt.sdk.api.SDMEventInterface;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.e3.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C17795b implements IExHandler, IDlHandler, IOdHandler, IOsExHandler {

    /* JADX INFO: renamed from: a */
    public final IExHandler f65892a;

    /* JADX INFO: renamed from: b */
    public final IDlHandler f65893b;

    /* JADX INFO: renamed from: c */
    public final IOdHandler f65894c;

    public C17795b(IExHandler iExHandler, IDlHandler iDlHandler, IOdHandler iOdHandler) {
        this.f65892a = iExHandler;
        this.f65893b = iDlHandler;
        this.f65894c = iOdHandler;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m76780a() {
        return this.f65893b != null;
    }

    @Override // com.smartdigimkt.sdk.api.IDlHandler
    public final int checkDataFetchType(AbstractC18074c abstractC18074c, C18016a c18016a) {
        IDlHandler iDlHandler = this.f65893b;
        if (iDlHandler != null) {
            return iDlHandler.checkDataFetchType(abstractC18074c, c18016a);
        }
        return 0;
    }

    @Override // com.smartdigimkt.sdk.api.IOdHandler
    public final boolean checkDebuggerDevice(Context context, String str) {
        IOdHandler iOdHandler = this.f65894c;
        if (iOdHandler != null) {
            return iOdHandler.checkDebuggerDevice(context, str);
        }
        return false;
    }

    @Override // com.smartdigimkt.sdk.api.IDlHandler
    public final void cleanExpiredInfo() {
        IDlHandler iDlHandler = this.f65893b;
        if (iDlHandler != null) {
            iDlHandler.cleanExpiredInfo();
        }
    }

    @Override // com.smartdigimkt.sdk.api.IDlHandler
    public final SDMEventInterface createDataFetchListener(SDMEventInterface sDMEventInterface) {
        IDlHandler iDlHandler = this.f65893b;
        if (iDlHandler != null) {
            return iDlHandler.createDataFetchListener(sDMEventInterface);
        }
        return null;
    }

    @Override // com.smartdigimkt.sdk.api.IExHandler, com.smartdigimkt.sdk.api.IOdHandler
    public final String fillCDataParam(String str) {
        IExHandler iExHandler = this.f65892a;
        if (iExHandler != null) {
            str = iExHandler.fillCDataParam(str);
        }
        IOdHandler iOdHandler = this.f65894c;
        if (iOdHandler != null) {
            str = iOdHandler.fillCDataParam(str);
        }
        return !TextUtils.isEmpty(str) ? str.replace("at_device1", "").replace("at_device2", "").replace("at_device3", "") : str;
    }

    @Override // com.smartdigimkt.sdk.api.IDlHandler
    public final void fillDataFetchStatus(Context context, AbstractC18074c abstractC18074c, C18016a c18016a) {
        IDlHandler iDlHandler = this.f65893b;
        if (iDlHandler != null) {
            iDlHandler.fillDataFetchStatus(context, abstractC18074c, c18016a);
        }
    }

    @Override // com.smartdigimkt.sdk.api.IExHandler
    public final void fillRequestData(JSONObject jSONObject, C19181a c19181a) {
        IExHandler iExHandler = this.f65892a;
        if (iExHandler != null) {
            iExHandler.fillRequestData(jSONObject, c19181a);
        }
    }

    @Override // com.smartdigimkt.sdk.api.IDlHandler
    public final void fillRequestDataForDl(JSONObject jSONObject) {
        IDlHandler iDlHandler = this.f65893b;
        if (iDlHandler != null) {
            iDlHandler.fillRequestDataForDl(jSONObject);
        }
    }

    @Override // com.smartdigimkt.sdk.api.IExHandler
    public final void fillRequestDeviceData(JSONObject jSONObject, int i) {
        IExHandler iExHandler = this.f65892a;
        if (iExHandler != null) {
            iExHandler.fillRequestDeviceData(jSONObject, i);
        }
    }

    @Override // com.smartdigimkt.sdk.api.IExHandler, com.smartdigimkt.sdk.api.IOdHandler
    public final void fillTestDeviceData(JSONObject jSONObject, C19181a c19181a) {
        IExHandler iExHandler = this.f65892a;
        if (iExHandler != null) {
            iExHandler.fillTestDeviceData(jSONObject, c19181a);
        }
        IOdHandler iOdHandler = this.f65894c;
        if (iOdHandler != null) {
            iOdHandler.fillTestDeviceData(jSONObject, c19181a);
        }
    }

    @Override // com.smartdigimkt.sdk.api.IExHandler
    public final String getAid(Context context) {
        IExHandler iExHandler = this.f65892a;
        return iExHandler != null ? iExHandler.getAid(context) : "";
    }

    @Override // com.smartdigimkt.sdk.api.IDlHandler
    public final IExHandlerBaseAd getBaseAdHandler() {
        IDlHandler iDlHandler = this.f65893b;
        if (iDlHandler != null) {
            return iDlHandler.getBaseAdHandler();
        }
        return null;
    }

    @Override // com.smartdigimkt.sdk.api.IOsExHandler
    public final String getCdnUrl() {
        return "";
    }

    @Override // com.smartdigimkt.sdk.api.IExHandler
    public final String getDefaultMarketSchemePackageName() {
        IExHandler iExHandler = this.f65892a;
        return iExHandler != null ? iExHandler.getDefaultMarketSchemePackageName() : C5201o.a.f17775a;
    }

    @Override // com.smartdigimkt.sdk.api.IOsExHandler
    public final SDMDmEntity getDmEntity() {
        return null;
    }

    @Override // com.smartdigimkt.sdk.api.IOsExHandler
    public final String getGdprUrl() {
        return "";
    }

    @Override // com.smartdigimkt.sdk.api.IDlHandler
    public final void handleOfferClick(Context context, C18016a c18016a, AbstractC18074c abstractC18074c, String str, String str2, Runnable runnable, InterfaceC18412b interfaceC18412b) {
        IDlHandler iDlHandler = this.f65893b;
        if (iDlHandler != null) {
            iDlHandler.handleOfferClick(context, c18016a, abstractC18074c, str, str2, runnable, interfaceC18412b);
        }
    }

    @Override // com.smartdigimkt.sdk.api.IExHandler, com.smartdigimkt.sdk.api.IOdHandler
    public final void initDeviceInfo(Context context) {
        IOdHandler iOdHandler = this.f65894c;
        if (iOdHandler != null) {
            iOdHandler.initDeviceInfo(context);
        }
        IExHandler iExHandler = this.f65892a;
        if (iExHandler != null) {
            iExHandler.initDeviceInfo(context);
        }
    }

    @Override // com.smartdigimkt.sdk.api.IExHandler
    public final boolean initPlugin(Context context) {
        IExHandler iExHandler = this.f65892a;
        if (iExHandler != null) {
            return iExHandler.initPlugin(context);
        }
        return false;
    }

    @Override // com.smartdigimkt.sdk.api.IExHandler
    public final boolean isContainsPlStr(String str) {
        IExHandler iExHandler = this.f65892a;
        if (iExHandler != null) {
            return iExHandler.isContainsPlStr(str);
        }
        return false;
    }

    @Override // com.smartdigimkt.sdk.api.IDlHandler
    public final void onAppForegroundStatusChanged(boolean z) {
        IDlHandler iDlHandler = this.f65893b;
        if (iDlHandler != null) {
            iDlHandler.onAppForegroundStatusChanged(z);
        }
    }

    @Override // com.smartdigimkt.sdk.api.IDlHandler
    public final void onApplicationBoot() {
        IDlHandler iDlHandler = this.f65893b;
        if (iDlHandler != null) {
            iDlHandler.onApplicationBoot();
        }
    }

    @Override // com.smartdigimkt.sdk.api.IExHandler
    public final boolean onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        IExHandler iExHandler = this.f65892a;
        if (iExHandler != null) {
            return iExHandler.onGeolocationPermissionsShowPrompt(str, callback);
        }
        return false;
    }

    @Override // com.smartdigimkt.sdk.api.IDlHandler
    public final void openDataConfirmDialog(Context context, AbstractC18074c abstractC18074c, C18016a c18016a, InterfaceC18411a interfaceC18411a) {
        IDlHandler iDlHandler = this.f65893b;
        if (iDlHandler != null) {
            iDlHandler.openDataConfirmDialog(context, abstractC18074c, c18016a, interfaceC18411a);
        }
    }

    @Override // com.smartdigimkt.sdk.api.IDlHandler
    public final void registerMarketReceiver(AbstractC18074c abstractC18074c) {
        IDlHandler iDlHandler = this.f65893b;
        if (iDlHandler != null) {
            iDlHandler.registerMarketReceiver(abstractC18074c);
        }
    }

    @Override // com.smartdigimkt.sdk.api.IExHandler
    public final void resetSSID() {
        IExHandler iExHandler = this.f65892a;
        if (iExHandler != null) {
            iExHandler.resetSSID();
        }
    }

    @Override // com.smartdigimkt.sdk.api.IExHandler
    public final void startRefreshes(long j) {
        IExHandler iExHandler = this.f65892a;
        if (iExHandler != null) {
            iExHandler.startRefreshes(j);
        }
    }

    @Override // com.smartdigimkt.sdk.api.IExHandler, com.smartdigimkt.sdk.api.IOdHandler
    public final String getUniqueId(Context context) {
        IOdHandler iOdHandler;
        IExHandler iExHandler = this.f65892a;
        String uniqueId = iExHandler != null ? iExHandler.getUniqueId(context) : "";
        return (!TextUtils.isEmpty(uniqueId) || (iOdHandler = this.f65894c) == null) ? uniqueId : iOdHandler.getUniqueId(context);
    }

    @Override // com.smartdigimkt.sdk.api.IExHandler, com.smartdigimkt.sdk.api.IOdHandler
    public final void fillRequestData(JSONObject jSONObject, C19181a c19181a, int i) {
        IExHandler iExHandler = this.f65892a;
        if (iExHandler != null) {
            iExHandler.fillRequestData(jSONObject, c19181a, i);
        }
        IOdHandler iOdHandler = this.f65894c;
        if (iOdHandler != null) {
            iOdHandler.fillRequestData(jSONObject, c19181a, i);
        }
    }
}
