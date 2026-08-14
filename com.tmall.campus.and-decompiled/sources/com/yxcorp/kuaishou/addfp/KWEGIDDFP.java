package com.yxcorp.kuaishou.addfp;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.yxcorp.kuaishou.addfp.android.Orange;
import com.yxcorp.kuaishou.addfp.android.p1586a.C24563c;
import com.yxcorp.kuaishou.addfp.android.p1586a.C24564d;
import com.yxcorp.kuaishou.addfp.android.p1586a.C24565e;
import com.yxcorp.kuaishou.addfp.android.p1587b.C24571f;
import com.yxcorp.kuaishou.addfp.p1588c.p1589a.C24573a;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class KWEGIDDFP {
    private static final int EGID_LENGTH = 64;
    public static final int ERROR_TYPE_ACCESS_EXPTION = -1;
    public static final int ERROR_TYPE_NULL = -3;
    public static final int ERROR_TYPE_PROCESS = -4;
    public static final int ERROR_TYPE_UNKNOW = -2;
    private static int PROCESSALLOW = -1;
    private ResponseDfpCallback mCallBack;
    private String mEgid;
    private String mLocal;
    private Context mParamContext;
    private String mPkgName;
    private boolean mUserAgree;

    private KWEGIDDFP() {
        this.mPkgName = "";
        this.mEgid = "";
        this.mLocal = "";
        this.mUserAgree = false;
    }

    public /* synthetic */ KWEGIDDFP(RunnableC24560a runnableC24560a) {
        this();
    }

    public static String doSign(Context context, String str) {
        return Orange.getInstance().getClockWrapper(context, str.getBytes(), 20);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getEGid(ResponseDfpCallback responseDfpCallback) {
        try {
            getEGidImpl(new C24565e(this.mParamContext).m86395a());
            this.mLocal = C24563c.m86382c().m86384a(this.mParamContext, responseDfpCallback, TextUtils.isEmpty(this.mEgid));
            if (responseDfpCallback == null) {
                return;
            }
            if (!TextUtils.isEmpty(this.mEgid) || (!TextUtils.isEmpty(this.mLocal) && !this.mLocal.startsWith("KWE"))) {
                responseDfpCallback.onSuccess(this.mEgid, this.mLocal);
                return;
            }
            if (this.mLocal.equals("KWE_PE")) {
                return;
            }
            responseDfpCallback.onFailed(-2, "need check");
        } catch (Throwable th) {
            if (responseDfpCallback != null) {
                try {
                    responseDfpCallback.onFailed(-1, C24571f.m86410a(th));
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        }
    }

    private void getEGidImpl(boolean z) {
        Object obj;
        try {
            Pair pairM86389a = C24564d.m86386a(this.mParamContext).m86389a();
            if (pairM86389a != null && (obj = pairM86389a.second) != null) {
                String str = (String) ((ConcurrentHashMap) obj).get("cache_e");
                if (!TextUtils.isEmpty(str)) {
                    this.mEgid = str;
                }
            }
            if (TextUtils.isEmpty(this.mEgid)) {
                try {
                    String strM86417a = Build.VERSION.SDK_INT < 29 ? C24573a.m86417a(this.mParamContext, "k_w_o_d_out_dtt") : null;
                    String strM86390a = (TextUtils.isEmpty(strM86417a) && !C24564d.m86386a(this.mParamContext).m86393b() && C24571f.m86412a(this.mParamContext, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"})) ? C24564d.m86386a(this.mParamContext).m86390a("Lm91a2R0ZnQ=") : "";
                    if (TextUtils.isEmpty(strM86417a) && TextUtils.isEmpty(strM86390a)) {
                        return;
                    }
                    LinkedHashMap linkedHashMapM86392b = C24564d.m86386a(this.mParamContext).m86392b(strM86417a);
                    if (linkedHashMapM86392b == null || linkedHashMapM86392b.size() == 0) {
                        linkedHashMapM86392b = C24564d.m86386a(this.mParamContext).m86392b(strM86390a);
                    }
                    if (linkedHashMapM86392b == null || linkedHashMapM86392b.size() <= 0) {
                        return;
                    }
                    String str2 = (String) linkedHashMapM86392b.get(C24563c.m86382c().m86383a());
                    if (TextUtils.isEmpty(str2)) {
                        return;
                    }
                    this.mEgid = str2;
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static void handlePolicy(JSONObject jSONObject) {
        C24563c.m86380a(jSONObject);
    }

    public static KWEGIDDFP instance() {
        return C24572b.f78210a;
    }

    public void getEGidByCallback(Context context, boolean z, ResponseDfpCallback responseDfpCallback) {
        try {
            this.mCallBack = responseDfpCallback;
            this.mParamContext = context;
            this.mUserAgree = z;
            Thread thread = new Thread(new RunnableC24560a(this));
            thread.setName("adsence-dfp");
            thread.start();
        } catch (Throwable th) {
            String strM86410a = C24571f.m86410a(th);
            if (responseDfpCallback != null) {
                responseDfpCallback.onFailed(-1, strM86410a);
            }
        }
    }

    public String getEGidLocal(Context context, String str, boolean z) {
        if (TextUtils.isEmpty(this.mEgid)) {
            return null;
        }
        return this.mEgid;
    }

    public Context getParamContext() {
        return this.mParamContext;
    }

    public boolean setEgid(Context context, String str) {
        if (TextUtils.isEmpty(str) || !str.startsWith("DFP") || str.length() != 64) {
            return false;
        }
        C24564d.m86386a(context).m86391a(str, "");
        return true;
    }

    public void setLog(boolean z) {
        C24571f.m86411a(z);
    }
}
