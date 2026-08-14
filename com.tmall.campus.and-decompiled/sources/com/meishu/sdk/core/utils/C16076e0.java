package com.meishu.sdk.core.utils;

import android.os.Looper;
import com.meishu.sdk.core.domain.HttpResponse;
import com.meishu.sdk.core.exception.ErrorCodeUtil;
import com.meishu.sdk.core.safe.RunnableC16036l;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.e0 */
/* JADX INFO: compiled from: HttpUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16076e0 implements Callback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C16087i f60174a;

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.e0$a */
    /* JADX INFO: compiled from: HttpUtil.java */
    public class a extends RunnableC16036l {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ IOException f60175a;

        public a(IOException iOException) {
            this.f60175a = iOException;
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            C16076e0.this.f60174a.getClass();
            String[] strArr = ErrorCodeUtil.ERROR_REPORT_URL;
            if (strArr == null || strArr.length <= 0) {
                return;
            }
            C16063a0.m71819a(strArr[0], ErrorCodeUtil.NETWORK_ERROR, this.f60175a.toString());
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.e0$b */
    /* JADX INFO: compiled from: HttpUtil.java */
    public class b extends RunnableC16036l {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ HttpResponse f60177a;

        public b(HttpResponse httpResponse) {
            this.f60177a = httpResponse;
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            try {
                C16087i c16087i = C16076e0.this.f60174a;
                HttpResponse httpResponse = this.f60177a;
                c16087i.getClass();
                LogUtil.m71801d("DefaultHttpGetWithNoHandlerCallback", "onResponse: " + httpResponse.getErrorCode());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public C16076e0(C16087i c16087i) {
        this.f60174a = c16087i;
    }

    @Override // okhttp3.Callback
    public void onFailure(@NotNull Call call, @NotNull IOException iOException) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            C16063a0.f60104c.post(new a(iOException));
        }
    }

    @Override // okhttp3.Callback
    public void onResponse(@NotNull Call call, @NotNull Response response) throws IOException {
        HttpResponse httpResponse = new HttpResponse();
        if (response.isSuccessful()) {
            httpResponse.setSuccessful(true);
            response.body();
        } else {
            httpResponse.setSuccessful(false);
            httpResponse.setErrorCode(response.code());
            httpResponse.setErrorDescription(response.message());
        }
        response.close();
        if (Looper.myLooper() != Looper.getMainLooper()) {
            C16063a0.f60104c.post(new b(httpResponse));
            return;
        }
        try {
            this.f60174a.getClass();
            LogUtil.m71801d("DefaultHttpGetWithNoHandlerCallback", "onResponse: " + httpResponse.getErrorCode());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
