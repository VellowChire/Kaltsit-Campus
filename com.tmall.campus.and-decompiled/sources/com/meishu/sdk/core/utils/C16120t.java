package com.meishu.sdk.core.utils;

import android.text.TextUtils;
import com.meishu.sdk.core.bquery.C15948g;
import com.meishu.sdk.core.domain.HttpResponse;
import com.meishu.sdk.core.loader.InterfaceC15986d;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.utils.C16066b;
import com.meishu.sdk.core.utils.C16085h0;
import com.meishu.sdk.meishu_ad.splash.C16265d;
import com.meishu.sdk.platform.p1179ms.splash.C16510a;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.t */
/* JADX INFO: compiled from: FileUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16120t {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f60297a = 0;

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.t$a */
    /* JADX INFO: compiled from: FileUtil.java */
    public class a extends RunnableC16036l {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String[] f60298a;

        /* JADX INFO: renamed from: com.meishu.sdk.core.utils.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FileUtil.java */
        public class C26187a implements InterfaceC16134y {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ CountDownLatch f60299a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ File f60300b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ File f60301c;

            public C26187a(a aVar, CountDownLatch countDownLatch, File file, File file2) {
                this.f60299a = countDownLatch;
                this.f60300b = file;
                this.f60301c = file2;
            }

            @Override // com.meishu.sdk.core.utils.InterfaceC16134y
            public void onFailure(@NotNull IOException iOException) {
                this.f60299a.countDown();
            }

            @Override // com.meishu.sdk.core.utils.InterfaceC16134y
            public void onResponse(HttpResponse<byte[]> httpResponse) throws IOException {
                File file;
                try {
                    if (httpResponse.isSuccessful() && (file = this.f60300b) != null && file.exists() && !this.f60301c.exists()) {
                        this.f60300b.renameTo(this.f60301c);
                    }
                    File file2 = this.f60300b;
                    if (file2 != null && file2.exists()) {
                        this.f60300b.delete();
                    }
                } catch (Throwable unused) {
                }
                this.f60299a.countDown();
            }
        }

        public a(String[] strArr) {
            this.f60298a = strArr;
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            for (String str : this.f60298a) {
                if (TextUtils.isEmpty(str)) {
                    LogUtil.dev("t", "url is null");
                } else {
                    File fileM71674a = C15948g.m71674a(str, (String) null);
                    if (fileM71674a == null || !fileM71674a.exists()) {
                        File fileM71674a2 = C15948g.m71674a(str, "fTemp");
                        CountDownLatch countDownLatch = new CountDownLatch(1);
                        C26187a c26187a = new C26187a(this, countDownLatch, fileM71674a2, fileM71674a);
                        OkHttpClient okHttpClient = C16063a0.f60102a;
                        try {
                            Request requestBuild = new Request.Builder().url(str).build();
                            if (C16063a0.f60103b == null) {
                                C16063a0.m71825b();
                            }
                            C16063a0.f60103b.newCall(requestBuild).enqueue(new C16067b0(c26187a, fileM71674a2));
                        } catch (Throwable th) {
                            try {
                                c26187a.onFailure(new IOException("get file error"));
                            } catch (Throwable th2) {
                                th2.printStackTrace();
                            }
                            th.printStackTrace();
                        }
                        try {
                            if (countDownLatch.getCount() > 0) {
                                countDownLatch.await(50L, TimeUnit.SECONDS);
                            }
                        } catch (Throwable th3) {
                            th3.printStackTrace();
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71983a(final String[] strArr, InterfaceC15986d interfaceC15986d) {
        if (!(interfaceC15986d instanceof C16510a)) {
            m71982a(strArr);
            return;
        }
        try {
            C16066b resLoadSuccess = ((C16265d) ((C16510a) interfaceC15986d).f61198a).getAppendInfo().getResLoadSuccess();
            if (resLoadSuccess.f60131b) {
                m71982a(strArr);
            } else {
                resLoadSuccess.m71831a(new C16066b.a() { // from class: com.meishu.sdk.core.utils.t$$ExternalSyntheticLambda0
                    @Override // com.meishu.sdk.core.utils.C16066b.a
                    /* JADX INFO: renamed from: a */
                    public final void mo71832a(Object obj, Object obj2) {
                        C16120t.m71984a(strArr, (Boolean) obj, (Boolean) obj2);
                    }
                });
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m71984a(String[] strArr, Boolean bool, Boolean bool2) {
        if (Boolean.TRUE.equals(bool2)) {
            m71982a(strArr);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71982a(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            return;
        }
        ExecutorService executorService = C16085h0.f60202a;
        C16085h0.b.f60206a.m71901a(new a(strArr));
    }
}
