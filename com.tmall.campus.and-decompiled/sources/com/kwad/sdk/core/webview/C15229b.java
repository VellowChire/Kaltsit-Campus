package com.kwad.sdk.core.webview;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.response.helper.C15134c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.C15561ap;
import com.kwad.sdk.utils.C15592br;
import com.kwad.sdk.widget.InterfaceC15648g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.webview.b */
/* JADX INFO: loaded from: classes5.dex */
public class C15229b {
    public ViewGroup adW;
    public WebView ade;
    public InterfaceC15648g bbV;

    @Nullable
    public C15561ap bbW;
    public boolean bbX = true;
    public boolean bbY = true;
    private List<AdTemplate> bbZ = null;
    private AdResultData mAdResultData;

    @Nullable
    public JSONObject mReportExtData;
    public int mScreenOrientation;

    /* JADX INFO: renamed from: a */
    public final void m69502a(AdResultData adResultData) {
        this.mAdResultData = adResultData;
    }

    /* JADX INFO: renamed from: iH */
    public final AdResultData m69504iH() {
        AdResultData adResultData = this.mAdResultData;
        if (adResultData != null) {
            return adResultData;
        }
        if (this.bbZ == null) {
            return null;
        }
        AdResultData adResultData2 = new AdResultData();
        adResultData2.setAdTemplateList(this.bbZ);
        return adResultData2;
    }

    public final void setAdTemplate(AdTemplate adTemplate) {
        if (adTemplate == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        this.bbZ = arrayList;
        arrayList.add(adTemplate);
    }

    public final void setAdTemplateList(List<AdTemplate> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<AdTemplate> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        this.bbZ = arrayList;
    }

    public final AdTemplate getAdTemplate() {
        List<AdTemplate> list = this.bbZ;
        if (list != null && list.size() > 0) {
            return this.bbZ.get(0);
        }
        return C15134c.m69145r(this.mAdResultData);
    }

    /* JADX INFO: renamed from: Pu */
    public final List<AdTemplate> m69500Pu() {
        List<AdTemplate> list = this.bbZ;
        if (list != null && list.size() > 0) {
            return this.bbZ;
        }
        AdResultData adResultData = this.mAdResultData;
        if (adResultData != null) {
            return adResultData.getAdTemplateList();
        }
        return null;
    }

    /* JADX INFO: renamed from: dU */
    public final AdTemplate m69503dU(String str) {
        if (TextUtils.isEmpty(str)) {
            return getAdTemplate();
        }
        List<AdTemplate> listM69500Pu = m69500Pu();
        if (listM69500Pu == null) {
            return null;
        }
        for (AdTemplate adTemplate : listM69500Pu) {
            if (C15592br.isEquals(str, String.valueOf(C15136e.m69178eY(adTemplate)))) {
                return adTemplate;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Pv */
    public final boolean m69501Pv() {
        return m69500Pu() == null || m69500Pu().size() == 0;
    }

    public final Context getContext() {
        WebView webView = this.ade;
        if (webView == null) {
            return null;
        }
        return webView.getContext();
    }
}
