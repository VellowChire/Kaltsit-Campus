package com.kwad.components.core.request.model;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.request.AbstractC13940c;
import com.kwad.components.core.request.InterfaceC13947j;
import com.kwad.components.p890ad.p908f.C13102a;
import com.kwad.sdk.commercial.convert.C14479e;
import com.kwad.sdk.core.network.C15085e;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.internal.api.SceneImpl;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.core.request.model.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13951a {

    @NonNull
    public final ImpInfo abn;

    @NonNull
    public final AbstractC13940c ajK;

    @Nullable
    public InterfaceC13947j ajL;

    @Nullable
    public List<String> ajM;
    public boolean ajN;
    public boolean ajO;

    @Nullable
    public C13953c ajP;
    private String ajQ;

    public /* synthetic */ C13951a(a aVar, byte b) {
        this(aVar);
    }

    /* JADX INFO: renamed from: a */
    public static void m64644a(@NonNull C13951a c13951a, AdResultData adResultData, boolean z) {
        C14479e.m66880a(c13951a.abn.adScene, c13951a.m64647wc(), adResultData.getAdSource());
        if (adResultData.isAdResultDataEmpty()) {
            c13951a.ajK.mo62265a(C15085e.aTe.errorCode, TextUtils.isEmpty(adResultData.testErrorMsg) ? C15085e.aTe.msg : adResultData.testErrorMsg, z);
        } else {
            c13951a.ajK.mo59160a(adResultData, z);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m64643a(@NonNull C13951a c13951a, int i, String str, boolean z) {
        c13951a.ajK.mo62265a(i, str, z);
        C14479e.m66878a(c13951a.getAdStyle(), i, str, c13951a.m64647wc());
    }

    private C13951a(a aVar) {
        this.abn = aVar.abn;
        this.ajK = aVar.ajK;
        this.ajN = aVar.ajN;
        this.ajO = aVar.ajO;
        this.ajL = aVar.ajR;
    }

    public final long getPosId() {
        SceneImpl sceneImpl = this.abn.adScene;
        if (sceneImpl != null) {
            return sceneImpl.getPosId();
        }
        return -1L;
    }

    public final int getAdNum() {
        SceneImpl sceneImpl = this.abn.adScene;
        if (sceneImpl != null) {
            return sceneImpl.getAdNum();
        }
        return 1;
    }

    @Nullable
    /* JADX INFO: renamed from: wb */
    public final InterfaceC13947j m64646wb() {
        return this.ajL;
    }

    public final int getAdStyle() {
        SceneImpl sceneImpl = this.abn.adScene;
        if (sceneImpl != null) {
            return sceneImpl.adStyle;
        }
        return 0;
    }

    /* JADX INFO: renamed from: wc */
    public final String m64647wc() {
        if (!TextUtils.isEmpty(this.ajQ)) {
            return this.ajQ;
        }
        return "network_only";
    }

    /* JADX INFO: renamed from: bi */
    public final void m64645bi(String str) {
        this.ajQ = str;
    }

    /* JADX INFO: renamed from: com.kwad.components.core.request.model.a$a */
    public static class a {
        public ImpInfo abn;
        public AbstractC13940c ajK;
        public boolean ajN;
        public boolean ajO;
        public InterfaceC13947j ajR;

        /* JADX INFO: renamed from: e */
        public final a m64652e(ImpInfo impInfo) {
            this.abn = impInfo;
            return this;
        }

        /* JADX INFO: renamed from: aY */
        public final a m64650aY(boolean z) {
            this.ajN = true;
            return this;
        }

        /* JADX INFO: renamed from: aZ */
        public final a m64651aZ(boolean z) {
            this.ajO = z;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m64648a(@NonNull AbstractC13940c abstractC13940c) {
            this.ajK = abstractC13940c;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m64649a(InterfaceC13947j interfaceC13947j) {
            this.ajR = interfaceC13947j;
            return this;
        }

        /* JADX INFO: renamed from: wd */
        public final C13951a m64653wd() {
            if (C13102a.f55364pe.booleanValue() && (this.abn == null || this.ajK == null)) {
                throw new IllegalStateException("AdRequestParams build Illegal");
            }
            return new C13951a(this, (byte) 0);
        }
    }
}
