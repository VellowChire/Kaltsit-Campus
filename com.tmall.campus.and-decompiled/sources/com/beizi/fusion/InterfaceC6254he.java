package com.beizi.fusion;

/* JADX INFO: renamed from: com.beizi.fusion.he */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC6254he extends InterfaceC5998ab {

    /* JADX INFO: renamed from: com.beizi.fusion.he$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public enum a implements InterfaceC6813za {
        SINGLE_VIEW_RENDERED(33, "single_render"),
        RENDER_SUCCESS(34, "render_success"),
        RENDER_FAILED(35, "render_failed");


        /* JADX INFO: renamed from: a */
        private final int f24408a;

        /* JADX INFO: renamed from: b */
        private final String f24409b;

        a(int i, String str) {
            this.f24408a = i;
            this.f24409b = str;
        }

        @Override // com.beizi.fusion.InterfaceC6813za
        public int getEventCode() {
            return this.f24408a;
        }
    }

    /* JADX INFO: renamed from: a */
    void mo21821a();

    /* JADX INFO: renamed from: a */
    void mo21822a(InterfaceC6111cb interfaceC6111cb);

    /* JADX INFO: renamed from: f */
    void mo21823f();
}
