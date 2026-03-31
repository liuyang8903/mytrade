package defpackage;

import defpackage.gs2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class ho0 extends gs2 {
    private final Object b;
    private final String c;
    private final String d;
    private final ie1 e;
    private final gs2.b f;
    private final ng3 g;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[gs2.b.values().length];
            iArr[gs2.b.STRICT.ordinal()] = 1;
            iArr[gs2.b.LOG.ordinal()] = 2;
            iArr[gs2.b.QUIET.ordinal()] = 3;
            a = iArr;
        }
    }

    public ho0(Object obj, String str, String str2, ie1 ie1Var, gs2.b bVar) {
        k61.e(obj, "value");
        k61.e(str, "tag");
        k61.e(str2, "message");
        k61.e(ie1Var, "logger");
        k61.e(bVar, "verificationMode");
        this.b = obj;
        this.c = str;
        this.d = str2;
        this.e = ie1Var;
        this.f = bVar;
        ng3 ng3Var = new ng3(b(obj, str2));
        StackTraceElement[] stackTrace = ng3Var.getStackTrace();
        k61.d(stackTrace, "stackTrace");
        Object[] array = f8.L(stackTrace, 2).toArray(new StackTraceElement[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        ng3Var.setStackTrace((StackTraceElement[]) array);
        this.g = ng3Var;
    }

    @Override // defpackage.gs2
    public Object a() {
        int i = a.a[this.f.ordinal()];
        if (i == 1) {
            throw this.g;
        }
        if (i == 2) {
            this.e.a(this.c, b(this.b, this.d));
            return null;
        }
        if (i == 3) {
            return null;
        }
        throw new yv1();
    }

    @Override // defpackage.gs2
    public gs2 c(String str, nv0 nv0Var) {
        k61.e(str, "message");
        k61.e(nv0Var, "condition");
        return this;
    }
}
