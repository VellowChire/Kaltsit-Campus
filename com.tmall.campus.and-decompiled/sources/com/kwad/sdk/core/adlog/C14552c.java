package com.kwad.sdk.core.adlog;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ali.user.mobile.login.action.LoginResActions;
import com.alibaba.wireless.security.SecExceptionCode;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.api.model.AdExposureFailedReason;
import com.kwad.sdk.core.adlog.C14543a;
import com.kwad.sdk.core.adlog.p1103c.C14553a;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.report.C15110h;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15557al;
import com.kwad.sdk.utils.C15564as;
import com.kwad.sdk.utils.C15566au;
import com.p1574uc.crashsdk.export.LogType;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.adlog.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C14552c {
    private static ExecutorService aLI = GlobalThreadPools.m69220Oc();
    public static JSONObject aLJ;
    public static boolean aLK;

    /* JADX INFO: renamed from: a */
    public static void m67130a(AdTemplate adTemplate, C14553a c14553a, @Nullable JSONObject jSONObject) {
        if (c14553a != null) {
            try {
                if (adTemplate.fromCache) {
                    c14553a.m67207a(C15110h.m68724cI(adTemplate));
                }
                c14553a.m67217e(adTemplate, null, null);
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
                return;
            }
        }
        m67138a(adTemplate, 2, c14553a, jSONObject);
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public static void m67123a(AdTemplate adTemplate, int i, @Nullable C15557al.a aVar) {
        C14553a c14553a = new C14553a();
        c14553a.f59594nm = i;
        int i2 = adTemplate.swipeAngle;
        if (i2 != 0) {
            c14553a.aMR = i2;
        }
        if (aVar != null) {
            c14553a.f59595no = aVar;
        }
        m67130a(adTemplate, c14553a, (JSONObject) null);
    }

    /* JADX INFO: renamed from: a */
    public static void m67132a(AdTemplate adTemplate, C14554b c14554b, JSONObject jSONObject) {
        m67130a(adTemplate, c14554b != null ? c14554b.m67221Jh() : null, jSONObject);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m67146b(@NonNull AdTemplate adTemplate, @Nullable JSONObject jSONObject, @Nullable C14554b c14554b) {
        if (adTemplate.mPvReported) {
            return false;
        }
        adTemplate.mPvReported = true;
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        if (c14554b == null) {
            c14554b = new C14554b();
        }
        c14554b.m67243eq(m67119IT());
        C14553a c14553aM67221Jh = c14554b.m67221Jh();
        if (adTemplate.fromCache) {
            c14553aM67221Jh.m67207a(C15110h.m68724cI(adTemplate));
        }
        c14553aM67221Jh.aMI = m67118I(adInfoM69168eO) ? 1 : 0;
        return m67138a(adTemplate, 1, c14553aM67221Jh, jSONObject);
    }

    /* JADX INFO: renamed from: IT */
    private static int m67119IT() {
        return C15564as.isOrientationPortrait() ? 2 : 1;
    }

    /* JADX INFO: renamed from: I */
    private static boolean m67118I(AdInfo adInfo) {
        InterfaceC15528f interfaceC15528f = (InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class);
        if (interfaceC15528f == null) {
            return false;
        }
        String strM68795aE = C15132a.m68795aE(adInfo);
        if (TextUtils.isEmpty(strM68795aE)) {
            return false;
        }
        return C15566au.m71035aw(interfaceC15528f.getContext(), strM68795aE);
    }

    /* JADX INFO: renamed from: a */
    public static void m67126a(AdTemplate adTemplate, long j, @Nullable JSONObject jSONObject) {
        C14553a c14553a = new C14553a();
        C14543a.a aVar = new C14543a.a();
        if (j != -1) {
            aVar.duration = j;
            c14553a.f59590QZ = aVar;
        }
        m67138a(adTemplate, 934, c14553a, (JSONObject) null);
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public static void m67121a(AdTemplate adTemplate, int i, long j, @Nullable JSONObject jSONObject) {
        C14553a c14553a = new C14553a();
        c14553a.aMh = i;
        C14543a.a aVar = new C14543a.a();
        aVar.duration = j;
        c14553a.f59590QZ = aVar;
        m67138a(adTemplate, 3, c14553a, jSONObject);
    }

    /* JADX INFO: renamed from: b */
    public static void m67143b(AdTemplate adTemplate, C14554b c14554b, @Nullable JSONObject jSONObject) {
        m67138a(adTemplate, 3, c14554b != null ? c14554b.m67221Jh() : null, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public static void m67120a(AdTemplate adTemplate, int i, long j, int i2, long j2, @Nullable JSONObject jSONObject) {
        C14553a c14553a = new C14553a();
        c14553a.f59597zV = j;
        c14553a.aMK = i2;
        c14553a.aMh = i;
        C14543a.a aVar = new C14543a.a();
        aVar.duration = j2;
        c14553a.f59590QZ = aVar;
        m67138a(adTemplate, 3, c14553a, (JSONObject) null);
    }

    /* JADX INFO: renamed from: cn */
    public static void m67154cn(AdTemplate adTemplate) {
        m67203w(adTemplate, 4);
    }

    /* JADX INFO: renamed from: co */
    public static void m67155co(AdTemplate adTemplate) {
        C14553a c14553a = new C14553a();
        c14553a.downloadSource = adTemplate.downloadSource;
        adTemplate.downLoadType = 3;
        c14553a.m67206a(new C14543a.a());
        c14553a.f59590QZ.aLm = adTemplate.downLoadType;
        m67138a(adTemplate, 30, c14553a, (JSONObject) null);
    }

    /* JADX INFO: renamed from: a */
    public static void m67136a(AdTemplate adTemplate, @Nullable JSONObject jSONObject) {
        C14553a c14553a = new C14553a();
        c14553a.downloadSource = adTemplate.downloadSource;
        c14553a.m67206a(new C14543a.a());
        c14553a.f59590QZ.aLm = adTemplate.downLoadType;
        m67138a(adTemplate, 33, c14553a, jSONObject);
    }

    /* JADX INFO: renamed from: b */
    public static void m67145b(AdTemplate adTemplate, @Nullable JSONObject jSONObject) {
        C14553a c14553a = new C14553a();
        c14553a.downloadSource = adTemplate.downloadSource;
        c14553a.m67206a(new C14543a.a());
        c14553a.f59590QZ.aLm = adTemplate.downLoadType;
        m67138a(adTemplate, 34, c14553a, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m67131a(AdTemplate adTemplate, C14554b c14554b) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        String str = adInfoM69168eO.downloadFilePath;
        if (str == null) {
            return;
        }
        String strM68795aE = C15132a.m68795aE(adInfoM69168eO);
        String strM71044hW = C15566au.m71044hW(str);
        if (strM71044hW == null || TextUtils.isEmpty(strM71044hW) || strM71044hW.equals(strM68795aE)) {
            return;
        }
        c14554b.m67230ee(strM71044hW);
        c14554b.m67228ed(strM68795aE);
        adInfoM69168eO.adBaseInfo.appPackageName = strM71044hW;
    }

    /* JADX INFO: renamed from: c */
    public static void m67149c(final AdTemplate adTemplate, final JSONObject jSONObject) {
        aLI.submit(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.core.adlog.c.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14543a.a aVar = new C14543a.a();
                aVar.aLm = adTemplate.downLoadType;
                C14554b c14554bM67231ef = new C14554b().m67223b(aVar).m67231ef(adTemplate.downloadSource);
                C14552c.m67131a(adTemplate, c14554bM67231ef);
                C14552c.m67138a(adTemplate, 31, c14554bM67231ef.m67221Jh(), jSONObject);
                AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
                C15566au.m71033aA(adInfoM69168eO.downloadFilePath, adInfoM69168eO.downloadId);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public static void m67170d(AdTemplate adTemplate, JSONObject jSONObject) {
        C14553a c14553a = new C14553a();
        c14553a.downloadSource = adTemplate.downloadSource;
        c14553a.m67206a(new C14543a.a());
        c14553a.f59590QZ.aLm = adTemplate.downLoadType;
        m67138a(adTemplate, 35, c14553a, jSONObject);
    }

    /* JADX INFO: renamed from: e */
    public static void m67172e(final AdTemplate adTemplate, final JSONObject jSONObject) {
        aLI.submit(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.core.adlog.c.2
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
                int iM71034aB = C15566au.m71034aB(adInfoM69168eO.downloadId, C15132a.m68795aE(adInfoM69168eO));
                C14553a c14553a = new C14553a();
                AdTemplate adTemplate2 = adTemplate;
                c14553a.downloadSource = adTemplate2.downloadSource;
                c14553a.aMw = iM71034aB;
                c14553a.aMx = adTemplate2.installFrom;
                c14553a.m67206a(new C14543a.a());
                C14543a.a aVar = c14553a.f59590QZ;
                AdTemplate adTemplate3 = adTemplate;
                aVar.aLm = adTemplate3.downLoadType;
                C14552c.m67138a(adTemplate3, 32, c14553a, jSONObject);
            }
        });
    }

    /* JADX INFO: renamed from: cp */
    public static void m67156cp(AdTemplate adTemplate) {
        m67203w(adTemplate, 36);
    }

    /* JADX INFO: renamed from: cq */
    public static void m67157cq(AdTemplate adTemplate) {
        m67203w(adTemplate, 38);
    }

    /* JADX INFO: renamed from: cr */
    public static void m67158cr(AdTemplate adTemplate) {
        m67203w(adTemplate, 41);
    }

    /* JADX INFO: renamed from: cs */
    public static void m67159cs(AdTemplate adTemplate) {
        C14553a c14553a = new C14553a();
        c14553a.aMB = C15132a.m68795aE(C15136e.m69168eO(adTemplate));
        m67138a(adTemplate, LogType.UNEXP_OTHER, c14553a, new JSONObject());
    }

    /* JADX INFO: renamed from: l */
    public static void m67183l(AdTemplate adTemplate, int i) {
        adTemplate.mInstallApkFromSDK = true;
        adTemplate.mInstallApkFormUser = i == 1;
        C14553a c14553a = new C14553a();
        c14553a.aMN = i;
        c14553a.m67206a(new C14543a.a());
        c14553a.f59590QZ.aLm = adTemplate.downLoadType;
        m67138a(adTemplate, 37, c14553a, (JSONObject) null);
    }

    /* JADX INFO: renamed from: m */
    public static void m67186m(AdTemplate adTemplate, int i) {
        C14553a c14553a = new C14553a();
        c14553a.f59592Ra = i;
        m67138a(adTemplate, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_READ_BLOCK_MODE, c14553a, (JSONObject) null);
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.adlog.c$a */
    @KsJson
    public static class a extends C15131a {
        public int code;
        public String msg;

        public a(int i, String str) {
            this.code = i;
            this.msg = str;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m67127a(AdTemplate adTemplate, a aVar) {
        C14553a c14553a = new C14553a();
        c14553a.aMy = aVar.toJson().toString();
        c14553a.m67206a(new C14543a.a());
        c14553a.f59590QZ.aLm = adTemplate.downLoadType;
        m67138a(adTemplate, 40, c14553a, (JSONObject) null);
    }

    /* JADX INFO: renamed from: f */
    public static void m67174f(@Nullable AdTemplate adTemplate, @Nullable JSONObject jSONObject) {
        m67167d(adTemplate, SecExceptionCode.SEC_ERROR_STA_UNKNOWN_ERROR, jSONObject);
    }

    /* JADX INFO: renamed from: ct */
    public static void m67160ct(@Nullable AdTemplate adTemplate) {
        m67174f(adTemplate, null);
    }

    /* JADX INFO: renamed from: cu */
    public static void m67161cu(@Nullable AdTemplate adTemplate) {
        m67175g(adTemplate, null);
    }

    /* JADX INFO: renamed from: g */
    public static void m67175g(@Nullable AdTemplate adTemplate, @Nullable JSONObject jSONObject) {
        m67167d(adTemplate, 400, jSONObject);
    }

    /* JADX INFO: renamed from: h */
    public static void m67176h(AdTemplate adTemplate, JSONObject jSONObject) {
        C14553a c14553a = new C14553a();
        c14553a.aMh = 1;
        C14543a.a aVar = new C14543a.a();
        c14553a.f59590QZ = aVar;
        aVar.templateId = "101";
        m67138a(adTemplate, 3, c14553a, (JSONObject) null);
    }

    /* JADX INFO: renamed from: a */
    public static void m67134a(@Nullable AdTemplate adTemplate, String str, int i, C14553a c14553a) {
        if (c14553a == null) {
            c14553a = new C14553a();
        }
        c14553a.aMt = i;
        if (!str.equals("")) {
            c14553a.aMu = str;
        }
        m67138a(adTemplate, 1038, c14553a, (JSONObject) null);
    }

    /* JADX INFO: renamed from: b */
    public static void m67144b(@Nullable AdTemplate adTemplate, String str, int i, C14553a c14553a) {
        if (c14553a == null) {
            c14553a = new C14553a();
        }
        c14553a.aMt = i;
        if (!str.equals("")) {
            c14553a.aMu = str;
        }
        m67138a(adTemplate, 1039, c14553a, (JSONObject) null);
    }

    /* JADX INFO: renamed from: c */
    public static void m67148c(@Nullable AdTemplate adTemplate, String str, int i, C14553a c14553a) {
        if (c14553a == null) {
            c14553a = new C14553a();
        }
        c14553a.aMt = i;
        if (!str.equals("")) {
            c14553a.aMu = str;
        }
        m67138a(adTemplate, 320, c14553a, (JSONObject) null);
    }

    /* JADX INFO: renamed from: d */
    public static void m67169d(@Nullable AdTemplate adTemplate, String str, int i, C14553a c14553a) {
        c14553a.aMt = i;
        if (!str.equals("")) {
            c14553a.aMu = str;
        }
        m67138a(adTemplate, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RENDER_STALL_THRESHOLD, c14553a, (JSONObject) null);
    }

    /* JADX INFO: renamed from: a */
    public static void m67133a(@Nullable AdTemplate adTemplate, String str, int i) {
        C14553a c14553a = new C14553a();
        c14553a.aMt = 1;
        if (!str.equals("")) {
            c14553a.aMu = str;
        }
        m67138a(adTemplate, 803, c14553a, (JSONObject) null);
    }

    /* JADX INFO: renamed from: d */
    public static void m67168d(@Nullable AdTemplate adTemplate, String str, int i, int i2) {
        C14553a c14553a = new C14553a();
        c14553a.aMt = i;
        if (c14553a.f59590QZ == null) {
            c14553a.f59590QZ = new C14543a.a();
        }
        c14553a.f59590QZ.aLG = i2;
        if (!str.equals("")) {
            c14553a.aMu = str;
        }
        m67138a(adTemplate, 803, c14553a, (JSONObject) null);
    }

    /* JADX INFO: renamed from: n */
    public static void m67189n(@Nullable AdTemplate adTemplate, int i) {
        C14553a c14553a = new C14553a();
        c14553a.aMv = i;
        m67169d(adTemplate, "wxsmallapp", 1, c14553a);
    }

    /* JADX INFO: renamed from: o */
    public static void m67192o(@Nullable AdTemplate adTemplate, int i) {
        m67190n(adTemplate, i, 0);
    }

    /* JADX INFO: renamed from: n */
    public static void m67190n(@Nullable AdTemplate adTemplate, int i, int i2) {
        C14553a c14553a = new C14553a();
        c14553a.aMH = i;
        c14553a.f59593Rb = i2;
        m67138a(adTemplate, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_RENDER_STALL, c14553a, (JSONObject) null);
    }

    /* JADX INFO: renamed from: i */
    public static void m67178i(@Nullable AdTemplate adTemplate, boolean z) {
        C14553a c14553a = new C14553a();
        C14543a.a aVar = new C14543a.a();
        if (z) {
            aVar.aLq = 1;
        } else {
            aVar.aLq = 2;
        }
        c14553a.m67206a(aVar);
        m67138a(adTemplate, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_RENDER_STALL, c14553a, (JSONObject) null);
    }

    /* JADX INFO: renamed from: j */
    public static void m67180j(@Nullable AdTemplate adTemplate, boolean z) {
        C14553a c14553a = new C14553a();
        C14543a.a aVar = new C14543a.a();
        if (z) {
            aVar.aLq = 1;
        } else {
            aVar.aLq = 2;
        }
        c14553a.m67206a(aVar);
        m67138a(adTemplate, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SKIP_NULL_TAG, c14553a, (JSONObject) null);
    }

    /* JADX INFO: renamed from: cv */
    public static void m67162cv(@Nullable AdTemplate adTemplate) {
        m67203w(adTemplate, 58);
    }

    /* JADX INFO: renamed from: a */
    public static void m67128a(@Nullable AdTemplate adTemplate, C14553a c14553a) {
        m67138a(adTemplate, 50, c14553a, (JSONObject) null);
    }

    /* JADX INFO: renamed from: a */
    public static void m67129a(@Nullable AdTemplate adTemplate, C14553a c14553a, long j) {
        c14553a.aMF = j;
        m67138a(adTemplate, 51, c14553a, (JSONObject) null);
    }

    /* JADX INFO: renamed from: l */
    public static void m67184l(@Nullable AdTemplate adTemplate, long j) {
        m67138a(adTemplate, 52, C14553a.m67204Jf().m67209aB(j), (JSONObject) null);
    }

    /* JADX INFO: renamed from: b */
    public static void m67141b(@Nullable AdTemplate adTemplate, C14553a c14553a, long j) {
        c14553a.aMF = j;
        m67138a(adTemplate, 711, c14553a, (JSONObject) null);
    }

    /* JADX INFO: renamed from: b */
    public static void m67140b(@Nullable AdTemplate adTemplate, C14553a c14553a) {
        m67138a(adTemplate, 59, c14553a, (JSONObject) null);
    }

    /* JADX INFO: renamed from: i */
    public static void m67177i(AdTemplate adTemplate, @Nullable JSONObject jSONObject) {
        m67167d(adTemplate, 501, jSONObject);
    }

    /* JADX INFO: renamed from: o */
    public static void m67193o(AdTemplate adTemplate, int i, int i2) {
        C14553a c14553a = new C14553a();
        c14553a.aMi = 69;
        c14553a.aMD = i;
        c14553a.aME = i2;
        m67138a(adTemplate, 501, c14553a, (JSONObject) null);
    }

    /* JADX INFO: renamed from: j */
    public static void m67179j(AdTemplate adTemplate, @Nullable JSONObject jSONObject) {
        m67167d(adTemplate, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_MPD_SOCKET_CONNECT_TIME, jSONObject);
    }

    /* JADX INFO: renamed from: k */
    public static void m67181k(AdTemplate adTemplate, @Nullable JSONObject jSONObject) {
        m67167d(adTemplate, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_MPD_PACKET_RECV_TIME, jSONObject);
    }

    /* JADX INFO: renamed from: c */
    public static void m67150c(AdTemplate adTemplate, @Nullable JSONObject jSONObject, C14554b c14554b) {
        m67138a(adTemplate, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_MPD_PACKET_RECV_TIME, c14554b != null ? c14554b.m67221Jh() : null, (JSONObject) null);
    }

    /* JADX INFO: renamed from: p */
    public static void m67194p(AdTemplate adTemplate, int i) {
        C14553a c14553a = new C14553a();
        c14553a.aMg = i;
        m67138a(adTemplate, 759, c14553a, (JSONObject) null);
    }

    /* JADX INFO: renamed from: q */
    public static void m67196q(AdTemplate adTemplate, int i) {
        C14553a c14553a = new C14553a();
        c14553a.aMf = i;
        m67138a(adTemplate, 28, c14553a, (JSONObject) null);
    }

    /* JADX INFO: renamed from: a */
    public static void m67124a(AdTemplate adTemplate, int i, @Nullable JSONObject jSONObject) {
        C14553a c14553a = new C14553a();
        c14553a.aMf = i;
        m67138a(adTemplate, 402, c14553a, jSONObject);
    }

    /* JADX INFO: renamed from: cw */
    public static void m67163cw(AdTemplate adTemplate) {
        m67203w(adTemplate, 914);
    }

    @Deprecated
    /* JADX INFO: renamed from: b */
    public static void m67139b(AdTemplate adTemplate, int i, @Nullable JSONObject jSONObject) {
        m67171d(adTemplate, jSONObject, new C14554b().m67229ee(i));
    }

    /* JADX INFO: renamed from: d */
    public static void m67171d(AdTemplate adTemplate, @Nullable JSONObject jSONObject, C14554b c14554b) {
        if (c14554b == null) {
            c14554b = new C14554b();
        }
        C14553a c14553aM67221Jh = c14554b.m67221Jh();
        c14553aM67221Jh.m67217e(adTemplate, null, null);
        m67138a(adTemplate, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CODEC_ID, c14553aM67221Jh, jSONObject);
    }

    /* JADX INFO: renamed from: r */
    public static void m67198r(AdTemplate adTemplate, int i) {
        if (adTemplate == null) {
            return;
        }
        C14553a c14553a = new C14553a();
        c14553a.aMB = C15132a.m68795aE(C15136e.m69168eO(adTemplate));
        m67138a(adTemplate, i, c14553a, new JSONObject());
    }

    /* JADX INFO: renamed from: c */
    public static void m67147c(AdTemplate adTemplate, int i, @Nullable JSONObject jSONObject) {
        C14553a c14553a = new C14553a();
        c14553a.aMB = C15132a.m68795aE(C15136e.m69168eO(adTemplate));
        c14553a.aMi = 93;
        m67138a(adTemplate, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CODEC_ID, c14553a, (JSONObject) null);
    }

    /* JADX INFO: renamed from: s */
    public static void m67199s(AdTemplate adTemplate, int i) {
        m67138a(adTemplate, i, new C14553a(), new JSONObject());
    }

    @Deprecated
    /* JADX INFO: renamed from: t */
    public static void m67200t(AdTemplate adTemplate, int i) {
        m67173e(adTemplate, null, new C14554b().m67229ee(i));
    }

    /* JADX INFO: renamed from: e */
    public static void m67173e(AdTemplate adTemplate, JSONObject jSONObject, @Nullable C14554b c14554b) {
        if (c14554b == null) {
            c14554b = new C14554b();
        }
        C14553a c14553aM67221Jh = c14554b.m67221Jh();
        c14553aM67221Jh.m67217e(adTemplate, null, null);
        m67138a(adTemplate, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CODEC_ID, c14553aM67221Jh, jSONObject);
    }

    /* JADX INFO: renamed from: m */
    public static void m67187m(AdTemplate adTemplate, long j) {
        C14553a c14553a = new C14553a();
        c14553a.aMk = j;
        m67138a(adTemplate, 600, c14553a, (JSONObject) null);
    }

    /* JADX INFO: renamed from: a */
    public static void m67122a(AdTemplate adTemplate, int i, AdExposureFailedReason adExposureFailedReason) {
        if (i == 0 || i == 1 || i == 2 || i == 3 || i == 4 || i == 5 || i == -9999 || i == 6) {
            C14553a c14553a = new C14553a();
            c14553a.aMl = i;
            if (adExposureFailedReason != null) {
                c14553a.aMm = adExposureFailedReason.winEcpm;
                try {
                    int i2 = adExposureFailedReason.adnType;
                    c14553a.adnType = i2;
                    if (i2 == 2) {
                        c14553a.adnName = adExposureFailedReason.adnName;
                    }
                    if (!TextUtils.isEmpty(adExposureFailedReason.adUserName)) {
                        c14553a.aMn = adExposureFailedReason.adUserName;
                    }
                    if (!TextUtils.isEmpty(adExposureFailedReason.adTitle)) {
                        c14553a.aMo = adExposureFailedReason.adTitle;
                    }
                    if (!TextUtils.isEmpty(adExposureFailedReason.adRequestId)) {
                        c14553a.aMp = adExposureFailedReason.adRequestId;
                    }
                    c14553a.aMq = adExposureFailedReason.isShow;
                    c14553a.aMr = adExposureFailedReason.isClick;
                    c14553a.adnMaterialType = adExposureFailedReason.adnMaterialType;
                    c14553a.adnMaterialUrl = adExposureFailedReason.adnMaterialUrl;
                } catch (Throwable unused) {
                }
            }
            m67138a(adTemplate, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_START_TIME, c14553a, (JSONObject) null);
        }
    }

    /* JADX INFO: renamed from: cx */
    public static void m67164cx(AdTemplate adTemplate) {
        C14553a c14553a = new C14553a();
        c14553a.downloadStatus = C15132a.m68851bG(C15136e.m69168eO(adTemplate));
        C14994c.m68247d("AdReportManager", "reportDownloadCardClose downloadStatus=" + c14553a.downloadStatus);
        m67138a(adTemplate, 713, c14553a, (JSONObject) null);
    }

    /* JADX INFO: renamed from: a */
    public static void m67125a(AdTemplate adTemplate, int i, JSONObject jSONObject, String str) {
        C14553a c14553a = new C14553a();
        c14553a.f59589QY = str;
        m67138a(adTemplate, i, c14553a, jSONObject);
    }

    /* JADX INFO: renamed from: cy */
    public static void m67165cy(AdTemplate adTemplate) {
        m67203w(adTemplate, LoginResActions.LoginFailCode.LOGIN_CONTEXT_NULL_EXCEPTION);
    }

    /* JADX INFO: renamed from: cz */
    public static void m67166cz(AdTemplate adTemplate) {
        m67203w(adTemplate, 721);
    }

    /* JADX INFO: renamed from: n */
    public static void m67191n(AdTemplate adTemplate, long j) {
        C14553a c14553a = new C14553a();
        c14553a.aMG = j;
        m67138a(adTemplate, 401, c14553a, (JSONObject) null);
    }

    /* JADX INFO: renamed from: k */
    public static void m67182k(AdTemplate adTemplate, boolean z) {
        C14554b c14554b = new C14554b();
        C14543a.a aVar = new C14543a.a();
        aVar.aLn = 1;
        c14554b.m67223b(aVar);
        if (z) {
            c14554b.m67238el(33);
        }
        m67138a(adTemplate, 804, c14554b.m67221Jh(), (JSONObject) null);
    }

    /* JADX INFO: renamed from: cA */
    public static void m67151cA(AdTemplate adTemplate) {
        C14543a.a aVar = new C14543a.a();
        aVar.aLx = C15132a.m68959dG(C15136e.m69168eO(adTemplate)) ? 1 : 0;
        aVar.aLE = 1;
        C14554b c14554b = new C14554b();
        c14554b.m67223b(aVar);
        m67138a(adTemplate, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_VERSION, c14554b.m67221Jh(), (JSONObject) null);
    }

    /* JADX INFO: renamed from: u */
    public static void m67201u(AdTemplate adTemplate, int i) {
        C14543a.a aVar = new C14543a.a();
        aVar.aLx = C15132a.m68959dG(C15136e.m69168eO(adTemplate)) ? 1 : 0;
        aVar.aLE = i;
        C14554b c14554b = new C14554b();
        c14554b.m67223b(aVar);
        m67138a(adTemplate, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_VERSION, c14554b.m67221Jh(), (JSONObject) null);
    }

    /* JADX INFO: renamed from: l */
    public static void m67185l(AdTemplate adTemplate, boolean z) {
        C14554b c14554b = new C14554b();
        C14543a.a aVar = new C14543a.a();
        aVar.aLn = 2;
        c14554b.m67223b(aVar);
        if (z) {
            c14554b.m67238el(33);
        }
        m67138a(adTemplate, 804, c14554b.m67221Jh(), (JSONObject) null);
    }

    /* JADX INFO: renamed from: v */
    public static void m67202v(@Nullable AdTemplate adTemplate, int i) {
        C14554b c14554b = new C14554b();
        C14543a.a aVar = new C14543a.a();
        aVar.aLC = i;
        c14554b.m67223b(aVar);
        m67138a(adTemplate, 1032, c14554b.m67221Jh(), (JSONObject) null);
    }

    /* JADX INFO: renamed from: p */
    public static void m67195p(@Nullable AdTemplate adTemplate, int i, int i2) {
        C14554b c14554b = new C14554b();
        C14543a.a aVar = new C14543a.a();
        aVar.aLC = i;
        aVar.aLD = i2;
        c14554b.m67223b(aVar);
        m67138a(adTemplate, 1030, c14554b.m67221Jh(), (JSONObject) null);
    }

    /* JADX INFO: renamed from: q */
    public static void m67197q(@Nullable AdTemplate adTemplate, int i, int i2) {
        C14554b c14554b = new C14554b();
        C14543a.a aVar = new C14543a.a();
        aVar.aLC = i;
        aVar.aLD = i2;
        c14554b.m67223b(aVar);
        m67138a(adTemplate, 1033, c14554b.m67221Jh(), (JSONObject) null);
    }

    /* JADX INFO: renamed from: cB */
    public static void m67152cB(@Nullable AdTemplate adTemplate) {
        m67138a(adTemplate, 1031, (C14553a) null, (JSONObject) null);
    }

    /* JADX INFO: renamed from: m */
    public static void m67188m(@Nullable AdTemplate adTemplate, boolean z) {
        C14554b c14554b = new C14554b();
        C14543a.a aVar = new C14543a.a();
        aVar.aLr = z;
        c14554b.m67223b(aVar);
        m67138a(adTemplate, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_PRE_STALL_500, c14554b.m67221Jh(), (JSONObject) null);
    }

    /* JADX INFO: renamed from: a */
    public static void m67137a(@Nullable AdTemplate adTemplate, boolean z, int i) {
        C14554b c14554b = new C14554b();
        C14543a.a aVar = new C14543a.a();
        aVar.aLr = z;
        c14554b.m67223b(aVar);
        c14554b.m67244er(i);
        m67138a(adTemplate, 935, c14554b.m67221Jh(), (JSONObject) null);
    }

    /* JADX INFO: renamed from: a */
    public static void m67135a(AdTemplate adTemplate, String str, String str2, int i) {
        C14554b c14554b = new C14554b();
        C14543a.a aVar = new C14543a.a();
        aVar.aLx = C15132a.m68959dG(C15136e.m69168eO(adTemplate)) ? 1 : 0;
        aVar.aLz = str;
        aVar.aLA = str2;
        aVar.aLB = i;
        c14554b.m67223b(aVar);
        m67138a(adTemplate, 1024, c14554b.m67221Jh(), (JSONObject) null);
    }

    /* JADX INFO: renamed from: w */
    private static void m67203w(AdTemplate adTemplate, int i) {
        m67138a(adTemplate, i, (C14553a) null, new JSONObject());
    }

    /* JADX INFO: renamed from: d */
    private static void m67167d(AdTemplate adTemplate, int i, JSONObject jSONObject) {
        m67138a(adTemplate, i, (C14553a) null, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m67138a(@Nullable AdTemplate adTemplate, int i, @Nullable C14553a c14553a, @Nullable JSONObject jSONObject) {
        if (adTemplate == null || !m67153cC(adTemplate)) {
            return false;
        }
        if (c14553a == null) {
            c14553a = new C14553a();
        }
        c14553a.aMJ = C15132a.m68816aZ(C15136e.m69168eO(adTemplate));
        c14553a.adxResult = adTemplate.adxResult;
        if (i == 2 && aLK) {
            if (c14553a.f59590QZ == null) {
                c14553a.f59590QZ = new C14543a.a();
            }
            c14553a.f59590QZ.aLt = aLJ;
        }
        if (i == 1 && C15136e.m69162eI(adTemplate) == 4 && C15132a.m68955dC(C15136e.m69168eO(adTemplate))) {
            if (c14553a.f59590QZ == null) {
                c14553a.f59590QZ = new C14543a.a();
            }
            c14553a.f59590QZ.aLs = C15132a.m68956dD(C15136e.m69168eO(adTemplate));
        }
        if (i == 1 || i == 2) {
            if (c14553a.f59590QZ == null) {
                c14553a.f59590QZ = new C14543a.a();
            }
            c14553a.f59590QZ.aLx = C15132a.m68959dG(C15136e.m69168eO(adTemplate)) ? 1 : 0;
            if (AdTemplate.isInnerEcCancelDowngrade) {
                c14553a.f59590QZ.aLy = 1;
            }
        }
        c14553a.m67210cF(adTemplate);
        c14553a.adTemplate = adTemplate;
        c14553a.aKI = i;
        c14553a.aMe = jSONObject;
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        C14994c.m68247d("AdReportManager", sb.toString());
        C14547b.m67077a(c14553a);
        return true;
    }

    /* JADX INFO: renamed from: cC */
    private static boolean m67153cC(AdTemplate adTemplate) {
        if (C15136e.m69160eG(adTemplate)) {
            return true;
        }
        InterfaceC15528f interfaceC15528f = (InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class);
        return interfaceC15528f != null && interfaceC15528f.mo70122bn(adTemplate);
    }
}
