package com.beizi.fusion.asnp.adn.p237ad.widget.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import android.window.OnBackInvokedCallback;
import com.beizi.fusion.AbstractC6556rm;
import com.beizi.fusion.C5986a;
import com.beizi.fusion.C6071b;
import com.beizi.fusion.C6284ih;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ASNPAdActivity extends Activity {

    /* JADX INFO: renamed from: a */
    private String f23085a;

    /* JADX INFO: renamed from: b */
    private String f23086b;

    /* JADX INFO: renamed from: c */
    private String f23087c;

    /* JADX INFO: renamed from: d */
    private RelativeLayout f23088d;

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.widget.activity.ASNPAdActivity$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6060a implements OnBackInvokedCallback {
        public C6060a() {
        }

        @Override // android.window.OnBackInvokedCallback
        public void onBackInvoked() {
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.widget.activity.ASNPAdActivity$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewGroupOnHierarchyChangeListenerC6061b implements ViewGroup.OnHierarchyChangeListener {
        public ViewGroupOnHierarchyChangeListenerC6061b() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            if (!(view instanceof ViewGroup) || ((ViewGroup) view).getChildCount() > 0) {
                return;
            }
            ASNPAdActivity.this.m19906a(false, "");
        }
    }

    /* JADX INFO: renamed from: b */
    private void m19908b() {
        if (Build.VERSION.SDK_INT >= 33) {
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, new C6060a());
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        m19908b();
        if (intent == null) {
            m19906a(true, "Intent为空...");
            return;
        }
        Bundle bundleExtra = intent.getBundleExtra("AdBundle");
        if (bundleExtra != null) {
            this.f23085a = bundleExtra.getString("SpaceId");
            this.f23086b = bundleExtra.getString("AdType");
            this.f23087c = bundleExtra.getString("consumeId");
        }
        if (!m19907a(this.f23085a, this.f23086b, this.f23087c)) {
            m19906a(true, "无效的广告信息...");
            return;
        }
        View viewM19372a = ((C5986a) C6071b.m20058a().m25701b(getApplicationContext())).m19372a(this.f23087c);
        m19903a(viewM19372a);
        if (viewM19372a == null) {
            m19906a(true, "无效的渲染View...");
            return;
        }
        m19909a();
        RelativeLayout relativeLayout = this.f23088d;
        if (relativeLayout != null) {
            relativeLayout.addView(viewM19372a, new ViewGroup.LayoutParams(-2, -2));
        } else {
            m19906a(true, "无效的contentView...");
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f23088d = null;
    }

    /* JADX INFO: renamed from: a */
    private void m19903a(View view) {
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m19909a() {
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.f23088d = relativeLayout;
        addContentView(relativeLayout, new ViewGroup.LayoutParams(-1, -1));
        this.f23088d.setOnHierarchyChangeListener(new ViewGroupOnHierarchyChangeListenerC6061b());
    }

    /* JADX INFO: renamed from: a */
    private boolean m19907a(String str, String str2, String str3) {
        return (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m19906a(boolean z, String str) {
        AbstractC6556rm.m24195b("ASNPAdActivity", "广告Activity异常..." + str);
        if (z) {
            m19905a(str);
        }
        finish();
    }

    /* JADX INFO: renamed from: a */
    private void m19905a(String str) {
        Intent intent = new Intent();
        intent.putExtra("Result", str);
        intent.setAction("com.asnp.ad.ACTION_ACTIVITY_RESULT");
        C6284ih.m22101a(getApplicationContext()).m22106a(intent);
    }
}
