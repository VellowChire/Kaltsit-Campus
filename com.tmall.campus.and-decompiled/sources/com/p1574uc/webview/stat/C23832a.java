package com.p1574uc.webview.stat;

import com.alipay.sdk.p048m.p069k.C3719b;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.anythink.core.bridge.C4492b;
import com.anythink.core.common.p115b.C4541e;
import com.anythink.core.common.p157m.C4902f;
import com.anythink.core.common.p157m.p160b.C4875g;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.kuaishou.weapon.p887p0.C13009t;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSettingEx;
import com.meizu.cloud.pushsdk.notification.model.AdvertisementOption;
import com.meizu.cloud.pushsdk.notification.model.NotificationStyle;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import com.p1574uc.webview.internal.stats.AbstractC23823c;
import com.p1574uc.webview.internal.stats.C23827g;
import com.p1574uc.webview.internal.stats.C23828h;
import com.p1574uc.webview.internal.stats.StatsManager;
import com.taobao.android.dinamic.DinamicConstant;
import com.taobao.android.weex_framework.module.builtin.WXDomModule;
import io.noties.markwon.image.ImageSizeResolverDef;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.xstate.util.XStateConstants;
import p007cj.mobile.utils.Common;
import p007cj.mobile.utils.videocache.sourcestorage.DatabaseSourceInfoStorage;

/* JADX INFO: renamed from: com.uc.webview.stat.a */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public class C23832a extends C23827g {

    /* JADX INFO: renamed from: com.uc.webview.stat.a$f */
    /* JADX INFO: compiled from: U4Source */
    public static class f extends AbstractC23823c {

        /* JADX INFO: renamed from: s */
        private static final C23828h f75179s;

        /* JADX INFO: renamed from: b */
        public long f75180b;

        /* JADX INFO: renamed from: c */
        public long f75181c;

        /* JADX INFO: renamed from: d */
        public long f75182d;

        /* JADX INFO: renamed from: e */
        public long f75183e;

        /* JADX INFO: renamed from: f */
        public long f75184f;

        /* JADX INFO: renamed from: g */
        public long f75185g;

        /* JADX INFO: renamed from: h */
        public long f75186h;

        /* JADX INFO: renamed from: i */
        public long f75187i;

        /* JADX INFO: renamed from: j */
        public long f75188j;

        /* JADX INFO: renamed from: k */
        public long f75189k;

        /* JADX INFO: renamed from: l */
        public long f75190l;

        /* JADX INFO: renamed from: m */
        public long f75191m;

        /* JADX INFO: renamed from: n */
        public long f75192n;

        /* JADX INFO: renamed from: o */
        public long f75193o;

        /* JADX INFO: renamed from: p */
        public long f75194p;

        /* JADX INFO: renamed from: q */
        public long f75195q;

        /* JADX INFO: renamed from: r */
        public long f75196r;

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: d */
        public final int mo82330d() {
            return 51;
        }

        public /* synthetic */ f(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, byte b) {
            this(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17);
        }

        static {
            C23828h c23828h = new C23828h("bfcache_v2");
            f75179s = c23828h;
            StatsManager.m82298a(c23828h);
        }

        public f() {
        }

        private f(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17) {
            this.f75180b = j;
            this.f75181c = j2;
            this.f75182d = j3;
            this.f75183e = j4;
            this.f75184f = j5;
            this.f75185g = j6;
            this.f75186h = j7;
            this.f75187i = j8;
            this.f75188j = j9;
            this.f75189k = j10;
            this.f75190l = j11;
            this.f75191m = j12;
            this.f75192n = j13;
            this.f75193o = j14;
            this.f75194p = j15;
            this.f75195q = j16;
            this.f75196r = j17;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: j */
        public final String mo82336j() {
            return "bfcache_v2";
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: b */
        public final C23828h mo82327b() {
            return f75179s;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: c */
        public final int mo82329c() {
            if (this.f74839a == 0) {
                this.f74839a = C23827g.m82342a(this.f75180b) + 51 + C23827g.m82342a(this.f75181c) + C23827g.m82342a(this.f75182d) + C23827g.m82342a(this.f75183e) + C23827g.m82342a(this.f75184f) + C23827g.m82342a(this.f75185g) + C23827g.m82342a(this.f75186h) + C23827g.m82342a(this.f75187i) + C23827g.m82342a(this.f75188j) + C23827g.m82342a(this.f75189k) + C23827g.m82342a(this.f75190l) + C23827g.m82342a(this.f75191m) + C23827g.m82342a(this.f75192n) + C23827g.m82342a(this.f75193o) + C23827g.m82342a(this.f75194p) + C23827g.m82342a(this.f75195q) + C23827g.m82342a(this.f75196r);
            }
            return this.f74839a;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: e */
        public final Map<String, String> mo82331e() {
            HashMap map = new HashMap();
            map.put("_pv", String.valueOf(this.f75180b));
            map.put("_ec", String.valueOf(this.f75181c));
            map.put("_ns", String.valueOf(this.f75182d));
            map.put("_er", String.valueOf(this.f75183e));
            map.put("_fr", String.valueOf(this.f75184f));
            map.put("_rp", String.valueOf(this.f75185g));
            map.put("_sk", String.valueOf(this.f75186h));
            map.put("_nn", String.valueOf(this.f75187i));
            map.put("_ul", String.valueOf(this.f75188j));
            map.put("_rr", String.valueOf(this.f75189k));
            map.put("_bf", String.valueOf(this.f75190l));
            map.put("_hc", String.valueOf(this.f75191m));
            map.put("_mc", String.valueOf(this.f75192n));
            map.put("_pc", String.valueOf(this.f75193o));
            map.put("_rd", String.valueOf(this.f75194p));
            map.put("_ps", String.valueOf(this.f75195q));
            map.put("_pr", String.valueOf(this.f75196r));
            return map;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: k */
        public final void mo82337k() {
            this.f75180b = 0L;
            this.f75181c = 0L;
            this.f75182d = 0L;
            this.f75183e = 0L;
            this.f75184f = 0L;
            this.f75185g = 0L;
            this.f75186h = 0L;
            this.f75187i = 0L;
            this.f75188j = 0L;
            this.f75189k = 0L;
            this.f75190l = 0L;
            this.f75191m = 0L;
            this.f75192n = 0L;
            this.f75193o = 0L;
            this.f75194p = 0L;
            this.f75195q = 0L;
            this.f75196r = 0L;
            this.f74839a = 0;
        }

        public final String toString() {
            return AbstractC23823c.m82325a("bfcache_v2", mo82331e());
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC23823c mo82332f() {
            return new f(this.f75180b, this.f75181c, this.f75182d, this.f75183e, this.f75184f, this.f75185g, this.f75186h, this.f75187i, this.f75188j, this.f75189k, this.f75190l, this.f75191m, this.f75192n, this.f75193o, this.f75194p, this.f75195q, this.f75196r);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$g */
    /* JADX INFO: compiled from: U4Source */
    public static class g implements AbstractC23823c.a {
        private g() {
        }

        public /* synthetic */ g(byte b) {
            this();
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c.a
        /* JADX INFO: renamed from: a */
        public final AbstractC23823c mo82339a(Map<String, String> map) {
            return new f(C23827g.m82344a(map, XStateConstants.KEY_PV), C23827g.m82344a(map, "ec"), C23827g.m82344a(map, NotificationStyle.NOTIFICATION_STYLE), C23827g.m82344a(map, "er"), C23827g.m82344a(map, "fr"), C23827g.m82344a(map, "rp"), C23827g.m82344a(map, "sk"), C23827g.m82344a(map, "nn"), C23827g.m82344a(map, "ul"), C23827g.m82344a(map, "rr"), C23827g.m82344a(map, "bf"), C23827g.m82344a(map, "hc"), C23827g.m82344a(map, "mc"), C23827g.m82344a(map, C13009t.f54763x), C23827g.m82344a(map, "rd"), C23827g.m82344a(map, C4902f.f15209bf), C23827g.m82344a(map, "pr"), (byte) 0);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$at */
    /* JADX INFO: compiled from: U4Source */
    public static class at extends AbstractC23823c {

        /* JADX INFO: renamed from: f */
        private static final C23828h f75025f;

        /* JADX INFO: renamed from: b */
        public long f75026b;

        /* JADX INFO: renamed from: c */
        public long f75027c;

        /* JADX INFO: renamed from: d */
        public long f75028d;

        /* JADX INFO: renamed from: e */
        public long f75029e;

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: d */
        public final int mo82330d() {
            return 12;
        }

        public /* synthetic */ at(long j, long j2, long j3, long j4, byte b) {
            this(j, j2, j3, j4);
        }

        static {
            C23828h c23828h = new C23828h("prerender_v0");
            f75025f = c23828h;
            StatsManager.m82298a(c23828h);
        }

        public at() {
        }

        private at(long j, long j2, long j3, long j4) {
            this.f75026b = j;
            this.f75027c = j2;
            this.f75028d = j3;
            this.f75029e = j4;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: j */
        public final String mo82336j() {
            return "prerender_v0";
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: b */
        public final C23828h mo82327b() {
            return f75025f;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: c */
        public final int mo82329c() {
            if (this.f74839a == 0) {
                this.f74839a = C23827g.m82342a(this.f75026b) + 12 + C23827g.m82342a(this.f75027c) + C23827g.m82342a(this.f75028d) + C23827g.m82342a(this.f75029e);
            }
            return this.f74839a;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: e */
        public final Map<String, String> mo82331e() {
            HashMap map = new HashMap();
            map.put("_ps", String.valueOf(this.f75026b));
            map.put("_pr", String.valueOf(this.f75027c));
            map.put("_rs", String.valueOf(this.f75028d));
            map.put("_pt", String.valueOf(this.f75029e));
            return map;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: k */
        public final void mo82337k() {
            this.f75026b = 0L;
            this.f75027c = 0L;
            this.f75028d = 0L;
            this.f75029e = 0L;
            this.f74839a = 0;
        }

        public final String toString() {
            return AbstractC23823c.m82325a("prerender_v0", mo82331e());
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC23823c mo82332f() {
            return new at(this.f75026b, this.f75027c, this.f75028d, this.f75029e);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$au */
    /* JADX INFO: compiled from: U4Source */
    public static class au implements AbstractC23823c.a {
        private au() {
        }

        public /* synthetic */ au(byte b) {
            this();
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c.a
        /* JADX INFO: renamed from: a */
        public final AbstractC23823c mo82339a(Map<String, String> map) {
            return new at(C23827g.m82344a(map, C4902f.f15209bf), C23827g.m82344a(map, "pr"), C23827g.m82344a(map, "rs"), C23827g.m82344a(map, AdvertisementOption.PRIORITY_VALID_TIME), (byte) 0);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$j */
    /* JADX INFO: compiled from: U4Source */
    public static class j extends AbstractC23823c {

        /* JADX INFO: renamed from: D */
        private static final C23828h f75201D;

        /* JADX INFO: renamed from: A */
        public long f75202A;

        /* JADX INFO: renamed from: B */
        public String f75203B;

        /* JADX INFO: renamed from: C */
        public String f75204C;

        /* JADX INFO: renamed from: b */
        public long f75205b;

        /* JADX INFO: renamed from: c */
        public long f75206c;

        /* JADX INFO: renamed from: d */
        public long f75207d;

        /* JADX INFO: renamed from: e */
        public long f75208e;

        /* JADX INFO: renamed from: f */
        public long f75209f;

        /* JADX INFO: renamed from: g */
        public long f75210g;

        /* JADX INFO: renamed from: h */
        public String f75211h;

        /* JADX INFO: renamed from: i */
        public String f75212i;

        /* JADX INFO: renamed from: j */
        public String f75213j;

        /* JADX INFO: renamed from: k */
        public String f75214k;

        /* JADX INFO: renamed from: l */
        public long f75215l;

        /* JADX INFO: renamed from: m */
        public long f75216m;

        /* JADX INFO: renamed from: n */
        public long f75217n;

        /* JADX INFO: renamed from: o */
        public long f75218o;

        /* JADX INFO: renamed from: p */
        public long f75219p;

        /* JADX INFO: renamed from: q */
        public long f75220q;

        /* JADX INFO: renamed from: r */
        public long f75221r;

        /* JADX INFO: renamed from: s */
        public long f75222s;

        /* JADX INFO: renamed from: t */
        public long f75223t;

        /* JADX INFO: renamed from: u */
        public long f75224u;

        /* JADX INFO: renamed from: v */
        public long f75225v;

        /* JADX INFO: renamed from: w */
        public long f75226w;

        /* JADX INFO: renamed from: x */
        public long f75227x;

        /* JADX INFO: renamed from: y */
        public long f75228y;

        /* JADX INFO: renamed from: z */
        public long f75229z;

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: d */
        public final int mo82330d() {
            return 99;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: h */
        public final boolean mo82334h() {
            return false;
        }

        public /* synthetic */ j(long j, long j2, long j3, long j4, long j5, long j6, String str, String str2, String str3, String str4, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, String str5, String str6, byte b) {
            this(j, j2, j3, j4, j5, j6, str, str2, str3, str4, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, str5, str6);
        }

        static {
            C23828h c23828h = new C23828h("bkpg");
            f75201D = c23828h;
            StatsManager.m82298a(c23828h);
        }

        public j() {
        }

        private j(long j, long j2, long j3, long j4, long j5, long j6, String str, String str2, String str3, String str4, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, String str5, String str6) {
            String strSubstring = str;
            this.f75205b = j;
            this.f75206c = j2;
            this.f75207d = j3;
            this.f75208e = j4;
            this.f75209f = j5;
            this.f75210g = j6;
            this.f75215l = j7;
            this.f75216m = j8;
            this.f75217n = j9;
            this.f75218o = j10;
            this.f75219p = j11;
            this.f75220q = j12;
            this.f75221r = j13;
            this.f75222s = j14;
            this.f75223t = j15;
            this.f75224u = j16;
            this.f75225v = j17;
            this.f75226w = j18;
            this.f75227x = j19;
            this.f75228y = j20;
            this.f75229z = j21;
            this.f75202A = j22;
            if (strSubstring != null && str.length() > 64) {
                strSubstring = strSubstring.substring(0, 64);
            }
            this.f75211h = strSubstring;
            if (str2 == null || str2.length() <= 64) {
                this.f75212i = str2;
            } else {
                this.f75212i = str2.substring(0, 64);
            }
            if (str3 == null || str3.length() <= 64) {
                this.f75213j = str3;
            } else {
                this.f75213j = str3.substring(0, 64);
            }
            if (str4 == null || str4.length() <= 64) {
                this.f75214k = str4;
            } else {
                this.f75214k = str4.substring(0, 64);
            }
            if (str5 == null || str5.length() <= 128) {
                this.f75203B = str5;
            } else {
                this.f75203B = str5.substring(0, 128);
            }
            if (str6 == null || str6.length() <= 128) {
                this.f75204C = str6;
            } else {
                this.f75204C = str6.substring(0, 128);
            }
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: j */
        public final String mo82336j() {
            return "bkpg";
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: b */
        public final C23828h mo82327b() {
            return f75201D;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: c */
        public final int mo82329c() {
            if (this.f74839a == 0) {
                this.f74839a = C23827g.m82342a(this.f75205b) + 99 + C23827g.m82342a(this.f75206c) + C23827g.m82342a(this.f75207d) + C23827g.m82342a(this.f75208e) + C23827g.m82342a(this.f75209f) + C23827g.m82342a(this.f75210g) + C23827g.m82343a(this.f75211h) + C23827g.m82343a(this.f75212i) + C23827g.m82343a(this.f75213j) + C23827g.m82343a(this.f75214k) + C23827g.m82342a(this.f75215l) + C23827g.m82342a(this.f75216m) + C23827g.m82342a(this.f75217n) + C23827g.m82342a(this.f75218o) + C23827g.m82342a(this.f75219p) + C23827g.m82342a(this.f75220q) + C23827g.m82342a(this.f75221r) + C23827g.m82342a(this.f75222s) + C23827g.m82342a(this.f75223t) + C23827g.m82342a(this.f75224u) + C23827g.m82342a(this.f75225v) + C23827g.m82342a(this.f75226w) + C23827g.m82342a(this.f75227x) + C23827g.m82342a(this.f75228y) + C23827g.m82342a(this.f75229z) + C23827g.m82342a(this.f75202A) + C23827g.m82343a(this.f75203B) + C23827g.m82343a(this.f75204C);
            }
            return this.f74839a;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: e */
        public final Map<String, String> mo82331e() {
            HashMap map = new HashMap();
            map.put("_cc", String.valueOf(this.f75205b));
            map.put("_co", String.valueOf(this.f75206c));
            map.put("_ec", String.valueOf(this.f75207d));
            map.put("_ex", String.valueOf(this.f75208e));
            map.put("_sv", String.valueOf(this.f75209f));
            map.put("_rc", String.valueOf(this.f75210g));
            String str = this.f75211h;
            if (str == null) {
                str = "";
            }
            map.put("_sc", str);
            String str2 = this.f75212i;
            if (str2 == null) {
                str2 = "";
            }
            map.put("_edl", str2);
            String str3 = this.f75213j;
            if (str3 == null) {
                str3 = "";
            }
            map.put("_ebl", str3);
            String str4 = this.f75214k;
            if (str4 == null) {
                str4 = "";
            }
            map.put("_len", str4);
            map.put("_src", String.valueOf(this.f75215l));
            map.put("_es", String.valueOf(this.f75216m));
            map.put("_fp", String.valueOf(this.f75217n));
            map.put("_pt", String.valueOf(this.f75218o));
            map.put("_aw", String.valueOf(this.f75219p));
            map.put("_wlc", String.valueOf(this.f75220q));
            map.put("_cmc", String.valueOf(this.f75221r));
            map.put("_nt", String.valueOf(this.f75222s));
            map.put("_t0", String.valueOf(this.f75223t));
            map.put("_t1", String.valueOf(this.f75224u));
            map.put("_t1l", String.valueOf(this.f75225v));
            map.put("_fpt", String.valueOf(this.f75226w));
            map.put("_t2", String.valueOf(this.f75227x));
            map.put("_t3", String.valueOf(this.f75228y));
            map.put("_sct", String.valueOf(this.f75229z));
            map.put("_time", String.valueOf(this.f75202A));
            String str5 = this.f75203B;
            if (str5 == null) {
                str5 = "";
            }
            map.put("_url", str5);
            String str6 = this.f75204C;
            map.put("_frmid", str6 != null ? str6 : "");
            return map;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: k */
        public final void mo82337k() {
            this.f75205b = 0L;
            this.f75206c = 0L;
            this.f75207d = 0L;
            this.f75208e = 0L;
            this.f75209f = 0L;
            this.f75210g = 0L;
            this.f75211h = null;
            this.f75212i = null;
            this.f75213j = null;
            this.f75214k = null;
            this.f75215l = 0L;
            this.f75216m = 0L;
            this.f75217n = 0L;
            this.f75218o = 0L;
            this.f75219p = 0L;
            this.f75220q = 0L;
            this.f75221r = 0L;
            this.f75222s = 0L;
            this.f75223t = 0L;
            this.f75224u = 0L;
            this.f75225v = 0L;
            this.f75226w = 0L;
            this.f75227x = 0L;
            this.f75228y = 0L;
            this.f75229z = 0L;
            this.f75202A = 0L;
            this.f75203B = null;
            this.f75204C = null;
            this.f74839a = 0;
        }

        public final String toString() {
            return AbstractC23823c.m82325a("bkpg", mo82331e());
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC23823c mo82332f() {
            return new j(this.f75205b, this.f75206c, this.f75207d, this.f75208e, this.f75209f, this.f75210g, this.f75211h, this.f75212i, this.f75213j, this.f75214k, this.f75215l, this.f75216m, this.f75217n, this.f75218o, this.f75219p, this.f75220q, this.f75221r, this.f75222s, this.f75223t, this.f75224u, this.f75225v, this.f75226w, this.f75227x, this.f75228y, this.f75229z, this.f75202A, this.f75203B, this.f75204C);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$k */
    /* JADX INFO: compiled from: U4Source */
    public static class k implements AbstractC23823c.a {
        private k() {
        }

        public /* synthetic */ k(byte b) {
            this();
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c.a
        /* JADX INFO: renamed from: a */
        public final AbstractC23823c mo82339a(Map<String, String> map) {
            return new j(C23827g.m82344a(map, "cc"), C23827g.m82344a(map, "co"), C23827g.m82344a(map, "ec"), C23827g.m82344a(map, "ex"), C23827g.m82344a(map, C3770a.f5518t), C23827g.m82344a(map, "rc"), C23827g.m82345a(map, "sc", ""), C23827g.m82345a(map, "edl", ""), C23827g.m82345a(map, "ebl", ""), C23827g.m82345a(map, DinamicConstant.LENGTH_PREFIX, ""), C23827g.m82344a(map, "src"), C23827g.m82344a(map, "es"), C23827g.m82344a(map, "fp"), C23827g.m82344a(map, AdvertisementOption.PRIORITY_VALID_TIME), C23827g.m82344a(map, "aw"), C23827g.m82344a(map, "wlc"), C23827g.m82344a(map, "cmc"), C23827g.m82344a(map, "nt"), C23827g.m82344a(map, "t0"), C23827g.m82344a(map, "t1"), C23827g.m82344a(map, "t1l"), C23827g.m82344a(map, "fpt"), C23827g.m82344a(map, "t2"), C23827g.m82344a(map, "t3"), C23827g.m82344a(map, "sct"), C23827g.m82344a(map, "time"), C23827g.m82345a(map, "url", ""), C23827g.m82345a(map, "frmid", ""), (byte) 0);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$br */
    /* JADX INFO: compiled from: U4Source */
    public static class br extends AbstractC23823c {

        /* JADX INFO: renamed from: h */
        private static final C23828h f75170h;

        /* JADX INFO: renamed from: b */
        public String f75171b;

        /* JADX INFO: renamed from: c */
        public long f75172c;

        /* JADX INFO: renamed from: d */
        public long f75173d;

        /* JADX INFO: renamed from: e */
        public long f75174e;

        /* JADX INFO: renamed from: f */
        public long f75175f;

        /* JADX INFO: renamed from: g */
        public long f75176g;

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: d */
        public final int mo82330d() {
            return 21;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: h */
        public final boolean mo82334h() {
            return false;
        }

        public /* synthetic */ br(String str, long j, long j2, long j3, long j4, long j5, byte b) {
            this(str, j, j2, j3, j4, j5);
        }

        static {
            C23828h c23828h = new C23828h("wpk_pv");
            f75170h = c23828h;
            StatsManager.m82298a(c23828h);
        }

        public br() {
        }

        private br(String str, long j, long j2, long j3, long j4, long j5) {
            this.f75172c = j;
            this.f75173d = j2;
            this.f75174e = j3;
            this.f75175f = j4;
            this.f75176g = j5;
            if (str == null || str.length() <= 128) {
                this.f75171b = str;
            } else {
                this.f75171b = str.substring(0, 128);
            }
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: j */
        public final String mo82336j() {
            return "wpk_pv";
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: b */
        public final C23828h mo82327b() {
            return f75170h;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: c */
        public final int mo82329c() {
            if (this.f74839a == 0) {
                this.f74839a = C23827g.m82343a(this.f75171b) + 21 + C23827g.m82342a(this.f75172c) + C23827g.m82342a(this.f75173d) + C23827g.m82342a(this.f75174e) + C23827g.m82342a(this.f75175f) + C23827g.m82342a(this.f75176g);
            }
            return this.f74839a;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: e */
        public final Map<String, String> mo82331e() {
            HashMap map = new HashMap();
            String str = this.f75171b;
            if (str == null) {
                str = "";
            }
            map.put("_url", str);
            map.put("_src", String.valueOf(this.f75172c));
            map.put("_pt", String.valueOf(this.f75173d));
            map.put("_nt", String.valueOf(this.f75174e));
            map.put("_t0", String.valueOf(this.f75175f));
            map.put("_mct", String.valueOf(this.f75176g));
            return map;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: k */
        public final void mo82337k() {
            this.f75171b = null;
            this.f75172c = 0L;
            this.f75173d = 0L;
            this.f75174e = 0L;
            this.f75175f = 0L;
            this.f75176g = 0L;
            this.f74839a = 0;
        }

        public final String toString() {
            return AbstractC23823c.m82325a("wpk_pv", mo82331e());
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC23823c mo82332f() {
            return new br(this.f75171b, this.f75172c, this.f75173d, this.f75174e, this.f75175f, this.f75176g);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$bs */
    /* JADX INFO: compiled from: U4Source */
    public static class bs implements AbstractC23823c.a {
        private bs() {
        }

        public /* synthetic */ bs(byte b) {
            this();
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c.a
        /* JADX INFO: renamed from: a */
        public final AbstractC23823c mo82339a(Map<String, String> map) {
            return new br(C23827g.m82345a(map, "url", ""), C23827g.m82344a(map, "src"), C23827g.m82344a(map, AdvertisementOption.PRIORITY_VALID_TIME), C23827g.m82344a(map, "nt"), C23827g.m82344a(map, "t0"), C23827g.m82344a(map, "mct"), (byte) 0);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$l */
    /* JADX INFO: compiled from: U4Source */
    public static class l extends AbstractC23823c {

        /* JADX INFO: renamed from: j */
        private static final C23828h f75230j;

        /* JADX INFO: renamed from: b */
        public String f75231b;

        /* JADX INFO: renamed from: c */
        public String f75232c;

        /* JADX INFO: renamed from: d */
        public String f75233d;

        /* JADX INFO: renamed from: e */
        public String f75234e;

        /* JADX INFO: renamed from: f */
        public String f75235f;

        /* JADX INFO: renamed from: g */
        public String f75236g;

        /* JADX INFO: renamed from: h */
        public long f75237h;

        /* JADX INFO: renamed from: i */
        public long f75238i;

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: d */
        public final int mo82330d() {
            return 28;
        }

        public /* synthetic */ l(String str, String str2, String str3, String str4, String str5, String str6, long j, long j2, byte b) {
            this(str, str2, str3, str4, str5, str6, j, j2);
        }

        static {
            C23828h c23828h = new C23828h("block_subres");
            f75230j = c23828h;
            StatsManager.m82298a(c23828h);
        }

        public l() {
        }

        private l(String str, String str2, String str3, String str4, String str5, String str6, long j, long j2) {
            this.f75237h = j;
            this.f75238i = j2;
            if (str != null && str.length() > 64) {
                str = str.substring(0, 64);
            }
            this.f75231b = str;
            if (str2 == null || str2.length() <= 64) {
                this.f75232c = str2;
            } else {
                this.f75232c = str2.substring(0, 64);
            }
            if (str3 == null || str3.length() <= 64) {
                this.f75233d = str3;
            } else {
                this.f75233d = str3.substring(0, 64);
            }
            if (str4 == null || str4.length() <= 64) {
                this.f75234e = str4;
            } else {
                this.f75234e = str4.substring(0, 64);
            }
            if (str5 == null || str5.length() <= 64) {
                this.f75235f = str5;
            } else {
                this.f75235f = str5.substring(0, 64);
            }
            if (str6 == null || str6.length() <= 64) {
                this.f75236g = str6;
            } else {
                this.f75236g = str6.substring(0, 64);
            }
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: j */
        public final String mo82336j() {
            return "block_subres";
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: b */
        public final C23828h mo82327b() {
            return f75230j;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: c */
        public final int mo82329c() {
            if (this.f74839a == 0) {
                this.f74839a = C23827g.m82343a(this.f75231b) + 28 + C23827g.m82343a(this.f75232c) + C23827g.m82343a(this.f75233d) + C23827g.m82343a(this.f75234e) + C23827g.m82343a(this.f75235f) + C23827g.m82343a(this.f75236g) + C23827g.m82342a(this.f75237h) + C23827g.m82342a(this.f75238i);
            }
            return this.f74839a;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: e */
        public final Map<String, String> mo82331e() {
            HashMap map = new HashMap();
            String str = this.f75231b;
            if (str == null) {
                str = "";
            }
            map.put("_rule", str);
            String str2 = this.f75232c;
            if (str2 == null) {
                str2 = "";
            }
            map.put("_url", str2);
            String str3 = this.f75233d;
            if (str3 == null) {
                str3 = "";
            }
            map.put("_suf", str3);
            String str4 = this.f75234e;
            if (str4 == null) {
                str4 = "";
            }
            map.put("_mt", str4);
            String str5 = this.f75235f;
            if (str5 == null) {
                str5 = "";
            }
            map.put("_rf", str5);
            String str6 = this.f75236g;
            map.put("_dt", str6 != null ? str6 : "");
            map.put("_sz", String.valueOf(this.f75237h));
            map.put("_am", String.valueOf(this.f75238i));
            return map;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: k */
        public final void mo82337k() {
            this.f75231b = null;
            this.f75232c = null;
            this.f75233d = null;
            this.f75234e = null;
            this.f75235f = null;
            this.f75236g = null;
            this.f75237h = 0L;
            this.f75238i = 0L;
            this.f74839a = 0;
        }

        public final String toString() {
            return AbstractC23823c.m82325a("block_subres", mo82331e());
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC23823c mo82332f() {
            return new l(this.f75231b, this.f75232c, this.f75233d, this.f75234e, this.f75235f, this.f75236g, this.f75237h, this.f75238i);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$m */
    /* JADX INFO: compiled from: U4Source */
    public static class m implements AbstractC23823c.a {
        private m() {
        }

        public /* synthetic */ m(byte b) {
            this();
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c.a
        /* JADX INFO: renamed from: a */
        public final AbstractC23823c mo82339a(Map<String, String> map) {
            return new l(C23827g.m82345a(map, "rule", ""), C23827g.m82345a(map, "url", ""), C23827g.m82345a(map, "suf", ""), C23827g.m82345a(map, "mt", ""), C23827g.m82345a(map, "rf", ""), C23827g.m82345a(map, "dt", ""), C23827g.m82344a(map, "sz"), C23827g.m82344a(map, "am"), (byte) 0);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$bn */
    /* JADX INFO: compiled from: U4Source */
    public static class bn extends AbstractC23823c {

        /* JADX INFO: renamed from: s */
        private static final C23828h f75140s;

        /* JADX INFO: renamed from: b */
        public long f75141b;

        /* JADX INFO: renamed from: c */
        public long f75142c;

        /* JADX INFO: renamed from: d */
        public long f75143d;

        /* JADX INFO: renamed from: e */
        public long f75144e;

        /* JADX INFO: renamed from: f */
        public long f75145f;

        /* JADX INFO: renamed from: g */
        public long f75146g;

        /* JADX INFO: renamed from: h */
        public String f75147h;

        /* JADX INFO: renamed from: i */
        public long f75148i;

        /* JADX INFO: renamed from: j */
        public long f75149j;

        /* JADX INFO: renamed from: k */
        public long f75150k;

        /* JADX INFO: renamed from: l */
        public long f75151l;

        /* JADX INFO: renamed from: m */
        public long f75152m;

        /* JADX INFO: renamed from: n */
        public long f75153n;

        /* JADX INFO: renamed from: o */
        public long f75154o;

        /* JADX INFO: renamed from: p */
        public long f75155p;

        /* JADX INFO: renamed from: q */
        public long f75156q;

        /* JADX INFO: renamed from: r */
        public long f75157r;

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: d */
        public final int mo82330d() {
            return 72;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: h */
        public final boolean mo82334h() {
            return false;
        }

        public /* synthetic */ bn(long j, long j2, long j3, long j4, long j5, long j6, String str, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, byte b) {
            this(j, j2, j3, j4, j5, j6, str, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16);
        }

        static {
            C23828h c23828h = new C23828h("v8aot");
            f75140s = c23828h;
            StatsManager.m82298a(c23828h);
        }

        public bn() {
        }

        private bn(long j, long j2, long j3, long j4, long j5, long j6, String str, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
            this.f75141b = j;
            this.f75142c = j2;
            this.f75143d = j3;
            this.f75144e = j4;
            this.f75145f = j5;
            this.f75146g = j6;
            this.f75148i = j7;
            this.f75149j = j8;
            this.f75150k = j9;
            this.f75151l = j10;
            this.f75152m = j11;
            this.f75153n = j12;
            this.f75154o = j13;
            this.f75155p = j14;
            this.f75156q = j15;
            this.f75157r = j16;
            if (str == null || str.length() <= 128) {
                this.f75147h = str;
            } else {
                this.f75147h = str.substring(0, 128);
            }
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: j */
        public final String mo82336j() {
            return "v8aot";
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: b */
        public final C23828h mo82327b() {
            return f75140s;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: c */
        public final int mo82329c() {
            if (this.f74839a == 0) {
                this.f74839a = C23827g.m82342a(this.f75141b) + 72 + C23827g.m82342a(this.f75142c) + C23827g.m82342a(this.f75143d) + C23827g.m82342a(this.f75144e) + C23827g.m82342a(this.f75145f) + C23827g.m82342a(this.f75146g) + C23827g.m82343a(this.f75147h) + C23827g.m82342a(this.f75148i) + C23827g.m82342a(this.f75149j) + C23827g.m82342a(this.f75150k) + C23827g.m82342a(this.f75151l) + C23827g.m82342a(this.f75152m) + C23827g.m82342a(this.f75153n) + C23827g.m82342a(this.f75154o) + C23827g.m82342a(this.f75155p) + C23827g.m82342a(this.f75156q) + C23827g.m82342a(this.f75157r);
            }
            return this.f74839a;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: e */
        public final Map<String, String> mo82331e() {
            HashMap map = new HashMap();
            long j = this.f75141b;
            if (0 != j) {
                map.put("_tal", Long.toString(j));
            }
            long j2 = this.f75142c;
            if (0 != j2) {
                map.put("_suc", Long.toString(j2));
            }
            long j3 = this.f75143d;
            if (0 != j3) {
                map.put("_neww", Long.toString(j3));
            }
            long j4 = this.f75144e;
            if (0 != j4) {
                map.put("_otal", Long.toString(j4));
            }
            long j5 = this.f75145f;
            if (0 != j5) {
                map.put("_osuc", Long.toString(j5));
            }
            long j6 = this.f75146g;
            if (0 != j6) {
                map.put("_oupd", Long.toString(j6));
            }
            String str = this.f75147h;
            if (str != null && !str.isEmpty()) {
                map.put("_purl", this.f75147h);
            }
            long j7 = this.f75148i;
            if (0 != j7) {
                map.put("_js", Long.toString(j7));
            }
            long j8 = this.f75149j;
            if (0 != j8) {
                map.put("_ctc", Long.toString(j8));
            }
            long j9 = this.f75150k;
            if (0 != j9) {
                map.put("_hmc", Long.toString(j9));
            }
            long j10 = this.f75151l;
            if (0 != j10) {
                map.put("_tcc", Long.toString(j10));
            }
            long j11 = this.f75152m;
            if (0 != j11) {
                map.put("_hcc", Long.toString(j11));
            }
            long j12 = this.f75153n;
            if (0 != j12) {
                map.put("_tuc", Long.toString(j12));
            }
            long j13 = this.f75154o;
            if (0 != j13) {
                map.put("_huc", Long.toString(j13));
            }
            long j14 = this.f75155p;
            if (0 != j14) {
                map.put("_ncc", Long.toString(j14));
            }
            long j15 = this.f75156q;
            if (0 != j15) {
                map.put("_hac", Long.toString(j15));
            }
            long j16 = this.f75157r;
            if (0 != j16) {
                map.put("_afl", Long.toString(j16));
            }
            return map;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: k */
        public final void mo82337k() {
            this.f75141b = 0L;
            this.f75142c = 0L;
            this.f75143d = 0L;
            this.f75144e = 0L;
            this.f75145f = 0L;
            this.f75146g = 0L;
            this.f75147h = null;
            this.f75148i = 0L;
            this.f75149j = 0L;
            this.f75150k = 0L;
            this.f75151l = 0L;
            this.f75152m = 0L;
            this.f75153n = 0L;
            this.f75154o = 0L;
            this.f75155p = 0L;
            this.f75156q = 0L;
            this.f75157r = 0L;
            this.f74839a = 0;
        }

        public final String toString() {
            return AbstractC23823c.m82325a("v8aot", mo82331e());
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC23823c mo82332f() {
            return new bn(this.f75141b, this.f75142c, this.f75143d, this.f75144e, this.f75145f, this.f75146g, this.f75147h, this.f75148i, this.f75149j, this.f75150k, this.f75151l, this.f75152m, this.f75153n, this.f75154o, this.f75155p, this.f75156q, this.f75157r);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$bo */
    /* JADX INFO: compiled from: U4Source */
    public static class bo implements AbstractC23823c.a {
        private bo() {
        }

        public /* synthetic */ bo(byte b) {
            this();
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c.a
        /* JADX INFO: renamed from: a */
        public final AbstractC23823c mo82339a(Map<String, String> map) {
            return new bn(C23827g.m82344a(map, "tal"), C23827g.m82344a(map, "suc"), C23827g.m82344a(map, "neww"), C23827g.m82344a(map, "otal"), C23827g.m82344a(map, "osuc"), C23827g.m82344a(map, "oupd"), C23827g.m82345a(map, "purl", ""), C23827g.m82344a(map, "js"), C23827g.m82344a(map, "ctc"), C23827g.m82344a(map, "hmc"), C23827g.m82344a(map, "tcc"), C23827g.m82344a(map, "hcc"), C23827g.m82344a(map, "tuc"), C23827g.m82344a(map, "huc"), C23827g.m82344a(map, "ncc"), C23827g.m82344a(map, "hac"), C23827g.m82344a(map, "afl"), (byte) 0);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$bh */
    /* JADX INFO: compiled from: U4Source */
    public static class bh extends AbstractC23823c {

        /* JADX INFO: renamed from: e */
        private static final C23828h f75129e;

        /* JADX INFO: renamed from: b */
        public String f75130b;

        /* JADX INFO: renamed from: c */
        public String f75131c;

        /* JADX INFO: renamed from: d */
        public long f75132d;

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: d */
        public final int mo82330d() {
            return 15;
        }

        public /* synthetic */ bh(String str, String str2, long j, byte b) {
            this(str, str2, j);
        }

        static {
            C23828h c23828h = new C23828h("snapsh_load");
            f75129e = c23828h;
            StatsManager.m82298a(c23828h);
        }

        public bh() {
        }

        private bh(String str, String str2, long j) {
            this.f75132d = j;
            if (str != null && str.length() > 128) {
                str = str.substring(0, 128);
            }
            this.f75130b = str;
            if (str2 == null || str2.length() <= 128) {
                this.f75131c = str2;
            } else {
                this.f75131c = str2.substring(0, 128);
            }
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: j */
        public final String mo82336j() {
            return "snapsh_load";
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: b */
        public final C23828h mo82327b() {
            return f75129e;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: c */
        public final int mo82329c() {
            if (this.f74839a == 0) {
                this.f74839a = C23827g.m82343a(this.f75130b) + 15 + C23827g.m82343a(this.f75131c) + C23827g.m82342a(this.f75132d);
            }
            return this.f74839a;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: e */
        public final Map<String, String> mo82331e() {
            HashMap map = new HashMap();
            String str = this.f75130b;
            if (str == null) {
                str = "";
            }
            map.put("_skey", str);
            String str2 = this.f75131c;
            map.put("_surl", str2 != null ? str2 : "");
            map.put("_slre", String.valueOf(this.f75132d));
            return map;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: k */
        public final void mo82337k() {
            this.f75130b = null;
            this.f75131c = null;
            this.f75132d = 0L;
            this.f74839a = 0;
        }

        public final String toString() {
            return AbstractC23823c.m82325a("snapsh_load", mo82331e());
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC23823c mo82332f() {
            return new bh(this.f75130b, this.f75131c, this.f75132d);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$bi */
    /* JADX INFO: compiled from: U4Source */
    public static class bi implements AbstractC23823c.a {
        private bi() {
        }

        public /* synthetic */ bi(byte b) {
            this();
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c.a
        /* JADX INFO: renamed from: a */
        public final AbstractC23823c mo82339a(Map<String, String> map) {
            return new bh(C23827g.m82345a(map, "skey", ""), C23827g.m82345a(map, "surl", ""), C23827g.m82344a(map, "slre"), (byte) 0);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$bf */
    /* JADX INFO: compiled from: U4Source */
    public static class bf extends AbstractC23823c {

        /* JADX INFO: renamed from: g */
        private static final C23828h f75123g;

        /* JADX INFO: renamed from: b */
        public String f75124b;

        /* JADX INFO: renamed from: c */
        public long f75125c;

        /* JADX INFO: renamed from: d */
        public long f75126d;

        /* JADX INFO: renamed from: e */
        public long f75127e;

        /* JADX INFO: renamed from: f */
        public long f75128f;

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: d */
        public final int mo82330d() {
            return 24;
        }

        public /* synthetic */ bf(String str, long j, long j2, long j3, long j4, byte b) {
            this(str, j, j2, j3, j4);
        }

        static {
            C23828h c23828h = new C23828h("snapsh_init");
            f75123g = c23828h;
            StatsManager.m82298a(c23828h);
        }

        public bf() {
        }

        private bf(String str, long j, long j2, long j3, long j4) {
            this.f75125c = j;
            this.f75126d = j2;
            this.f75127e = j3;
            this.f75128f = j4;
            if (str == null || str.length() <= 128) {
                this.f75124b = str;
            } else {
                this.f75124b = str.substring(0, 128);
            }
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: j */
        public final String mo82336j() {
            return "snapsh_init";
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: b */
        public final C23828h mo82327b() {
            return f75123g;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: c */
        public final int mo82329c() {
            if (this.f74839a == 0) {
                this.f74839a = C23827g.m82343a(this.f75124b) + 24 + C23827g.m82342a(this.f75125c) + C23827g.m82342a(this.f75126d) + C23827g.m82342a(this.f75127e) + C23827g.m82342a(this.f75128f);
            }
            return this.f74839a;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: e */
        public final Map<String, String> mo82331e() {
            HashMap map = new HashMap();
            String str = this.f75124b;
            if (str == null) {
                str = "";
            }
            map.put("_key", str);
            map.put("_ssiz", String.valueOf(this.f75125c));
            map.put("_siti", String.valueOf(this.f75126d));
            map.put("_sire", String.valueOf(this.f75127e));
            map.put("_sibd", String.valueOf(this.f75128f));
            return map;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: k */
        public final void mo82337k() {
            this.f75124b = null;
            this.f75125c = 0L;
            this.f75126d = 0L;
            this.f75127e = 0L;
            this.f75128f = 0L;
            this.f74839a = 0;
        }

        public final String toString() {
            return AbstractC23823c.m82325a("snapsh_init", mo82331e());
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC23823c mo82332f() {
            return new bf(this.f75124b, this.f75125c, this.f75126d, this.f75127e, this.f75128f);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$bg */
    /* JADX INFO: compiled from: U4Source */
    public static class bg implements AbstractC23823c.a {
        private bg() {
        }

        public /* synthetic */ bg(byte b) {
            this();
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c.a
        /* JADX INFO: renamed from: a */
        public final AbstractC23823c mo82339a(Map<String, String> map) {
            return new bf(C23827g.m82345a(map, "key", ""), C23827g.m82344a(map, "ssiz"), C23827g.m82344a(map, "siti"), C23827g.m82344a(map, "sire"), C23827g.m82344a(map, "sibd"), (byte) 0);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$bd */
    /* JADX INFO: compiled from: U4Source */
    public static class bd extends AbstractC23823c {

        /* JADX INFO: renamed from: g */
        private static final C23828h f75117g;

        /* JADX INFO: renamed from: b */
        public String f75118b;

        /* JADX INFO: renamed from: c */
        public long f75119c;

        /* JADX INFO: renamed from: d */
        public long f75120d;

        /* JADX INFO: renamed from: e */
        public long f75121e;

        /* JADX INFO: renamed from: f */
        public String f75122f;

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: d */
        public final int mo82330d() {
            return 25;
        }

        public /* synthetic */ bd(String str, long j, long j2, long j3, String str2, byte b) {
            this(str, j, j2, j3, str2);
        }

        static {
            C23828h c23828h = new C23828h("snapsh_creat");
            f75117g = c23828h;
            StatsManager.m82298a(c23828h);
        }

        public bd() {
        }

        private bd(String str, long j, long j2, long j3, String str2) {
            this.f75119c = j;
            this.f75120d = j2;
            this.f75121e = j3;
            if (str != null && str.length() > 128) {
                str = str.substring(0, 128);
            }
            this.f75118b = str;
            if (str2 == null || str2.length() <= 128) {
                this.f75122f = str2;
            } else {
                this.f75122f = str2.substring(0, 128);
            }
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: j */
        public final String mo82336j() {
            return "snapsh_creat";
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: b */
        public final C23828h mo82327b() {
            return f75117g;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: c */
        public final int mo82329c() {
            if (this.f74839a == 0) {
                this.f74839a = C23827g.m82343a(this.f75118b) + 25 + C23827g.m82342a(this.f75119c) + C23827g.m82342a(this.f75120d) + C23827g.m82342a(this.f75121e) + C23827g.m82343a(this.f75122f);
            }
            return this.f74839a;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: e */
        public final Map<String, String> mo82331e() {
            HashMap map = new HashMap();
            String str = this.f75118b;
            if (str == null) {
                str = "";
            }
            map.put("_key", str);
            map.put("_usnap", String.valueOf(this.f75119c));
            map.put("_ccti", String.valueOf(this.f75120d));
            map.put("_ccre", String.valueOf(this.f75121e));
            String str2 = this.f75122f;
            map.put("_surl", str2 != null ? str2 : "");
            return map;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: k */
        public final void mo82337k() {
            this.f75118b = null;
            this.f75119c = 0L;
            this.f75120d = 0L;
            this.f75121e = 0L;
            this.f75122f = null;
            this.f74839a = 0;
        }

        public final String toString() {
            return AbstractC23823c.m82325a("snapsh_creat", mo82331e());
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC23823c mo82332f() {
            return new bd(this.f75118b, this.f75119c, this.f75120d, this.f75121e, this.f75122f);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$be */
    /* JADX INFO: compiled from: U4Source */
    public static class be implements AbstractC23823c.a {
        private be() {
        }

        public /* synthetic */ be(byte b) {
            this();
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c.a
        /* JADX INFO: renamed from: a */
        public final AbstractC23823c mo82339a(Map<String, String> map) {
            return new bd(C23827g.m82345a(map, "key", ""), C23827g.m82344a(map, "usnap"), C23827g.m82344a(map, "ccti"), C23827g.m82344a(map, "ccre"), C23827g.m82345a(map, "surl", ""), (byte) 0);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$av */
    /* JADX INFO: compiled from: U4Source */
    public static class av extends AbstractC23823c {

        /* JADX INFO: renamed from: c */
        private static final C23828h f75030c;

        /* JADX INFO: renamed from: b */
        public String f75031b;

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: d */
        public final int mo82330d() {
            return 6;
        }

        public /* synthetic */ av(String str, byte b) {
            this(str);
        }

        static {
            C23828h c23828h = new C23828h("proc_stats2");
            f75030c = c23828h;
            StatsManager.m82298a(c23828h);
        }

        public av() {
        }

        private av(String str) {
            if (str == null || str.length() <= 256) {
                this.f75031b = str;
            } else {
                this.f75031b = str.substring(0, 256);
            }
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: j */
        public final String mo82336j() {
            return "proc_stats2";
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: b */
        public final C23828h mo82327b() {
            return f75030c;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: c */
        public final int mo82329c() {
            if (this.f74839a == 0) {
                this.f74839a = C23827g.m82343a(this.f75031b) + 6;
            }
            return this.f74839a;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: e */
        public final Map<String, String> mo82331e() {
            HashMap map = new HashMap();
            String str = this.f75031b;
            if (str == null) {
                str = "";
            }
            map.put("_procs", str);
            return map;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: k */
        public final void mo82337k() {
            this.f75031b = null;
            this.f74839a = 0;
        }

        public final String toString() {
            return AbstractC23823c.m82325a("proc_stats2", mo82331e());
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC23823c mo82332f() {
            return new av(this.f75031b);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$aw */
    /* JADX INFO: compiled from: U4Source */
    public static class aw implements AbstractC23823c.a {
        private aw() {
        }

        public /* synthetic */ aw(byte b) {
            this();
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c.a
        /* JADX INFO: renamed from: a */
        public final AbstractC23823c mo82339a(Map<String, String> map) {
            return new av(C23827g.m82345a(map, "procs", ""), (byte) 0);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$af */
    /* JADX INFO: compiled from: U4Source */
    public static class af extends AbstractC23823c {

        /* JADX INFO: renamed from: j */
        private static final C23828h f74893j;

        /* JADX INFO: renamed from: b */
        public String f74894b;

        /* JADX INFO: renamed from: c */
        public String f74895c;

        /* JADX INFO: renamed from: d */
        public String f74896d;

        /* JADX INFO: renamed from: e */
        public long f74897e;

        /* JADX INFO: renamed from: f */
        public String f74898f;

        /* JADX INFO: renamed from: g */
        public long f74899g;

        /* JADX INFO: renamed from: h */
        public String f74900h;

        /* JADX INFO: renamed from: i */
        public String f74901i;

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: d */
        public final int mo82330d() {
            return 35;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: h */
        public final boolean mo82334h() {
            return false;
        }

        public /* synthetic */ af(String str, String str2, String str3, long j, String str4, long j2, String str5, String str6, byte b) {
            this(str, str2, str3, j, str4, j2, str5, str6);
        }

        static {
            C23828h c23828h = new C23828h("jsi");
            f74893j = c23828h;
            StatsManager.m82298a(c23828h);
        }

        public af() {
        }

        private af(String str, String str2, String str3, long j, String str4, long j2, String str5, String str6) {
            this.f74897e = j;
            this.f74899g = j2;
            if (str != null && str.length() > 64) {
                str = str.substring(0, 64);
            }
            this.f74894b = str;
            if (str2 == null || str2.length() <= 64) {
                this.f74895c = str2;
            } else {
                this.f74895c = str2.substring(0, 64);
            }
            if (str3 == null || str3.length() <= 32) {
                this.f74896d = str3;
            } else {
                this.f74896d = str3.substring(0, 32);
            }
            if (str4 == null || str4.length() <= 16) {
                this.f74898f = str4;
            } else {
                this.f74898f = str4.substring(0, 16);
            }
            if (str5 == null || str5.length() <= 24) {
                this.f74900h = str5;
            } else {
                this.f74900h = str5.substring(0, 24);
            }
            if (str6 == null || str6.length() <= 32) {
                this.f74901i = str6;
            } else {
                this.f74901i = str6.substring(0, 32);
            }
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: j */
        public final String mo82336j() {
            return "jsi";
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: b */
        public final C23828h mo82327b() {
            return f74893j;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: c */
        public final int mo82329c() {
            if (this.f74839a == 0) {
                this.f74839a = C23827g.m82343a(this.f74894b) + 35 + C23827g.m82343a(this.f74895c) + C23827g.m82343a(this.f74896d) + C23827g.m82342a(this.f74897e) + C23827g.m82343a(this.f74898f) + C23827g.m82342a(this.f74899g) + C23827g.m82343a(this.f74900h) + C23827g.m82343a(this.f74901i);
            }
            return this.f74839a;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: e */
        public final Map<String, String> mo82331e() {
            HashMap map = new HashMap();
            String str = this.f74894b;
            if (str == null) {
                str = "";
            }
            map.put("_ebd", str);
            String str2 = this.f74895c;
            if (str2 == null) {
                str2 = "";
            }
            map.put("_prc", str2);
            String str3 = this.f74896d;
            if (str3 == null) {
                str3 = "";
            }
            map.put("_thr", str3);
            map.put("_jpv", String.valueOf(this.f74897e));
            String str4 = this.f74898f;
            if (str4 == null) {
                str4 = "";
            }
            map.put("_jsv", str4);
            map.put("_jsvi", String.valueOf(this.f74899g));
            String str5 = this.f74900h;
            if (str5 == null) {
                str5 = "";
            }
            map.put("_jsid", str5);
            String str6 = this.f74901i;
            map.put("_aver", str6 != null ? str6 : "");
            return map;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: k */
        public final void mo82337k() {
            this.f74894b = null;
            this.f74895c = null;
            this.f74896d = null;
            this.f74897e = 0L;
            this.f74898f = null;
            this.f74899g = 0L;
            this.f74900h = null;
            this.f74901i = null;
            this.f74839a = 0;
        }

        public final String toString() {
            return AbstractC23823c.m82325a("jsi", mo82331e());
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC23823c mo82332f() {
            return new af(this.f74894b, this.f74895c, this.f74896d, this.f74897e, this.f74898f, this.f74899g, this.f74900h, this.f74901i);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$ag */
    /* JADX INFO: compiled from: U4Source */
    public static class ag implements AbstractC23823c.a {
        private ag() {
        }

        public /* synthetic */ ag(byte b) {
            this();
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c.a
        /* JADX INFO: renamed from: a */
        public final AbstractC23823c mo82339a(Map<String, String> map) {
            return new af(C23827g.m82345a(map, "ebd", ""), C23827g.m82345a(map, "prc", ""), C23827g.m82345a(map, "thr", ""), C23827g.m82344a(map, "jpv"), C23827g.m82345a(map, "jsv", ""), C23827g.m82344a(map, "jsvi"), C23827g.m82345a(map, "jsid", ""), C23827g.m82345a(map, "aver", ""), (byte) 0);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$aj */
    /* JADX INFO: compiled from: U4Source */
    public static class aj extends AbstractC23823c {

        /* JADX INFO: renamed from: d */
        private static final C23828h f74905d;

        /* JADX INFO: renamed from: b */
        public String f74906b;

        /* JADX INFO: renamed from: c */
        public String f74907c;

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: d */
        public final int mo82330d() {
            return 8;
        }

        public /* synthetic */ aj(String str, String str2, byte b) {
            this(str, str2);
        }

        static {
            C23828h c23828h = new C23828h("keyword_hyperlink_expose");
            f74905d = c23828h;
            StatsManager.m82298a(c23828h);
        }

        public aj() {
        }

        private aj(String str, String str2) {
            if (str != null && str.length() > 64) {
                str = str.substring(0, 64);
            }
            this.f74906b = str;
            if (str2 == null || str2.length() <= 64) {
                this.f74907c = str2;
            } else {
                this.f74907c = str2.substring(0, 64);
            }
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: j */
        public final String mo82336j() {
            return "keyword_hyperlink_expose";
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: b */
        public final C23828h mo82327b() {
            return f74905d;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: c */
        public final int mo82329c() {
            if (this.f74839a == 0) {
                this.f74839a = C23827g.m82343a(this.f74906b) + 8 + C23827g.m82343a(this.f74907c);
            }
            return this.f74839a;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: e */
        public final Map<String, String> mo82331e() {
            HashMap map = new HashMap();
            String str = this.f74906b;
            if (str == null) {
                str = "";
            }
            map.put("_url", str);
            String str2 = this.f74907c;
            map.put("_txt", str2 != null ? str2 : "");
            return map;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: k */
        public final void mo82337k() {
            this.f74906b = null;
            this.f74907c = null;
            this.f74839a = 0;
        }

        public final String toString() {
            return AbstractC23823c.m82325a("keyword_hyperlink_expose", mo82331e());
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC23823c mo82332f() {
            return new aj(this.f74906b, this.f74907c);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$ak */
    /* JADX INFO: compiled from: U4Source */
    public static class ak implements AbstractC23823c.a {
        private ak() {
        }

        public /* synthetic */ ak(byte b) {
            this();
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c.a
        /* JADX INFO: renamed from: a */
        public final AbstractC23823c mo82339a(Map<String, String> map) {
            return new aj(C23827g.m82345a(map, "url", ""), C23827g.m82345a(map, "txt", ""), (byte) 0);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$ah */
    /* JADX INFO: compiled from: U4Source */
    public static class ah extends AbstractC23823c {

        /* JADX INFO: renamed from: d */
        private static final C23828h f74902d;

        /* JADX INFO: renamed from: b */
        public String f74903b;

        /* JADX INFO: renamed from: c */
        public String f74904c;

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: d */
        public final int mo82330d() {
            return 8;
        }

        public /* synthetic */ ah(String str, String str2, byte b) {
            this(str, str2);
        }

        static {
            C23828h c23828h = new C23828h("keyword_hyperlink_click");
            f74902d = c23828h;
            StatsManager.m82298a(c23828h);
        }

        public ah() {
        }

        private ah(String str, String str2) {
            if (str != null && str.length() > 64) {
                str = str.substring(0, 64);
            }
            this.f74903b = str;
            if (str2 == null || str2.length() <= 64) {
                this.f74904c = str2;
            } else {
                this.f74904c = str2.substring(0, 64);
            }
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: j */
        public final String mo82336j() {
            return "keyword_hyperlink_click";
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: b */
        public final C23828h mo82327b() {
            return f74902d;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: c */
        public final int mo82329c() {
            if (this.f74839a == 0) {
                this.f74839a = C23827g.m82343a(this.f74903b) + 8 + C23827g.m82343a(this.f74904c);
            }
            return this.f74839a;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: e */
        public final Map<String, String> mo82331e() {
            HashMap map = new HashMap();
            String str = this.f74903b;
            if (str == null) {
                str = "";
            }
            map.put("_url", str);
            String str2 = this.f74904c;
            map.put("_txt", str2 != null ? str2 : "");
            return map;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: k */
        public final void mo82337k() {
            this.f74903b = null;
            this.f74904c = null;
            this.f74839a = 0;
        }

        public final String toString() {
            return AbstractC23823c.m82325a("keyword_hyperlink_click", mo82331e());
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC23823c mo82332f() {
            return new ah(this.f74903b, this.f74904c);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$ai */
    /* JADX INFO: compiled from: U4Source */
    public static class ai implements AbstractC23823c.a {
        private ai() {
        }

        public /* synthetic */ ai(byte b) {
            this();
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c.a
        /* JADX INFO: renamed from: a */
        public final AbstractC23823c mo82339a(Map<String, String> map) {
            return new ah(C23827g.m82345a(map, "url", ""), C23827g.m82345a(map, "txt", ""), (byte) 0);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$ax */
    /* JADX INFO: compiled from: U4Source */
    public static class ax extends AbstractC23823c {

        /* JADX INFO: renamed from: f */
        static final /* synthetic */ boolean f75032f = true;

        /* JADX INFO: renamed from: g */
        private static final C23828h f75033g;

        /* JADX INFO: renamed from: b */
        public long f75034b;

        /* JADX INFO: renamed from: c */
        public long f75035c;

        /* JADX INFO: renamed from: d */
        public long f75036d;

        /* JADX INFO: renamed from: e */
        public long f75037e;

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: d */
        public final int mo82330d() {
            return 16;
        }

        public /* synthetic */ ax(long j, long j2, long j3, long j4, byte b) {
            this(j, j2, j3, j4);
        }

        static {
            C23828h c23828h = new C23828h("sdkpv");
            f75033g = c23828h;
            StatsManager.m82298a(c23828h);
        }

        public ax() {
        }

        private ax(long j, long j2, long j3, long j4) {
            this.f75034b = j;
            this.f75035c = j2;
            this.f75036d = j3;
            this.f75037e = j4;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: j */
        public final String mo82336j() {
            return "sdkpv";
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: b */
        public final C23828h mo82327b() {
            return f75033g;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: c */
        public final int mo82329c() {
            if (this.f74839a == 0) {
                this.f74839a = C23827g.m82342a(this.f75034b) + 16 + C23827g.m82342a(this.f75035c) + C23827g.m82342a(this.f75036d) + C23827g.m82342a(this.f75037e);
            }
            return this.f74839a;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: e */
        public final Map<String, String> mo82331e() {
            HashMap map = new HashMap();
            map.put("_pvt", Long.toString(this.f75034b));
            long j = this.f75035c;
            if (0 != j) {
                map.put("_pvu", Long.toString(j));
            }
            long j2 = this.f75036d;
            if (0 != j2) {
                map.put("_pvs", Long.toString(j2));
            }
            long j3 = this.f75037e;
            if (0 != j3) {
                map.put("_pvi", Long.toString(j3));
            }
            return map;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: k */
        public final void mo82337k() {
            this.f75034b = 0L;
            this.f75035c = 0L;
            this.f75036d = 0L;
            this.f75037e = 0L;
            this.f74839a = 0;
        }

        public final String toString() {
            return AbstractC23823c.m82325a("sdkpv", mo82331e());
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: a */
        public final boolean mo82326a(AbstractC23823c abstractC23823c) {
            if (f75032f || (abstractC23823c instanceof ax)) {
                return this.f75034b == ((ax) abstractC23823c).f75034b;
            }
            throw new AssertionError();
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: b */
        public final void mo82328b(AbstractC23823c abstractC23823c) {
            if (!f75032f && !(abstractC23823c instanceof ax)) {
                throw new AssertionError();
            }
            ax axVar = (ax) abstractC23823c;
            this.f75035c += axVar.f75035c;
            this.f75036d += axVar.f75036d;
            this.f75037e += axVar.f75037e;
            this.f74839a = 0;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC23823c mo82332f() {
            return new ax(this.f75034b, this.f75035c, this.f75036d, this.f75037e);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$ay */
    /* JADX INFO: compiled from: U4Source */
    public static class ay implements AbstractC23823c.a {
        private ay() {
        }

        public /* synthetic */ ay(byte b) {
            this();
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c.a
        /* JADX INFO: renamed from: a */
        public final AbstractC23823c mo82339a(Map<String, String> map) {
            return new ax(C23827g.m82344a(map, "pvt"), C23827g.m82344a(map, "pvu"), C23827g.m82344a(map, "pvs"), C23827g.m82344a(map, "pvi"), (byte) 0);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$az */
    /* JADX INFO: compiled from: U4Source */
    public static class az extends AbstractC23823c {

        /* JADX INFO: renamed from: q */
        private static final C23828h f75038q;

        /* JADX INFO: renamed from: b */
        public long f75039b;

        /* JADX INFO: renamed from: c */
        public long f75040c;

        /* JADX INFO: renamed from: d */
        public long f75041d;

        /* JADX INFO: renamed from: e */
        public long f75042e;

        /* JADX INFO: renamed from: f */
        public String f75043f;

        /* JADX INFO: renamed from: g */
        public String f75044g;

        /* JADX INFO: renamed from: h */
        public long f75045h;

        /* JADX INFO: renamed from: i */
        public String f75046i;

        /* JADX INFO: renamed from: j */
        public long f75047j;

        /* JADX INFO: renamed from: k */
        public long f75048k;

        /* JADX INFO: renamed from: l */
        public long f75049l;

        /* JADX INFO: renamed from: m */
        public String f75050m;

        /* JADX INFO: renamed from: n */
        public String f75051n;

        /* JADX INFO: renamed from: o */
        public String f75052o;

        /* JADX INFO: renamed from: p */
        public long f75053p;

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: d */
        public final int mo82330d() {
            return 57;
        }

        public /* synthetic */ az(long j, long j2, long j3, long j4, String str, String str2, long j5, String str3, long j6, long j7, long j8, String str4, String str5, String str6, long j9, byte b) {
            this(j, j2, j3, j4, str, str2, j5, str3, j6, j7, j8, str4, str5, str6, j9);
        }

        static {
            C23828h c23828h = new C23828h("sdksat");
            f75038q = c23828h;
            StatsManager.m82298a(c23828h);
        }

        public az() {
        }

        private az(long j, long j2, long j3, long j4, String str, String str2, long j5, String str3, long j6, long j7, long j8, String str4, String str5, String str6, long j9) {
            String strSubstring = str;
            this.f75039b = j;
            this.f75040c = j2;
            this.f75041d = j3;
            this.f75042e = j4;
            this.f75045h = j5;
            this.f75047j = j6;
            this.f75048k = j7;
            this.f75049l = j8;
            this.f75053p = j9;
            if (strSubstring != null && str.length() > 64) {
                strSubstring = strSubstring.substring(0, 64);
            }
            this.f75043f = strSubstring;
            if (str2 == null || str2.length() <= 64) {
                this.f75044g = str2;
            } else {
                this.f75044g = str2.substring(0, 64);
            }
            if (str3 == null || str3.length() <= 64) {
                this.f75046i = str3;
            } else {
                this.f75046i = str3.substring(0, 64);
            }
            if (str4 == null || str4.length() <= 64) {
                this.f75050m = str4;
            } else {
                this.f75050m = str4.substring(0, 64);
            }
            if (str5 == null || str5.length() <= 64) {
                this.f75051n = str5;
            } else {
                this.f75051n = str5.substring(0, 64);
            }
            if (str6 == null || str6.length() <= 64) {
                this.f75052o = str6;
            } else {
                this.f75052o = str6.substring(0, 64);
            }
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: j */
        public final String mo82336j() {
            return "sdksat";
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: b */
        public final C23828h mo82327b() {
            return f75038q;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: c */
        public final int mo82329c() {
            if (this.f74839a == 0) {
                this.f74839a = C23827g.m82342a(this.f75039b) + 57 + C23827g.m82342a(this.f75040c) + C23827g.m82342a(this.f75041d) + C23827g.m82342a(this.f75042e) + C23827g.m82343a(this.f75043f) + C23827g.m82343a(this.f75044g) + C23827g.m82342a(this.f75045h) + C23827g.m82343a(this.f75046i) + C23827g.m82342a(this.f75047j) + C23827g.m82342a(this.f75048k) + C23827g.m82342a(this.f75049l) + C23827g.m82343a(this.f75050m) + C23827g.m82343a(this.f75051n) + C23827g.m82343a(this.f75052o) + C23827g.m82342a(this.f75053p);
            }
            return this.f74839a;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: e */
        public final Map<String, String> mo82331e() {
            HashMap map = new HashMap();
            map.put("_ia", String.valueOf(this.f75039b));
            map.put("_rs", String.valueOf(this.f75040c));
            map.put("_fs", String.valueOf(this.f75041d));
            map.put("_kim", String.valueOf(this.f75042e));
            String str = this.f75043f;
            if (str == null) {
                str = "";
            }
            map.put("_kpd", str);
            String str2 = this.f75044g;
            if (str2 == null) {
                str2 = "";
            }
            map.put("_ket", str2);
            map.put("_src", String.valueOf(this.f75045h));
            String str3 = this.f75046i;
            if (str3 == null) {
                str3 = "";
            }
            map.put("_srd", str3);
            map.put("_riv", String.valueOf(this.f75047j));
            map.put("_ria", String.valueOf(this.f75048k));
            map.put("_rie", String.valueOf(this.f75049l));
            String str4 = this.f75050m;
            if (str4 == null) {
                str4 = "";
            }
            map.put("_ret", str4);
            String str5 = this.f75051n;
            if (str5 == null) {
                str5 = "";
            }
            map.put("_rsc", str5);
            String str6 = this.f75052o;
            map.put("_rfm", str6 != null ? str6 : "");
            map.put("_rrs", String.valueOf(this.f75053p));
            return map;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: k */
        public final void mo82337k() {
            this.f75039b = 0L;
            this.f75040c = 0L;
            this.f75041d = 0L;
            this.f75042e = 0L;
            this.f75043f = null;
            this.f75044g = null;
            this.f75045h = 0L;
            this.f75046i = null;
            this.f75047j = 0L;
            this.f75048k = 0L;
            this.f75049l = 0L;
            this.f75050m = null;
            this.f75051n = null;
            this.f75052o = null;
            this.f75053p = 0L;
            this.f74839a = 0;
        }

        public final String toString() {
            return AbstractC23823c.m82325a("sdksat", mo82331e());
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC23823c mo82332f() {
            return new az(this.f75039b, this.f75040c, this.f75041d, this.f75042e, this.f75043f, this.f75044g, this.f75045h, this.f75046i, this.f75047j, this.f75048k, this.f75049l, this.f75050m, this.f75051n, this.f75052o, this.f75053p);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$ba */
    /* JADX INFO: compiled from: U4Source */
    public static class ba implements AbstractC23823c.a {
        private ba() {
        }

        public /* synthetic */ ba(byte b) {
            this();
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c.a
        /* JADX INFO: renamed from: a */
        public final AbstractC23823c mo82339a(Map<String, String> map) {
            return new az(C23827g.m82344a(map, "ia"), C23827g.m82344a(map, "rs"), C23827g.m82344a(map, "fs"), C23827g.m82344a(map, "kim"), C23827g.m82345a(map, "kpd", ""), C23827g.m82345a(map, "ket", ""), C23827g.m82344a(map, "src"), C23827g.m82345a(map, "srd", ""), C23827g.m82344a(map, "riv"), C23827g.m82344a(map, "ria"), C23827g.m82344a(map, "rie"), C23827g.m82345a(map, "ret", ""), C23827g.m82345a(map, "rsc", ""), C23827g.m82345a(map, "rfm", ""), C23827g.m82344a(map, "rrs"), (byte) 0);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$bb */
    /* JADX INFO: compiled from: U4Source */
    public static class bb extends AbstractC23823c {

        /* JADX INFO: renamed from: ah */
        private static final C23828h f75058ah;

        /* JADX INFO: renamed from: A */
        public long f75059A;

        /* JADX INFO: renamed from: B */
        public long f75060B;

        /* JADX INFO: renamed from: C */
        public long f75061C;

        /* JADX INFO: renamed from: D */
        public long f75062D;

        /* JADX INFO: renamed from: E */
        public long f75063E;

        /* JADX INFO: renamed from: F */
        public long f75064F;

        /* JADX INFO: renamed from: G */
        public long f75065G;

        /* JADX INFO: renamed from: H */
        public long f75066H;

        /* JADX INFO: renamed from: I */
        public long f75067I;

        /* JADX INFO: renamed from: J */
        public long f75068J;

        /* JADX INFO: renamed from: K */
        public long f75069K;

        /* JADX INFO: renamed from: L */
        public long f75070L;

        /* JADX INFO: renamed from: M */
        public long f75071M;

        /* JADX INFO: renamed from: N */
        public long f75072N;

        /* JADX INFO: renamed from: O */
        public long f75073O;

        /* JADX INFO: renamed from: P */
        public long f75074P;

        /* JADX INFO: renamed from: Q */
        public long f75075Q;

        /* JADX INFO: renamed from: R */
        public long f75076R;

        /* JADX INFO: renamed from: S */
        public long f75077S;

        /* JADX INFO: renamed from: T */
        public long f75078T;

        /* JADX INFO: renamed from: U */
        public long f75079U;

        /* JADX INFO: renamed from: V */
        public long f75080V;

        /* JADX INFO: renamed from: W */
        public long f75081W;

        /* JADX INFO: renamed from: X */
        public long f75082X;

        /* JADX INFO: renamed from: Y */
        public long f75083Y;

        /* JADX INFO: renamed from: Z */
        public long f75084Z;

        /* JADX INFO: renamed from: aa */
        public long f75085aa;

        /* JADX INFO: renamed from: ab */
        public long f75086ab;

        /* JADX INFO: renamed from: ac */
        public long f75087ac;

        /* JADX INFO: renamed from: ad */
        public long f75088ad;

        /* JADX INFO: renamed from: ae */
        public long f75089ae;

        /* JADX INFO: renamed from: af */
        public long f75090af;

        /* JADX INFO: renamed from: ag */
        public long f75091ag;

        /* JADX INFO: renamed from: b */
        public String f75092b;

        /* JADX INFO: renamed from: c */
        public String f75093c;

        /* JADX INFO: renamed from: d */
        public String f75094d;

        /* JADX INFO: renamed from: e */
        public String f75095e;

        /* JADX INFO: renamed from: f */
        public String f75096f;

        /* JADX INFO: renamed from: g */
        public String f75097g;

        /* JADX INFO: renamed from: h */
        public String f75098h;

        /* JADX INFO: renamed from: i */
        public String f75099i;

        /* JADX INFO: renamed from: j */
        public String f75100j;

        /* JADX INFO: renamed from: k */
        public String f75101k;

        /* JADX INFO: renamed from: l */
        public String f75102l;

        /* JADX INFO: renamed from: m */
        public String f75103m;

        /* JADX INFO: renamed from: n */
        public String f75104n;

        /* JADX INFO: renamed from: o */
        public String f75105o;

        /* JADX INFO: renamed from: p */
        public String f75106p;

        /* JADX INFO: renamed from: q */
        public long f75107q;

        /* JADX INFO: renamed from: r */
        public long f75108r;

        /* JADX INFO: renamed from: s */
        public String f75109s;

        /* JADX INFO: renamed from: t */
        public long f75110t;

        /* JADX INFO: renamed from: u */
        public long f75111u;

        /* JADX INFO: renamed from: v */
        public long f75112v;

        /* JADX INFO: renamed from: w */
        public long f75113w;

        /* JADX INFO: renamed from: x */
        public long f75114x;

        /* JADX INFO: renamed from: y */
        public long f75115y;

        /* JADX INFO: renamed from: z */
        public long f75116z;

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: d */
        public final int mo82330d() {
            return 203;
        }

        static {
            C23828h c23828h = new C23828h("sdksus");
            f75058ah = c23828h;
            StatsManager.m82298a(c23828h);
        }

        public bb() {
        }

        private bb(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, long j, long j2, String str16, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42) {
            int i;
            String strSubstring = str;
            this.f75107q = j;
            this.f75108r = j2;
            this.f75110t = j3;
            this.f75111u = j4;
            this.f75112v = j5;
            this.f75113w = j6;
            this.f75114x = j7;
            this.f75115y = j8;
            this.f75116z = j9;
            this.f75059A = j10;
            this.f75060B = j11;
            this.f75061C = j12;
            this.f75062D = j13;
            this.f75063E = j14;
            this.f75064F = j15;
            this.f75065G = j16;
            this.f75066H = j17;
            this.f75067I = j18;
            this.f75068J = j19;
            this.f75069K = j20;
            this.f75070L = j21;
            this.f75071M = j22;
            this.f75072N = j23;
            this.f75073O = j24;
            this.f75074P = j25;
            this.f75075Q = j26;
            this.f75076R = j27;
            this.f75077S = j28;
            this.f75078T = j29;
            this.f75079U = j30;
            this.f75080V = j31;
            this.f75081W = j32;
            this.f75082X = j33;
            this.f75083Y = j34;
            this.f75084Z = j35;
            this.f75085aa = j36;
            this.f75086ab = j37;
            this.f75087ac = j38;
            this.f75088ad = j39;
            this.f75089ae = j40;
            this.f75090af = j41;
            this.f75091ag = j42;
            if (strSubstring == null || str.length() <= 64) {
                i = 0;
            } else {
                i = 0;
                strSubstring = strSubstring.substring(0, 64);
            }
            this.f75092b = strSubstring;
            if (str2 == null || str2.length() <= 64) {
                this.f75093c = str2;
            } else {
                this.f75093c = str2.substring(i, 64);
            }
            if (str3 == null || str3.length() <= 64) {
                this.f75094d = str3;
            } else {
                this.f75094d = str3.substring(i, 64);
            }
            if (str4 == null || str4.length() <= 64) {
                this.f75095e = str4;
            } else {
                this.f75095e = str4.substring(i, 64);
            }
            if (str5 == null || str5.length() <= 64) {
                this.f75096f = str5;
            } else {
                this.f75096f = str5.substring(i, 64);
            }
            if (str6 == null || str6.length() <= 64) {
                this.f75097g = str6;
            } else {
                this.f75097g = str6.substring(i, 64);
            }
            if (str7 == null || str7.length() <= 64) {
                this.f75098h = str7;
            } else {
                this.f75098h = str7.substring(i, 64);
            }
            if (str8 == null || str8.length() <= 64) {
                this.f75099i = str8;
            } else {
                this.f75099i = str8.substring(i, 64);
            }
            if (str9 == null || str9.length() <= 64) {
                this.f75100j = str9;
            } else {
                this.f75100j = str9.substring(i, 64);
            }
            if (str10 == null || str10.length() <= 64) {
                this.f75101k = str10;
            } else {
                this.f75101k = str10.substring(i, 64);
            }
            if (str11 == null || str11.length() <= 64) {
                this.f75102l = str11;
            } else {
                this.f75102l = str11.substring(i, 64);
            }
            if (str12 == null || str12.length() <= 64) {
                this.f75103m = str12;
            } else {
                this.f75103m = str12.substring(i, 64);
            }
            if (str13 == null || str13.length() <= 64) {
                this.f75104n = str13;
            } else {
                this.f75104n = str13.substring(i, 64);
            }
            String strSubstring2 = str14;
            if (strSubstring2 != null && str14.length() > 64) {
                strSubstring2 = strSubstring2.substring(i, 64);
            }
            this.f75105o = strSubstring2;
            String strSubstring3 = str15;
            if (strSubstring3 != null && str15.length() > 64) {
                strSubstring3 = strSubstring3.substring(i, 64);
            }
            this.f75106p = strSubstring3;
            if (str16 == null || str16.length() <= 64) {
                this.f75109s = str16;
            } else {
                this.f75109s = str16.substring(i, 64);
            }
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: j */
        public final String mo82336j() {
            return "sdksus";
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: b */
        public final C23828h mo82327b() {
            return f75058ah;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: c */
        public final int mo82329c() {
            if (this.f74839a == 0) {
                this.f74839a = C23827g.m82343a(this.f75092b) + 203 + C23827g.m82343a(this.f75093c) + C23827g.m82343a(this.f75094d) + C23827g.m82343a(this.f75095e) + C23827g.m82343a(this.f75096f) + C23827g.m82343a(this.f75097g) + C23827g.m82343a(this.f75098h) + C23827g.m82343a(this.f75099i) + C23827g.m82343a(this.f75100j) + C23827g.m82343a(this.f75101k) + C23827g.m82343a(this.f75102l) + C23827g.m82343a(this.f75103m) + C23827g.m82343a(this.f75104n) + C23827g.m82343a(this.f75105o) + C23827g.m82343a(this.f75106p) + C23827g.m82342a(this.f75107q) + C23827g.m82342a(this.f75108r) + C23827g.m82343a(this.f75109s) + C23827g.m82342a(this.f75110t) + C23827g.m82342a(this.f75111u) + C23827g.m82342a(this.f75112v) + C23827g.m82342a(this.f75113w) + C23827g.m82342a(this.f75114x) + C23827g.m82342a(this.f75115y) + C23827g.m82342a(this.f75116z) + C23827g.m82342a(this.f75059A) + C23827g.m82342a(this.f75060B) + C23827g.m82342a(this.f75061C) + C23827g.m82342a(this.f75062D) + C23827g.m82342a(this.f75063E) + C23827g.m82342a(this.f75064F) + C23827g.m82342a(this.f75065G) + C23827g.m82342a(this.f75066H) + C23827g.m82342a(this.f75067I) + C23827g.m82342a(this.f75068J) + C23827g.m82342a(this.f75069K) + C23827g.m82342a(this.f75070L) + C23827g.m82342a(this.f75071M) + C23827g.m82342a(this.f75072N) + C23827g.m82342a(this.f75073O) + C23827g.m82342a(this.f75074P) + C23827g.m82342a(this.f75075Q) + C23827g.m82342a(this.f75076R) + C23827g.m82342a(this.f75077S) + C23827g.m82342a(this.f75078T) + C23827g.m82342a(this.f75079U) + C23827g.m82342a(this.f75080V) + C23827g.m82342a(this.f75081W) + C23827g.m82342a(this.f75082X) + C23827g.m82342a(this.f75083Y) + C23827g.m82342a(this.f75084Z) + C23827g.m82342a(this.f75085aa) + C23827g.m82342a(this.f75086ab) + C23827g.m82342a(this.f75087ac) + C23827g.m82342a(this.f75088ad) + C23827g.m82342a(this.f75089ae) + C23827g.m82342a(this.f75090af) + C23827g.m82342a(this.f75091ag);
            }
            return this.f74839a;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: e */
        public final Map<String, String> mo82331e() {
            HashMap map = new HashMap();
            String str = this.f75092b;
            if (str == null) {
                str = "";
            }
            map.put("_ru", str);
            String str2 = this.f75093c;
            if (str2 == null) {
                str2 = "";
            }
            map.put("_fu", str2);
            String str3 = this.f75094d;
            if (str3 == null) {
                str3 = "";
            }
            map.put("_vr", str3);
            String str4 = this.f75095e;
            if (str4 == null) {
                str4 = "";
            }
            map.put("_it", str4);
            String str5 = this.f75096f;
            if (str5 == null) {
                str5 = "";
            }
            map.put("_pt", str5);
            String str6 = this.f75097g;
            if (str6 == null) {
                str6 = "";
            }
            map.put("_dr", str6);
            String str7 = this.f75098h;
            if (str7 == null) {
                str7 = "";
            }
            map.put("_fc", str7);
            String str8 = this.f75099i;
            if (str8 == null) {
                str8 = "";
            }
            map.put("_fm", str8);
            String str9 = this.f75100j;
            if (str9 == null) {
                str9 = "";
            }
            map.put("_re", str9);
            String str10 = this.f75101k;
            if (str10 == null) {
                str10 = "";
            }
            map.put("_uf", str10);
            String str11 = this.f75102l;
            if (str11 == null) {
                str11 = "";
            }
            map.put("_zf", str11);
            String str12 = this.f75103m;
            if (str12 == null) {
                str12 = "";
            }
            map.put("_nd", str12);
            String str13 = this.f75104n;
            if (str13 == null) {
                str13 = "";
            }
            map.put("_upcd", str13);
            String str14 = this.f75105o;
            if (str14 == null) {
                str14 = "";
            }
            map.put("_upcs", str14);
            String str15 = this.f75106p;
            if (str15 == null) {
                str15 = "";
            }
            map.put("_pcdlt", str15);
            map.put("_rcis", String.valueOf(this.f75107q));
            map.put("_rcic", String.valueOf(this.f75108r));
            String str16 = this.f75109s;
            map.put("_il", str16 != null ? str16 : "");
            map.put("_as", String.valueOf(this.f75110t));
            map.put("_is", String.valueOf(this.f75111u));
            map.put("_ise", String.valueOf(this.f75112v));
            map.put("_cr", String.valueOf(this.f75113w));
            map.put("_cre", String.valueOf(this.f75114x));
            map.put("_us", String.valueOf(this.f75115y));
            map.put("_uh", String.valueOf(this.f75116z));
            map.put("_ue", String.valueOf(this.f75059A));
            map.put("_ux", String.valueOf(this.f75060B));
            map.put("_es", String.valueOf(this.f75061C));
            map.put("_ee", String.valueOf(this.f75062D));
            map.put("_ex", String.valueOf(this.f75063E));
            map.put("_ci", String.valueOf(this.f75064F));
            map.put("_ld", String.valueOf(this.f75065G));
            map.put("_lde", String.valueOf(this.f75066H));
            map.put("_ln", String.valueOf(this.f75067I));
            map.put("_lne", String.valueOf(this.f75068J));
            map.put("_ic", String.valueOf(this.f75069K));
            map.put("_cf", String.valueOf(this.f75070L));
            map.put("_cfe", String.valueOf(this.f75071M));
            map.put("_ce", String.valueOf(this.f75072N));
            map.put("_cee", String.valueOf(this.f75073O));
            map.put("_nl", String.valueOf(this.f75074P));
            map.put("_nle", String.valueOf(this.f75075Q));
            map.put("_psce", String.valueOf(this.f75076R));
            map.put("_pscee", String.valueOf(this.f75077S));
            map.put("_ew", String.valueOf(this.f75078T));
            map.put("_ewe", String.valueOf(this.f75079U));
            map.put("_ww", String.valueOf(this.f75080V));
            map.put("_wwe", String.valueOf(this.f75081W));
            map.put("_aw", String.valueOf(this.f75082X));
            map.put("_awe", String.valueOf(this.f75083Y));
            map.put("_ac", String.valueOf(this.f75084Z));
            map.put("_ace", String.valueOf(this.f75085aa));
            map.put("_pr", String.valueOf(this.f75086ab));
            map.put("_pre", String.valueOf(this.f75087ac));
            map.put("_pi", String.valueOf(this.f75088ad));
            map.put("_pie", String.valueOf(this.f75089ae));
            map.put("_ps", String.valueOf(this.f75090af));
            map.put("_px", String.valueOf(this.f75091ag));
            return map;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: k */
        public final void mo82337k() {
            this.f75092b = null;
            this.f75093c = null;
            this.f75094d = null;
            this.f75095e = null;
            this.f75096f = null;
            this.f75097g = null;
            this.f75098h = null;
            this.f75099i = null;
            this.f75100j = null;
            this.f75101k = null;
            this.f75102l = null;
            this.f75103m = null;
            this.f75104n = null;
            this.f75105o = null;
            this.f75106p = null;
            this.f75107q = 0L;
            this.f75108r = 0L;
            this.f75109s = null;
            this.f75110t = 0L;
            this.f75111u = 0L;
            this.f75112v = 0L;
            this.f75113w = 0L;
            this.f75114x = 0L;
            this.f75115y = 0L;
            this.f75116z = 0L;
            this.f75059A = 0L;
            this.f75060B = 0L;
            this.f75061C = 0L;
            this.f75062D = 0L;
            this.f75063E = 0L;
            this.f75064F = 0L;
            this.f75065G = 0L;
            this.f75066H = 0L;
            this.f75067I = 0L;
            this.f75068J = 0L;
            this.f75069K = 0L;
            this.f75070L = 0L;
            this.f75071M = 0L;
            this.f75072N = 0L;
            this.f75073O = 0L;
            this.f75074P = 0L;
            this.f75075Q = 0L;
            this.f75076R = 0L;
            this.f75077S = 0L;
            this.f75078T = 0L;
            this.f75079U = 0L;
            this.f75080V = 0L;
            this.f75081W = 0L;
            this.f75082X = 0L;
            this.f75083Y = 0L;
            this.f75084Z = 0L;
            this.f75085aa = 0L;
            this.f75086ab = 0L;
            this.f75087ac = 0L;
            this.f75088ad = 0L;
            this.f75089ae = 0L;
            this.f75090af = 0L;
            this.f75091ag = 0L;
            this.f74839a = 0;
        }

        public String toString() {
            return AbstractC23823c.m82325a("sdksus", mo82331e());
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC23823c mo82332f() {
            return new bb(this.f75092b, this.f75093c, this.f75094d, this.f75095e, this.f75096f, this.f75097g, this.f75098h, this.f75099i, this.f75100j, this.f75101k, this.f75102l, this.f75103m, this.f75104n, this.f75105o, this.f75106p, this.f75107q, this.f75108r, this.f75109s, this.f75110t, this.f75111u, this.f75112v, this.f75113w, this.f75114x, this.f75115y, this.f75116z, this.f75059A, this.f75060B, this.f75061C, this.f75062D, this.f75063E, this.f75064F, this.f75065G, this.f75066H, this.f75067I, this.f75068J, this.f75069K, this.f75070L, this.f75071M, this.f75072N, this.f75073O, this.f75074P, this.f75075Q, this.f75076R, this.f75077S, this.f75078T, this.f75079U, this.f75080V, this.f75081W, this.f75082X, this.f75083Y, this.f75084Z, this.f75085aa, this.f75086ab, this.f75087ac, this.f75088ad, this.f75089ae, this.f75090af, this.f75091ag);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$bc */
    /* JADX INFO: compiled from: U4Source */
    public static class bc implements AbstractC23823c.a {
        private bc() {
        }

        public /* synthetic */ bc(byte b) {
            this();
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c.a
        /* JADX INFO: renamed from: a */
        public final AbstractC23823c mo82339a(Map<String, String> map) {
            return new bb(C23827g.m82345a(map, "ru", ""), C23827g.m82345a(map, "fu", ""), C23827g.m82345a(map, "vr", ""), C23827g.m82345a(map, AdvanceSetting.NETWORK_TYPE, ""), C23827g.m82345a(map, AdvertisementOption.PRIORITY_VALID_TIME, ""), C23827g.m82345a(map, "dr", ""), C23827g.m82345a(map, "fc", ""), C23827g.m82345a(map, "fm", ""), C23827g.m82345a(map, "re", ""), C23827g.m82345a(map, "uf", ""), C23827g.m82345a(map, Common.zfStr, ""), C23827g.m82345a(map, "nd", ""), C23827g.m82345a(map, "upcd", ""), C23827g.m82345a(map, "upcs", ""), C23827g.m82345a(map, "pcdlt", ""), C23827g.m82344a(map, "rcis"), C23827g.m82344a(map, "rcic"), C23827g.m82345a(map, "il", ""), C23827g.m82344a(map, "as"), C23827g.m82344a(map, "is"), C23827g.m82344a(map, "ise"), C23827g.m82344a(map, "cr"), C23827g.m82344a(map, "cre"), C23827g.m82344a(map, "us"), C23827g.m82344a(map, "uh"), C23827g.m82344a(map, "ue"), C23827g.m82344a(map, "ux"), C23827g.m82344a(map, "es"), C23827g.m82344a(map, "ee"), C23827g.m82344a(map, "ex"), C23827g.m82344a(map, "ci"), C23827g.m82344a(map, LiveConfigKey.LOW), C23827g.m82344a(map, "lde"), C23827g.m82344a(map, "ln"), C23827g.m82344a(map, "lne"), C23827g.m82344a(map, "ic"), C23827g.m82344a(map, "cf"), C23827g.m82344a(map, "cfe"), C23827g.m82344a(map, "ce"), C23827g.m82344a(map, "cee"), C23827g.m82344a(map, "nl"), C23827g.m82344a(map, "nle"), C23827g.m82344a(map, "psce"), C23827g.m82344a(map, "pscee"), C23827g.m82344a(map, "ew"), C23827g.m82344a(map, "ewe"), C23827g.m82344a(map, "ww"), C23827g.m82344a(map, "wwe"), C23827g.m82344a(map, "aw"), C23827g.m82344a(map, "awe"), C23827g.m82344a(map, "ac"), C23827g.m82344a(map, "ace"), C23827g.m82344a(map, "pr"), C23827g.m82344a(map, "pre"), C23827g.m82344a(map, "pi"), C23827g.m82344a(map, "pie"), C23827g.m82344a(map, C4902f.f15209bf), C23827g.m82344a(map, ImageSizeResolverDef.UNIT_PX));
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$al */
    /* JADX INFO: compiled from: U4Source */
    public static class al extends AbstractC23823c {

        /* JADX INFO: renamed from: s */
        private static final C23828h f74908s;

        /* JADX INFO: renamed from: b */
        public String f74909b;

        /* JADX INFO: renamed from: c */
        public String f74910c;

        /* JADX INFO: renamed from: d */
        public String f74911d;

        /* JADX INFO: renamed from: e */
        public long f74912e;

        /* JADX INFO: renamed from: f */
        public long f74913f;

        /* JADX INFO: renamed from: g */
        public long f74914g;

        /* JADX INFO: renamed from: h */
        public long f74915h;

        /* JADX INFO: renamed from: i */
        public long f74916i;

        /* JADX INFO: renamed from: j */
        public long f74917j;

        /* JADX INFO: renamed from: k */
        public long f74918k;

        /* JADX INFO: renamed from: l */
        public long f74919l;

        /* JADX INFO: renamed from: m */
        public long f74920m;

        /* JADX INFO: renamed from: n */
        public long f74921n;

        /* JADX INFO: renamed from: o */
        public long f74922o;

        /* JADX INFO: renamed from: p */
        public long f74923p;

        /* JADX INFO: renamed from: q */
        public long f74924q;

        /* JADX INFO: renamed from: r */
        public long f74925r;

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: d */
        public final int mo82330d() {
            return 53;
        }

        public /* synthetic */ al(String str, String str2, String str3, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, byte b) {
            this(str, str2, str3, j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14);
        }

        static {
            C23828h c23828h = new C23828h("lottie_stats");
            f74908s = c23828h;
            StatsManager.m82298a(c23828h);
        }

        public al() {
        }

        private al(String str, String str2, String str3, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14) {
            String strSubstring = str;
            this.f74912e = j;
            this.f74913f = j2;
            this.f74914g = j3;
            this.f74915h = j4;
            this.f74916i = j5;
            this.f74917j = j6;
            this.f74918k = j7;
            this.f74919l = j8;
            this.f74920m = j9;
            this.f74921n = j10;
            this.f74922o = j11;
            this.f74923p = j12;
            this.f74924q = j13;
            this.f74925r = j14;
            if (strSubstring != null && str.length() > 64) {
                strSubstring = str.substring(0, 64);
            }
            this.f74909b = strSubstring;
            if (str2 == null || str2.length() <= 64) {
                this.f74910c = str2;
            } else {
                this.f74910c = str2.substring(0, 64);
            }
            if (str3 == null || str3.length() <= 128) {
                this.f74911d = str3;
            } else {
                this.f74911d = str3.substring(0, 128);
            }
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: j */
        public final String mo82336j() {
            return "lottie_stats";
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: b */
        public final C23828h mo82327b() {
            return f74908s;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: c */
        public final int mo82329c() {
            if (this.f74839a == 0) {
                this.f74839a = C23827g.m82343a(this.f74909b) + 53 + C23827g.m82343a(this.f74910c) + C23827g.m82343a(this.f74911d) + C23827g.m82342a(this.f74912e) + C23827g.m82342a(this.f74913f) + C23827g.m82342a(this.f74914g) + C23827g.m82342a(this.f74915h) + C23827g.m82342a(this.f74916i) + C23827g.m82342a(this.f74917j) + C23827g.m82342a(this.f74918k) + C23827g.m82342a(this.f74919l) + C23827g.m82342a(this.f74920m) + C23827g.m82342a(this.f74921n) + C23827g.m82342a(this.f74922o) + C23827g.m82342a(this.f74923p) + C23827g.m82342a(this.f74924q) + C23827g.m82342a(this.f74925r);
            }
            return this.f74839a;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: e */
        public final Map<String, String> mo82331e() {
            HashMap map = new HashMap();
            String str = this.f74909b;
            if (str == null) {
                str = "";
            }
            map.put("_ver", str);
            String str2 = this.f74910c;
            if (str2 == null) {
                str2 = "";
            }
            map.put("_sv", str2);
            String str3 = this.f74911d;
            map.put("_url", str3 != null ? str3 : "");
            map.put("_jl", String.valueOf(this.f74912e));
            map.put("_js", String.valueOf(this.f74913f));
            map.put("_ja", String.valueOf(this.f74914g));
            map.put("_al", String.valueOf(this.f74915h));
            map.put("_bs", String.valueOf(this.f74916i));
            map.put("_dd", String.valueOf(this.f74917j));
            map.put("_id", String.valueOf(this.f74918k));
            map.put("_fd", String.valueOf(this.f74919l));
            map.put("_ff", String.valueOf(this.f74920m));
            map.put("_t2", String.valueOf(this.f74921n));
            map.put("_fr", String.valueOf(this.f74922o));
            map.put("_ex", String.valueOf(this.f74923p));
            map.put("_ac", String.valueOf(this.f74924q));
            map.put("_rr", String.valueOf(this.f74925r));
            return map;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: k */
        public final void mo82337k() {
            this.f74909b = null;
            this.f74910c = null;
            this.f74911d = null;
            this.f74912e = 0L;
            this.f74913f = 0L;
            this.f74914g = 0L;
            this.f74915h = 0L;
            this.f74916i = 0L;
            this.f74917j = 0L;
            this.f74918k = 0L;
            this.f74919l = 0L;
            this.f74920m = 0L;
            this.f74921n = 0L;
            this.f74922o = 0L;
            this.f74923p = 0L;
            this.f74924q = 0L;
            this.f74925r = 0L;
            this.f74839a = 0;
        }

        public final String toString() {
            return AbstractC23823c.m82325a("lottie_stats", mo82331e());
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC23823c mo82332f() {
            return new al(this.f74909b, this.f74910c, this.f74911d, this.f74912e, this.f74913f, this.f74914g, this.f74915h, this.f74916i, this.f74917j, this.f74918k, this.f74919l, this.f74920m, this.f74921n, this.f74922o, this.f74923p, this.f74924q, this.f74925r);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$am */
    /* JADX INFO: compiled from: U4Source */
    public static class am implements AbstractC23823c.a {
        private am() {
        }

        public /* synthetic */ am(byte b) {
            this();
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c.a
        /* JADX INFO: renamed from: a */
        public final AbstractC23823c mo82339a(Map<String, String> map) {
            return new al(C23827g.m82345a(map, "ver", ""), C23827g.m82345a(map, C3770a.f5518t, ""), C23827g.m82345a(map, "url", ""), C23827g.m82344a(map, "jl"), C23827g.m82344a(map, "js"), C23827g.m82344a(map, "ja"), C23827g.m82344a(map, "al"), C23827g.m82344a(map, "bs"), C23827g.m82344a(map, "dd"), C23827g.m82344a(map, "id"), C23827g.m82344a(map, "fd"), C23827g.m82344a(map, "ff"), C23827g.m82344a(map, "t2"), C23827g.m82344a(map, "fr"), C23827g.m82344a(map, "ex"), C23827g.m82344a(map, "ac"), C23827g.m82344a(map, "rr"), (byte) 0);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$n */
    /* JADX INFO: compiled from: U4Source */
    public static class n extends AbstractC23823c {

        /* JADX INFO: renamed from: f */
        private static final C23828h f75239f;

        /* JADX INFO: renamed from: b */
        public long f75240b;

        /* JADX INFO: renamed from: c */
        public String f75241c;

        /* JADX INFO: renamed from: d */
        public long f75242d;

        /* JADX INFO: renamed from: e */
        public long f75243e;

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: d */
        public final int mo82330d() {
            return 12;
        }

        public /* synthetic */ n(long j, String str, long j2, long j3, byte b) {
            this(j, str, j2, j3);
        }

        static {
            C23828h c23828h = new C23828h("canvas_stats");
            f75239f = c23828h;
            StatsManager.m82298a(c23828h);
        }

        public n() {
        }

        private n(long j, String str, long j2, long j3) {
            this.f75240b = j;
            this.f75242d = j2;
            this.f75243e = j3;
            if (str == null || str.length() <= 64) {
                this.f75241c = str;
            } else {
                this.f75241c = str.substring(0, 64);
            }
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: j */
        public final String mo82336j() {
            return "canvas_stats";
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: b */
        public final C23828h mo82327b() {
            return f75239f;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: c */
        public final int mo82329c() {
            if (this.f74839a == 0) {
                this.f74839a = C23827g.m82342a(this.f75240b) + 12 + C23827g.m82343a(this.f75241c) + C23827g.m82342a(this.f75242d) + C23827g.m82342a(this.f75243e);
            }
            return this.f74839a;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: e */
        public final Map<String, String> mo82331e() {
            HashMap map = new HashMap();
            map.put("_ac", String.valueOf(this.f75240b));
            String str = this.f75241c;
            if (str == null) {
                str = "";
            }
            map.put("_ph", str);
            map.put("_sm", String.valueOf(this.f75242d));
            map.put("_pc", String.valueOf(this.f75243e));
            return map;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: k */
        public final void mo82337k() {
            this.f75240b = 0L;
            this.f75241c = null;
            this.f75242d = 0L;
            this.f75243e = 0L;
            this.f74839a = 0;
        }

        public final String toString() {
            return AbstractC23823c.m82325a("canvas_stats", mo82331e());
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC23823c mo82332f() {
            return new n(this.f75240b, this.f75241c, this.f75242d, this.f75243e);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$o */
    /* JADX INFO: compiled from: U4Source */
    public static class o implements AbstractC23823c.a {
        private o() {
        }

        public /* synthetic */ o(byte b) {
            this();
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c.a
        /* JADX INFO: renamed from: a */
        public final AbstractC23823c mo82339a(Map<String, String> map) {
            return new n(C23827g.m82344a(map, "ac"), C23827g.m82345a(map, "ph", ""), C23827g.m82344a(map, "sm"), C23827g.m82344a(map, C13009t.f54763x), (byte) 0);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$b */
    /* JADX INFO: compiled from: U4Source */
    public static class b extends AbstractC23823c {

        /* JADX INFO: renamed from: e */
        private static final C23828h f75054e;

        /* JADX INFO: renamed from: b */
        public long f75055b;

        /* JADX INFO: renamed from: c */
        public String f75056c;

        /* JADX INFO: renamed from: d */
        public long f75057d;

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: d */
        public final int mo82330d() {
            return 9;
        }

        public /* synthetic */ b(long j, String str, long j2, byte b) {
            this(j, str, j2);
        }

        static {
            C23828h c23828h = new C23828h("ac_stats");
            f75054e = c23828h;
            StatsManager.m82298a(c23828h);
        }

        public b() {
        }

        private b(long j, String str, long j2) {
            this.f75055b = j;
            this.f75057d = j2;
            if (str == null || str.length() <= 64) {
                this.f75056c = str;
            } else {
                this.f75056c = str.substring(0, 64);
            }
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: j */
        public final String mo82336j() {
            return "ac_stats";
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: b */
        public final C23828h mo82327b() {
            return f75054e;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: c */
        public final int mo82329c() {
            if (this.f74839a == 0) {
                this.f74839a = C23827g.m82342a(this.f75055b) + 9 + C23827g.m82343a(this.f75056c) + C23827g.m82342a(this.f75057d);
            }
            return this.f74839a;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: e */
        public final Map<String, String> mo82331e() {
            HashMap map = new HashMap();
            map.put("_ac", String.valueOf(this.f75055b));
            String str = this.f75056c;
            if (str == null) {
                str = "";
            }
            map.put("_ph", str);
            map.put("_dc", String.valueOf(this.f75057d));
            return map;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: k */
        public final void mo82337k() {
            this.f75055b = 0L;
            this.f75056c = null;
            this.f75057d = 0L;
            this.f74839a = 0;
        }

        public final String toString() {
            return AbstractC23823c.m82325a("ac_stats", mo82331e());
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC23823c mo82332f() {
            return new b(this.f75055b, this.f75056c, this.f75057d);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$c */
    /* JADX INFO: compiled from: U4Source */
    public static class c implements AbstractC23823c.a {
        private c() {
        }

        public /* synthetic */ c(byte b) {
            this();
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c.a
        /* JADX INFO: renamed from: a */
        public final AbstractC23823c mo82339a(Map<String, String> map) {
            return new b(C23827g.m82344a(map, "ac"), C23827g.m82345a(map, "ph", ""), C23827g.m82344a(map, "dc"), (byte) 0);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$an */
    /* JADX INFO: compiled from: U4Source */
    public static class an extends AbstractC23823c {

        /* JADX INFO: renamed from: aL */
        private static final C23828h f74926aL;

        /* JADX INFO: renamed from: A */
        public long f74927A;

        /* JADX INFO: renamed from: B */
        public long f74928B;

        /* JADX INFO: renamed from: C */
        public long f74929C;

        /* JADX INFO: renamed from: D */
        public long f74930D;

        /* JADX INFO: renamed from: E */
        public long f74931E;

        /* JADX INFO: renamed from: F */
        public long f74932F;

        /* JADX INFO: renamed from: G */
        public long f74933G;

        /* JADX INFO: renamed from: H */
        public long f74934H;

        /* JADX INFO: renamed from: I */
        public long f74935I;

        /* JADX INFO: renamed from: J */
        public long f74936J;

        /* JADX INFO: renamed from: K */
        public String f74937K;

        /* JADX INFO: renamed from: L */
        public long f74938L;

        /* JADX INFO: renamed from: M */
        public long f74939M;

        /* JADX INFO: renamed from: N */
        public long f74940N;

        /* JADX INFO: renamed from: O */
        public long f74941O;

        /* JADX INFO: renamed from: P */
        public long f74942P;

        /* JADX INFO: renamed from: Q */
        public long f74943Q;

        /* JADX INFO: renamed from: R */
        public long f74944R;

        /* JADX INFO: renamed from: S */
        public long f74945S;

        /* JADX INFO: renamed from: T */
        public long f74946T;

        /* JADX INFO: renamed from: U */
        public long f74947U;

        /* JADX INFO: renamed from: V */
        public long f74948V;

        /* JADX INFO: renamed from: W */
        public long f74949W;

        /* JADX INFO: renamed from: X */
        public long f74950X;

        /* JADX INFO: renamed from: Y */
        public long f74951Y;

        /* JADX INFO: renamed from: Z */
        public long f74952Z;

        /* JADX INFO: renamed from: aA */
        public long f74953aA;

        /* JADX INFO: renamed from: aB */
        public long f74954aB;

        /* JADX INFO: renamed from: aC */
        public long f74955aC;

        /* JADX INFO: renamed from: aD */
        public String f74956aD;

        /* JADX INFO: renamed from: aE */
        public long f74957aE;

        /* JADX INFO: renamed from: aF */
        public long f74958aF;

        /* JADX INFO: renamed from: aG */
        public long f74959aG;

        /* JADX INFO: renamed from: aH */
        public long f74960aH;

        /* JADX INFO: renamed from: aI */
        public String f74961aI;

        /* JADX INFO: renamed from: aJ */
        public long f74962aJ;

        /* JADX INFO: renamed from: aK */
        public long f74963aK;

        /* JADX INFO: renamed from: aa */
        public long f74964aa;

        /* JADX INFO: renamed from: ab */
        public long f74965ab;

        /* JADX INFO: renamed from: ac */
        public long f74966ac;

        /* JADX INFO: renamed from: ad */
        public long f74967ad;

        /* JADX INFO: renamed from: ae */
        public long f74968ae;

        /* JADX INFO: renamed from: af */
        public long f74969af;

        /* JADX INFO: renamed from: ag */
        public long f74970ag;

        /* JADX INFO: renamed from: ah */
        public long f74971ah;

        /* JADX INFO: renamed from: ai */
        public long f74972ai;

        /* JADX INFO: renamed from: aj */
        public long f74973aj;

        /* JADX INFO: renamed from: ak */
        public long f74974ak;

        /* JADX INFO: renamed from: al */
        public long f74975al;

        /* JADX INFO: renamed from: am */
        public long f74976am;

        /* JADX INFO: renamed from: an */
        public long f74977an;

        /* JADX INFO: renamed from: ao */
        public long f74978ao;

        /* JADX INFO: renamed from: ap */
        public long f74979ap;

        /* JADX INFO: renamed from: aq */
        public long f74980aq;

        /* JADX INFO: renamed from: ar */
        public long f74981ar;

        /* JADX INFO: renamed from: as */
        public long f74982as;

        /* JADX INFO: renamed from: at */
        public long f74983at;

        /* JADX INFO: renamed from: au */
        public long f74984au;

        /* JADX INFO: renamed from: av */
        public long f74985av;

        /* JADX INFO: renamed from: aw */
        public long f74986aw;

        /* JADX INFO: renamed from: ax */
        public long f74987ax;

        /* JADX INFO: renamed from: ay */
        public long f74988ay;

        /* JADX INFO: renamed from: az */
        public long f74989az;

        /* JADX INFO: renamed from: b */
        public long f74990b;

        /* JADX INFO: renamed from: c */
        public long f74991c;

        /* JADX INFO: renamed from: d */
        public long f74992d;

        /* JADX INFO: renamed from: e */
        public String f74993e;

        /* JADX INFO: renamed from: f */
        public String f74994f;

        /* JADX INFO: renamed from: g */
        public long f74995g;

        /* JADX INFO: renamed from: h */
        public long f74996h;

        /* JADX INFO: renamed from: i */
        public long f74997i;

        /* JADX INFO: renamed from: j */
        public long f74998j;

        /* JADX INFO: renamed from: k */
        public long f74999k;

        /* JADX INFO: renamed from: l */
        public long f75000l;

        /* JADX INFO: renamed from: m */
        public long f75001m;

        /* JADX INFO: renamed from: n */
        public long f75002n;

        /* JADX INFO: renamed from: o */
        public long f75003o;

        /* JADX INFO: renamed from: p */
        public long f75004p;

        /* JADX INFO: renamed from: q */
        public long f75005q;

        /* JADX INFO: renamed from: r */
        public long f75006r;

        /* JADX INFO: renamed from: s */
        public long f75007s;

        /* JADX INFO: renamed from: t */
        public long f75008t;

        /* JADX INFO: renamed from: u */
        public long f75009u;

        /* JADX INFO: renamed from: v */
        public long f75010v;

        /* JADX INFO: renamed from: w */
        public long f75011w;

        /* JADX INFO: renamed from: x */
        public long f75012x;

        /* JADX INFO: renamed from: y */
        public long f75013y;

        /* JADX INFO: renamed from: z */
        public long f75014z;

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: d */
        public final int mo82330d() {
            return 322;
        }

        static {
            C23828h c23828h = new C23828h("media_stats");
            f74926aL = c23828h;
            StatsManager.m82298a(c23828h);
        }

        public an() {
        }

        private an(long j, long j2, long j3, String str, String str2, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, String str3, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, long j46, long j47, long j48, long j49, long j50, long j51, long j52, long j53, long j54, long j55, long j56, long j57, long j58, long j59, long j60, long j61, long j62, long j63, long j64, long j65, long j66, long j67, long j68, long j69, long j70, long j71, long j72, long j73, long j74, long j75, long j76, long j77, String str4, long j78, long j79, long j80, long j81, String str5, long j82, long j83) {
            String strSubstring = str;
            this.f74990b = j;
            this.f74991c = j2;
            this.f74992d = j3;
            this.f74995g = j4;
            this.f74996h = j5;
            this.f74997i = j6;
            this.f74998j = j7;
            this.f74999k = j8;
            this.f75000l = j9;
            this.f75001m = j10;
            this.f75002n = j11;
            this.f75003o = j12;
            this.f75004p = j13;
            this.f75005q = j14;
            this.f75006r = j15;
            this.f75007s = j16;
            this.f75008t = j17;
            this.f75009u = j18;
            this.f75010v = j19;
            this.f75011w = j20;
            this.f75012x = j21;
            this.f75013y = j22;
            this.f75014z = j23;
            this.f74927A = j24;
            this.f74928B = j25;
            this.f74929C = j26;
            this.f74930D = j27;
            this.f74931E = j28;
            this.f74932F = j29;
            this.f74933G = j30;
            this.f74934H = j31;
            this.f74935I = j32;
            this.f74936J = j33;
            this.f74938L = j34;
            this.f74939M = j35;
            this.f74940N = j36;
            this.f74941O = j37;
            this.f74942P = j38;
            this.f74943Q = j39;
            this.f74944R = j40;
            this.f74945S = j41;
            this.f74946T = j42;
            this.f74947U = j43;
            this.f74948V = j44;
            this.f74949W = j45;
            this.f74950X = j46;
            this.f74951Y = j47;
            this.f74952Z = j48;
            this.f74964aa = j49;
            this.f74965ab = j50;
            this.f74966ac = j51;
            this.f74967ad = j52;
            this.f74968ae = j53;
            this.f74969af = j54;
            this.f74970ag = j55;
            this.f74971ah = j56;
            this.f74972ai = j57;
            this.f74973aj = j58;
            this.f74974ak = j59;
            this.f74975al = j60;
            this.f74976am = j61;
            this.f74977an = j62;
            this.f74978ao = j63;
            this.f74979ap = j64;
            this.f74980aq = j65;
            this.f74981ar = j66;
            this.f74982as = j67;
            this.f74983at = j68;
            this.f74984au = j69;
            this.f74985av = j70;
            this.f74986aw = j71;
            this.f74987ax = j72;
            this.f74988ay = j73;
            this.f74989az = j74;
            this.f74953aA = j75;
            this.f74954aB = j76;
            this.f74955aC = j77;
            this.f74957aE = j78;
            this.f74958aF = j79;
            this.f74959aG = j80;
            this.f74960aH = j81;
            this.f74962aJ = j82;
            this.f74963aK = j83;
            if (strSubstring != null && str.length() > 64) {
                strSubstring = strSubstring.substring(0, 64);
            }
            this.f74993e = strSubstring;
            if (str2 == null || str2.length() <= 64) {
                this.f74994f = str2;
            } else {
                this.f74994f = str2.substring(0, 64);
            }
            if (str3 == null || str3.length() <= 64) {
                this.f74937K = str3;
            } else {
                this.f74937K = str3.substring(0, 64);
            }
            if (str4 == null || str4.length() <= 10) {
                this.f74956aD = str4;
            } else {
                this.f74956aD = str4.substring(0, 10);
            }
            if (str5 == null || str5.length() <= 10) {
                this.f74961aI = str5;
            } else {
                this.f74961aI = str5.substring(0, 10);
            }
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: j */
        public final String mo82336j() {
            return "media_stats";
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: b */
        public final C23828h mo82327b() {
            return f74926aL;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: c */
        public final int mo82329c() {
            if (this.f74839a == 0) {
                this.f74839a = C23827g.m82342a(this.f74990b) + 322 + C23827g.m82342a(this.f74991c) + C23827g.m82342a(this.f74992d) + C23827g.m82343a(this.f74993e) + C23827g.m82343a(this.f74994f) + C23827g.m82342a(this.f74995g) + C23827g.m82342a(this.f74996h) + C23827g.m82342a(this.f74997i) + C23827g.m82342a(this.f74998j) + C23827g.m82342a(this.f74999k) + C23827g.m82342a(this.f75000l) + C23827g.m82342a(this.f75001m) + C23827g.m82342a(this.f75002n) + C23827g.m82342a(this.f75003o) + C23827g.m82342a(this.f75004p) + C23827g.m82342a(this.f75005q) + C23827g.m82342a(this.f75006r) + C23827g.m82342a(this.f75007s) + C23827g.m82342a(this.f75008t) + C23827g.m82342a(this.f75009u) + C23827g.m82342a(this.f75010v) + C23827g.m82342a(this.f75011w) + C23827g.m82342a(this.f75012x) + C23827g.m82342a(this.f75013y) + C23827g.m82342a(this.f75014z) + C23827g.m82342a(this.f74927A) + C23827g.m82342a(this.f74928B) + C23827g.m82342a(this.f74929C) + C23827g.m82342a(this.f74930D) + C23827g.m82342a(this.f74931E) + C23827g.m82342a(this.f74932F) + C23827g.m82342a(this.f74933G) + C23827g.m82342a(this.f74934H) + C23827g.m82342a(this.f74935I) + C23827g.m82342a(this.f74936J) + C23827g.m82343a(this.f74937K) + C23827g.m82342a(this.f74938L) + C23827g.m82342a(this.f74939M) + C23827g.m82342a(this.f74940N) + C23827g.m82342a(this.f74941O) + C23827g.m82342a(this.f74942P) + C23827g.m82342a(this.f74943Q) + C23827g.m82342a(this.f74944R) + C23827g.m82342a(this.f74945S) + C23827g.m82342a(this.f74946T) + C23827g.m82342a(this.f74947U) + C23827g.m82342a(this.f74948V) + C23827g.m82342a(this.f74949W) + C23827g.m82342a(this.f74950X) + C23827g.m82342a(this.f74951Y) + C23827g.m82342a(this.f74952Z) + C23827g.m82342a(this.f74964aa) + C23827g.m82342a(this.f74965ab) + C23827g.m82342a(this.f74966ac) + C23827g.m82342a(this.f74967ad) + C23827g.m82342a(this.f74968ae) + C23827g.m82342a(this.f74969af) + C23827g.m82342a(this.f74970ag) + C23827g.m82342a(this.f74971ah) + C23827g.m82342a(this.f74972ai) + C23827g.m82342a(this.f74973aj) + C23827g.m82342a(this.f74974ak) + C23827g.m82342a(this.f74975al) + C23827g.m82342a(this.f74976am) + C23827g.m82342a(this.f74977an) + C23827g.m82342a(this.f74978ao) + C23827g.m82342a(this.f74979ap) + C23827g.m82342a(this.f74980aq) + C23827g.m82342a(this.f74981ar) + C23827g.m82342a(this.f74982as) + C23827g.m82342a(this.f74983at) + C23827g.m82342a(this.f74984au) + C23827g.m82342a(this.f74985av) + C23827g.m82342a(this.f74986aw) + C23827g.m82342a(this.f74987ax) + C23827g.m82342a(this.f74988ay) + C23827g.m82342a(this.f74989az) + C23827g.m82342a(this.f74953aA) + C23827g.m82342a(this.f74954aB) + C23827g.m82342a(this.f74955aC) + C23827g.m82343a(this.f74956aD) + C23827g.m82342a(this.f74957aE) + C23827g.m82342a(this.f74958aF) + C23827g.m82342a(this.f74959aG) + C23827g.m82342a(this.f74960aH) + C23827g.m82343a(this.f74961aI) + C23827g.m82342a(this.f74962aJ) + C23827g.m82342a(this.f74963aK);
            }
            return this.f74839a;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: e */
        public final Map<String, String> mo82331e() {
            HashMap map = new HashMap();
            map.put("_t3", String.valueOf(this.f74990b));
            map.put("_t3n", String.valueOf(this.f74991c));
            map.put("_blob", String.valueOf(this.f74992d));
            String str = this.f74993e;
            if (str == null) {
                str = "";
            }
            map.put("_ph", str);
            String str2 = this.f74994f;
            if (str2 == null) {
                str2 = "";
            }
            map.put("_src", str2);
            map.put("_nt", String.valueOf(this.f74995g));
            map.put("_errt", String.valueOf(this.f74996h));
            map.put("_errc", String.valueOf(this.f74997i));
            map.put("_erre", String.valueOf(this.f74998j));
            map.put("_ket", String.valueOf(this.f74999k));
            map.put("_kec", String.valueOf(this.f75000l));
            map.put("_kee", String.valueOf(this.f75001m));
            map.put("_cv", String.valueOf(this.f75002n));
            map.put("_tm", String.valueOf(this.f75003o));
            map.put("_td", String.valueOf(this.f75004p));
            map.put("_tdn", String.valueOf(this.f75005q));
            map.put("_pr", String.valueOf(this.f75006r));
            map.put("_dur", String.valueOf(this.f75007s));
            map.put("_pd", String.valueOf(this.f75008t));
            map.put("_sc", String.valueOf(this.f75009u));
            map.put("_st", String.valueOf(this.f75010v));
            map.put("_bc", String.valueOf(this.f75011w));
            map.put("_bt", String.valueOf(this.f75012x));
            map.put("_pt", String.valueOf(this.f75013y));
            map.put("_t0", String.valueOf(this.f75014z));
            map.put("_gcf", String.valueOf(this.f74927A));
            map.put("_bk", String.valueOf(this.f74928B));
            map.put("_ap", String.valueOf(this.f74929C));
            map.put("_mss", String.valueOf(this.f74930D));
            map.put("_ctr", String.valueOf(this.f74931E));
            map.put("_at", String.valueOf(this.f74932F));
            map.put("_mt", String.valueOf(this.f74933G));
            map.put("_aty", String.valueOf(this.f74934H));
            map.put("_lp", String.valueOf(this.f74935I));
            map.put("_fr", String.valueOf(this.f74936J));
            String str3 = this.f74937K;
            if (str3 == null) {
                str3 = "";
            }
            map.put("_ver", str3);
            map.put("_rhp", String.valueOf(this.f74938L));
            map.put("_ucf", String.valueOf(this.f74939M));
            map.put("_tp", String.valueOf(this.f74940N));
            map.put("_ts", String.valueOf(this.f74941O));
            map.put("_tpp", String.valueOf(this.f74942P));
            map.put("_tpp2", String.valueOf(this.f74943Q));
            map.put("_dl", String.valueOf(this.f74944R));
            map.put("_vm", String.valueOf(this.f74945S));
            map.put("_sf", String.valueOf(this.f74946T));
            map.put("_se", String.valueOf(this.f74947U));
            map.put("_af", String.valueOf(this.f74948V));
            map.put("_ef", String.valueOf(this.f74949W));
            map.put("_cf", String.valueOf(this.f74950X));
            map.put("_ef1", String.valueOf(this.f74951Y));
            map.put("_cf1", String.valueOf(this.f74952Z));
            map.put("_lw", String.valueOf(this.f74964aa));
            map.put("_lh", String.valueOf(this.f74965ab));
            map.put("_adt", String.valueOf(this.f74966ac));
            map.put("_adtd", String.valueOf(this.f74967ad));
            map.put("_rt", String.valueOf(this.f74968ae));
            map.put("_bc2", String.valueOf(this.f74969af));
            map.put("_bt2", String.valueOf(this.f74970ag));
            map.put("_upr", String.valueOf(this.f74971ah));
            map.put("_upt", String.valueOf(this.f74972ai));
            map.put("_csv", String.valueOf(this.f74973aj));
            map.put("_csv1", String.valueOf(this.f74974ak));
            map.put("_usm", String.valueOf(this.f74975al));
            map.put("_udmc", String.valueOf(this.f74976am));
            map.put("_pl", String.valueOf(this.f74977an));
            map.put("_wt", String.valueOf(this.f74978ao));
            map.put("_efc", String.valueOf(this.f74979ap));
            map.put("_efct", String.valueOf(this.f74980aq));
            map.put("_jsc", String.valueOf(this.f74981ar));
            map.put("_th", String.valueOf(this.f74982as));
            map.put("_ce", String.valueOf(this.f74983at));
            map.put("_hb", String.valueOf(this.f74984au));
            map.put("_hbr", String.valueOf(this.f74985av));
            map.put("_el", String.valueOf(this.f74986aw));
            map.put("_cl", String.valueOf(this.f74987ax));
            map.put("_ef3", String.valueOf(this.f74988ay));
            map.put("_cf3", String.valueOf(this.f74989az));
            map.put("_sd", String.valueOf(this.f74953aA));
            map.put("_sd2", String.valueOf(this.f74954aB));
            map.put("_ib", String.valueOf(this.f74955aC));
            String str4 = this.f74956aD;
            if (str4 == null) {
                str4 = "";
            }
            map.put("_bid", str4);
            map.put("_unca", String.valueOf(this.f74957aE));
            map.put("_jsf", String.valueOf(this.f74958aF));
            map.put("_cvc", String.valueOf(this.f74959aG));
            map.put("_nafr", String.valueOf(this.f74960aH));
            String str5 = this.f74961aI;
            map.put("_fd", str5 != null ? str5 : "");
            map.put("_mini", String.valueOf(this.f74962aJ));
            map.put("_fbm", String.valueOf(this.f74963aK));
            return map;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: k */
        public final void mo82337k() {
            this.f74990b = 0L;
            this.f74991c = 0L;
            this.f74992d = 0L;
            this.f74993e = null;
            this.f74994f = null;
            this.f74995g = 0L;
            this.f74996h = 0L;
            this.f74997i = 0L;
            this.f74998j = 0L;
            this.f74999k = 0L;
            this.f75000l = 0L;
            this.f75001m = 0L;
            this.f75002n = 0L;
            this.f75003o = 0L;
            this.f75004p = 0L;
            this.f75005q = 0L;
            this.f75006r = 0L;
            this.f75007s = 0L;
            this.f75008t = 0L;
            this.f75009u = 0L;
            this.f75010v = 0L;
            this.f75011w = 0L;
            this.f75012x = 0L;
            this.f75013y = 0L;
            this.f75014z = 0L;
            this.f74927A = 0L;
            this.f74928B = 0L;
            this.f74929C = 0L;
            this.f74930D = 0L;
            this.f74931E = 0L;
            this.f74932F = 0L;
            this.f74933G = 0L;
            this.f74934H = 0L;
            this.f74935I = 0L;
            this.f74936J = 0L;
            this.f74937K = null;
            this.f74938L = 0L;
            this.f74939M = 0L;
            this.f74940N = 0L;
            this.f74941O = 0L;
            this.f74942P = 0L;
            this.f74943Q = 0L;
            this.f74944R = 0L;
            this.f74945S = 0L;
            this.f74946T = 0L;
            this.f74947U = 0L;
            this.f74948V = 0L;
            this.f74949W = 0L;
            this.f74950X = 0L;
            this.f74951Y = 0L;
            this.f74952Z = 0L;
            this.f74964aa = 0L;
            this.f74965ab = 0L;
            this.f74966ac = 0L;
            this.f74967ad = 0L;
            this.f74968ae = 0L;
            this.f74969af = 0L;
            this.f74970ag = 0L;
            this.f74971ah = 0L;
            this.f74972ai = 0L;
            this.f74973aj = 0L;
            this.f74974ak = 0L;
            this.f74975al = 0L;
            this.f74976am = 0L;
            this.f74977an = 0L;
            this.f74978ao = 0L;
            this.f74979ap = 0L;
            this.f74980aq = 0L;
            this.f74981ar = 0L;
            this.f74982as = 0L;
            this.f74983at = 0L;
            this.f74984au = 0L;
            this.f74985av = 0L;
            this.f74986aw = 0L;
            this.f74987ax = 0L;
            this.f74988ay = 0L;
            this.f74989az = 0L;
            this.f74953aA = 0L;
            this.f74954aB = 0L;
            this.f74955aC = 0L;
            this.f74956aD = null;
            this.f74957aE = 0L;
            this.f74958aF = 0L;
            this.f74959aG = 0L;
            this.f74960aH = 0L;
            this.f74961aI = null;
            this.f74962aJ = 0L;
            this.f74963aK = 0L;
            this.f74839a = 0;
        }

        public final String toString() {
            return AbstractC23823c.m82325a("media_stats", mo82331e());
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC23823c mo82332f() {
            return new an(this.f74990b, this.f74991c, this.f74992d, this.f74993e, this.f74994f, this.f74995g, this.f74996h, this.f74997i, this.f74998j, this.f74999k, this.f75000l, this.f75001m, this.f75002n, this.f75003o, this.f75004p, this.f75005q, this.f75006r, this.f75007s, this.f75008t, this.f75009u, this.f75010v, this.f75011w, this.f75012x, this.f75013y, this.f75014z, this.f74927A, this.f74928B, this.f74929C, this.f74930D, this.f74931E, this.f74932F, this.f74933G, this.f74934H, this.f74935I, this.f74936J, this.f74937K, this.f74938L, this.f74939M, this.f74940N, this.f74941O, this.f74942P, this.f74943Q, this.f74944R, this.f74945S, this.f74946T, this.f74947U, this.f74948V, this.f74949W, this.f74950X, this.f74951Y, this.f74952Z, this.f74964aa, this.f74965ab, this.f74966ac, this.f74967ad, this.f74968ae, this.f74969af, this.f74970ag, this.f74971ah, this.f74972ai, this.f74973aj, this.f74974ak, this.f74975al, this.f74976am, this.f74977an, this.f74978ao, this.f74979ap, this.f74980aq, this.f74981ar, this.f74982as, this.f74983at, this.f74984au, this.f74985av, this.f74986aw, this.f74987ax, this.f74988ay, this.f74989az, this.f74953aA, this.f74954aB, this.f74955aC, this.f74956aD, this.f74957aE, this.f74958aF, this.f74959aG, this.f74960aH, this.f74961aI, this.f74962aJ, this.f74963aK);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$ao */
    /* JADX INFO: compiled from: U4Source */
    public static class ao implements AbstractC23823c.a {
        private ao() {
        }

        public /* synthetic */ ao(byte b) {
            this();
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c.a
        /* JADX INFO: renamed from: a */
        public final AbstractC23823c mo82339a(Map<String, String> map) {
            return new an(C23827g.m82344a(map, "t3"), C23827g.m82344a(map, "t3n"), C23827g.m82344a(map, "blob"), C23827g.m82345a(map, "ph", ""), C23827g.m82345a(map, "src", ""), C23827g.m82344a(map, "nt"), C23827g.m82344a(map, "errt"), C23827g.m82344a(map, "errc"), C23827g.m82344a(map, "erre"), C23827g.m82344a(map, "ket"), C23827g.m82344a(map, "kec"), C23827g.m82344a(map, "kee"), C23827g.m82344a(map, "cv"), C23827g.m82344a(map, "tm"), C23827g.m82344a(map, TimeDisplaySetting.TIME_DISPLAY), C23827g.m82344a(map, "tdn"), C23827g.m82344a(map, "pr"), C23827g.m82344a(map, "dur"), C23827g.m82344a(map, AdvanceSettingEx.PRIORITY_DISPLAY), C23827g.m82344a(map, "sc"), C23827g.m82344a(map, "st"), C23827g.m82344a(map, "bc"), C23827g.m82344a(map, "bt"), C23827g.m82344a(map, AdvertisementOption.PRIORITY_VALID_TIME), C23827g.m82344a(map, "t0"), C23827g.m82344a(map, "gcf"), C23827g.m82344a(map, "bk"), C23827g.m82344a(map, "ap"), C23827g.m82344a(map, "mss"), C23827g.m82344a(map, "ctr"), C23827g.m82344a(map, "at"), C23827g.m82344a(map, "mt"), C23827g.m82344a(map, "aty"), C23827g.m82344a(map, "lp"), C23827g.m82344a(map, "fr"), C23827g.m82345a(map, "ver", ""), C23827g.m82344a(map, "rhp"), C23827g.m82344a(map, "ucf"), C23827g.m82344a(map, "tp"), C23827g.m82344a(map, TimeDisplaySetting.TIME_DISPLAY_SETTING), C23827g.m82344a(map, "tpp"), C23827g.m82344a(map, "tpp2"), C23827g.m82344a(map, "dl"), C23827g.m82344a(map, "vm"), C23827g.m82344a(map, "sf"), C23827g.m82344a(map, "se"), C23827g.m82344a(map, "af"), C23827g.m82344a(map, "ef"), C23827g.m82344a(map, "cf"), C23827g.m82344a(map, "ef1"), C23827g.m82344a(map, "cf1"), C23827g.m82344a(map, "lw"), C23827g.m82344a(map, "lh"), C23827g.m82344a(map, "adt"), C23827g.m82344a(map, "adtd"), C23827g.m82344a(map, "rt"), C23827g.m82344a(map, "bc2"), C23827g.m82344a(map, "bt2"), C23827g.m82344a(map, "upr"), C23827g.m82344a(map, "upt"), C23827g.m82344a(map, "csv"), C23827g.m82344a(map, "csv1"), C23827g.m82344a(map, "usm"), C23827g.m82344a(map, "udmc"), C23827g.m82344a(map, "pl"), C23827g.m82344a(map, "wt"), C23827g.m82344a(map, "efc"), C23827g.m82344a(map, "efct"), C23827g.m82344a(map, "jsc"), C23827g.m82344a(map, "th"), C23827g.m82344a(map, "ce"), C23827g.m82344a(map, "hb"), C23827g.m82344a(map, "hbr"), C23827g.m82344a(map, C13009t.f54753n), C23827g.m82344a(map, "cl"), C23827g.m82344a(map, "ef3"), C23827g.m82344a(map, "cf3"), C23827g.m82344a(map, LiveConfigKey.STANDARD), C23827g.m82344a(map, "sd2"), C23827g.m82344a(map, "ib"), C23827g.m82345a(map, C4875g.f14994i, ""), C23827g.m82344a(map, "unca"), C23827g.m82344a(map, "jsf"), C23827g.m82344a(map, "cvc"), C23827g.m82344a(map, "nafr"), C23827g.m82345a(map, "fd", ""), C23827g.m82344a(map, "mini"), C23827g.m82344a(map, "fbm"));
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$bp */
    /* JADX INFO: compiled from: U4Source */
    public static class bp extends AbstractC23823c {

        /* JADX INFO: renamed from: m */
        private static final C23828h f75158m;

        /* JADX INFO: renamed from: b */
        public String f75159b;

        /* JADX INFO: renamed from: c */
        public long f75160c;

        /* JADX INFO: renamed from: d */
        public long f75161d;

        /* JADX INFO: renamed from: e */
        public long f75162e;

        /* JADX INFO: renamed from: f */
        public long f75163f;

        /* JADX INFO: renamed from: g */
        public long f75164g;

        /* JADX INFO: renamed from: h */
        public long f75165h;

        /* JADX INFO: renamed from: i */
        public long f75166i;

        /* JADX INFO: renamed from: j */
        public long f75167j;

        /* JADX INFO: renamed from: k */
        public long f75168k;

        /* JADX INFO: renamed from: l */
        public long f75169l;

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: d */
        public final int mo82330d() {
            return 34;
        }

        public /* synthetic */ bp(String str, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, byte b) {
            this(str, j, j2, j3, j4, j5, j6, j7, j8, j9, j10);
        }

        static {
            C23828h c23828h = new C23828h("webrtc_stats");
            f75158m = c23828h;
            StatsManager.m82298a(c23828h);
        }

        public bp() {
        }

        private bp(String str, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10) {
            this.f75160c = j;
            this.f75161d = j2;
            this.f75162e = j3;
            this.f75163f = j4;
            this.f75164g = j5;
            this.f75165h = j6;
            this.f75166i = j7;
            this.f75167j = j8;
            this.f75168k = j9;
            this.f75169l = j10;
            if (str == null || str.length() <= 64) {
                this.f75159b = str;
            } else {
                this.f75159b = str.substring(0, 64);
            }
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: j */
        public final String mo82336j() {
            return "webrtc_stats";
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: b */
        public final C23828h mo82327b() {
            return f75158m;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: c */
        public final int mo82329c() {
            if (this.f74839a == 0) {
                this.f74839a = C23827g.m82343a(this.f75159b) + 34 + C23827g.m82342a(this.f75160c) + C23827g.m82342a(this.f75161d) + C23827g.m82342a(this.f75162e) + C23827g.m82342a(this.f75163f) + C23827g.m82342a(this.f75164g) + C23827g.m82342a(this.f75165h) + C23827g.m82342a(this.f75166i) + C23827g.m82342a(this.f75167j) + C23827g.m82342a(this.f75168k) + C23827g.m82342a(this.f75169l);
            }
            return this.f74839a;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: e */
        public final Map<String, String> mo82331e() {
            HashMap map = new HashMap();
            String str = this.f75159b;
            if (str == null) {
                str = "";
            }
            map.put("_ph", str);
            map.put("_cv", String.valueOf(this.f75160c));
            map.put("_ca", String.valueOf(this.f75161d));
            map.put("_cmd", String.valueOf(this.f75162e));
            map.put("_d1", String.valueOf(this.f75163f));
            map.put("_d2", String.valueOf(this.f75164g));
            map.put("_d3", String.valueOf(this.f75165h));
            map.put("_d4", String.valueOf(this.f75166i));
            map.put("_d5", String.valueOf(this.f75167j));
            map.put("_cp", String.valueOf(this.f75168k));
            map.put("_cd", String.valueOf(this.f75169l));
            return map;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: k */
        public final void mo82337k() {
            this.f75159b = null;
            this.f75160c = 0L;
            this.f75161d = 0L;
            this.f75162e = 0L;
            this.f75163f = 0L;
            this.f75164g = 0L;
            this.f75165h = 0L;
            this.f75166i = 0L;
            this.f75167j = 0L;
            this.f75168k = 0L;
            this.f75169l = 0L;
            this.f74839a = 0;
        }

        public final String toString() {
            return AbstractC23823c.m82325a("webrtc_stats", mo82331e());
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC23823c mo82332f() {
            return new bp(this.f75159b, this.f75160c, this.f75161d, this.f75162e, this.f75163f, this.f75164g, this.f75165h, this.f75166i, this.f75167j, this.f75168k, this.f75169l);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$bq */
    /* JADX INFO: compiled from: U4Source */
    public static class bq implements AbstractC23823c.a {
        private bq() {
        }

        public /* synthetic */ bq(byte b) {
            this();
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c.a
        /* JADX INFO: renamed from: a */
        public final AbstractC23823c mo82339a(Map<String, String> map) {
            return new bp(C23827g.m82345a(map, "ph", ""), C23827g.m82344a(map, "cv"), C23827g.m82344a(map, "ca"), C23827g.m82344a(map, "cmd"), C23827g.m82344a(map, "d1"), C23827g.m82344a(map, "d2"), C23827g.m82344a(map, "d3"), C23827g.m82344a(map, "d4"), C23827g.m82344a(map, "d5"), C23827g.m82344a(map, C3719b.f5133m), C23827g.m82344a(map, "cd"), (byte) 0);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$ar */
    /* JADX INFO: compiled from: U4Source */
    public static class ar extends AbstractC23823c {

        /* JADX INFO: renamed from: d */
        static final /* synthetic */ boolean f75021d = true;

        /* JADX INFO: renamed from: e */
        private static final C23828h f75022e;

        /* JADX INFO: renamed from: b */
        public String f75023b;

        /* JADX INFO: renamed from: c */
        public long f75024c;

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: d */
        public final int mo82330d() {
            return 4;
        }

        public /* synthetic */ ar(String str, long j, byte b) {
            this(str, j);
        }

        static {
            C23828h c23828h = new C23828h("pinch_zoom");
            f75022e = c23828h;
            StatsManager.m82298a(c23828h);
        }

        public ar() {
        }

        private ar(String str, long j) {
            this.f75024c = j;
            if (str == null || str.length() <= 256) {
                this.f75023b = str;
            } else {
                this.f75023b = str.substring(0, 256);
            }
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: j */
        public final String mo82336j() {
            return "pinch_zoom";
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: b */
        public final C23828h mo82327b() {
            return f75022e;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: c */
        public final int mo82329c() {
            if (this.f74839a == 0) {
                this.f74839a = C23827g.m82343a(this.f75023b) + 4 + C23827g.m82342a(this.f75024c);
            }
            return this.f74839a;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: e */
        public final Map<String, String> mo82331e() {
            HashMap map = new HashMap();
            String str = this.f75023b;
            if (str == null) {
                str = "";
            }
            map.put("_u", str);
            map.put("_c", String.valueOf(this.f75024c));
            return map;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: k */
        public final void mo82337k() {
            this.f75023b = null;
            this.f75024c = 0L;
            this.f74839a = 0;
        }

        public final String toString() {
            return AbstractC23823c.m82325a("pinch_zoom", mo82331e());
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: a */
        public final boolean mo82326a(AbstractC23823c abstractC23823c) {
            if (!f75021d && !(abstractC23823c instanceof ar)) {
                throw new AssertionError();
            }
            ar arVar = (ar) abstractC23823c;
            String str = this.f75023b;
            return str != null && str.equals(arVar.f75023b);
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: b */
        public final void mo82328b(AbstractC23823c abstractC23823c) {
            if (!f75021d && !(abstractC23823c instanceof ar)) {
                throw new AssertionError();
            }
            this.f75024c += ((ar) abstractC23823c).f75024c;
            this.f74839a = 0;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC23823c mo82332f() {
            return new ar(this.f75023b, this.f75024c);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$as */
    /* JADX INFO: compiled from: U4Source */
    public static class as implements AbstractC23823c.a {
        private as() {
        }

        public /* synthetic */ as(byte b) {
            this();
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c.a
        /* JADX INFO: renamed from: a */
        public final AbstractC23823c mo82339a(Map<String, String> map) {
            return new ar(C23827g.m82345a(map, C13009t.f54748i, ""), C23827g.m82344a(map, "c"), (byte) 0);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$d */
    /* JADX INFO: compiled from: U4Source */
    public static class d extends AbstractC23823c {

        /* JADX INFO: renamed from: c */
        private static final C23828h f75177c;

        /* JADX INFO: renamed from: b */
        public String f75178b;

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: d */
        public final int mo82330d() {
            return 5;
        }

        public /* synthetic */ d(String str, byte b) {
            this(str);
        }

        static {
            C23828h c23828h = new C23828h("auto_fill");
            f75177c = c23828h;
            StatsManager.m82298a(c23828h);
        }

        public d() {
        }

        private d(String str) {
            if (str == null || str.length() <= 64) {
                this.f75178b = str;
            } else {
                this.f75178b = str.substring(0, 64);
            }
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: j */
        public final String mo82336j() {
            return "auto_fill";
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: b */
        public final C23828h mo82327b() {
            return f75177c;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: c */
        public final int mo82329c() {
            if (this.f74839a == 0) {
                this.f74839a = C23827g.m82343a(this.f75178b) + 5;
            }
            return this.f74839a;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: e */
        public final Map<String, String> mo82331e() {
            HashMap map = new HashMap();
            String str = this.f75178b;
            if (str == null) {
                str = "";
            }
            map.put("_host", str);
            return map;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: k */
        public final void mo82337k() {
            this.f75178b = null;
            this.f74839a = 0;
        }

        public final String toString() {
            return AbstractC23823c.m82325a("auto_fill", mo82331e());
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC23823c mo82332f() {
            return new d(this.f75178b);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$e */
    /* JADX INFO: compiled from: U4Source */
    public static class e implements AbstractC23823c.a {
        private e() {
        }

        public /* synthetic */ e(byte b) {
            this();
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c.a
        /* JADX INFO: renamed from: a */
        public final AbstractC23823c mo82339a(Map<String, String> map) {
            return new d(C23827g.m82345a(map, "host", ""), (byte) 0);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$ap */
    /* JADX INFO: compiled from: U4Source */
    public static class ap extends AbstractC23823c {

        /* JADX INFO: renamed from: g */
        private static final C23828h f75015g;

        /* JADX INFO: renamed from: b */
        public long f75016b;

        /* JADX INFO: renamed from: c */
        public long f75017c;

        /* JADX INFO: renamed from: d */
        public long f75018d;

        /* JADX INFO: renamed from: e */
        public long f75019e;

        /* JADX INFO: renamed from: f */
        public String f75020f;

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: d */
        public final int mo82330d() {
            return 10;
        }

        public /* synthetic */ ap(long j, long j2, long j3, long j4, String str, byte b) {
            this(j, j2, j3, j4, str);
        }

        static {
            C23828h c23828h = new C23828h("pass_fail");
            f75015g = c23828h;
            StatsManager.m82298a(c23828h);
        }

        public ap() {
        }

        private ap(long j, long j2, long j3, long j4, String str) {
            this.f75016b = j;
            this.f75017c = j2;
            this.f75018d = j3;
            this.f75019e = j4;
            if (str == null || str.length() <= 64) {
                this.f75020f = str;
            } else {
                this.f75020f = str.substring(0, 64);
            }
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: j */
        public final String mo82336j() {
            return "pass_fail";
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: b */
        public final C23828h mo82327b() {
            return f75015g;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: c */
        public final int mo82329c() {
            if (this.f74839a == 0) {
                this.f74839a = C23827g.m82342a(this.f75016b) + 10 + C23827g.m82342a(this.f75017c) + C23827g.m82342a(this.f75018d) + C23827g.m82342a(this.f75019e) + C23827g.m82343a(this.f75020f);
            }
            return this.f74839a;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: e */
        public final Map<String, String> mo82331e() {
            HashMap map = new HashMap();
            map.put("_r", String.valueOf(this.f75016b));
            map.put("_o", String.valueOf(this.f75017c));
            map.put("_s", String.valueOf(this.f75018d));
            map.put("_n", String.valueOf(this.f75019e));
            String str = this.f75020f;
            if (str == null) {
                str = "";
            }
            map.put("_m", str);
            return map;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: k */
        public final void mo82337k() {
            this.f75016b = 0L;
            this.f75017c = 0L;
            this.f75018d = 0L;
            this.f75019e = 0L;
            this.f75020f = null;
            this.f74839a = 0;
        }

        public final String toString() {
            return AbstractC23823c.m82325a("pass_fail", mo82331e());
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC23823c mo82332f() {
            return new ap(this.f75016b, this.f75017c, this.f75018d, this.f75019e, this.f75020f);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$aq */
    /* JADX INFO: compiled from: U4Source */
    public static class aq implements AbstractC23823c.a {
        private aq() {
        }

        public /* synthetic */ aq(byte b) {
            this();
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c.a
        /* JADX INFO: renamed from: a */
        public final AbstractC23823c mo82339a(Map<String, String> map) {
            return new ap(C23827g.m82344a(map, C13009t.f54750k), C23827g.m82344a(map, "o"), C23827g.m82344a(map, "s"), C23827g.m82344a(map, "n"), C23827g.m82345a(map, C13009t.f54752m, ""), (byte) 0);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$z */
    /* JADX INFO: compiled from: U4Source */
    public static class z extends AbstractC23823c {

        /* JADX INFO: renamed from: j */
        private static final C23828h f75283j;

        /* JADX INFO: renamed from: b */
        public String f75284b;

        /* JADX INFO: renamed from: c */
        public String f75285c;

        /* JADX INFO: renamed from: d */
        public String f75286d;

        /* JADX INFO: renamed from: e */
        public long f75287e;

        /* JADX INFO: renamed from: f */
        public long f75288f;

        /* JADX INFO: renamed from: g */
        public long f75289g;

        /* JADX INFO: renamed from: h */
        public long f75290h;

        /* JADX INFO: renamed from: i */
        public long f75291i;

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: d */
        public final int mo82330d() {
            return 16;
        }

        public /* synthetic */ z(String str, String str2, String str3, long j, long j2, long j3, long j4, long j5, byte b) {
            this(str, str2, str3, j, j2, j3, j4, j5);
        }

        static {
            C23828h c23828h = new C23828h("embed_req");
            f75283j = c23828h;
            StatsManager.m82298a(c23828h);
        }

        public z() {
        }

        private z(String str, String str2, String str3, long j, long j2, long j3, long j4, long j5) {
            this.f75287e = j;
            this.f75288f = j2;
            this.f75289g = j3;
            this.f75290h = j4;
            this.f75291i = j5;
            if (str != null && str.length() > 128) {
                str = str.substring(0, 128);
            }
            this.f75284b = str;
            if (str2 != null && str2.length() > 32) {
                str2 = str2.substring(0, 32);
            }
            this.f75285c = str2;
            if (str3 == null || str3.length() <= 32) {
                this.f75286d = str3;
            } else {
                this.f75286d = str3.substring(0, 32);
            }
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: j */
        public final String mo82336j() {
            return "embed_req";
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: b */
        public final C23828h mo82327b() {
            return f75283j;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: c */
        public final int mo82329c() {
            if (this.f74839a == 0) {
                this.f74839a = C23827g.m82343a(this.f75284b) + 16 + C23827g.m82343a(this.f75285c) + C23827g.m82343a(this.f75286d) + C23827g.m82342a(this.f75287e) + C23827g.m82342a(this.f75288f) + C23827g.m82342a(this.f75289g) + C23827g.m82342a(this.f75290h) + C23827g.m82342a(this.f75291i);
            }
            return this.f74839a;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: e */
        public final Map<String, String> mo82331e() {
            HashMap map = new HashMap();
            String str = this.f75284b;
            if (str == null) {
                str = "";
            }
            map.put("_h", str);
            String str2 = this.f75285c;
            if (str2 == null) {
                str2 = "";
            }
            map.put("_t", str2);
            String str3 = this.f75286d;
            map.put("_v", str3 != null ? str3 : "");
            map.put("_m", String.valueOf(this.f75287e));
            map.put("_c", String.valueOf(this.f75288f));
            map.put("_s", String.valueOf(this.f75289g));
            map.put("_w", String.valueOf(this.f75290h));
            map.put("_e", String.valueOf(this.f75291i));
            return map;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: k */
        public final void mo82337k() {
            this.f75284b = null;
            this.f75285c = null;
            this.f75286d = null;
            this.f75287e = 0L;
            this.f75288f = 0L;
            this.f75289g = 0L;
            this.f75290h = 0L;
            this.f75291i = 0L;
            this.f74839a = 0;
        }

        public final String toString() {
            return AbstractC23823c.m82325a("embed_req", mo82331e());
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC23823c mo82332f() {
            return new z(this.f75284b, this.f75285c, this.f75286d, this.f75287e, this.f75288f, this.f75289g, this.f75290h, this.f75291i);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$aa */
    /* JADX INFO: compiled from: U4Source */
    public static class aa implements AbstractC23823c.a {
        private aa() {
        }

        public /* synthetic */ aa(byte b) {
            this();
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c.a
        /* JADX INFO: renamed from: a */
        public final AbstractC23823c mo82339a(Map<String, String> map) {
            return new z(C23827g.m82345a(map, IAdInterListener.AdReqParam.HEIGHT, ""), C23827g.m82345a(map, "t", ""), C23827g.m82345a(map, "v", ""), C23827g.m82344a(map, C13009t.f54752m), C23827g.m82344a(map, "c"), C23827g.m82344a(map, "s"), C23827g.m82344a(map, "w"), C23827g.m82344a(map, C4541e.f11120a), (byte) 0);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$p */
    /* JADX INFO: compiled from: U4Source */
    public static class p extends AbstractC23823c {

        /* JADX INFO: renamed from: j */
        private static final C23828h f75244j;

        /* JADX INFO: renamed from: b */
        public long f75245b;

        /* JADX INFO: renamed from: c */
        public long f75246c;

        /* JADX INFO: renamed from: d */
        public long f75247d;

        /* JADX INFO: renamed from: e */
        public long f75248e;

        /* JADX INFO: renamed from: f */
        public long f75249f;

        /* JADX INFO: renamed from: g */
        public long f75250g;

        /* JADX INFO: renamed from: h */
        public long f75251h;

        /* JADX INFO: renamed from: i */
        public String f75252i;

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: d */
        public final int mo82330d() {
            return 26;
        }

        public /* synthetic */ p(long j, long j2, long j3, long j4, long j5, long j6, long j7, String str, byte b) {
            this(j, j2, j3, j4, j5, j6, j7, str);
        }

        static {
            C23828h c23828h = new C23828h("capture_stat");
            f75244j = c23828h;
            StatsManager.m82298a(c23828h);
        }

        public p() {
        }

        private p(long j, long j2, long j3, long j4, long j5, long j6, long j7, String str) {
            this.f75245b = j;
            this.f75246c = j2;
            this.f75247d = j3;
            this.f75248e = j4;
            this.f75249f = j5;
            this.f75250g = j6;
            this.f75251h = j7;
            if (str == null || str.length() <= 64) {
                this.f75252i = str;
            } else {
                this.f75252i = str.substring(0, 64);
            }
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: j */
        public final String mo82336j() {
            return "capture_stat";
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: b */
        public final C23828h mo82327b() {
            return f75244j;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: c */
        public final int mo82329c() {
            if (this.f74839a == 0) {
                this.f74839a = C23827g.m82342a(this.f75245b) + 26 + C23827g.m82342a(this.f75246c) + C23827g.m82342a(this.f75247d) + C23827g.m82342a(this.f75248e) + C23827g.m82342a(this.f75249f) + C23827g.m82342a(this.f75250g) + C23827g.m82342a(this.f75251h) + C23827g.m82343a(this.f75252i);
            }
            return this.f74839a;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: e */
        public final Map<String, String> mo82331e() {
            HashMap map = new HashMap();
            map.put("_fs", String.valueOf(this.f75245b));
            map.put("_pdf", String.valueOf(this.f75246c));
            map.put("_dom", String.valueOf(this.f75247d));
            map.put("_bf", String.valueOf(this.f75248e));
            map.put("_st", String.valueOf(this.f75249f));
            map.put("_ct", String.valueOf(this.f75250g));
            map.put("_dl", String.valueOf(this.f75251h));
            String str = this.f75252i;
            if (str == null) {
                str = "";
            }
            map.put("_ph", str);
            return map;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: k */
        public final void mo82337k() {
            this.f75245b = 0L;
            this.f75246c = 0L;
            this.f75247d = 0L;
            this.f75248e = 0L;
            this.f75249f = 0L;
            this.f75250g = 0L;
            this.f75251h = 0L;
            this.f75252i = null;
            this.f74839a = 0;
        }

        public final String toString() {
            return AbstractC23823c.m82325a("capture_stat", mo82331e());
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC23823c mo82332f() {
            return new p(this.f75245b, this.f75246c, this.f75247d, this.f75248e, this.f75249f, this.f75250g, this.f75251h, this.f75252i);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$q */
    /* JADX INFO: compiled from: U4Source */
    public static class q implements AbstractC23823c.a {
        private q() {
        }

        public /* synthetic */ q(byte b) {
            this();
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c.a
        /* JADX INFO: renamed from: a */
        public final AbstractC23823c mo82339a(Map<String, String> map) {
            return new p(C23827g.m82344a(map, "fs"), C23827g.m82344a(map, C4492b.f10576b), C23827g.m82344a(map, WXDomModule.NAME), C23827g.m82344a(map, "bf"), C23827g.m82344a(map, "st"), C23827g.m82344a(map, "ct"), C23827g.m82344a(map, "dl"), C23827g.m82345a(map, "ph", ""), (byte) 0);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$t */
    /* JADX INFO: compiled from: U4Source */
    public static class t extends AbstractC23823c {

        /* JADX INFO: renamed from: s */
        private static final C23828h f75256s;

        /* JADX INFO: renamed from: b */
        public String f75257b;

        /* JADX INFO: renamed from: c */
        public String f75258c;

        /* JADX INFO: renamed from: d */
        public long f75259d;

        /* JADX INFO: renamed from: e */
        public long f75260e;

        /* JADX INFO: renamed from: f */
        public long f75261f;

        /* JADX INFO: renamed from: g */
        public long f75262g;

        /* JADX INFO: renamed from: h */
        public long f75263h;

        /* JADX INFO: renamed from: i */
        public long f75264i;

        /* JADX INFO: renamed from: j */
        public long f75265j;

        /* JADX INFO: renamed from: k */
        public String f75266k;

        /* JADX INFO: renamed from: l */
        public String f75267l;

        /* JADX INFO: renamed from: m */
        public String f75268m;

        /* JADX INFO: renamed from: n */
        public String f75269n;

        /* JADX INFO: renamed from: o */
        public long f75270o;

        /* JADX INFO: renamed from: p */
        public String f75271p;

        /* JADX INFO: renamed from: q */
        public String f75272q;

        /* JADX INFO: renamed from: r */
        public String f75273r;

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: d */
        public final int mo82330d() {
            return 54;
        }

        public /* synthetic */ t(String str, String str2, long j, long j2, long j3, long j4, long j5, long j6, long j7, String str3, String str4, String str5, String str6, long j8, String str7, String str8, String str9, byte b) {
            this(str, str2, j, j2, j3, j4, j5, j6, j7, str3, str4, str5, str6, j8, str7, str8, str9);
        }

        static {
            C23828h c23828h = new C23828h("core_errpage");
            f75256s = c23828h;
            StatsManager.m82298a(c23828h);
        }

        public t() {
        }

        private t(String str, String str2, long j, long j2, long j3, long j4, long j5, long j6, long j7, String str3, String str4, String str5, String str6, long j8, String str7, String str8, String str9) {
            String strSubstring = str;
            String strSubstring2 = str2;
            this.f75259d = j;
            this.f75260e = j2;
            this.f75261f = j3;
            this.f75262g = j4;
            this.f75263h = j5;
            this.f75264i = j6;
            this.f75265j = j7;
            this.f75270o = j8;
            if (strSubstring != null && str.length() > 128) {
                strSubstring = str.substring(0, 128);
            }
            this.f75257b = strSubstring;
            if (strSubstring2 != null && str2.length() > 64) {
                strSubstring2 = str2.substring(0, 64);
            }
            this.f75258c = strSubstring2;
            if (str3 == null || str3.length() <= 64) {
                this.f75266k = str3;
            } else {
                this.f75266k = str3.substring(0, 64);
            }
            if (str4 == null || str4.length() <= 64) {
                this.f75267l = str4;
            } else {
                this.f75267l = str4.substring(0, 64);
            }
            if (str5 == null || str5.length() <= 64) {
                this.f75268m = str5;
            } else {
                this.f75268m = str5.substring(0, 64);
            }
            if (str6 == null || str6.length() <= 64) {
                this.f75269n = str6;
            } else {
                this.f75269n = str6.substring(0, 64);
            }
            if (str7 == null || str7.length() <= 64) {
                this.f75271p = str7;
            } else {
                this.f75271p = str7.substring(0, 64);
            }
            if (str8 == null || str8.length() <= 64) {
                this.f75272q = str8;
            } else {
                this.f75272q = str8.substring(0, 64);
            }
            if (str9 == null || str9.length() <= 64) {
                this.f75273r = str9;
            } else {
                this.f75273r = str9.substring(0, 64);
            }
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: j */
        public final String mo82336j() {
            return "core_errpage";
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: b */
        public final C23828h mo82327b() {
            return f75256s;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: c */
        public final int mo82329c() {
            if (this.f74839a == 0) {
                this.f74839a = C23827g.m82343a(this.f75257b) + 54 + C23827g.m82343a(this.f75258c) + C23827g.m82342a(this.f75259d) + C23827g.m82342a(this.f75260e) + C23827g.m82342a(this.f75261f) + C23827g.m82342a(this.f75262g) + C23827g.m82342a(this.f75263h) + C23827g.m82342a(this.f75264i) + C23827g.m82342a(this.f75265j) + C23827g.m82343a(this.f75266k) + C23827g.m82343a(this.f75267l) + C23827g.m82343a(this.f75268m) + C23827g.m82343a(this.f75269n) + C23827g.m82342a(this.f75270o) + C23827g.m82343a(this.f75271p) + C23827g.m82343a(this.f75272q) + C23827g.m82343a(this.f75273r);
            }
            return this.f74839a;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: e */
        public final Map<String, String> mo82331e() {
            HashMap map = new HashMap();
            String str = this.f75257b;
            if (str == null) {
                str = "";
            }
            map.put("_ht", str);
            String str2 = this.f75258c;
            if (str2 == null) {
                str2 = "";
            }
            map.put("_ad", str2);
            map.put("_rt", String.valueOf(this.f75259d));
            map.put("_ec", String.valueOf(this.f75260e));
            map.put("_oe", String.valueOf(this.f75261f));
            map.put("_nc", String.valueOf(this.f75262g));
            map.put("_nt", String.valueOf(this.f75263h));
            map.put("_rc", String.valueOf(this.f75264i));
            map.put("_fp", String.valueOf(this.f75265j));
            String str3 = this.f75266k;
            if (str3 == null) {
                str3 = "";
            }
            map.put("_nhi", str3);
            String str4 = this.f75267l;
            if (str4 == null) {
                str4 = "";
            }
            map.put("_nht", str4);
            String str5 = this.f75268m;
            if (str5 == null) {
                str5 = "";
            }
            map.put("_nhe", str5);
            String str6 = this.f75269n;
            if (str6 == null) {
                str6 = "";
            }
            map.put("_fm", str6);
            map.put("_mc", String.valueOf(this.f75270o));
            String str7 = this.f75271p;
            if (str7 == null) {
                str7 = "";
            }
            map.put("_mr", str7);
            String str8 = this.f75272q;
            if (str8 == null) {
                str8 = "";
            }
            map.put("_mf", str8);
            String str9 = this.f75273r;
            map.put("_ma", str9 != null ? str9 : "");
            return map;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: k */
        public final void mo82337k() {
            this.f75257b = null;
            this.f75258c = null;
            this.f75259d = 0L;
            this.f75260e = 0L;
            this.f75261f = 0L;
            this.f75262g = 0L;
            this.f75263h = 0L;
            this.f75264i = 0L;
            this.f75265j = 0L;
            this.f75266k = null;
            this.f75267l = null;
            this.f75268m = null;
            this.f75269n = null;
            this.f75270o = 0L;
            this.f75271p = null;
            this.f75272q = null;
            this.f75273r = null;
            this.f74839a = 0;
        }

        public final String toString() {
            return AbstractC23823c.m82325a("core_errpage", mo82331e());
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC23823c mo82332f() {
            return new t(this.f75257b, this.f75258c, this.f75259d, this.f75260e, this.f75261f, this.f75262g, this.f75263h, this.f75264i, this.f75265j, this.f75266k, this.f75267l, this.f75268m, this.f75269n, this.f75270o, this.f75271p, this.f75272q, this.f75273r);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$u */
    /* JADX INFO: compiled from: U4Source */
    public static class u implements AbstractC23823c.a {
        private u() {
        }

        public /* synthetic */ u(byte b) {
            this();
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c.a
        /* JADX INFO: renamed from: a */
        public final AbstractC23823c mo82339a(Map<String, String> map) {
            return new t(C23827g.m82345a(map, "ht", ""), C23827g.m82345a(map, "ad", ""), C23827g.m82344a(map, "rt"), C23827g.m82344a(map, "ec"), C23827g.m82344a(map, "oe"), C23827g.m82344a(map, "nc"), C23827g.m82344a(map, "nt"), C23827g.m82344a(map, "rc"), C23827g.m82344a(map, "fp"), C23827g.m82345a(map, "nhi", ""), C23827g.m82345a(map, "nht", ""), C23827g.m82345a(map, "nhe", ""), C23827g.m82345a(map, "fm", ""), C23827g.m82344a(map, "mc"), C23827g.m82345a(map, "mr", ""), C23827g.m82345a(map, "mf", ""), C23827g.m82345a(map, "ma", ""), (byte) 0);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$ab */
    /* JADX INFO: compiled from: U4Source */
    public static class ab extends AbstractC23823c {

        /* JADX INFO: renamed from: g */
        private static final C23828h f74883g;

        /* JADX INFO: renamed from: b */
        public long f74884b;

        /* JADX INFO: renamed from: c */
        public String f74885c;

        /* JADX INFO: renamed from: d */
        public String f74886d;

        /* JADX INFO: renamed from: e */
        public String f74887e;

        /* JADX INFO: renamed from: f */
        public String f74888f;

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: d */
        public final int mo82330d() {
            return 21;
        }

        public /* synthetic */ ab(long j, String str, String str2, String str3, String str4, byte b) {
            this(j, str, str2, str3, str4);
        }

        static {
            C23828h c23828h = new C23828h("ext_img");
            f74883g = c23828h;
            StatsManager.m82298a(c23828h);
        }

        public ab() {
        }

        private ab(long j, String str, String str2, String str3, String str4) {
            this.f74884b = j;
            if (str != null && str.length() > 64) {
                str = str.substring(0, 64);
            }
            this.f74885c = str;
            if (str2 == null || str2.length() <= 64) {
                this.f74886d = str2;
            } else {
                this.f74886d = str2.substring(0, 64);
            }
            if (str3 == null || str3.length() <= 64) {
                this.f74887e = str3;
            } else {
                this.f74887e = str3.substring(0, 64);
            }
            if (str4 == null || str4.length() <= 64) {
                this.f74888f = str4;
            } else {
                this.f74888f = str4.substring(0, 64);
            }
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: j */
        public final String mo82336j() {
            return "ext_img";
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: b */
        public final C23828h mo82327b() {
            return f74883g;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: c */
        public final int mo82329c() {
            if (this.f74839a == 0) {
                this.f74839a = C23827g.m82342a(this.f74884b) + 21 + C23827g.m82343a(this.f74885c) + C23827g.m82343a(this.f74886d) + C23827g.m82343a(this.f74887e) + C23827g.m82343a(this.f74888f);
            }
            return this.f74839a;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: e */
        public final Map<String, String> mo82331e() {
            HashMap map = new HashMap();
            map.put("_ret", String.valueOf(this.f74884b));
            String str = this.f74885c;
            if (str == null) {
                str = "";
            }
            map.put("_ver", str);
            String str2 = this.f74886d;
            if (str2 == null) {
                str2 = "";
            }
            map.put("_fmt", str2);
            String str3 = this.f74887e;
            if (str3 == null) {
                str3 = "";
            }
            map.put("_ext", str3);
            String str4 = this.f74888f;
            map.put("_mime", str4 != null ? str4 : "");
            return map;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: k */
        public final void mo82337k() {
            this.f74884b = 0L;
            this.f74885c = null;
            this.f74886d = null;
            this.f74887e = null;
            this.f74888f = null;
            this.f74839a = 0;
        }

        public final String toString() {
            return AbstractC23823c.m82325a("ext_img", mo82331e());
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC23823c mo82332f() {
            return new ab(this.f74884b, this.f74885c, this.f74886d, this.f74887e, this.f74888f);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$ac */
    /* JADX INFO: compiled from: U4Source */
    public static class ac implements AbstractC23823c.a {
        private ac() {
        }

        public /* synthetic */ ac(byte b) {
            this();
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c.a
        /* JADX INFO: renamed from: a */
        public final AbstractC23823c mo82339a(Map<String, String> map) {
            return new ab(C23827g.m82344a(map, "ret"), C23827g.m82345a(map, "ver", ""), C23827g.m82345a(map, "fmt", ""), C23827g.m82345a(map, "ext", ""), C23827g.m82345a(map, DatabaseSourceInfoStorage.COLUMN_MIME, ""), (byte) 0);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$bj */
    /* JADX INFO: compiled from: U4Source */
    public static class bj extends AbstractC23823c {

        /* JADX INFO: renamed from: c */
        private static final C23828h f75133c;

        /* JADX INFO: renamed from: b */
        public String f75134b;

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: d */
        public final int mo82330d() {
            return 5;
        }

        public /* synthetic */ bj(String str, byte b) {
            this(str);
        }

        static {
            C23828h c23828h = new C23828h("u4cpns");
            f75133c = c23828h;
            StatsManager.m82298a(c23828h);
        }

        public bj() {
        }

        private bj(String str) {
            if (str == null || str.length() <= 354) {
                this.f75134b = str;
            } else {
                this.f75134b = str.substring(0, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_ENABLE_CERT_VERIFY);
            }
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: j */
        public final String mo82336j() {
            return "u4cpns";
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: b */
        public final C23828h mo82327b() {
            return f75133c;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: c */
        public final int mo82329c() {
            if (this.f74839a == 0) {
                this.f74839a = C23827g.m82343a(this.f75134b) + 5;
            }
            return this.f74839a;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: e */
        public final Map<String, String> mo82331e() {
            HashMap map = new HashMap();
            String str = this.f75134b;
            if (str == null) {
                str = "";
            }
            map.put("_cpns", str);
            return map;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: k */
        public final void mo82337k() {
            this.f75134b = null;
            this.f74839a = 0;
        }

        public final String toString() {
            return AbstractC23823c.m82325a("u4cpns", mo82331e());
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC23823c mo82332f() {
            return new bj(this.f75134b);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$bk */
    /* JADX INFO: compiled from: U4Source */
    public static class bk implements AbstractC23823c.a {
        private bk() {
        }

        public /* synthetic */ bk(byte b) {
            this();
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c.a
        /* JADX INFO: renamed from: a */
        public final AbstractC23823c mo82339a(Map<String, String> map) {
            return new bj(C23827g.m82345a(map, "cpns", ""), (byte) 0);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$ad */
    /* JADX INFO: compiled from: U4Source */
    public static class ad extends AbstractC23823c {

        /* JADX INFO: renamed from: e */
        private static final C23828h f74889e;

        /* JADX INFO: renamed from: b */
        public String f74890b;

        /* JADX INFO: renamed from: c */
        public String f74891c;

        /* JADX INFO: renamed from: d */
        public String f74892d;

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: d */
        public final int mo82330d() {
            return 6;
        }

        public /* synthetic */ ad(String str, String str2, String str3, byte b) {
            this(str, str2, str3);
        }

        static {
            C23828h c23828h = new C23828h("fea_s");
            f74889e = c23828h;
            StatsManager.m82298a(c23828h);
        }

        public ad() {
        }

        private ad(String str, String str2, String str3) {
            if (str != null && str.length() > 128) {
                str = str.substring(0, 128);
            }
            this.f74890b = str;
            if (str2 == null || str2.length() <= 1024) {
                this.f74891c = str2;
            } else {
                this.f74891c = str2.substring(0, 1024);
            }
            if (str3 == null || str3.length() <= 4096) {
                this.f74892d = str3;
            } else {
                this.f74892d = str3.substring(0, 4096);
            }
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: j */
        public final String mo82336j() {
            return "fea_s";
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: b */
        public final C23828h mo82327b() {
            return f74889e;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: c */
        public final int mo82329c() {
            if (this.f74839a == 0) {
                this.f74839a = C23827g.m82343a(this.f74890b) + 6 + C23827g.m82343a(this.f74891c) + C23827g.m82343a(this.f74892d);
            }
            return this.f74839a;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: e */
        public final Map<String, String> mo82331e() {
            HashMap map = new HashMap();
            String str = this.f74890b;
            if (str == null) {
                str = "";
            }
            map.put("_h", str);
            String str2 = this.f74891c;
            if (str2 == null) {
                str2 = "";
            }
            map.put("_u", str2);
            String str3 = this.f74892d;
            map.put("_r", str3 != null ? str3 : "");
            return map;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: k */
        public final void mo82337k() {
            this.f74890b = null;
            this.f74891c = null;
            this.f74892d = null;
            this.f74839a = 0;
        }

        public final String toString() {
            return AbstractC23823c.m82325a("fea_s", mo82331e());
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC23823c mo82332f() {
            return new ad(this.f74890b, this.f74891c, this.f74892d);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$ae */
    /* JADX INFO: compiled from: U4Source */
    public static class ae implements AbstractC23823c.a {
        private ae() {
        }

        public /* synthetic */ ae(byte b) {
            this();
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c.a
        /* JADX INFO: renamed from: a */
        public final AbstractC23823c mo82339a(Map<String, String> map) {
            return new ad(C23827g.m82345a(map, IAdInterListener.AdReqParam.HEIGHT, ""), C23827g.m82345a(map, C13009t.f54748i, ""), C23827g.m82345a(map, C13009t.f54750k, ""), (byte) 0);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$x */
    /* JADX INFO: compiled from: U4Source */
    public static class x extends AbstractC23823c {

        /* JADX INFO: renamed from: e */
        private static final C23828h f75279e;

        /* JADX INFO: renamed from: b */
        public String f75280b;

        /* JADX INFO: renamed from: c */
        public String f75281c;

        /* JADX INFO: renamed from: d */
        public String f75282d;

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: d */
        public final int mo82330d() {
            return 6;
        }

        public /* synthetic */ x(String str, String str2, String str3, byte b) {
            this(str, str2, str3);
        }

        static {
            C23828h c23828h = new C23828h("css_s");
            f75279e = c23828h;
            StatsManager.m82298a(c23828h);
        }

        public x() {
        }

        private x(String str, String str2, String str3) {
            if (str != null && str.length() > 128) {
                str = str.substring(0, 128);
            }
            this.f75280b = str;
            if (str2 == null || str2.length() <= 1024) {
                this.f75281c = str2;
            } else {
                this.f75281c = str2.substring(0, 1024);
            }
            if (str3 == null || str3.length() <= 4096) {
                this.f75282d = str3;
            } else {
                this.f75282d = str3.substring(0, 4096);
            }
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: j */
        public final String mo82336j() {
            return "css_s";
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: b */
        public final C23828h mo82327b() {
            return f75279e;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: c */
        public final int mo82329c() {
            if (this.f74839a == 0) {
                this.f74839a = C23827g.m82343a(this.f75280b) + 6 + C23827g.m82343a(this.f75281c) + C23827g.m82343a(this.f75282d);
            }
            return this.f74839a;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: e */
        public final Map<String, String> mo82331e() {
            HashMap map = new HashMap();
            String str = this.f75280b;
            if (str == null) {
                str = "";
            }
            map.put("_h", str);
            String str2 = this.f75281c;
            if (str2 == null) {
                str2 = "";
            }
            map.put("_u", str2);
            String str3 = this.f75282d;
            map.put("_r", str3 != null ? str3 : "");
            return map;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: k */
        public final void mo82337k() {
            this.f75280b = null;
            this.f75281c = null;
            this.f75282d = null;
            this.f74839a = 0;
        }

        public final String toString() {
            return AbstractC23823c.m82325a("css_s", mo82331e());
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC23823c mo82332f() {
            return new x(this.f75280b, this.f75281c, this.f75282d);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$y */
    /* JADX INFO: compiled from: U4Source */
    public static class y implements AbstractC23823c.a {
        private y() {
        }

        public /* synthetic */ y(byte b) {
            this();
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c.a
        /* JADX INFO: renamed from: a */
        public final AbstractC23823c mo82339a(Map<String, String> map) {
            return new x(C23827g.m82345a(map, IAdInterListener.AdReqParam.HEIGHT, ""), C23827g.m82345a(map, C13009t.f54748i, ""), C23827g.m82345a(map, C13009t.f54750k, ""), (byte) 0);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$bl */
    /* JADX INFO: compiled from: U4Source */
    public static class bl extends AbstractC23823c {

        /* JADX INFO: renamed from: f */
        private static final C23828h f75135f;

        /* JADX INFO: renamed from: b */
        public String f75136b;

        /* JADX INFO: renamed from: c */
        public String f75137c;

        /* JADX INFO: renamed from: d */
        public String f75138d;

        /* JADX INFO: renamed from: e */
        public String f75139e;

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: d */
        public final int mo82330d() {
            return 8;
        }

        public /* synthetic */ bl(String str, String str2, String str3, String str4, byte b) {
            this(str, str2, str3, str4);
        }

        static {
            C23828h c23828h = new C23828h("und_s");
            f75135f = c23828h;
            StatsManager.m82298a(c23828h);
        }

        public bl() {
        }

        private bl(String str, String str2, String str3, String str4) {
            if (str != null && str.length() > 128) {
                str = str.substring(0, 128);
            }
            this.f75136b = str;
            if (str2 == null || str2.length() <= 1024) {
                this.f75137c = str2;
            } else {
                this.f75137c = str2.substring(0, 1024);
            }
            if (str3 == null || str3.length() <= 4096) {
                this.f75138d = str3;
            } else {
                this.f75138d = str3.substring(0, 4096);
            }
            if (str4 == null || str4.length() <= 4096) {
                this.f75139e = str4;
            } else {
                this.f75139e = str4.substring(0, 4096);
            }
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: j */
        public final String mo82336j() {
            return "und_s";
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: b */
        public final C23828h mo82327b() {
            return f75135f;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: c */
        public final int mo82329c() {
            if (this.f74839a == 0) {
                this.f74839a = C23827g.m82343a(this.f75136b) + 8 + C23827g.m82343a(this.f75137c) + C23827g.m82343a(this.f75138d) + C23827g.m82343a(this.f75139e);
            }
            return this.f74839a;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: e */
        public final Map<String, String> mo82331e() {
            HashMap map = new HashMap();
            String str = this.f75136b;
            if (str == null) {
                str = "";
            }
            map.put("_h", str);
            String str2 = this.f75137c;
            if (str2 == null) {
                str2 = "";
            }
            map.put("_u", str2);
            String str3 = this.f75138d;
            if (str3 == null) {
                str3 = "";
            }
            map.put("_r", str3);
            String str4 = this.f75139e;
            map.put("_e", str4 != null ? str4 : "");
            return map;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: k */
        public final void mo82337k() {
            this.f75136b = null;
            this.f75137c = null;
            this.f75138d = null;
            this.f75139e = null;
            this.f74839a = 0;
        }

        public final String toString() {
            return AbstractC23823c.m82325a("und_s", mo82331e());
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC23823c mo82332f() {
            return new bl(this.f75136b, this.f75137c, this.f75138d, this.f75139e);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$bm */
    /* JADX INFO: compiled from: U4Source */
    public static class bm implements AbstractC23823c.a {
        private bm() {
        }

        public /* synthetic */ bm(byte b) {
            this();
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c.a
        /* JADX INFO: renamed from: a */
        public final AbstractC23823c mo82339a(Map<String, String> map) {
            return new bl(C23827g.m82345a(map, IAdInterListener.AdReqParam.HEIGHT, ""), C23827g.m82345a(map, C13009t.f54748i, ""), C23827g.m82345a(map, C13009t.f54750k, ""), C23827g.m82345a(map, C4541e.f11120a, ""), (byte) 0);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$r */
    /* JADX INFO: compiled from: U4Source */
    public static class r extends AbstractC23823c {

        /* JADX INFO: renamed from: d */
        private static final C23828h f75253d;

        /* JADX INFO: renamed from: b */
        public String f75254b;

        /* JADX INFO: renamed from: c */
        public String f75255c;

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: d */
        public final int mo82330d() {
            return 4;
        }

        public /* synthetic */ r(String str, String str2, byte b) {
            this(str, str2);
        }

        static {
            C23828h c23828h = new C23828h("con_s");
            f75253d = c23828h;
            StatsManager.m82298a(c23828h);
        }

        public r() {
        }

        private r(String str, String str2) {
            if (str != null && str.length() > 1024) {
                str = str.substring(0, 1024);
            }
            this.f75254b = str;
            if (str2 == null || str2.length() <= 4096) {
                this.f75255c = str2;
            } else {
                this.f75255c = str2.substring(0, 4096);
            }
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: j */
        public final String mo82336j() {
            return "con_s";
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: b */
        public final C23828h mo82327b() {
            return f75253d;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: c */
        public final int mo82329c() {
            if (this.f74839a == 0) {
                this.f74839a = C23827g.m82343a(this.f75254b) + 4 + C23827g.m82343a(this.f75255c);
            }
            return this.f74839a;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: e */
        public final Map<String, String> mo82331e() {
            HashMap map = new HashMap();
            String str = this.f75254b;
            if (str == null) {
                str = "";
            }
            map.put("_u", str);
            String str2 = this.f75255c;
            map.put("_c", str2 != null ? str2 : "");
            return map;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: k */
        public final void mo82337k() {
            this.f75254b = null;
            this.f75255c = null;
            this.f74839a = 0;
        }

        public final String toString() {
            return AbstractC23823c.m82325a("con_s", mo82331e());
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC23823c mo82332f() {
            return new r(this.f75254b, this.f75255c);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$s */
    /* JADX INFO: compiled from: U4Source */
    public static class s implements AbstractC23823c.a {
        private s() {
        }

        public /* synthetic */ s(byte b) {
            this();
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c.a
        /* JADX INFO: renamed from: a */
        public final AbstractC23823c mo82339a(Map<String, String> map) {
            return new r(C23827g.m82345a(map, C13009t.f54748i, ""), C23827g.m82345a(map, "c", ""), (byte) 0);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$h */
    /* JADX INFO: compiled from: U4Source */
    public static class h extends AbstractC23823c {

        /* JADX INFO: renamed from: e */
        private static final C23828h f75197e;

        /* JADX INFO: renamed from: b */
        public long f75198b;

        /* JADX INFO: renamed from: c */
        public long f75199c;

        /* JADX INFO: renamed from: d */
        public String f75200d;

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: d */
        public final int mo82330d() {
            return 6;
        }

        public /* synthetic */ h(long j, long j2, String str, byte b) {
            this(j, j2, str);
        }

        static {
            C23828h c23828h = new C23828h("bfcache_w");
            f75197e = c23828h;
            StatsManager.m82298a(c23828h);
        }

        public h() {
        }

        private h(long j, long j2, String str) {
            this.f75198b = j;
            this.f75199c = j2;
            if (str == null || str.length() <= 128) {
                this.f75200d = str;
            } else {
                this.f75200d = str.substring(0, 128);
            }
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: j */
        public final String mo82336j() {
            return "bfcache_w";
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: b */
        public final C23828h mo82327b() {
            return f75197e;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: c */
        public final int mo82329c() {
            if (this.f74839a == 0) {
                this.f74839a = C23827g.m82342a(this.f75198b) + 6 + C23827g.m82342a(this.f75199c) + C23827g.m82343a(this.f75200d);
            }
            return this.f74839a;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: e */
        public final Map<String, String> mo82331e() {
            HashMap map = new HashMap();
            map.put("_c", String.valueOf(this.f75198b));
            map.put("_m", String.valueOf(this.f75199c));
            String str = this.f75200d;
            if (str == null) {
                str = "";
            }
            map.put("_h", str);
            return map;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: k */
        public final void mo82337k() {
            this.f75198b = 0L;
            this.f75199c = 0L;
            this.f75200d = null;
            this.f74839a = 0;
        }

        public final String toString() {
            return AbstractC23823c.m82325a("bfcache_w", mo82331e());
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC23823c mo82332f() {
            return new h(this.f75198b, this.f75199c, this.f75200d);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$i */
    /* JADX INFO: compiled from: U4Source */
    public static class i implements AbstractC23823c.a {
        private i() {
        }

        public /* synthetic */ i(byte b) {
            this();
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c.a
        /* JADX INFO: renamed from: a */
        public final AbstractC23823c mo82339a(Map<String, String> map) {
            return new h(C23827g.m82344a(map, "c"), C23827g.m82344a(map, C13009t.f54752m), C23827g.m82345a(map, IAdInterListener.AdReqParam.HEIGHT, ""), (byte) 0);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$v */
    /* JADX INFO: compiled from: U4Source */
    public static class v extends AbstractC23823c {

        /* JADX INFO: renamed from: f */
        private static final C23828h f75274f;

        /* JADX INFO: renamed from: b */
        public String f75275b;

        /* JADX INFO: renamed from: c */
        public String f75276c;

        /* JADX INFO: renamed from: d */
        public String f75277d;

        /* JADX INFO: renamed from: e */
        public long f75278e;

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: d */
        public final int mo82330d() {
            return 8;
        }

        public /* synthetic */ v(String str, String str2, String str3, long j, byte b) {
            this(str, str2, str3, j);
        }

        static {
            C23828h c23828h = new C23828h("cre_tpmk");
            f75274f = c23828h;
            StatsManager.m82298a(c23828h);
        }

        public v() {
        }

        private v(String str, String str2, String str3, long j) {
            this.f75278e = j;
            if (str != null && str.length() > 1024) {
                str = str.substring(0, 1024);
            }
            this.f75275b = str;
            if (str2 == null || str2.length() <= 1024) {
                this.f75276c = str2;
            } else {
                this.f75276c = str2.substring(0, 1024);
            }
            if (str3 == null || str3.length() <= 1024) {
                this.f75277d = str3;
            } else {
                this.f75277d = str3.substring(0, 1024);
            }
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: j */
        public final String mo82336j() {
            return "cre_tpmk";
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: b */
        public final C23828h mo82327b() {
            return f75274f;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: c */
        public final int mo82329c() {
            if (this.f74839a == 0) {
                this.f74839a = C23827g.m82343a(this.f75275b) + 8 + C23827g.m82343a(this.f75276c) + C23827g.m82343a(this.f75277d) + C23827g.m82342a(this.f75278e);
            }
            return this.f74839a;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: e */
        public final Map<String, String> mo82331e() {
            HashMap map = new HashMap();
            String str = this.f75275b;
            if (str == null) {
                str = "";
            }
            map.put("_n", str);
            String str2 = this.f75276c;
            if (str2 == null) {
                str2 = "";
            }
            map.put("_f", str2);
            String str3 = this.f75277d;
            map.put("_d", str3 != null ? str3 : "");
            map.put("_r", String.valueOf(this.f75278e));
            return map;
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: k */
        public final void mo82337k() {
            this.f75275b = null;
            this.f75276c = null;
            this.f75277d = null;
            this.f75278e = 0L;
            this.f74839a = 0;
        }

        public final String toString() {
            return AbstractC23823c.m82325a("cre_tpmk", mo82331e());
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c
        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC23823c mo82332f() {
            return new v(this.f75275b, this.f75276c, this.f75277d, this.f75278e);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$w */
    /* JADX INFO: compiled from: U4Source */
    public static class w implements AbstractC23823c.a {
        private w() {
        }

        public /* synthetic */ w(byte b) {
            this();
        }

        @Override // com.p1574uc.webview.internal.stats.AbstractC23823c.a
        /* JADX INFO: renamed from: a */
        public final AbstractC23823c mo82339a(Map<String, String> map) {
            return new v(C23827g.m82345a(map, "n", ""), C23827g.m82345a(map, "f", ""), C23827g.m82345a(map, "d", ""), C23827g.m82344a(map, C13009t.f54750k), (byte) 0);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.stat.a$a */
    /* JADX INFO: compiled from: U4Source */
    public static class a {

        /* JADX INFO: renamed from: a */
        static final Map<String, AbstractC23823c.a> f74882a;

        static {
            HashMap map = new HashMap();
            f74882a = map;
            byte b = 0;
            map.put("bfcache_v2", new g(b));
            map.put("prerender_v0", new au(b));
            map.put("bkpg", new k(b));
            map.put("wpk_pv", new bs(b));
            map.put("block_subres", new m(b));
            map.put("v8aot", new bo(b));
            map.put("snapsh_load", new bi(b));
            map.put("snapsh_init", new bg(b));
            map.put("snapsh_creat", new be(b));
            map.put("proc_stats2", new aw(b));
            map.put("jsi", new ag(b));
            map.put("keyword_hyperlink_expose", new ak(b));
            map.put("keyword_hyperlink_click", new ai(b));
            map.put("sdkpv", new ay(b));
            map.put("sdksat", new ba(b));
            map.put("sdksus", new bc(b));
            map.put("lottie_stats", new am(b));
            map.put("canvas_stats", new o(b));
            map.put("ac_stats", new c(b));
            map.put("media_stats", new ao(b));
            map.put("webrtc_stats", new bq(b));
            map.put("pinch_zoom", new as(b));
            map.put("auto_fill", new e(b));
            map.put("pass_fail", new aq(b));
            map.put("embed_req", new aa(b));
            map.put("capture_stat", new q(b));
            map.put("core_errpage", new u(b));
            map.put("ext_img", new ac(b));
            map.put("u4cpns", new bk(b));
            map.put("fea_s", new ae(b));
            map.put("css_s", new y(b));
            map.put("und_s", new bm(b));
            map.put("con_s", new s(b));
            map.put("bfcache_w", new i(b));
            map.put("cre_tpmk", new w(b));
        }
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC23823c.a m82690b(String str) {
        return a.f74882a.get(str);
    }
}
