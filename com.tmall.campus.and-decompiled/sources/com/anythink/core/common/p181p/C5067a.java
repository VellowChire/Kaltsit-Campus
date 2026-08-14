package com.anythink.core.common.p181p;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.anythink.core.api.ATAdRequest;
import com.anythink.core.api.AdError;
import com.anythink.core.common.C4575f;
import com.anythink.core.common.C5125t;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4619ar;
import com.anythink.core.common.p190t.C5129d;
import com.anythink.core.common.p190t.InterfaceRunnableC5127b;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.anythink.core.common.p.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5067a implements InterfaceC5070d {

    /* JADX INFO: renamed from: b */
    String f16713b;

    /* JADX INFO: renamed from: c */
    String f16714c;

    /* JADX INFO: renamed from: d */
    InterfaceC5068b f16715d;

    /* JADX INFO: renamed from: f */
    long f16717f;

    /* JADX INFO: renamed from: i */
    private ATAdRequest f16720i;

    /* JADX INFO: renamed from: a */
    String f16712a = C5067a.class.getSimpleName();

    /* JADX INFO: renamed from: e */
    AtomicBoolean f16716e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g */
    long f16718g = 2000;

    /* JADX INFO: renamed from: h */
    InterfaceRunnableC5127b f16719h = new InterfaceRunnableC5127b() { // from class: com.anythink.core.common.p.a.1
        @Override // java.lang.Runnable
        public final void run() {
            C5067a.this.m13321e();
        }
    };

    public C5067a(String str, String str2) {
        this.f16713b = str;
        this.f16714c = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public synchronized void m13321e() {
        if (mo13328b()) {
            if (this.f16716e.get()) {
                this.f16716e.set(false);
                if (this.f16717f == 0 || SystemClock.elapsedRealtime() - this.f16717f > this.f16718g) {
                    this.f16717f = SystemClock.elapsedRealtime();
                    mo13324a(C4569s.m8182b().m8237O(), this.f16720i, 4);
                }
            }
        }
    }

    @Override // com.anythink.core.common.p181p.InterfaceC5070d
    /* JADX INFO: renamed from: a */
    public final synchronized void mo13323a(int i) {
        if (this.f16716e.get()) {
            return;
        }
        this.f16716e.set(true);
        C5129d.m13894a().mo13889a(this.f16719h, ((long) Math.pow(2.0d, i)) * 1000, false);
    }

    /* JADX INFO: renamed from: a */
    public final ATAdRequest m13322a() {
        return this.f16720i;
    }

    @Override // com.anythink.core.common.p181p.InterfaceC5070d
    /* JADX INFO: renamed from: a */
    public final void mo13324a(Context context, ATAdRequest aTAdRequest, int i) {
        this.f16720i = aTAdRequest;
        C4619ar c4619ar = new C4619ar();
        c4619ar.m9076a(context);
        c4619ar.m9077a(aTAdRequest);
        c4619ar.f12584c = i;
        C4575f.m8382a(context, this.f16713b, this.f16714c).m8450b(context, this.f16714c, this.f16713b, c4619ar, null);
    }

    @Override // com.anythink.core.common.p181p.InterfaceC5070d
    /* JADX INFO: renamed from: b */
    public final boolean mo13328b() {
        return C5125t.m13864a().m13884e(this.f16713b);
    }

    @Override // com.anythink.core.common.p181p.InterfaceC5070d
    /* JADX INFO: renamed from: c */
    public final void mo13329c() {
        InterfaceC5068b interfaceC5068b;
        if (!mo13328b() || (interfaceC5068b = this.f16715d) == null) {
            return;
        }
        interfaceC5068b.mo13331a(this.f16713b);
    }

    @Override // com.anythink.core.common.p181p.InterfaceC5070d
    /* JADX INFO: renamed from: a */
    public final void mo13325a(AdError adError, int i, boolean z) {
        if (mo13328b()) {
            if (z) {
                mo13323a(i);
            }
            InterfaceC5068b interfaceC5068b = this.f16715d;
            if (interfaceC5068b != null) {
                interfaceC5068b.mo13332a(this.f16713b, adError);
            }
        }
    }

    @Override // com.anythink.core.common.p181p.InterfaceC5070d
    /* JADX INFO: renamed from: d */
    public final synchronized void mo13330d() {
        this.f16716e.set(false);
        C5129d.m13894a().mo13887a(this.f16719h);
    }

    @Override // com.anythink.core.common.p181p.InterfaceC5070d
    /* JADX INFO: renamed from: a */
    public final void mo13326a(InterfaceC5068b interfaceC5068b) {
        this.f16715d = interfaceC5068b;
    }

    @Override // com.anythink.core.common.p181p.InterfaceC5070d
    /* JADX INFO: renamed from: a */
    public final boolean mo13327a(int i, List<String> list) {
        String str;
        if (list == null) {
            return true;
        }
        if (i == 4) {
            str = "1";
        } else if (i == 5) {
            str = "2";
        } else if (i == 6) {
            str = "3";
        } else if (i != 7) {
            str = BiddingConst.ADN_ID.OTHER;
        } else {
            str = "4";
        }
        return TextUtils.equals(str, BiddingConst.ADN_ID.OTHER) || list.contains(str);
    }
}
