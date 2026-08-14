package com.huawei.updatesdk.p860a.p861a.p866d.p867h;

import android.content.Context;
import com.huawei.updatesdk.p860a.p861a.p866d.C12801e;
import com.huawei.updatesdk.p860a.p869b.p872c.p873c.AbstractC12816b;
import java.util.ArrayList;
import java.util.Set;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.huawei.updatesdk.a.a.d.h.b */
/* JADX INFO: loaded from: classes5.dex */
public class C12805b extends AbstractC12816b {
    private String abis_;
    private String deviceFeatures_;
    private int dpi_;
    private String preferLan_;

    /* JADX INFO: renamed from: com.huawei.updatesdk.a.a.d.h.b$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private final Context f53985a;

        /* JADX INFO: renamed from: b */
        private boolean f53986b;

        /* JADX INFO: renamed from: c */
        private Set<String> f53987c;

        /* JADX INFO: renamed from: d */
        private String[] f53988d;

        /* JADX INFO: renamed from: e */
        private boolean f53989e;

        public b(Context context) {
            this.f53985a = context;
        }

        /* JADX INFO: renamed from: b */
        private String m57681b() {
            ArrayList arrayList = new ArrayList(C12806c.m57695d(this.f53985a));
            Set<String> set = this.f53987c;
            if (set != null) {
                for (String str : set) {
                    if (!arrayList.contains(str)) {
                        arrayList.add(str);
                    }
                }
            }
            return this.f53989e ? C12801e.m57655a(C12806c.m57688a(arrayList, this.f53988d), SymbolExpUtil.SYMBOL_COMMA) : C12801e.m57655a(arrayList, SymbolExpUtil.SYMBOL_COMMA);
        }

        /* JADX INFO: renamed from: a */
        public b m57682a(boolean z) {
            this.f53986b = z;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C12805b m57683a() {
            C12805b c12805b = new C12805b();
            c12805b.abis_ = C12801e.m57657a(C12806c.m57699f(), SymbolExpUtil.SYMBOL_COMMA);
            c12805b.dpi_ = Integer.parseInt(C12806c.m57698f(this.f53985a));
            c12805b.preferLan_ = m57681b();
            if (this.f53986b) {
                c12805b.deviceFeatures_ = C12806c.m57685a(this.f53985a);
            }
            return c12805b;
        }
    }

    private C12805b() {
    }
}
