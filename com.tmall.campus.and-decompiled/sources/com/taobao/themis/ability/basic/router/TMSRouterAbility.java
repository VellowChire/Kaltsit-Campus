package com.taobao.themis.ability.basic.router;

import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.Result;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilityidl.ability.AbsRouterAbility;
import com.taobao.android.abilityidl.ability.RouterPushPageParams;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import com.taobao.android.abilitykit.ability.pop.render.IAKPopRender;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.themis.kernel.TMSContainerType;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.container.PageModel;
import com.taobao.themis.kernel.container.Window;
import com.taobao.themis.kernel.extension.instance.IPreRenderPoolExtension;
import com.taobao.themis.kernel.extension.page.ICloseAppPageExtension;
import com.taobao.themis.kernel.extension.page.IMainDocumentExtension;
import com.taobao.themis.kernel.metaInfo.TMSMetaInfoWrapper;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.page.ITMSPageFactory;
import com.taobao.themis.kernel.page.ITMSPageManager;
import com.taobao.themis.kernel.solution.TMSSolutionType;
import com.taobao.themis.kernel.utils.CommonExtKt;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import com.taobao.themis.kernel.utils.TMSInstanceExtKt;
import com.taobao.themis.kernel.utils.TMSUniAppUtils;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TMSRouterAbility.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\"\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\bH\u0002J*\u0010\u000f\u001a\u001c\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0011\u0012\u0004\u0012\u00020\u00140\u00102\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J \u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\bH\u0016J \u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\bH\u0016J \u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\u001a"}, m86443d2 = {"Lcom/taobao/themis/ability/basic/router/TMSRouterAbility;", "Lcom/taobao/android/abilityidl/ability/AbsRouterAbility;", "()V", "closeApp", "", AtomString.ATOM_EXT_context, "Lcom/alibaba/ability/env/IAbilityContext;", "callback", "Lcom/taobao/android/abilityidl/callback/IAbilityCallback;", "generatePage", "Lcom/taobao/themis/kernel/page/ITMSPage;", MUSConfig.INSTANCE, "Lcom/taobao/themis/kernel/TMSInstance;", "params", "Lcom/taobao/android/abilityidl/ability/RouterPushPageParams;", "getPageProps", "Lcom/alibaba/ability/result/Result;", "", "", "", "Lcom/alibaba/ability/result/ErrorResult;", "popPage", "popToRoot", "pushPage", "replacePage", "resetToPage", "themis_ability_basic_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
public final class TMSRouterAbility extends AbsRouterAbility {

    /* JADX INFO: compiled from: TMSRouterAbility.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 6, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TMSSolutionType.values().length];
            iArr[TMSSolutionType.UNIAPP.ordinal()] = 1;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.taobao.android.abilityidl.ability.AbsRouterAbility
    public void closeApp(@NotNull IAbilityContext context, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ITMSPage tMSPage = CommonExtKt.getTMSPage(context);
        if (tMSPage == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound("容器页面未找到"));
            return;
        }
        if (CommonExtKt.getTMSInstance(context) == null) {
            callback.onError(ErrorResult.StandardError.containerInstanceNotFound("容器实例未找到"));
            return;
        }
        ICloseAppPageExtension iCloseAppPageExtension = (ICloseAppPageExtension) tMSPage.getExtension(ICloseAppPageExtension.class);
        if (iCloseAppPageExtension == null) {
            callback.onError(ErrorResult.StandardError.containerExtensionNotFound("容器能力未实现"));
        } else {
            iCloseAppPageExtension.closeApp();
        }
    }

    @Override // com.taobao.android.abilityidl.ability.AbsRouterAbility
    public void replacePage(@NotNull IAbilityContext context, @NotNull RouterPushPageParams params, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        TMSInstance tMSInstance = CommonExtKt.getTMSInstance(context);
        if (tMSInstance == null) {
            callback.onError(ErrorResult.StandardError.containerInstanceNotFound("容器实例未找到"));
            return;
        }
        if (tMSInstance.getContainerType() == TMSContainerType.EMBEDDED) {
            callback.onError(ErrorResult.StandardError.containerExtensionNotFound("容器能力未实现"));
            return;
        }
        ITMSPage iTMSPageGeneratePage = generatePage(tMSInstance, params, callback);
        if (iTMSPageGeneratePage == null) {
            return;
        }
        tMSInstance.getPageManager().replace(iTMSPageGeneratePage);
    }

    @Override // com.taobao.android.abilityidl.ability.AbsRouterAbility
    public void resetToPage(@NotNull IAbilityContext context, @NotNull RouterPushPageParams params, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        TMSInstance tMSInstance = CommonExtKt.getTMSInstance(context);
        if (tMSInstance == null) {
            callback.onError(ErrorResult.StandardError.containerInstanceNotFound("容器实例未找到"));
            return;
        }
        if (tMSInstance.getContainerType() == TMSContainerType.EMBEDDED) {
            callback.onError(ErrorResult.StandardError.containerExtensionNotFound("容器能力未实现"));
            return;
        }
        ITMSPage iTMSPageGeneratePage = generatePage(tMSInstance, params, callback);
        if (iTMSPageGeneratePage == null) {
            return;
        }
        tMSInstance.getPageManager().resetTo(iTMSPageGeneratePage);
    }

    @Override // com.taobao.android.abilityidl.ability.AbsRouterAbility
    @NotNull
    public Result<Map<String, Object>, ErrorResult> getPageProps(@NotNull IAbilityContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ITMSPage tMSPage = CommonExtKt.getTMSPage(context);
        if (tMSPage == null) {
            return new Result<>(null, ErrorResult.StandardError.containerPageNotFound("容器页面未找到"));
        }
        Map<String, Object> pageProps = tMSPage.getPageParams().getPageProps();
        if (pageProps == null) {
            pageProps = new LinkedHashMap<>();
        }
        return new Result<>(pageProps);
    }

    @Override // com.taobao.android.abilityidl.ability.AbsRouterAbility
    public void popPage(@NotNull IAbilityContext context, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        TMSInstance tMSInstance = CommonExtKt.getTMSInstance(context);
        if (tMSInstance == null) {
            callback.onError(ErrorResult.StandardError.containerInstanceNotFound("容器实例未找到"));
            return;
        }
        if (tMSInstance.getContainerType() == TMSContainerType.EMBEDDED) {
            callback.onError(ErrorResult.StandardError.containerExtensionNotFound("容器能力未实现"));
        } else {
            if (TMSConfigUtils.enablePopPageExitContainer()) {
                tMSInstance.getPageManager().popPage(true);
                return;
            }
            ITMSPageManager pageManager = tMSInstance.getPageManager();
            Intrinsics.checkNotNullExpressionValue(pageManager, "instance.pageManager");
            ITMSPageManager.DefaultImpls.popPage$default(pageManager, false, 1, null);
        }
    }

    @Override // com.taobao.android.abilityidl.ability.AbsRouterAbility
    public void popToRoot(@NotNull IAbilityContext context, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        TMSInstance tMSInstance = CommonExtKt.getTMSInstance(context);
        if (tMSInstance == null) {
            callback.onError(ErrorResult.StandardError.containerInstanceNotFound("容器实例未找到"));
        } else if (tMSInstance.getContainerType() == TMSContainerType.EMBEDDED) {
            callback.onError(ErrorResult.StandardError.containerExtensionNotFound("容器能力未实现"));
        } else {
            tMSInstance.getPageManager().popTo(0);
        }
    }

    @Override // com.taobao.android.abilityidl.ability.AbsRouterAbility
    public void pushPage(@NotNull IAbilityContext context, @NotNull RouterPushPageParams params, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        TMSInstance tMSInstance = CommonExtKt.getTMSInstance(context);
        if (tMSInstance == null) {
            callback.onError(ErrorResult.StandardError.containerInstanceNotFound("容器实例未找到"));
            return;
        }
        if (tMSInstance.getContainerType() == TMSContainerType.EMBEDDED) {
            callback.onError(ErrorResult.StandardError.containerExtensionNotFound("容器能力未实现"));
            return;
        }
        ITMSPage iTMSPageGeneratePage = generatePage(tMSInstance, params, callback);
        if (iTMSPageGeneratePage == null) {
            return;
        }
        tMSInstance.getPageManager().pushPage(iTMSPageGeneratePage);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ITMSPage generatePage(TMSInstance instance, RouterPushPageParams params, IAbilityCallback callback) {
        ITMSPage iTMSPageCreatePageByUrl;
        String pageRendererFromQuery;
        String str;
        String str2;
        TMSSolutionType solutionType = instance.getSolutionType();
        String str3 = "h5";
        if (solutionType != null && WhenMappings.$EnumSwitchMapping$0[solutionType.ordinal()] == 1) {
            String str4 = params.pageID;
            String str5 = params.url;
            Map<String, ? extends Object> map = params.windowInfo;
            Window windowBuildFromJson = map == null ? null : new Window.Builder().buildFromJson(new JSONObject(map), TMSMetaInfoWrapper.Type.Manifest);
            if (str4 != null) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str4, new String[]{"?"}, false, 0, 6, (Object) null);
                if (listSplit$default.size() == 2) {
                    str = (String) listSplit$default.get(0);
                    str2 = (String) listSplit$default.get(1);
                } else {
                    str = str4;
                    str2 = null;
                }
                PageModel pageModelFromPages = TMSInstanceExtKt.getPageModelFromPages(instance, str);
                String url = pageModelFromPages == null ? null : pageModelFromPages.getUrl();
                if (url == null) {
                    callback.onError(ErrorResult.StandardError.containerPageNotFound("容器页面未找到"));
                    return null;
                }
                String strCompleteQueries$default = TMSUniAppUtils.completeQueries$default(url, str2, null, null, 12, null);
                if (strCompleteQueries$default == null) {
                    callback.onError(ErrorResult.StandardError.containerPageNotFound("容器页面未找到"));
                    return null;
                }
                IPreRenderPoolExtension iPreRenderPoolExtension = (IPreRenderPoolExtension) instance.getExtension(IPreRenderPoolExtension.class);
                if (iPreRenderPoolExtension == null || (iTMSPageCreatePageByUrl = iPreRenderPoolExtension.getAndRemovePreRenderSubPage(strCompleteQueries$default)) == null) {
                    iTMSPageCreatePageByUrl = null;
                } else {
                    iTMSPageCreatePageByUrl.getPageParams().getPageModel().setWindow(TMSInstanceExtKt.getTargetPageWindow(instance, str4, windowBuildFromJson));
                }
                if (iTMSPageCreatePageByUrl == null) {
                    iTMSPageCreatePageByUrl = instance.getPageFactory().createPageById(str, windowBuildFromJson, strCompleteQueries$default, null);
                }
            } else if (str5 != null) {
                String str6 = params.type;
                if (str6 != null) {
                    int iHashCode = str6.hashCode();
                    pageRendererFromQuery = "web";
                    if (iHashCode != 3277) {
                        if (iHashCode != 117588) {
                            pageRendererFromQuery = "weex";
                            if (iHashCode == 3645441 ? !str6.equals("weex") : !(iHashCode == 113008721 && str6.equals(IAKPopRender.RenderType.WEEX2))) {
                                pageRendererFromQuery = null;
                            }
                        } else if (!str6.equals("web")) {
                        }
                    } else if (!str6.equals("h5")) {
                    }
                } else {
                    pageRendererFromQuery = TMSUniAppUtils.INSTANCE.getPageRendererFromQuery(str5);
                }
                if (pageRendererFromQuery == null) {
                    callback.onError(ErrorResult.StandardError.paramsInvalid("render type类型不合法"));
                    return null;
                }
                iTMSPageCreatePageByUrl = instance.getPageFactory().createPageByUrl(str5, windowBuildFromJson, null, pageRendererFromQuery);
            } else {
                iTMSPageCreatePageByUrl = null;
            }
            if (iTMSPageCreatePageByUrl == null) {
                callback.onError(ErrorResult.StandardError.containerPageNotFound("容器页面未找到"));
                return null;
            }
            iTMSPageCreatePageByUrl.getPageParams().getExtraParams().put("pageProps", params.props);
            IMainDocumentExtension iMainDocumentExtension = (IMainDocumentExtension) iTMSPageCreatePageByUrl.getExtension(IMainDocumentExtension.class);
            if (iMainDocumentExtension != null) {
                IMainDocumentExtension.DefaultImpls.request$default(iMainDocumentExtension, null, null, null, null, null, null, 63, null);
            }
            return iTMSPageCreatePageByUrl;
        }
        String str7 = params.url;
        String str8 = params.type;
        if (str7 == null) {
            callback.onError(ErrorResult.StandardError.paramsInvalid("url不能为空"));
            return null;
        }
        if (str8 != null && str8.length() != 0) {
            str3 = str8;
        }
        Map<String, ? extends Object> map2 = params.windowInfo;
        Window windowBuildFromJson2 = map2 != null ? new Window.Builder().buildFromJson(new JSONObject(map2), TMSMetaInfoWrapper.Type.AppInfo) : null;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("mixRenderType", str3);
        ITMSPageFactory pageFactory = instance.getPageFactory();
        Intrinsics.checkNotNullExpressionValue(pageFactory, "instance.pageFactory");
        ITMSPage iTMSPageCreatePageByUrl$default = ITMSPageFactory.DefaultImpls.createPageByUrl$default(pageFactory, str7, windowBuildFromJson2, jSONObject, null, 8, null);
        iTMSPageCreatePageByUrl$default.getPageParams().getExtraParams().put("pageProps", params.props);
        return iTMSPageCreatePageByUrl$default;
    }
}
