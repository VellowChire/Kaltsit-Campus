package com.beizi.fusion;

import android.content.Context;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.req.cfg.ConfigRequestModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.ConfigResponseModel;

/* JADX INFO: renamed from: com.beizi.fusion.z5 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6808z5 implements InterfaceC6195fb {

    /* JADX INFO: renamed from: a */
    private final Context f27933a;

    /* JADX INFO: renamed from: b */
    private final String f27934b;

    public C6808z5(Context context, String str) {
        this.f27933a = context;
        this.f27934b = str;
    }

    /* JADX INFO: renamed from: a */
    private ConfigRequestModel m26292a(Context context, String str) {
        ConfigRequestModel configRequestModel = new ConfigRequestModel();
        configRequestModel.setTimeStamp(System.currentTimeMillis());
        configRequestModel.setAppID(str);
        configRequestModel.setSdkVersion(AbstractC6379m0.m22880c());
        configRequestModel.setBetaPlanIds(C6183f.f23940f);
        C6422n c6422n = (C6422n) C6450o.m23450a().m25701b(context);
        InterfaceC5999ac interfaceC5999acM23151b = c6422n != null ? c6422n.m23151b() : null;
        if (interfaceC5999acM23151b != null) {
            configRequestModel.setUserAgent(interfaceC5999acM23151b.mo19491d());
            configRequestModel.setDeviceType(interfaceC5999acM23151b.mo19512y());
            configRequestModel.setManufacturer(interfaceC5999acM23151b.mo19492e());
            configRequestModel.setBrand(interfaceC5999acM23151b.mo19495h());
            configRequestModel.setModel(interfaceC5999acM23151b.mo19494g());
            configRequestModel.setOs(interfaceC5999acM23151b.mo19481B());
            configRequestModel.setOsVersion(interfaceC5999acM23151b.mo19497j());
            configRequestModel.setCarrier(interfaceC5999acM23151b.mo19504q());
            configRequestModel.setConnectType(interfaceC5999acM23151b.mo19486a());
            configRequestModel.setLanguage(interfaceC5999acM23151b.mo19483D());
            configRequestModel.setScreenWidth(interfaceC5999acM23151b.mo19482C());
            configRequestModel.setScreenHeight(interfaceC5999acM23151b.mo19508u());
            configRequestModel.setResolutionWidth(interfaceC5999acM23151b.mo19482C());
            configRequestModel.setResolutionHeight(interfaceC5999acM23151b.mo19508u());
            configRequestModel.setOrientation(interfaceC5999acM23151b.mo19490c());
            configRequestModel.setDensity(interfaceC5999acM23151b.mo19496i());
            configRequestModel.setPpi(interfaceC5999acM23151b.mo19498k());
            configRequestModel.setUpdateMark(interfaceC5999acM23151b.mo19480A());
            configRequestModel.setPhysicalMemory(interfaceC5999acM23151b.mo19501n());
            configRequestModel.setHardDiskSize(interfaceC5999acM23151b.mo19499l());
            configRequestModel.setDeviceName(interfaceC5999acM23151b.mo19489b());
            configRequestModel.setCountry(interfaceC5999acM23151b.mo19506s());
            configRequestModel.setTimeZone(interfaceC5999acM23151b.mo19485F());
            configRequestModel.setFileMark(interfaceC5999acM23151b.mo19505r());
            configRequestModel.setCountry_CN(interfaceC5999acM23151b.mo19511x());
            configRequestModel.setSAID(AbstractC6379m0.m22878a(context));
            configRequestModel.setOAID(interfaceC5999acM23151b.getOAID());
        }
        C6211g c6211g = (C6211g) C6239h.m21589a().m25701b(context);
        if (c6211g != null) {
            C6645v c6645vM21260a = c6211g.m21260a();
            if (c6645vM21260a != null) {
                configRequestModel.setCOAID(c6645vM21260a.m24830m());
            }
            ConfigResponseModel configResponseModelM21258a = c6211g.m21258a(false);
            if (configResponseModelM21258a != null) {
                configRequestModel.setUpdateMd5(configResponseModelM21258a.getUpdateMD5());
                configRequestModel.setRequestUrlMD5(configResponseModelM21258a.getRequestUrlMD5());
                configRequestModel.setStatisticsMD5(configResponseModelM21258a.getStatisticsMD5());
            }
        }
        return configRequestModel;
    }

    @Override // com.beizi.fusion.InterfaceC6195fb
    /* JADX INFO: renamed from: a */
    public String mo21184a() {
        return m26292a(this.f27933a, this.f27934b).toJsonString();
    }
}
