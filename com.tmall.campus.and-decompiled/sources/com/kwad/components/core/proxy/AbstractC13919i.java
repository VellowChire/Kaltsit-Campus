package com.kwad.components.core.proxy;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.kwad.components.core.p1037t.C13964g;
import com.kwad.components.core.p1037t.C13976s;
import com.kwad.components.core.p975d.C13589a;
import com.kwad.components.core.proxy.p1031a.C13909a;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.C15472o;
import com.kwad.sdk.api.proxy.IFragmentActivityProxy;
import com.kwad.sdk.p1159l.p1160a.C15385a;
import com.kwad.sdk.p1159l.p1160a.InterfaceC15386b;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: renamed from: com.kwad.components.core.proxy.i */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13919i extends IFragmentActivityProxy {
    public Context mContext;
    public View mRootView;
    private final C13909a mPageMonitor = new C13909a(null);
    private final C15385a mBackPressDelete = new C15385a();

    public abstract String getPageName();

    @Override // com.kwad.sdk.api.proxy.IActivityProxy
    public void onCreate(@Nullable Bundle bundle) {
        try {
            if (!C15472o.m70427Gs().m70448Fx()) {
                finish();
                return;
            }
            super.onCreate(bundle);
            int iOnSetActivityTheme = onSetActivityTheme();
            if (iOnSetActivityTheme > 0) {
                getActivity().setTheme(iOnSetActivityTheme);
            }
            this.mContext = C15668m.wrapContextIfNeed(getActivity());
            Intent intent = getIntent();
            long longExtra = intent != null ? intent.getLongExtra("key_start_time", 0L) : 0L;
            this.mPageMonitor.m64519bg(getClass().getSimpleName());
            this.mPageMonitor.m64517R(longExtra);
        } catch (Throwable th) {
            if (C15472o.m70427Gs().m70445Fu()) {
                C13589a.reportSdkCaughtException(th);
                finish();
                return;
            }
            throw th;
        }
    }

    @Override // com.kwad.sdk.api.proxy.IActivityProxy
    public void onResume() {
        try {
            super.onResume();
            C13909a c13909a = this.mPageMonitor;
            getActivity();
            c13909a.m64520vK();
        } catch (Throwable th) {
            C13589a.reportSdkCaughtException(th);
        }
    }

    @Override // com.kwad.sdk.api.proxy.IActivityProxy
    public void setContentView(int i) {
        View viewInflate = C15668m.inflate(this.mContext, i, null);
        this.mRootView = viewInflate;
        super.setContentView(viewInflate);
    }

    @Override // com.kwad.sdk.api.proxy.IActivityProxy
    @CallSuper
    public void onBackPressed() {
        if (this.mBackPressDelete.onBackPressed()) {
            return;
        }
        super.onBackPressed();
    }

    public void addBackPressable(InterfaceC15386b interfaceC15386b) {
        this.mBackPressDelete.addBackPressable(interfaceC15386b);
    }

    public void addBackPressable(InterfaceC15386b interfaceC15386b, int i) {
        this.mBackPressDelete.addBackPressable(interfaceC15386b, i);
    }

    public void removeBackPressable(InterfaceC15386b interfaceC15386b) {
        this.mBackPressDelete.removeBackPressable(interfaceC15386b);
    }

    @Override // com.kwad.sdk.api.proxy.IActivityProxy
    public void onDestroy() {
        try {
            super.onDestroy();
            C13964g.destroyActivity(getActivity(), getWindow());
        } catch (Throwable th) {
            C13589a.reportSdkCaughtException(th);
        }
    }

    @Override // com.kwad.sdk.api.proxy.IActivityProxy
    public Intent getIntent() {
        Intent intent = super.getIntent();
        C13976s.m64737c(intent);
        return intent;
    }

    @Override // com.kwad.sdk.api.proxy.IActivityProxy
    @CallSuper
    public <T extends View> T findViewById(int i) {
        T t = (T) this.mRootView.findViewById(i);
        return t != null ? t : (T) super.findViewById(i);
    }

    public int onSetActivityTheme() {
        return C14385R.style.Theme_AppCompat_Light_NoActionBar;
    }
}
