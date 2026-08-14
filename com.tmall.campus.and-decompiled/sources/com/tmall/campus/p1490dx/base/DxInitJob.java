package com.tmall.campus.p1490dx.base;

import android.app.Application;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.alibaba.ability.IInitExecutor;
import com.alibaba.ability.InitMgr;
import com.alibaba.ability.MegaUtils;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamicx.AliDXHardwareInterfaceImpl;
import com.taobao.android.dinamicx.AliDXRichTextImageImpl;
import com.taobao.android.dinamicx.AliDinamicX;
import com.taobao.android.dinamicx.DXAppMonitorImpl;
import com.taobao.android.dinamicx.DXGlobalInitConfig;
import com.taobao.android.dinamicx.DXHttpLoader;
import com.taobao.android.dinamicx.DXRemoteLogImpl;
import com.taobao.android.dinamicx.DXUmbrellaImpl;
import com.taobao.android.dinamicx.model.DXLongSparseArray;
import com.taobao.android.dinamicx.widget.DXImageWidgetNode;
import com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode;
import com.taobao.android.dinamicx.widget.IDXWebImageInterface;
import com.taobao.android.tbabilitykit.TAKAbilityEngineWrapper;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1490dx.register.AbilityEntrance;
import com.tmall.campus.p1490dx.widget.DXCampusWebViewWidgetNode;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.ResourceUtils;
import com.tmall.ighw.wireless.task.annotations.Task;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DxInitJob.kt */
/* JADX INFO: loaded from: classes7.dex */
@Task(keyJob = true, name = "dx", priority = 4, procNamePattern = "[a-zA-Z.]+")
@Metadata(m86442d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0006"}, m86443d2 = {"Lcom/tmall/campus/dx/base/DxInitJob;", "Ljava/lang/Runnable;", "()V", "run", "", "Companion", "campus_dx_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class DxInitJob implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        Logger.d$default(Logger.INSTANCE, "DxInitJob", "start", null, 4, null);
        DXGlobalInitConfig.Builder builder = new DXGlobalInitConfig.Builder();
        DXLongSparseArray<IDXBuilderWidgetNode> dXLongSparseArray = new DXLongSparseArray<>(5);
        dXLongSparseArray.put(-2376990869919260625L, new DXCampusWebViewWidgetNode.Builder());
        builder.withDxWidgetMap(dXLongSparseArray);
        builder.withWebImageInterface(new IDXWebImageInterface() { // from class: com.tmall.campus.dx.base.DxInitJob.run.1
            @Override // com.taobao.android.dinamicx.widget.IDXWebImageInterface
            @NotNull
            public ImageView buildView(@Nullable Context context) {
                return new ImageView(context);
            }

            @Override // com.taobao.android.dinamicx.widget.IDXWebImageInterface
            public void setImage(@NotNull ImageView view, @NotNull String orginUrl, @Nullable DXImageWidgetNode.ImageOption option) {
                int[] cornerRadii;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(orginUrl, "orginUrl");
                ImageViewExtensionsKt.load(view, orginUrl, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? ResourceUtils.INSTANCE.px2dip(AppInfo.getAppContext(), (option == null || (cornerRadii = option.getCornerRadii()) == null) ? 0 : ArraysKt___ArraysKt.minOrThrow(cornerRadii)) : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : ImageView.ScaleType.CENTER_CROP == view.getScaleType() ? new CenterCrop() : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            }
        });
        builder.withRichTextImageInterface(new AliDXRichTextImageImpl());
        builder.withHardwareInterface(new AliDXHardwareInterfaceImpl());
        builder.withAppMonitor(new DXAppMonitorImpl());
        builder.withRemoteDebugLog(new DXRemoteLogImpl());
        builder.withDxDownloader(new DXHttpLoader());
        builder.withUmbrellaImpl(new DXUmbrellaImpl());
        Context appContext = AppInfo.getAppContext();
        AppInfo appInfo = AppInfo.INSTANCE;
        AliDinamicX.initV3(appContext, builder, appInfo.isDebug());
        if (appInfo.isDebug()) {
            try {
                Class.forName("com.taobao.android.dinamicx.devtools.DevtoolsInitializer").getDeclaredMethod("init", Class.forName("com.taobao.android.dinamicx.devtools.DevtoolsInitializer$ModulesFactory"), Class.forName("com.taobao.android.dinamicx.devtools.DevtoolsInitializer$WebSocketFactory")).invoke(null, null, null);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        MegaUtils.setAppContext(AppInfo.getAppContext());
        InitMgr.setupExecutor(new IInitExecutor() { // from class: com.tmall.campus.dx.base.DxInitJob.run.2
            @Override // com.alibaba.ability.IInitExecutor
            public void init(@Nullable Application application, @Nullable HashMap<String, Object> params) {
                Logger.d$default(Logger.INSTANCE, "DxInitJob", "InitExecutor init", null, 4, null);
                TAKAbilityEngineWrapper.init();
                AbilityEntrance.init();
            }
        }, null, null);
        TAKAbilityEngineWrapper.registerWeexAndWindvane();
    }
}
