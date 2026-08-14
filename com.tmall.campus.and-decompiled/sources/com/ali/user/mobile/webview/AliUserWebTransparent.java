package com.ali.user.mobile.webview;

import android.os.Bundle;
import android.taobao.windvane.fragment.WVWebViewFragment;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FragmentTransaction;
import com.ali.user.mobile.base.p020ui.BaseActivity;
import com.ali.user.mobile.p025ui.C2956R;
import com.ali.user.mobile.p025ui.WebConstant;

/* JADX INFO: loaded from: classes.dex */
public class AliUserWebTransparent extends BaseActivity {
    String mUrl;

    @Override // com.ali.user.mobile.base.p020ui.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.activityIsTranslucent = true;
        super.onCreate(bundle);
        setContentView(C2956R.layout.aliuser_web_trans);
        this.mViewGroup.setBackgroundColor(0);
        try {
            this.mUrl = getIntent().getStringExtra(WebConstant.WEBURL);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (!TextUtils.isEmpty(this.mUrl)) {
            addWebFragment();
        } else {
            finish();
        }
    }

    private void addWebFragment() {
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        View viewFindViewById = findViewById(C2956R.id.aliuser_web_rl);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        ImageView imageView = (ImageView) findViewById(C2956R.id.aliuser_auth_title_back_tv);
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.ali.user.mobile.webview.AliUserWebTransparent.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    AliUserWebTransparent.this.onBackPressed();
                }
            });
        }
        Bundle bundle = new Bundle();
        bundle.putString("url", this.mUrl);
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        WVWebViewFragment wVWebViewFragment = new WVWebViewFragment(this);
        wVWebViewFragment.setArguments(bundle);
        fragmentTransactionBeginTransaction.add(C2956R.id.browser_fragment_layout, wVWebViewFragment);
        fragmentTransactionBeginTransaction.commit();
    }
}
