package com.didi.drouter.loader.host;

import com.didi.drouter.store.MetaLoader;
import com.didi.drouter.store.RouterMeta;
import com.tmall.campus.assistant.session.interceptor.AISessionInterceptor;
import com.tmall.campus.community.post.LocalStudentAuthInterceptor;
import com.tmall.campus.messager.ChatDetailsInterceptor;
import com.tmall.campus.user.intercepter.LocalLoginInterceptor;
import com.tmall.campus.user.intercepter.LocalTBBindInterceptor;
import com.tmall.campus.user.intercepter.TBTrustLoginInterceptor;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class RouterLoader extends MetaLoader {
    @Override // com.didi.drouter.store.MetaLoader
    public void load(Map map) {
        map.put("@@$$/ai/assistant/history", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/ai/assistant/history", "com.tmall.campus.assistant.session.history.HistoryActivity", null, null, null, 0, 0, false));
        map.put("@@$$/ai/bookkeeping", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/ai/bookkeeping", "com.tmall.campus.bill.home.BillHomeActivity", null, new Class[]{LocalLoginInterceptor.class}, null, 0, 0, false));
        map.put("@@$$/aiPortrait/detail", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/aiPortrait/detail", "com.tmall.campus.community.portrait.ui.AIRealDetailActivity", null, null, null, 0, 0, false));
        map.put("@@$$/aiPortrait/list", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/aiPortrait/list", "com.tmall.campus.community.portrait.ui.AIPhotoListActivity", null, null, null, 0, 0, false));
        map.put("@@$$/aiassistant/chat", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/aiassistant/chat", "com.tmall.campus.assistant.chat.AIChatActivity", null, new Class[]{LocalLoginInterceptor.class, AISessionInterceptor.class}, null, 0, 0, false));
        map.put("@@$$/ainote/detail", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/ainote/detail", "com.tmall.campus.ainote.detail.NoteDetailActivity", null, null, null, 0, 0, false));
        map.put("@@$$/ainote/list", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/ainote/list", "com.tmall.campus.ainote.AINoteListActivity", null, null, null, 0, 0, false));
        map.put("@@$$/ainote/mindmap", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/ainote/mindmap", "com.tmall.campus.ainote.detail.MindMapFullActivity", null, null, null, 0, 0, false));
        map.put("@@$$/ainote/recording", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/ainote/recording", "com.tmall.campus.ainote.audio.AudioTransActivity", null, null, null, 0, 0, false));
        map.put("@@$$/base/EmbedWebViewActivity", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/base/EmbedWebViewActivity", "com.tmall.campus.webview.base.EmbedWebViewActivity", null, null, null, 0, 0, false));
        map.put("@@$$/base/cashier", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/base/cashier", "com.tmall.campus.cashier.CashierActivity", null, new Class[]{TBTrustLoginInterceptor.class}, null, 0, 0, false));
        map.put("@@$$/cashier/success", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/cashier/success", "com.tmall.campus.cashier.PaySuccessActivity", null, null, null, 0, 0, false));
        map.put("@@$$/chat/customerServiceDetails", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/chat/customerServiceDetails", "com.tmall.campus.messager.service.CustomerServiceChatActivity", null, new Class[]{ChatDetailsInterceptor.class}, null, 0, 0, false));
        map.put("@@$$/chat/customerServiceList", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/chat/customerServiceList", "com.tmall.campus.messager.service.CustomerServiceSessionActivity", null, null, null, 0, 0, false));
        map.put("@@$$/chat/details", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/chat/details", "com.tmall.campus.messager.chat.NormalChatActivity", null, new Class[]{ChatDetailsInterceptor.class}, null, 0, 0, false));
        map.put("@@$$/chat/list", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/chat/list", "com.tmall.campus.messager.session.SessionActivity", null, null, null, 0, 0, false));
        map.put("@@$$/chat/system", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/chat/system", "com.tmall.campus.messager.system.SystemMessageActivity", null, null, null, 0, 0, false));
        map.put("@@$$/community/followFans", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/community/followFans", "com.tmall.campus.community.community.ui.FollowFansActivity", null, null, null, 0, 0, false));
        map.put("@@$$/community/hotTopic", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/community/hotTopic", "com.tmall.campus.community.topic.hot.HotTopicActivity", null, null, null, 0, 0, false));
        map.put("@@$$/community/message", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/community/message", "com.tmall.campus.community.message.InteractiveActivity", null, new Class[]{ChatDetailsInterceptor.class}, null, 0, 0, false));
        map.put("@@$$/course/home", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/course/home", "com.tmall.campus.course.CourseHomeActivity", null, null, null, 0, 0, false));
        map.put("@@$$/course/preview", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/course/preview", "com.tmall.campus.course.preview.CoursePreviewActivity", null, null, null, 0, 0, false));
        map.put("@@$$/course/timeTable", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/course/timeTable", "com.tmall.campus.course.timetable.TimeTableActivity", null, null, null, 0, 0, false));
        map.put("@@$$/course/timeTableSetting", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/course/timeTableSetting", "com.tmall.campus.course.timetable.TimeTableSettingActivity", null, null, null, 0, 0, false));
        map.put("@@$$/dx", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/dx", "com.tmall.campus.dx.base.SingleDxActivity", null, null, null, 0, 0, false));
        map.put("@@$$/dx/dxPreview", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/dx/dxPreview", "com.tmall.campus.dx.base.DxPreviewActivity", null, null, null, 0, 0, false));
        map.put("@@$$/eleme/auth", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/eleme/auth", "com.tmall.campus.user.ui.ElemeAuthActivity", null, null, null, 0, 0, false));
        map.put("@@$$/jumpLanding/updateGuide", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/jumpLanding/updateGuide", "com.tmall.campus.bizwebview.ui.UrlDispatchLandingActivity", null, null, null, 0, 0, false));
        map.put("@@$$/main/allQuickLink", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/main/allQuickLink", "com.tmall.campus.home.main.ui.AllQuickLinkActivity", null, null, null, 0, 0, false));
        map.put("@@$$/main/hotSplash", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/main/hotSplash", "com.tmall.campus.launcher.HotSplashActivity", null, null, null, 0, 0, false));
        map.put("@@$$/main/page", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/main/page", "com.tmall.campus.and.main.MainActivity", null, null, null, 0, 0, false));
        map.put("@@$$/main/splash", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/main/splash", "com.tmall.campus.launcher.SplashActivity", null, null, null, 0, 0, false));
        map.put("@@$$/map/search", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/map/search", "com.tmall.campus.map.ui.MapSearchActivity", null, null, null, 0, 0, false));
        map.put("@@$$/member/pay", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/member/pay", "com.tmall.campus.members.MemberActivity", null, new Class[]{LocalLoginInterceptor.class}, null, 0, 0, false));
        map.put("@@$$/nfc/readWaterCardCode", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/nfc/readWaterCardCode", "com.tmall.campus.nfc.NfcReadWaterCardCodeActivity", null, null, null, 0, 0, false));
        map.put("@@$$/notification/settings", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/notification/settings", "com.tmall.campus.profile.ui.notification.NotificationSettingsActivity", null, null, null, 0, 0, false));
        map.put("@@$$/pay/success", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/pay/success", "com.tmall.campus.members.orderstatus.OrderDetailActivity", null, null, null, 0, 0, false));
        map.put("@@$$/photoSolve/detail", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/photoSolve/detail", "com.tmall.campus.messager.photosolve.PhotoSolveDetailActivity", null, null, null, 0, 0, false));
        map.put("@@$$/photoSolve/history", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/photoSolve/history", "com.tmall.campus.messager.photosolve.PhotoSolveListActivity", null, null, null, 0, 0, false));
        map.put("@@$$/photoSolve/page", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/photoSolve/page", "com.tmall.campus.messager.photosolve.PhotoSolveActivity", null, null, null, 0, 0, false));
        map.put("@@$$/post/detail", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/post/detail", "com.tmall.campus.community.post.ui.PostDetailActivity", null, null, null, 0, 0, false));
        map.put("@@$$/post/search", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/post/search", "com.tmall.campus.community.topic.detail.PostSearchActivity", null, null, null, 0, 0, false));
        map.put("@@$$/profile/settings", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/profile/settings", "com.tmall.campus.profile.ui.SettingsActivity", null, null, null, 0, 0, false));
        map.put("@@$$/publish/post", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/publish/post", "com.tmall.campus.community.post.ui.PostActivity", null, new Class[]{LocalLoginInterceptor.class, LocalTBBindInterceptor.class, LocalStudentAuthInterceptor.class}, null, 0, 0, false));
        map.put("@@$$/publish/tradePost", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/publish/tradePost", "com.tmall.campus.community.post.ui.SecondHandTradePostActivity", null, new Class[]{LocalLoginInterceptor.class, LocalTBBindInterceptor.class, LocalStudentAuthInterceptor.class}, null, 0, 0, false));
        map.put("@@$$/school/choose", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/school/choose", "com.tmall.campus.school.ui.ChooseCampusActivity", null, null, null, 0, 0, false));
        map.put("@@$$/school/tools", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/school/tools", "com.tmall.campus.home.main.ui.SchoolToolsActivity", null, null, null, 0, 0, false));
        map.put("@@$$/search/commodity", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/search/commodity", "com.tmall.campus.home.commodity.ui.CommoditySearchActivity", null, null, null, 0, 0, false));
        map.put("@@$$/system/web", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/system/web", "com.tmall.campus.bizwebview.ui.NativeWebActivity", null, null, null, 0, 0, false));
        map.put("@@$$/tools/scan", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/tools/scan", "com.tmall.campus.scancode.activity.ToolsCaptureActivity", null, null, null, 0, 0, false));
        map.put("@@$$/topic/detail", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/topic/detail", "com.tmall.campus.community.topic.detail.TopicDetailActivity", null, null, null, 0, 0, false));
        map.put("@@$$/unionpay/auth", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/unionpay/auth", "com.tmall.campus.members.unionpay.UnionPayAuthActivity", null, null, null, 0, 0, false));
        map.put("@@$$/user/profile", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/user/profile", "com.tmall.campus.profile.ui.profilepost.ProfilePostActivity", null, null, null, 0, 0, false));
        map.put("@@$$/votetopic/detail", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/votetopic/detail", "com.tmall.campus.community.topic.detail.VoteTopicDetailActivity", null, null, null, 0, 0, false));
        map.put("@@$$/web/open", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/web/open", "com.tmall.campus.bizwebview.ui.CampusWebActivity", null, null, null, 0, 0, false));
        map.put("@@$$/weex/open", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "/weex/open", "com.tmall.campus.weex2.WeexActivity", null, null, null, 0, 0, false));
        map.put("@@$$aiBookkeeping/input", RouterMeta.build(RouterMeta.ACTIVITY).assembleRouter("", "", "aiBookkeeping/input", "com.tmall.campus.bill.manual.ManualBillActivity", null, null, null, 0, 0, false));
    }
}
