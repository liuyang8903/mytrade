package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class cj0 implements m41 {
    private final Enum[] a;
    private fc2 b;
    private final t51 c;

    public cj0(final String str, Enum[] enumArr) {
        v11.e(str, "serialName");
        v11.e(enumArr, "values");
        this.a = enumArr;
        this.c = w51.a(new jr0() { // from class: bj0
            @Override // defpackage.jr0
            public final Object b() {
                fc2 g;
                g = cj0.g(cj0.this, str);
                return g;
            }
        });
    }

    private final fc2 f(String str) {
        xi0 xi0Var = new xi0(str, this.a.length);
        for (Enum r0 : this.a) {
            su1.n(xi0Var, r0.name(), false, 2, null);
        }
        return xi0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final fc2 g(cj0 cj0Var, String str) {
        fc2 fc2Var = cj0Var.b;
        return fc2Var == null ? cj0Var.f(str) : fc2Var;
    }

    @Override // defpackage.m41, defpackage.sc2
    public fc2 a() {
        return (fc2) this.c.getValue();
    }

    @Override // defpackage.sc2
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public void c(ei0 ei0Var, Enum r4) {
        v11.e(ei0Var, "encoder");
        v11.e(r4, "value");
        int I = i8.I(this.a, r4);
        if (I != -1) {
            ei0Var.n(a(), I);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(r4);
        sb.append(" is not a valid enum ");
        sb.append(a().a());
        sb.append(", must be one of ");
        String arrays = Arrays.toString(this.a);
        v11.d(arrays, "toString(...)");
        sb.append(arrays);
        throw new rc2(sb.toString());
    }

    public String toString() {
        return "kotlinx.serialization.internal.EnumSerializer<" + a().a() + '>';
    }
}
