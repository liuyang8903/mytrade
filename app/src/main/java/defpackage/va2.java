package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class va2 {
    public static final ua2 b(Object obj) {
        if (obj == r40.a) {
            throw new IllegalStateException("Does not contain segment");
        }
        v11.c(obj, "null cannot be cast to non-null type S of kotlinx.coroutines.internal.SegmentOrClosed");
        return (ua2) obj;
    }

    public static final boolean c(Object obj) {
        return obj == r40.a;
    }

    public static Object a(Object obj) {
        return obj;
    }
}
