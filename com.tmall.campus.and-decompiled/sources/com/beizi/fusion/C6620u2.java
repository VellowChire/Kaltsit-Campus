package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import com.beizi.fusion.C6645v;
import com.beizi.fusion.InterfaceC6364ld;
import com.beizi.fusion.model.RequestInfo;
import com.beizi.p235ad.model.BeiZiLocation;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.beizi.fusion.u2 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6620u2 {

    /* JADX INFO: renamed from: c */
    private static C6620u2 f26561c;

    /* JADX INFO: renamed from: d */
    private static List f26562d = new ArrayList();

    /* JADX INFO: renamed from: a */
    private boolean f26563a = false;

    /* JADX INFO: renamed from: b */
    private boolean f26564b = false;

    /* JADX INFO: renamed from: com.beizi.fusion.u2$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a extends AbstractC6543r9 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f26565a;

        /* JADX INFO: renamed from: com.beizi.fusion.u2$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class C25942a implements InterfaceC6100c0 {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ BeiZiLocation f26567a;

            public C25942a(BeiZiLocation beiZiLocation) {
                this.f26567a = beiZiLocation;
            }

            @Override // com.beizi.fusion.InterfaceC6364ld
            /* JADX INFO: renamed from: a */
            public double mo22727a() {
                try {
                    String latitude = this.f26567a.getLatitude();
                    if (TextUtils.isEmpty(latitude)) {
                        return 0.0d;
                    }
                    return Double.parseDouble(latitude);
                } catch (Exception unused) {
                    return 0.0d;
                }
            }

            @Override // com.beizi.fusion.InterfaceC6364ld
            /* JADX INFO: renamed from: b */
            public double mo22728b() {
                try {
                    String longitude = this.f26567a.getLongitude();
                    if (TextUtils.isEmpty(longitude)) {
                        return 0.0d;
                    }
                    return Double.parseDouble(longitude);
                } catch (Exception unused) {
                    return 0.0d;
                }
            }

            @Override // com.beizi.fusion.InterfaceC6364ld
            /* JADX INFO: renamed from: c */
            public InterfaceC6364ld.a mo22729c() {
                try {
                    String type = this.f26567a.getType();
                    if (TextUtils.isEmpty(type)) {
                        return null;
                    }
                    int iHashCode = type.hashCode();
                    if (iHashCode == -1736143482) {
                        if (type.equals("WGS-84")) {
                            return InterfaceC6364ld.a.WGS_84;
                        }
                        return null;
                    }
                    if (iHashCode == 62961147) {
                        if (type.equals("BAIDU")) {
                            return InterfaceC6364ld.a.BD_09;
                        }
                        return null;
                    }
                    if (iHashCode == 2096794945 && type.equals("GCJ-02")) {
                        return InterfaceC6364ld.a.GCJ_02;
                    }
                    return null;
                } catch (Exception unused) {
                    return null;
                }
            }

            @Override // com.beizi.fusion.InterfaceC6364ld
            /* JADX INFO: renamed from: d */
            public long mo22730d() {
                try {
                    return this.f26567a.getTime();
                } catch (Exception unused) {
                    return 0L;
                }
            }
        }

        public a(Context context) {
            this.f26565a = context;
        }

        @Override // com.beizi.fusion.AbstractC6543r9
        /* JADX INFO: renamed from: a */
        public InterfaceC6100c0 mo24106a() {
            BeiZiLocation location;
            return (BeiZis.getCustomController() == null || (location = BeiZis.getCustomController().getLocation()) == null) ? super.mo24106a() : new C25942a(location);
        }

        @Override // com.beizi.fusion.AbstractC6543r9
        /* JADX INFO: renamed from: b */
        public String mo24107b() {
            return BeiZis.getCustomController() != null ? BeiZis.getCustomController().getAndroidId() : super.mo24107b();
        }

        @Override // com.beizi.fusion.AbstractC6543r9
        /* JADX INFO: renamed from: d */
        public String mo24109d() {
            try {
                if (RequestInfo.getInstance(this.f26565a).getDevInfo() != null) {
                    String oaid = RequestInfo.getInstance(this.f26565a).getDevInfo().getOaid();
                    if (!TextUtils.isEmpty(oaid)) {
                        return oaid;
                    }
                    String customOaid = RequestInfo.getInstance(this.f26565a).getCustomOaid();
                    if (!TextUtils.isEmpty(customOaid)) {
                        return customOaid;
                    }
                }
            } catch (Exception unused) {
            }
            return super.mo24109d();
        }

        @Override // com.beizi.fusion.AbstractC6543r9
        /* JADX INFO: renamed from: f */
        public String mo24111f() {
            return this.f26565a != null ? C6633uf.m24733a().m24736b(this.f26565a.getApplicationContext()) : super.mo24111f();
        }

        @Override // com.beizi.fusion.AbstractC6543r9
        /* JADX INFO: renamed from: g */
        public boolean mo24112g() {
            return false;
        }

        @Override // com.beizi.fusion.AbstractC6543r9
        /* JADX INFO: renamed from: h */
        public boolean mo24113h() {
            return BeiZis.getCustomController() != null ? BeiZis.getCustomController().isCanUseLocation() : super.mo24113h();
        }

        @Override // com.beizi.fusion.AbstractC6543r9
        /* JADX INFO: renamed from: i */
        public boolean mo24114i() {
            return BeiZis.getCustomController() != null ? BeiZis.getCustomController().isCanUseAndroidId() : super.mo24114i();
        }

        @Override // com.beizi.fusion.AbstractC6543r9
        /* JADX INFO: renamed from: j */
        public boolean mo24115j() {
            return !C6508q1.m23854i().m23881v();
        }

        @Override // com.beizi.fusion.AbstractC6543r9
        /* JADX INFO: renamed from: k */
        public boolean mo24116k() {
            return !AbstractC6149dl.m20767b();
        }
    }

    /* JADX INFO: renamed from: b */
    public static synchronized C6620u2 m24708b() {
        try {
            if (f26561c == null) {
                synchronized (C6620u2.class) {
                    f26561c = new C6620u2();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return f26561c;
    }

    /* JADX INFO: renamed from: a */
    public void m24710a(Context context, String str, BeiZiInitCallBack beiZiInitCallBack) {
        if (this.f26563a) {
            if (beiZiInitCallBack != null) {
                beiZiInitCallBack.success();
                return;
            }
            return;
        }
        if (beiZiInitCallBack != null) {
            f26562d.add(beiZiInitCallBack);
        }
        if (this.f26564b) {
            return;
        }
        this.f26564b = true;
        C6645v.b bVar = new C6645v.b(str);
        bVar.m24857a(C6508q1.m23854i().m23870f());
        bVar.m24858a(BeiZis.getTransferProtocol());
        bVar.m24856a(new a(context));
        C6099c.m20275a().m20278a(context, bVar.m24859a(), new b());
    }

    /* JADX INFO: renamed from: com.beizi.fusion.u2$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements InterfaceC6574sc {
        public b() {
        }

        @Override // com.beizi.fusion.InterfaceC6574sc
        /* JADX INFO: renamed from: a */
        public void mo20279a() {
            C6620u2.this.f26564b = false;
            C6620u2.this.f26563a = true;
            synchronized (this) {
                try {
                    if (C6620u2.f26562d != null && !C6620u2.f26562d.isEmpty()) {
                        for (BeiZiInitCallBack beiZiInitCallBack : C6620u2.f26562d) {
                            if (beiZiInitCallBack != null) {
                                beiZiInitCallBack.success();
                            }
                        }
                        C6620u2.f26562d.clear();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.beizi.fusion.InterfaceC6574sc
        /* JADX INFO: renamed from: b */
        public void mo20281b() {
            C6620u2.this.f26564b = false;
            C6620u2.this.f26563a = true;
            synchronized (this) {
                try {
                    if (C6620u2.f26562d != null && !C6620u2.f26562d.isEmpty()) {
                        for (BeiZiInitCallBack beiZiInitCallBack : C6620u2.f26562d) {
                            if (beiZiInitCallBack != null) {
                                beiZiInitCallBack.success();
                            }
                        }
                        C6620u2.f26562d.clear();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.beizi.fusion.InterfaceC6574sc
        /* JADX INFO: renamed from: c */
        public void mo20282c() {
        }

        @Override // com.beizi.fusion.InterfaceC6574sc
        /* JADX INFO: renamed from: a */
        public void mo20280a(int i, String str) {
            C6620u2.this.f26564b = false;
            synchronized (this) {
                try {
                    if (C6620u2.f26562d != null && !C6620u2.f26562d.isEmpty()) {
                        for (BeiZiInitCallBack beiZiInitCallBack : C6620u2.f26562d) {
                            if (beiZiInitCallBack != null) {
                                beiZiInitCallBack.fail(i, str);
                            }
                        }
                        C6620u2.f26562d.clear();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
