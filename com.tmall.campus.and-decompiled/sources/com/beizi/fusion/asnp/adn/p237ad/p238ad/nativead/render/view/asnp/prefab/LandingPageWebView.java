package com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.beizi.fusion.AbstractC6818zf;
import com.beizi.fusion.C6507q0;
import com.beizi.fusion.C6534r0;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab.BasicWebView;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class LandingPageWebView extends BasicWebView {

    /* JADX INFO: renamed from: b */
    private boolean f22888b;

    /* JADX INFO: renamed from: c */
    private List f22889c;

    public LandingPageWebView(@NonNull Context context) {
        super(context);
        this.f22888b = false;
    }

    /* JADX INFO: renamed from: b */
    private boolean m19672b(String str) {
        List list;
        if (!TextUtils.isEmpty(str) && (list = this.f22889c) != null && !list.isEmpty()) {
            for (String str2 : this.f22889c) {
                if (str2 != null && !str2.isEmpty() && str.contains(str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    private void m19673e() {
        C6507q0 c6507q0 = (C6507q0) C6534r0.m24054a().m25701b(getContext().getApplicationContext());
        if (c6507q0 != null) {
            this.f22889c = c6507q0.m23841c();
        }
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab.BasicWebView
    /* JADX INFO: renamed from: a */
    public boolean mo19668a(String str) {
        if (str.startsWith("http")) {
            return true;
        }
        if (!this.f22888b || m19672b(str)) {
            return false;
        }
        BasicWebView.InterfaceC6027d interfaceC6027d = this.f22886a;
        if (interfaceC6027d != null) {
            interfaceC6027d.mo19671a(getContext(), str, m19669b());
            return false;
        }
        AbstractC6818zf.m26315a(getContext(), str);
        return false;
    }

    public void setAllowDeeplinkDirect(boolean z) {
        this.f22888b = z;
    }

    public LandingPageWebView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22888b = false;
        m19673e();
    }

    public LandingPageWebView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f22888b = false;
        m19673e();
    }

    public LandingPageWebView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f22888b = false;
        m19673e();
    }
}
