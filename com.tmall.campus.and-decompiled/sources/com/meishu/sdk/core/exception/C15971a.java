package com.meishu.sdk.core.exception;

import android.content.Context;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.byazt.p545nl.PluginConstants;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16135y0;
import com.meishu.sdk.core.utils.LogUtil;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.lang.Thread;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import mtopsdk.security.util.SignConstants;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.FormBody;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: renamed from: com.meishu.sdk.core.exception.a */
/* JADX INFO: compiled from: UncaughtExceptionProcessor.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15971a {

    /* JADX INFO: renamed from: a */
    public static final ArrayList<String> f59864a;

    /* JADX INFO: renamed from: b */
    public static boolean f59865b;

    /* JADX INFO: renamed from: com.meishu.sdk.core.exception.a$a */
    /* JADX INFO: compiled from: UncaughtExceptionProcessor.java */
    public class a implements Callback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f59866a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ CountDownLatch f59867b;

        public a(boolean z, CountDownLatch countDownLatch) {
            this.f59866a = z;
            this.f59867b = countDownLatch;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException iOException) {
            LogUtil.dev("UncaughtExceptionProcessor", iOException);
            if (this.f59866a) {
                this.f59867b.countDown();
            }
            LogUtil.m71802e("UncaughtExceptionProcessor", "uploadException error ");
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) {
            if (this.f59866a) {
                this.f59867b.countDown();
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.exception.a$b */
    /* JADX INFO: compiled from: UncaughtExceptionProcessor.java */
    public static class b implements Thread.UncaughtExceptionHandler {

        /* JADX INFO: renamed from: a */
        public Context f59868a;

        /* JADX INFO: renamed from: b */
        public boolean f59869b;

        /* JADX INFO: renamed from: c */
        public Thread.UncaughtExceptionHandler f59870c;

        public b(Context context, boolean z, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            this.f59868a = context;
            this.f59869b = z;
            this.f59870c = uncaughtExceptionHandler;
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            try {
                C15971a.m71706a(this.f59868a, this.f59869b, thread, th, true);
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f59870c;
                if (uncaughtExceptionHandler != null) {
                    uncaughtExceptionHandler.uncaughtException(thread, th);
                }
            } catch (Throwable unused) {
            }
        }
    }

    static {
        ArrayList<String> arrayList = new ArrayList<>();
        f59864a = arrayList;
        f59865b = true;
        arrayList.add("pid");
        arrayList.add("app_package");
        arrayList.add("device_os");
        arrayList.add("app_id");
        arrayList.add("app_name");
        arrayList.add("app_ver");
        arrayList.add("device_ppi");
        arrayList.add("device_width");
        arrayList.add("device_height");
        arrayList.add("device_density");
        arrayList.add("device_type_os");
        arrayList.add("device_api_level");
        arrayList.add("device_manufacturer");
        arrayList.add("device_brand");
        arrayList.add("device_model");
        arrayList.add("device_network");
        arrayList.add(PluginConstants.KEY_SDK_VERSION);
        arrayList.add("sdk_version_code");
        arrayList.add("accept_ad_type");
        arrayList.add("device_rom_version");
        arrayList.add("device_performance");
        arrayList.add("device_disk_total");
        arrayList.add("device_disk_free");
        arrayList.add("device_font_size");
        arrayList.add("device_cpu_model");
        arrayList.add("accept_act_type");
    }

    /* JADX INFO: renamed from: a */
    public static void m71707a(Throwable th) {
        try {
            m71706a(AdSdk.getContext(), AdSdk.adConfig() != null ? AdSdk.adConfig().isTest() : false, Thread.currentThread(), th, false);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71706a(Context context, boolean z, Thread thread, Throwable th, boolean z2) {
        try {
            Map<String, String> mapM72003a = C16135y0.m72003a(context, null, null, 0L, 0L);
            FormBody.Builder builder = new FormBody.Builder();
            for (Map.Entry entry : ((HashMap) mapM72003a).entrySet()) {
                if (f59864a.contains(entry.getKey())) {
                    builder.add((String) entry.getKey(), (String) entry.getValue());
                }
            }
            builder.add("thread", thread.getName());
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            th.printStackTrace(new PrintStream(byteArrayOutputStream));
            builder.add("message", new String(byteArrayOutputStream.toByteArray(), Charset.forName("UTF-8")));
            builder.add(SignConstants.MIDDLE_PARAM_ENV, z ? AtomString.ATOM_EXT_test : IAdInterListener.AdReqParam.PROD);
            builder.add("func", z2 ? "0" : "1");
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Request requestBuild = new Request.Builder().url("https://sdk-report.1rtb.com/reports").post(builder.build()).build();
            a aVar = new a(z2, countDownLatch);
            if (C16063a0.f60103b == null) {
                C16063a0.m71825b();
            }
            C16063a0.f60103b.newCall(requestBuild).enqueue(aVar);
            if (z2) {
                countDownLatch.await(2L, TimeUnit.SECONDS);
            }
        } catch (Throwable unused) {
        }
    }
}
