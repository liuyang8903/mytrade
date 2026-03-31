package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class px0 {
    private final String a;
    private final String b;

    public px0(String str) {
        this(str, null);
    }

    public px0(String str, String str2) {
        x42.m(str, "log tag cannot be null");
        x42.c(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        this.a = str;
        this.b = (str2 == null || str2.length() <= 0) ? null : str2;
    }
}
