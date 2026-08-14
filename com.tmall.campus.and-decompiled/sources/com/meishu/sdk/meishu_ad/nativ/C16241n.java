package com.meishu.sdk.meishu_ad.nativ;

import android.media.MediaPlayer;
import com.meishu.sdk.core.safe.C16030f;
import com.meishu.sdk.core.utils.LogUtil;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.nativ.n */
/* JADX INFO: compiled from: NormalMediaView.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16241n extends C16030f {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ NormalMediaView f60721a;

    public C16241n(NormalMediaView normalMediaView) {
        this.f60721a = normalMediaView;
    }

    @Override // com.meishu.sdk.core.safe.C16030f
    /* JADX INFO: renamed from: a */
    public boolean mo71782a(MediaPlayer mediaPlayer, int i, int i2) {
        LogUtil.m71802e(this.f60721a.f60636a, "MediaPlayer onError" + i + TextNode.PADDING_TEXT + i2);
        InterfaceC16232e interfaceC16232e = this.f60721a.f60615C;
        if (interfaceC16232e != null) {
            interfaceC16232e.onVideoError();
        }
        InterfaceC16228a interfaceC16228a = this.f60721a.f60617E;
        if (interfaceC16228a != null) {
            interfaceC16228a.onAdRenderFail("MediaPlayer onError", i);
        }
        this.f60721a.m72092d();
        return true;
    }
}
