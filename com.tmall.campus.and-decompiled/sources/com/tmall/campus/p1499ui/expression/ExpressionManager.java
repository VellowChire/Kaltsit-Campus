package com.tmall.campus.p1499ui.expression;

import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.expression.bean.Expression;
import com.tmall.campus.p1499ui.expression.bean.ExpressionPackage;
import com.tmall.campus.p1499ui.expression.bean.RecentlyList;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.CenterImageSpan;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ExpressionManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\bC\u0010DJ\u001b\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0019\u0010 J'\u0010#\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020!2\b\u0010\u0012\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b#\u0010$J\u0019\u0010%\u001a\u0004\u0018\u00010\u00182\b\u0010\u0012\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u0004\u0018\u00010\u000f2\u0006\u0010'\u001a\u00020\fH\u0002¢\u0006\u0004\b(\u0010)J!\u0010\u0019\u001a\u00020+2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u0019\u0010,R\u0017\u0010-\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\"\u00101\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0004\u00107RZ\u0010:\u001aF\u0012\u0004\u0012\u00020\f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000f0808j*\u0012\u0004\u0012\u00020\f\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000f08j\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000f`9`98\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\"\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001d0<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\"\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001d0<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010>R\u0014\u0010A\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006E"}, m86443d2 = {"Lcom/tmall/campus/ui/expression/ExpressionManager;", "", "", "Lcom/tmall/campus/ui/expression/bean/ExpressionPackage;", "packageList", "", "setPackageList", "(Ljava/util/List;)V", "getDefaultPackage", "()Lcom/tmall/campus/ui/expression/bean/ExpressionPackage;", "getPackageList", "()Ljava/util/List;", "", "code", "Lcom/tmall/campus/ui/expression/bean/RecentlyList;", "Lcom/tmall/campus/ui/expression/bean/Expression;", "getRecentlyListFromKV", "(Ljava/lang/String;)Lcom/tmall/campus/ui/expression/bean/RecentlyList;", "text", "", "isSingleExpression", "(Ljava/lang/String;)Z", "Landroid/widget/TextView;", "tv", "", "replaceText", "(Landroid/widget/TextView;Ljava/lang/CharSequence;)V", "Landroid/widget/EditText;", "et", "", "left", "right", "(Landroid/widget/EditText;IILjava/lang/CharSequence;)V", "Landroid/widget/ImageView;", "iv", "replaceSingleExpression", "(Landroid/widget/TextView;Landroid/widget/ImageView;Ljava/lang/String;)V", "filterInvisibleText", "(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;", "name", "getExpressionByName", "(Ljava/lang/String;)Lcom/tmall/campus/ui/expression/bean/Expression;", "lineHeight", "Landroid/text/SpannableString;", "(Ljava/lang/CharSequence;I)Landroid/text/SpannableString;", "expressionPath", "Ljava/lang/String;", "getExpressionPath", "()Ljava/lang/String;", "canUse", "Z", "getCanUse", "()Z", "setCanUse", "(Z)V", "Ljava/util/List;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "expressionMap", "Ljava/util/HashMap;", "", "quickWebpMap", "Ljava/util/Map;", "quickPngMap", "Lkotlin/text/Regex;", "FORBIDDEN_PATTERN", "Lkotlin/text/Regex;", "<init>", "()V", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nExpressionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExpressionManager.kt\ncom/tmall/campus/ui/expression/ExpressionManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,279:1\n1855#2:280\n1855#2,2:281\n1856#2:283\n1855#2:284\n1855#2,2:285\n1856#2:287\n1#3:288\n215#4,2:289\n1313#5,2:291\n*S KotlinDebug\n*F\n+ 1 ExpressionManager.kt\ncom/tmall/campus/ui/expression/ExpressionManager\n*L\n67#1:280\n70#1:281,2\n67#1:283\n77#1:284\n81#1:285,2\n77#1:287\n103#1:289,2\n257#1:291,2\n*E\n"})
public final class ExpressionManager {
    public static volatile boolean canUse;

    @NotNull
    public static final ExpressionManager INSTANCE = new ExpressionManager();

    @NotNull
    public static final String expressionPath = AppInfo.INSTANCE.getApplication().getFilesDir().getPath() + "/expression";

    @NotNull
    public static volatile List<ExpressionPackage> packageList = new ArrayList();

    @NotNull
    public static HashMap<String, HashMap<String, Expression>> expressionMap = new HashMap<>();

    @NotNull
    public static Map<String, Integer> quickWebpMap = MapsKt__MapsKt.mapOf(TuplesKt.m86450to("呼呼", Integer.valueOf(R$drawable.wp_huhu)), TuplesKt.m86450to("戳一戳", Integer.valueOf(R$drawable.wp_poke_face)), TuplesKt.m86450to("贴贴", Integer.valueOf(R$drawable.wp_stick_you)), TuplesKt.m86450to("功德+1", Integer.valueOf(R$drawable.wp_muyu)));

    @NotNull
    public static Map<String, Integer> quickPngMap = MapsKt__MapsKt.mapOf(TuplesKt.m86450to("呼呼", Integer.valueOf(R$drawable.ic_emoji_huhu)), TuplesKt.m86450to("戳一戳", Integer.valueOf(R$drawable.ic_emoji_poke_face)), TuplesKt.m86450to("贴贴", Integer.valueOf(R$drawable.ic_emoji_stick_you)), TuplesKt.m86450to("功德+1", Integer.valueOf(R$drawable.ic_emoji_muyu)));

    @NotNull
    public static final Regex FORBIDDEN_PATTERN = new Regex(ConfigUtils.readStringConfig("forbid_text_pattern", ""));

    @NotNull
    public final String getExpressionPath() {
        return expressionPath;
    }

    public final boolean getCanUse() {
        return canUse;
    }

    public final void setCanUse(boolean z) {
        canUse = z;
    }

    public final void setPackageList(@NotNull List<ExpressionPackage> packageList2) {
        String cover;
        List<Expression> expressionList;
        Intrinsics.checkNotNullParameter(packageList2, "packageList");
        List<ExpressionPackage> list = packageList2;
        for (ExpressionPackage expressionPackage : list) {
            String code = expressionPackage.getCode();
            if (code != null && !StringsKt__StringsJVMKt.isBlank(code) && (expressionList = expressionPackage.getExpressionList()) != null) {
                for (Expression expression : expressionList) {
                    if (expression != null) {
                        expression.setPackageCode(code);
                    }
                }
            }
        }
        packageList = packageList2;
        for (ExpressionPackage expressionPackage2 : list) {
            String code2 = expressionPackage2.getCode();
            if (code2 != null && !StringsKt__StringsJVMKt.isBlank(code2)) {
                HashMap<String, Expression> map = new HashMap<>();
                List<Expression> expressionList2 = expressionPackage2.getExpressionList();
                if (expressionList2 != null) {
                    for (Expression expression2 : expressionList2) {
                        String name = expression2 != null ? expression2.getName() : null;
                        if (name != null && name.length() != 0 && (cover = expression2.getCover()) != null && cover.length() != 0) {
                            map.put(expression2.getName(), expression2);
                        }
                    }
                }
                expressionMap.put(code2, map);
            }
        }
    }

    @Nullable
    public final ExpressionPackage getDefaultPackage() {
        Object next;
        Iterator<T> it = getPackageList().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((ExpressionPackage) next).getCode(), "default")) {
                break;
            }
        }
        return (ExpressionPackage) next;
    }

    @NotNull
    public final List<ExpressionPackage> getPackageList() {
        return packageList;
    }

    public final Expression getExpressionByName(String name) {
        for (Map.Entry<String, HashMap<String, Expression>> entry : expressionMap.entrySet()) {
            if (entry.getValue().containsKey(name)) {
                return entry.getValue().get(name);
            }
        }
        return null;
    }

    @NotNull
    public final RecentlyList<Expression> getRecentlyListFromKV(@Nullable String code) {
        try {
            RecentlyList<Expression> recentlyList = (RecentlyList) JSON.parseObject((String) KVPreferences.INSTANCE.get("recent_list_" + code, ""), new TypeReference<RecentlyList<Expression>>() { // from class: com.tmall.campus.ui.expression.ExpressionManager$getRecentlyListFromKV$result$typeReference$1
            }, new Feature[0]);
            return recentlyList == null ? new RecentlyList<>(10, null, 2, null) : recentlyList;
        } catch (Exception unused) {
            return new RecentlyList<>(10, null, 2, null);
        }
    }

    public final boolean isSingleExpression(@Nullable String text) {
        if (text == null || StringsKt__StringsJVMKt.isBlank(text)) {
            return false;
        }
        Matcher matcher = Pattern.compile("\\[(?!\\[)([^\\[\\]]+)(?<!\\])\\]").matcher(text);
        return matcher.matches() && matcher.start() == 0 && matcher.end() == text.length();
    }

    public final void replaceText(@NotNull TextView tv, @Nullable CharSequence text) {
        Intrinsics.checkNotNullParameter(tv, "tv");
        if (text == null || StringsKt__StringsJVMKt.isBlank(text)) {
            tv.setText(text);
        } else {
            tv.setText(replaceText(text, (int) (((double) tv.getTextSize()) * 1.3d)));
        }
    }

    public final void replaceText(@NotNull EditText et, int left, int right, @Nullable CharSequence text) {
        Intrinsics.checkNotNullParameter(et, "et");
        if (text == null || StringsKt__StringsJVMKt.isBlank(text) || left >= right) {
            return;
        }
        et.getText().replace(left, right, replaceText(text, (int) (((double) et.getTextSize()) * 1.3d)));
    }

    public final void replaceSingleExpression(@NotNull TextView tv, @NotNull ImageView iv, @Nullable String text) {
        Intrinsics.checkNotNullParameter(tv, "tv");
        Intrinsics.checkNotNullParameter(iv, "iv");
        tv.setText(text);
        if (text == null || StringsKt__StringsJVMKt.isBlank(text)) {
            ViewExtensionsKt.visible(tv);
            ViewExtensionsKt.gone(iv);
            return;
        }
        try {
            Matcher matcher = Pattern.compile("\\[(?!\\[)([^\\[\\]]+)(?<!\\])\\]").matcher(text);
            matcher.find();
            String strGroup = matcher.group();
            Intrinsics.checkNotNull(strGroup);
            String strSubstring = strGroup.substring(1, strGroup.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            Integer num = quickWebpMap.get(strSubstring);
            if (num != null) {
                Glide.with(iv.getContext()).asDrawable().load(num).transition(DrawableTransitionOptions.withCrossFade()).into(iv);
                ViewExtensionsKt.visible(iv);
                ViewExtensionsKt.gone(tv);
                return;
            }
            Expression expressionByName = getExpressionByName(strSubstring);
            if (expressionByName != null) {
                Glide.with(iv.getContext()).asDrawable().load(expressionByName.getOriginPath()).transition(DrawableTransitionOptions.withCrossFade()).into(iv);
                ViewExtensionsKt.visible(iv);
                ViewExtensionsKt.gone(tv);
            } else {
                ViewExtensionsKt.visible(tv);
                ViewExtensionsKt.gone(iv);
            }
        } catch (Exception e) {
            ViewExtensionsKt.visible(tv);
            ViewExtensionsKt.gone(iv);
            e.printStackTrace();
        }
    }

    public final SpannableString replaceText(CharSequence text, int lineHeight) {
        Drawable drawableCreateFromPath;
        if (text == null || StringsKt__StringsJVMKt.isBlank(text)) {
            return new SpannableString("");
        }
        SpannableString spannableString = new SpannableString(text);
        try {
            Matcher matcher = Pattern.compile("\\[(?!\\[)([^\\[\\]]+)(?<!\\])\\]").matcher(text);
            while (matcher.find()) {
                String strGroup = matcher.group();
                Intrinsics.checkNotNull(strGroup);
                String strSubstring = strGroup.substring(1, strGroup.length() - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                int iStart = matcher.start();
                int iEnd = matcher.end();
                Integer num = quickPngMap.get(strSubstring);
                if (num != null) {
                    Drawable drawable = Resource.INSTANCE.getDrawable(num.intValue());
                    if (drawable != null) {
                        drawable.setBounds(0, 0, lineHeight, lineHeight);
                        spannableString.setSpan(new CenterImageSpan(drawable), iStart, iEnd, 33);
                    }
                } else {
                    Expression expressionByName = getExpressionByName(strSubstring);
                    if (expressionByName != null && (drawableCreateFromPath = Drawable.createFromPath(expressionByName.getCoverPath())) != null) {
                        drawableCreateFromPath.setBounds(0, 0, lineHeight, lineHeight);
                        spannableString.setSpan(new CenterImageSpan(drawableCreateFromPath), iStart, iEnd, 33);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return spannableString;
    }

    @Nullable
    public final CharSequence filterInvisibleText(@Nullable CharSequence text) {
        if (text == null || text.length() == 0) {
            return text;
        }
        if (text instanceof Spannable) {
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
                int length = 0;
                for (MatchResult matchResult : Regex.findAll$default(FORBIDDEN_PATTERN, text, 0, 2, null)) {
                    int first = matchResult.getRange().getFirst() - length;
                    int last = (matchResult.getRange().getLast() + 1) - length;
                    if (first >= 0 && last <= spannableStringBuilder.length() && first < last) {
                        spannableStringBuilder.delete(first, last);
                        length += matchResult.getValue().length();
                    }
                }
                return spannableStringBuilder;
            } catch (Exception unused) {
                return FORBIDDEN_PATTERN.replace(text, TextNode.PADDING_TEXT);
            }
        }
        return FORBIDDEN_PATTERN.replace(text, TextNode.PADDING_TEXT);
    }
}
