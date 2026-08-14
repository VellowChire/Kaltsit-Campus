package com.beizi.fusion;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.anythink.core.basead.p104a.C4468e;
import com.beizi.fusion.C6557rn;
import com.beizi.fusion.unified.BZUnifiedAdDownloadAppInfo;
import com.beizi.fusion.unified.BZUnifiedAdImageInfo;
import com.beizi.fusion.unified.BZUnifiedAdResponse;
import com.beizi.fusion.unified.BZUnifiedAdTemplateBeanModel;
import com.beizi.fusion.unified.BZUnifiedAdVideoInfo;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.mj */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6398mj extends AbstractC6354l3 {

    /* JADX INFO: renamed from: P */
    private InterfaceC6370lj f25209P;

    /* JADX INFO: renamed from: Q */
    private C6160e5 f25210Q;

    /* JADX INFO: renamed from: com.beizi.fusion.mj$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f25211a;

        public a(View view) {
            this.f25211a = view;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            try {
                View view = this.f25211a;
                if (view == null) {
                    return true;
                }
                view.getViewTreeObserver().removeOnPreDrawListener(this);
                C6398mj.this.m23013a(this.f25211a);
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                return true;
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.mj$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f25213a;

        /* JADX INFO: renamed from: com.beizi.fusion.mj$b$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements InterfaceC6096bo {

            /* JADX INFO: renamed from: com.beizi.fusion.mj$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
            public class RunnableC25935a implements Runnable {
                public RunnableC25935a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (C6398mj.this.f25209P != null) {
                        C6398mj.this.f25209P.onAdShown();
                    }
                }
            }

            public a() {
            }

            @Override // com.beizi.fusion.InterfaceC6096bo
            /* JADX INFO: renamed from: a */
            public void mo20271a() {
                try {
                    if (C6398mj.this.f24922c != null) {
                        Log.e("BeiZisAd", "enter BeiZi ad show");
                        C6557rn c6557rn = C6398mj.this.f24922c;
                        b bVar = b.this;
                        c6557rn.m24289f(bVar.f25213a, C6398mj.this.f24931l);
                        if (C6398mj.this.f24939t) {
                            C6398mj.this.f24940u = true;
                            C6649v3.m24935b().m24939a(C6398mj.this.f24937r);
                        }
                        b.this.f25213a.post(new RunnableC25935a());
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        public b(View view) {
            this.f25213a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (C6398mj.this.f25209P == null || C6398mj.this.f24922c == null) {
                    return;
                }
                C6398mj.this.f25210Q = new C6160e5(this.f25213a, new a());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.mj$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f25217a;

        public c(int i) {
            this.f25217a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            C6398mj.this.f25209P.onAdFailed(this.f25217a);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.mj$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d implements BZUnifiedAdResponse {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C6557rn f25219a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ BZUnifiedAdTemplateBeanModel f25220b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f25221c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ String f25222d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ String f25223e;

        public d(C6557rn c6557rn, BZUnifiedAdTemplateBeanModel bZUnifiedAdTemplateBeanModel, String str, String str2, String str3) {
            this.f25219a = c6557rn;
            this.f25220b = bZUnifiedAdTemplateBeanModel;
            this.f25221c = str;
            this.f25222d = str2;
            this.f25223e = str3;
        }

        @Override // com.beizi.fusion.unified.BZUnifiedAdResponse
        public String getActionText() {
            BZUnifiedAdTemplateBeanModel bZUnifiedAdTemplateBeanModel = this.f25220b;
            if (bZUnifiedAdTemplateBeanModel != null) {
                return bZUnifiedAdTemplateBeanModel.getActionText();
            }
            return null;
        }

        @Override // com.beizi.fusion.unified.BZUnifiedAdResponse
        public String getAdBrand() {
            BZUnifiedAdTemplateBeanModel bZUnifiedAdTemplateBeanModel = this.f25220b;
            if (bZUnifiedAdTemplateBeanModel != null) {
                return bZUnifiedAdTemplateBeanModel.getAdBrand();
            }
            return null;
        }

        @Override // com.beizi.fusion.unified.BZUnifiedAdResponse
        public String getCreativeId() {
            BZUnifiedAdTemplateBeanModel bZUnifiedAdTemplateBeanModel = this.f25220b;
            if (bZUnifiedAdTemplateBeanModel != null) {
                return bZUnifiedAdTemplateBeanModel.getCreativeId();
            }
            return null;
        }

        @Override // com.beizi.fusion.unified.BZUnifiedAdResponse
        public String getDeeplink() {
            return this.f25221c;
        }

        @Override // com.beizi.fusion.unified.BZUnifiedAdResponse
        public String getDesc() {
            BZUnifiedAdTemplateBeanModel bZUnifiedAdTemplateBeanModel = this.f25220b;
            if (bZUnifiedAdTemplateBeanModel != null) {
                return bZUnifiedAdTemplateBeanModel.getDesc();
            }
            return null;
        }

        @Override // com.beizi.fusion.unified.BZUnifiedAdResponse
        public BZUnifiedAdDownloadAppInfo getDownloadAppInfo() {
            if (!C6398mj.this.f24923d || this.f25219a == null) {
                return null;
            }
            BZUnifiedAdDownloadAppInfo bZUnifiedAdDownloadAppInfo = new BZUnifiedAdDownloadAppInfo();
            bZUnifiedAdDownloadAppInfo.setAppName(this.f25219a.m24296j());
            bZUnifiedAdDownloadAppInfo.setAppVersion(this.f25219a.m24307q());
            bZUnifiedAdDownloadAppInfo.setAppDeveloper(this.f25219a.m24298k());
            String strM24303o = this.f25219a.m24303o();
            if (TextUtils.isEmpty(strM24303o)) {
                bZUnifiedAdDownloadAppInfo.setAppPermission(this.f25219a.m24302n());
            } else {
                bZUnifiedAdDownloadAppInfo.setAppPermission(strM24303o);
            }
            bZUnifiedAdDownloadAppInfo.setAppPrivacy(this.f25219a.m24305p());
            bZUnifiedAdDownloadAppInfo.setAppIntro(this.f25219a.m24309r());
            return bZUnifiedAdDownloadAppInfo;
        }

        @Override // com.beizi.fusion.unified.BZUnifiedAdResponse
        public String getDownloadUrl() {
            return this.f25222d;
        }

        @Override // com.beizi.fusion.unified.BZUnifiedAdResponse
        public int getEcpm() {
            try {
                return Integer.parseInt(this.f25219a.m24253V());
            } catch (Exception e) {
                e.printStackTrace();
                return 0;
            }
        }

        @Override // com.beizi.fusion.unified.BZUnifiedAdResponse
        public BZUnifiedAdImageInfo getIcon() {
            BZUnifiedAdTemplateBeanModel bZUnifiedAdTemplateBeanModel = this.f25220b;
            if (bZUnifiedAdTemplateBeanModel != null) {
                return bZUnifiedAdTemplateBeanModel.getIcon();
            }
            return null;
        }

        @Override // com.beizi.fusion.unified.BZUnifiedAdResponse
        public BZUnifiedAdImageInfo getImage() {
            BZUnifiedAdTemplateBeanModel bZUnifiedAdTemplateBeanModel = this.f25220b;
            if (bZUnifiedAdTemplateBeanModel != null) {
                return bZUnifiedAdTemplateBeanModel.getImage();
            }
            return null;
        }

        @Override // com.beizi.fusion.unified.BZUnifiedAdResponse
        public List getImageList() {
            BZUnifiedAdTemplateBeanModel bZUnifiedAdTemplateBeanModel = this.f25220b;
            if (bZUnifiedAdTemplateBeanModel != null) {
                return bZUnifiedAdTemplateBeanModel.getImageList();
            }
            return null;
        }

        @Override // com.beizi.fusion.unified.BZUnifiedAdResponse
        public int getImageMode() {
            BZUnifiedAdTemplateBeanModel bZUnifiedAdTemplateBeanModel = this.f25220b;
            if (bZUnifiedAdTemplateBeanModel == null) {
                return -1;
            }
            if (bZUnifiedAdTemplateBeanModel.getVideo() != null) {
                return 3;
            }
            if (this.f25220b.getImageList() == null || this.f25220b.getImageList().size() <= 1) {
                return this.f25220b.getImage() != null ? 1 : -1;
            }
            return 2;
        }

        @Override // com.beizi.fusion.unified.BZUnifiedAdResponse
        public int getInteractionType() {
            if (!TextUtils.isEmpty(this.f25221c)) {
                return 1;
            }
            if (!TextUtils.isEmpty(this.f25222d) && this.f25222d.contains(C4468e.f10428e)) {
                return 1;
            }
            if (C6398mj.this.f24923d && !TextUtils.isEmpty(this.f25222d) && this.f25222d.startsWith("http")) {
                return 2;
            }
            return !TextUtils.isEmpty(this.f25223e) ? 3 : 0;
        }

        @Override // com.beizi.fusion.unified.BZUnifiedAdResponse
        public String getLandingPage() {
            return this.f25223e;
        }

        @Override // com.beizi.fusion.unified.BZUnifiedAdResponse
        public BZUnifiedAdImageInfo getLogo() {
            C6557rn c6557rn = this.f25219a;
            if (c6557rn == null) {
                return null;
            }
            C6557rn.e eVarM24240I = c6557rn.m24240I();
            BZUnifiedAdImageInfo bZUnifiedAdImageInfo = new BZUnifiedAdImageInfo();
            if (eVarM24240I != null) {
                bZUnifiedAdImageInfo.setUrl(eVarM24240I.m24324a());
            }
            return bZUnifiedAdImageInfo;
        }

        @Override // com.beizi.fusion.unified.BZUnifiedAdResponse
        public String getTitle() {
            BZUnifiedAdTemplateBeanModel bZUnifiedAdTemplateBeanModel = this.f25220b;
            if (bZUnifiedAdTemplateBeanModel != null) {
                return bZUnifiedAdTemplateBeanModel.getTitle();
            }
            return null;
        }

        @Override // com.beizi.fusion.unified.BZUnifiedAdResponse
        public BZUnifiedAdVideoInfo getVideo() {
            BZUnifiedAdTemplateBeanModel bZUnifiedAdTemplateBeanModel = this.f25220b;
            if (bZUnifiedAdTemplateBeanModel != null) {
                return bZUnifiedAdTemplateBeanModel.getVideo();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.mj$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class e implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ BZUnifiedAdResponse f25225a;

        public e(BZUnifiedAdResponse bZUnifiedAdResponse) {
            this.f25225a = bZUnifiedAdResponse;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C6398mj.this.f25209P != null) {
                Log.e("BeiZisAd", "enter BeiZi ad load");
                C6398mj.this.f25209P.onAdLoaded(this.f25225a);
            }
        }
    }

    public C6398mj(Context context, String str, EnumC6691wh enumC6691wh) {
        super(context, str, enumC6691wh);
    }

    /* JADX INFO: renamed from: g */
    private BZUnifiedAdTemplateBeanModel m23022g(String str) {
        String str2;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONArray jSONArrayOptJSONArray;
        String str3;
        JSONObject jSONObjectOptJSONObject3;
        String str4 = RemoteMessageConst.Notification.ICON;
        try {
            if (TextUtils.isEmpty(str) || !str.startsWith("{")) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str);
            BZUnifiedAdTemplateBeanModel bZUnifiedAdTemplateBeanModel = new BZUnifiedAdTemplateBeanModel();
            if (jSONObject.has("creativeId")) {
                bZUnifiedAdTemplateBeanModel.setCreativeId(jSONObject.optString("creativeId"));
            }
            if (jSONObject.has("adBrand")) {
                bZUnifiedAdTemplateBeanModel.setAdBrand(jSONObject.optString("adBrand"));
            }
            if (jSONObject.has("title")) {
                bZUnifiedAdTemplateBeanModel.setTitle(jSONObject.optString("title"));
            }
            if (jSONObject.has("desc")) {
                bZUnifiedAdTemplateBeanModel.setDesc(jSONObject.optString("desc"));
            }
            if (jSONObject.has("actionText")) {
                bZUnifiedAdTemplateBeanModel.setActionText(jSONObject.optString("actionText"));
            }
            if (jSONObject.has("image") && (jSONObjectOptJSONObject3 = jSONObject.optJSONObject("image")) != null) {
                BZUnifiedAdImageInfo bZUnifiedAdImageInfo = new BZUnifiedAdImageInfo();
                if (jSONObjectOptJSONObject3.has("width")) {
                    bZUnifiedAdImageInfo.setWidth(jSONObjectOptJSONObject3.optInt("width"));
                }
                if (jSONObjectOptJSONObject3.has("height")) {
                    bZUnifiedAdImageInfo.setHeight(jSONObjectOptJSONObject3.optInt("height"));
                }
                if (jSONObjectOptJSONObject3.has("url")) {
                    bZUnifiedAdImageInfo.setUrl(jSONObjectOptJSONObject3.optString("url"));
                }
                bZUnifiedAdTemplateBeanModel.setImage(bZUnifiedAdImageInfo);
            }
            if (!jSONObject.has("imageList") || (jSONArrayOptJSONArray = jSONObject.optJSONArray("imageList")) == null || jSONArrayOptJSONArray.length() <= 0) {
                str2 = RemoteMessageConst.Notification.ICON;
            } else {
                ArrayList arrayList = new ArrayList();
                int i = 0;
                while (i < jSONArrayOptJSONArray.length()) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                    JSONArray jSONArray = jSONArrayOptJSONArray;
                    BZUnifiedAdImageInfo bZUnifiedAdImageInfo2 = new BZUnifiedAdImageInfo();
                    if (jSONObject2.has("width")) {
                        str3 = str4;
                        bZUnifiedAdImageInfo2.setWidth(jSONObject2.optInt("width"));
                    } else {
                        str3 = str4;
                    }
                    if (jSONObject2.has("height")) {
                        bZUnifiedAdImageInfo2.setHeight(jSONObject2.optInt("height"));
                    }
                    if (jSONObject2.has("url")) {
                        bZUnifiedAdImageInfo2.setUrl(jSONObject2.optString("url"));
                    }
                    arrayList.add(bZUnifiedAdImageInfo2);
                    i++;
                    jSONArrayOptJSONArray = jSONArray;
                    str4 = str3;
                }
                str2 = str4;
                bZUnifiedAdTemplateBeanModel.setImageList(arrayList);
            }
            if (jSONObject.has("video") && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("video")) != null) {
                BZUnifiedAdVideoInfo bZUnifiedAdVideoInfo = new BZUnifiedAdVideoInfo();
                if (jSONObjectOptJSONObject2.has("coverWidth")) {
                    bZUnifiedAdVideoInfo.setCoverWidth(jSONObjectOptJSONObject2.optInt("coverWidth"));
                }
                if (jSONObjectOptJSONObject2.has("coverHeight")) {
                    bZUnifiedAdVideoInfo.setCoverHeight(jSONObjectOptJSONObject2.optInt("coverHeight"));
                }
                if (jSONObjectOptJSONObject2.has("coverUrl")) {
                    bZUnifiedAdVideoInfo.setCoverUrl(jSONObjectOptJSONObject2.optString("coverUrl"));
                }
                if (jSONObjectOptJSONObject2.has("coverHeight")) {
                    bZUnifiedAdVideoInfo.setCoverHeight(jSONObjectOptJSONObject2.optInt("coverHeight"));
                }
                if (jSONObjectOptJSONObject2.has("url")) {
                    bZUnifiedAdVideoInfo.setUrl(jSONObjectOptJSONObject2.optString("url"));
                }
                if (jSONObjectOptJSONObject2.has("duration")) {
                    bZUnifiedAdVideoInfo.setDuration(jSONObjectOptJSONObject2.optInt("duration"));
                }
                if (jSONObjectOptJSONObject2.has(CommonCode.MapKey.HAS_RESOLUTION)) {
                    bZUnifiedAdVideoInfo.setResolution(jSONObjectOptJSONObject2.optString(CommonCode.MapKey.HAS_RESOLUTION));
                }
                bZUnifiedAdTemplateBeanModel.setVideo(bZUnifiedAdVideoInfo);
            }
            String str5 = str2;
            if (jSONObject.has(str5) && (jSONObjectOptJSONObject = jSONObject.optJSONObject(str5)) != null) {
                BZUnifiedAdImageInfo bZUnifiedAdImageInfo3 = new BZUnifiedAdImageInfo();
                if (jSONObjectOptJSONObject.has("width")) {
                    bZUnifiedAdImageInfo3.setWidth(jSONObjectOptJSONObject.optInt("width"));
                }
                if (jSONObjectOptJSONObject.has("height")) {
                    bZUnifiedAdImageInfo3.setHeight(jSONObjectOptJSONObject.optInt("height"));
                }
                if (jSONObjectOptJSONObject.has("url")) {
                    bZUnifiedAdImageInfo3.setUrl(jSONObjectOptJSONObject.optString("url"));
                }
                bZUnifiedAdTemplateBeanModel.setIcon(bZUnifiedAdImageInfo3);
            }
            if ((bZUnifiedAdTemplateBeanModel.getImageList() == null || bZUnifiedAdTemplateBeanModel.getImageList().size() <= 1) && bZUnifiedAdTemplateBeanModel.getImage() == null) {
                if (bZUnifiedAdTemplateBeanModel.getVideo() == null) {
                    return null;
                }
            }
            return bZUnifiedAdTemplateBeanModel;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m23027b(View view) {
        if (view == null) {
            return;
        }
        try {
            view.getViewTreeObserver().addOnPreDrawListener(new a(view));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.beizi.fusion.AbstractC6354l3
    /* JADX INFO: renamed from: d */
    public void mo19533d() {
        super.mo19533d();
        C6160e5 c6160e5 = this.f25210Q;
        if (c6160e5 != null) {
            c6160e5.m20991a();
        }
        this.f25210Q = null;
    }

    /* JADX INFO: renamed from: a */
    public void m23026a(InterfaceC6370lj interfaceC6370lj) {
        this.f25209P = interfaceC6370lj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m23013a(View view) {
        if (view == null) {
            return;
        }
        view.post(new b(view));
    }

    /* JADX INFO: renamed from: a */
    public void m23025a(ViewGroup viewGroup, C6342kj c6342kj) {
        try {
            if (this.f25209P != null && viewGroup != null && c6342kj != null) {
                int iM22577a = c6342kj.m22577a();
                C6557rn c6557rn = this.f24922c;
                if (c6557rn == null) {
                    return;
                }
                c6557rn.m24286e(this.f24918N);
                this.f24922c.m24278c(true);
                C6245h5 c6245h5 = new C6245h5();
                if (!TextUtils.isEmpty(c6342kj.m22584d())) {
                    c6245h5.m21776g(c6342kj.m22584d());
                }
                if (!TextUtils.isEmpty(c6342kj.m22586e())) {
                    c6245h5.m21778h(c6342kj.m22586e());
                }
                if (!TextUtils.isEmpty(c6342kj.m22580b())) {
                    c6245h5.m21772e(c6342kj.m22580b());
                }
                if (!TextUtils.isEmpty(c6342kj.m22582c())) {
                    c6245h5.m21774f(c6342kj.m22582c());
                }
                if (!TextUtils.isEmpty(c6342kj.m22592h())) {
                    c6245h5.m21768c(c6342kj.m22592h());
                }
                if (!TextUtils.isEmpty(c6342kj.m22594i())) {
                    c6245h5.m21770d(c6342kj.m22594i());
                }
                if (!TextUtils.isEmpty(c6342kj.m22588f())) {
                    c6245h5.m21764a(c6342kj.m22588f());
                }
                if (!TextUtils.isEmpty(c6342kj.m22590g())) {
                    c6245h5.m21766b(c6342kj.m22590g());
                }
                this.f24922c.m24261a(viewGroup, c6245h5, String.valueOf(System.currentTimeMillis()), String.valueOf(System.currentTimeMillis() + 10), this.f24928i, this.f24931l, iM22577a);
                this.f24928i = true;
                this.f25209P.onAdClick();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.beizi.fusion.AbstractC6354l3
    /* JADX INFO: renamed from: a */
    public void mo19529a(int i) {
        if (this.f25209P == null || this.f24929j || this.f24926g) {
            return;
        }
        this.f24929j = true;
        Handler handler = this.f24914J;
        if (handler != null) {
            handler.post(new c(i));
        }
    }

    @Override // com.beizi.fusion.AbstractC6354l3
    /* JADX INFO: renamed from: a */
    public void mo19532a(C6557rn c6557rn) {
        m22671e(c6557rn.m24253V());
        m22659a(c6557rn.m24276c());
        m22666b(c6557rn.m24297j0());
        String strM24232A = c6557rn.m24232A();
        String strM24238G = c6557rn.m24238G();
        String strM24299l = c6557rn.m24299l();
        BZUnifiedAdTemplateBeanModel bZUnifiedAdTemplateBeanModelM23022g = m23022g(c6557rn.m24275b0());
        if (bZUnifiedAdTemplateBeanModelM23022g == null) {
            mo19529a(3);
            return;
        }
        d dVar = new d(c6557rn, bZUnifiedAdTemplateBeanModelM23022g, strM24232A, strM24299l, strM24238G);
        Handler handler = this.f24914J;
        if (handler != null) {
            handler.post(new e(dVar));
        }
    }
}
