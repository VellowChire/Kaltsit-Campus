package com.meishu.sdk.core.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.widget.Toast;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.NativeModel;
import com.byazt.p549nr.BaseConstants;
import com.google.gson.Gson;
import com.meishu.sdk.activity.C15897a;
import com.meishu.sdk.activity.MeishuWebviewActivity;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.download.C15962a;
import com.meishu.sdk.core.loader.C15973a;
import com.meishu.sdk.core.loader.ShareInteractionListener;
import com.meishu.sdk.core.p1175ad.AdSlot;
import com.meishu.sdk.core.p1175ad.AdType;
import com.meishu.sdk.core.p1175ad.BaseAdSlot;
import com.meishu.sdk.core.p1175ad.IAd;
import com.meishu.sdk.core.p1175ad.splash.AbstractC15937c;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.service.C16043d;
import com.meishu.sdk.core.uri.C16048c;
import com.meishu.sdk.core.utils.C16109p0;
import com.meishu.sdk.core.utils.C16127v0;
import com.meishu.sdk.core.utils.DownloadUtils;
import com.meishu.sdk.core.utils.PackageBean;
import com.meishu.sdk.core.view.TouchPositionListener;
import com.meishu.sdk.meishu_ad.nativ.C16231d;
import com.meishu.sdk.meishu_ad.nativ.NormalMediaView;
import com.meishu.sdk.meishu_ad.view.DownLoadDialogActivity;
import com.meishu.sdk.platform.p1179ms.InterfaceC16465c;
import com.meishu.sdk.platform.p1179ms.splash.ShakeResult;
import com.taobao.android.ultron.datamodel.imp.DMRequester;
import com.tencent.p1478mm.opensdk.modelbase.BaseReq;
import com.tencent.p1478mm.opensdk.modelbiz.WXLaunchMiniProgram;
import java.io.File;
import java.lang.ref.Reference;
import java.lang.ref.SoftReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.f */
/* JADX INFO: compiled from: ClickHandler.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16078f {

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.f$a */
    /* JADX INFO: compiled from: ClickHandler.java */
    public class a extends RunnableC16036l {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ SoftReference f60180a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AdSlot f60181b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ SoftReference f60182c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C16100m0 f60183d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List f60184e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ boolean f60185f;

        public a(SoftReference softReference, AdSlot adSlot, SoftReference softReference2, C16100m0 c16100m0, List list, boolean z) {
            this.f60180a = softReference;
            this.f60181b = adSlot;
            this.f60182c = softReference2;
            this.f60183d = c16100m0;
            this.f60184e = list;
            this.f60185f = z;
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            String str;
            String[] eventUrl;
            String str2;
            String[] eventUrl2;
            long jCurrentTimeMillis = System.currentTimeMillis();
            Gson gson = new Gson();
            int i = C16115r0.f60276k;
            int i2 = i > 0 ? i * 1000 : 2000;
            boolean z = false;
            boolean z2 = false;
            while (System.currentTimeMillis() - jCurrentTimeMillis <= 5000) {
                try {
                    PackageBean.AdBean adBean = C16115r0.f60278m;
                    if (adBean != null && adBean.getCrdpf() == 1 && !this.f60184e.isEmpty() && !((Boolean) this.f60184e.get(0)).booleanValue()) {
                        LogUtil.m71801d("ClickHandler", "open deeplink fail. break");
                        C16078f.m71857a((Context) this.f60180a.get(), this.f60181b, (InterfaceC16465c) this.f60182c.get(), this.f60183d.f60231e ? 1 : 0);
                        return;
                    }
                } catch (Exception unused) {
                }
                if (!C16078f.m71870a(this.f60180a) || !C16078f.m71870a(this.f60182c)) {
                    LogUtil.m71801d("ClickHandler", "reference invalid. break");
                    C16078f.m71857a((Context) this.f60180a.get(), this.f60181b, (InterfaceC16465c) this.f60182c.get(), this.f60183d.f60231e ? 1 : 0);
                    return;
                }
                try {
                    Thread.sleep(500L);
                    try {
                        try {
                        } catch (Throwable th) {
                            th = th;
                            z = false;
                            z2 = true;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        z = z;
                        z2 = z2;
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                if (!C16043d.m71787a()) {
                    try {
                        try {
                            Thread.sleep(500L);
                        } catch (InterruptedException e2) {
                            e2.printStackTrace();
                        }
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        if (C16043d.m71787a()) {
                            if (!z2 && C16078f.m71868a(this.f60181b, (InterfaceC16465c) this.f60182c.get())) {
                                PackageBean.HappyBean happyBean = C16115r0.f60275j;
                                if (happyBean != null) {
                                    happyBean.setLastTime(System.currentTimeMillis());
                                    C16114r.m71956a().m71964b("happybean", gson.toJson(C16115r0.f60275j));
                                    AdSdk.getSharedPreferences().edit().putString("happybean", gson.toJson(C16115r0.f60275j)).apply();
                                }
                                AdSlot adSlot = this.f60181b;
                                if (adSlot instanceof BaseAdSlot) {
                                    String dpsign = ((BaseAdSlot) adSlot).getDPSIGN();
                                    eventUrl2 = ((BaseAdSlot) this.f60181b).getEventUrl();
                                    str2 = dpsign;
                                } else {
                                    str2 = null;
                                    eventUrl2 = null;
                                }
                                C16109p0.m71943a((Context) this.f60180a.get(), this.f60181b.getDeep_link(), this.f60181b.getDpSign(), this.f60181b.getDp_start(), str2, eventUrl2, this.f60185f);
                                try {
                                    Thread.sleep(i2);
                                } catch (InterruptedException e3) {
                                    e3.printStackTrace();
                                }
                                if (C16043d.m71787a()) {
                                    return;
                                }
                                C16078f.m71859a(this.f60181b, (Context) this.f60180a.get(), (InterfaceC16465c) this.f60182c.get(), this.f60183d.f60231e);
                                return;
                            }
                            z = true;
                        } else {
                            if (jCurrentTimeMillis2 >= i2) {
                                C16078f.m71859a(this.f60181b, (Context) this.f60180a.get(), (InterfaceC16465c) this.f60182c.get(), this.f60183d.f60231e);
                                return;
                            }
                            z = true;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        z = true;
                        z2 = z2;
                    }
                } else if (z && !z2 && C16078f.m71868a(this.f60181b, (InterfaceC16465c) this.f60182c.get())) {
                    PackageBean.HappyBean happyBean2 = C16115r0.f60275j;
                    if (happyBean2 != null) {
                        happyBean2.setLastTime(System.currentTimeMillis());
                        C16114r.m71956a().m71964b("happybean", gson.toJson(C16115r0.f60275j));
                        AdSdk.getSharedPreferences().edit().putString("happybean", gson.toJson(C16115r0.f60275j)).apply();
                    }
                    AdSlot adSlot2 = this.f60181b;
                    if (adSlot2 instanceof BaseAdSlot) {
                        String dpsign2 = ((BaseAdSlot) adSlot2).getDPSIGN();
                        eventUrl = ((BaseAdSlot) this.f60181b).getEventUrl();
                        str = dpsign2;
                    } else {
                        str = null;
                        eventUrl = null;
                    }
                    C16109p0.m71943a((Context) this.f60180a.get(), this.f60181b.getDeep_link(), this.f60181b.getDpSign(), this.f60181b.getDp_start(), str, eventUrl, this.f60185f);
                    try {
                        Thread.sleep(i2);
                    } catch (InterruptedException e4) {
                        e4.printStackTrace();
                    }
                    if (C16043d.m71787a()) {
                        return;
                    }
                    C16078f.m71859a(this.f60181b, (Context) this.f60180a.get(), (InterfaceC16465c) this.f60182c.get(), this.f60183d.f60231e);
                    return;
                }
                th.printStackTrace();
            }
            LogUtil.m71801d("ClickHandler", "check self background timeout");
            C16078f.m71857a((Context) this.f60180a.get(), this.f60181b, (InterfaceC16465c) this.f60182c.get(), this.f60183d.f60231e ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.f$b */
    /* JADX INFO: compiled from: ClickHandler.java */
    public class b extends RunnableC16036l {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Method f60186a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC16465c f60187b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f60188c;

        public b(Method method, InterfaceC16465c interfaceC16465c, boolean z) {
            this.f60186a = method;
            this.f60187b = interfaceC16465c;
            this.f60188c = z;
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            try {
                this.f60186a.setAccessible(true);
                this.f60186a.invoke(this.f60187b.getInteractionListener(), Boolean.valueOf(this.f60188c));
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0120 A[PHI: r6 r7 r8
  0x0120: PHI (r6v4 java.lang.String) = 
  (r6v3 java.lang.String)
  (r6v2 java.lang.String)
  (r6v2 java.lang.String)
  (r6v2 java.lang.String)
  (r6v6 java.lang.String)
 binds: [B:85:0x0124, B:65:0x00ea, B:67:0x00f4, B:69:0x00fc, B:80:0x0117] A[DONT_GENERATE, DONT_INLINE]
  0x0120: PHI (r7v4 java.lang.String) = 
  (r7v3 java.lang.String)
  (r7v2 java.lang.String)
  (r7v2 java.lang.String)
  (r7v2 java.lang.String)
  (r7v6 java.lang.String)
 binds: [B:85:0x0124, B:65:0x00ea, B:67:0x00f4, B:69:0x00fc, B:80:0x0117] A[DONT_GENERATE, DONT_INLINE]
  0x0120: PHI (r8v6 java.lang.String) = 
  (r8v5 java.lang.String)
  (r8v4 java.lang.String)
  (r8v4 java.lang.String)
  (r8v4 java.lang.String)
  (r8v8 java.lang.String)
 binds: [B:85:0x0124, B:65:0x00ea, B:67:0x00f4, B:69:0x00fc, B:80:0x0117] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m71854a(String str, IAd iAd) {
        String str2;
        String default_coord;
        TouchPositionListener.TouchPosition touchPosition = iAd.getTouchData().getTouchPosition();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int upY = -999;
        String strValueOf = String.valueOf((touchPosition == null || touchPosition.getDownX() == 0) ? -999 : touchPosition.getDownX());
        String strValueOf2 = String.valueOf((touchPosition == null || touchPosition.getDownY() == 0) ? -999 : touchPosition.getDownY());
        String strValueOf3 = String.valueOf((touchPosition == null || touchPosition.getUpX() == 0) ? -999 : touchPosition.getUpX());
        if (touchPosition != null && touchPosition.getUpY() != 0) {
            upY = touchPosition.getUpY();
        }
        String strValueOf4 = String.valueOf(upY);
        String strValueOf5 = String.valueOf((touchPosition == null || touchPosition.getTouchTime() == null) ? jCurrentTimeMillis / 1000 : touchPosition.getTouchTime().getTime() / 1000);
        if (touchPosition != null && touchPosition.getTouchTime() != null) {
            jCurrentTimeMillis = touchPosition.getTouchTime().getTime();
        }
        String strValueOf6 = String.valueOf(jCurrentTimeMillis);
        String strValueOf7 = String.valueOf((touchPosition == null || touchPosition.getDownTime() == null) ? "__M_DOWN_TIME__" : Long.valueOf(touchPosition.getDownTime().getTime()));
        String strValueOf8 = String.valueOf((touchPosition == null || touchPosition.getUpTime() == null) ? "__M_UP_TIME__" : Long.valueOf(touchPosition.getUpTime().getTime()));
        try {
            int iM71931b = (int) C16099m.m71931b(AdSdk.getContext(), Integer.MIN_VALUE);
            if (String.valueOf(iM71931b).equals(strValueOf3)) {
                strValueOf3 = "0";
            }
            if (String.valueOf(iM71931b).equals(strValueOf4)) {
                strValueOf4 = "0";
            }
        } catch (Throwable unused) {
        }
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (iAd instanceof InterfaceC16465c) {
            AdSlot adSlotMo72070a = ((InterfaceC16465c) iAd).mo72070a();
            if (!(adSlotMo72070a instanceof BaseAdSlot) || (default_coord = ((BaseAdSlot) adSlotMo72070a).getDefault_coord()) == null) {
                str2 = strValueOf4;
            } else {
                if ("-999".equals(strValueOf)) {
                    strValueOf = default_coord;
                }
                if ("-999".equals(strValueOf2)) {
                    strValueOf2 = default_coord;
                }
                if ("-999".equals(strValueOf3)) {
                    strValueOf3 = default_coord;
                }
                if ("-999".equals(strValueOf4)) {
                    str2 = default_coord;
                }
            }
        }
        return m71856a(str, strValueOf, strValueOf2, strValueOf3, str2, strValueOf5, strValueOf6, strValueOf7, strValueOf8);
    }

    /* JADX INFO: renamed from: b */
    public static void m71874b(InterfaceC16465c interfaceC16465c, Context context, AdSlot adSlot, boolean z) {
        if (adSlot != null) {
            try {
                if (adSlot.getdUrl() == null || adSlot.getdUrl().length <= 0) {
                    return;
                }
                boolean isRewardUseBrowser = interfaceC16465c.mo72070a() instanceof BaseAdSlot ? ((BaseAdSlot) interfaceC16465c.mo72070a()).getIsRewardUseBrowser() : false;
                if (!z && !isRewardUseBrowser) {
                    if (interfaceC16465c.getInteractionListener() instanceof ShareInteractionListener) {
                        try {
                            Class<? extends Activity> clsWebViewActivity = AdSdk.adConfig() != null ? AdSdk.adConfig().webViewActivity() : null;
                            if (clsWebViewActivity == null) {
                                clsWebViewActivity = MeishuWebviewActivity.class;
                            }
                            clsWebViewActivity.getDeclaredMethod("setShareListener", ShareInteractionListener.class).invoke(null, (ShareInteractionListener) interfaceC16465c.getInteractionListener());
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                    C16048c.f60031c.m71791a(context, m71854a(adSlot.getdUrl()[0], (IAd) interfaceC16465c), adSlot);
                    return;
                }
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(adSlot.getdUrl()[0]));
                intent.addFlags(268435456);
                context.startActivity(intent);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m71878c(Context context, InterfaceC16465c interfaceC16465c) {
        try {
            if (AdSdk.adConfig() == null || (AdSdk.adConfig().downloadConfirm() != 1 && (AdSdk.adConfig().downloadConfirm() != 0 || m71876b(context)))) {
                String[] strArrM71871a = m71871a(interfaceC16465c.mo72070a().getDn_start(), interfaceC16465c);
                String[] strArrM71871a2 = m71871a(interfaceC16465c.mo72070a().getDn_succ(), interfaceC16465c);
                String[] strArrM71871a3 = m71871a(interfaceC16465c.mo72070a().getDn_inst_start(), interfaceC16465c);
                String[] strArrM71871a4 = m71871a(interfaceC16465c.mo72070a().getDn_inst_succ(), interfaceC16465c);
                String str = interfaceC16465c.mo72070a().getdUrl()[0];
                String appName = interfaceC16465c.mo72070a().getAppName();
                String packageName = interfaceC16465c.mo72070a().getPackageName();
                String str2 = appName == null ? "" : appName;
                try {
                    Map<Integer, C16097l0> map = DownloadUtils.f60038h;
                    DownloadUtils.C16052c.f60068a.m71799a(context.getApplicationContext(), str, str2, packageName, strArrM71871a, strArrM71871a2, strArrM71871a3, strArrM71871a4);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                Toast.makeText(context.getApplicationContext(), "开始下载", 0).show();
                return;
            }
            DownLoadDialogActivity.f60951y = interfaceC16465c;
            Intent intent = new Intent(context, (Class<?>) DownLoadDialogActivity.class);
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m71873b(AdSlot adSlot, InterfaceC16465c interfaceC16465c) {
        try {
            String[] dp_start = adSlot.getDp_start();
            if (dp_start != null) {
                LogUtil.m71801d("ClickHandler", "send dp_start");
                for (int i = 0; i < dp_start.length; i++) {
                    if (!TextUtils.isEmpty(dp_start[i])) {
                        dp_start[i] = m71855a(dp_start[i], interfaceC16465c);
                    }
                }
                adSlot.setDp_start(dp_start);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m71856a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        return TextUtils.replace(str, new String[]{"__DOWN_X__", "__DOWN_Y__", "__UP_X__", "__UP_Y__", "__MS_EVENT_SEC__", "__MS_EVENT_MSEC__", "__M_DOWN_TIME__", "__M_UP_TIME__"}, new String[]{String.valueOf(str2), String.valueOf(str3), String.valueOf(str4), String.valueOf(str5), String.valueOf(str6), String.valueOf(str7), String.valueOf(str8), String.valueOf(str9)}).toString();
    }

    /* JADX INFO: renamed from: b */
    public static void m71872b(Context context, InterfaceC16465c interfaceC16465c) {
        try {
            if (!m71866a(context)) {
                Toast.makeText(context.getApplicationContext(), "请检查网络连接", 0).show();
                return;
            }
            AdSlot adSlotMo72070a = interfaceC16465c.mo72070a();
            if (adSlotMo72070a.getdUrl() == null || adSlotMo72070a.getdUrl().length <= 0) {
                return;
            }
            adSlotMo72070a.getdUrl();
            String str = C15962a.a.f59833a.f59832c;
            String strReplace = adSlotMo72070a.getdUrl()[0].substring(adSlotMo72070a.getdUrl()[0].lastIndexOf("/")).replace("/", "");
            try {
                strReplace = C16101m1.m71934a(MessageDigest.getInstance("MD5").digest(adSlotMo72070a.getdUrl()[0].getBytes())).toLowerCase() + ".apk";
            } catch (NoSuchAlgorithmException e) {
                e.printStackTrace();
            }
            File file = new File(str, strReplace);
            if (file.exists()) {
                LogUtil.m71802e("ClickHandler", "file install");
                String[] strArrM71871a = m71871a(interfaceC16465c.mo72070a().getDn_start(), interfaceC16465c);
                String[] strArrM71871a2 = m71871a(interfaceC16465c.mo72070a().getDn_succ(), interfaceC16465c);
                String[] strArrM71871a3 = m71871a(interfaceC16465c.mo72070a().getDn_inst_start(), interfaceC16465c);
                String[] strArrM71871a4 = m71871a(interfaceC16465c.mo72070a().getDn_inst_succ(), interfaceC16465c);
                String appName = interfaceC16465c.mo72070a().getAppName();
                String packageName = interfaceC16465c.mo72070a().getPackageName();
                Map<Integer, C16097l0> map = DownloadUtils.f60038h;
                C16097l0 c16097l0 = new C16097l0();
                c16097l0.f60221b = appName;
                c16097l0.f60222c = packageName;
                c16097l0.f60223d = strArrM71871a;
                c16097l0.f60224e = strArrM71871a2;
                c16097l0.f60225f = strArrM71871a3;
                c16097l0.f60226g = strArrM71871a4;
                DownloadUtils.m71794a(context);
                DownloadUtils.m71795a(context, file, c16097l0);
                return;
            }
            LogUtil.m71802e("ClickHandler", "file not exists");
            m71878c(context, interfaceC16465c);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m71855a(String str, InterfaceC16465c interfaceC16465c) {
        Throwable th;
        String strM71856a;
        String clickid = "__CLICK_ID__";
        try {
            AdSlot adSlotMo72070a = interfaceC16465c.mo72070a();
            if (adSlotMo72070a instanceof BaseAdSlot) {
                try {
                    int clkActType = ((BaseAdSlot) adSlotMo72070a).getClkActType();
                    if (clkActType != 4 && clkActType != 8 && clkActType != 64 && clkActType != 256) {
                        strM71856a = m71854a(str, (IAd) interfaceC16465c);
                    } else {
                        String default_coord = ((BaseAdSlot) adSlotMo72070a).getDefault_coord();
                        if (default_coord != null) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            strM71856a = m71856a(str, default_coord, default_coord, default_coord, default_coord, String.valueOf(jCurrentTimeMillis / 1000), String.valueOf(jCurrentTimeMillis), "__M_DOWN_TIME__", "__M_UP_TIME__");
                        } else {
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            strM71856a = m71856a(str, "-999", "-999", "-999", "-999", String.valueOf(jCurrentTimeMillis2 / 1000), String.valueOf(jCurrentTimeMillis2), "__M_DOWN_TIME__", "__M_UP_TIME__");
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    strM71856a = str;
                }
                try {
                    strM71856a = m71853a(strM71856a, (BaseAdSlot) adSlotMo72070a);
                } catch (Throwable th3) {
                    th = th3;
                    th.printStackTrace();
                }
            } else {
                strM71856a = str;
            }
            String[] strArr = {"__CLICK_ID__"};
            String[] strArr2 = new String[1];
            if (!TextUtils.isEmpty(adSlotMo72070a.getClickid())) {
                clickid = adSlotMo72070a.getClickid();
            }
            strArr2[0] = clickid;
            return TextUtils.replace(strM71856a, strArr, strArr2).toString();
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m71876b(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                return false;
            }
            return activeNetworkInfo.getTypeName().equalsIgnoreCase("WIFI");
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m71853a(String str, BaseAdSlot baseAdSlot) {
        BaseAdSlot.ClickExtInfo clickExtInfo;
        try {
            return (TextUtils.isEmpty(str) || baseAdSlot == null || baseAdSlot.getAppendInfo() == null || (clickExtInfo = baseAdSlot.getAppendInfo().getClickExtInfo()) == null) ? str : TextUtils.replace(str, new String[]{"__REWARD_TMP_ID__", "__WEB_TEMP_ID__"}, new String[]{String.valueOf(clickExtInfo.getRewardTempId()), String.valueOf(clickExtInfo.getWebTempId())}).toString();
        } catch (Throwable th) {
            th.printStackTrace();
            return str;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m71875b(InterfaceC16465c interfaceC16465c, boolean z) {
        Method declaredMethod;
        try {
            if ((interfaceC16465c instanceof AbstractC15937c) && (interfaceC16465c.mo72070a() instanceof BaseAdSlot) && ((BaseAdSlot) interfaceC16465c.mo72070a()).getCbc() == 0) {
                String str = new String(C16083g1.m71890a("ZHI="));
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                try {
                    declaredMethod = interfaceC16465c.getInteractionListener().getClass().getDeclaredMethod(str, Boolean.TYPE);
                } catch (Throwable unused) {
                    declaredMethod = null;
                }
                if (declaredMethod == null) {
                    try {
                        declaredMethod = interfaceC16465c.getInteractionListener().getClass().getDeclaredMethod(str, Boolean.class);
                    } catch (Throwable unused2) {
                    }
                }
                if (declaredMethod == null) {
                    return;
                }
                SdkHandler.getInstance().postDelay(new b(declaredMethod, interfaceC16465c, z), 0L);
            }
        } catch (Throwable unused3) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71862a(InterfaceC16465c interfaceC16465c, boolean z) {
        try {
            LogUtil.m71801d("ClickHandler", "handleClick");
            AdSlot adSlotMo72070a = interfaceC16465c.mo72070a();
            m71861a(interfaceC16465c, adSlotMo72070a);
            try {
                if (interfaceC16465c.mo72070a() instanceof BaseAdSlot) {
                    ((BaseAdSlot) interfaceC16465c.mo72070a()).getAppendInfo().setHasClicked(true);
                }
            } catch (Exception unused) {
            }
            Context context = interfaceC16465c.getContext();
            if (interfaceC16465c.mo72072b() == AdType.FEED && (interfaceC16465c instanceof C16231d) && ((C16231d) interfaceC16465c).f60670b == 2 && ((C16231d) interfaceC16465c).f60675g && (interfaceC16465c.getAdView() instanceof NormalMediaView)) {
                ((NormalMediaView) interfaceC16465c.getAdView()).m72088a(z);
                return;
            }
            if (!TextUtils.isEmpty(adSlotMo72070a.getWx_username())) {
                try {
                    String[] wx_start = adSlotMo72070a.getWx_start();
                    if (wx_start != null) {
                        LogUtil.m71801d("ClickHandler", "send wx_start");
                        for (String str : wx_start) {
                            if (!TextUtils.isEmpty(str)) {
                                C16063a0.m71815a(context, m71855a(C16088i0.m71902a(str), interfaceC16465c), new C16087i());
                            }
                        }
                    }
                    String wx_appid = (!(adSlotMo72070a instanceof BaseAdSlot) || TextUtils.isEmpty(((BaseAdSlot) adSlotMo72070a).getWx_appid())) ? null : ((BaseAdSlot) adSlotMo72070a).getWx_appid();
                    if (wx_appid == null) {
                        wx_appid = AdSdk.getSharedPreferences().getString("wx_appid", null);
                    }
                    if (wx_appid == null) {
                        wx_appid = AdSdk.adConfig() != null ? AdSdk.adConfig().getWxAppid() : null;
                    }
                    Object objM71851a = m71851a(context, wx_appid, adSlotMo72070a);
                    if (objM71851a instanceof Boolean) {
                        if (((Boolean) objM71851a).booleanValue()) {
                            String[] wx_succ = adSlotMo72070a.getWx_succ();
                            if (wx_succ != null) {
                                LogUtil.m71801d("ClickHandler", "send wx_success");
                                for (String str2 : wx_succ) {
                                    if (!TextUtils.isEmpty(str2)) {
                                        C16063a0.m71815a(context, m71855a(C16088i0.m71902a(str2), interfaceC16465c), new C16087i());
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        String[] wx_fail = adSlotMo72070a.getWx_fail();
                        if (wx_fail != null) {
                            LogUtil.m71801d("ClickHandler", "send wx_fail");
                            for (String str3 : wx_fail) {
                                if (!TextUtils.isEmpty(str3)) {
                                    C16063a0.m71815a(context, m71855a(C16088i0.m71902a(str3), interfaceC16465c), new C16087i());
                                }
                            }
                        }
                    }
                } catch (Exception unused2) {
                    String[] wx_fail2 = adSlotMo72070a.getWx_fail();
                    if (wx_fail2 != null) {
                        LogUtil.m71801d("ClickHandler", "send wx_start");
                        for (String str4 : wx_fail2) {
                            if (!TextUtils.isEmpty(str4)) {
                                C16063a0.m71815a(context, m71855a(C16088i0.m71902a(str4), interfaceC16465c), new C16087i());
                            }
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(adSlotMo72070a.getDeep_link())) {
                try {
                    Intent uri = Intent.parseUri(adSlotMo72070a.getDeep_link(), 0);
                    uri.addCategory("android.intent.category.BROWSABLE");
                    uri.setComponent(null);
                    uri.setSelector(null);
                    if (uri.resolveActivity(AdSdk.getContext().getPackageManager()) != null) {
                        if (m71867a(context != null ? context : AdSdk.getContext(), adSlotMo72070a, interfaceC16465c, true, z, null)) {
                            return;
                        }
                    } else {
                        m71875b(interfaceC16465c, false);
                        m71857a(context, adSlotMo72070a, interfaceC16465c, 3);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            m71860a(interfaceC16465c, context, adSlotMo72070a, true);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m71877b(String str) {
        try {
            HashMap<String, Integer> map = C16115r0.f60273h;
            if (!TextUtils.isEmpty(str) && map != null && !map.isEmpty()) {
                String scheme = Uri.parse(str).getScheme();
                if (TextUtils.isEmpty(scheme)) {
                    return false;
                }
                Iterator<String> it = map.keySet().iterator();
                while (it.hasNext()) {
                    if (scheme.equalsIgnoreCase(it.next())) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Throwable th) {
            StringBuilder sbM71655a = C15897a.m71655a("isDeepLinkLimited error: ");
            sbM71655a.append(th.getMessage());
            LogUtil.m71802e("ClickHandler", sbM71655a.toString());
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71861a(InterfaceC16465c interfaceC16465c, AdSlot adSlot) {
        boolean z;
        int i = 0;
        String str = null;
        try {
            if (adSlot instanceof BaseAdSlot) {
                str = ((BaseAdSlot) adSlot).getPower_index() + SymbolExpUtil.SYMBOL_COMMA + ((BaseAdSlot) adSlot).getClkPower();
                ((BaseAdSlot) adSlot).getLoadedTime();
                String posId = ((BaseAdSlot) adSlot).getPosId();
                C16127v0.m71994a(posId, 4);
                C16127v0.a aVar = C16127v0.f60328a.get(posId + ((BaseAdSlot) adSlot).getLoadedTime());
                if (aVar == null) {
                    aVar = new C16127v0.a();
                }
                z = !aVar.f60332b ? aVar.f60331a : false;
                if (!z) {
                    try {
                        C16127v0.m71994a(posId, 8);
                    } catch (Exception e) {
                        e = e;
                        try {
                            e.printStackTrace();
                        } catch (Exception e2) {
                            e2.printStackTrace();
                            return;
                        }
                    }
                }
                aVar.f60332b = true;
                C16127v0.f60328a.put(posId + ((BaseAdSlot) adSlot).getLoadedTime(), aVar);
            } else {
                z = false;
            }
        } catch (Exception e3) {
            e = e3;
            z = false;
        }
        String[] clickUrl = adSlot.getClickUrl();
        if (clickUrl != null) {
            LogUtil.m71801d("ClickHandler", "send handleClick");
            for (String strM71852a : clickUrl) {
                if (!TextUtils.isEmpty(strM71852a)) {
                    if (interfaceC16465c.getAdView() != null) {
                        strM71852a = C16088i0.m71903a(strM71852a, interfaceC16465c.getAdView().getWidth(), interfaceC16465c.getAdView().getHeight());
                    }
                    if (z) {
                        if (((BaseAdSlot) adSlot).getDclk() != null) {
                            str = ((BaseAdSlot) adSlot).getDclk().getPower() + SymbolExpUtil.SYMBOL_COMMA + ((BaseAdSlot) adSlot).getClkPower();
                        }
                        strM71852a = strM71852a.replace("__MS_DCLK_S__", "1");
                    }
                    if (adSlot instanceof BaseAdSlot) {
                        int clkActType = ((BaseAdSlot) adSlot).getClkActType();
                        String strReplace = strM71852a.replace("__MS_CT__", String.valueOf(clkActType));
                        if (clkActType == 4 || clkActType == 8 || clkActType == 64 || clkActType == 256) {
                            if (TextUtils.isEmpty(str)) {
                                str = ((BaseAdSlot) adSlot).getPower_index() + SymbolExpUtil.SYMBOL_COMMA + ((BaseAdSlot) adSlot).getClkPower();
                            }
                            strReplace = strReplace.replace("__MS_CP__", C16088i0.m71913b(str));
                        }
                        strM71852a = m71852a(strReplace, clkActType, ((BaseAdSlot) adSlot).getShakeResult());
                    }
                    C16063a0.m71815a(interfaceC16465c.getAdView().getContext(), m71855a(strM71852a, interfaceC16465c), new C16087i());
                }
            }
        }
        String[] strArr = adSlot.getdUrl();
        if (strArr != null) {
            String[] strArr2 = new String[strArr.length];
            int length = strArr.length;
            int i2 = 0;
            while (i < length) {
                strArr2[i2] = m71855a(strArr[i], interfaceC16465c);
                i++;
                i2++;
            }
            adSlot.setdUrl(strArr2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m71860a(InterfaceC16465c interfaceC16465c, Context context, AdSlot adSlot, boolean z) {
        try {
            boolean z2 = true;
            if (interfaceC16465c.getInteractionType() == 1) {
                if (interfaceC16465c.mo72070a().getDirect_market() == 1 && !TextUtils.isEmpty(interfaceC16465c.mo72070a().getPackageName())) {
                    m71858a(context, interfaceC16465c);
                    return;
                } else {
                    m71872b(context, interfaceC16465c);
                    return;
                }
            }
            if (interfaceC16465c.getInteractionType() == 0) {
                if (z) {
                    boolean z3 = C16115r0.f60280o == 1;
                    if (adSlot instanceof BaseAdSlot) {
                        BaseAdSlot baseAdSlot = (BaseAdSlot) adSlot;
                        if (baseAdSlot.getUob() == null) {
                            z2 = z3;
                        } else if (baseAdSlot.getUob().intValue() != 1) {
                            z2 = false;
                        }
                    }
                    m71874b(interfaceC16465c, context, adSlot, z2);
                    return;
                }
                try {
                    C16110p1.m71947a(((BaseAdSlot) adSlot).getEventUrl());
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m71852a(String str, int i, ShakeResult shakeResult) {
        int i2;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            int i3 = 1;
            if (2 == i || 1 == i || 512 == i) {
                i2 = 1;
                i3 = 0;
            } else {
                if (4 == i || 64 == i) {
                    if (shakeResult != null) {
                        str = TextUtils.replace(str, new String[]{"__M_XMAX_ACC__", "__M_YMAX_ACC__", "__M_ZMAX_ACC__"}, new String[]{String.valueOf((int) (shakeResult.getShakeX() * 100.0f)), String.valueOf((int) (shakeResult.getShakeY() * 100.0f)), String.valueOf((int) (shakeResult.getShakeZ() * 100.0f))}).toString();
                    }
                    i2 = 2;
                } else if (8 == i || 256 == i) {
                    i2 = 5;
                    if (shakeResult != null) {
                        str = TextUtils.replace(str, new String[]{"__M_TURN_X__", "__M_TURN_Y__", "__M_TURN_Z__", "__M_TURN_TIME__"}, new String[]{String.valueOf((int) shakeResult.getTurnX()), String.valueOf((int) shakeResult.getTurnY()), String.valueOf((int) shakeResult.getTurnZ()), String.valueOf(shakeResult.getTotalTurnTime())}).toString();
                    }
                } else {
                    if (128 != i && 32 != i) {
                        i2 = 0;
                    }
                    i2 = 3;
                }
                i3 = i2;
            }
            return str.replace("__M_SLD__", String.valueOf(i3)).replace("__M_SLD2__", String.valueOf(i2)).replace("__M_DENSITY__", String.valueOf(AdSdk.getContext().getResources().getDisplayMetrics().density));
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m71851a(Context context, String str, AdSlot adSlot) throws Exception {
        Class<?> cls = Class.forName("com.tencent.mm.opensdk.openapi.BaseWXApiImplV10");
        Constructor<?> declaredConstructor = cls.getDeclaredConstructor(Context.class, String.class, Boolean.TYPE, Integer.TYPE);
        declaredConstructor.setAccessible(true);
        Object objNewInstance = declaredConstructor.newInstance(context, str, Boolean.TRUE, 2);
        Object objNewInstance2 = WXLaunchMiniProgram.Req.class.getConstructor(new Class[0]).newInstance(new Object[0]);
        Field declaredField = WXLaunchMiniProgram.Req.class.getDeclaredField(DMRequester.KEY_USER_NAME);
        declaredField.setAccessible(true);
        declaredField.set(objNewInstance2, adSlot.getWx_username());
        Field declaredField2 = WXLaunchMiniProgram.Req.class.getDeclaredField(FileProvider.ATTR_PATH);
        declaredField2.setAccessible(true);
        declaredField2.set(objNewInstance2, adSlot.getWx_path());
        Method declaredMethod = cls.getDeclaredMethod("sendReq", BaseReq.class);
        declaredMethod.setAccessible(true);
        return declaredMethod.invoke(objNewInstance, objNewInstance2);
    }

    /* JADX INFO: renamed from: a */
    public static void m71863a(String str, Intent intent) {
        for (int i = 0; i < C16115r0.f60271f.size(); i++) {
            try {
                PackageBean.DpFlagBean dpFlagBean = C16115r0.f60271f.get(i);
                if (dpFlagBean.getScheme() != null && str.startsWith(dpFlagBean.getScheme())) {
                    List<String> flag = dpFlagBean.getFlag();
                    for (int i2 = 0; i2 < flag.size(); i2++) {
                        String str2 = flag.get(i2);
                        if ("FLAG_ACTIVITY_SINGLE_TOP".equals(str2)) {
                            intent.addFlags(536870912);
                        }
                        if ("FLAG_ACTIVITY_CLEAR_TASK".equals(str2)) {
                            intent.addFlags(32768);
                        }
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
                return;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71858a(Context context, InterfaceC16465c interfaceC16465c) {
        try {
            AdSlot adSlotMo72070a = interfaceC16465c.mo72070a();
            String packageName = adSlotMo72070a.getPackageName();
            String[] dn_succ = adSlotMo72070a.getDn_succ();
            String[] dn_inst_start = adSlotMo72070a.getDn_inst_start();
            String[] dn_inst_succ = adSlotMo72070a.getDn_inst_succ();
            AppStoreUtil.f60034a = packageName;
            AppStoreUtil.f60035b = dn_succ;
            AppStoreUtil.f60036c = dn_inst_start;
            AppStoreUtil.f60037d = dn_inst_succ;
            String[] strArrM71871a = m71871a(adSlotMo72070a.getDn_start(), interfaceC16465c);
            if (strArrM71871a != null) {
                LogUtil.m71801d("ClickHandler", "Report send dn_start");
                for (String str : strArrM71871a) {
                    if (!TextUtils.isEmpty(str)) {
                        C16063a0.m71815a(context, str, new C16087i());
                    }
                }
            }
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(BaseConstants.MARKET_PREFIX + adSlotMo72070a.getPackageName()));
            intent.addFlags(268435456);
            if (Build.MANUFACTURER.equalsIgnoreCase("honor")) {
                intent.setPackage("com.hihonor.appmarket");
            }
            context.startActivity(intent);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m71869a(String str) {
        try {
            Intent uri = Intent.parseUri(str, 0);
            uri.addCategory("android.intent.category.BROWSABLE");
            uri.setComponent(null);
            uri.setSelector(null);
            return uri.resolveActivity(AdSdk.getContext().getPackageManager()) != null;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m71867a(final Context context, final AdSlot adSlot, final InterfaceC16465c interfaceC16465c, final boolean z, final boolean z2, final C16109p0.a aVar) {
        String dpsign;
        String[] eventUrl;
        try {
            if (C16115r0.f60285t != 1 && m71877b(adSlot.getDeep_link())) {
                LogUtil.m71801d("ClickHandler", "limit dp");
                if (aVar != null) {
                    aVar.mo71879a(false);
                }
                return false;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        m71873b(adSlot, interfaceC16465c);
        try {
            final boolean z3 = (adSlot instanceof BaseAdSlot) && ((BaseAdSlot) adSlot).getNop() == 1;
            boolean z4 = !z3;
            if (C16115r0.f60282q == 1) {
                z4 = false;
            }
            final ArrayList arrayList = new ArrayList();
            C16109p0.b.f60246a.f60245a = new C16109p0.a() { // from class: com.meishu.sdk.core.utils.f$$ExternalSyntheticLambda0
                @Override // com.meishu.sdk.core.utils.C16109p0.a
                /* JADX INFO: renamed from: a */
                public final void mo71879a(boolean z5) {
                    C16078f.m71864a(arrayList, aVar, interfaceC16465c, z, z3, z2, context, adSlot, z5);
                }
            };
            C16100m0 c16100m0 = new C16100m0(-1L, false);
            C16043d.m71785a(c16100m0);
            if (adSlot instanceof BaseAdSlot) {
                dpsign = ((BaseAdSlot) adSlot).getDPSIGN();
                eventUrl = ((BaseAdSlot) adSlot).getEventUrl();
            } else {
                dpsign = null;
                eventUrl = null;
            }
            C16109p0.m71943a(context, adSlot.getDeep_link(), adSlot.getDpSign(), adSlot.getDp_start(), dpsign, eventUrl, z4);
            new Thread(new a(new SoftReference(context), adSlot, new SoftReference(interfaceC16465c), c16100m0, arrayList, z4)).start();
            return true;
        } catch (Exception e2) {
            m71857a(context, adSlot, interfaceC16465c, 4);
            e2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m71864a(List list, C16109p0.a aVar, InterfaceC16465c interfaceC16465c, boolean z, boolean z2, boolean z3, Context context, AdSlot adSlot, boolean z4) {
        list.add(Boolean.valueOf(z4));
        if (aVar != null) {
            aVar.mo71879a(z4);
        }
        m71875b(interfaceC16465c, z4);
        if (z4 || !z) {
            return;
        }
        LogUtil.m71801d("ClickHandler", "openDeepLink error. call defaultInteraction");
        boolean z5 = C16115r0.f60282q != 1 ? !z2 || z3 : false;
        if (interfaceC16465c.getInteractionType() == 0) {
            m71860a(interfaceC16465c, context, adSlot, z5);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m71870a(Reference reference) {
        if (reference != null) {
            try {
                if (reference.get() != null) {
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static void m71865a(String[] strArr) {
        if (strArr != null) {
            for (String str : strArr) {
                if (!TextUtils.isEmpty(str)) {
                    C15973a.m71710a(AdSdk.getContext(), str);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71859a(AdSlot adSlot, Context context, InterfaceC16465c interfaceC16465c, boolean z) {
        try {
            String[] dp_succ = adSlot.getDp_succ();
            C16088i0.m71910a(dp_succ, z ? 1 : 0);
            if (dp_succ != null) {
                for (String str : dp_succ) {
                    if (!TextUtils.isEmpty(str)) {
                        C16063a0.m71815a(context, m71855a(str, interfaceC16465c), new C16087i());
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71857a(Context context, AdSlot adSlot, InterfaceC16465c interfaceC16465c, int i) {
        try {
            String[] dp_fail = adSlot.getDp_fail();
            C16088i0.m71910a(dp_fail, i);
            if (dp_fail != null) {
                LogUtil.m71801d("ClickHandler", "send dp_fail");
                for (String str : dp_fail) {
                    if (!TextUtils.isEmpty(str)) {
                        C16063a0.m71815a(context, m71855a(str, interfaceC16465c), new C16087i());
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m71868a(AdSlot adSlot, InterfaceC16465c interfaceC16465c) {
        HashMap<String, String> dynamicMap;
        String str;
        Object obj;
        try {
            if (C16115r0.f60275j == null) {
                return false;
            }
            Gson gson = new Gson();
            Map map = null;
            if (adSlot instanceof BaseAdSlot) {
                dynamicMap = ((BaseAdSlot) adSlot).getDynamicMap();
                if (interfaceC16465c != null && interfaceC16465c.mo72072b() == AdType.SPLASH && AdSdk.adConfig() != null && AdSdk.adConfig().isSplashClickToClosed()) {
                    ((BaseAdSlot) adSlot).setAdClosed(true);
                }
                if (((BaseAdSlot) adSlot).getIsAdClosed() && C16115r0.f60275j.getX() == 0) {
                    return false;
                }
            } else {
                dynamicMap = null;
            }
            if (System.currentTimeMillis() - C16115r0.f60275j.getLastTime() <= C16115r0.f60275j.getI() * 1000) {
                return false;
            }
            List<String> k = C16115r0.f60275j.getK();
            if (k != null) {
                str = "";
                for (int i = 0; i < k.size(); i++) {
                    try {
                        String str2 = k.get(i);
                        if (!TextUtils.isEmpty(str2)) {
                            try {
                                Field declaredField = BaseAdSlot.class.getDeclaredField(str2);
                                declaredField.setAccessible(true);
                                obj = declaredField.get(adSlot);
                            } catch (Exception e) {
                                e.printStackTrace();
                                obj = null;
                            }
                            try {
                                if (NativeModel.JSON_KEY_SCHEME.equals(str2) && obj == null && (adSlot instanceof BaseAdSlot)) {
                                    str = ((BaseAdSlot) adSlot).getScheme() != null ? str + "_" + ((BaseAdSlot) adSlot).getScheme() : str + "_" + Uri.parse(adSlot.getDeep_link()).getScheme();
                                }
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                            if (obj != null) {
                                str = i == 0 ? str + obj : str + "_" + obj;
                            } else if (dynamicMap == null || !dynamicMap.containsKey(str2)) {
                                if (i < k.size() - 1) {
                                    str = str + "_";
                                }
                            } else if (i == 0) {
                                str = str + dynamicMap.get(str2);
                            } else {
                                str = str + "_" + dynamicMap.get(str2);
                            }
                        }
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                }
            } else {
                str = "";
            }
            Map<String, Integer> r = C16115r0.f60275j.getR();
            long jLongValue = 0;
            try {
                String string = AdSdk.getSharedPreferences().getString("queryKeyLastTimeMap", "");
                if (!TextUtils.isEmpty(string)) {
                    Map map2 = (Map) gson.fromJson(string, new C16081g().getType());
                    if (map2 != null) {
                        try {
                            if (map2.containsKey(str)) {
                                jLongValue = ((Long) map2.get(str)).longValue();
                            }
                        } catch (Exception e4) {
                            e = e4;
                            map = map2;
                            e.printStackTrace();
                        }
                    }
                    map = map2;
                }
            } catch (Exception e5) {
                e = e5;
            }
            if (r == null || TextUtils.isEmpty(str)) {
                return false;
            }
            if (System.currentTimeMillis() - jLongValue <= r.get(str).intValue() * 1000) {
                return false;
            }
            if (map == null) {
                map = new HashMap();
            }
            map.put(str, Long.valueOf(System.currentTimeMillis()));
            AdSdk.getSharedPreferences().edit().putString("queryKeyLastTimeMap", gson.toJson(map)).apply();
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m71866a(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                return activeNetworkInfo.isConnected();
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String[] m71871a(String[] strArr, InterfaceC16465c interfaceC16465c) {
        if (strArr != null) {
            for (int i = 0; i < strArr.length; i++) {
                strArr[i] = m71855a(strArr[i], interfaceC16465c);
            }
        }
        return strArr;
    }
}
