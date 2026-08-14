package com.meishu.sdk.meishu_ad.nativ;

import com.meishu.sdk.core.p1175ad.BaseAdSlot;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.nativ.f */
/* JADX INFO: compiled from: NativeAdSlot.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16233f extends BaseAdSlot {

    /* JADX INFO: renamed from: C */
    public long f60685C;

    /* JADX INFO: renamed from: D */
    public long f60686D;

    /* JADX INFO: renamed from: a */
    public int f60687a;

    /* JADX INFO: renamed from: b */
    public int f60688b;

    /* JADX INFO: renamed from: c */
    public String f60689c;

    /* JADX INFO: renamed from: d */
    public String f60690d;

    /* JADX INFO: renamed from: e */
    public String f60691e;

    /* JADX INFO: renamed from: f */
    public String f60692f;

    /* JADX INFO: renamed from: g */
    public String f60693g;

    /* JADX INFO: renamed from: h */
    public String f60694h;

    /* JADX INFO: renamed from: i */
    public long f60695i;

    /* JADX INFO: renamed from: j */
    public String[] f60696j;

    /* JADX INFO: renamed from: k */
    public String[] f60697k;

    /* JADX INFO: renamed from: l */
    public String[] f60698l;

    /* JADX INFO: renamed from: m */
    public String[] f60699m;

    /* JADX INFO: renamed from: n */
    public String[] f60700n;

    /* JADX INFO: renamed from: o */
    public String[] f60701o;

    /* JADX INFO: renamed from: p */
    public String[] f60702p;

    /* JADX INFO: renamed from: q */
    public String[] f60703q;

    /* JADX INFO: renamed from: r */
    public String[] f60704r;

    /* JADX INFO: renamed from: s */
    public String[] f60705s;

    /* JADX INFO: renamed from: t */
    public String[] f60706t;

    /* JADX INFO: renamed from: u */
    public String[] f60707u;

    /* JADX INFO: renamed from: v */
    public int f60708v;

    /* JADX INFO: renamed from: x */
    public int f60710x;

    /* JADX INFO: renamed from: y */
    public long f60711y;

    /* JADX INFO: renamed from: w */
    public int f60709w = 1;

    /* JADX INFO: renamed from: z */
    public boolean f60712z = true;

    /* JADX INFO: renamed from: A */
    public boolean f60683A = true;

    /* JADX INFO: renamed from: B */
    public boolean f60684B = false;

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.nativ.f$a */
    /* JADX INFO: compiled from: NativeAdSlot.java */
    public class a extends BaseAdSlot.Builder<a, C16233f> {
        public a() {
            super();
        }

        @Override // com.meishu.sdk.core.ad.BaseAdSlot.Builder
        public BaseAdSlot build() {
            return C16233f.this;
        }

        @Override // com.meishu.sdk.core.ad.BaseAdSlot.Builder
        public BaseAdSlot.Builder returnThis() {
            return this;
        }

        @Override // com.meishu.sdk.core.ad.BaseAdSlot.Builder
        public BaseAdSlot.Builder setAppName(String str) {
            C16233f.this.appName = str;
            return this;
        }

        @Override // com.meishu.sdk.core.ad.BaseAdSlot.Builder
        public BaseAdSlot.Builder setDesc(String str) {
            C16233f.this.desc = str;
            return this;
        }

        @Override // com.meishu.sdk.core.ad.BaseAdSlot.Builder
        public BaseAdSlot.Builder setIconUrl(String str) {
            C16233f.this.iconUrl = str;
            return this;
        }

        @Override // com.meishu.sdk.core.ad.BaseAdSlot.Builder
        public BaseAdSlot.Builder setTitle(String str) {
            C16233f.this.title = str;
            return this;
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.BaseAdSlot
    public String getDesc() {
        return this.desc;
    }

    @Override // com.meishu.sdk.core.p1175ad.BaseAdSlot
    public String getIconUrl() {
        return this.iconUrl;
    }

    @Override // com.meishu.sdk.core.p1175ad.BaseAdSlot
    public String getTitle() {
        return this.title;
    }

    @Override // com.meishu.sdk.core.p1175ad.BaseAdSlot
    public void setAdPatternType(int i) {
        this.adPatternType = i;
    }
}
