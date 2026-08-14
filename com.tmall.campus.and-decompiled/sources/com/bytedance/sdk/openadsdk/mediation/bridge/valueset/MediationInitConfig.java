package com.bytedance.sdk.openadsdk.mediation.bridge.valueset;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p335du.C7565w;
import com.byazt.p394gp.C8035a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.mediation.bridge.IMediationLocation;
import com.bytedance.sdk.openadsdk.mediation.custom.MediationCustomInitConfig;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 94, 95, 96, 97, 309, 1488, 1980})
public class MediationInitConfig {

    /* JADX INFO: renamed from: vf */
    private static String f52387vf = "MEDIATION_LOG";

    /* JADX INFO: renamed from: a */
    private ValueSet f52388a;

    /* JADX INFO: renamed from: dt */
    private ValueSet f52389dt;

    /* JADX INFO: renamed from: t */
    private ValueSet f52390t;

    private MediationInitConfig(ValueSet valueSet) {
        this.f52388a = valueSet;
        if (valueSet != null) {
            this.f52389dt = C7714t.m33660vf((SparseArray<Object>) valueSet.objectValue(8457, SparseArray.class)).m33661a();
            this.f52390t = C7714t.m33660vf((SparseArray<Object>) this.f52388a.objectValue(8475, SparseArray.class)).m33661a();
        }
        m55661vf();
    }

    /* JADX INFO: renamed from: vf */
    private void m55661vf() {
        m55660t();
        m55658dt();
        m55657a();
    }

    /* JADX INFO: renamed from: a */
    private void m55657a() {
        C7565w.m32357t(f52387vf, "---------  sdk 聚合信息 start ----");
        C7565w.m32357t(f52387vf, "getHttps：" + getHttps());
        C7565w.m32357t(f52387vf, "getWxAppId：" + getWxAppId());
        C7565w.m32357t(f52387vf, "getPublisherDid：" + getPublisherDid());
        C7565w.m32357t(f52387vf, "isOpenAdnTest：" + isOpenAdnTest());
        C7565w.m32357t(f52387vf, "getMediationConfigUserInfoForSegment：" + getMediationConfigUserInfoForSegment());
        C7565w.m32357t(f52387vf, "getLocalExtra：" + getLocalExtra());
        C7565w.m32357t(f52387vf, "getCustomLocalConfig：" + getCustomLocalConfig());
        C7565w.m32357t(f52387vf, "getOpensdkVer：" + getOpensdkVer());
        C7565w.m32357t(f52387vf, "isWxInstalled：" + isWxInstalled());
        C7565w.m32357t(f52387vf, "isSupportH265：" + isSupportH265());
        C7565w.m32357t(f52387vf, "isSupportSplashZoomout：" + isSupportSplashZoomout());
        C7565w.m32357t(f52387vf, "---------  sdk 聚合信息 end ----");
    }

    /* JADX INFO: renamed from: t */
    private void m55660t() {
        C7565w.m32357t(f52387vf, "---------  sdk 初始化信息 start ----");
        C7565w.m32357t(f52387vf, "isDebug：" + isDebug());
        C7565w.m32357t(f52387vf, "getClassName：" + getClassName());
        C7565w.m32357t(f52387vf, "getAppId：" + getAppId());
        C7565w.m32357t(f52387vf, "getAppName：" + getAppName());
        C7565w.m32357t(f52387vf, "getADNName：" + getADNName());
        C7565w.m32357t(f52387vf, "getAppKey：" + getAppKey());
        C7565w.m32357t(f52387vf, "getInitCallback：" + getInitCallback());
        C7565w.m32357t(f52387vf, "getAgeGroup：" + getAgeGroup());
        C7565w.m32357t(f52387vf, "isCustom：" + isCustom());
        C7565w.m32357t(f52387vf, "getCustomInitConfig：" + getCustomInitConfig());
        C7565w.m32357t(f52387vf, "getCustomInitMap：" + getCustomInitMap());
        C7565w.m32357t(f52387vf, "getCustomGMConfiguration：" + getCustomGMConfiguration());
        C7565w.m32357t(f52387vf, "getKsAdapterVersion：" + getKsAdapterVersion());
        C7565w.m32357t(f52387vf, "getGromoreVersion：" + getGromoreVersion());
        C7565w.m32357t(f52387vf, "getAdmobAdapterVersion：" + getAdmobAdapterVersion());
        C7565w.m32357t(f52387vf, "getBaiduAdapterVersion：" + getBaiduAdapterVersion());
        C7565w.m32357t(f52387vf, "getGdtAdapterVersion：" + getGdtAdapterVersion());
        C7565w.m32357t(f52387vf, "getKlevinAdapterVersion：" + getKlevinAdapterVersion());
        C7565w.m32357t(f52387vf, "getMintegralAdapterVersion：" + getMintegralAdapterVersion());
        C7565w.m32357t(f52387vf, "getSigmobAdapterVersion：" + getSigmobAdapterVersion());
        C7565w.m32357t(f52387vf, "getUnityAdapterVersion：" + getUnityAdapterVersion());
        C7565w.m32357t(f52387vf, "getMap：" + getInitAdnMap());
        C7565w.m32357t(f52387vf, "---------  sdk 初始化信息 end ----");
    }

    /* JADX INFO: renamed from: dt */
    private void m55658dt() {
        C7565w.m32357t(f52387vf, "---------  sdk 隐私设置 start ----");
        C7565w.m32357t(f52387vf, "isCanUseLocation：" + isCanUseLocation());
        IMediationLocation location = getLocation();
        if (location != null) {
            C7565w.m32357t(f52387vf, "getLocation getLatitude：" + location.getLatitude());
            C7565w.m32357t(f52387vf, "getLocation getLongitude：" + location.getLongitude());
        } else {
            C7565w.m32357t(f52387vf, "getLocation is null");
        }
        C7565w.m32357t(f52387vf, "appList：" + appList());
        C7565w.m32357t(f52387vf, "isCanUsePhoneState：" + isCanUsePhoneState());
        C7565w.m32357t(f52387vf, "isLimitPersonalAds：" + isLimitPersonalAds());
        C7565w.m32357t(f52387vf, "getDevImei：" + getDevImei());
        C7565w.m32357t(f52387vf, "isCanUseWifiState：" + isCanUseWifiState());
        C7565w.m32357t(f52387vf, "getMacAddress：" + getMacAddress());
        C7565w.m32357t(f52387vf, "isCanUseWriteExternal：" + isCanUseWriteExternal());
        C7565w.m32357t(f52387vf, "isCanUseAndroidId：" + isCanUseAndroidId());
        C7565w.m32357t(f52387vf, "getAndroidId：" + getAndroidId());
        C7565w.m32357t(f52387vf, "isCanUseMessage：" + isCanUseMessage());
        List<String> appList = getAppList();
        C7565w.m32357t(f52387vf, "getAppList：".concat(String.valueOf(appList)));
        if (appList != null) {
            Iterator<String> it = appList.iterator();
            while (it.hasNext()) {
                C7565w.m32357t(f52387vf, "getAppList item: ".concat(String.valueOf(it.next())));
            }
        }
        List<String> devImeis = getDevImeis();
        C7565w.m32357t(f52387vf, "getDevImeis：".concat(String.valueOf(devImeis)));
        if (devImeis != null) {
            Iterator<String> it2 = devImeis.iterator();
            while (it2.hasNext()) {
                C7565w.m32357t(f52387vf, "getDevImeis item: ".concat(String.valueOf(it2.next())));
            }
        }
        C7565w.m32357t(f52387vf, "getDevOaid：" + getDevOaid());
        C7565w.m32357t(f52387vf, "isCanUseOaid：" + isCanUseOaid());
        C7565w.m32357t(f52387vf, "isCanUseMacAddress：" + isCanUseMacAddress());
        C7565w.m32357t(f52387vf, "isProgrammaticRecommend：" + isProgrammaticRecommend());
        C7565w.m32357t(f52387vf, "isCanUsePermissionRecordAudio：" + isCanUsePermissionRecordAudio());
        C7565w.m32357t(f52387vf, "---------  sdk 隐私设置 end ----");
    }

    public static MediationInitConfig create(ValueSet valueSet) {
        return new MediationInitConfig(valueSet);
    }

    public void setMediationCustomControllerValueSet(ValueSet valueSet) {
        this.f52390t = valueSet;
        m55658dt();
    }

    public ValueSet getValueSet() {
        return this.f52388a;
    }

    /* JADX INFO: renamed from: i */
    private boolean m55659i() {
        ValueSet valueSet = this.f52388a;
        return (valueSet == null || valueSet.isEmpty()) ? false : true;
    }

    public String getClassName() {
        return m55659i() ? this.f52388a.stringValue(AVMDLDataLoader.KeyIsLiveMobileUploadAllow) : "";
    }

    public String getAppId() {
        if (m55659i()) {
            return this.f52388a.stringValue(3);
        }
        return null;
    }

    public String getAppName() {
        return m55659i() ? this.f52388a.stringValue(8) : "";
    }

    public String getADNName() {
        return m55659i() ? this.f52388a.stringValue(8003) : "";
    }

    public String getAppKey() {
        return m55659i() ? this.f52388a.stringValue(AVMDLDataLoader.KeyIsLiveWatchDurationThreshold) : "";
    }

    public Function getInitCallback() {
        if (m55659i()) {
            return C8035a.covertToFunction(this.f52388a.objectValue(JosStatusCodes.RNT_CODE_NETWORK_ERROR, Object.class));
        }
        return null;
    }

    public boolean isLimitPersonalAds() {
        Function<SparseArray<Object>, Object> functionCovertToFunction;
        ValueSet valueSet = this.f52390t;
        if (valueSet == null || (functionCovertToFunction = C8035a.covertToFunction(valueSet.objectValue(8311, Object.class))) == null) {
            return false;
        }
        Object obj = functionCovertToFunction instanceof Supplier ? ((Supplier) functionCovertToFunction).get() : null;
        if (obj instanceof SparseArray) {
            return ((Boolean) MediationValueUtil.objectValue(((SparseArray) obj).get(8027), Boolean.class, Boolean.FALSE)).booleanValue();
        }
        return false;
    }

    public boolean isCanUsePhoneState() {
        ValueSet valueSet = this.f52390t;
        if (valueSet != null) {
            return valueSet.booleanValue(8023);
        }
        return true;
    }

    public boolean isCanUseLocation() {
        ValueSet valueSet = this.f52390t;
        if (valueSet != null) {
            return valueSet.booleanValue(8024);
        }
        return true;
    }

    public boolean isCanUseWriteExternal() {
        ValueSet valueSet = this.f52390t;
        if (valueSet != null) {
            return valueSet.booleanValue(8025);
        }
        return true;
    }

    public boolean appList() {
        ValueSet valueSet = this.f52390t;
        if (valueSet != null) {
            return valueSet.booleanValue(8026);
        }
        return true;
    }

    public boolean isCanUseMacAddress() {
        return isCanUseWifiState();
    }

    public boolean isCanUseAndroidId() {
        ValueSet valueSet = this.f52390t;
        if (valueSet != null) {
            return valueSet.booleanValue(8479);
        }
        return true;
    }

    public boolean isProgrammaticRecommend() {
        Function<SparseArray<Object>, Object> functionCovertToFunction;
        ValueSet valueSet = this.f52390t;
        if (valueSet == null || (functionCovertToFunction = C8035a.covertToFunction(valueSet.objectValue(8311, Object.class))) == null) {
            return true;
        }
        Object obj = functionCovertToFunction instanceof Supplier ? ((Supplier) functionCovertToFunction).get() : null;
        if (obj instanceof SparseArray) {
            return ((Boolean) MediationValueUtil.objectValue(((SparseArray) obj).get(8028), Boolean.class, Boolean.FALSE)).booleanValue();
        }
        return true;
    }

    public IMediationLocation getLocation() {
        Function<SparseArray<Object>, Object> functionCovertToFunction;
        ValueSet valueSet = this.f52390t;
        if (valueSet != null && (functionCovertToFunction = C8035a.covertToFunction(valueSet.objectValue(8312, Object.class))) != null) {
            Object obj = functionCovertToFunction instanceof Supplier ? ((Supplier) functionCovertToFunction).get() : null;
            if (obj instanceof SparseArray) {
                SparseArray sparseArray = (SparseArray) obj;
                final double dDoubleValue = ((Double) MediationValueUtil.objectValue(sparseArray.get(8481), Double.class, Double.valueOf(0.0d))).doubleValue();
                final double dDoubleValue2 = ((Double) MediationValueUtil.objectValue(sparseArray.get(8482), Double.class, Double.valueOf(0.0d))).doubleValue();
                return new IMediationLocation() { // from class: com.bytedance.sdk.openadsdk.mediation.bridge.valueset.MediationInitConfig.1
                    @Override // com.bytedance.sdk.openadsdk.mediation.bridge.IMediationLocation
                    public double getLatitude() {
                        return dDoubleValue;
                    }

                    @Override // com.bytedance.sdk.openadsdk.mediation.bridge.IMediationLocation
                    public double getLongitude() {
                        return dDoubleValue2;
                    }
                };
            }
        }
        return null;
    }

    public String getDevImei() {
        ValueSet valueSet = this.f52390t;
        if (valueSet != null) {
            return valueSet.stringValue(8484);
        }
        return "";
    }

    public List<String> getDevImeis() {
        Function<SparseArray<Object>, Object> functionCovertToFunction;
        ValueSet valueSet = this.f52390t;
        if (valueSet != null && (functionCovertToFunction = C8035a.covertToFunction(valueSet.objectValue(8311, Object.class))) != null) {
            Object obj = functionCovertToFunction instanceof Supplier ? ((Supplier) functionCovertToFunction).get() : null;
            if (obj instanceof SparseArray) {
                return (List) MediationValueUtil.objectValue(((SparseArray) obj).get(8477), List.class, null);
            }
        }
        return new LinkedList();
    }

    public String getAndroidId() {
        ValueSet valueSet = this.f52390t;
        if (valueSet != null) {
            return valueSet.stringValue(8485);
        }
        return "";
    }

    public boolean isCanUseOaid() {
        Function<SparseArray<Object>, Object> functionCovertToFunction;
        ValueSet valueSet = this.f52390t;
        if (valueSet == null || (functionCovertToFunction = C8035a.covertToFunction(valueSet.objectValue(8311, Object.class))) == null) {
            return true;
        }
        Object obj = functionCovertToFunction instanceof Supplier ? ((Supplier) functionCovertToFunction).get() : null;
        if (obj instanceof SparseArray) {
            return ((Boolean) MediationValueUtil.objectValue(((SparseArray) obj).get(8478), Boolean.class, Boolean.FALSE)).booleanValue();
        }
        return true;
    }

    public String getDevOaid() {
        ValueSet valueSet = this.f52390t;
        if (valueSet != null) {
            return valueSet.stringValue(8486);
        }
        return "";
    }

    public String getMacAddress() {
        ValueSet valueSet = this.f52390t;
        if (valueSet != null) {
            return valueSet.stringValue(8487);
        }
        return "";
    }

    public boolean isCanUseWifiState() {
        ValueSet valueSet = this.f52390t;
        if (valueSet != null) {
            return valueSet.booleanValue(8480);
        }
        return true;
    }

    public boolean isCanUsePermissionRecordAudio() {
        ValueSet valueSet = this.f52390t;
        if (valueSet != null) {
            return valueSet.booleanValue(8549);
        }
        return true;
    }

    public List<String> getAppList() {
        Function<SparseArray<Object>, Object> functionCovertToFunction;
        ValueSet valueSet = this.f52390t;
        if (valueSet != null && (functionCovertToFunction = C8035a.covertToFunction(valueSet.objectValue(8311, Object.class))) != null) {
            Object obj = functionCovertToFunction instanceof Supplier ? ((Supplier) functionCovertToFunction).get() : null;
            if (obj instanceof SparseArray) {
                return (List) MediationValueUtil.objectValue(((SparseArray) obj).get(8476), List.class, null);
            }
        }
        return new LinkedList();
    }

    public Map<String, Object> userPrivacyConfig() {
        ValueSet valueSet = this.f52390t;
        if (valueSet != null) {
            return (Map) valueSet.objectValue(8554, Map.class);
        }
        return null;
    }

    public boolean isCanUseMessage() {
        ValueSet valueSet = this.f52390t;
        if (valueSet != null) {
            return valueSet.booleanValue(8562);
        }
        return true;
    }

    public int getAgeGroup() {
        if (m55659i()) {
            return this.f52388a.intValue(7);
        }
        return 0;
    }

    public boolean isCustom() {
        if (m55659i()) {
            return this.f52388a.booleanValue(8098);
        }
        return false;
    }

    public MediationCustomInitConfig getCustomInitConfig() {
        if (m55659i()) {
            return (MediationCustomInitConfig) this.f52388a.objectValue(8099, MediationCustomInitConfig.class);
        }
        return null;
    }

    public ValueSet getCustomInitConfigValueSet() {
        if (m55659i()) {
            return C7714t.m33660vf((SparseArray<Object>) this.f52388a.objectValue(8545, SparseArray.class)).m33661a();
        }
        return null;
    }

    public Map getCustomInitMap() {
        if (m55659i()) {
            return (Map) this.f52388a.objectValue(8400, Map.class);
        }
        return null;
    }

    public Function getCustomGMConfiguration() {
        if (m55659i()) {
            return C8035a.covertToFunction(this.f52388a.objectValue(8401, Object.class));
        }
        return null;
    }

    public boolean isDebug() {
        ValueSet valueSet = this.f52388a;
        if (valueSet != null) {
            return valueSet.booleanValue(1);
        }
        return false;
    }

    public String getKsAdapterVersion() {
        ValueSet valueSet = this.f52388a;
        if (valueSet != null) {
            return valueSet.stringValue(8410);
        }
        return "";
    }

    public String getGromoreVersion() {
        ValueSet valueSet = this.f52388a;
        if (valueSet != null) {
            return valueSet.stringValue(8411);
        }
        return "";
    }

    public String getAdmobAdapterVersion() {
        ValueSet valueSet = this.f52388a;
        if (valueSet != null) {
            return valueSet.stringValue(8412);
        }
        return "";
    }

    public String getBaiduAdapterVersion() {
        ValueSet valueSet = this.f52388a;
        if (valueSet != null) {
            return valueSet.stringValue(8413);
        }
        return "";
    }

    public String getGdtAdapterVersion() {
        ValueSet valueSet = this.f52388a;
        if (valueSet != null) {
            return valueSet.stringValue(8414);
        }
        return "";
    }

    public String getKlevinAdapterVersion() {
        ValueSet valueSet = this.f52388a;
        if (valueSet != null) {
            return valueSet.stringValue(8415);
        }
        return "";
    }

    public String getMintegralAdapterVersion() {
        ValueSet valueSet = this.f52388a;
        if (valueSet != null) {
            return valueSet.stringValue(8416);
        }
        return "";
    }

    public String getSigmobAdapterVersion() {
        ValueSet valueSet = this.f52388a;
        if (valueSet != null) {
            return valueSet.stringValue(8417);
        }
        return "";
    }

    public String getUnityAdapterVersion() {
        ValueSet valueSet = this.f52388a;
        if (valueSet != null) {
            return valueSet.stringValue(8418);
        }
        return "";
    }

    public Map getInitAdnMap() {
        ValueSet valueSet = this.f52388a;
        if (valueSet != null) {
            return (Map) valueSet.objectValue(8425, Map.class);
        }
        return new HashMap();
    }

    public boolean getHttps() {
        ValueSet valueSet = this.f52389dt;
        if (valueSet != null) {
            return valueSet.booleanValue(8458);
        }
        return false;
    }

    public String getWxAppId() {
        ValueSet valueSet = this.f52389dt;
        if (valueSet != null) {
            return valueSet.stringValue(8459);
        }
        return "";
    }

    public String getPublisherDid() {
        ValueSet valueSet = this.f52389dt;
        if (valueSet != null) {
            return valueSet.stringValue(8460);
        }
        return "";
    }

    public boolean isOpenAdnTest() {
        ValueSet valueSet = this.f52389dt;
        if (valueSet != null) {
            return valueSet.booleanValue(8461);
        }
        return false;
    }

    public Function getMediationConfigUserInfoForSegment() {
        ValueSet valueSet = this.f52389dt;
        if (valueSet != null) {
            return C8035a.covertToFunction(valueSet.objectValue(8310, Object.class));
        }
        return null;
    }

    public Map getLocalExtra() {
        ValueSet valueSet = this.f52389dt;
        if (valueSet != null) {
            return (Map) valueSet.objectValue(8462, Map.class);
        }
        return new HashMap();
    }

    public JSONObject getCustomLocalConfig() {
        ValueSet valueSet = this.f52389dt;
        if (valueSet != null) {
            return (JSONObject) valueSet.objectValue(8463, JSONObject.class);
        }
        return null;
    }

    public String getOpensdkVer() {
        ValueSet valueSet = this.f52389dt;
        if (valueSet != null) {
            return valueSet.stringValue(8464);
        }
        return "";
    }

    public boolean isWxInstalled() {
        ValueSet valueSet = this.f52389dt;
        if (valueSet != null) {
            return valueSet.booleanValue(8465);
        }
        return false;
    }

    public boolean isSupportH265() {
        ValueSet valueSet = this.f52389dt;
        if (valueSet != null) {
            return valueSet.booleanValue(8466);
        }
        return false;
    }

    public boolean isSupportSplashZoomout() {
        ValueSet valueSet = this.f52389dt;
        if (valueSet != null) {
            return valueSet.booleanValue(8467);
        }
        return false;
    }

    public String getAdapterManagerClassName() {
        ValueSet valueSet = this.f52388a;
        if (valueSet != null) {
            return valueSet.stringValue(8560);
        }
        return null;
    }
}
