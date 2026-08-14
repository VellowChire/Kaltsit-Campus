package com.bytedance.sdk.openadsdk.mediation.init;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.byazt.p335du.C7565w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 94, 95, 96, 97, 98, 99})
public class MediationConfigUserInfoForSegment implements Serializable {
    public static final String GENDER_FEMALE = "female";
    public static final String GENDER_MALE = "male";
    public static final String GENDER_UNKNOWN = "unknown";

    /* JADX INFO: renamed from: mj */
    private Map<String, String> f52437mj;
    public final String TAG = MediationConstant.TAG;

    /* JADX INFO: renamed from: vf */
    private String f52439vf = "";

    /* JADX INFO: renamed from: a */
    private String f52434a = "";

    /* JADX INFO: renamed from: t */
    private String f52438t = "";

    /* JADX INFO: renamed from: dt */
    private int f52435dt = 0;

    /* JADX INFO: renamed from: i */
    private String f52436i = "";

    /* JADX INFO: renamed from: w */
    private String f52440w = "";

    public void setCustomInfos(Map<String, String> map) {
        this.f52437mj = new HashMap();
        if (map == null || map.size() <= 0) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry != null) {
                if (!checkValid(entry.getKey())) {
                    C7565w.m32355i(MediationConstant.TAG, "流量分组" + entry.getKey() + "字段存在不合法输入");
                } else if (checkValid(entry.getValue())) {
                    this.f52437mj.put(entry.getKey(), entry.getValue());
                } else {
                    C7565w.m32355i(MediationConstant.TAG, "流量分组" + entry.getKey() + "字段的值" + entry.getValue() + "存在不合法输入");
                }
            }
        }
    }

    @Nullable
    public Map<String, String> getCustomInfos() {
        return this.f52437mj;
    }

    @Nullable
    public String getUserId() {
        return this.f52439vf;
    }

    public void setUserId(String str) {
        if (checkValid(str)) {
            this.f52439vf = str;
        } else {
            C7565w.m32355i(MediationConstant.TAG, "流量分组user_id字段存在不合法输入");
        }
    }

    @Nullable
    public String getChannel() {
        return this.f52434a;
    }

    public void setChannel(String str) {
        if (checkValid(str)) {
            this.f52434a = str;
        } else {
            C7565w.m32355i(MediationConstant.TAG, "流量分组channer字段存在不合法输入");
        }
    }

    @Nullable
    public String getSubChannel() {
        return this.f52438t;
    }

    public void setSubChannel(String str) {
        if (checkValid(str)) {
            this.f52438t = str;
        } else {
            C7565w.m32355i(MediationConstant.TAG, "流量分组sub_channer字段存在不合法输入");
        }
    }

    public int getAge() {
        return this.f52435dt;
    }

    public void setAge(int i) {
        this.f52435dt = i;
    }

    @Nullable
    public String getGender() {
        return this.f52436i;
    }

    public void setGender(String str) {
        if (checkValid(str)) {
            this.f52436i = str;
        } else {
            C7565w.m32355i(MediationConstant.TAG, "流量分组gender字段存在不合法输入");
        }
    }

    @Nullable
    public String getUserValueGroup() {
        return this.f52440w;
    }

    public void setUserValueGroup(String str) {
        if (checkValid(str)) {
            this.f52440w = str;
        } else {
            C7565w.m32355i(MediationConstant.TAG, "流量分组user_value_group字段存在不合法输入");
        }
    }

    public boolean equals(Object obj) {
        boolean z;
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            MediationConfigUserInfoForSegment mediationConfigUserInfoForSegment = (MediationConfigUserInfoForSegment) obj;
            boolean z2 = getAge() == mediationConfigUserInfoForSegment.getAge() && TextUtils.equals(getUserValueGroup(), mediationConfigUserInfoForSegment.getUserValueGroup()) && TextUtils.equals(getUserId(), mediationConfigUserInfoForSegment.getUserId()) && TextUtils.equals(getChannel(), mediationConfigUserInfoForSegment.getChannel()) && TextUtils.equals(getSubChannel(), mediationConfigUserInfoForSegment.getSubChannel()) && TextUtils.equals(getGender(), mediationConfigUserInfoForSegment.getGender());
            Map<String, String> customInfos = mediationConfigUserInfoForSegment.getCustomInfos();
            Map<String, String> map = this.f52437mj;
            if (map != null && customInfos != null) {
                if (map.size() == customInfos.size()) {
                    for (String str : this.f52437mj.keySet()) {
                        if (TextUtils.isEmpty(str) || TextUtils.equals(this.f52437mj.get(str), customInfos.get(str))) {
                        }
                    }
                    z = true;
                }
                z = false;
                break;
            }
            if (map != null || customInfos != null) {
                z = false;
                break;
            }
            z = true;
            if (z2 && z) {
                return true;
            }
        }
        return false;
    }

    public static boolean checkValid(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.matches("[A-Za-z0-9-_]{1,100}");
    }
}
