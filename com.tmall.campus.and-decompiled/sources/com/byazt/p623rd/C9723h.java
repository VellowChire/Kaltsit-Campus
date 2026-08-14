package com.byazt.p623rd;

import android.text.TextUtils;
import com.byazt.p645s.C9879t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_ability.connection.MUSConnectionModule;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;

/* JADX INFO: renamed from: com.byazt.rd.h */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_UPDATE_TIMESTAMP_MODE, 417})
public class C9723h {
    /* JADX INFO: renamed from: vf */
    public static HttpURLConnection m46843vf(String str, Map<String, String> map) {
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        } catch (Exception unused) {
        }
        try {
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setRequestProperty("accept", "*/*");
            httpURLConnection.setRequestProperty(MUSConnectionModule.NAME, "Keep-Alive");
            if (map != null && !map.isEmpty()) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                }
            }
            httpURLConnection.connect();
            int responseCode = httpURLConnection.getResponseCode();
            return ((responseCode < 200 || responseCode >= 300) && responseCode >= 300 && responseCode < 400) ? m46843vf(httpURLConnection.getHeaderField("Location"), map) : httpURLConnection;
        } catch (Exception unused2) {
            httpURLConnection2 = httpURLConnection;
            return httpURLConnection2;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static Map<String, String> m46844vf(HttpURLConnection httpURLConnection) {
        HashMap map = new HashMap();
        int size = httpURLConnection.getHeaderFields().size();
        for (int i = 0; i < size; i++) {
            map.put(httpURLConnection.getHeaderFieldKey(i), httpURLConnection.getHeaderField(i));
        }
        return map;
    }

    /* JADX INFO: renamed from: vf */
    public static vf m46842vf(String str, List<C9879t> list) throws IOException {
        int responseCode;
        HashMap map = new HashMap();
        if (list != null && !list.isEmpty()) {
            for (C9879t c9879t : list) {
                map.put(c9879t.m47636vf(), c9879t.m47635a());
            }
        }
        HttpURLConnection httpURLConnectionM46843vf = m46843vf(str, map);
        if (httpURLConnectionM46843vf == null || (responseCode = httpURLConnectionM46843vf.getResponseCode()) < 200 || responseCode >= 300) {
            return null;
        }
        Map<String, String> mapM46844vf = m46844vf(httpURLConnectionM46843vf);
        InputStream inputStream = httpURLConnectionM46843vf.getInputStream();
        String contentEncoding = httpURLConnectionM46843vf.getContentEncoding();
        if (!TextUtils.isEmpty(contentEncoding) && contentEncoding.contains("gzip")) {
            inputStream = new GZIPInputStream(inputStream);
        }
        return new vf(inputStream, mapM46844vf, responseCode, httpURLConnectionM46843vf);
    }

    /* JADX INFO: renamed from: com.byazt.rd.h$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_UPDATE_TIMESTAMP_MODE, MediaPlayer.MEDIA_PLAYER_OPTION_FORCE_CLOSE_CODEC})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public Map<String, String> f43749a;

        /* JADX INFO: renamed from: dt */
        public HttpURLConnection f43750dt;

        /* JADX INFO: renamed from: t */
        public int f43751t;

        /* JADX INFO: renamed from: vf */
        public InputStream f43752vf;

        public vf(InputStream inputStream, Map<String, String> map, int i, HttpURLConnection httpURLConnection) {
            this.f43752vf = inputStream;
            this.f43749a = map;
            this.f43751t = i;
            this.f43750dt = httpURLConnection;
        }
    }
}
