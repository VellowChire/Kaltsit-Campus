package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.local.AppInstallModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.req.p241ad.root.AdRequestModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.req.p241ad.root.ctx.ReqContextModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.req.p241ad.root.ctx.app.ReqAppModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.req.p241ad.root.ctx.dev.ReqDeviceModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.req.p241ad.root.ctx.dev.ext.ReqDeviceExtModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.req.p241ad.root.ctx.dev.geo.ReqDeviceGeoModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.req.p241ad.root.ctx.ext.ReqContextExtModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.req.p241ad.root.ctx.ext.install.ReqAppInstallModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.req.p241ad.root.ctx.reg.ReqRegsModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.req.p241ad.root.ctx.user.ReqUserModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.req.p241ad.root.item.ReqItemModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.req.p241ad.root.item.spec.ReqSpecModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.req.p241ad.root.item.spec.ext.ReqSpecExtModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.beizi.fusion.w1 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6675w1 implements InterfaceC6195fb {

    /* JADX INFO: renamed from: a */
    private AbstractC6138da f26910a;

    /* JADX INFO: renamed from: b */
    private C6645v f26911b;

    /* JADX INFO: renamed from: c */
    private final Context f26912c;

    /* JADX INFO: renamed from: d */
    private String f26913d;

    /* JADX INFO: renamed from: e */
    private InterfaceC5999ac f26914e;

    /* JADX INFO: renamed from: f */
    private EnumC6127d f26915f;

    /* JADX INFO: renamed from: g */
    private String f26916g;

    public C6675w1(Context context) {
        this.f26912c = context;
        C6422n c6422n = (C6422n) C6450o.m23450a().m25701b(context);
        if (c6422n != null) {
            this.f26914e = c6422n.m23151b();
        }
    }

    /* JADX INFO: renamed from: b */
    private List m25130b() {
        List<AppInstallModel> listM23149a = ((C6422n) C6450o.m23450a().m25701b(this.f26912c)).m23149a();
        if (listM23149a == null || listM23149a.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (AppInstallModel appInstallModel : listM23149a) {
            ReqAppInstallModel reqAppInstallModel = new ReqAppInstallModel();
            reqAppInstallModel.setInstall(appInstallModel.isInstall());
            reqAppInstallModel.setLinkId(appInstallModel.getLinkId());
            reqAppInstallModel.setUpdateTime(appInstallModel.getUpdateTime());
            arrayList.add(reqAppInstallModel);
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0025  */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private ReqContextExtModel m25131c() {
        String strM23842d;
        ReqContextExtModel reqContextExtModel = new ReqContextExtModel();
        reqContextExtModel.setAppInstall(m25130b());
        C6507q0 c6507q0 = (C6507q0) C6534r0.m24054a().m25701b(this.f26912c);
        if (c6507q0 != null) {
            strM23842d = c6507q0.m23842d();
            if (TextUtils.isEmpty(strM23842d)) {
                strM23842d = "0";
            }
        }
        reqContextExtModel.setBlackListVersion(strM23842d);
        return reqContextExtModel;
    }

    /* JADX INFO: renamed from: d */
    private ReqAppModel m25132d() {
        ReqAppModel reqAppModel = new ReqAppModel();
        C6645v c6645v = this.f26911b;
        reqAppModel.setAppId(c6645v != null ? c6645v.m24822e() : "");
        reqAppModel.setBundle(this.f26912c.getPackageName());
        reqAppModel.setInstall(AbstractC6008al.m19536a(this.f26912c));
        reqAppModel.setName(AbstractC6008al.m19540c(this.f26912c));
        reqAppModel.setUpdate(AbstractC6008al.m19538b(this.f26912c));
        reqAppModel.setVer(AbstractC6008al.m19542d(this.f26912c));
        return reqAppModel;
    }

    /* JADX INFO: renamed from: e */
    private ReqContextModel m25133e() {
        ReqContextModel reqContextModel = new ReqContextModel();
        reqContextModel.setApp(m25132d());
        reqContextModel.setExtModel(m25131c());
        reqContextModel.setDevice(m25134f());
        reqContextModel.setRegs(m25136h());
        reqContextModel.setUser(m25137i());
        return reqContextModel;
    }

    /* JADX INFO: renamed from: f */
    private ReqDeviceModel m25134f() {
        ReqDeviceModel reqDeviceModel = new ReqDeviceModel(this.f26914e);
        reqDeviceModel.setExtModel(m25128a(this.f26914e));
        InterfaceC6364ld interfaceC6364ldMo22768a = ((InterfaceC6392md) C6340kh.m22573a().m25701b(this.f26912c)).mo22768a();
        if (interfaceC6364ldMo22768a != null) {
            reqDeviceModel.setGeoModel(new ReqDeviceGeoModel(interfaceC6364ldMo22768a));
        }
        C6645v c6645v = this.f26911b;
        if (c6645v == null || !c6645v.m24821d()) {
            reqDeviceModel.setLmt(1);
            return reqDeviceModel;
        }
        reqDeviceModel.setLmt(0);
        return reqDeviceModel;
    }

    /* JADX INFO: renamed from: g */
    private List m25135g() {
        ArrayList arrayList = new ArrayList();
        if (this.f26911b != null) {
            ReqItemModel reqItemModel = new ReqItemModel();
            reqItemModel.setDlvy(1);
            AbstractC6138da abstractC6138da = this.f26910a;
            reqItemModel.setExp(abstractC6138da != null ? abstractC6138da.m20688h() : 5000L);
            AbstractC6138da abstractC6138da2 = this.f26910a;
            reqItemModel.setQty(abstractC6138da2 != null ? abstractC6138da2.m20681a() : 1);
            reqItemModel.setSpec(m25139k());
            arrayList.add(reqItemModel);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    private ReqRegsModel m25136h() {
        ReqRegsModel reqRegsModel = new ReqRegsModel();
        C6645v c6645v = this.f26911b;
        if (c6645v != null) {
            reqRegsModel.setCCPA(c6645v.m24823f());
            reqRegsModel.setCOPPA(this.f26911b.m24824g());
            reqRegsModel.setGDPR(this.f26911b.m24834q());
        }
        return reqRegsModel;
    }

    /* JADX INFO: renamed from: i */
    private ReqUserModel m25137i() {
        ReqUserModel reqUserModel = new ReqUserModel();
        C6645v c6645v = this.f26911b;
        reqUserModel.setId(c6645v != null ? c6645v.m24839w() : "");
        reqUserModel.setData(m25129a(this.f26911b));
        C6645v c6645v2 = this.f26911b;
        reqUserModel.setForbidSensor((c6645v2 == null || !c6645v2.m24840x()) ? 1 : 0);
        return reqUserModel;
    }

    /* JADX INFO: renamed from: j */
    private ReqSpecExtModel m25138j() {
        ReqSpecExtModel reqSpecExtModel = new ReqSpecExtModel();
        C6562s0 c6562s0 = (C6562s0) C6590t0.m24550a().m25701b(this.f26912c);
        if (c6562s0 != null) {
            reqSpecExtModel.setLocalSchemeIDs(c6562s0.m24346b(this.f26915f));
        }
        return reqSpecExtModel;
    }

    /* JADX INFO: renamed from: k */
    private ReqSpecModel m25139k() {
        ReqSpecModel reqSpecModel = new ReqSpecModel();
        reqSpecModel.setExt(m25138j());
        reqSpecModel.setSdk(AbstractC6379m0.m22877a());
        reqSpecModel.setSdkVersion(AbstractC6379m0.m22880c());
        reqSpecModel.setStrategyMD5(this.f26916g);
        AbstractC6138da abstractC6138da = this.f26910a;
        reqSpecModel.setTagID(abstractC6138da != null ? abstractC6138da.m20687g() : "");
        return reqSpecModel;
    }

    /* JADX INFO: renamed from: a */
    public void m25140a(AbstractC6138da abstractC6138da, C6645v c6645v, EnumC6127d enumC6127d, String str, String str2) {
        this.f26910a = abstractC6138da;
        this.f26911b = c6645v;
        this.f26913d = str;
        this.f26915f = enumC6127d;
        this.f26916g = str2;
    }

    @Override // com.beizi.fusion.InterfaceC6195fb
    /* JADX INFO: renamed from: a */
    public String mo21184a() {
        int iMo19511x;
        if (this.f26910a != null && this.f26911b != null) {
            AdRequestModel adRequestModel = new AdRequestModel();
            adRequestModel.setBidModel(1);
            adRequestModel.setContext(m25133e());
            adRequestModel.setCurrency(this.f26911b.m24826i());
            adRequestModel.setId(this.f26913d);
            adRequestModel.setItem(m25135g());
            C6645v c6645v = this.f26911b;
            if (c6645v != null) {
                iMo19511x = c6645v.m24825h();
            } else {
                InterfaceC5999ac interfaceC5999ac = this.f26914e;
                iMo19511x = interfaceC5999ac != null ? interfaceC5999ac.mo19511x() : EnumC6781y6.COUNTRY_CHINA_TYPE.m26121b();
            }
            adRequestModel.setCountryCN(iMo19511x);
            C6645v c6645v2 = this.f26911b;
            adRequestModel.setTest((c6645v2 == null || !c6645v2.m24841y()) ? 0 : 1);
            adRequestModel.setBidTimeout(5000);
            return adRequestModel.toJsonString();
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    private JSONArray m25129a(C6645v c6645v) {
        Map mapM24836s;
        if (c6645v != null && (mapM24836s = c6645v.m24836s()) != null && !mapM24836s.isEmpty()) {
            return AbstractC6495pg.m23779a(mapM24836s, "id", "name");
        }
        return AbstractC6495pg.m23776a();
    }

    /* JADX INFO: renamed from: a */
    private ReqDeviceExtModel m25128a(InterfaceC5999ac interfaceC5999ac) {
        if (interfaceC5999ac == null) {
            return null;
        }
        ReqDeviceExtModel reqDeviceExtModel = new ReqDeviceExtModel();
        reqDeviceExtModel.setDeviceName(interfaceC5999ac.mo19489b());
        reqDeviceExtModel.setFileMark(interfaceC5999ac.mo19505r());
        reqDeviceExtModel.setPhysicalMemory(interfaceC5999ac.mo19501n());
        reqDeviceExtModel.setUpdateMark(interfaceC5999ac.mo19480A());
        reqDeviceExtModel.setHardDiskSize(interfaceC5999ac.mo19499l());
        reqDeviceExtModel.setSaid(AbstractC6379m0.m22878a(this.f26912c));
        reqDeviceExtModel.setHonorOAID(interfaceC5999ac.mo19510w());
        reqDeviceExtModel.setIsDeveloper(interfaceC5999ac.mo19493f());
        reqDeviceExtModel.setIsPrompt(interfaceC5999ac.mo19502o());
        reqDeviceExtModel.setRomVersion(interfaceC5999ac.mo19484E());
        reqDeviceExtModel.setCoreVersion(interfaceC5999ac.mo19507t());
        reqDeviceExtModel.setStoreVersion(interfaceC5999ac.mo19513z());
        reqDeviceExtModel.setOaid(interfaceC5999ac.getOAID());
        C6645v c6645v = this.f26911b;
        reqDeviceExtModel.setCoaid(c6645v != null ? c6645v.m24830m() : "");
        C6321jq c6321jqM22460a = C6321jq.m22460a(this.f26912c);
        reqDeviceExtModel.setWxInstall(c6321jqM22460a.m22465b(this.f26912c));
        reqDeviceExtModel.setOpenSDKVersion(c6321jqM22460a.m22464b());
        reqDeviceExtModel.setWxSupportApiVersion(c6321jqM22460a.m22467c());
        return reqDeviceExtModel;
    }
}
