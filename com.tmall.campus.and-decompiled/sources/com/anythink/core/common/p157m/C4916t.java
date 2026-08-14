package com.anythink.core.common.p157m;

import android.content.Context;
import android.os.SystemClock;
import com.anythink.core.api.AdError;
import com.anythink.core.common.C4685i;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p120g.C4598c;
import com.anythink.core.common.p121h.C4642bn;
import com.anythink.core.common.p191u.C5160f;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.m.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C4916t extends AbstractC4868b {

    /* JADX INFO: renamed from: a */
    private final Context f15311a;

    /* JADX INFO: renamed from: b */
    private final C4642bn f15312b;

    /* JADX INFO: renamed from: c */
    private String f15313c;

    /* JADX INFO: renamed from: l */
    private long f15314l;

    /* JADX INFO: renamed from: m */
    private long f15315m;

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final int mo7192a() {
        return 1;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: h */
    public final Map<String, Object> mo7202h() {
        return null;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: l */
    public final void mo7206l() {
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: m */
    public final boolean mo7207m() {
        return true;
    }

    public C4916t(Context context, C4642bn c4642bn) {
        this.f15311a = context;
        this.f15312b = c4642bn;
        this.f15313c = C4569s.m8182b().m8318g(c4642bn.m9425d());
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final void mo7194a(int i, InterfaceC4915s interfaceC4915s) {
        this.f15314l = System.currentTimeMillis();
        this.f15315m = SystemClock.elapsedRealtime();
        super.mo7194a(i, interfaceC4915s);
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: b */
    public final String mo7196b() {
        C4685i.m10824a();
        return C4598c.m8739a().m8779a(C4685i.m10838h() ? C4559i.e.f11378Q : C4559i.e.f11405z);
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: c */
    public final Map<String, String> mo7197c() {
        HashMap map = new HashMap();
        map.put("Accept-Encoding", "gzip");
        map.put("Content-Type", "application/json;charset=utf-8");
        return map;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: d */
    public final byte[] mo7198d() {
        try {
            return mo7205k().getBytes(SymbolExpUtil.CHARSET_UTF8);
        } catch (Exception unused) {
            return mo7205k().getBytes();
        }
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: i */
    public final JSONObject mo7203i() {
        if (this.f15312b == null) {
            return super.mo7203i();
        }
        JSONObject jSONObjectMo7203i = super.mo7203i();
        try {
            jSONObjectMo7203i.put("app_id", this.f15312b.m9422b());
            jSONObjectMo7203i.put(C4902f.f15217bn, this.f15312b.m9425d());
            jSONObjectMo7203i.put("session_id", this.f15313c);
            jSONObjectMo7203i.put(C4902f.f15219bp, this.f15312b.m9434m());
        } catch (Throwable unused) {
        }
        return jSONObjectMo7203i;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: e */
    public final String mo7199e() {
        C4642bn c4642bn = this.f15312b;
        return c4642bn != null ? c4642bn.m9422b() : "";
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: f */
    public final Context mo7200f() {
        return this.f15311a;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: g */
    public final String mo7201g() {
        C4642bn c4642bn = this.f15312b;
        return c4642bn != null ? c4642bn.m9424c() : "";
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final void mo7195a(AdError adError) {
        C4642bn c4642bn = this.f15312b;
        String strM9425d = c4642bn != null ? c4642bn.m9425d() : "";
        C4642bn c4642bn2 = this.f15312b;
        C5160f.m14162a("pl_wf", adError.getPlatformCode(), adError.getPlatformMSG(), mo7196b(), strM9425d, "", "", c4642bn2 != null ? c4642bn2.m9431j() : null);
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final Object mo7193a(Object obj) {
        C4642bn c4642bn = this.f15312b;
        String strM9425d = c4642bn != null ? c4642bn.m9425d() : "";
        C4642bn c4642bn2 = this.f15312b;
        C5160f.m14142a("pl_wf", strM9425d, this.f15314l, System.currentTimeMillis(), SystemClock.elapsedRealtime() - this.f15315m, c4642bn2 != null ? c4642bn2.m9431j() : null);
        return obj;
    }
}
