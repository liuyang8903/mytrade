package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class pi0 {
    public static final pi0 n = new pi0("NANOSECONDS", 0, TimeUnit.NANOSECONDS);
    public static final pi0 o = new pi0("MICROSECONDS", 1, TimeUnit.MICROSECONDS);
    public static final pi0 p = new pi0("MILLISECONDS", 2, TimeUnit.MILLISECONDS);
    public static final pi0 q = new pi0("SECONDS", 3, TimeUnit.SECONDS);
    public static final pi0 r = new pi0("MINUTES", 4, TimeUnit.MINUTES);
    public static final pi0 s = new pi0("HOURS", 5, TimeUnit.HOURS);
    public static final pi0 t = new pi0("DAYS", 6, TimeUnit.DAYS);
    private static final /* synthetic */ pi0[] u;
    private static final /* synthetic */ ll0 v;
    private final TimeUnit m;

    static {
        pi0[] d = d();
        u = d;
        v = ml0.a(d);
    }

    private pi0(String str, int i, TimeUnit timeUnit) {
        this.m = timeUnit;
    }

    private static final /* synthetic */ pi0[] d() {
        return new pi0[]{n, o, p, q, r, s, t};
    }

    public static pi0 valueOf(String str) {
        return (pi0) Enum.valueOf(pi0.class, str);
    }

    public static pi0[] values() {
        return (pi0[]) u.clone();
    }

    public final TimeUnit e() {
        return this.m;
    }
}
