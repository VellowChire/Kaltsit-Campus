package com.tmall.campus.ainote.detail;

import android.view.View;
import android.widget.ImageView;
import com.alibaba.fastjson.JSON;
import com.didi.drouter.annotation.Router;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.ainote.R$id;
import com.tmall.campus.ainote.R$layout;
import com.tmall.campus.ainote.bean.MindMapNode;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.utils.StatusBarUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MindMapFullActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/ainote/mindmap")
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\fH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/ainote/detail/MindMapFullActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "()V", "ivClose", "Landroid/widget/ImageView;", "mindMapView", "Lcom/tmall/campus/ainote/detail/MindMapView;", "getLayoutId", "", "getTrackPageName", "", WeexContainerFragment.KEY_INIT_DATA, "", "initView", "Companion", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class MindMapFullActivity extends BaseActivity {
    public ImageView ivClose;
    public MindMapView mindMapView;

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initData() {
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        MindMapNode mindMapNode;
        StatusBarUtil.setTranslucentStatus(this);
        View viewFindViewById = findViewById(R$id.mind_map_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.mindMapView = (MindMapView) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.iv_close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.ivClose = (ImageView) viewFindViewById2;
        MindMapView mindMapView = this.mindMapView;
        ImageView imageView = null;
        if (mindMapView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mindMapView");
            mindMapView = null;
        }
        mindMapView.setZoomEnabled(true);
        String stringExtra = getIntent().getStringExtra("mindMapData");
        if (stringExtra != null && !StringsKt__StringsJVMKt.isBlank(stringExtra) && (mindMapNode = (MindMapNode) JSON.parseObject(stringExtra, MindMapNode.class)) != null) {
            MindMapView mindMapView2 = this.mindMapView;
            if (mindMapView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mindMapView");
                mindMapView2 = null;
            }
            mindMapView2.setData(mindMapNode);
        }
        ImageView imageView2 = this.ivClose;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
        } else {
            imageView = imageView2;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView, new Function0<Unit>() { // from class: com.tmall.campus.ainote.detail.MindMapFullActivity.initView.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MindMapFullActivity.this.finish();
            }
        });
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_mind_map_full;
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "page_mind_map_full";
    }
}
