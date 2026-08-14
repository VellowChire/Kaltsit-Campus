package com.kwad.components.core.innerEc.live.p988a;

import android.content.Context;
import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.core.webview.tachikoma.p1043b.AbstractC14127w;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.p1084c.p1085a.C14445a;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.a.m */
/* JADX INFO: loaded from: classes5.dex */
public final class C13655m extends AbstractC14127w {
    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "registerDoubleClickEvent";
    }

    @Override // com.kwad.components.core.webview.tachikoma.p1043b.AbstractC14127w
    /* JADX INFO: renamed from: a */
    public final void mo61228a(InterfaceC14555b interfaceC14555b) {
        super.mo61228a(interfaceC14555b);
        C14994c.m68247d("JsHandlerRegisterDoubleClickEvent", "jky setData callback: " + this.atX);
        C14994c.m68247d("JsHandlerRegisterDoubleClickEvent", "jky setData " + interfaceC14555b.toJson().toString());
    }

    /* JADX INFO: renamed from: a */
    public static a m63488a(Context context, float f, float f2) {
        return new a(C14445a.px2dip(context, f), C14445a.px2dip(context, f2));
    }

    /* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.a.m$a */
    @KsJson
    public static class a extends C15131a implements InterfaceC14555b {

        /* JADX INFO: renamed from: x */
        public double f58871x;

        /* JADX INFO: renamed from: y */
        public double f58872y;

        public a(double d, double d2) {
            this.f58871x = d;
            this.f58872y = d2;
        }
    }
}
