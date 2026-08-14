package com.smartdigimkt.p1384p2;

import com.anythink.core.common.inner.p124b.C4691b;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.kwad.sdk.api.core.RequestParamsUtils;
import com.smartdigimkt.p1332g4.AbstractC17996b;
import com.smartdigimkt.p1332g4.C17995a;
import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import java.io.BufferedInputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.Locale;
import java.util.zip.GZIPInputStream;
import mtopsdk.network.util.Constants;
import org.apache.http.conn.ConnectTimeoutException;

/* JADX INFO: renamed from: com.smartdigimkt.p2.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C18455b {

    /* JADX INFO: renamed from: b */
    public InterfaceC18021b f68234b;

    /* JADX INFO: renamed from: a */
    public final String f68233a = C18455b.class.getSimpleName();

    /* JADX INFO: renamed from: c */
    public int f68235c = 0;

    /* JADX INFO: renamed from: a */
    public static HashMap m77425a() {
        HashMap map = new HashMap();
        map.put(Constants.Protocol.CONTENT_ENCODING, "gzip");
        map.put(RequestParamsUtils.USER_AGENT_KEY, AbstractC19244h.m78292p());
        map.put("Accept-Language", Locale.getDefault().toString());
        map.put("Accept", "application/x-www-form-urlencoded,application/json,text/plain,text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8");
        map.put("Content-Type", "application/json");
        return map;
    }

    /* JADX INFO: renamed from: a */
    public static InputStream m77424a(HttpURLConnection httpURLConnection) {
        InputStream inputStream;
        try {
            inputStream = httpURLConnection.getInputStream();
        } catch (Exception unused) {
            inputStream = null;
        }
        if (!"gzip".equalsIgnoreCase(httpURLConnection.getHeaderField(Constants.Protocol.CONTENT_ENCODING))) {
            return inputStream;
        }
        try {
            byte[] bArr = new byte[2];
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
            bufferedInputStream.mark(2);
            int i = bufferedInputStream.read(bArr);
            bufferedInputStream.reset();
            return (i == -1 || (((bArr[1] & 255) << 8) | (bArr[0] & 255)) != 35615) ? bufferedInputStream : new GZIPInputStream(bufferedInputStream);
        } catch (Exception unused2) {
            return inputStream;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m77426a(String str) {
        InterfaceC18021b interfaceC18021b = this.f68234b;
        if (interfaceC18021b != null) {
            interfaceC18021b.mo76495a(AVMDLDataLoader.KeyIsEnableEventInfo, str);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m77427a(String str, C17995a c17995a) {
        InterfaceC18021b interfaceC18021b = this.f68234b;
        if (interfaceC18021b != null) {
            interfaceC18021b.mo76496a(AVMDLDataLoader.KeyIsEnableEventInfo, str, c17995a);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m77428a(ConnectTimeoutException connectTimeoutException) {
        C17995a c17995aM77003a = AbstractC17996b.m77003a(C4691b.f13854i, connectTimeoutException + "");
        InterfaceC18021b interfaceC18021b = this.f68234b;
        if (interfaceC18021b != null) {
            interfaceC18021b.mo76496a(AVMDLDataLoader.KeyIsEnableEventInfo, "Connect timeout.", c17995aM77003a);
        }
    }
}
