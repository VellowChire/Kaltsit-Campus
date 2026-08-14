package com.kwad.components.core.p982f;

import android.content.Context;
import android.text.TextUtils;
import com.kwad.sdk.components.AbstractC14514e;
import com.kwad.sdk.components.InterfaceC14517h;
import com.kwad.sdk.core.config.C14967c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1100a.C14535a;
import com.kwad.sdk.core.p1100a.InterfaceC14542h;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.p1116f.C15040c;
import com.kwad.sdk.core.p1116f.InterfaceC15038a;
import com.kwad.sdk.utils.C15554ai;
import com.kwad.sdk.utils.C15592br;
import com.kwad.sdk.utils.C15594bt;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.f.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13621a extends AbstractC14514e implements InterfaceC14517h {

    /* JADX INFO: renamed from: RU */
    private String f58762RU;

    /* JADX INFO: renamed from: RV */
    private long f58763RV;

    /* JADX INFO: renamed from: RW */
    private String f58764RW;
    private Context mContext;

    @Override // com.kwad.sdk.components.AbstractC14514e, com.kwad.sdk.components.InterfaceC14511b
    public final int priority() {
        return -200;
    }

    @Override // com.kwad.sdk.components.InterfaceC14511b
    public final void init(Context context) {
        try {
            this.mContext = context;
            m63371ao(context);
        } catch (Throwable th) {
            C14994c.m68249e("EncryptComponentsImpl", "initGId error : " + th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: qP */
    public void m63373qP() {
        String strM70935dr = C15554ai.m70935dr(this.mContext);
        String strM71225WK = C15594bt.m71225WK();
        if (TextUtils.isEmpty(strM70935dr)) {
            C15554ai.m70903ah(this.mContext, strM71225WK);
            return;
        }
        if (TextUtils.equals(strM70935dr, strM71225WK)) {
            return;
        }
        this.f58762RU = "";
        this.f58763RV = 0L;
        this.f58764RW = "";
        C15554ai.m70900ae(this.mContext, "");
        C15554ai.m70929d(this.mContext, this.f58763RV);
        C15554ai.m70910ao(this.mContext, this.f58764RW);
        C15554ai.m70903ah(this.mContext, strM71225WK);
    }

    @Override // com.kwad.sdk.components.InterfaceC14511b
    public final Class getComponentsType() {
        return InterfaceC14517h.class;
    }

    /* JADX INFO: renamed from: ao */
    private void m63371ao(Context context) {
        C14994c.m68254i("EncryptComponentsImpl", "initGId");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("64", 0);
            if (C14969e.m68210a(C14967c.aPQ)) {
                jSONObject.put("64_level", 1);
            }
            C15040c.handlePolicy(jSONObject);
        } catch (Throwable th) {
            C14994c.printStackTrace(th);
        }
        C15040c.m68474a(context, new InterfaceC15038a() { // from class: com.kwad.components.core.f.a.1
            @Override // com.kwad.sdk.core.p1116f.InterfaceC15038a
            /* JADX INFO: renamed from: aw */
            public final void mo63381aw(String str) {
                C14994c.m68247d("initGId onSuccess", "deviceInfo：" + str);
                C13621a.this.m63373qP();
                C13621a.this.m63372au(str);
            }

            @Override // com.kwad.sdk.core.p1116f.InterfaceC15038a
            public final void onFailed(int i, String str) {
                C14994c.m68249e("EncryptComponentsImpl", "initGId onFailed errorCode:" + i + "errorMessage :" + str);
            }
        });
    }

    @Override // com.kwad.sdk.components.InterfaceC14517h
    /* JADX INFO: renamed from: qQ */
    public final String mo63379qQ() {
        if (C14969e.m68120JO() || System.currentTimeMillis() >= m63375qT() || TextUtils.isEmpty(m63374qS())) {
            return m63376qU();
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: au */
    public void m63372au(String str) {
        if (this.mContext == null || C15592br.isNullString(str) || C15592br.isEquals(m63376qU(), str)) {
            return;
        }
        this.f58764RW = str;
        C15554ai.m70910ao(this.mContext, str);
    }

    @Override // com.kwad.sdk.components.InterfaceC14517h
    /* JADX INFO: renamed from: av */
    public final void mo63378av(String str) {
        if (this.mContext == null || C15592br.isNullString(str) || C15592br.isEquals(m63374qS(), str)) {
            return;
        }
        try {
            this.f58762RU = str;
            C15554ai.m70900ae(this.mContext, str);
            C15040c.setEgid(this.mContext, str);
        } catch (Throwable th) {
            C14994c.m68249e("EncryptComponentsImpl", "setEGid error : " + th);
        }
    }

    @Override // com.kwad.sdk.components.InterfaceC14517h
    /* JADX INFO: renamed from: F */
    public final void mo63377F(long j) {
        if (this.mContext == null || j <= 0 || j == m63375qT()) {
            return;
        }
        this.f58763RV = j;
        C15554ai.m70929d(this.mContext, j);
    }

    @Override // com.kwad.sdk.components.InterfaceC14517h
    /* JADX INFO: renamed from: qR */
    public final InterfaceC14542h mo63380qR() {
        return new C14535a();
    }

    /* JADX INFO: renamed from: qS */
    private String m63374qS() {
        if (TextUtils.isEmpty(this.f58762RU)) {
            this.f58762RU = C15554ai.m70930dm(this.mContext);
        }
        return this.f58762RU;
    }

    /* JADX INFO: renamed from: qT */
    private long m63375qT() {
        if (this.f58763RV == 0) {
            this.f58763RV = C15554ai.m70933dp(this.mContext);
        }
        return this.f58763RV;
    }

    /* JADX INFO: renamed from: qU */
    private String m63376qU() {
        if (TextUtils.isEmpty(this.f58764RW)) {
            this.f58764RW = C15554ai.m70938du(this.mContext);
        }
        return this.f58764RW;
    }
}
