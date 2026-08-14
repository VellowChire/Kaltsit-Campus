package com.beizi.fusion;

/* JADX INFO: renamed from: com.beizi.fusion.se */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC6576se extends InterfaceC5998ab {

    /* JADX INFO: renamed from: com.beizi.fusion.se$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public enum a implements InterfaceC6813za {
        REWARD_CLAIM_EVENT(600, "reward_claim");


        /* JADX INFO: renamed from: a */
        private final int f26364a;

        /* JADX INFO: renamed from: b */
        private final String f26365b;

        a(int i, String str) {
            this.f26364a = i;
            this.f26365b = str;
        }

        @Override // com.beizi.fusion.InterfaceC6813za
        public int getEventCode() {
            return this.f26364a;
        }
    }

    /* JADX INFO: renamed from: g */
    void mo24484g(InterfaceC6813za interfaceC6813za);
}
