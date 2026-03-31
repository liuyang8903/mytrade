package defpackage;

import net.metaquotes.channels.ChatMessage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class od2 {
    public static final od2 o = new od2("IGNORE_CASE", 0, 2, 0, 2, null);
    public static final od2 p = new od2("MULTILINE", 1, 8, 0, 2, null);
    public static final od2 q = new od2("LITERAL", 2, 16, 0, 2, null);
    public static final od2 r = new od2("UNIX_LINES", 3, 1, 0, 2, null);
    public static final od2 s = new od2("COMMENTS", 4, 4, 0, 2, null);
    public static final od2 t = new od2("DOT_MATCHES_ALL", 5, 32, 0, 2, null);
    public static final od2 u = new od2("CANON_EQ", 6, ChatMessage.IS_IMAGE, 0, 2, null);
    private static final /* synthetic */ od2[] v;
    private static final /* synthetic */ ll0 w;
    private final int m;
    private final int n;

    static {
        od2[] d = d();
        v = d;
        w = ml0.a(d);
    }

    private od2(String str, int i, int i2, int i3) {
        this.m = i2;
        this.n = i3;
    }

    private static final /* synthetic */ od2[] d() {
        return new od2[]{o, p, q, r, s, t, u};
    }

    public static od2 valueOf(String str) {
        return (od2) Enum.valueOf(od2.class, str);
    }

    public static od2[] values() {
        return (od2[]) v.clone();
    }

    public int e() {
        return this.m;
    }

    /* synthetic */ od2(String str, int i, int i2, int i3, int i4, qc0 qc0Var) {
        this(str, i, i2, (i4 & 2) != 0 ? i2 : i3);
    }
}
