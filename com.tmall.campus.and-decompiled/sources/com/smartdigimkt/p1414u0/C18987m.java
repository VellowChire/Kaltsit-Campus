package com.smartdigimkt.p1414u0;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import com.smartdigimkt.p1420v0.AbstractC19100t;
import io.noties.markwon.image.file.FileSchemeHandler;
import io.unicorn.embedding.android.FlutterActivityLaunchConfigs;

/* JADX INFO: renamed from: com.smartdigimkt.u0.m */
/* JADX INFO: loaded from: classes6.dex */
public final class C18987m implements InterfaceC18983i {

    /* JADX INFO: renamed from: a */
    public final Context f70099a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC18983i f70100b;

    /* JADX INFO: renamed from: c */
    public C18992r f70101c;

    /* JADX INFO: renamed from: d */
    public C18978d f70102d;

    /* JADX INFO: renamed from: e */
    public C18980f f70103e;

    /* JADX INFO: renamed from: f */
    public InterfaceC18983i f70104f;

    /* JADX INFO: renamed from: g */
    public C18981g f70105g;

    /* JADX INFO: renamed from: h */
    public C18977c0 f70106h;

    /* JADX INFO: renamed from: i */
    public InterfaceC18983i f70107i;

    public C18987m(Context context, InterfaceC18983i interfaceC18983i) {
        this.f70099a = context.getApplicationContext();
        interfaceC18983i.getClass();
        this.f70100b = interfaceC18983i;
    }

    @Override // com.smartdigimkt.p1414u0.InterfaceC18983i
    /* JADX INFO: renamed from: a */
    public final long mo77891a(C18985k c18985k) {
        if (this.f70107i != null) {
            throw new IllegalStateException();
        }
        String scheme = c18985k.f70090a.getScheme();
        Uri uri = c18985k.f70090a;
        int i = AbstractC19100t.f70365a;
        String scheme2 = uri.getScheme();
        if (TextUtils.isEmpty(scheme2) || FileSchemeHandler.SCHEME.equals(scheme2)) {
            if (c18985k.f70090a.getPath().startsWith("/android_asset/")) {
                if (this.f70102d == null) {
                    this.f70102d = new C18978d(this.f70099a);
                }
                this.f70107i = this.f70102d;
            } else {
                if (this.f70101c == null) {
                    this.f70101c = new C18992r();
                }
                this.f70107i = this.f70101c;
            }
        } else if (FlutterActivityLaunchConfigs.EXTRA_RENDER_TYPE_ASSET.equals(scheme)) {
            if (this.f70102d == null) {
                this.f70102d = new C18978d(this.f70099a);
            }
            this.f70107i = this.f70102d;
        } else if ("content".equals(scheme)) {
            if (this.f70103e == null) {
                this.f70103e = new C18980f(this.f70099a);
            }
            this.f70107i = this.f70103e;
        } else if (LiveConfigKey.RTMP.equals(scheme)) {
            InterfaceC18983i interfaceC18983i = this.f70104f;
            if (interfaceC18983i == null && interfaceC18983i == null) {
                this.f70104f = this.f70100b;
            }
            this.f70107i = this.f70104f;
        } else if ("data".equals(scheme)) {
            if (this.f70105g == null) {
                this.f70105g = new C18981g();
            }
            this.f70107i = this.f70105g;
        } else if ("rawresource".equals(scheme)) {
            if (this.f70106h == null) {
                this.f70106h = new C18977c0(this.f70099a);
            }
            this.f70107i = this.f70106h;
        } else {
            this.f70107i = this.f70100b;
        }
        return this.f70107i.mo77891a(c18985k);
    }

    @Override // com.smartdigimkt.p1414u0.InterfaceC18983i
    public final void close() {
        InterfaceC18983i interfaceC18983i = this.f70107i;
        if (interfaceC18983i != null) {
            try {
                interfaceC18983i.close();
            } finally {
                this.f70107i = null;
            }
        }
    }

    @Override // com.smartdigimkt.p1414u0.InterfaceC18983i
    /* JADX INFO: renamed from: a */
    public final int mo77890a(byte[] bArr, int i, int i2) {
        return this.f70107i.mo77890a(bArr, i, i2);
    }

    @Override // com.smartdigimkt.p1414u0.InterfaceC18983i
    /* JADX INFO: renamed from: a */
    public final Uri mo77892a() {
        InterfaceC18983i interfaceC18983i = this.f70107i;
        if (interfaceC18983i == null) {
            return null;
        }
        return interfaceC18983i.mo77892a();
    }
}
