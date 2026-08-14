package p007cj.mobile.p013jt.common.video.cache;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import p007cj.mobile.p013jt.common.log.C2168a;

/* JADX INFO: renamed from: cj.mobile.jt.common.video.cache.a */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2368a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f3366a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2370c f3367b;

    public RunnableC2368a(C2370c c2370c, String str) {
        this.f3367b = c2370c;
        this.f3366a = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0193 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.net.HttpURLConnection] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws Throwable {
        ?? r4;
        HttpURLConnection httpURLConnection;
        C2370c c2370c;
        InputStream inputStream = null;
        try {
            try {
                C2168a.m1336a("VideoCacheManager", "Starting network download: " + this.f3366a);
                httpURLConnection = (HttpURLConnection) new URL(this.f3366a).openConnection();
                try {
                    httpURLConnection.setConnectTimeout(10000);
                    httpURLConnection.setReadTimeout(30000);
                    httpURLConnection.setRequestMethod("GET");
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == 200) {
                        inputStream = httpURLConnection.getInputStream();
                        this.f3367b.getClass();
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr = new byte[8192];
                        while (true) {
                            int i = inputStream.read(bArr);
                            if (i == -1) {
                                break;
                            } else {
                                byteArrayOutputStream.write(bArr, 0, i);
                            }
                        }
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        if (byteArray.length > 0) {
                            C2168a.m1336a("VideoCacheManager", "Network download completed: " + this.f3366a + ", size: " + (byteArray.length / 1024) + "KB");
                            try {
                                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArray);
                                boolean zM1579a = this.f3367b.f3370a.m1579a(this.f3366a, byteArrayInputStream);
                                byteArrayInputStream.close();
                                if (zM1579a) {
                                    C2168a.m1336a("VideoCacheManager", "Saved to disk cache: " + this.f3366a);
                                    C2370c.m1571a(this.f3367b, this.f3366a);
                                } else {
                                    C2168a.m1341c("VideoCacheManager", "Failed to save to disk cache: " + this.f3366a);
                                    C2370c.m1572a(this.f3367b, this.f3366a, "Failed to save to disk cache");
                                }
                            } catch (IOException e) {
                                C2168a.m1337a("VideoCacheManager", "Error saving to disk cache: " + this.f3366a, e);
                                C2370c.m1572a(this.f3367b, this.f3366a, "Error saving to disk cache: " + e.getMessage());
                            }
                        } else {
                            C2370c.m1572a(this.f3367b, this.f3366a, "Empty response data");
                        }
                    } else {
                        C2370c.m1572a(this.f3367b, this.f3366a, "HTTP error: " + responseCode);
                    }
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e2) {
                            C2168a.m1337a("VideoCacheManager", "Failed to close input stream", e2);
                        }
                    }
                    httpURLConnection.disconnect();
                    c2370c = this.f3367b;
                } catch (Exception e3) {
                    e = e3;
                    C2168a.m1337a("VideoCacheManager", "Network download failed: " + this.f3366a, e);
                    C2370c.m1572a(this.f3367b, this.f3366a, "Network error: " + e.getMessage());
                    if (0 != 0) {
                        try {
                            inputStream.close();
                        } catch (IOException e4) {
                            C2168a.m1337a("VideoCacheManager", "Failed to close input stream", e4);
                        }
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    c2370c = this.f3367b;
                }
            } catch (Throwable th) {
                th = th;
                r4 = "Starting network download: ";
                if (0 != 0) {
                    try {
                        inputStream.close();
                    } catch (IOException e5) {
                        C2168a.m1337a("VideoCacheManager", "Failed to close input stream", e5);
                    }
                }
                if (r4 != 0) {
                    r4.disconnect();
                }
                this.f3367b.f3371b.remove(this.f3366a);
                throw th;
            }
        } catch (Exception e6) {
            e = e6;
            httpURLConnection = null;
        } catch (Throwable th2) {
            th = th2;
            r4 = 0;
            if (0 != 0) {
            }
            if (r4 != 0) {
            }
            this.f3367b.f3371b.remove(this.f3366a);
            throw th;
        }
        c2370c.f3371b.remove(this.f3366a);
    }
}
