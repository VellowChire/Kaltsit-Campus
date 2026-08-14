package com.meishu.sdk.meishu_ad.nativ;

import android.media.MediaPlayer;
import com.meishu.sdk.C15841R;
import com.meishu.sdk.core.safe.C16031g;
import com.meishu.sdk.core.utils.LogUtil;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.nativ.g */
/* JADX INFO: compiled from: NormalMediaView.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16234g extends C16031g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ NormalMediaView f60714a;

    public C16234g(NormalMediaView normalMediaView) {
        this.f60714a = normalMediaView;
    }

    @Override // com.meishu.sdk.core.safe.C16031g
    public boolean safeOnInfo(MediaPlayer mediaPlayer, int i, int i2) {
        NormalMediaView normalMediaView = this.f60714a;
        if (!normalMediaView.f60638b.f60991g) {
            return true;
        }
        if (i == 701) {
            normalMediaView.f60639c.m71670b(C15841R.id.ms_progress_loading).m71672d(0);
            LogUtil.m71801d(this.f60714a.f60636a, "MediaPlayer.MEDIA_INFO_BUFFERING_START");
        } else if (i == 702) {
            normalMediaView.f60639c.m71670b(C15841R.id.ms_progress_loading).m71672d(8);
            LogUtil.m71801d(this.f60714a.f60636a, "MediaPlayer.MEDIA_INFO_BUFFERING_END");
        }
        MediaPlayer.OnInfoListener onInfoListener = this.f60714a.f60616D;
        if (onInfoListener != null) {
            onInfoListener.onInfo(mediaPlayer, i, i2);
        }
        return true;
    }
}
