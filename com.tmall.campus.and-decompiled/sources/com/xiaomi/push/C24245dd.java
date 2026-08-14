package com.xiaomi.push;

import com.xiaomi.push.C24244dc;
import com.xiaomi.push.C24244dc.c;
import java.io.File;
import java.util.Date;

/* JADX INFO: renamed from: com.xiaomi.push.dd */
/* JADX INFO: loaded from: classes8.dex */
public class C24245dd extends C24244dc.b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f76295a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24244dc f76296a;

    /* JADX INFO: renamed from: a */
    public File f76297a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f76298a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Date f76299a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f76300a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f76301b;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Date f76302b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24245dd(C24244dc c24244dc, int i, Date date, Date date2, String str, String str2, boolean z) {
        super();
        this.f76296a = c24244dc;
        this.f76295a = i;
        this.f76299a = date;
        this.f76302b = date2;
        this.f76298a = str;
        this.f76301b = str2;
        this.f76300a = z;
    }

    @Override // com.xiaomi.push.C24244dc.b, com.xiaomi.push.C24176am.b
    /* JADX INFO: renamed from: b */
    public void mo84055b() {
        if (C24165ab.m84014d()) {
            try {
                File file = new File(this.f76296a.f76283a.getExternalFilesDir(null) + "/.logcache");
                file.mkdirs();
                if (file.isDirectory()) {
                    C24243db c24243db = new C24243db();
                    c24243db.m84407a(this.f76295a);
                    this.f76297a = c24243db.m84406a(this.f76296a.f76283a, this.f76299a, this.f76302b, file);
                }
            } catch (NullPointerException unused) {
            }
        }
    }

    @Override // com.xiaomi.push.C24176am.b
    /* JADX INFO: renamed from: c */
    public void mo84056c() {
        File file = this.f76297a;
        if (file != null && file.exists()) {
            this.f76296a.f76284a.add(this.f76296a.new c(this.f76298a, this.f76301b, this.f76297a, this.f76300a));
        }
        this.f76296a.m84416a(0L);
    }
}
