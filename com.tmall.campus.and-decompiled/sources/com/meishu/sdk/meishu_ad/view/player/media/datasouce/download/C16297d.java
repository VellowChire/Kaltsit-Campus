package com.meishu.sdk.meishu_ad.view.player.media.datasouce.download;

import android.text.TextUtils;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.meishu_ad.view.player.media.datasouce.download.C16296c;
import java.io.IOException;
import java.io.RandomAccessFile;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Headers;
import okhttp3.Response;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.view.player.media.datasouce.download.d */
/* JADX INFO: compiled from: MediaDataSourceDownloader.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16297d implements Callback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C16296c.b.a f61076a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f61077b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f61078c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f61079d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ RandomAccessFile f61080e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C16296c.b f61081f;

    public C16297d(C16296c.b bVar, C16296c.b.a aVar, long j, String str, Object obj, RandomAccessFile randomAccessFile) {
        this.f61081f = bVar;
        this.f61076a = aVar;
        this.f61077b = j;
        this.f61078c = str;
        this.f61079d = obj;
        this.f61080e = randomAccessFile;
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        C16296c.b.a aVar = this.f61076a;
        if (aVar != null) {
            ((C16296c.a) aVar).m72207a();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0071 A[Catch: all -> 0x0061, TryCatch #1 {all -> 0x0061, blocks: (B:2:0x0000, B:4:0x0022, B:7:0x002c, B:9:0x003f, B:12:0x0046, B:14:0x005a, B:21:0x0067, B:23:0x0071, B:25:0x008f, B:27:0x0093, B:29:0x00a4, B:30:0x00a7, B:31:0x00ac, B:33:0x00b7, B:34:0x00b9, B:38:0x00c7, B:40:0x00cb, B:42:0x00d3, B:44:0x00e8, B:48:0x00ee, B:49:0x00ef, B:51:0x011b, B:53:0x0123, B:54:0x0128, B:56:0x0137, B:24:0x0075, B:57:0x013b, B:59:0x0159, B:35:0x00ba, B:36:0x00c4), top: B:74:0x0000, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0075 A[Catch: all -> 0x0061, TryCatch #1 {all -> 0x0061, blocks: (B:2:0x0000, B:4:0x0022, B:7:0x002c, B:9:0x003f, B:12:0x0046, B:14:0x005a, B:21:0x0067, B:23:0x0071, B:25:0x008f, B:27:0x0093, B:29:0x00a4, B:30:0x00a7, B:31:0x00ac, B:33:0x00b7, B:34:0x00b9, B:38:0x00c7, B:40:0x00cb, B:42:0x00d3, B:44:0x00e8, B:48:0x00ee, B:49:0x00ef, B:51:0x011b, B:53:0x0123, B:54:0x0128, B:56:0x0137, B:24:0x0075, B:57:0x013b, B:59:0x0159, B:35:0x00ba, B:36:0x00c4), top: B:74:0x0000, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0093 A[Catch: all -> 0x0061, TryCatch #1 {all -> 0x0061, blocks: (B:2:0x0000, B:4:0x0022, B:7:0x002c, B:9:0x003f, B:12:0x0046, B:14:0x005a, B:21:0x0067, B:23:0x0071, B:25:0x008f, B:27:0x0093, B:29:0x00a4, B:30:0x00a7, B:31:0x00ac, B:33:0x00b7, B:34:0x00b9, B:38:0x00c7, B:40:0x00cb, B:42:0x00d3, B:44:0x00e8, B:48:0x00ee, B:49:0x00ef, B:51:0x011b, B:53:0x0123, B:54:0x0128, B:56:0x0137, B:24:0x0075, B:57:0x013b, B:59:0x0159, B:35:0x00ba, B:36:0x00c4), top: B:74:0x0000, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b7 A[Catch: all -> 0x0061, TryCatch #1 {all -> 0x0061, blocks: (B:2:0x0000, B:4:0x0022, B:7:0x002c, B:9:0x003f, B:12:0x0046, B:14:0x005a, B:21:0x0067, B:23:0x0071, B:25:0x008f, B:27:0x0093, B:29:0x00a4, B:30:0x00a7, B:31:0x00ac, B:33:0x00b7, B:34:0x00b9, B:38:0x00c7, B:40:0x00cb, B:42:0x00d3, B:44:0x00e8, B:48:0x00ee, B:49:0x00ef, B:51:0x011b, B:53:0x0123, B:54:0x0128, B:56:0x0137, B:24:0x0075, B:57:0x013b, B:59:0x0159, B:35:0x00ba, B:36:0x00c4), top: B:74:0x0000, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011b A[Catch: all -> 0x0061, TryCatch #1 {all -> 0x0061, blocks: (B:2:0x0000, B:4:0x0022, B:7:0x002c, B:9:0x003f, B:12:0x0046, B:14:0x005a, B:21:0x0067, B:23:0x0071, B:25:0x008f, B:27:0x0093, B:29:0x00a4, B:30:0x00a7, B:31:0x00ac, B:33:0x00b7, B:34:0x00b9, B:38:0x00c7, B:40:0x00cb, B:42:0x00d3, B:44:0x00e8, B:48:0x00ee, B:49:0x00ef, B:51:0x011b, B:53:0x0123, B:54:0x0128, B:56:0x0137, B:24:0x0075, B:57:0x013b, B:59:0x0159, B:35:0x00ba, B:36:0x00c4), top: B:74:0x0000, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ef A[EDGE_INSN: B:77:0x00ef->B:49:0x00ef BREAK  A[LOOP:0: B:31:0x00ac->B:81:0x00ac], SYNTHETIC] */
    @Override // okhttp3.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onResponse(Call call, Response response) throws IOException {
        boolean z;
        long j;
        C16296c.b.a aVar;
        byte[] bArr;
        int i;
        C16296c.b.a aVar2;
        try {
            LogUtil.m71801d("c", "onResponse code:" + response.code());
        } finally {
            try {
            } finally {
            }
        }
        if (response.code() != 404 && response.code() < 500) {
            this.f61081f.f61074a = response.body().byteStream();
            Headers headers = response.headers();
            if (headers == null || headers.size() == 0) {
                z = false;
                long jContentLength = response.body().contentLength();
                if (z) {
                    LogUtil.m71802e("c", "service don`t support range. " + this.f61078c);
                    j = 0;
                } else {
                    j = this.f61077b;
                    jContentLength += j;
                }
                aVar = this.f61076a;
                if (aVar != null) {
                    C16296c.a aVar3 = (C16296c.a) aVar;
                    C16296c.this.f61070h = z;
                    C16296c.this.f61069g = jContentLength;
                    InterfaceC16299f interfaceC16299f = C16296c.this.f61072j;
                    if (interfaceC16299f != null) {
                        interfaceC16299f.mo72196a(jContentLength);
                    }
                }
                bArr = new byte[8192];
                int i2 = 0;
                while (true) {
                    i = this.f61081f.f61074a.read(bArr, 0, 8192);
                    if (i != -1) {
                        break;
                    }
                    synchronized (this.f61079d) {
                        this.f61080e.seek(j);
                        this.f61080e.write(bArr, 0, i);
                    }
                    j += (long) i;
                    C16296c.b.a aVar4 = this.f61076a;
                    if (aVar4 != null && j >= ((long) i2) * 16384) {
                        i2++;
                        int iFloor = (int) Math.floor((j / jContentLength) * 100.0d);
                        InterfaceC16299f interfaceC16299f2 = C16296c.this.f61072j;
                        if (interfaceC16299f2 != null) {
                            interfaceC16299f2.mo72197a(j, iFloor);
                        }
                    }
                }
                LogUtil.m71801d("c", "download finish. isSupportRange:" + z + "  rangeStart:" + this.f61077b + " location:" + j);
                aVar2 = this.f61076a;
                if (aVar2 != null) {
                    InterfaceC16299f interfaceC16299f3 = C16296c.this.f61072j;
                    if (interfaceC16299f3 != null) {
                        interfaceC16299f3.mo72197a(j, 100);
                    }
                    C16296c.a aVar5 = (C16296c.a) this.f61076a;
                    C16296c.this.close();
                    InterfaceC16299f interfaceC16299f4 = C16296c.this.f61072j;
                    if (interfaceC16299f4 != null) {
                        interfaceC16299f4.mo72198b();
                    }
                }
            } else {
                String str = headers.get("Accept-Ranges");
                String str2 = headers.get("Content-Range");
                if ("bytes".equalsIgnoreCase(str) || !TextUtils.isEmpty(str2)) {
                    z = true;
                }
                long jContentLength2 = response.body().contentLength();
                if (z) {
                }
                aVar = this.f61076a;
                if (aVar != null) {
                }
                bArr = new byte[8192];
                int i22 = 0;
                while (true) {
                    i = this.f61081f.f61074a.read(bArr, 0, 8192);
                    if (i != -1) {
                    }
                }
                LogUtil.m71801d("c", "download finish. isSupportRange:" + z + "  rangeStart:" + this.f61077b + " location:" + j);
                aVar2 = this.f61076a;
                if (aVar2 != null) {
                }
            }
            return;
        }
        LogUtil.m71802e("c", "onResponse error code:" + response.code());
        C16296c.b.a aVar6 = this.f61076a;
        if (aVar6 != null) {
            ((C16296c.a) aVar6).m72207a();
        }
    }
}
