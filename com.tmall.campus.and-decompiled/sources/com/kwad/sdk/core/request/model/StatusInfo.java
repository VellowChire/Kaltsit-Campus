package com.kwad.sdk.core.request.model;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.local.C15069a;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.utils.C15548ac;
import com.kwad.sdk.utils.C15601c;
import java.io.Serializable;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class StatusInfo extends C15131a {
    public int aXs;
    public int aXt;
    public SplashAdInfo aXu;
    public NativeAdRequestInfo aXv;
    public List<C15129f> aXw;

    @KsJson
    public static final class SplashStyleControl extends C15131a implements Serializable {
        private static final long serialVersionUID = -6510852657198503314L;
        public boolean disableRotate;
        public boolean disableShake;
        public boolean disableSlide;
    }

    private StatusInfo(SceneImpl sceneImpl) {
        try {
            this.aXs = ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).mo70115Fv() ? 1 : 0;
            this.aXt = ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).mo70116Fw() ? 1 : 0;
            this.aXw = C15069a.m68551Ma();
            this.aXv = NativeAdRequestInfo.create(sceneImpl);
            this.aXu = SplashAdInfo.create(sceneImpl);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: e */
    public static StatusInfo m68749e(SceneImpl sceneImpl) {
        return new StatusInfo(sceneImpl);
    }

    @KsJson
    public static final class SplashAdInfo extends C15131a implements Serializable {
        private static final long serialVersionUID = 7910709346852904072L;
        public int dailyShowCount;
        public SplashStyleControl splashStyleControl;

        public static SplashAdInfo create(SceneImpl sceneImpl) {
            SplashAdInfo splashAdInfo = new SplashAdInfo();
            splashAdInfo.dailyShowCount = C15601c.m71286Ue();
            splashAdInfo.splashStyleControl = C15601c.m71288f(sceneImpl);
            return splashAdInfo;
        }
    }

    @KsJson
    public static final class NativeAdRequestInfo extends C15131a implements Serializable {
        private static final long serialVersionUID = -7917397487136276024L;
        public NativeAdStyleControl nativeAdStyleControl;

        public static NativeAdRequestInfo create(SceneImpl sceneImpl) {
            NativeAdRequestInfo nativeAdRequestInfo = new NativeAdRequestInfo();
            nativeAdRequestInfo.nativeAdStyleControl = C15601c.m71289g(sceneImpl);
            return nativeAdRequestInfo;
        }
    }

    @KsJson
    public static final class NativeAdStyleControl extends C15131a implements Serializable {
        private static final long serialVersionUID = -6047032783829467891L;
        public boolean enableRotate = true;
        public boolean enableShake;

        @Override // com.kwad.sdk.core.response.p1125a.C15131a
        public final void afterToJson(JSONObject jSONObject) {
            super.afterToJson(jSONObject);
            C15548ac.putValue(jSONObject, "enableShake", this.enableShake);
            C15548ac.putValue(jSONObject, "enableRotate", this.enableRotate);
        }
    }
}
