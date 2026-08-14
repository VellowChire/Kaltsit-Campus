package com.byazt.p648sd;

import com.byazt.p295cb.C7321l;
import com.byazt.p432ie.C8276vf;
import com.byazt.p493kx.C8759w;
import com.byazt.p498ld.C8782a;
import com.byazt.p526mq.C8962vf;
import com.byazt.p532mx.Downloader;
import com.byazt.p533my.C9031ju;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p782y.InterfaceC10872t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.sd.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SEEK_INTERRUPT, 73})
public class C9889i implements InterfaceC10872t {
    @Override // com.byazt.p782y.InterfaceC10872t
    /* JADX INFO: renamed from: vf */
    public void mo42306vf(int i, String str, JSONObject jSONObject) {
        C8782a c8782aM40720vf;
        DownloadInfo downloadInfo = Downloader.getInstance(C7321l.getContext()).getDownloadInfo(i);
        if (downloadInfo == null || (c8782aM40720vf = C8759w.m40707vf().m40720vf(downloadInfo)) == null) {
            return;
        }
        if ("install_view_result".equals(str)) {
            jSONObject = C9031ju.m42415vf(jSONObject);
            C8276vf.m37789vf(jSONObject, downloadInfo);
            C9031ju.m42418vf(jSONObject, "model_id", Long.valueOf(c8782aM40720vf.mo40673a()));
        }
        C8962vf.m41961vf().m41969a(str, jSONObject, c8782aM40720vf);
    }

    @Override // com.byazt.p782y.InterfaceC10872t
    /* JADX INFO: renamed from: a */
    public void mo42305a(int i, String str, JSONObject jSONObject) {
        C8782a c8782aM40720vf;
        DownloadInfo downloadInfo = Downloader.getInstance(C7321l.getContext()).getDownloadInfo(i);
        if (downloadInfo == null || (c8782aM40720vf = C8759w.m40707vf().m40720vf(downloadInfo)) == null) {
            return;
        }
        C8962vf.m41961vf().m41983vf(str, jSONObject, c8782aM40720vf);
    }
}
