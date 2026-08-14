package com.tmall.common.community;

import android.R;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.alibaba.fastjson.JSON;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.ultron.datamodel.imp.DMRequester;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.common.MUSConstants;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.base.BaseDialogFragment;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.community.CommunityUIUtils;
import com.tmall.campus.utils.DialogSoftKeyBoardHelper;
import com.tmall.campus.utils.SoftKeyBoardHelper;
import com.tmall.campus.utils.extensions.StringExtensionsKt;
import com.tmall.campus.utils.p1502kv.CommentKVPreferences;
import com.tmall.common.community.mention.MentionItemParam;
import com.tmall.common.community.mention.MentionManager;
import com.tmall.common.community.mention.MentionUserInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: InputCommentDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 L2\u00020\u00012\u00020\u0002:\u0001LB\u0007¢\u0006\u0004\bK\u0010\u0005J\u000f\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0004\u0010\u0005Jb\u0010\u000f\u001a\u00020\u00002S\u0010\u000e\u001aO\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00030\u0006j\u0002`\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0005J\u000f\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0005J\u0015\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0013H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00032\u0006\u0010+\u001a\u00020%H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00032\u0006\u0010+\u001a\u00020%H\u0016¢\u0006\u0004\b.\u0010-J\u000f\u0010/\u001a\u00020\u0003H\u0016¢\u0006\u0004\b/\u0010\u0005J\u000f\u00100\u001a\u00020\u0003H\u0002¢\u0006\u0004\b0\u0010\u0005R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103Rg\u0010\u000e\u001aS\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006j\u0004\u0018\u0001`\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u00104R\u0018\u00105\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u00107\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00106R\u0018\u00108\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00106R\u0018\u00109\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010<\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u00106R(\u0010@\u001a\u0004\u0018\u00010>2\b\u0010?\u001a\u0004\u0018\u00010>8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR*\u0010E\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010D8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010J¨\u0006M"}, m86443d2 = {"Lcom/tmall/common/community/InputCommentDialog;", "Lcom/tmall/campus/ui/base/BaseDialogFragment;", "Lcom/tmall/campus/utils/SoftKeyBoardHelper$OnSoftKeyBoardChangeListener;", "", "initEditText", "()V", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "content", "voiceFilePath", "mentionList", "Lcom/tmall/common/community/OnDismissListener;", "onDismissListener", "setOnDismissListener", "(Lkotlin/jvm/functions/Function3;)Lcom/tmall/common/community/InputCommentDialog;", WeexContainerFragment.KEY_INIT_DATA, "initView", "", "enabled", "setMentionEnabled", "(Z)V", "getMentionUsersCacheKey", "()Ljava/lang/String;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", MUSConstants.ARIA_ROLE_DIALOG, "onDismiss", "(Landroid/content/DialogInterface;)V", "canCancelableOutside", "()Z", "", "getDialogLayoutId", "()I", "Landroid/graphics/drawable/Drawable;", "getDialogBackground", "()Landroid/graphics/drawable/Drawable;", "height", "keyBoardShow", "(I)V", "keyBoardHide", "onStart", "restoreCachedMentionUsers", "Lcom/tmall/common/community/MessageEditText;", "messageEditText", "Lcom/tmall/common/community/MessageEditText;", "Lkotlin/jvm/functions/Function3;", "comment", "Ljava/lang/String;", DMRequester.KEY_USER_NAME, "postId", "result", "Ljava/lang/Boolean;", "Lcom/tmall/campus/utils/DialogSoftKeyBoardHelper;", "keyboardHelper", "Lcom/tmall/campus/utils/DialogSoftKeyBoardHelper;", "Lcom/tmall/common/community/mention/MentionManager;", "<set-?>", "mentionManager", "Lcom/tmall/common/community/mention/MentionManager;", "getMentionManager", "()Lcom/tmall/common/community/mention/MentionManager;", "Lkotlin/Function0;", "onMentionClick", "Lkotlin/jvm/functions/Function0;", "getOnMentionClick", "()Lkotlin/jvm/functions/Function0;", "setOnMentionClick", "(Lkotlin/jvm/functions/Function0;)V", "<init>", "Companion", "common_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nInputCommentDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InputCommentDialog.kt\ncom/tmall/common/community/InputCommentDialog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,255:1\n1#2:256\n1#2:267\n1603#3,9:257\n1855#3:266\n1856#3:268\n1612#3:269\n*S KotlinDebug\n*F\n+ 1 InputCommentDialog.kt\ncom/tmall/common/community/InputCommentDialog\n*L\n149#1:267\n149#1:257,9\n149#1:266\n149#1:268\n149#1:269\n*E\n"})
public final class InputCommentDialog extends BaseDialogFragment implements SoftKeyBoardHelper.OnSoftKeyBoardChangeListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public String comment;

    @Nullable
    public DialogSoftKeyBoardHelper keyboardHelper;

    @Nullable
    public MentionManager mentionManager;
    public MessageEditText messageEditText;

    @Nullable
    public Function3<? super String, ? super String, ? super String, Unit> onDismissListener;

    @Nullable
    public Function0<Unit> onMentionClick;

    @Nullable
    public String postId;

    @Nullable
    public Boolean result;

    @Nullable
    public String userName;

    @Nullable
    public String voiceFilePath;

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public boolean canCancelableOutside() {
        return true;
    }

    @Nullable
    public final MentionManager getMentionManager() {
        return this.mentionManager;
    }

    @Nullable
    public final Function0<Unit> getOnMentionClick() {
        return this.onMentionClick;
    }

    public final void setOnMentionClick(@Nullable Function0<Unit> function0) {
        this.onMentionClick = function0;
    }

    /* JADX INFO: compiled from: InputCommentDialog.kt */
    @Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, m86443d2 = {"Lcom/tmall/common/community/InputCommentDialog$Companion;", "", "()V", "KEY_MENTION_USERS_SUFFIX", "", "KEY_POST_ID", "KEY_USER_NAME", "TAG", "newInstance", "Lcom/tmall/common/community/InputCommentDialog;", "postId", DMRequester.KEY_USER_NAME, "common_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public static /* synthetic */ InputCommentDialog newInstance$default(Companion companion, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 2) != 0) {
                str2 = null;
            }
            return companion.newInstance(str, str2);
        }

        @NotNull
        public final InputCommentDialog newInstance(@Nullable String postId, @Nullable String userName) {
            InputCommentDialog inputCommentDialog = new InputCommentDialog();
            Bundle bundle = new Bundle();
            bundle.putString("post_id", postId);
            bundle.putString("comment_user_name", userName);
            inputCommentDialog.setArguments(bundle);
            return inputCommentDialog;
        }
    }

    @NotNull
    public final InputCommentDialog setOnDismissListener(@NotNull Function3<? super String, ? super String, ? super String, Unit> onDismissListener) {
        Intrinsics.checkNotNullParameter(onDismissListener, "onDismissListener");
        this.onDismissListener = onDismissListener;
        return this;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initData() {
        Bundle arguments = getArguments();
        this.postId = arguments != null ? arguments.getString("post_id", "") : null;
        Bundle arguments2 = getArguments();
        this.userName = arguments2 != null ? arguments2.getString("comment_user_name", "") : null;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initView() {
        String str;
        View viewFindViewById = getRootView().findViewById(R$id.et_message);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.messageEditText = (MessageEditText) viewFindViewById;
        CommunityUIUtils communityUIUtils = CommunityUIUtils.INSTANCE;
        String postIDKey = communityUIUtils.getPostIDKey(this.postId);
        MessageEditText messageEditText = null;
        if (postIDKey != null) {
            String str2 = CommentKVPreferences.INSTANCE.get(postIDKey, "");
            this.comment = str2;
            if (str2 != null && !StringsKt__StringsJVMKt.isBlank(str2)) {
                MessageEditText messageEditText2 = this.messageEditText;
                if (messageEditText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("messageEditText");
                    messageEditText2 = null;
                }
                messageEditText2.setText(this.comment);
                String str3 = this.comment;
                if (str3 != null) {
                    MessageEditText messageEditText3 = this.messageEditText;
                    if (messageEditText3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("messageEditText");
                        messageEditText3 = null;
                    }
                    messageEditText3.setSelection(str3.length());
                }
            }
        }
        String postVoiceKey = communityUIUtils.getPostVoiceKey(this.postId);
        if (postVoiceKey != null && (str = CommentKVPreferences.INSTANCE.get(postVoiceKey, "")) != null && !StringsKt__StringsJVMKt.isBlank(str)) {
            MessageEditText messageEditText4 = this.messageEditText;
            if (messageEditText4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageEditText");
            } else {
                messageEditText = messageEditText4;
            }
            messageEditText.setVoiceFile(str);
        }
        initEditText();
    }

    private final void initEditText() {
        String str;
        DialogSoftKeyBoardHelper dialogSoftKeyBoardHelper = new DialogSoftKeyBoardHelper(this);
        this.keyboardHelper = dialogSoftKeyBoardHelper;
        dialogSoftKeyBoardHelper.setListener(this);
        MessageEditText messageEditText = this.messageEditText;
        MessageEditText messageEditText2 = null;
        if (messageEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageEditText");
            messageEditText = null;
        }
        messageEditText.setKeyboardHelper(this.keyboardHelper);
        MessageEditText messageEditText3 = this.messageEditText;
        if (messageEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageEditText");
            messageEditText3 = null;
        }
        final MentionManager mentionManager = new MentionManager(messageEditText3.getInternalEditText());
        mentionManager.setOnMentionUsersChanged(new Function0<Unit>() { // from class: com.tmall.common.community.InputCommentDialog$initEditText$1$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                MessageEditText messageEditText4 = this.this$0.messageEditText;
                if (messageEditText4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("messageEditText");
                    messageEditText4 = null;
                }
                messageEditText4.setMentionEnabled(!mentionManager.isFull());
            }
        });
        this.mentionManager = mentionManager;
        restoreCachedMentionUsers();
        MessageEditText messageEditText4 = this.messageEditText;
        if (messageEditText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageEditText");
            messageEditText4 = null;
        }
        messageEditText4.getFocus();
        String str2 = this.userName;
        if (str2 != null && str2.length() != 0 && (str = this.userName) != null) {
            MessageEditText messageEditText5 = this.messageEditText;
            if (messageEditText5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageEditText");
                messageEditText5 = null;
            }
            messageEditText5.setHint(Resource.getString(com.tmall.campus.p1499ui.R$string.post_comment_default_hint, str));
        }
        MessageEditText messageEditText6 = this.messageEditText;
        if (messageEditText6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageEditText");
            messageEditText6 = null;
        }
        messageEditText6.setOnSendClick(new Function1<String, Unit>() { // from class: com.tmall.common.community.InputCommentDialog.initEditText.3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str3) {
                invoke2(str3);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                InputCommentDialog.this.result = Boolean.TRUE;
                InputCommentDialog inputCommentDialog = InputCommentDialog.this;
                MessageEditText messageEditText7 = inputCommentDialog.messageEditText;
                if (messageEditText7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("messageEditText");
                    messageEditText7 = null;
                }
                inputCommentDialog.voiceFilePath = messageEditText7.getVoiceFile();
                InputCommentDialog.this.dismiss();
            }
        });
        MessageEditText messageEditText7 = this.messageEditText;
        if (messageEditText7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageEditText");
        } else {
            messageEditText2 = messageEditText7;
        }
        messageEditText2.setOnMentionClick(new Function0<Unit>() { // from class: com.tmall.common.community.InputCommentDialog.initEditText.4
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
                Function0<Unit> onMentionClick = InputCommentDialog.this.getOnMentionClick();
                if (onMentionClick != null) {
                    onMentionClick.invoke();
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void restoreCachedMentionUsers() {
        String nickName;
        MentionItemParam mentionItemParam;
        String mentionUsersCacheKey = getMentionUsersCacheKey();
        if (mentionUsersCacheKey == null) {
            return;
        }
        String str = CommentKVPreferences.INSTANCE.get(mentionUsersCacheKey, "");
        if (str == null || StringsKt__StringsJVMKt.isBlank(str)) {
            return;
        }
        try {
            List<MentionUserInfo> array = JSON.parseArray(str, MentionUserInfo.class);
            if (array == null || array.isEmpty()) {
                return;
            }
            MessageEditText messageEditText = this.messageEditText;
            if (messageEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageEditText");
                messageEditText = null;
            }
            Editable text = messageEditText.getInternalEditText().getText();
            String string = text != null ? text.toString() : null;
            String str2 = string != null ? string : "";
            if (str2.length() == 0) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            int i = 0;
            for (MentionUserInfo mentionUserInfo : array) {
                String havanaId = mentionUserInfo.getHavanaId();
                if (havanaId != null && (nickName = mentionUserInfo.getNickName()) != null) {
                    if (!(!StringsKt__StringsJVMKt.isBlank(nickName))) {
                        nickName = null;
                    }
                    if (nickName == null) {
                        mentionItemParam = null;
                    } else {
                        String str3 = DinamicTokenizer.TokenDLR + nickName;
                        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str2, str3, i, false, 4, (Object) null);
                        if (iIndexOf$default >= 0) {
                            int length = str3.length() + iIndexOf$default;
                            mentionItemParam = new MentionItemParam(havanaId, iIndexOf$default, str3.length());
                            i = length;
                        }
                    }
                }
                if (mentionItemParam != null) {
                    arrayList.add(mentionItemParam);
                }
            }
            MentionManager mentionManager = this.mentionManager;
            if (mentionManager != null) {
                mentionManager.restoreMentionUsers(array, arrayList);
            }
        } catch (Exception unused) {
        }
    }

    public final void setMentionEnabled(boolean enabled) {
        MessageEditText messageEditText = this.messageEditText;
        if (messageEditText != null) {
            if (messageEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageEditText");
                messageEditText = null;
            }
            messageEditText.setMentionEnabled(enabled);
        }
    }

    @Nullable
    public final String getMentionUsersCacheKey() {
        String postIDKey = CommunityUIUtils.INSTANCE.getPostIDKey(this.postId);
        if (postIDKey == null) {
            return null;
        }
        return postIDKey + "_mention_users";
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setSoftInputMode(21);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(@NotNull DialogInterface dialog) {
        String string;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        CommunityUIUtils communityUIUtils = CommunityUIUtils.INSTANCE;
        String postIDKey = communityUIUtils.getPostIDKey(this.postId);
        String postVoiceKey = communityUIUtils.getPostVoiceKey(this.postId);
        MessageEditText messageEditText = this.messageEditText;
        if (messageEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageEditText");
            messageEditText = null;
        }
        Editable text = messageEditText.getText();
        this.comment = (text == null || (string = text.toString()) == null) ? null : StringExtensionsKt.removeLineBreakAndSpace(string);
        MessageEditText messageEditText2 = this.messageEditText;
        if (messageEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageEditText");
            messageEditText2 = null;
        }
        String voiceFile = messageEditText2.getVoiceFile();
        if (Intrinsics.areEqual(this.result, Boolean.TRUE)) {
            if (postIDKey != null) {
                CommentKVPreferences commentKVPreferences = CommentKVPreferences.INSTANCE;
                if (commentKVPreferences.containsKey(postIDKey)) {
                    commentKVPreferences.remove(postIDKey);
                }
            }
            if (postVoiceKey != null) {
                CommentKVPreferences commentKVPreferences2 = CommentKVPreferences.INSTANCE;
                if (commentKVPreferences2.containsKey(postVoiceKey)) {
                    commentKVPreferences2.remove(postVoiceKey);
                }
            }
            String mentionUsersCacheKey = getMentionUsersCacheKey();
            if (mentionUsersCacheKey != null) {
                if (mentionUsersCacheKey.length() <= 0) {
                    mentionUsersCacheKey = null;
                }
                if (mentionUsersCacheKey != null) {
                    CommentKVPreferences.INSTANCE.remove(mentionUsersCacheKey);
                }
            }
            String str = this.comment;
            if (str == null) {
                str = "";
            }
            MentionManager mentionManager = this.mentionManager;
            List mentionList$default = mentionManager != null ? MentionManager.getMentionList$default(mentionManager, str, 0, 2, null) : null;
            List list = mentionList$default;
            String jSONString = (list == null || list.isEmpty()) ? null : JSON.toJSONString(mentionList$default);
            Function3<? super String, ? super String, ? super String, Unit> function3 = this.onDismissListener;
            if (function3 != null) {
                function3.invoke(str, this.voiceFilePath, jSONString);
            }
        } else {
            if (postIDKey != null) {
                CommentKVPreferences.INSTANCE.put(postIDKey, this.comment);
            }
            if (postVoiceKey != null) {
                CommentKVPreferences.INSTANCE.put(postVoiceKey, voiceFile);
            }
            String mentionUsersCacheKey2 = getMentionUsersCacheKey();
            if (mentionUsersCacheKey2 != null) {
                if (mentionUsersCacheKey2.length() <= 0) {
                    mentionUsersCacheKey2 = null;
                }
                if (mentionUsersCacheKey2 != null) {
                    MentionManager mentionManager2 = this.mentionManager;
                    List<MentionUserInfo> mentionUsers = mentionManager2 != null ? mentionManager2.getMentionUsers() : null;
                    List<MentionUserInfo> list2 = mentionUsers;
                    if (list2 != null && !list2.isEmpty()) {
                        CommentKVPreferences.INSTANCE.put(mentionUsersCacheKey2, JSON.toJSONString(mentionUsers));
                    }
                }
            }
        }
        MentionManager mentionManager3 = this.mentionManager;
        if (mentionManager3 != null) {
            mentionManager3.detach();
        }
        this.mentionManager = null;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public int getDialogLayoutId() {
        return R$layout.dialog_input_comment_and_reply;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    @NotNull
    public Drawable getDialogBackground() {
        return new ColorDrawable(Resource.INSTANCE.getColor(R$color.cb_feature_guide_dialog));
    }

    @Override // com.tmall.campus.utils.SoftKeyBoardHelper.OnSoftKeyBoardChangeListener
    public void keyBoardShow(int height) {
        MessageEditText messageEditText = this.messageEditText;
        MessageEditText messageEditText2 = null;
        if (messageEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageEditText");
            messageEditText = null;
        }
        MessageEditText.hideExpressionBoard$default(messageEditText, false, false, 3, null);
        MessageEditText messageEditText3 = this.messageEditText;
        if (messageEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageEditText");
        } else {
            messageEditText2 = messageEditText3;
        }
        messageEditText2.showRecentBoard();
    }

    @Override // com.tmall.campus.utils.SoftKeyBoardHelper.OnSoftKeyBoardChangeListener
    public void keyBoardHide(int height) {
        MessageEditText messageEditText = this.messageEditText;
        if (messageEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageEditText");
            messageEditText = null;
        }
        messageEditText.hideRecentBoard();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        Window window = dialog != null ? dialog.getWindow() : null;
        if (window != null) {
            window.setBackgroundDrawableResource(R.color.transparent);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.dimAmount = 0.0f;
            window.setAttributes(attributes);
            window.getDecorView().setSystemUiVisibility(8192);
        }
    }
}
