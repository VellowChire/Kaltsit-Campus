package com.meishu.sdk.meishu_ad.reward;

import android.media.MediaPlayer;
import com.meishu.sdk.core.safe.C16030f;
import com.meishu.sdk.core.utils.LogUtil;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.reward.f */
/* JADX INFO: compiled from: FullScreenMediaView.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16255f extends C16030f {
    public C16255f(FullScreenMediaView fullScreenMediaView) {
    }

    @Override // com.meishu.sdk.core.safe.C16030f
    /* JADX INFO: renamed from: a */
    public boolean mo71782a(MediaPlayer mediaPlayer, int i, int i2) {
        LogUtil.m71802e("FullScreenMediaView", "MediaPlayer onError: " + i + TextNode.PADDING_TEXT + i2);
        return false;
    }
}
