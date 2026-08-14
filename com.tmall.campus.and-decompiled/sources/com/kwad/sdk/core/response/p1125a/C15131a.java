package com.kwad.sdk.core.response.p1125a;

import androidx.annotation.Nullable;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.p1104b.p1105a.C14757hl;
import com.kwad.sdk.core.p1107d.C14994c;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.response.a.a */
/* JADX INFO: loaded from: classes5.dex */
public class C15131a implements InterfaceC14555b {
    private static final List<String> WHITE_LIST;
    private final List<InterfaceC14990d<C15131a>> mHolders = new ArrayList();

    public void afterParseJson(@Nullable JSONObject jSONObject) {
    }

    public void afterToJson(JSONObject jSONObject) {
    }

    public void beforeToJson(JSONObject jSONObject) {
    }

    static {
        ArrayList arrayList = new ArrayList();
        WHITE_LIST = arrayList;
        arrayList.add("com.kwad.sdk.core.report.BaseReportAction");
    }

    public C15131a() {
        initHolders();
    }

    private void initHolders() {
        for (Class<?> superclass = getClass(); superclass != null && C15131a.class.isAssignableFrom(superclass); superclass = superclass.getSuperclass()) {
            InterfaceC14990d<C15131a> holder = getHolder(superclass);
            if (holder != null) {
                this.mHolders.add(0, holder);
            }
        }
    }

    @Override // com.kwad.sdk.core.InterfaceC14555b
    public void parseJson(@Nullable JSONObject jSONObject) {
        List<InterfaceC14990d<C15131a>> list = this.mHolders;
        if (list == null || list.isEmpty()) {
            C14994c.printStackTrace(new IllegalStateException("no holders for class: " + getClass()));
        } else {
            for (int size = list.size() - 1; size >= 0; size--) {
                list.get(size).mo67250a(this, jSONObject);
            }
        }
        afterParseJson(jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14555b
    public JSONObject toJson() {
        List<InterfaceC14990d<C15131a>> list = this.mHolders;
        if (list == null || list.isEmpty()) {
            C14994c.printStackTrace(new IllegalStateException("no holders for class: " + getClass()));
        }
        JSONObject jSONObject = new JSONObject();
        beforeToJson(jSONObject);
        if (list == null) {
            return jSONObject;
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            InterfaceC14990d<C15131a> interfaceC14990d = list.get(size);
            if (interfaceC14990d != null) {
                interfaceC14990d.mo67251b(this, jSONObject);
            }
        }
        afterToJson(jSONObject);
        return jSONObject;
    }

    public String toString() {
        return super.toString();
    }

    private InterfaceC14990d<C15131a> getHolder(Class<? extends C15131a> cls) {
        if (C15131a.class.equals(cls) || WHITE_LIST.contains(cls.getName())) {
            return null;
        }
        return C14757hl.getHolder(cls);
    }
}
