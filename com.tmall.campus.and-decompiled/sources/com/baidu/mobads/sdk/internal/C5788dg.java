package com.baidu.mobads.sdk.internal;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.mobads.sdk.api.ArticleInfo;
import com.baidu.mobads.sdk.api.BaiduNativeManager;
import com.baidu.mobads.sdk.api.EntryResponse;
import com.baidu.mobads.sdk.api.ExpressResponse;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.baidu.mobads.sdk.api.IOAdEvent;
import com.baidu.mobads.sdk.api.NativeResponse;
import com.baidu.mobads.sdk.api.RequestParameters;
import com.baidu.mobads.sdk.api.XAdEntryResponse;
import com.baidu.mobads.sdk.api.XAdNativeResponse;
import com.baidu.mobads.sdk.internal.C5796g;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.dg */
/* JADX INFO: loaded from: classes2.dex */
public class C5788dg extends AbstractC5731bj {

    /* JADX INFO: renamed from: A */
    private int f21569A;

    /* JADX INFO: renamed from: B */
    private RequestParameters f21570B;

    /* JADX INFO: renamed from: C */
    private boolean f21571C;

    /* JADX INFO: renamed from: D */
    private C5796g.a f21572D;

    /* JADX INFO: renamed from: E */
    private BaiduNativeManager.ExpressAdListener f21573E;

    /* JADX INFO: renamed from: F */
    private BaiduNativeManager.EntryAdListener f21574F;

    /* JADX INFO: renamed from: G */
    private C5796g.b f21575G;

    /* JADX INFO: renamed from: H */
    private int f21576H;

    /* JADX INFO: renamed from: I */
    private int f21577I;

    /* JADX INFO: renamed from: J */
    private int f21578J;

    /* JADX INFO: renamed from: K */
    private boolean f21579K;

    /* JADX INFO: renamed from: L */
    private boolean f21580L;

    /* JADX INFO: renamed from: a */
    private List<NativeResponse> f21581a;

    /* JADX INFO: renamed from: t */
    private List<ExpressResponse> f21582t;

    /* JADX INFO: renamed from: u */
    private List<EntryResponse> f21583u;

    /* JADX INFO: renamed from: v */
    private int f21584v;

    /* JADX INFO: renamed from: w */
    private boolean f21585w;

    /* JADX INFO: renamed from: x */
    private String f21586x;

    /* JADX INFO: renamed from: y */
    private String f21587y;

    /* JADX INFO: renamed from: z */
    private int f21588z;

    public C5788dg(Context context, String str, String str2, boolean z, int i) {
        super(context);
        this.f21571C = false;
        this.f21576H = 0;
        this.f21577I = 0;
        this.f21578J = 0;
        this.f21579K = false;
        this.f21580L = false;
        this.f21587y = str;
        this.f21586x = str2;
        this.f21585w = z;
        this.f21584v = i;
        this.f21588z = 600;
        this.f21569A = 500;
    }

    /* JADX INFO: renamed from: a */
    public void m18486a(C5796g.a aVar) {
        this.f21572D = aVar;
    }

    /* JADX INFO: renamed from: a */
    public void m18484a(BaiduNativeManager.ExpressAdListener expressAdListener) {
        this.f21573E = expressAdListener;
    }

    /* JADX INFO: renamed from: a */
    public void m18483a(BaiduNativeManager.EntryAdListener entryAdListener) {
        this.f21574F = entryAdListener;
    }

    /* JADX INFO: renamed from: e */
    public String m18495e() {
        return this.f21586x;
    }

    /* JADX INFO: renamed from: a */
    public void m18487a(C5796g.b bVar) {
        this.f21575G = bVar;
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: a */
    public void mo17923a() {
        IAdInterListener iAdInterListener = this.f21278m;
        if (iAdInterListener == null) {
            this.f21279n = false;
        } else {
            this.f21279n = true;
            iAdInterListener.loadAd(mo18216j(), mo18218k());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18485a(RequestParameters requestParameters) {
        int width = requestParameters.getWidth();
        int height = requestParameters.getHeight();
        if (width > 0 && height > 0) {
            this.f21588z = width;
            this.f21569A = height;
        }
        this.f21570B = requestParameters;
        mo18190a(requestParameters.getExtras());
        m18492c(requestParameters.getExt());
    }

    /* JADX INFO: renamed from: b */
    public void m18491b(boolean z) {
        this.f21571C = z;
    }

    /* JADX INFO: renamed from: a */
    public void m18480a(int i) {
        this.f21576H = i;
    }

    /* JADX INFO: renamed from: c */
    public void m18493c(boolean z) {
        this.f21579K = z;
    }

    /* JADX INFO: renamed from: d */
    public void m18494d(boolean z) {
        this.f21580L = z;
    }

    /* JADX INFO: renamed from: b */
    public void m18489b(Activity activity) {
        JSONObject jSONObject = new JSONObject();
        HashMap map = new HashMap();
        try {
            jSONObject.put("msg", "bindExpressActivity");
            map.put("activity", activity);
        } catch (JSONException e) {
            C5743bv.m18291a().m18296a(e);
        }
        m18192a(jSONObject, map);
    }

    /* JADX INFO: renamed from: a */
    public void m18481a(int i, int i2) {
        this.f21577I = i;
        this.f21578J = i2;
    }

    /* JADX INFO: renamed from: a */
    public ViewGroup m18479a(C5688a c5688a) {
        JSONObject jSONObject = new JSONObject();
        HashMap map = new HashMap();
        try {
            jSONObject.put("msg", "initExpressContainer");
            jSONObject.put("uniqueId", c5688a.m17827M());
        } catch (JSONException e) {
            C5743bv.m18291a().m18296a(e);
        }
        m18192a(jSONObject, map);
        Object obj = map.get("container");
        if (obj instanceof ViewGroup) {
            return (ViewGroup) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m18482a(ViewGroup viewGroup, C5688a c5688a) {
        JSONObject jSONObject = new JSONObject();
        HashMap map = new HashMap();
        try {
            jSONObject.put("msg", "renderExpressView");
            jSONObject.put("uniqueId", c5688a.m17827M());
            map.put("w", Integer.valueOf(this.f21577I));
            map.put(IAdInterListener.AdReqParam.HEIGHT, Integer.valueOf(this.f21578J));
            map.put("container", viewGroup);
        } catch (JSONException e) {
            C5743bv.m18291a().m18296a(e);
        }
        m18192a(jSONObject, map);
    }

    /* JADX INFO: renamed from: b */
    public void m18490b(ViewGroup viewGroup, C5688a c5688a) {
        JSONObject jSONObject = new JSONObject();
        HashMap map = new HashMap();
        try {
            jSONObject.put("msg", "destroyExpressView");
            jSONObject.put("uniqueId", c5688a.m17827M());
            map.put("container", viewGroup);
        } catch (JSONException e) {
            C5743bv.m18291a().m18296a(e);
        }
        m18192a(jSONObject, map);
    }

    /* JADX INFO: renamed from: a */
    public boolean m18488a(View view, C5688a c5688a, int i) {
        JSONObject jSONObject = new JSONObject();
        HashMap map = new HashMap();
        try {
            jSONObject.put("msg", "switchTheme");
            map.put("view", view);
            map.put("code", Integer.valueOf(i));
        } catch (JSONException e) {
            C5743bv.m18291a().m18296a(e);
        }
        m18192a(jSONObject, map);
        Object obj = map.get("result");
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        return false;
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: i */
    public void mo18215i(IOAdEvent iOAdEvent) {
        Map<String, Object> data;
        if (this.f21573E == null || iOAdEvent == null || this.f21582t == null || (data = iOAdEvent.getData()) == null) {
            return;
        }
        String str = (String) data.get("uniqueId");
        View view = (View) data.get("expressView");
        int iIntValue = ((Integer) data.get("viewWidth")).intValue();
        int iIntValue2 = ((Integer) data.get("viewHeight")).intValue();
        for (int i = 0; i < this.f21582t.size(); i++) {
            C5740bs c5740bs = (C5740bs) this.f21582t.get(i);
            if (TextUtils.equals(c5740bs.m18260a(), str)) {
                c5740bs.m18262a(view, iIntValue, iIntValue2);
            }
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: j */
    public void mo18217j(IOAdEvent iOAdEvent) {
        Map<String, Object> data;
        if (this.f21573E == null || iOAdEvent == null || this.f21582t == null || (data = iOAdEvent.getData()) == null) {
            return;
        }
        String str = (String) data.get("uniqueId");
        View view = (View) data.get("expressView");
        int iIntValue = ((Integer) data.get("error_code")).intValue();
        String str2 = (String) data.get("error_message");
        for (int i = 0; i < this.f21582t.size(); i++) {
            C5740bs c5740bs = (C5740bs) this.f21582t.get(i);
            if (TextUtils.equals(c5740bs.m18260a(), str)) {
                c5740bs.m18263a(view, str2, iIntValue);
            }
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: c */
    public void mo17935c(IOAdEvent iOAdEvent) {
        Map<String, Object> data;
        if (iOAdEvent == null || (data = iOAdEvent.getData()) == null) {
            return;
        }
        String str = (String) data.get("uniqueId");
        String str2 = (String) data.get("type");
        int i = 0;
        if (this.f21573E != null && this.f21582t != null) {
            while (i < this.f21582t.size()) {
                C5740bs c5740bs = (C5740bs) this.f21582t.get(i);
                if (TextUtils.equals(c5740bs.m18260a(), str)) {
                    if (TextUtils.equals("show", str2)) {
                        c5740bs.m18271d();
                    } else if (TextUtils.equals("click", str2)) {
                        Object obj = data.get("reason");
                        c5740bs.m18268b(obj instanceof String ? (String) obj : "");
                    } else if (TextUtils.equals("close", str2)) {
                        c5740bs.m18272e();
                    }
                }
                i++;
            }
            return;
        }
        if (this.f21581a != null) {
            while (i < this.f21581a.size()) {
                XAdNativeResponse xAdNativeResponse = (XAdNativeResponse) this.f21581a.get(i);
                if (TextUtils.equals(xAdNativeResponse.getUniqueId(), str)) {
                    if (TextUtils.equals("show", str2)) {
                        xAdNativeResponse.onDislikeShow();
                    } else if (TextUtils.equals("click", str2)) {
                        Object obj2 = data.get("reason");
                        xAdNativeResponse.onDislikeClick(obj2 instanceof String ? (String) obj2 : "");
                    } else if (TextUtils.equals("close", str2)) {
                        xAdNativeResponse.onDislikeClose();
                    }
                }
                i++;
            }
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: g */
    public void mo18208g(IOAdEvent iOAdEvent) {
        Map<String, Object> data;
        if (iOAdEvent == null || (data = iOAdEvent.getData()) == null) {
            return;
        }
        String str = (String) data.get("uniqueId");
        int i = 0;
        if (this.f21573E != null && this.f21582t != null) {
            while (i < this.f21582t.size()) {
                C5740bs c5740bs = (C5740bs) this.f21582t.get(i);
                if (TextUtils.equals(c5740bs.m18260a(), str)) {
                    c5740bs.m18264a(c5740bs);
                }
                i++;
            }
            return;
        }
        if (this.f21581a != null) {
            while (i < this.f21581a.size()) {
                XAdNativeResponse xAdNativeResponse = (XAdNativeResponse) this.f21581a.get(i);
                if (TextUtils.equals(xAdNativeResponse.getUniqueId(), str)) {
                    xAdNativeResponse.onAdClose(xAdNativeResponse);
                }
                i++;
            }
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: k */
    public void mo18219k(IOAdEvent iOAdEvent) {
        Map<String, Object> data;
        if (iOAdEvent == null || this.f21581a == null || (data = iOAdEvent.getData()) == null) {
            return;
        }
        String str = (String) data.get("uniqueId");
        String str2 = (String) data.get("type");
        for (int i = 0; i < this.f21581a.size(); i++) {
            XAdNativeResponse xAdNativeResponse = (XAdNativeResponse) this.f21581a.get(i);
            if (TextUtils.equals(xAdNativeResponse.getUniqueId(), str)) {
                if (TextUtils.equals("dismiss", str2)) {
                    xAdNativeResponse.onShakeViewDismiss();
                } else if (TextUtils.equals("coupon_float_dismiss", str2)) {
                    xAdNativeResponse.onCouponFloatDismiss();
                } else if (TextUtils.equals("e_commerce_dismiss", str2)) {
                    xAdNativeResponse.onECommerceDismiss();
                }
            }
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: l */
    public void mo18221l(IOAdEvent iOAdEvent) {
        Map<String, Object> data;
        if (iOAdEvent == null || this.f21581a == null || (data = iOAdEvent.getData()) == null) {
            return;
        }
        int code = iOAdEvent.getCode();
        String str = (String) data.remove("uniqueId");
        for (int i = 0; i < this.f21581a.size(); i++) {
            XAdNativeResponse xAdNativeResponse = (XAdNativeResponse) this.f21581a.get(i);
            if (TextUtils.equals(xAdNativeResponse.getUniqueId(), str)) {
                xAdNativeResponse.onAdEvent(code, data);
            }
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: b */
    public void mo17933b(IOAdEvent iOAdEvent) {
        if (this.f21575G == null || iOAdEvent == null || this.f21581a == null) {
            return;
        }
        String message = iOAdEvent.getMessage();
        for (int i = 0; i < this.f21581a.size(); i++) {
            XAdNativeResponse xAdNativeResponse = (XAdNativeResponse) this.f21581a.get(i);
            if (xAdNativeResponse.getUniqueId().equals(message)) {
                this.f21575G.mo17952a(xAdNativeResponse);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00aa  */
    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo18226q() {
        int i;
        int iOptInt;
        boolean zM18313b;
        JSONObject jSONObject;
        if (this.f21572D == null && this.f21573E == null && this.f21574F == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        C5720b c5720bM18151a = C5720b.m18151a(this.f21281p);
        HashSet hashSet = new HashSet();
        int i2 = 0;
        int i3 = 0;
        while (i3 < c5720bM18151a.m18152a().size()) {
            C5688a c5688a = c5720bM18151a.m18152a().get(i3);
            String strM17857m = c5688a.m17857m();
            if (c5688a.m17861q() == 1) {
                i = 1;
            } else {
                i = 3;
                if (c5688a.m17861q() == 2) {
                    if (strM17857m == null || strM17857m.equals("") || strM17857m.equals("null") || hashSet.contains(strM17857m)) {
                        i2 = 1;
                        i = 1;
                    } else {
                        hashSet.add(strM17857m);
                        if (!C5744bw.m18312a(this.f21274i, strM17857m)) {
                            i = 2;
                        }
                    }
                } else if (c5688a.m17861q() == 512) {
                    try {
                        jSONObject = new JSONObject(c5688a.m17862r());
                        iOptInt = jSONObject.optInt("fb_act", i2);
                    } catch (Throwable unused) {
                        iOptInt = 0;
                    }
                    try {
                        zM18313b = C5744bw.m18313b(this.f21274i, jSONObject.optString(UTDataCollectorNodeColumn.PAGE, ""));
                    } catch (Throwable unused2) {
                        zM18313b = false;
                    }
                    if (!zM18313b) {
                        if (iOptInt == 1 || iOptInt != 2) {
                            i = 1;
                        } else if (TextUtils.isEmpty(strM17857m) || !C5744bw.m18312a(this.f21274i, strM17857m)) {
                            i = 2;
                        }
                    }
                    i2 = 0;
                }
            }
            if (i2 == 0) {
                if (this.f21572D != null) {
                    XAdNativeResponse xAdNativeResponse = new XAdNativeResponse(this.f21274i, this, c5688a);
                    xAdNativeResponse.setIsDownloadApp(i == 2);
                    xAdNativeResponse.setAdActionType(i);
                    arrayList.add(xAdNativeResponse);
                } else if (this.f21573E != null) {
                    C5740bs c5740bs = new C5740bs(this.f21274i, this, c5688a);
                    c5740bs.m18261a(i);
                    arrayList2.add(c5740bs);
                } else if (this.f21574F != null) {
                    arrayList3.add(new XAdEntryResponse(this.f21274i, this, c5688a));
                }
            }
            i3++;
            i2 = 0;
        }
        C5796g.a aVar = this.f21572D;
        if (aVar != null) {
            this.f21581a = arrayList;
            aVar.mo17912a(arrayList);
            return;
        }
        BaiduNativeManager.ExpressAdListener expressAdListener = this.f21573E;
        if (expressAdListener != null) {
            this.f21582t = arrayList2;
            expressAdListener.onNativeLoad(arrayList2);
            return;
        }
        BaiduNativeManager.EntryAdListener entryAdListener = this.f21574F;
        if (entryAdListener != null) {
            this.f21583u = arrayList3;
            entryAdListener.onNativeLoad(arrayList3);
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: a */
    public void mo17931a(String str, int i, String str2) {
        if (this.f21572D != null) {
            XAdNativeResponse xAdNativeResponse = new XAdNativeResponse(this.f21274i, this, null);
            xAdNativeResponse.setNoAdUniqueId(str2);
            this.f21572D.mo17914b(i, str, xAdNativeResponse);
        }
        if (this.f21573E != null) {
            C5740bs c5740bs = new C5740bs(this.f21274i, this, null);
            c5740bs.m18265a(str2);
            this.f21573E.onNativeFail(i, str, c5740bs);
        }
        BaiduNativeManager.EntryAdListener entryAdListener = this.f21574F;
        if (entryAdListener != null) {
            entryAdListener.onNativeFail(i, str);
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: a */
    public void mo17926a(int i, String str, String str2) {
        if (this.f21572D != null) {
            XAdNativeResponse xAdNativeResponse = new XAdNativeResponse(this.f21274i, this, null);
            xAdNativeResponse.setNoAdUniqueId(str2);
            this.f21572D.mo17909a(i, str, xAdNativeResponse);
        }
        if (this.f21573E != null) {
            C5740bs c5740bs = new C5740bs(this.f21274i, this, null);
            c5740bs.m18265a(str2);
            this.f21573E.onNoAd(i, str, c5740bs);
        }
        BaiduNativeManager.EntryAdListener entryAdListener = this.f21574F;
        if (entryAdListener != null) {
            entryAdListener.onNoAd(i, str);
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: e */
    public void mo18204e(IOAdEvent iOAdEvent) {
        String message = iOAdEvent.getMessage();
        int i = 0;
        if (this.f21572D != null && !TextUtils.isEmpty(message) && this.f21581a != null) {
            while (i < this.f21581a.size()) {
                XAdNativeResponse xAdNativeResponse = (XAdNativeResponse) this.f21581a.get(i);
                if (xAdNativeResponse.getUniqueId().equals(message)) {
                    this.f21572D.mo17910a(xAdNativeResponse);
                }
                i++;
            }
            return;
        }
        if (this.f21573E != null && !TextUtils.isEmpty(message) && this.f21582t != null) {
            while (i < this.f21582t.size()) {
                C5740bs c5740bs = (C5740bs) this.f21582t.get(i);
                if (TextUtils.equals(message, c5740bs.m18260a())) {
                    c5740bs.m18270c();
                }
                i++;
            }
            return;
        }
        if (this.f21574F == null || TextUtils.isEmpty(message) || this.f21583u == null) {
            return;
        }
        while (i < this.f21583u.size()) {
            XAdEntryResponse xAdEntryResponse = (XAdEntryResponse) this.f21583u.get(i);
            if (TextUtils.equals(message, xAdEntryResponse.getUniqueId())) {
                xAdEntryResponse.onADExposed();
            }
            i++;
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: f */
    public void mo18206f(IOAdEvent iOAdEvent) {
        if (iOAdEvent == null) {
            return;
        }
        Map<String, Object> data = iOAdEvent.getData();
        int i = 0;
        if (this.f21572D != null && data != null && this.f21581a != null) {
            String str = (String) data.get("instanceInfo");
            while (i < this.f21581a.size()) {
                XAdNativeResponse xAdNativeResponse = (XAdNativeResponse) this.f21581a.get(i);
                if (xAdNativeResponse != null && xAdNativeResponse.getUniqueId().equals(str)) {
                    this.f21572D.mo17911a(xAdNativeResponse, Integer.parseInt((String) data.get("showState")));
                }
                i++;
            }
            return;
        }
        if (this.f21574F == null || data == null || this.f21583u == null) {
            return;
        }
        String str2 = (String) data.get("instanceInfo");
        while (i < this.f21583u.size()) {
            XAdEntryResponse xAdEntryResponse = (XAdEntryResponse) this.f21583u.get(i);
            if (xAdEntryResponse != null && xAdEntryResponse.getUniqueId().equals(str2)) {
                xAdEntryResponse.onADExposureFailed(Integer.parseInt((String) data.get("showState")));
            }
            i++;
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: h */
    public void mo18211h(IOAdEvent iOAdEvent) {
        String message = iOAdEvent.getMessage();
        int i = 0;
        if (this.f21572D != null && !TextUtils.isEmpty(message) && this.f21581a != null) {
            while (i < this.f21581a.size()) {
                XAdNativeResponse xAdNativeResponse = (XAdNativeResponse) this.f21581a.get(i);
                if (xAdNativeResponse.getUniqueId().equals(message)) {
                    this.f21572D.mo17915b(xAdNativeResponse);
                }
                i++;
            }
            return;
        }
        if (this.f21573E != null && !TextUtils.isEmpty(message) && this.f21582t != null) {
            while (i < this.f21582t.size()) {
                C5740bs c5740bs = (C5740bs) this.f21582t.get(i);
                if (TextUtils.equals(message, c5740bs.m18260a())) {
                    c5740bs.m18267b();
                }
                i++;
            }
            return;
        }
        if (this.f21574F == null || TextUtils.isEmpty(message) || this.f21583u == null) {
            return;
        }
        while (i < this.f21583u.size()) {
            XAdEntryResponse xAdEntryResponse = (XAdEntryResponse) this.f21583u.get(i);
            if (TextUtils.equals(message, xAdEntryResponse.getUniqueId())) {
                xAdEntryResponse.onAdClick();
            }
            i++;
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: d */
    public void mo17936d() {
        C5796g.a aVar = this.f21572D;
        if (aVar != null) {
            aVar.mo17908a();
            return;
        }
        BaiduNativeManager.ExpressAdListener expressAdListener = this.f21573E;
        if (expressAdListener != null) {
            expressAdListener.onLpClosed();
            return;
        }
        BaiduNativeManager.EntryAdListener entryAdListener = this.f21574F;
        if (entryAdListener != null) {
            entryAdListener.onLpClosed();
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: b */
    public void mo17932b() {
        C5796g.a aVar = this.f21572D;
        if (aVar != null) {
            aVar.mo17913b();
            return;
        }
        BaiduNativeManager.ExpressAdListener expressAdListener = this.f21573E;
        if (expressAdListener != null) {
            expressAdListener.onVideoDownloadSuccess();
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: c */
    public void mo17934c() {
        C5796g.a aVar = this.f21572D;
        if (aVar != null) {
            aVar.mo17916c();
            return;
        }
        BaiduNativeManager.ExpressAdListener expressAdListener = this.f21573E;
        if (expressAdListener != null) {
            expressAdListener.onVideoDownloadFailed();
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: d */
    public void mo18203d(String str) {
        if (!TextUtils.isEmpty(str) && this.f21581a != null) {
            for (int i = 0; i < this.f21581a.size(); i++) {
                XAdNativeResponse xAdNativeResponse = (XAdNativeResponse) this.f21581a.get(i);
                if (xAdNativeResponse.getUniqueId().equals(str)) {
                    xAdNativeResponse.onAdUnionClick();
                }
            }
        }
        if (!TextUtils.isEmpty(str) && this.f21582t != null) {
            for (int i2 = 0; i2 < this.f21582t.size(); i2++) {
                C5740bs c5740bs = (C5740bs) this.f21582t.get(i2);
                if (TextUtils.equals(str, c5740bs.m18260a())) {
                    c5740bs.m18273f();
                }
            }
        }
        if (TextUtils.isEmpty(str) || this.f21583u == null) {
            return;
        }
        for (int i3 = 0; i3 < this.f21583u.size(); i3++) {
            XAdEntryResponse xAdEntryResponse = (XAdEntryResponse) this.f21583u.get(i3);
            if (TextUtils.equals(str, xAdEntryResponse.getUniqueId())) {
                xAdEntryResponse.onAdUnionClick();
            }
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: e */
    public void mo18205e(String str) {
        if (!TextUtils.isEmpty(str) && this.f21581a != null) {
            for (int i = 0; i < this.f21581a.size(); i++) {
                XAdNativeResponse xAdNativeResponse = (XAdNativeResponse) this.f21581a.get(i);
                if (xAdNativeResponse.getUniqueId().equals(str)) {
                    xAdNativeResponse.onADPrivacyClick();
                }
            }
        }
        if (TextUtils.isEmpty(str) || this.f21582t == null) {
            return;
        }
        for (int i2 = 0; i2 < this.f21582t.size(); i2++) {
            C5740bs c5740bs = (C5740bs) this.f21582t.get(i2);
            if (TextUtils.equals(str, c5740bs.m18260a())) {
                c5740bs.m18274g();
            }
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: f */
    public void mo18207f(String str) {
        if (!TextUtils.isEmpty(str) && this.f21581a != null) {
            for (int i = 0; i < this.f21581a.size(); i++) {
                XAdNativeResponse xAdNativeResponse = (XAdNativeResponse) this.f21581a.get(i);
                if (xAdNativeResponse.getUniqueId().equals(str)) {
                    xAdNativeResponse.onADFunctionClick();
                }
            }
        }
        if (TextUtils.isEmpty(str) || this.f21582t == null) {
            return;
        }
        for (int i2 = 0; i2 < this.f21582t.size(); i2++) {
            C5740bs c5740bs = (C5740bs) this.f21582t.get(i2);
            if (TextUtils.equals(str, c5740bs.m18260a())) {
                c5740bs.m18275h();
            }
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: a */
    public void mo18188a(String str, boolean z) {
        if (!TextUtils.isEmpty(str) && this.f21581a != null) {
            for (int i = 0; i < this.f21581a.size(); i++) {
                XAdNativeResponse xAdNativeResponse = (XAdNativeResponse) this.f21581a.get(i);
                if (xAdNativeResponse.getUniqueId().equals(str)) {
                    xAdNativeResponse.onADPermissionShow(z);
                }
            }
        }
        if (TextUtils.isEmpty(str) || this.f21582t == null) {
            return;
        }
        for (int i2 = 0; i2 < this.f21582t.size(); i2++) {
            C5740bs c5740bs = (C5740bs) this.f21582t.get(i2);
            if (TextUtils.equals(str, c5740bs.m18260a())) {
                c5740bs.m18266a(z);
            }
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: b */
    public void mo18200b(String str, boolean z) {
        if (!TextUtils.isEmpty(str) && this.f21581a != null) {
            for (int i = 0; i < this.f21581a.size(); i++) {
                XAdNativeResponse xAdNativeResponse = (XAdNativeResponse) this.f21581a.get(i);
                if (xAdNativeResponse.getUniqueId().equals(str)) {
                    xAdNativeResponse.onAdDownloadWindow(z);
                }
            }
        }
        if (TextUtils.isEmpty(str) || this.f21582t == null) {
            return;
        }
        for (int i2 = 0; i2 < this.f21582t.size(); i2++) {
            C5740bs c5740bs = (C5740bs) this.f21582t.get(i2);
            if (TextUtils.equals(str, c5740bs.m18260a())) {
                c5740bs.m18269b(z);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public RequestParameters m18496f() {
        return this.f21570B;
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: a */
    public void mo18190a(Map<String, String> map) {
        int length;
        if (map == null || map.isEmpty()) {
            return;
        }
        HashMap map2 = new HashMap(map);
        HashMap<String, String> map3 = new HashMap<>();
        int i = 0;
        for (String str : ArticleInfo.PREDEFINED_KEYS) {
            if (map2.containsKey(str)) {
                String str2 = (String) map2.remove(str);
                if (!TextUtils.isEmpty(str2) && (length = str2.length() + i) < 150) {
                    map3.put(str, str2);
                    i = length;
                }
            }
        }
        for (String str3 : ArticleInfo.PREDEFINED_KEYS_UNLIMITED) {
            if (map2.containsKey(str3)) {
                String str4 = (String) map2.remove(str3);
                if (!TextUtils.isEmpty(str4)) {
                    map3.put(str3, str4);
                }
            }
        }
        if (!map2.isEmpty()) {
            for (String str5 : map2.keySet()) {
                if (!TextUtils.isEmpty(str5)) {
                    String str6 = (String) map2.get(str5);
                    if (!TextUtils.isEmpty(str6)) {
                        int length2 = i + str5.length() + str6.length();
                        if (length2 >= 150) {
                            break;
                        }
                        map3.put("c_" + str5, str6);
                        i = length2 + 2;
                    } else {
                        continue;
                    }
                }
            }
        }
        this.f21280o = map3;
    }

    /* JADX INFO: renamed from: c */
    public void m18492c(Map<String, String> map) {
        try {
            HashMap<String, String> mapM18587a = C5802m.m18587a(map);
            if (this.f21280o == null) {
                this.f21280o = new HashMap<>();
            }
            if (mapM18587a.isEmpty()) {
                return;
            }
            for (String str : mapM18587a.keySet()) {
                if (!TextUtils.isEmpty(str)) {
                    String str2 = mapM18587a.get(str);
                    if (!TextUtils.isEmpty(str2)) {
                        this.f21280o.put(str, str2);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: j */
    public JSONObject mo18216j() {
        this.f21284s = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(IAdInterListener.AdReqParam.PROD, this.f21586x);
            this.f21278m.createProdHandler(jSONObject2);
            this.f21278m.setAdContainer(this.f21273h);
            m18222m();
            jSONObject.put(IAdInterListener.AdReqParam.PROD, this.f21586x);
            jSONObject.put(IAdInterListener.AdReqParam.APID, this.f21587y);
            if (C5773cs.m18423a().m18431b()) {
                jSONObject.put(IAdInterListener.AdReqParam.FET, "ANTI,MSSP,VIDEO,NMON,HTML");
            } else {
                jSONObject.put(IAdInterListener.AdReqParam.FET, "ANTI,MSSP,VIDEO,NMON,HTML,CLICK2VIDEO");
            }
            jSONObject.put("n", "1");
            if (!TextUtils.isEmpty(this.f21282q)) {
                jSONObject.put("appid", this.f21282q);
            }
            if ("video".equals(this.f21586x)) {
                jSONObject.put("at", "10");
                jSONObject.put(IAdInterListener.AdReqParam.MIME_TYPE, "video/mp4,image/jpg,image/gif,image/png");
                jSONObject.put(IAdInterListener.AdReqParam.FET, "ANTI,HTML,MSSP,VIDEO,NMON");
            } else {
                jSONObject.put("at", "2");
            }
            jSONObject.put("w", "" + this.f21588z);
            jSONObject.put(IAdInterListener.AdReqParam.HEIGHT, "" + this.f21569A);
            jSONObject.put("msa", this.f21579K ? 16527 : MediaPlayer.MEDIA_PLAYER_OPTION_SEEK_END_ENABLE);
            jSONObject = C5802m.m18592a(jSONObject, m18196b(this.f21280o));
            jSONObject.put("opt", this.f21576H);
            if (this.f21576H == 0) {
                jSONObject.put("optn", 1);
            }
            m18201b(jSONObject);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject;
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: k */
    public JSONObject mo18218k() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("timeout", this.f21584v);
            jSONObject.put("isCacheVideo", this.f21585w);
            jSONObject.put("cacheVideoOnlyWifi", this.f21571C);
            RequestParameters requestParameters = this.f21570B;
            jSONObject.put("appConfirmPolicy", requestParameters == null ? 1 : requestParameters.getAPPConfirmPolicy());
            jSONObject.put("reward_on_downloaded", this.f21580L);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: g */
    public String m18497g() {
        return this.f21587y;
    }
}
