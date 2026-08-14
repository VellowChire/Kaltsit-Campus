package com.anythink.core.common.p183r;

import android.text.TextUtils;
import com.anythink.core.common.p157m.C4902f;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.r.g */
/* JADX INFO: loaded from: classes2.dex */
public class C5084g {

    /* JADX INFO: renamed from: a */
    public static final String f16817a = "g";

    /* JADX INFO: renamed from: b */
    private boolean f16818b;

    /* JADX INFO: renamed from: c */
    private long f16819c;

    /* JADX INFO: renamed from: d */
    private int f16820d;

    /* JADX INFO: renamed from: e */
    private long f16821e;

    /* JADX INFO: renamed from: f */
    private int f16822f;

    /* JADX INFO: renamed from: g */
    private long f16823g;

    /* JADX INFO: renamed from: h */
    private int f16824h;

    /* JADX INFO: renamed from: i */
    private long f16825i;

    /* JADX INFO: renamed from: j */
    private Integer[] f16826j;

    /* JADX INFO: renamed from: k */
    private final List<C5085h> f16827k = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: l */
    private final Map<String, C5085h> f16828l = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    private static int m13402a(int i) {
        switch (i) {
            case 1:
                return 10;
            case 2:
                return 12;
            case 3:
                return 6;
            case 4:
                return 11;
            case 5:
                return 15;
            case 6:
                return 16;
            default:
                return 17;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C5084g m13403a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            C5084g c5084g = new C5084g();
            c5084g.f16819c = jSONObject.optLong("pre_load_time", 30000L);
            c5084g.f16820d = jSONObject.optInt("pre_load_num", 1);
            c5084g.f16821e = jSONObject.optLong("pre_load_timeout", 30000L);
            c5084g.f16822f = jSONObject.optInt("pre_load_mode", 1);
            c5084g.f16823g = jSONObject.optLong("shared_delay_time_in_wf", 2000L);
            c5084g.f16825i = jSONObject.optLong("shared_retry_time_in_loadfailed", 15000L);
            c5084g.f16824h = jSONObject.optInt("shared_retry_count_in_loadfailed", 6);
            c5084g.f16826j = m13404b(jSONObject);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("formats");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    try {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject != null) {
                            C5085h c5085h = new C5085h();
                            c5085h.f16829a = jSONObjectOptJSONObject.optInt("format");
                            c5085h.f16830b = jSONObjectOptJSONObject.optString(C4902f.f15217bn, "");
                            c5085h.f16831c = jSONObjectOptJSONObject.optInt("req_pacing");
                            c5085h.f16832d = jSONObjectOptJSONObject.optInt("ad_cache", 1);
                            c5085h.f16833e = jSONObjectOptJSONObject.optDouble("ad_ecpm", -1.0d);
                            c5085h.f16838j = c5084g;
                            if (!jSONObjectOptJSONObject.isNull("pre_load_mode_n")) {
                                c5085h.f16839k = m13405c(jSONObjectOptJSONObject);
                            }
                            c5084g.f16827k.add(c5085h);
                            c5084g.f16828l.put(c5085h.f16830b, c5085h);
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
            return c5084g;
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private static Integer[] m13404b(JSONObject jSONObject) {
        Integer[] numArr;
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("pre_load_mode_n");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                numArr = new Integer[jSONArrayOptJSONArray.length()];
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    try {
                        numArr[i] = Integer.valueOf(m13402a(jSONArrayOptJSONArray.optInt(i)));
                    } catch (Throwable unused) {
                        return numArr;
                    }
                }
            } else {
                numArr = new Integer[]{Integer.valueOf(m13402a(jSONObject.optInt("pre_load_mode", 1))), 6, 11};
            }
            return numArr;
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    private static Integer[] m13405c(JSONObject jSONObject) {
        Integer[] numArr = null;
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("pre_load_mode_n");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                numArr = new Integer[jSONArrayOptJSONArray.length()];
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    numArr[i] = Integer.valueOf(m13402a(jSONArrayOptJSONArray.optInt(i)));
                }
            }
        } catch (Throwable unused) {
        }
        return numArr;
    }

    /* JADX INFO: renamed from: a */
    public final long m13407a() {
        return this.f16819c;
    }

    /* JADX INFO: renamed from: b */
    public final int m13409b() {
        return this.f16820d;
    }

    /* JADX INFO: renamed from: c */
    public final long m13410c() {
        return this.f16821e;
    }

    /* JADX INFO: renamed from: m */
    private int m13406m() {
        return this.f16822f;
    }

    /* JADX INFO: renamed from: d */
    public final Map<String, C5085h> m13411d() {
        return this.f16828l;
    }

    /* JADX INFO: renamed from: e */
    public final List<C5085h> m13412e() {
        return this.f16827k;
    }

    /* JADX INFO: renamed from: f */
    public final long m13413f() {
        return this.f16823g;
    }

    /* JADX INFO: renamed from: g */
    public final int m13414g() {
        if (this.f16824h <= 0) {
            this.f16824h = 6;
        }
        return this.f16824h;
    }

    /* JADX INFO: renamed from: h */
    public final long m13415h() {
        return this.f16825i;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m13416i() {
        Integer[] numArr;
        if (this.f16827k != null) {
            for (int i = 0; i < this.f16827k.size(); i++) {
                C5085h c5085h = this.f16827k.get(i);
                if (c5085h != null && (numArr = c5085h.f16839k) != null) {
                    for (Integer num : numArr) {
                        if (num.intValue() == 10) {
                            return true;
                        }
                    }
                }
            }
        }
        Integer[] numArr2 = this.f16826j;
        if (numArr2 != null) {
            return Arrays.asList(numArr2).contains(10);
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m13417j() {
        Integer[] numArr = this.f16826j;
        if (numArr != null) {
            return Arrays.asList(numArr).contains(10);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m13408a(int i, String str) {
        C5085h c5085h;
        Integer[] numArr;
        if (this.f16828l == null || TextUtils.isEmpty(str) || (c5085h = this.f16828l.get(str)) == null || (numArr = c5085h.f16839k) == null) {
            Integer[] numArr2 = this.f16826j;
            if (numArr2 != null) {
                return Arrays.asList(numArr2).contains(Integer.valueOf(i));
            }
        } else {
            for (Integer num : numArr) {
                if (num.intValue() == i) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m13418k() {
        return this.f16818b;
    }

    /* JADX INFO: renamed from: l */
    public final void m13419l() {
        this.f16818b = true;
    }

    public String toString() {
        return "SharedPlaceConfig{isPreLocalConfig=" + this.f16818b + ", delayPreloadTime=" + this.f16819c + ", parallelReqNum=" + this.f16820d + ", preLoadTimeout=" + this.f16821e + ", preloadMode=" + this.f16822f + ", loadDelayTimeInWF=" + this.f16823g + ", retryLoadCountInFailed=" + this.f16824h + ", retryLoadDelayTimeInfFailed=" + this.f16825i + ", loadModes=" + Arrays.toString(this.f16826j) + ", sharedPlaceInfoList=" + this.f16827k + ", placementIdToSharedPlaceInfoMap=" + this.f16828l + DinamicTokenizer.TokenRBR;
    }
}
