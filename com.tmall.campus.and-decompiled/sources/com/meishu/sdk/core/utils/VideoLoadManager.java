package com.meishu.sdk.core.utils;

import com.meishu.sdk.activity.C15897a;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.bquery.C15948g;
import com.meishu.sdk.core.bquery.InterfaceC15949h;
import com.meishu.sdk.core.domain.HttpResponse;
import com.meishu.sdk.core.safe.RunnableC16036l;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class VideoLoadManager {

    /* JADX INFO: renamed from: b */
    public static VideoLoadManager f60088b;

    /* JADX INFO: renamed from: a */
    public final Map<String, C16061d> f60089a = new HashMap();

    public enum LoadState {
        IDLE,
        LOADING,
        SUCCESS,
        FAILED
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.VideoLoadManager$a */
    public class C16058a implements InterfaceC16134y {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f60090a;

        public C16058a(String str) {
            this.f60090a = str;
        }

        @Override // com.meishu.sdk.core.utils.InterfaceC16134y
        public void onFailure(@NotNull IOException iOException) {
            VideoLoadManager videoLoadManager = VideoLoadManager.this;
            String str = this.f60090a;
            StringBuilder sbM71655a = C15897a.m71655a("load video error: ");
            sbM71655a.append(iOException.getMessage());
            videoLoadManager.m71807a(str, -1, sbM71655a.toString());
        }

        @Override // com.meishu.sdk.core.utils.InterfaceC16134y
        public void onResponse(HttpResponse<byte[]> httpResponse) throws IOException {
            if (httpResponse != null) {
                try {
                    if (httpResponse.isSuccessful()) {
                        byte[] responseBody = httpResponse.getResponseBody();
                        if (responseBody == null || responseBody.length <= 0) {
                            VideoLoadManager.this.m71807a(this.f60090a, -1, "load video error: empty response");
                            return;
                        }
                        String str = this.f60090a;
                        try {
                            File fileM71674a = C15948g.m71674a(str, (String) null);
                            C15948g.m71676a(fileM71674a, responseBody);
                            if (fileM71674a == null || !fileM71674a.exists() || fileM71674a.length() <= 0) {
                                VideoLoadManager.this.m71807a(this.f60090a, -1, "load file error");
                                return;
                            }
                            VideoLoadManager videoLoadManager = VideoLoadManager.this;
                            synchronized (videoLoadManager) {
                                C16061d c16061d = videoLoadManager.f60089a.get(str);
                                if (c16061d != null) {
                                    c16061d.f60097a = LoadState.SUCCESS;
                                    c16061d.f60098b = fileM71674a;
                                    videoLoadManager.m71809a(str, fileM71674a, false);
                                }
                            }
                            return;
                        } catch (Throwable th) {
                            th.printStackTrace();
                            VideoLoadManager.this.m71807a(this.f60090a, -1, "load file error");
                            return;
                        }
                    }
                } catch (Throwable th2) {
                    VideoLoadManager videoLoadManager2 = VideoLoadManager.this;
                    String str2 = this.f60090a;
                    StringBuilder sbM71655a = C15897a.m71655a("load video error: ");
                    sbM71655a.append(th2.getMessage());
                    videoLoadManager2.m71807a(str2, -1, sbM71655a.toString());
                    th2.printStackTrace();
                    return;
                }
            }
            VideoLoadManager.this.m71807a(this.f60090a, -1, "load video error: unsuccessful response");
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.VideoLoadManager$b */
    public class C16059b extends RunnableC16036l {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ List f60092a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f60093b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ File f60094c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ boolean f60095d;

        public C16059b(VideoLoadManager videoLoadManager, List list, String str, File file, boolean z) {
            this.f60092a = list;
            this.f60093b = str;
            this.f60094c = file;
            this.f60095d = z;
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            for (InterfaceC15949h interfaceC15949h : this.f60092a) {
                if (interfaceC15949h != null) {
                    interfaceC15949h.mo71665a(this.f60093b, this.f60094c, this.f60095d);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.VideoLoadManager$c */
    public static /* synthetic */ class C16060c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f60096a;

        static {
            int[] iArr = new int[LoadState.values().length];
            f60096a = iArr;
            try {
                iArr[LoadState.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f60096a[LoadState.FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f60096a[LoadState.LOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f60096a[LoadState.IDLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.VideoLoadManager$d */
    public static class C16061d {

        /* JADX INFO: renamed from: b */
        public File f60098b;

        /* JADX INFO: renamed from: c */
        public int f60099c;

        /* JADX INFO: renamed from: d */
        public String f60100d;

        /* JADX INFO: renamed from: a */
        public LoadState f60097a = LoadState.IDLE;

        /* JADX INFO: renamed from: e */
        public List<InterfaceC15949h<File>> f60101e = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m71808a(String str, int i, boolean z, InterfaceC15949h<File> interfaceC15949h, boolean z2) {
        try {
            C16061d c16061d = this.f60089a.get(str);
            if (c16061d == null) {
                c16061d = new C16061d();
                this.f60089a.put(str, c16061d);
            }
            int i2 = C16060c.f60096a[c16061d.f60097a.ordinal()];
            if (i2 == 1) {
                File file = c16061d.f60098b;
                if (file == null || !file.exists()) {
                    c16061d.f60097a = LoadState.IDLE;
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis() - c16061d.f60098b.lastModified();
                    if (c16061d.f60098b.length() > 0 && jCurrentTimeMillis < i) {
                        File file2 = c16061d.f60098b;
                        if (interfaceC15949h != null) {
                            SdkHandler.getInstance().runOnUiThread(new C16116r1(this, interfaceC15949h, str, file2, true));
                        }
                        return;
                    }
                    c16061d.f60098b.delete();
                    c16061d.f60097a = LoadState.IDLE;
                }
            } else if (i2 == 2) {
                if (!z2 && interfaceC15949h != null) {
                    SdkHandler.runOnMainThread(new C16119s1(this, interfaceC15949h, c16061d.f60099c, c16061d.f60100d));
                }
                c16061d.f60097a = LoadState.IDLE;
                c16061d.f60101e.clear();
            } else if (i2 == 3) {
                if (interfaceC15949h != null) {
                    c16061d.f60101e.add(interfaceC15949h);
                }
                return;
            }
            if (interfaceC15949h != null) {
                c16061d.f60101e.add(interfaceC15949h);
            }
            if (z) {
                C15948g.m71675a(AdSdk.getContext());
            }
            File file3 = null;
            File fileM71673a = C15948g.m71673a(C15948g.m71678b(AdSdk.getContext()), str, null);
            if (fileM71673a != null && fileM71673a.exists()) {
                file3 = fileM71673a;
            }
            if (file3 != null && file3.exists()) {
                long jCurrentTimeMillis2 = System.currentTimeMillis() - file3.lastModified();
                if (file3.length() > 0 && jCurrentTimeMillis2 < i) {
                    c16061d.f60097a = LoadState.SUCCESS;
                    c16061d.f60098b = file3;
                    m71809a(str, file3, true);
                    return;
                }
                file3.delete();
            }
            c16061d.f60097a = LoadState.LOADING;
            C16063a0.m71818a(str, (InterfaceC16134y) new C16058a(str), false);
        } catch (Throwable th) {
            StringBuilder sbM71655a = C15897a.m71655a("load video error: ");
            sbM71655a.append(th.getMessage());
            m71807a(str, -1, sbM71655a.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m71807a(String str, int i, String str2) {
        C16061d c16061d = this.f60089a.get(str);
        if (c16061d != null) {
            c16061d.f60097a = LoadState.FAILED;
            c16061d.f60099c = i;
            c16061d.f60100d = str2;
            C16061d c16061d2 = this.f60089a.get(str);
            if (c16061d2 != null && !c16061d2.f60101e.isEmpty()) {
                ArrayList arrayList = new ArrayList(c16061d2.f60101e);
                c16061d2.f60101e.clear();
                SdkHandler.runOnMainThread(new C16113q1(this, arrayList, i, str2));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m71809a(String str, File file, boolean z) {
        C16061d c16061d = this.f60089a.get(str);
        if (c16061d == null || c16061d.f60101e.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(c16061d.f60101e);
        c16061d.f60101e.clear();
        SdkHandler.getInstance().runOnUiThread(new C16059b(this, arrayList, str, file, z));
    }
}
