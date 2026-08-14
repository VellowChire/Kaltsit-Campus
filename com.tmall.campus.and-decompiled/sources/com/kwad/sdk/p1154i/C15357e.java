package com.kwad.sdk.p1154i;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.i.e */
/* JADX INFO: loaded from: classes5.dex */
final class C15357e implements InterfaceC15354b {
    public double aJV;
    public int bim;
    public b bin;
    public a bio;

    @Override // com.kwad.sdk.p1154i.InterfaceC15354b
    public final JSONObject toJson() {
        return null;
    }

    public final void parseJson(@Nullable JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.aJV = jSONObject.optDouble("ratio");
        this.bim = jSONObject.optInt("kcType", 1);
        b bVar = new b();
        this.bin = bVar;
        bVar.parseJson(jSONObject.optJSONObject("scopeConfig"));
        a aVar = new a();
        this.bio = aVar;
        aVar.parseJson(jSONObject.optJSONObject("logConfig"));
    }

    /* JADX INFO: renamed from: com.kwad.sdk.i.e$b */
    public static class b implements InterfaceC15354b {

        /* JADX INFO: renamed from: OK */
        public static int f59682OK = 1;
        public static int bis = -1;
        public static int bit;
        public List<String> bds;
        public List<String> bdt;
        public List<String> biu;
        public int biv = bis;

        @Override // com.kwad.sdk.p1154i.InterfaceC15354b
        public final JSONObject toJson() {
            return null;
        }

        /* JADX INFO: renamed from: cc */
        public final void m69984cc(boolean z) {
            this.biv = z ? f59682OK : bit;
        }

        /* JADX INFO: renamed from: RK */
        public final boolean m69983RK() {
            return this.biv == f59682OK;
        }

        public final void parseJson(@Nullable JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            this.bds = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("appIdList");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    this.bds.add(jSONArrayOptJSONArray.optString(i));
                }
            }
            this.bdt = new ArrayList();
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("sdkVersionList");
            if (jSONArrayOptJSONArray2 != null) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                    this.bdt.add(jSONArrayOptJSONArray2.optString(i2));
                }
            }
            this.biu = new ArrayList();
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("deviceIdList");
            if (jSONArrayOptJSONArray3 != null) {
                for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                    this.biu.add(jSONArrayOptJSONArray3.optString(i3));
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.i.e$a */
    public static class a implements InterfaceC15354b {
        public List<String> bip;
        public List<String> biq;
        public List<String> bir;

        @Override // com.kwad.sdk.p1154i.InterfaceC15354b
        public final JSONObject toJson() {
            return null;
        }

        public final void parseJson(@Nullable JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            this.bip = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("levelList");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    this.bip.add(jSONArrayOptJSONArray.optString(i));
                }
            }
            this.biq = new ArrayList();
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("tagList");
            if (jSONArrayOptJSONArray2 != null) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                    this.biq.add(jSONArrayOptJSONArray2.optString(i2));
                }
            }
            this.bir = new ArrayList();
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("keywordList");
            if (jSONArrayOptJSONArray3 != null) {
                for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                    this.bir.add(jSONArrayOptJSONArray3.optString(i3));
                }
            }
        }
    }
}
