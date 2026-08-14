package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.text.TextUtils;
import com.volcengine.mobsecBiz.metasec.listener.PglITokenObserver;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class pblv {
    public static final int CLIENT_TYPE_BUSINESS = 1;
    public static final int CLIENT_TYPE_INHOUSE = 0;
    public static final int CLIENT_TYPE_UNKNOWN = -1;
    public static final int COLLECT_MODE_DEFAULT = 99999;
    public static final int COLLECT_MODE_ML_MINIMIZE = 290;
    public static final int COLLECT_MODE_ML_PGL_AL = 810;

    /* JADX INFO: renamed from: a */
    protected String f78382a = "";

    /* JADX INFO: renamed from: b */
    protected String f78383b = "";

    /* JADX INFO: renamed from: c */
    protected String f78384c = "";

    /* JADX INFO: renamed from: d */
    protected String f78385d = "";

    /* JADX INFO: renamed from: e */
    protected String f78386e = "";

    /* JADX INFO: renamed from: f */
    protected String f78387f = "";

    /* JADX INFO: renamed from: g */
    protected String f78388g = "";

    /* JADX INFO: renamed from: h */
    protected String f78389h = "";

    /* JADX INFO: renamed from: i */
    protected String f78390i = "";

    /* JADX INFO: renamed from: j */
    protected String f78391j = null;

    /* JADX INFO: renamed from: k */
    protected int f78392k = -1;

    /* JADX INFO: renamed from: l */
    protected int f78393l = -1;

    /* JADX INFO: renamed from: m */
    protected int f78394m = COLLECT_MODE_DEFAULT;

    /* JADX INFO: renamed from: n */
    protected Map<String, String> f78395n = new HashMap();

    /* JADX INFO: renamed from: o */
    protected HashMap f78396o = new HashMap();

    /* JADX INFO: renamed from: p */
    protected HashSet f78397p = new HashSet();

    public interface pblb {
    }

    public static abstract class pgla<T extends pblb> extends pblv implements pblb {
        public pgla(String str, String str2, int i) {
            this.f78382a = str;
            this.f78390i = str2;
            this.f78394m = i;
            if (TextUtils.isEmpty(str) || "0".equals(str) || TextUtils.isEmpty(str2)) {
                throw new IllegalArgumentException("appID or license must be set.");
            }
            if (i != 99999 && i != 290 && i != 810) {
                throw new IllegalArgumentException("COLLECT_MODE is error ");
            }
        }

        public pgla(String str, String str2, String str3, int i) {
            this.f78388g = str;
            this.f78389h = str2;
            this.f78390i = str3;
            this.f78394m = i;
            if (TextUtils.isEmpty(str) || "0".equals(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
                throw new IllegalArgumentException("sdkID or license must be set.");
            }
        }

        /* JADX INFO: renamed from: a */
        public final pgla m86552a() {
            this.f78392k = 1;
            return this;
        }

        public T addAdvanceInfo0(String str, String str2) {
            this.f78396o.put(str, str2);
            return this;
        }

        public T addDataObserver(PglITokenObserver pglITokenObserver) {
            if (pglITokenObserver != null) {
                this.f78397p.add(pglITokenObserver);
            }
            return this;
        }

        public T setBDDeviceID0(String str) {
            this.f78385d = str;
            return this;
        }

        public T setChannel0(String str) {
            this.f78383b = str;
            return this;
        }

        public T setClientType0(int i) {
            this.f78392k = i;
            return this;
        }

        public T setCustomInfo0(Map<String, String> map) {
            if (map == null) {
                map = new HashMap<>();
            }
            this.f78395n = map;
            return this;
        }

        public T setDeviceID0(String str) {
            this.f78384c = str;
            return this;
        }

        public T setInstallID0(String str) {
            this.f78386e = str;
            return this;
        }

        public T setOVRegionType0(int i) {
            this.f78393l = i;
            return this;
        }

        public T setOaid0(String str) {
            if (!str.equals("timeout") && !str.equals("error")) {
                if (!str.isEmpty()) {
                    this.f78396o.put("kOA1", "1");
                }
                return this;
            }
            this.f78396o.put("kOA1", "1");
            str = null;
            this.f78391j = str;
            return this;
        }

        public T setSecssionID0(String str) {
            this.f78387f = str;
            return this;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m86551a(Object obj) {
        return (obj == null || !(obj instanceof String)) ? "" : ((String) obj).trim();
    }
}
