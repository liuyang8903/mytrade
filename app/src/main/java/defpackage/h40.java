package defpackage;

import defpackage.we2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class h40 {
    public static final Object a(Object obj, s80 s80Var) {
        if (!(obj instanceof f40)) {
            return we2.b(obj);
        }
        we2.a aVar = we2.n;
        return we2.b(bf2.a(((f40) obj).a));
    }

    public static final Object b(Object obj) {
        Throwable d = we2.d(obj);
        return d == null ? obj : new f40(d, false, 2, null);
    }

    public static final Object c(Object obj, mj mjVar) {
        Throwable d = we2.d(obj);
        return d == null ? obj : new f40(d, false, 2, null);
    }
}
