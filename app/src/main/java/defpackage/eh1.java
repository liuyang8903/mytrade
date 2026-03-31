package defpackage;

import defpackage.pg3;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class eh1 {
    private final a a;
    private final Object b;
    private final Object c;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class a {
        public final pg3.b a;
        public final Object b;
        public final pg3.b c;
        public final Object d;

        public a(pg3.b bVar, Object obj, pg3.b bVar2, Object obj2) {
            this.a = bVar;
            this.b = obj;
            this.c = bVar2;
            this.d = obj2;
        }
    }

    private eh1(pg3.b bVar, Object obj, pg3.b bVar2, Object obj2) {
        this.a = new a(bVar, obj, bVar2, obj2);
        this.b = obj;
        this.c = obj2;
    }

    static int b(a aVar, Object obj, Object obj2) {
        return vo0.b(aVar.a, 1, obj) + vo0.b(aVar.c, 2, obj2);
    }

    public static eh1 d(pg3.b bVar, Object obj, pg3.b bVar2, Object obj2) {
        return new eh1(bVar, obj, bVar2, obj2);
    }

    static void e(w10 w10Var, a aVar, Object obj, Object obj2) {
        vo0.u(w10Var, aVar.a, 1, obj);
        vo0.u(w10Var, aVar.c, 2, obj2);
    }

    public int a(int i, Object obj, Object obj2) {
        return w10.O(i) + w10.y(b(this.a, obj, obj2));
    }

    a c() {
        return this.a;
    }
}
