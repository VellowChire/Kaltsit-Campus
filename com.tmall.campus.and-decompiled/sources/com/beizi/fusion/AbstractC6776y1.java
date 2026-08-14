package com.beizi.fusion;

import android.text.TextUtils;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.anythink.core.p212d.p214b.C5255e;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.layout.LayoutModel;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import com.p1274qq.p1275e.comm.constants.Constants;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.dinamic.property.DAttrConstant;
import com.taobao.android.dinamicx.widget.XQRichTextView;
import com.taobao.android.megadesign.imagepreview.DarkPageHelper;
import com.taobao.android.sopatch.common.Constants;
import com.taobao.android.weex_framework.util.AtomString;
import com.ubixnow.ooooo.o0O0o;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.y1 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6776y1 {

    /* JADX INFO: renamed from: com.beizi.fusion.y1$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class a {

        /* JADX INFO: renamed from: a */
        private EnumC6486p7 f27618a;

        /* JADX INFO: renamed from: b */
        private String f27619b;

        /* JADX INFO: renamed from: c */
        private List f27620c;

        /* JADX INFO: renamed from: a */
        public void m25800a(EnumC6486p7 enumC6486p7) {
            this.f27618a = enumC6486p7;
        }

        /* JADX INFO: renamed from: b */
        public int m25803b() {
            List list = this.f27620c;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        /* JADX INFO: renamed from: c */
        public EnumC6486p7 m25804c() {
            return this.f27618a;
        }

        /* JADX INFO: renamed from: d */
        public String m25805d() {
            return this.f27619b;
        }

        /* JADX INFO: renamed from: a */
        public void m25801a(String str) {
            this.f27619b = str;
        }

        /* JADX INFO: renamed from: a */
        public List m25799a() {
            return this.f27620c;
        }

        /* JADX INFO: renamed from: a */
        public void m25802a(List list) {
            this.f27620c = list;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.y1$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b {

        /* JADX INFO: renamed from: A */
        private int f27621A;

        /* JADX INFO: renamed from: a */
        private String f27622a;

        /* JADX INFO: renamed from: b */
        private String f27623b;

        /* JADX INFO: renamed from: c */
        private int f27624c;

        /* JADX INFO: renamed from: d */
        private String f27625d;

        /* JADX INFO: renamed from: e */
        private String f27626e;

        /* JADX INFO: renamed from: f */
        private String f27627f;

        /* JADX INFO: renamed from: g */
        private String f27628g;

        /* JADX INFO: renamed from: h */
        private String f27629h;

        /* JADX INFO: renamed from: i */
        private String f27630i;

        /* JADX INFO: renamed from: j */
        private boolean f27631j;

        /* JADX INFO: renamed from: k */
        private int f27632k;

        /* JADX INFO: renamed from: l */
        private C25948b f27633l;

        /* JADX INFO: renamed from: m */
        private c f27634m;

        /* JADX INFO: renamed from: n */
        private List f27635n;

        /* JADX INFO: renamed from: o */
        private String f27636o;

        /* JADX INFO: renamed from: p */
        private String f27637p;

        /* JADX INFO: renamed from: q */
        private String f27638q;

        /* JADX INFO: renamed from: r */
        private String f27639r;

        /* JADX INFO: renamed from: s */
        private String f27640s;

        /* JADX INFO: renamed from: t */
        private String f27641t;

        /* JADX INFO: renamed from: u */
        private String f27642u;

        /* JADX INFO: renamed from: v */
        private a f27643v;

        /* JADX INFO: renamed from: w */
        private String f27644w;

        /* JADX INFO: renamed from: x */
        private String f27645x;

        /* JADX INFO: renamed from: y */
        private String f27646y;

        /* JADX INFO: renamed from: z */
        private String f27647z;

        /* JADX INFO: renamed from: com.beizi.fusion.y1$b$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public static class a {

            /* JADX INFO: renamed from: a */
            private int f27648a;

            /* JADX INFO: renamed from: b */
            private int f27649b;

            /* JADX INFO: renamed from: c */
            private int f27650c;

            /* JADX INFO: renamed from: a */
            public int m25855a() {
                return this.f27648a;
            }

            /* JADX INFO: renamed from: b */
            public int m25857b() {
                return this.f27649b;
            }

            /* JADX INFO: renamed from: c */
            public int m25859c() {
                return this.f27650c;
            }

            /* JADX INFO: renamed from: a */
            public void m25856a(int i) {
                this.f27648a = i;
            }

            /* JADX INFO: renamed from: b */
            public void m25858b(int i) {
                this.f27649b = i;
            }

            /* JADX INFO: renamed from: c */
            public void m25860c(int i) {
                this.f27650c = i;
            }
        }

        /* JADX INFO: renamed from: com.beizi.fusion.y1$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public static class C25948b implements Serializable {

            /* JADX INFO: renamed from: a */
            private List f27651a;

            /* JADX INFO: renamed from: b */
            private List f27652b;

            /* JADX INFO: renamed from: c */
            private List f27653c;

            /* JADX INFO: renamed from: d */
            private List f27654d;

            /* JADX INFO: renamed from: e */
            private List f27655e;

            /* JADX INFO: renamed from: f */
            private List f27656f;

            /* JADX INFO: renamed from: g */
            private List f27657g;

            /* JADX INFO: renamed from: h */
            private List f27658h;

            /* JADX INFO: renamed from: i */
            private List f27659i;

            /* JADX INFO: renamed from: j */
            private List f27660j;

            /* JADX INFO: renamed from: k */
            private List f27661k;

            /* JADX INFO: renamed from: l */
            private List f27662l;

            /* JADX INFO: renamed from: m */
            private List f27663m;

            /* JADX INFO: renamed from: n */
            private List f27664n;

            /* JADX INFO: renamed from: o */
            private List f27665o;

            /* JADX INFO: renamed from: p */
            private List f27666p;

            /* JADX INFO: renamed from: q */
            private List f27667q;

            /* JADX INFO: renamed from: r */
            private List f27668r;

            /* JADX INFO: renamed from: a */
            public List m25861a() {
                return this.f27652b;
            }

            /* JADX INFO: renamed from: b */
            public void m25864b(List list) {
                this.f27652b = list;
            }

            /* JADX INFO: renamed from: c */
            public void m25866c(List list) {
                this.f27654d = list;
            }

            /* JADX INFO: renamed from: d */
            public void m25868d(List list) {
                this.f27657g = list;
            }

            /* JADX INFO: renamed from: e */
            public List m25869e() {
                return this.f27653c;
            }

            /* JADX INFO: renamed from: f */
            public void m25872f(List list) {
                this.f27662l = list;
            }

            /* JADX INFO: renamed from: g */
            public void m25874g(List list) {
                this.f27653c = list;
            }

            /* JADX INFO: renamed from: h */
            public void m25876h(List list) {
                this.f27665o = list;
            }

            /* JADX INFO: renamed from: i */
            public List m25877i() {
                return this.f27651a;
            }

            /* JADX INFO: renamed from: j */
            public void m25880j(List list) {
                this.f27655e = list;
            }

            /* JADX INFO: renamed from: k */
            public List m25881k() {
                return this.f27663m;
            }

            /* JADX INFO: renamed from: l */
            public void m25883l(List list) {
                this.f27651a = list;
            }

            /* JADX INFO: renamed from: m */
            public void m25884m(List list) {
                this.f27661k = list;
            }

            /* JADX INFO: renamed from: n */
            public void m25885n(List list) {
                this.f27660j = list;
            }

            /* JADX INFO: renamed from: o */
            public void m25886o(List list) {
                this.f27659i = list;
            }

            /* JADX INFO: renamed from: p */
            public void m25887p(List list) {
                this.f27667q = list;
            }

            /* JADX INFO: renamed from: q */
            public void m25888q(List list) {
                this.f27663m = list;
            }

            /* JADX INFO: renamed from: r */
            public void m25889r(List list) {
                this.f27658h = list;
            }

            /* JADX INFO: renamed from: a */
            public void m25862a(List list) {
                this.f27656f = list;
            }

            /* JADX INFO: renamed from: b */
            public List m25863b() {
                return this.f27654d;
            }

            /* JADX INFO: renamed from: c */
            public List m25865c() {
                return this.f27664n;
            }

            /* JADX INFO: renamed from: d */
            public List m25867d() {
                return this.f27662l;
            }

            /* JADX INFO: renamed from: e */
            public void m25870e(List list) {
                this.f27664n = list;
            }

            /* JADX INFO: renamed from: f */
            public List m25871f() {
                return this.f27665o;
            }

            /* JADX INFO: renamed from: g */
            public List m25873g() {
                return this.f27666p;
            }

            /* JADX INFO: renamed from: h */
            public List m25875h() {
                return this.f27668r;
            }

            /* JADX INFO: renamed from: i */
            public void m25878i(List list) {
                this.f27666p = list;
            }

            /* JADX INFO: renamed from: j */
            public List m25879j() {
                return this.f27667q;
            }

            /* JADX INFO: renamed from: k */
            public void m25882k(List list) {
                this.f27668r = list;
            }
        }

        /* JADX INFO: renamed from: com.beizi.fusion.y1$b$c */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public static class c {

            /* JADX INFO: renamed from: a */
            private List f27669a;

            /* JADX INFO: renamed from: b */
            private List f27670b;

            /* JADX INFO: renamed from: c */
            private List f27671c;

            /* JADX INFO: renamed from: d */
            private List f27672d;

            /* JADX INFO: renamed from: e */
            private List f27673e;

            /* JADX INFO: renamed from: f */
            private List f27674f;

            /* JADX INFO: renamed from: com.beizi.fusion.y1$b$c$a */
            /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
            public static class a {

                /* JADX INFO: renamed from: a */
                private int f27675a;

                /* JADX INFO: renamed from: b */
                private List f27676b;

                /* JADX INFO: renamed from: a */
                public void m25896a(int i) {
                    this.f27675a = i;
                }

                /* JADX INFO: renamed from: a */
                public void m25897a(List list) {
                    this.f27676b = list;
                }
            }

            /* JADX INFO: renamed from: a */
            public void m25890a(List list) {
                this.f27673e = list;
            }

            /* JADX INFO: renamed from: b */
            public void m25891b(List list) {
                this.f27671c = list;
            }

            /* JADX INFO: renamed from: c */
            public void m25892c(List list) {
                this.f27672d = list;
            }

            /* JADX INFO: renamed from: d */
            public void m25893d(List list) {
                this.f27670b = list;
            }

            /* JADX INFO: renamed from: e */
            public void m25894e(List list) {
                this.f27674f = list;
            }

            /* JADX INFO: renamed from: f */
            public void m25895f(List list) {
                this.f27669a = list;
            }
        }

        /* JADX INFO: renamed from: a */
        public void m25807a(int i) {
            this.f27624c = i;
        }

        /* JADX INFO: renamed from: b */
        public String m25814b() {
            return this.f27628g;
        }

        /* JADX INFO: renamed from: c */
        public void m25818c(int i) {
            this.f27632k = i;
        }

        /* JADX INFO: renamed from: d */
        public String m25820d() {
            return this.f27629h;
        }

        /* JADX INFO: renamed from: e */
        public String m25822e() {
            return this.f27641t;
        }

        /* JADX INFO: renamed from: f */
        public String m25824f() {
            return this.f27638q;
        }

        /* JADX INFO: renamed from: g */
        public String m25826g() {
            return this.f27639r;
        }

        /* JADX INFO: renamed from: h */
        public String m25828h() {
            return this.f27640s;
        }

        /* JADX INFO: renamed from: i */
        public void m25831i(String str) {
            this.f27627f = str;
        }

        /* JADX INFO: renamed from: j */
        public void m25833j(String str) {
            this.f27636o = str;
        }

        /* JADX INFO: renamed from: k */
        public String m25834k() {
            return this.f27623b;
        }

        /* JADX INFO: renamed from: l */
        public void m25837l(String str) {
            this.f27623b = str;
        }

        /* JADX INFO: renamed from: m */
        public void m25839m(String str) {
            this.f27622a = str;
        }

        /* JADX INFO: renamed from: n */
        public int m25840n() {
            return this.f27624c;
        }

        /* JADX INFO: renamed from: o */
        public void m25843o(String str) {
            this.f27644w = str;
        }

        /* JADX INFO: renamed from: p */
        public String m25844p() {
            return this.f27622a;
        }

        /* JADX INFO: renamed from: q */
        public void m25847q(String str) {
            this.f27626e = str;
        }

        /* JADX INFO: renamed from: r */
        public String m25848r() {
            return this.f27644w;
        }

        /* JADX INFO: renamed from: s */
        public String m25850s() {
            return this.f27645x;
        }

        /* JADX INFO: renamed from: t */
        public String m25851t() {
            return this.f27626e;
        }

        /* JADX INFO: renamed from: u */
        public String m25852u() {
            return this.f27630i;
        }

        /* JADX INFO: renamed from: v */
        public List m25853v() {
            return this.f27635n;
        }

        /* JADX INFO: renamed from: w */
        public String m25854w() {
            return this.f27647z;
        }

        /* JADX INFO: renamed from: a */
        public String m25806a() {
            return this.f27625d;
        }

        /* JADX INFO: renamed from: b */
        public void m25816b(String str) {
            this.f27628g = str;
        }

        /* JADX INFO: renamed from: c */
        public String m25817c() {
            return this.f27637p;
        }

        /* JADX INFO: renamed from: d */
        public void m25821d(String str) {
            this.f27629h = str;
        }

        /* JADX INFO: renamed from: e */
        public void m25823e(String str) {
            this.f27641t = str;
        }

        /* JADX INFO: renamed from: f */
        public void m25825f(String str) {
            this.f27638q = str;
        }

        /* JADX INFO: renamed from: g */
        public void m25827g(String str) {
            this.f27639r = str;
        }

        /* JADX INFO: renamed from: h */
        public void m25829h(String str) {
            this.f27640s = str;
        }

        /* JADX INFO: renamed from: i */
        public String m25830i() {
            return this.f27636o;
        }

        /* JADX INFO: renamed from: j */
        public String m25832j() {
            return this.f27642u;
        }

        /* JADX INFO: renamed from: k */
        public void m25835k(String str) {
            this.f27642u = str;
        }

        /* JADX INFO: renamed from: l */
        public a m25836l() {
            return this.f27643v;
        }

        /* JADX INFO: renamed from: m */
        public C25948b m25838m() {
            return this.f27633l;
        }

        /* JADX INFO: renamed from: n */
        public void m25841n(String str) {
            this.f27646y = str;
        }

        /* JADX INFO: renamed from: o */
        public int m25842o() {
            return this.f27621A;
        }

        /* JADX INFO: renamed from: p */
        public void m25845p(String str) {
            this.f27645x = str;
        }

        /* JADX INFO: renamed from: q */
        public String m25846q() {
            return this.f27646y;
        }

        /* JADX INFO: renamed from: r */
        public void m25849r(String str) {
            this.f27647z = str;
        }

        /* JADX INFO: renamed from: a */
        public void m25811a(String str) {
            this.f27625d = str;
        }

        /* JADX INFO: renamed from: b */
        public void m25815b(int i) {
            this.f27621A = i;
        }

        /* JADX INFO: renamed from: c */
        public void m25819c(String str) {
            this.f27637p = str;
        }

        /* JADX INFO: renamed from: a */
        public void m25813a(boolean z) {
            this.f27631j = z;
        }

        /* JADX INFO: renamed from: a */
        public void m25809a(C25948b c25948b) {
            this.f27633l = c25948b;
        }

        /* JADX INFO: renamed from: a */
        public void m25810a(c cVar) {
            this.f27634m = cVar;
        }

        /* JADX INFO: renamed from: a */
        public void m25812a(List list) {
            this.f27635n = list;
        }

        /* JADX INFO: renamed from: a */
        public void m25808a(a aVar) {
            this.f27643v = aVar;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.y1$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class c {

        /* JADX INFO: renamed from: a */
        private String f27677a;

        /* JADX INFO: renamed from: b */
        private String f27678b;

        /* JADX INFO: renamed from: c */
        private String f27679c;

        /* JADX INFO: renamed from: d */
        private String f27680d;

        /* JADX INFO: renamed from: a */
        public String m25898a() {
            return this.f27678b;
        }

        /* JADX INFO: renamed from: b */
        public String m25900b() {
            return this.f27677a;
        }

        /* JADX INFO: renamed from: c */
        public String m25902c() {
            return this.f27680d;
        }

        /* JADX INFO: renamed from: d */
        public String m25904d() {
            return this.f27679c;
        }

        /* JADX INFO: renamed from: a */
        public void m25899a(String str) {
            this.f27678b = str;
        }

        /* JADX INFO: renamed from: b */
        public void m25901b(String str) {
            this.f27677a = str;
        }

        /* JADX INFO: renamed from: c */
        public void m25903c(String str) {
            this.f27680d = str;
        }

        /* JADX INFO: renamed from: d */
        public void m25905d(String str) {
            this.f27679c = str;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.y1$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class d {

        /* JADX INFO: renamed from: a */
        private String f27681a;

        /* JADX INFO: renamed from: b */
        private b f27682b;

        /* JADX INFO: renamed from: c */
        private c f27683c;

        /* JADX INFO: renamed from: d */
        private List f27684d;

        /* JADX INFO: renamed from: e */
        private List f27685e;

        /* JADX INFO: renamed from: f */
        private String f27686f;

        /* JADX INFO: renamed from: g */
        private String f27687g;

        /* JADX INFO: renamed from: h */
        private e f27688h;

        /* JADX INFO: renamed from: i */
        private C6780y5 f27689i;

        /* JADX INFO: renamed from: j */
        private String f27690j;

        /* JADX INFO: renamed from: k */
        private int f27691k;

        /* JADX INFO: renamed from: l */
        private C6373lm f27692l;

        /* JADX INFO: renamed from: m */
        private String f27693m;

        /* JADX INFO: renamed from: n */
        private String f27694n;

        /* JADX INFO: renamed from: o */
        private String f27695o;

        /* JADX INFO: renamed from: p */
        private C6442nj f27696p;

        /* JADX INFO: renamed from: q */
        private C6823zk f27697q;

        /* JADX INFO: renamed from: r */
        private C6524qh f27698r;

        /* JADX INFO: renamed from: s */
        private int f27699s;

        /* JADX INFO: renamed from: t */
        private boolean f27700t;

        /* JADX INFO: renamed from: u */
        private boolean f27701u;

        /* JADX INFO: renamed from: v */
        private C6641un f27702v;

        /* JADX INFO: renamed from: w */
        private C6205fl f27703w;

        /* JADX INFO: renamed from: x */
        private List f27704x;

        /* JADX INFO: renamed from: y */
        private C6767xk f27705y;

        /* JADX INFO: renamed from: z */
        private int f27706z;

        /* JADX INFO: renamed from: A */
        public boolean m25906A() {
            return this.f27700t;
        }

        /* JADX INFO: renamed from: a */
        public void m25920a(String str) {
            this.f27687g = str;
        }

        /* JADX INFO: renamed from: b */
        public String m25923b() {
            return this.f27687g;
        }

        /* JADX INFO: renamed from: c */
        public void m25930c(String str) {
            this.f27681a = str;
        }

        /* JADX INFO: renamed from: d */
        public int m25931d() {
            List list = this.f27685e;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        /* JADX INFO: renamed from: e */
        public void m25934e(String str) {
            this.f27686f = str;
        }

        /* JADX INFO: renamed from: f */
        public void m25936f(String str) {
            this.f27693m = str;
        }

        /* JADX INFO: renamed from: g */
        public void m25938g(String str) {
            this.f27690j = str;
        }

        /* JADX INFO: renamed from: h */
        public C6205fl m25939h() {
            return this.f27703w;
        }

        /* JADX INFO: renamed from: i */
        public C6780y5 m25940i() {
            return this.f27689i;
        }

        /* JADX INFO: renamed from: j */
        public int m25941j() {
            List list = this.f27684d;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        /* JADX INFO: renamed from: k */
        public List m25942k() {
            return this.f27684d;
        }

        /* JADX INFO: renamed from: l */
        public int m25943l() {
            return this.f27691k;
        }

        /* JADX INFO: renamed from: m */
        public b m25944m() {
            return this.f27682b;
        }

        /* JADX INFO: renamed from: n */
        public C6524qh m25945n() {
            return this.f27698r;
        }

        /* JADX INFO: renamed from: o */
        public C6442nj m25946o() {
            return this.f27696p;
        }

        /* JADX INFO: renamed from: p */
        public C6767xk m25947p() {
            return this.f27705y;
        }

        /* JADX INFO: renamed from: q */
        public C6823zk m25948q() {
            return this.f27697q;
        }

        /* JADX INFO: renamed from: r */
        public String m25949r() {
            return this.f27694n;
        }

        /* JADX INFO: renamed from: s */
        public String m25950s() {
            return this.f27686f;
        }

        /* JADX INFO: renamed from: t */
        public String m25951t() {
            return this.f27693m;
        }

        /* JADX INFO: renamed from: u */
        public C6373lm m25952u() {
            return this.f27692l;
        }

        /* JADX INFO: renamed from: v */
        public String m25953v() {
            return this.f27690j;
        }

        /* JADX INFO: renamed from: w */
        public e m25954w() {
            return this.f27688h;
        }

        /* JADX INFO: renamed from: x */
        public C6641un m25955x() {
            return this.f27702v;
        }

        /* JADX INFO: renamed from: y */
        public int m25956y() {
            return this.f27699s;
        }

        /* JADX INFO: renamed from: z */
        public boolean m25957z() {
            return this.f27701u;
        }

        /* JADX INFO: renamed from: a */
        public void m25915a(b bVar) {
            this.f27682b = bVar;
        }

        /* JADX INFO: renamed from: b */
        public void m25926b(List list) {
            this.f27684d = list;
        }

        /* JADX INFO: renamed from: c */
        public List m25928c() {
            return this.f27685e;
        }

        /* JADX INFO: renamed from: d */
        public void m25932d(String str) {
            this.f27694n = str;
        }

        /* JADX INFO: renamed from: e */
        public String m25933e() {
            return this.f27695o;
        }

        /* JADX INFO: renamed from: f */
        public List m25935f() {
            return this.f27704x;
        }

        /* JADX INFO: renamed from: g */
        public int m25937g() {
            return this.f27706z;
        }

        /* JADX INFO: renamed from: a */
        public c m25907a() {
            return this.f27683c;
        }

        /* JADX INFO: renamed from: b */
        public void m25924b(int i) {
            this.f27691k = i;
        }

        /* JADX INFO: renamed from: c */
        public void m25929c(int i) {
            this.f27699s = i;
        }

        /* JADX INFO: renamed from: a */
        public void m25916a(c cVar) {
            this.f27683c = cVar;
        }

        /* JADX INFO: renamed from: b */
        public void m25925b(String str) {
            this.f27695o = str;
        }

        /* JADX INFO: renamed from: a */
        public void m25917a(e eVar) {
            this.f27688h = eVar;
        }

        /* JADX INFO: renamed from: b */
        public void m25927b(boolean z) {
            this.f27700t = z;
        }

        /* JADX INFO: renamed from: a */
        public void m25918a(C6780y5 c6780y5) {
            this.f27689i = c6780y5;
        }

        /* JADX INFO: renamed from: a */
        public void m25910a(C6373lm c6373lm) {
            this.f27692l = c6373lm;
        }

        /* JADX INFO: renamed from: a */
        public void m25911a(C6442nj c6442nj) {
            this.f27696p = c6442nj;
        }

        /* JADX INFO: renamed from: a */
        public void m25919a(C6823zk c6823zk) {
            this.f27697q = c6823zk;
        }

        /* JADX INFO: renamed from: a */
        public void m25912a(C6524qh c6524qh) {
            this.f27698r = c6524qh;
        }

        /* JADX INFO: renamed from: a */
        public void m25922a(boolean z) {
            this.f27701u = z;
        }

        /* JADX INFO: renamed from: a */
        public void m25913a(C6641un c6641un) {
            this.f27702v = c6641un;
        }

        /* JADX INFO: renamed from: a */
        public void m25909a(C6205fl c6205fl) {
            this.f27703w = c6205fl;
        }

        /* JADX INFO: renamed from: a */
        public void m25921a(List list) {
            this.f27704x = list;
        }

        /* JADX INFO: renamed from: a */
        public void m25914a(C6767xk c6767xk) {
            this.f27705y = c6767xk;
        }

        /* JADX INFO: renamed from: a */
        public void m25908a(int i) {
            this.f27706z = i;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.y1$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class e {

        /* JADX INFO: renamed from: a */
        private boolean f27707a;

        /* JADX INFO: renamed from: b */
        private double f27708b;

        /* JADX INFO: renamed from: c */
        private double f27709c;

        /* JADX INFO: renamed from: a */
        public void m25960a(boolean z) {
            this.f27707a = z;
        }

        /* JADX INFO: renamed from: b */
        public double m25961b() {
            return this.f27708b;
        }

        /* JADX INFO: renamed from: c */
        public boolean m25963c() {
            return this.f27707a;
        }

        /* JADX INFO: renamed from: a */
        public double m25958a() {
            return this.f27709c;
        }

        /* JADX INFO: renamed from: b */
        public void m25962b(double d) {
            this.f27708b = d;
        }

        /* JADX INFO: renamed from: a */
        public void m25959a(double d) {
            this.f27709c = d;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.y1$f */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class f {

        /* JADX INFO: renamed from: a */
        private String f27710a;

        /* JADX INFO: renamed from: b */
        private String f27711b;

        /* JADX INFO: renamed from: a */
        public String m25964a() {
            return this.f27711b;
        }

        /* JADX INFO: renamed from: b */
        public void m25966b(String str) {
            this.f27710a = str;
        }

        /* JADX INFO: renamed from: a */
        public void m25965a(String str) {
            this.f27711b = str;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.y1$g */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class g {

        /* JADX INFO: renamed from: a */
        private int f27712a = -1;

        /* JADX INFO: renamed from: b */
        private int f27713b = -1;

        /* JADX INFO: renamed from: c */
        private int f27714c = -1;

        /* JADX INFO: renamed from: d */
        private int f27715d = -1;

        /* JADX INFO: renamed from: e */
        private String f27716e;

        /* JADX INFO: renamed from: f */
        private String f27717f;

        /* JADX INFO: renamed from: g */
        private String f27718g;

        /* JADX INFO: renamed from: a */
        public int m25967a() {
            return this.f27714c;
        }

        /* JADX INFO: renamed from: b */
        public void m25971b(int i) {
            this.f27713b = i;
        }

        /* JADX INFO: renamed from: c */
        public int m25973c() {
            return this.f27713b;
        }

        /* JADX INFO: renamed from: d */
        public void m25977d(int i) {
            this.f27712a = i;
        }

        /* JADX INFO: renamed from: e */
        public int m25978e() {
            return this.f27712a;
        }

        /* JADX INFO: renamed from: f */
        public String m25979f() {
            return this.f27717f;
        }

        /* JADX INFO: renamed from: g */
        public String m25980g() {
            return this.f27716e;
        }

        /* JADX INFO: renamed from: a */
        public void m25968a(int i) {
            this.f27714c = i;
        }

        /* JADX INFO: renamed from: b */
        public void m25972b(String str) {
            this.f27717f = str;
        }

        /* JADX INFO: renamed from: c */
        public void m25974c(int i) {
            this.f27715d = i;
        }

        /* JADX INFO: renamed from: d */
        public int m25976d() {
            return this.f27715d;
        }

        /* JADX INFO: renamed from: a */
        public void m25969a(String str) {
            this.f27718g = str;
        }

        /* JADX INFO: renamed from: b */
        public String m25970b() {
            return this.f27718g;
        }

        /* JADX INFO: renamed from: c */
        public void m25975c(String str) {
            this.f27716e = str;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.y1$h */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class h {

        /* JADX INFO: renamed from: a */
        private String f27719a;

        /* JADX INFO: renamed from: b */
        private String f27720b;

        /* JADX INFO: renamed from: c */
        private String f27721c;

        /* JADX INFO: renamed from: d */
        private String f27722d;

        /* JADX INFO: renamed from: e */
        private String f27723e;

        /* JADX INFO: renamed from: f */
        private String f27724f;

        /* JADX INFO: renamed from: g */
        private String f27725g;

        /* JADX INFO: renamed from: h */
        private String f27726h;

        /* JADX INFO: renamed from: i */
        private String f27727i;

        /* JADX INFO: renamed from: j */
        private String f27728j;

        /* JADX INFO: renamed from: a */
        public String m25981a() {
            return this.f27720b;
        }

        /* JADX INFO: renamed from: b */
        public void m25984b(String str) {
            this.f27721c = str;
        }

        /* JADX INFO: renamed from: c */
        public String m25985c() {
            return this.f27722d;
        }

        /* JADX INFO: renamed from: d */
        public void m25988d(String str) {
            this.f27723e = str;
        }

        /* JADX INFO: renamed from: e */
        public void m25990e(String str) {
            this.f27724f = str;
        }

        /* JADX INFO: renamed from: f */
        public void m25992f(String str) {
            this.f27722d = str;
        }

        /* JADX INFO: renamed from: g */
        public String m25993g() {
            return this.f27719a;
        }

        /* JADX INFO: renamed from: h */
        public void m25995h(String str) {
            this.f27727i = str;
        }

        /* JADX INFO: renamed from: i */
        public void m25996i(String str) {
            this.f27728j = str;
        }

        /* JADX INFO: renamed from: j */
        public void m25997j(String str) {
            this.f27719a = str;
        }

        /* JADX INFO: renamed from: a */
        public void m25982a(String str) {
            this.f27720b = str;
        }

        /* JADX INFO: renamed from: b */
        public String m25983b() {
            return this.f27725g;
        }

        /* JADX INFO: renamed from: c */
        public void m25986c(String str) {
            this.f27725g = str;
        }

        /* JADX INFO: renamed from: d */
        public String m25987d() {
            return this.f27726h;
        }

        /* JADX INFO: renamed from: e */
        public String m25989e() {
            return this.f27727i;
        }

        /* JADX INFO: renamed from: f */
        public String m25991f() {
            return this.f27728j;
        }

        /* JADX INFO: renamed from: g */
        public void m25994g(String str) {
            this.f27726h = str;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.y1$i */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class i {

        /* JADX INFO: renamed from: a */
        private int f27729a;

        /* JADX INFO: renamed from: b */
        private String f27730b;

        /* JADX INFO: renamed from: c */
        private String f27731c;

        /* JADX INFO: renamed from: d */
        private long f27732d;

        /* JADX INFO: renamed from: e */
        private List f27733e;

        /* JADX INFO: renamed from: a */
        public void m26003a(int i) {
            this.f27729a = i;
        }

        /* JADX INFO: renamed from: b */
        public int m26006b() {
            List list = this.f27733e;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        /* JADX INFO: renamed from: c */
        public int m26008c() {
            return this.f27729a;
        }

        /* JADX INFO: renamed from: d */
        public long m26010d() {
            return this.f27732d;
        }

        /* JADX INFO: renamed from: a */
        public void m26004a(long j) {
            this.f27732d = j;
        }

        /* JADX INFO: renamed from: b */
        public void m26007b(String str) {
            this.f27730b = str;
        }

        /* JADX INFO: renamed from: c */
        public void m26009c(String str) {
            this.f27731c = str;
        }

        /* JADX INFO: renamed from: b */
        private static ArrayList m26001b(JSONArray jSONArray) {
            ArrayList arrayList = new ArrayList();
            if (m26000a(jSONArray)) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(jSONArray.getString(i));
                }
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: a */
        public List m26002a() {
            return this.f27733e;
        }

        /* JADX INFO: renamed from: a */
        public void m26005a(List list) {
            this.f27733e = list;
        }

        /* JADX INFO: renamed from: a */
        public static String m25999a(InputStream inputStream) throws IOException {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStream.read(bArr);
                if (i != -1) {
                    byteArrayOutputStream.write(bArr, 0, i);
                } else {
                    return byteArrayOutputStream.toString("UTF-8");
                }
            }
        }

        /* JADX WARN: Can't wrap try/catch for region: R(25:419|160|(1:162)|163|417|166|(3:473|168|(1:170))|171|427|174|(6:413|176|177|433|178|(1:180))(1:186)|181|(5:469|187|(3:189|447|190)(1:194)|191|(10:471|195|(5:197|198|411|199|(1:201))(1:209)|202|407|210|(5:212|213|441|214|(1:216))(1:222)|217|465|223))|(4:225|467|226|(18:228|463|229|230|(5:233|(2:235|497)(1:496)|238|437|231)|495|239|(1:241)|242|439|250|(1:254)|257|(1:259)|281|(1:283)|284|482)(1:245))(1:249)|246|242|439|250|(2:252|254)|257|(0)|281|(0)|284|482) */
        /* JADX WARN: Code restructure failed: missing block: B:255:0x07e3, code lost:
        
            r0 = e;
         */
        /* JADX WARN: Removed duplicated region for block: B:141:0x0630  */
        /* JADX WARN: Removed duplicated region for block: B:155:0x0674  */
        /* JADX WARN: Removed duplicated region for block: B:163:0x069b  */
        /* JADX WARN: Removed duplicated region for block: B:186:0x06f8  */
        /* JADX WARN: Removed duplicated region for block: B:189:0x0701  */
        /* JADX WARN: Removed duplicated region for block: B:194:0x0719  */
        /* JADX WARN: Removed duplicated region for block: B:197:0x0722 A[Catch: Exception -> 0x0744, TRY_LEAVE, TryCatch #34 {Exception -> 0x0744, blocks: (B:195:0x071c, B:197:0x0722), top: B:471:0x071c }] */
        /* JADX WARN: Removed duplicated region for block: B:209:0x0748  */
        /* JADX WARN: Removed duplicated region for block: B:212:0x0751 A[Catch: Exception -> 0x076b, TRY_LEAVE, TryCatch #2 {Exception -> 0x076b, blocks: (B:210:0x074b, B:212:0x0751), top: B:407:0x074b }] */
        /* JADX WARN: Removed duplicated region for block: B:222:0x076f  */
        /* JADX WARN: Removed duplicated region for block: B:225:0x0778  */
        /* JADX WARN: Removed duplicated region for block: B:249:0x07ca  */
        /* JADX WARN: Removed duplicated region for block: B:252:0x07d5 A[Catch: Exception -> 0x07e3, TryCatch #18 {Exception -> 0x07e3, blocks: (B:250:0x07cf, B:252:0x07d5, B:254:0x07df, B:257:0x07e6, B:259:0x07ee), top: B:439:0x07cf }] */
        /* JADX WARN: Removed duplicated region for block: B:259:0x07ee A[Catch: Exception -> 0x07e3, TRY_LEAVE, TryCatch #18 {Exception -> 0x07e3, blocks: (B:250:0x07cf, B:252:0x07d5, B:254:0x07df, B:257:0x07e6, B:259:0x07ee), top: B:439:0x07cf }] */
        /* JADX WARN: Removed duplicated region for block: B:283:0x0878 A[Catch: JSONException -> 0x01be, TryCatch #6 {JSONException -> 0x01be, blocks: (B:10:0x0093, B:12:0x0099, B:16:0x0113, B:18:0x0119, B:20:0x011f, B:23:0x0152, B:25:0x0158, B:27:0x015e, B:29:0x0189, B:30:0x0193, B:32:0x0199, B:34:0x019f, B:38:0x01c8, B:39:0x01cf, B:41:0x01db, B:43:0x01e9, B:44:0x01f7, B:46:0x020d, B:48:0x0215, B:49:0x0241, B:51:0x0250, B:52:0x0257, B:54:0x0264, B:56:0x0270, B:57:0x0276, B:59:0x027c, B:61:0x0282, B:62:0x02e4, B:63:0x02e7, B:64:0x02ea, B:66:0x0390, B:67:0x047d, B:69:0x048a, B:72:0x04dd, B:74:0x04e3, B:76:0x04e9, B:78:0x050c, B:79:0x0511, B:80:0x0514, B:99:0x055a, B:98:0x0557, B:281:0x0870, B:283:0x0878, B:284:0x0881, B:286:0x08c3, B:280:0x086d, B:287:0x08e7, B:387:0x0ad6, B:386:0x0ad2, B:323:0x09c2, B:81:0x0517, B:83:0x051d, B:85:0x0528, B:87:0x052e, B:90:0x0539, B:92:0x053f, B:93:0x0546, B:95:0x054c, B:96:0x0553, B:324:0x09c5, B:326:0x09cb, B:328:0x09d5, B:331:0x09dd, B:333:0x09e5, B:334:0x09ee, B:336:0x09f6, B:337:0x09ff, B:339:0x0a05, B:341:0x0a0f, B:342:0x0a12, B:344:0x0a18, B:346:0x0a22, B:347:0x0a25, B:349:0x0a2d, B:351:0x0a39, B:352:0x0a3c, B:354:0x0a42, B:356:0x0a4c, B:357:0x0a4f, B:359:0x0a55, B:361:0x0a5f, B:362:0x0a62, B:364:0x0a6a, B:366:0x0a76, B:367:0x0a79, B:369:0x0a81, B:371:0x0a8d, B:372:0x0a90, B:374:0x0a98, B:376:0x0aa4, B:377:0x0aa7, B:379:0x0aaf, B:381:0x0abb, B:382:0x0abe, B:384:0x0ac6), top: B:415:0x0093, inners: #13, #14 }] */
        /* JADX WARN: Removed duplicated region for block: B:409:0x0667 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:413:0x06d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:419:0x068e A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:473:0x06b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static i m25998a(String str) {
            i iVar;
            JSONException jSONException;
            i iVar2;
            JSONArray jSONArray;
            ArrayList arrayList;
            String str2;
            String str3;
            String str4;
            String str5;
            String str6;
            String str7;
            int i;
            String str8;
            String str9;
            String str10;
            String str11;
            j jVar;
            String str12;
            String str13;
            String str14;
            String str15;
            String str16;
            C6217g5 c6217g5M25787o;
            C6532qp c6532qpM25798z;
            C6779y4 c6779y4M25785m;
            C6320jp c6320jpM25797y;
            C6524qh c6524qhM25789q;
            C6823zk c6823zkM25793u;
            C6442nj c6442njM25791s;
            C6442nj c6442njM25791s2;
            C6780y5 c6780y5M25788p;
            C6373lm c6373lmM25795w;
            JSONObject jSONObjectOptJSONObject;
            JSONArray jSONArray2;
            int i2;
            String str17;
            String str18;
            String str19;
            String str20;
            String str21;
            String str22;
            ArrayList arrayList2;
            String str23;
            String str24;
            String str25;
            String str26;
            String str27;
            String str28;
            String str29;
            String str30;
            String str31;
            String str32;
            Exception exc;
            String str33;
            String str34;
            String str35;
            String str36;
            String str37;
            String str38;
            String str39;
            C6767xk c6767xkM25792t;
            JSONArray jSONArrayOptJSONArray;
            JSONArray jSONArray3;
            JSONArray jSONArray4;
            String str40;
            String str41;
            String str42;
            String str43;
            JSONArray jSONArray5;
            String str44;
            String str45 = "showType";
            String str46 = "angle";
            String str47 = "maxAcc";
            String str48 = "forceUnreal";
            String str49 = o0O0o.o00OoO0o;
            String str50 = "webDeepLink";
            String str51 = "oppoInfo";
            String strM21991a = AbstractC6270i2.m21991a(AbstractC6634ug.m24738a(), str);
            StringBuilder sb = new StringBuilder();
            String str52 = "chartlet";
            sb.append("decryptStr = ");
            sb.append(strM21991a);
            AbstractC6440nh.m23343b("ServerResponse", sb.toString());
            JSONObject jSONObject = new JSONObject(strM21991a);
            i iVar3 = new i();
            try {
                iVar3.m26007b(jSONObject.optString("errcode"));
                iVar3.m26009c(jSONObject.optString("errmsg"));
                iVar3.m26003a(jSONObject.optInt("status"));
                String str53 = "closePosition";
                String str54 = "shake";
                iVar3.m26004a(jSONObject.optLong(TimeDisplaySetting.TIME_DISPLAY_SETTING));
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("spaceInfo");
                ArrayList arrayList3 = new ArrayList();
                if (!m26000a(jSONArrayOptJSONArray2)) {
                    return iVar3;
                }
                int i3 = 0;
                while (i3 < jSONArrayOptJSONArray2.length()) {
                    try {
                        j jVar2 = new j();
                        iVar2 = iVar3;
                        try {
                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i3);
                            if (jSONObjectOptJSONObject2 != null) {
                                jSONArray = jSONArrayOptJSONArray2;
                                jVar2.m26024a(jSONObjectOptJSONObject2.optString("spaceID"));
                                jVar2.m26015a(EnumC6330k7.m22552a(jSONObjectOptJSONObject2.optInt("adpType")));
                                jVar2.m26032c(jSONObjectOptJSONObject2.optInt("refreshInterval"));
                                jVar2.m26026a(jSONObjectOptJSONObject2.optBoolean("autoClose"));
                                jVar2.m26012a(jSONObjectOptJSONObject2.optInt("maxTime"));
                                jVar2.m26028b(jSONObjectOptJSONObject2.optInt("minTime"));
                                jVar2.m26033c(jSONObjectOptJSONObject2.optBoolean("mute"));
                                jVar2.m26030b(jSONObjectOptJSONObject2.optBoolean("autoPlay"));
                                JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject2.optJSONArray("adResponse");
                                i = i3;
                                ArrayList arrayList4 = new ArrayList();
                                boolean zM26000a = m26000a(jSONArrayOptJSONArray3);
                                ArrayList arrayList5 = arrayList3;
                                String str55 = RemoteMessageConst.NOTIFICATION;
                                ArrayList arrayList6 = arrayList4;
                                String str56 = "rewardedVideo";
                                str2 = str45;
                                String str57 = "complianceSensor";
                                if (zM26000a) {
                                    String str58 = "optimize";
                                    String str59 = "lpOptimize";
                                    int i4 = 0;
                                    while (i4 < jSONArrayOptJSONArray3.length()) {
                                        JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray3.optJSONObject(i4);
                                        if (jSONObjectOptJSONObject3 != null) {
                                            jSONArray2 = jSONArrayOptJSONArray3;
                                            d dVar = new d();
                                            i2 = i4;
                                            dVar.m25930c(jSONObjectOptJSONObject3.optString(C3770a.f5523y));
                                            dVar.m25920a(jSONObjectOptJSONObject3.optString("adid"));
                                            JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject3.optJSONArray("contentInfo");
                                            String str60 = str55;
                                            ArrayList arrayList7 = new ArrayList();
                                            String str61 = str57;
                                            if (m26000a(jSONArrayOptJSONArray4)) {
                                                str32 = str56;
                                                int i5 = 0;
                                                while (i5 < jSONArrayOptJSONArray4.length()) {
                                                    JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray4.optJSONObject(i5);
                                                    if (jSONObjectOptJSONObject4 != null) {
                                                        jSONArray4 = jSONArrayOptJSONArray4;
                                                        a aVar = new a();
                                                        str40 = str46;
                                                        aVar.m25801a(jSONObjectOptJSONObject4.optString("template"));
                                                        aVar.m25800a(EnumC6486p7.m23763a(jSONObjectOptJSONObject4.optInt("renderType")));
                                                        JSONArray jSONArrayOptJSONArray5 = jSONObjectOptJSONObject4.optJSONArray("adcontentSlot");
                                                        if (m26000a(jSONArrayOptJSONArray5)) {
                                                            ArrayList arrayList8 = new ArrayList();
                                                            str41 = str47;
                                                            str42 = str48;
                                                            int i6 = 0;
                                                            while (i6 < jSONArrayOptJSONArray5.length()) {
                                                                JSONObject jSONObjectOptJSONObject5 = jSONArrayOptJSONArray5.optJSONObject(i6);
                                                                if (jSONObjectOptJSONObject5 != null) {
                                                                    jSONArray5 = jSONArrayOptJSONArray5;
                                                                    f fVar = new f();
                                                                    str44 = str49;
                                                                    fVar.m25966b(jSONObjectOptJSONObject5.optString("md5"));
                                                                    fVar.m25965a(jSONObjectOptJSONObject5.optString("content"));
                                                                    arrayList8.add(fVar);
                                                                } else {
                                                                    jSONArray5 = jSONArrayOptJSONArray5;
                                                                    str44 = str49;
                                                                }
                                                                i6++;
                                                                jSONArrayOptJSONArray5 = jSONArray5;
                                                                str49 = str44;
                                                            }
                                                            str43 = str49;
                                                            aVar.m25802a(arrayList8);
                                                        } else {
                                                            str41 = str47;
                                                            str42 = str48;
                                                            str43 = str49;
                                                        }
                                                        arrayList7.add(aVar);
                                                    } else {
                                                        jSONArray4 = jSONArrayOptJSONArray4;
                                                        str40 = str46;
                                                        str41 = str47;
                                                        str42 = str48;
                                                        str43 = str49;
                                                    }
                                                    i5++;
                                                    jSONArrayOptJSONArray4 = jSONArray4;
                                                    str46 = str40;
                                                    str47 = str41;
                                                    str48 = str42;
                                                    str49 = str43;
                                                }
                                                str18 = str46;
                                                str19 = str47;
                                                str20 = str48;
                                                str31 = str49;
                                                dVar.m25926b(arrayList7);
                                            } else {
                                                str18 = str46;
                                                str19 = str47;
                                                str20 = str48;
                                                str31 = str49;
                                                str32 = str56;
                                            }
                                            JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject3.optJSONObject("adLogo");
                                            if (jSONObjectOptJSONObject6 != null) {
                                                c cVar = new c();
                                                cVar.m25899a(jSONObjectOptJSONObject6.optString("adLabel"));
                                                cVar.m25901b(jSONObjectOptJSONObject6.optString("adLabelUrl"));
                                                cVar.m25903c(jSONObjectOptJSONObject6.optString("sourceLabel"));
                                                cVar.m25905d(jSONObjectOptJSONObject6.optString("sourceUrl"));
                                                dVar.m25916a(cVar);
                                            }
                                            dVar.m25934e(jSONObjectOptJSONObject3.optString(C5255e.a.f18114h));
                                            if (jSONObjectOptJSONObject3.has("secondPrice")) {
                                                dVar.m25938g(jSONObjectOptJSONObject3.optString("secondPrice"));
                                            }
                                            b bVar = new b();
                                            JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject3.optJSONObject("interactInfo");
                                            if (jSONObjectOptJSONObject7 != null) {
                                                JSONArray jSONArrayOptJSONArray6 = jSONObjectOptJSONObject7.optJSONArray("thirdpartInfo");
                                                if (m26000a(jSONArrayOptJSONArray6)) {
                                                    ArrayList arrayList9 = new ArrayList();
                                                    for (int i7 = 0; i7 < jSONArrayOptJSONArray6.length(); i7++) {
                                                        JSONObject jSONObjectOptJSONObject8 = jSONArrayOptJSONArray6.optJSONObject(i7);
                                                        if (jSONObjectOptJSONObject8 != null) {
                                                            h hVar = new h();
                                                            hVar.m25982a(jSONObjectOptJSONObject8.optString(Constants.KEYS.EXPOSED_CLICK_URL_KEY));
                                                            hVar.m25997j(jSONObjectOptJSONObject8.optString("viewUrl"));
                                                            hVar.m25984b(jSONObjectOptJSONObject8.optString("convertUrl"));
                                                            hVar.m25986c(jSONObjectOptJSONObject8.optString(DAttrConstant.VIEW_EVENT_FINISH));
                                                            hVar.m25988d(jSONObjectOptJSONObject8.optString(MessageID.onPause));
                                                            hVar.m25990e(jSONObjectOptJSONObject8.optString("onRecover"));
                                                            hVar.m25992f(jSONObjectOptJSONObject8.optString("onStart"));
                                                            hVar.m25994g(jSONObjectOptJSONObject8.optString("percent25"));
                                                            hVar.m25995h(jSONObjectOptJSONObject8.optString("percent50"));
                                                            hVar.m25996i(jSONObjectOptJSONObject8.optString("percent75"));
                                                            arrayList9.add(hVar);
                                                        }
                                                    }
                                                    bVar.m25812a(arrayList9);
                                                }
                                                bVar.m25811a(jSONObjectOptJSONObject7.optString("apkName"));
                                                bVar.m25816b(jSONObjectOptJSONObject7.optString("appDesc"));
                                                bVar.m25833j(jSONObjectOptJSONObject7.optString("appVersion"));
                                                bVar.m25819c(jSONObjectOptJSONObject7.optString("appDeveloper"));
                                                bVar.m25825f(jSONObjectOptJSONObject7.optString("appPermissionsDesc"));
                                                bVar.m25827g(jSONObjectOptJSONObject7.optString("appPermissionsUrl"));
                                                bVar.m25829h(jSONObjectOptJSONObject7.optString("appPrivacyUrl"));
                                                bVar.m25823e(jSONObjectOptJSONObject7.optString("appIconURL"));
                                                bVar.m25835k(jSONObjectOptJSONObject7.optString("appintro"));
                                                bVar.m25821d(jSONObjectOptJSONObject7.optString("appDownloadURL"));
                                                bVar.m25831i(jSONObjectOptJSONObject7.optString("appStoreID"));
                                                bVar.m25839m(jSONObjectOptJSONObject7.optString("landingPageUrl"));
                                                bVar.m25837l(jSONObjectOptJSONObject7.optString("deeplinkUrl"));
                                                bVar.m25807a(jSONObjectOptJSONObject7.optInt("interactType"));
                                                bVar.m25847q(jSONObjectOptJSONObject7.optString("packageName"));
                                                bVar.m25813a(jSONObjectOptJSONObject7.optBoolean("useBuiltInBrow"));
                                                bVar.m25818c(jSONObjectOptJSONObject7.optInt("openExternal"));
                                                JSONObject jSONObjectOptJSONObject9 = jSONObjectOptJSONObject7.optJSONObject("followTrackExt");
                                                b.C25948b c25948b = new b.C25948b();
                                                if (jSONObjectOptJSONObject9 != null) {
                                                    c25948b.m25883l(m26001b(jSONObjectOptJSONObject9.optJSONArray("open")));
                                                    c25948b.m25864b(m26001b(jSONObjectOptJSONObject9.optJSONArray("beginDownload")));
                                                    c25948b.m25874g(m26001b(jSONObjectOptJSONObject9.optJSONArray(Constants.Stage.DOWNLOAD)));
                                                    c25948b.m25866c(m26001b(jSONObjectOptJSONObject9.optJSONArray("beginInstall")));
                                                    c25948b.m25880j(m26001b(jSONObjectOptJSONObject9.optJSONArray("install")));
                                                    c25948b.m25862a(m26001b(jSONObjectOptJSONObject9.optJSONArray("active")));
                                                    c25948b.m25868d(m26001b(jSONObjectOptJSONObject9.optJSONArray("close")));
                                                    c25948b.m25889r(m26001b(jSONObjectOptJSONObject9.optJSONArray("showSlide")));
                                                    c25948b.m25885n(m26001b(jSONObjectOptJSONObject9.optJSONArray("pageClose")));
                                                    c25948b.m25886o(m26001b(jSONObjectOptJSONObject9.optJSONArray("pageLoad")));
                                                    c25948b.m25884m(m26001b(jSONObjectOptJSONObject9.optJSONArray("pageAction")));
                                                    c25948b.m25872f(m26001b(jSONObjectOptJSONObject9.optJSONArray("deepLinkSuccess")));
                                                    c25948b.m25888q(m26001b(jSONObjectOptJSONObject9.optJSONArray("realDeepLinkSuccess")));
                                                    c25948b.m25870e(m26001b(jSONObjectOptJSONObject9.optJSONArray("deepLinkFail")));
                                                    c25948b.m25876h(m26001b(jSONObjectOptJSONObject9.optJSONArray("dpAppInstalled")));
                                                    c25948b.m25878i(m26001b(jSONObjectOptJSONObject9.optJSONArray("dpAppNotInstalled")));
                                                    bVar.m25809a(c25948b);
                                                    c25948b.m25887p(m26001b(jSONObjectOptJSONObject9.optJSONArray("realDeepLinkFail")));
                                                    c25948b.m25882k(m26001b(jSONObjectOptJSONObject9.optJSONArray("miniProgramOpen")));
                                                }
                                                JSONObject jSONObjectOptJSONObject10 = jSONObjectOptJSONObject7.optJSONObject("videoTrackExt");
                                                b.c cVar2 = new b.c();
                                                if (jSONObjectOptJSONObject10 != null) {
                                                    cVar2.m25895f(m26001b(jSONObjectOptJSONObject10.optJSONArray("start")));
                                                    cVar2.m25893d(m26001b(jSONObjectOptJSONObject10.optJSONArray("pause")));
                                                    cVar2.m25891b(m26001b(jSONObjectOptJSONObject10.optJSONArray(AtomString.ATOM_continue)));
                                                    cVar2.m25892c(m26001b(jSONObjectOptJSONObject10.optJSONArray("exit")));
                                                    cVar2.m25890a(m26001b(jSONObjectOptJSONObject10.optJSONArray("complete")));
                                                    JSONArray jSONArrayOptJSONArray7 = jSONObjectOptJSONObject10.optJSONArray("showTrack");
                                                    ArrayList arrayList10 = new ArrayList();
                                                    if (m26000a(jSONArrayOptJSONArray7)) {
                                                        int i8 = 0;
                                                        while (i8 < jSONArrayOptJSONArray7.length()) {
                                                            JSONObject jSONObjectOptJSONObject11 = jSONArrayOptJSONArray7.optJSONObject(i8);
                                                            if (jSONObjectOptJSONObject11 != null) {
                                                                b.c.a aVar2 = new b.c.a();
                                                                jSONArray3 = jSONArrayOptJSONArray7;
                                                                aVar2.m25896a(jSONObjectOptJSONObject11.optInt("t"));
                                                                aVar2.m25897a(m26001b(jSONObjectOptJSONObject11.optJSONArray("url")));
                                                                arrayList10.add(aVar2);
                                                            } else {
                                                                jSONArray3 = jSONArrayOptJSONArray7;
                                                            }
                                                            i8++;
                                                            jSONArrayOptJSONArray7 = jSONArray3;
                                                        }
                                                        cVar2.m25894e(arrayList10);
                                                    }
                                                    bVar.m25810a(cVar2);
                                                }
                                                try {
                                                    if (jSONObjectOptJSONObject7.has("ext")) {
                                                        JSONObject jSONObject2 = jSONObjectOptJSONObject7.getJSONObject("ext");
                                                        b.a aVar3 = new b.a();
                                                        if (jSONObject2 != null) {
                                                            if (jSONObject2.has("canJumpStore")) {
                                                                aVar3.m25856a(jSONObject2.optInt("canJumpStore"));
                                                            }
                                                            if (jSONObject2.has("isCloseConfirm")) {
                                                                aVar3.m25858b(jSONObject2.optInt("isCloseConfirm"));
                                                            }
                                                            if (jSONObject2.has(str50)) {
                                                                aVar3.m25860c(jSONObject2.optInt(str50));
                                                            }
                                                            bVar.m25808a(aVar3);
                                                        }
                                                    }
                                                } catch (JSONException e) {
                                                    e.printStackTrace();
                                                }
                                                bVar.m25843o(jSONObjectOptJSONObject7.optString("miniProgramId"));
                                                bVar.m25845p(jSONObjectOptJSONObject7.optString("miniProgramPath"));
                                                bVar.m25841n(jSONObjectOptJSONObject7.optString("miniProgramExt"));
                                                bVar.m25849r(jSONObjectOptJSONObject7.optString("wechat_canvas"));
                                                bVar.m25815b(jSONObjectOptJSONObject7.optInt("isMiniProgram"));
                                                dVar.m25915a(bVar);
                                            }
                                            String str62 = str31;
                                            try {
                                            } catch (Exception e2) {
                                                e = e2;
                                                str21 = str62;
                                                str22 = str51;
                                                str26 = str59;
                                                str23 = str58;
                                                str24 = str60;
                                                str25 = str32;
                                                str17 = str61;
                                            }
                                            if (jSONObjectOptJSONObject3.has(str62)) {
                                                try {
                                                    JSONObject jSONObjectOptJSONObject12 = jSONObjectOptJSONObject3.optJSONObject(str62);
                                                    if (jSONObjectOptJSONObject12 != null) {
                                                        e eVar = new e();
                                                        str33 = str20;
                                                        try {
                                                            if (jSONObjectOptJSONObject12.has(str33)) {
                                                                try {
                                                                    eVar.m25960a(jSONObjectOptJSONObject12.optBoolean(str33));
                                                                } catch (Exception e3) {
                                                                    exc = e3;
                                                                    str21 = str62;
                                                                    str20 = str33;
                                                                    str22 = str51;
                                                                    str26 = str59;
                                                                    str23 = str58;
                                                                    str24 = str60;
                                                                    str25 = str32;
                                                                    str17 = str61;
                                                                    str27 = str50;
                                                                    String str63 = str53;
                                                                    str28 = str52;
                                                                    str29 = str54;
                                                                    str30 = str63;
                                                                    exc.printStackTrace();
                                                                    if (jSONObjectOptJSONObject3.has("expireSec")) {
                                                                    }
                                                                    dVar.m25936f(jSONObjectOptJSONObject3.optString("requestUUID"));
                                                                    dVar.m25932d(jSONObjectOptJSONObject3.optString("orderId"));
                                                                    dVar.m25925b(jSONObjectOptJSONObject3.optString("adxCrid"));
                                                                    arrayList2 = arrayList6;
                                                                    arrayList2.add(dVar);
                                                                    arrayList6 = arrayList2;
                                                                    str51 = str22;
                                                                    str58 = str23;
                                                                    str50 = str27;
                                                                    str46 = str18;
                                                                    str47 = str19;
                                                                    str48 = str20;
                                                                    str49 = str21;
                                                                    str59 = str26;
                                                                    str56 = str25;
                                                                    str55 = str24;
                                                                    str57 = str17;
                                                                    i4 = i2 + 1;
                                                                    jSONArrayOptJSONArray3 = jSONArray2;
                                                                    String str64 = str30;
                                                                    str54 = str29;
                                                                    str52 = str28;
                                                                    str53 = str64;
                                                                }
                                                            }
                                                            str34 = str19;
                                                            try {
                                                                if (jSONObjectOptJSONObject12.has(str34)) {
                                                                    try {
                                                                        eVar.m25962b(jSONObjectOptJSONObject12.optDouble(str34));
                                                                    } catch (Exception e4) {
                                                                        e = e4;
                                                                        str21 = str62;
                                                                        str20 = str33;
                                                                        str19 = str34;
                                                                        str22 = str51;
                                                                        str26 = str59;
                                                                        str23 = str58;
                                                                        str24 = str60;
                                                                        str25 = str32;
                                                                        str17 = str61;
                                                                        exc = e;
                                                                        str27 = str50;
                                                                        String str632 = str53;
                                                                        str28 = str52;
                                                                        str29 = str54;
                                                                        str30 = str632;
                                                                        exc.printStackTrace();
                                                                        if (jSONObjectOptJSONObject3.has("expireSec")) {
                                                                        }
                                                                        dVar.m25936f(jSONObjectOptJSONObject3.optString("requestUUID"));
                                                                        dVar.m25932d(jSONObjectOptJSONObject3.optString("orderId"));
                                                                        dVar.m25925b(jSONObjectOptJSONObject3.optString("adxCrid"));
                                                                        arrayList2 = arrayList6;
                                                                        arrayList2.add(dVar);
                                                                        arrayList6 = arrayList2;
                                                                        str51 = str22;
                                                                        str58 = str23;
                                                                        str50 = str27;
                                                                        str46 = str18;
                                                                        str47 = str19;
                                                                        str48 = str20;
                                                                        str49 = str21;
                                                                        str59 = str26;
                                                                        str56 = str25;
                                                                        str55 = str24;
                                                                        str57 = str17;
                                                                        i4 = i2 + 1;
                                                                        jSONArrayOptJSONArray3 = jSONArray2;
                                                                        String str642 = str30;
                                                                        str54 = str29;
                                                                        str52 = str28;
                                                                        str53 = str642;
                                                                    }
                                                                }
                                                                str35 = str18;
                                                                try {
                                                                    if (jSONObjectOptJSONObject12.has(str35)) {
                                                                        str21 = str62;
                                                                        try {
                                                                            eVar.m25959a(jSONObjectOptJSONObject12.optDouble(str35));
                                                                        } catch (Exception e5) {
                                                                            e = e5;
                                                                            str20 = str33;
                                                                            str19 = str34;
                                                                            str18 = str35;
                                                                            str22 = str51;
                                                                            str26 = str59;
                                                                            str23 = str58;
                                                                            str24 = str60;
                                                                            str25 = str32;
                                                                            str17 = str61;
                                                                            exc = e;
                                                                            str27 = str50;
                                                                            String str6322 = str53;
                                                                            str28 = str52;
                                                                            str29 = str54;
                                                                            str30 = str6322;
                                                                            exc.printStackTrace();
                                                                            if (jSONObjectOptJSONObject3.has("expireSec")) {
                                                                            }
                                                                            dVar.m25936f(jSONObjectOptJSONObject3.optString("requestUUID"));
                                                                            dVar.m25932d(jSONObjectOptJSONObject3.optString("orderId"));
                                                                            dVar.m25925b(jSONObjectOptJSONObject3.optString("adxCrid"));
                                                                            arrayList2 = arrayList6;
                                                                            arrayList2.add(dVar);
                                                                            arrayList6 = arrayList2;
                                                                            str51 = str22;
                                                                            str58 = str23;
                                                                            str50 = str27;
                                                                            str46 = str18;
                                                                            str47 = str19;
                                                                            str48 = str20;
                                                                            str49 = str21;
                                                                            str59 = str26;
                                                                            str56 = str25;
                                                                            str55 = str24;
                                                                            str57 = str17;
                                                                            i4 = i2 + 1;
                                                                            jSONArrayOptJSONArray3 = jSONArray2;
                                                                            String str6422 = str30;
                                                                            str54 = str29;
                                                                            str52 = str28;
                                                                            str53 = str6422;
                                                                        }
                                                                    } else {
                                                                        str21 = str62;
                                                                    }
                                                                    dVar.m25917a(eVar);
                                                                } catch (Exception e6) {
                                                                    e = e6;
                                                                    str21 = str62;
                                                                }
                                                            } catch (Exception e7) {
                                                                e = e7;
                                                                str21 = str62;
                                                            }
                                                        } catch (Exception e8) {
                                                            e = e8;
                                                            str21 = str62;
                                                            str20 = str33;
                                                        }
                                                    } else {
                                                        str21 = str62;
                                                        str35 = str18;
                                                        str34 = str19;
                                                        str33 = str20;
                                                    }
                                                    str17 = str61;
                                                    try {
                                                    } catch (Exception e9) {
                                                        e = e9;
                                                        str20 = str33;
                                                        str19 = str34;
                                                        str18 = str35;
                                                        str22 = str51;
                                                        str26 = str59;
                                                        str23 = str58;
                                                        str24 = str60;
                                                        str25 = str32;
                                                    }
                                                } catch (Exception e10) {
                                                    e = e10;
                                                    str21 = str62;
                                                }
                                                if (jSONObjectOptJSONObject3.has(str17)) {
                                                    try {
                                                        C6780y5 c6780y5M25788p2 = AbstractC6776y1.m25788p(jSONObjectOptJSONObject3.optJSONObject(str17));
                                                        if (c6780y5M25788p2 != null) {
                                                            dVar.m25918a(c6780y5M25788p2);
                                                        }
                                                        str25 = str32;
                                                        try {
                                                        } catch (Exception e11) {
                                                            e = e11;
                                                            str20 = str33;
                                                            str19 = str34;
                                                            str18 = str35;
                                                            str22 = str51;
                                                            str26 = str59;
                                                            str23 = str58;
                                                            str24 = str60;
                                                        }
                                                    } catch (Exception e12) {
                                                        e = e12;
                                                        str20 = str33;
                                                        str19 = str34;
                                                        str18 = str35;
                                                        str22 = str51;
                                                        str26 = str59;
                                                        str23 = str58;
                                                        str24 = str60;
                                                        str25 = str32;
                                                        exc = e;
                                                        str27 = str50;
                                                        String str63222 = str53;
                                                        str28 = str52;
                                                        str29 = str54;
                                                        str30 = str63222;
                                                        exc.printStackTrace();
                                                        if (jSONObjectOptJSONObject3.has("expireSec")) {
                                                        }
                                                        dVar.m25936f(jSONObjectOptJSONObject3.optString("requestUUID"));
                                                        dVar.m25932d(jSONObjectOptJSONObject3.optString("orderId"));
                                                        dVar.m25925b(jSONObjectOptJSONObject3.optString("adxCrid"));
                                                        arrayList2 = arrayList6;
                                                        arrayList2.add(dVar);
                                                        arrayList6 = arrayList2;
                                                        str51 = str22;
                                                        str58 = str23;
                                                        str50 = str27;
                                                        str46 = str18;
                                                        str47 = str19;
                                                        str48 = str20;
                                                        str49 = str21;
                                                        str59 = str26;
                                                        str56 = str25;
                                                        str55 = str24;
                                                        str57 = str17;
                                                        i4 = i2 + 1;
                                                        jSONArrayOptJSONArray3 = jSONArray2;
                                                        String str64222 = str30;
                                                        str54 = str29;
                                                        str52 = str28;
                                                        str53 = str64222;
                                                    }
                                                    if (!jSONObjectOptJSONObject3.has(str25)) {
                                                        try {
                                                            C6373lm c6373lmM25795w2 = AbstractC6776y1.m25795w(jSONObjectOptJSONObject3.optJSONObject(str25));
                                                            if (c6373lmM25795w2 != null) {
                                                                dVar.m25910a(c6373lmM25795w2);
                                                            }
                                                            str24 = str60;
                                                            try {
                                                            } catch (Exception e13) {
                                                                e = e13;
                                                                str20 = str33;
                                                                str19 = str34;
                                                                str18 = str35;
                                                                str22 = str51;
                                                                str26 = str59;
                                                                str23 = str58;
                                                            }
                                                        } catch (Exception e14) {
                                                            e = e14;
                                                            str20 = str33;
                                                            str19 = str34;
                                                            str18 = str35;
                                                            str22 = str51;
                                                            str26 = str59;
                                                            str23 = str58;
                                                            str24 = str60;
                                                            exc = e;
                                                            str27 = str50;
                                                            String str632222 = str53;
                                                            str28 = str52;
                                                            str29 = str54;
                                                            str30 = str632222;
                                                            exc.printStackTrace();
                                                            if (jSONObjectOptJSONObject3.has("expireSec")) {
                                                            }
                                                            dVar.m25936f(jSONObjectOptJSONObject3.optString("requestUUID"));
                                                            dVar.m25932d(jSONObjectOptJSONObject3.optString("orderId"));
                                                            dVar.m25925b(jSONObjectOptJSONObject3.optString("adxCrid"));
                                                            arrayList2 = arrayList6;
                                                            arrayList2.add(dVar);
                                                            arrayList6 = arrayList2;
                                                            str51 = str22;
                                                            str58 = str23;
                                                            str50 = str27;
                                                            str46 = str18;
                                                            str47 = str19;
                                                            str48 = str20;
                                                            str49 = str21;
                                                            str59 = str26;
                                                            str56 = str25;
                                                            str55 = str24;
                                                            str57 = str17;
                                                            i4 = i2 + 1;
                                                            jSONArrayOptJSONArray3 = jSONArray2;
                                                            String str642222 = str30;
                                                            str54 = str29;
                                                            str52 = str28;
                                                            str53 = str642222;
                                                        }
                                                        if (!jSONObjectOptJSONObject3.has(str24)) {
                                                            try {
                                                                C6442nj c6442njM25791s3 = AbstractC6776y1.m25791s(jSONObjectOptJSONObject3.optJSONObject(str24));
                                                                if (c6442njM25791s3 != null) {
                                                                    dVar.m25911a(c6442njM25791s3);
                                                                }
                                                                str23 = str58;
                                                                try {
                                                                    if (jSONObjectOptJSONObject3.has(str23)) {
                                                                        try {
                                                                            C6823zk c6823zkM25793u2 = AbstractC6776y1.m25793u(jSONObjectOptJSONObject3.optJSONObject(str23));
                                                                            if (c6823zkM25793u2 != null) {
                                                                                dVar.m25919a(c6823zkM25793u2);
                                                                            }
                                                                        } catch (Exception e15) {
                                                                            e = e15;
                                                                            str20 = str33;
                                                                            str19 = str34;
                                                                            str18 = str35;
                                                                            str22 = str51;
                                                                            str26 = str59;
                                                                            exc = e;
                                                                            str27 = str50;
                                                                            String str6322222 = str53;
                                                                            str28 = str52;
                                                                            str29 = str54;
                                                                            str30 = str6322222;
                                                                            exc.printStackTrace();
                                                                            if (jSONObjectOptJSONObject3.has("expireSec")) {
                                                                            }
                                                                            dVar.m25936f(jSONObjectOptJSONObject3.optString("requestUUID"));
                                                                            dVar.m25932d(jSONObjectOptJSONObject3.optString("orderId"));
                                                                            dVar.m25925b(jSONObjectOptJSONObject3.optString("adxCrid"));
                                                                            arrayList2 = arrayList6;
                                                                            arrayList2.add(dVar);
                                                                            arrayList6 = arrayList2;
                                                                            str51 = str22;
                                                                            str58 = str23;
                                                                            str50 = str27;
                                                                            str46 = str18;
                                                                            str47 = str19;
                                                                            str48 = str20;
                                                                            str49 = str21;
                                                                            str59 = str26;
                                                                            str56 = str25;
                                                                            str55 = str24;
                                                                            str57 = str17;
                                                                            i4 = i2 + 1;
                                                                            jSONArrayOptJSONArray3 = jSONArray2;
                                                                            String str6422222 = str30;
                                                                            str54 = str29;
                                                                            str52 = str28;
                                                                            str53 = str6422222;
                                                                        }
                                                                    }
                                                                    str26 = str59;
                                                                    try {
                                                                        if (jSONObjectOptJSONObject3.has(str26)) {
                                                                            str20 = str33;
                                                                        } else {
                                                                            try {
                                                                                str20 = str33;
                                                                            } catch (Exception e16) {
                                                                                e = e16;
                                                                                str20 = str33;
                                                                            }
                                                                            try {
                                                                                C6524qh c6524qhM25789q2 = AbstractC6776y1.m25789q(jSONObjectOptJSONObject3.optJSONObject(str26));
                                                                                if (c6524qhM25789q2 != null) {
                                                                                    dVar.m25912a(c6524qhM25789q2);
                                                                                }
                                                                            } catch (Exception e17) {
                                                                                e = e17;
                                                                                str19 = str34;
                                                                                str18 = str35;
                                                                                str27 = str50;
                                                                                str22 = str51;
                                                                                exc = e;
                                                                                String str63222222 = str53;
                                                                                str28 = str52;
                                                                                str29 = str54;
                                                                                str30 = str63222222;
                                                                                exc.printStackTrace();
                                                                                if (jSONObjectOptJSONObject3.has("expireSec")) {
                                                                                }
                                                                                dVar.m25936f(jSONObjectOptJSONObject3.optString("requestUUID"));
                                                                                dVar.m25932d(jSONObjectOptJSONObject3.optString("orderId"));
                                                                                dVar.m25925b(jSONObjectOptJSONObject3.optString("adxCrid"));
                                                                                arrayList2 = arrayList6;
                                                                                arrayList2.add(dVar);
                                                                                arrayList6 = arrayList2;
                                                                                str51 = str22;
                                                                                str58 = str23;
                                                                                str50 = str27;
                                                                                str46 = str18;
                                                                                str47 = str19;
                                                                                str48 = str20;
                                                                                str49 = str21;
                                                                                str59 = str26;
                                                                                str56 = str25;
                                                                                str55 = str24;
                                                                                str57 = str17;
                                                                                i4 = i2 + 1;
                                                                                jSONArrayOptJSONArray3 = jSONArray2;
                                                                                String str64222222 = str30;
                                                                                str54 = str29;
                                                                                str52 = str28;
                                                                                str53 = str64222222;
                                                                            }
                                                                        }
                                                                        str36 = str2;
                                                                    } catch (Exception e18) {
                                                                        e = e18;
                                                                        str20 = str33;
                                                                    }
                                                                } catch (Exception e19) {
                                                                    e = e19;
                                                                    str20 = str33;
                                                                    str19 = str34;
                                                                    str18 = str35;
                                                                    str22 = str51;
                                                                    str26 = str59;
                                                                    str27 = str50;
                                                                    String str65 = str53;
                                                                    str28 = str52;
                                                                    str29 = str54;
                                                                    str30 = str65;
                                                                    exc = e;
                                                                    exc.printStackTrace();
                                                                    if (jSONObjectOptJSONObject3.has("expireSec")) {
                                                                    }
                                                                    dVar.m25936f(jSONObjectOptJSONObject3.optString("requestUUID"));
                                                                    dVar.m25932d(jSONObjectOptJSONObject3.optString("orderId"));
                                                                    dVar.m25925b(jSONObjectOptJSONObject3.optString("adxCrid"));
                                                                    arrayList2 = arrayList6;
                                                                    arrayList2.add(dVar);
                                                                    arrayList6 = arrayList2;
                                                                    str51 = str22;
                                                                    str58 = str23;
                                                                    str50 = str27;
                                                                    str46 = str18;
                                                                    str47 = str19;
                                                                    str48 = str20;
                                                                    str49 = str21;
                                                                    str59 = str26;
                                                                    str56 = str25;
                                                                    str55 = str24;
                                                                    str57 = str17;
                                                                    i4 = i2 + 1;
                                                                    jSONArrayOptJSONArray3 = jSONArray2;
                                                                    String str642222222 = str30;
                                                                    str54 = str29;
                                                                    str52 = str28;
                                                                    str53 = str642222222;
                                                                }
                                                            } catch (Exception e20) {
                                                                e = e20;
                                                                str20 = str33;
                                                                str19 = str34;
                                                                str18 = str35;
                                                                str22 = str51;
                                                                str26 = str59;
                                                                str23 = str58;
                                                                exc = e;
                                                                str27 = str50;
                                                                String str632222222 = str53;
                                                                str28 = str52;
                                                                str29 = str54;
                                                                str30 = str632222222;
                                                                exc.printStackTrace();
                                                                if (jSONObjectOptJSONObject3.has("expireSec")) {
                                                                }
                                                                dVar.m25936f(jSONObjectOptJSONObject3.optString("requestUUID"));
                                                                dVar.m25932d(jSONObjectOptJSONObject3.optString("orderId"));
                                                                dVar.m25925b(jSONObjectOptJSONObject3.optString("adxCrid"));
                                                                arrayList2 = arrayList6;
                                                                arrayList2.add(dVar);
                                                                arrayList6 = arrayList2;
                                                                str51 = str22;
                                                                str58 = str23;
                                                                str50 = str27;
                                                                str46 = str18;
                                                                str47 = str19;
                                                                str48 = str20;
                                                                str49 = str21;
                                                                str59 = str26;
                                                                str56 = str25;
                                                                str55 = str24;
                                                                str57 = str17;
                                                                i4 = i2 + 1;
                                                                jSONArrayOptJSONArray3 = jSONArray2;
                                                                String str6422222222 = str30;
                                                                str54 = str29;
                                                                str52 = str28;
                                                                str53 = str6422222222;
                                                            }
                                                            try {
                                                                if (jSONObjectOptJSONObject3.has(str36)) {
                                                                    str19 = str34;
                                                                } else {
                                                                    str19 = str34;
                                                                    try {
                                                                        dVar.m25929c(jSONObjectOptJSONObject3.optInt(str36));
                                                                    } catch (Exception e21) {
                                                                        exc = e21;
                                                                        str2 = str36;
                                                                        str18 = str35;
                                                                        str27 = str50;
                                                                        str22 = str51;
                                                                        String str6322222222 = str53;
                                                                        str28 = str52;
                                                                        str29 = str54;
                                                                        str30 = str6322222222;
                                                                        exc.printStackTrace();
                                                                        if (jSONObjectOptJSONObject3.has("expireSec")) {
                                                                        }
                                                                        dVar.m25936f(jSONObjectOptJSONObject3.optString("requestUUID"));
                                                                        dVar.m25932d(jSONObjectOptJSONObject3.optString("orderId"));
                                                                        dVar.m25925b(jSONObjectOptJSONObject3.optString("adxCrid"));
                                                                        arrayList2 = arrayList6;
                                                                        arrayList2.add(dVar);
                                                                        arrayList6 = arrayList2;
                                                                        str51 = str22;
                                                                        str58 = str23;
                                                                        str50 = str27;
                                                                        str46 = str18;
                                                                        str47 = str19;
                                                                        str48 = str20;
                                                                        str49 = str21;
                                                                        str59 = str26;
                                                                        str56 = str25;
                                                                        str55 = str24;
                                                                        str57 = str17;
                                                                        i4 = i2 + 1;
                                                                        jSONArrayOptJSONArray3 = jSONArray2;
                                                                        String str64222222222 = str30;
                                                                        str54 = str29;
                                                                        str52 = str28;
                                                                        str53 = str64222222222;
                                                                    }
                                                                }
                                                                str37 = str54;
                                                                try {
                                                                    if (jSONObjectOptJSONObject3.has(str37)) {
                                                                        str2 = str36;
                                                                    } else {
                                                                        str2 = str36;
                                                                        try {
                                                                            C6641un c6641unM25796x = AbstractC6776y1.m25796x(jSONObjectOptJSONObject3.optJSONObject(str37));
                                                                            if (c6641unM25796x != null) {
                                                                                dVar.m25913a(c6641unM25796x);
                                                                            }
                                                                        } catch (Exception e22) {
                                                                            e = e22;
                                                                            str18 = str35;
                                                                            str27 = str50;
                                                                            str22 = str51;
                                                                            str30 = str53;
                                                                            str28 = str52;
                                                                            str29 = str37;
                                                                            exc = e;
                                                                            exc.printStackTrace();
                                                                            if (jSONObjectOptJSONObject3.has("expireSec")) {
                                                                            }
                                                                            dVar.m25936f(jSONObjectOptJSONObject3.optString("requestUUID"));
                                                                            dVar.m25932d(jSONObjectOptJSONObject3.optString("orderId"));
                                                                            dVar.m25925b(jSONObjectOptJSONObject3.optString("adxCrid"));
                                                                            arrayList2 = arrayList6;
                                                                            arrayList2.add(dVar);
                                                                            arrayList6 = arrayList2;
                                                                            str51 = str22;
                                                                            str58 = str23;
                                                                            str50 = str27;
                                                                            str46 = str18;
                                                                            str47 = str19;
                                                                            str48 = str20;
                                                                            str49 = str21;
                                                                            str59 = str26;
                                                                            str56 = str25;
                                                                            str55 = str24;
                                                                            str57 = str17;
                                                                            i4 = i2 + 1;
                                                                            jSONArrayOptJSONArray3 = jSONArray2;
                                                                            String str642222222222 = str30;
                                                                            str54 = str29;
                                                                            str52 = str28;
                                                                            str53 = str642222222222;
                                                                        }
                                                                    }
                                                                    str38 = str53;
                                                                    try {
                                                                        if (jSONObjectOptJSONObject3.has(str38)) {
                                                                            str30 = str38;
                                                                        } else {
                                                                            str30 = str38;
                                                                            try {
                                                                                C6205fl c6205flM25794v = AbstractC6776y1.m25794v(jSONObjectOptJSONObject3.optJSONObject(str38));
                                                                                if (c6205flM25794v != null) {
                                                                                    dVar.m25909a(c6205flM25794v);
                                                                                }
                                                                            } catch (Exception e23) {
                                                                                e = e23;
                                                                                str18 = str35;
                                                                                str27 = str50;
                                                                                str22 = str51;
                                                                                str28 = str52;
                                                                                str29 = str37;
                                                                                exc = e;
                                                                                exc.printStackTrace();
                                                                                if (jSONObjectOptJSONObject3.has("expireSec")) {
                                                                                }
                                                                                dVar.m25936f(jSONObjectOptJSONObject3.optString("requestUUID"));
                                                                                dVar.m25932d(jSONObjectOptJSONObject3.optString("orderId"));
                                                                                dVar.m25925b(jSONObjectOptJSONObject3.optString("adxCrid"));
                                                                                arrayList2 = arrayList6;
                                                                                arrayList2.add(dVar);
                                                                                arrayList6 = arrayList2;
                                                                                str51 = str22;
                                                                                str58 = str23;
                                                                                str50 = str27;
                                                                                str46 = str18;
                                                                                str47 = str19;
                                                                                str48 = str20;
                                                                                str49 = str21;
                                                                                str59 = str26;
                                                                                str56 = str25;
                                                                                str55 = str24;
                                                                                str57 = str17;
                                                                                i4 = i2 + 1;
                                                                                jSONArrayOptJSONArray3 = jSONArray2;
                                                                                String str6422222222222 = str30;
                                                                                str54 = str29;
                                                                                str52 = str28;
                                                                                str53 = str6422222222222;
                                                                            }
                                                                        }
                                                                        str39 = str52;
                                                                        try {
                                                                        } catch (Exception e24) {
                                                                            e = e24;
                                                                            str28 = str39;
                                                                            str29 = str37;
                                                                            str18 = str35;
                                                                            str27 = str50;
                                                                            str22 = str51;
                                                                        }
                                                                    } catch (Exception e25) {
                                                                        e = e25;
                                                                        str30 = str38;
                                                                    }
                                                                } catch (Exception e26) {
                                                                    e = e26;
                                                                    str2 = str36;
                                                                }
                                                            } catch (Exception e27) {
                                                                e = e27;
                                                                str2 = str36;
                                                                str19 = str34;
                                                                str18 = str35;
                                                                str27 = str50;
                                                                str22 = str51;
                                                                String str652 = str53;
                                                                str28 = str52;
                                                                str29 = str54;
                                                                str30 = str652;
                                                                exc = e;
                                                                exc.printStackTrace();
                                                                if (jSONObjectOptJSONObject3.has("expireSec")) {
                                                                }
                                                                dVar.m25936f(jSONObjectOptJSONObject3.optString("requestUUID"));
                                                                dVar.m25932d(jSONObjectOptJSONObject3.optString("orderId"));
                                                                dVar.m25925b(jSONObjectOptJSONObject3.optString("adxCrid"));
                                                                arrayList2 = arrayList6;
                                                                arrayList2.add(dVar);
                                                                arrayList6 = arrayList2;
                                                                str51 = str22;
                                                                str58 = str23;
                                                                str50 = str27;
                                                                str46 = str18;
                                                                str47 = str19;
                                                                str48 = str20;
                                                                str49 = str21;
                                                                str59 = str26;
                                                                str56 = str25;
                                                                str55 = str24;
                                                                str57 = str17;
                                                                i4 = i2 + 1;
                                                                jSONArrayOptJSONArray3 = jSONArray2;
                                                                String str64222222222222 = str30;
                                                                str54 = str29;
                                                                str52 = str28;
                                                                str53 = str64222222222222;
                                                            }
                                                            if (jSONObjectOptJSONObject3.has(str39)) {
                                                                str28 = str39;
                                                                str29 = str37;
                                                            } else {
                                                                str29 = str37;
                                                                try {
                                                                    jSONArrayOptJSONArray = jSONObjectOptJSONObject3.optJSONArray(str39);
                                                                } catch (Exception e28) {
                                                                    e = e28;
                                                                    str28 = str39;
                                                                }
                                                                if (m26000a(jSONArrayOptJSONArray)) {
                                                                    str28 = str39;
                                                                    try {
                                                                        ArrayList arrayList11 = new ArrayList();
                                                                        str18 = str35;
                                                                        str27 = str50;
                                                                        for (int i9 = 0; i9 < jSONArrayOptJSONArray.length(); i9++) {
                                                                            try {
                                                                                C6133d5 c6133d5M25786n = AbstractC6776y1.m25786n(jSONArrayOptJSONArray.optJSONObject(i9));
                                                                                if (c6133d5M25786n != null) {
                                                                                    arrayList11.add(c6133d5M25786n);
                                                                                }
                                                                            } catch (Exception e29) {
                                                                                e = e29;
                                                                                exc = e;
                                                                                str22 = str51;
                                                                                exc.printStackTrace();
                                                                            }
                                                                        }
                                                                        if (arrayList11.size() > 0) {
                                                                            dVar.m25921a(arrayList11);
                                                                        }
                                                                        str22 = str51;
                                                                        if (jSONObjectOptJSONObject3.has(str22) && (c6767xkM25792t = AbstractC6776y1.m25792t(jSONObjectOptJSONObject3.optJSONObject(str22))) != null) {
                                                                            dVar.m25914a(c6767xkM25792t);
                                                                        }
                                                                        if (jSONObjectOptJSONObject3.has("closeMaterialInfo")) {
                                                                            dVar.m25908a(jSONObjectOptJSONObject3.optInt("closeMaterialInfo"));
                                                                        }
                                                                    } catch (Exception e30) {
                                                                        e = e30;
                                                                        str18 = str35;
                                                                        str27 = str50;
                                                                        exc = e;
                                                                        str22 = str51;
                                                                        exc.printStackTrace();
                                                                        if (jSONObjectOptJSONObject3.has("expireSec")) {
                                                                        }
                                                                        dVar.m25936f(jSONObjectOptJSONObject3.optString("requestUUID"));
                                                                        dVar.m25932d(jSONObjectOptJSONObject3.optString("orderId"));
                                                                        dVar.m25925b(jSONObjectOptJSONObject3.optString("adxCrid"));
                                                                        arrayList2 = arrayList6;
                                                                        arrayList2.add(dVar);
                                                                        arrayList6 = arrayList2;
                                                                        str51 = str22;
                                                                        str58 = str23;
                                                                        str50 = str27;
                                                                        str46 = str18;
                                                                        str47 = str19;
                                                                        str48 = str20;
                                                                        str49 = str21;
                                                                        str59 = str26;
                                                                        str56 = str25;
                                                                        str55 = str24;
                                                                        str57 = str17;
                                                                        i4 = i2 + 1;
                                                                        jSONArrayOptJSONArray3 = jSONArray2;
                                                                        String str642222222222222 = str30;
                                                                        str54 = str29;
                                                                        str52 = str28;
                                                                        str53 = str642222222222222;
                                                                    }
                                                                    if (jSONObjectOptJSONObject3.has("expireSec")) {
                                                                        dVar.m25924b(jSONObjectOptJSONObject3.optInt("expireSec"));
                                                                    }
                                                                    dVar.m25936f(jSONObjectOptJSONObject3.optString("requestUUID"));
                                                                    dVar.m25932d(jSONObjectOptJSONObject3.optString("orderId"));
                                                                    dVar.m25925b(jSONObjectOptJSONObject3.optString("adxCrid"));
                                                                    arrayList2 = arrayList6;
                                                                    arrayList2.add(dVar);
                                                                } else {
                                                                    str28 = str39;
                                                                }
                                                            }
                                                            str18 = str35;
                                                            str27 = str50;
                                                            str22 = str51;
                                                            if (jSONObjectOptJSONObject3.has(str22)) {
                                                                dVar.m25914a(c6767xkM25792t);
                                                            }
                                                            if (jSONObjectOptJSONObject3.has("closeMaterialInfo")) {
                                                            }
                                                            if (jSONObjectOptJSONObject3.has("expireSec")) {
                                                            }
                                                            dVar.m25936f(jSONObjectOptJSONObject3.optString("requestUUID"));
                                                            dVar.m25932d(jSONObjectOptJSONObject3.optString("orderId"));
                                                            dVar.m25925b(jSONObjectOptJSONObject3.optString("adxCrid"));
                                                            arrayList2 = arrayList6;
                                                            arrayList2.add(dVar);
                                                        } else {
                                                            str23 = str58;
                                                            if (jSONObjectOptJSONObject3.has(str23)) {
                                                            }
                                                            str26 = str59;
                                                            if (jSONObjectOptJSONObject3.has(str26)) {
                                                            }
                                                            str36 = str2;
                                                            if (jSONObjectOptJSONObject3.has(str36)) {
                                                            }
                                                            str37 = str54;
                                                            if (jSONObjectOptJSONObject3.has(str37)) {
                                                            }
                                                            str38 = str53;
                                                            if (jSONObjectOptJSONObject3.has(str38)) {
                                                            }
                                                            str39 = str52;
                                                            if (jSONObjectOptJSONObject3.has(str39)) {
                                                            }
                                                            str18 = str35;
                                                            str27 = str50;
                                                            str22 = str51;
                                                            if (jSONObjectOptJSONObject3.has(str22)) {
                                                            }
                                                            if (jSONObjectOptJSONObject3.has("closeMaterialInfo")) {
                                                            }
                                                            if (jSONObjectOptJSONObject3.has("expireSec")) {
                                                            }
                                                            dVar.m25936f(jSONObjectOptJSONObject3.optString("requestUUID"));
                                                            dVar.m25932d(jSONObjectOptJSONObject3.optString("orderId"));
                                                            dVar.m25925b(jSONObjectOptJSONObject3.optString("adxCrid"));
                                                            arrayList2 = arrayList6;
                                                            arrayList2.add(dVar);
                                                        }
                                                    } else {
                                                        str24 = str60;
                                                        if (!jSONObjectOptJSONObject3.has(str24)) {
                                                        }
                                                    }
                                                } else {
                                                    str25 = str32;
                                                    if (!jSONObjectOptJSONObject3.has(str25)) {
                                                    }
                                                }
                                            }
                                        } else {
                                            jSONArray2 = jSONArrayOptJSONArray3;
                                            i2 = i4;
                                            str17 = str57;
                                            str18 = str46;
                                            str19 = str47;
                                            str20 = str48;
                                            str21 = str49;
                                            str22 = str51;
                                            arrayList2 = arrayList6;
                                            str23 = str58;
                                            str24 = str55;
                                            str25 = str56;
                                            str26 = str59;
                                            str27 = str50;
                                            String str66 = str53;
                                            str28 = str52;
                                            str29 = str54;
                                            str30 = str66;
                                        }
                                        arrayList6 = arrayList2;
                                        str51 = str22;
                                        str58 = str23;
                                        str50 = str27;
                                        str46 = str18;
                                        str47 = str19;
                                        str48 = str20;
                                        str49 = str21;
                                        str59 = str26;
                                        str56 = str25;
                                        str55 = str24;
                                        str57 = str17;
                                        i4 = i2 + 1;
                                        jSONArrayOptJSONArray3 = jSONArray2;
                                        String str6422222222222222 = str30;
                                        str54 = str29;
                                        str52 = str28;
                                        str53 = str6422222222222222;
                                    }
                                    str14 = str57;
                                    str3 = str46;
                                    str4 = str47;
                                    str5 = str48;
                                    str6 = str49;
                                    str8 = str51;
                                    jVar = jVar2;
                                    str12 = str58;
                                    str15 = str55;
                                    str16 = str56;
                                    str13 = str59;
                                    str7 = str50;
                                    String str67 = str53;
                                    str9 = str52;
                                    str10 = str54;
                                    str11 = str67;
                                    jVar.m26025a(arrayList6);
                                } else {
                                    str3 = str46;
                                    str4 = str47;
                                    str5 = str48;
                                    str6 = str49;
                                    str7 = str50;
                                    str8 = str51;
                                    jVar = jVar2;
                                    str12 = "optimize";
                                    str13 = "lpOptimize";
                                    str14 = "complianceSensor";
                                    str15 = RemoteMessageConst.NOTIFICATION;
                                    str16 = "rewardedVideo";
                                    String str68 = str53;
                                    str9 = str52;
                                    str10 = str54;
                                    str11 = str68;
                                }
                                try {
                                    if (jSONObjectOptJSONObject2.has("auctionStrategy") && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("auctionStrategy")) != null) {
                                        g gVar = new g();
                                        if (jSONObjectOptJSONObject.has("raiseSortPrice")) {
                                            gVar.m25977d(jSONObjectOptJSONObject.optInt("raiseSortPrice"));
                                        }
                                        if (jSONObjectOptJSONObject.has("effectRate")) {
                                            gVar.m25971b(jSONObjectOptJSONObject.optInt("effectRate"));
                                        }
                                        if (jSONObjectOptJSONObject.has("auctionType")) {
                                            gVar.m25968a(jSONObjectOptJSONObject.optInt("auctionType"));
                                        }
                                        if (jSONObjectOptJSONObject.has("isLastLook")) {
                                            gVar.m25974c(jSONObjectOptJSONObject.optInt("isLastLook"));
                                        }
                                        if (jSONObjectOptJSONObject.has("winPriceMin")) {
                                            gVar.m25975c(jSONObjectOptJSONObject.optString("winPriceMin"));
                                        }
                                        if (jSONObjectOptJSONObject.has("winPriceMax")) {
                                            gVar.m25972b(jSONObjectOptJSONObject.optString("winPriceMax"));
                                        }
                                        if (jSONObjectOptJSONObject.has("customData")) {
                                            gVar.m25969a(jSONObjectOptJSONObject.optString("customData"));
                                        }
                                        jVar.m26020a(gVar);
                                    }
                                } catch (Exception e31) {
                                    e31.printStackTrace();
                                }
                                try {
                                    if (jSONObjectOptJSONObject2.has(str16) && (c6373lmM25795w = AbstractC6776y1.m25795w(jSONObjectOptJSONObject2.optJSONObject(str16))) != null) {
                                        jVar.m26016a(c6373lmM25795w);
                                    }
                                    if (jSONObjectOptJSONObject2.has("totalPrice")) {
                                        jVar.m26036e(jSONObjectOptJSONObject2.optInt("totalPrice"));
                                    }
                                    if (jSONObjectOptJSONObject2.has("totalSecondPrice")) {
                                        jVar.m26038f(jSONObjectOptJSONObject2.optInt("totalSecondPrice"));
                                    }
                                    if (jSONObjectOptJSONObject2.has(str14) && (c6780y5M25788p = AbstractC6776y1.m25788p(jSONObjectOptJSONObject2.optJSONObject(str14))) != null) {
                                        jVar.m26022a(c6780y5M25788p);
                                    }
                                    if (jSONObjectOptJSONObject2.has(str15) && (c6442njM25791s2 = AbstractC6776y1.m25791s(jSONObjectOptJSONObject2.optJSONObject(str15))) != null) {
                                        jVar.m26029b(c6442njM25791s2);
                                    }
                                    if (jSONObjectOptJSONObject2.has("endNotification") && (c6442njM25791s = AbstractC6776y1.m25791s(jSONObjectOptJSONObject2.optJSONObject("endNotification"))) != null) {
                                        jVar.m26017a(c6442njM25791s);
                                    }
                                    if (jSONObjectOptJSONObject2.has(str12) && (c6823zkM25793u = AbstractC6776y1.m25793u(jSONObjectOptJSONObject2.optJSONObject(str12))) != null) {
                                        jVar.m26023a(c6823zkM25793u);
                                    }
                                    if (jSONObjectOptJSONObject2.has(str13) && (c6524qhM25789q = AbstractC6776y1.m25789q(jSONObjectOptJSONObject2.optJSONObject(str13))) != null) {
                                        jVar.m26018a(c6524qhM25789q);
                                    }
                                    if (jSONObjectOptJSONObject2.has("unconventionalNative") && (c6320jpM25797y = AbstractC6776y1.m25797y(jSONObjectOptJSONObject2.optJSONObject("unconventionalNative"))) != null) {
                                        jVar.m26014a(c6320jpM25797y);
                                    }
                                    if (jSONObjectOptJSONObject2.has("blackListInfo") && (c6779y4M25785m = AbstractC6776y1.m25785m(jSONObjectOptJSONObject2.optJSONObject("blackListInfo"))) != null) {
                                        jVar.m26021a(c6779y4M25785m);
                                    }
                                    if (jSONObjectOptJSONObject2.has("nativeOptimize") && (c6532qpM25798z = AbstractC6776y1.m25798z(jSONObjectOptJSONObject2.optJSONObject("nativeOptimize"))) != null) {
                                        jVar.m26019a(c6532qpM25798z);
                                    }
                                    if (jSONObjectOptJSONObject2.has("clickOptimize") && (c6217g5M25787o = AbstractC6776y1.m25787o(jSONObjectOptJSONObject2.optJSONObject("clickOptimize"))) != null) {
                                        jVar.m26013a(c6217g5M25787o);
                                    }
                                    if (jSONObjectOptJSONObject2.has("switchFiveVersion")) {
                                        jVar.m26035d(jSONObjectOptJSONObject2.optInt("switchFiveVersion"));
                                    }
                                } catch (Exception e32) {
                                    e32.printStackTrace();
                                }
                                arrayList = arrayList5;
                                arrayList.add(jVar);
                            } else {
                                jSONArray = jSONArrayOptJSONArray2;
                                arrayList = arrayList3;
                                str2 = str45;
                                str3 = str46;
                                str4 = str47;
                                str5 = str48;
                                str6 = str49;
                                str7 = str50;
                                i = i3;
                                str8 = str51;
                                String str69 = str53;
                                str9 = str52;
                                str10 = str54;
                                str11 = str69;
                            }
                            i3 = i + 1;
                            arrayList3 = arrayList;
                            str51 = str8;
                            iVar3 = iVar2;
                            jSONArrayOptJSONArray2 = jSONArray;
                            str50 = str7;
                            str45 = str2;
                            str46 = str3;
                            str47 = str4;
                            str48 = str5;
                            str49 = str6;
                            String str70 = str11;
                            str54 = str10;
                            str52 = str9;
                            str53 = str70;
                        } catch (JSONException e33) {
                            e = e33;
                            jSONException = e;
                            iVar = iVar2;
                            AbstractC6440nh.m23344c("ServerResponse", "JSONException e = " + jSONException.getMessage());
                            return iVar;
                        }
                    } catch (JSONException e34) {
                        e = e34;
                        iVar2 = iVar3;
                    }
                }
                iVar = iVar3;
                try {
                    iVar.m26005a(arrayList3);
                    return iVar;
                } catch (JSONException e35) {
                    e = e35;
                }
            } catch (JSONException e36) {
                e = e36;
                iVar = iVar3;
            }
            jSONException = e;
            AbstractC6440nh.m23344c("ServerResponse", "JSONException e = " + jSONException.getMessage());
            return iVar;
        }

        /* JADX INFO: renamed from: a */
        private static boolean m26000a(JSONArray jSONArray) {
            return jSONArray != null && jSONArray.length() > 0;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.y1$j */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class j {

        /* JADX INFO: renamed from: a */
        private String f27734a;

        /* JADX INFO: renamed from: b */
        private EnumC6330k7 f27735b;

        /* JADX INFO: renamed from: c */
        private int f27736c;

        /* JADX INFO: renamed from: d */
        private boolean f27737d;

        /* JADX INFO: renamed from: e */
        private int f27738e;

        /* JADX INFO: renamed from: f */
        private int f27739f;

        /* JADX INFO: renamed from: g */
        private boolean f27740g;

        /* JADX INFO: renamed from: h */
        private boolean f27741h;

        /* JADX INFO: renamed from: i */
        private List f27742i;

        /* JADX INFO: renamed from: j */
        private g f27743j;

        /* JADX INFO: renamed from: k */
        private C6373lm f27744k;

        /* JADX INFO: renamed from: l */
        private int f27745l;

        /* JADX INFO: renamed from: m */
        private int f27746m;

        /* JADX INFO: renamed from: n */
        private C6780y5 f27747n;

        /* JADX INFO: renamed from: o */
        private C6442nj f27748o;

        /* JADX INFO: renamed from: p */
        private C6442nj f27749p;

        /* JADX INFO: renamed from: q */
        private C6823zk f27750q;

        /* JADX INFO: renamed from: r */
        private C6524qh f27751r;

        /* JADX INFO: renamed from: s */
        private C6320jp f27752s;

        /* JADX INFO: renamed from: t */
        private C6779y4 f27753t;

        /* JADX INFO: renamed from: u */
        private C6532qp f27754u;

        /* JADX INFO: renamed from: v */
        private C6217g5 f27755v;

        /* JADX INFO: renamed from: w */
        private int f27756w;

        /* JADX INFO: renamed from: a */
        public void m26024a(String str) {
            this.f27734a = str;
        }

        /* JADX INFO: renamed from: b */
        public void m26028b(int i) {
            this.f27739f = i;
        }

        /* JADX INFO: renamed from: c */
        public EnumC6330k7 m26031c() {
            return this.f27735b;
        }

        /* JADX INFO: renamed from: d */
        public g m26034d() {
            return this.f27743j;
        }

        /* JADX INFO: renamed from: e */
        public boolean m26037e() {
            return this.f27737d;
        }

        /* JADX INFO: renamed from: f */
        public boolean m26039f() {
            return this.f27741h;
        }

        /* JADX INFO: renamed from: g */
        public C6779y4 m26040g() {
            return this.f27753t;
        }

        /* JADX INFO: renamed from: h */
        public C6217g5 m26041h() {
            return this.f27755v;
        }

        /* JADX INFO: renamed from: i */
        public C6780y5 m26042i() {
            return this.f27747n;
        }

        /* JADX INFO: renamed from: j */
        public C6442nj m26043j() {
            return this.f27749p;
        }

        /* JADX INFO: renamed from: k */
        public C6524qh m26044k() {
            return this.f27751r;
        }

        /* JADX INFO: renamed from: l */
        public int m26045l() {
            return this.f27738e;
        }

        /* JADX INFO: renamed from: m */
        public int m26046m() {
            return this.f27739f;
        }

        /* JADX INFO: renamed from: n */
        public boolean m26047n() {
            return this.f27740g;
        }

        /* JADX INFO: renamed from: o */
        public C6532qp m26048o() {
            return this.f27754u;
        }

        /* JADX INFO: renamed from: p */
        public C6442nj m26049p() {
            return this.f27748o;
        }

        /* JADX INFO: renamed from: q */
        public C6823zk m26050q() {
            return this.f27750q;
        }

        /* JADX INFO: renamed from: r */
        public int m26051r() {
            return this.f27736c;
        }

        /* JADX INFO: renamed from: s */
        public C6373lm m26052s() {
            return this.f27744k;
        }

        /* JADX INFO: renamed from: t */
        public int m26053t() {
            return this.f27756w;
        }

        /* JADX INFO: renamed from: u */
        public int m26054u() {
            return this.f27745l;
        }

        /* JADX INFO: renamed from: v */
        public int m26055v() {
            return this.f27746m;
        }

        /* JADX INFO: renamed from: w */
        public C6320jp m26056w() {
            return this.f27752s;
        }

        /* JADX INFO: renamed from: a */
        public void m26015a(EnumC6330k7 enumC6330k7) {
            this.f27735b = enumC6330k7;
        }

        /* JADX INFO: renamed from: b */
        public void m26030b(boolean z) {
            this.f27741h = z;
        }

        /* JADX INFO: renamed from: c */
        public void m26032c(int i) {
            this.f27736c = i;
        }

        /* JADX INFO: renamed from: d */
        public void m26035d(int i) {
            this.f27756w = i;
        }

        /* JADX INFO: renamed from: e */
        public void m26036e(int i) {
            this.f27745l = i;
        }

        /* JADX INFO: renamed from: f */
        public void m26038f(int i) {
            this.f27746m = i;
        }

        /* JADX INFO: renamed from: a */
        public void m26026a(boolean z) {
            this.f27737d = z;
        }

        /* JADX INFO: renamed from: b */
        public List m26027b() {
            return this.f27742i;
        }

        /* JADX INFO: renamed from: c */
        public void m26033c(boolean z) {
            this.f27740g = z;
        }

        /* JADX INFO: renamed from: a */
        public void m26012a(int i) {
            this.f27738e = i;
        }

        /* JADX INFO: renamed from: b */
        public void m26029b(C6442nj c6442nj) {
            this.f27748o = c6442nj;
        }

        /* JADX INFO: renamed from: a */
        public void m26025a(List list) {
            this.f27742i = list;
        }

        /* JADX INFO: renamed from: a */
        public int m26011a() {
            List list = this.f27742i;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        /* JADX INFO: renamed from: a */
        public void m26020a(g gVar) {
            this.f27743j = gVar;
        }

        /* JADX INFO: renamed from: a */
        public void m26016a(C6373lm c6373lm) {
            this.f27744k = c6373lm;
        }

        /* JADX INFO: renamed from: a */
        public void m26022a(C6780y5 c6780y5) {
            this.f27747n = c6780y5;
        }

        /* JADX INFO: renamed from: a */
        public void m26017a(C6442nj c6442nj) {
            this.f27749p = c6442nj;
        }

        /* JADX INFO: renamed from: a */
        public void m26023a(C6823zk c6823zk) {
            this.f27750q = c6823zk;
        }

        /* JADX INFO: renamed from: a */
        public void m26018a(C6524qh c6524qh) {
            this.f27751r = c6524qh;
        }

        /* JADX INFO: renamed from: a */
        public void m26014a(C6320jp c6320jp) {
            this.f27752s = c6320jp;
        }

        /* JADX INFO: renamed from: a */
        public void m26021a(C6779y4 c6779y4) {
            this.f27753t = c6779y4;
        }

        /* JADX INFO: renamed from: a */
        public void m26019a(C6532qp c6532qp) {
            this.f27754u = c6532qp;
        }

        /* JADX INFO: renamed from: a */
        public void m26013a(C6217g5 c6217g5) {
            this.f27755v = c6217g5;
        }
    }

    /* JADX INFO: renamed from: m */
    public static C6779y4 m25785m(JSONObject jSONObject) {
        try {
            C6779y4 c6779y4 = new C6779y4();
            if (jSONObject.has("list")) {
                c6779y4.m26110a(m25773a(jSONObject.optJSONArray("list")));
            }
            if (jSONObject.has("version")) {
                c6779y4.m26109a(jSONObject.optString("version"));
            }
            return c6779y4;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static C6133d5 m25786n(JSONObject jSONObject) {
        C6205fl c6205flM25794v;
        if (jSONObject == null) {
            return null;
        }
        try {
            C6133d5 c6133d5 = new C6133d5();
            c6133d5.m20630a(jSONObject.optString("bgColor"));
            c6133d5.m20632b(jSONObject.optString(XQRichTextView.IMAGE_URL));
            if (!jSONObject.has("position") || (c6205flM25794v = m25794v(jSONObject.optJSONObject("position"))) == null) {
                return c6133d5;
            }
            c6133d5.m20629a(c6205flM25794v);
            return c6133d5;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static C6217g5 m25787o(JSONObject jSONObject) {
        C6551rh c6551rhM25790r;
        if (jSONObject == null) {
            return null;
        }
        try {
            C6217g5 c6217g5 = new C6217g5();
            c6217g5.m21440a(jSONObject.optInt("closeCfg"));
            c6217g5.m21446c(jSONObject.optInt("ncb"));
            c6217g5.m21443b(jSONObject.optDouble("angle"));
            c6217g5.m21439a(jSONObject.optDouble("acc"));
            if (jSONObject.has("lpStrategy") && (c6551rhM25790r = m25790r(jSONObject.optJSONObject("lpStrategy"))) != null) {
                c6217g5.m21441a(c6551rhM25790r);
            }
            c6217g5.m21444b(jSONObject.optInt("closeSensor"));
            return c6217g5;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static C6780y5 m25788p(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            C6780y5 c6780y5 = new C6780y5();
            if (jSONObject.has("maxAcc")) {
                c6780y5.m26118c(jSONObject.optDouble("maxAcc"));
            }
            if (jSONObject.has("angle")) {
                c6780y5.m26113a(jSONObject.optDouble("angle"));
            }
            if (jSONObject.has("duration")) {
                c6780y5.m26116b(jSONObject.optDouble("duration"));
            }
            if (jSONObject.has("direction")) {
                c6780y5.m26114a(jSONObject.optString("direction"));
            }
            return c6780y5;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static C6524qh m25789q(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            C6524qh c6524qh = new C6524qh();
            c6524qh.m24004e(jSONObject.optInt(AtomString.ATOM_EXT_random));
            c6524qh.m23996a(jSONObject.optString("url"));
            c6524qh.m24010h(jSONObject.optInt("showMask"));
            c6524qh.m24000c(jSONObject.optInt("autoOpen"));
            c6524qh.m24002d(jSONObject.optInt("autoOpenType"));
            c6524qh.m24006f(jSONObject.optInt("repeatOpen"));
            c6524qh.m24008g(jSONObject.optInt("repeatOpenCount"));
            c6524qh.m23995a(jSONObject.optInt("againOpen"));
            c6524qh.m23998b(jSONObject.optInt("againOpenTime"));
            return c6524qh;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: r */
    private static C6551rh m25790r(JSONObject jSONObject) {
        C6205fl c6205flM25794v;
        if (jSONObject == null) {
            return null;
        }
        try {
            C6551rh c6551rh = new C6551rh();
            c6551rh.m24175a(jSONObject.optInt("autoTime"));
            c6551rh.m24180c(jSONObject.optInt("removeTime"));
            c6551rh.m24178b(jSONObject.optInt("layer"));
            c6551rh.m24182d(jSONObject.optInt("type"));
            if (!jSONObject.has("position") || (c6205flM25794v = m25794v(jSONObject.optJSONObject("position"))) == null) {
                return c6551rh;
            }
            c6551rh.m24176a(c6205flM25794v);
            return c6551rh;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static C6442nj m25791s(JSONObject jSONObject) {
        C6205fl c6205flM25794v;
        if (jSONObject == null) {
            return null;
        }
        try {
            C6442nj c6442nj = new C6442nj();
            c6442nj.m23362f(jSONObject.optInt("showTime"));
            c6442nj.m23357d(jSONObject.optInt("duration"));
            c6442nj.m23364g(jSONObject.optInt("slide"));
            c6442nj.m23347a(jSONObject.optInt("animation"));
            c6442nj.m23355c(jSONObject.optString("image"));
            c6442nj.m23358d(jSONObject.optString("title"));
            c6442nj.m23352b(jSONObject.optString("desc"));
            c6442nj.m23349a(jSONObject.optString("btn"));
            c6442nj.m23354c(jSONObject.optInt("btnClick"));
            c6442nj.m23351b(jSONObject.optInt("autoTime"));
            c6442nj.m23360e(jSONObject.optInt("layer"));
            if (!jSONObject.has("position") || (c6205flM25794v = m25794v(jSONObject.optJSONObject("position"))) == null) {
                return c6442nj;
            }
            c6442nj.m23348a(c6205flM25794v);
            return c6442nj;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static C6767xk m25792t(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            String strOptString = jSONObject.optString("tokenInfo");
            String strOptString2 = jSONObject.optString("reqId");
            int iOptInt = jSONObject.optInt("failRetry");
            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                C6767xk c6767xk = new C6767xk();
                c6767xk.m25735b(strOptString);
                c6767xk.m25733a(strOptString2);
                c6767xk.m25732a(iOptInt);
                return c6767xk;
            }
            return null;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static C6823zk m25793u(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            C6823zk c6823zk = new C6823zk();
            c6823zk.m26346a(jSONObject.optInt("autoTime"));
            c6823zk.m26352d(jSONObject.optInt("multiDirection"));
            c6823zk.m26348b(jSONObject.optInt("isOpenSensor"));
            c6823zk.m26350c(jSONObject.optInt("isShowShakeView"));
            return c6823zk;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static C6205fl m25794v(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            C6205fl c6205fl = new C6205fl();
            if (jSONObject.has(LayoutModel.MODEL_KEY_CENTER_X)) {
                c6205fl.m21221a(jSONObject.optString(LayoutModel.MODEL_KEY_CENTER_X));
            }
            if (jSONObject.has(LayoutModel.MODEL_KEY_CENTER_Y)) {
                c6205fl.m21223b(jSONObject.optString(LayoutModel.MODEL_KEY_CENTER_Y));
            }
            if (jSONObject.has("top")) {
                c6205fl.m21227d(jSONObject.optString("top"));
            }
            if (jSONObject.has("width")) {
                c6205fl.m21229e(jSONObject.optString("width"));
            }
            if (jSONObject.has("height")) {
                c6205fl.m21225c(jSONObject.optString("height"));
            }
            if (jSONObject.has("x")) {
                c6205fl.m21231f(jSONObject.optString("x"));
            }
            if (jSONObject.has("y")) {
                c6205fl.m21233g(jSONObject.optString("y"));
            }
            return c6205fl;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00bc  */
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C6373lm m25795w(JSONObject jSONObject) {
        String str;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        JSONObject jSONObject5;
        if (jSONObject == null) {
            return null;
        }
        try {
            C6373lm c6373lm = new C6373lm();
            c6373lm.m22822e(jSONObject.optInt("optimizeType"));
            c6373lm.m22820d(jSONObject.optInt("optimizeTime"));
            c6373lm.m22828h(jSONObject.optInt("showTime"));
            c6373lm.m22808a(jSONObject.optInt("awardTime"));
            c6373lm.m22824f(jSONObject.optInt(MediationConstant.KEY_REWARD_TYPE));
            c6373lm.m22818c(jSONObject.optInt("minTime"));
            if (jSONObject.has("closeModule")) {
                try {
                    JSONObject jSONObject6 = jSONObject.getJSONObject("closeModule");
                    if (jSONObject6 != null) {
                        C6328k5 c6328k5 = new C6328k5();
                        str = "cardModule";
                        c6328k5.m22535d(jSONObject6.optInt("isHiddenClose"));
                        c6328k5.m22539f(jSONObject6.optInt("showTime"));
                        C6012ap c6012apM25771a = m25771a(jSONObject6, "detail");
                        if (c6012apM25771a != null) {
                            c6328k5.m22531b(c6012apM25771a);
                        }
                        C6012ap c6012apM25771a2 = m25771a(jSONObject6, "closeTitle");
                        if (c6012apM25771a2 != null) {
                            c6328k5.m22528a(c6012apM25771a2);
                        }
                        c6328k5.m22530b(jSONObject6.optInt("eventProbity"));
                        c6328k5.m22527a(jSONObject6.optInt("event"));
                        c6328k5.m22533c(jSONObject6.optInt("forbidClose"));
                        c6328k5.m22537e(jSONObject6.optInt("isJumpEndCard"));
                        c6373lm.m22816b(c6328k5);
                    } else {
                        str = "cardModule";
                    }
                } catch (JSONException unused) {
                    return null;
                }
            }
            if (jSONObject.has("cardCloseModule") && (jSONObject5 = jSONObject.getJSONObject("cardCloseModule")) != null) {
                C6328k5 c6328k52 = new C6328k5();
                c6328k52.m22535d(jSONObject5.optInt("isHiddenClose"));
                c6328k52.m22539f(jSONObject5.optInt("showTime"));
                C6012ap c6012apM25771a3 = m25771a(jSONObject5, "detail");
                if (c6012apM25771a3 != null) {
                    c6328k52.m22531b(c6012apM25771a3);
                }
                C6012ap c6012apM25771a4 = m25771a(jSONObject5, "closeTitle");
                if (c6012apM25771a4 != null) {
                    c6328k52.m22528a(c6012apM25771a4);
                }
                c6328k52.m22530b(jSONObject5.optInt("eventProbity"));
                c6328k52.m22527a(jSONObject5.optInt("event"));
                c6373lm.m22810a(c6328k52);
            }
            if (jSONObject.has("privilegeModule") && (jSONObject4 = jSONObject.getJSONObject("privilegeModule")) != null) {
                C6372ll c6372ll = new C6372ll();
                c6372ll.m22778a(jSONObject4.optInt("adType"));
                c6372ll.m22798h(jSONObject4.optInt("optimizeType"));
                C6012ap c6012apM25771a5 = m25771a(jSONObject4, "title");
                if (c6012apM25771a5 != null) {
                    c6372ll.m22794f(c6012apM25771a5);
                }
                C6012ap c6012apM25771a6 = m25771a(jSONObject4, AtomString.ATOM_EXT_sub);
                if (c6012apM25771a6 != null) {
                    c6372ll.m22791e(c6012apM25771a6);
                }
                C6012ap c6012apM25771a7 = m25771a(jSONObject4, "detail");
                if (c6012apM25771a7 != null) {
                    c6372ll.m22788d(c6012apM25771a7);
                }
                C6012ap c6012apM25771a8 = m25771a(jSONObject4, "awardTitle");
                if (c6012apM25771a8 != null) {
                    c6372ll.m22779a(c6012apM25771a8);
                }
                C6012ap c6012apM25771a9 = m25771a(jSONObject4, "clickTitle");
                if (c6012apM25771a9 != null) {
                    c6372ll.m22782b(c6012apM25771a9);
                }
                C6012ap c6012apM25771a10 = m25771a(jSONObject4, "closeTitle");
                if (c6012apM25771a10 != null) {
                    c6372ll.m22785c(c6012apM25771a10);
                }
                c6372ll.m22787d(jSONObject4.optInt("awardTime"));
                c6372ll.m22800i(jSONObject4.optInt("showTime"));
                c6372ll.m22781b(jSONObject4.optInt("autoCloseTime"));
                c6372ll.m22796g(jSONObject4.optInt("isHiddenClose"));
                c6372ll.m22793f(jSONObject4.optInt("eventProbity"));
                c6372ll.m22790e(jSONObject4.optInt("event"));
                c6372ll.m22784c(jSONObject4.optInt("awardClickCount"));
                c6373lm.m22811a(c6372ll);
            }
            if (jSONObject.has("detainmentModule") && (jSONObject3 = jSONObject.getJSONObject("detainmentModule")) != null) {
                C6513q6 c6513q6 = new C6513q6();
                C6012ap c6012apM25771a11 = m25771a(jSONObject3, "title");
                if (c6012apM25771a11 != null) {
                    c6513q6.m23970d(c6012apM25771a11);
                }
                C6012ap c6012apM25771a12 = m25771a(jSONObject3, "detail");
                if (c6012apM25771a12 != null) {
                    c6513q6.m23968c(c6012apM25771a12);
                }
                C6012ap c6012apM25771a13 = m25771a(jSONObject3, "clickTitle");
                if (c6012apM25771a13 != null) {
                    c6513q6.m23963a(c6012apM25771a13);
                }
                C6012ap c6012apM25771a14 = m25771a(jSONObject3, "closeTitle");
                if (c6012apM25771a14 != null) {
                    c6513q6.m23966b(c6012apM25771a14);
                }
                c6513q6.m23965b(jSONObject3.optInt("eventProbity"));
                c6513q6.m23962a(jSONObject3.optInt("event"));
                c6373lm.m22812a(c6513q6);
            }
            String str2 = str;
            if (jSONObject.has(str2) && (jSONObject2 = jSONObject.getJSONObject(str2)) != null) {
                C6077b5 c6077b5 = new C6077b5();
                c6077b5.m20103a(jSONObject2.optInt("cardType"));
                c6373lm.m22809a(c6077b5);
            }
            if (jSONObject.has("loopClick")) {
                c6373lm.m22815b(jSONObject.optInt("loopClick"));
            }
            if (jSONObject.has("scrollInterval")) {
                c6373lm.m22826g(jSONObject.optInt("scrollInterval"));
            }
            if (jSONObject.has("rewardedUrl")) {
                c6373lm.m22813a(jSONObject.optString("rewardedUrl"));
            }
            return c6373lm;
        } catch (JSONException unused2) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static C6641un m25796x(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            C6641un c6641un = new C6641un();
            c6641un.m24794e(jSONObject.optInt("isShow"));
            c6641un.m24791d(jSONObject.optDouble("normalStart"));
            c6641un.m24788c(jSONObject.optDouble("normalEnd"));
            c6641un.m24798g(jSONObject.optInt("normalCount"));
            c6641un.m24796f(jSONObject.optInt("normalAngle"));
            c6641un.m24792d(jSONObject.optInt("isClickRemove"));
            c6641un.m24789c(jSONObject.optInt("isClickCool"));
            c6641un.m24785b(jSONObject.optDouble("coolStart"));
            c6641un.m24782a(jSONObject.optDouble("coolEnd"));
            c6641un.m24786b(jSONObject.optInt("coolCount"));
            c6641un.m24783a(jSONObject.optInt("coolAngle"));
            return c6641un;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static C6320jp m25797y(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            C6320jp c6320jp = new C6320jp();
            c6320jp.m22456b(jSONObject.optInt("interval"));
            c6320jp.m22454a(jSONObject.optInt(DarkPageHelper.ACTION_CLOSE_TYPE_PARAM));
            c6320jp.m22459d(jSONObject.optInt("privilegeClick"));
            c6320jp.m22458c(jSONObject.optInt("isScrollClick"));
            return c6320jp;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public static C6532qp m25798z(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            C6532qp c6532qp = new C6532qp();
            c6532qp.m24052b(jSONObject.optInt("slideClick"));
            c6532qp.m24050a(jSONObject.optInt("clickState"));
            return c6532qp;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static C6012ap m25771a(JSONObject jSONObject, String str) {
        JSONObject jSONObject2;
        if (jSONObject == null || TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            if (!jSONObject.has(str) || (jSONObject2 = jSONObject.getJSONObject(str)) == null) {
                return null;
            }
            C6012ap c6012ap = new C6012ap();
            if (jSONObject2.has("normal")) {
                c6012ap.m19570b(jSONObject2.optString("normal"));
            }
            if (jSONObject2.has("select")) {
                c6012ap.m19572c(jSONObject2.optString("select"));
            }
            if (jSONObject2.has("finals")) {
                c6012ap.m19568a(jSONObject2.optString("finals"));
            }
            return c6012ap;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static ArrayList m25773a(JSONArray jSONArray) {
        try {
            ArrayList arrayList = new ArrayList();
            if (jSONArray != null && jSONArray.length() > 0) {
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    arrayList.add(jSONArray.getString(i2));
                }
            }
            return arrayList;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
