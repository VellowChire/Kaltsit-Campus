package com.didi.drouter.loader.host;

import com.didi.drouter.proxy.com_tmall_campus_and_main_MainTabConfigService;
import com.didi.drouter.proxy.com_tmall_campus_and_share_ShareProvider;
import com.didi.drouter.proxy.com_tmall_campus_bizwebview_plugin_NavigatorService;
import com.didi.drouter.proxy.com_tmall_campus_community_CommunityService;
import com.didi.drouter.proxy.com_tmall_campus_community_post_PublishService;
import com.didi.drouter.proxy.com_tmall_campus_flower_FlowerService;
import com.didi.drouter.proxy.com_tmall_campus_launcher_LauncherService;
import com.didi.drouter.proxy.com_tmall_campus_launcher_provider_ConfigProvider;
import com.didi.drouter.proxy.com_tmall_campus_map_LocationService;
import com.didi.drouter.proxy.com_tmall_campus_messager_MessagerService;
import com.didi.drouter.proxy.com_tmall_campus_photoselector_PhotoPreviewService;
import com.didi.drouter.proxy.com_tmall_campus_user_UserCenterService;
import com.didi.drouter.store.MetaLoader;
import com.didi.drouter.store.RouterMeta;
import com.tmall.campus.and.main.MainTabConfigService;
import com.tmall.campus.and.share.ShareProvider;
import com.tmall.campus.bizwebview.plugin.NavigatorService;
import com.tmall.campus.community.CommunityService;
import com.tmall.campus.community.post.IPublisher;
import com.tmall.campus.community.post.PublishService;
import com.tmall.campus.flower.FlowerService;
import com.tmall.campus.launcher.LauncherService;
import com.tmall.campus.launcher.provider.ConfigProvider;
import com.tmall.campus.map.LocationService;
import com.tmall.campus.map.service.ILocationService;
import com.tmall.campus.messager.MessagerService;
import com.tmall.campus.p1481ad.ILauncher;
import com.tmall.campus.p1499ui.widget.community.ICommunityProvider;
import com.tmall.campus.p1499ui.widget.dialog.IMessageProvider;
import com.tmall.campus.p1499ui.widget.dialog.ISendFlowerProvider;
import com.tmall.campus.photoselector.PhotoPreviewService;
import com.tmall.campus.route.IConfigProvider;
import com.tmall.campus.route.IMainTabConfig;
import com.tmall.campus.route.INavigator;
import com.tmall.campus.route.IPhotoPreview;
import com.tmall.campus.route.IUserCenter;
import com.tmall.campus.route.share.ICipherShare;
import com.tmall.campus.user.UserCenterService;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class ServiceLoader extends MetaLoader {
    @Override // com.didi.drouter.store.MetaLoader
    public void load(Map map) {
        put(ILauncher.class, RouterMeta.build(RouterMeta.SERVICE).assembleService(LauncherService.class, new com_tmall_campus_launcher_LauncherService(), "", null, 0, 0), (Map<Class<?>, Set<RouterMeta>>) map);
        put(IPublisher.class, RouterMeta.build(RouterMeta.SERVICE).assembleService(PublishService.class, new com_tmall_campus_community_post_PublishService(), "", null, 0, 0), (Map<Class<?>, Set<RouterMeta>>) map);
        put(ILocationService.class, RouterMeta.build(RouterMeta.SERVICE).assembleService(LocationService.class, new com_tmall_campus_map_LocationService(), "", null, 0, 0), (Map<Class<?>, Set<RouterMeta>>) map);
        put(IConfigProvider.class, RouterMeta.build(RouterMeta.SERVICE).assembleService(ConfigProvider.class, new com_tmall_campus_launcher_provider_ConfigProvider(), "", null, 0, 0), (Map<Class<?>, Set<RouterMeta>>) map);
        put(IMainTabConfig.class, RouterMeta.build(RouterMeta.SERVICE).assembleService(MainTabConfigService.class, new com_tmall_campus_and_main_MainTabConfigService(), "", null, 0, 0), (Map<Class<?>, Set<RouterMeta>>) map);
        put(INavigator.class, RouterMeta.build(RouterMeta.SERVICE).assembleService(NavigatorService.class, new com_tmall_campus_bizwebview_plugin_NavigatorService(), "", null, 0, 0), (Map<Class<?>, Set<RouterMeta>>) map);
        put(IPhotoPreview.class, RouterMeta.build(RouterMeta.SERVICE).assembleService(PhotoPreviewService.class, new com_tmall_campus_photoselector_PhotoPreviewService(), "", null, 0, 0), (Map<Class<?>, Set<RouterMeta>>) map);
        put(IUserCenter.class, RouterMeta.build(RouterMeta.SERVICE).assembleService(UserCenterService.class, new com_tmall_campus_user_UserCenterService(), "", null, 0, 0), (Map<Class<?>, Set<RouterMeta>>) map);
        put(ICipherShare.class, RouterMeta.build(RouterMeta.SERVICE).assembleService(ShareProvider.class, new com_tmall_campus_and_share_ShareProvider(), "", null, 0, 0), (Map<Class<?>, Set<RouterMeta>>) map);
        put(ICommunityProvider.class, RouterMeta.build(RouterMeta.SERVICE).assembleService(CommunityService.class, new com_tmall_campus_community_CommunityService(), "", null, 0, 0), (Map<Class<?>, Set<RouterMeta>>) map);
        put(IMessageProvider.class, RouterMeta.build(RouterMeta.SERVICE).assembleService(MessagerService.class, new com_tmall_campus_messager_MessagerService(), "", null, 0, 0), (Map<Class<?>, Set<RouterMeta>>) map);
        put(ISendFlowerProvider.class, RouterMeta.build(RouterMeta.SERVICE).assembleService(FlowerService.class, new com_tmall_campus_flower_FlowerService(), "", null, 0, 0), (Map<Class<?>, Set<RouterMeta>>) map);
    }
}
