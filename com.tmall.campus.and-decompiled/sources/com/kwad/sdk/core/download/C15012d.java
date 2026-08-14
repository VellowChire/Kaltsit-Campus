package com.kwad.sdk.core.download;

import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* JADX INFO: renamed from: com.kwad.sdk.core.download.d */
/* JADX INFO: loaded from: classes5.dex */
public class C15012d implements InterfaceC15011c {
    private AdInfo mAdInfo;

    @Override // com.kwad.sdk.core.download.InterfaceC15011c
    /* JADX INFO: renamed from: a */
    public final void mo63293a(String str, int i, int i2, int i3) {
    }

    @Override // com.kwad.sdk.core.download.InterfaceC15011c
    /* JADX INFO: renamed from: a */
    public final void mo63294a(String str, int i, String str2, C15013e c15013e) {
    }

    @Override // com.kwad.sdk.core.download.InterfaceC15011c
    /* JADX INFO: renamed from: a */
    public final void mo63295a(String str, C15013e c15013e) {
    }

    @Override // com.kwad.sdk.core.download.InterfaceC15011c
    /* JADX INFO: renamed from: a */
    public final void mo63296a(String str, String str2, C15013e c15013e) {
    }

    @Override // com.kwad.sdk.core.download.InterfaceC15011c
    /* JADX INFO: renamed from: a */
    public final void mo63297a(String str, Throwable th, C15013e c15013e) {
    }

    @Override // com.kwad.sdk.core.download.InterfaceC15011c
    /* JADX INFO: renamed from: b */
    public final void mo63300b(String str, C15013e c15013e) {
    }

    @Override // com.kwad.sdk.core.download.InterfaceC15011c
    /* JADX INFO: renamed from: b */
    public void mo63301b(String str, String str2, C15013e c15013e) {
    }

    @Override // com.kwad.sdk.core.download.InterfaceC15011c
    /* JADX INFO: renamed from: c */
    public final void mo63303c(String str, C15013e c15013e) {
    }

    @Override // com.kwad.sdk.core.download.InterfaceC15011c
    /* JADX INFO: renamed from: d */
    public final void mo63305d(String str, C15013e c15013e) {
    }

    @Override // com.kwad.sdk.core.download.InterfaceC15011c
    /* JADX INFO: renamed from: e */
    public final void mo63306e(String str, C15013e c15013e) {
    }

    @Override // com.kwad.sdk.core.download.InterfaceC15011c
    /* JADX INFO: renamed from: f */
    public final void mo63308f(String str, C15013e c15013e) {
    }

    @Override // com.kwad.sdk.core.download.InterfaceC15011c
    /* JADX INFO: renamed from: g */
    public final void mo63309g(String str, C15013e c15013e) {
    }

    public C15012d(AdTemplate adTemplate) {
        this.mAdInfo = C15136e.m69168eO(adTemplate);
    }

    @Override // com.kwad.sdk.core.download.InterfaceC15011c
    /* JADX INFO: renamed from: qo */
    public final String mo63314qo() {
        return this.mAdInfo.downloadId;
    }

    @Override // com.kwad.sdk.core.download.InterfaceC15011c
    /* JADX INFO: renamed from: qp */
    public final String mo63315qp() {
        return this.mAdInfo.adBaseInfo.appPackageName;
    }
}
