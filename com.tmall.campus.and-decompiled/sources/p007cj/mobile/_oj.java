package p007cj.mobile;

import androidx.core.app.NotificationCompat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.accs.common.Constants;
import com.tmall.campus.messager.chat.bean.ErrorMessageInfo;
import mtopsdk.security.util.SignConstants;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.interf.Error;
import p007cj.mobile.adsdk.lib.utils.C1973_a;
import p007cj.mobile.adsdk.lib.utils.TextUtil;

/* JADX INFO: loaded from: classes.dex */
public final class _oj {

    /* JADX INFO: renamed from: _a */
    public JSONObject f2256_a;

    /* JADX INFO: renamed from: _b */
    public Error f2257_b;

    public _oj() {
        JSONObject jSONObject = new JSONObject();
        this.f2256_a = jSONObject;
        try {
            synchronized (jSONObject) {
                this.f2256_a.put(NotificationCompat.CATEGORY_ERROR, 0);
                this.f2256_a.put(SignConstants.MIDDLE_PARAM_ENV, C1973_a.m1217_b());
                this.f2256_a.put("support", PtgAdSdk.getConfig().isSupport());
            }
        } catch (Exception e) {
            Error error = this.f2257_b;
            if (error != null) {
                error.onError(new AdErrorImpl(10019, e.getMessage()));
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public _oj(int i) {
        this();
        _ol _olVar = _ol.f2278_a;
        this.f2257_b = _olVar;
    }

    /* JADX INFO: renamed from: _a */
    public final String m1019_a(String str) {
        try {
            synchronized (this.f2256_a) {
                try {
                    JSONObject jSONObject = this.f2256_a;
                    if (jSONObject == null) {
                        return "";
                    }
                    Object objOpt = jSONObject.opt(str);
                    return objOpt == null ? "" : objOpt.toString();
                } finally {
                }
            }
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: _a */
    public final void m1023_a(Object obj, String str) {
        try {
            synchronized (this.f2256_a) {
                try {
                    if (TextUtil.isNotEmpty(str)) {
                        this.f2256_a.put(str, obj);
                    }
                } finally {
                }
            }
        } catch (Exception e) {
            Error error = this.f2257_b;
            if (error != null) {
                error.onError(new AdErrorImpl(10019, e.getMessage(), (Object) null));
            }
        }
    }

    /* JADX INFO: renamed from: _b */
    public final void m1027_b(String str) {
        try {
            synchronized (this.f2256_a) {
                this.f2256_a.put(Constants.KEY_APP_VERSION_CODE, str);
            }
        } catch (Exception e) {
            Error error = this.f2257_b;
            if (error != null) {
                error.onError(new AdErrorImpl(10019, e.getMessage(), (Object) null));
            }
        }
    }

    /* JADX INFO: renamed from: _c */
    public final void m1029_c(String str) {
        try {
            synchronized (this.f2256_a) {
                this.f2256_a.put("appVersion", str);
            }
        } catch (Exception e) {
            Error error = this.f2257_b;
            if (error != null) {
                error.onError(new AdErrorImpl(10019, e.getMessage(), (Object) null));
            }
        }
    }

    /* JADX INFO: renamed from: _d */
    public final void m1031_d(String str) {
        try {
            synchronized (this.f2256_a) {
                this.f2256_a.put("bidLossReason", str);
            }
        } catch (Exception e) {
            Error error = this.f2257_b;
            if (error != null) {
                error.onError(new AdErrorImpl(10019, e.getMessage(), (Object) null));
            }
        }
    }

    /* JADX INFO: renamed from: _e */
    public final void m1033_e(String str) {
        try {
            synchronized (this.f2256_a) {
                this.f2256_a.put("consumerSlotId", str);
            }
        } catch (Exception e) {
            Error error = this.f2257_b;
            if (error != null) {
                error.onError(new AdErrorImpl(10019, e.getMessage(), (Object) null));
            }
        }
    }

    /* JADX INFO: renamed from: _f */
    public final void m1035_f(String str) {
        try {
            synchronized (this.f2256_a) {
                this.f2256_a.put("consumerType", str);
            }
        } catch (Exception e) {
            Error error = this.f2257_b;
            if (error != null) {
                error.onError(new AdErrorImpl(10019, e.getMessage(), (Object) null));
            }
        }
    }

    /* JADX INFO: renamed from: _g */
    public final void m1037_g(String str) {
        try {
            synchronized (this.f2256_a) {
                this.f2256_a.put(ErrorMessageInfo.KEY, str);
            }
        } catch (Exception e) {
            Error error = this.f2257_b;
            if (error != null) {
                error.onError(new AdErrorImpl(10019, e.getMessage(), (Object) null));
            }
        }
    }

    /* JADX INFO: renamed from: _h */
    public final void m1039_h(String str) {
        try {
            synchronized (this.f2256_a) {
                this.f2256_a.put("filterMessage", str);
            }
        } catch (Exception e) {
            Error error = this.f2257_b;
            if (error != null) {
                error.onError(new AdErrorImpl(10019, e.getMessage(), (Object) null));
            }
        }
    }

    /* JADX INFO: renamed from: _i */
    public final void m1040_i(String str) {
        try {
            synchronized (this.f2256_a) {
                this.f2256_a.put("mediaId", Long.valueOf(str).longValue());
            }
        } catch (Exception e) {
            Error error = this.f2257_b;
            if (error != null) {
                error.onError(new AdErrorImpl(10019, e.getMessage(), (Object) null));
            }
        }
    }

    /* JADX INFO: renamed from: _j */
    public final void m1041_j(String str) {
        try {
            synchronized (this.f2256_a) {
                this.f2256_a.put("policyVersion", str);
            }
        } catch (Exception e) {
            Error error = this.f2257_b;
            if (error != null) {
                error.onError(new AdErrorImpl(10019, e.getMessage(), (Object) null));
            }
        }
    }

    /* JADX INFO: renamed from: _k */
    public final void m1042_k(String str) {
        try {
            synchronized (this.f2256_a) {
                this.f2256_a.put("sdkVersion", str);
            }
        } catch (Exception e) {
            Error error = this.f2257_b;
            if (error != null) {
                error.onError(new AdErrorImpl(10019, e.getMessage(), (Object) null));
            }
        }
    }

    /* JADX INFO: renamed from: _l */
    public final void m1043_l(String str) {
        try {
            synchronized (this.f2256_a) {
                this.f2256_a.put("sdkVersionName", str);
            }
        } catch (Exception e) {
            Error error = this.f2257_b;
            if (error != null) {
                error.onError(new AdErrorImpl(10019, e.getMessage(), (Object) null));
            }
        }
    }

    /* JADX INFO: renamed from: _m */
    public final void m1044_m(String str) {
        try {
            synchronized (this.f2256_a) {
                this.f2256_a.put("slotId", str);
            }
        } catch (Exception e) {
            Error error = this.f2257_b;
            if (error != null) {
                error.onError(new AdErrorImpl(10019, e.getMessage(), (Object) null));
            }
        }
    }

    /* JADX INFO: renamed from: _n */
    public final void m1045_n(String str) {
        try {
            synchronized (this.f2256_a) {
                this.f2256_a.put("uid", str);
            }
        } catch (Exception e) {
            Error error = this.f2257_b;
            if (error != null) {
                error.onError(new AdErrorImpl(10019, e.getMessage(), (Object) null));
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    public final void m1021_a(int i) {
        try {
            synchronized (this.f2256_a) {
                this.f2256_a.put("category", i);
            }
        } catch (Exception e) {
            Error error = this.f2257_b;
            if (error != null) {
                error.onError(new AdErrorImpl(10019, e.getMessage(), (Object) null));
            }
        }
    }

    /* JADX INFO: renamed from: _b */
    public final void m1026_b(long j) {
        try {
            synchronized (this.f2256_a) {
                this.f2256_a.put("consumerPrice", j);
            }
        } catch (Exception e) {
            Error error = this.f2257_b;
            if (error != null) {
                error.onError(new AdErrorImpl(10019, e.getMessage(), (Object) null));
            }
        }
    }

    /* JADX INFO: renamed from: _c */
    public final void m1028_c(int i) {
        try {
            synchronized (this.f2256_a) {
                this.f2256_a.put("layer", i);
            }
        } catch (Exception e) {
            Error error = this.f2257_b;
            if (error != null) {
                error.onError(new AdErrorImpl(10019, e.getMessage(), (Object) null));
            }
        }
    }

    /* JADX INFO: renamed from: _d */
    public final void m1030_d(int i) {
        try {
            synchronized (this.f2256_a) {
                this.f2256_a.put(RemoteMessageConst.Notification.PRIORITY, i);
            }
        } catch (Exception e) {
            Error error = this.f2257_b;
            if (error != null) {
                error.onError(new AdErrorImpl(10019, e.getMessage(), (Object) null));
            }
        }
    }

    /* JADX INFO: renamed from: _e */
    public final void m1032_e(int i) {
        try {
            synchronized (this.f2256_a) {
                this.f2256_a.put(NotificationCompat.CATEGORY_ERROR, i);
            }
        } catch (Exception e) {
            Error error = this.f2257_b;
            if (error != null) {
                error.onError(new AdErrorImpl(10019, e.getMessage(), (Object) null));
            }
        }
    }

    /* JADX INFO: renamed from: _f */
    public final void m1034_f(int i) {
        try {
            synchronized (this.f2256_a) {
                this.f2256_a.put("errorType", i);
            }
        } catch (Exception e) {
            Error error = this.f2257_b;
            if (error != null) {
                error.onError(new AdErrorImpl(10019, e.getMessage(), (Object) null));
            }
        }
    }

    /* JADX INFO: renamed from: _g */
    public final void m1036_g(int i) {
        try {
            synchronized (this.f2256_a) {
                this.f2256_a.put("filterCode", i);
            }
        } catch (Exception e) {
            Error error = this.f2257_b;
            if (error != null) {
                error.onError(new AdErrorImpl(10019, e.getMessage(), (Object) null));
            }
        }
    }

    /* JADX INFO: renamed from: _h */
    public final void m1038_h(int i) {
        try {
            synchronized (this.f2256_a) {
                this.f2256_a.put("successType", i);
            }
        } catch (Exception e) {
            Error error = this.f2257_b;
            if (error != null) {
                error.onError(new AdErrorImpl(10019, e.getMessage(), (Object) null));
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    public final void m1022_a(long j) {
        try {
            synchronized (this.f2256_a) {
                this.f2256_a.put("consumerOrgPrice", j);
            }
        } catch (Exception e) {
            Error error = this.f2257_b;
            if (error != null) {
                error.onError(new AdErrorImpl(10019, e.getMessage(), (Object) null));
            }
        }
    }

    /* JADX INFO: renamed from: _b */
    public final void m1025_b(int i) {
        try {
            synchronized (this.f2256_a) {
                this.f2256_a.put("ct", i);
            }
        } catch (Exception e) {
            Error error = this.f2257_b;
            if (error != null) {
                error.onError(new AdErrorImpl(10019, e.getMessage(), (Object) null));
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    public final void m1020_a(double d) {
        try {
            synchronized (this.f2256_a) {
                this.f2256_a.put("costPrice", d);
            }
        } catch (Exception e) {
            Error error = this.f2257_b;
            if (error != null) {
                error.onError(new AdErrorImpl(10019, e.getMessage(), (Object) null));
            }
        }
    }

    /* JADX INFO: renamed from: _b */
    public final void m1024_b(double d) {
        try {
            synchronized (this.f2256_a) {
                this.f2256_a.put("secondPrice", d);
            }
        } catch (Exception e) {
            Error error = this.f2257_b;
            if (error != null) {
                error.onError(new AdErrorImpl(10019, e.getMessage(), (Object) null));
            }
        }
    }
}
