package com.meishu.sdk.platform.p1179ms.recycler;

import android.view.ViewGroup;
import com.meishu.sdk.core.p1175ad.recycler.ExpressMediaListener;
import com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener;
import com.meishu.sdk.core.safe.RunnableC16036l;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.h */
/* JADX INFO: compiled from: MeishuPreRenderAdapter.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16491h implements RecyclerAdMediaListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ViewGroup f61243a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C16492i f61244b;

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.h$a */
    /* JADX INFO: compiled from: MeishuPreRenderAdapter.java */
    public class a extends RunnableC16036l {
        public a() {
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            if (C16491h.this.f61243a.getVisibility() != 0) {
                C16491h.this.f61243a.setVisibility(0);
            }
        }
    }

    public C16491h(C16492i c16492i, ViewGroup viewGroup) {
        this.f61244b = c16492i;
        this.f61243a = viewGroup;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
    public void onProgressUpdate(long j, long j2) {
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
    public void onVideoCompleted() {
        ExpressMediaListener expressMediaListener = this.f61244b.f61256h;
        if (expressMediaListener != null) {
            expressMediaListener.onVideoCompleted();
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
    public void onVideoError() {
        ExpressMediaListener expressMediaListener = this.f61244b.f61256h;
        if (expressMediaListener != null) {
            expressMediaListener.onVideoError(-1, "视频加载出错");
        }
        this.f61244b.m72240a(-1, "视频加载出错");
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
    public void onVideoLoaded() {
        ExpressMediaListener expressMediaListener = this.f61244b.f61256h;
        if (expressMediaListener != null) {
            expressMediaListener.onVideoLoaded();
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
    public void onVideoPause() {
        ExpressMediaListener expressMediaListener = this.f61244b.f61256h;
        if (expressMediaListener != null) {
            expressMediaListener.onVideoPause();
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
    public void onVideoResume() {
        ExpressMediaListener expressMediaListener = this.f61244b.f61256h;
        if (expressMediaListener != null) {
            expressMediaListener.onVideoResume();
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
    public void onVideoStart() {
        this.f61243a.postDelayed(new a(), 2000L);
        ExpressMediaListener expressMediaListener = this.f61244b.f61256h;
        if (expressMediaListener != null) {
            expressMediaListener.onVideoStart();
        }
    }
}
