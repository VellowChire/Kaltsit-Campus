package com.kwad.components.core.webview.tachikoma.p1044c;

import android.text.TextUtils;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.p1125a.C15131a;

/* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.c.y */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C14155y extends C15131a {
    public String auA;
    public int errorCode;
    public String errorReason;

    /* JADX INFO: renamed from: rq */
    public int f59496rq;

    /* JADX INFO: renamed from: zr */
    public final boolean m65193zr() {
        return TextUtils.equals("start", this.auA);
    }

    /* JADX INFO: renamed from: zs */
    public final boolean m65194zs() {
        return TextUtils.equals("end", this.auA);
    }

    public final boolean isFailed() {
        return TextUtils.equals("failed", this.auA);
    }

    /* JADX INFO: renamed from: zt */
    public final boolean m65195zt() {
        return TextUtils.equals("progress", this.auA);
    }

    /* JADX INFO: renamed from: zu */
    public final boolean m65196zu() {
        return TextUtils.equals("pause", this.auA);
    }

    /* JADX INFO: renamed from: zv */
    public final boolean m65197zv() {
        return TextUtils.equals("resume", this.auA);
    }

    /* JADX INFO: renamed from: zw */
    public final int m65198zw() {
        try {
            return (int) Long.parseLong(this.errorReason);
        } catch (NumberFormatException e) {
            C14994c.printStackTrace(e);
            return 0;
        }
    }
}
