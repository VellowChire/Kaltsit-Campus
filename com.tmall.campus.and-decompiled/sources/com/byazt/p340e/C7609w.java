package com.byazt.p340e;

import com.byazt.p356et.C7702vf;
import com.byazt.p356et.C7703w;
import com.byazt.p428i.InterfaceC8204mj;
import com.byazt.p428i.InterfaceC8208y;
import com.byazt.p532mx.C9018t;
import com.byazt.p645s.C9879t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;
import java.util.List;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: renamed from: com.byazt.e.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_MTU, 80})
public class C7609w implements InterfaceC8208y {
    @Override // com.byazt.p428i.InterfaceC8208y
    /* JADX INFO: renamed from: vf */
    public InterfaceC8204mj mo32950vf(String str, List<C9879t> list) throws IOException {
        OkHttpClient okHttpClientM42261tn = C9018t.m42261tn();
        if (okHttpClientM42261tn == null) {
            throw new IOException("can't get httpClient");
        }
        Request.Builder builderHead = new Request.Builder().url(str).head();
        if (list != null && list.size() > 0) {
            for (C9879t c9879t : list) {
                builderHead.addHeader(c9879t.m47636vf(), C7703w.m33502mj(c9879t.m47635a()));
            }
        }
        final Call callNewCall = okHttpClientM42261tn.newCall(builderHead.build());
        final Response responseExecute = callNewCall.execute();
        if (responseExecute == null) {
            throw new IOException("can't get response");
        }
        if (C7702vf.m33461vf(2097152)) {
            responseExecute.close();
        }
        return new InterfaceC8204mj() { // from class: com.byazt.e.w.1
            @Override // com.byazt.p428i.InterfaceC8204mj
            /* JADX INFO: renamed from: vf */
            public String mo32907vf(String str2) {
                return responseExecute.header(str2);
            }

            @Override // com.byazt.p428i.InterfaceC8204mj
            /* JADX INFO: renamed from: a */
            public int mo32902a() throws IOException {
                return responseExecute.code();
            }

            @Override // com.byazt.p428i.InterfaceC8204mj
            /* JADX INFO: renamed from: t */
            public void mo32905t() {
                Call call = callNewCall;
                if (call == null || call.isCanceled()) {
                    return;
                }
                callNewCall.cancel();
            }
        };
    }
}
