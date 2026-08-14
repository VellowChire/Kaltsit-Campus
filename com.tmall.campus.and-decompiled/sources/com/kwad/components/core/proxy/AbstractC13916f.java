package com.kwad.components.core.proxy;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.LayoutRes;
import androidx.annotation.Nullable;
import com.kwad.components.core.exception.KSAdPreCreateException;
import com.kwad.components.core.p1037t.C13961d;
import com.kwad.components.core.p1037t.C13976s;
import com.kwad.components.core.p975d.C13589a;
import com.kwad.components.core.proxy.p1031a.C13909a;
import com.kwad.components.core.proxy.p1031a.InterfaceC13911c;
import com.kwad.sdk.C15472o;
import com.kwad.sdk.api.proxy.IActivityProxy;
import com.kwad.sdk.p1159l.p1160a.C15385a;
import com.kwad.sdk.p1159l.p1160a.InterfaceC15386b;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: renamed from: com.kwad.components.core.proxy.f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13916f extends IActivityProxy implements InterfaceC13911c {
    private static final String FRAGMENTS_TAG = "android:fragments";
    public static final String KEY_START_TIME = "key_start_time";
    public Context mContext;
    private boolean mHasCallFinish;
    public View mRootView;
    private final C13909a mPageMonitor = new C13909a(this);
    private final C15385a mBackPressDelete = new C15385a();

    public boolean checkIntentData(@Nullable Intent intent) {
        return true;
    }

    @LayoutRes
    public abstract int getLayoutId();

    public abstract String getPageName();

    public abstract void initData();

    public abstract void initView();

    public boolean needAdaptionScreen() {
        return false;
    }

    @CallSuper
    public void onActivityCreate() {
    }

    public void onCreateCaughtException(Throwable th) {
    }

    public void onCreateStageChange(PageCreateStage pageCreateStage) {
    }

    public int onSetActivityTheme() {
        return R.style.Theme.Light.NoTitleBar.Fullscreen;
    }

    @Override // com.kwad.sdk.api.proxy.IActivityProxy
    @CallSuper
    public void onPreCreate(@Nullable Bundle bundle) {
        try {
            this.mPageMonitor.m64518a(PageCreateStage.START_ON_PRE_CREATE);
            super.onPreCreate(bundle);
            try {
                if (!C15472o.m70427Gs().m70445Fu() && needAdaptionScreen() && Build.VERSION.SDK_INT <= 27) {
                    C13961d.m64690a(getActivity(), 0, true, false);
                }
            } catch (Throwable th) {
                C13589a.reportSdkCaughtException(th);
            }
            disableFragmentRestore(bundle);
            this.mPageMonitor.m64518a(PageCreateStage.END_ON_PRE_CREATE);
        } catch (Throwable th2) {
            this.mPageMonitor.m64518a(PageCreateStage.ERROR_START_ACTIVITY);
            ServiceProvider.reportSdkCaughtException(new KSAdPreCreateException("ksad_pre_create_exception", th2));
        }
    }

    @Override // com.kwad.sdk.api.proxy.IActivityProxy
    @CallSuper
    public void onCreate(@Nullable Bundle bundle) {
        try {
        } catch (Throwable th) {
            onCreateCaughtException(th);
            this.mPageMonitor.m64518a(PageCreateStage.ERROR_CAUGHT_EXCEPTION);
            if (C15472o.m70427Gs().m70445Fu()) {
                C13589a.reportSdkCaughtException(th);
                finish();
            } else {
                throw th;
            }
        }
        if (!C15472o.m70427Gs().m70448Fx()) {
            this.mPageMonitor.m64518a(PageCreateStage.ERROR_SDK_NOT_INIT);
            finish();
            return;
        }
        this.mPageMonitor.m64518a(PageCreateStage.START_ON_CREATE);
        super.onCreate(bundle);
        int iOnSetActivityTheme = onSetActivityTheme();
        if (iOnSetActivityTheme > 0) {
            getActivity().setTheme(iOnSetActivityTheme);
        }
        this.mContext = C15668m.wrapContextIfNeed(getActivity());
        Intent intent = getIntent();
        this.mPageMonitor.m64518a(PageCreateStage.START_CHECK_INTENT);
        if (!checkIntentData(intent)) {
            this.mPageMonitor.m64518a(PageCreateStage.ERROR_CHECK_INTENT);
            finish();
            return;
        }
        getWindow().setFlags(16777216, 16777216);
        long longExtra = intent != null ? intent.getLongExtra("key_start_time", 0L) : 0L;
        this.mPageMonitor.m64519bg(getPageName());
        this.mPageMonitor.m64517R(longExtra);
        int layoutId = getLayoutId();
        this.mPageMonitor.m64518a(PageCreateStage.START_SET_CONTENT_VIEW);
        if (layoutId != 0) {
            setContentView(layoutId);
        }
        this.mPageMonitor.m64518a(PageCreateStage.START_INIT_DATA);
        initData();
        this.mPageMonitor.m64518a(PageCreateStage.START_INIT_VIEW);
        initView();
        this.mPageMonitor.m64518a(PageCreateStage.END_INIT_VIEW);
        C13922l.m64534vC().m64535a(this, bundle);
        onActivityCreate();
        this.mPageMonitor.m64518a(PageCreateStage.END_ON_CREATE);
    }

    @Override // com.kwad.sdk.api.proxy.IActivityProxy
    @CallSuper
    public void onResume() {
        try {
            super.onResume();
            C13909a c13909a = this.mPageMonitor;
            getActivity();
            c13909a.m64520vK();
            C13922l.m64534vC().m64537e(this);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @Override // com.kwad.sdk.api.proxy.IActivityProxy
    public void onPause() {
        try {
            super.onPause();
            C13922l.m64534vC().m64538f(this);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @Override // com.kwad.sdk.api.proxy.IActivityProxy
    public void onDestroy() {
        try {
            super.onDestroy();
            C13922l.m64534vC().m64539g(this);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @Override // com.kwad.sdk.api.proxy.IActivityProxy
    @CallSuper
    public void setContentView(int i) {
        try {
            View viewInflate = C15668m.inflate(this.mContext, i, null);
            this.mRootView = viewInflate;
            super.setContentView(viewInflate);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @Override // com.kwad.sdk.api.proxy.IActivityProxy
    @CallSuper
    public <T extends View> T findViewById(int i) {
        T t = (T) this.mRootView.findViewById(i);
        return t != null ? t : (T) super.findViewById(i);
    }

    @Override // com.kwad.sdk.api.proxy.IActivityProxy
    @CallSuper
    public Intent getIntent() {
        Intent intent = super.getIntent();
        C13976s.m64737c(intent);
        return intent;
    }

    @Override // com.kwad.sdk.api.proxy.IActivityProxy
    @CallSuper
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        disableFragmentRestore(bundle);
    }

    @Override // com.kwad.sdk.api.proxy.IActivityProxy
    @CallSuper
    public void finish() {
        if (this.mHasCallFinish) {
            return;
        }
        this.mHasCallFinish = true;
        super.finish();
    }

    private void disableFragmentRestore(Bundle bundle) {
        if (bundle == null || !C15472o.m70427Gs().m70445Fu()) {
            return;
        }
        bundle.remove(FRAGMENTS_TAG);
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
}
