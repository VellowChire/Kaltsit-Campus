package com.tmall.campus.community.api;

import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.http.API;
import com.tmall.campus.apicenter.http.Field;
import com.tmall.campus.community.community.bean.CertificateResult;
import com.tmall.campus.community.community.bean.CommunityTabResourceCode;
import com.tmall.campus.community.community.bean.PartnerSquareBgResourceCode;
import com.tmall.campus.community.community.bean.VoteResult;
import com.tmall.campus.community.message.bean.CommentAndMentionResponse;
import com.tmall.campus.community.message.bean.FollowMessageInfo;
import com.tmall.campus.community.message.bean.PagingWrapperInfo;
import com.tmall.campus.community.message.bean.PraiseMessageInfo;
import com.tmall.campus.community.portrait.bean.AIPhotoDetailResource;
import com.tmall.campus.community.portrait.bean.AIPhotoTasks;
import com.tmall.campus.community.portrait.bean.InspirationResource;
import com.tmall.campus.community.portrait.bean.MyAITaskList;
import com.tmall.campus.community.portrait.bean.ResidualTimes;
import com.tmall.campus.community.post.bean.CommentDetailResult;
import com.tmall.campus.community.post.bean.PostTemplate;
import com.tmall.campus.community.post.bean.PublicOrDeleteResult;
import com.tmall.campus.community.post.bean.PublishResult;
import com.tmall.campus.community.post.bean.RecognizeResult;
import com.tmall.campus.community.post.bean.SendFlowerBoardInfo;
import com.tmall.campus.community.post.bean.TopicResourceCode;
import com.tmall.campus.community.topic.bean.PostCreateTopic;
import com.tmall.campus.community.topic.bean.PostHotTopic;
import com.tmall.campus.community.topic.bean.PurchaseTicketResult;
import com.tmall.campus.community.topic.bean.VoteOptionBestResponse;
import com.tmall.campus.community.topic.bean.VoteRankResponse;
import com.tmall.campus.p1499ui.bean.CommentOnResult;
import com.tmall.campus.p1499ui.bean.FindPartnerResourceCode;
import com.tmall.campus.p1499ui.bean.FollowedUserResponse;
import com.tmall.campus.p1499ui.bean.PartnerSquareBannerResourceCode;
import com.tmall.campus.p1499ui.bean.PostAttentionStatus;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.bean.PostVoteStatus;
import com.tmall.campus.p1499ui.bean.PurchasePostInfo;
import com.tmall.campus.p1499ui.bean.RecommendUserInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommunityApiService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000¬\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002H'¢\u0006\u0004\b\u0004\u0010\u0005Jg\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u00022\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010\n\u001a\u00020\u00062\b\b\u0001\u0010\u000b\u001a\u00020\u00062\b\b\u0001\u0010\f\u001a\u00020\u00062\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\rH'¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u00022\b\b\u0001\u0010\u0013\u001a\u00020\bH'¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u00022\b\b\u0001\u0010\u0013\u001a\u00020\bH'¢\u0006\u0004\b\u0017\u0010\u0016J\u0081\u0002\u0010,\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010+\u0018\u00010\u00022\b\b\u0001\u0010\u0018\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\b2\n\b\u0001\u0010\u0019\u001a\u0004\u0018\u00010\b2\n\b\u0001\u0010\u001a\u001a\u0004\u0018\u00010\r2\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\r2\b\b\u0001\u0010\u001c\u001a\u00020\r2\n\b\u0001\u0010\u001d\u001a\u0004\u0018\u00010\r2\n\b\u0001\u0010\u001e\u001a\u0004\u0018\u00010\b2\n\b\u0001\u0010\u001f\u001a\u0004\u0018\u00010\r2\n\b\u0001\u0010!\u001a\u0004\u0018\u00010 2\b\b\u0001\u0010\"\u001a\u00020\r2\n\b\u0001\u0010#\u001a\u0004\u0018\u00010\r2\n\b\u0001\u0010$\u001a\u0004\u0018\u00010\r2\n\b\u0001\u0010%\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0001\u0010&\u001a\u0004\u0018\u00010\r2\n\b\u0001\u0010'\u001a\u0004\u0018\u00010\r2\n\b\u0001\u0010(\u001a\u0004\u0018\u00010\r2\n\b\u0001\u0010)\u001a\u0004\u0018\u00010 2\n\b\u0001\u0010*\u001a\u0004\u0018\u00010\rH'¢\u0006\u0004\b,\u0010-J[\u0010/\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010+\u0018\u00010\u00022\b\b\u0001\u0010\u0018\u001a\u00020\u00062\b\b\u0001\u0010.\u001a\u00020\b2\n\b\u0001\u0010\u001e\u001a\u0004\u0018\u00010\b2\n\b\u0001\u0010!\u001a\u0004\u0018\u00010 2\b\b\u0001\u0010\"\u001a\u00020\r2\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\rH'¢\u0006\u0004\b/\u00100J\u0019\u00101\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0002H'¢\u0006\u0004\b1\u0010\u0005J/\u00104\u001a\f\u0012\u0006\u0012\u0004\u0018\u000103\u0018\u00010\u00022\b\b\u0001\u0010\u000b\u001a\u00020\u00062\n\b\u0003\u00102\u001a\u0004\u0018\u00010\rH'¢\u0006\u0004\b4\u00105J3\u00108\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u000207\u0018\u000106\u0018\u00010\u00022\b\b\u0001\u0010\n\u001a\u00020\u00062\b\b\u0001\u0010\u000b\u001a\u00020\u0006H'¢\u0006\u0004\b8\u00109J?\u0010<\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020;\u0018\u000106\u0018\u00010\u00022\b\b\u0001\u0010\n\u001a\u00020\u00062\b\b\u0001\u0010\u000b\u001a\u00020\u00062\n\b\u0001\u0010:\u001a\u0004\u0018\u00010\rH'¢\u0006\u0004\b<\u0010=JA\u0010@\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010?\u0018\u00010\u00022\b\b\u0001\u0010\u0013\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\u00062\b\b\u0001\u0010\u000b\u001a\u00020\u00062\b\b\u0001\u0010>\u001a\u00020 H'¢\u0006\u0004\b@\u0010AJA\u0010D\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u00022\b\b\u0001\u0010B\u001a\u00020\b2\b\b\u0001\u0010\u0018\u001a\u00020\u00062\b\b\u0001\u0010C\u001a\u00020\u00062\b\b\u0001\u0010\"\u001a\u00020\rH'¢\u0006\u0004\bD\u0010EJ#\u0010G\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u00022\b\b\u0001\u0010F\u001a\u00020\bH'¢\u0006\u0004\bG\u0010\u0016Jy\u0010L\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010K\u0018\u00010\u00022\b\b\u0001\u0010B\u001a\u00020\b2\b\b\u0001\u0010\u0018\u001a\u00020\u00062\b\b\u0001\u0010H\u001a\u00020\b2\b\b\u0001\u0010I\u001a\u00020\b2\b\b\u0001\u0010\u001c\u001a\u00020\r2\b\b\u0001\u0010\"\u001a\u00020\r2\n\b\u0003\u0010J\u001a\u0004\u0018\u00010\r2\n\b\u0003\u0010'\u001a\u0004\u0018\u00010\r2\n\b\u0003\u0010*\u001a\u0004\u0018\u00010\rH'¢\u0006\u0004\bL\u0010MJµ\u0001\u0010P\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010+\u0018\u00010\u00022\b\b\u0001\u0010\u0018\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\b2\n\b\u0001\u0010\u0019\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010N\u001a\u00020\r2\b\b\u0001\u0010O\u001a\u00020\b2\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\r2\b\b\u0001\u0010\u001c\u001a\u00020\r2\n\b\u0001\u0010\u001d\u001a\u0004\u0018\u00010\r2\n\b\u0001\u0010\u001e\u001a\u0004\u0018\u00010\b2\n\b\u0001\u0010\u001f\u001a\u0004\u0018\u00010\r2\n\b\u0001\u0010!\u001a\u0004\u0018\u00010 2\b\b\u0001\u0010\"\u001a\u00020\r2\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0001\u0010'\u001a\u0004\u0018\u00010\rH'¢\u0006\u0004\bP\u0010QJA\u0010S\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010R\u0018\u00010\u00022\b\b\u0001\u0010\u0013\u001a\u00020\b2\b\b\u0001\u0010H\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\u00062\b\b\u0001\u0010\u000b\u001a\u00020\u0006H'¢\u0006\u0004\bS\u0010TJ\u0019\u0010U\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0002H'¢\u0006\u0004\bU\u0010\u0005JC\u0010Y\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010X\u0018\u00010\u00022\b\b\u0001\u0010\n\u001a\u00020\u00062\b\b\u0001\u0010\u000b\u001a\u00020\u00062\b\b\u0001\u0010V\u001a\u00020\r2\n\b\u0001\u0010W\u001a\u0004\u0018\u00010\rH'¢\u0006\u0004\bY\u0010ZJ-\u0010]\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\\\u0018\u00010\u00022\b\b\u0001\u0010[\u001a\u00020\r2\b\b\u0001\u0010W\u001a\u00020\rH'¢\u0006\u0004\b]\u0010^J£\u0001\u0010d\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010c\u0018\u00010\u00022\n\b\u0001\u0010:\u001a\u0004\u0018\u00010\r2\b\b\u0001\u0010[\u001a\u00020\r2\n\b\u0001\u0010\u001e\u001a\u0004\u0018\u00010\r2\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010_\u001a\u00020 2\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0001\u0010`\u001a\u0004\u0018\u00010\r2\b\b\u0001\u0010a\u001a\u00020 2\n\b\u0001\u0010b\u001a\u0004\u0018\u00010\rH'¢\u0006\u0004\bd\u0010eJO\u0010h\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010g\u0018\u00010\u00022\b\b\u0001\u0010\n\u001a\u00020\u00062\b\b\u0001\u0010\u000b\u001a\u00020\u00062\n\b\u0001\u0010:\u001a\u0004\u0018\u00010\r2\b\b\u0001\u0010f\u001a\u00020\r2\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\rH'¢\u0006\u0004\bh\u0010iJ#\u0010l\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010k\u0018\u00010\u00022\b\b\u0001\u0010j\u001a\u00020\rH'¢\u0006\u0004\bl\u0010mJ7\u0010r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010q\u0018\u00010\u00022\b\b\u0001\u0010n\u001a\u00020\r2\b\b\u0001\u0010o\u001a\u00020\r2\b\b\u0001\u0010p\u001a\u00020\rH'¢\u0006\u0004\br\u0010sJ7\u0010w\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010v\u0018\u00010\u00022\b\b\u0001\u0010\u0013\u001a\u00020\r2\b\b\u0001\u0010t\u001a\u00020\r2\b\b\u0001\u0010u\u001a\u00020\rH'¢\u0006\u0004\bw\u0010sJ\u0019\u0010x\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0002H'¢\u0006\u0004\bx\u0010\u0005JA\u0010z\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010y\u0018\u00010\u00022\b\b\u0001\u0010B\u001a\u00020\r2\b\b\u0001\u0010\u0018\u001a\u00020\r2\b\b\u0001\u0010\n\u001a\u00020\u00062\b\b\u0001\u0010\u000b\u001a\u00020\u0006H'¢\u0006\u0004\bz\u0010{J-\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010~\u0018\u00010\u00022\b\b\u0001\u0010|\u001a\u00020\r2\b\b\u0001\u0010}\u001a\u00020\rH'¢\u0006\u0004\b\u0011\u0010^J:\u0010\u0081\u0001\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010\u0080\u0001\u0018\u00010\u00022\b\b\u0001\u0010|\u001a\u00020\r2\b\b\u0001\u0010}\u001a\u00020\r2\b\b\u0001\u0010\u007f\u001a\u00020\rH'¢\u0006\u0005\b\u0081\u0001\u0010sJ:\u0010\u0083\u0001\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010\u0082\u0001\u0018\u00010\u00022\b\b\u0001\u0010|\u001a\u00020\r2\b\b\u0001\u0010}\u001a\u00020\r2\b\b\u0001\u0010\u007f\u001a\u00020\rH'¢\u0006\u0005\b\u0083\u0001\u0010sJ'\u0010\u0086\u0001\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010\u0085\u0001\u0018\u00010\u00022\t\b\u0001\u0010\u0084\u0001\u001a\u00020\rH'¢\u0006\u0005\b\u0086\u0001\u0010mJ>\u0010\u008a\u0001\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010\u0089\u0001\u0018\u00010\u00022\t\b\u0001\u0010\u0087\u0001\u001a\u00020\u00062\t\b\u0001\u0010\u0084\u0001\u001a\u00020\r2\t\b\u0001\u0010\u0088\u0001\u001a\u00020\u0006H'¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u001c\u0010\u008d\u0001\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010\u008c\u0001\u0018\u00010\u0002H'¢\u0006\u0005\b\u008d\u0001\u0010\u0005J(\u0010\u008f\u0001\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010\u0089\u0001\u0018\u00010\u00022\t\b\u0001\u0010\u008e\u0001\u001a\u00020\u0006H'¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J(\u0010\u0092\u0001\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010\u0091\u0001\u0018\u00010\u00022\n\b\u0001\u0010:\u001a\u0004\u0018\u00010\rH'¢\u0006\u0005\b\u0092\u0001\u0010mJ5\u0010\u0093\u0001\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010\u0089\u0001\u0018\u00010\u00022\n\b\u0001\u0010:\u001a\u0004\u0018\u00010\r2\u000b\b\u0001\u0010\u008e\u0001\u001a\u0004\u0018\u00010\rH'¢\u0006\u0005\b\u0093\u0001\u0010^J(\u0010\u0095\u0001\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010\u0094\u0001\u0018\u00010\u00022\t\b\u0001\u0010\u0087\u0001\u001a\u00020\u0006H'¢\u0006\u0006\b\u0095\u0001\u0010\u0090\u0001J0\u0010\u0097\u0001\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010\u0096\u0001\u0018\u00010\u00022\b\b\u0001\u0010\n\u001a\u00020\u00062\b\b\u0001\u0010\u000b\u001a\u00020\u0006H'¢\u0006\u0005\b\u0097\u0001\u00109J(\u0010\u0098\u0001\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010\u0089\u0001\u0018\u00010\u00022\t\b\u0001\u0010\u008e\u0001\u001a\u00020\u0006H'¢\u0006\u0006\b\u0098\u0001\u0010\u0090\u0001J\u001c\u0010\u009a\u0001\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010\u0099\u0001\u0018\u00010\u0002H'¢\u0006\u0005\b\u009a\u0001\u0010\u0005J4\u0010\u009c\u0001\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010\u009b\u0001\u0018\u00010\u00022\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\r2\n\b\u0001\u0010\"\u001a\u0004\u0018\u00010\rH'¢\u0006\u0005\b\u009c\u0001\u0010^J2\u0010\u009e\u0001\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010\u009d\u0001\u0018\u00010\u00022\n\b\u0001\u0010t\u001a\u0004\u0018\u00010\r2\b\b\u0001\u0010u\u001a\u00020\rH'¢\u0006\u0005\b\u009e\u0001\u0010^J=\u0010¢\u0001\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010¡\u0001\u0018\u00010\u00022\t\b\u0001\u0010\u009f\u0001\u001a\u00020\r2\t\b\u0001\u0010 \u0001\u001a\u00020\u00062\b\b\u0001\u0010t\u001a\u00020\bH'¢\u0006\u0006\b¢\u0001\u0010£\u0001J;\u0010¥\u0001\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010¤\u0001\u0018\u00010\u00022\b\b\u0001\u0010t\u001a\u00020\r2\b\b\u0001\u0010\n\u001a\u00020\u00062\b\b\u0001\u0010\u000b\u001a\u00020\u0006H'¢\u0006\u0006\b¥\u0001\u0010¦\u0001JG\u0010ª\u0001\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010©\u0001\u0018\u00010\u00022\t\b\u0001\u0010§\u0001\u001a\u00020\r2\b\b\u0001\u0010t\u001a\u00020\b2\b\b\u0001\u0010[\u001a\u00020\b2\t\b\u0001\u0010¨\u0001\u001a\u00020\bH'¢\u0006\u0006\bª\u0001\u0010«\u0001¨\u0006¬\u0001"}, m86443d2 = {"Lcom/tmall/campus/community/api/CommunityApiService;", "", "Lcom/tmall/campus/apicenter/APICall;", "Lcom/tmall/campus/community/post/bean/PostTemplate;", "getTemplate", "()Lcom/tmall/campus/apicenter/APICall;", "", "category", "", "cityCode", "pageNum", "pageSize", "tabType", "", "pageCursor", "extra", "Lcom/tmall/campus/ui/bean/FindPartnerResourceCode;", "getCommunityTab", "(Ljava/lang/Integer;Ljava/lang/Long;IIILjava/lang/String;Ljava/lang/String;)Lcom/tmall/campus/apicenter/APICall;", "postId", "Lcom/tmall/campus/community/post/bean/PublicOrDeleteResult;", "deletePost", "(J)Lcom/tmall/campus/apicenter/APICall;", "makePostPublic", "bizType", "subCategory", "threeLevelClassification", "title", "content", "ossKeys", "campusAreaId", "topicTags", "", "sameCampusVisible", "idempotentId", "vote", "linkTags", "aiPhotoStyleId", "paidContent", "mediaListStr", "audioMediaInfoStr", "isVoicePost", "mentionList", "Lcom/tmall/campus/community/post/bean/PublishResult;", "publishCustomPost", "(IJLjava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/tmall/campus/apicenter/APICall;", "templateId", "publishSystemPost", "(IJLjava/lang/Long;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)Lcom/tmall/campus/apicenter/APICall;", "checkCommunityTabVisible", "cursor", "Lcom/tmall/campus/community/message/bean/CommentAndMentionResponse;", "getReceivedCommentAndMention", "(ILjava/lang/String;)Lcom/tmall/campus/apicenter/APICall;", "Lcom/tmall/campus/community/message/bean/PagingWrapperInfo;", "Lcom/tmall/campus/community/message/bean/PraiseMessageInfo;", "getReceivePraises", "(II)Lcom/tmall/campus/apicenter/APICall;", "havanaId", "Lcom/tmall/campus/community/message/bean/FollowMessageInfo;", "getReceiveFollow", "(IILjava/lang/String;)Lcom/tmall/campus/apicenter/APICall;", "removeTopicTag", "Lcom/tmall/campus/ui/bean/PostInfo;", "getPostDetail", "(JIIZ)Lcom/tmall/campus/apicenter/APICall;", "bizId", "praiseType", "praise", "(JIILjava/lang/String;)Lcom/tmall/campus/apicenter/APICall;", "commentId", "deleteComment", "parentCommentId", "refCommentId", "mediaType", "Lcom/tmall/campus/ui/bean/CommentOnResult;", "commentOn", "(JIJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/tmall/campus/apicenter/APICall;", "aiKeywords", "aiCategory", "publishAIPost", "(IJLjava/lang/Long;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/tmall/campus/apicenter/APICall;", "Lcom/tmall/campus/community/post/bean/CommentDetailResult;", "getCommentDetails", "(JJII)Lcom/tmall/campus/apicenter/APICall;", "getAISwitch", "queryType", "topicName", "Lcom/tmall/campus/community/topic/bean/PostHotTopic;", "getTopicMore", "(IILjava/lang/String;Ljava/lang/String;)Lcom/tmall/campus/apicenter/APICall;", "topicId", "Lcom/tmall/campus/community/topic/bean/PostCreateTopic;", "createNewTopic", "(Ljava/lang/String;Ljava/lang/String;)Lcom/tmall/campus/apicenter/APICall;", "validPv", "actType", "queryPost", "actParam", "Lcom/tmall/campus/community/post/bean/TopicResourceCode;", "getTopicDetail", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)Lcom/tmall/campus/apicenter/APICall;", "followedType", "Lcom/tmall/campus/ui/bean/FollowedUserResponse;", "getFollowOrFans", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/tmall/campus/apicenter/APICall;", "recommendType", "Lcom/tmall/campus/ui/bean/RecommendUserInfo;", "getRecommendUser", "(Ljava/lang/String;)Lcom/tmall/campus/apicenter/APICall;", "tgtHavanaId", "followType", "scene", "Lcom/tmall/campus/ui/bean/PostAttentionStatus;", "postAttention", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/tmall/campus/apicenter/APICall;", "voteId", "voteOptionId", "Lcom/tmall/campus/ui/bean/PostVoteStatus;", "postVote", "updateActiveTime", "Lcom/tmall/campus/community/post/bean/SendFlowerBoardInfo;", "getSendFlowerBoard", "(Ljava/lang/String;Ljava/lang/String;II)Lcom/tmall/campus/apicenter/APICall;", "resourceId", "resourceFrameId", "Lcom/tmall/campus/community/community/bean/CommunityTabResourceCode;", "campusId", "Lcom/tmall/campus/community/community/bean/PartnerSquareBgResourceCode;", "getPartnerSquareBackground", "Lcom/tmall/campus/ui/bean/PartnerSquareBannerResourceCode;", "getPartnerSquareBanner", "ossKey", "Lcom/tmall/campus/community/post/bean/RecognizeResult;", "recognizeFace", "styleId", "gender", "Lcom/tmall/campus/community/portrait/bean/AIPhotoDetailResource;", "createAITask", "(ILjava/lang/String;I)Lcom/tmall/campus/apicenter/APICall;", "Lcom/tmall/campus/community/portrait/bean/MyAITaskList;", "getMyTaskInfo", "taskId", "queryTaskStatus", "(I)Lcom/tmall/campus/apicenter/APICall;", "Lcom/tmall/campus/community/portrait/bean/InspirationResource;", "getInspirationList", "getAIRealDetail", "Lcom/tmall/campus/community/portrait/bean/ResidualTimes;", "getResidualTimes", "Lcom/tmall/campus/community/portrait/bean/AIPhotoTasks;", "getAiPhotoTasks", "regenerateAiPhoto", "Lcom/tmall/campus/community/community/bean/CertificateResult;", "oneKeyCertificate", "Lcom/tmall/campus/ui/bean/PurchasePostInfo;", "purchasePost", "Lcom/tmall/campus/community/community/bean/VoteResult;", "voteForPost", "idempotent", "num", "Lcom/tmall/campus/community/topic/bean/PurchaseTicketResult;", "purchaseTicket", "(Ljava/lang/String;IJ)Lcom/tmall/campus/apicenter/APICall;", "Lcom/tmall/campus/community/topic/bean/VoteRankResponse;", "getVoteRankPage", "(Ljava/lang/String;II)Lcom/tmall/campus/apicenter/APICall;", "ownerId", "actStageIdx", "Lcom/tmall/campus/community/topic/bean/VoteOptionBestResponse;", "getUserVoteOptionBest", "(Ljava/lang/String;JJJ)Lcom/tmall/campus/apicenter/APICall;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public interface CommunityApiService {
    @API(value = "mtop.tmall.campus.content.post.tab.switch.get", version = "1.0")
    @Nullable
    APICall<PublicOrDeleteResult> checkCommunityTabVisible();

    @API(value = "mtop.tmall.campus.content.comment", version = "1.0")
    @Nullable
    APICall<CommentOnResult> commentOn(@Field("bizId") long bizId, @Field("bizType") int bizType, @Field("parentCommentId") long parentCommentId, @Field("refCommentId") long refCommentId, @Field("content") @NotNull String content, @Field("idempotentId") @NotNull String idempotentId, @Field("mediaType") @Nullable String mediaType, @Field("mediaListStr") @Nullable String mediaListStr, @Field("mentionList") @Nullable String mentionList);

    @API(value = "mtop.tmall.campus.content.ai.inspriation.photo.task.create", version = "1.0")
    @Nullable
    APICall<AIPhotoDetailResource> createAITask(@Field("styleId") int styleId, @Field("ossKey") @NotNull String ossKey, @Field("gender") int gender);

    @API(value = "mtop.tmall.campus.content.post.topic.new.create", version = "1.0")
    @Nullable
    APICall<PostCreateTopic> createNewTopic(@Field("topicId") @NotNull String topicId, @Field("topicName") @NotNull String topicName);

    @API(value = "mtop.tmall.campus.content.comment.delete", version = "1.0")
    @Nullable
    APICall<PublicOrDeleteResult> deleteComment(@Field("commentId") long commentId);

    @API(value = "mtop.tmall.campus.content.post.delete", version = "1.0")
    @Nullable
    APICall<PublicOrDeleteResult> deletePost(@Field("postId") long postId);

    @API(value = "mtop.tmall.campus.content.ai.inspriation.photo.mytask.get", version = "1.0")
    @Nullable
    APICall<AIPhotoDetailResource> getAIRealDetail(@Field("havanaId") @Nullable String havanaId, @Field("taskId") @Nullable String taskId);

    @API(value = "mtop.tmall.campus.content.post.ai.switch.get", version = "1.0")
    @Nullable
    APICall<PublicOrDeleteResult> getAISwitch();

    @API(value = "mtop.tmall.campus.content.ai.inspriation.photo.mytasks.get", version = "1.0")
    @Nullable
    APICall<AIPhotoTasks> getAiPhotoTasks(@Field("pageNum") int pageNum, @Field("pageSize") int pageSize);

    @API(value = "mtop.tmall.campus.content.sub.comment.list.get", version = "1.0")
    @Nullable
    APICall<CommentDetailResult> getCommentDetails(@Field("postId") long postId, @Field("parentCommentId") long parentCommentId, @Field("pageNum") int pageNum, @Field("pageSize") int pageSize);

    @API(value = "mtop.tmall.campus.content.post.tab.get", version = "1.0")
    @Nullable
    APICall<FindPartnerResourceCode> getCommunityTab(@Field("category") @Nullable Integer category, @Field("cityCode") @Nullable Long cityCode, @Field("pageNum") int pageNum, @Field("pageSize") int pageSize, @Field("tabType") int tabType, @Field("pageCursor") @Nullable String pageCursor, @Field("extra") @Nullable String extra);

    @API(value = "mtop.tmall.campus.guide.delivering.recall.general.data.query", version = "1.0")
    @Nullable
    APICall<CommunityTabResourceCode> getCommunityTab(@Field("resourceId") @NotNull String resourceId, @Field("resourceFrameId") @NotNull String resourceFrameId);

    @API(value = "mtop.tmall.campus.content.follow.followed.user.get", version = "1.0")
    @Nullable
    APICall<FollowedUserResponse> getFollowOrFans(@Field("pageNum") int pageNum, @Field("pageSize") int pageSize, @Field("havanaId") @Nullable String havanaId, @Field("followedType") @NotNull String followedType, @Field("pageCursor") @Nullable String pageCursor);

    @API(value = "mtop.tmall.campus.content.ai.inspriation.config.displayitems.get", version = "1.0")
    @Nullable
    APICall<InspirationResource> getInspirationList(@Field("havanaId") @Nullable String havanaId);

    @API(value = "mtop.tmall.campus.content.ai.inspriation.photo.mytask.prompt.get", version = "1.0")
    @Nullable
    APICall<MyAITaskList> getMyTaskInfo();

    @API(value = "mtop.tmall.campus.guide.delivering.recall.general.data.query", version = "1.0")
    @Nullable
    APICall<PartnerSquareBgResourceCode> getPartnerSquareBackground(@Field("resourceId") @NotNull String resourceId, @Field("resourceFrameId") @NotNull String resourceFrameId, @Field("campusId") @NotNull String campusId);

    @API(value = "mtop.tmall.campus.guide.delivering.recall.general.data.query", version = "1.0")
    @Nullable
    APICall<PartnerSquareBannerResourceCode> getPartnerSquareBanner(@Field("resourceId") @NotNull String resourceId, @Field("resourceFrameId") @NotNull String resourceFrameId, @Field("campusId") @NotNull String campusId);

    @API(value = "mtop.tmall.campus.content.post.detail.get", version = "1.0")
    @Nullable
    APICall<PostInfo> getPostDetail(@Field("postId") long postId, @Field("pageNum") int pageNum, @Field("pageSize") int pageSize, @Field("removeTopicTag") boolean removeTopicTag);

    @API(value = "mtop.tmall.campus.content.follow.recevice.get", version = "1.0")
    @Nullable
    APICall<PagingWrapperInfo<FollowMessageInfo>> getReceiveFollow(@Field("pageNum") int pageNum, @Field("pageSize") int pageSize, @Field("havanaId") @Nullable String havanaId);

    @API(value = "mtop.tmall.campus.content.receive.praise.get", version = "1.0")
    @Nullable
    APICall<PagingWrapperInfo<PraiseMessageInfo>> getReceivePraises(@Field("pageNum") int pageNum, @Field("pageSize") int pageSize);

    @API(value = "mtop.tmall.campus.content.mention.received", version = "1.0")
    @Nullable
    APICall<CommentAndMentionResponse> getReceivedCommentAndMention(@Field("pageSize") int pageSize, @Field("cursor") @Nullable String cursor);

    @API(value = "mtop.tmall.campus.content.recommend.user.get", version = "1.0")
    @Nullable
    APICall<RecommendUserInfo> getRecommendUser(@Field("recommendType") @NotNull String recommendType);

    @API(value = "mtop.tmall.campus.content.ai.inspriation.photo.leftusetimes.get", version = "1.0")
    @Nullable
    APICall<ResidualTimes> getResidualTimes(@Field("styleId") int styleId);

    @API(value = "mtop.tmall.campus.content.point.leaderboard.get", version = "1.0")
    @Nullable
    APICall<SendFlowerBoardInfo> getSendFlowerBoard(@Field("bizId") @NotNull String bizId, @Field("bizType") @NotNull String bizType, @Field("pageNum") int pageNum, @Field("pageSize") int pageSize);

    @API(value = "mtop.tmall.campus.content.post.template.get", version = "1.0")
    @Nullable
    APICall<PostTemplate> getTemplate();

    @API(value = "mtop.tmall.campus.content.post.topic.detail.get", version = "1.0")
    @Nullable
    APICall<TopicResourceCode> getTopicDetail(@Field("havanaId") @Nullable String havanaId, @Field("topicId") @NotNull String topicId, @Field("campusAreaId") @Nullable String campusAreaId, @Field("cityCode") @Nullable Long cityCode, @Field("pageNum") @Nullable Integer pageNum, @Field("pageSize") @Nullable Integer pageSize, @Field("validPv") boolean validPv, @Field("pageCursor") @Nullable String pageCursor, @Field("extra") @Nullable String extra, @Field("actType") @Nullable String actType, @Field("queryPost") boolean queryPost, @Field("actParam") @Nullable String actParam);

    @API(value = "mtop.tmall.campus.content.post.topic.more.get", version = "1.0")
    @Nullable
    APICall<PostHotTopic> getTopicMore(@Field("pageNum") int pageNum, @Field("pageSize") int pageSize, @Field("queryType") @NotNull String queryType, @Field("topicName") @Nullable String topicName);

    @API(value = "mtop.tmall.campus.content.topic.act.vote.option.best", version = "1.0")
    @Nullable
    APICall<VoteOptionBestResponse> getUserVoteOptionBest(@Field("ownerId") @NotNull String ownerId, @Field("voteId") long voteId, @Field("topicId") long topicId, @Field("actStageIdx") long actStageIdx);

    @API(value = "mtop.tmall.campus.content.topic.act.vote.rank.page", version = "1.0")
    @Nullable
    APICall<VoteRankResponse> getVoteRankPage(@Field("voteId") @NotNull String voteId, @Field("pageNum") int pageNum, @Field("pageSize") int pageSize);

    @API(value = "mtop.tmall.campus.content.post.team.publicity", version = "1.0")
    @Nullable
    APICall<PublicOrDeleteResult> makePostPublic(@Field("postId") long postId);

    @API(value = "mtop.tmall.campus.content.user.invitation.onekey.authenticate", version = "1.0")
    @Nullable
    APICall<CertificateResult> oneKeyCertificate();

    @API(value = "mtop.tmall.campus.content.follow.user", version = "1.0")
    @Nullable
    APICall<PostAttentionStatus> postAttention(@Field("tgtHavanaId") @NotNull String tgtHavanaId, @Field("followType") @NotNull String followType, @Field("scene") @NotNull String scene);

    @API(value = "mtop.tmall.campus.content.vote", version = "1.0")
    @Nullable
    APICall<PostVoteStatus> postVote(@Field("postId") @NotNull String postId, @Field("voteId") @NotNull String voteId, @Field("voteOptionId") @NotNull String voteOptionId);

    @API(value = "mtop.tmall.campus.content.post.praise", version = "1.0")
    @Nullable
    APICall<PublicOrDeleteResult> praise(@Field("bizId") long bizId, @Field("bizType") int bizType, @Field("praiseType") int praiseType, @Field("idempotentId") @NotNull String idempotentId);

    @API(value = "mtop.tmall.campus.content.ai.post.publish", version = "1.0")
    @Nullable
    APICall<PublishResult> publishAIPost(@Field("bizType") int bizType, @Field("category") long category, @Field("subCategory") @Nullable Long subCategory, @Field("aiKeywords") @NotNull String aiKeywords, @Field("aiCategory") long aiCategory, @Field("title") @Nullable String title, @Field("content") @NotNull String content, @Field("ossKeys") @Nullable String ossKeys, @Field("campusAreaId") @Nullable Long campusAreaId, @Field("topicTags") @Nullable String topicTags, @Field("sameCampusVisible") @Nullable Boolean sameCampusVisible, @Field("idempotentId") @NotNull String idempotentId, @Field("extra") @Nullable String extra, @Field("mediaListStr") @Nullable String mediaListStr);

    @API(method = "POST", value = "mtop.tmall.campus.content.custom.post.publish", version = "1.0")
    @Nullable
    APICall<PublishResult> publishCustomPost(@Field("bizType") int bizType, @Field("category") long category, @Field("subCategory") @Nullable Long subCategory, @Field("threeLevelClassification") @Nullable String threeLevelClassification, @Field("title") @Nullable String title, @Field("content") @NotNull String content, @Field("ossKeys") @Nullable String ossKeys, @Field("campusAreaId") @Nullable Long campusAreaId, @Field("topicTags") @Nullable String topicTags, @Field("sameCampusVisible") @Nullable Boolean sameCampusVisible, @Field("idempotentId") @NotNull String idempotentId, @Field("vote") @Nullable String vote, @Field("linkTags") @Nullable String linkTags, @Field("aiPhotoStyleId") @Nullable Integer aiPhotoStyleId, @Field("extra") @Nullable String extra, @Field("paidContent") @Nullable String paidContent, @Field("mediaListStr") @Nullable String mediaListStr, @Field("audioMediaInfoStr") @Nullable String audioMediaInfoStr, @Field("isVoicePost") @Nullable Boolean isVoicePost, @Field("mentionList") @Nullable String mentionList);

    @API(method = "POST", value = "mtop.tmall.campus.content.system.post.publish", version = "1.0")
    @Nullable
    APICall<PublishResult> publishSystemPost(@Field("bizType") int bizType, @Field("templateId") long templateId, @Field("campusAreaId") @Nullable Long campusAreaId, @Field("sameCampusVisible") @Nullable Boolean sameCampusVisible, @Field("idempotentId") @NotNull String idempotentId, @Field("extra") @Nullable String extra);

    @API(value = "mtop.tmall.campus.content.post.paid", version = "1.0")
    @Nullable
    APICall<PurchasePostInfo> purchasePost(@Field("postId") @Nullable String postId, @Field("idempotentId") @Nullable String idempotentId);

    @API(value = "mtop.tmall.campus.content.topic.act.vote.ticket.purchase", version = "1.0")
    @Nullable
    APICall<PurchaseTicketResult> purchaseTicket(@Field("idempotent") @NotNull String idempotent, @Field("num") int num, @Field("voteId") long voteId);

    @API(value = "mtop.tmall.campus.content.ai.inspriation.photo.mytask.get", version = "1.0")
    @Nullable
    APICall<AIPhotoDetailResource> queryTaskStatus(@Field("taskId") int taskId);

    @API(value = "mtop.tmall.campus.content.face.recognize", version = "1.0")
    @Nullable
    APICall<RecognizeResult> recognizeFace(@Field("ossKey") @NotNull String ossKey);

    @API(value = "mtop.tmall.campus.content.ai.inspriation.photo.task.regenerate", version = "1.0")
    @Nullable
    APICall<AIPhotoDetailResource> regenerateAiPhoto(@Field("taskId") int taskId);

    @API(value = "mtop.tmall.campus.member.user.activetime.update", version = "1.0")
    @Nullable
    APICall<PublicOrDeleteResult> updateActiveTime();

    @API(value = "mtop.tmall.campus.content.topic.act.vote", version = "1.0")
    @Nullable
    APICall<VoteResult> voteForPost(@Field("voteId") @Nullable String voteId, @Field("voteOptionId") @NotNull String voteOptionId);
}
