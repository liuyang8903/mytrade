package defpackage;

import defpackage.we2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class bf2 {
    public static final Object a(Throwable th) {
        k61.e(th, "exception");
        return new we2.b(th);
    }

    public static final void b(Object obj) {
        if (obj instanceof we2.b) {
            throw ((we2.b) obj).m;
        }
    }
}
