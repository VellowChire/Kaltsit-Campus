package com.anythink.core.common.p117d;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.GeolocationPermissions;
import com.anythink.core.api.ATEventInterface;
import com.anythink.core.api.ATOsDmEntity;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.IDlHandler;
import com.anythink.core.api.IExHandler;
import com.anythink.core.api.IExHandlerBaseAd;
import com.anythink.core.api.IOdHandler;
import com.anythink.core.api.IOsExHandler;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.common.p121h.AbstractC4681w;
import com.anythink.core.common.p121h.C4682x;
import com.anythink.core.common.p144k.InterfaceC4814a;
import com.anythink.core.common.p144k.InterfaceC4815b;
import com.anythink.core.common.p144k.InterfaceC4817d;
import com.anythink.core.common.p202v.C5201o;
import com.anythink.core.p215e.C5263b;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.d.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C4568r implements IDlHandler, IExHandler, IOdHandler, IOsExHandler {

    /* JADX INFO: renamed from: a */
    private final IExHandler f11675a;

    /* JADX INFO: renamed from: b */
    private final IDlHandler f11676b;

    /* JADX INFO: renamed from: c */
    private final IOdHandler f11677c;

    /* JADX INFO: renamed from: d */
    private final IOsExHandler f11678d;

    public C4568r(IExHandler iExHandler, IDlHandler iDlHandler, IOdHandler iOdHandler, IOsExHandler iOsExHandler) {
        this.f11675a = iExHandler;
        this.f11676b = iDlHandler;
        this.f11677c = iOdHandler;
        this.f11678d = iOsExHandler;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m8150a() {
        return this.f11676b != null;
    }

    @Override // com.anythink.core.api.IExHandler, com.anythink.core.api.IOdHandler
    public final void initDeviceInfo(Context context) {
        IOdHandler iOdHandler = this.f11677c;
        if (iOdHandler != null) {
            iOdHandler.initDeviceInfo(context);
        }
        IExHandler iExHandler = this.f11675a;
        if (iExHandler != null) {
            iExHandler.initDeviceInfo(context);
        }
    }

    @Override // com.anythink.core.api.IExHandler, com.anythink.core.api.IOdHandler
    public final String getUniqueId(Context context) {
        String uniqueId;
        IOdHandler iOdHandler;
        IExHandler iExHandler = this.f11675a;
        if (iExHandler == null) {
            uniqueId = "";
        } else {
            uniqueId = iExHandler.getUniqueId(context);
        }
        return (!TextUtils.isEmpty(uniqueId) || (iOdHandler = this.f11677c) == null) ? uniqueId : iOdHandler.getUniqueId(context);
    }

    @Override // com.anythink.core.api.IExHandler
    public final JSONObject getCnDInfo() {
        IExHandler iExHandler = this.f11675a;
        if (iExHandler != null) {
            return iExHandler.getCnDInfo();
        }
        return null;
    }

    @Override // com.anythink.core.api.IExHandler
    public final void fillRequestData(JSONObject jSONObject, C5263b c5263b) {
        IExHandler iExHandler = this.f11675a;
        if (iExHandler != null) {
            iExHandler.fillRequestData(jSONObject, c5263b);
        }
    }

    @Override // com.anythink.core.api.IExHandler, com.anythink.core.api.IOdHandler
    public final void fillRequestData(JSONObject jSONObject, C5263b c5263b, int i) {
        IExHandler iExHandler = this.f11675a;
        if (iExHandler != null) {
            iExHandler.fillRequestData(jSONObject, c5263b, i);
        }
        IOdHandler iOdHandler = this.f11677c;
        if (iOdHandler != null) {
            iOdHandler.fillRequestData(jSONObject, c5263b, i);
        }
    }

    @Override // com.anythink.core.api.IExHandler
    public final void fillRequestDeviceData(JSONObject jSONObject, int i) {
        IExHandler iExHandler = this.f11675a;
        if (iExHandler != null) {
            iExHandler.fillRequestDeviceData(jSONObject, i);
        }
    }

    @Override // com.anythink.core.api.IExHandler, com.anythink.core.api.IOdHandler
    public final void fillTestDeviceData(JSONObject jSONObject, C5263b c5263b) {
        IExHandler iExHandler = this.f11675a;
        if (iExHandler != null) {
            iExHandler.fillTestDeviceData(jSONObject, c5263b);
        }
        IOdHandler iOdHandler = this.f11677c;
        if (iOdHandler != null) {
            iOdHandler.fillTestDeviceData(jSONObject, c5263b);
        }
    }

    @Override // com.anythink.core.api.IExHandler, com.anythink.core.api.IOdHandler
    public final String fillCDataParam(String str) {
        IExHandler iExHandler = this.f11675a;
        if (iExHandler != null) {
            str = iExHandler.fillCDataParam(str);
        }
        IOdHandler iOdHandler = this.f11677c;
        if (iOdHandler != null) {
            str = iOdHandler.fillCDataParam(str);
        }
        return !TextUtils.isEmpty(str) ? str.replace("at_device1", "").replace("at_device2", "").replace("at_device3", "") : str;
    }

    @Override // com.anythink.core.api.IExHandler
    public final ATEventInterface createDataFetchListener(ATBaseAdAdapter aTBaseAdAdapter, BaseAd baseAd, ATEventInterface aTEventInterface) {
        IExHandler iExHandler = this.f11675a;
        if (iExHandler != null) {
            return iExHandler.createDataFetchListener(aTBaseAdAdapter, baseAd, aTEventInterface);
        }
        return null;
    }

    @Override // com.anythink.core.api.IOdHandler
    public final boolean checkDebuggerDevice(Context context, String str) {
        IOdHandler iOdHandler = this.f11677c;
        if (iOdHandler != null) {
            return iOdHandler.checkDebuggerDevice(context, str);
        }
        return false;
    }

    @Override // com.anythink.core.api.IExHandler
    public final String getAid(Context context) {
        IExHandler iExHandler = this.f11675a;
        if (iExHandler != null) {
            return iExHandler.getAid(context);
        }
        return "";
    }

    @Override // com.anythink.core.api.IExHandler
    public final boolean onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        IExHandler iExHandler = this.f11675a;
        if (iExHandler != null) {
            return iExHandler.onGeolocationPermissionsShowPrompt(str, callback);
        }
        return false;
    }

    @Override // com.anythink.core.api.IExHandler
    public final void resetSSID() {
        IExHandler iExHandler = this.f11675a;
        if (iExHandler != null) {
            iExHandler.resetSSID();
        }
    }

    @Override // com.anythink.core.api.IExHandler
    public final void startPlugin(Context context) {
        IExHandler iExHandler = this.f11675a;
        if (iExHandler != null) {
            iExHandler.startPlugin(context);
        }
    }

    @Override // com.anythink.core.api.IExHandler
    public final void startUpDateUPID(Context context) {
        IExHandler iExHandler = this.f11675a;
        if (iExHandler != null) {
            iExHandler.startUpDateUPID(context);
        }
    }

    @Override // com.anythink.core.api.IExHandler
    public final void startRefreshes(long j) {
        IExHandler iExHandler = this.f11675a;
        if (iExHandler != null) {
            iExHandler.startRefreshes(j);
        }
    }

    @Override // com.anythink.core.api.IExHandler
    public final void addPlLoadStateListener(InterfaceC4817d interfaceC4817d) {
        IExHandler iExHandler = this.f11675a;
        if (iExHandler != null) {
            iExHandler.addPlLoadStateListener(interfaceC4817d);
        }
    }

    @Override // com.anythink.core.api.IExHandler
    public final boolean isContainsPlStr(String str) {
        IExHandler iExHandler = this.f11675a;
        if (iExHandler != null) {
            return iExHandler.isContainsPlStr(str);
        }
        return false;
    }

    @Override // com.anythink.core.api.IDlHandler
    public final void handleOfferClick(Context context, C4682x c4682x, AbstractC4681w abstractC4681w, String str, String str2, Runnable runnable, InterfaceC4815b interfaceC4815b) {
        IDlHandler iDlHandler = this.f11676b;
        if (iDlHandler != null) {
            iDlHandler.handleOfferClick(context, c4682x, abstractC4681w, str, str2, runnable, interfaceC4815b);
        }
    }

    @Override // com.anythink.core.api.IDlHandler
    public final void openDataConfirmDialog(Context context, AbstractC4681w abstractC4681w, C4682x c4682x, InterfaceC4814a interfaceC4814a) {
        IDlHandler iDlHandler = this.f11676b;
        if (iDlHandler != null) {
            iDlHandler.openDataConfirmDialog(context, abstractC4681w, c4682x, interfaceC4814a);
        }
    }

    @Override // com.anythink.core.api.IDlHandler
    public final int checkDataFetchType(AbstractC4681w abstractC4681w, C4682x c4682x) {
        IDlHandler iDlHandler = this.f11676b;
        if (iDlHandler == null) {
            return 0;
        }
        iDlHandler.checkDataFetchType(abstractC4681w, c4682x);
        return 0;
    }

    @Override // com.anythink.core.api.IDlHandler
    public final void fillDataFetchStatus(Context context, AbstractC4681w abstractC4681w, C4682x c4682x) {
        IDlHandler iDlHandler = this.f11676b;
        if (iDlHandler != null) {
            iDlHandler.fillDataFetchStatus(context, abstractC4681w, c4682x);
        }
    }

    @Override // com.anythink.core.api.IDlHandler
    public final IExHandlerBaseAd getBaseAdHandler() {
        IDlHandler iDlHandler = this.f11676b;
        if (iDlHandler != null) {
            return iDlHandler.getBaseAdHandler();
        }
        return null;
    }

    @Override // com.anythink.core.api.IDlHandler
    public final void onApplicationBoot() {
        IDlHandler iDlHandler = this.f11676b;
        if (iDlHandler != null) {
            iDlHandler.onApplicationBoot();
        }
    }

    @Override // com.anythink.core.api.IDlHandler
    public final void onAppForegroundStatusChanged(boolean z) {
        IDlHandler iDlHandler = this.f11676b;
        if (iDlHandler != null) {
            iDlHandler.onAppForegroundStatusChanged(z);
        }
    }

    @Override // com.anythink.core.api.IDlHandler
    public final void cleanExpiredInfo() {
        IDlHandler iDlHandler = this.f11676b;
        if (iDlHandler != null) {
            iDlHandler.cleanExpiredInfo();
        }
    }

    @Override // com.anythink.core.api.IDlHandler
    public final void fillRequestDataForDl(JSONObject jSONObject) {
        IDlHandler iDlHandler = this.f11676b;
        if (iDlHandler != null) {
            iDlHandler.fillRequestDataForDl(jSONObject);
        }
    }

    @Override // com.anythink.core.api.IOsExHandler
    public final ATOsDmEntity getOsDmEntity() {
        IOsExHandler iOsExHandler = this.f11678d;
        if (iOsExHandler != null) {
            return iOsExHandler.getOsDmEntity();
        }
        return null;
    }

    @Override // com.anythink.core.api.IOsExHandler
    public final String getCdnUrl() {
        IOsExHandler iOsExHandler = this.f11678d;
        return iOsExHandler != null ? iOsExHandler.getCdnUrl() : "";
    }

    @Override // com.anythink.core.api.IOsExHandler
    public final String getGdprUrl() {
        IOsExHandler iOsExHandler = this.f11678d;
        return iOsExHandler != null ? iOsExHandler.getGdprUrl() : "";
    }

    @Override // com.anythink.core.api.IExHandler
    public final String getDefaultMarketSchemePackageName() {
        IExHandler iExHandler = this.f11675a;
        return iExHandler != null ? iExHandler.getDefaultMarketSchemePackageName() : C5201o.a.f17775a;
    }

    @Override // com.anythink.core.api.IExHandler
    public final void uploadAegisData(C5263b c5263b) {
        IExHandler iExHandler = this.f11675a;
        if (iExHandler != null) {
            iExHandler.uploadAegisData(c5263b);
        }
    }
}
