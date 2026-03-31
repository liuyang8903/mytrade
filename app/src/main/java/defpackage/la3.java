package defpackage;

import defpackage.gs2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class la3 extends gs2 {
    private final Object b;
    private final String c;
    private final gs2.b d;
    private final ie1 e;

    public la3(Object obj, String str, gs2.b bVar, ie1 ie1Var) {
        k61.e(obj, "value");
        k61.e(str, "tag");
        k61.e(bVar, "verificationMode");
        k61.e(ie1Var, "logger");
        this.b = obj;
        this.c = str;
        this.d = bVar;
        this.e = ie1Var;
    }

    @Override // defpackage.gs2
    public Object a() {
        return this.b;
    }

    @Override // defpackage.gs2
    public gs2 c(String str, nv0 nv0Var) {
        k61.e(str, "message");
        k61.e(nv0Var, "condition");
        return ((Boolean) nv0Var.invoke(this.b)).booleanValue() ? this : new ho0(this.b, this.c, str, this.e, this.d);
    }
}
