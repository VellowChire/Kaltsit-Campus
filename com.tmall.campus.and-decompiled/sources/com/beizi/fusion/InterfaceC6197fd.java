package com.beizi.fusion;

import android.view.View;

/* JADX INFO: renamed from: com.beizi.fusion.fd */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC6197fd extends InterfaceC5998ab {

    /* JADX INFO: renamed from: com.beizi.fusion.fd$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public enum a implements InterfaceC6813za {
        CLICK_INTERACTIVE_TRIGGER(1, "click_interactive_trigger"),
        GESTURE_INTERACTIVE_TRIGGER(2, "gesture_interactive_trigger"),
        SHAKE_INTERACTIVE_TRIGGER(3, "shake_interactive_trigger"),
        EULER_INTERACTIVE_TRIGGER(4, "euler_interactive_trigger"),
        OPTIMIZE_INTERACTIVE_TRIGGER(5, "optimize_interactive_trigger"),
        INVOKE_INTERACTIVE_TRIGGER(6, "invoke_interactive_trigger"),
        LANDING_PAGE_INTERACTIVE_TRIGGER(7, "landing_page_interactive_trigger"),
        LANDING_PAGE_ENDCARD_INTERACTIVE_TRIGGER(8, "landing_page_endcard_interactive_trigger");


        /* JADX INFO: renamed from: a */
        private final int f23989a;

        /* JADX INFO: renamed from: b */
        private final String f23990b;

        a(int i, String str) {
            this.f23989a = i;
            this.f23990b = str;
        }

        @Override // com.beizi.fusion.InterfaceC6813za
        public int getEventCode() {
            return this.f23989a;
        }
    }

    /* JADX INFO: renamed from: a */
    void mo21185a(View view, a aVar);
}
