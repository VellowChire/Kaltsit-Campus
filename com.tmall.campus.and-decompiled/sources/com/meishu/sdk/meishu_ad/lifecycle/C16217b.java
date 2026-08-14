package com.meishu.sdk.meishu_ad.lifecycle;

import androidx.fragment.app.Fragment;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.lifecycle.b */
/* JADX INFO: compiled from: LifecycleFragmentV4.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16217b extends Fragment {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f60592b = 0;

    /* JADX INFO: renamed from: a */
    public InterfaceC16219d f60593a;

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        InterfaceC16219d interfaceC16219d = this.f60593a;
        if (interfaceC16219d != null) {
            interfaceC16219d.onDestroy();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        InterfaceC16219d interfaceC16219d = this.f60593a;
        if (interfaceC16219d != null) {
            interfaceC16219d.onPause();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        InterfaceC16219d interfaceC16219d = this.f60593a;
        if (interfaceC16219d != null) {
            interfaceC16219d.onResume();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        InterfaceC16219d interfaceC16219d = this.f60593a;
        if (interfaceC16219d != null) {
            interfaceC16219d.onStart();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        InterfaceC16219d interfaceC16219d = this.f60593a;
        if (interfaceC16219d != null) {
            interfaceC16219d.onStop();
        }
    }
}
