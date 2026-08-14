package com.meishu.sdk.meishu_ad.lifecycle;

import android.app.Fragment;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.lifecycle.a */
/* JADX INFO: compiled from: LifecycleFragment.java */
/* JADX INFO: loaded from: classes5.dex */
public class FragmentC16216a extends Fragment {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f60590b = 0;

    /* JADX INFO: renamed from: a */
    public InterfaceC16219d f60591a;

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        InterfaceC16219d interfaceC16219d = this.f60591a;
        if (interfaceC16219d != null) {
            interfaceC16219d.onDestroy();
        }
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        InterfaceC16219d interfaceC16219d = this.f60591a;
        if (interfaceC16219d != null) {
            interfaceC16219d.onPause();
        }
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        InterfaceC16219d interfaceC16219d = this.f60591a;
        if (interfaceC16219d != null) {
            interfaceC16219d.onResume();
        }
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        InterfaceC16219d interfaceC16219d = this.f60591a;
        if (interfaceC16219d != null) {
            interfaceC16219d.onStart();
        }
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        InterfaceC16219d interfaceC16219d = this.f60591a;
        if (interfaceC16219d != null) {
            interfaceC16219d.onStop();
        }
    }
}
