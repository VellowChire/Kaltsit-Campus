package mtopsdk.security.util;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.RemoteConfig;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.framework.domain.MtopContext;
import mtopsdk.mtop.global.SwitchConfig;
import mtopsdk.security.SignConfig;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes8.dex */
public class SignDegradedUtils {
    private static final Set<String> DEFAULT_COOKIE_WHITE_LIST;
    private static final Set<String> DEFAULT_SIGN_WHITE_LIST;
    private static final String SIGN_DEGRADED_AB_KEY_DEFAULT = "mtop_sign_degraded";
    private static final String TAG = "mtopsdk.SignDegradedUtils";
    private static Set<String> cookieDisableList;
    private static AtomicBoolean mInitStatus = new AtomicBoolean(false);
    private static Set<String> signDegradedList;

    static {
        HashSet hashSet = new HashSet();
        DEFAULT_SIGN_WHITE_LIST = hashSet;
        HashSet hashSet2 = new HashSet();
        DEFAULT_COOKIE_WHITE_LIST = hashSet2;
        hashSet.add("mtop.ovs.setting.country.lang.get$1.0");
        hashSet2.add("mtop.taobao.wireless.home.newface.awesome.newget$1.0");
        hashSet2.add("mtop.taobao.wireless.home.newface.stream.newget$1.0");
        hashSet2.add("mtop.ovs.setting.country.lang.get$1.0");
    }

    public static boolean isSignDegraded(MtopContext mtopContext) {
        boolean zContains;
        boolean z = false;
        if (mtopContext == null || mtopContext.stats.isSignDegradedRetry) {
            return false;
        }
        if (DEFAULT_SIGN_WHITE_LIST.contains(mtopContext.mtopRequest.getKey())) {
            return true;
        }
        Set<String> set = signDegradedList;
        if (set != null) {
            return set.contains(mtopContext.mtopRequest.getKey());
        }
        try {
            parseSignDegradedList();
            if (SwitchConfig.getInstance().signDegradedApiSet != null) {
                zContains = SwitchConfig.getInstance().signDegradedApiSet.contains(AtomString.ATOM__star_) ? true : SwitchConfig.getInstance().signDegradedApiSet.contains(mtopContext.mtopRequest.getKey());
            } else {
                zContains = false;
            }
            try {
                if (SwitchConfig.getInstance().isEnableSignDegraded() && zContains) {
                    z = true;
                }
            } catch (Throwable th) {
                boolean z2 = zContains;
                th = th;
                z = z2;
                TBSdkLog.m86611e(TAG, mtopContext.seqNo, "[isSignDegraded] error " + th);
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (z) {
            return true;
        }
        parseSignDegradedList2();
        if (SwitchConfig.getInstance().signDegradedApiSet2 != null) {
            for (SignConfig signConfig : SwitchConfig.getInstance().signDegradedApiSet2) {
                if (SwitchConfig.getInstance().isABGlobalFeatureOpened(mtopContext.mtopInstance.getMtopConfig().context, TextUtils.isEmpty(signConfig.getAbExperiment()) ? "mtop_sign_degraded" : "mtop_sign_degraded_" + signConfig.getAbExperiment()) && (signConfig.checkValid(AtomString.ATOM__star_) || signConfig.checkValid(mtopContext.mtopRequest.getKey()))) {
                    return true;
                }
            }
        }
        return z;
        TBSdkLog.m86611e(TAG, mtopContext.seqNo, "[isSignDegraded] error " + th);
        return z;
    }

    public static void parseSignDegradedList() {
        if (SwitchConfig.getInstance().signDegradedApiSet == null && StringUtils.isNotBlank(RemoteConfig.getInstance().signDegradedApiList)) {
            try {
                List array = JSON.parseArray(RemoteConfig.getInstance().signDegradedApiList, String.class);
                if (array != null) {
                    SwitchConfig.getInstance().signDegradedApiSet = new HashSet(array);
                }
            } catch (Throwable th) {
                TBSdkLog.m86613e(TAG, "[parseSignDegradedList]parse and update signDegradedApiList error.", th);
            }
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m86614i(TAG, "[parseSignDegradedList]parse and update signDegradedApiList succeed");
            }
        }
    }

    public static void parseSignDegradedList2() {
        if (SwitchConfig.getInstance().signDegradedApiSet2 == null && StringUtils.isNotBlank(RemoteConfig.getInstance().signDegradedApiList2)) {
            try {
                ArrayList arrayList = new ArrayList();
                JSONArray jSONArray = new JSONArray(RemoteConfig.getInstance().signDegradedApiList2);
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(SignConfig.create(jSONArray.getJSONObject(i)));
                }
                SwitchConfig.getInstance().signDegradedApiSet2 = new HashSet(arrayList);
            } catch (Throwable th) {
                TBSdkLog.m86613e(TAG, "[parseSignDegradedList2]parse and update signDegradedApiList2 error.", th);
            }
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m86614i(TAG, "[parseSignDegradedList2]parse and update signDegradedApiList2 succeed");
            }
        }
    }

    public static void initSignDegradedList(Context context) {
        com.alibaba.fastjson.JSONArray jSONArray;
        if (mInitStatus.compareAndSet(false, true) && SwitchConfig.getInstance().isSimpleLinkEnable(context)) {
            signDegradedList = new HashSet();
            if (SwitchConfig.getInstance().isABGlobalFeatureOpened(context, "mtop_sign_degraded") && StringUtils.isNotBlank(RemoteConfig.getInstance().signDegradedApiList)) {
                try {
                    signDegradedList.addAll(JSON.parseArray(RemoteConfig.getInstance().signDegradedApiList, String.class));
                } catch (Throwable th) {
                    TBSdkLog.m86613e(TAG, "[parseSignDegradedList]parse and update signDegradedApiList error.", th);
                }
            }
            if (StringUtils.isNotBlank(RemoteConfig.getInstance().signDegradedApiList2)) {
                try {
                    com.alibaba.fastjson.JSONArray array = JSON.parseArray(RemoteConfig.getInstance().signDegradedApiList2);
                    for (int i = 0; i < array.size(); i++) {
                        JSONObject jSONObject = array.getJSONObject(i);
                        String string = jSONObject.getString("ab");
                        if (!TextUtils.isEmpty(string)) {
                            if (SwitchConfig.getInstance().isABGlobalFeatureOpened(context, "mtop_sign_degraded_" + string) && (jSONArray = jSONObject.getJSONArray("api")) != null && jSONArray.size() > 0) {
                                for (int i2 = 0; i2 < jSONArray.size(); i2++) {
                                    String string2 = jSONArray.getString(i2);
                                    if (!TextUtils.isEmpty(string2)) {
                                        signDegradedList.add(string2);
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable th2) {
                    TBSdkLog.m86613e(TAG, "[parseSignDegradedList2]parse and update signDegradedApiList2 error.", th2);
                }
            }
            cookieDisableList = new HashSet();
            if (StringUtils.isNotBlank(RemoteConfig.getInstance().cookieDisableApiList)) {
                try {
                    cookieDisableList.addAll(JSON.parseArray(RemoteConfig.getInstance().cookieDisableApiList, String.class));
                } catch (Throwable th3) {
                    TBSdkLog.m86613e(TAG, "[parseCookieDisableList]parse and update cookieDisableList error.", th3);
                }
            }
            TBSdkLog.m86610e(TAG, "[initSignDegradedList]signDegradedList=" + signDegradedList + ", cookieDisableList=" + cookieDisableList);
        }
    }

    public static boolean cookieDisable(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Set<String> set = cookieDisableList;
        if (set == null) {
            return DEFAULT_COOKIE_WHITE_LIST.contains(str);
        }
        return set.contains(str);
    }
}
