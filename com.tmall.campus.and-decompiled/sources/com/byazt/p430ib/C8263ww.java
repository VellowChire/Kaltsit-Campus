package com.byazt.p430ib;

import com.byazt.p262an.C7028w;
import com.byazt.p430ib.C8246jq;
import com.byazt.p612qq.C9649t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.net.URL;

/* JADX INFO: renamed from: com.byazt.ib.ww */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, 30})
public final class C8263ww {

    /* JADX INFO: renamed from: a */
    public final String f36245a;

    /* JADX INFO: renamed from: dt */
    public final AbstractC8259td f36246dt;

    /* JADX INFO: renamed from: i */
    public final Object f36247i;

    /* JADX INFO: renamed from: mj */
    public volatile C8239dt f36248mj;

    /* JADX INFO: renamed from: t */
    public final C8246jq f36249t;

    /* JADX INFO: renamed from: vf */
    public final C8260tn f36250vf;

    /* JADX INFO: renamed from: w */
    public C8265yz f36251w;

    public C8263ww(vf vfVar) {
        this.f36250vf = vfVar.f36256vf;
        this.f36245a = vfVar.f36252a;
        this.f36249t = vfVar.f36255t.m37464vf();
        this.f36246dt = vfVar.f36253dt;
        Object obj = vfVar.f36254i;
        this.f36247i = obj == null ? this : obj;
        C8265yz c8265yz = vfVar.f36257w;
        if (c8265yz != null) {
            this.f36251w = c8265yz;
        } else {
            this.f36251w = new C8265yz();
        }
    }

    /* JADX INFO: renamed from: vf */
    public C8260tn m37661vf() {
        return this.f36250vf;
    }

    /* JADX INFO: renamed from: a */
    public String m37656a() {
        return this.f36245a;
    }

    /* JADX INFO: renamed from: t */
    public C8246jq m37660t() {
        return this.f36249t;
    }

    /* JADX INFO: renamed from: vf */
    public String m37662vf(String str) {
        return this.f36249t.m37457vf(str);
    }

    /* JADX INFO: renamed from: dt */
    public AbstractC8259td m37657dt() {
        return this.f36246dt;
    }

    /* JADX INFO: renamed from: i */
    public Object m37658i() {
        return this.f36247i;
    }

    /* JADX INFO: renamed from: w */
    public vf m37663w() {
        return new vf(this);
    }

    /* JADX INFO: renamed from: mj */
    public C8239dt m37659mj() {
        C8239dt c8239dt = this.f36248mj;
        if (c8239dt != null) {
            return c8239dt;
        }
        C8239dt c8239dtM37401vf = C8239dt.m37401vf(this.f36249t);
        this.f36248mj = c8239dtM37401vf;
        return c8239dtM37401vf;
    }

    /* JADX INFO: renamed from: y */
    public boolean m37664y() {
        return this.f36250vf.m37608dt();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Request{method=");
        sb.append(this.f36245a);
        sb.append(", url=");
        sb.append(this.f36250vf);
        sb.append(", tag=");
        Object obj = this.f36247i;
        if (obj == this) {
            obj = null;
        }
        sb.append(obj);
        sb.append(DinamicTokenizer.TokenRBR);
        return sb.toString();
    }

    /* JADX INFO: renamed from: com.byazt.ib.ww$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, 1327})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public String f36252a;

        /* JADX INFO: renamed from: dt */
        public AbstractC8259td f36253dt;

        /* JADX INFO: renamed from: i */
        public Object f36254i;

        /* JADX INFO: renamed from: t */
        public C8246jq.vf f36255t;

        /* JADX INFO: renamed from: vf */
        public C8260tn f36256vf;

        /* JADX INFO: renamed from: w */
        public C8265yz f36257w;

        public vf() {
            this.f36252a = "GET";
            this.f36255t = new C8246jq.vf();
        }

        public vf(C8263ww c8263ww) {
            this.f36256vf = c8263ww.f36250vf;
            this.f36252a = c8263ww.f36245a;
            this.f36253dt = c8263ww.f36246dt;
            this.f36254i = c8263ww.f36247i;
            this.f36255t = c8263ww.f36249t.m37451a();
            this.f36257w = c8263ww.f36251w;
        }

        /* JADX INFO: renamed from: vf */
        public vf m37669vf(C8260tn c8260tn) {
            if (c8260tn == null) {
                throw new NullPointerException("url == null");
            }
            this.f36256vf = c8260tn;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m37671vf(String str) {
            if (str == null) {
                throw new NullPointerException("url == null");
            }
            if (str.regionMatches(true, 0, "ws:", 0, 3)) {
                str = "http:" + str.substring(3);
            } else if (str.regionMatches(true, 0, "wss:", 0, 4)) {
                str = "https:" + str.substring(4);
            }
            C8260tn c8260tnM37594i = C8260tn.m37594i(str);
            if (c8260tnM37594i == null) {
                throw new IllegalArgumentException("unexpected url: ".concat(String.valueOf(str)));
            }
            return m37669vf(c8260tnM37594i);
        }

        /* JADX INFO: renamed from: vf */
        public vf m37674vf(URL url) {
            if (url == null) {
                throw new NullPointerException("url == null");
            }
            C8260tn c8260tnM37596vf = C8260tn.m37596vf(url);
            if (c8260tnM37596vf == null) {
                throw new IllegalArgumentException("unexpected url: ".concat(String.valueOf(url)));
            }
            return m37669vf(c8260tnM37596vf);
        }

        /* JADX INFO: renamed from: vf */
        public vf m37673vf(String str, String str2) {
            this.f36255t.m37461t(str, str2);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m37666a(String str, String str2) {
            this.f36255t.m37463vf(str, str2);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m37665a(String str) {
            this.f36255t.m37459a(str);
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m37668vf(C8246jq c8246jq) {
            this.f36255t = c8246jq.m37451a();
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m37667vf(C8239dt c8239dt) {
            String string = c8239dt.toString();
            return string.isEmpty() ? m37665a("Cache-Control") : m37673vf("Cache-Control", string);
        }

        public vf delete(AbstractC8259td abstractC8259td) {
            return m37672vf("DELETE", abstractC8259td);
        }

        public vf delete() {
            return delete(C9649t.f43290dt);
        }

        /* JADX INFO: renamed from: vf */
        public vf m37672vf(String str, AbstractC8259td abstractC8259td) {
            if (str == null) {
                throw new NullPointerException("method == null");
            }
            if (str.length() == 0) {
                throw new IllegalArgumentException("method.length() == 0");
            }
            if (abstractC8259td != null && !C7028w.m27026t(str)) {
                throw new IllegalArgumentException("method " + str + " must not have a request body.");
            }
            if (abstractC8259td == null && C7028w.m27023a(str)) {
                throw new IllegalArgumentException("method " + str + " must have a request body.");
            }
            this.f36252a = str;
            this.f36253dt = abstractC8259td;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m37670vf(Object obj) {
            this.f36254i = obj;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public C8263ww m37675vf() {
            if (this.f36256vf == null) {
                throw new IllegalStateException("url == null");
            }
            return new C8263ww(this);
        }
    }
}
