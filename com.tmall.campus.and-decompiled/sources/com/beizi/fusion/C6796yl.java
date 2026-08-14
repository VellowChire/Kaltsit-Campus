package com.beizi.fusion;

/* JADX INFO: renamed from: com.beizi.fusion.yl */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6796yl extends Exception {

    /* JADX INFO: renamed from: a */
    private final String f27828a;

    public C6796yl(String str) {
        this.f27828a = str;
    }

    @Override // java.lang.Throwable
    public String getLocalizedMessage() {
        return "Render structs has conflict or unexpected error, " + this.f27828a;
    }
}
