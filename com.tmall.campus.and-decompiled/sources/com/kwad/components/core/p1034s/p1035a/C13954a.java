package com.kwad.components.core.p1034s.p1035a;

import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.ksad.annotation.invoker.InvokeBy;
import com.kwad.components.core.p1005n.AbstractC13774b;
import com.kwad.components.core.p1034s.p1036b.C13956a;
import com.kwad.components.core.p1034s.p1036b.C13957b;
import com.kwad.components.core.p973b.C13572b;
import com.kwad.components.core.p973b.ViewOnClickListenerC13571a;
import com.kwad.components.core.p974c.C13579f;
import com.kwad.components.core.webview.tachikoma.AbstractC14179k;
import com.kwad.components.offline.api.p1051tk.model.StyleTemplate;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.api.core.KsAdSdkDynamicImpl;
import com.kwad.sdk.api.proxy.app.FeedDownloadActivity;
import com.kwad.sdk.components.InterfaceC14523n;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.service.C15534c;
import com.kwad.sdk.service.ServiceProvider;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.s.a.a */
/* JADX INFO: loaded from: classes5.dex */
@KsAdSdkDynamicImpl(FeedDownloadActivity.class)
public class C13954a extends AbstractC13774b<C13955b> {
    private static final ConcurrentMap<Integer, Map<String, Object>> akU = new ConcurrentHashMap();
    private static final AtomicInteger akV = new AtomicInteger(1);
    private StyleTemplate akN;
    private String akO;
    private boolean akP;
    private InterfaceC14523n akQ;
    private AbstractC14179k akR;
    private C13957b akS;
    private int akT;
    private AdResultData mAdResultData;
    private AdBaseFrameLayout mRootContainer;
    private ViewOnClickListenerC13571a mTitleBarHelper;

    @InvokeBy(invokerClass = C15534c.class, methodId = "initComponentProxyForInvoker")
    public static void register() {
        C15534c.putComponentProxy(FeedDownloadActivity.class, C13954a.class);
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public int getLayoutId() {
        return C14385R.layout.ksad_tk_page;
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public void initData() {
        this.akP = getIntent().getBooleanExtra("show_navigationBar", true);
        this.akO = getIntent().getStringExtra("title");
        this.akQ = (InterfaceC14523n) m64660bj("native_intent");
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public boolean checkIntentData(@Nullable Intent intent) {
        this.akT = getIntent().getIntExtra("tk_id", 0);
        String stringExtra = getIntent().getStringExtra("tk_style_template");
        AbstractC14179k abstractC14179k = (AbstractC14179k) m64660bj("tk_view_holder");
        if (TextUtils.isEmpty(stringExtra) && abstractC14179k == null) {
            return false;
        }
        if (!TextUtils.isEmpty(stringExtra)) {
            try {
                StyleTemplate styleTemplate = new StyleTemplate();
                styleTemplate.parseJson(new JSONObject(stringExtra));
                this.akN = styleTemplate;
            } catch (Throwable th) {
                C14994c.printStackTrace(th);
                return false;
            }
        }
        if (abstractC14179k != null) {
            this.akR = abstractC14179k;
        }
        int intExtra = getIntent().getIntExtra("ad_result_cache_idx", 0);
        AdResultData adResultDataM63025d = C13579f.m63023oU().m63025d(intExtra, true);
        this.mAdResultData = adResultDataM63025d;
        return intExtra <= 0 || adResultDataM63025d != null;
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public void initView() {
        this.mRootContainer = (AdBaseFrameLayout) findViewById(C14385R.id.ksad_tk_root_container);
        FrameLayout frameLayout = (FrameLayout) findViewById(C14385R.id.ksad_js_container);
        if (!this.akP && frameLayout != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams.topMargin = 0;
            frameLayout.setLayoutParams(layoutParams);
        }
        ViewOnClickListenerC13571a viewOnClickListenerC13571a = new ViewOnClickListenerC13571a((ViewGroup) findViewById(C14385R.id.ksad_kwad_web_title_bar));
        this.mTitleBarHelper = viewOnClickListenerC13571a;
        viewOnClickListenerC13571a.m62980a(new ViewOnClickListenerC13571a.a() { // from class: com.kwad.components.core.s.a.a.1
            @Override // com.kwad.components.core.p973b.ViewOnClickListenerC13571a.a
            /* JADX INFO: renamed from: x */
            public final void mo62986x(View view) {
            }

            @Override // com.kwad.components.core.p973b.ViewOnClickListenerC13571a.a
            /* JADX INFO: renamed from: w */
            public final void mo62985w(View view) {
                C13954a.this.finish();
            }
        });
        this.mTitleBarHelper.m62981a(new C13572b(this.akO));
        this.mTitleBarHelper.m62982ak(false);
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f, com.kwad.sdk.api.proxy.IActivityProxy
    public void onBackPressed() {
        C13957b c13957b = this.akS;
        if (c13957b == null || !c13957b.onBackPressed()) {
            super.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.components.core.p1005n.AbstractC13774b
    /* JADX INFO: renamed from: wv, reason: merged with bridge method [inline-methods] */
    public C13955b onCreateCallerContext() {
        C13955b c13955b = new C13955b(this);
        c13955b.m64664a(this.mAdResultData);
        c13955b.akN = this.akN;
        c13955b.mRootContainer = this.mRootContainer;
        c13955b.akQ = this.akQ;
        c13955b.akR = this.akR;
        return c13955b;
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13774b
    public Presenter onCreatePresenter() {
        if (this.akN != null) {
            return new C13956a();
        }
        if (this.akS == null) {
            this.akS = new C13957b();
        }
        return this.akS;
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public String getPageName() {
        return "TKActivityProxy";
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13774b, com.kwad.components.core.proxy.AbstractC13916f, com.kwad.sdk.api.proxy.IActivityProxy
    public void onResume() {
        super.onResume();
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13774b, com.kwad.components.core.proxy.AbstractC13916f, com.kwad.sdk.api.proxy.IActivityProxy
    public void onPause() {
        super.onPause();
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13774b, com.kwad.components.core.proxy.AbstractC13916f, com.kwad.sdk.api.proxy.IActivityProxy
    public void onDestroy() {
        try {
            super.onDestroy();
            m64659bX(this.akT);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: bj */
    private Object m64660bj(String str) {
        return m64661s(this.akT, str);
    }

    /* JADX INFO: renamed from: ww */
    public static int m64663ww() {
        return akV.incrementAndGet();
    }

    /* JADX INFO: renamed from: s */
    private static Object m64661s(int i, String str) {
        Map<String, Object> map = akU.get(Integer.valueOf(i));
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static void m64658a(int i, String str, Object obj) {
        ConcurrentMap<Integer, Map<String, Object>> concurrentMap = akU;
        Map<String, Object> map = concurrentMap.get(Integer.valueOf(i));
        if (map == null) {
            map = new HashMap<>();
            concurrentMap.put(Integer.valueOf(i), map);
        }
        map.put(str, obj);
    }

    /* JADX INFO: renamed from: bX */
    private static void m64659bX(int i) {
        Map<String, Object> map = akU.get(Integer.valueOf(i));
        if (map != null) {
            map.clear();
        }
    }
}
