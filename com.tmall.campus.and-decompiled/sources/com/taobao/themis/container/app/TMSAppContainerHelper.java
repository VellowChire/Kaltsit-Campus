package com.taobao.themis.container.app;

import android.content.res.Configuration;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSONObject;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.themis.container.R$anim;
import com.taobao.themis.container.TMSContainerHelper;
import com.taobao.themis.kernel.TMSBackPressedType;
import com.taobao.themis.kernel.TMSContainerType;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.adapter.ICrashCatchAdapter;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.extension.instance.AppWindowResizeExtension;
import com.taobao.themis.kernel.extension.instance.HomeViewLifeCycleExtension;
import com.taobao.themis.kernel.extension.instance.TMSUTExtension;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import com.taobao.themis.kernel.page.ITMSPageManager;
import com.taobao.themis.kernel.solution.TMSSolutionType;
import com.taobao.themis.utils.TMSCommonUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSAppContainerHelper.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001:\u0001@B\u001b\u0012\u0006\u0010(\u001a\u00020'\u0012\n\b\u0002\u0010=\u001a\u0004\u0018\u00010<¢\u0006\u0004\b>\u0010?J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000e\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0014J\u000f\u0010\u0018\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0018\u0010\u0014J!\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\r2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\rH\u0002¢\u0006\u0004\b$\u0010\u0014J\u000f\u0010%\u001a\u00020\rH\u0002¢\u0006\u0004\b%\u0010\u0014J\u000f\u0010&\u001a\u00020\rH\u0002¢\u0006\u0004\b&\u0010\u0014R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010*\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010,\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010.\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\b.\u0010-R\u0016\u0010/\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00102\u001a\u000601R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001a\u00108\u001a\u0002078\u0014X\u0094\u0004¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;¨\u0006A"}, m86443d2 = {"Lcom/taobao/themis/container/app/TMSAppContainerHelper;", "Lcom/taobao/themis/container/TMSContainerHelper;", "", "url", "Lcom/alibaba/fastjson/JSONObject;", "extraData", "Lcom/taobao/themis/kernel/TMSInstance;", "init", "(Ljava/lang/String;Lcom/alibaba/fastjson/JSONObject;)Lcom/taobao/themis/kernel/TMSInstance;", "Lcom/taobao/themis/kernel/solution/TMSSolutionType;", "solutionType", "Lcom/taobao/themis/kernel/TMSInstance$IRenderListener;", "renderListener", "", "launch", "(Lcom/taobao/themis/kernel/solution/TMSSolutionType;Lcom/taobao/themis/kernel/TMSInstance$IRenderListener;)V", "Lcom/taobao/themis/kernel/TMSContainerType;", "getContainerType", "()Lcom/taobao/themis/kernel/TMSContainerType;", "onStart", "()V", "onResume", MessageID.onPause, MessageID.onStop, MessageID.onDestroy, "", "keyCode", "Landroid/view/KeyEvent;", "event", "", "onKeyDown", "(ILandroid/view/KeyEvent;)Z", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "setCrashListener", "buildCrashInfo", "clearCrashInfoData", "Landroidx/fragment/app/FragmentActivity;", "activity", "Landroidx/fragment/app/FragmentActivity;", "mIsDestroy", "Z", "TAG", "Ljava/lang/String;", "CRASH_INFO_KEY", "mCrashInfoData", "Lcom/alibaba/fastjson/JSONObject;", "Lcom/taobao/themis/container/app/TMSAppContainerHelper$JavaCrashListener;", "mJavaCrashListener", "Lcom/taobao/themis/container/app/TMSAppContainerHelper$JavaCrashListener;", "Lcom/taobao/themis/kernel/extension/instance/AppWindowResizeExtension;", "windowResizeExtension", "Lcom/taobao/themis/kernel/extension/instance/AppWindowResizeExtension;", "Lcom/taobao/themis/kernel/page/ITMSPageManager$PageStackStatusCallback;", "mPageStackStatusCallback", "Lcom/taobao/themis/kernel/page/ITMSPageManager$PageStackStatusCallback;", "getMPageStackStatusCallback", "()Lcom/taobao/themis/kernel/page/ITMSPageManager$PageStackStatusCallback;", "Landroid/view/ViewGroup;", "splashViewContainer", "<init>", "(Landroid/support/v4/app/FragmentActivity;Landroid/view/ViewGroup;)V", "JavaCrashListener", "themis_container_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public abstract class TMSAppContainerHelper extends TMSContainerHelper {

    @NotNull
    public final String CRASH_INFO_KEY;

    @NotNull
    public final String TAG;

    @NotNull
    public final FragmentActivity activity;

    @NotNull
    public JSONObject mCrashInfoData;
    public volatile boolean mIsDestroy;

    @NotNull
    public final JavaCrashListener mJavaCrashListener;

    @NotNull
    public final ITMSPageManager.PageStackStatusCallback mPageStackStatusCallback;

    @NotNull
    public final AppWindowResizeExtension windowResizeExtension;

    public /* synthetic */ TMSAppContainerHelper(FragmentActivity fragmentActivity, ViewGroup viewGroup, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentActivity, (i & 2) != 0 ? null : viewGroup);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TMSAppContainerHelper(@NotNull FragmentActivity activity, @Nullable ViewGroup viewGroup) {
        super(activity, viewGroup);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.TAG = "TMSAppContainerHelper";
        this.CRASH_INFO_KEY = "commonDatas";
        this.mCrashInfoData = new JSONObject();
        this.mJavaCrashListener = new JavaCrashListener(this);
        this.windowResizeExtension = new AppWindowResizeExtension();
        this.mPageStackStatusCallback = new ITMSPageManager.PageStackStatusCallback() { // from class: com.taobao.themis.container.app.TMSAppContainerHelper$mPageStackStatusCallback$1
            @Override // com.taobao.themis.kernel.page.ITMSPageManager.PageStackStatusCallback
            public void onPageStackEmpty() {
                if (this.this$0.mIsDestroy || this.this$0.getDisableActivityFinish()) {
                    return;
                }
                this.this$0.getMActivity().finish();
            }
        };
    }

    @NotNull
    public ITMSPageManager.PageStackStatusCallback getMPageStackStatusCallback() {
        return this.mPageStackStatusCallback;
    }

    @Override // com.taobao.themis.container.TMSContainerHelper
    @NotNull
    public TMSInstance init(@NotNull String url, @Nullable JSONObject extraData) {
        Intrinsics.checkNotNullParameter(url, "url");
        TMSInstance tMSInstanceInit = super.init(url, extraData);
        tMSInstanceInit.registerExtension(new TMSUTExtension());
        tMSInstanceInit.registerExtension(new HomeViewLifeCycleExtension(tMSInstanceInit));
        tMSInstanceInit.registerExtension(this.windowResizeExtension);
        return tMSInstanceInit;
    }

    @Override // com.taobao.themis.container.TMSContainerHelper, com.taobao.themis.container.IContainerHelper
    public void launch(@Nullable TMSSolutionType solutionType, @Nullable TMSInstance.IRenderListener renderListener) {
        super.launch(solutionType, renderListener);
        setCrashListener();
        if (TMSCommonUtils.isApkDebug(getMActivity())) {
            Toast.makeText(getMActivity(), "Themis 容器", 1).show();
        }
        getMActivity().overridePendingTransition(R$anim.tms_fragment_translate_in_left, R$anim.tms_fragment_translate_out_left);
    }

    @Override // com.taobao.themis.container.IContainerHelper
    @NotNull
    public TMSContainerType getContainerType() {
        return TMSContainerType.GENERIC;
    }

    public void onStart() {
        TMSInstance mInstance = getMInstance();
        if (mInstance == null) {
            return;
        }
        mInstance.start();
    }

    public void onResume() {
        TMSInstance mInstance = getMInstance();
        if (mInstance == null) {
            return;
        }
        mInstance.resume();
    }

    public void onPause() {
        TMSInstance mInstance = getMInstance();
        if (mInstance == null) {
            return;
        }
        mInstance.pause();
    }

    public void onStop() {
        TMSInstance mInstance = getMInstance();
        if (mInstance == null) {
            return;
        }
        mInstance.stop();
    }

    @Override // com.taobao.themis.container.TMSContainerHelper
    public void onDestroy() {
        this.mIsDestroy = true;
        super.onDestroy();
        TMSInstance mInstance = getMInstance();
        if (mInstance != null) {
            mInstance.destroy();
        }
        clearCrashInfoData();
        ICrashCatchAdapter iCrashCatchAdapter = (ICrashCatchAdapter) TMSAdapterManager.get(ICrashCatchAdapter.class);
        if (iCrashCatchAdapter == null) {
            return;
        }
        iCrashCatchAdapter.removeJavaCrashListener(this.mJavaCrashListener);
    }

    public boolean onKeyDown(int keyCode, @Nullable KeyEvent event) {
        TMSInstance mInstance;
        if (keyCode != 4 || (mInstance = getMInstance()) == null) {
            return false;
        }
        return mInstance.backPressed(TMSBackPressedType.ON_KEY_DOWN);
    }

    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        this.windowResizeExtension.onWindowResize(newConfig.screenWidthDp, newConfig.screenHeightDp);
    }

    public final void setCrashListener() {
        ICrashCatchAdapter iCrashCatchAdapter = (ICrashCatchAdapter) TMSAdapterManager.get(ICrashCatchAdapter.class);
        if (iCrashCatchAdapter == null) {
            return;
        }
        buildCrashInfo();
        try {
            String str = this.CRASH_INFO_KEY;
            String jSONString = new JSONObject(this.mCrashInfoData).toJSONString();
            Intrinsics.checkNotNullExpressionValue(jSONString, "JSONObject(mCrashInfoData).toJSONString()");
            iCrashCatchAdapter.addHeaderInfo(str, jSONString);
            iCrashCatchAdapter.addJavaCrashListener(this.mJavaCrashListener);
        } catch (Throwable th) {
            TMSLogger.m78605e(this.TAG, th);
        }
    }

    public final void buildCrashInfo() {
        TMSSolutionType solutionType;
        TMSInstance mInstance = getMInstance();
        String strName = null;
        String appId = mInstance == null ? null : mInstance.getAppId();
        TMSInstance mInstance2 = getMInstance();
        String url = mInstance2 == null ? null : mInstance2.getUrl();
        TMSInstance mInstance3 = getMInstance();
        if (mInstance3 != null && (solutionType = mInstance3.getSolutionType()) != null) {
            strName = solutionType.name();
        }
        if (appId != null && appId.length() != 0) {
            this.mCrashInfoData.put("appId", appId);
        }
        if (url != null && url.length() != 0) {
            this.mCrashInfoData.put("url", url);
        }
        if (strName == null || strName.length() == 0) {
            return;
        }
        this.mCrashInfoData.put("solutionType", strName);
    }

    public final void clearCrashInfoData() {
        this.mCrashInfoData.clear();
    }

    /* JADX INFO: compiled from: TMSAppContainerHelper.kt */
    @Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m86443d2 = {"Lcom/taobao/themis/container/app/TMSAppContainerHelper$JavaCrashListener;", "Lcom/taobao/themis/kernel/adapter/ICrashCatchAdapter$TMSJavaCrashListener;", "<init>", "(Lcom/taobao/themis/container/app/TMSAppContainerHelper;)V", "themis_container_release"}, m86444k = 1, m86445mv = {1, 6, 0})
    public final class JavaCrashListener implements ICrashCatchAdapter.TMSJavaCrashListener {
        public final /* synthetic */ TMSAppContainerHelper this$0;

        public JavaCrashListener(TMSAppContainerHelper this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this.this$0 = this$0;
        }
    }
}
