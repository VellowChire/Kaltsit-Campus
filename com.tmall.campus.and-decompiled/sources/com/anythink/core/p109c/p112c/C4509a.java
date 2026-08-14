package com.anythink.core.p109c.p112c;

import android.text.TextUtils;
import com.anythink.core.api.ATBidRequestInfo;
import com.anythink.core.common.p121h.C4652bx;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.c.c.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4509a {

    /* JADX INFO: renamed from: a */
    C4652bx f10791a;

    /* JADX INFO: renamed from: b */
    String f10792b;

    /* JADX INFO: renamed from: c */
    JSONObject f10793c;

    /* JADX INFO: renamed from: d */
    boolean f10794d;

    /* JADX INFO: renamed from: e */
    long f10795e;

    /* JADX INFO: renamed from: f */
    long f10796f;

    /* JADX INFO: renamed from: g */
    long f10797g;

    public C4509a(C4652bx c4652bx, JSONObject jSONObject) {
        this.f10791a = c4652bx;
        this.f10793c = jSONObject;
    }

    public C4509a(C4652bx c4652bx, String str) {
        this.f10791a = c4652bx;
        this.f10792b = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m7632a(long j, long j2, long j3) {
        this.f10795e = j;
        this.f10796f = j2;
        this.f10797g = j3;
    }

    /* JADX INFO: renamed from: a */
    public final JSONObject m7631a() {
        return this.f10793c;
    }

    /* JADX INFO: renamed from: b */
    public final C4652bx m7634b() {
        return this.f10791a;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m7635c() {
        return this.f10794d;
    }

    /* JADX INFO: renamed from: a */
    public final void m7633a(boolean z) {
        this.f10794d = z;
    }

    /* JADX INFO: renamed from: d */
    public final String m7636d() {
        return this.f10792b;
    }

    /* JADX INFO: renamed from: e */
    public final long m7637e() {
        return this.f10796f;
    }

    /* JADX INFO: renamed from: f */
    public final long m7638f() {
        return this.f10797g;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m7639g() {
        return TextUtils.equals(this.f10792b, ATBidRequestInfo.NO_ADAPTER_ERROR_TYPE) || TextUtils.equals(this.f10792b, ATBidRequestInfo.NO_SUPPORT_BIDDING_TYPE);
    }

    public final String toString() {
        return "";
    }
}
