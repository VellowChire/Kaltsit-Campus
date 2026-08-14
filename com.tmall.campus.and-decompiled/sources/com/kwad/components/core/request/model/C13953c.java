package com.kwad.components.core.request.model;

import androidx.annotation.Nullable;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.scene.URLPackage;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.request.model.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13953c implements InterfaceC14555b {
    public long authorId;
    public long photoId;

    @Override // com.kwad.sdk.core.InterfaceC14555b
    public final void parseJson(@Nullable JSONObject jSONObject) {
    }

    @Override // com.kwad.sdk.core.InterfaceC14555b
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        C15548ac.putValue(jSONObject, "photoId", this.photoId);
        C15548ac.putValue(jSONObject, URLPackage.KEY_AUTHOR_ID, this.authorId);
        return jSONObject;
    }
}
