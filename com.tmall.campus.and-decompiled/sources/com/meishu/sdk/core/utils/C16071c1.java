package com.meishu.sdk.core.utils;

import com.meishu.sdk.core.domain.HttpResponse;
import com.meishu.sdk.core.utils.C16074d1;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.c1 */
/* JADX INFO: compiled from: RewardTempUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16071c1 implements InterfaceC16134y {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f60146a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C16074d1.a f60147b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ File f60148c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ File f60149d;

    public C16071c1(String str, C16074d1.a aVar, File file, File file2) {
        this.f60146a = str;
        this.f60147b = aVar;
        this.f60148c = file;
        this.f60149d = file2;
    }

    @Override // com.meishu.sdk.core.utils.InterfaceC16134y
    public void onFailure(@NotNull IOException iOException) {
        try {
            C16074d1.f60173b.remove(this.f60146a);
        } catch (Exception unused) {
        }
        C16074d1.a aVar = this.f60147b;
        if (aVar != null) {
            aVar.m71846a(false);
        }
    }

    @Override // com.meishu.sdk.core.utils.InterfaceC16134y
    public void onResponse(HttpResponse<byte[]> httpResponse) throws IOException {
        C16074d1.a aVar;
        FileOutputStream fileOutputStream = null;
        boolean z = false;
        try {
            if (httpResponse.isSuccessful()) {
                byte[] responseBody = httpResponse.getResponseBody();
                FileOutputStream fileOutputStream2 = new FileOutputStream(this.f60148c);
                try {
                    fileOutputStream2.write(responseBody);
                    fileOutputStream2.close();
                    if (this.f60148c.renameTo(this.f60149d)) {
                        z = true;
                    } else {
                        LogUtil.m71802e("RewardTempUtil", "rename error");
                    }
                    fileOutputStream = fileOutputStream2;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    try {
                        th.printStackTrace();
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        aVar = this.f60147b;
                        if (aVar == null) {
                            return;
                        }
                    } finally {
                    }
                }
            }
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (IOException unused2) {
                }
            }
            aVar = this.f60147b;
            if (aVar == null) {
                return;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        aVar.m71846a(z);
    }
}
