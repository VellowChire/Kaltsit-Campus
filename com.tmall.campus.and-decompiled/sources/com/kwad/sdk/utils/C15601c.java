package com.kwad.sdk.utils;

import android.text.TextUtils;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.request.model.StatusInfo;
import com.kwad.sdk.internal.api.NativeAdExtraDataImpl;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.internal.api.SplashExtraDataImpl;
import com.ubixnow.ooooo.oOO000o;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.utils.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C15601c {
    /* JADX INFO: renamed from: Ue */
    public static int m71286Ue() {
        String strM70875Vl = C15554ai.m70875Vl();
        if (TextUtils.isEmpty(strM70875Vl)) {
            return 0;
        }
        try {
            JSONObject jSONObject = new JSONObject(strM70875Vl);
            int iOptInt = jSONObject.optInt("currentDailyCount");
            if (m71287b(jSONObject.optLong("lastShowTimestamp"), System.currentTimeMillis())) {
                return iOptInt;
            }
            return 0;
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            return 0;
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m71287b(long j, long j2) {
        if (j > 0 && j2 > 0) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(oOO000o.OooO00o);
            try {
                return simpleDateFormat.format(new Date(j)).equals(simpleDateFormat.format(new Date(j2)));
            } catch (Exception e) {
                C14994c.printStackTraceOnly(e);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static StatusInfo.SplashStyleControl m71288f(SceneImpl sceneImpl) {
        StatusInfo.SplashStyleControl splashStyleControl = new StatusInfo.SplashStyleControl();
        if (sceneImpl == null || !m71290h(sceneImpl)) {
            return null;
        }
        SplashExtraDataImpl splashExtraDataImpl = sceneImpl.splashExtraData;
        splashStyleControl.disableShake = splashExtraDataImpl.disableShake;
        splashStyleControl.disableRotate = splashExtraDataImpl.disableRotate;
        splashStyleControl.disableSlide = splashExtraDataImpl.disableSlide;
        return splashStyleControl;
    }

    /* JADX INFO: renamed from: g */
    public static StatusInfo.NativeAdStyleControl m71289g(SceneImpl sceneImpl) {
        NativeAdExtraDataImpl nativeAdExtraDataImpl;
        StatusInfo.NativeAdStyleControl nativeAdStyleControl = new StatusInfo.NativeAdStyleControl();
        if (sceneImpl != null && (nativeAdExtraDataImpl = sceneImpl.nativeAdExtraData) != null) {
            nativeAdStyleControl.enableShake = nativeAdExtraDataImpl.enableShake;
            nativeAdStyleControl.enableRotate = nativeAdExtraDataImpl.enableRotate;
        }
        return nativeAdStyleControl;
    }

    /* JADX INFO: renamed from: h */
    private static boolean m71290h(SceneImpl sceneImpl) {
        return sceneImpl.splashExtraData != null;
    }
}
