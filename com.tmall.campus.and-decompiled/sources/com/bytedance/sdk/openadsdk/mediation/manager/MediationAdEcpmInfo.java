package com.bytedance.sdk.openadsdk.mediation.manager;

import com.byazt.p675tg.InterfaceC10114vf;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 94, 95, 96, 97, 485, 486})
public class MediationAdEcpmInfo {

    /* JADX INFO: renamed from: a */
    private String f52441a;

    /* JADX INFO: renamed from: cz */
    private Map<String, String> f52442cz;

    /* JADX INFO: renamed from: dt */
    private String f52443dt;

    /* JADX INFO: renamed from: fo */
    private String f52444fo;

    /* JADX INFO: renamed from: g */
    private String f52445g;

    /* JADX INFO: renamed from: h */
    private String f52446h;

    /* JADX INFO: renamed from: i */
    private String f52447i;

    /* JADX INFO: renamed from: ju */
    private String f52448ju;

    /* JADX INFO: renamed from: l */
    private String f52449l;

    /* JADX INFO: renamed from: lg */
    private String f52450lg;

    /* JADX INFO: renamed from: mj */
    private String f52451mj;

    /* JADX INFO: renamed from: qa */
    private String f52452qa;

    /* JADX INFO: renamed from: t */
    private String f52453t;

    /* JADX INFO: renamed from: vf */
    private String f52454vf;

    /* JADX INFO: renamed from: w */
    private int f52455w;

    /* JADX INFO: renamed from: y */
    private String f52456y;

    /* JADX INFO: renamed from: z */
    private String f52457z;

    public MediationAdEcpmInfo() {
        this.f52442cz = new HashMap();
    }

    public MediationAdEcpmInfo(String str, String str2, String str3, String str4, String str5, int i, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, Map<String, String> map, String str15) {
        HashMap map2 = new HashMap();
        this.f52442cz = map2;
        this.f52454vf = str;
        this.f52441a = str2;
        this.f52453t = str3;
        this.f52443dt = str4;
        this.f52447i = str5;
        this.f52455w = i;
        this.f52451mj = str6;
        this.f52456y = str7;
        this.f52445g = str8;
        this.f52444fo = str9;
        this.f52457z = str10;
        this.f52449l = str11;
        this.f52448ju = str12;
        this.f52446h = str13;
        this.f52450lg = str14;
        this.f52452qa = str15;
        if (map != null) {
            this.f52442cz = map;
        } else {
            map2.clear();
        }
    }

    public Map<String, String> getCustomData() {
        return this.f52442cz;
    }

    public String getSdkName() {
        return this.f52454vf;
    }

    public String getCustomSdkName() {
        return this.f52441a;
    }

    public String getSlotId() {
        return this.f52453t;
    }

    public String getLevelTag() {
        return this.f52443dt;
    }

    public String getEcpm() {
        return this.f52447i;
    }

    public int getReqBiddingType() {
        return this.f52455w;
    }

    public String getErrorMsg() {
        return this.f52451mj;
    }

    public String getRequestId() {
        return this.f52456y;
    }

    public String getRitType() {
        return this.f52445g;
    }

    public String getSegmentId() {
        return this.f52457z;
    }

    public String getChannel() {
        return this.f52449l;
    }

    public String getSubChannel() {
        return this.f52448ju;
    }

    public String getAbTestId() {
        return this.f52446h;
    }

    public String getScenarioId() {
        return this.f52450lg;
    }

    public String getSubRitType() {
        return this.f52444fo;
    }

    public String getDiscount() {
        return this.f52452qa;
    }
}
