package com.beizi.fusion;

/* JADX INFO: renamed from: com.beizi.fusion.nm */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC6445nm implements InterfaceC6491pc {
    ERROR_INVALID_URL(1, "url invalid"),
    ERROR_NULL_MODEL_BUILD(2, "model builder is null"),
    ERROR_EMPTY_CONTENT(3, "request content is null");


    /* JADX INFO: renamed from: a */
    private final int f25482a;

    /* JADX INFO: renamed from: b */
    private final String f25483b;

    EnumC6445nm(int i, String str) {
        this.f25482a = i;
        this.f25483b = str;
    }

    @Override // com.beizi.fusion.InterfaceC6491pc
    /* JADX INFO: renamed from: a */
    public String mo23402a() {
        return this.f25483b;
    }

    @Override // com.beizi.fusion.InterfaceC6491pc
    /* JADX INFO: renamed from: b */
    public int mo23403b() {
        return this.f25482a;
    }
}
