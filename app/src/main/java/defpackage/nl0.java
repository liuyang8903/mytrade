package defpackage;

import defpackage.yg2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class nl0 extends yg2 {
    private final Object b;
    private final String c;
    private final String d;
    private final g91 e;
    private final yg2.b f;
    private final j23 g;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[yg2.b.values().length];
            iArr[yg2.b.STRICT.ordinal()] = 1;
            iArr[yg2.b.LOG.ordinal()] = 2;
            iArr[yg2.b.QUIET.ordinal()] = 3;
            a = iArr;
        }
    }

    public nl0(Object obj, String str, String str2, g91 g91Var, yg2.b bVar) {
        v11.e(obj, "value");
        v11.e(str, "tag");
        v11.e(str2, "message");
        v11.e(g91Var, "logger");
        v11.e(bVar, "verificationMode");
        this.b = obj;
        this.c = str;
        this.d = str2;
        this.e = g91Var;
        this.f = bVar;
        j23 j23Var = new j23(b(obj, str2));
        StackTraceElement[] stackTrace = j23Var.getStackTrace();
        v11.d(stackTrace, "stackTrace");
        Object[] array = i8.B(stackTrace, 2).toArray(new StackTraceElement[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        j23Var.setStackTrace((StackTraceElement[]) array);
        this.g = j23Var;
    }

    @Override // defpackage.yg2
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
        throw new bo1();
    }

    @Override // defpackage.yg2
    public yg2 c(String str, lr0 lr0Var) {
        v11.e(str, "message");
        v11.e(lr0Var, "condition");
        return this;
    }
}
