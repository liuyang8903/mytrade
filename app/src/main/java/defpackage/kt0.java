package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class kt0 {
    private final String a;
    private final String b;

    public kt0(String str) {
        this(str, null);
    }

    public kt0(String str, String str2) {
        kw1.m(str, "log tag cannot be null");
        kw1.c(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        this.a = str;
        this.b = (str2 == null || str2.length() <= 0) ? null : str2;
    }
}
