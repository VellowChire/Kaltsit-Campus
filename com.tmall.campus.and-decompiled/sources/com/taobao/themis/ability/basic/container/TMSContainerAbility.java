package com.taobao.themis.ability.basic.container;

import android.net.Uri;
import android.os.Looper;
import android.taobao.windvane.export.cache.memory.MemoryResWarmupManager;
import android.taobao.windvane.export.cache.memory.model.ResourceItemModel;
import android.view.View;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilityidl.ability.AbsContainerAbility;
import com.taobao.android.abilityidl.ability.ContainerAddSwiperItemParams;
import com.taobao.android.abilityidl.ability.ContainerAddTabBarModelParams;
import com.taobao.android.abilityidl.ability.ContainerColor;
import com.taobao.android.abilityidl.ability.ContainerPageCloseParams;
import com.taobao.android.abilityidl.ability.ContainerPageFallbackConfig;
import com.taobao.android.abilityidl.ability.ContainerPageGroupConfig;
import com.taobao.android.abilityidl.ability.ContainerPosition;
import com.taobao.android.abilityidl.ability.ContainerPreRenderSubPageParams;
import com.taobao.android.abilityidl.ability.ContainerQueryPass;
import com.taobao.android.abilityidl.ability.ContainerRegisterPageParams;
import com.taobao.android.abilityidl.ability.ContainerRemoveSwiperItemParams;
import com.taobao.android.abilityidl.ability.ContainerRemoveTabItemParams;
import com.taobao.android.abilityidl.ability.ContainerResourceMultiPrewarmParams;
import com.taobao.android.abilityidl.ability.ContainerResourcePrewarmParams;
import com.taobao.android.abilityidl.ability.ContainerSetOrientationParams;
import com.taobao.android.abilityidl.ability.ContainerSetSwiperEnableParams;
import com.taobao.android.abilityidl.ability.ContainerSetTabBarModelParams;
import com.taobao.android.abilityidl.ability.ContainerShowSwiperHeaderParams;
import com.taobao.android.abilityidl.ability.ContainerSlideToParams;
import com.taobao.android.abilityidl.ability.ContainerSubPagePreRenderStatusParams;
import com.taobao.android.abilityidl.ability.ContainerSwiperSwitchDetail;
import com.taobao.android.abilityidl.ability.ContainerSwizzleTabParams;
import com.taobao.android.abilityidl.ability.ContainerTabBarAnimationConfig;
import com.taobao.android.abilityidl.ability.ContainerTabBarBadgeRemoveParams;
import com.taobao.android.abilityidl.ability.ContainerTabBarBadgeSetParams;
import com.taobao.android.abilityidl.ability.ContainerTabBarStyleParams;
import com.taobao.android.abilityidl.ability.ContainerTabSwitchDetail;
import com.taobao.android.abilityidl.ability.ContainerTabSwitchParams;
import com.taobao.android.abilityidl.ability.ContainerWindowConfig;
import com.taobao.android.abilityidl.ability.ContainerWindowSize;
import com.taobao.android.abilityidl.ability.IContainerPageCloseEvents;
import com.taobao.android.abilityidl.ability.IContainerPageResizeEvents;
import com.taobao.android.abilityidl.ability.IContainerPositionEvents;
import com.taobao.android.abilityidl.ability.IContainerSwiperSwitchEvents;
import com.taobao.android.abilityidl.ability.IContainerTabBarClickInterceptEvents;
import com.taobao.android.abilityidl.ability.IContainerTabSwitchEvents;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.themis.kernel.TMSBackPressedType;
import com.taobao.themis.kernel.TMSContainerType;
import com.taobao.themis.kernel.TMSError;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.ability.TMSMegaEventManager;
import com.taobao.themis.kernel.container.ContainerModel;
import com.taobao.themis.kernel.container.PageModel;
import com.taobao.themis.kernel.container.Window;
import com.taobao.themis.kernel.container.context.PageContext;
import com.taobao.themis.kernel.container.p1474ui.IPageContainer;
import com.taobao.themis.kernel.extension.instance.IPreRenderPoolExtension;
import com.taobao.themis.kernel.extension.instance.ISwiperListenerExtension;
import com.taobao.themis.kernel.extension.page.IAPIPageCloseInterceptor;
import com.taobao.themis.kernel.extension.page.IMainDocumentExtension;
import com.taobao.themis.kernel.extension.page.IOrientationPageExtension;
import com.taobao.themis.kernel.extension.page.IPageClosePageExtension;
import com.taobao.themis.kernel.extension.page.IPageResizePageExtension;
import com.taobao.themis.kernel.extension.page.IParentPageExtension;
import com.taobao.themis.kernel.extension.page.swiper.ISwiperPageExtension;
import com.taobao.themis.kernel.extension.page.swiper.ISwiperSwitchListener;
import com.taobao.themis.kernel.extension.page.tab.ITabPageExtension;
import com.taobao.themis.kernel.extension.page.tab.TabItemClickListener;
import com.taobao.themis.kernel.metaInfo.TMSMetaInfoWrapper;
import com.taobao.themis.kernel.metaInfo.manifest.AppManifest;
import com.taobao.themis.kernel.metaInfo.manifest.QueryPass;
import com.taobao.themis.kernel.metaInfo.manifest.TabBarItem;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.page.PageExtKt;
import com.taobao.themis.kernel.permission.page.UrlPermissionChecker;
import com.taobao.themis.kernel.solution.TMSSolutionType;
import com.taobao.themis.kernel.utils.CommonExtKt;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import com.taobao.themis.kernel.utils.TMSInstanceExtKt;
import com.taobao.themis.kernel.utils.TMSUniAppUtils;
import com.taobao.themis.utils.TMSCommonUtils;
import com.taobao.themis.utils.TMSScreenUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSContainerAbility.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J \u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0012H\u0016J \u0010\u0013\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u0010H\u0016J\u0018\u0010\u0015\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0016H\u0016J\u0018\u0010\u0017\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0010H\u0016J\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0010H\u0002J\u0018\u0010\u001a\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0010H\u0016J\u0018\u0010\u001b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0010H\u0016J \u0010\u001c\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\n\u001a\u00020\u0010H\u0016J \u0010\u001f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020 2\u0006\u0010\n\u001a\u00020!H\u0016J\u0018\u0010\"\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020#H\u0016J \u0010$\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020%2\u0006\u0010\n\u001a\u00020\u0010H\u0016J \u0010&\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020'2\u0006\u0010\n\u001a\u00020\u0010H\u0016J \u0010(\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020)2\u0006\u0010\n\u001a\u00020\u0010H\u0016J \u0010*\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020+2\u0006\u0010\n\u001a\u00020\u0010H\u0016J\u0018\u0010,\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0010H\u0016J \u0010-\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020.2\u0006\u0010\n\u001a\u00020\u0010H\u0016J\u0018\u0010/\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0010H\u0016J \u00100\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u0002012\u0006\u0010\n\u001a\u00020\u0010H\u0016J \u00102\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u0002032\u0006\u0010\n\u001a\u00020\u0010H\u0016J\u0018\u00104\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0010H\u0016J \u00105\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u0002062\u0006\u0010\n\u001a\u00020\u0010H\u0016J\u0018\u00107\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u000208H\u0016J \u00109\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020:2\u0006\u0010\n\u001a\u00020\u0010H\u0016J \u0010;\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020<2\u0006\u0010\n\u001a\u00020\u0010H\u0016J \u0010=\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020>2\u0006\u0010\n\u001a\u00020\u0010H\u0016J \u0010?\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020@2\u0006\u0010\n\u001a\u00020\u0010H\u0016J \u0010A\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020B2\u0006\u0010\n\u001a\u00020\u0010H\u0016J \u0010C\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020D2\u0006\u0010\n\u001a\u00020\u0010H\u0016J\u0018\u0010E\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0010H\u0016J \u0010F\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020G2\u0006\u0010\n\u001a\u00020\u0010H\u0016J \u0010H\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\n\u001a\u00020\u0010H\u0016J \u0010I\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020J2\u0006\u0010\n\u001a\u00020\u0010H\u0016J \u0010K\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020L2\u0006\u0010\n\u001a\u00020\u0010H\u0016J \u0010M\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020N2\u0006\u0010\n\u001a\u00020\u0010H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006O"}, m86443d2 = {"Lcom/taobao/themis/ability/basic/container/TMSContainerAbility;", "Lcom/taobao/android/abilityidl/ability/AbsContainerAbility;", "()V", "mPageResizeListener", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lcom/taobao/themis/kernel/extension/page/IPageResizePageExtension$OnPageResizeListener;", "addPageResizeListener", "", AtomString.ATOM_EXT_context, "Lcom/alibaba/ability/env/IAbilityContext;", "callback", "Lcom/taobao/android/abilityidl/ability/IContainerPageResizeEvents;", "addSwiperItem", MUSMonitor.MODULE_DIM_ABILITY, "params", "Lcom/taobao/android/abilityidl/ability/ContainerAddSwiperItemParams;", "Lcom/taobao/android/abilityidl/callback/IAbilityCallback;", "addSwiperSwitchListener", "Lcom/taobao/android/abilityidl/ability/IContainerSwiperSwitchEvents;", "addTabItem", "Lcom/taobao/android/abilityidl/ability/ContainerAddTabBarModelParams;", "addTabSwitchListener", "Lcom/taobao/android/abilityidl/ability/IContainerTabSwitchEvents;", "disableInterceptPageClose", "getInstance", "Lcom/taobao/themis/kernel/TMSInstance;", "hideErrorPage", "hideSwiperHeader", "hideTab", WeexContainerFragment.KEY_CONFIG, "Lcom/taobao/android/abilityidl/ability/ContainerTabBarAnimationConfig;", "interceptPageClose", "Lcom/taobao/android/abilityidl/ability/ContainerPageCloseParams;", "Lcom/taobao/android/abilityidl/ability/IContainerPageCloseEvents;", "interceptTabBarClick", "Lcom/taobao/android/abilityidl/ability/IContainerTabBarClickInterceptEvents;", "preRenderSubPage", "Lcom/taobao/android/abilityidl/ability/ContainerPreRenderSubPageParams;", "prewarmMultiResource", "Lcom/taobao/android/abilityidl/ability/ContainerResourceMultiPrewarmParams;", "prewarmResource", "Lcom/taobao/android/abilityidl/ability/ContainerResourcePrewarmParams;", "registerPage", "Lcom/taobao/android/abilityidl/ability/ContainerRegisterPageParams;", "removePageResizeListener", "removeSwiperItem", "Lcom/taobao/android/abilityidl/ability/ContainerRemoveSwiperItemParams;", "removeSwiperSwitchListener", "removeTabBarBadge", "Lcom/taobao/android/abilityidl/ability/ContainerTabBarBadgeRemoveParams;", "removeTabItem", "Lcom/taobao/android/abilityidl/ability/ContainerRemoveTabItemParams;", "removeTabSwitchListener", "reportSubPagePreRenderStatus", "Lcom/taobao/android/abilityidl/ability/ContainerSubPagePreRenderStatusParams;", "requestContainerPosition", "Lcom/taobao/android/abilityidl/ability/IContainerPositionEvents;", "setOrientation", "Lcom/taobao/android/abilityidl/ability/ContainerSetOrientationParams;", "setPageBgColor", "Lcom/taobao/android/abilityidl/ability/ContainerColor;", "setSwiperEnable", "Lcom/taobao/android/abilityidl/ability/ContainerSetSwiperEnableParams;", "setTabBarBadge", "Lcom/taobao/android/abilityidl/ability/ContainerTabBarBadgeSetParams;", "setTabBarItem", "Lcom/taobao/android/abilityidl/ability/ContainerSetTabBarModelParams;", "setTabBarMode", "Lcom/taobao/android/abilityidl/ability/ContainerTabBarStyleParams;", "showErrorPage", "showSwiperHeader", "Lcom/taobao/android/abilityidl/ability/ContainerShowSwiperHeaderParams;", "showTab", "slideTo", "Lcom/taobao/android/abilityidl/ability/ContainerSlideToParams;", "switchTab", "Lcom/taobao/android/abilityidl/ability/ContainerTabSwitchParams;", "swizzleTab", "Lcom/taobao/android/abilityidl/ability/ContainerSwizzleTabParams;", "themis_ability_basic_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
public final class TMSContainerAbility extends AbsContainerAbility {

    @NotNull
    public final CopyOnWriteArraySet<IPageResizePageExtension.OnPageResizeListener> mPageResizeListener = new CopyOnWriteArraySet<>();

    public final TMSInstance getInstance(IAbilityContext context, IAbilityCallback callback) {
        TMSInstance tMSInstance = CommonExtKt.getTMSInstance(context);
        if (tMSInstance == null) {
            if (callback != null) {
                callback.onError(ErrorResult.StandardError.containerInstanceNotFound("容器实例未找到"));
            }
            return null;
        }
        if (tMSInstance.getContainerType() != TMSContainerType.EMBEDDED) {
            return tMSInstance;
        }
        if (callback != null) {
            callback.onError(ErrorResult.StandardError.containerExtensionNotFound("容器能力未实现"));
        }
        return null;
    }

    @Override // com.taobao.android.abilityidl.ability.AbsContainerAbility
    public void addPageResizeListener(@NotNull IAbilityContext context, @NotNull final IContainerPageResizeEvents callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ITMSPage tMSPage = CommonExtKt.getTMSPage(context);
        if (tMSPage == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound(null));
            return;
        }
        IPageResizePageExtension iPageResizePageExtension = (IPageResizePageExtension) tMSPage.getExtension(IPageResizePageExtension.class);
        if (iPageResizePageExtension == null) {
            callback.onError(ErrorResult.StandardError.containerExtensionNotFound(null));
        } else {
            if (TMSConfigUtils.enableFixPageResizeListenerAPI()) {
                IPageResizePageExtension.OnPageResizeListener onPageResizeListener = new IPageResizePageExtension.OnPageResizeListener() { // from class: com.taobao.themis.ability.basic.container.TMSContainerAbility$addPageResizeListener$pageResizeListener$1
                    @Override // com.taobao.themis.kernel.extension.page.IPageResizePageExtension.OnPageResizeListener
                    public void onPageResize(int width, int height) {
                        IContainerPageResizeEvents iContainerPageResizeEvents = callback;
                        ContainerWindowSize containerWindowSize = new ContainerWindowSize();
                        containerWindowSize.width = Double.valueOf(width);
                        containerWindowSize.height = Double.valueOf(height);
                        iContainerPageResizeEvents.onResize(containerWindowSize);
                    }
                };
                iPageResizePageExtension.addOnPageResizeListener(onPageResizeListener);
                this.mPageResizeListener.add(onPageResizeListener);
                return;
            }
            TMSMegaEventManager.registerEventListener("windowResize", new TMSMegaEventManager.EventListener() { // from class: com.taobao.themis.ability.basic.container.TMSContainerAbility.addPageResizeListener.1
                @Override // com.taobao.themis.kernel.ability.TMSMegaEventManager.EventListener
                public void onEvent(@NotNull String event, @Nullable JSON params) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (!(params instanceof JSONObject)) {
                        callback.onError(ErrorResult.StandardError.forbidden(null));
                        return;
                    }
                    IContainerPageResizeEvents iContainerPageResizeEvents = callback;
                    ContainerWindowSize containerWindowSize = new ContainerWindowSize();
                    JSONObject jSONObject = (JSONObject) params;
                    Double dValueOf = jSONObject.getDouble("windowWidth");
                    if (dValueOf == null) {
                        dValueOf = Double.valueOf(0.0d);
                    }
                    containerWindowSize.width = dValueOf;
                    Double dValueOf2 = jSONObject.getDouble("windowHeight");
                    if (dValueOf2 == null) {
                        dValueOf2 = Double.valueOf(0.0d);
                    }
                    containerWindowSize.height = dValueOf2;
                    iContainerPageResizeEvents.onResize(containerWindowSize);
                }
            });
        }
    }

    @Override // com.taobao.android.abilityidl.ability.AbsContainerAbility
    public void removePageResizeListener(@NotNull IAbilityContext context, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ITMSPage tMSPage = CommonExtKt.getTMSPage(context);
        if (tMSPage == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound(null));
            return;
        }
        IPageResizePageExtension iPageResizePageExtension = (IPageResizePageExtension) tMSPage.getExtension(IPageResizePageExtension.class);
        if (iPageResizePageExtension == null) {
            callback.onError(ErrorResult.StandardError.containerExtensionNotFound(null));
            return;
        }
        if (!TMSConfigUtils.enableFixPageResizeListenerAPI()) {
            TMSMegaEventManager.unregisterEventAllListener("windowResize");
            return;
        }
        for (IPageResizePageExtension.OnPageResizeListener item : this.mPageResizeListener) {
            Intrinsics.checkNotNullExpressionValue(item, "item");
            iPageResizePageExtension.removeOnPageResizeListener(item);
        }
        this.mPageResizeListener.clear();
    }

    @Override // com.taobao.android.abilityidl.ability.AbsContainerAbility
    public void hideErrorPage(@NotNull IAbilityContext context, @NotNull IAbilityCallback callback) {
        IPageContainer iPageContainer;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        TMSInstance tMSContainerAbility = getInstance(context, callback);
        if (tMSContainerAbility == null) {
            return;
        }
        tMSContainerAbility.hideErrorView();
        ITMSPage tMSPage = CommonExtKt.getTMSPage(context);
        if (tMSPage == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound(null));
            return;
        }
        PageContext pageContext = tMSPage.getPageContext();
        if (pageContext == null || (iPageContainer = pageContext.get$tabItemPageContainer()) == null) {
            return;
        }
        iPageContainer.hideErrorView();
    }

    @Override // com.taobao.android.abilityidl.ability.AbsContainerAbility
    public void hideSwiperHeader(@NotNull IAbilityContext context, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (getInstance(context, callback) == null) {
            return;
        }
        ITMSPage tMSPage = CommonExtKt.getTMSPage(context);
        if (tMSPage == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound(null));
            return;
        }
        while (tMSPage != null) {
            ISwiperPageExtension iSwiperPageExtension = (ISwiperPageExtension) tMSPage.getExtension(ISwiperPageExtension.class);
            if (iSwiperPageExtension != null) {
                iSwiperPageExtension.hideSwiperHeader();
                return;
            } else {
                IParentPageExtension iParentPageExtension = (IParentPageExtension) tMSPage.getExtension(IParentPageExtension.class);
                tMSPage = iParentPageExtension == null ? null : iParentPageExtension.getParentPage();
            }
        }
        callback.onError(ErrorResult.StandardError.containerExtensionNotFound(null));
    }

    @Override // com.taobao.android.abilityidl.ability.AbsContainerAbility
    public void addTabSwitchListener(@NotNull IAbilityContext ability, @NotNull final IContainerTabSwitchEvents callback) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (getInstance(ability, callback) == null) {
            return;
        }
        ITMSPage tMSPage = CommonExtKt.getTMSPage(ability);
        if (tMSPage == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound(null));
            return;
        }
        ITabPageExtension tabPageExtension = PageExtKt.getTabPageExtension(tMSPage);
        if (tabPageExtension == null) {
            callback.onError(ErrorResult.StandardError.forbidden(null));
        } else {
            tabPageExtension.addTabSwitchListener(new Function2<Integer, String, Unit>() { // from class: com.taobao.themis.ability.basic.container.TMSContainerAbility.addTabSwitchListener.1
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo86887invoke(Integer num, String str) {
                    invoke(num.intValue(), str);
                    return Unit.INSTANCE;
                }

                public final void invoke(int i, @Nullable String str) {
                    ContainerTabSwitchDetail containerTabSwitchDetail = new ContainerTabSwitchDetail();
                    containerTabSwitchDetail.result = Integer.valueOf(i);
                    containerTabSwitchDetail.index = Integer.valueOf(i);
                    containerTabSwitchDetail.fromURL = str;
                    callback.onSwitch(containerTabSwitchDetail);
                }
            });
        }
    }

    @Override // com.taobao.android.abilityidl.ability.AbsContainerAbility
    public void removeTabSwitchListener(@NotNull IAbilityContext ability, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (getInstance(ability, callback) == null) {
            return;
        }
        ITMSPage tMSPage = CommonExtKt.getTMSPage(ability);
        if (tMSPage == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound(null));
            return;
        }
        ITabPageExtension tabPageExtension = PageExtKt.getTabPageExtension(tMSPage);
        if (tabPageExtension == null) {
            callback.onError(ErrorResult.StandardError.forbidden(null));
        } else {
            tabPageExtension.removeAllTabSwitchListener();
        }
    }

    @Override // com.taobao.android.abilityidl.ability.AbsContainerAbility
    public void showTab(@NotNull IAbilityContext ability, @NotNull ContainerTabBarAnimationConfig config, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (getInstance(ability, callback) == null) {
            return;
        }
        ITMSPage tMSPage = CommonExtKt.getTMSPage(ability);
        if (tMSPage == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound(null));
            return;
        }
        ITabPageExtension tabPageExtension = PageExtKt.getTabPageExtension(tMSPage);
        if (tabPageExtension == null) {
            callback.onError(ErrorResult.StandardError.forbidden(null));
        } else {
            tabPageExtension.showTabBar();
        }
    }

    @Override // com.taobao.android.abilityidl.ability.AbsContainerAbility
    public void hideTab(@NotNull IAbilityContext ability, @NotNull ContainerTabBarAnimationConfig config, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (getInstance(ability, callback) == null) {
            return;
        }
        ITMSPage tMSPage = CommonExtKt.getTMSPage(ability);
        if (tMSPage == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound(null));
            return;
        }
        ITabPageExtension tabPageExtension = PageExtKt.getTabPageExtension(tMSPage);
        if (tabPageExtension == null) {
            callback.onError(ErrorResult.StandardError.forbidden(null));
        } else {
            tabPageExtension.hideTabBar();
        }
    }

    @Override // com.taobao.android.abilityidl.ability.AbsContainerAbility
    public void switchTab(@NotNull IAbilityContext ability, @NotNull ContainerTabSwitchParams params, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (getInstance(ability, callback) == null) {
            return;
        }
        ITMSPage tMSPage = CommonExtKt.getTMSPage(ability);
        if (tMSPage == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound(null));
            return;
        }
        ITabPageExtension tabPageExtension = PageExtKt.getTabPageExtension(tMSPage);
        if (tabPageExtension == null) {
            callback.onError(ErrorResult.StandardError.forbidden(null));
            return;
        }
        Integer num = params.index;
        if (num == null) {
            return;
        }
        ITabPageExtension.DefaultImpls.switchTo$default(tabPageExtension, num.intValue(), null, 2, null);
    }

    @Override // com.taobao.android.abilityidl.ability.AbsContainerAbility
    public void preRenderSubPage(@NotNull IAbilityContext context, @NotNull ContainerPreRenderSubPageParams params, @NotNull IAbilityCallback callback) {
        AppManifest.Performance performance;
        List<String> prerenderSubPageWhiteList;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        TMSInstance tMSContainerAbility = getInstance(context, callback);
        if (tMSContainerAbility == null) {
            return;
        }
        if (TMSSolutionType.getType(tMSContainerAbility) != TMSSolutionType.UNIAPP) {
            callback.onError(new ErrorResult("PRERENDER_UNKNOWN_SYSTEM_ERROR", "该 API 仅 UniApp 支持"));
            return;
        }
        IPreRenderPoolExtension iPreRenderPoolExtension = (IPreRenderPoolExtension) tMSContainerAbility.getExtension(IPreRenderPoolExtension.class);
        if (iPreRenderPoolExtension == null) {
            callback.onError(ErrorResult.StandardError.containerExtensionNotFound("仅UniApp支持预渲染"));
            return;
        }
        ContainerModel containerModel = tMSContainerAbility.getContainerModel();
        if (containerModel == null || (performance = containerModel.getPerformance()) == null || (prerenderSubPageWhiteList = performance.getPrerenderSubPageWhiteList()) == null || !CollectionsKt___CollectionsKt.contains(prerenderSubPageWhiteList, Uri.parse(params.pageID).getPath())) {
            callback.onError(new ErrorResult("PRERENDER_PERMISSION_INVALID", "未申请预渲染权限"));
            return;
        }
        if (!iPreRenderPoolExtension.canIPreRenderSubPage()) {
            callback.onError(new ErrorResult("PRERENDER_POOL_FULL", "预渲染池中已存在页面实例"));
            return;
        }
        String str2 = params.pageID;
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{"?"}, false, 0, 6, (Object) null);
        if (listSplit$default.size() == 2) {
            str2 = (String) listSplit$default.get(0);
            str = (String) listSplit$default.get(1);
        } else {
            str = null;
        }
        PageModel pageModelFromPages = TMSInstanceExtKt.getPageModelFromPages(tMSContainerAbility, str2);
        String url = pageModelFromPages == null ? null : pageModelFromPages.getUrl();
        if (url == null) {
            callback.onError(new ErrorResult("PRERENDER_UNKNOWN_SYSTEM_ERROR", "预渲染出现预期外的系统异常"));
            return;
        }
        String strCompleteQueries$default = TMSUniAppUtils.completeQueries$default(url, str, null, null, 12, null);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isPreRender", Boolean.TRUE);
        ITMSPage iTMSPageCreatePageById = tMSContainerAbility.getPageFactory().createPageById(str2, null, strCompleteQueries$default, jSONObject);
        if (iTMSPageCreatePageById == null) {
            callback.onError(new ErrorResult("PRERENDER_UNKNOWN_SYSTEM_ERROR", "预渲染出现预期外的系统异常"));
            return;
        }
        IMainDocumentExtension iMainDocumentExtension = (IMainDocumentExtension) iTMSPageCreatePageById.getExtension(IMainDocumentExtension.class);
        if (iMainDocumentExtension != null) {
            IMainDocumentExtension.DefaultImpls.request$default(iMainDocumentExtension, null, null, null, null, null, null, 63, null);
        }
        iTMSPageCreatePageById.render();
        iPreRenderPoolExtension.startSubPagePreRender(iTMSPageCreatePageById);
    }

    public void prewarmMultiResource(@NotNull IAbilityContext context, @NotNull ContainerResourceMultiPrewarmParams params, @NotNull final IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        List list = params.resources;
        if (list == null) {
            return;
        }
        if (list.size() >= 20) {
            callback.onError(ErrorResult.StandardError.paramsInvalid("exceed resources size limit"));
            return;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            prewarmResource(context, (ContainerResourcePrewarmParams) it.next(), new IAbilityCallback() { // from class: com.taobao.themis.ability.basic.container.TMSContainerAbility$prewarmMultiResource$1$1$1
                @Override // com.taobao.android.abilityidl.callback.IAbilityCallback
                public void onError(@NotNull ErrorResult error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    if (atomicBoolean.compareAndSet(false, true)) {
                        callback.onError(error);
                    }
                }
            });
        }
    }

    @Override // com.taobao.android.abilityidl.ability.AbsContainerAbility
    public void prewarmResource(@NotNull IAbilityContext context, @NotNull ContainerResourcePrewarmParams params, @NotNull final IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ResourceItemModel resourceItemModel = new ResourceItemModel();
        resourceItemModel.src = params.src;
        resourceItemModel.mode = params.mode;
        resourceItemModel.type = params.type;
        MemoryResWarmupManager.warmup(resourceItemModel, new MemoryResWarmupManager.WarmupCallback() { // from class: com.taobao.themis.ability.basic.container.TMSContainerAbility.prewarmResource.1
            @Override // android.taobao.windvane.export.cache.memory.MemoryResWarmupManager.WarmupCallback
            public void onFinish(boolean success, @Nullable String errorMsg) {
                if (success) {
                    return;
                }
                callback.onError(ErrorResult.StandardError.paramsInvalid(errorMsg));
            }
        });
    }

    @Override // com.taobao.android.abilityidl.ability.AbsContainerAbility
    public void reportSubPagePreRenderStatus(@NotNull IAbilityContext context, @NotNull ContainerSubPagePreRenderStatusParams params, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        TMSInstance tMSContainerAbility = getInstance(context, callback);
        if (tMSContainerAbility == null) {
            return;
        }
        if (TMSSolutionType.getType(tMSContainerAbility) != TMSSolutionType.UNIAPP) {
            callback.onError(new ErrorResult("PRERENDER_UNKNOWN_SYSTEM_ERROR", "该 API 仅 UniApp 支持"));
            return;
        }
        IPreRenderPoolExtension iPreRenderPoolExtension = (IPreRenderPoolExtension) tMSContainerAbility.getExtension(IPreRenderPoolExtension.class);
        if (iPreRenderPoolExtension == null) {
            callback.onError(ErrorResult.StandardError.containerExtensionNotFound("仅UniApp支持预渲染"));
            return;
        }
        ITMSPage tMSPage = CommonExtKt.getTMSPage(context);
        if (tMSPage == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound(null));
        } else if (params.status) {
            iPreRenderPoolExtension.subPagePreRenderSuccess(tMSPage);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005d, code lost:
    
        if (r4.equals("unknown") == false) goto L32;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.taobao.android.abilityidl.ability.AbsContainerAbility
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setOrientation(@NotNull IAbilityContext context, @NotNull ContainerSetOrientationParams params, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ITMSPage tMSPage = CommonExtKt.getTMSPage(context);
        Window.Orientation orientation = null;
        if (tMSPage == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound(null));
            return;
        }
        IOrientationPageExtension iOrientationPageExtension = (IOrientationPageExtension) tMSPage.getExtension(IOrientationPageExtension.class);
        if (iOrientationPageExtension == null) {
            callback.onError(ErrorResult.StandardError.containerExtensionNotFound(null));
            return;
        }
        String str = params.orientation;
        if (str != null) {
            switch (str.hashCode()) {
                case -1626174665:
                    if (str.equals("unspecified")) {
                        orientation = Window.Orientation.UNSPECIFIED;
                        iOrientationPageExtension.setOrientation(orientation);
                    }
                    break;
                case -284840886:
                    break;
                case 729267099:
                    if (str.equals("portrait")) {
                        orientation = Window.Orientation.PORTRAIT;
                        iOrientationPageExtension.setOrientation(orientation);
                    }
                    break;
                case 1430647483:
                    if (str.equals("landscape")) {
                        orientation = Window.Orientation.LANDSCAPE;
                        iOrientationPageExtension.setOrientation(orientation);
                    }
                    break;
            }
            return;
        }
        callback.onError(ErrorResult.StandardError.paramsInvalid("orientation参数无法识别"));
    }

    @Override // com.taobao.android.abilityidl.ability.AbsContainerAbility
    public void setTabBarMode(@NotNull IAbilityContext ability, @NotNull ContainerTabBarStyleParams params, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (getInstance(ability, callback) == null) {
            return;
        }
        ITMSPage tMSPage = CommonExtKt.getTMSPage(ability);
        if (tMSPage == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound(null));
            return;
        }
        ITabPageExtension tabPageExtension = PageExtKt.getTabPageExtension(tMSPage);
        if (tabPageExtension == null) {
            callback.onError(ErrorResult.StandardError.forbidden(null));
        } else {
            if (tabPageExtension.setTabBarMode(params.mode)) {
                return;
            }
            callback.onError(ErrorResult.StandardError.containerInstanceNotFound(null));
        }
    }

    @Override // com.taobao.android.abilityidl.ability.AbsContainerAbility
    public void setTabBarItem(@NotNull IAbilityContext ability, @NotNull ContainerSetTabBarModelParams params, @NotNull IAbilityCallback callback) {
        QueryPass queryPass;
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (getInstance(ability, callback) == null) {
            return;
        }
        ITMSPage tMSPage = CommonExtKt.getTMSPage(ability);
        if (tMSPage == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound(null));
            return;
        }
        ITabPageExtension tabPageExtension = PageExtKt.getTabPageExtension(tMSPage);
        if (tabPageExtension == null) {
            callback.onError(ErrorResult.StandardError.forbidden(null));
            return;
        }
        ContainerQueryPass containerQueryPass = params.queryPass;
        if (containerQueryPass == null) {
            queryPass = null;
        } else {
            queryPass = new QueryPass();
            queryPass.setAllow(containerQueryPass.allow);
            queryPass.setIgnore(containerQueryPass.ignore);
        }
        TabBarItem tabBarItem = new TabBarItem();
        tabBarItem.setPageId(params.pageId);
        tabBarItem.setIconNormal(params.iconNormal);
        tabBarItem.setIconSelected(params.iconSelected);
        tabBarItem.setLabel(params.label);
        tabBarItem.setQueryPass(queryPass);
        if (tabPageExtension.replace(params.index, tabBarItem)) {
            return;
        }
        callback.onError(ErrorResult.StandardError.forbidden(null));
    }

    @Override // com.taobao.android.abilityidl.ability.AbsContainerAbility
    public void swizzleTab(@NotNull IAbilityContext ability, @NotNull ContainerSwizzleTabParams params, @NotNull IAbilityCallback callback) {
        ITabPageExtension iTabPageExtension;
        ITabPageExtension tabPageExtension;
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ITMSPage tMSPage = CommonExtKt.getTMSPage(ability);
        if (tMSPage != null) {
            IParentPageExtension iParentPageExtension = (IParentPageExtension) tMSPage.getExtension(IParentPageExtension.class);
            ITMSPage parentPage = iParentPageExtension == null ? null : iParentPageExtension.getParentPage();
            if (parentPage != null && (tabPageExtension = PageExtKt.getTabPageExtension(parentPage)) != null) {
                tabPageExtension.swizzleTab(params.originIndex, params.targetIndex);
                return;
            } else if (parentPage != null && (iTabPageExtension = (ITabPageExtension) parentPage.getExtension(ITabPageExtension.class)) != null) {
                iTabPageExtension.swizzleTab(params.originIndex, params.targetIndex);
                return;
            }
        }
        callback.onError(ErrorResult.StandardError.containerExtensionNotFound("未找到 TabExtension"));
    }

    @Override // com.taobao.android.abilityidl.ability.AbsContainerAbility
    public void interceptTabBarClick(@NotNull IAbilityContext ability, @NotNull final IContainerTabBarClickInterceptEvents params) {
        ITabPageExtension iTabPageExtension;
        ITabPageExtension tabPageExtension;
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(params, "params");
        ITMSPage tMSPage = CommonExtKt.getTMSPage(ability);
        if (tMSPage != null) {
            TabItemClickListener tabItemClickListener = new TabItemClickListener() { // from class: com.taobao.themis.ability.basic.container.TMSContainerAbility$interceptTabBarClick$1$listener$1
            };
            IParentPageExtension iParentPageExtension = (IParentPageExtension) tMSPage.getExtension(IParentPageExtension.class);
            ITMSPage parentPage = iParentPageExtension == null ? null : iParentPageExtension.getParentPage();
            if (parentPage != null && (tabPageExtension = PageExtKt.getTabPageExtension(parentPage)) != null) {
                tabPageExtension.interceptTabBarClick(tabItemClickListener);
                return;
            } else if (parentPage != null && (iTabPageExtension = (ITabPageExtension) parentPage.getExtension(ITabPageExtension.class)) != null) {
                iTabPageExtension.interceptTabBarClick(tabItemClickListener);
                return;
            }
        }
        params.onError(ErrorResult.StandardError.containerExtensionNotFound("未找到 TabExtension"));
    }

    @Override // com.taobao.android.abilityidl.ability.AbsContainerAbility
    public void setTabBarBadge(@NotNull IAbilityContext ability, @NotNull ContainerTabBarBadgeSetParams params, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (getInstance(ability, callback) == null) {
            return;
        }
        ITMSPage tMSPage = CommonExtKt.getTMSPage(ability);
        if (tMSPage == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound(null));
            return;
        }
        ITabPageExtension tabPageExtension = PageExtKt.getTabPageExtension(tMSPage);
        if (tabPageExtension == null) {
            callback.onError(ErrorResult.StandardError.forbidden(null));
        } else if (!Intrinsics.areEqual(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            callback.onError(ErrorResult.StandardError.megaException("this api must be called in the main thread"));
        } else {
            if (tabPageExtension.setTabBarBadge(params.index, params.text)) {
                return;
            }
            callback.onError(ErrorResult.StandardError.containerExtensionNotFound("容器能力未实现"));
        }
    }

    @Override // com.taobao.android.abilityidl.ability.AbsContainerAbility
    public void removeTabBarBadge(@NotNull IAbilityContext ability, @NotNull ContainerTabBarBadgeRemoveParams params, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (getInstance(ability, callback) == null) {
            return;
        }
        ITMSPage tMSPage = CommonExtKt.getTMSPage(ability);
        if (tMSPage == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound(null));
            return;
        }
        ITabPageExtension tabPageExtension = PageExtKt.getTabPageExtension(tMSPage);
        if (tabPageExtension == null) {
            callback.onError(ErrorResult.StandardError.forbidden(null));
        } else if (!Intrinsics.areEqual(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            callback.onError(ErrorResult.StandardError.megaException("this api must be called in the main thread"));
        } else {
            if (tabPageExtension.removeTabBarBadge(params.index)) {
                return;
            }
            callback.onError(ErrorResult.StandardError.containerExtensionNotFound("容器能力未实现"));
        }
    }

    @Override // com.taobao.android.abilityidl.ability.AbsContainerAbility
    public void removeTabItem(@NotNull IAbilityContext ability, @NotNull ContainerRemoveTabItemParams params, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (getInstance(ability, callback) == null) {
            return;
        }
        ITMSPage tMSPage = CommonExtKt.getTMSPage(ability);
        if (tMSPage == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound(null));
            return;
        }
        ITabPageExtension tabPageExtension = PageExtKt.getTabPageExtension(tMSPage);
        if (tabPageExtension == null) {
            callback.onError(ErrorResult.StandardError.forbidden(null));
        } else {
            if (tabPageExtension.removeTabItem(params.index)) {
                return;
            }
            callback.onError(ErrorResult.StandardError.forbidden(null));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b4  */
    @Override // com.taobao.android.abilityidl.ability.AbsContainerAbility
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void registerPage(@NotNull IAbilityContext ability, @NotNull ContainerRegisterPageParams params, @NotNull IAbilityCallback callback) {
        Window.Theme theme;
        Window.Theme theme2;
        String lowerCase;
        Window.Orientation orientation;
        Window.Orientation orientation2;
        Window window;
        JSONObject jSONObject;
        AppManifest manifest;
        AppManifest.Container container;
        List<PageModel> externalRegisteredPages;
        AppManifest manifest2;
        AppManifest.Container container2;
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        TMSInstance tMSContainerAbility = getInstance(ability, callback);
        if (tMSContainerAbility == null) {
            return;
        }
        if (TMSInstanceExtKt.getPageModelFromPages(tMSContainerAbility, params.pageId) != null) {
            callback.onError(ErrorResult.StandardError.paramsInvalid("page id already exists"));
            return;
        }
        if (!UrlPermissionChecker.INSTANCE.checkPermission(params.url).getAllowAccess()) {
            callback.onError(ErrorResult.StandardError.paramsInvalid("url permission denied"));
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        ContainerPageGroupConfig containerPageGroupConfig = params.groupConfig;
        if (containerPageGroupConfig != null) {
            jSONObject2.put("swiperEnable", (Object) containerPageGroupConfig.swiperEnable);
            jSONObject2.put("defaultIndex", (Object) containerPageGroupConfig.defaultIndex);
        }
        ContainerWindowConfig containerWindowConfig = params.window;
        AppManifest.PageFallbackStrategy default_page_strategy = null;
        if (containerWindowConfig == null) {
            window = null;
        } else {
            String str = containerWindowConfig.navBarTheme;
            if (str == null) {
                theme2 = null;
            } else {
                Locale ROOT = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                String lowerCase2 = str.toLowerCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                switch (lowerCase2.hashCode()) {
                    case 3005871:
                        theme = !lowerCase2.equals("auto") ? null : Window.Theme.AUTO;
                        break;
                    case 3075958:
                        theme = !lowerCase2.equals("dark") ? null : Window.Theme.DARK;
                        break;
                    case 93818879:
                        if (!lowerCase2.equals(AtomString.ATOM_EXT_black)) {
                            theme = null;
                            break;
                        }
                        break;
                    case 102970646:
                        theme = !lowerCase2.equals(AtomString.ATOM_EXT_light) ? null : Window.Theme.LIGHT;
                        break;
                    case 113101865:
                        if (!lowerCase2.equals(AtomString.ATOM_EXT_white)) {
                            theme = null;
                            break;
                        }
                        break;
                    default:
                        theme = null;
                        break;
                }
                theme2 = theme;
            }
            String str2 = containerWindowConfig.orientation;
            if (str2 == null) {
                lowerCase = null;
            } else {
                Locale ROOT2 = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT2, "ROOT");
                lowerCase = str2.toLowerCase(ROOT2);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            }
            if (Intrinsics.areEqual(lowerCase, "portrait")) {
                orientation2 = Window.Orientation.PORTRAIT;
            } else if (Intrinsics.areEqual(lowerCase, "landscape")) {
                orientation2 = Window.Orientation.LANDSCAPE;
            } else {
                orientation = null;
                window = new Window(containerWindowConfig.title, containerWindowConfig.titleImage, TMSCommonUtils.parseColor(containerWindowConfig.titleColor), containerWindowConfig.inheritDocumentTitle, TMSCommonUtils.parseColor(containerWindowConfig.navBarBgColor), containerWindowConfig.navBarImmersive, theme2, containerWindowConfig.navBarHide, containerWindowConfig.statusBarHide, TMSCommonUtils.parseColor(containerWindowConfig.pageBgColor), orientation, containerWindowConfig.hideHomeIndicator, null, null, null, null, null, 126976, null);
            }
            orientation = orientation2;
            window = new Window(containerWindowConfig.title, containerWindowConfig.titleImage, TMSCommonUtils.parseColor(containerWindowConfig.titleColor), containerWindowConfig.inheritDocumentTitle, TMSCommonUtils.parseColor(containerWindowConfig.navBarBgColor), containerWindowConfig.navBarImmersive, theme2, containerWindowConfig.navBarHide, containerWindowConfig.statusBarHide, TMSCommonUtils.parseColor(containerWindowConfig.pageBgColor), orientation, containerWindowConfig.hideHomeIndicator, null, null, null, null, null, 126976, null);
        }
        ContainerPageFallbackConfig containerPageFallbackConfig = params.fallbackStrategy;
        if (containerPageFallbackConfig == null) {
            jSONObject = null;
        } else {
            jSONObject = new JSONObject();
            jSONObject.put("minDocumentSize", (Object) containerPageFallbackConfig.minDocumentSize);
            jSONObject.put("requiredElementsDetection", (Object) containerPageFallbackConfig.requiredElementsDetection);
            jSONObject.put("fallbackPage", (Object) containerPageFallbackConfig.fallbackPage);
        }
        String str3 = params.pageId;
        String str4 = params.url;
        String str5 = params.renderer;
        String str6 = params.pageType;
        List<String> list = params.children;
        AppManifest.PageFallbackStrategy.Companion companion = AppManifest.PageFallbackStrategy.Companion;
        TMSMetaInfoWrapper metaInfo = tMSContainerAbility.getMetaInfo();
        if (metaInfo != null && (manifest2 = metaInfo.getManifest()) != null && (container2 = manifest2.getContainer()) != null) {
            default_page_strategy = container2.getFallbackStrategy();
        }
        if (default_page_strategy == null) {
            default_page_strategy = companion.getDEFAULT_PAGE_STRATEGY();
        }
        AppManifest.PageFallbackStrategy pageFallbackStrategyFromJson = companion.fromJson(jSONObject, default_page_strategy);
        TMSMetaInfoWrapper metaInfo2 = tMSContainerAbility.getMetaInfo();
        PageModel pageModel = new PageModel(str3, str4, null, str5, false, window, null, false, str6, list, jSONObject2, pageFallbackStrategyFromJson, (metaInfo2 == null || (manifest = metaInfo2.getManifest()) == null || (container = manifest.getContainer()) == null) ? false : container.getEnableFallback(), 212, null);
        ContainerModel containerModel = tMSContainerAbility.getContainerModel();
        if (containerModel == null || (externalRegisteredPages = containerModel.getExternalRegisteredPages()) == null) {
            return;
        }
        externalRegisteredPages.add(pageModel);
    }

    @Override // com.taobao.android.abilityidl.ability.AbsContainerAbility
    public void addSwiperSwitchListener(@NotNull IAbilityContext ability, @NotNull final IContainerSwiperSwitchEvents params) {
        ISwiperListenerExtension iSwiperListenerExtension;
        List<ISwiperSwitchListener> swiperListeners;
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(params, "params");
        TMSInstance tMSContainerAbility = getInstance(ability, null);
        if (tMSContainerAbility == null || (iSwiperListenerExtension = (ISwiperListenerExtension) tMSContainerAbility.getExtension(ISwiperListenerExtension.class)) == null || (swiperListeners = iSwiperListenerExtension.getSwiperListeners()) == null) {
            return;
        }
        swiperListeners.add(new ISwiperSwitchListener() { // from class: com.taobao.themis.ability.basic.container.TMSContainerAbility$addSwiperSwitchListener$1$1
            @Override // com.taobao.themis.kernel.extension.page.swiper.ISwiperSwitchListener
            public void onSwiperSwitch(int tabIndex, int swiperIndex) {
                ContainerSwiperSwitchDetail containerSwiperSwitchDetail = new ContainerSwiperSwitchDetail();
                containerSwiperSwitchDetail.tabIndex = Integer.valueOf(tabIndex);
                containerSwiperSwitchDetail.swiperIndex = Integer.valueOf(swiperIndex);
                params.onSwitch(containerSwiperSwitchDetail);
            }
        });
    }

    @Override // com.taobao.android.abilityidl.ability.AbsContainerAbility
    public void addTabItem(@NotNull IAbilityContext ability, @NotNull ContainerAddTabBarModelParams params, @NotNull IAbilityCallback callback) {
        QueryPass queryPass;
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (getInstance(ability, callback) == null) {
            return;
        }
        ITMSPage tMSPage = CommonExtKt.getTMSPage(ability);
        if (tMSPage == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound(null));
            return;
        }
        ITabPageExtension tabPageExtension = PageExtKt.getTabPageExtension(tMSPage);
        if (tabPageExtension == null) {
            callback.onError(ErrorResult.StandardError.forbidden(null));
            return;
        }
        TabBarItem tabBarItem = new TabBarItem();
        tabBarItem.setPageId(params.pageId);
        tabBarItem.setIconNormal(params.iconNormal);
        tabBarItem.setIconSelected(params.iconSelected);
        tabBarItem.setLabel(params.label);
        ContainerQueryPass containerQueryPass = params.queryPass;
        if (containerQueryPass == null) {
            queryPass = null;
        } else {
            queryPass = new QueryPass();
            queryPass.setAllow(containerQueryPass.allow);
            queryPass.setIgnore(containerQueryPass.ignore);
        }
        tabBarItem.setQueryPass(queryPass);
        if (tabPageExtension.addTabItem(params.index, tabBarItem)) {
            return;
        }
        callback.onError(ErrorResult.StandardError.forbidden(null));
    }

    @Override // com.taobao.android.abilityidl.ability.AbsContainerAbility
    public void removeSwiperSwitchListener(@NotNull IAbilityContext ability, @NotNull IAbilityCallback callback) {
        List<ISwiperSwitchListener> swiperListeners;
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(callback, "callback");
        TMSInstance tMSContainerAbility = getInstance(ability, callback);
        if (tMSContainerAbility == null) {
            return;
        }
        ISwiperListenerExtension iSwiperListenerExtension = (ISwiperListenerExtension) tMSContainerAbility.getExtension(ISwiperListenerExtension.class);
        if (iSwiperListenerExtension != null && (swiperListeners = iSwiperListenerExtension.getSwiperListeners()) != null) {
            swiperListeners.clear();
        } else {
            callback.onError(ErrorResult.StandardError.containerExtensionNotFound("容器能力未实现"));
        }
    }

    @Override // com.taobao.android.abilityidl.ability.AbsContainerAbility
    public void slideTo(@NotNull IAbilityContext ability, @NotNull ContainerSlideToParams params, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (getInstance(ability, callback) == null) {
            return;
        }
        ITMSPage pageByTabIndex = CommonExtKt.getPageByTabIndex(ability, params.tabIndex);
        if (pageByTabIndex == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound("tab 页面没找到"));
            return;
        }
        ISwiperPageExtension iSwiperPageExtension = (ISwiperPageExtension) pageByTabIndex.getExtension(ISwiperPageExtension.class);
        if (iSwiperPageExtension == null) {
            callback.onError(ErrorResult.StandardError.containerExtensionNotFound("swiper 页面没找到"));
        } else {
            if (iSwiperPageExtension.slideTo(params.swiperIndex)) {
                return;
            }
            callback.onError(ErrorResult.StandardError.paramsInvalid("slide to swiper failed"));
        }
    }

    @Override // com.taobao.android.abilityidl.ability.AbsContainerAbility
    public void showSwiperHeader(@NotNull IAbilityContext ability, @NotNull ContainerShowSwiperHeaderParams params, @NotNull IAbilityCallback callback) {
        IParentPageExtension iParentPageExtension;
        ITMSPage parentPage;
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (getInstance(ability, callback) == null) {
            return;
        }
        ITMSPage tMSPage = CommonExtKt.getTMSPage(ability);
        ISwiperPageExtension iSwiperPageExtension = null;
        if (tMSPage != null && (iParentPageExtension = (IParentPageExtension) tMSPage.getExtension(IParentPageExtension.class)) != null && (parentPage = iParentPageExtension.getParentPage()) != null) {
            iSwiperPageExtension = (ISwiperPageExtension) parentPage.getExtension(ISwiperPageExtension.class);
        }
        if (iSwiperPageExtension == null) {
            callback.onError(ErrorResult.StandardError.containerExtensionNotFound("swiperExtension not found"));
        } else {
            if (iSwiperPageExtension.showSwiperHeader(params.headerPageId, params.height)) {
                return;
            }
            callback.onError(ErrorResult.StandardError.paramsInvalid("show swiper header failed"));
        }
    }

    @Override // com.taobao.android.abilityidl.ability.AbsContainerAbility
    public void setSwiperEnable(@NotNull IAbilityContext ability, @NotNull ContainerSetSwiperEnableParams params, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (getInstance(ability, callback) == null) {
            return;
        }
        ITMSPage pageByTabIndex = CommonExtKt.getPageByTabIndex(ability, params.tabIndex);
        if (pageByTabIndex == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound("tab 页面没找到"));
            return;
        }
        ISwiperPageExtension iSwiperPageExtension = (ISwiperPageExtension) pageByTabIndex.getExtension(ISwiperPageExtension.class);
        if (iSwiperPageExtension == null) {
            callback.onError(ErrorResult.StandardError.containerExtensionNotFound("swiper 页面没找到"));
        } else {
            iSwiperPageExtension.setSwiperEnable(params.enable);
        }
    }

    @Override // com.taobao.android.abilityidl.ability.AbsContainerAbility
    public void addSwiperItem(@NotNull IAbilityContext ability, @NotNull ContainerAddSwiperItemParams params, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (getInstance(ability, callback) == null) {
            return;
        }
        ITMSPage pageByTabIndex = CommonExtKt.getPageByTabIndex(ability, params.tabIndex);
        if (pageByTabIndex == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound("tab 页面没找到"));
            return;
        }
        ISwiperPageExtension iSwiperPageExtension = (ISwiperPageExtension) pageByTabIndex.getExtension(ISwiperPageExtension.class);
        if (iSwiperPageExtension == null) {
            callback.onError(ErrorResult.StandardError.containerExtensionNotFound("swiper 页面没找到"));
        } else {
            if (iSwiperPageExtension.addSwiperItem(params.index, params.pageId)) {
                return;
            }
            callback.onError(ErrorResult.StandardError.paramsInvalid("add swiper item failed"));
        }
    }

    @Override // com.taobao.android.abilityidl.ability.AbsContainerAbility
    public void removeSwiperItem(@NotNull IAbilityContext ability, @NotNull ContainerRemoveSwiperItemParams params, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (getInstance(ability, callback) == null) {
            return;
        }
        ITMSPage pageByTabIndex = CommonExtKt.getPageByTabIndex(ability, params.tabIndex);
        if (pageByTabIndex == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound("tab 页面没找到"));
            return;
        }
        ISwiperPageExtension iSwiperPageExtension = (ISwiperPageExtension) pageByTabIndex.getExtension(ISwiperPageExtension.class);
        if (iSwiperPageExtension == null) {
            callback.onError(ErrorResult.StandardError.containerExtensionNotFound("swiper 页面没找到"));
        } else {
            if (iSwiperPageExtension.removeSwiperItem(params.index)) {
                return;
            }
            callback.onError(ErrorResult.StandardError.paramsInvalid("remove swiper item failed"));
        }
    }

    @Override // com.taobao.android.abilityidl.ability.AbsContainerAbility
    public void setPageBgColor(@NotNull IAbilityContext context, @NotNull ContainerColor params, @NotNull IAbilityCallback callback) {
        IPageContainer iPageContainer;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (getInstance(context, callback) == null) {
            return;
        }
        ITMSPage tMSPage = CommonExtKt.getTMSPage(context);
        if (tMSPage == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound("容器页面未找到"));
            return;
        }
        String str = params.color;
        PageContext pageContext = tMSPage.getPageContext();
        if (pageContext == null || (iPageContainer = pageContext.get$tabItemPageContainer()) == null) {
            return;
        }
        iPageContainer.setBgColor(str);
    }

    @Override // com.taobao.android.abilityidl.ability.AbsContainerAbility
    public void showErrorPage(@NotNull IAbilityContext context, @NotNull IAbilityCallback callback) {
        IPageContainer iPageContainer;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        TMSInstance tMSContainerAbility = getInstance(context, callback);
        if (tMSContainerAbility == null) {
            return;
        }
        if (TMSConfigUtils.enableShowError()) {
            ITMSPage tMSPage = CommonExtKt.getTMSPage(context);
            if (tMSPage == null) {
                callback.onError(ErrorResult.StandardError.containerPageNotFound("容器页面未找到"));
                return;
            }
            PageContext pageContext = tMSPage.getPageContext();
            if (pageContext == null || (iPageContainer = pageContext.get$tabItemPageContainer()) == null) {
                return;
            }
            iPageContainer.showErrorView(new TMSError("TMS_ERR_CUSTOM", Intrinsics.stringPlus(tMSContainerAbility.getAppId(), ", show Error"), "对不起，加载失败，请尝试重新打开当前页面"));
            return;
        }
        tMSContainerAbility.showErrorView(new TMSError("TMS_ERR_CUSTOM", Intrinsics.stringPlus(tMSContainerAbility.getAppId(), ", show Error"), "对不起，加载失败，请尝试重新打开当前页面"));
    }

    @Override // com.taobao.android.abilityidl.ability.AbsContainerAbility
    public void interceptPageClose(@NotNull IAbilityContext context, @NotNull ContainerPageCloseParams params, @NotNull IContainerPageCloseEvents callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ITMSPage tMSPage = CommonExtKt.getTMSPage(context);
        TMSBackPressedType tMSBackPressedType = null;
        if (tMSPage == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound(null));
            return;
        }
        if (TMSConfigUtils.enableInterceptorPageClosePermissionControl()) {
            if (tMSPage.getInstance().getSolutionType() == TMSSolutionType.UNIAPP) {
                String uniAppId = tMSPage.getInstance().getUniAppId();
                Intrinsics.checkNotNullExpressionValue(uniAppId, "page.getInstance().uniAppId");
                if (!TMSConfigUtils.pageCloseInterceptorWhiteListWithUniApp(uniAppId)) {
                    callback.onError(ErrorResult.StandardError.forbidden("无权调用回退拦截"));
                    return;
                }
            } else if (!TMSConfigUtils.pageCloseInterceptorWhiteListWithSinglePage(tMSPage.getPageUrl())) {
                callback.onError(ErrorResult.StandardError.forbidden("无权调用回退拦截"));
                return;
            }
        }
        if (tMSPage.getExtension(IPageClosePageExtension.class) == null) {
            callback.onError(ErrorResult.StandardError.containerExtensionNotFound("不支持回退拦截"));
            return;
        }
        IAPIPageCloseInterceptor iAPIPageCloseInterceptor = (IAPIPageCloseInterceptor) tMSPage.getExtension(IAPIPageCloseInterceptor.class);
        if (iAPIPageCloseInterceptor == null) {
            callback.onError(ErrorResult.StandardError.containerExtensionNotFound("不支持回退拦截"));
            return;
        }
        String str = params.type;
        if (Intrinsics.areEqual(str, "NAVBAR_BACK_BUTTON")) {
            tMSBackPressedType = TMSBackPressedType.TITLE_BAR_BACK_ACTION;
        } else if (Intrinsics.areEqual(str, "GESTURE")) {
            tMSBackPressedType = TMSBackPressedType.ON_KEY_DOWN;
        }
        iAPIPageCloseInterceptor.addPageCloseListener(tMSBackPressedType, callback);
    }

    @Override // com.taobao.android.abilityidl.ability.AbsContainerAbility
    public void disableInterceptPageClose(@NotNull IAbilityContext context, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ITMSPage tMSPage = CommonExtKt.getTMSPage(context);
        if (tMSPage == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound(null));
            return;
        }
        if (tMSPage.getExtension(IPageClosePageExtension.class) == null) {
            callback.onError(ErrorResult.StandardError.containerExtensionNotFound("不支持回退拦截"));
            return;
        }
        IAPIPageCloseInterceptor iAPIPageCloseInterceptor = (IAPIPageCloseInterceptor) tMSPage.getExtension(IAPIPageCloseInterceptor.class);
        if (iAPIPageCloseInterceptor == null) {
            callback.onError(ErrorResult.StandardError.containerExtensionNotFound("不支持回退拦截"));
        } else {
            iAPIPageCloseInterceptor.disablePageCloseListener();
        }
    }

    @Override // com.taobao.android.abilityidl.ability.AbsContainerAbility
    public void requestContainerPosition(@NotNull IAbilityContext context, @NotNull IContainerPositionEvents callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ITMSPage tMSPage = CommonExtKt.getTMSPage(context);
        if (tMSPage == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound("容器页面未找到"));
            return;
        }
        int[] iArr = new int[2];
        View view = tMSPage.getView();
        if (view != null) {
            view.getLocationOnScreen(iArr);
        }
        ContainerPosition containerPosition = new ContainerPosition();
        containerPosition.f71186x = Integer.valueOf(TMSScreenUtils.px2dip(tMSPage.getInstance().getActivity(), iArr[0]));
        containerPosition.f71187y = Integer.valueOf(TMSScreenUtils.px2dip(tMSPage.getInstance().getActivity(), iArr[1]));
        callback.onResult(containerPosition);
    }
}
