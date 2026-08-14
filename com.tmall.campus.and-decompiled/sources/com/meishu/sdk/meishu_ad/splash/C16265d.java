package com.meishu.sdk.meishu_ad.splash;

import com.meishu.sdk.core.p1175ad.BaseAdSlot;
import com.meishu.sdk.meishu_ad.nativ.C16233f;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.splash.d */
/* JADX INFO: compiled from: SplashAdSlot.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16265d extends C16233f {

    /* JADX INFO: renamed from: E */
    public int f60822E = 3;

    /* JADX INFO: renamed from: F */
    public int f60823F;

    /* JADX INFO: renamed from: G */
    public int f60824G;

    /* JADX INFO: renamed from: H */
    public int f60825H;

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.splash.d$a */
    /* JADX INFO: compiled from: SplashAdSlot.java */
    public class a extends BaseAdSlot.Builder<a, C16265d> {
        public a() {
            super();
        }

        @Override // com.meishu.sdk.core.ad.BaseAdSlot.Builder
        public BaseAdSlot build() {
            return C16265d.this;
        }

        @Override // com.meishu.sdk.core.ad.BaseAdSlot.Builder
        public BaseAdSlot.Builder returnThis() {
            return this;
        }

        @Override // com.meishu.sdk.core.ad.BaseAdSlot.Builder
        public BaseAdSlot.Builder setPowerIndex(int i) {
            C16265d.this.f60823F = i;
            return this;
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.BaseAdSlot
    public int getClk_type() {
        return this.f60822E;
    }

    @Override // com.meishu.sdk.core.p1175ad.BaseAdSlot
    public int getPower_index() {
        return this.f60823F;
    }
}
