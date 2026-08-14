package com.taobao.android.uilike.p1465dx;

import android.content.Context;
import com.taobao.android.abilitykit.AKAbilityEngine;
import com.taobao.android.dinamicx.DXEngineConfig;
import com.taobao.android.dinamicx.DXResult;
import com.taobao.android.dinamicx.DXRootView;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.notification.DXNotificationResult;
import com.taobao.android.dinamicx.notification.IDXNotificationListener;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import com.taobao.android.nsmap.TbNsMapUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DxViewWrapper.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class DxViewWrapper {
    private final Context ctx;
    private final DxConfig dxConfig;
    private DinamicXEngine dxEngine;
    private IDXNotificationListener mTplDownloadListener;

    @JvmOverloads
    public DxViewWrapper(@NotNull Context context, @NotNull DxConfig dxConfig, @NotNull String str) {
        this(context, dxConfig, str, null, null, null, 56, null);
    }

    @JvmOverloads
    public DxViewWrapper(@NotNull Context context, @NotNull DxConfig dxConfig, @NotNull String str, @Nullable String str2) {
        this(context, dxConfig, str, str2, null, null, 48, null);
    }

    @JvmOverloads
    public DxViewWrapper(@NotNull Context context, @NotNull DxConfig dxConfig, @NotNull String str, @Nullable String str2, @Nullable DinamicXEngine dinamicXEngine) {
        this(context, dxConfig, str, str2, dinamicXEngine, null, 32, null);
    }

    @JvmOverloads
    public DxViewWrapper(@NotNull Context ctx, @NotNull DxConfig dxConfig, @NotNull String bizId, @Nullable String str, @Nullable DinamicXEngine dinamicXEngine, @Nullable AKAbilityEngine aKAbilityEngine) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(dxConfig, "dxConfig");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        this.ctx = ctx;
        this.dxConfig = dxConfig;
        if (dinamicXEngine == null) {
            dinamicXEngine = new DinamicXEngine(new DXEngineConfig.Builder(bizId).withImageBizType(bizId).withDowngradeType(dxConfig.isDowngradeOnce() ? 2 : 1).withEnableTextSizeStrategy(dxConfig.getEnableTextStrategy()).withUsePipelineCache(false).withAbilityEngine(aKAbilityEngine).build());
        }
        this.dxEngine = dinamicXEngine;
        TbNsMapUtils.assembleDx(str, dinamicXEngine);
    }

    public /* synthetic */ DxViewWrapper(Context context, DxConfig dxConfig, String str, String str2, DinamicXEngine dinamicXEngine, AKAbilityEngine aKAbilityEngine, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, dxConfig, str, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : dinamicXEngine, (i & 32) != 0 ? null : aKAbilityEngine);
    }

    public final void createView(@NotNull final IDxViewWrapperCallback cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        DXTemplateItem dXTemplateItemFetchTemplate = this.dxEngine.fetchTemplate(this.dxConfig.getTemplateItem());
        if (dXTemplateItemFetchTemplate != null && dXTemplateItemFetchTemplate.version == this.dxConfig.getTemplateItem().version) {
            callbackView(cb, dXTemplateItemFetchTemplate);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.dxConfig.getTemplateItem());
        this.dxEngine.downLoadTemplates(arrayList);
        if (this.dxConfig.getDownloadFirst()) {
            IDXNotificationListener iDXNotificationListener = new IDXNotificationListener() { // from class: com.taobao.android.uilike.dx.DxViewWrapper.createView.2
                /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
                @Override // com.taobao.android.dinamicx.notification.IDXNotificationListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void onNotificationListener(DXNotificationResult dXNotificationResult) {
                    boolean z;
                    List<DXTemplateItem> list;
                    List<DXTemplateItem> list2 = dXNotificationResult.finishedTemplateItems;
                    if (list2 != null) {
                        for (DXTemplateItem item : list2) {
                            if (item.name == DxViewWrapper.this.dxConfig.getTemplateItem().name && item.version == DxViewWrapper.this.dxConfig.getTemplateItem().version) {
                                DxViewWrapper dxViewWrapper = DxViewWrapper.this;
                                IDxViewWrapperCallback iDxViewWrapperCallback = cb;
                                Intrinsics.checkNotNullExpressionValue(item, "item");
                                dxViewWrapper.callbackView(iDxViewWrapperCallback, item);
                                z = true;
                                break;
                            }
                        }
                        z = false;
                    } else {
                        z = false;
                    }
                    if (!z && (list = dXNotificationResult.failedTemplateItems) != null) {
                        for (DXTemplateItem dXTemplateItem : list) {
                            if (dXTemplateItem.name == DxViewWrapper.this.dxConfig.getTemplateItem().name && dXTemplateItem.version == DxViewWrapper.this.dxConfig.getTemplateItem().version) {
                                IDxViewWrapperCallback iDxViewWrapperCallback2 = cb;
                                if (iDxViewWrapperCallback2 != null) {
                                    iDxViewWrapperCallback2.onError("TplDownloadFail", null);
                                }
                            }
                        }
                        if (!z) {
                        }
                    } else if (!z) {
                        return;
                    }
                    DxViewWrapper.this.dxEngine.removeExtraNotificationListener(DxViewWrapper.this.mTplDownloadListener);
                    DxViewWrapper.this.mTplDownloadListener = null;
                }
            };
            this.mTplDownloadListener = iDXNotificationListener;
            this.dxEngine.addExtraNotificationListener(iDXNotificationListener);
        } else if (dXTemplateItemFetchTemplate != null) {
            callbackView(cb, dXTemplateItemFetchTemplate);
        } else {
            cb.onError("TplNotFound", null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void callbackView(IDxViewWrapperCallback iDxViewWrapperCallback, DXTemplateItem dXTemplateItem) {
        DXResult<DXRootView> dXResultCreateView = this.dxEngine.createView(this.ctx, dXTemplateItem);
        DXRootView dXRootView = dXResultCreateView != null ? dXResultCreateView.result : null;
        if (dXRootView != null) {
            iDxViewWrapperCallback.onCreateView(dXRootView);
        } else {
            iDxViewWrapperCallback.onError("NullDxRooView", dXResultCreateView != null ? dXResultCreateView.getDxError() : null);
        }
    }

    @NotNull
    public final DinamicXEngine getDxEngine() {
        return this.dxEngine;
    }

    public final void release() {
        IDXNotificationListener iDXNotificationListener = this.mTplDownloadListener;
        if (iDXNotificationListener != null) {
            this.dxEngine.removeExtraNotificationListener(iDXNotificationListener);
        }
    }
}
