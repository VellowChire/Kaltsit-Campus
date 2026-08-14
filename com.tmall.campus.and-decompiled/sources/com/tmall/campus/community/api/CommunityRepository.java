package com.tmall.campus.community.api;

import com.alibaba.fastjson.JSON;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.MtopResponseExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.community.CommunityUtils;
import com.tmall.campus.community.community.bean.CertificateResult;
import com.tmall.campus.community.community.bean.CommunityTabResourceCode;
import com.tmall.campus.community.community.bean.PartnerSquareBgResourceCode;
import com.tmall.campus.community.community.bean.VoteResult;
import com.tmall.campus.community.portrait.bean.AIPhotoDetailResource;
import com.tmall.campus.community.portrait.bean.AIPhotoTasks;
import com.tmall.campus.community.portrait.bean.InspirationResource;
import com.tmall.campus.community.portrait.bean.MyAITaskList;
import com.tmall.campus.community.portrait.bean.ResidualTimes;
import com.tmall.campus.community.post.bean.PostTemplate;
import com.tmall.campus.community.post.bean.PublicOrDeleteResult;
import com.tmall.campus.community.post.bean.RecognizeResult;
import com.tmall.campus.community.post.bean.TopicResourceCode;
import com.tmall.campus.community.topic.bean.PostCreateTopic;
import com.tmall.campus.community.topic.bean.PostHotTopic;
import com.tmall.campus.community.topic.bean.PurchaseTicketResult;
import com.tmall.campus.community.topic.bean.VoteOptionBestResponse;
import com.tmall.campus.community.topic.bean.VoteRankResponse;
import com.tmall.campus.p1499ui.bean.FindPartnerResourceCode;
import com.tmall.campus.p1499ui.bean.FollowedUserResponse;
import com.tmall.campus.p1499ui.bean.PartnerSquareBannerResourceCode;
import com.tmall.campus.p1499ui.bean.PostAttentionStatus;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.bean.PostVoteStatus;
import com.tmall.campus.p1499ui.bean.RecommendUserInfo;
import com.tmall.campus.p1499ui.widget.community.CommunityUIUtils;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.DecryptUtil;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommunityRepository.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000ú\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\n\b\u0002¢\u0006\u0005\b\u0083\u0001\u0010\fJ\u001a\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002H\u0082@¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0002H\u0082@¢\u0006\u0004\b\u0007\u0010\u0005J\u001a\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0002H\u0082@¢\u0006\u0004\b\b\u0010\u0005J\u001a\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0002H\u0082@¢\u0006\u0004\b\t\u0010\u0005J\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\fJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\fJ\r\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\fJ\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\fJ\\\u0010\u001d\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0018\u00010\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00122\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u0019H\u0086@¢\u0006\u0004\b\u001d\u0010\u001eJ<\u0010#\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\"\u0018\u00010\u00022\u0006\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00122\b\b\u0002\u0010!\u001a\u00020 H\u0086@¢\u0006\u0004\b#\u0010$J:\u0010)\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00022\u0006\u0010%\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\u00122\u0006\u0010'\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u0019H\u0086@¢\u0006\u0004\b)\u0010*J>\u0010.\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010-\u0018\u00010\u00022\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010+\u001a\u00020\u00192\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0019H\u0086@¢\u0006\u0004\b.\u0010/J*\u00102\u001a\f\u0012\u0006\u0012\u0004\u0018\u000101\u0018\u00010\u00022\u0006\u00100\u001a\u00020\u00192\u0006\u0010,\u001a\u00020\u0019H\u0086@¢\u0006\u0004\b2\u00103J \u0001\u0010;\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010:\u0018\u00010\u00022\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u00192\u0006\u00104\u001a\u00020\u00192\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u00106\u001a\u00020 2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00192\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u00108\u001a\u00020 2\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u0019H\u0086@¢\u0006\u0004\b;\u0010<JF\u0010?\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010>\u0018\u00010\u00022\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00122\b\u00100\u001a\u0004\u0018\u00010\u00192\u0006\u0010=\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0086@¢\u0006\u0004\b?\u0010@J$\u0010C\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010B\u0018\u00010\u00022\b\b\u0002\u0010A\u001a\u00020\u0019H\u0086@¢\u0006\u0004\bC\u0010DJ2\u0010I\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010H\u0018\u00010\u00022\u0006\u0010E\u001a\u00020\u00192\u0006\u0010F\u001a\u00020\u00192\u0006\u0010G\u001a\u00020\u0019H\u0086@¢\u0006\u0004\bI\u0010JJ2\u0010N\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010M\u0018\u00010\u00022\u0006\u0010\u001f\u001a\u00020\u00192\u0006\u0010K\u001a\u00020\u00192\u0006\u0010L\u001a\u00020\u0019H\u0086@¢\u0006\u0004\bN\u0010JJ*\u0010R\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010Q\u0018\u00010\u00022\u0006\u0010O\u001a\u00020\u00192\u0006\u0010P\u001a\u00020\u0019H\u0086@¢\u0006\u0004\bR\u00103J\"\u0010U\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010T\u0018\u00010\u00022\u0006\u0010S\u001a\u00020\u0019H\u0086@¢\u0006\u0004\bU\u0010DJ2\u0010Y\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010X\u0018\u00010\u00022\u0006\u0010V\u001a\u00020\u00122\u0006\u0010S\u001a\u00020\u00192\u0006\u0010W\u001a\u00020\u0012H\u0086@¢\u0006\u0004\bY\u0010ZJ\u001a\u0010\\\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010[\u0018\u00010\u0002H\u0086@¢\u0006\u0004\b\\\u0010\u0005J\"\u0010^\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010X\u0018\u00010\u00022\u0006\u0010]\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b^\u0010_J$\u0010a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010`\u0018\u00010\u00022\b\u00100\u001a\u0004\u0018\u00010\u0019H\u0086@¢\u0006\u0004\ba\u0010DJ.\u0010b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010X\u0018\u00010\u00022\b\u00100\u001a\u0004\u0018\u00010\u00192\b\u0010]\u001a\u0004\u0018\u00010\u0019H\u0086@¢\u0006\u0004\bb\u00103J\"\u0010d\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010c\u0018\u00010\u00022\u0006\u0010V\u001a\u00020\u0012H\u0086@¢\u0006\u0004\bd\u0010_J*\u0010f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010e\u0018\u00010\u00022\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0012H\u0086@¢\u0006\u0004\bf\u0010gJ\"\u0010h\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010X\u0018\u00010\u00022\u0006\u0010]\u001a\u00020\u0012H\u0086@¢\u0006\u0004\bh\u0010_J\u001a\u0010j\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010i\u0018\u00010\u0002H\u0086@¢\u0006\u0004\bj\u0010\u0005J2\u0010m\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010l\u0018\u00010\u00022\u0006\u0010O\u001a\u00020\u00192\u0006\u0010P\u001a\u00020\u00192\u0006\u0010k\u001a\u00020\u0019H\u0086@¢\u0006\u0004\bm\u0010JJ2\u0010o\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010n\u0018\u00010\u00022\u0006\u0010O\u001a\u00020\u00192\u0006\u0010P\u001a\u00020\u00192\u0006\u0010k\u001a\u00020\u0019H\u0086@¢\u0006\u0004\bo\u0010JJ*\u0010q\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010p\u0018\u00010\u00022\u0006\u0010K\u001a\u00020\u00192\u0006\u0010L\u001a\u00020\u0019H\u0086@¢\u0006\u0004\bq\u00103J2\u0010u\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010t\u0018\u00010\u00022\u0006\u0010r\u001a\u00020\u00192\u0006\u0010s\u001a\u00020\u00122\u0006\u0010K\u001a\u00020\u0014H\u0086@¢\u0006\u0004\bu\u0010vJ2\u0010x\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010w\u0018\u00010\u00022\u0006\u0010K\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0012H\u0086@¢\u0006\u0004\bx\u0010yJ:\u0010}\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010|\u0018\u00010\u00022\u0006\u0010z\u001a\u00020\u00192\u0006\u0010K\u001a\u00020\u00142\u0006\u00104\u001a\u00020\u00142\u0006\u0010{\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b}\u0010~R \u0010\u0081\u0001\u001a\u000b \u0080\u0001*\u0004\u0018\u00010\u007f0\u007f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001¨\u0006\u0084\u0001"}, m86443d2 = {"Lcom/tmall/campus/community/api/CommunityRepository;", "", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/community/post/bean/PostTemplate;", "getPostTemplate", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/tmall/campus/community/post/bean/PublicOrDeleteResult;", "getTabVisibleStatus", "getAIPostVisibleStatus", "updateActiveTime", "", "refreshPostTemplate", "()V", "checkCommunityTabVisible", "checkAIPostVisible", "updateActiveStatus", "checkInspirationUpdated", "updateInspiration", "", "category", "", "cityCode", "pageNum", "pageSize", "tabType", "", "pageCursor", "extra", "Lcom/tmall/campus/ui/bean/FindPartnerResourceCode;", "getCommunityPage", "(Ljava/lang/Integer;Ljava/lang/Long;IIILjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postId", "", "removeTopicTag", "Lcom/tmall/campus/ui/bean/PostInfo;", "getPostDetail", "(JIIZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bizId", "bizType", "praiseType", "idempotentId", "praise", "(JIILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryType", "topicName", "Lcom/tmall/campus/community/topic/bean/PostHotTopic;", "getTopicMore", "(IILjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "havanaId", "Lcom/tmall/campus/community/topic/bean/PostCreateTopic;", "createNewTopic", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "topicId", "campusAreaId", "validPv", "actType", "queryPost", "actParam", "Lcom/tmall/campus/community/post/bean/TopicResourceCode;", "getTopicDetail", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "followedType", "Lcom/tmall/campus/ui/bean/FollowedUserResponse;", "getFollowOrFans", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "type", "Lcom/tmall/campus/ui/bean/RecommendUserInfo;", "getRecommendUser", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tgtHavanaId", "followType", "scene", "Lcom/tmall/campus/ui/bean/PostAttentionStatus;", "postAttention", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "voteId", "voteOptionId", "Lcom/tmall/campus/ui/bean/PostVoteStatus;", "postVote", "resourceId", "resourceFrameId", "Lcom/tmall/campus/community/community/bean/CommunityTabResourceCode;", "getCommunityTabs", "ossKey", "Lcom/tmall/campus/community/post/bean/RecognizeResult;", "recognizeFace", "styleId", "gender", "Lcom/tmall/campus/community/portrait/bean/AIPhotoDetailResource;", "createAITask", "(ILjava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/tmall/campus/community/portrait/bean/MyAITaskList;", "getMyAITasks", "taskId", "queryTaskStatus", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/tmall/campus/community/portrait/bean/InspirationResource;", "getInspirationList", "getAIRealDetail", "Lcom/tmall/campus/community/portrait/bean/ResidualTimes;", "getResidualTimes", "Lcom/tmall/campus/community/portrait/bean/AIPhotoTasks;", "getAiPhotoTasks", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "regenerateAiPhoto", "Lcom/tmall/campus/community/community/bean/CertificateResult;", "oneKeyCertificate", "campusId", "Lcom/tmall/campus/community/community/bean/PartnerSquareBgResourceCode;", "getPartnerSquareBackground", "Lcom/tmall/campus/ui/bean/PartnerSquareBannerResourceCode;", "getPartnerSquareBanner", "Lcom/tmall/campus/community/community/bean/VoteResult;", "voteForPost", "idempotent", "num", "Lcom/tmall/campus/community/topic/bean/PurchaseTicketResult;", "purchaseTicket", "(Ljava/lang/String;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/tmall/campus/community/topic/bean/VoteRankResponse;", "getVoteRankPage", "(Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ownerId", "actStageIdx", "Lcom/tmall/campus/community/topic/bean/VoteOptionBestResponse;", "getUserVoteOptionBest", "(Ljava/lang/String;JJJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/tmall/campus/community/api/CommunityApiService;", "kotlin.jvm.PlatformType", "communityApiService", "Lcom/tmall/campus/community/api/CommunityApiService;", "<init>", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class CommunityRepository {

    @NotNull
    public static final CommunityRepository INSTANCE = new CommunityRepository();
    public static final CommunityApiService communityApiService = (CommunityApiService) APICenter.get().create(CommunityApiService.class);

    /* JADX INFO: renamed from: com.tmall.campus.community.api.CommunityRepository$refreshPostTemplate$1 */
    /* JADX INFO: compiled from: CommunityRepository.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.api.CommunityRepository$refreshPostTemplate$1", m86453f = "CommunityRepository.kt", m86454i = {}, m86455l = {27}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C215931 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C215931(Continuation<? super C215931> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C215931(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C215931) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            PostTemplate postTemplate;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CommunityRepository communityRepository = CommunityRepository.INSTANCE;
                this.label = 1;
                obj = communityRepository.getPostTemplate(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            BaseResponse baseResponse = (BaseResponse) obj;
            if (baseResponse != null && baseResponse.getIsSuccessful() && (postTemplate = (PostTemplate) baseResponse.getData()) != null) {
                KVPreferences.INSTANCE.put("post_template_cache", JSON.toJSONString(postTemplate));
            }
            return Unit.INSTANCE;
        }
    }

    public final void refreshPostTemplate() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new C215931(null), 3, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.api.CommunityRepository$checkCommunityTabVisible$1 */
    /* JADX INFO: compiled from: CommunityRepository.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.api.CommunityRepository$checkCommunityTabVisible$1", m86453f = "CommunityRepository.kt", m86454i = {}, m86455l = {39}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C215911 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C215911(Continuation<? super C215911> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C215911(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C215911) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            PublicOrDeleteResult publicOrDeleteResult;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CommunityRepository communityRepository = CommunityRepository.INSTANCE;
                this.label = 1;
                obj = communityRepository.getTabVisibleStatus(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            BaseResponse baseResponse = (BaseResponse) obj;
            if (baseResponse != null && baseResponse.getIsSuccessful() && (publicOrDeleteResult = (PublicOrDeleteResult) baseResponse.getData()) != null) {
                KVPreferences.INSTANCE.put("community_tab_visible", publicOrDeleteResult.getResult());
            }
            return Unit.INSTANCE;
        }
    }

    public final void checkCommunityTabVisible() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new C215911(null), 3, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.api.CommunityRepository$checkAIPostVisible$1 */
    /* JADX INFO: compiled from: CommunityRepository.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.api.CommunityRepository$checkAIPostVisible$1", m86453f = "CommunityRepository.kt", m86454i = {}, m86455l = {51}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C215901 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C215901(Continuation<? super C215901> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C215901(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C215901) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            PublicOrDeleteResult publicOrDeleteResult;
            Boolean booleanStrictOrNull;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean zBooleanValue = true;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CommunityRepository communityRepository = CommunityRepository.INSTANCE;
                this.label = 1;
                obj = communityRepository.getAIPostVisibleStatus(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            BaseResponse baseResponse = (BaseResponse) obj;
            if (baseResponse != null && baseResponse.getIsSuccessful() && (publicOrDeleteResult = (PublicOrDeleteResult) baseResponse.getData()) != null) {
                KVPreferences kVPreferences = KVPreferences.INSTANCE;
                String result = publicOrDeleteResult.getResult();
                if (result != null && (booleanStrictOrNull = StringsKt__StringsKt.toBooleanStrictOrNull(result)) != null) {
                    zBooleanValue = booleanStrictOrNull.booleanValue();
                }
                kVPreferences.put("ai_switch_server", Boxing.boxBoolean(zBooleanValue));
            }
            return Unit.INSTANCE;
        }
    }

    public final void checkAIPostVisible() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new C215901(null), 3, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.api.CommunityRepository$updateActiveStatus$1 */
    /* JADX INFO: compiled from: CommunityRepository.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.api.CommunityRepository$updateActiveStatus$1", m86453f = "CommunityRepository.kt", m86454i = {}, m86455l = {65}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C215941 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C215941(Continuation<? super C215941> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C215941(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C215941) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            PublicOrDeleteResult publicOrDeleteResult;
            String result;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (UserCenter.INSTANCE.isLoginSync() && CommunityUtils.INSTANCE.isActiveOverAnHour()) {
                    CommunityRepository communityRepository = CommunityRepository.INSTANCE;
                    this.label = 1;
                    obj = communityRepository.updateActiveTime(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BaseResponse baseResponse = (BaseResponse) obj;
            if (baseResponse != null && baseResponse.getIsSuccessful() && (publicOrDeleteResult = (PublicOrDeleteResult) baseResponse.getData()) != null && (result = publicOrDeleteResult.getResult()) != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(result), Boxing.boxBoolean(true))) {
                KVPreferences.INSTANCE.put("last_active_time", Boxing.boxLong(System.currentTimeMillis()));
            }
            return Unit.INSTANCE;
        }
    }

    public final void updateActiveStatus() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new C215941(null), 3, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.api.CommunityRepository$checkInspirationUpdated$1 */
    /* JADX INFO: compiled from: CommunityRepository.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.api.CommunityRepository$checkInspirationUpdated$1", m86453f = "CommunityRepository.kt", m86454i = {}, m86455l = {77}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C215921 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C215921(Continuation<? super C215921> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C215921(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C215921) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (CommunityUIUtils.INSTANCE.enableAISwitchOpen()) {
                    UserCenter userCenter = UserCenter.INSTANCE;
                    if (userCenter.isLoginSync()) {
                        CommunityRepository communityRepository = CommunityRepository.INSTANCE;
                        String strEncryptUserId = DecryptUtil.INSTANCE.encryptUserId(userCenter.getUIDSync());
                        this.label = 1;
                        obj = communityRepository.getInspirationList(strEncryptUserId, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        CommunityUtils.INSTANCE.setInspirationUpdate(true);
                        KVPreferences.INSTANCE.put("community_inspiration_update", Boxing.boxBoolean(true));
                    }
                } else {
                    CommunityUtils.INSTANCE.setInspirationUpdate(false);
                    KVPreferences.INSTANCE.put("community_inspiration_update", Boxing.boxBoolean(false));
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BaseResponse baseResponse = (BaseResponse) obj;
            if (baseResponse != null && baseResponse.getIsSuccessful()) {
                CommunityUtils communityUtils = CommunityUtils.INSTANCE;
                String inspirationStyleMD5 = communityUtils.getInspirationStyleMD5(communityUtils.getInspirationData());
                if (((InspirationResource) baseResponse.getData()) != null) {
                    if (!Intrinsics.areEqual(inspirationStyleMD5, communityUtils.getInspirationStyleMD5((InspirationResource) baseResponse.getData()))) {
                        communityUtils.setInspirationUpdate(true);
                        KVPreferences kVPreferences = KVPreferences.INSTANCE;
                        kVPreferences.put("community_inspiration_style", JSON.toJSONString(baseResponse.getData()));
                        kVPreferences.put("community_inspiration_update", Boxing.boxBoolean(true));
                    } else {
                        communityUtils.setInspirationUpdate(((Boolean) KVPreferences.INSTANCE.get("community_inspiration_update", Boxing.boxBoolean(true))).booleanValue());
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final void checkInspirationUpdated() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new C215921(null), 3, null);
    }

    public final void updateInspiration() {
        CommunityUtils.INSTANCE.setInspirationUpdate(true);
    }

    public final Object getPostTemplate(Continuation<? super BaseResponse<PostTemplate>> continuation) {
        APICall<PostTemplate> template = communityApiService.getTemplate();
        if (template == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(template, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object getCommunityPage(@Nullable Integer num, @Nullable Long l, int i, int i2, int i3, @Nullable String str, @NotNull String str2, @NotNull Continuation<? super BaseResponse<FindPartnerResourceCode>> continuation) {
        APICall<FindPartnerResourceCode> communityTab = communityApiService.getCommunityTab(num, l, i, i2, i3, str, str2);
        if (communityTab == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(communityTab, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    public final Object getTabVisibleStatus(Continuation<? super BaseResponse<PublicOrDeleteResult>> continuation) {
        APICall<PublicOrDeleteResult> aPICallCheckCommunityTabVisible = communityApiService.checkCommunityTabVisible();
        if (aPICallCheckCommunityTabVisible == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(aPICallCheckCommunityTabVisible, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    public final Object getAIPostVisibleStatus(Continuation<? super BaseResponse<PublicOrDeleteResult>> continuation) {
        APICall<PublicOrDeleteResult> aISwitch = communityApiService.getAISwitch();
        if (aISwitch == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(aISwitch, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    public static /* synthetic */ Object getPostDetail$default(CommunityRepository communityRepository, long j, int i, int i2, boolean z, Continuation continuation, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            z = false;
        }
        return communityRepository.getPostDetail(j, i, i2, z, continuation);
    }

    @Nullable
    public final Object getPostDetail(long j, int i, int i2, boolean z, @NotNull Continuation<? super BaseResponse<PostInfo>> continuation) {
        APICall<PostInfo> postDetail = communityApiService.getPostDetail(j, i, i2, z);
        if (postDetail == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(postDetail, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object praise(long j, int i, int i2, @NotNull String str, @NotNull Continuation<? super BaseResponse<PublicOrDeleteResult>> continuation) {
        APICall<PublicOrDeleteResult> aPICallPraise = communityApiService.praise(j, i, i2, str);
        if (aPICallPraise == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(aPICallPraise, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    public static /* synthetic */ Object getTopicMore$default(CommunityRepository communityRepository, int i, int i2, String str, String str2, Continuation continuation, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            str2 = null;
        }
        return communityRepository.getTopicMore(i, i2, str, str2, continuation);
    }

    @Nullable
    public final Object getTopicMore(int i, int i2, @NotNull String str, @Nullable String str2, @NotNull Continuation<? super BaseResponse<PostHotTopic>> continuation) {
        APICall<PostHotTopic> topicMore = communityApiService.getTopicMore(i, i2, str, str2);
        if (topicMore == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(topicMore, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object createNewTopic(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super BaseResponse<PostCreateTopic>> continuation) {
        APICall<PostCreateTopic> aPICallCreateNewTopic = communityApiService.createNewTopic(str, str2);
        if (aPICallCreateNewTopic == null) {
            return null;
        }
        Object objExecuteImplUseFailServMessage = MtopResponseExtensionsKt.executeImplUseFailServMessage(aPICallCreateNewTopic, continuation);
        return objExecuteImplUseFailServMessage == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImplUseFailServMessage : (BaseResponse) objExecuteImplUseFailServMessage;
    }

    @Nullable
    public final Object getTopicDetail(@Nullable String str, @NotNull String str2, @Nullable String str3, @Nullable Long l, @Nullable Integer num, @Nullable Integer num2, boolean z, @Nullable String str4, @NotNull String str5, @Nullable String str6, boolean z2, @Nullable String str7, @NotNull Continuation<? super BaseResponse<TopicResourceCode>> continuation) {
        APICall<TopicResourceCode> topicDetail = communityApiService.getTopicDetail(str, str2, str3, l, num, num2, z, str4, str5, str6, z2, str7);
        if (topicDetail == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(topicDetail, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object getFollowOrFans(int i, int i2, @Nullable String str, @NotNull String str2, @Nullable String str3, @NotNull Continuation<? super BaseResponse<FollowedUserResponse>> continuation) {
        APICall<FollowedUserResponse> followOrFans = communityApiService.getFollowOrFans(i, i2, str, str2, str3);
        if (followOrFans == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(followOrFans, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    public static /* synthetic */ Object getRecommendUser$default(CommunityRepository communityRepository, String str, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "MIGHT_KNOW";
        }
        return communityRepository.getRecommendUser(str, continuation);
    }

    @Nullable
    public final Object getRecommendUser(@NotNull String str, @NotNull Continuation<? super BaseResponse<RecommendUserInfo>> continuation) {
        APICall<RecommendUserInfo> recommendUser = communityApiService.getRecommendUser(str);
        if (recommendUser == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(recommendUser, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object postAttention(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Continuation<? super BaseResponse<PostAttentionStatus>> continuation) {
        APICall<PostAttentionStatus> aPICallPostAttention = communityApiService.postAttention(str, str2, str3);
        if (aPICallPostAttention == null) {
            return null;
        }
        Object objExecuteImplUseFailServMessage = MtopResponseExtensionsKt.executeImplUseFailServMessage(aPICallPostAttention, continuation);
        return objExecuteImplUseFailServMessage == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImplUseFailServMessage : (BaseResponse) objExecuteImplUseFailServMessage;
    }

    @Nullable
    public final Object postVote(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Continuation<? super BaseResponse<PostVoteStatus>> continuation) {
        APICall<PostVoteStatus> aPICallPostVote = communityApiService.postVote(str, str2, str3);
        if (aPICallPostVote == null) {
            return null;
        }
        Object objExecuteImplUseFailServMessage = MtopResponseExtensionsKt.executeImplUseFailServMessage(aPICallPostVote, continuation);
        return objExecuteImplUseFailServMessage == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImplUseFailServMessage : (BaseResponse) objExecuteImplUseFailServMessage;
    }

    public final Object updateActiveTime(Continuation<? super BaseResponse<PublicOrDeleteResult>> continuation) {
        APICall<PublicOrDeleteResult> aPICallUpdateActiveTime = communityApiService.updateActiveTime();
        if (aPICallUpdateActiveTime == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(aPICallUpdateActiveTime, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object getCommunityTabs(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super BaseResponse<CommunityTabResourceCode>> continuation) {
        APICall<CommunityTabResourceCode> communityTab = communityApiService.getCommunityTab(str, str2);
        if (communityTab == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(communityTab, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object recognizeFace(@NotNull String str, @NotNull Continuation<? super BaseResponse<RecognizeResult>> continuation) {
        APICall<RecognizeResult> aPICallRecognizeFace = communityApiService.recognizeFace(str);
        if (aPICallRecognizeFace == null) {
            return null;
        }
        Object objExecuteImplUseFailServMessage = MtopResponseExtensionsKt.executeImplUseFailServMessage(aPICallRecognizeFace, continuation);
        return objExecuteImplUseFailServMessage == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImplUseFailServMessage : (BaseResponse) objExecuteImplUseFailServMessage;
    }

    @Nullable
    public final Object createAITask(int i, @NotNull String str, int i2, @NotNull Continuation<? super BaseResponse<AIPhotoDetailResource>> continuation) {
        APICall<AIPhotoDetailResource> aPICallCreateAITask = communityApiService.createAITask(i, str, i2);
        if (aPICallCreateAITask == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(aPICallCreateAITask, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object getMyAITasks(@NotNull Continuation<? super BaseResponse<MyAITaskList>> continuation) {
        APICall<MyAITaskList> myTaskInfo = communityApiService.getMyTaskInfo();
        if (myTaskInfo == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(myTaskInfo, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object queryTaskStatus(int i, @NotNull Continuation<? super BaseResponse<AIPhotoDetailResource>> continuation) {
        APICall<AIPhotoDetailResource> aPICallQueryTaskStatus = communityApiService.queryTaskStatus(i);
        if (aPICallQueryTaskStatus == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(aPICallQueryTaskStatus, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object getInspirationList(@Nullable String str, @NotNull Continuation<? super BaseResponse<InspirationResource>> continuation) {
        APICall<InspirationResource> inspirationList = communityApiService.getInspirationList(str);
        if (inspirationList == null) {
            return null;
        }
        Object objExecuteImplUseFailServMessage = MtopResponseExtensionsKt.executeImplUseFailServMessage(inspirationList, continuation);
        return objExecuteImplUseFailServMessage == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImplUseFailServMessage : (BaseResponse) objExecuteImplUseFailServMessage;
    }

    @Nullable
    public final Object getAIRealDetail(@Nullable String str, @Nullable String str2, @NotNull Continuation<? super BaseResponse<AIPhotoDetailResource>> continuation) {
        APICall<AIPhotoDetailResource> aIRealDetail = communityApiService.getAIRealDetail(str, str2);
        if (aIRealDetail == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(aIRealDetail, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object getResidualTimes(int i, @NotNull Continuation<? super BaseResponse<ResidualTimes>> continuation) {
        APICall<ResidualTimes> residualTimes = communityApiService.getResidualTimes(i);
        if (residualTimes == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(residualTimes, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object getAiPhotoTasks(int i, int i2, @NotNull Continuation<? super BaseResponse<AIPhotoTasks>> continuation) {
        APICall<AIPhotoTasks> aiPhotoTasks = communityApiService.getAiPhotoTasks(i, i2);
        if (aiPhotoTasks == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(aiPhotoTasks, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object regenerateAiPhoto(int i, @NotNull Continuation<? super BaseResponse<AIPhotoDetailResource>> continuation) {
        APICall<AIPhotoDetailResource> aPICallRegenerateAiPhoto = communityApiService.regenerateAiPhoto(i);
        if (aPICallRegenerateAiPhoto == null) {
            return null;
        }
        Object objExecuteImplUseFailServMessage = MtopResponseExtensionsKt.executeImplUseFailServMessage(aPICallRegenerateAiPhoto, continuation);
        return objExecuteImplUseFailServMessage == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImplUseFailServMessage : (BaseResponse) objExecuteImplUseFailServMessage;
    }

    @Nullable
    public final Object oneKeyCertificate(@NotNull Continuation<? super BaseResponse<CertificateResult>> continuation) {
        APICall<CertificateResult> aPICallOneKeyCertificate = communityApiService.oneKeyCertificate();
        if (aPICallOneKeyCertificate == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(aPICallOneKeyCertificate, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object getPartnerSquareBackground(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Continuation<? super BaseResponse<PartnerSquareBgResourceCode>> continuation) {
        APICall<PartnerSquareBgResourceCode> partnerSquareBackground = communityApiService.getPartnerSquareBackground(str, str2, str3);
        if (partnerSquareBackground == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(partnerSquareBackground, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object getPartnerSquareBanner(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Continuation<? super BaseResponse<PartnerSquareBannerResourceCode>> continuation) {
        APICall<PartnerSquareBannerResourceCode> partnerSquareBanner = communityApiService.getPartnerSquareBanner(str, str2, str3);
        if (partnerSquareBanner == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(partnerSquareBanner, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object voteForPost(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super BaseResponse<VoteResult>> continuation) {
        APICall<VoteResult> aPICallVoteForPost = communityApiService.voteForPost(str, str2);
        if (aPICallVoteForPost == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(aPICallVoteForPost, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object purchaseTicket(@NotNull String str, int i, long j, @NotNull Continuation<? super BaseResponse<PurchaseTicketResult>> continuation) {
        APICall<PurchaseTicketResult> aPICallPurchaseTicket = communityApiService.purchaseTicket(str, i, j);
        if (aPICallPurchaseTicket == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(aPICallPurchaseTicket, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object getVoteRankPage(@NotNull String str, int i, int i2, @NotNull Continuation<? super BaseResponse<VoteRankResponse>> continuation) {
        APICall<VoteRankResponse> voteRankPage = communityApiService.getVoteRankPage(str, i, i2);
        if (voteRankPage == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(voteRankPage, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object getUserVoteOptionBest(@NotNull String str, long j, long j2, long j3, @NotNull Continuation<? super BaseResponse<VoteOptionBestResponse>> continuation) {
        APICall<VoteOptionBestResponse> userVoteOptionBest = communityApiService.getUserVoteOptionBest(str, j, j2, j3);
        if (userVoteOptionBest == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(userVoteOptionBest, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }
}
