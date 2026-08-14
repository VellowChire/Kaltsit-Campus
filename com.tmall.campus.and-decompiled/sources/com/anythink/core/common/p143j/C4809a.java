package com.anythink.core.common.p143j;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.anythink.core.api.ATGDPRAuthCallback;
import com.anythink.core.api.ATGDPRConsentDismissListener;
import com.anythink.core.api.ATSDK;
import com.anythink.core.api.NetTrafficeCallback;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p117d.C4571u;
import com.anythink.core.common.p143j.C4812d;
import com.anythink.core.common.p143j.C4812d.AnonymousClass3;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.j.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4809a {

    /* JADX INFO: renamed from: i */
    private static final String f14548i = "anythink_ump";

    /* JADX INFO: renamed from: j */
    private static volatile C4809a f14549j;

    /* JADX INFO: renamed from: k */
    private Map<Integer, C4811c> f14558k;

    /* JADX INFO: renamed from: l */
    private Map<Integer, C4811c> f14559l;

    /* JADX INFO: renamed from: q */
    private List<Integer> f14564q;

    /* JADX INFO: renamed from: a */
    final int f14550a = -1;

    /* JADX INFO: renamed from: b */
    final int f14551b = 100;

    /* JADX INFO: renamed from: c */
    final int f14552c = 101;

    /* JADX INFO: renamed from: d */
    final int f14553d = 102;

    /* JADX INFO: renamed from: e */
    final int f14554e = 103;

    /* JADX INFO: renamed from: f */
    final int f14555f = 104;

    /* JADX INFO: renamed from: g */
    final int f14556g = 105;

    /* JADX INFO: renamed from: h */
    final int f14557h = 106;

    /* JADX INFO: renamed from: n */
    private String f14561n = "";

    /* JADX INFO: renamed from: o */
    private String f14562o = "";

    /* JADX INFO: renamed from: p */
    private String f14563p = "";

    /* JADX INFO: renamed from: m */
    private boolean f14560m = false;

    /* JADX INFO: renamed from: a */
    public static C4809a m11377a() {
        if (f14549j == null) {
            synchronized (C4809a.class) {
                try {
                    if (f14549j == null) {
                        f14549j = new C4809a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f14549j;
    }

    private C4809a() {
        HashMap map = new HashMap();
        this.f14558k = map;
        map.put(2, new C4811c(2, 755, 1));
        this.f14558k.put(33, new C4811c(33, 755, 1));
        this.f14558k.put(6, new C4811c(6, 867, 1));
        this.f14558k.put(3, new C4811c(3, 333, 1));
        this.f14558k.put(37, new C4811c(37, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_ASYNC, 1));
        this.f14558k.put(13, new C4811c(13, 667, 1));
        this.f14558k.put(36, new C4811c(36, 31, 1));
        this.f14558k.put(58, new C4811c(58, 512, 1));
        this.f14558k.put(75, new C4811c(75, 793, 1));
        this.f14558k.put(1, new C4811c(1, 89, 2));
        this.f14558k.put(12, new C4811c(12, 3234, 2));
        this.f14558k.put(5, new C4811c(5, 1301, 2));
        this.f14558k.put(9, new C4811c(9, 2898, 2));
        this.f14558k.put(11, new C4811c(11, 2878, 2));
        this.f14558k.put(23, new C4811c(23, 1782, 2));
        this.f14558k.put(59, new C4811c(59, 16831, 2));
        this.f14558k.put(45, new C4811c(45, 3183, 2));
        this.f14558k.put(14, new C4811c(14, 2710, 2));
        this.f14558k.put(10, new C4811c(10, 1985, 2));
        this.f14558k.put(25, new C4811c(25, 2312, 2));
        this.f14559l = new HashMap();
        this.f14564q = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public final void m11394a(ATGDPRConsentDismissListener aTGDPRConsentDismissListener) {
        C4569s.m8182b();
        m11382a(aTGDPRConsentDismissListener, "is cn sdk!", -1);
    }

    /* JADX INFO: renamed from: com.anythink.core.common.j.a$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f14565a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ATGDPRConsentDismissListener f14566b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Activity f14567c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ boolean f14568d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ String f14569e;

        private AnonymousClass1(Context context, ATGDPRConsentDismissListener aTGDPRConsentDismissListener, Activity activity, boolean z, String str) {
            this.f14565a = context;
            this.f14566b = aTGDPRConsentDismissListener;
            this.f14567c = activity;
            this.f14568d = z;
            this.f14569e = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int iM8368e = C4571u.m8354a(this.f14565a).m8368e();
            if (iM8368e == -100 || iM8368e == 1) {
                C4571u.m8354a(this.f14565a).m8361a(new C4571u.a() { // from class: com.anythink.core.common.j.a.1.1
                    @Override // com.anythink.core.common.p117d.C4571u.a
                    /* JADX INFO: renamed from: a */
                    public final void mo8369a(boolean z, boolean z2) {
                        C4809a.m11390b("checkIsEuTraffic:onResultCallback:" + z + SymbolExpUtil.SYMBOL_COLON + z2);
                        if (!z2) {
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            C4809a.m11383a(C4809a.this, anonymousClass1.f14565a, anonymousClass1.f14567c, anonymousClass1.f14568d, anonymousClass1.f14566b);
                        } else if (!z) {
                            AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                            C4809a.this.m11382a(anonymousClass12.f14566b, "", 102);
                        } else {
                            AnonymousClass1 anonymousClass13 = AnonymousClass1.this;
                            C4809a.m11383a(C4809a.this, anonymousClass13.f14565a, anonymousClass13.f14567c, anonymousClass13.f14568d, anonymousClass13.f14566b);
                        }
                    }

                    @Override // com.anythink.core.api.NetTrafficeCallback
                    public final void onResultCallback(boolean z) {
                        C4809a.m11390b("checkIsEuTraffic:onResultCallback:".concat(String.valueOf(z)));
                    }

                    @Override // com.anythink.core.api.NetTrafficeCallback
                    public final void onErrorCallback(String str) {
                        C4809a.m11390b("checkIsEuTraffic:onErrorCallback:".concat(String.valueOf(str)));
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        C4809a.m11383a(C4809a.this, anonymousClass1.f14565a, anonymousClass1.f14567c, anonymousClass1.f14568d, anonymousClass1.f14566b);
                    }
                }, this.f14569e);
            } else {
                C4809a.m11383a(C4809a.this, this.f14565a, this.f14567c, this.f14568d, this.f14566b);
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.j.a$2, reason: invalid class name */
    public class AnonymousClass2 implements C4812d.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f14572a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ATGDPRConsentDismissListener f14573b;

        public AnonymousClass2(Context context, ATGDPRConsentDismissListener aTGDPRConsentDismissListener) {
            this.f14572a = context;
            this.f14573b = aTGDPRConsentDismissListener;
        }

        @Override // com.anythink.core.common.p143j.C4812d.a
        /* JADX INFO: renamed from: a */
        public final void mo11400a(boolean z) {
            if (C4569s.m8182b().m8231H()) {
                C4809a.m11390b("UMP onConsentSuccess isRealTimeDialogDismiss:".concat(String.valueOf(z)));
            }
            if (z) {
                C4809a.m11391c(this.f14572a);
            }
            C4809a.this.m11382a(this.f14573b, "", z ? 105 : 103);
        }

        @Override // com.anythink.core.common.p143j.C4812d.a
        /* JADX INFO: renamed from: a */
        public final void mo11399a(String str) {
            if (C4569s.m8182b().m8231H()) {
                C4809a.m11390b("UMP onConsentFail:".concat(String.valueOf(str)));
            }
            if (C4812d.m11411a(this.f14572a).m11416b()) {
                C4809a.m11390b("UMP canRequestAd:true after onConsentFail");
                C4809a.this.m11382a(this.f14573b, "", 106);
            } else {
                C4809a.this.m11382a(this.f14573b, str, -1);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m11380a(Context context, Activity activity, boolean z, ATGDPRConsentDismissListener aTGDPRConsentDismissListener) {
        if (z) {
            C4812d c4812dM11411a = C4812d.m11411a(context);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(context, aTGDPRConsentDismissListener);
            try {
                if (c4812dM11411a.m11415a()) {
                    C4569s.m8182b().m8293b(c4812dM11411a.new AnonymousClass3(activity, anonymousClass2));
                } else {
                    anonymousClass2.mo11399a("isPrivacyOptionsRequired is not.");
                }
            } catch (Throwable th) {
                anonymousClass2.mo11399a("secondAdsConsent:" + th.getMessage());
            }
            if (C4812d.m11411a(context).m11416b()) {
                m11390b("UMP canRequestAd:true");
                m11382a(aTGDPRConsentDismissListener, "", 104);
                return;
            }
            return;
        }
        m11382a(aTGDPRConsentDismissListener, "ump sdk not exist", -1);
    }

    /* JADX INFO: renamed from: b */
    public final void m11396b(ATGDPRConsentDismissListener aTGDPRConsentDismissListener) {
        C4569s.m8182b();
        m11382a(aTGDPRConsentDismissListener, "is cn sdk!", -1);
    }

    /* JADX INFO: renamed from: com.anythink.core.common.j.a$3, reason: invalid class name */
    public class AnonymousClass3 implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f14575a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ATGDPRConsentDismissListener f14576b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Activity f14577c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ boolean f14578d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ String f14579e;

        private AnonymousClass3(Context context, ATGDPRConsentDismissListener aTGDPRConsentDismissListener, Activity activity, boolean z, String str) {
            this.f14575a = context;
            this.f14576b = aTGDPRConsentDismissListener;
            this.f14577c = activity;
            this.f14578d = z;
            this.f14579e = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int iM8368e = C4571u.m8354a(this.f14575a).m8368e();
            if (iM8368e == -100 || iM8368e == 1) {
                C4571u.m8354a(this.f14575a).m8361a(new C4571u.a() { // from class: com.anythink.core.common.j.a.3.1
                    @Override // com.anythink.core.common.p117d.C4571u.a
                    /* JADX INFO: renamed from: a */
                    public final void mo8369a(boolean z, boolean z2) {
                        C4809a.m11390b("checkIsEuTraffic:onResultCallback:" + z + SymbolExpUtil.SYMBOL_COLON + z2);
                        if (!z2) {
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            C4809a.m11384a(C4809a.this, anonymousClass3.f14575a, anonymousClass3.f14577c, anonymousClass3.f14578d, anonymousClass3.f14576b, anonymousClass3.f14579e);
                        } else if (!z) {
                            AnonymousClass3 anonymousClass32 = AnonymousClass3.this;
                            C4809a.this.m11382a(anonymousClass32.f14576b, "", 102);
                        } else {
                            AnonymousClass3 anonymousClass33 = AnonymousClass3.this;
                            C4809a.m11384a(C4809a.this, anonymousClass33.f14575a, anonymousClass33.f14577c, anonymousClass33.f14578d, anonymousClass33.f14576b, anonymousClass33.f14579e);
                        }
                    }

                    @Override // com.anythink.core.api.NetTrafficeCallback
                    public final void onResultCallback(boolean z) {
                        C4809a.m11390b("checkIsEuTraffic:onResultCallback:".concat(String.valueOf(z)));
                    }

                    @Override // com.anythink.core.api.NetTrafficeCallback
                    public final void onErrorCallback(String str) {
                        C4809a.m11390b("checkIsEuTraffic:onErrorCallback:".concat(String.valueOf(str)));
                        AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                        C4809a.m11384a(C4809a.this, anonymousClass3.f14575a, anonymousClass3.f14577c, anonymousClass3.f14578d, anonymousClass3.f14576b, anonymousClass3.f14579e);
                    }
                }, this.f14579e);
            } else {
                C4809a.m11384a(C4809a.this, this.f14575a, this.f14577c, this.f14578d, this.f14576b, this.f14579e);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m11381a(Context context, Activity activity, boolean z, ATGDPRConsentDismissListener aTGDPRConsentDismissListener, String str) {
        if (!TextUtils.isEmpty(C4810b.m11401a(context).m11403b())) {
            if (z) {
                C4812d.m11411a(context).m11414a(activity, new AnonymousClass4());
            }
            m11382a(aTGDPRConsentDismissListener, "", 101);
        } else {
            if (z) {
                C4812d.m11411a(context).m11414a(activity, new AnonymousClass5(context, aTGDPRConsentDismissListener, str));
                if (C4812d.m11411a(context).m11416b()) {
                    m11390b("UMP canRequestAd:true");
                    m11382a(aTGDPRConsentDismissListener, "", 104);
                    return;
                }
                return;
            }
            m11393a(context, aTGDPRConsentDismissListener, str);
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.j.a$4, reason: invalid class name */
    public class AnonymousClass4 implements C4812d.a {
        public AnonymousClass4() {
        }

        @Override // com.anythink.core.common.p143j.C4812d.a
        /* JADX INFO: renamed from: a */
        public final void mo11400a(boolean z) {
            C4809a.m11390b("(UMP Update)UMP onConsentSuccess isRealTimeDialogDismiss:".concat(String.valueOf(z)));
        }

        @Override // com.anythink.core.common.p143j.C4812d.a
        /* JADX INFO: renamed from: a */
        public final void mo11399a(String str) {
            C4809a.m11390b("(UMP Update)UMP onConsentFail:".concat(String.valueOf(str)));
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.j.a$5, reason: invalid class name */
    public class AnonymousClass5 implements C4812d.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f14583a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ATGDPRConsentDismissListener f14584b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f14585c;

        public AnonymousClass5(Context context, ATGDPRConsentDismissListener aTGDPRConsentDismissListener, String str) {
            this.f14583a = context;
            this.f14584b = aTGDPRConsentDismissListener;
            this.f14585c = str;
        }

        @Override // com.anythink.core.common.p143j.C4812d.a
        /* JADX INFO: renamed from: a */
        public final void mo11400a(boolean z) {
            if (C4569s.m8182b().m8231H()) {
                C4809a.m11390b("UMP onConsentSuccess isRealTimeDialogDismiss:".concat(String.valueOf(z)));
            }
            if (z) {
                C4809a.m11391c(this.f14583a);
            }
            C4809a.this.m11382a(this.f14584b, "", z ? 105 : 103);
        }

        @Override // com.anythink.core.common.p143j.C4812d.a
        /* JADX INFO: renamed from: a */
        public final void mo11399a(String str) {
            if (C4569s.m8182b().m8231H()) {
                C4809a.m11390b("UMP onConsentFail:".concat(String.valueOf(str)));
            }
            if (C4812d.m11411a(this.f14583a).m11416b()) {
                C4809a.m11390b("UMP canRequestAd:true after onConsentFail");
                C4809a.this.m11382a(this.f14584b, "", 106);
            } else {
                C4809a.this.m11393a(this.f14583a, this.f14584b, this.f14585c);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m11393a(final Context context, final ATGDPRConsentDismissListener aTGDPRConsentDismissListener, String str) {
        if (C4571u.m8354a(context).m8357a() != 2) {
            m11382a(aTGDPRConsentDismissListener, "", 101);
        } else {
            ATSDK.checkIsEuTraffic(context, new NetTrafficeCallback() { // from class: com.anythink.core.common.j.a.6
                @Override // com.anythink.core.api.NetTrafficeCallback
                public final void onResultCallback(boolean z) {
                    if (!z) {
                        C4809a.this.m11382a(aTGDPRConsentDismissListener, "", 102);
                    } else {
                        C4571u.m8354a(context).m8360a(context, new ATGDPRAuthCallback() { // from class: com.anythink.core.common.j.a.6.1
                            @Override // com.anythink.core.api.ATGDPRAuthCallback
                            public final void onAuthResult(int i) {
                                AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                                C4809a.this.m11382a(aTGDPRConsentDismissListener, "", 100);
                            }

                            @Override // com.anythink.core.api.ATGDPRAuthCallback
                            public final void onPageLoadFail() {
                                AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                                C4809a.this.m11382a(aTGDPRConsentDismissListener, "showUploadDataNotifyDialog onPageLoadFail", -1);
                            }
                        });
                    }
                }

                @Override // com.anythink.core.api.NetTrafficeCallback
                public final void onErrorCallback(String str2) {
                    C4809a.this.m11382a(aTGDPRConsentDismissListener, str2, -1);
                }
            }, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m11382a(final ATGDPRConsentDismissListener aTGDPRConsentDismissListener, final String str, final int i) {
        C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.core.common.j.a.7
            @Override // java.lang.Runnable
            public final void run() {
                if (aTGDPRConsentDismissListener == null || C4809a.this.f14564q.contains(Integer.valueOf(aTGDPRConsentDismissListener.hashCode()))) {
                    return;
                }
                C4809a.this.f14564q.add(Integer.valueOf(aTGDPRConsentDismissListener.hashCode()));
                aTGDPRConsentDismissListener.onDismiss(new ATGDPRConsentDismissListener.ConsentDismissInfo(str, i));
            }
        });
    }

    /* JADX INFO: renamed from: b */
    private synchronized void m11389b(Context context) {
        boolean zM11387a;
        try {
            if (TextUtils.isEmpty(this.f14561n)) {
                this.f14561n = C4810b.m11401a(context).m11403b();
                this.f14563p = C4810b.m11401a(context).m11405d();
                this.f14562o = C4810b.m11401a(context).m11404c();
            }
            m11390b("IABTCF_TCString:" + this.f14561n);
            m11390b("IABTCF_VendorConsents:" + this.f14563p);
            m11390b("IABTCF_AddtlConsent:" + this.f14562o);
            if (TextUtils.isEmpty(this.f14561n)) {
                this.f14560m = true;
                return;
            }
            this.f14560m = false;
            this.f14559l.clear();
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(this.f14562o)) {
                try {
                    String[] strArrSplit = this.f14562o.split("~");
                    if (strArrSplit.length >= 2) {
                        for (String str : strArrSplit[1].split("\\.")) {
                            arrayList.add(Integer.valueOf(Integer.parseInt(str)));
                        }
                    }
                } catch (Throwable unused) {
                }
            }
            for (Map.Entry<Integer, C4811c> entry : this.f14558k.entrySet()) {
                Integer key = entry.getKey();
                C4811c value = entry.getValue();
                int iM11409c = value.m11409c();
                if (iM11409c == 1) {
                    zM11387a = m11387a(this.f14563p, value.m11408b());
                } else if (iM11409c != 2) {
                    this.f14559l.put(key, value);
                    m11390b("initNetworkConsentMap " + value.m11406a() + SymbolExpUtil.SYMBOL_COLON + value.m11410d());
                } else {
                    zM11387a = arrayList.size() == 0 ? false : arrayList.contains(Integer.valueOf(value.m11408b()));
                }
                value.m11407a(zM11387a);
                this.f14559l.put(key, value);
                m11390b("initNetworkConsentMap " + value.m11406a() + SymbolExpUtil.SYMBOL_COLON + value.m11410d());
            }
            m11391c(context);
            StringBuilder sb = new StringBuilder("initNetworkConsentMap others:");
            sb.append(C4571u.m8354a(context).m8357a() == 0);
            m11390b(sb.toString());
            this.f14560m = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized boolean m11397b() {
        return this.f14560m;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized boolean m11395a(Context context, int i) {
        C4811c c4811c;
        if (this.f14559l.size() > 0 && (c4811c = this.f14559l.get(Integer.valueOf(i))) != null) {
            return c4811c.m11410d();
        }
        return C4571u.m8354a(context).m8365c();
    }

    /* JADX INFO: renamed from: a */
    private static boolean m11387a(String str, int i) {
        if (!TextUtils.isEmpty(str) && i > 0) {
            try {
                if (str.length() >= i) {
                    if (str.charAt(i - 1) == '1') {
                        return true;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m11388a(List<Integer> list, int i) {
        if (list.size() == 0) {
            return false;
        }
        return list.contains(Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: c */
    public final String m11398c() {
        return this.f14561n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static void m11391c(Context context) {
        String strM11402a = C4810b.m11401a(context).m11402a();
        if (!TextUtils.isEmpty(strM11402a) && !strM11402a.contains("1")) {
            C4571u.m8354a(context).m8358a(1);
        } else {
            C4571u.m8354a(context).m8358a(0);
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized JSONObject m11392a(JSONObject jSONObject) {
        if (!m11397b() && TextUtils.isEmpty(this.f14561n)) {
            this.f14561n = C4810b.m11401a(C4569s.m8182b().m8317g()).m11403b();
            this.f14563p = C4810b.m11401a(C4569s.m8182b().m8317g()).m11405d();
            this.f14562o = C4810b.m11401a(C4569s.m8182b().m8317g()).m11404c();
        }
        try {
            if (!TextUtils.isEmpty(this.f14561n)) {
                jSONObject.put("tc_string", this.f14561n);
            }
            if (!TextUtils.isEmpty(this.f14562o)) {
                jSONObject.put("addtl_consent", this.f14562o);
            }
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static void m11390b(String str) {
        if (ATSDK.isNetworkLogDebug()) {
            Log.d(f14548i, str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m11383a(C4809a c4809a, Context context, Activity activity, boolean z, ATGDPRConsentDismissListener aTGDPRConsentDismissListener) {
        if (z) {
            C4812d c4812dM11411a = C4812d.m11411a(context);
            AnonymousClass2 anonymousClass2 = c4809a.new AnonymousClass2(context, aTGDPRConsentDismissListener);
            try {
                if (c4812dM11411a.m11415a()) {
                    C4569s.m8182b().m8293b(c4812dM11411a.new AnonymousClass3(activity, anonymousClass2));
                } else {
                    anonymousClass2.mo11399a("isPrivacyOptionsRequired is not.");
                }
            } catch (Throwable th) {
                anonymousClass2.mo11399a("secondAdsConsent:" + th.getMessage());
            }
            if (C4812d.m11411a(context).m11416b()) {
                m11390b("UMP canRequestAd:true");
                c4809a.m11382a(aTGDPRConsentDismissListener, "", 104);
                return;
            }
            return;
        }
        c4809a.m11382a(aTGDPRConsentDismissListener, "ump sdk not exist", -1);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m11384a(C4809a c4809a, Context context, Activity activity, boolean z, ATGDPRConsentDismissListener aTGDPRConsentDismissListener, String str) {
        if (!TextUtils.isEmpty(C4810b.m11401a(context).m11403b())) {
            if (z) {
                C4812d.m11411a(context).m11414a(activity, c4809a.new AnonymousClass4());
            }
            c4809a.m11382a(aTGDPRConsentDismissListener, "", 101);
        } else {
            if (z) {
                C4812d.m11411a(context).m11414a(activity, c4809a.new AnonymousClass5(context, aTGDPRConsentDismissListener, str));
                if (C4812d.m11411a(context).m11416b()) {
                    m11390b("UMP canRequestAd:true");
                    c4809a.m11382a(aTGDPRConsentDismissListener, "", 104);
                    return;
                }
                return;
            }
            c4809a.m11393a(context, aTGDPRConsentDismissListener, str);
        }
    }
}
