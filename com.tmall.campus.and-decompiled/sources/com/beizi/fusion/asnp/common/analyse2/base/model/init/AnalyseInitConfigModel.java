package com.beizi.fusion.asnp.common.analyse2.base.model.init;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p071l.C3722b;
import com.amap.api.services.district.DistrictSearchQuery;
import com.anythink.core.api.ATAdConst;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.beizi.fusion.AbstractC6008al;
import com.beizi.fusion.AbstractC6530qn;
import com.beizi.fusion.AbstractC6570s8;
import com.beizi.fusion.C5994a7;
import com.beizi.fusion.C6367lg;
import com.beizi.fusion.InterfaceC5999ac;
import com.beizi.fusion.InterfaceC6325k2;
import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.common.analyse2.base.model.Analyse2JsonLog;
import com.beizi.fusion.asnp.common.analyse2.base.model.AnalyseBasicReceiveLog;
import com.beizi.fusion.asnp.common.analyse2.base.model.biz.AnalyseAdCommon;
import com.beizi.fusion.asnp.common.analyse2.base.model.biz.AnalyseAdEventLog;
import com.beizi.fusion.asnp.common.analyse2.base.model.biz.AnalyseSimpleLog;
import com.beizi.fusion.asnp.common.p246v2.crash.ScopeCrashLog;
import com.bykv.p828vk.component.ttvideo.utils.AVErrorInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class AnalyseInitConfigModel extends AnalyseBasicReceiveLog {

    @InterfaceC6439ng(key = "access_key")
    private final String accessKey;

    @InterfaceC6439ng(key = "config_version_md5")
    private String configVersionMd5;

    @InterfaceC6439ng(key = "lastUpdateTime")
    private String lastUpdateTime;

    @InterfaceC6439ng(key = "log_version")
    private final String logVersion;

    @InterfaceC6439ng(key = "app_id")
    private String mAppID;

    @InterfaceC6439ng(key = "custom_id")
    private String mBizID;

    @InterfaceC6439ng(key = "hex_id")
    private String mHex;

    @InterfaceC6439ng(key = "start_id")
    private String mStartID;

    @InterfaceC6439ng(key = "sdk")
    private AnalyseSDKModel sdkModel;

    @InterfaceC6439ng(key = "logStrategy")
    private AnalyseLogStrategyModel strategyModel;

    @InterfaceC6439ng(key = "user")
    private AnalyseUserModel userModel;

    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class Analyse2FinalLog extends Analyse2JsonLog implements InterfaceC6325k2 {

        /* JADX INFO: renamed from: a */
        private String f23133a;

        /* JADX INFO: renamed from: b */
        private String f23134b;

        /* JADX INFO: renamed from: c */
        private String f23135c;

        @InterfaceC6439ng(key = "config_version_md5")
        private String configVersionMd5;

        @InterfaceC6439ng(key = AVErrorInfo.CRASH)
        private List<ScopeCrashLog> crashLogs;

        /* JADX INFO: renamed from: d */
        private String f23136d;

        /* JADX INFO: renamed from: e */
        private String f23137e;

        /* JADX INFO: renamed from: f */
        private String f23138f;

        /* JADX INFO: renamed from: g */
        private String f23139g;

        /* JADX INFO: renamed from: i */
        private String f23140i;

        @InterfaceC6439ng(key = "event_list")
        private List<InterfaceC6325k2.c> initLogs;

        /* JADX INFO: renamed from: j */
        private String[] f23141j;

        @InterfaceC6439ng(key = "lastUpdateTime")
        private String lastUpdateTime;

        @InterfaceC6439ng(key = "app_id")
        private String mAppID;

        @InterfaceC6439ng(key = "app")
        private AnalyseAppInfo mAppInfo;

        @InterfaceC6439ng(key = "custom_id")
        private String mBizID;

        @InterfaceC6439ng(key = "configuration")
        private AnalyseConfigInfo mConfigInfo;

        @InterfaceC6439ng(key = "device")
        private AnalyseDevInfo mDevInfo;

        @InterfaceC6439ng(key = "hex_id")
        private String mHex;

        @InterfaceC6439ng(key = "sdk")
        private AnalyseSDKInfo mSDKInfo;

        @InterfaceC6439ng(key = "start_id")
        private String mStartID;

        @InterfaceC6439ng(key = "user")
        private AnalyseUserInfo mUserInfo;

        @InterfaceC6439ng(key = "session_list")
        private List<InterfaceC6325k2.b> sessionLogs;

        @InterfaceC6439ng(key = "log_version")
        private final String logVersion = "2.0.0";

        @InterfaceC6439ng(key = "access_key")
        private final String accessKey = "sdk";

        public Analyse2FinalLog(AnalyseInitConfigModel analyseInitConfigModel) {
            this.f23133a = "";
            this.f23134b = "";
            this.f23135c = "";
            this.f23136d = "";
            this.f23137e = "";
            this.f23138f = "";
            this.f23139g = "";
            this.f23140i = "";
            this.mStartID = analyseInitConfigModel.mStartID;
            this.mAppID = analyseInitConfigModel.mAppID;
            this.mBizID = analyseInitConfigModel.mBizID;
            this.lastUpdateTime = analyseInitConfigModel.lastUpdateTime;
            this.configVersionMd5 = analyseInitConfigModel.configVersionMd5;
            if (analyseInitConfigModel.strategyModel != null) {
                this.f23133a = analyseInitConfigModel.strategyModel.getVersion();
                this.f23134b = analyseInitConfigModel.strategyModel.getCustomData();
            }
            if (analyseInitConfigModel.userModel != null) {
                this.f23135c = analyseInitConfigModel.userModel.m20047d();
                this.f23136d = analyseInitConfigModel.userModel.m20046c();
                this.f23137e = analyseInitConfigModel.userModel.m20048e();
                this.f23139g = analyseInitConfigModel.userModel.m20044a();
                this.f23140i = analyseInitConfigModel.userModel.m20045b();
            }
            if (analyseInitConfigModel.sdkModel != null) {
                this.f23138f = analyseInitConfigModel.sdkModel.m20043a();
            }
        }

        /* JADX INFO: renamed from: b */
        public void m20037b(Map map) {
            if (this.mSDKInfo == null || map == null || map.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : map.entrySet()) {
                if (entry != null) {
                    arrayList.add(new AnalyseAdapterInfo((String) entry.getKey(), (String) entry.getValue()));
                }
            }
            this.mSDKInfo.m20040d(arrayList);
        }

        @Override // com.beizi.fusion.InterfaceC6325k2
        /* JADX INFO: renamed from: c */
        public void mo20038c(List list) {
            if (list == null || list.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AnalyseSimpleLog analyseSimpleLog = (AnalyseSimpleLog) it.next();
                if (analyseSimpleLog != null) {
                    arrayList.add(analyseSimpleLog.mo20002a());
                }
            }
            this.initLogs = arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m20031a(Context context) {
            if (TextUtils.isEmpty(this.mHex)) {
                this.mHex = AbstractC6530qn.m24023a(this.mStartID) + "";
            }
            if (this.mConfigInfo == null) {
                this.mConfigInfo = new AnalyseConfigInfo(this.f23133a, this.f23134b);
            }
            if (this.mUserInfo == null) {
                this.mUserInfo = new AnalyseUserInfo(this.f23135c, this.f23136d, this.f23137e);
            }
            if (this.mAppInfo == null) {
                this.mAppInfo = new AnalyseAppInfo(context);
            }
            if (this.mSDKInfo == null) {
                this.mSDKInfo = new AnalyseSDKInfo(this.f23138f);
            }
            if (this.mDevInfo == null) {
                this.mDevInfo = new AnalyseDevInfo((InterfaceC5999ac) C5994a7.m19471a().m25701b(context), this.f23139g, this.f23140i);
            }
        }

        @Override // com.beizi.fusion.InterfaceC6325k2
        /* JADX INFO: renamed from: a */
        public void mo20033a(List list) {
            this.mBizID = AVErrorInfo.CRASH;
            this.crashLogs = list;
        }

        @Override // com.beizi.fusion.InterfaceC6325k2
        /* JADX INFO: renamed from: a */
        public void mo20034a(Map map) {
            if (map == null || map.isEmpty()) {
                return;
            }
            Collection collectionValues = map.values();
            if (collectionValues.isEmpty()) {
                return;
            }
            this.sessionLogs = new ArrayList(collectionValues.size());
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                InterfaceC6325k2.b bVarM20030a = m20030a((LinkedList) it.next());
                if (bVarM20030a != null) {
                    this.sessionLogs.add(bVarM20030a);
                }
            }
        }

        @Override // com.beizi.fusion.InterfaceC6325k2
        /* JADX INFO: renamed from: a */
        public void mo20035a(String[] strArr) {
            if (strArr == null || strArr.length <= 0) {
                return;
            }
            this.f23141j = (String[]) Arrays.copyOf(strArr, strArr.length);
        }

        @Override // com.beizi.fusion.InterfaceC6325k2
        /* JADX INFO: renamed from: a */
        public byte[] mo20036a() {
            String[] strArr;
            C6367lg analyseGsonObject = getAnalyseGsonObject();
            if (analyseGsonObject != null && (strArr = this.f23141j) != null) {
                for (String str : strArr) {
                    if (!TextUtils.isEmpty(str)) {
                        analyseGsonObject.m22755a(str);
                    }
                }
            }
            return AbstractC6570s8.m24470a(getAnalyseGsonObject());
        }

        /* JADX INFO: renamed from: a */
        private InterfaceC6325k2.b m20030a(LinkedList linkedList) {
            AnalyseAdEventLog analyseAdEventLog;
            AnalyseAdCommon analyseAdCommonM20003b;
            if (linkedList == null || linkedList.isEmpty() || (analyseAdEventLog = (AnalyseAdEventLog) linkedList.get(0)) == null || (analyseAdCommonM20003b = analyseAdEventLog.m20003b()) == null) {
                return null;
            }
            InterfaceC6325k2.b bVarM19999a = analyseAdCommonM20003b.m19999a();
            bVarM19999a.mo20001b(linkedList);
            return bVarM19999a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static final class AnalyseAdapterInfo extends Analyse2JsonLog {

        @InterfaceC6439ng(key = "adapter")
        private String name;

        @InterfaceC6439ng(key = "version")
        private String version;

        private AnalyseAdapterInfo(String str, String str2) {
            this.name = str;
            this.version = str2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static final class AnalyseAppInfo extends Analyse2JsonLog {

        @InterfaceC6439ng(key = "app_name")
        private String appName;

        @InterfaceC6439ng(key = "app_version")
        private String appVersion;

        @InterfaceC6439ng(key = "bundle_id")
        private String bundleID;

        @InterfaceC6439ng(key = "install_time")
        private String installTime;

        @InterfaceC6439ng(key = "update_time")
        private String updateTime;

        private AnalyseAppInfo(Context context) {
            this.appName = AbstractC6008al.m19540c(context);
            this.appVersion = AbstractC6008al.m19542d(context);
            this.bundleID = context.getPackageName();
            this.installTime = AbstractC6008al.m19536a(context) + "";
            this.updateTime = AbstractC6008al.m19538b(context) + "";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static final class AnalyseConfigInfo extends Analyse2JsonLog {

        @InterfaceC6439ng(key = "custom_data")
        private String mCustomData;

        @InterfaceC6439ng(key = "version")
        private String mVersionMD5;

        private AnalyseConfigInfo(String str, String str2) {
            this.mVersionMD5 = str;
            this.mCustomData = str2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class AnalyseDevInfo extends Analyse2JsonLog {

        @InterfaceC6439ng(key = "brand")
        private String brand;

        @InterfaceC6439ng(key = "carrier")
        private String carrier;

        @InterfaceC6439ng(key = "connection_type")
        private String connectType;

        @InterfaceC6439ng(key = DistrictSearchQuery.KEYWORDS_COUNTRY)
        private String country;

        @InterfaceC6439ng(key = "device_name")
        private String deviceName;

        @InterfaceC6439ng(key = "device_type")
        private String deviceType;

        @InterfaceC6439ng(key = "hard_disk_size")
        private String diskSize;

        @InterfaceC6439ng(key = "file_mark")
        private String fileMark;

        /* JADX INFO: renamed from: h */
        @InterfaceC6439ng(key = IAdInterListener.AdReqParam.HEIGHT)
        private String f23142h;

        @InterfaceC6439ng(key = "lang")
        private String language;

        @InterfaceC6439ng(key = "make")
        private String make;

        @InterfaceC6439ng(key = "physical_memory")
        private String memory;

        @InterfaceC6439ng(key = "model")
        private String model;

        @InterfaceC6439ng(key = "oaid")
        private String oaid;

        /* JADX INFO: renamed from: os */
        @InterfaceC6439ng(key = "os")
        private String f23143os;

        @InterfaceC6439ng(key = "osv")
        private String osv;

        @InterfaceC6439ng(key = "said")
        private String said;

        @InterfaceC6439ng(key = "zone")
        private String timezone;

        /* JADX INFO: renamed from: ua */
        @InterfaceC6439ng(key = C3722b.f5206b)
        private String f23144ua;

        @InterfaceC6439ng(key = "update_mark")
        private String updateMark;

        /* JADX INFO: renamed from: w */
        @InterfaceC6439ng(key = "w")
        private String f23145w;

        private AnalyseDevInfo(InterfaceC5999ac interfaceC5999ac, String str, String str2) {
            this.deviceName = interfaceC5999ac.mo19489b();
            this.deviceType = interfaceC5999ac.mo19512y() + "";
            this.said = str2;
            this.f23143os = interfaceC5999ac.mo19481B() + "";
            this.country = interfaceC5999ac.mo19506s();
            this.timezone = interfaceC5999ac.mo19485F();
            this.language = interfaceC5999ac.mo19483D();
            this.connectType = interfaceC5999ac.mo19486a() + "";
            this.carrier = interfaceC5999ac.mo19504q();
            this.osv = interfaceC5999ac.mo19497j();
            this.oaid = str;
            this.model = interfaceC5999ac.mo19494g();
            this.f23145w = interfaceC5999ac.mo19482C() + "";
            this.f23142h = interfaceC5999ac.mo19508u() + "";
            this.make = interfaceC5999ac.mo19492e();
            this.brand = interfaceC5999ac.mo19495h();
            this.updateMark = interfaceC5999ac.mo19480A();
            this.fileMark = interfaceC5999ac.mo19505r();
            this.diskSize = interfaceC5999ac.mo19499l();
            this.f23144ua = interfaceC5999ac.mo19491d();
            this.memory = interfaceC5999ac.mo19501n();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static final class AnalyseSDKInfo extends Analyse2JsonLog {

        @InterfaceC6439ng(key = "adapter")
        private List<AnalyseAdapterInfo> adapters;

        @InterfaceC6439ng(key = "version")
        private String mVersion;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public void m20040d(List list) {
            this.adapters = list;
        }

        private AnalyseSDKInfo(String str) {
            this.mVersion = str;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static final class AnalyseUserInfo extends Analyse2JsonLog {

        @InterfaceC6439ng(key = ATAdConst.KEY.USER_CUSTOM_DATA)
        private String customData;

        @InterfaceC6439ng(key = "lmt")
        private String lmt;

        @InterfaceC6439ng(key = "user_id")
        private String userID;

        private AnalyseUserInfo(String str, String str2, String str3) {
            this.userID = str;
            this.customData = str2;
            this.lmt = str3;
        }
    }

    public AnalyseInitConfigModel(JSONObject jSONObject) {
        super(jSONObject);
        this.logVersion = "2.0.0";
        this.accessKey = "sdk";
    }

    /* JADX INFO: renamed from: a */
    public String m20028a() {
        return this.mStartID;
    }

    /* JADX INFO: renamed from: b */
    public AnalyseLogStrategyModel m20029b() {
        return this.strategyModel;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC6325k2 m20027a(Context context, Map map) {
        Analyse2FinalLog analyse2FinalLog;
        synchronized (this) {
            analyse2FinalLog = new Analyse2FinalLog(this);
            analyse2FinalLog.m20031a(context);
            analyse2FinalLog.m20037b(map);
        }
        return analyse2FinalLog;
    }
}
