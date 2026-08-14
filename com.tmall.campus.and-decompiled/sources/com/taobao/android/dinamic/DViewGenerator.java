package com.taobao.android.dinamic;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.taobao.android.dinamic.asyncrender.DPreRenderTask;
import com.taobao.android.dinamic.dinamic.DinamicPreRenderThreadExecutor;
import com.taobao.android.dinamic.log.DinamicLog;
import com.taobao.android.dinamic.log.DinamicLogThread;
import com.taobao.android.dinamic.model.DinamicParams;
import com.taobao.android.dinamic.parser.DinamicParser;
import com.taobao.android.dinamic.property.DAttrUtils;
import com.taobao.android.dinamic.property.DinamicProperty;
import com.taobao.android.dinamic.tempate.DinamicTemplate;
import com.taobao.android.dinamic.view.CompatibleView;
import com.taobao.android.dinamic.view.DFrameLayout;
import com.taobao.android.dinamic.view.DLinearLayout;
import com.taobao.android.dinamic.view.DLoopLinearLayout;
import com.taobao.android.dinamic.view.DinamicError;
import com.taobao.android.dinamic.view.ViewResult;
import com.taobao.android.dinamicx.asyncrender.DXViewPoolManager;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.log.DXLog;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes6.dex */
public class DViewGenerator {
    public static final String TAG = "DViewGenerator";
    private ArrayDeque<View> bfsQueue = new ArrayDeque<>(16);
    private String module;

    public DViewGenerator(String str) {
        this.module = "default";
        this.module = str;
    }

    public static DViewGenerator defaultViewGenerator() {
        return Dinamic.getModuleContainer("default").dViewGenerator;
    }

    public static DViewGenerator viewGeneratorWithModule(String str) {
        if (TextUtils.isEmpty(str)) {
            return Dinamic.getModuleContainer("default").dViewGenerator;
        }
        return Dinamic.getModuleContainer(str).dViewGenerator;
    }

    public ViewResult createView(Context context, ViewGroup viewGroup, DinamicTemplate dinamicTemplate, Object obj) {
        long jNanoTime = System.nanoTime();
        if (context == null || dinamicTemplate == null || !dinamicTemplate.checkValid()) {
            ViewResult viewResult = new ViewResult(this.module);
            viewResult.setView(null);
            viewResult.setDinamicTemplate(dinamicTemplate);
            viewResult.getDinamicError().addErrorCodeWithInfo(DinamicError.ERROR_CODE_TEMPLATE_INFO_ERROR, dinamicTemplate != null ? dinamicTemplate.toString() : "context=null or exactTemplate=null");
            logCreateView(viewResult, System.nanoTime() - jNanoTime);
            return viewResult;
        }
        beforeCreateView(dinamicTemplate);
        ViewResult viewResult2 = new ViewResult(this.module);
        XmlPullParser parser = DinamicParser.getParser(this.module, dinamicTemplate, viewResult2);
        long jNanoTime2 = System.nanoTime();
        if (parser != null) {
            try {
                viewResult2.setDinamicTemplate(dinamicTemplate);
                viewResult2.setBindDataList(new ArrayList<>(20));
                DinamicParams.Builder builder = new DinamicParams.Builder();
                builder.withViewResult(viewResult2);
                builder.withModule(this.module);
                builder.withDinamicContext(obj);
                View viewInflate = DinamicInflater.from(context, builder.build()).inflate(parser, (ViewGroup) null);
                if (viewInflate instanceof CompatibleView) {
                    logCreateView(viewResult2, System.nanoTime() - jNanoTime2);
                    return viewResult2;
                }
                DAttrUtils.handleRootViewLayoutParams(viewInflate, viewGroup);
                DinamicProperty dinamicProperty = (DinamicProperty) viewInflate.getTag(DinamicTagKey.PROPERTY_KEY);
                Object obj2 = dinamicProperty.fixedProperty.get(DinamicConstant.COMPILER_NAME);
                Object obj3 = dinamicProperty.fixedProperty.get(DinamicConstant.INTERPRETER_NAME);
                if (obj2 != null) {
                    dinamicTemplate.setCompilerVersion(String.valueOf(obj2));
                } else {
                    dinamicTemplate.setCompilerVersion(DinamicConstant.DEFAULT_VERSION);
                }
                if (obj3 != null) {
                    dinamicTemplate.setInterpreterVersion(String.valueOf(obj3));
                } else {
                    dinamicTemplate.setInterpreterVersion(DinamicConstant.DEFAULT_VERSION);
                }
                viewInflate.setTag("dinamicRootView");
                viewInflate.setTag(DinamicTagKey.TAG_ROOT_VIEW_RESULT, viewResult2);
                viewResult2.setView(viewInflate);
                logCreateView(viewResult2, System.nanoTime() - jNanoTime2);
                return viewResult2;
            } catch (Throwable th) {
                viewResult2.setDinamicTemplate(dinamicTemplate);
                viewResult2.getDinamicError().addErrorCodeWithInfo("other", "inflateViewFailed");
                DinamicLog.m78463e(TAG, this.module + "infalte dinamic view failed", th);
                logCreateView(viewResult2, System.nanoTime() - jNanoTime2);
                return viewResult2;
            }
        }
        viewResult2.setDinamicTemplate(dinamicTemplate);
        viewResult2.getDinamicError().addErrorCodeWithInfo(DinamicError.ERROR_CODE_TEMPLATE_NOT_FOUND, dinamicTemplate.toString());
        logCreateView(viewResult2, System.nanoTime() - jNanoTime2);
        return viewResult2;
    }

    public ViewResult createView(Context context, ViewGroup viewGroup, DinamicTemplate dinamicTemplate) {
        return createView(context, viewGroup, dinamicTemplate, null);
    }

    public ViewResult bindData(View view, Object obj, Object obj2) {
        return bindDataWrap(view, obj, false, obj2);
    }

    public ViewResult bindData(View view, Object obj) {
        return bindDataWrap(view, obj, false, null);
    }

    public ViewResult bindDataWithRoop(View view, Object obj) {
        return bindDataWrap(view, obj, true, null);
    }

    private void beforeCreateView(DinamicTemplate dinamicTemplate) {
        if (DRegisterCenter.shareCenter().getMonitor() == null || !DinamicLogThread.checkInit()) {
            return;
        }
        DRegisterCenter.shareCenter().getMonitor().trackBeforeCreateView(this.module, dinamicTemplate);
    }

    private void beforeBindData(DinamicTemplate dinamicTemplate) {
        if (DRegisterCenter.shareCenter().getMonitor() == null || !DinamicLogThread.checkInit()) {
            return;
        }
        DRegisterCenter.shareCenter().getMonitor().trackBeforeBindData(this.module, dinamicTemplate);
    }

    private void logCreateView(final ViewResult viewResult, final long j) {
        if (DRegisterCenter.shareCenter().getPerformMonitor() == null || !DinamicLogThread.checkInit()) {
            return;
        }
        DinamicLogThread.threadHandler.postTask(new Runnable() { // from class: com.taobao.android.dinamic.DViewGenerator.1
            @Override // java.lang.Runnable
            public void run() {
                if (Dinamic.isDebugable()) {
                    DinamicLog.m78462d(Dinamic.TAG, "createView template=" + viewResult.getDinamicTemplate() + "consumimg=" + (j / 1000000.0d));
                }
                DRegisterCenter.shareCenter().getPerformMonitor().trackCreateView(DViewGenerator.this.module, viewResult.getDinamicTemplate(), viewResult.isRenderSuccess(), viewResult.isRenderSuccess() ? null : viewResult.getDinamicError(), j / 1000000.0d);
            }
        });
    }

    public String getModule() {
        return this.module;
    }

    private ViewResult bindDataWrap(View view, Object obj, boolean z, Object obj2) {
        if (view == null || obj == null) {
            ViewResult viewResult = new ViewResult(this.module);
            viewResult.getDinamicError().addErrorCodeWithInfo("other", "binddata rootView or data is null");
            return viewResult;
        }
        int i = DinamicTagKey.TAG_ROOT_VIEW_RESULT;
        ViewResult viewResult2 = (ViewResult) view.getTag(i);
        if (viewResult2 == null) {
            View viewFindViewWithTag = view.findViewWithTag("dinamicRootView");
            if (viewFindViewWithTag == null) {
                ViewResult viewResult3 = new ViewResult(this.module);
                viewResult3.getDinamicError().addErrorCodeWithInfo("other", "binddata rootView or data is null");
                return viewResult3;
            }
            viewResult2 = (ViewResult) viewFindViewWithTag.getTag(i);
            if (viewResult2 == null) {
                ViewResult viewResult4 = new ViewResult(this.module);
                viewResult4.getDinamicError().addErrorCodeWithInfo("other", "binddata rootView or data is null");
                return viewResult4;
            }
        }
        beforeBindData(viewResult2.getDinamicTemplate());
        DinamicParams.Builder builder = new DinamicParams.Builder();
        builder.withDinamicContext(obj2);
        builder.withModule(this.module);
        builder.withViewResult(viewResult2);
        builder.withOriginalData(obj);
        builder.withCurrentData(obj);
        return bindDataKernel(builder.build());
    }

    private ViewResult bindDataKernel(DinamicParams dinamicParams) {
        long jNanoTime = System.nanoTime();
        ViewResult viewResult = dinamicParams.getViewResult();
        for (View view : viewResult.getBindDataList()) {
            try {
                DinamicDataBinder.bindData(view, dinamicParams);
            } catch (Throwable unused) {
                viewResult.getDinamicError().addErrorCodeWithInfo("other", view.getClass() + "bind data failed;");
            }
        }
        logBindData(viewResult, System.nanoTime() - jNanoTime);
        return viewResult;
    }

    private void logBindData(final ViewResult viewResult, final long j) {
        if (DRegisterCenter.shareCenter().getPerformMonitor() == null || !DinamicLogThread.checkInit()) {
            return;
        }
        DinamicLogThread.threadHandler.postTask(new Runnable() { // from class: com.taobao.android.dinamic.DViewGenerator.2
            @Override // java.lang.Runnable
            public void run() {
                if (Dinamic.isDebugable()) {
                    DinamicLog.m78462d(Dinamic.TAG, "bindData template=" + viewResult.getDinamicTemplate() + "consuming=" + (j / 1000000.0d));
                }
                DRegisterCenter.shareCenter().getPerformMonitor().trackBindData(DViewGenerator.this.module, viewResult.getDinamicTemplate(), viewResult.isBindDataSuccess(), viewResult.isBindDataSuccess() ? null : viewResult.getDinamicError(), j / 1000000.0d);
            }
        });
    }

    public void bindDataLoopCloneView(ArrayList<View> arrayList, DinamicParams dinamicParams) {
        for (View view : arrayList) {
            try {
                DinamicDataBinder.bindData(view, dinamicParams);
            } catch (Throwable unused) {
                dinamicParams.getViewResult().getDinamicError().addErrorCodeWithInfo("other", view.getClass() + "bind data failed;");
            }
        }
    }

    private boolean isNeedCopyChildView(View view) {
        if (DinamicConstant.DONOT_NEED_BIND_CHILD.equals(view.getTag()) || (view instanceof DLoopLinearLayout)) {
            return false;
        }
        return (view instanceof DLinearLayout) || (view instanceof DFrameLayout);
    }

    public ViewResult copyView(View view, Context context, DinamicParams dinamicParams) {
        ViewResult viewResult = new ViewResult(this.module);
        viewResult.setBindDataList(new ArrayList<>(20));
        View viewCloneView = DinamicViewCreator.cloneView(context, view, viewResult, dinamicParams);
        if (viewCloneView == null) {
            viewResult.setView(null);
            return viewResult;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            viewCloneView.setLayoutParams(layoutParams);
        }
        if (!(view instanceof ViewGroup)) {
            viewResult.setView(viewCloneView);
            return viewResult;
        }
        buildViewTree(context, view, viewCloneView, viewResult, dinamicParams);
        viewResult.setView(viewCloneView);
        return viewResult;
    }

    private void buildViewTree(Context context, View view, View view2, ViewResult viewResult, DinamicParams dinamicParams) {
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            View viewCloneView = DinamicViewCreator.cloneView(context, childAt, viewResult, dinamicParams);
            if (viewCloneView != null) {
                ((ViewGroup) view2).addView(viewCloneView, childAt.getLayoutParams());
                if (isNeedCopyChildView(childAt)) {
                    buildViewTree(context, childAt, viewCloneView, viewResult, dinamicParams);
                }
            }
        }
    }

    public void preRender(Context context, List<DinamicTemplate> list) {
        if (!DXConfigCenter.isEnableDx2PreRender(this.module) || context == null || list == null || list.size() == 0) {
            return;
        }
        DinamicPreRenderThreadExecutor.executor(new DPreRenderTask(context, this.module, list));
    }

    public ViewResult preCreateView(Context context, ViewGroup viewGroup, DinamicTemplate dinamicTemplate, Object obj) {
        if (dinamicTemplate == null || context == null) {
            return null;
        }
        ViewResult viewResultObtainV2View = DXViewPoolManager.getInstance().obtainV2View(context, dinamicTemplate, this.module);
        if (viewResultObtainV2View == null) {
            return createView(context, viewGroup, dinamicTemplate, obj);
        }
        DXLog.print("命中2.0预加载view:  " + dinamicTemplate.toString());
        return viewResultObtainV2View;
    }

    public void clearPreRenderViewPoolCache() {
        DXViewPoolManager.getInstance().clearV2Cache(this.module);
    }
}
