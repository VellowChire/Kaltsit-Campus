package com.beizi.fusion;

import android.view.View;

/* JADX INFO: renamed from: com.beizi.fusion.ic */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC6280ic extends InterfaceC5998ab {

    /* JADX INFO: renamed from: com.beizi.fusion.ic$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public enum a implements InterfaceC6813za {
        AD_EXPOSURE(501, "ad exposure"),
        ADN_RECOGNIZE(64, "adn recognize"),
        AD_VIEW_SHOWN(67, "ad view shown"),
        AD_VIEW_PAUSE(68, "ad view pause"),
        AD_VIEW_DETACHED(69, "ad view detached");


        /* JADX INFO: renamed from: a */
        private final int f24581a;

        /* JADX INFO: renamed from: b */
        private final String f24582b;

        a(int i, String str) {
            this.f24581a = i;
            this.f24582b = str;
        }

        @Override // com.beizi.fusion.InterfaceC6813za
        public int getEventCode() {
            return this.f24581a;
        }
    }

    /* JADX INFO: renamed from: a */
    void mo19742a(View view);

    /* JADX INFO: renamed from: b */
    void mo19744b(View view);

    /* JADX INFO: renamed from: b */
    void mo19745b(InterfaceC6813za interfaceC6813za, View view);

    /* JADX INFO: renamed from: c */
    void mo19746c(InterfaceC6813za interfaceC6813za, View view);
}
