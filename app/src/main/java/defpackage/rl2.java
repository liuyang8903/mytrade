package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class rl2 {
    public static final ql2 b(Object obj) {
        if (obj == o50.a) {
            throw new IllegalStateException("Does not contain segment");
        }
        k61.c(obj, "null cannot be cast to non-null type S of kotlinx.coroutines.internal.SegmentOrClosed");
        return (ql2) obj;
    }

    public static final boolean c(Object obj) {
        return obj == o50.a;
    }

    public static Object a(Object obj) {
        return obj;
    }
}
