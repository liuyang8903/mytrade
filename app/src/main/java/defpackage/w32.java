package defpackage;

import net.metaquotes.channels.ChatMessage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class w32 {
    public static final w32 o = new w32("IGNORE_CASE", 0, 2, 0, 2, null);
    public static final w32 p = new w32("MULTILINE", 1, 8, 0, 2, null);
    public static final w32 q = new w32("LITERAL", 2, 16, 0, 2, null);
    public static final w32 r = new w32("UNIX_LINES", 3, 1, 0, 2, null);
    public static final w32 s = new w32("COMMENTS", 4, 4, 0, 2, null);
    public static final w32 t = new w32("DOT_MATCHES_ALL", 5, 32, 0, 2, null);
    public static final w32 u = new w32("CANON_EQ", 6, ChatMessage.IS_IMAGE, 0, 2, null);
    private static final /* synthetic */ w32[] v;
    private static final /* synthetic */ yi0 w;
    private final int m;
    private final int n;

    static {
        w32[] a = a();
        v = a;
        w = zi0.a(a);
    }

    private w32(String str, int i, int i2, int i3) {
        this.m = i2;
        this.n = i3;
    }

    private static final /* synthetic */ w32[] a() {
        return new w32[]{o, p, q, r, s, t, u};
    }

    public static w32 valueOf(String str) {
        return (w32) Enum.valueOf(w32.class, str);
    }

    public static w32[] values() {
        return (w32[]) v.clone();
    }

    public int b() {
        return this.m;
    }

    /* synthetic */ w32(String str, int i, int i2, int i3, int i4, sa0 sa0Var) {
        this(str, i, i2, (i4 & 2) != 0 ? i2 : i3);
    }
}
