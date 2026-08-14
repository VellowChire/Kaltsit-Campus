package com.taobao.themis.container.app;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSONObject;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.taobao.themis.container.IContainerHelper;
import com.taobao.themis.container.R$id;
import com.taobao.themis.container.R$layout;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.TMSInstanceBinder;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.solution.TMSSolutionType;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import com.taobao.themis.kernel.utils.TMSSessionContext;
import com.taobao.themis.kernel.utils.TMSTraceUtils;
import com.taobao.themis.utils.TMSCommonUtils;
import com.taobao.themis.utils.TMSUrlUtils;
import com.unionpay.tsmservice.mini.data.Constant;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSBaseActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0017\u0018\u0000 92\u00020\u00012\u00020\u0002:\u00019B\u0007¢\u0006\u0004\b8\u0010\u000fJ\u0019\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0012\u0010\u000fJ\u000f\u0010\u0013\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0013\u0010\u000fJ!\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ)\u0010#\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u00142\b\u0010\"\u001a\u0004\u0018\u00010!H\u0014¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0003H\u0014¢\u0006\u0004\b&\u0010\u0007R$\u0010(\u001a\u0004\u0018\u00010'8\u0014@\u0014X\u0094\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010.\u001a\u00020\u00188\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0016\u00107\u001a\u0004\u0018\u0001048TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b5\u00106¨\u0006:"}, m86443d2 = {"Lcom/taobao/themis/container/app/TMSBaseActivity;", "Landroidx/fragment/app/FragmentActivity;", "Lcom/taobao/themis/kernel/TMSInstanceBinder;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/taobao/themis/kernel/TMSInstance;", MUSConfig.INSTANCE, "onInstanceCreate", "(Lcom/taobao/themis/kernel/TMSInstance;)V", "getTMSInstance", "()Lcom/taobao/themis/kernel/TMSInstance;", "onStart", "()V", "onResume", MessageID.onPause, MessageID.onStop, MessageID.onDestroy, "", "keyCode", "Landroid/view/KeyEvent;", "event", "", "onKeyDown", "(ILandroid/view/KeyEvent;)Z", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "requestCode", Constant.KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "outState", "onSaveInstanceState", "Lcom/taobao/themis/container/app/TMSAppContainerHelper;", "mContainerHelper", "Lcom/taobao/themis/container/app/TMSAppContainerHelper;", "getMContainerHelper", "()Lcom/taobao/themis/container/app/TMSAppContainerHelper;", "setMContainerHelper", "(Lcom/taobao/themis/container/app/TMSAppContainerHelper;)V", "stopLaunch", "Z", "getStopLaunch", "()Z", "setStopLaunch", "(Z)V", "", "getMUrl", "()Ljava/lang/String;", "mUrl", "<init>", "Companion", "themis_container_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public class TMSBaseActivity extends FragmentActivity implements TMSInstanceBinder {

    @Nullable
    public TMSAppContainerHelper mContainerHelper;
    public boolean stopLaunch;

    public void onInstanceCreate(@NotNull TMSInstance instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
    }

    @Nullable
    public TMSAppContainerHelper getMContainerHelper() {
        return this.mContainerHelper;
    }

    public void setMContainerHelper(@Nullable TMSAppContainerHelper tMSAppContainerHelper) {
        this.mContainerHelper = tMSAppContainerHelper;
    }

    @Nullable
    public String getMUrl() {
        return getIntent().getDataString();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        TMSAppContainerHelper multiPageContainerHelper;
        TMSAppContainerHelper mContainerHelper;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean booleanExtra = getIntent().getBooleanExtra("recycledActivity", false);
        TMSTraceUtils tMSTraceUtils = TMSTraceUtils.INSTANCE;
        super.onCreate(savedInstanceState);
        if (savedInstanceState != null && !savedInstanceState.containsKey("shouldRelaunch")) {
            TMSLogger.m78603e("TMSBaseActivity", "activity recycle by system , reload page");
            Intent intent = (Intent) getIntent().clone();
            intent.setClass(this, getClass());
            intent.putExtra("recycledActivity", true);
            startActivity(intent);
            finish();
            return;
        }
        if (TMSSolutionType.getType(TMSUrlUtils.parseUrl(getMUrl())) == TMSSolutionType.WEB_SINGLE_PAGE) {
            multiPageContainerHelper = new SinglePageContainerHelper(this);
        } else {
            setContentView(R$layout.tms_activity_main);
            ViewGroup splashViewContainer = (ViewGroup) findViewById(R$id.tms_splash_container);
            Intrinsics.checkNotNullExpressionValue(splashViewContainer, "splashViewContainer");
            multiPageContainerHelper = new MultiPageContainerHelper(this, splashViewContainer);
        }
        setMContainerHelper(multiPageContainerHelper);
        String strAddUrlSessionId = TMSSessionContext.addUrlSessionId(getMUrl());
        TMSAppContainerHelper mContainerHelper2 = getMContainerHelper();
        if (mContainerHelper2 != null) {
            Intrinsics.checkNotNull(strAddUrlSessionId);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("containerOnCreate", Long.valueOf(jCurrentTimeMillis));
            jSONObject.put("recycledActivity", Boolean.valueOf(booleanExtra));
            jSONObject.put("tms_instance_id", getIntent().getStringExtra("tms_instance_id"));
            Unit unit = Unit.INSTANCE;
            TMSInstance tMSInstanceInit = mContainerHelper2.init(strAddUrlSessionId, jSONObject);
            if (tMSInstanceInit != null) {
                onInstanceCreate(tMSInstanceInit);
            }
        }
        TMSAppContainerHelper mContainerHelper3 = getMContainerHelper();
        if (mContainerHelper3 != null) {
            mContainerHelper3.updateMonitorPoint(MapsKt__MapsKt.mapOf(TuplesKt.m86450to("containerOnCreate", String.valueOf(jCurrentTimeMillis)), TuplesKt.m86450to("recycledActivity", String.valueOf(booleanExtra))));
        }
        if ((this.stopLaunch && TMSConfigUtils.enableFixAFCNavToOtherACNotLaunch()) || (mContainerHelper = getMContainerHelper()) == null) {
            return;
        }
        IContainerHelper.DefaultImpls.launch$default(mContainerHelper, null, null, 3, null);
    }

    @Override // com.taobao.themis.kernel.TMSInstanceBinder
    @Nullable
    public TMSInstance getTMSInstance() {
        TMSAppContainerHelper mContainerHelper = getMContainerHelper();
        if (mContainerHelper == null) {
            return null;
        }
        return mContainerHelper.getTMSInstance();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        TMSAppContainerHelper mContainerHelper = getMContainerHelper();
        if (mContainerHelper == null) {
            return;
        }
        mContainerHelper.onStart();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        TMSAppContainerHelper mContainerHelper = getMContainerHelper();
        if (mContainerHelper == null) {
            return;
        }
        mContainerHelper.onResume();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        if (TMSConfigUtils.enableReportRum()) {
            TMSAppContainerHelper mContainerHelper = getMContainerHelper();
            if (mContainerHelper != null) {
                mContainerHelper.onPause();
            }
            super.onPause();
            return;
        }
        super.onPause();
        TMSAppContainerHelper mContainerHelper2 = getMContainerHelper();
        if (mContainerHelper2 == null) {
            return;
        }
        mContainerHelper2.onPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        TMSAppContainerHelper mContainerHelper = getMContainerHelper();
        if (mContainerHelper == null) {
            return;
        }
        mContainerHelper.onStop();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        Unit unit;
        super.onDestroy();
        try {
            Result.Companion companion = Result.INSTANCE;
            TMSAppContainerHelper mContainerHelper = getMContainerHelper();
            if (mContainerHelper == null) {
                unit = null;
            } else {
                mContainerHelper.onDestroy();
                unit = Unit.INSTANCE;
            }
            Result.m87511constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m87511constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, @Nullable KeyEvent event) {
        TMSAppContainerHelper mContainerHelper = getMContainerHelper();
        if (mContainerHelper != null && mContainerHelper.onKeyDown(keyCode, event)) {
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        TMSAppContainerHelper mContainerHelper = getMContainerHelper();
        if (mContainerHelper == null) {
            return;
        }
        mContainerHelper.onConfigurationChanged(newConfig);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        TMSAppContainerHelper mContainerHelper = getMContainerHelper();
        if (mContainerHelper == null) {
            return;
        }
        mContainerHelper.onActivityResult(requestCode, resultCode, data);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        if (TMSCommonUtils.isFold(this) && TMSConfigUtils.enableFoldRelaunch()) {
            outState.putBoolean("shouldRelaunch", true);
        }
    }
}
