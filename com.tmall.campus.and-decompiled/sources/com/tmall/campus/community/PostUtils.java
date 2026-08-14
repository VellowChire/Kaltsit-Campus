package com.tmall.campus.community;

import android.app.Activity;
import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSON;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.router.Request;
import com.luck.picture.lib.entity.LocalMedia;
import com.meishu.sdk.platform.gdt.GDTConstants;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.login4android.broadcast.LoginAction;
import com.tmall.campus.community.post.IPublisher;
import com.tmall.campus.community.post.PublishService;
import com.tmall.campus.community.post.bean.LinkRequest;
import com.tmall.campus.community.post.bean.PostTemplate;
import com.tmall.campus.community.post.bean.SelectedTopic;
import com.tmall.campus.community.post.bean.TopicRequest;
import com.tmall.campus.community.post.config.ConfigInfo;
import com.tmall.campus.community.post.config.PublishConfig;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.flower.FlowerRepository;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.enums.FlowerBizType;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.photoselector.PhotoSelector;
import com.tmall.campus.route.INavigator;
import com.tmall.campus.user.UserCallback;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.user.biz.FlowerInfo;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.ContinuationExtensionsKt;
import com.tmall.campus.utils.ResourceUtils;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.StringExtensionsKt;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PostUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\f\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\bx\u0010yJ\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\r¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u0004\u0018\u00010!2\u0006\u0010$\u001a\u00020\r¢\u0006\u0004\b%\u0010#J!\u0010)\u001a\u00020\n2\u0006\u0010\t\u001a\u00020&2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'¢\u0006\u0004\b)\u0010*J\u0015\u0010-\u001a\u00020\n2\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J+\u00101\u001a\u00020\n2\b\u0010/\u001a\u0004\u0018\u00010!2\n\b\u0002\u00100\u001a\u0004\u0018\u00010!2\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b1\u00102J0\u00105\u001a\b\u0012\u0004\u0012\u00020!0\u001c2\u0006\u00103\u001a\u00020\u00162\u0006\u0010,\u001a\u00020+2\b\b\u0002\u00104\u001a\u00020\u0019H\u0086@¢\u0006\u0004\b5\u00106J9\u0010=\u001a\u00020\n2\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u00020!2\u0006\u0010:\u001a\u00020\u00162\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u00162\u0006\u0010<\u001a\u00020\u0016¢\u0006\u0004\b=\u0010>J!\u0010B\u001a\b\u0012\u0004\u0012\u00020A0\u001c2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020?0\u001c¢\u0006\u0004\bB\u0010CJ\u001b\u0010G\u001a\b\u0012\u0004\u0012\u00020F0\u001c2\u0006\u0010E\u001a\u00020D¢\u0006\u0004\bG\u0010HJ)\u0010J\u001a\b\u0012\u0004\u0012\u00020?0\u001c2\u0006\u0010I\u001a\u00020!2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020?0\u001c¢\u0006\u0004\bJ\u0010KJ)\u0010L\u001a\b\u0012\u0004\u0012\u00020?0\u001c2\u0006\u0010I\u001a\u00020!2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020?0\u001c¢\u0006\u0004\bL\u0010KJ\u0015\u0010O\u001a\u00020\u00192\u0006\u0010N\u001a\u00020M¢\u0006\u0004\bO\u0010PJ\u0015\u0010R\u001a\u00020!2\u0006\u0010Q\u001a\u00020\u0016¢\u0006\u0004\bR\u0010SJ\r\u0010T\u001a\u00020\u0019¢\u0006\u0004\bT\u0010\u001bJ2\u0010X\u001a\u00020\n2\u0006\u0010\t\u001a\u00020&2\n\b\u0002\u0010U\u001a\u0004\u0018\u00010!2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020\n0VH\u0086@¢\u0006\u0004\bX\u0010YJ!\u0010^\u001a\u00020\u00192\b\u0010[\u001a\u0004\u0018\u00010Z2\b\u0010]\u001a\u0004\u0018\u00010\\¢\u0006\u0004\b^\u0010_J\u0015\u0010`\u001a\u00020\n2\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b`\u0010.R\u0017\u0010a\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010\u0018R\u001d\u0010i\u001a\u0004\u0018\u00010d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bg\u0010hR\u001d\u0010j\u001a\b\u0012\u0004\u0012\u00020!0\u001c8\u0006¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010\u001fR*\u0010n\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010m8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR\u0014\u0010t\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010bR\u0014\u0010u\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010bR\u0014\u0010v\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010w¨\u0006z"}, m86443d2 = {"Lcom/tmall/campus/community/PostUtils;", "", "Lcom/tmall/campus/community/post/bean/PostTemplate;", "getPostTemplate", "()Lcom/tmall/campus/community/post/bean/PostTemplate;", "Lcom/tmall/campus/community/post/bean/PostTemplate$AIPublishTemplate;", "getAITemplate", "()Lcom/tmall/campus/community/post/bean/PostTemplate$AIPublishTemplate;", "Landroid/app/Activity;", "activity", "", "setCurrentActivityRef", "(Landroid/app/Activity;)V", "", "getCompressThreshold", "()J", "Lcom/tmall/campus/community/post/bean/PostTemplate$CustomPublishTemplate;", "getCustomTemplate", "()Lcom/tmall/campus/community/post/bean/PostTemplate$CustomPublishTemplate;", "Lcom/tmall/campus/community/post/bean/PostTemplate$SystemPublishTemplate;", "getSystemTemplate", "()Lcom/tmall/campus/community/post/bean/PostTemplate$SystemPublishTemplate;", "", "getPublishedPostCount", "()I", "", "hasAlreadyShowInfoDialog", "()Z", "", "Lcom/tmall/campus/community/post/bean/PostTemplate$AICategory;", "getAIStyle", "()Ljava/util/List;", "id", "", "getAIPrompt", "(J)Ljava/lang/String;", "categoryId", "getAIPostCategory", "Landroidx/fragment/app/FragmentActivity;", "Lcom/tmall/campus/community/post/config/PublishConfig;", "publishConfig", "openPostPage", "(Landroidx/fragment/app/FragmentActivity;Lcom/tmall/campus/community/post/config/PublishConfig;)V", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "openTradePostPage", "(Landroid/content/Context;)V", "topicId", "actType", "openTopicDetailPage", "(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V", "max", "supportVideo", "openCameraAndGallery", "(ILandroid/content/Context;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/widget/TextView;", "textView", "textContent", "startColor", "centerColor", "endColor", "setTextGradient", "(Landroid/widget/TextView;Ljava/lang/String;ILjava/lang/Integer;I)V", "Lcom/tmall/campus/community/post/bean/SelectedTopic;", "selectedTopicMap", "Lcom/tmall/campus/community/post/bean/TopicRequest;", "transformTopicRequest", "(Ljava/util/List;)Ljava/util/List;", "Lcom/tmall/campus/ui/bean/PostInfo$LinkTag;", "hyperLink", "Lcom/tmall/campus/community/post/bean/LinkRequest;", "transformLinkRequest", "(Lcom/tmall/campus/ui/bean/PostInfo$LinkTag;)Ljava/util/List;", "content", "handleLineBreakAndSpace", "(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;", "handleQuotationMark", "", "ch", "isHashTag", "(C)Z", MUSMonitor.MODULE_MEASURE_KEY_COUNT, "formatViewCount", "(I)Ljava/lang/String;", "enableCreateVote", "bizType", "Lkotlin/Function0;", "action", "checkSendFlower", "(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/view/View;", "v", "Landroid/view/MotionEvent;", "event", "isClickInView", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "backToMainPage", "maxTopicSize", "I", "getMaxTopicSize", "Lcom/tmall/campus/route/INavigator;", "navigator$delegate", "Lkotlin/Lazy;", "getNavigator", "()Lcom/tmall/campus/route/INavigator;", "navigator", "aiKeywords", "Ljava/util/List;", "getAiKeywords", "Ljava/lang/ref/WeakReference;", "activityRef", "Ljava/lang/ref/WeakReference;", "getActivityRef", "()Ljava/lang/ref/WeakReference;", "setActivityRef", "(Ljava/lang/ref/WeakReference;)V", "minVideoDuration", GDTConstants.MAX_VIDEO_DURATION, "maxVideoSize", "J", "<init>", "()V", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPostUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostUtils.kt\ncom/tmall/campus/community/PostUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,397:1\n1#2:398\n314#3,11:399\n215#4:410\n216#4:414\n215#4:415\n216#4:419\n215#4:420\n216#4:424\n215#4:425\n216#4:429\n1864#5,3:411\n1864#5,3:416\n1864#5,3:421\n1864#5,3:426\n29#6:430\n*S KotlinDebug\n*F\n+ 1 PostUtils.kt\ncom/tmall/campus/community/PostUtils\n*L\n167#1:399,11\n246#1:410\n246#1:414\n263#1:415\n263#1:419\n281#1:420\n281#1:424\n305#1:425\n305#1:429\n248#1:411,3\n265#1:416,3\n283#1:421,3\n307#1:426,3\n389#1:430\n*E\n"})
public final class PostUtils {

    @Nullable
    public static WeakReference<Activity> activityRef;

    @NotNull
    public static final PostUtils INSTANCE = new PostUtils();
    public static final int maxTopicSize = ConfigUtils.readIntConfig("post_max_topic_size", 10);

    /* JADX INFO: renamed from: navigator$delegate, reason: from kotlin metadata */
    @NotNull
    public static final Lazy navigator = LazyKt__LazyJVMKt.lazy(new Function0<INavigator>() { // from class: com.tmall.campus.community.PostUtils$navigator$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final INavigator invoke() {
            return (INavigator) DRouter.build(INavigator.class).getService(new Object[0]);
        }
    });

    @NotNull
    public static final List<String> aiKeywords = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"找干饭搭子", "找学习搭子", "找运动搭子", "深夜美食家", "i人求解救", "早睡不了星人"});
    public static final int minVideoDuration = ConfigUtils.readIntConfig("post_min_video_duration", 1);
    public static final int maxVideoDuration = ConfigUtils.readIntConfig("post_max_video_duration", 30);
    public static final long maxVideoSize = ConfigUtils.readLongConfig("post_max_video_size", 314572800);

    /* JADX INFO: renamed from: com.tmall.campus.community.PostUtils$checkSendFlower$1 */
    /* JADX INFO: compiled from: PostUtils.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.PostUtils", m86453f = "PostUtils.kt", m86454i = {0, 0, 0, 1, 1, 1, 2, 2, 3}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_GET_STREAM_INFO_FIND_END_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_SET_CHECK_SILENCE_INTERVAL, MediaPlayer.MEDIA_PLAYER_OPTION_DROP_AUDIO_COST_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CONFIG_CACHED, MediaPlayer.MEDIA_PLAYER_OPTION_LAST_AUDIO_DECODE_TIME}, m86456m = "checkSendFlower", m86457n = {"activity", "bizType", "action", "activity", "bizType", "action", "activity", "action", "action"}, m86458s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$0"})
    public static final class C215881 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C215881(Continuation<? super C215881> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PostUtils.this.checkSendFlower(null, null, null, this);
        }
    }

    public final boolean isHashTag(char ch) {
        return ch == '#' || ch == 65283;
    }

    public final int getMaxTopicSize() {
        return maxTopicSize;
    }

    @Nullable
    public final INavigator getNavigator() {
        return (INavigator) navigator.getValue();
    }

    @NotNull
    public final List<String> getAiKeywords() {
        return aiKeywords;
    }

    @Nullable
    public final WeakReference<Activity> getActivityRef() {
        return activityRef;
    }

    public final void setCurrentActivityRef(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        activityRef = new WeakReference<>(activity);
    }

    public final long getCompressThreshold() {
        return ConfigUtils.readLongConfig("compress_post_video_threshold", 0L);
    }

    public final PostTemplate getPostTemplate() {
        try {
            return (PostTemplate) JSON.parseObject((String) KVPreferences.INSTANCE.get("post_template_cache", ResourceUtils.INSTANCE.getConfig(AppInfo.getAppContext(), "default_post_template")), PostTemplate.class);
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    public final PostTemplate.CustomPublishTemplate getCustomTemplate() {
        PostTemplate postTemplate = getPostTemplate();
        if (postTemplate != null) {
            return postTemplate.getCustomPublishTemplate();
        }
        return null;
    }

    @Nullable
    public final PostTemplate.SystemPublishTemplate getSystemTemplate() {
        PostTemplate postTemplate = getPostTemplate();
        if (postTemplate != null) {
            return postTemplate.getSystemPublishTemplate();
        }
        return null;
    }

    public final PostTemplate.AIPublishTemplate getAITemplate() {
        PostTemplate postTemplate = getPostTemplate();
        if (postTemplate != null) {
            return postTemplate.getAiPublishTemplate();
        }
        return null;
    }

    public final int getPublishedPostCount() {
        return ((Number) KVPreferences.INSTANCE.get("published_post_count", 0)).intValue();
    }

    public final boolean hasAlreadyShowInfoDialog() {
        return ((Boolean) KVPreferences.INSTANCE.get("already_show_info_dialog", Boolean.FALSE)).booleanValue();
    }

    @Nullable
    public final List<PostTemplate.AICategory> getAIStyle() {
        List<PostTemplate.AICategory> aiCategoryList;
        PostTemplate.AIPublishTemplate aITemplate = getAITemplate();
        if (aITemplate == null || (aiCategoryList = aITemplate.getAiCategoryList()) == null) {
            return null;
        }
        return CollectionsKt___CollectionsKt.filterNotNull(aiCategoryList);
    }

    @NotNull
    public final String getAIPrompt(long id) {
        List<PostTemplate.Prompt> prompt;
        Object next;
        String desc;
        List<Long> customCategoryIds;
        PostTemplate.AIPublishTemplate aITemplate = getAITemplate();
        if (aITemplate != null && (prompt = aITemplate.getPrompt()) != null) {
            Iterator<T> it = prompt.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                PostTemplate.Prompt prompt2 = (PostTemplate.Prompt) next;
                if (prompt2 != null && (customCategoryIds = prompt2.getCustomCategoryIds()) != null && customCategoryIds.contains(Long.valueOf(id))) {
                    break;
                }
            }
            PostTemplate.Prompt prompt3 = (PostTemplate.Prompt) next;
            if (prompt3 != null && (desc = prompt3.getDesc()) != null) {
                return desc;
            }
        }
        return Resource.getString(R$string.ai_default_prompt);
    }

    @Nullable
    public final String getAIPostCategory(long categoryId) {
        List<PostTemplate.AICategory> aiCategoryList;
        Long id;
        PostTemplate.AIPublishTemplate aITemplate = getAITemplate();
        Object obj = null;
        if (aITemplate != null && (aiCategoryList = aITemplate.getAiCategoryList()) != null) {
            Iterator<T> it = aiCategoryList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                PostTemplate.AICategory aICategory = (PostTemplate.AICategory) next;
                if (aICategory != null && (id = aICategory.getId()) != null && id.longValue() == categoryId) {
                    obj = next;
                    break;
                }
            }
            obj = (PostTemplate.AICategory) obj;
        }
        return JSON.toJSONString(obj);
    }

    public static /* synthetic */ void openPostPage$default(PostUtils postUtils, FragmentActivity fragmentActivity, PublishConfig publishConfig, int i, Object obj) {
        if ((i & 2) != 0) {
            publishConfig = null;
        }
        postUtils.openPostPage(fragmentActivity, publishConfig);
    }

    public final void openPostPage(@NotNull FragmentActivity activity, @Nullable PublishConfig publishConfig) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        IPublisher.DefaultImpls.openPublisher$default(new PublishService(), activity, publishConfig, null, 4, null);
    }

    public final void openTradePostPage(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DRouter.build("/publish/tradePost").start(context);
    }

    public final void openTopicDetailPage(@Nullable String topicId, @Nullable String actType, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (topicId == null) {
            return;
        }
        ((Request) DRouter.build(Intrinsics.areEqual(actType, "POST_VOTE") ? "/votetopic/detail" : "/topic/detail").putExtra("topicId", topicId)).start(context);
    }

    public static /* synthetic */ Object openCameraAndGallery$default(PostUtils postUtils, int i, Context context, boolean z, Continuation continuation, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return postUtils.openCameraAndGallery(i, context, z, continuation);
    }

    public final void setTextGradient(@NotNull TextView textView, @NotNull String textContent, int startColor, @Nullable Integer centerColor, int endColor) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(textContent, "textContent");
        textView.getPaint().setShader(new LinearGradient(0.0f, 0.0f, textView.getPaint().measureText(textContent), 0.0f, centerColor != null ? new int[]{startColor, centerColor.intValue(), Resource.INSTANCE.getColor(com.tmall.campus.p1499ui.R$color.cb_ai_keyword_end)} : new int[]{startColor, endColor}, (float[]) null, Shader.TileMode.CLAMP));
    }

    @NotNull
    public final List<TopicRequest> transformTopicRequest(@NotNull List<SelectedTopic> selectedTopicMap) {
        String topicId;
        String topicName;
        Intrinsics.checkNotNullParameter(selectedTopicMap, "selectedTopicMap");
        ArrayList arrayList = new ArrayList();
        int size = selectedTopicMap.size();
        for (int i = 0; i < size; i++) {
            SelectedTopic selectedTopic = selectedTopicMap.get(i);
            ConfigInfo.TopicInfo topic = selectedTopic.getTopic();
            if (selectedTopic.getIndexTriple().getFirst().intValue() >= 0 && selectedTopic.getIndexTriple().getSecond().intValue() >= 0 && (topicId = topic.getTopicId()) != null && !StringsKt__StringsJVMKt.isBlank(topicId) && (topicName = topic.getTopicName()) != null && !StringsKt__StringsJVMKt.isBlank(topicName)) {
                arrayList.add(new TopicRequest(topic.getTopicId(), selectedTopic.getIndexTriple().getFirst().intValue(), selectedTopic.getIndexTriple().getThird().intValue() - 1, topic.getTopicName()));
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<LinkRequest> transformLinkRequest(@NotNull PostInfo.LinkTag hyperLink) {
        Intrinsics.checkNotNullParameter(hyperLink, "hyperLink");
        ArrayList arrayList = new ArrayList();
        String link = hyperLink.getLink();
        String linkTitle = hyperLink.getLinkTitle();
        String linkTitle2 = hyperLink.getLinkTitle();
        arrayList.add(new LinkRequest(link, linkTitle, 0, Integer.valueOf(linkTitle2 != null ? linkTitle2.length() : 0)));
        return arrayList;
    }

    @NotNull
    public final List<SelectedTopic> handleLineBreakAndSpace(@NotNull String content, @NotNull List<SelectedTopic> selectedTopicMap) {
        Iterator it;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(selectedTopicMap, "selectedTopicMap");
        List<SelectedTopic> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) selectedTopicMap);
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Matcher matcher = Pattern.compile("\\n{3,}").matcher(content);
            while (matcher.find()) {
                linkedHashMap.put(Integer.valueOf(matcher.start()), Integer.valueOf(matcher.end() - 1));
            }
            it = linkedHashMap.entrySet().iterator();
        } catch (Exception unused) {
        }
        while (true) {
            int i = 0;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            int iIntValue = ((Number) entry.getKey()).intValue();
            int iIntValue2 = ((Number) entry.getValue()).intValue();
            int i2 = (iIntValue2 - iIntValue) - 1;
            for (Object obj : mutableList) {
                int i3 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Triple<Integer, Integer, Integer> indexTriple = ((SelectedTopic) obj).getIndexTriple();
                if (iIntValue2 < indexTriple.getFirst().intValue()) {
                    mutableList.get(i).setIndexTriple(new Triple<>(Integer.valueOf(indexTriple.getFirst().intValue() - i2), Integer.valueOf(indexTriple.getSecond().intValue() - i2), indexTriple.getThird()));
                }
                i = i3;
            }
            return mutableList;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        String strRemoveLineBreak = StringExtensionsKt.removeLineBreak(content);
        Matcher matcher2 = Pattern.compile("^\\n+|\\n+$").matcher(strRemoveLineBreak);
        while (matcher2.find()) {
            linkedHashMap2.put(Integer.valueOf(matcher2.start()), Integer.valueOf(matcher2.end() - 1));
        }
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            int iIntValue3 = ((Number) entry2.getKey()).intValue();
            int iIntValue4 = ((Number) entry2.getValue()).intValue();
            int i4 = (iIntValue4 - iIntValue3) + 1;
            int i5 = 0;
            for (Object obj2 : mutableList) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Triple<Integer, Integer, Integer> indexTriple2 = ((SelectedTopic) obj2).getIndexTriple();
                if (iIntValue4 < indexTriple2.getFirst().intValue()) {
                    mutableList.get(i5).setIndexTriple(new Triple<>(Integer.valueOf(indexTriple2.getFirst().intValue() - i4), Integer.valueOf(indexTriple2.getSecond().intValue() - i4), indexTriple2.getThird()));
                }
                i5 = i6;
            }
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        Matcher matcher3 = Pattern.compile("^\\s+").matcher(StringExtensionsKt.removeBothEndsLineBreak(strRemoveLineBreak));
        while (matcher3.find()) {
            linkedHashMap3.put(Integer.valueOf(matcher3.start()), Integer.valueOf(matcher3.end() - 1));
        }
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            int iIntValue5 = ((Number) entry3.getKey()).intValue();
            int iIntValue6 = ((Number) entry3.getValue()).intValue();
            int i7 = (iIntValue6 - iIntValue5) + 1;
            int i8 = 0;
            for (Object obj3 : mutableList) {
                int i9 = i8 + 1;
                if (i8 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Triple<Integer, Integer, Integer> indexTriple3 = ((SelectedTopic) obj3).getIndexTriple();
                if (iIntValue6 < indexTriple3.getFirst().intValue()) {
                    mutableList.get(i8).setIndexTriple(new Triple<>(Integer.valueOf(indexTriple3.getFirst().intValue() - i7), Integer.valueOf(indexTriple3.getSecond().intValue() - i7), indexTriple3.getThird()));
                }
                i8 = i9;
            }
        }
        return mutableList;
    }

    @NotNull
    public final List<SelectedTopic> handleQuotationMark(@NotNull String content, @NotNull List<SelectedTopic> selectedTopicMap) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(selectedTopicMap, "selectedTopicMap");
        List<SelectedTopic> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) selectedTopicMap);
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Matcher matcher = Pattern.compile("^([\"'])|([\"'])$").matcher(content);
            while (matcher.find()) {
                linkedHashMap.put(Integer.valueOf(matcher.start()), Integer.valueOf(matcher.end() - 1));
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                int iIntValue = ((Number) entry.getKey()).intValue();
                int iIntValue2 = ((Number) entry.getValue()).intValue();
                int i = (iIntValue2 - iIntValue) + 1;
                int i2 = 0;
                for (Object obj : mutableList) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Triple<Integer, Integer, Integer> indexTriple = ((SelectedTopic) obj).getIndexTriple();
                    if (iIntValue2 < indexTriple.getFirst().intValue()) {
                        mutableList.get(i2).setIndexTriple(new Triple<>(Integer.valueOf(indexTriple.getFirst().intValue() - i), Integer.valueOf(indexTriple.getSecond().intValue() - i), indexTriple.getThird()));
                    }
                    i2 = i3;
                }
            }
        } catch (Exception unused) {
        }
        return mutableList;
    }

    @Nullable
    public final Object openCameraAndGallery(int i, @NotNull final Context context, boolean z, @NotNull Continuation<? super List<String>> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        PhotoSelector.INSTANCE.openCameraAndGallery(context, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 2) != 0 ? 3 : i, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 4) != 0 ? false : z, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 8) == 0 ? minVideoDuration : 0, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 16) != 0 ? 30 : maxVideoDuration, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 32) != 0 ? 314572800L : maxVideoSize, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 64) != 0, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 128) != 0 ? null : null, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 256) != 0 ? null : null, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 512) == 0 ? new PhotoSelector.OnSelectResultListener() { // from class: com.tmall.campus.community.PostUtils$openCameraAndGallery$2$1
            @Override // com.tmall.campus.photoselector.PhotoSelector.OnSelectResultListener
            public void onResult(@NotNull List<? extends LocalMedia> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                List<String> realAbsolutePath = PhotoSelector.INSTANCE.getRealAbsolutePath(context, result);
                if (!realAbsolutePath.isEmpty()) {
                    ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, realAbsolutePath, null, 2, null);
                } else {
                    ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, CollectionsKt__CollectionsKt.emptyList(), null, 2, null);
                }
            }

            @Override // com.tmall.campus.photoselector.PhotoSelector.OnSelectResultListener
            public void onCancel() {
                ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, CollectionsKt__CollectionsKt.emptyList(), null, 2, null);
            }
        } : null);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    @NotNull
    public final String formatViewCount(int count) {
        if (count < 1000) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Resource.getString(R$string.gather_and_watch), Arrays.copyOf(new Object[]{String.valueOf(count)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        if (count < 10000) {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str2 = String.format(Resource.getString(R$string.gather_and_watch), Arrays.copyOf(new Object[]{"999+"}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }
        if (count < 100000000) {
            StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
            String str3 = String.format(Resource.getString(R$string.gather_and_watch), Arrays.copyOf(new Object[]{(count / 10000) + "万+"}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            return str3;
        }
        StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
        String string = Resource.getString(R$string.gather_and_watch);
        StringBuilder sb = new StringBuilder();
        sb.append(count / 100000000);
        sb.append((char) 20159);
        String str4 = String.format(string, Arrays.copyOf(new Object[]{sb.toString()}, 1));
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        return str4;
    }

    public final boolean enableCreateVote() {
        return ConfigUtils.readBoolConfig("vote_module_switch", true);
    }

    public static /* synthetic */ Object checkSendFlower$default(PostUtils postUtils, FragmentActivity fragmentActivity, String str, Function0 function0, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return postUtils.checkSendFlower(fragmentActivity, str, function0, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x011e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r0v32, types: [com.tmall.campus.community.PostUtils$checkSendFlower$userCallback$1, com.tmall.campus.user.UserCallback] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object checkSendFlower(@NotNull FragmentActivity fragmentActivity, @Nullable String str, @NotNull Function0<Unit> function0, @NotNull Continuation<? super Unit> continuation) {
        C215881 c215881;
        String str2;
        FragmentActivity fragmentActivity2;
        Function0<Unit> function02;
        String str3;
        FragmentActivity fragmentActivity3;
        Function0<Unit> function03;
        FragmentActivity fragmentActivity4;
        FlowerInfo value;
        if (continuation instanceof C215881) {
            c215881 = (C215881) continuation;
            int i = c215881.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c215881.label = i - Integer.MIN_VALUE;
            } else {
                c215881 = new C215881(continuation);
            }
        }
        Object objIsLogin = c215881.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c215881.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objIsLogin);
            UserCenter userCenter = UserCenter.INSTANCE;
            c215881.L$0 = fragmentActivity;
            str2 = str;
            c215881.L$1 = str2;
            c215881.L$2 = function0;
            c215881.label = 1;
            objIsLogin = userCenter.isLogin(c215881);
            if (objIsLogin == coroutine_suspended) {
                return coroutine_suspended;
            }
            fragmentActivity2 = fragmentActivity;
            function02 = function0;
        } else if (i2 == 1) {
            function02 = (Function0) c215881.L$2;
            str2 = (String) c215881.L$1;
            fragmentActivity2 = (FragmentActivity) c215881.L$0;
            ResultKt.throwOnFailure(objIsLogin);
        } else if (i2 == 2) {
            function02 = (Function0) c215881.L$2;
            str3 = (String) c215881.L$1;
            fragmentActivity3 = (FragmentActivity) c215881.L$0;
            ResultKt.throwOnFailure(objIsLogin);
            value = FlowerRepository.INSTANCE.getFlowerInfo().getValue();
            if (value != null && value.getAmount() == 0) {
                ToastUtils.showToast$default(Resource.getString(R$string.flower_count_is_zero), 0, 2, null);
                return Unit.INSTANCE;
            }
            if (!Intrinsics.areEqual(str3, FlowerBizType.DZ_CHAT.getType())) {
                UserCenter userCenter2 = UserCenter.INSTANCE;
                c215881.L$0 = fragmentActivity3;
                c215881.L$1 = function02;
                c215881.L$2 = null;
                c215881.label = 3;
                objIsLogin = userCenter2.isLogin(c215881);
                if (objIsLogin == coroutine_suspended) {
                    return coroutine_suspended;
                }
                function03 = function02;
                fragmentActivity4 = fragmentActivity3;
                if (!((Boolean) objIsLogin).booleanValue()) {
                }
            }
            UserCenter userCenter3 = UserCenter.INSTANCE;
            c215881.L$0 = function02;
            c215881.L$1 = null;
            c215881.L$2 = null;
            c215881.label = 4;
            objIsLogin = userCenter3.isLogin(c215881);
            if (objIsLogin == coroutine_suspended) {
            }
            if (!((Boolean) objIsLogin).booleanValue()) {
            }
        } else {
            if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objIsLogin);
                    return Unit.INSTANCE;
                }
                function02 = (Function0) c215881.L$0;
                ResultKt.throwOnFailure(objIsLogin);
                if (!((Boolean) objIsLogin).booleanValue()) {
                    final ?? r0 = new UserCallback() { // from class: com.tmall.campus.community.PostUtils$checkSendFlower$userCallback$1
                        @Override // com.tmall.campus.user.UserCallback
                        public void callback(boolean result) {
                            FlowerInfo value2;
                            if (result && (value2 = FlowerRepository.INSTANCE.getFlowerInfo().getValue()) != null && value2.getAmount() == 0) {
                                ToastUtils.showToast$default(Resource.getString(R$string.flower_count_is_zero), 0, 2, null);
                            }
                        }
                    };
                    UserCenter userCenter4 = UserCenter.INSTANCE;
                    userCenter4.registerUserUpdateHandler(r0);
                    userCenter4.registerActionHandler(LoginAction.NOTIFY_LOGIN_CANCEL, new Function0<Unit>() { // from class: com.tmall.campus.community.PostUtils.checkSendFlower.2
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
                            UserCenter.INSTANCE.unregisterUserUpdateHandler(r0);
                        }
                    });
                    c215881.L$0 = null;
                    c215881.label = 5;
                    if (userCenter4.startLogin(c215881) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                function02.invoke();
                return Unit.INSTANCE;
            }
            Function0<Unit> function04 = (Function0) c215881.L$1;
            FragmentActivity fragmentActivity5 = (FragmentActivity) c215881.L$0;
            ResultKt.throwOnFailure(objIsLogin);
            function03 = function04;
            fragmentActivity4 = fragmentActivity5;
            if (!((Boolean) objIsLogin).booleanValue()) {
                CommunityUserUtils.checkAuthentication$default(CommunityUserUtils.INSTANCE, fragmentActivity4, null, function03, 2, null);
                return Unit.INSTANCE;
            }
            function02 = function03;
            UserCenter userCenter32 = UserCenter.INSTANCE;
            c215881.L$0 = function02;
            c215881.L$1 = null;
            c215881.L$2 = null;
            c215881.label = 4;
            objIsLogin = userCenter32.isLogin(c215881);
            if (objIsLogin == coroutine_suspended) {
                return coroutine_suspended;
            }
            if (!((Boolean) objIsLogin).booleanValue()) {
            }
        }
        if (((Boolean) objIsLogin).booleanValue()) {
            FlowerRepository flowerRepository = FlowerRepository.INSTANCE;
            c215881.L$0 = fragmentActivity2;
            c215881.L$1 = str2;
            c215881.L$2 = function02;
            c215881.label = 2;
            if (FlowerRepository.getLatestFlowers$default(flowerRepository, null, c215881, 1, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
            str3 = str2;
            fragmentActivity3 = fragmentActivity2;
            value = FlowerRepository.INSTANCE.getFlowerInfo().getValue();
            if (value != null) {
                ToastUtils.showToast$default(Resource.getString(R$string.flower_count_is_zero), 0, 2, null);
                return Unit.INSTANCE;
            }
            if (!Intrinsics.areEqual(str3, FlowerBizType.DZ_CHAT.getType())) {
            }
            UserCenter userCenter322 = UserCenter.INSTANCE;
            c215881.L$0 = function02;
            c215881.L$1 = null;
            c215881.L$2 = null;
            c215881.label = 4;
            objIsLogin = userCenter322.isLogin(c215881);
            if (objIsLogin == coroutine_suspended) {
            }
            if (!((Boolean) objIsLogin).booleanValue()) {
            }
        } else {
            str3 = str2;
            fragmentActivity3 = fragmentActivity2;
            if (!Intrinsics.areEqual(str3, FlowerBizType.DZ_CHAT.getType())) {
            }
            UserCenter userCenter3222 = UserCenter.INSTANCE;
            c215881.L$0 = function02;
            c215881.L$1 = null;
            c215881.L$2 = null;
            c215881.label = 4;
            objIsLogin = userCenter3222.isLogin(c215881);
            if (objIsLogin == coroutine_suspended) {
            }
            if (!((Boolean) objIsLogin).booleanValue()) {
            }
        }
    }

    public final boolean isClickInView(@Nullable View v, @Nullable MotionEvent event) {
        if (v == null) {
            return false;
        }
        int[] iArr = {0, 0};
        v.getLocationOnScreen(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        return event != null && event.getRawX() > ((float) i) && event.getRawX() < ((float) (v.getWidth() + i)) && event.getRawY() > ((float) i2) && event.getRawY() < ((float) (v.getHeight() + i2));
    }

    public final void backToMainPage(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Uri uri = Uri.parse("tmallcampus://main/page");
        Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
        Uri uriBuild = uri.buildUpon().appendQueryParameter("tab", "community").build();
        INavigator navigator2 = getNavigator();
        if (navigator2 != null) {
            Intrinsics.checkNotNull(uriBuild);
            navigator2.openPage(context, uriBuild);
        }
    }
}
