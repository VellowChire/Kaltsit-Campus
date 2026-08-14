package com.meishu.sdk.meishu_ad.interstitial;

import com.meishu.sdk.core.p1175ad.BaseAdSlot;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.interstitial.b */
/* JADX INFO: compiled from: InterstitialAdSlot.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16206b extends BaseAdSlot {

    /* JADX INFO: renamed from: a */
    public String f60543a;

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.interstitial.b$a */
    /* JADX INFO: compiled from: InterstitialAdSlot.java */
    public class a extends BaseAdSlot.Builder<a, C16206b> {
        public a() {
            super();
        }

        @Override // com.meishu.sdk.core.ad.BaseAdSlot.Builder
        public BaseAdSlot build() {
            return C16206b.this;
        }

        @Override // com.meishu.sdk.core.ad.BaseAdSlot.Builder
        public BaseAdSlot.Builder returnThis() {
            return this;
        }

        @Override // com.meishu.sdk.core.ad.BaseAdSlot.Builder
        public BaseAdSlot.Builder setTitle(String str) {
            C16206b.this.f60543a = str;
            return this;
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.BaseAdSlot
    public String getTitle() {
        return this.f60543a;
    }
}
