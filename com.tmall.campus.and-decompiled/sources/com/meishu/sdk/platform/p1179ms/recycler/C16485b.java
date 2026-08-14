package com.meishu.sdk.platform.p1179ms.recycler;

import android.content.Context;
import android.text.TextUtils;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener;
import com.meishu.sdk.core.utils.C16062a;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.meishu_ad.nativ.C16233f;
import com.meishu.sdk.meishu_ad.nativ.InterfaceC16232e;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.b */
/* JADX INFO: compiled from: MeishuAdMediaListenerAdapter.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16485b implements InterfaceC16232e {

    /* JADX INFO: renamed from: a */
    public RecyclerAdMediaListener f61224a;

    /* JADX INFO: renamed from: b */
    public Context f61225b = AdSdk.getContext();

    /* JADX INFO: renamed from: c */
    public C16233f f61226c;

    /* JADX INFO: renamed from: d */
    public boolean f61227d;

    public C16485b(C16233f c16233f, RecyclerAdMediaListener recyclerAdMediaListener) {
        this.f61226c = c16233f;
        this.f61224a = recyclerAdMediaListener;
    }

    @Override // com.meishu.sdk.meishu_ad.nativ.InterfaceC16232e
    public void onProgressUpdate(long j, long j2) {
        RecyclerAdMediaListener recyclerAdMediaListener = this.f61224a;
        if (recyclerAdMediaListener != null) {
            recyclerAdMediaListener.onProgressUpdate(j, j2);
        }
    }

    @Override // com.meishu.sdk.meishu_ad.nativ.InterfaceC16232e
    public void onVideoComplete() {
        try {
            LogUtil.m71801d("MeishuAdMediaListenerAdapter", "send onVideoComplete");
            String[] strArr = this.f61226c.f60700n;
            if (strArr != null) {
                for (String str : strArr) {
                    if (!TextUtils.isEmpty(str)) {
                        C16063a0.m71815a(this.f61225b, C16088i0.m71902a(str), new C16087i());
                    }
                }
            }
            RecyclerAdMediaListener recyclerAdMediaListener = this.f61224a;
            if (recyclerAdMediaListener != null) {
                recyclerAdMediaListener.onVideoCompleted();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.meishu_ad.nativ.InterfaceC16232e
    public void onVideoError() {
        RecyclerAdMediaListener recyclerAdMediaListener = this.f61224a;
        if (recyclerAdMediaListener != null) {
            recyclerAdMediaListener.onVideoError();
        }
    }

    @Override // com.meishu.sdk.meishu_ad.nativ.InterfaceC16232e
    public void onVideoLoaded() {
        RecyclerAdMediaListener recyclerAdMediaListener = this.f61224a;
        if (recyclerAdMediaListener != null) {
            recyclerAdMediaListener.onVideoLoaded();
        }
    }

    @Override // com.meishu.sdk.meishu_ad.nativ.InterfaceC16232e
    public void onVideoMute() {
        try {
            LogUtil.m71801d("MeishuAdMediaListenerAdapter", "send onVideoMute");
            String[] strArr = this.f61226c.f60704r;
            if (strArr != null) {
                for (String str : strArr) {
                    if (!TextUtils.isEmpty(str)) {
                        C16063a0.m71815a(this.f61225b, C16088i0.m71902a(str), new C16087i());
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.meishu_ad.nativ.InterfaceC16232e
    public void onVideoOneHalf() {
        try {
            LogUtil.m71801d("MeishuAdMediaListenerAdapter", "send onVideoOneHalf");
            String[] strArr = this.f61226c.f60698l;
            if (strArr != null) {
                for (String str : strArr) {
                    if (!TextUtils.isEmpty(str)) {
                        C16063a0.m71815a(this.f61225b, C16088i0.m71902a(str), new C16087i());
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.meishu_ad.nativ.InterfaceC16232e
    public void onVideoOneQuarter() {
        try {
            LogUtil.m71801d("MeishuAdMediaListenerAdapter", "send onVideoOneQuarter");
            String[] strArr = this.f61226c.f60697k;
            if (strArr != null) {
                for (String str : strArr) {
                    if (!TextUtils.isEmpty(str)) {
                        C16063a0.m71815a(this.f61225b, C16088i0.m71902a(str), new C16087i());
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.meishu_ad.nativ.InterfaceC16232e
    public void onVideoPause() {
        try {
            LogUtil.m71801d("MeishuAdMediaListenerAdapter", "send onVideoPause");
            String[] strArr = this.f61226c.f60701o;
            if (strArr != null) {
                for (String str : strArr) {
                    if (!TextUtils.isEmpty(str)) {
                        C16063a0.m71815a(this.f61225b, C16088i0.m71902a(str), new C16087i());
                    }
                }
            }
            RecyclerAdMediaListener recyclerAdMediaListener = this.f61224a;
            if (recyclerAdMediaListener != null) {
                recyclerAdMediaListener.onVideoPause();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.meishu_ad.nativ.InterfaceC16232e
    public void onVideoResume() {
        try {
            LogUtil.m71801d("MeishuAdMediaListenerAdapter", "send onVideoResume");
            String[] strArr = this.f61226c.f60702p;
            if (strArr != null) {
                for (String str : strArr) {
                    if (!TextUtils.isEmpty(str)) {
                        C16063a0.m71815a(this.f61225b, C16088i0.m71902a(str), new C16087i());
                    }
                }
            }
            RecyclerAdMediaListener recyclerAdMediaListener = this.f61224a;
            if (recyclerAdMediaListener != null) {
                recyclerAdMediaListener.onVideoResume();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.meishu_ad.nativ.InterfaceC16232e
    public void onVideoStart() {
        try {
            if (C16062a.m71813b(this.f61226c)) {
                LogUtil.dev("MeishuAdMediaListenerAdapter", "has video start. return");
                return;
            }
            if (!this.f61227d) {
                LogUtil.m71801d("MeishuAdMediaListenerAdapter", "send onVideoStart");
                this.f61227d = true;
                this.f61226c.setHasVideoStart(true);
                String[] strArr = this.f61226c.f60696j;
                if (strArr != null) {
                    for (String str : strArr) {
                        if (!TextUtils.isEmpty(str)) {
                            C16063a0.m71815a(this.f61225b, C16088i0.m71902a(str), new C16087i());
                        }
                    }
                }
            }
            RecyclerAdMediaListener recyclerAdMediaListener = this.f61224a;
            if (recyclerAdMediaListener != null) {
                recyclerAdMediaListener.onVideoStart();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.meishu_ad.nativ.InterfaceC16232e
    public void onVideoThreeQuarter() {
        try {
            LogUtil.m71801d("MeishuAdMediaListenerAdapter", "send onVideoThreeQuarter");
            String[] strArr = this.f61226c.f60699m;
            if (strArr != null) {
                for (String str : strArr) {
                    if (!TextUtils.isEmpty(str)) {
                        C16063a0.m71815a(this.f61225b, C16088i0.m71902a(str), new C16087i());
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.meishu_ad.nativ.InterfaceC16232e
    public void onVideoUnmute() {
        try {
            LogUtil.m71801d("MeishuAdMediaListenerAdapter", "send onVideoUnmute");
            String[] strArr = this.f61226c.f60705s;
            if (strArr != null) {
                for (String str : strArr) {
                    if (!TextUtils.isEmpty(str)) {
                        C16063a0.m71815a(this.f61225b, C16088i0.m71902a(str), new C16087i());
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
