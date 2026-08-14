package com.byazt.p340e;

import android.net.Uri;
import android.text.TextUtils;
import com.byazt.p356et.C7703w;
import com.byazt.p356et.C7704y;
import com.byazt.p428i.AbstractC8202i;
import com.byazt.p428i.IDownloadHttpService;
import com.byazt.p428i.InterfaceC8201g;
import com.byazt.p505ln.C8826qa;
import com.byazt.p532mx.C9018t;
import com.byazt.p645s.C9879t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.zip.GZIPInputStream;
import mtopsdk.network.util.Constants;
import okhttp3.Call;
import okhttp3.Dns;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: renamed from: com.byazt.e.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_MTU, 120})
public class C7605mj implements IDownloadHttpService {

    /* JADX INFO: renamed from: vf */
    public final C7704y<String, OkHttpClient> f32402vf = new C7704y<>(4, 8);

    @Override // com.byazt.p428i.IDownloadHttpService
    public InterfaceC8201g downloadWithConnection(int i, String str, List<C9879t> list) throws IOException {
        String strM47635a;
        OkHttpClient okHttpClientM42261tn;
        Request.Builder builderUrl = new Request.Builder().url(str);
        if (list == null || list.size() <= 0) {
            strM47635a = null;
        } else {
            strM47635a = null;
            for (C9879t c9879t : list) {
                String strM47636vf = c9879t.m47636vf();
                if (strM47635a == null && "ss_d_request_host_ip_114".equals(strM47636vf)) {
                    strM47635a = c9879t.m47635a();
                } else {
                    builderUrl.addHeader(strM47636vf, C7703w.m33502mj(c9879t.m47635a()));
                }
            }
        }
        if (!TextUtils.isEmpty(strM47635a)) {
            okHttpClientM42261tn = m32901vf(str, strM47635a);
        } else {
            okHttpClientM42261tn = C9018t.m42261tn();
        }
        if (okHttpClientM42261tn == null) {
            throw new IOException("can't get httpClient");
        }
        final Call callNewCall = okHttpClientM42261tn.newCall(builderUrl.build());
        final Response responseExecute = callNewCall.execute();
        if (responseExecute == null) {
            throw new IOException("can't get response");
        }
        final ResponseBody responseBodyBody = responseExecute.body();
        if (responseBodyBody == null) {
            return null;
        }
        InputStream inputStreamByteStream = responseBodyBody.byteStream();
        String strHeader = responseExecute.header(Constants.Protocol.CONTENT_ENCODING);
        final InputStream gZIPInputStream = (strHeader == null || !"gzip".equalsIgnoreCase(strHeader) || (inputStreamByteStream instanceof GZIPInputStream)) ? inputStreamByteStream : new GZIPInputStream(inputStreamByteStream);
        return new AbstractC8202i() { // from class: com.byazt.e.mj.1
            @Override // com.byazt.p428i.InterfaceC8201g
            /* JADX INFO: renamed from: vf */
            public InputStream mo32906vf() throws IOException {
                return gZIPInputStream;
            }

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

            @Override // com.byazt.p428i.InterfaceC8201g
            /* JADX INFO: renamed from: dt */
            public void mo32903dt() {
                try {
                    ResponseBody responseBody = responseBodyBody;
                    if (responseBody != null) {
                        responseBody.close();
                    }
                    Call call = callNewCall;
                    if (call == null || call.isCanceled()) {
                        return;
                    }
                    callNewCall.cancel();
                } catch (Throwable unused) {
                }
            }

            @Override // com.byazt.p428i.AbstractC8206vf
            /* JADX INFO: renamed from: i */
            public String mo32904i() {
                return "";
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    private OkHttpClient m32901vf(String str, final String str2) {
        try {
            final String host = Uri.parse(str).getHost();
            if (!TextUtils.isEmpty(host) && !TextUtils.isEmpty(str2)) {
                String str3 = host + "_" + str2;
                synchronized (this.f32402vf) {
                    try {
                        OkHttpClient okHttpClient = this.f32402vf.get(str3);
                        if (okHttpClient != null) {
                            return okHttpClient;
                        }
                        OkHttpClient.Builder builderM42248ot = C9018t.m42248ot();
                        builderM42248ot.dns(new Dns() { // from class: com.byazt.e.mj.2
                        });
                        OkHttpClient okHttpClientBuild = builderM42248ot.build();
                        synchronized (this.f32402vf) {
                            this.f32402vf.put(str3, okHttpClientBuild);
                        }
                        return okHttpClientBuild;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            C8826qa.m41139vf(th2);
        }
        return C9018t.m42261tn();
    }
}
