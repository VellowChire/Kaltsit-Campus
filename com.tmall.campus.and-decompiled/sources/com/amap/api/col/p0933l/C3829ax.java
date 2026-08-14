package com.amap.api.col.p0933l;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.amap.api.col.p0933l.C3848bp;
import com.amap.api.col.p0933l.InterfaceC3857by;
import com.amap.api.maps.offlinemap.OfflineMapCity;
import java.io.File;

/* JADX INFO: renamed from: com.amap.api.col.3l.ax */
/* JADX INFO: compiled from: CityObject.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3829ax extends OfflineMapCity implements InterfaceC3839bg, InterfaceC3856bx {
    public static final Parcelable.Creator<C3829ax> CREATOR = new Parcelable.Creator<C3829ax>() { // from class: com.amap.api.col.3l.ax.2
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ C3829ax createFromParcel(Parcel parcel) {
            return m3427a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ C3829ax[] newArray(int i) {
            return m3428a(i);
        }

        /* JADX INFO: renamed from: a */
        public static C3829ax m3427a(Parcel parcel) {
            return new C3829ax(parcel);
        }

        /* JADX INFO: renamed from: a */
        public static C3829ax[] m3428a(int i) {
            return new C3829ax[i];
        }
    };

    /* JADX INFO: renamed from: a */
    public final AbstractC3861cb f5982a;

    /* JADX INFO: renamed from: b */
    public final AbstractC3861cb f5983b;

    /* JADX INFO: renamed from: c */
    public final AbstractC3861cb f5984c;

    /* JADX INFO: renamed from: d */
    public final AbstractC3861cb f5985d;

    /* JADX INFO: renamed from: e */
    public final AbstractC3861cb f5986e;

    /* JADX INFO: renamed from: f */
    public final AbstractC3861cb f5987f;

    /* JADX INFO: renamed from: g */
    public final AbstractC3861cb f5988g;

    /* JADX INFO: renamed from: h */
    public final AbstractC3861cb f5989h;

    /* JADX INFO: renamed from: i */
    public final AbstractC3861cb f5990i;

    /* JADX INFO: renamed from: j */
    public final AbstractC3861cb f5991j;

    /* JADX INFO: renamed from: k */
    public final AbstractC3861cb f5992k;

    /* JADX INFO: renamed from: l */
    AbstractC3861cb f5993l;

    /* JADX INFO: renamed from: m */
    Context f5994m;

    /* JADX INFO: renamed from: n */
    boolean f5995n;

    /* JADX INFO: renamed from: o */
    private String f5996o;

    /* JADX INFO: renamed from: p */
    private String f5997p;

    /* JADX INFO: renamed from: q */
    private long f5998q;

    @Override // com.amap.api.maps.offlinemap.OfflineMapCity, com.amap.api.maps.offlinemap.City, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public final void m3397a(String str) {
        this.f5997p = str;
    }

    /* JADX INFO: renamed from: a */
    public final String m3391a() {
        return this.f5997p;
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3839bg
    /* JADX INFO: renamed from: b */
    public final String mo3399b() {
        return getUrl();
    }

    public C3829ax(Context context, OfflineMapCity offlineMapCity) {
        this(context, offlineMapCity.getState());
        setCity(offlineMapCity.getCity());
        setUrl(offlineMapCity.getUrl());
        setState(offlineMapCity.getState());
        setCompleteCode(offlineMapCity.getcompleteCode());
        setAdcode(offlineMapCity.getAdcode());
        setVersion(offlineMapCity.getVersion());
        setSize(offlineMapCity.getSize());
        setCode(offlineMapCity.getCode());
        setJianpin(offlineMapCity.getJianpin());
        setPinyin(offlineMapCity.getPinyin());
        m3417s();
    }

    private C3829ax(Context context, int i) {
        this.f5982a = new C3863cd(this);
        this.f5983b = new C3870ck(this);
        this.f5984c = new C3866cg(this);
        this.f5985d = new C3868ci(this);
        this.f5986e = new C3869cj(this);
        this.f5987f = new C3862cc(this);
        this.f5988g = new C3867ch(this);
        this.f5989h = new C3864ce(-1, this);
        this.f5990i = new C3864ce(101, this);
        this.f5991j = new C3864ce(102, this);
        this.f5992k = new C3864ce(103, this);
        this.f5996o = null;
        this.f5997p = "";
        this.f5995n = false;
        this.f5998q = 0L;
        this.f5994m = context;
        m3392a(i);
    }

    /* JADX INFO: renamed from: a */
    public final void m3392a(int i) {
        if (i != -1) {
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 6) {
                                    if (i == 7) {
                                        this.f5993l = this.f5988g;
                                    } else {
                                        switch (i) {
                                            case 101:
                                                this.f5993l = this.f5990i;
                                                break;
                                            case 102:
                                                this.f5993l = this.f5991j;
                                                break;
                                            case 103:
                                                this.f5993l = this.f5992k;
                                                break;
                                            default:
                                                if (i < 0) {
                                                    this.f5993l = this.f5989h;
                                                }
                                                break;
                                        }
                                    }
                                } else {
                                    this.f5993l = this.f5982a;
                                }
                            } else {
                                this.f5993l = this.f5987f;
                            }
                        } else {
                            this.f5993l = this.f5985d;
                        }
                    } else {
                        this.f5993l = this.f5983b;
                    }
                } else {
                    this.f5993l = this.f5986e;
                }
            } else {
                this.f5993l = this.f5984c;
            }
        } else {
            this.f5993l = this.f5989h;
        }
        setState(i);
    }

    /* JADX INFO: renamed from: a */
    public final void m3396a(AbstractC3861cb abstractC3861cb) {
        this.f5993l = abstractC3861cb;
        setState(abstractC3861cb.m3640b());
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC3861cb m3401c() {
        return this.f5993l;
    }

    /* JADX INFO: renamed from: d */
    public final void m3402d() {
        C3830ay c3830ayM3430a = C3830ay.m3430a(this.f5994m);
        if (c3830ayM3430a != null) {
            c3830ayM3430a.m3450c(this);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m3403e() {
        C3830ay c3830ayM3430a = C3830ay.m3430a(this.f5994m);
        if (c3830ayM3430a != null) {
            c3830ayM3430a.m3456e(this);
            m3402d();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m3404f() {
        m3401c().m3640b();
        if (this.f5993l.equals(this.f5985d)) {
            this.f5993l.mo3643d();
            return;
        }
        if (this.f5993l.equals(this.f5984c)) {
            this.f5993l.mo3644e();
            return;
        }
        if (this.f5993l.equals(this.f5988g) || this.f5993l.equals(this.f5989h)) {
            m3390z();
            this.f5995n = true;
        } else if (this.f5993l.equals(this.f5991j) || this.f5993l.equals(this.f5990i) || this.f5993l.m3639a(this.f5992k)) {
            this.f5993l.mo3642c();
        } else {
            m3401c().mo3647h();
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m3405g() {
        this.f5993l.mo3644e();
    }

    /* JADX INFO: renamed from: h */
    public final void m3406h() {
        this.f5993l.mo3638a(this.f5992k.m3640b());
    }

    /* JADX INFO: renamed from: i */
    public final void m3407i() {
        this.f5993l.mo3637a();
        if (this.f5995n) {
            this.f5993l.mo3647h();
        }
        this.f5995n = false;
    }

    /* JADX INFO: renamed from: j */
    public final void m3408j() {
        this.f5993l.equals(this.f5987f);
        this.f5993l.mo3645f();
    }

    /* JADX INFO: renamed from: z */
    private void m3390z() {
        C3830ay c3830ayM3430a = C3830ay.m3430a(this.f5994m);
        if (c3830ayM3430a != null) {
            c3830ayM3430a.m3442a(this);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m3409k() {
        C3830ay c3830ayM3430a = C3830ay.m3430a(this.f5994m);
        if (c3830ayM3430a != null) {
            c3830ayM3430a.m3447b(this);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m3410l() {
        C3830ay c3830ayM3430a = C3830ay.m3430a(this.f5994m);
        if (c3830ayM3430a != null) {
            c3830ayM3430a.m3453d(this);
        }
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3857by
    /* JADX INFO: renamed from: m */
    public final void mo3411m() {
        this.f5998q = 0L;
        this.f5993l.equals(this.f5983b);
        this.f5993l.mo3642c();
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3857by
    /* JADX INFO: renamed from: a */
    public final void mo3394a(long j, long j2) {
        int i = (int) ((j2 * 100) / j);
        if (i != getcompleteCode()) {
            setCompleteCode(i);
            m3402d();
        }
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3857by
    /* JADX INFO: renamed from: n */
    public final void mo3412n() {
        this.f5993l.equals(this.f5984c);
        this.f5993l.mo3646g();
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.ax$3, reason: invalid class name */
    /* JADX INFO: compiled from: CityObject.java */
    public static /* synthetic */ class AnonymousClass3 {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f6002a;

        static {
            int[] iArr = new int[InterfaceC3857by.a.values().length];
            f6002a = iArr;
            try {
                iArr[InterfaceC3857by.a.amap_exception.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6002a[InterfaceC3857by.a.file_io_exception.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6002a[InterfaceC3857by.a.network_exception.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3857by
    /* JADX INFO: renamed from: a */
    public final void mo3395a(InterfaceC3857by.a aVar) {
        int iM3640b;
        int i = AnonymousClass3.f6002a[aVar.ordinal()];
        if (i == 1) {
            iM3640b = this.f5991j.m3640b();
        } else if (i == 2) {
            iM3640b = this.f5992k.m3640b();
        } else {
            iM3640b = i != 3 ? 6 : this.f5990i.m3640b();
        }
        if (this.f5993l.equals(this.f5984c) || this.f5993l.equals(this.f5983b)) {
            this.f5993l.mo3638a(iM3640b);
        }
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3857by
    /* JADX INFO: renamed from: o */
    public final void mo3413o() {
        m3403e();
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3849bq
    /* JADX INFO: renamed from: p */
    public final void mo3414p() {
        this.f5998q = 0L;
        setCompleteCode(0);
        this.f5993l.equals(this.f5986e);
        this.f5993l.mo3642c();
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3849bq
    /* JADX INFO: renamed from: q */
    public final void mo3415q() {
        this.f5993l.equals(this.f5986e);
        this.f5993l.mo3638a(this.f5989h.m3640b());
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3849bq
    /* JADX INFO: renamed from: a */
    public final void mo3393a(long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f5998q > 500) {
            int i = (int) j;
            if (i > getcompleteCode()) {
                setCompleteCode(i);
                m3402d();
            }
            this.f5998q = jCurrentTimeMillis;
        }
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3849bq
    /* JADX INFO: renamed from: b */
    public final void mo3400b(String str) {
        this.f5993l.equals(this.f5986e);
        this.f5997p = str;
        String strM3384A = m3384A();
        String strM3385B = m3385B();
        if (TextUtils.isEmpty(strM3384A) || TextUtils.isEmpty(strM3385B)) {
            mo3415q();
            return;
        }
        File file = new File(strM3385B + "/");
        File file2 = new File(C3908dx.m3944a(this.f5994m) + File.separator + "map/");
        File file3 = new File(C3908dx.m3944a(this.f5994m));
        if (file3.exists() || file3.mkdir()) {
            if (file2.exists() || file2.mkdir()) {
                m3389a(file, file2, strM3384A);
            }
        }
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3849bq
    /* JADX INFO: renamed from: r */
    public final void mo3416r() {
        m3403e();
    }

    /* JADX INFO: renamed from: s */
    public final void m3417s() {
        String str = C3830ay.f6003a;
        String strM3620b = C3854bv.m3620b(getUrl());
        if (strM3620b != null) {
            this.f5996o = str + strM3620b + ".zip.tmp";
            return;
        }
        this.f5996o = str + getPinyin() + ".zip.tmp";
    }

    /* JADX INFO: renamed from: A */
    private String m3384A() {
        if (TextUtils.isEmpty(this.f5996o)) {
            return null;
        }
        String str = this.f5996o;
        return str.substring(0, str.lastIndexOf("."));
    }

    /* JADX INFO: renamed from: B */
    private String m3385B() {
        if (TextUtils.isEmpty(this.f5996o)) {
            return null;
        }
        String strM3384A = m3384A();
        return strM3384A.substring(0, strM3384A.lastIndexOf(46));
    }

    /* JADX INFO: renamed from: a */
    private void m3389a(final File file, File file2, final String str) {
        new C3848bp().m3578a(file, file2, -1L, C3854bv.m3613a(file), new C3848bp.a() { // from class: com.amap.api.col.3l.ax.1
            @Override // com.amap.api.col.p0933l.C3848bp.a
            /* JADX INFO: renamed from: a */
            public final void mo3425a(float f) {
                int i = (int) ((((double) f) * 0.39d) + 60.0d);
                if (i - C3829ax.this.getcompleteCode() <= 0 || System.currentTimeMillis() - C3829ax.this.f5998q <= 1000) {
                    return;
                }
                C3829ax.this.setCompleteCode(i);
                C3829ax.this.f5998q = System.currentTimeMillis();
            }

            @Override // com.amap.api.col.p0933l.C3848bp.a
            /* JADX INFO: renamed from: a */
            public final void mo3424a() {
                try {
                    if (new File(str).delete()) {
                        C3854bv.m3623b(file);
                        C3829ax.this.setCompleteCode(100);
                        C3829ax.this.f5993l.mo3646g();
                    }
                } catch (Exception unused) {
                    C3829ax c3829ax = C3829ax.this;
                    c3829ax.f5993l.mo3638a(c3829ax.f5992k.m3640b());
                }
            }

            @Override // com.amap.api.col.p0933l.C3848bp.a
            /* JADX INFO: renamed from: b */
            public final void mo3426b() {
                C3829ax c3829ax = C3829ax.this;
                c3829ax.f5993l.mo3638a(c3829ax.f5992k.m3640b());
            }
        });
    }

    /* JADX INFO: renamed from: C */
    private boolean m3386C() {
        C3854bv.m3612a();
        getSize();
        getcompleteCode();
        getSize();
        return false;
    }

    /* JADX INFO: renamed from: t */
    public final C3841bi m3418t() {
        setState(this.f5993l.m3640b());
        C3841bi c3841bi = new C3841bi(this, this.f5994m);
        c3841bi.m3539a(m3391a());
        m3391a();
        return c3841bi;
    }

    @Override // com.amap.api.maps.offlinemap.OfflineMapCity, com.amap.api.maps.offlinemap.City, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.f5997p);
    }

    public C3829ax(Parcel parcel) {
        super(parcel);
        this.f5982a = new C3863cd(this);
        this.f5983b = new C3870ck(this);
        this.f5984c = new C3866cg(this);
        this.f5985d = new C3868ci(this);
        this.f5986e = new C3869cj(this);
        this.f5987f = new C3862cc(this);
        this.f5988g = new C3867ch(this);
        this.f5989h = new C3864ce(-1, this);
        this.f5990i = new C3864ce(101, this);
        this.f5991j = new C3864ce(102, this);
        this.f5992k = new C3864ce(103, this);
        this.f5996o = null;
        this.f5997p = "";
        this.f5995n = false;
        this.f5998q = 0L;
        this.f5997p = parcel.readString();
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3856bx
    /* JADX INFO: renamed from: u */
    public final boolean mo3419u() {
        return m3386C();
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3856bx
    /* JADX INFO: renamed from: v */
    public final String mo3420v() {
        StringBuffer stringBuffer = new StringBuffer();
        String strM3620b = C3854bv.m3620b(getUrl());
        if (strM3620b != null) {
            stringBuffer.append(strM3620b);
        } else {
            stringBuffer.append(getPinyin());
        }
        stringBuffer.append(".zip");
        return stringBuffer.toString();
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3856bx
    /* JADX INFO: renamed from: w */
    public final String mo3421w() {
        return getAdcode();
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3850br
    /* JADX INFO: renamed from: x */
    public final String mo3422x() {
        return m3384A();
    }

    @Override // com.amap.api.col.p0933l.InterfaceC3850br
    /* JADX INFO: renamed from: y */
    public final String mo3423y() {
        return m3385B();
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC3861cb m3398b(int i) {
        switch (i) {
            case 101:
                return this.f5990i;
            case 102:
                return this.f5991j;
            case 103:
                return this.f5992k;
            default:
                return this.f5989h;
        }
    }
}
