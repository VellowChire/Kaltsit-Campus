package com.kwad.components.core.innerEc.live.slide;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.kwad.components.core.innerEc.live.p989b.C13660a;
import com.kwad.components.core.innerEc.live.p999i.C13716c;
import com.kwad.components.core.p1037t.C13961d;
import com.kwad.components.core.p974c.C13579f;
import com.kwad.components.core.proxy.AbstractC13919i;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.api.core.KsAdSdkDynamicImpl;
import com.kwad.sdk.api.proxy.app.BaseFragmentActivity;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.service.C15534c;
import com.kwad.sdk.utils.C15578bd;
import com.kwad.sdk.utils.C15599by;

/* JADX INFO: loaded from: classes5.dex */
@KsAdSdkDynamicImpl(BaseFragmentActivity.FragmentActivity13.class)
@Keep
public class LiveDetailActivity extends AbstractC13919i {
    public static final String KEY_AD_RESULT_CACHE_IDX = "KEY_AD_RESULT_CACHE_IDX";
    private static final String SAVED_KEY = "LiveDetailActivity_SAVED_KEY";
    private static final String TAG = "LiveDetailActivity";
    private C13660a mLivePlayFragment;

    @Override // com.kwad.components.core.proxy.AbstractC13919i
    public int onSetActivityTheme() {
        return R.style.Theme.Light.NoTitleBar.Fullscreen;
    }

    public static void launch(Context context, AdResultData adResultData) {
        try {
            register();
            Intent intent = new Intent(context, (Class<?>) BaseFragmentActivity.FragmentActivity13.class);
            intent.putExtra(KEY_AD_RESULT_CACHE_IDX, C13579f.m63023oU().m63027l(adResultData));
            if (!(context instanceof Activity)) {
                intent.setFlags(268435456);
            }
            context.startActivity(intent);
        } catch (Throwable th) {
            C14994c.printStackTrace(th);
        }
    }

    public static void register() {
        C15534c.putComponentProxy(BaseFragmentActivity.FragmentActivity13.class, LiveDetailActivity.class);
    }

    @Override // com.kwad.components.core.proxy.AbstractC13919i, com.kwad.sdk.api.proxy.IActivityProxy
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        C14994c.m68247d(TAG, this + "LiveDetailActivity onCreate" + bundle);
        if (bundle != null) {
            int i = bundle.getInt(SAVED_KEY, -1);
            C14994c.m68247d(TAG, this + "LiveDetailActivity onCreate savedKey" + i);
            getIntent().putExtra(KEY_AD_RESULT_CACHE_IDX, i);
        }
        setContentView(C14385R.layout.ksad_activity_single_fragment);
        C13961d.m64690a(getActivity(), 0, true, false);
        C13660a c13660a = new C13660a();
        this.mLivePlayFragment = c13660a;
        c13660a.setArguments(getIntent().getExtras());
        getSupportFragmentManager().beginTransaction().replace(C14385R.id.ksad_fragment_container, this.mLivePlayFragment).commitAllowingStateLoss();
    }

    @Override // com.kwad.components.core.proxy.AbstractC13919i, com.kwad.sdk.api.proxy.IActivityProxy
    public void onResume() {
        super.onResume();
        setLivePageUI();
    }

    private void setLivePageUI() {
        C15599by.postOnUiThread(new Runnable() { // from class: com.kwad.components.core.innerEc.live.slide.LiveDetailActivity.1
            @Override // java.lang.Runnable
            public final void run() {
                int[] iArr = new int[1];
                boolean zM63754a = C13716c.m63754a(LiveDetailActivity.this.getActivity(), LiveDetailActivity.this.getWindow(), iArr);
                int i = iArr[0];
                C14994c.m68249e(LiveDetailActivity.TAG, "jky live page postOnUiThread isNavBarVisible: " + zM63754a);
                View viewFindViewById = LiveDetailActivity.this.findViewById(R.id.content);
                Rect rect = new Rect();
                viewFindViewById.getWindowVisibleDisplayFrame(rect);
                int iM66657g = C14445a.m66657g(LiveDetailActivity.this.getActivity());
                boolean z = iM66657g >= rect.bottom;
                C14994c.m68249e(LiveDetailActivity.TAG, "jky live page postOnUiThread getWindowVisibleDisplayFrame rect: " + rect + ", screenHeight: " + iM66657g + " ,needSetPadding: " + z);
                if (!C15578bd.m71078Wc() && z) {
                    int iM66663l = C14445a.m66663l(LiveDetailActivity.this.getActivity());
                    C14994c.m68247d(LiveDetailActivity.TAG, "naviBarHeight = " + iM66663l + ", naviBarHeightFromViewHeight: " + i);
                    viewFindViewById.setPadding(0, 0, 0, Math.max(i, iM66663l));
                } else if (!z) {
                    viewFindViewById.setPadding(0, 0, 0, 0);
                }
                LiveDetailActivity.this.getWindow().setNavigationBarColor(-16777216);
            }
        });
    }

    @Override // com.kwad.sdk.api.proxy.IActivityProxy
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        AdResultData adResultDataM63500iH = this.mLivePlayFragment.m63500iH();
        C14994c.m68247d(TAG, "LiveDetailActivity onSaveInstanceState: " + adResultDataM63500iH);
        if (adResultDataM63500iH != null) {
            bundle.putInt(SAVED_KEY, C13579f.m63023oU().m63027l(adResultDataM63500iH));
        }
    }

    @Override // com.kwad.sdk.api.proxy.IActivityProxy
    public void finish() {
        super.finish();
        C14994c.m68247d(TAG, "LiveDetailActivity finish call");
    }

    @Override // com.kwad.components.core.proxy.AbstractC13919i, com.kwad.sdk.api.proxy.IActivityProxy
    public void onDestroy() {
        super.onDestroy();
        C14994c.m68247d(TAG, this + "LiveDetailActivity onDestroy");
        this.mLivePlayFragment = null;
    }

    @Override // com.kwad.components.core.proxy.AbstractC13919i
    public String getPageName() {
        return TAG;
    }

    @Override // com.kwad.components.core.proxy.AbstractC13919i, com.kwad.sdk.api.proxy.IActivityProxy
    public void onBackPressed() {
        C13660a c13660a = this.mLivePlayFragment;
        if (c13660a == null || !c13660a.onBackPressed()) {
            super.onBackPressed();
        }
    }
}
