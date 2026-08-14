package com.kwad.sdk;

import android.content.Context;
import android.util.Log;
import androidx.annotation.ColorInt;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.RawRes;
import com.kwad.components.offline.api.BuildConfig;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.SdkConfig;
import com.kwad.sdk.api.core.IKsAdSDK;
import com.kwad.sdk.api.core.KsAdSdkDynamicImpl;
import com.kwad.sdk.api.proxy.IComponentProxy;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@KsAdSdkDynamicImpl(IKsAdSDK.class)
@Keep
public class KsAdSDKImpl implements IKsAdSDK {
    private KsAdSDKImpl() {
    }

    @Override // com.kwad.sdk.api.core.IKsAdSDK
    public void reportBatchEvent(int i, Map<String, Object> map) {
    }

    /* JADX INFO: renamed from: com.kwad.sdk.KsAdSDKImpl$a */
    public static class C14384a {
        private static final KsAdSDKImpl aGe = new KsAdSDKImpl();
    }

    @KsAdSdkDynamicImpl(IKsAdSDK.class)
    @Keep
    public static KsAdSDKImpl get() {
        return C14384a.aGe;
    }

    @Override // com.kwad.sdk.api.core.IKsAdSDK
    public synchronized void init(Context context, SdkConfig sdkConfig) {
        try {
            Log.w("jky", "KsAdSDKImpl init call start");
            C15472o c15472oM70427Gs = C15472o.m70427Gs();
            c15472oM70427Gs.m70454b(context, sdkConfig);
            if (!c15472oM70427Gs.m70453Gv()) {
                c15472oM70427Gs.m70451Gt();
            }
            Log.w("jky", "KsAdSDKImpl init call end");
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.kwad.sdk.api.core.IKsAdSDK
    public synchronized void start() {
        Log.e("jky", "KsAdSDKImpl start call 1");
        C15472o c15472oM70427Gs = C15472o.m70427Gs();
        Log.e("jky", "KsAdSDKImpl start call 2");
        if (c15472oM70427Gs.m70453Gv()) {
            Log.e("jky", "KsAdSDKImpl start call 3");
            c15472oM70427Gs.m70451Gt();
            Log.e("jky", "KsAdSDKImpl start call 4");
        }
    }

    @Override // com.kwad.sdk.api.core.IKsAdSDK
    public boolean isDebugLogEnable() {
        C15472o.m70427Gs();
        return C15472o.isDebugLogEnable();
    }

    @Override // com.kwad.sdk.api.core.IKsAdSDK
    public String getAppId() {
        C15472o.m70427Gs();
        return C15472o.getAppId();
    }

    @Override // com.kwad.sdk.api.core.IKsAdSDK
    public String getAppName() {
        C15472o.m70427Gs();
        return C15472o.getAppName();
    }

    @Override // com.kwad.sdk.api.core.IKsAdSDK
    public Context getContext() {
        C15472o.m70427Gs();
        return C15472o.getContext();
    }

    @Override // com.kwad.sdk.api.core.IKsAdSDK
    @NonNull
    public KsLoadManager getAdManager() {
        return C15472o.m70427Gs().getAdManager();
    }

    @Override // com.kwad.sdk.api.core.IKsAdSDK
    public void unInit() {
        C15472o.m70427Gs().unInit();
    }

    @Override // com.kwad.sdk.api.core.IKsAdSDK
    public String getSDKVersion() {
        C15472o.m70427Gs();
        return C15472o.getSDKVersion();
    }

    @Override // com.kwad.sdk.api.core.IKsAdSDK
    public int getSDKVersionCode() {
        C15472o.m70427Gs();
        return BuildConfig.VERSION_CODE;
    }

    @Override // com.kwad.sdk.api.core.IKsAdSDK
    public int getSDKType() {
        C15472o.m70427Gs();
        return 1;
    }

    @Override // com.kwad.sdk.api.core.IKsAdSDK
    public String getApiVersion() {
        return C15472o.m70427Gs().getApiVersion();
    }

    @Override // com.kwad.sdk.api.core.IKsAdSDK
    public int getApiVersionCode() {
        return C15472o.m70427Gs().getApiVersionCode();
    }

    @Override // com.kwad.sdk.api.core.IKsAdSDK
    public void setApiVersion(String str) {
        C15472o.m70427Gs().setApiVersion(str);
    }

    @Override // com.kwad.sdk.api.core.IKsAdSDK
    public void setApiVersionCode(int i) {
        C15472o.m70427Gs().setApiVersionCode(i);
    }

    @Override // com.kwad.sdk.api.core.IKsAdSDK
    public void deleteCache() {
        C15472o.m70427Gs();
        C15472o.deleteCache();
    }

    @Override // com.kwad.sdk.api.core.IKsAdSDK
    public <T extends IComponentProxy> T newComponentProxy(Class<?> cls, Object obj) {
        return (T) C15472o.m70427Gs().newComponentProxy(cls, obj);
    }

    @Override // com.kwad.sdk.api.core.IKsAdSDK
    public <T> T newInstance(Class<T> cls) {
        C15472o.m70427Gs();
        return (T) C15472o.newInstance(cls);
    }

    @Override // com.kwad.sdk.api.core.IKsAdSDK
    @Keep
    public JSONObject getAppInfo() {
        C15472o.m70427Gs();
        return C15472o.getAppInfo();
    }

    @Override // com.kwad.sdk.api.core.IKsAdSDK
    @Keep
    public JSONObject getDeviceInfo() {
        C15472o.m70427Gs();
        return C15472o.getDeviceInfo();
    }

    @Override // com.kwad.sdk.api.core.IKsAdSDK
    @Keep
    public JSONObject getNetworkInfo() {
        C15472o.m70427Gs();
        return C15472o.getNetworkInfo();
    }

    @Override // com.kwad.sdk.api.core.IKsAdSDK
    public void setIsExternal(boolean z) {
        C15472o.m70427Gs().setIsExternal(z);
    }

    @Override // com.kwad.sdk.api.core.IKsAdSDK
    public String getDid() {
        C15472o.m70427Gs();
        return C15472o.getDid();
    }

    @Override // com.kwad.sdk.api.core.IKsAdSDK
    public void resumeCurrentPlayer() {
        C15472o.m70427Gs();
        C15472o.resumeCurrentPlayer();
    }

    @Override // com.kwad.sdk.api.core.IKsAdSDK
    public void pauseCurrentPlayer() {
        C15472o.m70427Gs();
        C15472o.pauseCurrentPlayer();
    }

    @Override // com.kwad.sdk.api.core.IKsAdSDK
    public void setPersonalRecommend(boolean z) {
        C15472o.m70427Gs().setPersonalRecommend(z);
    }

    @Override // com.kwad.sdk.api.core.IKsAdSDK
    public void setProgrammaticRecommend(boolean z) {
        C15472o.m70427Gs().setProgrammaticRecommend(z);
    }

    @Override // com.kwad.sdk.api.core.IKsAdSDK
    public void setAdxEnable(boolean z) {
        C15472o.m70427Gs().setAdxEnable(z);
    }

    @Override // com.kwad.sdk.api.core.IKsAdSDK
    public void setAppTag(String str) {
        C15472o.m70427Gs().setAppTag(str);
    }

    @Override // com.kwad.sdk.api.core.IKsAdSDK
    public void setLaunchTime(long j) {
        C15472o.m70427Gs().setLaunchTime(j);
    }

    @Override // com.kwad.sdk.api.core.IKsAdSDK
    public void setInitStartTime(long j) {
        C15472o.m70427Gs().setInitStartTime(j);
    }

    @Override // com.kwad.sdk.api.core.IKsAdSDK
    public void setThemeMode(int i) {
        C15472o.m70427Gs();
        C15472o.setThemeMode(i);
    }

    @Override // com.kwad.sdk.api.core.IKsAdSDK
    public void setLoadingLottieAnimation(boolean z, @RawRes int i) {
        C15472o.m70427Gs();
        C15472o.setLoadingLottieAnimation(z, i);
    }

    @Override // com.kwad.sdk.api.core.IKsAdSDK
    public void setLoadingLottieAnimationColor(boolean z, @ColorInt int i) {
        C15472o.m70427Gs();
        C15472o.setLoadingLottieAnimationColor(z, i);
    }

    @Override // com.kwad.sdk.api.core.IKsAdSDK
    /* JADX INFO: renamed from: re */
    public void mo66292re(Object obj) {
        if (obj instanceof Throwable) {
            C15472o.m70427Gs();
            C15472o.m70444r((Throwable) obj);
        }
    }

    @Override // com.kwad.sdk.api.core.IKsAdSDK
    public void addHp(@NonNull Map<String, String> map) {
        C15472o.m70427Gs();
        C15472o.m70442f(map);
    }

    @Override // com.kwad.sdk.api.core.IKsAdSDK
    public String getRM(String str) {
        C15472o.m70427Gs();
        return C15472o.m70438cT(str);
    }

    @Override // com.kwad.sdk.api.core.IKsAdSDK
    public String getRD(String str) {
        C15472o.m70427Gs();
        return C15472o.m70439cU(str);
    }

    @Override // com.kwad.sdk.api.core.IKsAdSDK
    /* JADX INFO: renamed from: sR */
    public void mo66293sR(String str, Map<String, String> map, String str2) {
        C15472o.m70427Gs();
        C15472o.m70435b(str, map, str2);
    }

    @Override // com.kwad.sdk.api.core.IKsAdSDK
    /* JADX INFO: renamed from: dM */
    public Object mo66291dM(String str, Object... objArr) {
        C15472o.m70427Gs();
        return C15472o.m70441f(str, objArr);
    }

    public SdkConfig getSdkConfig() {
        C15472o.m70427Gs();
        return C15472o.getSdkConfig();
    }
}
