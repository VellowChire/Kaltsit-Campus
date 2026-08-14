package com.meishu.sdk.platform.p1179ms.recycler;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.meishu.sdk.core.domain.LayoutBean;
import com.meishu.sdk.core.p1175ad.recycler.RecyclerMixAdLoader;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.utils.C16079f0;
import com.meishu.sdk.core.utils.SdkHandler;
import com.meishu.sdk.meishu_ad.nativ.NormalMediaView;
import java.util.Hashtable;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.g */
/* JADX INFO: compiled from: MeishuPreRenderAdapter.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16490g extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f61235a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f61236b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ImageView f61237c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ LayoutBean.StyleBean f61238d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ RelativeLayout f61239e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C16492i f61240f;

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.g$a */
    /* JADX INFO: compiled from: MeishuPreRenderAdapter.java */
    public class a extends RunnableC16036l {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Bitmap f61241a;

        public a(Bitmap bitmap) {
            this.f61241a = bitmap;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            if (this.f61241a != null) {
                ((RecyclerMixAdLoader) C16490g.this.f61240f.f61250b.getAdLoader()).getAccept_ad_width();
                Integer accept_ad_height = ((RecyclerMixAdLoader) C16490g.this.f61240f.f61250b.getAdLoader()).getAccept_ad_height();
                Bitmap.Config config = this.f61241a.getConfig();
                Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
                Bitmap bitmapCopy = config == config2 ? this.f61241a : this.f61241a.copy(config2, true);
                if (bitmapCopy != null) {
                    C16490g.this.f61236b.getApplicationContext();
                    Bitmap bitmapM71880a = C16079f0.m71880a(bitmapCopy, 25);
                    if (bitmapM71880a != null) {
                        int width = this.f61241a.getWidth();
                        int height = this.f61241a.getHeight();
                        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) C16490g.this.f61237c.getLayoutParams();
                        if (accept_ad_height != null && accept_ad_height.intValue() > 0) {
                            height = accept_ad_height.intValue();
                        }
                        LayoutBean.StyleBean styleBean = C16490g.this.f61238d;
                        if (styleBean != null && (styleBean.getType() == 201 || C16490g.this.f61238d.getType() == 101 || C16490g.this.f61238d.getType() == 601)) {
                            if ((width * 1.0f) / height >= 1.77d || accept_ad_height == null || accept_ad_height.intValue() != -1) {
                                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) C16490g.this.f61239e.getLayoutParams();
                                layoutParams2.width = -1;
                                layoutParams2.height = -2;
                                C16490g.this.f61239e.setLayoutParams(layoutParams2);
                            } else {
                                height = (int) Math.round(((double) C16490g.this.f61236b.getResources().getDisplayMetrics().widthPixels) / 1.77d);
                                int iRound = (int) Math.round(((double) height) * 1.77d);
                                layoutParams.width = -1;
                                layoutParams.height = height;
                                layoutParams.addRule(14);
                                C16490g.this.f61237c.setLayoutParams(layoutParams);
                                RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) C16490g.this.f61239e.getLayoutParams();
                                layoutParams3.width = -1;
                                layoutParams3.height = height;
                                C16490g.this.f61239e.setLayoutParams(layoutParams3);
                                ((NormalMediaView) C16490g.this.f61240f.f61249a.getMediaView()).setContainerWidth(iRound);
                                ((NormalMediaView) C16490g.this.f61240f.f61249a.getMediaView()).setContainerHeight(height);
                                ((NormalMediaView) C16490g.this.f61240f.f61249a.getMediaView()).f60631S = true;
                            }
                        }
                        LayoutBean.StyleBean styleBean2 = C16490g.this.f61238d;
                        if (styleBean2 != null && ((styleBean2.getType() == 301 || C16490g.this.f61238d.getType() == 401) && (width * 1.0f) / height < 1.77d && accept_ad_height != null && accept_ad_height.intValue() == -1)) {
                            ((NormalMediaView) C16490g.this.f61240f.f61249a.getMediaView()).f60631S = true;
                        }
                        C16490g.this.f61237c.setImageBitmap(bitmapM71880a);
                    }
                }
            }
            C16490g.this.f61239e.setVisibility(0);
        }
    }

    public C16490g(C16492i c16492i, String str, Context context, ImageView imageView, LayoutBean.StyleBean styleBean, RelativeLayout relativeLayout) {
        this.f61240f = c16492i;
        this.f61235a = str;
        this.f61236b = context;
        this.f61237c = imageView;
        this.f61238d = styleBean;
        this.f61239e = relativeLayout;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        Bitmap frameAtTime;
        try {
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(this.f61235a, new Hashtable());
                frameAtTime = mediaMetadataRetriever.getFrameAtTime();
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
                frameAtTime = null;
            }
            SdkHandler.getInstance().runOnUiThread(new a(frameAtTime));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
