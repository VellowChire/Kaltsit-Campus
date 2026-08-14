package com.baidu.mobads.sdk.internal;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.ali.user.open.core.util.ParamsConstants;
import com.anythink.core.common.p119f.C4576a;
import com.anythink.core.common.p119f.C4591p;
import com.baidu.mobads.sdk.api.BiddingListener;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.baidu.mobads.sdk.api.IOAdEvent;
import com.baidu.mobads.sdk.api.IOAdEventListener;
import com.baidu.mobads.sdk.api.IXAdContainerFactory;
import com.baidu.mobads.sdk.internal.p231a.C5691c;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Observable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.bj */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5731bj extends Observable {

    /* JADX INFO: renamed from: a */
    private static final String f21266a = "b_f";

    /* JADX INFO: renamed from: b */
    public static final String f21267b = "XAbstractProdTemplate";

    /* JADX INFO: renamed from: c */
    public static final String f21268c = "error_message";

    /* JADX INFO: renamed from: d */
    public static final String f21269d = "error_code";

    /* JADX INFO: renamed from: e */
    public static final String f21270e = "error_uniqueid";

    /* JADX INFO: renamed from: f */
    protected static final String f21271f = "instanceInfo";

    /* JADX INFO: renamed from: g */
    protected static final String f21272g = "showState";

    /* JADX INFO: renamed from: h */
    protected RelativeLayout f21273h;

    /* JADX INFO: renamed from: i */
    protected Context f21274i;

    /* JADX INFO: renamed from: j */
    protected String f21275j;

    /* JADX INFO: renamed from: o */
    public HashMap<String, String> f21280o;

    /* JADX INFO: renamed from: p */
    public String f21281p;

    /* JADX INFO: renamed from: q */
    public String f21282q;

    /* JADX INFO: renamed from: k */
    protected C5743bv f21276k = C5743bv.m18291a();

    /* JADX INFO: renamed from: m */
    public IAdInterListener f21278m = null;

    /* JADX INFO: renamed from: n */
    public boolean f21279n = true;

    /* JADX INFO: renamed from: r */
    public int f21283r = -1;

    /* JADX INFO: renamed from: s */
    protected long f21284s = 0;

    /* JADX INFO: renamed from: l */
    public IOAdEventListener f21277l = new a();

    /* JADX INFO: renamed from: a */
    public abstract void mo17923a();

    /* JADX INFO: renamed from: a */
    public void mo17928a(IOAdEvent iOAdEvent) {
    }

    /* JADX INFO: renamed from: a */
    public void mo18188a(String str, boolean z) {
    }

    /* JADX INFO: renamed from: a */
    public void mo18194a(boolean z, Map<String, Object> map) {
    }

    /* JADX INFO: renamed from: b */
    public void mo17932b() {
    }

    /* JADX INFO: renamed from: b */
    public void mo17933b(IOAdEvent iOAdEvent) {
    }

    /* JADX INFO: renamed from: b */
    public void mo18200b(String str, boolean z) {
    }

    /* JADX INFO: renamed from: c */
    public void mo17934c() {
    }

    /* JADX INFO: renamed from: c */
    public void mo17935c(IOAdEvent iOAdEvent) {
    }

    /* JADX INFO: renamed from: d */
    public void mo17936d() {
    }

    /* JADX INFO: renamed from: d */
    public void mo17937d(IOAdEvent iOAdEvent) {
    }

    /* JADX INFO: renamed from: d */
    public void mo18203d(String str) {
    }

    /* JADX INFO: renamed from: e */
    public void mo18204e(IOAdEvent iOAdEvent) {
    }

    /* JADX INFO: renamed from: e */
    public void mo18205e(String str) {
    }

    /* JADX INFO: renamed from: f */
    public void mo18206f(IOAdEvent iOAdEvent) {
    }

    /* JADX INFO: renamed from: f */
    public void mo18207f(String str) {
    }

    /* JADX INFO: renamed from: g */
    public void mo18209g(String str) {
    }

    /* JADX INFO: renamed from: h */
    public void mo18211h(IOAdEvent iOAdEvent) {
    }

    /* JADX INFO: renamed from: i */
    public void mo18215i(IOAdEvent iOAdEvent) {
    }

    /* JADX INFO: renamed from: j */
    public void mo18217j(IOAdEvent iOAdEvent) {
    }

    /* JADX INFO: renamed from: k */
    public void mo18219k(IOAdEvent iOAdEvent) {
    }

    /* JADX INFO: renamed from: l */
    public void mo18221l(IOAdEvent iOAdEvent) {
    }

    /* JADX INFO: renamed from: q */
    public void mo18226q() {
    }

    /* JADX INFO: renamed from: s */
    public void mo18228s() {
    }

    /* JADX INFO: renamed from: t */
    public void mo18229t() {
    }

    /* JADX INFO: renamed from: u */
    public void mo18230u() {
    }

    /* JADX INFO: renamed from: v */
    public void mo18231v() {
    }

    public AbstractC5731bj(Context context) {
        this.f21274i = context;
        C5694aa.m17892a().m17902a(this.f21274i, new C5732bk(this));
    }

    /* JADX INFO: renamed from: h */
    public void mo18210h() {
        this.f21278m = (IAdInterListener) C5715av.m18055a(C5823z.f21893l, C5742bu.m18281a(this.f21274i), (Class<?>[]) new Class[]{Context.class}, this.f21274i);
        if (this.f21279n) {
            return;
        }
        mo17923a();
    }

    /* JADX INFO: renamed from: i */
    public void m18214i() {
        mo17931a("SDK未初始化", 1, "");
    }

    /* JADX INFO: renamed from: a */
    public void m18185a(View view, JSONObject jSONObject) {
        IAdInterListener iAdInterListener = this.f21278m;
        if (iAdInterListener != null) {
            iAdInterListener.onAdTaskProcess(view, m18182a(IAdInterListener.AdCommandType.AD_IMPRESSION, jSONObject));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18184a(Activity activity) {
        if (this.f21278m != null) {
            HashMap map = new HashMap();
            map.put("setActivity", activity);
            this.f21278m.onAdTaskProcess(m18182a(IAdInterListener.AdCommandType.CHANGE_ACTIVITY, new JSONObject()), map);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m18198b(View view, JSONObject jSONObject) {
        IAdInterListener iAdInterListener = this.f21278m;
        if (iAdInterListener != null) {
            iAdInterListener.onAdTaskProcess(view, m18182a(IAdInterListener.AdCommandType.AD_CLICK, jSONObject));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18191a(JSONObject jSONObject) {
        IAdInterListener iAdInterListener = this.f21278m;
        if (iAdInterListener != null) {
            iAdInterListener.onAdTaskProcess(m18182a(IAdInterListener.AdCommandType.HANDLE_EVENT, jSONObject));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18192a(JSONObject jSONObject, Map<String, Object> map) {
        IAdInterListener iAdInterListener = this.f21278m;
        if (iAdInterListener != null) {
            iAdInterListener.onAdTaskProcess(m18182a(IAdInterListener.AdCommandType.HANDLE_EVENT, jSONObject), map);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18187a(String str, Map<String, Object> map) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C4576a.a.f11990b, "server_bidding");
            jSONObject.put("msg", str);
            IAdInterListener iAdInterListener = this.f21278m;
            if (iAdInterListener != null) {
                iAdInterListener.onAdTaskProcess(m18182a(IAdInterListener.AdCommandType.HANDLE_EVENT, jSONObject), map);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18189a(String str, boolean z, LinkedHashMap<String, Object> linkedHashMap, BiddingListener biddingListener) {
        try {
            if (C5800k.m18579a(z, linkedHashMap, biddingListener)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("uniqueId", str);
                jSONObject.put("result", z);
                try {
                    for (Map.Entry<String, Object> entry : linkedHashMap.entrySet()) {
                        jSONObject.put(String.valueOf(entry.getKey()), entry.getValue());
                    }
                } catch (Throwable th) {
                    C5719az.m18107f(th.getMessage());
                }
                IAdInterListener iAdInterListener = this.f21278m;
                if (iAdInterListener != null) {
                    iAdInterListener.onAdTaskProcess(m18182a("onBiddingResult", jSONObject), (Map<String, Object>) null);
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18186a(String str, HashMap<String, Object> map) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C4576a.a.f11990b, str);
            IAdInterListener iAdInterListener = this.f21278m;
            if (iAdInterListener != null) {
                iAdInterListener.onAdTaskProcess(m18182a(IAdInterListener.AdCommandType.NOVEL_EVENT, jSONObject), map);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: j */
    public JSONObject mo18216j() {
        return new JSONObject();
    }

    /* JADX INFO: renamed from: k */
    public JSONObject mo18218k() {
        return new JSONObject();
    }

    /* JADX INFO: renamed from: l */
    public String m18220l() {
        JSONObject jSONObjectMo18216j = mo18216j();
        JSONObject jSONObjectMo18218k = mo18218k();
        HashMap map = new HashMap();
        map.put("param_info", jSONObjectMo18216j);
        map.put("ad_buss_param", jSONObjectMo18218k);
        m18187a("get_request_token", (Map<String, Object>) map);
        Object obj = map.get(ParamsConstants.UrlConstant.H5_REQUEST_TOKEN);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public void m18199b(String str) {
        if (TextUtils.isEmpty(str)) {
            mo17931a("bidding data is empty", 2, "");
        }
        if (this.f21278m != null) {
            HashMap map = new HashMap();
            map.put("bidding_data", str);
            m18187a("load_bidding_data", (Map<String, Object>) map);
            return;
        }
        mo17931a("Initialization doesn't finish yet.", 1, "");
    }

    /* JADX INFO: renamed from: c */
    public void m18202c(String str) {
        if (TextUtils.isEmpty(str)) {
            mo17931a("bidding id is empty", 2, "");
        }
        if (this.f21278m != null) {
            HashMap map = new HashMap();
            map.put(C4591p.a.f12161c, str);
            m18187a("load_bidding_ad", (Map<String, Object>) map);
            return;
        }
        mo17931a("Initialization doesn't finish yet.", 1, "");
    }

    /* JADX INFO: renamed from: m */
    public void m18222m() {
        IAdInterListener iAdInterListener = this.f21278m;
        if (iAdInterListener != null) {
            iAdInterListener.addEventListener(C5691c.f20995h, new C5691c.a());
            this.f21278m.addEventListener(C5823z.f21820H, this.f21277l);
            this.f21278m.addEventListener(C5823z.f21822J, this.f21277l);
            this.f21278m.addEventListener(C5823z.f21824L, this.f21277l);
            this.f21278m.addEventListener(C5823z.f21825M, this.f21277l);
            this.f21278m.addEventListener(C5823z.f21835W, this.f21277l);
            this.f21278m.addEventListener(C5823z.f21899r, this.f21277l);
            this.f21278m.addEventListener(C5823z.f21836X, this.f21277l);
            this.f21278m.addEventListener(C5823z.f21900s, this.f21277l);
            this.f21278m.addEventListener(C5823z.f21826N, this.f21277l);
            this.f21278m.addEventListener(C5823z.f21827O, this.f21277l);
            this.f21278m.addEventListener(C5823z.f21823K, this.f21277l);
            this.f21278m.addEventListener(C5823z.f21816D, this.f21277l);
            this.f21278m.addEventListener(C5823z.f21859ac, this.f21277l);
            this.f21278m.addEventListener(C5823z.f21860ad, this.f21277l);
            this.f21278m.addEventListener(C5823z.f21861ae, this.f21277l);
            this.f21278m.addEventListener(C5823z.f21857aa, this.f21277l);
            this.f21278m.addEventListener(C5823z.f21834V, this.f21277l);
            this.f21278m.addEventListener(C5823z.f21862af, this.f21277l);
            this.f21278m.addEventListener(C5823z.f21863ag, this.f21277l);
            this.f21278m.addEventListener(C5823z.f21864ah, this.f21277l);
            this.f21278m.addEventListener(C5823z.f21865ai, this.f21277l);
            this.f21278m.addEventListener(C5823z.f21866aj, this.f21277l);
            this.f21278m.addEventListener(C5823z.f21867ak, this.f21277l);
            this.f21278m.addEventListener(C5823z.f21868al, this.f21277l);
            this.f21278m.addEventListener(C5823z.f21869am, this.f21277l);
            this.f21278m.addEventListener(C5823z.f21858ab, this.f21277l);
            this.f21278m.addEventListener(C5823z.f21870an, this.f21277l);
            this.f21278m.addEventListener(C5823z.f21837Y, this.f21277l);
            this.f21278m.addEventListener(C5823z.f21871ao, this.f21277l);
            this.f21278m.addEventListener(C5823z.f21872ap, this.f21277l);
            this.f21278m.addEventListener(C5823z.f21873aq, this.f21277l);
        }
    }

    /* JADX INFO: renamed from: n */
    public void m18223n() {
        IAdInterListener iAdInterListener = this.f21278m;
        if (iAdInterListener != null) {
            iAdInterListener.onAttachedToWindow();
        }
    }

    /* JADX INFO: renamed from: o */
    public void m18224o() {
        IAdInterListener iAdInterListener = this.f21278m;
        if (iAdInterListener != null) {
            iAdInterListener.onDetachedFromWindow();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m18197b(int i) {
        IAdInterListener iAdInterListener = this.f21278m;
        if (iAdInterListener != null) {
            iAdInterListener.onWindowVisibilityChanged(i);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18193a(boolean z) {
        IAdInterListener iAdInterListener = this.f21278m;
        if (iAdInterListener != null) {
            iAdInterListener.onWindowFocusChanged(z);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m18195a(int i, KeyEvent keyEvent) {
        IAdInterListener iAdInterListener = this.f21278m;
        if (iAdInterListener != null) {
            return iAdInterListener.onKeyDown(i, keyEvent);
        }
        return false;
    }

    /* JADX INFO: renamed from: p */
    public void m18225p() {
        IAdInterListener iAdInterListener = this.f21278m;
        if (iAdInterListener != null) {
            iAdInterListener.destroyAd();
        }
    }

    /* JADX INFO: renamed from: g */
    public void mo18208g(IOAdEvent iOAdEvent) {
        m18227r();
    }

    /* JADX INFO: renamed from: a */
    public void mo17926a(int i, String str, String str2) {
        m18227r();
    }

    /* JADX INFO: renamed from: a */
    public void mo17931a(String str, int i, String str2) {
        m18227r();
    }

    /* JADX INFO: renamed from: r */
    public void m18227r() {
        IAdInterListener iAdInterListener = this.f21278m;
        if (iAdInterListener != null) {
            iAdInterListener.removeAllListeners();
        }
    }

    /* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.bj$a */
    public class a implements IOAdEventListener {
        public a() {
        }

        @Override // com.baidu.mobads.sdk.api.IOAdEventListener
        public void run(IOAdEvent iOAdEvent) {
            AbstractC5731bj.m18183a(new RunnableC5734bm(this, iOAdEvent));
        }

        /* JADX INFO: renamed from: a */
        private String m18233a(IOAdEvent iOAdEvent) {
            Map<String, Object> data;
            Object obj;
            if (iOAdEvent == null) {
                return null;
            }
            String message = iOAdEvent.getMessage();
            return (!TextUtils.isEmpty(message) || (data = iOAdEvent.getData()) == null || (obj = data.get("msg")) == null || !(obj instanceof String)) ? message : (String) obj;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m18183a(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        try {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                runnable.run();
            } else {
                new Handler(Looper.getMainLooper()).post(new RunnableC5733bl(runnable));
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo18190a(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        this.f21280o = (HashMap) map;
    }

    /* JADX INFO: renamed from: w */
    public View mo18232w() {
        IAdInterListener iAdInterListener = this.f21278m;
        if (iAdInterListener != null) {
            return iAdInterListener.getAdContainerView();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public JSONObject m18196b(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        try {
            return new JSONObject((Map<?, ?>) map);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public void m18212h(String str) {
        this.f21282q = str;
    }

    /* JADX INFO: renamed from: a */
    private String m18182a(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        }
        return "bdsdk://" + str + "?jsonObj=" + Uri.encode(jSONObject.toString());
    }

    /* JADX INFO: renamed from: i */
    public String m18213i(String str) {
        IXAdContainerFactory iXAdContainerFactoryM17904c;
        C5694aa c5694aaM17892a = C5694aa.m17892a();
        if (c5694aaM17892a != null && (iXAdContainerFactoryM17904c = c5694aaM17892a.m17904c()) != null) {
            Object remoteParam = iXAdContainerFactoryM17904c.getRemoteParam(str, new Object[0]);
            if (remoteParam instanceof String) {
                return (String) remoteParam;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public void m18201b(JSONObject jSONObject) {
        int i = this.f21283r;
        if (i >= 0 && jSONObject != null) {
            try {
                jSONObject.put(f21266a, i);
            } catch (Throwable th) {
                this.f21276k.m18296a(th);
            }
        }
        if (jSONObject != null) {
            try {
                jSONObject.put(C5781d.f21545b, this.f21284s);
            } catch (Throwable th2) {
                this.f21276k.m18296a(th2);
            }
        }
    }
}
