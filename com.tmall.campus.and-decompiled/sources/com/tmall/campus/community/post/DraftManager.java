package com.tmall.campus.community.post;

import android.content.Context;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.widget.EditText;
import com.alibaba.fastjson.JSON;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.login4android.broadcast.LoginAction;
import com.tmall.campus.community.post.bean.SelectedTopic;
import com.tmall.campus.community.post.bean.TradePostDraft;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.FileUtils;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DraftManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001f\u0010\fJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, m86443d2 = {"Lcom/tmall/campus/community/post/DraftManager;", "", "Lcom/tmall/campus/community/post/bean/TradePostDraft;", "draft", "", "keepDraft", "(Lcom/tmall/campus/community/post/bean/TradePostDraft;)V", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "applyDraft", "(Landroid/content/Context;)Lcom/tmall/campus/community/post/bean/TradePostDraft;", "cleanDraft", "()V", "", "content", "", "Lcom/tmall/campus/community/post/bean/SelectedTopic;", "topicList", "Landroid/widget/EditText;", "editText", "applyEditText", "(Ljava/lang/String;Ljava/util/List;Landroid/widget/EditText;)V", "files", "filterValidFile", "(Landroid/content/Context;Ljava/util/List;)Ljava/util/List;", "fileStr", "", "isFileValid", "(Landroid/content/Context;Ljava/lang/String;)Z", "postDraft", "Lcom/tmall/campus/community/post/bean/TradePostDraft;", "<init>", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nDraftManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DraftManager.kt\ncom/tmall/campus/community/post/DraftManager\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,106:1\n29#2:107\n1855#3,2:108\n*S KotlinDebug\n*F\n+ 1 DraftManager.kt\ncom/tmall/campus/community/post/DraftManager\n*L\n76#1:107\n92#1:108,2\n*E\n"})
public final class DraftManager {

    @NotNull
    public static final DraftManager INSTANCE = new DraftManager();

    @Nullable
    public static TradePostDraft postDraft;

    static {
        UserCenter.INSTANCE.registerGlobalActionHandler(new Function2<LoginAction, Boolean, Unit>() { // from class: com.tmall.campus.community.post.DraftManager.1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(LoginAction loginAction, Boolean bool) {
                invoke(loginAction, bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull LoginAction action, boolean z) {
                Intrinsics.checkNotNullParameter(action, "action");
                if (action == LoginAction.NOTIFY_LOGOUT) {
                    DraftManager.INSTANCE.cleanDraft();
                }
            }
        });
    }

    public final void keepDraft(@NotNull TradePostDraft draft) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        postDraft = draft;
        KVPreferences.INSTANCE.put("trade_post_draft", JSON.toJSONString(draft));
    }

    @Nullable
    public final TradePostDraft applyDraft(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        TradePostDraft tradePostDraft = postDraft;
        if (tradePostDraft != null) {
            if (tradePostDraft == null) {
                return null;
            }
            List<String> paidFiles = tradePostDraft.getPaidFiles();
            if (paidFiles == null) {
                paidFiles = CollectionsKt__CollectionsKt.emptyList();
            }
            arrayList.addAll(paidFiles);
            List<String> paidFiles2 = tradePostDraft.getPaidFiles();
            if (paidFiles2 != null) {
                paidFiles2.clear();
            }
            List<String> paidFiles3 = tradePostDraft.getPaidFiles();
            if (paidFiles3 == null) {
                return tradePostDraft;
            }
            paidFiles3.addAll(INSTANCE.filterValidFile(context, arrayList));
            return tradePostDraft;
        }
        try {
            TradePostDraft tradePostDraft2 = (TradePostDraft) JSON.parseObject((String) KVPreferences.INSTANCE.get("trade_post_draft", ""), TradePostDraft.class);
            if (tradePostDraft2 == null) {
                return null;
            }
            List<String> paidFiles4 = tradePostDraft2.getPaidFiles();
            if (paidFiles4 == null) {
                paidFiles4 = CollectionsKt__CollectionsKt.emptyList();
            }
            arrayList.addAll(paidFiles4);
            List<String> paidFiles5 = tradePostDraft2.getPaidFiles();
            if (paidFiles5 != null) {
                paidFiles5.clear();
            }
            List<String> paidFiles6 = tradePostDraft2.getPaidFiles();
            if (paidFiles6 != null) {
                paidFiles6.addAll(INSTANCE.filterValidFile(context, arrayList));
            }
            return tradePostDraft2;
        } catch (Exception unused) {
            return null;
        }
    }

    public final List<String> filterValidFile(Context context, List<String> files) {
        ArrayList arrayList = new ArrayList();
        for (String str : files) {
            if (isFileValid(context, str)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public final boolean isFileValid(Context context, String fileStr) {
        FileUtils fileUtils = FileUtils.INSTANCE;
        if (fileUtils.isStringAValidUri(fileStr)) {
            Uri uri = Uri.parse(fileStr);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
            return fileUtils.isUriExist(context, uri);
        }
        return fileUtils.isFilePathExist(fileStr);
    }

    public final void cleanDraft() {
        postDraft = null;
        KVPreferences.INSTANCE.remove("trade_post_draft");
    }

    public final void applyEditText(@NotNull String content, @Nullable List<SelectedTopic> topicList, @NotNull EditText editText) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(editText, "editText");
        List<SelectedTopic> list = topicList;
        if (list == null || list.isEmpty()) {
            editText.setText(content);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(content);
        try {
            for (SelectedTopic selectedTopic : topicList) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(Resource.INSTANCE.getColor(R$color.ct_ai_warning)), selectedTopic.getIndexTriple().getFirst().intValue(), selectedTopic.getIndexTriple().getSecond().intValue(), 33);
            }
            editText.setText(spannableStringBuilder);
        } catch (Exception unused) {
            editText.setText(content);
        }
    }
}
