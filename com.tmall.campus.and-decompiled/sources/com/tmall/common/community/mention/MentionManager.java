package com.tmall.common.community.mention;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import com.taobao.android.dinamic.DinamicConstant;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MentionManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000o\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006*\u00018\u0018\u0000 @2\u00020\u0001:\u0001@B\u000f\u0012\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b>\u0010?J\u001b\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\n\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0002¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u00022\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0019\u0010\u0013J\u000f\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u0013J\u001d\u0010\u001b\u001a\u00020\u00162\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001f\u001a\u00020\u00162\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0005H\u0002¢\u0006\u0004\b!\u0010\u0013R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00030%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R*\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R*\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010*\u001a\u0004\b0\u0010,\"\u0004\b1\u0010.R\u0016\u00102\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00104\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00103R\u0014\u00106\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u00109\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010<\u001a\u00020;8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006A"}, m86443d2 = {"Lcom/tmall/common/community/mention/MentionManager;", "", "", "Lcom/tmall/common/community/mention/MentionUserInfo;", "users", "", "syncMentionUsers", "(Ljava/util/List;)V", "Lcom/tmall/common/community/mention/MentionItemParam;", "mentionItems", "restoreMentionUsers", "(Ljava/util/List;Ljava/util/List;)V", "", "finalContent", "", "prefixLength", "getMentionList", "(Ljava/lang/String;I)Ljava/util/List;", "onMentionCancelled", "()V", "getMentionUsers", "()Ljava/util/List;", "", "isFull", "()Z", "detach", "adjustSelectionIfInsideSpan", "insertMissingMentionUsers", "(Ljava/util/List;)Z", "", "selectedUserIds", "removeUnselectedMentionUsers", "(Ljava/util/Set;)Z", "handleDeleteAt", "Landroid/widget/EditText;", "editText", "Landroid/widget/EditText;", "", "mentionUsers", "Ljava/util/List;", "Lkotlin/Function0;", "onAtInputListener", "Lkotlin/jvm/functions/Function0;", "getOnAtInputListener", "()Lkotlin/jvm/functions/Function0;", "setOnAtInputListener", "(Lkotlin/jvm/functions/Function0;)V", "onMentionUsersChanged", "getOnMentionUsersChanged", "setOnMentionUsersChanged", "isInserting", "Z", "isDetached", "Landroid/text/InputFilter;", "mentionInputFilter", "Landroid/text/InputFilter;", "com/tmall/common/community/mention/MentionManager$textWatcher$1", "textWatcher", "Lcom/tmall/common/community/mention/MentionManager$textWatcher$1;", "Landroid/view/View$OnTouchListener;", "touchListener", "Landroid/view/View$OnTouchListener;", "<init>", "(Landroid/widget/EditText;)V", "Companion", "common_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMentionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MentionManager.kt\ncom/tmall/common/community/mention/MentionManager\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 6 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n+ 7 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,326:1\n37#2,2:327\n37#2,2:374\n1603#3,9:329\n1855#3:338\n1856#3:340\n1612#3:341\n1855#3:342\n1747#3,3:343\n1856#3:346\n1855#3,2:348\n1855#3:350\n1747#3,3:352\n1856#3:355\n1603#3,9:357\n1855#3:366\n1856#3:368\n1612#3:369\n1045#3:370\n1#4:339\n1#4:351\n1#4:367\n6523#5:347\n6442#5:356\n3792#5:371\n4307#5,2:372\n26#6:376\n26#6:377\n441#7:378\n*S KotlinDebug\n*F\n+ 1 MentionManager.kt\ncom/tmall/common/community/mention/MentionManager\n*L\n138#1:327,2\n322#1:374,2\n147#1:329,9\n147#1:338\n147#1:340\n147#1:341\n162#1:342\n164#1:343,3\n162#1:346\n192#1:348,2\n255#1:350\n258#1:352,3\n255#1:355\n282#1:357,9\n282#1:366\n282#1:368\n282#1:369\n292#1:370\n147#1:339\n282#1:367\n191#1:347\n280#1:356\n322#1:371\n322#1:372,2\n322#1:376\n68#1:377\n24#1:378\n*E\n"})
public final class MentionManager {
    public static final int MENTION_COLOR = Color.parseColor("#4E67A4");

    @NotNull
    public final EditText editText;
    public boolean isDetached;
    public boolean isInserting;

    @NotNull
    public final InputFilter mentionInputFilter;

    @NotNull
    public final List<MentionUserInfo> mentionUsers;

    @Nullable
    public Function0<Unit> onAtInputListener;

    @Nullable
    public Function0<Unit> onMentionUsersChanged;

    @NotNull
    public final MentionManager$textWatcher$1 textWatcher;

    @SuppressLint({"ClickableViewAccessibility"})
    @NotNull
    public final View.OnTouchListener touchListener;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.text.TextWatcher, com.tmall.common.community.mention.MentionManager$textWatcher$1] */
    public MentionManager(@NotNull EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        this.editText = editText;
        this.mentionUsers = new ArrayList();
        InputFilter inputFilter = new InputFilter() { // from class: com.tmall.common.community.mention.MentionManager$$ExternalSyntheticLambda0
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                return MentionManager.mentionInputFilter$lambda$2(this.f$0, charSequence, i, i2, spanned, i3, i4);
            }
        };
        this.mentionInputFilter = inputFilter;
        ?? r1 = new TextWatcher() { // from class: com.tmall.common.community.mention.MentionManager$textWatcher$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable s) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence s, int start, int before, int count) {
                if (!this.this$0.isInserting && before > 0 && count == 0) {
                    this.this$0.handleDeleteAt();
                }
            }
        };
        this.textWatcher = r1;
        View.OnTouchListener onTouchListener = new View.OnTouchListener() { // from class: com.tmall.common.community.mention.MentionManager$$ExternalSyntheticLambda1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return MentionManager.touchListener$lambda$4(this.f$0, view, motionEvent);
            }
        };
        this.touchListener = onTouchListener;
        InputFilter[] filters = editText.getFilters();
        List arrayList = (filters == null || (arrayList = ArraysKt___ArraysKt.toMutableList(filters)) == null) ? new ArrayList() : arrayList;
        arrayList.add(inputFilter);
        editText.setFilters((InputFilter[]) arrayList.toArray(new InputFilter[0]));
        editText.addTextChangedListener(r1);
        editText.setOnTouchListener(onTouchListener);
    }

    public final void setOnAtInputListener(@Nullable Function0<Unit> function0) {
        this.onAtInputListener = function0;
    }

    public final void setOnMentionUsersChanged(@Nullable Function0<Unit> function0) {
        this.onMentionUsersChanged = function0;
    }

    public static final CharSequence mentionInputFilter$lambda$2(final MentionManager this$0, CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.isInserting) {
            return null;
        }
        final String string = charSequence.subSequence(i, i2).toString();
        if (string.length() == 0) {
            return null;
        }
        if (Intrinsics.areEqual(string, DinamicConstant.DINAMIC_PREFIX_AT) && i3 == i4) {
            this$0.editText.post(new Runnable() { // from class: com.tmall.common.community.mention.MentionManager$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    MentionManager.mentionInputFilter$lambda$2$lambda$0(this.f$0);
                }
            });
            return "";
        }
        if (i3 == i4 && spanned != null) {
            MentionSpan[] mentionSpanArr = (MentionSpan[]) spanned.getSpans(i3, i3, MentionSpan.class);
            if (mentionSpanArr == null) {
                mentionSpanArr = new MentionSpan[0];
            }
            for (final MentionSpan mentionSpan : mentionSpanArr) {
                int spanStart = spanned.getSpanStart(mentionSpan);
                int spanEnd = spanned.getSpanEnd(mentionSpan);
                if (i3 > spanStart && i3 < spanEnd) {
                    this$0.editText.post(new Runnable() { // from class: com.tmall.common.community.mention.MentionManager$$ExternalSyntheticLambda3
                        @Override // java.lang.Runnable
                        public final void run() {
                            MentionManager.mentionInputFilter$lambda$2$lambda$1(this.f$0, mentionSpan, string);
                        }
                    });
                    return "";
                }
            }
        }
        return null;
    }

    public static final void mentionInputFilter$lambda$2$lambda$0(MentionManager this$0) {
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.isDetached || (function0 = this$0.onAtInputListener) == null) {
            return;
        }
        function0.invoke();
    }

    public static final void mentionInputFilter$lambda$2$lambda$1(MentionManager this$0, MentionSpan mentionSpan, String inputText) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(inputText, "$inputText");
        if (this$0.isDetached) {
            return;
        }
        this$0.isInserting = true;
        try {
            Editable text = this$0.editText.getText();
            if (text == null) {
                return;
            }
            int spanEnd = text.getSpanEnd(mentionSpan);
            if (spanEnd >= 0 && spanEnd <= text.length()) {
                text.insert(spanEnd, inputText);
                this$0.editText.setSelection(RangesKt___RangesKt.coerceAtMost(spanEnd + inputText.length(), text.length()));
            }
        } finally {
            this$0.isInserting = false;
        }
    }

    public final void adjustSelectionIfInsideSpan() {
        Editable text;
        int selectionStart;
        MentionSpan[] mentionSpanArr;
        if (this.isInserting || (text = this.editText.getText()) == null || (selectionStart = this.editText.getSelectionStart()) != this.editText.getSelectionEnd() || (mentionSpanArr = (MentionSpan[]) text.getSpans(selectionStart, selectionStart, MentionSpan.class)) == null || mentionSpanArr.length == 0) {
            return;
        }
        Intrinsics.checkNotNull(mentionSpanArr);
        for (MentionSpan mentionSpan : mentionSpanArr) {
            int spanStart = text.getSpanStart(mentionSpan);
            int spanEnd = text.getSpanEnd(mentionSpan);
            if (selectionStart > spanStart && selectionStart < spanEnd) {
                this.editText.setSelection(spanEnd);
                return;
            }
        }
    }

    public static final boolean touchListener$lambda$4(final MentionManager this$0, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (motionEvent.getAction() != 1) {
            return false;
        }
        this$0.editText.post(new Runnable() { // from class: com.tmall.common.community.mention.MentionManager$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                MentionManager.touchListener$lambda$4$lambda$3(this.f$0);
            }
        });
        return false;
    }

    public static final void touchListener$lambda$4$lambda$3(MentionManager this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.adjustSelectionIfInsideSpan();
    }

    public final void syncMentionUsers(@NotNull List<MentionUserInfo> users) {
        boolean zRemoveUnselectedMentionUsers;
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(users, "users");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = users.iterator();
        while (it.hasNext()) {
            String havanaId = ((MentionUserInfo) it.next()).getHavanaId();
            if (havanaId != null) {
                arrayList.add(havanaId);
            }
        }
        Set<String> set = CollectionsKt___CollectionsKt.toSet(arrayList);
        boolean z = true;
        this.isInserting = true;
        try {
            try {
                zRemoveUnselectedMentionUsers = removeUnselectedMentionUsers(set);
                try {
                    if (!insertMissingMentionUsers(users) && !zRemoveUnselectedMentionUsers) {
                        z = false;
                    }
                } catch (Exception unused) {
                    this.isInserting = false;
                    z = zRemoveUnselectedMentionUsers;
                }
            } finally {
                this.isInserting = false;
            }
        } catch (Exception unused2) {
            zRemoveUnselectedMentionUsers = false;
        }
        if (!z || (function0 = this.onMentionUsersChanged) == null) {
            return;
        }
        function0.invoke();
    }

    public final boolean insertMissingMentionUsers(List<MentionUserInfo> users) {
        String havanaId;
        boolean z = false;
        for (MentionUserInfo mentionUserInfo : users) {
            if (this.mentionUsers.size() < 5) {
                List<MentionUserInfo> list = this.mentionUsers;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(((MentionUserInfo) it.next()).getHavanaId(), mentionUserInfo.getHavanaId())) {
                            break;
                        }
                    }
                }
                String nickName = mentionUserInfo.getNickName();
                if (nickName != null && (havanaId = mentionUserInfo.getHavanaId()) != null) {
                    String str = DinamicTokenizer.TokenDLR + nickName;
                    Editable text = this.editText.getText();
                    int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(this.editText.getSelectionStart(), 0);
                    text.insert(iCoerceAtLeast, str + ' ');
                    MentionSpan mentionSpan = new MentionSpan(havanaId, nickName, MENTION_COLOR);
                    int length = str.length() + iCoerceAtLeast;
                    text.setSpan(mentionSpan, iCoerceAtLeast, length, 33);
                    this.editText.setSelection(RangesKt___RangesKt.coerceAtMost(length + 1, text.length()));
                    this.mentionUsers.add(mentionUserInfo);
                    z = true;
                }
            }
        }
        return z;
    }

    public final boolean removeUnselectedMentionUsers(final Set<String> selectedUserIds) {
        boolean z;
        List<MentionSpan> listSortedWith;
        final Editable text = this.editText.getText();
        if (text == null) {
            return false;
        }
        MentionSpan[] mentionSpanArr = (MentionSpan[]) text.getSpans(0, text.length(), MentionSpan.class);
        if (mentionSpanArr == null || (listSortedWith = ArraysKt___ArraysKt.sortedWith(mentionSpanArr, new Comparator() { // from class: com.tmall.common.community.mention.MentionManager$removeUnselectedMentionUsers$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(text.getSpanStart((MentionSpan) t2)), Integer.valueOf(text.getSpanStart((MentionSpan) t)));
            }
        })) == null) {
            z = false;
        } else {
            z = false;
            for (MentionSpan mentionSpan : listSortedWith) {
                if (!selectedUserIds.contains(mentionSpan.getUserId())) {
                    int spanStart = text.getSpanStart(mentionSpan);
                    int spanEnd = text.getSpanEnd(mentionSpan);
                    if (spanStart >= 0 && spanEnd >= 0 && spanStart < spanEnd) {
                        text.removeSpan(mentionSpan);
                        Character orNull = StringsKt___StringsKt.getOrNull(text, spanEnd);
                        if (orNull != null && orNull.charValue() == ' ') {
                            spanEnd++;
                        }
                        text.delete(spanStart, RangesKt___RangesKt.coerceAtMost(spanEnd, text.length()));
                        z = true;
                    }
                }
            }
        }
        return z || CollectionsKt__MutableCollectionsKt.removeAll((List) this.mentionUsers, (Function1) new Function1<MentionUserInfo, Boolean>() { // from class: com.tmall.common.community.mention.MentionManager$removeUnselectedMentionUsers$hasRemovedUser$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull MentionUserInfo user) {
                Intrinsics.checkNotNullParameter(user, "user");
                return user.getHavanaId() == null ? Boolean.FALSE : Boolean.valueOf(!selectedUserIds.contains(r2));
            }
        });
    }

    public final void handleDeleteAt() {
        MentionSpan[] mentionSpanArr;
        Function0<Unit> function0;
        Editable text = this.editText.getText();
        if (text == null) {
            return;
        }
        if ((text.length() == 0 && this.mentionUsers.isEmpty()) || (mentionSpanArr = (MentionSpan[]) text.getSpans(0, text.length(), MentionSpan.class)) == null || mentionSpanArr.length == 0) {
            return;
        }
        Intrinsics.checkNotNull(mentionSpanArr);
        for (final MentionSpan mentionSpan : mentionSpanArr) {
            int spanStart = text.getSpanStart(mentionSpan);
            int spanEnd = text.getSpanEnd(mentionSpan);
            if (spanStart >= 0 && spanEnd >= 0) {
                if (spanEnd - spanStart != (DinamicTokenizer.TokenDLR + mentionSpan.getNickName()).length()) {
                    this.isInserting = true;
                    try {
                        text.removeSpan(mentionSpan);
                        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(spanStart, text.length());
                        int iCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost(spanEnd, text.length());
                        if (iCoerceAtMost < iCoerceAtMost2) {
                            text.delete(iCoerceAtMost, iCoerceAtMost2);
                        }
                        if (CollectionsKt__MutableCollectionsKt.removeAll((List) this.mentionUsers, (Function1) new Function1<MentionUserInfo, Boolean>() { // from class: com.tmall.common.community.mention.MentionManager$handleDeleteAt$hasChanged$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            @NotNull
                            public final Boolean invoke(@NotNull MentionUserInfo it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                return Boolean.valueOf(Intrinsics.areEqual(it.getHavanaId(), mentionSpan.getUserId()));
                            }
                        }) && (function0 = this.onMentionUsersChanged) != null) {
                            function0.invoke();
                        }
                    } catch (Exception unused) {
                    } catch (Throwable th) {
                        this.isInserting = false;
                        throw th;
                    }
                    this.isInserting = false;
                    return;
                }
            }
        }
    }

    public final void restoreMentionUsers(@NotNull List<MentionUserInfo> users, @NotNull List<MentionItemParam> mentionItems) {
        Function0<Unit> function0;
        Object next;
        String nickName;
        Intrinsics.checkNotNullParameter(users, "users");
        Intrinsics.checkNotNullParameter(mentionItems, "mentionItems");
        Editable text = this.editText.getText();
        if (text == null) {
            return;
        }
        boolean z = false;
        for (MentionItemParam mentionItemParam : mentionItems) {
            if (this.mentionUsers.size() < 5) {
                Iterator<T> it = users.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((MentionUserInfo) next).getHavanaId(), mentionItemParam.getHavanaId())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                MentionUserInfo mentionUserInfo = (MentionUserInfo) next;
                if (mentionUserInfo != null) {
                    List<MentionUserInfo> list = this.mentionUsers;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator<T> it2 = list.iterator();
                        while (it2.hasNext()) {
                            if (Intrinsics.areEqual(((MentionUserInfo) it2.next()).getHavanaId(), mentionUserInfo.getHavanaId())) {
                                break;
                            }
                        }
                    }
                    String havanaId = mentionUserInfo.getHavanaId();
                    if (havanaId != null && (nickName = mentionUserInfo.getNickName()) != null) {
                        int startIndex = mentionItemParam.getStartIndex();
                        int length = mentionItemParam.getLength() + startIndex;
                        if (startIndex >= 0 && length > startIndex && length <= text.length()) {
                            text.setSpan(new MentionSpan(havanaId, nickName, MENTION_COLOR), startIndex, length, 33);
                            this.mentionUsers.add(mentionUserInfo);
                            z = true;
                        }
                    }
                }
            }
        }
        if (!z || (function0 = this.onMentionUsersChanged) == null) {
            return;
        }
        function0.invoke();
    }

    public static /* synthetic */ List getMentionList$default(MentionManager mentionManager, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return mentionManager.getMentionList(str, i);
    }

    @NotNull
    public final List<MentionItemParam> getMentionList(@NotNull String finalContent, int prefixLength) {
        MentionSpan[] mentionSpanArr;
        MentionItemParam mentionItemParam;
        Intrinsics.checkNotNullParameter(finalContent, "finalContent");
        final Editable text = this.editText.getText();
        if (text != null && (mentionSpanArr = (MentionSpan[]) text.getSpans(0, text.length(), MentionSpan.class)) != null) {
            List<MentionSpan> listSortedWith = ArraysKt___ArraysKt.sortedWith(mentionSpanArr, new Comparator() { // from class: com.tmall.common.community.mention.MentionManager$getMentionList$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(text.getSpanStart((MentionSpan) t)), Integer.valueOf(text.getSpanStart((MentionSpan) t2)));
                }
            });
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(prefixLength, 0);
            ArrayList arrayList = new ArrayList();
            for (MentionSpan mentionSpan : listSortedWith) {
                String str = DinamicTokenizer.TokenDLR + mentionSpan.getNickName();
                int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) finalContent, str, iCoerceAtLeast, false, 4, (Object) null);
                if (iIndexOf$default < 0) {
                    mentionItemParam = null;
                } else {
                    iCoerceAtLeast = str.length() + iIndexOf$default;
                    mentionItemParam = new MentionItemParam(mentionSpan.getUserId(), iIndexOf$default, str.length());
                }
                if (mentionItemParam != null) {
                    arrayList.add(mentionItemParam);
                }
            }
            return CollectionsKt___CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.tmall.common.community.mention.MentionManager$getMentionList$$inlined$sortedBy$2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((MentionItemParam) t).getStartIndex()), Integer.valueOf(((MentionItemParam) t2).getStartIndex()));
                }
            });
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final void onMentionCancelled() {
        this.isInserting = true;
        try {
            Editable text = this.editText.getText();
            if (text == null) {
                return;
            }
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(this.editText.getSelectionStart(), 0);
            text.insert(iCoerceAtLeast, DinamicConstant.DINAMIC_PREFIX_AT);
            this.editText.setSelection(RangesKt___RangesKt.coerceAtMost(iCoerceAtLeast + 1, text.length()));
        } finally {
            this.isInserting = false;
        }
    }

    @NotNull
    public final List<MentionUserInfo> getMentionUsers() {
        return CollectionsKt___CollectionsKt.toList(this.mentionUsers);
    }

    public final boolean isFull() {
        return this.mentionUsers.size() >= 5;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0037  */
    @SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void detach() {
        InputFilter[] inputFilterArr;
        this.isDetached = true;
        this.onAtInputListener = null;
        this.onMentionUsersChanged = null;
        this.editText.removeTextChangedListener(this.textWatcher);
        EditText editText = this.editText;
        InputFilter[] filters = editText.getFilters();
        if (filters != null) {
            ArrayList arrayList = new ArrayList();
            for (InputFilter inputFilter : filters) {
                if (inputFilter != this.mentionInputFilter) {
                    arrayList.add(inputFilter);
                }
            }
            inputFilterArr = (InputFilter[]) arrayList.toArray(new InputFilter[0]);
            if (inputFilterArr == null) {
                inputFilterArr = new InputFilter[0];
            }
        }
        editText.setFilters(inputFilterArr);
        this.editText.setOnTouchListener(null);
    }
}
