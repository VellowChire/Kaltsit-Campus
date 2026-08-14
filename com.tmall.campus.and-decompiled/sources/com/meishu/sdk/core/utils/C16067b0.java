package com.meishu.sdk.core.utils;

import com.meishu.sdk.core.domain.HttpResponse;
import com.meishu.sdk.core.exception.ErrorCodeUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.b0 */
/* JADX INFO: compiled from: HttpUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16067b0 implements Callback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC16134y f60132a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ File f60133b;

    public C16067b0(InterfaceC16134y interfaceC16134y, File file) {
        this.f60132a = interfaceC16134y;
        this.f60133b = file;
    }

    @Override // okhttp3.Callback
    public void onFailure(@NotNull Call call, IOException iOException) {
        try {
            this.f60132a.onFailure(iOException);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:7|(7:84|8|80|9|10|73|11)|(3:(4:12|(1:14)(1:87)|76|36)|76|36)|17|71|18) */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c A[Catch: all -> 0x0052, Exception -> 0x0054, TRY_LEAVE, TryCatch #2 {Exception -> 0x0054, blocks: (B:25:0x0044, B:27:0x004c), top: B:67:0x0044, outer: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x006a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // okhttp3.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onResponse(@NotNull Call call, @NotNull Response response) throws IOException {
        Throwable th;
        InputStream inputStreamByteStream;
        FileOutputStream fileOutputStream;
        Throwable th2;
        byte[] bArr;
        HttpResponse<byte[]> httpResponse = new HttpResponse<>();
        try {
            if (response.isSuccessful()) {
                ResponseBody responseBodyBody = response.body();
                if (responseBodyBody != null) {
                    try {
                        inputStreamByteStream = responseBodyBody.byteStream();
                        try {
                            fileOutputStream = new FileOutputStream(this.f60133b);
                            try {
                                bArr = new byte[8192];
                            } catch (Throwable th3) {
                                th2 = th3;
                                try {
                                    try {
                                        if (this.f60133b.exists()) {
                                            this.f60133b.delete();
                                        }
                                    } catch (Exception unused) {
                                        th2.printStackTrace();
                                    }
                                    httpResponse.setSuccessful(false);
                                    httpResponse.setErrorCode(ErrorCodeUtil.RES_READ_RESPONSE_ERROR.intValue());
                                    httpResponse.setErrorDescription("write file error");
                                    if (inputStreamByteStream != null) {
                                        try {
                                            inputStreamByteStream.close();
                                        } catch (Throwable unused2) {
                                        }
                                    }
                                    if (fileOutputStream != null) {
                                    }
                                    response.close();
                                    this.f60132a.onResponse(httpResponse);
                                } finally {
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            Throwable th5 = th;
                            fileOutputStream = null;
                            th2 = th5;
                            if (this.f60133b.exists()) {
                            }
                            httpResponse.setSuccessful(false);
                            httpResponse.setErrorCode(ErrorCodeUtil.RES_READ_RESPONSE_ERROR.intValue());
                            httpResponse.setErrorDescription("write file error");
                            if (inputStreamByteStream != null) {
                            }
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            response.close();
                            this.f60132a.onResponse(httpResponse);
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        inputStreamByteStream = null;
                    }
                    try {
                        while (true) {
                            int i = inputStreamByteStream.read(bArr);
                            if (i == -1) {
                                break;
                            } else {
                                fileOutputStream.write(bArr, 0, i);
                            }
                            fileOutputStream.close();
                        }
                        fileOutputStream.close();
                    } catch (Throwable unused3) {
                    }
                    fileOutputStream.flush();
                    httpResponse.setSuccessful(true);
                    inputStreamByteStream.close();
                } else {
                    httpResponse.setSuccessful(false);
                    httpResponse.setErrorCode(response.code());
                    httpResponse.setErrorDescription("bad file");
                }
            } else {
                httpResponse.setSuccessful(false);
                httpResponse.setErrorCode(response.code());
                httpResponse.setErrorDescription(response.message());
            }
        } catch (Throwable th7) {
            th7.printStackTrace();
            httpResponse.setSuccessful(false);
            httpResponse.setErrorCode(ErrorCodeUtil.RES_READ_RESPONSE_ERROR.intValue());
            httpResponse.setErrorDescription("bad file");
        }
        try {
            response.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            this.f60132a.onResponse(httpResponse);
        } catch (Throwable th8) {
            th8.printStackTrace();
        }
    }
}
