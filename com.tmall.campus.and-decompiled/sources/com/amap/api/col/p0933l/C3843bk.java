package com.amap.api.col.p0933l;

import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import io.noties.markwon.image.file.FileSchemeHandler;

/* JADX INFO: renamed from: com.amap.api.col.3l.bk */
/* JADX INFO: compiled from: DTFileInfo.java */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC3998hf(m4882a = "update_item_file")
public class C3843bk {

    /* JADX INFO: renamed from: a */
    @InterfaceC3999hg(m4884a = "mAdcode", m4885b = 6)
    public String f6056a;

    /* JADX INFO: renamed from: b */
    @InterfaceC3999hg(m4884a = FileSchemeHandler.SCHEME, m4885b = 6)
    public String f6057b;

    public C3843bk() {
        this.f6056a = "";
        this.f6057b = "";
    }

    public C3843bk(String str, String str2) {
        this.f6056a = str;
        this.f6057b = str2;
    }

    /* JADX INFO: renamed from: a */
    public final String m3545a() {
        return this.f6057b;
    }

    /* JADX INFO: renamed from: a */
    public static String m3544a(String str) {
        return "mAdcode='" + str + DXBindingXConstant.SINGLE_QUOTE;
    }
}
