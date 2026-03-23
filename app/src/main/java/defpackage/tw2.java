package defpackage;

import defpackage.yg2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class tw2 extends yg2 {
    private final Object b;
    private final String c;
    private final yg2.b d;
    private final g91 e;

    public tw2(Object obj, String str, yg2.b bVar, g91 g91Var) {
        v11.e(obj, "value");
        v11.e(str, "tag");
        v11.e(bVar, "verificationMode");
        v11.e(g91Var, "logger");
        this.b = obj;
        this.c = str;
        this.d = bVar;
        this.e = g91Var;
    }

    @Override // defpackage.yg2
    public Object a() {
        return this.b;
    }

    @Override // defpackage.yg2
    public yg2 c(String str, lr0 lr0Var) {
        v11.e(str, "message");
        v11.e(lr0Var, "condition");
        return ((Boolean) lr0Var.g(this.b)).booleanValue() ? this : new nl0(this.b, this.c, str, this.e, this.d);
    }
}
