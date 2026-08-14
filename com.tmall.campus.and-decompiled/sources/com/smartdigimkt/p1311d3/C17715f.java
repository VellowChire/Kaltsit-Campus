package com.smartdigimkt.p1311d3;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import com.smartdigimkt.p1442y4.C19241e;

/* JADX INFO: renamed from: com.smartdigimkt.d3.f */
/* JADX INFO: loaded from: classes6.dex */
public final class C17715f extends AbstractC17713d {

    /* JADX INFO: renamed from: e */
    public final C19241e f65577e;

    public C17715f(Context context, String str, C19241e c19241e) {
        super(context, str, "", 0L);
        this.f65577e = c19241e;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    @Override // com.smartdigimkt.p1311d3.AbstractC17713d
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C17711b mo76622a() {
        PackageInfo packageInfo;
        if (!TextUtils.isEmpty(this.f65573a)) {
            Context contextM78225d = this.f65574b;
            String str = this.f65573a;
            String str2 = AbstractC19244h.f70950a;
            if (contextM78225d == null) {
                contextM78225d = C19229g.m78213f().m78225d();
            }
            if (contextM78225d != null) {
                try {
                    packageInfo = contextM78225d.getPackageManager().getPackageInfo(str, 0);
                } catch (Throwable unused) {
                    packageInfo = null;
                }
            } else {
                packageInfo = null;
            }
        }
        if (this.f65577e != null) {
            synchronized (AbstractC19244h.f70961f0) {
                if (packageInfo != null) {
                    try {
                        AbstractC19244h.f70988t = packageInfo.versionName;
                    } finally {
                    }
                }
            }
        }
        return null;
    }

    @Override // com.smartdigimkt.p1311d3.AbstractC17713d
    /* JADX INFO: renamed from: b */
    public final int mo76623b() {
        return 3;
    }
}
