package com.kwad.components.p890ad.reward;

import androidx.annotation.Nullable;
import com.kwad.components.core.p1021p.C13823a;
import com.kwad.sdk.C15349h;
import com.kwad.sdk.core.network.C15081c;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.C15592br;
import com.kwad.sdk.utils.C15621i;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.p */
/* JADX INFO: loaded from: classes5.dex */
public final class C13373p {
    /* JADX INFO: renamed from: b */
    public static void m61505b(final AdTemplate adTemplate, AdInfo adInfo) {
        final String strM68869bY = C15132a.m68869bY(adInfo);
        C14994c.m68247d("ServerCallbackHandle", "handleRewardVerify callbackUrl: " + strM68869bY);
        if (C15592br.isNullString(strM68869bY)) {
            return;
        }
        C15621i.execute(new Runnable() { // from class: com.kwad.components.ad.reward.p.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C15081c c15081cDoGet = C15349h.m69943EG().doGet(strM68869bY, null);
                    if (c15081cDoGet == null) {
                        m61506L("Network Error: url invalid");
                        return;
                    }
                    if (c15081cDoGet.code == 200) {
                        a aVar = new a(c15081cDoGet.aSY);
                        if (aVar.isValid()) {
                            m61507hK();
                            return;
                        } else {
                            m61506L(aVar.errorMsg);
                            return;
                        }
                    }
                    m61506L("Network Error: " + c15081cDoGet.aSY);
                } catch (Throwable th) {
                    m61506L("Request Error: " + th.getMessage());
                }
            }

            /* JADX INFO: renamed from: hK */
            private void m61507hK() {
                C13823a.m64115vL().m64135h(adTemplate, 0, "success");
            }

            /* JADX INFO: renamed from: L */
            private void m61506L(String str) {
                C13823a.m64115vL().m64135h(adTemplate, 1, str);
            }
        });
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.p$a */
    public static class a {
        private String errorMsg;

        /* JADX INFO: renamed from: un */
        private boolean f57121un;

        public a(String str) {
            JSONObject jSONObject;
            this.errorMsg = "-";
            try {
                jSONObject = new JSONObject(str);
            } catch (Throwable th) {
                th.printStackTrace();
                this.f57121un = false;
                this.errorMsg = "数据解析失败";
                jSONObject = null;
            }
            parseJson(jSONObject);
        }

        public final boolean isValid() {
            return this.f57121un;
        }

        private void parseJson(@Nullable JSONObject jSONObject) {
            if (jSONObject != null) {
                this.f57121un = jSONObject.optBoolean("isValid");
                this.errorMsg = jSONObject.toString();
            }
        }
    }
}
