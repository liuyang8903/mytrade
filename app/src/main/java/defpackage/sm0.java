package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class sm0 implements do0 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class a {
        private static final sm0 a = new sm0();
    }

    public static sm0 a() {
        return a.a;
    }

    public static Executor b() {
        return (Executor) w42.c(rm0.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // defpackage.y72
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Executor get() {
        return b();
    }
}
