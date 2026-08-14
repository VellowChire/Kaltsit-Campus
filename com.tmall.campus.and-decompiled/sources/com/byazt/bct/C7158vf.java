package com.byazt.bct;

import android.content.Context;
import android.media.MediaDataSource;
import android.text.TextUtils;
import com.byazt.eyk.C7723a;
import com.byazt.p427hz.C8196w;
import com.byazt.p427hz.InterfaceC8191a;
import com.byazt.p484kl.C8657a;
import com.byazt.p484kl.InterfaceC8658t;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.byazt.bct.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 733, 16})
public class C7158vf extends MediaDataSource {

    /* JADX INFO: renamed from: vf */
    public static final ConcurrentHashMap<String, C7158vf> f29856vf = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a */
    public final InterfaceC8658t f29857a;

    /* JADX INFO: renamed from: dt */
    public final Context f29858dt;

    /* JADX INFO: renamed from: i */
    public final C8196w f29859i;

    /* JADX INFO: renamed from: t */
    public long f29860t = -2147483648L;

    public C7158vf(Context context, InterfaceC8191a interfaceC8191a, C8196w c8196w) {
        this.f29858dt = context;
        this.f29859i = c8196w;
        this.f29857a = new C8657a(context, interfaceC8191a, c8196w);
    }

    @Override // android.media.MediaDataSource
    public int readAt(long j, byte[] bArr, int i, int i2) throws IOException {
        return this.f29857a.mo40070vf(j, bArr, i, i2);
    }

    @Override // android.media.MediaDataSource
    public long getSize() throws IOException {
        if (this.f29860t == -2147483648L) {
            if (this.f29858dt == null || TextUtils.isEmpty(this.f29859i.getUrl())) {
                return -1L;
            }
            this.f29860t = this.f29857a.mo40069t();
            C7723a.m33731vf("SdkMediaDataSource", "getSize: " + this.f29860t);
        }
        return this.f29860t;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        C7723a.m33733vf("SdkMediaDataSource", "close: ", this.f29859i.getUrl());
        InterfaceC8658t interfaceC8658t = this.f29857a;
        if (interfaceC8658t != null) {
            interfaceC8658t.mo40068a();
        }
        f29856vf.remove(this.f29859i.getFileNameKey());
    }

    /* JADX INFO: renamed from: vf */
    public C8196w m29278vf() {
        return this.f29859i;
    }

    /* JADX INFO: renamed from: vf */
    public static C7158vf m29277vf(Context context, InterfaceC8191a interfaceC8191a, C8196w c8196w) {
        C7158vf c7158vf = new C7158vf(context, interfaceC8191a, c8196w);
        f29856vf.put(c8196w.getFileNameKey(), c7158vf);
        return c7158vf;
    }
}
