package com.tmall.campus.community.post.bean;

import androidx.annotation.Keep;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PostTemplate.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001:\t\u001a\u001b\u001c\u001d\u001e\u001f !\"B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006#"}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/PostTemplate;", "", "customPublishTemplate", "Lcom/tmall/campus/community/post/bean/PostTemplate$CustomPublishTemplate;", "systemPublishTemplate", "Lcom/tmall/campus/community/post/bean/PostTemplate$SystemPublishTemplate;", "aiPublishTemplate", "Lcom/tmall/campus/community/post/bean/PostTemplate$AIPublishTemplate;", "(Lcom/tmall/campus/community/post/bean/PostTemplate$CustomPublishTemplate;Lcom/tmall/campus/community/post/bean/PostTemplate$SystemPublishTemplate;Lcom/tmall/campus/community/post/bean/PostTemplate$AIPublishTemplate;)V", "getAiPublishTemplate", "()Lcom/tmall/campus/community/post/bean/PostTemplate$AIPublishTemplate;", "getCustomPublishTemplate", "()Lcom/tmall/campus/community/post/bean/PostTemplate$CustomPublishTemplate;", "getSystemPublishTemplate", "()Lcom/tmall/campus/community/post/bean/PostTemplate$SystemPublishTemplate;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "AICategory", "AIKeyword", "AIPublishTemplate", "Category", "CustomPublishTemplate", "Prompt", "SubCategory", "SystemCategory", "SystemPublishTemplate", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class PostTemplate {

    @Nullable
    private final AIPublishTemplate aiPublishTemplate;

    @Nullable
    private final CustomPublishTemplate customPublishTemplate;

    @Nullable
    private final SystemPublishTemplate systemPublishTemplate;

    public static /* synthetic */ PostTemplate copy$default(PostTemplate postTemplate, CustomPublishTemplate customPublishTemplate, SystemPublishTemplate systemPublishTemplate, AIPublishTemplate aIPublishTemplate, int i, Object obj) {
        if ((i & 1) != 0) {
            customPublishTemplate = postTemplate.customPublishTemplate;
        }
        if ((i & 2) != 0) {
            systemPublishTemplate = postTemplate.systemPublishTemplate;
        }
        if ((i & 4) != 0) {
            aIPublishTemplate = postTemplate.aiPublishTemplate;
        }
        return postTemplate.copy(customPublishTemplate, systemPublishTemplate, aIPublishTemplate);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CustomPublishTemplate getCustomPublishTemplate() {
        return this.customPublishTemplate;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SystemPublishTemplate getSystemPublishTemplate() {
        return this.systemPublishTemplate;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AIPublishTemplate getAiPublishTemplate() {
        return this.aiPublishTemplate;
    }

    @NotNull
    public final PostTemplate copy(@Nullable CustomPublishTemplate customPublishTemplate, @Nullable SystemPublishTemplate systemPublishTemplate, @Nullable AIPublishTemplate aiPublishTemplate) {
        return new PostTemplate(customPublishTemplate, systemPublishTemplate, aiPublishTemplate);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostTemplate)) {
            return false;
        }
        PostTemplate postTemplate = (PostTemplate) other;
        return Intrinsics.areEqual(this.customPublishTemplate, postTemplate.customPublishTemplate) && Intrinsics.areEqual(this.systemPublishTemplate, postTemplate.systemPublishTemplate) && Intrinsics.areEqual(this.aiPublishTemplate, postTemplate.aiPublishTemplate);
    }

    public int hashCode() {
        CustomPublishTemplate customPublishTemplate = this.customPublishTemplate;
        int iHashCode = (customPublishTemplate == null ? 0 : customPublishTemplate.hashCode()) * 31;
        SystemPublishTemplate systemPublishTemplate = this.systemPublishTemplate;
        int iHashCode2 = (iHashCode + (systemPublishTemplate == null ? 0 : systemPublishTemplate.hashCode())) * 31;
        AIPublishTemplate aIPublishTemplate = this.aiPublishTemplate;
        return iHashCode2 + (aIPublishTemplate != null ? aIPublishTemplate.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PostTemplate(customPublishTemplate=" + this.customPublishTemplate + ", systemPublishTemplate=" + this.systemPublishTemplate + ", aiPublishTemplate=" + this.aiPublishTemplate + DinamicTokenizer.TokenRPR;
    }

    public PostTemplate(@Nullable CustomPublishTemplate customPublishTemplate, @Nullable SystemPublishTemplate systemPublishTemplate, @Nullable AIPublishTemplate aIPublishTemplate) {
        this.customPublishTemplate = customPublishTemplate;
        this.systemPublishTemplate = systemPublishTemplate;
        this.aiPublishTemplate = aIPublishTemplate;
    }

    @Nullable
    public final CustomPublishTemplate getCustomPublishTemplate() {
        return this.customPublishTemplate;
    }

    @Nullable
    public final SystemPublishTemplate getSystemPublishTemplate() {
        return this.systemPublishTemplate;
    }

    @Nullable
    public final AIPublishTemplate getAiPublishTemplate() {
        return this.aiPublishTemplate;
    }

    /* JADX INFO: compiled from: PostTemplate.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0011\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\t\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/PostTemplate$CustomPublishTemplate;", "", "customCategoryList", "", "Lcom/tmall/campus/community/post/bean/PostTemplate$Category;", "(Ljava/util/List;)V", "getCustomCategoryList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class CustomPublishTemplate {

        @Nullable
        private final List<Category> customCategoryList;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CustomPublishTemplate copy$default(CustomPublishTemplate customPublishTemplate, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = customPublishTemplate.customCategoryList;
            }
            return customPublishTemplate.copy(list);
        }

        @Nullable
        public final List<Category> component1() {
            return this.customCategoryList;
        }

        @NotNull
        public final CustomPublishTemplate copy(@Nullable List<Category> customCategoryList) {
            return new CustomPublishTemplate(customCategoryList);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CustomPublishTemplate) && Intrinsics.areEqual(this.customCategoryList, ((CustomPublishTemplate) other).customCategoryList);
        }

        public int hashCode() {
            List<Category> list = this.customCategoryList;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        @NotNull
        public String toString() {
            return "CustomPublishTemplate(customCategoryList=" + this.customCategoryList + DinamicTokenizer.TokenRPR;
        }

        public CustomPublishTemplate(@Nullable List<Category> list) {
            this.customCategoryList = list;
        }

        @Nullable
        public final List<Category> getCustomCategoryList() {
            return this.customCategoryList;
        }
    }

    /* JADX INFO: compiled from: PostTemplate.kt */
    @Keep
    @Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0010\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0013\u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\bHÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\bHÆ\u0003JX\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0012\b\u0002\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u001b\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013¨\u0006\""}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/PostTemplate$Category;", "", "id", "", "name", "", "desc", "subCategoryList", "", "Lcom/tmall/campus/community/post/bean/PostTemplate$SubCategory;", "threeLevelClassification", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getDesc", "()Ljava/lang/String;", "getId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getName", "getSubCategoryList", "()Ljava/util/List;", "getThreeLevelClassification", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Lcom/tmall/campus/community/post/bean/PostTemplate$Category;", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class Category {

        @Nullable
        private final String desc;

        @Nullable
        private final Long id;

        @Nullable
        private final String name;

        @Nullable
        private final List<SubCategory> subCategoryList;

        @Nullable
        private final List<String> threeLevelClassification;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Category copy$default(Category category, Long l, String str, String str2, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                l = category.id;
            }
            if ((i & 2) != 0) {
                str = category.name;
            }
            String str3 = str;
            if ((i & 4) != 0) {
                str2 = category.desc;
            }
            String str4 = str2;
            if ((i & 8) != 0) {
                list = category.subCategoryList;
            }
            List list3 = list;
            if ((i & 16) != 0) {
                list2 = category.threeLevelClassification;
            }
            return category.copy(l, str3, str4, list3, list2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Long getId() {
            return this.id;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDesc() {
            return this.desc;
        }

        @Nullable
        public final List<SubCategory> component4() {
            return this.subCategoryList;
        }

        @Nullable
        public final List<String> component5() {
            return this.threeLevelClassification;
        }

        @NotNull
        public final Category copy(@Nullable Long id, @Nullable String name, @Nullable String desc, @Nullable List<SubCategory> subCategoryList, @Nullable List<String> threeLevelClassification) {
            return new Category(id, name, desc, subCategoryList, threeLevelClassification);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Category)) {
                return false;
            }
            Category category = (Category) other;
            return Intrinsics.areEqual(this.id, category.id) && Intrinsics.areEqual(this.name, category.name) && Intrinsics.areEqual(this.desc, category.desc) && Intrinsics.areEqual(this.subCategoryList, category.subCategoryList) && Intrinsics.areEqual(this.threeLevelClassification, category.threeLevelClassification);
        }

        public int hashCode() {
            Long l = this.id;
            int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
            String str = this.name;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.desc;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            List<SubCategory> list = this.subCategoryList;
            int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
            List<String> list2 = this.threeLevelClassification;
            return iHashCode4 + (list2 != null ? list2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Category(id=" + this.id + ", name=" + this.name + ", desc=" + this.desc + ", subCategoryList=" + this.subCategoryList + ", threeLevelClassification=" + this.threeLevelClassification + DinamicTokenizer.TokenRPR;
        }

        public Category(@Nullable Long l, @Nullable String str, @Nullable String str2, @Nullable List<SubCategory> list, @Nullable List<String> list2) {
            this.id = l;
            this.name = str;
            this.desc = str2;
            this.subCategoryList = list;
            this.threeLevelClassification = list2;
        }

        @Nullable
        public final Long getId() {
            return this.id;
        }

        @Nullable
        public final String getName() {
            return this.name;
        }

        @Nullable
        public final String getDesc() {
            return this.desc;
        }

        @Nullable
        public final List<SubCategory> getSubCategoryList() {
            return this.subCategoryList;
        }

        @Nullable
        public final List<String> getThreeLevelClassification() {
            return this.threeLevelClassification;
        }
    }

    /* JADX INFO: compiled from: PostTemplate.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/PostTemplate$SubCategory;", "", "id", "", "name", "", "(Ljava/lang/Long;Ljava/lang/String;)V", "getId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getName", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/Long;Ljava/lang/String;)Lcom/tmall/campus/community/post/bean/PostTemplate$SubCategory;", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class SubCategory {

        @Nullable
        private final Long id;

        @Nullable
        private final String name;

        public static /* synthetic */ SubCategory copy$default(SubCategory subCategory, Long l, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                l = subCategory.id;
            }
            if ((i & 2) != 0) {
                str = subCategory.name;
            }
            return subCategory.copy(l, str);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Long getId() {
            return this.id;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @NotNull
        public final SubCategory copy(@Nullable Long id, @Nullable String name) {
            return new SubCategory(id, name);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SubCategory)) {
                return false;
            }
            SubCategory subCategory = (SubCategory) other;
            return Intrinsics.areEqual(this.id, subCategory.id) && Intrinsics.areEqual(this.name, subCategory.name);
        }

        public int hashCode() {
            Long l = this.id;
            int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
            String str = this.name;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SubCategory(id=" + this.id + ", name=" + this.name + DinamicTokenizer.TokenRPR;
        }

        public SubCategory(@Nullable Long l, @Nullable String str) {
            this.id = l;
            this.name = str;
        }

        @Nullable
        public final Long getId() {
            return this.id;
        }

        @Nullable
        public final String getName() {
            return this.name;
        }
    }

    /* JADX INFO: compiled from: PostTemplate.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001d\u0010\t\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/PostTemplate$SystemPublishTemplate;", "", "systemCategoryList", "", "Lcom/tmall/campus/community/post/bean/PostTemplate$SystemCategory;", "(Ljava/util/List;)V", "getSystemCategoryList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class SystemPublishTemplate {

        @Nullable
        private final List<SystemCategory> systemCategoryList;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SystemPublishTemplate copy$default(SystemPublishTemplate systemPublishTemplate, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = systemPublishTemplate.systemCategoryList;
            }
            return systemPublishTemplate.copy(list);
        }

        @Nullable
        public final List<SystemCategory> component1() {
            return this.systemCategoryList;
        }

        @NotNull
        public final SystemPublishTemplate copy(@Nullable List<SystemCategory> systemCategoryList) {
            return new SystemPublishTemplate(systemCategoryList);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SystemPublishTemplate) && Intrinsics.areEqual(this.systemCategoryList, ((SystemPublishTemplate) other).systemCategoryList);
        }

        public int hashCode() {
            List<SystemCategory> list = this.systemCategoryList;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        @NotNull
        public String toString() {
            return "SystemPublishTemplate(systemCategoryList=" + this.systemCategoryList + DinamicTokenizer.TokenRPR;
        }

        public SystemPublishTemplate(@Nullable List<SystemCategory> list) {
            this.systemCategoryList = list;
        }

        @Nullable
        public final List<SystemCategory> getSystemCategoryList() {
            return this.systemCategoryList;
        }
    }

    /* JADX INFO: compiled from: PostTemplate.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\tJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003JJ\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000b¨\u0006\u001f"}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/PostTemplate$SystemCategory;", "", "id", "", "desc", "", RemoteMessageConst.Notification.ICON, "iconAnimation", "name", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDesc", "()Ljava/lang/String;", "getIcon", "getIconAnimation", "getId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getName", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/tmall/campus/community/post/bean/PostTemplate$SystemCategory;", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class SystemCategory {

        @Nullable
        private final String desc;

        @Nullable
        private final String icon;

        @Nullable
        private final String iconAnimation;

        @Nullable
        private final Long id;

        @Nullable
        private final String name;

        public static /* synthetic */ SystemCategory copy$default(SystemCategory systemCategory, Long l, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                l = systemCategory.id;
            }
            if ((i & 2) != 0) {
                str = systemCategory.desc;
            }
            String str5 = str;
            if ((i & 4) != 0) {
                str2 = systemCategory.icon;
            }
            String str6 = str2;
            if ((i & 8) != 0) {
                str3 = systemCategory.iconAnimation;
            }
            String str7 = str3;
            if ((i & 16) != 0) {
                str4 = systemCategory.name;
            }
            return systemCategory.copy(l, str5, str6, str7, str4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Long getId() {
            return this.id;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDesc() {
            return this.desc;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getIconAnimation() {
            return this.iconAnimation;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @NotNull
        public final SystemCategory copy(@Nullable Long id, @Nullable String desc, @Nullable String icon, @Nullable String iconAnimation, @Nullable String name) {
            return new SystemCategory(id, desc, icon, iconAnimation, name);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SystemCategory)) {
                return false;
            }
            SystemCategory systemCategory = (SystemCategory) other;
            return Intrinsics.areEqual(this.id, systemCategory.id) && Intrinsics.areEqual(this.desc, systemCategory.desc) && Intrinsics.areEqual(this.icon, systemCategory.icon) && Intrinsics.areEqual(this.iconAnimation, systemCategory.iconAnimation) && Intrinsics.areEqual(this.name, systemCategory.name);
        }

        public int hashCode() {
            Long l = this.id;
            int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
            String str = this.desc;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.icon;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.iconAnimation;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.name;
            return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SystemCategory(id=" + this.id + ", desc=" + this.desc + ", icon=" + this.icon + ", iconAnimation=" + this.iconAnimation + ", name=" + this.name + DinamicTokenizer.TokenRPR;
        }

        public SystemCategory(@Nullable Long l, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            this.id = l;
            this.desc = str;
            this.icon = str2;
            this.iconAnimation = str3;
            this.name = str4;
        }

        @Nullable
        public final Long getId() {
            return this.id;
        }

        @Nullable
        public final String getDesc() {
            return this.desc;
        }

        @Nullable
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        public final String getIconAnimation() {
            return this.iconAnimation;
        }

        @Nullable
        public final String getName() {
            return this.name;
        }
    }

    /* JADX INFO: compiled from: PostTemplate.kt */
    @Keep
    @Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0003\u0012\u0010\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u0013\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0003HÆ\u0003JE\u0010\u0011\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00032\u0012\b\u0002\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001b\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/PostTemplate$AIPublishTemplate;", "", "prompt", "", "Lcom/tmall/campus/community/post/bean/PostTemplate$Prompt;", "aiKeywords", "Lcom/tmall/campus/community/post/bean/PostTemplate$AIKeyword;", "aiCategoryList", "Lcom/tmall/campus/community/post/bean/PostTemplate$AICategory;", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getAiCategoryList", "()Ljava/util/List;", "getAiKeywords", "getPrompt", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class AIPublishTemplate {

        @Nullable
        private final List<AICategory> aiCategoryList;

        @Nullable
        private final List<AIKeyword> aiKeywords;

        @Nullable
        private final List<Prompt> prompt;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AIPublishTemplate copy$default(AIPublishTemplate aIPublishTemplate, List list, List list2, List list3, int i, Object obj) {
            if ((i & 1) != 0) {
                list = aIPublishTemplate.prompt;
            }
            if ((i & 2) != 0) {
                list2 = aIPublishTemplate.aiKeywords;
            }
            if ((i & 4) != 0) {
                list3 = aIPublishTemplate.aiCategoryList;
            }
            return aIPublishTemplate.copy(list, list2, list3);
        }

        @Nullable
        public final List<Prompt> component1() {
            return this.prompt;
        }

        @Nullable
        public final List<AIKeyword> component2() {
            return this.aiKeywords;
        }

        @Nullable
        public final List<AICategory> component3() {
            return this.aiCategoryList;
        }

        @NotNull
        public final AIPublishTemplate copy(@Nullable List<Prompt> prompt, @Nullable List<AIKeyword> aiKeywords, @Nullable List<AICategory> aiCategoryList) {
            return new AIPublishTemplate(prompt, aiKeywords, aiCategoryList);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AIPublishTemplate)) {
                return false;
            }
            AIPublishTemplate aIPublishTemplate = (AIPublishTemplate) other;
            return Intrinsics.areEqual(this.prompt, aIPublishTemplate.prompt) && Intrinsics.areEqual(this.aiKeywords, aIPublishTemplate.aiKeywords) && Intrinsics.areEqual(this.aiCategoryList, aIPublishTemplate.aiCategoryList);
        }

        public int hashCode() {
            List<Prompt> list = this.prompt;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            List<AIKeyword> list2 = this.aiKeywords;
            int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
            List<AICategory> list3 = this.aiCategoryList;
            return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "AIPublishTemplate(prompt=" + this.prompt + ", aiKeywords=" + this.aiKeywords + ", aiCategoryList=" + this.aiCategoryList + DinamicTokenizer.TokenRPR;
        }

        public AIPublishTemplate(@Nullable List<Prompt> list, @Nullable List<AIKeyword> list2, @Nullable List<AICategory> list3) {
            this.prompt = list;
            this.aiKeywords = list2;
            this.aiCategoryList = list3;
        }

        @Nullable
        public final List<Prompt> getPrompt() {
            return this.prompt;
        }

        @Nullable
        public final List<AIKeyword> getAiKeywords() {
            return this.aiKeywords;
        }

        @Nullable
        public final List<AICategory> getAiCategoryList() {
            return this.aiCategoryList;
        }
    }

    /* JADX INFO: compiled from: PostTemplate.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0013\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001R\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/PostTemplate$Prompt;", "", "customCategoryIds", "", "", "desc", "", "(Ljava/util/List;Ljava/lang/String;)V", "getCustomCategoryIds", "()Ljava/util/List;", "getDesc", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class Prompt {

        @Nullable
        private final List<Long> customCategoryIds;

        @Nullable
        private final String desc;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Prompt copy$default(Prompt prompt, List list, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                list = prompt.customCategoryIds;
            }
            if ((i & 2) != 0) {
                str = prompt.desc;
            }
            return prompt.copy(list, str);
        }

        @Nullable
        public final List<Long> component1() {
            return this.customCategoryIds;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDesc() {
            return this.desc;
        }

        @NotNull
        public final Prompt copy(@Nullable List<Long> customCategoryIds, @Nullable String desc) {
            return new Prompt(customCategoryIds, desc);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Prompt)) {
                return false;
            }
            Prompt prompt = (Prompt) other;
            return Intrinsics.areEqual(this.customCategoryIds, prompt.customCategoryIds) && Intrinsics.areEqual(this.desc, prompt.desc);
        }

        public int hashCode() {
            List<Long> list = this.customCategoryIds;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            String str = this.desc;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Prompt(customCategoryIds=" + this.customCategoryIds + ", desc=" + this.desc + DinamicTokenizer.TokenRPR;
        }

        public Prompt(@Nullable List<Long> list, @Nullable String str) {
            this.customCategoryIds = list;
            this.desc = str;
        }

        @Nullable
        public final List<Long> getCustomCategoryIds() {
            return this.customCategoryIds;
        }

        @Nullable
        public final String getDesc() {
            return this.desc;
        }
    }

    /* JADX INFO: compiled from: PostTemplate.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J,\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/PostTemplate$AIKeyword;", "", "customCategoryId", "", "keywords", "", "", "(Ljava/lang/Long;Ljava/util/List;)V", "getCustomCategoryId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getKeywords", "()Ljava/util/List;", "component1", "component2", "copy", "(Ljava/lang/Long;Ljava/util/List;)Lcom/tmall/campus/community/post/bean/PostTemplate$AIKeyword;", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class AIKeyword {

        @Nullable
        private final Long customCategoryId;

        @Nullable
        private final List<String> keywords;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AIKeyword copy$default(AIKeyword aIKeyword, Long l, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                l = aIKeyword.customCategoryId;
            }
            if ((i & 2) != 0) {
                list = aIKeyword.keywords;
            }
            return aIKeyword.copy(l, list);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Long getCustomCategoryId() {
            return this.customCategoryId;
        }

        @Nullable
        public final List<String> component2() {
            return this.keywords;
        }

        @NotNull
        public final AIKeyword copy(@Nullable Long customCategoryId, @Nullable List<String> keywords) {
            return new AIKeyword(customCategoryId, keywords);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AIKeyword)) {
                return false;
            }
            AIKeyword aIKeyword = (AIKeyword) other;
            return Intrinsics.areEqual(this.customCategoryId, aIKeyword.customCategoryId) && Intrinsics.areEqual(this.keywords, aIKeyword.keywords);
        }

        public int hashCode() {
            Long l = this.customCategoryId;
            int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
            List<String> list = this.keywords;
            return iHashCode + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "AIKeyword(customCategoryId=" + this.customCategoryId + ", keywords=" + this.keywords + DinamicTokenizer.TokenRPR;
        }

        public AIKeyword(@Nullable Long l, @Nullable List<String> list) {
            this.customCategoryId = l;
            this.keywords = list;
        }

        @Nullable
        public final Long getCustomCategoryId() {
            return this.customCategoryId;
        }

        @Nullable
        public final List<String> getKeywords() {
            return this.keywords;
        }
    }

    /* JADX INFO: compiled from: PostTemplate.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\\\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0005HÖ\u0001R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000f¨\u0006$"}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/PostTemplate$AICategory;", "", "id", "", "name", "", "bubbleTextList", "", "floatingText", RemoteMessageConst.Notification.ICON, "promptValue", "(Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBubbleTextList", "()Ljava/util/List;", "getFloatingText", "()Ljava/lang/String;", "getIcon", "getId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getName", "getPromptValue", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/tmall/campus/community/post/bean/PostTemplate$AICategory;", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class AICategory {

        @Nullable
        private final List<String> bubbleTextList;

        @Nullable
        private final String floatingText;

        @Nullable
        private final String icon;

        @Nullable
        private final Long id;

        @Nullable
        private final String name;

        @Nullable
        private final String promptValue;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AICategory copy$default(AICategory aICategory, Long l, String str, List list, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                l = aICategory.id;
            }
            if ((i & 2) != 0) {
                str = aICategory.name;
            }
            String str5 = str;
            if ((i & 4) != 0) {
                list = aICategory.bubbleTextList;
            }
            List list2 = list;
            if ((i & 8) != 0) {
                str2 = aICategory.floatingText;
            }
            String str6 = str2;
            if ((i & 16) != 0) {
                str3 = aICategory.icon;
            }
            String str7 = str3;
            if ((i & 32) != 0) {
                str4 = aICategory.promptValue;
            }
            return aICategory.copy(l, str5, list2, str6, str7, str4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Long getId() {
            return this.id;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @Nullable
        public final List<String> component3() {
            return this.bubbleTextList;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getFloatingText() {
            return this.floatingText;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getPromptValue() {
            return this.promptValue;
        }

        @NotNull
        public final AICategory copy(@Nullable Long id, @Nullable String name, @Nullable List<String> bubbleTextList, @Nullable String floatingText, @Nullable String icon, @Nullable String promptValue) {
            return new AICategory(id, name, bubbleTextList, floatingText, icon, promptValue);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AICategory)) {
                return false;
            }
            AICategory aICategory = (AICategory) other;
            return Intrinsics.areEqual(this.id, aICategory.id) && Intrinsics.areEqual(this.name, aICategory.name) && Intrinsics.areEqual(this.bubbleTextList, aICategory.bubbleTextList) && Intrinsics.areEqual(this.floatingText, aICategory.floatingText) && Intrinsics.areEqual(this.icon, aICategory.icon) && Intrinsics.areEqual(this.promptValue, aICategory.promptValue);
        }

        public int hashCode() {
            Long l = this.id;
            int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
            String str = this.name;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            List<String> list = this.bubbleTextList;
            int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
            String str2 = this.floatingText;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.icon;
            int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.promptValue;
            return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "AICategory(id=" + this.id + ", name=" + this.name + ", bubbleTextList=" + this.bubbleTextList + ", floatingText=" + this.floatingText + ", icon=" + this.icon + ", promptValue=" + this.promptValue + DinamicTokenizer.TokenRPR;
        }

        public AICategory(@Nullable Long l, @Nullable String str, @Nullable List<String> list, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            this.id = l;
            this.name = str;
            this.bubbleTextList = list;
            this.floatingText = str2;
            this.icon = str3;
            this.promptValue = str4;
        }

        @Nullable
        public final Long getId() {
            return this.id;
        }

        @Nullable
        public final String getName() {
            return this.name;
        }

        @Nullable
        public final List<String> getBubbleTextList() {
            return this.bubbleTextList;
        }

        @Nullable
        public final String getFloatingText() {
            return this.floatingText;
        }

        @Nullable
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        public final String getPromptValue() {
            return this.promptValue;
        }
    }
}
