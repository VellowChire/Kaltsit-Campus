package com.meishu.sdk.core.cache;

import android.graphics.Bitmap;
import com.meishu.sdk.core.bquery.C15948g;

/* JADX INFO: renamed from: com.meishu.sdk.core.cache.b */
/* JADX INFO: compiled from: ImageSourceHelper.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15954b implements InterfaceC15956d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f59821a;

    public C15954b(String str) {
        this.f59821a = str;
    }

    @Override // com.meishu.sdk.core.cache.InterfaceC15956d
    /* JADX INFO: renamed from: a */
    public void mo71681a() {
    }

    @Override // com.meishu.sdk.core.cache.InterfaceC15956d
    /* JADX INFO: renamed from: a */
    public void mo71682a(int i) {
        try {
            C15955c.f59822a.remove(C15948g.m71679b(this.f59821a));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.core.cache.InterfaceC15956d
    /* JADX INFO: renamed from: a */
    public void mo71683a(Bitmap bitmap, byte[] bArr, boolean z) {
        try {
            C15955c.f59822a.remove(C15948g.m71679b(this.f59821a));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
