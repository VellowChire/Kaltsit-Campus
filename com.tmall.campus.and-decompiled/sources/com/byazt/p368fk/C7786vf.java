package com.byazt.p368fk;

import com.byazt.p401gx.C8090w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

/* JADX INFO: renamed from: com.byazt.fk.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_THREAD_PRIORITY, 16})
public class C7786vf implements InterfaceC7782dt {

    /* JADX INFO: renamed from: vf */
    public final HttpURLConnection f33266vf;

    public C7786vf(HttpURLConnection httpURLConnection) {
        this.f33266vf = httpURLConnection;
    }

    @Override // com.byazt.p368fk.InterfaceC7782dt
    /* JADX INFO: renamed from: vf */
    public boolean mo34292vf() {
        try {
            return this.f33266vf.getResponseCode() / 100 == 2;
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // com.byazt.p368fk.InterfaceC7782dt
    /* JADX INFO: renamed from: a */
    public InputStream mo34289a() throws IOException {
        return this.f33266vf.getInputStream();
    }

    @Override // com.byazt.p368fk.InterfaceC7782dt
    /* JADX INFO: renamed from: t */
    public String mo34291t() {
        return this.f33266vf.getContentType();
    }

    @Override // com.byazt.p368fk.InterfaceC7782dt
    /* JADX INFO: renamed from: dt */
    public String mo34290dt() {
        try {
            if (mo34292vf()) {
                return null;
            }
            return "Unable to fetch " + this.f33266vf.getURL() + ". Failed with " + this.f33266vf.getResponseCode() + "\n" + m34301vf(this.f33266vf);
        } catch (IOException e) {
            C8090w.m36333vf("get error failed ", e);
            return e.getMessage();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f33266vf.disconnect();
    }

    /* JADX INFO: renamed from: vf */
    private String m34301vf(HttpURLConnection httpURLConnection) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb.append(line);
                    sb.append('\n');
                } else {
                    try {
                        break;
                    } catch (Exception unused) {
                    }
                }
            } finally {
                try {
                    bufferedReader.close();
                } catch (Exception unused2) {
                }
            }
        }
        return sb.toString();
    }
}
