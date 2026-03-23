package net.metaquotes.metatrader4.types;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class NewsCategory implements Comparable<NewsCategory> {
    public int count;
    public boolean isVisible;
    public String name;

    public NewsCategory() {
        this.count = 0;
        this.isVisible = false;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(NewsCategory newsCategory) {
        String str = this.name;
        if (str == null) {
            return -1;
        }
        String str2 = newsCategory.name;
        if (str2 != null) {
            return str.compareTo(str2);
        }
        return 1;
    }

    public boolean equals(Object obj) {
        return (obj instanceof NewsCategory) && this.name.equals(((NewsCategory) obj).name);
    }

    public NewsCategory(String str, int i, boolean z) {
        this.name = str;
        this.count = i;
        this.isVisible = z;
    }
}
