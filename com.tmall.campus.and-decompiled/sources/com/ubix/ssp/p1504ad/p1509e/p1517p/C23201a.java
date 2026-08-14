package com.ubix.ssp.p1504ad.p1509e.p1517p;

import android.content.ContentValues;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import com.alipay.sdk.p048m.p071l.C3722b;
import com.ubix.ssp.open.AdError;
import com.ubix.ssp.open.AdLoadCallbackListener;
import com.ubix.ssp.open.UBiXAdSetting;
import com.ubix.ssp.open.UBiXInitManger;
import com.ubix.ssp.open.manager.InitManager;
import com.ubix.ssp.p1504ad.p1508d.C23158b;
import com.ubix.ssp.p1504ad.p1509e.C23169a;
import com.ubix.ssp.p1504ad.p1509e.p1520r.C23215f;
import com.ubix.ssp.p1504ad.p1509e.p1520r.p1521q.C23226a;
import com.ubix.ssp.p1504ad.p1509e.p1525s.AbstractC23234a;
import com.ubix.ssp.p1504ad.p1509e.p1525s.C23235b;
import com.ubix.ssp.p1504ad.p1509e.p1525s.C23237d;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1527a.C23247g;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23308b;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23324o;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23330u;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.C23270b;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1554z.C23353a;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.Executors;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.p.a */
/* JADX INFO: loaded from: classes7.dex */
public class C23201a extends UBiXInitManger implements InitManager {

    /* JADX INFO: renamed from: c */
    protected static boolean f72336c = false;

    /* JADX INFO: renamed from: d */
    public static final String f72337d = "a";

    /* JADX INFO: renamed from: e */
    private Context f72338e;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.p.a$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f72339a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AdLoadCallbackListener f72340b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ long f72341c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ long f72342d;

        public a(String str, AdLoadCallbackListener adLoadCallbackListener, long j, long j2) {
            this.f72339a = str;
            this.f72340b = adLoadCallbackListener;
            this.f72341c = j;
            this.f72342d = j2;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x005f  */
        /* JADX WARN: Removed duplicated region for block: B:13:0x0075  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() throws Throwable {
            AdError adErrorM80315c;
            int i;
            String str;
            if (C23201a.this.m79389a()) {
                i = 11;
                str = "系统版本过低，无法返回广告";
            } else {
                if (!TextUtils.isEmpty(this.f72339a)) {
                    C23201a c23201a = C23201a.this;
                    c23201a.m79382a(c23201a.f72338e, this.f72339a);
                    C23201a.this.m79393c();
                    C23312c.m80022j(C23201a.this.f72338e.getApplicationContext());
                    C23201a c23201a2 = C23201a.this;
                    c23201a2.m79381a(c23201a2.f72338e);
                    C23201a.this.m79388a(this.f72339a, this.f72340b);
                    adErrorM80315c = null;
                    C23215f.m79515a(C23201a.this.f72338e).mo79498b(this.f72341c);
                    if (adErrorM80315c == null) {
                        C23215f.m79515a(C23201a.this.f72338e).mo79497b(adErrorM80315c.getErrorCode(), adErrorM80315c.getErrorMessage());
                        return;
                    } else {
                        C23215f.m79515a(C23201a.this.f72338e).mo79493a(SystemClock.elapsedRealtime() - this.f72342d);
                        return;
                    }
                }
                i = 1;
                str = "APP_ID为空";
            }
            adErrorM80315c = C23353a.m80315c(i, str);
            C23215f.m79515a(C23201a.this.f72338e).mo79498b(this.f72341c);
            if (adErrorM80315c == null) {
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.p.a$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f72344a;

        public b(Context context) {
            this.f72344a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (TextUtils.isEmpty(C23158b.f71786e)) {
                    return;
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                String[][] strArrM80152a = C23324o.m80152a(this.f72344a);
                HashMap<String, Object> map = new HashMap<>();
                HashMap map2 = new HashMap();
                map2.put("ubix_tx_tag_installed_list", Arrays.toString(strArrM80152a[0]));
                map2.put("ubix_tx_oaid", C23158b.f71786e);
                map.put("EVENT_ATTRS", map2);
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                if (jElapsedRealtime2 <= 0) {
                    jElapsedRealtime2 = 0;
                }
                map.put("EVENT_DURATION", Long.valueOf(jElapsedRealtime2));
                C23215f.m79515a(C23201a.this.f72338e).mo79502c(map);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.p.a$c */
    public class c extends AbstractC23234a.g {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f72346b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ AdLoadCallbackListener f72347c;

        /* JADX INFO: renamed from: com.ubix.ssp.ad.e.p.a$c$a */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C23247g f72349a;

            /* JADX INFO: renamed from: com.ubix.ssp.ad.e.p.a$c$a$a, reason: collision with other inner class name */
            public class RunnableC26300a implements Runnable {
                public RunnableC26300a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (C23158b.f71788g != 2) {
                        c.this.f72347c.onSuccess();
                    } else {
                        c.this.f72347c.onError(C23353a.m80315c(9, "SDK功能已经关闭"));
                    }
                }
            }

            public a(C23247g c23247g) {
                this.f72349a = c23247g;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    C23201a.this.m79387a(this.f72349a, false);
                    C23324o.m80154b(C23201a.this.f72338e);
                    try {
                        C23226a.m79583a(C23201a.this.f72338e).m79584a(c.this.f72346b, new String(Base64.encode(AbstractC23259f.toByteArray(this.f72349a), 10)));
                    } catch (Exception e) {
                        e.printStackTrace();
                        C23329t.m80220d("缓存没成功，不影响后续流程");
                    }
                    if (c.this.f72347c != null) {
                        C23308b.m79952b(new RunnableC26300a());
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                    AdError adErrorM80316d = C23353a.m80316d(6, "空广告体");
                    C23215f.m79515a(C23201a.this.f72338e).mo79492a(adErrorM80316d.getErrorCode(), adErrorM80316d.getErrorMessage());
                    AdLoadCallbackListener adLoadCallbackListener = c.this.f72347c;
                    if (adLoadCallbackListener != null) {
                        adLoadCallbackListener.onError(adErrorM80316d);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: com.ubix.ssp.ad.e.p.a$c$b */
        public class b implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C23237d f72352a;

            public b(C23237d c23237d) {
                this.f72352a = c23237d;
            }

            @Override // java.lang.Runnable
            public void run() {
                AdError adErrorM80316d;
                String strM79612a;
                int i;
                try {
                    C23237d c23237d = this.f72352a;
                    if (c23237d != null) {
                        if (c23237d.f72542c != 200) {
                            strM79612a = "响应异常，请根据返回码检查问题" + this.f72352a.f72542c;
                            i = 5;
                        } else {
                            Exception exc = c23237d.f72544e;
                            if (exc != null) {
                                strM79612a = exc.toString();
                            } else {
                                InputStream inputStream = c23237d.f72541b;
                                if (inputStream != null) {
                                    strM79612a = AbstractC23234a.m79612a(inputStream);
                                } else {
                                    adErrorM80316d = C23353a.m80316d(1, "网络连接异常，请检查网络");
                                }
                            }
                            i = 1;
                        }
                        adErrorM80316d = C23353a.m80316d(i, strM79612a);
                    } else {
                        adErrorM80316d = C23353a.m80316d(2, "请求参数异常，请检查传入的广告参数是否正确");
                    }
                    C23215f.m79515a(C23201a.this.f72338e).mo79492a(adErrorM80316d.getErrorCode(), adErrorM80316d.getErrorMessage());
                    AdLoadCallbackListener adLoadCallbackListener = c.this.f72347c;
                    if (adLoadCallbackListener != null) {
                        adLoadCallbackListener.onError(adErrorM80316d);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        public c(String str, AdLoadCallbackListener adLoadCallbackListener) {
            this.f72346b = str;
            this.f72347c = adLoadCallbackListener;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1525s.AbstractC23234a
        /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void mo78709a(C23247g c23247g) {
            if (c23247g != null) {
                if (C23312c.f72765d == null) {
                    C23312c.f72765d = Executors.newFixedThreadPool(1);
                }
                C23312c.f72765d.execute(new a(c23247g));
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1525s.AbstractC23234a
        /* JADX INFO: renamed from: b */
        public void mo78721b(C23237d c23237d) {
            C23308b.m79952b(new b(c23237d));
        }
    }

    public C23201a(Context context) {
        this.f72338e = context.getApplicationContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m79381a(Context context) {
        if (C23312c.f72765d == null) {
            C23312c.f72765d = Executors.newFixedThreadPool(1);
        }
        C23312c.f72765d.execute(new b(context));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m79382a(Context context, String str) throws Throwable {
        try {
            String androidId = "";
            C23158b.f71786e = TextUtils.isEmpty(C23158b.m78962a().getOaid()) ? "" : C23158b.m78962a().getOaid();
            if (TextUtils.isEmpty(C23158b.f71786e)) {
                C23158b.f71786e = C23270b.m79846b(context);
            }
            if (!TextUtils.isEmpty(C23158b.m78962a().getAndroidId())) {
                androidId = C23158b.m78962a().getAndroidId();
            }
            C23158b.f71787f = androidId;
            if (TextUtils.isEmpty(C23158b.f71787f)) {
                C23158b.f71787f = C23270b.m79843a(context);
            }
            m79395b(context.getApplicationContext(), str);
            C23215f.m79515a(this.f72338e).mo79491a();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m79387a(C23247g c23247g, boolean z) {
        String[] strArr;
        C23158b.f71788g = c23247g.ubixStatus;
        int i = c23247g.ubixDownloadCfmSw;
        if ((i << 1) == 0) {
            i = C23158b.f71793l;
        }
        C23158b.f71793l = i;
        int i2 = c23247g.ubixDeviceIdChkInr;
        C23158b.f71794m = i2 > 0 ? ((long) (i2 * 60)) * 1000 : C23158b.f71794m;
        C23158b.f71795n = c23247g.ubixRetryInr;
        String str = c23247g.ubixWxAppId;
        if (!TextUtils.isEmpty(str)) {
            C23330u.m80232b(this.f72338e, "ubix_sp_named_wx", "wxid", str);
        }
        C23158b.f71797p = c23247g.ubixDpImproveEnable;
        C23158b.f71798q = c23247g.ubixDerestrictOaid;
        C23158b.f71799r = c23247g.ubixRestrictPersonalization;
        C23158b.f71800s = c23247g.ubixDeveloperDetect;
        C23158b.f71801t = c23247g.ubixDeveloperRespond;
        if (c23247g.ubixH5DpBlockSwitch && (strArr = c23247g.ubixH5DpBlockList) != null && strArr.length > 0) {
            C23158b.f71789h = strArr;
            C23158b.f71790i = c23247g.ubixH5DpBlockMode == 1;
        }
        int i3 = c23247g.ubixBannerMaxRequestTimes;
        if (i3 < 0) {
            i3 = 10;
        }
        C23158b.f71802u = i3;
        C23169a.f71996a = c23247g.ubixBannedRequestParams;
        C23158b.f71803v = c23247g.ubixListenPackageInstall;
        int i4 = c23247g.ubixDpBackupType;
        C23158b.f71804w = i4 != 0 ? i4 : 1;
        C23158b.f71805x = c23247g.ubixDpBackupTimeout * 1000;
        if (!TextUtils.isEmpty(c23247g.ubixTechExt)) {
            try {
                JSONObject jSONObject = new JSONObject(c23247g.ubixTechExt);
                if (jSONObject.has("viewRemove")) {
                    C23158b.f71779A = jSONObject.getBoolean("viewRemove");
                }
                if (jSONObject.has("imageMaxCache")) {
                    C23158b.f71780B = jSONObject.getInt("imageMaxCache");
                }
                if (jSONObject.has("gifMaxCache")) {
                    C23158b.f71781C = jSONObject.getInt("gifMaxCache");
                }
            } catch (Throwable unused) {
            }
        }
        C23158b.f71806y = c23247g.ubixRestrictInteraction;
        C23324o.f72925c = c23247g.ubixInstallChkEnable;
        C23324o.f72926d = c23247g.ubixInstallChkType;
        C23324o.f72927e = ((long) c23247g.ubixInstallChkInr) * 1000;
        C23247g.c[] cVarArr = c23247g.ubixAskList;
        if (cVarArr != null) {
            C23324o.f72929g = Arrays.asList(cVarArr);
        }
        C23324o.f72931i = ((long) c23247g.ubixAnalysisInstallChkInr) * 1000;
        C23324o.f72928f = c23247g.ubixAnalysisInstallChkEnable;
        C23247g.c[] cVarArr2 = c23247g.ubixAnalysisAskList;
        if (cVarArr2 != null) {
            C23324o.f72930h = Arrays.asList(cVarArr2);
            C23330u.m80228a(this.f72338e, "ubix_sp_castle", "analysis_detect_insert_list", Boolean.TRUE);
        }
        C23247g.b bVar = c23247g.ubixReplaceDomain;
        if (bVar != null) {
            String str2 = bVar.ubixAdUrl;
            if (!TextUtils.isEmpty(str2) && (str2.startsWith("http://") || str2.startsWith("https://"))) {
                C23330u.m80232b(this.f72338e, "ubix_sp_tower", "server_replace_url", str2);
            }
        }
        C23247g.a aVar = c23247g.ubixCollectModule;
        if (aVar != null) {
            C23215f.f72442d = aVar.ubixCollectType;
            String str3 = aVar.ubixDomain;
            if (!TextUtils.isEmpty(str3) && (str3.startsWith("http://") || str3.startsWith("https://"))) {
                C23330u.m80232b(this.f72338e, "ubix_sp_tower", "collection_server_url", str3);
            }
            C23247g.a.C26305a c26305a = c23247g.ubixCollectModule.ubixMode;
            if (c26305a != null) {
                C23215f.f72440b = c26305a.ubixCount;
                C23215f.f72441c = c26305a.ubixTimes;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m79388a(String str, AdLoadCallbackListener adLoadCallbackListener) {
        C23235b.m79621a(this.f72338e).m79622a(str, new c(str, adLoadCallbackListener));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m79389a() {
        return false;
    }

    /* JADX INFO: renamed from: b */
    private String m79392b() {
        String strM80234d = C23330u.m80234d(this.f72338e, "ubix_sp_beacon", C3722b.f5206b);
        if (!TextUtils.isEmpty(strM80234d)) {
            if (C23169a.m79142a(C3722b.f5206b)) {
                C23312c.m80035v();
            }
            return strM80234d;
        }
        if (!C23158b.f71782a.getExtra().containsKey("UserAgent")) {
            return C23169a.m79142a(C3722b.f5206b) ? C23312c.m80034u() : "";
        }
        String str = C23158b.f71782a.getExtra().get("UserAgent");
        if (TextUtils.isEmpty(str) || !str.startsWith("Mozilla")) {
            return C23169a.m79142a(C3722b.f5206b) ? C23312c.m80034u() : "";
        }
        if (C23169a.m79142a(C3722b.f5206b)) {
            C23312c.m80035v();
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m79393c() {
        try {
            if (f72336c || C23158b.f71796o) {
                return;
            }
            C23226a c23226aM79583a = C23226a.m79583a(C23312c.m80008e());
            ContentValues contentValues = new ContentValues();
            contentValues.put("status", (Integer) 0);
            c23226aM79583a.m79585a();
            c23226aM79583a.m79586a(contentValues, String.format("%s=?", "status"), new String[]{String.valueOf(1)});
            f72336c = true;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public void m79395b(Context context, String str) throws Throwable {
        C23158b.f71792k = str;
        if (C23330u.m80233c(context, "ubix_sp_world", "first_time") <= 0) {
            C23330u.m80227a(context, "ubix_sp_world", "first_time", System.currentTimeMillis());
        }
        int iM80225a = C23330u.m80225a(context, "ubix_sp_world", "open_times", 0);
        C23330u.m80227a(context, "ubix_sp_world", "last_time", System.currentTimeMillis());
        C23330u.m80231b(context, "ubix_sp_world", "open_times", iM80225a);
        try {
            String strM79588b = C23226a.m79583a(context).m79588b(str);
            if (!TextUtils.isEmpty(strM79588b)) {
                m79387a(C23247g.parseFrom(Base64.decode(strM79588b, 10)), true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        C23158b.f71791j = m79392b();
    }

    @Override // com.ubix.ssp.open.manager.InitManager
    public String getSdkVersion() {
        return "2.6.3";
    }

    @Override // com.ubix.ssp.open.manager.InitManager
    public void launchSDK(String str) {
        launchSDK(str, new UBiXAdSetting.Builder().build(), null);
    }

    @Override // com.ubix.ssp.open.manager.InitManager
    public void launchSDK(String str, UBiXAdSetting uBiXAdSetting) {
        String string;
        if (uBiXAdSetting == null) {
            uBiXAdSetting = new UBiXAdSetting.Builder().build();
        }
        launchSDK(str, uBiXAdSetting, null);
        String str2 = f72337d;
        C23329t.m80223e(str2, "launchSDK appId:" + str);
        if (!C23329t.m80214a() || uBiXAdSetting == null) {
            return;
        }
        C23329t.m80223e(str2, "launchSDK UserConfig: \n     getUserId：" + uBiXAdSetting.getUserId() + "\n     getPublisherId：" + uBiXAdSetting.getPublisherId() + "\n     getAge：" + uBiXAdSetting.getAge() + "\n     getGender：" + uBiXAdSetting.getGender() + "\n     getExtra：" + uBiXAdSetting.getExtra() + "\n     isUseTextureView：" + uBiXAdSetting.isUseTextureView());
        if (uBiXAdSetting.getPrivacyManager() != null) {
            StringBuilder sb = new StringBuilder();
            sb.append("launchSDK privacyManager: \n     开关类：\n     isCanUsePhoneState：");
            sb.append(uBiXAdSetting.getPrivacyManager().isCanUsePhoneState());
            sb.append("\n     isCanUseAndroidId：");
            sb.append(uBiXAdSetting.getPrivacyManager().isCanUseAndroidId());
            sb.append("\n     isCanUseOaid：");
            sb.append(uBiXAdSetting.getPrivacyManager().isCanUseOaid());
            sb.append("\n     isTrustOaid：");
            sb.append(uBiXAdSetting.getPrivacyManager().isTrustOaid());
            sb.append("\n     isCanGetAppList：");
            sb.append(uBiXAdSetting.getPrivacyManager().isCanGetAppList());
            sb.append("\n     isCanUseLocation：");
            sb.append(uBiXAdSetting.getPrivacyManager().isCanUseLocation());
            sb.append("\n     isCanUseMacAddress：");
            sb.append(uBiXAdSetting.getPrivacyManager().isCanUseMacAddress());
            sb.append("\n     isCanUseWifiStatus：");
            sb.append(uBiXAdSetting.getPrivacyManager().isCanUseWifiStatus());
            sb.append("\n     isCanUseWriteExternal：");
            sb.append(uBiXAdSetting.getPrivacyManager().isCanUseWriteExternal());
            sb.append("\n     传入类：\n     getAndroidId：");
            sb.append(uBiXAdSetting.getPrivacyManager().getAndroidId());
            sb.append("\n     getOaid：");
            sb.append(uBiXAdSetting.getPrivacyManager().getOaid());
            sb.append("\n     getLocation：");
            sb.append(uBiXAdSetting.getPrivacyManager() == null ? "" : Arrays.toString(uBiXAdSetting.getPrivacyManager().getLocation()));
            sb.append("\n     getMacAddr：");
            sb.append(uBiXAdSetting.getPrivacyManager().getMacAddr());
            sb.append("\n     getImei：");
            sb.append(uBiXAdSetting.getPrivacyManager().getImei());
            sb.append("\n     getPersonalizedState：");
            sb.append(uBiXAdSetting.getPrivacyManager().getPersonalizedState());
            sb.append("\n     getProgrammaticRecommendState：");
            sb.append(uBiXAdSetting.getPrivacyManager().getProgrammaticRecommendState());
            sb.append("\n     用户信息：\n     getUserId：");
            sb.append(uBiXAdSetting.getUserId());
            sb.append("\n     getPublisherId：");
            sb.append(uBiXAdSetting.getPublisherId());
            sb.append("\n     getAge：");
            sb.append(uBiXAdSetting.getAge());
            sb.append("\n     getGender：");
            sb.append(uBiXAdSetting.getGender());
            sb.append("\n     getExtra：");
            sb.append(uBiXAdSetting.getExtra());
            sb.append("\n     isUseTextureView：");
            sb.append(uBiXAdSetting.isUseTextureView());
            string = sb.toString();
        } else {
            string = "launchSDK privacyManager is null";
        }
        C23329t.m80223e(str2, string);
    }

    @Override // com.ubix.ssp.open.manager.InitManager
    public void launchSDK(String str, UBiXAdSetting uBiXAdSetting, AdLoadCallbackListener adLoadCallbackListener) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jCurrentTimeMillis = System.currentTimeMillis();
        C23312c.m80024k(this.f72338e);
        C23329t.m80215b();
        C23158b.f71792k = str;
        C23158b.f71782a = uBiXAdSetting;
        if (C23312c.f72765d == null) {
            C23312c.f72765d = Executors.newFixedThreadPool(1);
        }
        C23312c.f72765d.execute(new a(str, adLoadCallbackListener, jCurrentTimeMillis, jElapsedRealtime));
    }

    @Override // com.ubix.ssp.open.manager.InitManager
    public void setDebugLog(boolean z) {
        C23329t.f73004a = z;
    }
}
