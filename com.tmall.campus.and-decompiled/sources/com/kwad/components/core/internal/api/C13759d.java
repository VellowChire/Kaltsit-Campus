package com.kwad.components.core.internal.api;

import android.text.TextUtils;
import com.ksad.annotation.invoker.InvokeBy;
import com.kwad.sdk.api.KsImage;
import com.kwad.sdk.service.C15534c;

/* JADX INFO: renamed from: com.kwad.components.core.internal.api.d */
/* JADX INFO: loaded from: classes5.dex */
public class C13759d implements KsImage {
    private int height;
    private String imageUrl;
    private int width;

    @InvokeBy(invokerClass = C15534c.class, methodId = "initModeImplForInvoker")
    public static void register() {
        C15534c.m70662a(KsImage.class, C13759d.class);
    }

    public C13759d(int i, int i2, String str) {
        this.width = i;
        this.height = i2;
        this.imageUrl = str;
    }

    @Override // com.kwad.sdk.api.KsImage
    public int getWidth() {
        return this.width;
    }

    @Override // com.kwad.sdk.api.KsImage
    public int getHeight() {
        return this.height;
    }

    @Override // com.kwad.sdk.api.KsImage
    public String getImageUrl() {
        return this.imageUrl;
    }

    @Override // com.kwad.sdk.api.KsImage
    public boolean isValid() {
        return this.width > 0 && this.height > 0 && !TextUtils.isEmpty(this.imageUrl);
    }
}
