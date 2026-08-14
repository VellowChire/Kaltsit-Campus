package com.byazt.p378fv;

import com.byazt.p378fv.C7904w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.fv.h */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_CREATE_TIME, 417})
public abstract class AbstractC7894h {

    /* JADX INFO: renamed from: vf */
    public C7898l f33793vf;

    /* JADX INFO: renamed from: a */
    public abstract C7900mj mo34911a();

    /* JADX INFO: renamed from: dt */
    public abstract Map<String, List<String>> mo34912dt();

    /* JADX INFO: renamed from: i */
    public abstract C7903vf mo34913i();

    /* JADX INFO: renamed from: t */
    public abstract String mo34915t();

    /* JADX INFO: renamed from: vf */
    public abstract Object mo34916vf();

    /* JADX INFO: renamed from: w */
    public C7899lg mo34918w() {
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public void m34917vf(C7898l c7898l) {
        this.f33793vf = c7898l;
    }

    /* JADX INFO: renamed from: mj */
    public vf mo34914mj() {
        return new vf(this);
    }

    /* JADX INFO: renamed from: com.byazt.fv.h$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_CREATE_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_FORCE_CLOSE_CODEC})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public Map<String, List<String>> f33794a;

        /* JADX INFO: renamed from: dt */
        public String f33795dt;

        /* JADX INFO: renamed from: i */
        public Object f33796i;

        /* JADX INFO: renamed from: mj */
        public C7904w.vf f33797mj;

        /* JADX INFO: renamed from: t */
        public C7900mj f33798t;

        /* JADX INFO: renamed from: vf */
        public C7903vf f33799vf;

        /* JADX INFO: renamed from: w */
        public C7899lg f33800w;

        public vf() {
            this.f33794a = new HashMap();
            this.f33797mj = new C7904w.vf();
        }

        /* JADX INFO: renamed from: vf */
        public vf m34924vf(C7903vf c7903vf) {
            this.f33799vf = c7903vf;
            return this;
        }

        public vf(AbstractC7894h abstractC7894h) {
            this.f33798t = abstractC7894h.mo34911a();
            this.f33795dt = abstractC7894h.mo34915t();
            this.f33794a = abstractC7894h.mo34912dt();
            this.f33796i = abstractC7894h.mo34916vf();
            this.f33800w = abstractC7894h.mo34918w();
            this.f33799vf = abstractC7894h.mo34913i();
        }

        /* JADX INFO: renamed from: vf */
        public vf m34926vf(Object obj) {
            this.f33796i = obj;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m34927vf(String str) {
            if (str == null) {
                throw new NullPointerException("url == null");
            }
            if (str.regionMatches(true, 0, "ws:", 0, 3)) {
                str = "http:" + str.substring(3);
            } else if (str.regionMatches(true, 0, "wss:", 0, 4)) {
                str = "https:" + str.substring(4);
            }
            C7900mj c7900mjM34952t = C7900mj.m34952t(str);
            if (c7900mjM34952t == null) {
                throw new IllegalArgumentException("unexpected url: ".concat(String.valueOf(str)));
            }
            return m34923vf(c7900mjM34952t);
        }

        /* JADX INFO: renamed from: vf */
        public vf m34923vf(C7900mj c7900mj) {
            this.f33798t = c7900mj;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m34929vf(String str, String str2) {
            return m34919a(str, str2);
        }

        /* JADX INFO: renamed from: vf */
        public vf m34925vf(C7904w c7904w) {
            if (c7904w != null) {
                this.f33794a = c7904w.m35002a();
            }
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m34919a(String str, String str2) {
            if (!this.f33794a.containsKey(str)) {
                this.f33794a.put(str, new ArrayList());
            }
            this.f33794a.get(str).add(str2);
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m34921vf() {
            return m34928vf("GET", (C7899lg) null);
        }

        /* JADX INFO: renamed from: vf */
        public vf m34928vf(String str, C7899lg c7899lg) {
            this.f33795dt = str;
            this.f33800w = c7899lg;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m34922vf(C7899lg c7899lg) {
            return m34928vf("POST", c7899lg);
        }

        /* JADX INFO: renamed from: a */
        public AbstractC7894h m34920a() {
            return new AbstractC7894h() { // from class: com.byazt.fv.h.vf.1
                @Override // com.byazt.p378fv.AbstractC7894h
                /* JADX INFO: renamed from: vf */
                public Object mo34916vf() {
                    return vf.this.f33796i;
                }

                @Override // com.byazt.p378fv.AbstractC7894h
                /* JADX INFO: renamed from: a */
                public C7900mj mo34911a() {
                    return vf.this.f33798t;
                }

                @Override // com.byazt.p378fv.AbstractC7894h
                /* JADX INFO: renamed from: t */
                public String mo34915t() {
                    return vf.this.f33795dt;
                }

                @Override // com.byazt.p378fv.AbstractC7894h
                /* JADX INFO: renamed from: dt */
                public Map mo34912dt() {
                    return vf.this.f33794a;
                }

                @Override // com.byazt.p378fv.AbstractC7894h
                /* JADX INFO: renamed from: i */
                public C7903vf mo34913i() {
                    return vf.this.f33799vf;
                }

                public String toString() {
                    return "";
                }

                @Override // com.byazt.p378fv.AbstractC7894h
                /* JADX INFO: renamed from: w */
                public C7899lg mo34918w() {
                    return vf.this.f33800w;
                }
            };
        }
    }
}
